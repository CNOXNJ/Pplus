package com.csc.fsg.life.pw.web.actions.rcm.beans;


import java.sql.*;
import java.util.*;



import com.csc.fsg.life.pw.common.StructureNode;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.clone.*;
import com.csc.fsg.life.pw.web.actions.rcm.RCMValidation;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.StructureTableCache;
import com.csc.fsg.life.pw.web.io.TableDescriptorManager;
import com.csc.fsg.life.pw.web.io.TableRowCounter;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;

import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091, ENH961, ENH962, CCCV-E768, WMABASEIXI-3777, WMABASEIXI-4720, WMABASEIXI-4754 */
// ENH961 make HTML report formats consistent
// ENH962 - check for invalid tables.  Use new StructureTableCache methods.

public class ValidateBean  {
	
	
	/*private static Log _log = PWServerLogManager.getLog(ValidateBean.class
			.getPackage().getName());*/
	
	private String envId = null;
	private Environment env = null;
	private String company = null;
	private List<String> projects = null;
	private List<PlanCriteriaTO> plans = null;
	private boolean companyVal = false;
	private Connection wipCon = null;
	private Connection mfCon = null;
	private IResponse out = null;

	private List<StructureNode> validNodes = null;
	
	private boolean invalid = false;

	public ValidateBean(String envId,String company,List<String> projects,
			List<PlanCriteriaTO> plans,IResponse out,boolean companyVal) throws Exception {
		
		this.envId = envId;
		this.company = company;
		this.projects = projects;
		this.plans = plans;
		this.companyVal = companyVal;
		this.out = out;
		env = EnvironmentManager.getInstance().getEnvironment(envId);
		
	}
	
