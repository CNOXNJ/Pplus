/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;


import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.web.actions.plansummary.CSCRtfTable;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091 */

/**
 * Class T025XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T025XBrccNode extends ZLevelNode {

	ArrayList subsetValues = new ArrayList();

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		rateCol = "Declared Interest Rate";
	

		td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(this.currTblID);
		tableDDL = td.getDDLName();
		tableName = AVManager.getTableName(iBrccUnit.getEnvironment().getId(),
		        td.getTableName()).trim();

		linkValues = iBrccUnit.getLinkValues();

		boolean rowFlag = getRowSize(linkValues);

		if (rowFlag) {
			iBrccUnit.setSuccessFlag(successFlag);
			getReport();
		} else {
			successFlag = false;

			iBrccUnit.setSuccessFlag(false);
			getMidLevelReport();

		}

	}

	/**
	 * Method getReport
	 * 
	 * @throws Exception
	 */

	public void getReport() throws Exception {

		table = new CSCRtfTable(1);

		BrccRtf brccRtf = iBrccUnit.getBrccRtf();
		HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
		String cbName = iBrccUnit.getCheckboxName().toUpperCase();

		if (!reportNode.containsKey(cbName)) {
			table.addCSCHeaderCell(cbName, table.subHeading, 1, 1);

		}

		String temp = "";

		if (!subsetValues.isEmpty()) {
			for (int i = 0; i < subsetValues.size(); i++) {
				temp += subsetValues.get(i) + ",";
			}
		} else {
			for (int i = 0; i < linkValues.size(); i++) {
				temp += linkValues.get(i) + ",";
			}
		}

		if (temp.length() > 0) {
			temp = temp.substring(0, (temp.length() - 1));
		}
		// SPR 2405
		if (successFlag == true) {
			// table.addCSCHeaderCell("Continuity Check Successful for
			// "+td.getTableName(),table.subHeading,1,1);
			table.addCSCHeaderCell("Continuity Check Successful for "
			        + tableDDL + "(" + tableName + ")", table.subHeading, 1, 1);
			table.addCSCCell(" Subsets : " + temp, 1, 1);
			table.addCSCCell("");
		} else {

			table.addCSCHeaderCell(
			        "Continuity Check Complete. Missing Information Noted.",
			        table.subHeading, 1, 1);

			// table.addCSCCell(td.getDDLName()+ " Subsets : "+temp,1,1);
			table.addCSCCell(tableDDL + "(" + tableName + ")" + " Subsets : "
			        + temp, 1, 1);
			table.addCSCCell("");

			table.addCSCHeaderCell("Rate Information missing as follows :",
			        table.subHeading1, 1, 1);
			table.addCSCCell("");
			for (int i = 0; i < linkValues.size(); i++) {
				if (!subsetValues.contains(linkValues.get(i))) {
					table.addCSCCell(td.getDDLName() + "," + linkValues.get(i)
					        + "," + rateCol + "missing");
				}
			}

		}

		String nodeStr = currTblID;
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

	/**
	 * Method getRowSize
	 * 
	 * @param al
	 * @return
	 * @throws Exception
	 */

	public boolean getRowSize(ArrayList al) throws Exception {

		Environment environment = iBrccUnit.getEnvironment();
		
		StringBuffer whereClause = new StringBuffer();
		String retStr = "";
		boolean retFlag = true;
		String[] str;

		String faceAmtDDL = null;

		String subsets = "";
		String temp = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}

		subsets = subsets.substring(0, (subsets.length() - 1));
		
		whereClause.append("Select COUNT(*) from " + environment.getSchema()
		        + "." + td.getDDLName() + " where TABLE_SUBSET in (" + subsets
		        + ")" + " and ( ISSUE_STATE ='" + iBrccUnit.getIssueState()
		        + "' or ISSUE_STATE LIKE ? )"
		        // + HighValueHandler.getHighValues(3) + "' )"
		        + " and PRODUCT_PREFIX ='" + iBrccUnit.getProductPrefix() + "'"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'");

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try {

			ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(environment.getId(), this.currTblID, "H");

			filterNames = new ArrayList<String>();
			ddlNames = new ArrayList<String>();

			for (int j = 0; j < brccObjs.size(); j++) {
				BrccFilterObject obj = brccObjs.get(j);
				String filterName = obj.getFilter_name().trim();
				String ddlName = obj.getDdlName().trim();

				temp = "";

				if (filterName != null) {
					filterNames.add(filterName);
				}
				if (ddlName != null) {
					ddlNames.add(ddlName);
				}

				str = iBrccUnit.getFilterParameter(filterName);

				if (str != null) {

					if (filterName.equalsIgnoreCase(BrccConstants.FACE_AMOUNT)) {
						faceAmtDDL = ddlName;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
						whereClause.append(" and " + ddlName
						        + " =(select MAX (" + ddlName + ") from "
						        + environment.getSchema() + "."
						        + td.getDDLName() + " where " + ddlName
						        + " <= '" + str[0] + "' and COMPANY_CODE='"
						        + iBrccUnit.getCompanyCode()
						        + "' and TABLE_SUBSET in(" + subsets + "))");
					} else if (!(filterName.equalsIgnoreCase(BrccConstants.AGE) || filterName
					        .equalsIgnoreCase(BrccConstants.DURATION))) {

						for (String element : str) {
							temp += "'" + element + "',";
						}

						if (temp.length() > 0) {
							temp = temp.substring(0, (temp.length() - 1));

							whereClause.append(" and (" + ddlName + " in ("
							        + temp + ") " + "OR " + ddlName
							        + " LIKE ? " + ")");
						}
					}
				}

			}

			retStr = whereClause.toString();

			if (faceAmtDDL != null) {
				if (iBrccUnit.getFaceAmtHVCheck()) {
					whereClause
					        .append(" and " + faceAmtDDL + "=" + face_amt_hv);
				} else {
					whereClause
					        .append(" and ("
					                + faceAmtDDL
					                + "=(select MIN ("
					                + faceAmtDDL
					                + ") from "
					                + environment.getSchema()
					                + "."
					                + td.getDDLName()
					                + " "
					                + retStr
					                + " AND "
					                + faceAmtDDL
					                + " >= "
					                + iBrccUnit
					                        .getFilterParameter(BrccConstants.FACE_AMOUNT)[0]
					                + "))");

				}
			}

			retStr = whereClause.toString();

			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			ps = conn.prepareStatement(retStr);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, retStr);
			rs = ps.executeQuery();

			rs.next();
			int size = rs.getInt(1);

			if (size == 0)
				retFlag = false;

	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			DBConnMgr.getInstance().releaseConnection(conn);
		}

		return retFlag;

	}
}
