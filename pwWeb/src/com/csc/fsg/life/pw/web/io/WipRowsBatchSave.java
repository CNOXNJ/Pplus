
package com.csc.fsg.life.pw.web.io;

import java.sql.*;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091, ENH961 , CCCV-E768*/
// ENH961 - throw InfoException

public class WipRowsBatchSave {

	private static Log _log = PWServerLogManager.getLog(WipRowsBatchSave.class
			.getPackage().getName());
	
	private static final int COMMON = 1;
	private static final int PLAN = 2;
	private static final int INDEX = 3;
	private WIPRows wipRows = null;
	
	public void saveToWIPAsBatch(WIPRows wipRows) throws Exception {
		Connection connection = null;
		try {
	
			String envId = (wipRows.get(0)).getEnvironment();
			connection = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.APPL);
			connection.setAutoCommit(false);
			saveToWIPAsBatch(wipRows,connection);
			connection.commit();
			_log.debug("Committed Changes");
		}catch (Exception e) {
			if ( connection != null ) {
				connection.rollback();
				_log.debug("Rolled Back the changes");
			}
			throw WrapperException.wrap(e);
		}finally{
			DBConnMgr.getInstance().releaseConnection(connection);
		}
	}
		
	public void saveToWIPAsBatch(WIPRows wipRows,Connection connection)	throws Exception {
		
		int size = wipRows.size();
		if (size == 0) 
			throw new InfoException("No rows to save");
		
		_log.info("saveToWIPAsBatch: saving " + size + " rows");
		
		this.wipRows = wipRows;
		List<WIPRow> planRows = new ArrayList<WIPRow>();
		List<WIPRow> indexRows = new ArrayList<WIPRow>();
		List<WIPRow> commonRows = new ArrayList<WIPRow>();
			
		String envId = (wipRows.get(0)).getEnvironment();
		Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
		
		for (int i = 0; i < size; i++){
			WIPRow wipRow = wipRows.get(i);
			String prjName = wipRow.getProjectName().toUpperCase();
			wipRow.setProjectName(prjName);
			
			if (wipRow.getProjectName().trim().length() == 0) 
				throw new WIPRowsException("Blank Project");
				
			if (wipRow.getProductPrefix().equalsIgnoreCase("N")) 
				wipRow.setProductPrefix(getProductPrefix(wipRow.getDdlName()));
				
			if (wipRow instanceof PlanWIPRow) 
				planRows.add(wipRow);
			else if (wipRow instanceof IndexWIPRow) 
				indexRows.add(wipRow);
			else if (wipRow instanceof CommonWIPRow)
				commonRows.add(wipRow);
		}
				
			_log.debug("Common WIP Rows " + commonRows.size());
			_log.debug("Plan WIP Rows " + planRows.size());
			_log.debug("Index WIP Rows " + indexRows.size());
			
			commonRowsBatch(commonRows,connection,env);
			if (!env.isCompDesigner()){
				planRowsBatch(planRows,connection,env);
				indexRowsBatch(indexRows,connection,env);
			}
	}
	
	
	
	private void commonRowsBatch(List<WIPRow> commonRows, Connection connection,Environment env) throws Exception
	{
		List<WIPRow> inserts = new ArrayList<WIPRow>();
		List<WIPRow> updates = new ArrayList<WIPRow>();
		List<WIPRow> deletes = new ArrayList<WIPRow>();
		
		for (int i = 0; i < commonRows.size(); i++)
		{			
			CommonWIPRow commonWipRow = (CommonWIPRow) commonRows.get(i);
			int attr_mask = commonWipRow.getWipActionAttrMask();
			if ((attr_mask & Constants.TABLE_ATTR_INSERT) != 0) {
				inserts.add(commonWipRow);
			} else if ((attr_mask & Constants.TABLE_ATTR_UPDATE) != 0) {
				updates.add(commonWipRow);
			} else if ((attr_mask & Constants.TABLE_ATTR_DELETE) != 0) {
				deletes.add(commonWipRow);
			} 
		}
		
		_log.debug("Common WIP inserts " + inserts.size());
		_log.debug("Common WIP updates " + updates.size());
		_log.debug("Common WIP deletes " + deletes.size());
		
		performDeletes(connection,deletes, COMMON,env);
		performUpdates(connection,updates,COMMON,env);
		performInserts(connection,inserts, COMMON,env);
	}
			
	private void planRowsBatch(List<WIPRow> planRows, Connection connection,Environment env) throws Exception
	{
		List<WIPRow> inserts = new ArrayList<WIPRow>();
		List<WIPRow> updates = new ArrayList<WIPRow>();
		List<WIPRow> deletes = new ArrayList<WIPRow>();
		
		for (int i = 0; i < planRows.size(); i++)
		{
			PlanWIPRow planWipRow = (PlanWIPRow) planRows.get(i);
			int attr_mask = planWipRow.getWipActionAttrMask();
			
			if ((attr_mask & Constants.TABLE_ATTR_INSERT) != 0) 
				inserts.add(planWipRow);
			else if ((attr_mask & Constants.TABLE_ATTR_UPDATE) != 0) 
				updates.add(planWipRow);
			else if ((attr_mask & Constants.TABLE_ATTR_DELETE) != 0)
				deletes.add(planWipRow);
		}
		
		_log.debug("Plan WIP inserts " + inserts.size());
		_log.debug("Plan WIP updates " + updates.size());
		_log.debug("Plan WIP deletes " + deletes.size());
		
		performDeletes(connection,deletes, PLAN,env);
		performUpdates(connection,updates,PLAN,env);
		performInserts(connection,inserts, PLAN,env);
	}

			
	private void indexRowsBatch(List<WIPRow> indexRows, Connection connection,Environment env) throws Exception
	{
		List<WIPRow> inserts = new ArrayList<WIPRow>();
		List<WIPRow> updates = new ArrayList<WIPRow>();
		List<WIPRow> deletes = new ArrayList<WIPRow>();
		
		for (int i = 0; i < indexRows.size(); i++)
		{											
			IndexWIPRow indexWipRow = (IndexWIPRow) indexRows.get(i);
			int	attr_mask = indexWipRow.getWipActionAttrMask();
			if ((attr_mask & Constants.TABLE_ATTR_INSERT) != 0) {
				inserts.add(indexWipRow);
			} else if ((attr_mask & Constants.TABLE_ATTR_UPDATE) != 0) {
				updates.add(indexWipRow);
			} else if ((attr_mask & Constants.TABLE_ATTR_DELETE) != 0) {
				deletes.add(indexWipRow);
			} 
		}
		
		_log.debug("Index WIP inserts " + inserts.size());
		_log.debug("Index WIP updates " + updates.size());
		_log.debug("Index WIP deletes " + deletes.size());
		
		performDeletes(connection,deletes, INDEX,env);
		performUpdates(connection,updates,INDEX,env);
		performInserts(connection,inserts, INDEX,env);
	}
	
	private void performInserts(Connection conn,List<WIPRow> rowsToInsert,int type,Environment env)
		throws SQLException, Exception {

		if (rowsToInsert.isEmpty())
			return;
		
		_log.debug("Performing Inserts..");
		PreparedStatement ps = null;
		
		try {
			String sql = null;
			
			if (type==COMMON)
				sql = CommonWIPRow.buildSaveSQL(env.getId(),Constants.INSERT_OPERATION);
			else if (type==PLAN)
				sql = PlanWIPRow.buildSaveSQL(env.getId(),Constants.INSERT_OPERATION);
			else if (type==INDEX)
				sql = IndexWIPRow.buildSaveSQL(env.getId(),Constants.INSERT_OPERATION);
						
			_log.debug("Sql  " + sql);
					
			ps = conn.prepareStatement(sql);
					
			ArrayList dbSeq = new ArrayList();
			for (int i = 0; i < rowsToInsert.size(); i++) {
				
				if (type==COMMON){
					CommonWIPRow wipRow  = (CommonWIPRow)rowsToInsert.get(i);
					wipRow.setValuesForInsert(ps, wipRows);
					dbSeq.add(wipRow.getDbSequence()+"");
				}
				else if (type==PLAN){
					PlanWIPRow wipRow  = (PlanWIPRow)rowsToInsert.get(i);
					wipRow.setValuesForInsert(ps,wipRows);
					dbSeq.add(wipRow.getDbSequence()+"");
				}
				else if (type==INDEX){
					IndexWIPRow wipRow  = (IndexWIPRow)rowsToInsert.get(i);
					wipRow.setValuesForInsert(ps, wipRows);
					dbSeq.add(wipRow.getDbSequence()+"");
				}
						
				ps.addBatch();
				if (i != 0 && ( i % env.getProps().getPacketSize() )== 0) {
					_log.debug("Saving  "+env.getProps().getPacketSize()+" rows..");
					executeBatch(ps,dbSeq);
					dbSeq.clear();
				}

			}
			_log.debug("Saving  remaining rows..");
			executeBatch(ps,dbSeq);
			
		} finally {
			Utils.closePreparedStatement(ps);
		}
	}
		
	private void performUpdates(Connection conn,List<WIPRow> rowsToUpdate,int type,Environment env)
			throws SQLException, Exception {
		
		if (rowsToUpdate.isEmpty())
			return;
		
		_log.debug("Performing Updates..");
		PreparedStatement ps = null;
		try {
			String sql = null;
			
			if (type==COMMON)
				sql = CommonWIPRow.buildSaveSQL(env.getId(),Constants.UPDATE_OPERATION);
			else if (type==PLAN)
				sql = PlanWIPRow.buildSaveSQL(env.getId(),Constants.UPDATE_OPERATION);
			else if (type==INDEX)
				sql = IndexWIPRow.buildSaveSQL(env.getId(),Constants.UPDATE_OPERATION);
				
			_log.debug("Sql  " + sql);
			
			ps = conn.prepareStatement(sql);
			
		
			ArrayList dbSeq = new ArrayList();	
			for (int i = 0; i < rowsToUpdate.size(); i++) {
				
				if (type==COMMON){
					CommonWIPRow wipRow  = (CommonWIPRow)rowsToUpdate.get(i);
					wipRow.setValuesForUpdate(ps, wipRows.getRequestFilter());
					dbSeq.add(wipRow.getDbSequence()+"");
				}
				else if (type==PLAN){
					PlanWIPRow wipRow  = (PlanWIPRow)rowsToUpdate.get(i);
					wipRow.setValuesForUpdate(ps,wipRows.getRequestFilter());
					dbSeq.add(wipRow.getDbSequence()+"");
				}
				else if (type==INDEX){
					IndexWIPRow wipRow  = (IndexWIPRow)rowsToUpdate.get(i);
					wipRow.setValuesForUpdate(ps, wipRows.getRequestFilter());
					dbSeq.add(wipRow.getDbSequence()+"");
				}
						
				ps.addBatch();
				if (i != 0 && ( i % env.getProps().getPacketSize() )== 0){ 
					_log.debug("Saving  "+env.getProps().getPacketSize()+" rows..");
					executeBatch(ps,dbSeq);
					dbSeq.clear();
				}

			}
			_log.debug("Saving  remaining rows..");
			executeBatch(ps,dbSeq);
		} finally {
			Utils.closePreparedStatement(ps);
		}
	}
		
	private void performDeletes(Connection conn,List<WIPRow> rowsToDelete,int type,Environment env)
			throws SQLException, Exception {
		
		if (rowsToDelete.isEmpty())
			return;
		
		_log.debug("Performing Deletes..");
		PreparedStatement ps = null;
		
		try {
			String sql = null;
			
			if (type==COMMON)
				sql = CommonWIPRow.buildSaveSQL(env.getId(),Constants.DELETE_OPERATION);
			else if (type==PLAN)
				sql = PlanWIPRow.buildSaveSQL(env.getId(),Constants.DELETE_OPERATION);
			else if (type==INDEX)
				sql = IndexWIPRow.buildSaveSQL(env.getId(),Constants.DELETE_OPERATION);
			
			_log.debug("Sql  " + sql);
			
			ps = conn.prepareStatement(sql);
				
			ArrayList dbSeq = new ArrayList();	
			for (int i = 0; i < rowsToDelete.size(); i++) {
				
				if (type==COMMON){
					CommonWIPRow wipRow  = (CommonWIPRow)rowsToDelete.get(i);
					wipRow.setValuesForDelete(ps, wipRows.getRequestFilter());
					dbSeq.add(wipRow.getDbSequence()+"");
				}
				else if (type==PLAN){
					PlanWIPRow wipRow  = (PlanWIPRow)rowsToDelete.get(i);
					wipRow.setValuesForDelete(ps,wipRows.getRequestFilter());
					dbSeq.add(wipRow.getDbSequence()+"");
				}
				else if (type==INDEX){
					IndexWIPRow wipRow  = (IndexWIPRow)rowsToDelete.get(i);
					wipRow.setValuesForDelete(ps, wipRows.getRequestFilter());
					dbSeq.add(wipRow.getDbSequence()+"");
				}
						
				ps.addBatch();
				if (i != 0 && ( i % env.getProps().getPacketSize() )== 0){ 
					_log.debug("Saving  "+env.getProps().getPacketSize()+" rows..");
					executeBatch(ps,dbSeq);
					dbSeq.clear();
				}

			}
				_log.debug("Saving  remaining rows..");
				executeBatch(ps,dbSeq);
		} finally {
			Utils.closePreparedStatement(ps);
		}
	}
	
	
	
	private String getProductPrefix(String ddlName) {
		String pPrx = "N";
		SpecialHandling sph = SpecialHandling.getInstance();
		if (sph.isCommonTable(ddlName)) {
			pPrx = "C";
		} else {
			String pp = sph.getProductPrefix(ddlName);
			if (pp != null) 
				pPrx = pp;
		}
		return pPrx;
	}
	
	private void executeBatch(PreparedStatement ps, ArrayList dbseq)
	throws Exception{

		try {
			_log.debug("Executing batch...........");
			ps.executeBatch();
			_log.debug("batch Execution done");
		
		} catch (BatchUpdateException bex) {
		
			_log.debug("Batch exception....");
			_log.debug("Error Code...."+bex.getErrorCode());
			_log.debug("SQL State...."+bex.getSQLState());
			_log.debug("Error Message...."+bex.getMessage());
			
			int[] updateCounts = bex.getUpdateCounts();
			_log.debug("Update counts...."+updateCounts.length);
			
			SQLException nextException = bex.getNextException();
			
			if (nextException==null)
				throw WrapperException.wrap(bex);
		
			StringBuffer errorBuffer = new StringBuffer();
			int errorsReported = 0;
			for (int i = 0; i < updateCounts.length; i++) {
				if (updateCounts[i] >= 0) {
				}else if (updateCounts[i] == Statement.SUCCESS_NO_INFO || 
						updateCounts[i] == Statement.EXECUTE_FAILED){
					
					String errorMessage = "unknown";
					int errorCode = -1;
					
					// TT wmA SPR 6473 - truncate error reporting
					if (nextException == null)
						break;
					if ( errorsReported >= 20 ) {
						errorBuffer.append("more...\n");
						break;
					}
					errorMessage = nextException.getMessage();
					errorCode = nextException.getErrorCode();
					nextException = nextException.getNextException();
					errorsReported++;
				
					errorBuffer.append("DBSequence No "+dbseq.get(i)+" Error Code "+errorCode+" Error Message "+errorMessage+"\n");
				}
			}
			
			_log.debug(errorBuffer.toString());
			
			throw WrapperException.wrap(bex,errorBuffer.toString()); 
		
		
		} catch (Throwable e) {
			throw WrapperException.wrap(e);
		}
	}
	
}
