
package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;


import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.CommonWIPRow;
import com.csc.fsg.life.pw.web.io.InfoException;
import com.csc.fsg.life.pw.web.io.UtilMethods;
import com.csc.fsg.life.pw.web.io.WIPRow;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: ENH874, T0091, T0094, ENH961 */
// ENH961 - use InfoException

public class AuditInfoBean extends RCMObject {

	private Hashtable<String, String> metaDataHash = null;

	public AuditInfoBean(Environment srcEnv, Environment targetEnv,
			WIPTableFilter filter) {
		super(srcEnv, targetEnv, filter);
	}

	private String getSortOrder(String sortString) {

		if ((sortString == null) || (sortString.trim().length() == 0)) {
			return getOrderByTimeStampClause();
		}
		return sortString;
	}


	// ENH874 - rewrite to support audit paging
	public StringBuffer getAuditDataForView(String sortString) throws Exception {

		StringBuffer result = new StringBuffer();
		
		AuditTableFilter filter = (AuditTableFilter) getWIPFilter();

		WIPRows rows = null;

		try {

			if ( filter.getPagingMode() == null ) {
			    int rowCount = WIPRows.getAuditRowCount(filter,"");
			    filter.setPageNumber(1);
			    int numPages = 1;
			    if ( filter.getPagingSize() > 0 ) {
			    	numPages = rowCount / filter.getPagingSize();
			    	if ( (rowCount % filter.getPagingSize()) != 0 )
			    		numPages++;
			    }
			    filter.setNumPages(numPages);
			    filter.setNumRows(rowCount);
			}

			// rows = new WIPRows(filter, getSortOrder(sortString), false);
			rows = new WIPRows(filter, sortString, false);

			if (rows.size() == 0)
				throw new InfoException("No audit data matching specified filter.");
				
			addPagingStream(result, filter, rows);
			result.append(getStringBufferFromWIPRows(rows));
		} catch (Exception ex) {
			writeToErrorLog("Error in getAuditDataForView()", ex);
			throw ex;
		} finally {
			WIPRows.destroy(rows);
		}

		return result;
	}

	// ENH874 - put timestamp first
	private StringBuffer getStringBufferFromWIPRows(WIPRows rows)
	        throws Exception {

		AuditRow row = null;
		StringBuffer buffer = new StringBuffer(100000);

		for (int i = 0; i < rows.size(); i++) {
			row = (AuditRow) rows.get(i);
			buffer.append(formatDate(row.getTimestamp()) + "\t");
			buffer.append(row.getProjectName() + "\t");
			buffer.append(row.getPackageId() + "\t");
			buffer.append(row.getDdlName() + "\t");
			String operation = formatOperation(row.getOperation());
			buffer.append(operation + "\t");
			buffer.append(row.getSubsetName() + "\t");
			buffer.append(row.getPromoteUserId() + "\t");
			buffer.append(row.getChangeUserId() + "\t");
			buffer.append(row.getCompanyCode() + "\t");
			buffer.append(row.getProductPrefix() + "\t");

			if (!operation.equals("ADD")) {
				// SPR-PH1-1450-Using row.getOldConcatKey().trim() in place of
				// row.getOldData.
				if ((row.getOldConcatKey().trim().length()) != 0) {
					buffer.append(UtilMethods.getAuditDataWithDelims(row,
							row.getKeyAndDataConcatenated(false), true));
				}
				// else will never be called SPR-PH1-1450- It will always have
				// oldConcatKey
				// else {
				// buffer.append(row.getOldData());
				// }
			} else {
				buffer.append("");
			}
			buffer.append("NEW_DATA$\t");
			if (!operation.equals("DELETE")) {
				// SPR-PH1-1450-Using row.getNewConcatKey().trim() because for
				// fields which are not key fields
				// as defined in Database will be stored in NewConcatKey.So it
				// was earlier failing for
				// condition for Tables like TW65X which has key fields only
				if ((row.getNewConcatKey().trim().length()) != 0) {
					buffer.append(UtilMethods.getAuditDataWithDelims(row, 
							row.getKeyAndDataConcatenated(true), true)); // tab already added at
					// the end while
					// returning
				}
				// else will never be called SPR-PH1-1450- It will always have
				// NewConcatKey
				// else {
				// buffer.append(row.getNewData());
				// }
			} else {
				buffer.append("");
			}
			buffer.append("META_DATA$\t");
			buffer.append(getTableMetaData(row));
			buffer.append("\n");
		}
		return buffer;
	}

