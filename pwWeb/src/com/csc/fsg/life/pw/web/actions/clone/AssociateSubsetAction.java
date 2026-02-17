package com.csc.fsg.life.pw.web.actions.clone;

import java.sql.*;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderPLANWIP;

/* Modifications: ENH761, T0103, T0093, T0091, ENH961, CCCV-E768, PPLUSBASEIXX-2787*/
// ENH961 - use InfoException

// refactor plan key
public class AssociateSubsetAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(AssociateSubsetAction.class
	        .getPackage().getName());
	
	// refactor plan key.
	public void process(IRequest reqObj, IResponse res) throws Exception {
		
		HashMap req = reqObj.getRequest();

		String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		
		String replace_subset = getRequestParam(req, "replace_subset");
		String replace_var = getRequestParam(req, "replace_variation");
		
		String isLevelOneDrop = getRequestParam(req, "isLevelOne");
		String parentTableId = getRequestParam(req, "parent_table_id");
		String parentSubset = getRequestParam(req, "parent_subset");
		String updateParentStr = getRequestParam(req, "updateParent");
		boolean updateParent = updateParentStr!=null && updateParentStr.equals("Y");

		String isOrphan = getRequestParam(req, "isOrphan");
		
		// TT wmA SPR 6473
		_log.info("User " + planCriteria.getUserName() + " is associating a subset. key=<" + planCriteria.getFullPlanKey("|") + ">");
		_log.info("parentTable=" + parentTableId + " parentSubset=" + parentSubset
				+ " replaceSubset=" + replace_subset + " replaceVar=" + replace_var
				+ " updateParent=" + updateParentStr + " isOrphan=" + isOrphan);
		
		DBConnMgr dbconn = null;
		Connection wipConn = null;
	//	PreparedStatement ps = null;
		StringBuffer results = new StringBuffer();
		
		try {

			dbconn = DBConnMgr.getInstance();
			wipConn = dbconn.getConnection(planCriteria.getEnvironment(),DBConnMgr.APPL);
			wipConn.setAutoCommit(false);
			
			PlanCriteriaTO replacePlan = new PlanCriteriaTO(planCriteria);
			replacePlan.setTablePtrSubset(replace_subset);
			replacePlan.setTablePtrVar(replace_var);

			if (isLevelOneDrop.equals("true")) {
				if (replace_subset!=null){
					
					WIPRows planRows = getPlanWIPRows(wipConn,replacePlan); //should get only one row
					if (planRows.size()>0){ 
						Iterator it = planRows.iterator();
						while ( it.hasNext() ) {
							PlanWIPRow wipRow = (PlanWIPRow) it.next(); 
							if ( !wipRow.getProjectName().trim().equals(replacePlan.getProjectName().trim()) ) {
								throw new InfoException("Table " + replacePlan.getTablePtrId() + " subset " + replace_subset.trim()
										+ " cannot be associated because of conflicts with existing WIP changes under project "
										+ wipRow.getProjectName().trim() + ".");
							}
							
							if (wipRow.getOperation().equals(Constants.INSERT_OPERATION))
							{							
								Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
								replacePlan.setViewChanges(true);
								boolean isShared = new WhereUsedAssistent(environment).isSharedSubset(wipConn, replacePlan);
								
								// T0093 - Don't delete plan wip row until after shared check
								deleteWIPRow(wipConn,wipRow);
								
								if (!isShared){
									/*
									String isInWIPQuery = getQueryTocheckIfSubsetInWIP(replacePlan);
									ps = wipConn.prepareStatement(isInWIPQuery);
									int count= ps.executeUpdate();
									Utils.closePreparedStatement(ps);
									if (count==0){
										String indexQuery = getIndexInsertQuery(replacePlan);
										ps = wipConn.prepareStatement(indexQuery);
										ps.executeUpdate();
										Utils.closePreparedStatement(ps);
									}
									*/
									// T0093 - use IndexWIPAssistant
									IndexWIPAssistant iwa = new IndexWIPAssistant(replacePlan, wipConn);
									WIPRows indexWipRows = iwa.createOrphan(replacePlan.getTablePtrId(),
											replacePlan.getTablePtrSubset());
									if ( indexWipRows.size() > 0 )
										indexWipRows.saveToWIPAsBatch(wipConn);
								}
								insertNewPlanPointer(planCriteria, wipConn);
							}else if (wipRow.getOperation().equals(Constants.UPDATE_OPERATION)){
								replace_subset = wipRow.getOldPtrSubset();
								replace_var = wipRow.getOldPtrVar();
								replacePlan.setTablePtrSubset(replace_subset);
								replacePlan.setTablePtrVar(replace_var);
								// V1 SPR 85 - Possible orphan is current subset
								PlanCriteriaTO orphanPlan = new PlanCriteriaTO(planCriteria);
								orphanPlan.setTablePtrSubset(wipRow.getTablePtrSubset());
								orphanPlan.setTablePtrVar(wipRow.getTablePtrVar());

								deleteWIPRow(wipConn,wipRow);

								replaceExistingPlanPointer(planCriteria, replacePlan, orphanPlan, wipConn);
							}
						}
					}else{
						// V1 SPR 85 - Possible orphan is replace subset
						PlanCriteriaTO orphanPlan = new PlanCriteriaTO(planCriteria);
						orphanPlan.setTablePtrSubset(replace_subset);
						orphanPlan.setTablePtrVar(replace_var);
						replaceExistingPlanPointer(planCriteria, replacePlan, orphanPlan, wipConn);
					}
				}else{
					// not replacing a subset
					WIPRows planRows = getPlanWIPRows(wipConn, planCriteria); //should get only one row
					Iterator it = planRows.iterator();
					if ( it.hasNext() ) {
						PlanWIPRow wipRow = (PlanWIPRow) it.next(); 
						if ( !wipRow.getProjectName().trim().equals(planCriteria.getProjectName().trim()) ) {
							throw new InfoException(planCriteria.getTablePtrId() + " subset " + planCriteria.getTablePtrSubset().trim() + " cannot be associated because it has existing WIP changes under another project.");
						}
						deleteWIPRow(wipConn,wipRow);
					}
					insertNewPlanPointer(planCriteria, wipConn);
				}
				
				if (isOrphan.equals("true")){
					/*
					String isInWIPQuery = getQueryTocheckIfSubsetInWIP(planCriteria);
					_log.debug(isInWIPQuery);
					ps = wipConn.prepareStatement(isInWIPQuery);
					int count= ps.executeUpdate();
					
					_log.debug("Orphan Subset is in WIP "+(count>0));
					if (count==0){
						// V1 SPR 79 - pass blank for variation
						String indexQuery = getIndexDeleteQuery(planCriteria);
						_log.debug(indexQuery);
						ps = wipConn.prepareStatement(indexQuery);
						ps.execute();
					}
					*/
					// T0093 - use IndexWIPAssistant
					IndexWIPAssistant iwa = new IndexWIPAssistant(planCriteria, wipConn);
					WIPRows indexWipRows = iwa.deleteOrphan(planCriteria.getTablePtrId(),
							planCriteria.getTablePtrSubset());
					if ( indexWipRows.size() > 0 )
						indexWipRows.saveToWIPAsBatch(wipConn);
				}
				
			} else if ( updateParent ){	// > level 1
				String envId = planCriteria.getEnvironment();
				String company = planCriteria.getCompanyCode();
				String productPrefix = planCriteria.getProductPrefix();
				
				Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
				TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(parentTableId);
				
				String pointerColumnName = "";
				if (environment.isCompDesigner()){
					for (int i = 0; i < td.getColumnDescriptors().size(); i++) {
						ColumnDescriptor cd = td.getColumnDescriptors().get(i);
						if(cd.getMetaData().getTableId("")!= null && cd.getMetaData().getTableId("").equalsIgnoreCase(planCriteria.getTablePtrId())){
							pointerColumnName=pointerColumnName+","+cd.getDbColumnName();
					    }
					}
					pointerColumnName = pointerColumnName.substring(1,pointerColumnName.length());
				}else
				    pointerColumnName = (td.getPointerColumnFor(planCriteria.getTablePtrId(), planCriteria.getTablePtrVar())).getDbColumnName();
				
				// T0093 - no longer required
				//wipConn.setAutoCommit(true);
				boolean changesInWIP = false;
				changesInWIP = UpdateParentPointers.areChangesInWIP(wipConn, envId, company, parentTableId, parentSubset, pointerColumnName, replace_subset);
				if (!changesInWIP){
					results.append(UpdateParentPointers.updateParentPtrs(wipConn, envId, company, productPrefix,
							parentTableId, parentSubset, pointerColumnName, replace_subset,
							planCriteria.getTablePtrSubset(), planCriteria.getProjectName(),
							planCriteria.getUserName()));
				}else
				{
					results.append(td.getTableName()+" table changes are pending in the WIP.");
				}
			}					

			wipConn.commit();
					
		}catch (Exception e) {
			wipConn.rollback();
			_log.debug("Rolled Back changes");
			throw WrapperException.wrap(e);
		}finally{
		//	Utils.closePreparedStatement(ps);
			dbconn.releaseConnection(wipConn);
		}

		res.print(results.toString());
	}

	private void insertNewPlanPointer(PlanCriteriaTO planCriteria, Connection wipConn) throws SQLException {
		PreparedStatement ps = null;
		try{
			String planQuery = getPlanInsertQuery(planCriteria);
			_log.debug(planQuery);
			ps = wipConn.prepareStatement(planQuery);
			ps.setString(1, planCriteria.getTablePtrId().trim());
			ps.setString(2, planCriteria.getTablePtrVar().trim());
			ps.setString(3, planCriteria.getTablePtrSubset().trim());
			ps.setString(4, planCriteria.getTablePtrId().trim());
			ps.setString(5, planCriteria.getTablePtrVar().trim());
			ps.setString(6, planCriteria.getTablePtrSubset().trim());
			ps.setString(7, new Long(System.currentTimeMillis()).toString());
			ps.executeUpdate();
		}finally{
			Utils.closePreparedStatement(ps);	
		}
	}

	private void replaceExistingPlanPointer(PlanCriteriaTO newPlan, PlanCriteriaTO replacePlan,
			PlanCriteriaTO orphanPlan, Connection wipConn) throws Exception
	{
		PreparedStatement ps = null;
		try
		{
			// V1 SPR 85 - orphan could be different than replace subset
			Environment environment = EnvironmentManager.getInstance().getEnvironment(newPlan.getEnvironment());
			orphanPlan.setViewChanges(true);
			boolean isShared = new WhereUsedAssistent(environment).isSharedSubset(wipConn, orphanPlan);
			
			String planQuery = getPlanUpdateQuery(newPlan);
			ps = wipConn.prepareStatement(planQuery);
			ps.setString(1, newPlan.getTablePtrId().trim());
			ps.setString(2, newPlan.getTablePtrVar().trim());
			ps.setString(3, newPlan.getTablePtrSubset().trim());
			ps.setString(4, replacePlan.getTablePtrId().trim());
			ps.setString(5, replacePlan.getTablePtrVar().trim());
			ps.setString(6, replacePlan.getTablePtrSubset().trim());
			ps.setString(7, new Long(System.currentTimeMillis()).toString());

			ps.executeUpdate();
						
			if (!isShared){
				/*
				Utils.closePreparedStatement(ps);
				String indexQuery = getIndexInsertQuery(orphanPlan);
				ps = wipConn.prepareStatement(indexQuery);
				ps.executeUpdate();
				*/
				// T0093 - use IndexWIPAssistant
				IndexWIPAssistant iwa = new IndexWIPAssistant(orphanPlan, wipConn);
				WIPRows indexWipRows = iwa.createOrphan(orphanPlan.getTablePtrId(),
						orphanPlan.getTablePtrSubset());
				if ( indexWipRows.size() > 0 )
					indexWipRows.saveToWIPAsBatch(wipConn);
			}
		}finally{
			Utils.closePreparedStatement(ps);	
		}
	}
	
	
	/*
	private String getQueryTocheckIfSubsetInWIP(PlanCriteriaTO planCriteria) {

		String envId = planCriteria.getEnvironment();
		String company = planCriteria.getCompanyCode();
		String productPrefix = planCriteria.getProductPrefix();
		String tableId = planCriteria.getTablePtrId();
		String subset = planCriteria.getTablePtrSubset();
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		
		StringBuffer indexQuery = new StringBuffer("Delete from " + environment.getApplSchema() + ".INDEXWIP ");
		indexQuery.append(" where  ENVIRONMENT = '"+envId+"' AND COMPANY_CODE = '"+company+"' AND  PRODUCT_PREFIX =  '"+productPrefix+"' AND ");
		indexQuery.append(" SECONDARY_TABLE_ID =  '"+tableId+"' AND SECNDRY_PTR_SUBSET =  '"+subset+"'  ");
		indexQuery.append(" AND PRIMARY_TABLE_ID = '' AND PRIMARY_PTR_SUBSET =  ''");
		
		return indexQuery.toString();
	}
	*/
	
	private String getPlanUpdateQuery(PlanCriteriaTO newPlan) {
		PlanCriteriaTO tmpPlan = new PlanCriteriaTO(newPlan);
		tmpPlan.setTablePtrId("");
		tmpPlan.setTablePtrSubset("");
		tmpPlan.setTablePtrVar("");
		return new SQLBuilderPLANWIP(tmpPlan).buildInsertStatement(Constants.UPDATE_OPERATION);
	}
	
	
	private String getPlanInsertQuery(PlanCriteriaTO plan) {
		PlanCriteriaTO tmpPlan = new PlanCriteriaTO(plan);
		tmpPlan.setTablePtrId("");
		tmpPlan.setTablePtrSubset("");
		tmpPlan.setTablePtrVar("");
		return new SQLBuilderPLANWIP(tmpPlan).buildInsertStatement(Constants.INSERT_OPERATION);
	}
	