	public void validate() throws Exception{
	
		try {
			wipCon = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.APPL);
			mfCon = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.BUSINESS_RULES);

			
			StringBuffer planStrMsg = new StringBuffer();
			CloneParams params = new CloneParams();
			for (Iterator<PlanCriteriaTO> iterator = plans.iterator(); iterator.hasNext();) {
				planStrMsg.setLength(0);
				PlanCriteriaTO plan = iterator.next();
				params.setPlanRowOld(plan);
				// ENH961 - need to set all new subsets so index pointers are added
				params.setAllNewSubsets(true);
				
				display("<H4>Validating Plan: "+plan.getPlanKeyForDisplay(", ")+"</H4>");
				display("<SPAN class='normal'>");
				display("Reading pointers information...");
				// WMABASEIXI-4720 - pass projects to preparePlanTree
				Node node = TreeCreator.preparePlanTree(params, wipCon, projects);
				//spr 6569
				if (node.getChildren().size() == 0){
					display("<FONT COLOR = 'RED'><BR>No pointers found for this plan.<BR></FONT>");
					// WMABASEIXI-3777 - close SPAN
					display("</SPAN>");
					continue;
				}
				display("Done<BR>");
				
				display("<BR>Checking if all required table pointers exist in the plan...");
				int errorCount = checkIfRequiredTablesExist(plan, node,planStrMsg);
				if (errorCount > 0){
					String msg;
					// WMABASEIXI-4720 - message tweak
					if (errorCount == 1)
						msg = "The following table pointer is required, but does not exist in the plan:";
					else
						msg = "The following table pointers are required, but do not exist in the plan:";
					display("<FONT COLOR = 'RED'><BR>" + msg);
					display("<BR>"+planStrMsg+"<BR></FONT>");
					invalid = true;
				}else{
					display("Done<BR>");
				}
				planStrMsg.setLength(0);
				
				display("<BR>Checking the Plan Table (T000X) for pointers to invalid tables...");
				errorCount = checkForInvalidLevel1Tables(plan, node,planStrMsg);
				if (errorCount > 0){
					String msg;
					if (errorCount == 1)
						msg = "The following table pointer exists in the Plan Table (T000X) but points to an invalid table:";
					else
						msg = "The following table pointers exist in the Plan Table (T000X) but point to invalid tables:";
					display("<FONT COLOR = 'RED'><BR>" + msg);
					display("<BR>"+planStrMsg+"<BR></FONT>");
					invalid = true;
				}else{
					display("Done<BR>");
				}
				planStrMsg.setLength(0);
				
				display("<BR>");
				validate(node, 0, "T000X");
				display("</SPAN>");
				if(!invalid)
					display("<H4>The plan is valid.</H4>");
				else
					display("<H4><FONT COLOR = 'RED'>The plan is not valid.</FONT></H4>");
				invalid = false;
			}
			
		} finally {
			DBConnMgr.getInstance().releaseConnection(wipCon);
			DBConnMgr.getInstance().releaseConnection(mfCon);
		}


	}

	private int checkIfRequiredTablesExist(PlanCriteriaTO plan, Node planTree,StringBuffer msg) {
		
		List<StructureNode> requiredNodes = StructureTableCache.getInstance().
							getRequiredNodes(plan.getProductPrefix(),plan.getPlanType());
		
		int errorCount = 0;
		for ( StructureNode strNode : requiredNodes ) {
			boolean exists = false;
			Iterator<Node> planIter = planTree.getChildren().iterator();
			while (planIter.hasNext()) {
				Node node = planIter.next();
				if ( exists = strNode.getTableId().trim().equals(node.getNodeId().trim()))
					break;
			}
			
			if (!exists){
				if (msg.toString().length()!=0)
					msg.append(", ");
				msg.append("'"+ env.getTableDescMgr().getDDLName(strNode.getTableId())+"'");
				errorCount++;
			}
		}
		return errorCount;
	}

	private int checkForInvalidLevel1Tables(PlanCriteriaTO plan, Node planTree,StringBuffer msg) {
		
		validNodes = StructureTableCache.getInstance().
							getStructureNodes(plan.getProductPrefix(),plan.getPlanType());
		
		int errorCount = 0;
		Iterator<Node> planIter = planTree.getChildren().iterator();
		while (planIter.hasNext()) {
			Node node = planIter.next();
			boolean valid = false;
			for ( StructureNode strNode : validNodes ) {
				if ( strNode.getTableId().trim().equals(node.getNodeId().trim()) &&
						strNode.getLevel().equals("1") ) {
					valid = true;
					break;
				}
			}
			if (!valid){
				if (msg.toString().length()!=0)
					msg.append(", ");
				msg.append("'"+ env.getTableDescMgr().getDDLName(node.getNodeId())+"'");
				errorCount++;
			}
		}
		return errorCount;
	}

	private void validate(Node node, int level, String crumbTrail) throws Exception {		
 		if (!node.getNodeId().startsWith("@plan")) 
 			checkRowCount(node, level, crumbTrail);
 		
 		if ( node.getChildren().size() > 0 ) {
	 		if ( level == 0 ) {
	 			if ( companyVal )
	 				display("Validating pointers...<BR>");
	 			else
	 				display("Validating pointers in the plan table (T000X)<BR>");
	 		}
	 	
	 		level++;
	 		for ( Node child : node.getChildren() ) {
	 			String childCrumb = crumbTrail + "=>" + env.getTableDescMgr().getDDLName(child.getNodeId());
	 			validate(child, level, childCrumb);
	 		}
 		}
   }
	
	private void checkRowCount(Node node, int level, String crumbTrail) throws Exception{
		Statement stmt = null;
		ResultSet rs = null;
		
		if (!companyVal) {
	 		for (int i=0; i < level; i++)
	 			display("&nbsp;&nbsp;&nbsp;&nbsp;");
	 		//display(":...");
			display("Validating pointer '"+node.getOldSubset().trim()+"' to '"+env.getTableDescMgr().getDDLName(node.getNodeId())+"':");
		}

		if ( !validateTable(node, level) ) {
			// WMABASEIXI-4754 - print crumb trail in error message
			String tableDisplay = crumbTrail;
			if ( node.getVariation().trim().length() > 0 )
				tableDisplay += " Variation " + node.getVariation();
			display("<FONT COLOR = 'RED'>" + tableDisplay + " is an invalid table</FONT><BR>");
			invalid = true;
			return;
		}
		
		try {			
			stmt = mfCon.createStatement();
			int sourceCount = getSourceRowCount(node, stmt, rs,env);
			
			Utils.closeResultSet(rs);
		//	Utils.closeStatement(stmt); reused in next method 
	
			int wipCount = 0;
			if (projects!=null && !projects.isEmpty()){
				stmt = wipCon.createStatement();
				wipCount = getWIPRowCount(node, stmt, rs,env);
			}
			
			if (sourceCount+wipCount<=0){
				display("<FONT COLOR = 'RED'>The "+env.getTableDescMgr().getDDLName(node.getNodeId())+" subset '"+node.getOldSubset().trim()+"' has no rows</FONT><BR>");
				invalid = true;
			}else{
				if (!companyVal)
					display(" OK<BR> ");
			}
				
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
	}
	
	// WMABASEIXI-4754 - use getNodeStructId to determine validity
	private boolean validateTable(Node node, int level) {
		return ( !node.getNodeStructId().equals("111111") );
		/*
		boolean valid = false;
		for ( StructureNode strNode : validNodes ) {
			if ( strNode.getTableId().trim().equals(node.getNodeId().trim()) &&
					strNode.getLevel().equals(level+"") ) {
				valid = true;
				break;
			}
		}
		return valid;
		*/
	}
		
	private int getWIPRowCount(Node node,Statement stmt, ResultSet rs,Environment env) throws Exception{
		
	
		StringBuffer sql = new StringBuffer();
		
		sql.append("Select OPERATION,COUNT(*) from ").append(env.getApplSchema()).append(".").append("COMMONWIP "); 
		sql.append(" WHERE ENVIRONMENT = '").append(envId).append("' ");
		sql.append(" AND COMPANY_CODE= '").append(company).append("' ");
		
		String pp = node.getProductPrefix();
		if (pp!=null)
			sql.append(" AND PRODUCT_PREFIX= '").append(pp).append("' ");
		
		if (projects!=null && !projects.isEmpty()){
			sql.append(" AND ( " );
			for (Iterator<String> iterator = projects.iterator(); iterator.hasNext();) {
				String proj =  iterator.next();
				sql.append(" PROJECT_NAME = '" ).append(proj.trim()).append("' ");
				if (iterator.hasNext())
					sql.append(" OR " );
			}
			sql.append(" )" );
		}
		// bug fix: count updates (rename)
		//sql.append(" AND OPERATION IN ('INSERT','DELETE')");
		sql.append(" AND DDLNAME = '").append(env.getTableDescMgr().getDDLName(node.getNodeId())).append("' ");
		sql.append(" AND SUBSET_NAME = '").append(node.getOldSubset().trim()).append("' ");
		sql.append(" GROUP BY OPERATION  ");
		rs = stmt.executeQuery(sql.toString());
		
		int insCount=0;
		int delCount=0;
		while (rs.next()){
			if (rs.getString(1).equals("DELETE"))
				delCount = rs.getInt(2);
			else
				insCount = rs.getInt(2);	// count both insert and update
		}
		
		return insCount-delCount;
	}
	
	private int getSourceRowCount(Node node,Statement stmt, ResultSet rs,Environment env) throws Exception{
		
		int sourceCount = 0;
		StringBuffer sql = new StringBuffer();
		sql.append("Select count(*) from ").append(env.getSchema()).append(".").append(env.getTableDescMgr().getDDLName(node.getNodeId()));
		sql.append(" where COMPANY_CODE = '").append(company).append("' ");
		sql.append(" and TABLE_SUBSET = '").append(node.getOldSubset().trim()).append("' ");
		rs = stmt.executeQuery(sql.toString());
		while (rs.next())
			sourceCount = rs.getInt(1);
		return sourceCount;
	}
	
	private void display(String msg) {
		out.println(msg, true);
	}
}