	// ENH874 - put timestamp first
	// ENH961 - add old and new images depending on operation
	private StringBuffer getStringBufferFromWIPVector(WIPRows rows)
	        throws Exception {

		CommonWIPRow row = null;
		StringBuffer buffer = new StringBuffer(100000);

		ArrayList errorMessages = getErrorMessages(rows, getWIPFilter()
		        .getEnvironment());

		for (int i = 0; i < rows.size(); i++) {
			row = (rows.get(i)).transformToCommon();
			buffer.append(formatDate(row.getTimestamp()) + "\t");
			buffer.append(row.getProjectName() + "\t");
			buffer.append(row.getPackageId() + "\t");
			buffer.append(row.getDdlName() + "\t");
			buffer.append(formatOperation(row.getOperation()) + "\t");
			buffer.append(row.getSubsetName() + "\t");
			buffer.append(row.getChangeUserId() + "\t");
			buffer.append(row.getPromoteUserId() + "\t");
			buffer.append(row.getCompanyCode() + "\t");
			buffer.append(row.getProductPrefix() + "\t");
			String operation = formatOperation(row.getOperation());
			if (!operation.equals("ADD")) {
				if ((row.getOldConcatKey().trim().length()) != 0) {
					buffer.append(UtilMethods.getAuditDataWithDelims(row,
							row.getKeyAndDataConcatenated(false), true));
				}
			} else {
				buffer.append("");
			}
			buffer.append("NEW_DATA$\t");
			if (!operation.equals("DELETE")) {
				if ((row.getNewConcatKey().trim().length()) != 0) {
					buffer.append(UtilMethods.getAuditDataWithDelims(row,
							row.getKeyAndDataConcatenated(true), true));
				}
			} else {
				buffer.append("");
			}
			buffer.append("META_DATA$\t");
			buffer.append(getTableMetaData(row));
			buffer.append("ERROR_DATA$\t");
			buffer.append(errorMessages.get(i));
			buffer.append("\n");
		}

		return buffer;
	}

	public static ArrayList<String> getErrorMessages(WIPRows rows, String env)
	        throws Exception {
		ArrayList<String> dbSeq = new ArrayList<String>();
		for (int i = 0; i < rows.size(); i++) {
			WIPRow row = rows.get(i);
			dbSeq.add(row.getDbSequence() + "");
		}

		Environment environment = EnvironmentManager.getInstance().getEnvironment(env);
		ArrayList<String> list = new ArrayList<String>();

		StringBuffer sb = new StringBuffer();
		sb.append("SELECT ERROR_NUMBER_TEXT FROM ");
		sb.append(environment.getApplSchema()).append(".ERROR ");
		sb.append("WHERE ENVIRONMENT = '" + env + "' AND ");
		sb.append(" ERROR_SEQUENCE IN ( ");

		for (int i = 0; i < dbSeq.size(); i++) {
			if (i != (dbSeq.size() - 1))
				sb.append(" '" + dbSeq.get(i) + "' , ");
			else
				sb.append(" '" + dbSeq.get(i) + "' ");
		}
		sb.append(" ) ");

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {
			conn = DBConnMgr.getInstance()
			        .getConnection(env,DBConnMgr.APPL);
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sb.toString());
			while (rs.next())
				list.add(rs.getString(1));

		} catch (Exception e) {
			throw e;
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}

