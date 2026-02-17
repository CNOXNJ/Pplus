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
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091, CCCV-E768 */

/**
 * Class TAB1FBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TAB1FBrccNode extends ZLevelNode {

	private ArrayList<String> reportCheckCols = null;

	private final String MAX_AGE = "MAX_ISSUE_AGE";

	private final String POL_YR_DURATION = "POL_YR_DURATION";

	private final String CAL_YR_DURATION = "CAL_YR_DURATION";

	private final String AB2_TBLID = "AB2";

	protected ArrayList<String> filterNames = null;

	protected ArrayList<String> DDLNames = null;

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		Connection conn = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

			reportCheckCols = new ArrayList<String>();
			reportCheckCols.add(POL_YR_DURATION);
			reportCheckCols.add(CAL_YR_DURATION);
			rateCol = "surrender penalty amount or percent";

			td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(
			        this.currTblID);
			tableDDL = td.getDDLName();
		
			tableName = AVManager.getTableName(environment.getId(),
			        td.getTableName()).trim();

			linkValues = iBrccUnit.getLinkValues();
			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			boolean rowFlag = getRowSize(linkValues, conn);

			if (rowFlag) {
				for (int i = 0; i < linkValues.size(); i++) {
					whereClauseStr = buildWhereClause(linkValues,
					        (String) linkValues.get(i));
					ageDurationCheck((String) linkValues.get(i), conn);

				}

				iBrccUnit.setSuccessFlag(successFlag);
				getReport();
			} else {
				successFlag = false;

				iBrccUnit.setSuccessFlag(false);
				getMidLevelReport();

			}

		} finally {
		
			DBConnMgr.getInstance().releaseConnection(conn);
		}

	}

	/**
	 * Method ageDurationCheck
	 * 
	 * @param subset
	 * @throws Exception
	 */

	public void ageDurationCheck(String subset, Connection conn)
	        throws Exception {

		String[] filterStr = iBrccUnit.getFilterParameter("Age");
		int startAge = Integer.parseInt(filterStr[0]);
		int endAge = Integer.parseInt(filterStr[1]);

		int ageDiff = -1;
		int maxAgeFromDB = 0;
		int size = 0;

		if (reportAl == null) {
			reportAl = new ArrayList<String>();
		}

		PreparedStatement stmt = null;
		ResultSet rs = null;

		try {

			String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
			        + "." + td.getDDLName() + " " + whereClauseStr + " "
			        + buildFaceAmtWhereClause(subset) + " " + " and " + MAX_AGE
			        + " = " + age_hv;

			stmt = conn.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
			rs = stmt.executeQuery();

			rs.next();
			size = rs.getInt(1);
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
			
			if (size == 0) // no Age high values found
			{
				reportAl.add(tableDDL + "(" + tableName + ")" + "," + subset
				        + ",age" + age_hv + "," + rateCol + " missing.");
				// successFlag = false;
				// hvFoundFlag = true;

				if ((startAge != 999) && (endAge != 999)) {
					successFlag = true;
					query = "Select MAX(" + MAX_AGE + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td.getDDLName() + " " + whereClauseStr + " "
					        + buildFaceAmtWhereClause(subset) + " " + " and "
					        + MAX_AGE + " >= " + startAge;
					
					stmt = conn.prepareStatement(query);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
					rs = stmt.executeQuery();

					while (rs.next()) {
						maxAgeFromDB = rs.getInt(1);
					}
					Utils.closeResultSet(rs);
					Utils.closePreparedStatement(stmt);
					ageDiff = endAge - maxAgeFromDB;

					if (ageDiff <= 0) // Age >= to endAge is available
					{
						for (int i = 0; i < reportCheckCols.size(); i++) {
							durationCheck(subset, conn,  startAge,
							        endAge, false, reportCheckCols
							                .get(i));
						}

					} else // some Ages missing
					{
						// successFlag=false;
						successFlag = false;
						if ((maxAgeFromDB == 0) || (maxAgeFromDB < startAge)) {
							maxAgeFromDB = startAge - 1;
						}
						for (int ageLoop = maxAgeFromDB + 1; ageLoop <= endAge; ageLoop++) {
							reportAl.add(tableDDL + "(" + tableName + ")" + ","
							        + subset + ",age" + ageLoop + "," + rateCol
							        + " missing.");

						}

						for (int i = 0; i < reportCheckCols.size(); i++) {

							durationCheck(subset, conn,  startAge,
							        maxAgeFromDB, false,
							        reportCheckCols.get(i));

						}

					}

				} else {
					successFlag = false;
				}
			} else // Age high values found
			{
				for (int i = 0; i < reportCheckCols.size(); i++) {
					durationCheck(subset, conn,  startAge, endAge,
					        true, reportCheckCols.get(i));
				}

			}

	
		} finally {

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
		}

	}

	private void durationCheck(String subset, Connection conn,
	        int startAge, int endAge,
	        boolean hvFlag, String MAX_DURATION) throws Exception {

		String durationCol = "";

		if (MAX_DURATION.equals(POL_YR_DURATION)) {
			durationCol = "Policy Year Duration";
		} else if (MAX_DURATION.equals(CAL_YR_DURATION)) {
			durationCol = "Calendar Year Duration";
		}

		String[] filterStr = iBrccUnit.getFilterParameter("Duration");
		int startDuration = Integer.parseInt(filterStr[0]);
		int endDuration = Integer.parseInt(filterStr[1]);

		int maxDurationFromDB = 0;
		int durationDiff = 0;

		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			if (hvFlag) // *** if age highValues is present
			{
				String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
				        + "." + td.getDDLName() + " " + whereClauseStr + " "
				        + buildFaceAmtWhereClause(subset) + " " + " and "
				        + MAX_DURATION + " = " + dur_hv + " and " + MAX_AGE + " = "
				        + age_hv;

				ps = conn.prepareStatement(query);
				BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
				rs = ps.executeQuery();

				rs.next();
				int size = rs.getInt(1);

				Utils.closeResultSet(rs);
				Utils.closePreparedStatement(ps);
				if (size == 0) // Age Found, no duration high value found
				{

					successFlag = false;
					reportAl.add(tableDDL + "(" + tableName + ")" + "," + subset
					        + ",age" + age_hv + "," + durationCol + dur_hv + ","
					        + rateCol + " missing.");
					if ((startDuration != 999) && (endDuration != 999)) {

						query = "Select MAX(" + MAX_DURATION + ") from "
						        + iBrccUnit.getEnvironment().getSchema() + "."
						        + td.getDDLName() + " " + whereClauseStr + " "
						        + buildFaceAmtWhereClause(subset) + " " + " and "
						        + MAX_AGE + " = " + age_hv;

						ps = conn.prepareStatement(query);
						BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
						rs = ps.executeQuery();

						while (rs.next()) {
							maxDurationFromDB = rs.getInt(1);
						}
						Utils.closeResultSet(rs);
						Utils.closePreparedStatement(ps);
						durationDiff = endDuration - maxDurationFromDB;

						if (durationDiff > 0) // *** Age high value present and
						// some durations missing
						{

							if ((maxDurationFromDB == 0)
							        || (maxDurationFromDB < startDuration)) {
								maxDurationFromDB = startDuration - 1;
							}

							for (int missDurLoop = maxDurationFromDB + 1; missDurLoop <= endDuration; missDurLoop++) {
								reportAl.add(tableDDL + "(" + tableName + ")" + ","
								        + subset + ",age" + age_hv + ","
								        + durationCol + " " + missDurLoop + ","
								        + rateCol + " missing.");

							}
						}

					}

				}

			} else // *** if age highValues is not present
			{

				for (int age = startAge; age <= endAge; age++) {

					String query = "Select count(*) from "
					        + iBrccUnit.getEnvironment().getSchema() + "." + td.getDDLName()
					        + " " + whereClauseStr + " "
					        + buildFaceAmtWhereClause(subset) + " " + " and "
					        + MAX_DURATION + " = " + dur_hv + " and " + MAX_AGE
					        + " >= " + age;

					ps = conn.prepareStatement(query);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
					rs = ps.executeQuery();

					rs.next();
					int size = rs.getInt(1);

					Utils.closeResultSet(rs);
					Utils.closePreparedStatement(ps);
					if (size == 0) // *** Age highvalue not present and duration
					// highvalue also not present
					{
						successFlag = false;
						reportAl.add(tableDDL + "(" + tableName + ")" + ","
						        + subset + ",age" + age + "," + durationCol + " "
						        + dur_hv + "," + rateCol + " missing.");

						query = "Select MAX(" + MAX_DURATION + ") from "
						        + iBrccUnit.getEnvironment().getSchema() + "."
						        + td.getDDLName() + " " + whereClauseStr + " "
						        + buildFaceAmtWhereClause(subset) + " " + " and "
						        + MAX_AGE + " >= " + age;

						ps = conn.prepareStatement(query);
						BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
						rs = ps.executeQuery();

						while (rs.next()) {
							maxDurationFromDB = rs.getInt(1);
						}
						Utils.closeResultSet(rs);
						Utils.closePreparedStatement(ps);
						durationDiff = endDuration - maxDurationFromDB;

						if (durationDiff > 0) // some duration missing
						{
							if ((maxDurationFromDB == 0)
							        || (maxDurationFromDB < startDuration)) {
								maxDurationFromDB = startDuration - 1;
							}
							for (int missDurLoop = maxDurationFromDB + 1; missDurLoop <= endDuration; missDurLoop++) {
								reportAl.add(tableDDL + "(" + tableName + ")" + ","
								        + subset + ",age" + age + "," + durationCol
								        + " " + missDurLoop + "," + rateCol
								        + " missing.");
							}

						}
						if (faceAmtDDL != null) {
							if (endDuration > maxDurationFromDB) {
								maxDurationFromDB = endDuration;
							}

							faceAmtCheck(age, startDuration, maxDurationFromDB,
							        conn, subset);
						}
					} else // duration high value found
					{
						if (hvFlag) {
							successFlag = true;
						}

					}

				}
			}
		} finally  {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			
		}

	}

	/**
	 * Method getRowSize
	 * 
	 * @param al
	 * @return
	 * @throws Exception
	 */

	public boolean getRowSize(ArrayList al, Connection conn) throws Exception {

		StringBuffer whereClause = new StringBuffer();
		String retStr = "";
		boolean retFlag = true;
		String[] str;
		ResultSet rs = null;
		PreparedStatement stmt = null;
		String faceAmtDDL = null;

		String subsets = "";
		String temp = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}

		subsets = subsets.substring(0, (subsets.length() - 1));
		whereClause.append("Select COUNT(*) from " + iBrccUnit.getEnvironment().getSchema()
		        + "." + td.getDDLName() + " where TABLE_SUBSET in (" + subsets
		        + ")" + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode()
		        + "'");

		try {

			ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
			        .getEnvironment().getId(), this.currTblID, "H");

			filterNames = new ArrayList<String>();
			DDLNames = new ArrayList<String>();

			for (int j = 0; j < brccObjs.size(); j++) {
				BrccFilterObject obj = brccObjs.get(j);
				String filterName = obj.getFilter_name().trim();
				String ddlName = obj.getDdlName().trim();

				temp = "";

				if (filterName != null) {
					filterNames.add(filterName);
				}
				if (ddlName != null) {
					DDLNames.add(ddlName);
				}

				str = iBrccUnit.getFilterParameter(filterName);

				if (str != null) {

					if (filterName.equalsIgnoreCase(BrccConstants.FACE_AMOUNT)
					        && !str[0].trim().equals("")) {
						faceAmtDDL = ddlName;

					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
						whereClause.append(" and " + ddlName
						        + " =(select MAX (" + ddlName + ") from "
						        + iBrccUnit.getEnvironment().getSchema() + "."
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
							        + temp + ") " + "OR " + ddlName + " LIKE ?"
							        + ")");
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
					                + iBrccUnit.getEnvironment().getSchema()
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

			stmt = conn.prepareStatement(retStr);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, retStr);
			rs = stmt.executeQuery();

			rs.next();
			int size = rs.getInt(1);

			Utils.closeResultSet(rs);

			if (size == 0) {
				retFlag = false;
			}

		} finally {

			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);

		}

		return retFlag;

	}

	/**
	 * Method getMidLevelReport
	 * 
	 * @throws Exception
	 */

	public void getMidLevelReport() throws Exception {

	
			
			TableDescriptor td2 = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(AB2_TBLID);

			table = new CSCRtfTable(4);

			BrccRtf brccRtf = iBrccUnit.getBrccRtf();
			HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
			String cbName = iBrccUnit.getCheckboxName().toUpperCase();

			if (!reportNode.containsKey(cbName)) {
				table.addCSCHeaderCell(cbName, table.subHeading, 1, 4);
				table
				        .addCSCHeaderCell(
				                "Continuity Check Complete. Missing Information Noted.",
				                table.subHeading, 1, 4);

			}
			// SPR 2405
			// table.addCSCHeaderCell("Continuity Check Complete. Missing
			// Information Noted.",table.subHeading,1,4);

			table.addCSCCell("", 1, 4);
			table.addCSCHeaderCell(tableDDL
			        + "("
			        + tableName
			        + ") not finding a match to "
			        + td2.getDDLName()
			        + "("
			        + AVManager.getTableName(iBrccUnit.getEnvironment().getId(),
			                td2.getTableName()).trim()
			        + ") for the following subsets and filters",
			        table.subHeading1, 1, 4);

			String temp = "";

			for (int i = 0; i < linkValues.size(); i++) {
				temp += linkValues.get(i) + ",";
			}
			temp = temp.substring(0, (temp.length() - 1));

			table.addCSCCell(tableDDL + "(" + tableName + ") Subsets :" + temp,
			        1, 4);

			table.addCSCCell("", 1, 4);

			table.addCSCCell("");
			table.addCSCHeaderCell("Filter Name", table.subHeading1, 1, 1);
			table.addCSCHeaderCell("DDL Name", table.subHeading1, 1, 1);
			table.addCSCCell("");

			for (int j = 0; j < filterNames.size(); j++) {
				String filterName = filterNames.get(j);

				if (filterName.equalsIgnoreCase(BrccConstants.AGE)) {
					filterName = BrccConstants.AGE_FILTERNAME;
				} else if (filterName.equalsIgnoreCase(BrccConstants.CALC_TYPE)) {
					filterName = BrccConstants.CALC_TYPE_FILTERNAME;
				} else if (filterName.equalsIgnoreCase(BrccConstants.DURATION)) {
					filterName = BrccConstants.DURATION_FILTERNAME;
				} else if (filterName
				        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
					filterName = BrccConstants.POL_EFFECTIVE_DATE_FILTERNAME;
				} else if (filterName
				        .equalsIgnoreCase(BrccConstants.FACE_AMOUNT)) {
					filterName = BrccConstants.FACE_AMOUNT_FILTERNAME;
				} else if (filterName.equalsIgnoreCase(BrccConstants.POL_TYPE)) {
					filterName = BrccConstants.POL_TYPE_FILTERNAME;
				} else if (filterName.equalsIgnoreCase(BrccConstants.PRM_CLASS)) {
					filterName = BrccConstants.PRM_CLASS_FILTERNAME;
				} else if (filterName.equalsIgnoreCase(BrccConstants.SEX)) {
					filterName = BrccConstants.SEX_FILTERNAME;
				} else if (filterName.equalsIgnoreCase(BrccConstants.SPL_CLASS)) {
					filterName = BrccConstants.SPL_CLASS_FILTERNAME;
				} else if (filterName.equalsIgnoreCase(BrccConstants.TRX_CODE)) {
					filterName = BrccConstants.TRX_CODE_FILTERNAME;
				}

				table.addCSCCell("");
				table.addCSCCell(filterName);
				table.addCSCCell(DDLNames.get(j));
				table.addCSCCell("");
			}

			table.addCSCCell("", 1, 4);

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
