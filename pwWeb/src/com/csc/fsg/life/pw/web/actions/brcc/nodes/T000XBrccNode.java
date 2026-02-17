/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.sql.*;
import java.util.*;


import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.web.actions.plansummary.CSCRtfTable;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderT000X;

/* Modifications: T0103, T0091, CCCV-E768 */

/**
 * Class T000XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T000XBrccNode implements IBrccNode {

	private T000XBrccNode _instance = null;

	private IBrccUnit iBrccUnit = null;

	private String currTblID = null;

	private String nextTblID = null;

	private CSCRtfTable table = null;

	private boolean successFlag = true;

	/**
	 * Constructor T000XBrccNode
	 */

	public T000XBrccNode() {
	}

	/**
	 * Method newInstance
	 * 
	 * @return
	 */

	public T000XBrccNode newInstance() {

		_instance = new T000XBrccNode();
		return _instance;
	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		ArrayList<String> retValues = new ArrayList<String>();

		String className = this.nextTblID;

		int pos = className.indexOf("/");

		if (pos != -1) {
			String splClass = className.substring(0, pos);
			String stdClass = className.substring(pos + 1);

			String[] splClassValues = iBrccUnit
			        .getFilterParameter(BrccConstants.SPL_CLASS);

			if (splClassValues.length > 0) {
				this.nextTblID = splClass;
			} else {
				this.nextTblID = stdClass;
			}

		}

		String query = buildWhereClause();
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {

			conn = DBConnMgr.getInstance()
			        .getConnection(iBrccUnit.getEnvironment().getId(),DBConnMgr.APPL);
			stmt = conn.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
			rs = stmt.executeQuery();
			int count = 0;

			while (rs.next()) {
				count++;
				retValues.add(rs.getString("TABLE_PTR_SUBSET").trim());
			}
			if (count == 0) {
				successFlag = false;

				iBrccUnit.setSuccessFlag(false);
				getReport();
			}
	
		} finally {

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);

		}
		if (successFlag) {
			iBrccUnit.pushLinkValuesToNext(retValues);
		}

	}

	private String buildWhereClause() {
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(iBrccUnit.getPlanCriteria());
		planCriteria.setEnvironment(iBrccUnit.getEnvironment().getId());
		planCriteria.setTablePtrId(nextTblID);
		planCriteria.setTablePtrVar(iBrccUnit.getTableZeroVariance());
		return new SQLBuilderT000X(planCriteria).buildSelectColumnStatement(PlanCriteriaTO.TABLE_PTR_SUBSET_NAME);
	}

	/**
	 * Method setUnitHandle
	 * 
	 * @param iBrccUnit
	 */

	public void setUnitHandle(IBrccUnit iBrccUnit) {
		this.iBrccUnit = iBrccUnit;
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

	/**
	 * Method getReport
	 * 
	 * @throws Exception
	 */

	public void getReport() throws Exception {

		TableDescriptor td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(this.nextTblID);

		
			table = new CSCRtfTable(1);
			table.addCSCCell("");

			BrccRtf brccRtf = iBrccUnit.getBrccRtf();
			HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
			String cbName = iBrccUnit.getCheckboxName().toUpperCase();

			if (!reportNode.containsKey(cbName)) {
				table.addCSCHeaderCell(cbName, table.subHeading, 1, 1);
				table
				        .addCSCHeaderCell(
				                "Continuity Check Complete. Missing Information Noted.",
				                table.subHeading, 1, 1);

			}
			// SPR 2405
			// table.addCSCHeaderCell("Continuity Check Complete. Missing
			// Information Noted.",table.subHeading,1,1);
			table.addCSCCell("", 1, 1);

			table.addCSCCell("Plan does not contain pointer to "
			        + td.getDDLName()
			        + " "
			        + AVManager.getTableName(iBrccUnit.getEnvironment().getId(), td
			                .getTableName()));
			table.addCSCCell("");

			String nodeStr = currTblID + "-" + nextTblID;

			/*
			 * if(!reportNodeAl.contains(nodeStr) ||
			 * !reportNodeAl.contains(iBrccUnit.getCheckboxName().toUpperCase())) {
			 * brccRtf.addReportNodeID(iBrccUnit.getCheckboxName().toUpperCase());
			 * brccRtf.addReportNodeID(nodeStr); brccRtf.addReportTable(table); }
			 */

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