//	private String pad(String s, int len) {
//		String padding = "                                                                                                    ";
//		return (s + padding).substring(0, len);
//	}
			
	private void deleteWIPRow(Connection conn, PlanWIPRow prow) throws Exception{
		// refactor plan key
		WIPRows wipRows = new WIPRows();
		prow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
		wipRows.add(prow);
		wipRows.saveToWIPAsBatch(conn);
		/*
		Environment environment = EnvironmentManager.getInstance().getEnvironment(prow.getEnvironment());
		StringBuffer planWIPQuery = new StringBuffer("Delete from " + environment.getApplSchema() + ".PLANWIP WHERE ");
		planWIPQuery.append(" ENVIRONMENT= '"+prow.getEnvironment().trim()+"' AND COMPANY_CODE= '"+prow.getCompanyCode()+"' AND PRODUCT_PREFIX= '"+prow.getProductPrefix()+"' AND PRODUCT_SUFFIX= '"+prow.getProductSuffix()+"' ");
		planWIPQuery.append(" AND PLAN_CODE= '"+prow.getPlanCode()+"' AND ISSUE_STATE=  '"+prow.getIssueState()+"' AND LINE_OF_BUSINESS= '"+prow.getLob()+"' AND EFFECTIVE_DATE= '"+prow.getEffDate()+"' " );
		planWIPQuery.append(" AND PLAN_TYPE= '"+prow.getPlanType()+"' AND TABLE_PTR_ID= '"+prow.getTablePtrId()+"' AND TABLE_PTR_VAR= '"+prow.getTablePtrVar()+"' AND TABLE_PTR_SUBSET= '"+prow.getTablePtrSubset()+"' ");
		Statement st = null;
		try{
			st = conn.createStatement();
			st.executeUpdate(planWIPQuery.toString());

		}finally {
			Utils.closeStatement(st);
		}
		*/
	}
		
	private WIPRows getPlanWIPRows(Connection conn,PlanCriteriaTO plan) throws Exception {

		WIPTableFilter wipFilter = new WIPTableFilter(plan);
		wipFilter.setProjectNames(null);
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement(Constants.TABLE_ZERO_ID);
		wipFilter.setTableIds(tableIds);
		WIPRows wipRows = new WIPRows(conn,wipFilter, null, false);
		return wipRows;
	}

	// refactor plan key.
	/*
	public void process(IRequest reqObj, IResponse res) throws Exception {
		
		HashMap req = reqObj.getRequest();

		String envId = getRequestParam(req, "environment");
		String tableId = getRequestParam(req, "table_id");
		String subset = getRequestParam(req, "source_subset");
		String variation = getRequestParam(req, "tbl_variance");
		String project = getRequestParam(req, "project_name").toUpperCase();
		String userId = getRequestParam(req, "user_id");
		String planKey = getRequestParam(req, "plankey");
		
		String replace_subset = getRequestParam(req, "replace_subset");
		String replace_var = getRequestParam(req, "replace_variation");
		
		PlanObject plan = new PlanObject();
		plan.setEnvironment(envId);
		plan.setPlanKeyFields(planKey, "|");
		
		DBConnMgr dbconn = null;
		Connection wipConn = null;
		PreparedStatement ps = null;
		try {

			dbconn = DBConnMgr.getInstance();
			wipConn = dbconn.getConnection(envId,DBConnMgr.APPL);
			wipConn.setAutoCommit(false);
			
			if (replace_subset!=null){
				
				boolean isShared = checkIfShared(wipConn, envId,plan.getCompany(), plan.getProductPrefix(), tableId, replace_subset, replace_var);
				
				String planQuery = getPlanUpdateQuery(plan, tableId, subset, variation, project, userId,replace_subset,replace_var);
				_log.debug(planQuery);
				ps = wipConn.prepareStatement(planQuery);
				ps.execute();
				
				if (!isShared){
					Utils.closePreparedStatement(ps);	
					String indexQuery = getIndexInsertQuery(plan, tableId, replace_subset, replace_var, project, userId);
					_log.debug(indexQuery);
					ps = wipConn.prepareStatement(indexQuery);
					ps.execute();
				}
				
				Utils.closePreparedStatement(ps);
			}else{
					
				String planQuery = getPlanInsertQuery(plan, tableId, subset, variation, project, userId);
				_log.debug(planQuery);
				ps = wipConn.prepareStatement(planQuery);
				ps.execute();
				
				Utils.closePreparedStatement(ps);
			}
				
			String indexQuery = getIndexDeleteQuery(plan, tableId, subset, variation, project, userId);
			_log.debug(indexQuery);
			ps = wipConn.prepareStatement(indexQuery);
			ps.execute();
			
		
					
		}catch (Exception e) {
			wipConn.rollback();
			_log.debug("Rolled Back changes");
			throw WrapperException.wrap(e);
		}finally{
			Utils.closePreparedStatement(ps);
			dbconn.releaseConnection(wipConn);
		}
	}
	
	
	private String getPlanUpdateQuery(PlanObject plan,String tableId, String subset,String var,String project,String userName,String oldSubset,String oldVar) {

		String envId = plan.getEnvironment();
		String company = plan.getCompany();
		String productPrefix = plan.getProductPrefix();
		String productSuffix = plan.getProductSuffix();
		String planCode = plan.getPlanCode();
		String issueState = plan.getIssueState();
		String lob = plan.getLOB();
		String effdate = plan.getEffectiveDate();
		String planType = plan.getPlanType();

		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		StringBuffer planQuery = new StringBuffer("Insert into " + environment.getApplSchema() + ".PLANWIP ");
		planQuery.append("(ENVIRONMENT, COMPANY_CODE, PRODUCT_PREFIX, PRODUCT_SUFFIX, ");
		planQuery.append("PLAN_CODE, ISSUE_STATE, LINE_OF_BUSINESS, EFFECTIVE_DATE,  PLAN_TYPE, ");
		planQuery.append("TABLE_PTR_ID, TABLE_PTR_VAR, TABLE_PTR_SUBSET, OPERATION, ");
		planQuery.append("OLD_COMPANY_CODE, OLD_PRODUCT_PREFIX, OLD_PRODUCT_SUFFIX, OLD_PLAN_CODE, ");
		planQuery.append("OLD_ISSUE_STATE, OLD_LOB, OLD_EFFECTIVE_DATE, OLD_PLAN_TYPE, ");
		planQuery.append("OLD_PTR_ID, OLD_PTR_VAR, OLD_PTR_SUBSET, PROJECT_NAME, CHANGE_USER_ID, ");
		planQuery.append("PROMOTE_USER_ID,  PACKAGE_ID, ERROR_INDICATOR, ");
		planQuery.append("PROMOTION_LOCK, DB_SEQUENCE) ");
		
		
		planQuery.append("VALUES('" + envId + "', '" + company + "', '" + productPrefix + "', '" + productSuffix + "', '" + planCode
		        + "', '" + issueState + "', '" + lob + "', '" + effdate + "', '" + planType + "', ");
		planQuery.append("'" + tableId + "','" + var + "','" +subset +"',");
		planQuery.append("'UPDATE','" + company + "','" + productPrefix + "','" + productSuffix + "',");
		planQuery.append("'" + planCode + "','" + issueState + "','" + lob + "','" + effdate + "','" + planType + "',");
		planQuery.append("'" + tableId + "','" + oldVar + "','" +oldSubset +"',");
		planQuery.append("'" + project + "','" + userName + "', '', '', '', '', '" + System.currentTimeMillis() + "' )");
		
		return planQuery.toString();
	}
	
	
	private String getPlanInsertQuery(PlanObject plan,String tableId, String subset,String var,String project,String userName) {

		String envId = plan.getEnvironment();
		String company = plan.getCompany();
		String productPrefix = plan.getProductPrefix();
		String productSuffix = plan.getProductSuffix();
		String planCode = plan.getPlanCode();
		String issueState = plan.getIssueState();
		String lob = plan.getLOB();
		String effdate = plan.getEffectiveDate();
		String planType = plan.getPlanType();

		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		StringBuffer planQuery = new StringBuffer("Insert into " + environment.getApplSchema() + ".PLANWIP ");
		planQuery.append("(ENVIRONMENT, COMPANY_CODE, PRODUCT_PREFIX, PRODUCT_SUFFIX, ");
		planQuery.append("PLAN_CODE, ISSUE_STATE, LINE_OF_BUSINESS, EFFECTIVE_DATE,  PLAN_TYPE, ");
		planQuery.append("TABLE_PTR_ID, TABLE_PTR_VAR, TABLE_PTR_SUBSET, OPERATION, ");
		planQuery.append("OLD_COMPANY_CODE, OLD_PRODUCT_PREFIX, OLD_PRODUCT_SUFFIX, OLD_PLAN_CODE, ");
		planQuery.append("OLD_ISSUE_STATE, OLD_LOB, OLD_EFFECTIVE_DATE, OLD_PLAN_TYPE, ");
		planQuery.append("OLD_PTR_ID, OLD_PTR_VAR, OLD_PTR_SUBSET, PROJECT_NAME, CHANGE_USER_ID, ");
		planQuery.append("PROMOTE_USER_ID,  PACKAGE_ID, ERROR_INDICATOR, ");
		planQuery.append("PROMOTION_LOCK, DB_SEQUENCE) ");
		
		
		planQuery.append("VALUES('" + envId + "', '" + company + "', '" + productPrefix + "', '" + productSuffix + "', '" + planCode
		        + "', '" + issueState + "', '" + lob + "', '" + effdate + "', '" + planType + "', ");
		planQuery.append("'" + tableId + "','" + var + "','" +subset +"',");
		planQuery.append("'INSERT','" + company + "','" + productPrefix + "','" + productSuffix + "',");
		planQuery.append("'" + planCode + "','" + issueState + "','" + lob + "','" + effdate + "','" + planType + "',");
		planQuery.append("'" + tableId + "','" + var + "','" +subset +"',");
		planQuery.append("'" + project + "','" + userName + "', '', '', '', '', '" + System.currentTimeMillis() + "' )");
		
		return planQuery.toString();
	}
		
	private String getIndexDeleteQuery(PlanCriteriaTO plan) {

		String envId = plan.getEnvironment();
		String company = plan.getCompanyCode();
		String productPrefix = plan.getProductPrefix();
	
		StringBuffer oldKey = new StringBuffer();
		oldKey.append(pad(company,3)).append(pad(productPrefix,1)).append(pad("",3));
		oldKey.append(pad("",16))
			.append(pad(plan.getTablePtrId(),3))
			.append(pad(plan.getTablePtrSubset(),16))
			.append(pad(plan.getTablePtrVar(),1));
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		
		StringBuffer indexQuery = new StringBuffer("Insert into " + environment.getApplSchema() + ".INDEXWIP ");
		indexQuery.append("( ENVIRONMENT, COMPANY_CODE, PRODUCT_PREFIX, PRIMARY_TABLE_ID, PRIMARY_PTR_SUBSET,");
		indexQuery.append(" SECONDARY_TABLE_ID, SECNDRY_PTR_SUBSET, SECNDRY_TABLE_VAR, ");
		indexQuery.append(" OPERATION, OLD_CONCAT_KEY, PROJECT_NAME, CHANGE_USER_ID, PROMOTE_USER_ID, ");
		indexQuery.append("  PACKAGE_ID, ERROR_INDICATOR, PROMOTION_LOCK, DB_SEQUENCE ) ");
		indexQuery.append(" VALUES( '" + envId + "', '" + company + "', '" + productPrefix + "',");
		indexQuery.append(" '', '',");
		indexQuery.append("'" + plan.getTablePtrId() + "','" + plan.getTablePtrSubset() + "','" + plan.getTablePtrVar() +"',");
		indexQuery.append(" 'DELETE','"+oldKey+"','" + plan.getProjectName() + "', '" + plan.getUserName() + "', '', '','', '', '" + System.currentTimeMillis() + "' )");
		
		return indexQuery.toString();
	}
	
	
	private String getIndexInsertQuery(PlanCriteriaTO plan) {

		String envId = plan.getEnvironment();
		String company = plan.getCompanyCode();
		String productPrefix = plan.getProductPrefix();
		String subset = plan.getTablePtrSubset();
		String var = plan.getTablePtrVar();
	
		StringBuffer oldKey = new StringBuffer();
		oldKey.append(pad(company,3)).append(pad(productPrefix,1)).append(pad("",3));
		oldKey.append(pad("",16)).append(pad(plan.getTablePtrId(),3)).append(pad(subset,16)).append(pad(var,1));
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		
		StringBuffer indexQuery = new StringBuffer("Insert into " + environment.getApplSchema() + ".INDEXWIP ");
		indexQuery.append("( ENVIRONMENT, COMPANY_CODE, PRODUCT_PREFIX, PRIMARY_TABLE_ID, PRIMARY_PTR_SUBSET,");
		indexQuery.append(" SECONDARY_TABLE_ID, SECNDRY_PTR_SUBSET, SECNDRY_TABLE_VAR, ");
		indexQuery.append(" OPERATION, OLD_CONCAT_KEY, PROJECT_NAME, CHANGE_USER_ID, PROMOTE_USER_ID, ");
		indexQuery.append("  PACKAGE_ID, ERROR_INDICATOR, PROMOTION_LOCK, DB_SEQUENCE ) ");
		indexQuery.append(" VALUES( '" + envId + "', '" + company + "', '" + productPrefix + "',");
		indexQuery.append(" '', '',");
		indexQuery.append("'" + plan.getTablePtrId() + "','" + subset + "','" +var +"',");
		indexQuery.append(" 'INSERT','"+oldKey+"','" + plan.getProjectName() + "', '" + plan.getUserName() + "', '', '','', '', '" + System.currentTimeMillis() + "' )");
		
		return indexQuery.toString();
	}
	*/
}
