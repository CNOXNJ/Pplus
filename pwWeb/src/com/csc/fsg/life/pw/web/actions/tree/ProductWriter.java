/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.tree;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.StructureNode;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.avm.*;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderMERGEDX;
import com.csc.fsg.life.pw.web.controller.PWTask;

/**
 * Class ProductWriterThread
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: CCCV-D911, T0103, T0091, ENH961, ENH962 */
// CCCV-D911 pad spaces if company code is less than 3 chars
// ENH961 - set status in task.

public class ProductWriter {
	private Hashtable<String, String> _xaCache = new Hashtable<String, String>();

	private static final int TOKEN_LENGTH = 24;

	private static final String TAB = "\t";

	private static final String NEW_LINE = "\n";

	private User user = null;
	
	public ProductWriter(User user){
		this.user = user;
	}
	private String getXAQuery() {
		StringBuffer sb = new StringBuffer();
		sb
		        .append(" SELECT DISTINCT SECONDARY_TABLE_ID, SECNDRY_PTR_SUBSET, SECNDRY_TABLE_VAR ");
		sb
		        .append(" FROM  SESSION.MERGEDXA WHERE  COMPANY_CODE = ? AND PRODUCT_PREFIX = ?  ");
		sb.append(" AND PRIMARY_TABLE_ID = ? AND PRIMARY_PTR_SUBSET = ?  ");
		sb
		        .append(" ORDER BY SECONDARY_TABLE_ID, SECNDRY_PTR_SUBSET, SECNDRY_TABLE_VAR ");
		return sb.toString();
	}

	private String getPlanQuery(PlanCriteriaTO planCriteria) {
		return new SQLBuilderMERGEDX(planCriteria.getEnvironment(), planCriteria).buildSelectForWriterStatement();
	}
	/*
	private String getPlanQuery() {
		StringBuffer sb = new StringBuffer();
		sb
		        .append(" SELECT DISTINCT PLAN_CODE,PLAN_TYPE,ISSUE_STATE,LINE_OF_BUSINESS,EFFECTIVE_DATE ");
		sb
		        .append(" FROM SESSION.MERGEDX where company_code= ? AND CONCAT(PRODUCT_PREFIX,PRODUCT_SUFFIX)= ? ");
		sb
		        .append(" GROUP BY    PLAN_CODE,   PLAN_TYPE,   ISSUE_STATE,   LINE_OF_BUSINESS,   EFFECTIVE_DATE");
		sb
		        .append(" ORDER BY   PLAN_TYPE,  PLAN_CODE,      ISSUE_STATE,   LINE_OF_BUSINESS,   EFFECTIVE_DATE");
		return sb.toString();
	}
	*/

	private String getPointerQuery(PlanCriteriaTO planCriteria) {
		return new SQLBuilderMERGEDX(planCriteria.getEnvironment(), planCriteria).buildSelectTablePtrsForWriterStatement();
	}
	/*
	private String getPointerQuery(PlanObject plan) {

		StringBuffer query = new StringBuffer();
		query
		        .append("SELECT DISTINCT TABLE_PTR_ID,TABLE_PTR_SUBSET,TABLE_PTR_VAR FROM SESSION.MERGEDX WHERE ");
		query.append("COMPANY_CODE= '").append(plan.getCompany()).append("' ");
		query.append(" AND CONCAT(PRODUCT_PREFIX,PRODUCT_SUFFIX)='").append(
		        plan.getProductCode()).append("'");
		query.append(" AND PLAN_CODE='").append(plan.getPlanCode()).append("'");

		if (plan.getIssueState() != null)
			query.append(" AND ISSUE_STATE='").append(plan.getIssueState())
			        .append("'");
		if (plan.getLOB() != null)
			query.append(" AND LINE_OF_BUSINESS='").append(plan.getLOB())
			        .append("'");
		if (plan.getEffectiveDate() != null)
			query.append(" AND EFFECTIVE_DATE='").append(
			        plan.getEffectiveDate()).append("'");

		query.append(" ORDER BY TABLE_PTR_ID,TABLE_PTR_SUBSET,TABLE_PTR_VAR");
		return query.toString();
	}
	*/

