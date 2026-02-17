/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.*;


import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderT000X;

/* Modifications: T0103, T0091 , CCCV-E768*/

/**
 * Class PlanRowRetriever
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PlanRowRetriever {

	private Environment environment = null;

	
	public PlanRowRetriever(Environment environment) {
		this.environment = environment;
	}

	public ArrayList<PlanRowTO> getPlanRowsFor(PlanCriteriaTO planCriteria) throws Exception{
		return getRowsForQuery(new SQLBuilderT000X(planCriteria).buildSelectAllStatement());
	}
	
	public ArrayList<PlanRowTO> getPlanRowsForIRT(PlanCriteriaTO planCriteria) throws Exception{
		if (HighValueHandler.isAllAsterisks(planCriteria.getProductPrefix())) {
			planCriteria.setProductPrefix("'A','U'");
		}
		return getPlanRowsFor(planCriteria);
	}

	public ArrayList<PlanRowTO> getPlanRowsForIRU(PlanCriteriaTO planCriteria, String purpose) throws Exception {
		if (HighValueHandler.isAllAsterisks(planCriteria.getProductPrefix())) {
			planCriteria.setProductPrefix("'A','U'");
		}
		planCriteria.setPlanType("B");
		if (purpose.equalsIgnoreCase("Funds")) {
			planCriteria.setTablePtrId("010");
		} else if (purpose.equalsIgnoreCase("IssueState")
				|| purpose.equalsIgnoreCase("Finish")) {
			planCriteria.setTablePtrId("'010','024'");
		}
		return getPlanRowsFor(planCriteria);
	}

	public ArrayList<PlanRowTO> getPlanSubsetsFor(PlanCriteriaTO planCriteria) throws Exception {
		return getPlanRowsFor(planCriteria);
	}
	
	private ArrayList<PlanRowTO> getRowsForQuery(String query) throws Exception{

		Connection connection = null;
		ResultSet rs = null;
		Statement st = null;
		ArrayList<PlanRowTO> planRows = new ArrayList<PlanRowTO>();
		try {
			connection = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);

			if (connection == null) {
				throw new SQLException("FATAL ERROR!!!...Could not get connection");
			}

			st = connection.createStatement();

			rs = st.executeQuery(query);

			while (rs.next()) {
				planRows.add(new PlanRowTO(rs));
			}
			/*
			Vector planRowKeys = new Vector();
			String planRowKey = null;
			while (rs.next()) {
				planRow = new PlanRowTO(rs);
				planRowKey = planRow.getPlanRowKey("|");
				if (!planRowKeys.contains(planRowKey)) {
					planRows.add(planRow);
					planRowKeys.add(planRowKey);
				}
			}
	 */
	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(st);
			DBConnMgr.getInstance().releaseConnection(connection);
		}

		return planRows;
	}

	// refactor plan key.
	/*
	public ArrayList getPlanRowsFor(String companyCode, String productCode,
	        String planType) throws Exception{

		ArrayList planRows = new ArrayList();
		String prodPre = productCode.trim().substring(0, 1);
		String prodSuf = productCode.trim().substring(1, 2);

		StringBuffer query = null;

		query = new StringBuffer(
		        "select plan_code,product_prefix,product_suffix,issue_state,line_of_business,effective_date,plan_type from ");
		query.append(environment.getApplSchema()+ ".T000X where environment = '"
		        + environment.getId()+ "' and  company_code='");
		query.append(companyCode.trim() + "'");

		if (HighValueHandler.isAllAsterisks(prodSuf)) {
			query.append(" and product_prefix = '" + prodPre + "' ");
		} else {
			query.append(" and product_prefix = '" + prodPre
			        + "' and product_suffix = '" + prodSuf + "'");
		}

		if (!planType.equals("NONE")) {
			query.append(" and plan_type = 'B'");
			planRows = getRowsForQuery(query.toString(), "PLANS");
		} else {
			planRows = getRowsForQuery(query.toString(), "PAC");
		}

		return planRows;
	}

	public ArrayList getPlanRowsForIRT(String companyCode, String productCode) throws Exception{

		ArrayList planRows = new ArrayList();
		String prodPre = productCode.trim().substring(0, 1);
		String prodSuf = productCode.trim().substring(1, 2);

		StringBuffer query = null;

		query = new StringBuffer(
		        "select plan_code,product_prefix,product_suffix,issue_state,line_of_business,effective_date,plan_type,table_ptr_id,table_ptr_subset from ");
		query.append(environment.getApplSchema() + ".T000X where environment = '"
		        +  environment.getId() + "' and company_code='");
		query.append(companyCode.trim() + "'");

		if (HighValueHandler.isAllAsterisks(prodPre)) {
			// if (prodPre.equals(ASTERISK)) {
			query.append("and product_prefix in ('A' , 'U') ");
		} else {
			// if (prodSuf.equals(ASTERISK)) {
			if (HighValueHandler.isAllAsterisks(prodSuf)) {
				query.append(" and product_prefix = '" + prodPre + "' ");
			} else {
				query.append(" and product_prefix = '" + prodPre
				        + "' and product_suffix = '" + prodSuf + "'");
			}
		}

		planRows = getRowsForQuery(query.toString(), "IRT");
		return planRows;
	}
	public ArrayList getPlanRowsForIRU(String companyCode, String productCode,
	        String purpose) throws Exception{

		ArrayList planRows = new ArrayList();
		String prodPre = productCode.trim().substring(0, 1);
		String prodSuf = productCode.trim().substring(1, 2);

		StringBuffer query = null;

		query = new StringBuffer(
		        "select plan_code,product_prefix,product_suffix,issue_state,line_of_business,effective_date,plan_type,table_ptr_id,table_ptr_subset from ");
		query.append(environment.getApplSchema()+ ".T000X where environment = '"
		        + environment.getId() + "' and company_code='");
		query.append(companyCode.trim() + "'");

		// if (prodPre.equals(ASTERISK)) {
		if (HighValueHandler.isAllAsterisks(prodPre)) {
			query.append("and product_prefix in ('A' , 'U') ");
		} else {
			// if (prodSuf.equals(ASTERISK)) {
			if (HighValueHandler.isAllAsterisks(prodSuf)) {
				query.append(" and product_prefix = '" + prodPre + "' ");
			} else {
				query.append(" and product_prefix = '" + prodPre
				        + "' and product_suffix = '" + prodSuf + "'");
			}
		}

		query.append(" and plan_type = 'B'");

		if (purpose.equalsIgnoreCase("Funds")) {
			query.append(" and table_ptr_id = '010' ");
		} else if (purpose.equalsIgnoreCase("IssueState")
		        || purpose.equalsIgnoreCase("Finish")) {
			query.append(" and table_ptr_id in ( '010', '024' ) ");
		}

		planRows = getRowsForQuery(query.toString(), "IRT");

		return planRows;
	}
	public ArrayList getPlanSubsetsFor(String companyCode,
	        String productPrefix, String planType) throws Exception{

		StringBuffer query = null;

		query = new StringBuffer(
		        "select plan_code,product_prefix,product_suffix,issue_state,line_of_business,effective_date,table_ptr_subset from ");
		query.append( environment.getApplSchema() + ".T000X where environment = '"
		        +  environment.getId() + "' and company_code='");
		query.append(companyCode.trim() + "'");
		query
		        .append(" and product_prefix = 'U' and plan_type = 'B' and table_ptr_id = '065' and table_ptr_var = 'Z' ");

		ArrayList planRows = new ArrayList();

		planRows = getRowsForQuery(query.toString(), "SUBSETS");

		return planRows;

	}

	private ArrayList getRowsForQuery(String query, String purpose) throws Exception{

		Connection connection = null;
		ResultSet rs = null;
		Statement st = null;
		ArrayList resultList = new ArrayList();
		
		try {
		
			connection = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);

			st = connection.createStatement();

			rs = st.executeQuery(query);

			if (purpose.equals("PAC")) {

				while (rs.next()) {
					String plan = rs.getString("PRODUCT_PREFIX")
					        + rs.getString("PRODUCT_SUFFIX") + "\t"
					        + rs.getString("PLAN_CODE") + "\t"
					        + rs.getString("ISSUE_STATE") + "\t"
					        + rs.getString("LINE_OF_BUSINESS") + "\t"
					        + rs.getString("EFFECTIVE_DATE") + "\t"
					        + rs.getString("PLAN_TYPE");

					if (!resultList.contains(plan)) {
						resultList.add(plan);
					}
				}
			} else if (purpose.equals("IRT")) {

				int i = 0;

				while (rs.next()) {
					String plan = rs.getString("PRODUCT_PREFIX")
					        + rs.getString("PRODUCT_SUFFIX") + "\t"
					        + rs.getString("PLAN_CODE") + "\t"
					        + rs.getString("ISSUE_STATE") + "\t"
					        + rs.getString("LINE_OF_BUSINESS") + "\t"
					        + rs.getString("EFFECTIVE_DATE") + "\t"
					        + rs.getString("PLAN_TYPE") + "\t"
					        + rs.getString("TABLE_PTR_ID") + "\t"
					        + rs.getString("TABLE_PTR_SUBSET");

					if (!resultList.contains(plan)) {
						resultList.add(plan);
					}
					i++;
				}
			} else if (purpose.equals("PLANS")) {

				while (rs.next()) {
					String plan = rs.getString("PRODUCT_PREFIX")
					        + rs.getString("PRODUCT_SUFFIX") + "\t"
					        + rs.getString("PLAN_CODE") + "\t"
					        + rs.getString("ISSUE_STATE") + "\t"
					        + rs.getString("LINE_OF_BUSINESS") + "\t"
					        + rs.getString("EFFECTIVE_DATE");

					if (!resultList.contains(plan)) {
						resultList.add(plan);
					}
				}
			} else if (purpose.equals("SUBSETS")) {
				while (rs.next()) {
					String plan = rs.getString("PRODUCT_PREFIX")
					        + rs.getString("PRODUCT_SUFFIX") + "\t"
					        + rs.getString("PLAN_CODE") + "\t"
					        + rs.getString("LINE_OF_BUSINESS") + "\t"
					        + rs.getString("ISSUE_STATE") + "\t"
					        + rs.getString("EFFECTIVE_DATE") + "\t"
					        + rs.getString("TABLE_PTR_SUBSET");

					if (!resultList.contains(plan)) {
						resultList.add(plan);
					}
				}
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(st);
			DBConnMgr.getInstance().releaseConnection(connection);
		}

		return resultList;
	}
	*/
}
