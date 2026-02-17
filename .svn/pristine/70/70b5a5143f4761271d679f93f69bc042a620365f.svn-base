package com.csc.fsg.life.pw.web.io.pointermaintenance;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.Vector;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.tree.IndexMergeAssistent;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.ColumnDescriptor;
import com.csc.fsg.life.pw.web.io.PlanWIPRow;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.io.UtilMethods;
import com.csc.fsg.life.pw.web.io.WIPRow;
import com.csc.fsg.life.pw.web.io.WIPRowFactory;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.io.WIPRowsException;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;

/* Modifications: ENH761, T0103, T0093, T0091, ENH961 */
// ENH961 - improve exception handling

/**
 * @author mgandham To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class PlanChangesPreProcessor extends PPMPreProcessor {

	// INSTANCE VARIABLES
	private PlanWIPRow changedPlanRow;
	
	private final TreeMap<String, String> tableRelationships = new TreeMap<String, String>();

	// T0093 - local connection passed in constructor
	public PlanChangesPreProcessor(PlanWIPRow changedPlanRow, Connection wipConn) {
		super(wipConn);
		this.changedPlanRow = changedPlanRow;
		init();
	}

	private void init() {
		this.environment = changedPlanRow.getEnvironment();
		this.companyCode = changedPlanRow.getCompanyCode();
		this.productPrefix = changedPlanRow.getProductPrefix();
		this.projectName = changedPlanRow.getProjectName();
		this.changeUserId = changedPlanRow.getChangeUserId();
	}

	public boolean process(Connection wipConn) throws Exception {
		if (changedPlanRow == null)
			return false;

		boolean rowSaved = false;
		int attrMask = changedPlanRow.getWipActionAttrMask();
		String operation = changedPlanRow.getOperation();

		if ((attrMask & Constants.TABLE_ATTR_DELETE) != 0) {
			operation = Constants.DELETE_OPERATION;
		}
		int mask = Integer.parseInt(changedPlanRow.getAttrMask());

		if ((mask & Constants.TABLE_ATTR_DO_POINTER_MAINTENANCE) != 0) {
			if (operation.equals(Constants.DELETE_OPERATION)) {
				disassociateSubset(wipConn);
			} else if (operation.equals(Constants.INSERT_OPERATION)) {
				associateSubset();
			} else if (operation.equals(Constants.UPDATE_OPERATION)) {
				// can this be right?  Is it ever called?
				disassociateSubset(wipConn);
				associateSubset();
			}
			processTableRelationhips(environment, companyCode, productPrefix,
			        tableRelationships, changedPlanRow.getProjectName(),
			        changedPlanRow.getChangeUserId());

			// TT wmA SPR 6362 - pass wipConn to save
			savePlanWIPRow(wipConn);
			save();
			rowSaved = true;
		}
		return rowSaved;
	}

	private void disassociateSubset(Connection wipConn) throws Exception {
		// refactor plan key.
		PlanCriteriaTO planCriteria = new PlanCriteriaTO();
		planCriteria.setEnvironment(environment);
		planCriteria.setCompanyCode(changedPlanRow.getCompanyCode());
		planCriteria.setProductPrefix(changedPlanRow.getProductPrefix());
		planCriteria.setTablePtrId(changedPlanRow.getTablePtrId());
		planCriteria.setTablePtrSubset(changedPlanRow.getTablePtrSubset());
		planCriteria.setViewChanges(true);
		// T0093 - Use where used constructor which does not create merge assistents.
		// Merge assistents are created in saveToWIP().
		WhereUsedAssistent wua = new WhereUsedAssistent(EnvironmentManager.getInstance().getEnvironment(this.environment), false, false);
		boolean shared = wua.isSharedSubset(wipConn,planCriteria);
		/*
		String companyCode = changedPlanRow.getCompanyCode();
		String tableId = changedPlanRow.getTablePtrId();
		String tableSubset = changedPlanRow.getTablePtrSubset();
		String productPrefix = changedPlanRow.getProductPrefix();
		WhereUsedAssistent wua = new WhereUsedAssistent(EnvironmentManager.getInstance().getEnvironment(this.environment));
		boolean shared = wua.isSharedSubset(companyCode, tableId,
		        tableSubset, productPrefix, "WITH");
		*/

		if (!shared) {
			String key = Constants.ORPHAN + Constants.SPIPE + planCriteria.getTablePtrId() + Constants.SPIPE + planCriteria.getTablePtrSubset();
			tableRelationships.put(key, "");
		}
	}

	private void associateSubset() throws Exception {
//		try {
//			throw new Exception("PlanChangesPreProcessor.associateSubset called!");
//		} catch (Exception e) {
//			//System.out.println(e.getMessage());
//			e.printStackTrace();
//		}
		
		// T0093 - local connection passed in constructor
		//Connection localCx = null;
	//	IndexMergeAssistent ima = null;
		StringBuffer sql = new StringBuffer();
		String sqlStr = null;
		Statement stmt = null;
		ResultSet rs = null;

		String tableId = changedPlanRow.getTablePtrId();
		String tableSubset = changedPlanRow.getTablePtrSubset();

//		HashMap treeKey = new HashMap(3);
//
//		treeKey.put("schema", environment);
//		treeKey.put("company_code", companyCode);
//		treeKey.put("product_prefix", productPrefix);

		try {
			// T0093 - local connection passed in constructor
			//dbconn = DBConnMgr.getInstance();
			//localCx = dbconn.getConnection(environment,DBConnMgr.APPL);

	//		ima = new IndexMergeAssistent(localConnection, treeKey, false, "with");

			sql.append("SELECT " + " count(*) " + " FROM ");
			sql.append(" SESSION.MERGEDXA ");
			sql.append(" WHERE ");
			sql.append("LENGTH(LTRIM(primary_table_id)) = 0 and ");
			sql.append("LENGTH(LTRIM(primary_ptr_subset)) = 0 and ");
			sql.append("secondary_table_id ='" + tableId + "' and ");
			sql.append("secndry_ptr_subset = '" + tableSubset + "'");
			sqlStr = sql.toString();

			stmt = localConnection.createStatement();
			rs = stmt.executeQuery(sqlStr);

			int count = 0;
			if (rs.next())
				count = rs.getInt(1);

			if (count == 1) {
				String key = Constants.ADOPT + Constants.SPIPE + tableId
				        + Constants.SPIPE + tableSubset;

				tableRelationships.put(key, "");
			}

		} catch (Exception e) {
			throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);

//			try {
//				if (ima != null)
//					ima.clean(localConnection);
//			} catch (Exception e) {
//				throw WrapperException.wrap(e);
//			} finally {
//				// T0093 - local connection passed in constructor
//				//dbconn.releaseConnection(localCx);
//			}
		}
	}

	// TT wmA SPR 6362 - pass wipConn to save
	private void savePlanWIPRow(Connection wipConn) throws Exception {

		PlanWIPRow pRow = null;
		ArrayList<PlanWIPRow> wRows = new ArrayList<PlanWIPRow>();

		try {
			if (changedPlanRow.getOperation()
			        .equals(Constants.UPDATE_OPERATION)
			        || changedPlanRow.getOperation().equals(
			                Constants.DELETE_OPERATION)) {
				WIPTableFilter wipFilter = new WIPTableFilter();
				// refactor plan key.
				wipFilter.setData(new PlanCriteriaTO(changedPlanRow.getDataOld()));
				/*
				wipFilter.setEnvironment(changedPlanRow.getEnvironment());
				wipFilter.setCompanyCode(changedPlanRow.getOldCompanyCode());
				wipFilter
				        .setProductPrefix(changedPlanRow.getOldProductPrefix());
				wipFilter
				        .setProductSuffix(changedPlanRow.getOldProductSuffix());
				wipFilter.setPlanCode(changedPlanRow.getOldPlanCode());
				wipFilter.setIssueState(changedPlanRow.getOldIssueState());
				wipFilter.setLob(changedPlanRow.getOldLob());
				wipFilter.setEffDate(changedPlanRow.getOldEffDate());
				wipFilter.setPlanType(changedPlanRow.getOldPlanType());
				wipFilter.setTablePtrId(changedPlanRow.getOldPtrId());
				wipFilter.setTablePtrSubset(changedPlanRow.getOldPtrSubset());
				wipFilter.setTablePtrVar(changedPlanRow.getOldPtrVar());
				*/
				Vector<String> tableIds = new Vector<String>();

				tableIds.addElement(Constants.TABLE_ZERO_ID);
				wipFilter.setTableIds(tableIds);

				WIPRows wipRows = new WIPRows(wipConn, wipFilter, null, false);

				if (!wipRows.isEmpty()) {
					pRow = (PlanWIPRow) wipRows.get(0);

					// TT wmA SPR 6362 - check conflict for deletes as well
					if (!changedPlanRow.getProjectName().trim().equals(
					        pRow.getProjectName().trim())) {
						String errMsg = "Row conflicts with a T000X change under project "
						        + pRow.getProjectName().trim();

						throw new PlanPointerManagerException(errMsg);
					}
					if (changedPlanRow.getOperation().equals(Constants.DELETE_OPERATION)) {
						//SPR 4264-Disassociate renamed subset
						if (pRow.getOperation().equals(Constants.UPDATE_OPERATION))
							disassociateRenamedSubset(pRow, wRows);
						
						pRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
						wRows.add(pRow);

					} else {
						// refactor plan key.
						pRow.setDataNew(changedPlanRow.getDataNew());
						/*
						pRow.setCompanyCode(changedPlanRow.getCompanyCode());
						pRow
						        .setProductPrefix(changedPlanRow
						                .getProductPrefix());
						pRow
						        .setProductSuffix(changedPlanRow
						                .getProductSuffix());
						pRow.setPlanCode(changedPlanRow.getPlanCode());
						pRow.setPlanType(changedPlanRow.getPlanType());
						pRow.setLob(changedPlanRow.getLob());
						// pRow.setIssueBasis(changedPlanRow.getIssueBasis());
						pRow.setIssueState(changedPlanRow.getIssueState());
						pRow.setEffDate(changedPlanRow.getEffDate());
						pRow.setPlanType(changedPlanRow.getPlanType());
						pRow.setTablePtrId(changedPlanRow.getTablePtrId());
						pRow.setTablePtrSubset(changedPlanRow
						        .getTablePtrSubset());
						pRow.setTablePtrVar(changedPlanRow.getTablePtrVar());
						*/
						String oldNewConcatKey = changedPlanRow.getOldConcatKey();

						pRow.setOldNewConcatKey(oldNewConcatKey);
						pRow.setWipActionAttrMask(Constants.TABLE_ATTR_UPDATE);
						wRows.add(pRow);
					}
				} else {
					pRow = changedPlanRow;
					wRows.add(pRow);
				}
			} else if (changedPlanRow.getOperation().equals(
			        Constants.INSERT_OPERATION)) {
				pRow = changedPlanRow;
				wRows.add(pRow);
			}

			if (!wRows.isEmpty()) {
				finalSet.addAll(wRows);
			}
		} catch (WIPRowsException e) {
			e.fillInStackTrace();
			throw e;
		}
	}

	private void disassociateRenamedSubset(PlanWIPRow pRow, ArrayList<PlanWIPRow> wRows) {
		    PlanWIPRow newPlanRow = (PlanWIPRow)WIPRowFactory.createWIPRowOfType(Constants.PLAN_WIP);
		    newPlanRow.setEnvironment(pRow.getEnvironment());
			newPlanRow.setCompanyCode(pRow.getOldCompanyCode());
			newPlanRow.setProductPrefix(pRow.getOldProductPrefix());
			newPlanRow.setProductSuffix(pRow.getOldProductSuffix());
			newPlanRow.setPlanCode(pRow.getOldPlanCode());
			newPlanRow.setPlanType(pRow.getOldPlanType());
			newPlanRow.setLob(pRow.getOldLob());
			newPlanRow.setIssueState(pRow.getOldIssueState());
			newPlanRow.setEffDate(pRow.getOldEffDate());
			newPlanRow.setPlanType(pRow.getOldPlanType());
			newPlanRow.setTablePtrId(pRow.getOldPtrId());
			newPlanRow.setTablePtrSubset(pRow.getOldPtrSubset());
			newPlanRow.setTablePtrVar(pRow.getOldPtrVar());
			newPlanRow.setOldConcatKey(pRow.getOldConcatKey());
			newPlanRow.setNewConcatKey(pRow.getOldConcatKey());
			newPlanRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
			newPlanRow.setProjectName(pRow.getProjectName());
			newPlanRow.setOperation(Constants.DELETE_OPERATION);
			newPlanRow.setChangeUserId(pRow.getChangeUserId());
			wRows.add(newPlanRow);
	}

	public static PlanWIPRow getPlanWIPRow(PlanCriteriaTO planCriteria, PlanRowTO planRow, 
			String operation, WIPRow wipRow)
	throws Exception {
		WIPTableFilter wipFilter = new WIPTableFilter();
		wipFilter.setData(planCriteria);

		Vector<String> tableIds = new Vector<String>();

		tableIds.addElement(Constants.TABLE_ZERO_ID);
		wipFilter.setTableIds(tableIds);

		PlanWIPRow planWIPRow = null;

		
			WIPRows wipRows = new WIPRows(wipFilter, null, false);

			if (wipRows.isEmpty()) {
				planWIPRow = (PlanWIPRow) WIPRowFactory.createWIPRowOfType(Constants.PLAN_WIP);
				planWIPRow.setData(planRow);
				planWIPRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
				planWIPRow.setOperation(operation);
				planWIPRow.setProjectName(planCriteria.getProjectName());

				StringBuffer oldConcatKey = new StringBuffer();
				Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
				TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(Constants.TABLE_ZERO_ID);
				Vector<ColumnDescriptor> cds = td.getColumnDescriptors();
				int size = cds.size();
				String columnValue = null;
				StringBuffer returnValue = null;

				StringTokenizer tokenizer = new StringTokenizer(planRow.getPlanRowKey("|"), "|");
				for (int count = 0; count < size; count++) {
					ColumnDescriptor cd = cds.get(count);
					columnValue = tokenizer.nextToken();
					returnValue = new StringBuffer();

					int originalColumnLength = cd.getColumnSize();
					int apendType = UtilMethods.getAppendType(cd.getDataType());

					if (apendType == UtilMethods.APPEND_ZEROS) {
						UtilMethods.appendLeadingZeros(returnValue,
													   columnValue,
													   originalColumnLength);
					} else {
						UtilMethods.appendTrailingSpaces(returnValue,
														 columnValue,
														 originalColumnLength);
					}

					oldConcatKey.append(returnValue.toString());
					returnValue = null;
				}
				planWIPRow.setOldConcatKey(oldConcatKey.toString());
				planWIPRow.setChangeUserId(planCriteria.getUserName());

			} else {
				planWIPRow = (PlanWIPRow) wipRows.get(0);
				if (operation.equals(Constants.DELETE_OPERATION)) {
					planWIPRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
				} else {
					if ((wipRow != null)
						&& !planWIPRow.getProjectName().equals(planCriteria.getProjectName())) {
						String errMsg = "Row " + wipRow.getDisplayRowIndex()
										+ " conflicts with a T000X change under project "
										+ planWIPRow.getProjectName();

						throw new PlanPointerManagerException(errMsg);
					}
					planWIPRow.setWipActionAttrMask(Constants.TABLE_ATTR_UPDATE);
					String oldNewConcatKey = planWIPRow.getNewData();

					planWIPRow.setOldNewConcatKey(oldNewConcatKey);
					planWIPRow.setData(planRow);
					planWIPRow.setProjectName(planCriteria.getProjectName());
				}
			}
	
		return planWIPRow;

	}
	// refactor plan key.
	/* @deprecated use getPlanWIPRow(PlanCriteriaTO, PlanRowTO, String, WIPRow)
	public static PlanWIPRow getPlanWIPRow(String envSchema, String companyCode,
									 String productPrefix,
									 String productSuffix, String planCode,
									 String issueBasis, String issueState, String lob,
									 String effDate,
									 String planType, String tableId,
									 String tableSubset, String tablePtrVar,
									 String auditProject, String auditUserId,
									 String operation, WIPRow wipRow)
	        throws PlanPointerManagerException {

		WIPTableFilter wipFilter = new WIPTableFilter();

		wipFilter.setEnvironment(envSchema);
		wipFilter.setCompanyCode(companyCode);
		wipFilter.setProductPrefix(productPrefix);
		wipFilter.setProductSuffix(productSuffix);
		wipFilter.setPlanCode(planCode);
		// wipFilter.setIssueBasis(issueBasis);
		wipFilter.setIssueState(issueState);
		wipFilter.setLob(lob);
		wipFilter.setEffDate(effDate);
		wipFilter.setPlanType(planType);
		wipFilter.setTablePtrId(tableId);
		wipFilter.setTablePtrSubset(tableSubset);
		wipFilter.setTablePtrVar(tablePtrVar);
		Vector tableIds = new Vector();

		tableIds.addElement(Constants.TABLE_ZERO_ID);
		wipFilter.setTableIds(tableIds);

		PlanWIPRow planRow = null;

		try {
			WIPRows wipRows = new WIPRows(wipFilter, null, false);

			if (wipRows.isEmpty()) {
				planRow = (PlanWIPRow) WIPRowFactory
				        .createWIPRowOfType(Constants.PLAN_WIP);
				planRow.setEnvironment(envSchema);
				planRow.setCompanyCode(companyCode);
				planRow.setProductPrefix(productPrefix);
				planRow.setProductSuffix(productSuffix);
				planRow.setPlanCode(planCode);
				// planRow.setIssueBasis(issueBasis);
				planRow.setIssueState(issueState);
				planRow.setLob(lob);
				planRow.setEffDate(effDate);
				planRow.setPlanType(planType);
				planRow.setTablePtrId(tableId);
				planRow.setTablePtrSubset(tableSubset);
				planRow.setTablePtrVar(tablePtrVar);
				planRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
				planRow.setOperation(operation);
				planRow.setProjectName(auditProject);

				StringBuffer oldConcatKey = new StringBuffer();
				TableDescriptor td = EnvironmentManager.getInstance().getEnvironment(envSchema).getTableDescMgr()
				        .getTableDescriptor(Constants.TABLE_ZERO_ID);
				Vector cds = td.getColumnDescriptors();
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
							columnValue = issueBasis;
							break;
						case 5:
							columnValue = issueState;
							break;
						case 6:
							columnValue = lob;
							break;
						case 7:
							columnValue = effDate;
							break;
						case 8:
							columnValue = planType;
							break;
						case 9:
							columnValue = tableId;
							break;
						case 10:
							columnValue = tablePtrVar;
							break;
						case 11:
							columnValue = tableSubset;
							break;

					}
					returnValue = new StringBuffer();

					int originalColumnLength = cd.getColumnSize();
					int apendType = UtilMethods.getAppendType(cd
					        .getDataType());

					if (apendType == UtilMethods.APPEND_ZEROS) {
						UtilMethods.appendLeadingZeros(returnValue,
						        columnValue, originalColumnLength);
					} else {
						UtilMethods.appendTrailingSpaces(returnValue,
						        columnValue, originalColumnLength);
					}

					oldConcatKey.append(returnValue.toString());
					returnValue = null;
				}
				planRow.setOldConcatKey(oldConcatKey.toString());
				planRow.setChangeUserId(auditUserId);

			} else {
				planRow = (PlanWIPRow) wipRows.get(0);
				if (operation.equals(Constants.DELETE_OPERATION)) {
					planRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
				} else {
					if ((wipRow != null)
					        && !planRow.getProjectName().equals(auditProject)) {
						String errMsg = "Row "
						        + wipRow.getDisplayRowIndex()
						        + " conflicts with a T000X change under project "
						        + planRow.getProjectName();

						throw new PlanPointerManagerException(errMsg);
					}
					planRow.setWipActionAttrMask(Constants.TABLE_ATTR_UPDATE);
					String oldNewConcatKey = planRow.getNewData();

					planRow.setOldNewConcatKey(oldNewConcatKey);
					planRow.setCompanyCode(companyCode);
					planRow.setProductPrefix(productPrefix);
					planRow.setProductSuffix(productSuffix);
					planRow.setPlanCode(planCode);
					// planRow.setIssueBasis(issueBasis);
					planRow.setIssueState(issueState);
					planRow.setLob(lob);
					planRow.setEffDate(effDate);
					planRow.setPlanType(planType);
					planRow.setTablePtrId(tableId);
					planRow.setTablePtrSubset(tableSubset);
					planRow.setTablePtrVar(tablePtrVar);
					planRow.setProjectName(auditProject);
				}
			}

		} catch (WIPRowsException e) {
			throw WrapperException.wrap(e);
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
		return planRow;

	}
	*/
	protected void save() throws Exception {
		try {
			super.save();
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

}
