/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io.pointermaintenance;

import java.lang.reflect.Method;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import java.util.Vector;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.common.util.WIPProperties;

import com.csc.fsg.life.pw.web.actions.rcm.beans.RCMStatistics;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.TransactionAssistent;
import com.csc.fsg.life.pw.web.controller.PWTask;

/* Modifications: T0091, T0094, ENH961, ENH959 */

// SPR 6442 - rewrite to handle large subsets (don't use getMergedViewForSubset)
// ENH961 - rewrite to use PWTask
// ENH959 - keep statistics
// ENH961 - throw InfoException

/**
 * Class RenameSubsetAssistent
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RenameSubsetAssistent {
	private static Log _log = PWServerLogManager.getLog(RenameSubsetAssistent.class
	        .getPackage().getName());

	private static final int packetSize = 32000;

	private Environment environment;

	private String companyCode;

	private String userId;

	private String projectName;

	private String tableId;

	private String productPrefix;

	private String oldSubsetName;

	private String newSubsetName;

	private static final int INSERT_INTO_WIP = 1;

	private WIPRows wipRows = new WIPRows();

	private TableDescriptor productPrefixChecker;

	private ArrayList mergedViewForSubset;

	private Hashtable<String, Vector<PointerColInfo>> pointerInfoHash = new Hashtable<String, Vector<PointerColInfo>>();

	private PlanPointerManager ppm;

	private boolean isParent = false;

	private Connection wipConn = null;
	
	private int totalRows = 0;
	private int rowsProcessed = 0;
	private PWTask task = null;
	
	// ENH959 - keep statistics
	RenameSubsetStatistics stats = new RenameSubsetStatistics();

	public RenameSubsetAssistent(Environment environment, String cmpnyCode, String usrId,
	        String prjtName) {

		this.environment = environment;
		companyCode = cmpnyCode;
		userId = usrId;
		projectName = prjtName;
	}
	
	private boolean isSubsetAlreadyExists(String tableId, String companyCode,
	        String productPrefix, String tableSubset) throws Exception {
		
		TableRowCounter trc = new TableRowCounter(environment);

		// TT wma SPR 6579 - use trc.subsetExists
		return trc.subsetExists(wipConn, tableId, companyCode, productPrefix,
		        tableSubset, null);
	}

	/**
	 * Method renameSubset
	 * 
	 * @param tblId
	 * @param prdPrefix
	 * @param oldSbtName
	 * @param newSbtName
	 * @throws Exception
	 */

	public void renameSubset(String tblId, String prdPrefix, String oldSbtName,
	        String newSbtName, PWTask task) throws Exception {

		tableId = tblId;
		productPrefix = prdPrefix;
		oldSubsetName = oldSbtName;
		newSubsetName = newSbtName;
		this.task = task;
		TransactionAssistent ta = null;
		try {
			_log.info("User " + userId + " is renaming subset <"
					+ environment.getId() + "|" + companyCode + "|" + productPrefix
					+ "|" + tableId + "|" + oldSubsetName + "> to " + newSubsetName
					+ ", project=" + projectName);
			
			wipConn = DBConnMgr.getInstance().getConnection(environment.getId(), DBConnMgr.APPL);
			//wipConn.setAutoCommit(false);
			ta = new TransactionAssistent(environment.getId(), projectName, wipConn);

			task.setStatus(1, "Checking subset name");
			if (isSubsetAlreadyExists(tableId, companyCode, productPrefix,
			        newSubsetName)) {
				throw new InfoException( newSubsetName.trim()
				        + " subset already exists. Please enter a unique subset name.");
			}
			
			PlanCriteriaTO planOld = new PlanCriteriaTO();
			planOld.setEnvironment(environment.getId());
			planOld.setCompanyCode(companyCode);
			planOld.setProjectName(projectName);
			planOld.setUserName(userId);
			planOld.setTablePtrId(tableId);
			planOld.setTablePtrSubset(oldSubsetName);
			planOld.setProductPrefix(productPrefix);
	
			task.setStatus(2, "Counting rows");
			totalRows = countRows(planOld);

			TableDescriptor tdesc = environment.getTableDescMgr().getTableDescriptor(tableId);
	
			Set<String> wipKeys = handleWipRows(planOld);
			handleSourceRows(planOld, tdesc, wipKeys);
			
			// save new subset to WIP before doing PPM
			wipRows.saveToWIPAsBatch(wipConn);
			wipRows.clear();
			
			ppm = new PlanPointerManager();
			parentPointerHandling(tableId, productPrefix, oldSubsetName,
			        newSubsetName);
			ppm.renameSubset(environment.getId(),
					companyCode, productPrefix, tableId,
			        oldSubsetName, newSubsetName, projectName, userId, stats);
			if ( stats.planRowsUpdated > 0 || stats.planRowsInserted > 0 )
				task.setStatus(95, "Updating T000X Plan Table");
			else
				task.setStatus(95, "Updating parent table");
			
			if ( wipRows.size() > 0 )
			wipRows.saveToWIPAsBatch(wipConn);
		} catch ( Exception ex ) {
			if ( wipConn != null ) {
				//wipConn.rollback();
				if (ta!=null)
					ta.rollbackTransaction();
			}
			throw ex;
		} finally {
			if ( wipConn != null ) {
				//wipConn.commit();
				if (ta!=null)
					ta.commitTransaction();
			}
			DBConnMgr.getInstance().releaseConnection(wipConn);
		}
	}
	
	private int countRows(PlanCriteriaTO planOld) throws Exception {
		Connection brConn = null;
		Statement stmt = null;
		ResultSet rs = null;
		int count = 0;
		try{
			String sql = MergedDataAssistent.getSourceSQL(planOld, true);
			brConn= DBConnMgr.getInstance().getConnection(planOld.getEnvironment(), DBConnMgr.BUSINESS_RULES);
			stmt = brConn.createStatement();
			rs = stmt.executeQuery(sql);
			if ( rs.next() )
				count += rs.getInt(1);
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);

			sql = MergedDataAssistent.getWipSQL(planOld, true);
			stmt = wipConn.createStatement();
			rs = stmt.executeQuery(sql);
			if ( rs.next() )
				count += rs.getInt(1);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(brConn);
		}
		return count;
	}
	
	// SPR 6442
	private void handleSourceRows(PlanCriteriaTO planOld, TableDescriptor tdesc, Set<String> wipKeys) throws Exception {
	
		Connection brConn = null;
		Statement stmt = null;
		ResultSet rs =null;
		
		try{
			String sql = MergedDataAssistent.getSourceSQL(planOld);
						
			brConn= DBConnMgr.getInstance().getConnection(planOld.getEnvironment(), DBConnMgr.BUSINESS_RULES);
			stmt = brConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			Vector<ColumnDescriptor> columnDescriptors = tdesc.getColumnDescriptors();
			
			int rowCount = 0;
			while (rs.next())
			{
				Row row = tdesc.getNewRowObject();
				row.setTableDescriptor(tdesc);
				row.setEnvId(planOld.getEnvironment());
				
				for (int i = 0; i < columnDescriptors.size(); i++) {
					ColumnDescriptor cd = columnDescriptors.get(i);
					cd.hydrateFrom(rs, row, planOld.getEnvironment());
				}
				
				rowsProcessed++;
				if ( (rowsProcessed % 1000) == 0 )
					setStatus();
				
				String sourceKey = row.getEBCDICKey(false);
				if (wipKeys.contains(sourceKey)){
					_log.debug("Skipping the src row  "+sourceKey+" as it was found in the WIP");
					continue;
				}
				
				convertRowToWipRow(row, row, INSERT_INTO_WIP,
				        Constants.UPDATE_OPERATION, null, tableId);
				stats.totalInserted++;
			}
			if ( rowsProcessed > 0 && (rowsProcessed % 1000) != 0 )
				setStatus();
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(brConn);
		}
		
	}
	
	// SPR 6442
	private Set<String> handleWipRows(PlanCriteriaTO planOld) throws Exception {
		
		Set<String> wipKeys = new HashSet<String>();
		Statement stmt = null;
		ResultSet rs =null;
		Row rowObject = null;
		try {
			String sql = MergedDataAssistent.getWipSQL(planOld);
			
			// TT wmA SPR 6626 - use class wipConn
			stmt = wipConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			
			while (rs.next()) {
				CommonWIPRow wipRow = (CommonWIPRow) WIPRowFactory.createCommonWIPRow(rs, WIPProperties.getInstance());
				wipKeys.add(wipRow.getEbcdicKey(false));
				
				if (wipRow.isDeleted())
					continue;
				
				// update wip row is delete followed by insert
				wipRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
				wipRow.setAttrMask("0");
				wipRow.setProjectName(planOld.getProjectName());
				wipRow.setChangeUserId(planOld.getUserName());
				wipRows.add(wipRow);

				// insert
				rowObject = (new RowManager(planOld.getEnvironment())).getBlankRow(planOld.getTablePtrId());
				rowObject.setColumns(wipRow.getKeyAndDataConcatenated(true));
				convertRowToWipRow(rowObject, rowObject, INSERT_INTO_WIP, wipRow.getOperation(),
						wipRow, tableId);
				
				rowsProcessed++;
				if ( (rowsProcessed % 100) == 0 )
					setStatus();
				stats.totalUpdated++;
			}			
			if ( rowsProcessed > 0 && (rowsProcessed % 100) != 0 )
				setStatus();
		}finally{
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		return wipKeys;
	}
	
	// SPR 6442
	private void handleParentSourceRows(PlanCriteriaTO planOld, String oldSubset, String newSubset, TableDescriptor tdesc, Set<String> wipKeys) throws Exception {
	
		Connection brConn = null;
		Statement stmt = null;
		ResultSet rs =null;
		
		try{
			String sql = MergedDataAssistent.getSourceSQL(planOld);
						
			brConn= DBConnMgr.getInstance().getConnection(planOld.getEnvironment(), DBConnMgr.BUSINESS_RULES);
			stmt = brConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			Vector<ColumnDescriptor> columnDescriptors = tdesc.getColumnDescriptors();
			
			Vector<PointerColInfo> vect = null;
			while (rs.next())
			{
				Row row = tdesc.getNewRowObject();
				row.setTableDescriptor(tdesc);
				row.setEnvId(planOld.getEnvironment());
				
				Row oldRow = tdesc.getNewRowObject();
				oldRow.setTableDescriptor(tdesc);
				oldRow.setEnvId(planOld.getEnvironment());
				
				for (int i = 0; i < columnDescriptors.size(); i++) {
					ColumnDescriptor cd = columnDescriptors.get(i);
					cd.hydrateFrom(rs, row, planOld.getEnvironment());
					cd.hydrateFrom(rs, oldRow, planOld.getEnvironment());
				}
				
				String sourceKey = row.getEBCDICKey(false);
				if (wipKeys.contains(sourceKey)){
					_log.debug("Skipping the src row  "+sourceKey+" as it was found in the WIP");
					continue;
				}
				
				if (pointerInfoHash.containsKey(row.getTableId().trim()
				        + "~" + productPrefix)) {
					vect = pointerInfoHash.get(row.getTableId()
					        .trim()
					        + "~" + productPrefix);
				} else {
					vect = getPointerColVector(row.getTableId(),
					        productPrefix);
					pointerInfoHash.put(row.getTableId().trim() + "~"
					        + productPrefix, vect);
				}
				if ((row != null) && (vect.size() > 0)) {
					ChangeSubsetInfo(row, oldRow, vect, oldSubset, newSubset,
					        row.getTableId(), null);
				}
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(brConn);
		}
		
	}
	
	// SPR 6442
	private Set<String> handleParentWipRows(PlanCriteriaTO planOld, String oldSubset, String newSubset) throws Exception {
		
		Set<String> wipKeys = new HashSet<String>();
		Connection wipConn = null;
		Statement stmt = null;
		ResultSet rs =null;
		Row row = null;
		Row oldRow = null;
		try {
			String sql = MergedDataAssistent.getWipSQL(planOld);
			
			wipConn = DBConnMgr.getInstance().getConnection(planOld.getEnvironment(), DBConnMgr.APPL);
			stmt = wipConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			
			Vector<PointerColInfo> vect = null;
			while (rs.next()) {
				CommonWIPRow wipRow = (CommonWIPRow) WIPRowFactory.createCommonWIPRow(rs, WIPProperties.getInstance());
				wipKeys.add(wipRow.getEbcdicKey(false));
				
				if (wipRow.isDeleted())
					continue;
				
				row = (new RowManager(environment.getId())).getBlankRow(wipRow.getTableId());
				row.setColumns(wipRow.getKeyAndDataConcatenated(true));

				oldRow = (new RowManager(environment.getId())).getBlankRow(wipRow.getTableId());
				oldRow.setColumns(wipRow.getKeyAndDataConcatenated(true));

				if (pointerInfoHash.containsKey(row.getTableId().trim()
				        + "~" + productPrefix)) {
					vect = pointerInfoHash.get(row.getTableId().trim()
					        + "~" + productPrefix);
				} else {
					vect = getPointerColVector(row.getTableId(),
					        productPrefix);
					pointerInfoHash.put(row.getTableId().trim() + "~"
					        + productPrefix, vect);
				}
				if ((row != null) && (vect.size() > 0)) {
					ChangeSubsetInfo(row, oldRow, vect, oldSubset, newSubset,
					        row.getTableId(), wipRow);
				}
			}					
		}finally{
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(wipConn);
		}
		return wipKeys;
	}

	/**
	 * Method parentPointerHandling
	 * 
	 * @param tableId
	 * @param prdPrefix
	 * @param oldSubset
	 * @param newSubset
	 * @throws Exception
	 */

	public void parentPointerHandling(String tableId, String prdPrefix,
	        String oldSubset, String newSubset) throws Exception {

		ArrayList<ParentTableSubsets> parents = ppm.findParentTables(environment.getId(), companyCode,
		        productPrefix, tableId, oldSubset);

		if (parents == null) {
			return;
		}
		
		PlanCriteriaTO planOld = new PlanCriteriaTO();
		planOld.setEnvironment(environment.getId());
		planOld.setCompanyCode(companyCode);
		planOld.setProjectName(projectName);
		planOld.setUserName(userId);
		planOld.setProductPrefix(prdPrefix);

		ParentTableSubsets ptss;
		List<String> subsetsVector = new ArrayList<String>();

		for (int i = 0; i < parents.size(); i++) {
			ptss = parents.get(i);
			subsetsVector = ptss.getSubsetVector();

			for (int j = 0; j < subsetsVector.size(); j++) {				
				planOld.setTablePtrId(ptss.getTableId());
				planOld.setTablePtrSubset(subsetsVector.get(j));
				
				TableDescriptor tdesc = environment.getTableDescMgr().getTableDescriptor(ptss.getTableId());
				stats.parentTables.add(tdesc.getTableName());
				
				Set<String> wipKeys = handleParentWipRows(planOld, oldSubset, newSubset);
				handleParentSourceRows(planOld, oldSubset, newSubset, tdesc, wipKeys);
			}
		}
		
	}

	// SPR 2371 - PGS

	/**
	 * Method ChangeSubsetInfo
	 * 
	 * @param rowObject
	 * @param pointerInfoVect
	 * @param oldSbt
	 * @param newSbt
	 * @param changeOnTblId
	 * @param wipRdh
	 * @throws Exception
	 */

	private void ChangeSubsetInfo(Row rowObject, Row oldRow,
			Vector<PointerColInfo> pointerInfoVect,
	        String oldSbt, String newSbt, String changeOnTblId,
	        CommonWIPRow wipRdh) throws Exception {

		Iterator<PointerColInfo> ite = pointerInfoVect.iterator();
		PointerColInfo pointerColInfo;
		Method getMethod = null, setMethod = null;
		Object args[] = new Object[0];
		Object args1[] = new Object[1];

		Object valueReturned = null;
		boolean changeMade = false;
		String targetOperation = Constants.UPDATE_OPERATION;

		while (ite.hasNext()) {
			pointerColInfo = ite.next();

			getMethod = pointerColInfo.getGetterMethod();
			setMethod = pointerColInfo.getSetterMethod();
			valueReturned = getMethod.invoke(rowObject, args);
			if (valueReturned.toString().trim().equals(oldSbt.trim())) {
				args1[0] = newSbt;
				changeMade = true;
				setMethod.invoke(rowObject, args1);
				valueReturned = getMethod.invoke(rowObject, args);
			}
		}
		// SPR 2371 - PGS
		if ((wipRdh != null) && changeMade) {
			targetOperation = wipRdh.getOperation();
			wipRdh.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
			wipRdh.setAttrMask("0");
			wipRdh.setProjectName(projectName);
			wipRdh.setChangeUserId(userId);
			wipRows.add(wipRdh);
			//wipRdh = null;

		}
		if (changeMade) {
			isParent = true;
			// convertRowToWipRow(rowObject, INSERT_INTO_WIP, false,
			// changeOnTblId);
			convertRowToWipRow(rowObject, oldRow, INSERT_INTO_WIP, targetOperation,
			        wipRdh, changeOnTblId);
			isParent = false;
			if ( wipRdh != null )
				stats.parentRowsUpdated++;
			else
				stats.parentRowsInserted++;
		}
	}

	/**
	 * Method getDDLName
	 * 
	 * @param tableId
	 * @return
	 */

	public String getDDLName(String tableId) {
		TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(tableId);
		return td.getDDLName();
	}

	public void convertRowToWipRow(Row tableRow, Row oldRow, int wipOperation,
	        String targetOperation, WIPRow tWIPRow, String tableIdOnProcess)
	        throws Exception {

		switch (wipOperation) {

			case INSERT_INTO_WIP:

				CommonWIPRow cWipRow = (CommonWIPRow) WIPRowFactory
				        .createWIPRowOfType(Constants.COMMON_WIP);
				cWipRow.setAttrMask("0");
				cWipRow.setEnvironment(environment.getId());
				cWipRow.setCompanyCode(companyCode);
				cWipRow.setDdlName(getDDLName(tableIdOnProcess));
				cWipRow.setTableId(tableIdOnProcess);
				cWipRow.setProjectName(projectName);
				cWipRow.setChangeUserId(userId.toUpperCase());
				cWipRow.setOperation(targetOperation);
				cWipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);

				productPrefixChecker = tableRow.getTableDescriptor();
				if (productPrefixChecker.hasProductPrefix())
					cWipRow.setProductPrefix(productPrefix);
				else
					cWipRow.setProductPrefix("N");

				if (tWIPRow != null) {
					cWipRow.setOldConcatKey(tWIPRow.getOldConcatKey());
					cWipRow.setOldData(tWIPRow.getOldData());
				} else {
					cWipRow.setOldConcatKey(oldRow.buildKey());
					cWipRow.setOldData(oldRow.buildData());
				}

				if (!isParent) {
					tableRow.setTableSubset(newSubsetName);
				}

				cWipRow.setSubsetName(tableRow.getTableSubset());
				cWipRow.setNewData(tableRow.buildData());
				cWipRow.setNewConcatKey(tableRow.buildKey());

				wipRows.add(cWipRow);
				if ( wipRows.size() > packetSize ) {
					wipRows.saveToWIPAsBatch(wipConn);
					wipRows.clear();
				}

				break;
		}
	}

	/**
	 * Method getPointerColVector
	 * 
	 * @param tblID
	 * @param prdPrefix
	 * @return
	 * @throws Exception
	 */

	public Vector<PointerColInfo> getPointerColVector(String tblID, String prdPrefix)
	        throws Exception {

		Vector<PointerColInfo> pointerVector = new Vector<PointerColInfo>();
		TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(tblID);
		Vector<ColumnDescriptor> colDescVect = td.getColumnDescriptors();
		boolean isPointerColumn = false;
		ColumnDescriptor cDesc = null;

		PointerColInfo pointerColInfo;

		
			for (int i = 0; i < colDescVect.size(); i++) {
				cDesc = colDescVect.elementAt(i);
				isPointerColumn = checkIfPointerColumn(
				        colDescVect.elementAt(i), td
				                .getDDLName(), prdPrefix);

				if (isPointerColumn) {
					pointerColInfo = new PointerColInfo();
					pointerColInfo.setDbColName(cDesc.getDbColumnName());
					pointerColInfo.setGetterMethod(cDesc.getGetterMethod());
					pointerColInfo.setSetterMethod(cDesc.getSetterMethod());
					pointerVector.addElement(pointerColInfo);
				} else {

				}

			}

		return pointerVector;

	}

	private boolean checkIfPointerColumn(ColumnDescriptor colDesc,
	        String tableId, String productPrefix) throws Exception {

		boolean isPointerColumn = false;

		if (!(colDesc.isKey())) {
			String[] tableIds = new String[2];
			try {

				tableIds = colDesc.getMetaData().getTableIdNVariation(
				        productPrefix);

			} catch (Exception ex) {
				throw WrapperException.wrap(ex);
			}

			String tableIdx = tableIds[0];

			if ((tableIdx != null) && !(tableIdx.equals(Constants.NOKEY))
			        && this.tableId.trim().equalsIgnoreCase(tableIdx.trim())) {
				isPointerColumn = true;
			}
		}
		return isPointerColumn;
	}
	
	private void setStatus() {
		int percentDone = 5 + (int)((float)rowsProcessed / (float)totalRows * 85.0);
		if ( percentDone > task.getTaskBean().getPercentDone() ) {
			String status = "Processed " + rowsProcessed + " of " + totalRows + " row(s)";
			task.setStatus(percentDone, status);
		}
	}
	
	public RenameSubsetStatistics getStatistics() {
		return stats;
	}
}

/**
 * Class PointerColInfo
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

class PointerColInfo {

	private String db_Col_Name = "";

	private Method getterMethod;

	private Method setterMethod;

	/**
	 * Method setDbColName
	 * 
	 * @param dbColName
	 */

	public void setDbColName(String dbColName) {
		db_Col_Name = dbColName;
	}

	/**
	 * Method setGetterMethod
	 * 
	 * @param gMethod
	 */

	public void setGetterMethod(Method gMethod) {
		getterMethod = gMethod;
	}

	/**
	 * Method setSetterMethod
	 * 
	 * @param sMethod
	 */

	public void setSetterMethod(Method sMethod) {
		setterMethod = sMethod;
	}

	/**
	 * Method getDbColName
	 * 
	 * @return
	 */

	public String getDbColName() {
		return db_Col_Name;
	}

	/**
	 * Method getGetterMethod
	 * 
	 * @return
	 */

	public Method getGetterMethod() {
		return getterMethod;
	}

	/**
	 * Method getSetterMethod
	 * 
	 * @return
	 */

	public Method getSetterMethod() {
		return setterMethod;
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {

		return db_Col_Name + "###" + getterMethod.toString() + "###"
		        + setterMethod.toString();
	}
	
	
	
}
