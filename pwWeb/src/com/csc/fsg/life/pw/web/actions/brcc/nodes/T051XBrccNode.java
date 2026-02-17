/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import java.sql.*;

import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.actions.plansummary.*;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.environment.Environment;

/* Modifications: T0091 */

/**
 * Class T051XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T051XBrccNode extends ZLevelNode {

	private final String DISPLAY = "interest rate";

	private ArrayList<String> subsetVal = null;

	/**
	 * Constructor T051XBrccNode
	 */

	public T051XBrccNode() {
		super();

	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {
		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

			td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(
			        this.currTblID);
			tableDDL = td.getDDLName();
		
			tableName = AVManager.getTableName(environment.getId(),
			        td.getTableName()).trim();

			String selQuery = "select * from "+environment.getSchema()+"."+td.getTableName();

			linkValues = iBrccUnit.getLinkValues();
			String cond = buildWhereClause(linkValues);

			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			ps = conn.prepareStatement(selQuery + cond);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + cond);
			rs = ps.executeQuery();

			Vector<Row> rowVect = td.hydrateFrom(rs, environment.getId(), false,false);

			HashMap<String, ArrayList<String>> missingValues = checkDurations(rowVect, td);
			iBrccUnit.setSuccessFlag(successFlag);
			getReport(missingValues);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}

	/**
	 * Method buildWhereClause
	 * 
	 * @param al
	 * @return
	 */

	public String buildWhereClause(ArrayList al) {

		String whereClause = "";
		String subsets = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}
		if (subsets.length() > 0) {
			subsets = subsets.substring(0, (subsets.length() - 1));
		}

		whereClause += " where TABLE_SUBSET in (" + subsets + ")"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'";

		return whereClause;

	}

	private HashMap<String, ArrayList<String>> checkDurations(Vector<Row> rows, TableDescriptor td)
	        throws Exception {

		HashMap<String, ArrayList<String>> missingValues = new HashMap<String, ArrayList<String>>();
		String[] durations = iBrccUnit
		        .getFilterParameter(BrccConstants.DURATION);
		int startDur = Integer.parseInt(durations[0]);
		int endDur = Integer.parseInt(durations[1]);

		subsetVal = new ArrayList<String>();
		
		for (int i = 0; i < rows.size(); i++) {
			Row row = rows.get(i);
			String startPolYr = row.getValueOf(FieldNames.T051X_STRT_PLCY_YY);
			String endPolYr = row.getValueOf(FieldNames.T051X_ENDING_POLICY_YEAR);
			String subset = row.getTableSubset();

			int start_pol_yr = Integer.parseInt(startPolYr);
			int end_pol_yr = Integer.parseInt(endPolYr);

			subsetVal.add(subset);

			if ((startDur > start_pol_yr) && (endDur < end_pol_yr)) {
				successFlag = true;
				continue;
			} else if (startDur < start_pol_yr) {

				ArrayList<String> missingDurations = new ArrayList<String>();
				for (int j = startDur; j < start_pol_yr; j++)
					missingDurations.add(j + "");

				successFlag = false;
				missingValues.put(subset, missingDurations);

			} else if (endDur > end_pol_yr) {

				ArrayList<String> missingDurations = new ArrayList<String>();
				if (endDur != 999) {
					for (int j = end_pol_yr + 1; j <= endDur; j++)
						missingDurations.add(j + "");

				}
				successFlag = false;
				missingValues.put(subset, missingDurations);
			}

		}
		return missingValues;
	}

	/**
	 * Method getReport
	 * 
	 * @param missingValues
	 * @return
	 * @throws Exception
	 */

	public CSCRtfTable getReport(HashMap<String, ArrayList<String>> missingValues) throws Exception {

		table = new CSCRtfTable(1);
		// table.addCSCHeaderCell(iBrccUnit.getCheckboxName().toUpperCase(),table.subHeading,1,1);
		BrccRtf brccRtf = iBrccUnit.getBrccRtf();
		HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
		String cbName = iBrccUnit.getCheckboxName().toUpperCase();

		if (!reportNode.containsKey(cbName)) {
			table.addCSCHeaderCell(cbName, table.subHeading, 1, 1);

		}

		String temp = "";

		if ((subsetVal != null) && !subsetVal.isEmpty()) {
			for (int i = 0; i < subsetVal.size(); i++) {
				temp += subsetVal.get(i) + ",";
			}
		} else {
			for (int i = 0; i < linkValues.size(); i++) {
				temp += linkValues.get(i) + ",";
			}

		}

		if (successFlag == true) {
			table.addCSCHeaderCell("Continuity Check Successful for "
			        + tableDDL + "(" + tableName + ")", table.subHeading, 1, 1);
			table.addCSCCell("");
		} else {
			table.addCSCHeaderCell(
			        "Continuity Check Complete. Missing Information Noted.",
			        table.subHeading, 1, 1);

			if (temp.length() > 0) {
				temp = temp.substring(0, (temp.length() - 1));
			}
			table.addCSCCell(tableDDL + "(" + tableName + ")" + " Subsets : "
			        + temp, 1, 1);

			table.addCSCCell("");

			if (missingValues.size() > 0) {
				table.addCSCHeaderCell("Rate Information missing as follows :",
				        table.subHeading1, 1, 1);
				Iterator<String> iterator = missingValues.keySet().iterator();

				while (iterator.hasNext()) {
					String subset = iterator.next().toString();
					ArrayList<String> durations = missingValues.get(subset);

					for (int i = 0; i < durations.size(); i++) {
						String text = tableDDL + "(" + tableName + ")" + ","
						        + subset + ",policy year duration"
						        + durations.get(i) + "," + DISPLAY
						        + " missing.";

						table.addCSCCell(text);
					}

				}

			}
		}
		table.addCSCCell("");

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

		return null;

	}

}
