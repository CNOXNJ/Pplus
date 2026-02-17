package com.csc.fsg.life.pw.web.actions.rcm;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;


import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.controller.PWTask;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.GuideLinesValidation;
import com.csc.fsg.life.pw.web.io.PayoutReservesValidation;
import com.csc.fsg.life.pw.web.io.PlanValidation;
import com.csc.fsg.life.pw.web.io.PlanWIPRow;
import com.csc.fsg.life.pw.web.io.WIPRow;
import com.csc.fsg.life.pw.web.io.WIPRowFactory;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.utils.*;

/* Modifications: T0091 */

/** CCCV-D988 (3) - to add generation message.*/
public class RCMValidation {

	private Environment environment = null;

	public RCMValidation(Environment environment) {
		this.environment = environment;
	}

	public int doGuideLineValidation(StringBuffer out, ResultSet rs, PWTask task) throws Exception {
		/** CCCV-D988 (3) - to add generation message.*/
		GuideLinesValidation glv = new GuideLinesValidation();
		List<String> glValidationResults = new ArrayList<String>();
		int subsets = glv.validate(rs, environment.getId(), glValidationResults, task);
		for (int i = 0; i < glValidationResults.size(); i++)
			out.append((String) glValidationResults.get(i) + "\n");
		return subsets;
	}
	
	public int doPayoutReservesValidation(StringBuffer out, ResultSet rs, PWTask task) throws Exception {
		PayoutReservesValidation prv = new PayoutReservesValidation();
		List<String> prValidationResults = new ArrayList<String>();
		int subsets = prv.validate(rs, environment.getId(), prValidationResults, task);
		for (int i = 0; i < prValidationResults.size(); i++)
			out.append((String) prValidationResults.get(i) + "\n");
		return subsets;
	}

//	public boolean doMinPlanStrValidationForGivenPlan(StringBuffer out,
//	        String planKey, boolean lockStatus) throws Exception {
//		boolean isValid = true;
//		ArrayList<String> errors = new PlanValidation().validatePlan(environment, planKey,
//		        lockStatus);
//		if (errors != null && !errors.isEmpty()) {
//			for (int i = 0; i < errors.size(); i++)
//				out.append(errors.get(i) + "\n");
//			isValid = false;
//		}
//		return isValid;
//	}

	public boolean doMinPlanStrValidationForAllPlans(StringBuffer out,
	        WIPTableFilter filter, PWTask task) throws Exception {
		boolean isValid = true;
		ArrayList<String> errors = null;
		String pKey = null;
		boolean lockStatus = false;

		ArrayList<String> planKeys = new ArrayList<String>();
		WIPRows planRows = getRowsForMinPlanStructValidation(filter);
		if ( planRows.size() > 0 )
			task.setStatus(3, "Starting Minimum Plan Structure Validation");
		PlanValidation validator = new PlanValidation();
		for (int i = 0; i < planRows.size(); i++) {
			PlanWIPRow tempRow = (PlanWIPRow) planRows.get(i);
			lockStatus = ((tempRow.getPromotionLock()).trim()).equals("L");
			pKey = tempRow.getConcatPlanKey();

			if (!planKeys.contains(pKey)) {
				planKeys.add(pKey);

				errors = validator.validatePlan(environment, pKey, lockStatus);

				if (errors != null && !errors.isEmpty()) {
					for (int e = 0; e < errors.size(); e++)
						out.append(errors.get(e) + "\n");
					isValid = false;
				}
			}
		}
		return isValid;
	}

	private WIPRows getRowsForMinPlanStructValidation(WIPTableFilter wipFilter)
	        throws Exception {
		Connection connection = null;
		Statement stmt = null;
		ResultSet rs = null;
		DBConnMgr dbconn = null;
		WIPRows tempRows = new WIPRows();

		try {
			dbconn = DBConnMgr.getInstance();
			connection = dbconn.getConnection(wipFilter.getEnvironment(),DBConnMgr.APPL);

			String sql = PlanWIPRow.buildSelectSQL(wipFilter, null);

			if (sql == null || sql.trim().length() == 0) {
				throw new Exception("SQL is missing");
			}
			sql = sql.trim();
			stmt = connection.createStatement();
			rs = SqlPW.query(SqlPW.SQL_WIP_ROWS, stmt, sql);
			while (rs.next()) {
				WIPRow wipRow = WIPRowFactory.createPlanRow(rs);
				tempRows.add(wipRow);
			}

	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			dbconn.releaseConnection(connection);
		}
		return tempRows;

	}
	
	private HashMap getPlanKeysFromPromotionEnv(String envId) throws Exception 
	{
		Connection connection = null;
		Statement stmt = null;
		ResultSet rs = null;
		DBConnMgr dbconn = null;
		
		HashMap planKeys = new HashMap();
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		try {
			dbconn = DBConnMgr.getInstance();
			connection = dbconn.getConnection(envId,DBConnMgr.BUSINESS_RULES);
		
			String sql = "Select * from "+environment.getSchema()+".T000X ";
			stmt = connection.createStatement();
			rs = SqlPW.query(SqlPW.SQL_GET_PLAN_ROW, stmt, sql);
			StringBuffer sb = new StringBuffer();
			while (rs.next()) {
				sb.append(rs.getString("COMPANY_CODE").trim()).append("|");
				sb.append(HighValueHandler.convertHVToAsterisk(rs.getString("PRODUCT_PREFIX"), envId).trim()).append("|");
				sb.append(HighValueHandler.convertHVToAsterisk(rs.getString("PRODUCT_SUFFIX"), envId).trim()).append("|");
				sb.append(HighValueHandler.convertHVToAsterisk(rs.getString("PLAN_CODE"), envId).trim()).append("|");
				sb.append(HighValueHandler.convertHVToAsterisk(rs.getString("ISSUE_STATE"), envId).trim()).append("|");
				sb.append(HighValueHandler.convertHVToAsterisk(rs.getString("LINE_OF_BUSINESS"), envId).trim()).append("|");
				sb.append(rs.getString("EFFECTIVE_DATE").trim()).append("|");
				sb.append(rs.getString("PLAN_TYPE").trim());
				planKeys.put(sb.toString(),sb.toString());
				sb.setLength(0);
			}
		
	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			dbconn.releaseConnection(connection);
		}
		return planKeys;
	}	
	
	
	
	public boolean duplicatePlanCheck(WIPTableFilter wipFilter,StringBuffer sb) throws Exception{
		WIPRows planRows = getRowsForMinPlanStructValidation(wipFilter);
		if (planRows.size()==0)
			return false;
		HashMap map = getPlanKeysFromPromotionEnv(wipFilter.getEnvironment());
		
		ArrayList planKeys = new ArrayList();
		for (int i = 0; i < planRows.size(); i++) {
			PlanWIPRow tempRow = (PlanWIPRow) planRows.get(i);
			String pKey = tempRow.getConcatPlanKey();
			if (map.containsKey(pKey)){
				sb.append(pKey);
				return true;
			}
		}
		
		return false;
	}

}
