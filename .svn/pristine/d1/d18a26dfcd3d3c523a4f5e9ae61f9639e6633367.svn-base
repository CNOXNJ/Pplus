/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import java.sql.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.actions.brcc.*;

import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.plansummary.*;

/* Modifications: T0103, T0091, CCCV-E768 */

/**
 * Class T015XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T015XBrccNode extends ZLevelNode {

	boolean successFlag;

	public T015XBrccNode() {

		super();
		super.rateCol = "No Premium tax found for Plan filters";
		durCol = "DURATION";
	}

	public void triggerBrccNodeProcess() throws Exception {

		Connection conn = null;
		try {
		

			td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(currTblID);

			tableDDL = td.getDDLName();
			tableName = td.getTableName();

			conn = DBConnMgr.getInstance().getConnection(iBrccUnit.getEnvironment().getId(),DBConnMgr.BUSINESS_RULES);
			durationCheck(conn);

		
		} finally {

			DBConnMgr.getInstance().releaseConnection(conn);

			iBrccUnit.setSuccessFlag(successFlag);
			getReport();
		}

	}

	/**
	 * Method buildWhereClause
	 * 
	 * @return
	 * @throws Exception
	 */

	private String buildWhereClause() throws Exception {

		StringBuffer whereClause = new StringBuffer();

		String[] str1 = iBrccUnit
		        .getFilterParameter(BrccConstants.POL_EFFECTIVE_DATE);

		whereClause.append(" where (STATE_CODE='" + iBrccUnit.getIssueState()
		        + "' or STATE_CODE  LIKE ? ) " + " and (LOB_CODE='"
		        + iBrccUnit.getLineOfBusiness() + "' or LOB_CODE LIKE ? )"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'"
		        + " and PRODUCT_PREFIX='" + iBrccUnit.getProductPrefix() + "'"
		        + " and EFFECTIVE_DATE = (SELECT MAX (EFFECTIVE_DATE) from "
		        + iBrccUnit.getEnvironment().getSchema() + "." + td.getDDLName()
		        + " where EFFECTIVE_DATE <= '" + str1[0]
		        + "' and COMPANY_CODE='" + iBrccUnit.getCompanyCode()
		        + "' and (STATE_CODE='" + iBrccUnit.getIssueState()
		        + "' or STATE_CODE  LIKE ? )" + " and (LOB_CODE='"
		        + iBrccUnit.getLineOfBusiness() + "' or LOB_CODE LIKE ? )"
		        + " and PRODUCT_PREFIX='" + iBrccUnit.getProductPrefix() + "'"
		        + ")");

		return whereClause.toString();

	}

	private void durationCheck(Connection conn) throws Exception {

		String[] filterStr = iBrccUnit
		        .getFilterParameter(BrccConstants.DURATION);
		int startDuration = 999;
		int endDuration = 999;

		startDuration = Integer.parseInt(filterStr[0]);
		endDuration = Integer.parseInt(filterStr[1]);

		int maxDurationFromDB = 0;
		int durationDiff = 0;

		if (reportAl == null)
			reportAl = new ArrayList<String>();

		String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
		        + "." + td.getDDLName() + " " + buildWhereClause();

		ResultSet rs = null;
		PreparedStatement ps = null;

		try {

			ps = conn.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
			rs = ps.executeQuery();
			rs.next();
			int size = rs.getInt(1);

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			if (size == 0) // *** no matches found
			{
				successFlag = false;
				reportAl.add(tableDDL + " (" + tableName + ")" + "," + rateCol);
			} else {

				query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
				        + "." + td.getDDLName() + " " + buildWhereClause()
				        + " and " + durCol + " = " + dur_hv;

				ps = conn.prepareStatement(query);
				BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
				rs = ps.executeQuery();
				rs.next();
				size = rs.getInt(1);
				Utils.closeResultSet(rs);
				Utils.closePreparedStatement(ps);
				if (size == 0) // *** duration hv not present
				{
					successFlag = false;

					reportAl.add(tableDDL + " (" + tableName + ")"
					        + ",duration " + dur_hv + " missing.");
					if ((startDuration != 999) && (endDuration != 999)) {
						query = "Select MAX(" + durCol + ") from "
						        + iBrccUnit.getEnvironment().getSchema() + "."
						        + td.getDDLName() + " " + buildWhereClause();

						ps = conn.prepareStatement(query);
						BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
						rs = ps.executeQuery();
						while (rs.next()) {
							maxDurationFromDB = rs.getInt(1);
						}
						Utils.closeResultSet(rs);

						durationDiff = endDuration - maxDurationFromDB;

						if (durationDiff > 0) // ***some durations missing
						{
							if ((maxDurationFromDB == 0)
							        || (maxDurationFromDB < startDuration)) {
								maxDurationFromDB = startDuration - 1;
							}

							for (int missDurLoop = maxDurationFromDB + 1; missDurLoop <= endDuration; missDurLoop++) {
								reportAl.add(tableDDL + " (" + tableName + ")"
								        + ",duration " + missDurLoop
								        + " missing.");
							}
						}
					}
				}
			}

		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
		}
	}

	/**
	 * Method getReport
	 * 
	 * @throws Exception
	 */

	public void getReport() throws Exception {

		table = new CSCRtfTable(1);
		table = new CSCRtfTable(1);
		BrccRtf brccRtf = iBrccUnit.getBrccRtf();
		HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
		String cbName = iBrccUnit.getCheckboxName().toUpperCase();

		if (!reportNode.containsKey(cbName)) {
			table.addCSCHeaderCell(cbName, table.subHeading, 1, 1);
		}

		// SPR 2405
		if (successFlag == true) {
			table.addCSCHeaderCell("Continuity Check Successful for "
			        + tableDDL + "(" + tableName + ")", table.subHeading, 1, 1);
			table.addCSCCell("");
		} else {
			table.addCSCHeaderCell(
			        "Continuity Check Complete. Missing Information Noted for "
			                + tableDDL + "(" + tableName + ") .",
			        table.subHeading, 1, 1);

			table.addCSCCell("");
			table.addCSCHeaderCell("Rate Information missing as follows :",
			        table.subHeading1, 1, 1);

			for (int i = 0; i < reportAl.size(); i++) {
				table.addCSCCell(reportAl.get(i));
			}

			table.addCSCCell("");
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

}
