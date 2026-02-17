/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io.pointermaintenance;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Vector;


import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.clone.CloneStatistics;
import com.csc.fsg.life.pw.web.actions.tree.IndexMergeAssistent;
import com.csc.fsg.life.pw.web.actions.tree.PlanMergeAssistent;

import com.csc.fsg.life.pw.web.io.IWIPRows;
import com.csc.fsg.life.pw.web.io.IndexWIPAssistant;

import com.csc.fsg.life.pw.web.io.PlanWIPRow;
import com.csc.fsg.life.pw.web.io.WIPRowFactory;
import com.csc.fsg.life.pw.web.io.WIPRows;

import com.csc.fsg.life.pw.web.io.WIPTableFilter;

import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderMERGEDX;

/* Modifications: T0103, T0091, ENH959 */

/**
 * Class PlanPointerAssistant
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PlanPointerAssistant {

	//private static DBConnMgr dbconn;

	public PlanPointerAssistant() {
	//	dbconn = DBConnMgr.getInstance();
	
	}

	// ENH959 - keep statistics
	public void updatePlanPointers(PlanCriteriaTO planCriteriaOld, PlanRowTO planRowNew, 
			IWIPRows wipRows, Connection conn, CloneStatistics stats) throws Exception {
		PlanMergeAssistent pma = null;
		IndexMergeAssistent ima = null;
		ResultSet rs = null;
		Statement stmt = null;

		try{
			if (!planCriteriaOld.getTablePtrSubset().equals("")) {
				PlanCriteriaTO mergePlan = new PlanCriteriaTO();
				mergePlan.setEnvironment(planCriteriaOld.getEnvironment());
				mergePlan.setCompanyCode(planCriteriaOld.getCompanyCode());
				mergePlan.setProductPrefix(planCriteriaOld.getProductPrefix());
				mergePlan.setViewChanges(true);
				pma = new PlanMergeAssistent(conn, mergePlan);
				
				HashMap itreeKey = new HashMap(3);
				itreeKey.put("schema", planCriteriaOld.getEnvironment());
				itreeKey.put("company_code", planCriteriaOld.getCompanyCode());
				itreeKey.put("product_prefix", planCriteriaOld.getProductPrefix());
				
				ima = new IndexMergeAssistent(conn, itreeKey, false, "with");
				
				boolean isSubsetShared = checkIfSubsetShared(conn, planCriteriaOld);

				String sql = new SQLBuilderMERGEDX(planCriteriaOld.getEnvironment(),planCriteriaOld).buildSelectForPPMStatement();
				stmt = conn.createStatement();
				rs = stmt.executeQuery(sql);

				if (rs.next()) {
					String auditProject = rs.getString(PlanCriteriaTO.PROJECT_NAME);
					if ((auditProject != null) && !auditProject.trim().equals("")) {
						// update wip row
						updatePlanWIPRow(planCriteriaOld, planRowNew, wipRows,
								!isSubsetShared, conn);
						stats.parentRowsUpdated++;
					} else {
						// update row
						addPlanWIPRow(planCriteriaOld, planRowNew, wipRows,
								Constants.UPDATE_OPERATION, !isSubsetShared, conn);
						stats.parentRowsInserted++;
					}
				}
			} else {
				// insert row
				addPlanWIPRow(planCriteriaOld, planRowNew, wipRows,
						Constants.INSERT_OPERATION, false, conn);
				stats.parentRowsInserted++;
			}
		
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			
			if (pma != null) 
				pma.clean(conn);
			if (ima != null)
				ima.clean(conn);
			
		}
	}

	// refactor plan key.
	/* @deprecated use updatePlanPointers(PlanCriteriaTO, PlanRowTO, IWIPRows, Connection)
	public void updatePlanPointers(String planKey, String tableId,
	        String tableVariation, String oldSubset, String newSubset,
	        String project, String userId, String envSchema, IWIPRows wipRows,
	        Connection localCx) throws PlanPointerManagerException {

		PlanMergeAssistent pma = null;
		IndexMergeAssistent ima = null;
		ResultSet rs = null;
		Statement stmt = null;
		

		try {
			String companyCode = null;
			String productPrefix = null;
			String productSuffix = null;
			String planCode = null;
			String issueState = null;
			String lineOfBusiness = null;
			String effectiveDate = null;
			String planType = null;

			StringTokenizer sttok = new StringTokenizer(planKey, "|");

			while (sttok.hasMoreElements()) {
				companyCode = sttok.nextElement().toString(); // .trim() ;
				productPrefix = sttok.nextElement().toString(); // .trim();
				productSuffix = sttok.nextElement().toString(); // .trim();
				planCode = sttok.nextElement().toString(); // .trim();
				issueState = sttok.nextElement().toString(); // .trim();
				lineOfBusiness = sttok.nextElement().toString(); // .trim();
				effectiveDate = sttok.nextElement().toString(); // .trim();
				planType = sttok.nextElement().toString(); // .trim();
			}

			if (oldSubset != null) {
				
		
				HashMap treeKey = new HashMap();
				treeKey.put("schema", envSchema);
				treeKey.put("company_code", companyCode);
				treeKey.put("product_prefix", productPrefix);
//				treeKey.put("product_suffix", productSuffix);
//				treeKey.put("plan_code", planCode);
//				treeKey.put("issue_state", issueState);
//				treeKey.put("line_of_business", lineOfBusiness);
//				treeKey.put("effective_date", effectiveDate);
//				treeKey.put("plan_type", planType);

				pma = new PlanMergeAssistent(localCx, treeKey, false, "with");
				
				HashMap itreeKey = new HashMap(3);
				itreeKey.put("schema", envSchema);
				itreeKey.put("company_code", companyCode);
				itreeKey.put("product_prefix", productPrefix);
				
				ima = new IndexMergeAssistent(localCx, itreeKey, false, "with");
				
				boolean isSubsetShared = checkIfSubsetShared(localCx,productSuffix,planCode,issueState,lineOfBusiness,effectiveDate,planType,tableId,oldSubset);
				
				StringBuffer sql = new StringBuffer();
				sql.append("SELECT * FROM SESSION.MERGEDX WHERE ");
				sql.append("product_suffix ='" + productSuffix + "' and ");
				sql.append("plan_code ='" + planCode + "' and ");
				sql.append("issue_state ='" + issueState + "' and ");
				sql.append("line_of_business ='" + lineOfBusiness + "' and ");
				sql.append("effective_date ='" + effectiveDate + "' and ");
				sql.append("plan_type ='" + planType + "' and ");
				sql.append("table_ptr_id ='" + tableId + "' and ");
				sql.append("table_ptr_subset ='" + oldSubset + "' and ");
				sql.append("table_ptr_var ='" + tableVariation + "'");
				
				stmt = localCx.createStatement();
				rs = stmt.executeQuery(sql.toString());

				while (rs.next()) {
					String auditProject = rs.getString("PROJECT_NAME");

					if ((auditProject != null) && !auditProject.trim().equals("")) 
					{ 
						updatePlanWIPRow(envSchema, companyCode, productPrefix, productSuffix, userId, project, planCode,
						        issueState, lineOfBusiness, effectiveDate,planType, tableId, newSubset, oldSubset,
						        tableVariation, wipRows);
					} else 
					{
						// V1 SPR 79 - invert logic of subsetShared boolean
						addPlanWIPRow(envSchema, companyCode, productPrefix,productSuffix, userId, project, planCode,
						        issueState, lineOfBusiness, effectiveDate, planType, tableId, newSubset, oldSubset,
						        tableVariation, wipRows, Constants.UPDATE_OPERATION, !isSubsetShared);
					}

				}

			} else {
				// new planwiprow to b created
				addPlanWIPRow(envSchema, companyCode, productPrefix,
				        productSuffix, userId, project, planCode, issueState,
				        lineOfBusiness, effectiveDate, planType, tableId,
				        newSubset, oldSubset, tableVariation, wipRows,
				        Constants.INSERT_OPERATION,false);
			}

		} catch (Exception e) {
			throw WrapperException.wrap(e);

		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			try {
				if (pma != null)
					pma.clean(localCx);
				if (ima != null)
					ima.clean(localCx);
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}
	}
	*/
	
	private boolean checkIfSubsetShared(Connection localCx, PlanCriteriaTO plan) throws Exception{
		
		// refactor plan key
		PlanCriteriaTO tmpPlan = new PlanCriteriaTO(plan);
		tmpPlan.setTablePtrVar("");
		String xsql = new SQLBuilderMERGEDX(plan.getEnvironment(), tmpPlan).buildCountAllStatement();
		/*
		StringBuffer xsql = new StringBuffer();
		xsql.append("SELECT COUNT(*) FROM SESSION.MERGEDX WHERE ");
		xsql.append("product_suffix = '" + plan.getProductSuffix() + "' and ");
		xsql.append("plan_code = '" + plan.getPlanCode() + "' and ");
		xsql.append("issue_state = '" + plan.getIssueState() + "' and ");
		xsql.append("line_of_business = '" + plan.getLineOfBusiness() + "' and ");
		xsql.append("effective_date = '" + plan.getEffectiveDate() + "' and ");
		xsql.append("plan_type = '" + plan.getPlanType() + "' and ");
		xsql.append("table_ptr_id = '" + plan.getTablePtrId() + "' and ");
		xsql.append("table_ptr_subset = '" + plan.getTablePtrSubset().trim() + "' ");
		*/
				
		StringBuffer xsql1 = new StringBuffer();
		xsql1.append("SELECT COUNT(*) FROM SESSION.MERGEDX WHERE ");
		xsql1.append("table_ptr_id = '" + plan.getTablePtrId() + "' and ");
		xsql1.append("table_ptr_subset = '" + plan.getTablePtrSubset().trim() + "' ");
	
		StringBuffer xasql = new StringBuffer();
		xasql.append("SELECT * FROM  SESSION.MERGEDXA  WHERE LENGTH(LTRIM(primary_table_id)) <> 0 and ");
		xasql.append("LENGTH(LTRIM(primary_ptr_subset)) <> 0 and ");
		xasql.append("secondary_table_id = '"+plan.getTablePtrId()+"' and ");
		xasql.append("secndry_ptr_subset = '" + plan.getTablePtrSubset().trim()+"' ");
		
		
		ResultSet rs = null;
		Statement stmt = null;
		try 
		{
			stmt = localCx.createStatement();
			int tc = 0;
			int pc = 0;
		
			
			rs = stmt.executeQuery(xsql1.toString());
			while (rs.next())
				tc = rs.getInt(1);
			
			Utils.closeResultSet(rs);
			
			
			rs = stmt.executeQuery(xsql);
			while (rs.next())
				pc = rs.getInt(1);
			
			//System.out.println(xsql1.toString()+"\n"+tc);
			//System.out.println(xsql.toString()+"\n"+pc);
			
			if (tc-pc>0){
				return true;
			}else{
				Utils.closeResultSet(rs);
				//System.out.println(xasql.toString());
				rs = stmt.executeQuery(xasql.toString());
				if (rs.next())
					return true;
			}
			
	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		return false;
	}
	
	private void addPlanWIPRow(PlanCriteriaTO planCriteriaOld, PlanRowTO planRowNew, 
			IWIPRows wipRows, String operation, boolean createOrphan,
			Connection localCx) throws Exception {
	
			PlanWIPRow planWIPRow = (PlanWIPRow) WIPRowFactory.createWIPRowOfType(Constants.PLAN_WIP);
			planWIPRow.setDataNew(planRowNew);
			planWIPRow.setDataOld(new PlanRowTO(planCriteriaOld));
			planWIPRow.setOperation(operation);
			planWIPRow.setProjectName(planCriteriaOld.getProjectName());
			planWIPRow.setChangeUserId(planCriteriaOld.getUserName());
			planWIPRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
			
			wipRows.add(planWIPRow);
			
			if (createOrphan){
				// TT wmA SPR 6158 - fix PPM handling
				IndexWIPAssistant iwa = new IndexWIPAssistant(planCriteriaOld, localCx);
				WIPRows tempRows = iwa.createOrphan(planCriteriaOld.getTablePtrId(),
						planCriteriaOld.getTablePtrSubset());
				wipRows.add(tempRows.get(0));
			}
		
	}

	// refactor plan key.
	/* @deprecated use addPlanWIPRow(PlanCriteriaTO, PlanRowTO, IWIPRows, String)
	// V1 SPR 79 - change isShared boolean to createOrphan boolean (inverse logic)
	private void addPlanWIPRow(String envSchema, String companyCode,
	        String productPrefix, String productSuffix, String userId,
	        String project, String planCode, String issueState,
	        String lineOfBusiness, String effectiveDate, String planType,
	        String tableId, String newSubset, String oldSubset,
	        String tableVariation, IWIPRows wipRows, String operation,boolean createOrphan)
	        throws PlanPointerManagerException {

		try {
			PlanWIPRow planRow = (PlanWIPRow) WIPRowFactory
			        .createWIPRowOfType(Constants.PLAN_WIP);

			planRow.setEnvironment(envSchema);
			planRow.setCompanyCode(companyCode);
			planRow.setProductPrefix(productPrefix);
			planRow.setProductSuffix(productSuffix);
			planRow.setChangeUserId(userId);
			planRow.setProjectName(project);
			planRow.setPlanCode(planCode);
			planRow.setIssueState(issueState);
			planRow.setLob(lineOfBusiness);
			planRow.setEffDate(effectiveDate);
			planRow.setPlanType(planType);
			planRow.setTablePtrId(tableId);
			planRow.setTablePtrSubset(newSubset);
			planRow.setTablePtrVar(tableVariation);
			planRow.setOperation(operation);
			if (oldSubset == null) {
				oldSubset = newSubset;
			}

			StringBuffer oldConcatKey = new StringBuffer();
			Vector cds = getColumnDescriptors(envSchema,Constants.TABLE_ZERO_ID);
			int size = cds.size();
			String columnValue = null;
			StringBuffer returnValue = null;

			for (int count = 0; count < size; count++) {
				ColumnDescriptor cd = (ColumnDescriptor) cds.get(count);

				switch (count) {

					case 0:
						columnValue = companyCode;
						break;
					case 1:
						columnValue = productPrefix;
						break;
					case 2:
						columnValue = productSuffix;
						break;
					case 3:
						columnValue = planCode;
						break;
					case 4:
						columnValue = issueState;
						break;
					case 5:
						columnValue = lineOfBusiness;
						break;
					case 6:
						columnValue = effectiveDate;
						break;
					case 7:
						columnValue = planType;
						break;
					case 8:
						columnValue = tableId;
						break;
					case 9:
						columnValue = tableVariation;
						break;
					case 10:
						columnValue = oldSubset;
						break;

				}
				returnValue = new StringBuffer();
				int originalColumnLength = cd.getColumnSize();
				int apendType = UtilMethods.getAppendType(cd
				        .getDataType());

				if (apendType == UtilMethods.APPEND_ZEROS) {
					UtilMethods.appendLeadingZeros(returnValue, columnValue,
					        originalColumnLength);
				} else {
					UtilMethods.appendTrailingSpaces(returnValue, columnValue,
					        originalColumnLength);
				}

				oldConcatKey.append(returnValue.toString());
				returnValue = null;
			}
			planRow.setOldConcatKey(oldConcatKey.toString());

			planRow.setOldConcatKey(oldConcatKey.toString());
			planRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
			wipRows.add(planRow);
			
			if (createOrphan){
				IndexWIPRow indexRow = (IndexWIPRow) WIPRowFactory.createWIPRowOfType(Constants.INDEX_WIP);
				indexRow.setEnvironment(envSchema);
				indexRow.setCompanyCode(companyCode);
				indexRow.setProductPrefix(productPrefix);
				indexRow.setProjectName(project);
				indexRow.setChangeUserId(userId);
				indexRow.setParentTableId("");
				indexRow.setParentTableSubset("");
				indexRow.setChildTableId(tableId);
				indexRow.setChildTableSubset(oldSubset);
				indexRow.setChildTableVar(tableVariation);
				indexRow.setOldConcatKey(oldConcatKey.toString());
				indexRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
				indexRow.setOperation("INSERT");
				wipRows.add(indexRow);
			}
			
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

	}

	*/
	
	private void updatePlanWIPRow(PlanCriteriaTO planCriteriaOld, PlanRowTO planRowNew, 
			IWIPRows wipRows, boolean createOrphan, Connection localCx) throws PlanPointerManagerException, Exception {
	
			WIPTableFilter wipFilter = new WIPTableFilter();
			wipFilter.setData(planCriteriaOld);
			Vector<String> tableIds = new Vector<String>();
			tableIds.addElement(Constants.TABLE_ZERO_ID);
			wipFilter.setTableIds(tableIds);

			WIPRows wipRowsTmp = new WIPRows(wipFilter, null, false);
			if (!wipRowsTmp.isEmpty()) {
				PlanWIPRow planWIPRow = (PlanWIPRow) wipRowsTmp.get(0);

				if (!planWIPRow.getProjectName().trim().equals(planCriteriaOld.getProjectName())) {
					String errMsg = "Row " + planWIPRow.getDisplayRowIndex()
									+ " conflicts with a T000X change under project "
									+ planWIPRow.getProjectName();
					throw new PlanPointerManagerException(errMsg);
				}
				
				planWIPRow.setOldNewConcatKey(planWIPRow.getNewConcatKey());
				planWIPRow.setDataNew(planRowNew);
				planWIPRow.setWipActionAttrMask(Constants.TABLE_ATTR_UPDATE);
				
				wipRows.add(planWIPRow);
				
				if (createOrphan){
					// TT wmA SPR 6158 - fix PPM handling
					IndexWIPAssistant iwa = new IndexWIPAssistant(planCriteriaOld, localCx);
					WIPRows tempRows = iwa.createOrphan(planCriteriaOld.getTablePtrId(),
							planCriteriaOld.getTablePtrSubset());
					wipRows.add(tempRows.get(0));
				}
			}
		
	}

	// refactor plan key.
	/* @deprecated use updatePlanWIPRow(PlanCriteriaTO, PlanRowTO, IWIPRows)
	private void updatePlanWIPRow(String envSchema, String companyCode,
	        String productPrefix, String productSuffix, String userId,
	        String project, String planCode, String issueState,
	        String lineOfBusiness, String effectiveDate, String planType,
	        String tableId, String newSubset, String oldSubset,
	        String tableVariation, IWIPRows wipRows)
	        throws PlanPointerManagerException,Exception {

		try {

			WIPTableFilter wipFilter = new WIPTableFilter();

			wipFilter.setEnvironment(envSchema);
			wipFilter.setCompanyCode(companyCode);
			wipFilter.setProductPrefix(productPrefix);
			wipFilter.setProductSuffix(productSuffix);
			wipFilter.setPlanCode(planCode);
			wipFilter.setIssueState(issueState);
			wipFilter.setLob(lineOfBusiness);
			wipFilter.setEffDate(effectiveDate);
			wipFilter.setPlanType(planType);
			Vector tableIds = new Vector();

			tableIds.addElement(Constants.TABLE_ZERO_ID);
			wipFilter.setTableIds(tableIds);
			wipFilter.setTablePtrId(tableId);
			wipFilter.setTablePtrSubset(oldSubset);
			wipFilter.setTablePtrVar(tableVariation);

			WIPRows wRows = new WIPRows(wipFilter, null, false);

			if (!wRows.isEmpty()) {
				PlanWIPRow planRow = (PlanWIPRow) wRows.get(0);

				if (!planRow.getProjectName().trim().equals(project)) {
					String errMsg = "Row" + planRow.getDisplayRowIndex()
					        + "conflicts with a T000X change under project "
					        + planRow.getProjectName();

					throw new PlanPointerManagerException(errMsg);
				}

				planRow.setWipActionAttrMask(Constants.TABLE_ATTR_UPDATE);
				planRow.setOldNewConcatKey(planRow.getNewConcatKey());
				planRow.setTablePtrSubset(newSubset);
				wipRows.add(planRow);
			}
		} catch (WIPRowsException e) {
			throw WrapperException.wrap(e);
		}
	}
	*/

	/*
	private Vector getColumnDescriptors(String envId,String tableId) {

		TableDescriptor td = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
		        .getTableDescriptor(tableId);

		return td.getColumnDescriptors();
	}
	*/
}