	public PlanBuffer getStream(String env, String company, String product,
	        Connection conn, boolean isWithChanges, PWTask task) throws Exception {

		ResultSet rs = null;
		Statement stmt = null;
		PreparedStatement xaStmt = null;

		PlanBuffer buffer = new PlanBuffer();

		try {

			xaStmt = conn.prepareStatement(getXAQuery());
			// refactor plan sql.
			stmt = conn.createStatement();

			PlanCriteriaTO planCriteria = new PlanCriteriaTO();
			planCriteria.setCompanyCode(company);
			planCriteria.setProductCode(product);
			planCriteria.setViewChanges(isWithChanges);
			String sql = getPlanQuery(planCriteria);
			rs = stmt.executeQuery(sql);
			/*
			stmt = conn.prepareStatement(getPlanQuery());
			stmt.setString(1, company);
			stmt.setString(2, product);

			rs = stmt.executeQuery();
			*/
			while (rs.next()) {
				// refactor plan key.
				PlanRowTO planRow = new PlanRowTO(rs);
				planRow.setEnvironment(env);
				String planType = planRow.getPlanType();
				PlanCriteriaTO tmpPlan = new PlanCriteriaTO(planRow);
				tmpPlan.setViewChanges(isWithChanges);
				task.setStatus(0, "  Found " + tmpPlan.getPlanCode() + " plan" );
				String plan = writePlan(tmpPlan, conn, xaStmt, task);
				/*
				PlanObject planObj = new PlanObject(env,company,product,rs.getString(1),rs.getString(3),rs.getString(4),rs.getString(5),rs.getString(2));
				String planType = planObj.getPlanType();

				String plan = writePlan(planObj, conn, xaStmt);
				*/
				if (planType.equalsIgnoreCase("B") || planType.equalsIgnoreCase("H")) 
					buffer.appendBase(plan);
				else if (planType.equalsIgnoreCase("R"))
					buffer.appendRider(plan);
				else if (planType.equalsIgnoreCase("P"))
					buffer.appendArch(plan);
				else if (planType.equalsIgnoreCase("W"))
					buffer.appendPayout(plan);
			}
		} catch (Exception e) {
			throw e;
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			Utils.closePreparedStatement(xaStmt);
		}

		return buffer;
	}

