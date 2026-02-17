/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io;

import java.sql.Connection;
import java.sql.Statement;
import java.util.ArrayList;


import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderT000X;

/* Modifications: T0103, T0091 */

/**
 * Class FilterPlanTable
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FilterPlanTable {

	
	private Environment environment;
	
	public FilterPlanTable(Environment environment){
		this.environment = environment;
	}


	public ArrayList<String> getNextPlanKey(PlanCriteriaTO planCriteria) throws Exception {
		String sql = new SQLBuilderT000X(planCriteria).buildSelectForFilterStatement();
		return getData(sql);
	}
	
	public ArrayList<String> getSubsets(PlanCriteriaTO planCriteria) throws Exception {
		String sql = new SQLBuilderT000X(planCriteria).buildSelectColumnStatement(PlanCriteriaTO.TABLE_PTR_SUBSET_NAME);
		return getData(sql);
	}

	// refactor plan key.
	/* @deprecated use getNextPlanKey(PlanCriteriaTO)
	public ArrayList getCompaniesForPlanType(String planType) throws Exception {

		ArrayList companies = new ArrayList(10);
		StringBuffer sqlString = null;

	
		sqlString = new StringBuffer();
		sqlString.append("SELECT DISTINCT COMPANY_CODE FROM "
		        +environment.getApplSchema() + ".T000X ");
		sqlString.append(" where ").append(" ENVIRONMENT = '");
		sqlString.append(environment.getId()).append("'");
		if ((planType != null) && (planType.trim().length() > 0)) {
			sqlString.append(" and plan_type='").append(planType).append(
			        "'");
		}
		companies = getData(sqlString.toString());
	 
		return companies;
	}
	public ArrayList getProductsForPlanType(String companyCode, String planType)
	        throws Exception {

		ArrayList products = new ArrayList(10);
		StringBuffer sqlString = null;


			sqlString = new StringBuffer();
			sqlString
			        .append("SELECT DISTINCT CONCAT(PRODUCT_PREFIX ,PRODUCT_SUFFIX) FROM "
			                + environment.getApplSchema()+ ".T000X ");
			sqlString.append(" where ").append(" ENVIRONMENT = '");
			sqlString.append(environment.getId()).append("'");
			sqlString.append(" and company_code='").append(companyCode).append(
			        "'");
			sqlString.append(" and plan_type='").append(planType).append("'");
			products = getData(sqlString.toString());

		return products;
	}
	public ArrayList getPlanCodesForPlanType(String companyCode,
	        String productPrefix, String productSuffix, String planType)
	        throws Exception {

		StringBuffer sqlString = null;
		ArrayList retVal;

		
			sqlString = new StringBuffer();
			sqlString.append(
			        "SELECT DISTINCT PLAN_CODE FROM " + environment.getApplSchema()
			                + ".T000X where ENVIRONMENT='").append(environment.getId())
			        .append("'");
			sqlString.append(" AND COMPANY_CODE = '").append(companyCode);
			sqlString.append("' AND PRODUCT_PREFIX = '").append(productPrefix);

			if (!productSuffix.trim().equals("*")) {
				sqlString.append("' AND PRODUCT_SUFFIX = '").append(
				        productSuffix);
			}
			sqlString.append("' AND PLAN_TYPE = '").append(planType)
			        .append("'");
			retVal = getData(sqlString.toString());
		
		return retVal;
	}
	public ArrayList getIssueStatesForPlanType(String companyCode,
	        String productPrefix, String productSuffix, String planCode,
	        String planType) throws Exception {

		StringBuffer sqlString = null;
		ArrayList retVal;

		
			sqlString = new StringBuffer();
			sqlString.append(
			        "SELECT DISTINCT ISSUE_STATE FROM "
			                + environment.getApplSchema()
			                + ".T000X where ENVIRONMENT = '").append(environment.getId())
			        .append("'");
			sqlString.append(" AND COMPANY_CODE = '").append(companyCode);
			sqlString.append("' AND PRODUCT_PREFIX = '").append(productPrefix);
			if (!productSuffix.trim().equals("*")) {
				sqlString.append("' AND PRODUCT_SUFFIX = '").append(
				        productSuffix);
			}
			sqlString.append("' AND PLAN_CODE = '").append(planCode);
			sqlString.append("' AND PLAN_TYPE = '").append(planType)
			        .append("'");
			retVal = getData(sqlString.toString());
		
		return retVal;
	}
	public ArrayList getLobForPlanType(String companyCode,
	        String productPrefix, String productSuffix, String planCode,
	        String issueState, String planType) throws Exception {

		StringBuffer sqlString = null;
		ArrayList retVal;

	
			sqlString = new StringBuffer();
			sqlString.append(
			        "SELECT DISTINCT LINE_OF_BUSINESS FROM "
			                + environment.getApplSchema()
			                + ".T000X where ENVIRONMENT = '").append(environment.getId());
			sqlString.append("' AND COMPANY_CODE = '").append(companyCode);
			sqlString.append("' AND PRODUCT_PREFIX = '").append(productPrefix);
			if (!productSuffix.trim().equals("*")) {
				sqlString.append("' AND PRODUCT_SUFFIX = '").append(
				        productSuffix);
			}
			sqlString.append("' AND PLAN_CODE = '").append(planCode);
			if (!issueState.startsWith("*")) {
				sqlString.append("' AND ISSUE_STATE = '").append(issueState);
			}
			sqlString.append("' AND PLAN_TYPE = '").append(planType)
			        .append("'");
			retVal = getData(sqlString.toString());
	
		return retVal;
	}
	public ArrayList getEffectiveDatesForPlanType(String companyCode,
	        String productPrefix, String productSuffix, String planCode,
	        String issueState, String lob, String planType) throws Exception {

		StringBuffer sqlString = null;
		ArrayList retVal;

		
			sqlString = new StringBuffer();
			sqlString.append(
			        "SELECT DISTINCT EFFECTIVE_DATE FROM "
			                + environment.getApplSchema()
			                + ".T000X where ENVIRONMENT = '").append(environment.getId());
			sqlString.append("' AND COMPANY_CODE = '").append(companyCode);
			sqlString.append("' AND PRODUCT_PREFIX = '").append(productPrefix);
			if (!productSuffix.trim().equals("*")) {
				sqlString.append("' AND PRODUCT_SUFFIX = '").append(
				        productSuffix);
			}
			sqlString.append("' AND PLAN_CODE = '").append(planCode);
			if (!issueState.startsWith("*")) {
				sqlString.append("' AND ISSUE_STATE = '").append(issueState);
			}
			if (!lob.startsWith("*")) {
				sqlString.append("' AND LINE_OF_BUSINESS = '").append(lob);
			}
			sqlString.append("' AND PLAN_TYPE = '").append(planType)
			        .append("'");
			retVal = getData(sqlString.toString());
		
		return retVal;
	}
	public ArrayList getSubsetsForPlan(String companyCode,
	        String productPrefix, String productSuffix, String planCode,
	        String issueState, String lob, String effDate, String planType,
	        String tblId) throws Exception {

		StringBuffer sqlString = null;
		ArrayList retVal;

		
			sqlString = new StringBuffer();
			sqlString.append("SELECT DISTINCT TABLE_PTR_SUBSET FROM "
			        + environment.getApplSchema() + ".T000X");
			sqlString.append(" WHERE ENVIRONMENT = '").append(environment.getId());
			sqlString.append("' AND COMPANY_CODE = '").append(companyCode);
			sqlString.append("' AND PRODUCT_PREFIX = '").append(productPrefix);
			if (!productSuffix.trim().equals("*")) {
				sqlString.append("' AND PRODUCT_SUFFIX = '").append(
				        productSuffix);
			}
			sqlString.append("' AND PLAN_CODE = '").append(planCode);
			if (!issueState.startsWith("*")) {
				sqlString.append("' AND ISSUE_STATE = '").append(issueState);
			}
			if (!lob.startsWith("*")) {
				sqlString.append("' AND LINE_OF_BUSINESS = '").append(lob);
			}
			sqlString.append("' AND EFFECTIVE_DATE = '").append(effDate);
			sqlString.append("' AND TABLE_PTR_ID = '").append(tblId);
			sqlString.append("' AND PLAN_TYPE = '").append(planType)
			        .append("'");
			retVal = getData(sqlString.toString());
		
		return retVal;
	}
	*/
	
	private ArrayList<String> getData(String sqlString) throws Exception {

		ArrayList<String> retVal = new ArrayList<String>(10);
		Connection con = null;
		Statement stmt = null;
		java.sql.ResultSet rs = null;

		try {
			con = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sqlString);
			while (rs.next())
				retVal.add(rs.getString(1).trim());
		
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}
		return retVal;
	}
}
