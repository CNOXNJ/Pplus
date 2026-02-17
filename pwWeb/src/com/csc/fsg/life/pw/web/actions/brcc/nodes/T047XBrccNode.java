/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.common.util.*;

import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.actions.plansummary.*;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.environment.Environment;

/* Modifications: T0103, T0091 */

/**
 * Class T047XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T047XBrccNode implements IBrccNode {

	private String currTblID = null;

	private String nextTblID = null;

	private IBrccUnit iBrccUnit = null;

	private boolean successFlag = true;

	private CSCRtfTable table = null;

	private boolean noPointers;

	/**
	 * Constructor T047XBrccNode
	 */

	public T047XBrccNode() {
	}

	/**
	 * Method setUnitHandle
	 * 
	 * @param iUnitHandle
	 */

	public void setUnitHandle(IBrccUnit iUnitHandle) {
		this.iBrccUnit = iUnitHandle;
	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		ArrayList<String> retValues = new ArrayList<String>();

		boolean naFlag = false;

		String selectClause = buildSelectClause();
		StringBuffer whereClause = new StringBuffer();
		buildWhereClause(whereClause);
		String query = selectClause + " " + whereClause.toString();

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

			
			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			ps = conn.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
			rs = ps.executeQuery();
			int count = 0;

			while (rs.next()) {
				count++;

				if (nextTblID.equals("049")) {

					String[] sexCodes = iBrccUnit
					        .getFilterParameter(BrccConstants.SEX);

					if (sexCodes != null) {
						String polType = iBrccUnit
						        .getFilterParameter(BrccConstants.POL_TYPE)[0];

						if (containsValue(sexCodes, "M")) {
							if (polType.equals("L")) {
								String m_lev = rs.getString(
								        "ML_LEVMRT_ASMP_TBL").trim();
								if (!retValues.contains(m_lev)
								        && !m_lev.equals(Constants.NA)) {
									retValues.add(m_lev);
								}
								if (m_lev.equals(Constants.NA)) {
									naFlag = true;
								}
							}

							if (polType.equals("V")) {
								String m_var = rs.getString(
								        "ML_VARMRT_ASMP_TBL").trim();

								if (!retValues.contains(m_var)
								        && !m_var.equals(Constants.NA)) {
									retValues.add(m_var);
								}
								if (m_var.equals(Constants.NA)) {
									naFlag = true;
								}
							}
						}

						if (containsValue(sexCodes, "F")) {

							if (polType.equals("L")) {
								String f_lev = rs.getString(
								        "FEM_LVMRT_ASMP_TBL").trim();
								if (!retValues.contains(f_lev)
								        && !f_lev.equals(Constants.NA)) {
									retValues.add(f_lev);
								}
								if (f_lev.equals(Constants.NA)) {
									naFlag = true;
								}

							}
							if (polType.equals("V")) {
								String f_var = rs.getString(
								        "FEM_VRMRT_ASMP_TBL").trim();

								if (!retValues.contains(f_var)
								        && !f_var.equals(Constants.NA)) {
									retValues.add(f_var);
								}
								if (f_var.equals(Constants.NA)) {
									naFlag = true;
								}
							}
						}

						if (containsValue(sexCodes, "U")) {

							if (polType.equals("L")) {
								String u_lev = rs.getString(
								        "UNSX_LEV_MORT_ATBL").trim();
								if (!retValues.contains(u_lev)
								        && !u_lev.equals(Constants.NA)) {
									retValues.add(u_lev);
								}
								if (u_lev.equals(Constants.NA)) {
									naFlag = true;
								}
							}

							if (polType.equals("V")) {
								String u_var = rs.getString(
								        "UNSX_VAR_MORT_ATBL").trim();

								if (!retValues.contains(u_var)
								        && !u_var.equals(Constants.NA)) {
									retValues.add(u_var);
								}
								if (u_var.equals(Constants.NA)) {
									naFlag = true;
								}
							}
						}
					}

				} else if (nextTblID.equals("051")) {
					String g_lev = rs.getString("GDLN_LEV_INT_TBL");

					if (!retValues.contains(g_lev)
					        && !g_lev.equals(Constants.NA)) {
						retValues.add(g_lev);
					}
					if (g_lev.equals(Constants.NA)) {
						naFlag = true;
					}
					String g_snl = rs.getString("GDLN_SNGL_INT_TBL");

					if (!retValues.contains(g_snl)
					        && !g_snl.equals(Constants.NA)) {
						retValues.add(g_snl);
					}
					if (g_snl.equals(Constants.NA)) {
						naFlag = true;
					}
				}

			}

			if (retValues.isEmpty() && naFlag) {
				noPointers = true;
			}

			if ((count == 0) || retValues.isEmpty()) {
				successFlag = false;
				iBrccUnit.setSuccessFlag(false);
				getReport();
			}
	
		} finally {

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			DBConnMgr.getInstance().releaseConnection(conn);
		}

		if (successFlag) {
			iBrccUnit.pushLinkValuesToNext(retValues);
		}

	}

	private boolean buildWhereClause(StringBuffer whereClause) throws Exception {

		boolean params_4 = false;
		TableDescriptor td = iBrccUnit.getEnvironment().getTableDescMgr()
		        .getTableDescriptor(currTblID);

		whereClause.append(" where COMPANY_CODE='" + iBrccUnit.getCompanyCode()
		        + "'" + " and PRODUCT_PREFIX='" + iBrccUnit.getProductPrefix()
		        + "'" + " and PLAN_CODE= '" + iBrccUnit.getPlanCode() + "'"
		        + " and (ISSUE_STATE= '" + iBrccUnit.getIssueState()
		        + "' OR ISSUE_STATE LIKE ? )" + " and ( LINE_OF_BUSINESS= '"
		        + iBrccUnit.getLineOfBusiness() + "' OR LINE_OF_BUSINESS LIKE ? )");

		ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
		        .getEnvironment().getId(), this.currTblID, "H");

		for (int j = 0; j < brccObjs.size(); j++) {
			BrccFilterObject obj = brccObjs.get(j);
			String filterName = obj.getFilter_name().trim();
			String ddlName = obj.getDdlName().trim();

			String[] array = iBrccUnit.getFilterParameter(filterName);

			String strVal = "";

			for (String element : array) {
				strVal += "'" + element + "',";
			}

			if (filterName.equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
				whereClause.append(" and " + ddlName + " =(select MAX ("
				        + ddlName + ") from " + iBrccUnit.getEnvironment().getSchema()
				        + "." + td.getDDLName() + " where " + ddlName + " <= '"
				        + array[0] + "' and COMPANY_CODE='"
				        + iBrccUnit.getCompanyCode() + "'"
				        + " and PRODUCT_PREFIX='"
				        + iBrccUnit.getProductPrefix() + "'"
				        + " AND PLAN_CODE = '" + iBrccUnit.getPlanCode()
				        + "'  " + " and (ISSUE_STATE= '"
				        + iBrccUnit.getIssueState()
				        + "' OR ISSUE_STATE LIKE ? )"
				        + " and (LINE_OF_BUSINESS= '" + iBrccUnit.getLineOfBusiness()
				        + "' OR LINE_OF_BUSINESS LIKE ? )) ");

				params_4 = true;
			} else {
				if (strVal.length() > 0) {
					strVal = strVal.substring(0, (strVal.length() - 1));
					whereClause.append(" and (" + ddlName.trim() + " in ("
					        + strVal + ") " + " OR " + ddlName + " LIKE ? "
					        + ")");
				}
			}
		}

		return params_4;
	}

	private String buildSelectClause() {

		TableDescriptor td = iBrccUnit.getEnvironment().getTableDescMgr()
		        .getTableDescriptor(currTblID);
		StringBuffer selectClause = new StringBuffer();

		selectClause.append("SELECT ");

		if (nextTblID.equals("049")) {

			selectClause.append("ML_LEVMRT_ASMP_TBL,");
			selectClause.append("ML_VARMRT_ASMP_TBL,");

			selectClause.append("FEM_LVMRT_ASMP_TBL,");
			selectClause.append("FEM_VRMRT_ASMP_TBL,");

			selectClause.append("UNSX_LEV_MORT_ATBL,");
			selectClause.append("UNSX_VAR_MORT_ATBL");

		} else if (nextTblID.equals("051")) {
			selectClause.append("GDLN_LEV_INT_TBL,");
			selectClause.append("GDLN_SNGL_INT_TBL");
		}

		selectClause.append(" FROM " + iBrccUnit.getEnvironment().getSchema() + "."
		        + td.getDDLName());

		String selectCl = selectClause.toString();

		return selectCl;
	}

	/**
	 * Method setLinkIndex
	 * 
	 * @param linkIndex
	 */

	public void setLinkIndex(int linkIndex) {
	}

	/**
	 * Method setCurrentNodeTblID
	 * 
	 * @param tblID
	 */

	public void setCurrentNodeTblID(String tblID) {
		this.currTblID = tblID;
	}

	/**
	 * Method setNextNodeTblID
	 * 
	 * @param tblID
	 */

	public void setNextNodeTblID(String tblID) {
		this.nextTblID = tblID;
	}

	/**
	 * Method setSplTblPtrsFlag
	 * 
	 * @param flag
	 */

	public void setSplTblPtrsFlag(boolean flag) {
	}

	private boolean containsValue(String[] array, String value) {

		for (String element : array) {
			if (value.equals(element)) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Method getReport
	 * 
	 * @throws Exception
	 */

	public void getReport() throws Exception {

		TableDescriptor td = iBrccUnit.getEnvironment().getTableDescMgr()
		        .getTableDescriptor(nextTblID);

	
			table = new CSCRtfTable(1);
			table.addCSCCell("");
			BrccRtf brccRtf = iBrccUnit.getBrccRtf();
			HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
			String cbName = iBrccUnit.getCheckboxName().toUpperCase();

			if (!reportNode.containsKey(cbName)) {

				table.addCSCHeaderCell(cbName, table.subHeading, 1, 1);
			}

			table.addCSCHeaderCell(
			        "Continuity Check Complete. Missing Information Noted.",
			        table.subHeading, 1, 1);
			table.addCSCCell("", 1, 1);
			if (noPointers) {
				table.addCSCCell("Pointer from "
				        + td.getDDLName()
				        + "("
				        + td.getTableName()
				        + ") to"
				        + td.getDDLName()
				        + "("
				        + (AVManager.getTableName(iBrccUnit.getEnvironment().getId(),
				                td.getTableName())).trim() + ") is N/A", 1, 4);
				table.addCSCCell("", 1, 4);

			} else {
				table.addCSCCell(td.getDDLName()
				        + "("
				        + td.getTableName()
				        + ") does not contain pointers to "
				        + td.getDDLName()
				        + AVManager.getTableName(iBrccUnit.getEnvironment().getId(),
				                td.getDDLName()).trim());
				table.addCSCCell("");
			}
			String nodeStr = currTblID + "-" + nextTblID;

			ArrayList<String> paths = null;

			if (!reportNode.containsKey(cbName)) {
				paths = new ArrayList<String>();
				paths.add(nodeStr);
				brccRtf.addReportNodeID(cbName, paths);
				brccRtf.addReportTable(table);
			} else {
				paths = reportNode.get(cbName);
				if (!paths.contains(nodeStr)) {
					paths.add(nodeStr);
					brccRtf.addReportNodeID(cbName, paths);
					brccRtf.addReportTable(table);

				}
			}

	

	}

}