	private String writePlan(PlanCriteriaTO planCriteria,Connection conn,
			PreparedStatement xaStmt, PWTask task) throws Exception {
		String productPrefix = planCriteria.getProductPrefix();
		String planType = planCriteria.getPlanType();
		
		StringBuffer buffer = new StringBuffer();
		if (!(productPrefix.equals("N") || productPrefix.equals("H"))) 
			buffer.append("0"+TAB+"4"+TAB);
		else
			buffer.append("0"+TAB+"3"+TAB);
		
		if (planType.trim().equals("W")){	
			buffer.append("24").append(TAB);                     
		} else if (!planType.trim().equals("R")){
			buffer.append("10").append(TAB);                     
		} else {
			buffer.append("11").append(TAB);                     
		}
		
		int tableAuth = Constants.NODE_ATTR_INQUIRY;
		if (user.isPermitted(planCriteria.getEnvironment(), planCriteria.getCompanyCode(), "000", PolicyConstants.UPDATE))
			tableAuth = Constants.NODE_ATTR_UPDATE;
		
		buffer.append(tableAuth).append(TAB);                     
		buffer.append(getDisplayName(planCriteria, conn)).append(TAB);
		buffer.append(planCriteria.getPlanKey(TAB));
		buffer.append(NEW_LINE);
		/*
		buffer.append(plan.getCompany()).append(TAB);                     
		buffer.append(plan.getProductPrefix()).append(TAB);                          
		buffer.append(plan.getProductSuffix()).append(TAB);                        
		buffer.append(plan.getPlanCode()).append(TAB);                   
		buffer.append(plan.getIssueState()).append(TAB);                 
		buffer.append(plan.getLOB()).append(TAB);                         
		buffer.append(plan.getEffectiveDate()).append(TAB);                   
		buffer.append(plan.getPlanType()).append(NEW_LINE);  
		*/
		ResultSet rs = null;
		Statement stmt = null;
		
	
		try {
			int level = 5;
			String sql = getPointerQuery(planCriteria);
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql);

			task.setStatus(0, "   Searching for Plan-oriented Tables");
			while (rs.next()) 
			{
				PlanRowTO planRow = new PlanRowTO(rs);
				
				planCriteria.setTablePtrId(planRow.getTablePtrId());
				planCriteria.setTablePtrVar(planRow.getTablePtrVar());
				planCriteria.setTablePtrSubset(planRow.getTablePtrSubset());
				
				String ddlName = EnvironmentManager.getInstance()
					.getEnvironment(planCriteria.getEnvironment())
					.getTableDescMgr().getDDLName(planCriteria.getTablePtrId());
				if (ddlName==null){
					continue;
				}
				
				String var = "";
				if ( planRow.getTablePtrVar().trim().length() > 0 )
					var += "~" + planRow.getTablePtrVar(); 
				//task.setStatus(0, "    Found Table " + ddlName + var);

				// ENH962 - use getStructureNode
				StructureNode sn = TreeUtils.getStructureNode(
						planCriteria.getProductPrefix(),
						planCriteria.getPlanType(), planCriteria.getTablePtrId(),
						planCriteria.getTablePtrVar(), "1", "0");
						
				String tablePrepend = sn.getTranslateText();
				if ( tablePrepend == null )
					tablePrepend = "";
				else if ( tablePrepend.length() > 0 )
					tablePrepend += " ";
				
				if ((productPrefix.equals("N") || productPrefix.equals("H"))) 
					level =4;
				tableAuth = Constants.NODE_ATTR_INQUIRY;
				if (user.isPermitted(planCriteria.getEnvironment(), planCriteria.getCompanyCode(), planCriteria.getTablePtrId(), PolicyConstants.UPDATE))
					tableAuth = Constants.NODE_ATTR_UPDATE;
					
				buffer.append(sn.getNodeId()+TAB+level+TAB);
				buffer.append("14").append(TAB);
				buffer.append(tableAuth);                         
				buffer.append(TAB);
				buffer.append((tablePrepend + AVManager.getTableName(planCriteria.getEnvironment(),ddlName)).trim()).append(TAB);
				buffer.append(ddlName).append(TAB);
				buffer.append(planCriteria.getTablePtrId()).append(TAB);
				buffer.append(planCriteria.getTablePtrVar()).append(TAB);
				buffer.append(planCriteria.getTablePtrSubset()).append(TAB);
				buffer.append(planCriteria.getCompanyCode()).append(TAB);
				buffer.append(planCriteria.getPlanKey("|")).append("|").append(TAB);
				buffer.append("F").append(TAB);
				buffer.append(NEW_LINE);
				
				
				writePointers(planCriteria, sn.getNodeId()+"", buffer, level, ddlName,xaStmt);
			}

			return buffer.toString();
		} catch (Exception e) {
			throw e;
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}

	}
	/*
	private String writePlan(PlanObject plan,Connection conn,PreparedStatement xaStmt) throws Exception {

		String productPrefix = plan.getProductPrefix();
		String planType = plan.getPlanType();

		StringBuffer buffer = new StringBuffer();
		if (!(productPrefix.equals("N") || productPrefix.equals("H")))
			buffer.append("0" + TAB + "4" + TAB);
		else
			buffer.append("0" + TAB + "3" + TAB);

		if (planType.trim().equals("W")) {
			buffer.append("24").append(TAB);
		} else if (!planType.trim().equals("R")) {
			buffer.append("10").append(TAB);
		} else {
			buffer.append("11").append(TAB);
		}

		buffer.append(Constants.NODE_ATTR_MANAGER).append(TAB);
		buffer.append(getDisplayName(plan, conn)).append(TAB);
		buffer.append(plan.getCompany()).append(TAB);
		buffer.append(plan.getProductPrefix()).append(TAB);
		buffer.append(plan.getProductSuffix()).append(TAB);
		buffer.append(plan.getPlanCode()).append(TAB);
		buffer.append(plan.getIssueState()).append(TAB);
		buffer.append(plan.getLOB()).append(TAB);
		buffer.append(plan.getEffectiveDate()).append(TAB);
		buffer.append(plan.getPlanType()).append(NEW_LINE);

		ResultSet rs = null;
		PreparedStatement ps = null;

		try {

			ps = conn.prepareStatement(getPointerQuery(plan));
			rs = ps.executeQuery();

			int level = 5;

			String tableId = null, tableSubset = null, tableVar = null, ddlName = null;

			while (rs.next()) {
				tableId = rs.getString(1);
				tableSubset = rs.getString(2);
				tableVar = rs.getString(3);

				
				ddlName = EnvironmentManager.getInstance()
								.getEnvironment(plan.getEnvironment())
								.getTableDescMgr().getDDLName(tableId);
				if (ddlName == null) {
					// System.out.println("Table "+tableId+" is not loaded" );
					continue;
				}
				String nodeId = TreeUtils.getNodeId(plan.getEnvironment(), plan
				        .getProductPrefix(), plan.getPlanType(), tableId,
				        tableVar, "1", "0");

				String tablePrepend = StructureTableCache.getInstance()
				        .getNodeTranslation(plan.getEnvironment(),
				                Integer.parseInt(nodeId));
				tablePrepend = (tablePrepend == null) ? "" : tablePrepend
				        .trim()
				        + " ";

				if ((productPrefix.equals("N") || productPrefix.equals("H")))
					level = 4;

				buffer.append(nodeId + TAB + level + TAB);
				buffer.append("14").append(TAB);
				buffer.append(Constants.NODE_ATTR_MANAGER);
				buffer.append(TAB);
				buffer.append(
				        (tablePrepend + AVManager.getTableName(plan
				                .getEnvironment(), ddlName)).trim())
				        .append(TAB);
				buffer.append(ddlName).append(TAB);
				buffer.append(tableId).append(TAB);
				buffer.append(tableVar).append(TAB);
				buffer.append(tableSubset).append(TAB);
				buffer.append(plan.getCompany()).append(TAB);
				buffer.append(plan.getPlanKey("|")).append("|").append(TAB);
				buffer.append("F").append(TAB);
				buffer.append(NEW_LINE);

				writePointers(plan, tableId, tableSubset, tableVar, nodeId,
				        buffer, level, ddlName, xaStmt);
			}

			return buffer.toString();
		} catch (Exception e) {
			throw e;
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
		}

	}
	*/

	private void writePointers(PlanCriteriaTO planCriteria, String parentNodeId, 
	        StringBuffer buffer, int level, String ddlName,
	        PreparedStatement xaStmt) throws Exception {
		String productPrefix = planCriteria.getProductPrefix();
		
		StringBuffer key = new StringBuffer(planCriteria.getCompanyCode()).append(productPrefix).append(planCriteria.getTablePtrId()).append(planCriteria.getTablePtrSubset()).append(planCriteria.getTablePtrVar());
		String xaValue = _xaCache.get(key.toString());
		
		if (xaValue != null) 
		{
			writePointersFromCache(new PlanCriteriaTO(planCriteria), parentNodeId, buffer, level, xaStmt, productPrefix, xaValue);
		} else 
		{
			
			ResultSet rs = null;
			StringBuffer value = new StringBuffer();
			try{
				
				xaStmt.setString(1, pad(planCriteria.getCompanyCode(),3));
				xaStmt.setString(2, planCriteria.getProductPrefix());
				xaStmt.setString(3, planCriteria.getTablePtrId());
				xaStmt.setString(4, planCriteria.getTablePtrSubset());

				rs = xaStmt.executeQuery();
				if (rs.next()) {
					do {
						// TT wmA SPR 6516 - pad company code
						value.append(pad(planCriteria.getCompanyCode(),3));
						value.append(planCriteria.getProductPrefix());
						value.append(rs.getString(1));
						value.append(rs.getString(2));
						value.append(rs.getString(3));
					} while (rs.next());
				} else {
					value.append("L");
				}
			} catch (Exception e) {
				throw e;
			} finally {
				Utils.closeResultSet(rs);
			}

			_xaCache.put(key.toString(), value.toString());
			writePointers(planCriteria, parentNodeId,  buffer, level, ddlName,xaStmt);
		}
	}
	/*
	private void writePointers(PlanObject plan,String tableId, String tableSubset,
								   String tableVar, String parentNodeId,
								   StringBuffer buffer, int level,String ddlName,PreparedStatement xaStmt)	throws Exception 
    {

		String productPrefix = plan.getProductPrefix();
		String valueDDLName = null, valueId = null, valueSubset = null, valueVar = null;

		StringBuffer key = new StringBuffer(plan.getCompany()).append(
		        productPrefix).append(tableId).append(tableSubset).append(
		        tableVar);
		String xaValue = (String) _xaCache.get(key.toString());

		if (xaValue != null) {
			writePointersFromCache(plan, parentNodeId, buffer, level, xaStmt,
			        productPrefix, xaValue);
		} else {

			ResultSet rs = null;
			StringBuffer value = new StringBuffer();
			try {

				xaStmt.setString(1, plan.getCompany());
				xaStmt.setString(2, plan.getProductPrefix());
				xaStmt.setString(3, tableId.trim());
				xaStmt.setString(4, tableSubset.trim());

				rs = xaStmt.executeQuery();
				if (rs.next()) {
					do {
						// V-D911 pad spaces if company code is less than 3 chars
						value.append(pad(plan.getCompany(),3));
						value.append(pad(plan.getProductPrefix(),1));
						value.append(pad(rs.getString(1),3));
						value.append(pad(rs.getString(2),16));
						value.append(pad(rs.getString(3),1));
						// end V-D911
					} while (rs.next());
				} else {
					value.append("L");
				}
			} catch (Exception e) {
				throw e;
			} finally {
				Utils.closeResultSet(rs);
			}

			_xaCache.put(key.toString(), value.toString());
			writePointers(plan, tableId, tableSubset, tableVar, parentNodeId,
			        buffer, level, ddlName, xaStmt);
		}

	}
*/
	
	/** V-D911 pad spaces if company code is less than 3 chars */
	private String pad(String s, int len) {
		String padding = "                                                                                                    ";
		return (s + padding).substring(0, len);
	}

	private void writePointersFromCache(PlanCriteriaTO planCriteria, String parentNodeId, StringBuffer buffer, int level, PreparedStatement xaStmt, String productPrefix, String xaValue) throws Exception {
		if (!(xaValue).equals("L"))    
		{
			int tokens = xaValue.length() / TOKEN_LENGTH;
			for (int i = 0; i < tokens; i++) 
			{
				String valueSt = xaValue.substring(i * TOKEN_LENGTH,(i + 1) * TOKEN_LENGTH);
				planCriteria.setTablePtrId(valueSt.substring(4, 7));
				planCriteria.setTablePtrSubset(valueSt.substring(7, 23));
				planCriteria.setTablePtrVar(valueSt.substring(23, 24));
				
				String valueDDLName = EnvironmentManager.getInstance()
					.getEnvironment(planCriteria.getEnvironment())
					.getTableDescMgr().getDDLName(planCriteria.getTablePtrId());
				if (valueDDLName==null)
				{
					continue;
				}
				
				int childLevel = level + 1;

				int tempLevel = childLevel;
				if ((productPrefix.equals("N") | productPrefix.equals("H"))) 
					tempLevel = childLevel-3;
				else
					tempLevel = childLevel-4;
											
				// ENH962 - use getStructureNode
				StructureNode sn = TreeUtils.getStructureNode(
						productPrefix, planCriteria.getPlanType(),
						planCriteria.getTablePtrId(), planCriteria.getTablePtrVar(),
						tempLevel+"", parentNodeId);
				String nodeId = sn.getNodeId() + "";
				
				String tablePrepend = sn.getTranslateText();
				if ( tablePrepend == null )
					tablePrepend = "";
				else if ( tablePrepend.length() > 0 )
					tablePrepend += " ";		
				
				String ddlName = EnvironmentManager.getInstance()
					.getEnvironment(planCriteria.getEnvironment())
					.getTableDescMgr().getDDLName(planCriteria.getTablePtrId());

				int tableAuth = Constants.NODE_ATTR_INQUIRY;
				if (user.isPermitted(planCriteria.getEnvironment(), planCriteria.getCompanyCode(), planCriteria.getTablePtrId(), PolicyConstants.UPDATE))
					tableAuth = Constants.NODE_ATTR_UPDATE;
				
				buffer.append(nodeId).append(TAB);
				buffer.append(childLevel).append(TAB);
				buffer.append("14").append(TAB);
				buffer.append(tableAuth);  
				buffer.append(TAB);
				buffer.append((tablePrepend + AVManager.getTableName(planCriteria.getEnvironment(),ddlName)).trim()).append(TAB);
				buffer.append(valueDDLName).append(TAB);
				buffer.append(planCriteria.getTablePtrId()).append(TAB);
				buffer.append(planCriteria.getTablePtrVar()).append(TAB);
				buffer.append(planCriteria.getTablePtrSubset()).append(TAB);
				buffer.append(planCriteria.getCompanyCode()).append(TAB);
				buffer.append(planCriteria.getPlanKey("|")).append("|").append(TAB);
				buffer.append("F").append(TAB);
				buffer.append(NEW_LINE);
				
				writePointers(planCriteria, nodeId, buffer, childLevel,valueDDLName,xaStmt);
			}
		}
	}
	/*
	private void writePointersFromCache(PlanObject plan, String parentNodeId,
	        StringBuffer buffer, int level, PreparedStatement xaStmt,
	        String productPrefix, String xaValue) throws Exception {
		if (!(xaValue).equals("L")) {
			int tokens = xaValue.length() / TOKEN_LENGTH;
			for (int i = 0; i < tokens; i++) {
				String valueSt = xaValue.substring(i * TOKEN_LENGTH, (i + 1)
				        * TOKEN_LENGTH);
				String valueId = valueSt.substring(4, 7);
				String valueSubset = valueSt.substring(7, 23);
				String valueVar = valueSt.substring(23, 24);

				String valueDDLName = EnvironmentManager.getInstance()
				.getEnvironment(plan.getEnvironment())
				.getTableDescMgr()
				        .getDDLName(valueId);
				if (valueDDLName == null) {
					// System.out.println("Table "+valueId+" is not loaded");
					continue;
				}

				String nodeId = null;
				int childLevel = level + 1;

				int tempLevel = childLevel;
				if ((productPrefix.equals("N") | productPrefix.equals("H")))
					tempLevel = childLevel - 3;
				else
					tempLevel = childLevel - 4;

				nodeId = TreeUtils.getNodeId(plan.getEnvironment(),
				        productPrefix, plan.getPlanType(), valueId, valueVar,
				        tempLevel + "", parentNodeId);

				String tablePrepend = StructureTableCache.getInstance()
				        .getNodeTranslation(plan.getEnvironment(),
				                Integer.parseInt(nodeId));
				tablePrepend = (tablePrepend == null) ? "" : tablePrepend
				        .trim()
				        + " ";

				buffer.append(nodeId).append(TAB);
				buffer.append(childLevel).append(TAB);
				buffer.append("14").append(TAB);
				buffer.append(Constants.NODE_ATTR_MANAGER);
				buffer.append(TAB);
				buffer.append(
				        (tablePrepend + AVManager.getTableName(plan
				                .getEnvironment(), EnvironmentManager.getInstance()
								.getEnvironment(plan.getEnvironment())
								.getTableDescMgr().getDDLName(valueId))).trim())
				        .append(TAB);
				buffer.append(valueDDLName).append(TAB);
				buffer.append(valueId).append(TAB);
				buffer.append(valueVar).append(TAB);
				buffer.append(valueSubset).append(TAB);
				buffer.append(plan.getCompany()).append(TAB);
				buffer.append(plan.getPlanKey("|")).append("|").append(TAB);
				buffer.append("F").append(TAB);
				buffer.append(NEW_LINE);

				writePointers(plan, valueId, valueSubset, valueVar, nodeId,
				        buffer, childLevel, valueDDLName, xaStmt);
			}
		}
	}
	*/

	private String getDisplayName(PlanCriteriaTO planCriteria, Connection conn) {
		String planName = null;
		try {
				planName = PlanNameAssistent.getPlanName(planCriteria,conn);
				if ((planName == null) || (planName.trim().equals(""))) 
			    	planName = planCriteria.getPlanCode();
		} catch (Exception e) {
			//IGNORE EXCEPTION
			planName = planCriteria.getPlanCode();
		}
		return planName;
	}
	/*
	private String getDisplayName(PlanObject pnc, Connection conn) {
		String displayName = null;
		try {
			String translation = PlanNameAssistent.getPlanName(pnc, conn);
			if ((translation != null) && (translation.trim().length() > 0))
				displayName = translation;
			else
				displayName = pnc.getPlanCode();
		} catch (Exception e) {
			// IGNORE EXCEPTION
			displayName = pnc.getPlanCode();
		}
		return (displayName);
	}
	*/
}
