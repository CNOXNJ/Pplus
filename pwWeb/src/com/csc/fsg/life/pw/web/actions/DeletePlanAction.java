package com.csc.fsg.life.pw.web.actions;

import java.io.*;
import java.sql.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.*;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.io.WizUtils;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderT000X;

/* Modifications: T0103, T0093,CCCV-E768, WMABASEIXI-4678 */

// T0093 - rewritten to a java-based delete plan
public class DeletePlanAction extends BaseAction {
	private static Log _log = PWServerLogManager.getLog(DeletePlanAction.class
	        .getPackage().getName());

	public void process(IRequest reqObj, IResponse out) throws Exception {
		
		String planCriteriaStream = getRequestParam(reqObj.getRequest(), PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));		
		
		// TT wmA SPR 6473
		_log.info("User " + planCriteria.getUserName() + " is deleting a plan. key=<" + planCriteria.getFullPlanKey("|") + "> project=" + planCriteria.getProjectName().trim());
		
		StringBuffer wipStream = new StringBuffer();
		wipStream.append(Constants.TABLE_ATTR_DO_POINTER_MAINTENANCE).append(Constants.HTAB);
		wipStream.append(PlanRowTO.PLAN_ROW_KEYS).append(Constants.HTAB);
		wipStream.append(Constants.TABLE_ZERO_NAME).append(Constants.HTAB);
		wipStream.append(Constants.TABLE_ZERO_ID).append(Constants.EOL);
		
		wipStream.append(planCriteria.getEnvironment()).append(Constants.HTAB);
		wipStream.append(planCriteria.getCompanyCode()).append(Constants.HTAB);
		wipStream.append("").append(Constants.HTAB);
		wipStream.append(planCriteria.getProjectName()).append(Constants.HTAB);
		wipStream.append(planCriteria.getUserName()).append(Constants.EOL);
		
		Connection conn = null;	
		Statement stmt = null;
		ResultSet rs = null;
		BufferedReader br = null;
		
		try {
			conn = DBConnMgr.getInstance().getConnection(planCriteria.getEnvironment(),DBConnMgr.APPL);
			conn.setAutoCommit(false);
			if ( changesExistInPlanOrIndexWip(planCriteria, conn) ) {
				// WMABASEIXI-4678 - message tweaks
				out.println("Plan change(s) exist in the Work-In-Progress table for this company and product.");
				out.println("\n \nNOTE: Please apply or delete the pending Work-In-Progress change(s) to the existing"
						+ "\nplan(s) before attempting to delete the source plan.");
				return;
			}
			
			PlanCriteriaTO selectPlan = new PlanCriteriaTO(planCriteria);			
			selectPlan.setProjectName("");
			SQLBuilderT000X sqlBuilder = new SQLBuilderT000X(selectPlan);
			String sql = sqlBuilder.buildSelectAllStatement();
			
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql);
			
			while (rs.next()) {
				PlanRowTO planRow = new PlanRowTO(rs);
				planRow.setEnvironment(planCriteria.getEnvironment());
				wipStream.append(Constants.TABLE_ATTR_INSERT).append(Constants.HTAB);
				wipStream.append(Constants.DELETE_OPERATION).append(Constants.HTAB);
				wipStream.append("-1").append(Constants.HTAB);
				wipStream.append(planRow.getProductPrefix()).append(Constants.HTAB);
				wipStream.append(planRow.getPlanRowKey("\t")).append(Constants.HTAB);
				wipStream.append(Constants.TREE_ALL_ONES).append(Constants.HTAB);
				wipStream.append(planRow.getPlanRowKey("|")).append(Constants.EOL);
			}
			
			
			//System.out.println(wipStream.toString());
			br = new BufferedReader(new StringReader(wipStream.toString()));
			String result =  new WIPRows(br).saveToWIP(conn);
			//System.out.println(result);
			PlanNameAssistent.setPlanName(planCriteria, "DELETE", conn);
		}catch (Exception e) {
			if (conn!=null)
				conn.rollback();
			throw WrapperException.wrap(e);
		}finally{
			if (br!=null)
				br.close();
			conn.commit();
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}

	}
	
	
	public boolean changesExistInPlanOrIndexWip(PlanCriteriaTO planCriteria, Connection conn) throws Exception {

		Statement stmt = null;
		ResultSet rs = null;
		try {
			Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
			WIPProperties wipProps = WIPProperties.getInstance();

			stmt = conn.createStatement();

			StringBuffer sql = new StringBuffer();
			sql.append("SELECT *");
			sql.append(" FROM " + environment.getApplSchema() + "."
			        + wipProps.getTableName(Constants.PLAN_WIP));
			sql.append(" where ENVIRONMENT = '" + environment.getId()
			        + "' AND COMPANY_CODE='" + WizUtils.pwTrim(planCriteria.getCompanyCode())
			        + "' AND PRODUCT_PREFIX='"
			        + WizUtils.pwTrim(planCriteria.getProductPrefix()) + "'");

			rs = stmt.executeQuery(sql.toString());
			if (rs.next())
				return true;
			
			Utils.closeResultSet(rs);
			
			sql.setLength(0);

			sql.append("SELECT *");
			sql.append(" FROM " + environment.getApplSchema() + "."
			        + wipProps.getTableName(Constants.INDEX_WIP));
			sql.append(" where ENVIRONMENT = '" + environment.getId()
			        + "' AND COMPANY_CODE='" + WizUtils.pwTrim(planCriteria.getCompanyCode())
			        + "' AND PRODUCT_PREFIX='"
			        + WizUtils.pwTrim(planCriteria.getProductPrefix()) + "'");

			rs = stmt.executeQuery(sql.toString());
			if (rs.next())
				return true;

		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}

		return false;
	}

}