		return list;
	}

	private String getTableMetaData(WIPRow row) throws Exception {

		String tableInfo = null;
		String tableId = (row.getTableId()).trim();

		if (metaDataHash == null) {
			metaDataHash = new Hashtable<String, String>();
		}

		Object temp = metaDataHash.get(tableId);

		if (temp != null) {
			tableInfo = (String) temp;
		}

		if ((tableInfo == null) && !tableId.equals("")) {
			tableInfo = UtilMethods.getTableMetaData(getWIPFilter()
			        .getEnvironment(), tableId, 0, row.getProductPrefix());
			metaDataHash.put(tableId, tableInfo);
		}
		return parseTableInfoForMetaData(tableInfo);
	}

	private String parseTableInfoForMetaData(String tableInfo) {

		StringBuffer actualMetaData = new StringBuffer();

		if (tableInfo != null) {
			StringTokenizer tokenizer = new StringTokenizer(tableInfo
			        .toString(), "\n");
			int tokenCount = tokenizer.countTokens();

			for (int i = 0; i < tokenCount; i++) {
				StringTokenizer rowTokenizer = new StringTokenizer(tokenizer
				        .nextToken(), "\t");

				rowTokenizer.nextToken();
				actualMetaData.append(rowTokenizer.nextToken() + "\t");
			}
		}

		return actualMetaData.toString();
	}

	/**
	 * Method getErrorDataForView
	 * 
	 * @param sortOrder
	 * @return
	 */

	public StringBuffer getErrorDataForView(String sortOrder) throws Exception {

		StringBuffer _filteredRows = new StringBuffer();

		WIPTableFilter wipFilter = getWIPFilter();
		wipFilter.setWithErrors(true);
		WIPRows rows = new WIPRows(wipFilter, getSortOrder(sortOrder), false);

		if (rows != null) {
			_filteredRows = getStringBufferFromWIPVector(rows);
		}
		WIPRows.destroy(rows);
		return _filteredRows;
	}

	private String formatDate(String date) {

		String formattedDate = date;

		try {
			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

			df.setLenient(false);
			java.util.Date dt = df.parse(date);

			SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy hh:mm aaa");

			formattedDate = sdf.format(dt);
		} catch (Exception ex) {
			// IGNORE EXCEPTION
			formattedDate = date;
			writeToErrorLog("formatDate", ex);
		}
		return formattedDate;
	}

	private String formatOperation(String operation) {

		String formattedOperation = operation;

		operation = operation.trim();
		if (operation.equalsIgnoreCase("UPDATE")) {
			formattedOperation = "CHANGE";
		} else if (operation.equalsIgnoreCase("DELETE")) {
			formattedOperation = "DELETE";
		} else if (operation.equalsIgnoreCase("INSERT")) {
			formattedOperation = "ADD";
		}

		return formattedOperation;
	}

	/**
	 * ENH874 - Adds paging related information to client data stream.
	 * 
	 * @param stream
	 * @param filter
	 * @param wipRows
	 */
	private void addPagingStream(StringBuffer stream,
	        AuditTableFilter filter, WIPRows wipRows) throws Exception {

		boolean nextInd = wipRows.isNextInd();
		boolean prevInd = wipRows.isPrevInd();

		String firstKey = getAuditRowKey(filter, (AuditRow) wipRows.get(0));
		String lastKey = getAuditRowKey(filter, (AuditRow) wipRows.get(wipRows.size() - 1));

		//stream.append(filter.getPagingMode()).append(Constants.STAB);
		stream.append(firstKey).append(Constants.STAB);
		stream.append(lastKey).append(Constants.STAB);

		if (nextInd)
			stream.append(Constants.PAGING_NEXT);
		else
			stream.append(Constants.PAGING_NO_NEXT);
		stream.append(Constants.STAB);

		if (prevInd)
			stream.append(Constants.PAGING_PREV);
		else
			stream.append(Constants.PAGING_NO_PREV);
		stream.append(Constants.STAB);

		stream.append(filter.getPageNumber()).append(Constants.STAB);		
		stream.append(filter.getNumPages()).append(Constants.STAB);
		stream.append(filter.getNumRows());
		
		stream.append(Constants.EOL);

	}

	// ENH874 - get paging key from audit row
	private String getAuditRowKey(AuditTableFilter filter, AuditRow row) throws Exception {
		StringBuffer key = new StringBuffer();
		
		if ( row != null ) {
			String[] columnNames = filter.getSortColumns();
	
			for (int i=0; i < columnNames.length; i++) {
				String methodName = getGetMethodNameFromColumnName(columnNames[i]);
				String keyPiece = null;
			
					keyPiece = (String) row.getClass().getMethod(methodName,(Class[]) null).invoke(row,(Object[]) null);
					key.append(keyPiece);
					if ( i < columnNames.length-1 )
						key.append(Constants.SPIPE);
			
			}
		}
		
		return key.toString();
	}
	
	// ENH874 - translate column name to get method name.
	private String getGetMethodNameFromColumnName(String columnName) {
		// Some get methods don't follow the convention
		if ( columnName.equals("TIME_STAMP") )
			return "getTimestamp";
		if ( columnName.equalsIgnoreCase("ddlname") )
			return "getDdlName";
		
		StringBuffer methodName = new StringBuffer();
		methodName.append("get");
		boolean upper = true;
		for (int i=0; i < columnName.length(); i++) {
			char c = columnName.charAt(i);
			if ( c == '_' ) {
				upper = true;
			} else {
				if ( upper )
					methodName.append(String.valueOf(c).toUpperCase());
				else
					methodName.append(String.valueOf(c).toLowerCase());
				upper = false;
			}
		}
		return methodName.toString();
	}
}
