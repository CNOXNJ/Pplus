package com.csc.fsg.life.pw.web.utils;

import java.sql.Connection;
import java.sql.Statement;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: WMABASEIXI-4941 */

public class TransactionAssistent {
	
	private static Log _log = PWServerLogManager.getLog(TransactionAssistent.class
			.getPackage().getName());
	
	private static final String MASK_IND = "M";
	
	private boolean transactionStarted = false;
	private String project = null;
	private Connection conn = null;
	private Environment env = null;
	
	public TransactionAssistent(String envId, String project, Connection conn) throws Exception{
		env = EnvironmentManager.getInstance().getEnvironment(envId);
		this.project = project;
		this.conn = conn;
		startTransaction();
	}
	
	/**  Mask the original rows in the project (if any)*/
	private void startTransaction() throws Exception{
		
		Statement stmt = null;
		try{
			stmt = conn.createStatement();
			int rowsUpdated = stmt.executeUpdate(getMaskSql(env.getApplSchema()+".COMMONWIP", project, env.getId()));
			_log.debug("Number of rows masked "+rowsUpdated);
			if(!env.isCompDesigner()){
				rowsUpdated = stmt.executeUpdate(getMaskSql(env.getApplSchema()+".PLANWIP", project, env.getId()));
				_log.debug("Number of rows masked "+rowsUpdated);
				rowsUpdated = stmt.executeUpdate(getMaskSql(env.getApplSchema()+".INDEXWIP", project, env.getId()));
				_log.debug("Number of rows masked "+rowsUpdated);
			}
			transactionStarted = true;
		}catch (Exception e) {
			_log.info("Error starting the transaction -Environment is "+env.getDescription()+" and project is "+project);
			commitTransaction();//clear mask in all WIPs if exception happened in one of the WIPS
			transactionStarted = false;
			WrapperException.wrap(e, "Error starting the transaction -Environment is "+env.getDescription()+" and project is "+project);
		}finally{
			Utils.closeStatement(stmt);
		}
	}
	
	/** Remove mask from the original rows */
	public  void commitTransaction() throws Exception{
		
		Statement stmt = null;
		try{
			stmt = conn.createStatement();
			int rowsUpdated = stmt.executeUpdate(getUnmaskSql(env.getApplSchema()+".COMMONWIP", project, env.getId()));
			_log.debug("Number of rows unmasked "+rowsUpdated);
			if(!env.isCompDesigner()){
				rowsUpdated = stmt.executeUpdate(getUnmaskSql(env.getApplSchema()+".PLANWIP", project, env.getId()));
				_log.debug("Number of rows unmasked "+rowsUpdated);
				rowsUpdated = stmt.executeUpdate(getUnmaskSql(env.getApplSchema()+".INDEXWIP", project, env.getId()));
				_log.debug("Number of rows unmasked "+rowsUpdated);
			}
		}catch (Exception e) {
			//IGNORE-???
			_log.info("Error unmasking the rows  "+env.getDescription()+" "+project);
			//WrapperException.wrap(e, "Error while unmasking the rows "+env.getDescription()+" "+projectName);
		}finally{
			Utils.closeStatement(stmt);
		}
	}
		
	/** Delete the rows inserted in the transaction and remove mask on the original rows */
	public  void rollbackTransaction() throws Exception{
		
		if (!transactionStarted)
			return;
		Statement stmt = null;
		try{
			stmt = conn.createStatement();
			int rowsUpdated = stmt.executeUpdate(getRollbackSql(env.getApplSchema()+".COMMONWIP", project, env.getId()));
			_log.debug("Number of rows rolledback "+rowsUpdated);
			if(!env.isCompDesigner()){
				rowsUpdated = stmt.executeUpdate(getRollbackSql(env.getApplSchema()+".PLANWIP", project, env.getId()));
				_log.debug("Number of rows rolledback "+rowsUpdated);
				rowsUpdated = stmt.executeUpdate(getRollbackSql(env.getApplSchema()+".INDEXWIP", project, env.getId()));
				_log.debug("Number of rows rolledback "+rowsUpdated);
			}
			commitTransaction(); //remove mask on the original rows
		}catch (Exception e) {
			_log.info("Error rolling back the failed transaction "+env.getDescription()+" "+project);
			WrapperException.wrap(e, "<HTML>Error rolling back the failed transaction. Please delete the project "+project+" from WIP. Environment is "+env.getDescription());
			markInvalidProject();
		}finally{
			Utils.closeStatement(stmt);
		}
	}
	
	private static String getMaskSql(String table,String project,String envId){
		StringBuffer sql = new StringBuffer();
		sql.append("UPDATE ").append(table);
		sql.append(" SET PROMOTION_LOCK='").append(MASK_IND).append("'  WHERE ENVIRONMENT = '").append(envId).append("' ");
		sql.append(" AND PROJECT_NAME = '").append(project).append("' ");
		_log.debug("Mask Sql "+sql.toString());
		return sql.toString();
	}
	
	private static String getUnmaskSql(String table,String project,String envId){
		StringBuffer sql = new StringBuffer();
		sql.append("UPDATE ").append(table);
		sql.append(" SET PROMOTION_LOCK = ''").append(" WHERE ENVIRONMENT = '").append(envId).append("' ");
		sql.append(" AND PROJECT_NAME = '").append(project).append("' ");
		sql.append(" AND PROMOTION_LOCK = '").append(MASK_IND).append("' ");
		_log.debug("Unmask Sql "+sql.toString());
		return sql.toString();
	}
	
	private static String getRollbackSql(String table,String project,String envId){
		StringBuffer sql = new StringBuffer();
		sql.append("DELETE FROM ").append(table);
		sql.append(" WHERE ENVIRONMENT = '").append(envId).append("' ");
		sql.append(" AND PROJECT_NAME = '").append(project).append("' ");
		sql.append(" AND PROMOTION_LOCK = '' ");
		_log.debug("Rollback Sql "+sql.toString());
		return sql.toString();
	}
	
	private void markInvalidProject(){
		
	}
	
	
}
