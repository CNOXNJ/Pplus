
package com.csc.fsg.life.pw.web.actions;

import java.sql.*;
import java.util.HashMap;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.tree.PlanMergeAssistent;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0103 */

public class DuplicatePlanCheckAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {

		HashMap req = reqObj.getRequest();
		// refactor plan key.
		String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		/*
		String envId = getRequestParam(req, "environment");
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		
		String company = getRequestParam(req, "company");
		String productPrefix = getRequestParam(req, "product_prefix");
		String productSuffix = getRequestParam(req, "product_suffix");
		String planCode = getRequestParam(req, "plan_code");
		String issueState = getRequestParam(req, "issue_state");
		String lob = getRequestParam(req, "line_of_business");
		String effDate = getRequestParam(req, "effective_date");
		String planType = getRequestParam(req, "plan_type");
		*/
		
		PlanMergeAssistent pma = null;
		Connection connection = null;
		Statement stmt = null;
		ResultSet rs = null;
		try{
			
			// refactor plan key.
			/*
			connection = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.APPL);

			HashMap treeKey = new HashMap(3);
			treeKey.put("schema", envId);
			treeKey.put("company_code", company);
			treeKey.put("product_prefix", productPrefix);
			treeKey.put("product_suffix", productSuffix);
			treeKey.put("plan_code", planCode);
			treeKey.put("issue_state", issueState);
			treeKey.put("line_of_business", lob);
			treeKey.put("effective_date", effDate);
			treeKey.put("plan_type", planType);
				
			pma = new PlanMergeAssistent(connection, treeKey, false, "with");
			*/
			connection = DBConnMgr.getInstance().getConnection(planCriteria.getEnvironment(),DBConnMgr.APPL);
			planCriteria.setViewChanges(true);
			pma = new PlanMergeAssistent(connection, planCriteria);
			stmt = connection.createStatement();
			rs = stmt.executeQuery(" SELECT *  FROM SESSION.MERGEDX ");

			if (rs.next()) 
				out.print("YES");
			else
				out.print("NO");
			
	
		}finally{
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			try {
				if (pma != null)
					pma.clean(connection);

			} catch (Exception e) {
				throw WrapperException.wrap(e);
			} finally {
				DBConnMgr.getInstance().releaseConnection(connection);
			}
		}
		
	}
}
