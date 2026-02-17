/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.sql.*;
import java.util.*;
import java.io.*;

import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.controller.PWTask;

import org.apache.commons.logging.Log;
import com.csc.fsg.life.exceptions.WrapperException;

/* Modifications: CCCV-E199, T0103, T0091, ENH961, CCCV-E571, CCCV-E768 */
// ENH961 - use InfoException

/**
 * Class RCMPackage
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RCMImportApply {

	public static final String ORPHAN_PARENT_ID = " ";

	public static final String ORPHAN_PARENT_SUBSET = " ";

	public static final String ORPHAN_VARIATION = " ";

	private static Log _log = PWServerLogManager.getLog(RCMImportApply.class
			.getPackage().getName());

	private File _file;

	private TableDescriptor _td;

	private String _tableId;

	private String _delim;

	private String _companyCode;

	private String _productPrefix;

	private String _subsetName;

	private int _packetSize = 5000; // DEFAULT 5K

	private ArrayList<String> _tableSubsets;

	private boolean _hasProductPrefix;

	private boolean _errors;

	private boolean _isSubsetTable;

	private String userId = null;
	
	private Environment env = null;

	
	public RCMImportApply(String envId, File file)
			throws Exception {

		_file = file;
		env = EnvironmentManager.getInstance().getEnvironment(envId.trim());
		_packetSize = env.getProps().getPacketSize();
	

	}

	/**
	 * Method init.
	 */
	private void init() throws Exception {

	
		
		if ( _file == null || _file.length() == 0 ) 
			throw new InfoException("No imported rows to apply");
		
		if (_tableId == null) 
			throw new Exception("_tableId not set");
		
		if (_delim == null) 
			throw new Exception("_delim not set");
		
		
		if (_companyCode == null) 
			throw new Exception("_companyCode not set");
		
		if (_productPrefix == null) 
			throw new Exception("_productPrefix not set");
		

		_td = env.getTableDescMgr().getTableDescriptor(_tableId);

		SpecialHandling specialHandling = SpecialHandling.getInstance();
		if (_productPrefix.length() == 0) {
			_hasProductPrefix = specialHandling.isPlanRelatedCombinedTable(_td
					.getDDLName());
			if (!_hasProductPrefix) {
				_productPrefix = specialHandling.getProductPrefix(_td
						.getDDLName());
				if (_productPrefix == null) {
					if (specialHandling.isCommonTable(_td.getDDLName())) {
						_productPrefix = "C";
					} else {
						_productPrefix = "N";
					}
				}
			} else {
				// get prefix from row
			}
		}

		if (specialHandling.isPlanRelatedSubsetTable(_td.getDDLName())) {
			_isSubsetTable = true;
		}

	}

	/**
	 * Method transfer() writes the imported rows directly to the target
	 * business rule table. We iterate over the rows building prepared
	 * statements and execute batch in chunks.
	 * 
	 * @return String errors
	 * @throws Exception
	 */

	// ENH961 - set status in task
	// CCCV-E571 - read file rather than creating List in memory
	public String transfer(PWTask task, int totalRows) throws Exception {

		StringBuffer output = new StringBuffer();
		_tableSubsets = new ArrayList<String>();

		BufferedReader br = null;
		Connection conn = null;
		PreparedStatement _rcmImportBatchInsertPrepStmt = null;
		
		try {
			init();

		    br = new BufferedReader(new FileReader(_file));
		    long fileLength = _file.length();
		    long bytesRead = 0;

		    conn = DBConnMgr.getInstance().getConnection(env.getId(),DBConnMgr.BUSINESS_RULES);
		    conn.setAutoCommit(false);
		    
			String sql = _td.prepareInsertStmt(env.getSchema());
			_rcmImportBatchInsertPrepStmt = conn.prepareStatement(sql);

			int rowsProcessed = 0;
			int packetsProcessed = 0;
			_errors = false;
			String row;

			// skip header row
			row = br.readLine();
			
			int updCount = 0;
			while ((row = br.readLine()) != null) {
				bytesRead += row.length() + 1;
				
				// CCCV-E571 - handle blank rows
				if ( row.trim().length() == 0 )
					continue;
				
				_td.setValuesForInsertStmt(_rcmImportBatchInsertPrepStmt, env.getId(), row, _delim); 
				_rcmImportBatchInsertPrepStmt.addBatch();
				
				collectDistinctSubsets(_td, row);
				rowsProcessed++;
				if ( (rowsProcessed % _packetSize) == 0 ) {
					updCount += putToDatabase(packetsProcessed, output,_rcmImportBatchInsertPrepStmt);
					int percentDone = 25 + (int)((float)bytesRead / (float)fileLength * 70.0);
					task.setStatus(percentDone, "Applied " + rowsProcessed + " of " + totalRows + " row(s)");
					packetsProcessed++;
				}
			}
			if ( (rowsProcessed % _packetSize) > 0 ) {
				updCount = updCount + putToDatabase(packetsProcessed, output,_rcmImportBatchInsertPrepStmt);
				task.setStatus(95, "Applied " + totalRows + " row(s)");
			}
			
			conn.commit(); //Commit imported rows.

			// CCCV-E199 - Only do orphan check if we actually updated something
			if (updCount != 0 && _tableSubsets.size() > 0) {
				try {
					task.setStatus(96, "Checking for new orphans");
					checkForNewOrphans(conn);
				} catch (Exception e) {
					 _log.debug(e.getMessage());
					_errors = true;
					output.append("\n\n" + e.getMessage());
				}
			}
			
			try {
				if (updCount != 0) {
					task.setStatus(97, "Updating the Audit Log");
					updateAuditLog();
				}
				env.getAssistent().clearRowCountCache();
			} catch (Exception e) {
				_errors = true;
				_log.debug(e.getMessage());
				output.append("\n\n" + e.getMessage());
			}

			if (_errors == true) {
				conn.rollback();
				output = new StringBuffer(
						"The Direct Import process completed with errors.\n\n"
								+ output);
			}

			conn.commit();
		} catch (Throwable t) {
			if (conn!=null)
				conn.rollback();
			throw WrapperException.wrap(t,
					"Could not write imported records to table "
							 + _td.getDDLName());
		} finally {
			if ( br != null )
				br.close();
	
			Utils.closeStatement(_rcmImportBatchInsertPrepStmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
		return output.toString();
	}

	/**
	 * 
	 */
	private void updateAuditLog() throws Exception {
		ArrayList<AuditRow> auditRows = new ArrayList<AuditRow>();
		// FOR INITIAL RELEASE ONLY ONE RECORD WILL BE WRITTEN TO
		// AUDIT LOG **** DONOT REMOVE THE COMMENTED CODE *******
		// if ( _subsetName != null && _subsetName.trim().length() != 0) {
		// AuditRow ar = buildAuditRow();
		// ar.setProductPrefix(_productPrefix);
		// ar.setSubsetName(_subsetName);
		// auditRows.add(ar);
		// }
		// else{
		// if( _tableSubsets.size() == 0 ){
		// AuditRow ar = buildAuditRow();
		// ar.setProductPrefix(_productPrefix);
		// ar.setSubsetName(" ");
		// auditRows.add(ar);
		// }
		// else{
		// for (int i = 0; i < _tableSubsets.size(); i++) {
		// AuditRow ar = buildAuditRow();
		// String subsetKey = (String)_tableSubsets.get(i);
		// StringTokenizer st = new StringTokenizer(subsetKey,Constants.SPIPE);
		//                    
		// String cc = (st.hasMoreTokens())?st.nextToken():"";
		// String pp = (st.hasMoreTokens())?st.nextToken():"";
		// String tid = (st.hasMoreTokens())?st.nextToken():"";
		// String sub = (st.hasMoreTokens())?st.nextToken():"";
		//
		// ar.setProductPrefix( pp );
		// ar.setSubsetName( sub );
		// auditRows.add(ar);
		// }
		// }
		// }
		AuditRow ar = buildAuditRow();
		if (_productPrefix==null)
			ar.setProductPrefix("C");
		else
		ar.setProductPrefix(_productPrefix);
		ar.setSubsetName(" ");
		auditRows.add(ar);
		AuditAssistent auditWriter = new AuditAssistent(env.getId(),
				auditRows);
		auditWriter.batchSave();
	}

	private AuditRow buildAuditRow() {
		AuditRow ar = new AuditRow();
		ar.setEnvironment(env.getId());
		ar.setCompanyCode(_companyCode);
		ar.setTableId(_tableId);
		ar.setDdlName(_td.getDDLName());
		ar.setOperation("DIRIMP");
		ar.setPromoteUserId(userId);
		ar.setChangeUserId(userId);
		ar.setProjectName("DIRECT_IMPORT");
		ar.setNewConcatKey("NEW_CK");
		ar.setNewData("NEW_DATA");
		ar.setOldConcatKey("OLD_CK");
		ar.setOldData("OLD_DATA");
		ar.setTimestamp((new Timestamp((new java.util.Date()).getTime()))
				.toString());
		return ar;
	}

	private int putToDatabase(int packetsProcessed, StringBuffer output,PreparedStatement _rcmImportBatchInsertPrepStmt )
			throws Exception {

		int[] results = null;
		int updCount = 0;
		try {
			
			_log.info("RCMImportApply.putToDatabase() start");
			results = SqlPW.batch(SqlPW.SQL_IMPORT_EXEC_BATCH,
					_rcmImportBatchInsertPrepStmt);
			updCount = results.length;
		} catch (BatchUpdateException bex) {
			_errors = true;
			results = bex.getUpdateCounts();
			// MFE Driver not returning getUpdateCounts
			if (results == null || results.length == 0) {
				output.append("Insert Failed. Batch Update did not return row information.");
			} else {	
				SQLException nextException = bex.getNextException();		
				if (nextException==null){ //MFE Driver bug-not returning batch errors;
					String msg = bex.getMessage();
					if ( bex.getErrorCode() == -18 )
						msg = "Duplicate key value specified.";
					output.append("The insert failed because of an error in one or more rows." +
							"\\n"+msg);
				} else {
					_errors = false;
					for (int j = 0; j < results.length; j++) {
						if (results[j] == Statement.SUCCESS_NO_INFO || 
								results[j] == Statement.EXECUTE_FAILED){
						
							int errorCode = -1;
							String errorMessage =  "Unknown";
							
							if (nextException!=null){
								errorMessage = nextException.getMessage();
								errorCode = nextException.getErrorCode();
								String sqlState = nextException.getSQLState();
								_log.info(errorCode+"-"+errorMessage+"-"+sqlState);
								nextException = nextException.getNextException();
							}
						
							 
							int offset = (_packetSize * packetsProcessed) + j + 1;
							if ( errorCode == -803 || errorCode == -18 ) {
								errorMessage = "Row " + offset + ": Duplicate key value specified.\\n";
							}
							output.append(errorMessage);
							_errors = true;
						} else {
							updCount++;
						}
					}
				}
			}
		} 
		return updCount;
	}

	/**
	 * Method collectUniqueSubsets.
	 * 
	 * @param row
	 */
	private void collectDistinctSubsets(TableDescriptor td, String line) {

		if (_isSubsetTable && _subsetName.length() == 0) {
			// Entire Table view allows multiple subsets, collect them
			String subsetName = getSubsetName(line);

			String subsetKey = buildSubsetKey(_companyCode, _tableId,
					getProductPrefix(line), subsetName);
			if (!_tableSubsets.contains(subsetKey)) {
				_tableSubsets.add(subsetKey);
				if (_log.isTraceEnabled())
					_log.trace("Direct Import Subset Key=" + subsetKey);
			}
		}
	}

	private String getSubsetName(String line) {
		// CCCV-E199 - bug fix.  Split on delimiter instead of (wrong) hard-coded offset
		String[] tokens = line.split(_delim);
		if ( _hasProductPrefix )
			return tokens[2];
		return tokens[1];
		/*
		int start = 0;
		if (_hasProductPrefix) {
			start = 8;
		} else {
			start = line.indexOf(_delim) + 1;
		}
		String subsetName = line.substring(start, line.indexOf(_delim, start));
		return subsetName;
		*/
	}

	private String getProductPrefix(String row) {
		String prefix = _productPrefix;
		if (_hasProductPrefix) {
			prefix = row.substring(4, 5);
		}
		return prefix;
	}

	private static String buildSubsetKey(String companyCode, String tableId,
			String productPrefix, String subsetName) {
		StringBuffer key = new StringBuffer();
		key.append(companyCode + Constants.SPIPE);
		key.append(productPrefix + Constants.SPIPE);
		key.append(tableId + Constants.SPIPE);
		key.append(subsetName);
		return key.toString();
	}

	private static String getNameFromSubsetKey(String subsetKey) {
		int start = subsetKey.lastIndexOf(Constants.PIPE) + 1;
		return subsetKey.substring(start).trim();
	}

	private static String getPrefixFromSubsetKey(String subsetKey) {
		int start = subsetKey.indexOf(Constants.PIPE) + 1;
		int end = start + 1;
		return subsetKey.substring(start, end);
	}

//	private void prepareRCMImportInsert() throws Exception {
//
//		String sql = _td.prepareInsertStmt(env.getSchema());
//		_rcmImportBatchInsertPrepStmt = getConnection(env.getId()).prepareStatement(sql);
//	}

	/**
	 * Method checkForNewOrphans.
	 */
	// CCCV-E199 - rewrite.  Use WhereUsedAssistant and TableRowCounter. 
	private void checkForNewOrphans(Connection conn) throws Exception, Throwable {

		PreparedStatement _mainframeT000XAInsertPrepStmt = null;
	
		   try {
			    TableDescriptor _tdXA = env.getTableDescMgr().getTableDescriptor(Constants.SUBSET_TABLE_ID);
			    String sql = _tdXA.prepareInsertStmt(env.getSchema());
			   _mainframeT000XAInsertPrepStmt = conn.prepareStatement(sql);
			   
			   boolean createOrphan = false;
				for (int i = 0; i < _tableSubsets.size(); i++) {
					String tokens[] = _tableSubsets.get(i).split("\\|");
					String companyCode = tokens[0];
					String productPrefix = tokens[1];
					String tableId = tokens[2];
					String subset = tokens[3];
					
					WhereUsedAssistent wua = new WhereUsedAssistent(env);
					// refactor plan key
					PlanCriteriaTO plan = new PlanCriteriaTO();
					plan.setEnvironment(env.getId());
					plan.setCompanyCode(companyCode);
					plan.setProductPrefix(productPrefix);
					plan.setTablePtrId(tableId);
					plan.setTablePtrSubset(subset);
					plan.setViewChanges(true);
					//boolean subsetPointedTo = wua.isSubsetPointedTo(companyCode, tableId, subset, productPrefix, "with");
					boolean subsetPointedTo = wua.isSubsetPointedTo(plan);
					
					if (!subsetPointedTo) 
					{
						TableRowCounter trc = new TableRowCounter(env);
						// TT wma SPR 6579 - use trc.subsetExists
						if ( trc.subsetExists(tableId, companyCode, productPrefix, subset, null) ) 
						{
							//	createXABatchInsert(buildXARow(_tableSubsets.get(i)));
							String row = buildXARow(_tableSubsets.get(i));
							_tdXA.setValuesForInsertStmt(_mainframeT000XAInsertPrepStmt, env.getId(), row, _delim); // parse line & set column
							_mainframeT000XAInsertPrepStmt.addBatch();
							createOrphan = true;
						}
					}
				}

				if (createOrphan) { // insert new orphans on mainframe XA table
					int[] results = SqlPW.batch(SqlPW.SQL_IMPORT_ORPH_BATCH,_mainframeT000XAInsertPrepStmt);
					for (int result : results) {
						if (result < 0
								&& result != Constants.BATCH_UPDATE_SUCCESS) {
							throw new Exception(
									"Insert into Subset Index Table (T000XA) failed.");
						}
					}
			
					EnvironmentLoader.synchronizeLocalTables(env.getId(),conn, buildFilterContext());
				}
		} finally  {
			Utils.closePreparedStatement(_mainframeT000XAInsertPrepStmt);
		}

		

	}

	private String buildXARow(String tableSubsetKey) throws Exception {

		StringBuffer sb = new StringBuffer();
		sb.append(getCompanyCode() + _delim);
		sb.append(getPrefixFromSubsetKey(tableSubsetKey) + _delim);
		sb.append(ORPHAN_PARENT_ID + _delim);
		sb.append(ORPHAN_PARENT_SUBSET + _delim);
		sb.append(getTableId() + _delim);
		sb.append(getNameFromSubsetKey(tableSubsetKey) + _delim);
		sb.append(ORPHAN_VARIATION);

		return sb.toString();
	}

	
	private void logMemory() {
		if (_log.isDebugEnabled()) {
			long total = Runtime.getRuntime().totalMemory();
			_log.debug("Total Memory:" + (total / 1000) + "KB");
			long free = Runtime.getRuntime().freeMemory();
			_log.debug("Free Memory:" + (free / 1000) + "KB");
		}
	}


	public String getTableId() {
		return _tableId;
	}

	/**
	 * Sets the tableId.
	 * 
	 * @param tableId
	 *            The tableId to set
	 */
	public void setTableId(String tableId) {
		this._tableId = tableId;
	}

	/**
	 * Returns the _delim.
	 * 
	 * @return String
	 */
	public String getDelim() {
		return _delim;
	}

	/**
	 * Sets the _delim.
	 * 
	 * @param _delim
	 *            The _delim to set
	 */
	public void setDelim(String delim) {
		this._delim = delim;
	}

	/**
	 * Returns the _companyCode.
	 * 
	 * @return String
	 */
	public String getCompanyCode() {
		return _companyCode;
	}

	/**
	 * Sets the _companyCode.
	 * 
	 * @param _companyCode
	 *            The _companyCode to set
	 */
	public void setCompanyCode(String companyCode) {
		this._companyCode = companyCode;
	}

	/**
	 * Returns the productPrefix.
	 * 
	 * @return String
	 */
	public String getProductPrefix() {
		return _productPrefix;
	}

	/**
	 * Sets the productPrefix.
	 * 
	 * @param productPrefix
	 *            The productPrefix to set
	 */
	public void setProductPrefix(String productPrefix) {
		this._productPrefix = productPrefix;
	}

	/**
	 * Returns the subsetName.
	 * 
	 * @return String
	 */
	public String getSubsetName() {
		return _subsetName;
	}

	/**
	 * Sets the subsetName.
	 * 
	 * @param subsetName
	 *            The subsetName to set
	 */
	public void setSubsetName(String subsetName) {
		this._subsetName = subsetName;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	
	private IndexTableQueryFilter buildFilterContext() throws Exception {

		IndexTableQueryFilter filter = new IndexTableQueryFilter();

		try {
			ArrayList<String> prefixes = new ArrayList<String>();
			for (int i = 0; i < _tableSubsets.size(); i++) {
				String tableSubsetKey = _tableSubsets.get(i);
				prefixes.add(getPrefixFromSubsetKey(tableSubsetKey));
			}

			//filter.setEnvSchema(getEnvSchema());
			filter.setCompanyCode(getCompanyCode());
			filter.setProductPrefixes(prefixes);
			filter.setParentTableId(ORPHAN_PARENT_ID);
			filter.setParentTableSubset(ORPHAN_PARENT_SUBSET);
			filter.setChildTableId(getTableId());

		} catch (Exception e) {
			throw e;
		}
		return filter;
	}
}
