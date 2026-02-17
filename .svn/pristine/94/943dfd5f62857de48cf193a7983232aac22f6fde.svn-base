package com.csc.fsg.life.pw.web.actions.clone;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.tree.PlanMergeAssistent;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: ENH761, T0103, ENH961, ENH959 */
// ENH961 - rewrite to use PWTask

public class ClonePlanAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(ClonePlanAction.class
	        .getPackage().getName());

    private PWTask task = null;

	public void process(IRequest reqObj, IResponse out) throws Exception {

		HashMap req = reqObj.getRequest();
		
		// refactor plan key.
		String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));

		String envId = planCriteria.getEnvironment();
		String type = getRequestParam(req, "TYPE");
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);

		if (type.equalsIgnoreCase("LOAD")) {
			String company = planCriteria.getCompanyCode();
			String product = planCriteria.getProductCode();
			String ddlNames = getRequestParam(req, "TABLES");

			ClonePlanHelper cloneHelper = new ClonePlanHelper();
			if (ddlNames == null)
				out.println(cloneHelper.loadData(environment, company, product));
			else
				out.println(cloneHelper.getTraslatedNames(environment.getId(),
				        cloneHelper.parseTables(ddlNames.trim())));

		} else if (type.equalsIgnoreCase("SAVE")) {
			task = new PWTask(out);

			// refactor plan key.
			String planCriteriaStreamNew = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_NEW_STREAM_KEY);
			PlanCriteriaTO planCriteriaNew = new PlanCriteriaTO(new MapStream(planCriteriaStreamNew));

			String changedTables = getRequestParam(req, "CHANGED_TABLES");
			String isnewsubset = getRequestParam(req, "NEW_SUBSETS");

			boolean isAllNewSubsets = (isnewsubset!=null) && (isnewsubset.trim().equalsIgnoreCase("Y"));
			boolean acrossCompREnv = !environment.getId().equals(planCriteriaNew.getEnvironment()) || !planCriteria.getCompanyCode().equals(planCriteriaNew.getCompanyCode()); 
			
			String subsetPrefix = getRequestParam(req, "subsetPrefix");

			// TT wmA SPR 6473
			_log.info("User " + planCriteriaNew.getUserName() + " is cloning a plan. project=" + planCriteriaNew.getProjectName().trim());
			_log.info("old key=<" + planCriteria.getFullPlanKey("|") + "> new key =<" + planCriteriaNew.getFullPlanKey("|") + "> prefix="
				+ subsetPrefix + " newSubsets=" + Boolean.toString(isAllNewSubsets));
			
			CloneParams params = new CloneParams();
			// refactor plan key.
			PlanRowTO planRowOld = new PlanRowTO(planCriteria);
			PlanRowTO planRowNew = null;
			planRowNew = new PlanRowTO(planCriteriaNew);
			
			// TT wmA SPR 6160 - set plan name
			String planName = getRequestParam(req, "PLAN_NAME");
			if ( planName != null )
				planRowNew.setPlanName(planName);

			params.setPlanRowOld(planRowOld);
			params.setPlanRowNew(planRowNew);
			params.setProject(planCriteriaNew.getProjectName());
			params.setUser(planCriteriaNew.getUserName());
			params.setAllNewSubsets(isAllNewSubsets);
			params.setChangedTables(changedTables);
			params.setCloneAcrossCompREnv(acrossCompREnv);
			params.setSubsetPrefix(subsetPrefix);
			params.setTask(task);

			task.setStatus(1, "Checking plan key");
			
			if (isPlanKeyAlreadyExists(planCriteriaNew)) {
				task.failed("Plan key "+planCriteriaNew.getPlanKeyForDisplay(", ")+" already exists.");
			} else {
				CloneManager caa = new CloneManager(params);
				StringBuffer cloneInfo = new StringBuffer();
				caa.process(cloneInfo);
				task.getTaskBean().setPayload(cloneInfo.toString());
				// ENH959 - report statistics
				CloneStatistics stats = caa.getStatistics();
				StringBuffer msg = new StringBuffer("The plan was cloned successfully.\n");
				if ( stats.totalSubsetsCloned > 0 )
					msg.append("\nCloned " + stats.totalSubsetsCloned + " table subset(s)");
				if ( stats.totalRowsCloned > 0 )
					msg.append("\nInserted " + stats.totalRowsCloned + " table subset row(s) into the WIP");
				if ( stats.parentRowsInserted > 0 )
					msg.append("\nInserted " + stats.parentRowsInserted + " Plan row(s) into the WIP (T000X)");
				if ( stats.parentRowsUpdated > 0 )
					msg.append("\nUpdated " + stats.parentRowsUpdated + " Plan row(s) in the WIP (T000X)");
				task.succeeded(msg.toString());
			}
		}
	}
	
	private boolean isPlanKeyAlreadyExists(PlanCriteriaTO plan) throws Exception{
		
		boolean exists = false;
		PlanMergeAssistent pma = null;
		Statement ps = null;
		ResultSet rs = null;
		Connection conn = null;

		try {
			
			// refactor plan key
			plan.setViewChanges(true);
			/*
			HashMap treeKey = new HashMap();
			treeKey.put("schema", plan.getEnvironment());
			treeKey.put("company_code", plan.getCompanyCode());
			treeKey.put("product_prefix", plan.getProductPrefix());
			treeKey.put("product_suffix", plan.getProductSuffix());
			treeKey.put("plan_code", plan.getPlanCode());
			treeKey.put("issue_state", plan.getIssueState());
			treeKey.put("line_of_business", plan.getLineOfBusiness());
			treeKey.put("effective_date", plan.getEffectiveDate());
			treeKey.put("plan_type", plan.getPlanType());
			*/
			conn = DBConnMgr.getInstance().getConnection(plan.getEnvironment(),DBConnMgr.APPL);
			pma = new PlanMergeAssistent(conn, plan);
			
			ps = conn.createStatement();
			rs = ps.executeQuery("Select * from SESSION.MERGEDX");
		
			if (rs.next()) 
				exists = true;
			

		} finally {

			Utils.closeResultSet(rs);
			Utils.closeStatement(ps);
			if (pma != null)
				pma.clean(conn);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
		
		return exists;
	}

}
