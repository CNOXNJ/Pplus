/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.sql.*;
import java.util.*;


import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.web.actions.plansummary.CSCRtfTable;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091,CCCV-E768 */

/**
 * Class BrccNode029_030
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccNode029_030 extends ZLevelNode {

	private Hashtable tblPtrValues = null;

	private int startAge;

	private int endAge;

	private int startDuration;

	private int endDuration;

	private final String ULT_PTRS = "ULT_PTRS";

	private final String SEL_PTRS = "SEL_PTRS";

	private final String AGECOL_TBL030 = "ISSUE_AGE";

	private final String DURCOL_TBL030 = "DURATION";

	private final String AGECOL_TBL029 = "ATTAINED_AGE";

	private ArrayList<String> tblPtrs029 = new ArrayList<String>();

	private ArrayList<String> tblPtrs030 = new ArrayList<String>();

	private String subset = null;

	private ArrayList<String> subsetAl = null;

	private ArrayList<String> reportAl_030 = null;

	private ArrayList<String> reportAl_029 = null;

	private Hashtable ultPtrHash = null;

	private Hashtable selPtrHash = null;

	private String ultTblID = null;

	private String selectTblID = null;

	private boolean successUltFlag = true;

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		Connection conn = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

			tblPtrs029.add("ATTAINED_AGE");
			tblPtrs030.add("ISSUE_AGE");
			tblPtrs030.add("DURATION");
			rateCol = "cost of risk rate ";

			String tblName = this.currTblID;

			int pos = tblName.indexOf("&");
			ultTblID = tblName.substring(0, pos);
			selectTblID = tblName.substring(pos + 1);

			linkValues = iBrccUnit.getLinkValues();

			if (!linkValues.isEmpty()) {
				tblPtrValues = (Hashtable) linkValues.get(0);
			}

			ultPtrHash = (Hashtable) tblPtrValues.get(ULT_PTRS);
			selPtrHash = (Hashtable) tblPtrValues.get(SEL_PTRS);

			String[] filterStr = iBrccUnit.getFilterParameter("Age");

			startAge = Integer.parseInt(filterStr[0]);
			endAge = Integer.parseInt(filterStr[1]);

			filterStr = iBrccUnit.getFilterParameter("Duration");
			startDuration = Integer.parseInt(filterStr[0]);
			endDuration = Integer.parseInt(filterStr[1]);

			subsetAl = new ArrayList<String>();
			Enumeration enum1 = null;

			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);

			// traversing thru the hashtable with key as subset and value as
			// select period
			if (selPtrHash != null) {
				enum1 = selPtrHash.keys();

				while (enum1.hasMoreElements()) {

					subset = (String) enum1.nextElement();
					String selectPeriod = (String) selPtrHash.get(subset);
					int period = Integer.parseInt(selectPeriod);

					subsetAl.add(subset);

					if (period != 0) // if selct period is not equals to zero
					// query 30E
					{
						if (period > endDuration) {

							td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(selectTblID);
							whereClauseStr = buildWhereClause(subset,
							        selectTblID, startAge, endAge,
							        startDuration, endDuration);

							tableDDL = td.getDDLName();
							tableName = AVManager.getTableName(
							        environment.getId(),
							        td.getTableName()).trim();
							ageDurationCheckSelTbl(conn, subset, startAge,
							        endAge, startDuration, endDuration);

						} else if ((period >= startDuration)
						        && (period <= endDuration)) // if select period
						// is less than
						// (endDuration-startDuration)
						// query 30E and
						// then 29E
						{

							td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(selectTblID);
							whereClauseStr = buildWhereClause(subset,
							        selectTblID, startAge, endAge,
							        startDuration, period);

							tableDDL = td.getDDLName();
							tableName = AVManager.getTableName(
							        environment.getId(),
							        td.getTableName()).trim();
							ageDurationCheckSelTbl(conn, subset, startAge,
							        endAge, startDuration, period);

						}

					}

				}

			} // end of if selPtrHash!= null

			// if ultHash subset that are not present in selHash

			if (ultPtrHash != null) {
				if ((startDuration == 999) || (endDuration == 999)) {
					startDuration = 0;
					endDuration = 0;
				}

				enum1 = ultPtrHash.keys();
				while (enum1.hasMoreElements()) {
					subset = (String) enum1.nextElement();

					String selectPeriod = (String) ultPtrHash.get(subset);
					int period = Integer.parseInt(selectPeriod);

					if (period != 0) // if select period is not equals to
					// zero query 30E
					{
						if ((period > startDuration) && (period < endDuration)) // if
						// select
						// period
						// is
						// less
						// than
						// (endDuration-startDuration)
						// query
						// 30E
						// and
						// then
						// 29E
						{

							td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(ultTblID);
							whereClauseStr = buildWhereClause(subset, ultTblID,
							        (startAge + period + 1),
							        (endAge + endDuration), 0, 0);

							tableDDL = td.getDDLName();
							tableName = AVManager.getTableName(
							        environment.getId(),
							        td.getTableName()).trim();
							ageDurationCheckUltTbl(conn, subset, (startAge
							        + period + 1), (endAge + endDuration));
						} else if (period < startDuration) {
							td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(ultTblID);
							whereClauseStr = buildWhereClause(subset, ultTblID,
							        (startAge + period + 1),
							        (endAge + endDuration), 0, 0);

							tableDDL = td.getDDLName();
							tableName = AVManager.getTableName(
									environment.getId(),
							        td.getTableName()).trim();
							ageDurationCheckUltTbl(conn, subset, (startAge
							        + period + 1), (endAge + endDuration));

						}

					} else {

						td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(ultTblID);
						whereClauseStr = buildWhereClause(subset, ultTblID,
						        (startAge + startDuration),
						        (endAge + endDuration), 0, 0);

						tableDDL = td.getDDLName();
						tableName = AVManager.getTableName(
								environment.getId(), td.getTableName())
						        .trim();
						ageDurationCheckUltTbl(conn, subset,
						        (startAge + startDuration),
						        (endAge + endDuration));

					}

				}
			}

			iBrccUnit.setSuccessFlag(successFlag);
			if ((selPtrHash != null) && (reportAl_030 != null)) {
				getReportSelTbl();

			}
			if ((ultPtrHash != null) && (reportAl_029 != null)) {
				getReportUltTbl();
			}
		} finally {
			DBConnMgr.getInstance().releaseConnection(conn);
		}

	}

	public String buildWhereClause(String subset, String tblID, int startAge,
	        int endAge, int startDuration, int endDuration) throws Exception {

		StringBuffer whereClause = new StringBuffer();

		String[] str = null;

		whereClause.append(" where TABLE_SUBSET ='" + subset + "'"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'");

		ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
		        .getEnvironment().getId(), this.currTblID, "H");
		filterNames = new ArrayList<String>();
		ddlNames = new ArrayList<String>();

		for (int j = 0; j < brccObjs.size(); j++) {
			BrccFilterObject obj = brccObjs.get(j);
			String filterName = obj.getFilter_name().trim();
			String ddlName = obj.getDdlName().trim();

			if (filterName != null) {
				filterNames.add(filterName);
			}
			if (ddlName != null) {
				ddlNames.add(ddlName);
			}

			/**
			 * FILTERS-AGE,DURATION AND EFFECTIVE_DATE
			 */

			if (!(filterName.equalsIgnoreCase(BrccConstants.AGE) || filterName
			        .equalsIgnoreCase(BrccConstants.DURATION))) {
				str = iBrccUnit.getFilterParameter(filterName);
			}

			if (str != null) {
				if (filterName.trim().equalsIgnoreCase(
				        BrccConstants.POL_EFFECTIVE_DATE)) {
					whereClause.append(" and " + ddlName.trim()
					        + " =(select MAX (" + ddlName.trim() + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td.getDDLName() + " where " + ddlName.trim()
					        + " <= '" + str[0] + "' and COMPANY_CODE='"
					        + iBrccUnit.getCompanyCode()
					        + "' and TABLE_SUBSET ='" + subset + "')");

				}
			}

		}

		return whereClause.toString();
	}

	/**
	 * Method ageDurationCheckSelTbl
	 * 
	 * @param subset
	 * @param startAgeVal
	 * @param endAgeVal
	 * @param startDurVal
	 * @param endDurVal
	 * @throws Exception
	 */

	public void ageDurationCheckSelTbl(Connection conn, String subset,
	        int startAgeVal, int endAgeVal, int startDurVal, int endDurVal)
	        throws Exception {

		int startAge = startAgeVal;
		int endAge = endAgeVal;

		int ageDiff = -1;
		int maxAgeFromDB = 0;
		int size = 0;

		if (reportAl_030 == null) {
			reportAl_030 = new ArrayList<String>();
		}

		ResultSet rs = null;
		PreparedStatement ps = null;
		try {

			String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
			        + "." + td.getDDLName() + " " + whereClauseStr + " "
			        + buildFaceAmtWhereClause(subset) + " " + " and "
			        + AGECOL_TBL030 + " = " + age_hv;

			ps = conn.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
			rs = ps.executeQuery();

			rs.next();
			size = rs.getInt(1);
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			if (size == 0) // no Age high values found
			{

				reportAl_030.add(tableDDL + "(" + tableName + ")" + ","
				        + subset + ",age" + age_hv + "," + rateCol
				        + " missing.");
				if ((startAge < 999) && (endAge < 999)) {
					successFlag = true;
					query = "Select MAX(" + AGECOL_TBL030 + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td.getDDLName() + " " + whereClauseStr + " "
					        + buildFaceAmtWhereClause(subset) + " " + " and "
					        + AGECOL_TBL030 + " >= " + startAge;
			
					ps = conn.prepareStatement(query);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
					rs = ps.executeQuery();

					while (rs.next()) {
						maxAgeFromDB = rs.getInt(1);
					}
					Utils.closeResultSet(rs);
					Utils.closePreparedStatement(ps);
					ageDiff = endAge - maxAgeFromDB;

					if (ageDiff <= 0) // All ages available
					{
						durationCheckSelTbl(subset, conn,  startAge,
						        endAge, startDurVal, endDurVal, false);

					} else // some Ages missing
					{
						successFlag = false;
						if ((maxAgeFromDB == 0) || (maxAgeFromDB < startAge)) {
							maxAgeFromDB = startAge - 1;
						}
						for (int ageLoop = maxAgeFromDB + 1; ageLoop <= endAge; ageLoop++) {
							reportAl_030.add(tableDDL + "(" + tableName + ")"
							        + "," + subset + ",age" + ageLoop + ","
							        + rateCol + " missing.");

						}

						durationCheckSelTbl(subset, conn, startAge,
						        maxAgeFromDB, startDurVal, endDurVal, false);

					}

				} else {
					successFlag = false;
				}

			} else // Age high value found
			{
				durationCheckSelTbl(subset, conn, startAge, endAge,
				        startDurVal, endDurVal, true);

			}

		

		} finally {

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
		}

	}

	private void durationCheckSelTbl(String subset, Connection conn,
	         int startAge, int endAge,
	        int starDurVal, int endDurVal, boolean hvFlag) throws Exception {

		int startDuration = starDurVal;
		int endDuration = endDurVal;

		int maxDurationFromDB = 0;
		int durationDiff = 0;
		
		PreparedStatement ps= null;
		ResultSet rs = null;

		try {
			if (hvFlag) {

				String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
				        + "." + td.getDDLName() + " " + whereClauseStr + " "
				        + buildFaceAmtWhereClause(subset) + " " + " and "
				        + DURCOL_TBL030 + " = " + dur_hv + " and " + AGECOL_TBL030
				        + " = " + age_hv;

				ps = conn.prepareStatement(query);
				BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
				rs = ps.executeQuery();

				rs.next();
				int size = rs.getInt(1);

				Utils.closeResultSet(rs);
				Utils.closePreparedStatement(ps);
				if (size == 0) // *** Age highvalue present but duration highvalue
				// not present
				{
					successFlag = false;

					reportAl_030.add(tableDDL + "(" + tableName + ")" + ","
					        + subset + ",age" + age_hv + ",duration " + dur_hv
					        + "," + rateCol + " missing.");

					if ((startDuration < 999) && (endDuration < 999)) {
						query = "Select MAX(" + DURCOL_TBL030 + ") from "
						        + iBrccUnit.getEnvironment().getSchema() + "."
						        + td.getDDLName() + " " + whereClauseStr + " "
						        + buildFaceAmtWhereClause(subset) + " " + " and "
						        + AGECOL_TBL030 + " = " + age_hv;

					
						ps = conn.prepareStatement(query);
						BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
						rs = ps.executeQuery();

						while (rs.next()) {
							maxDurationFromDB = rs.getInt(1);
						}
						Utils.closeResultSet(rs);

						durationDiff = endDuration - maxDurationFromDB;

						if (durationDiff > 0) // *** Age high value present and
						// some durations missing
						{

							if ((maxDurationFromDB == 0)
							        || (maxDurationFromDB < startDuration)) {
								maxDurationFromDB = startDuration - 1;
							}

							for (int missDurLoop = maxDurationFromDB + 1; missDurLoop <= endDuration; missDurLoop++) {
								reportAl_030.add(tableDDL + "(" + tableName + ")"
								        + "," + subset + ",age" + age_hv
								        + ",duration " + missDurLoop + ","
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
					        + DURCOL_TBL030 + " = " + dur_hv + " and "
					        + AGECOL_TBL030 + " >= " + age;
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
						reportAl_030.add(tableDDL + "(" + tableName + ")" + ","
						        + subset + ",age" + age + ",duration " + dur_hv
						        + "," + rateCol + " missing.");

						if ((startDuration != 999) && (endDuration != 999)) {
							query = "Select MAX(" + DURCOL_TBL030 + ") from "
							        + iBrccUnit.getEnvironment().getSchema() + "."
							        + td.getDDLName() + " " + whereClauseStr + " "
							        + buildFaceAmtWhereClause(subset) + " "
							        + " and " + AGECOL_TBL030 + " >= " + age;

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
								if (maxDurationFromDB == 0) {
									maxDurationFromDB = startDuration - 1;
								}
								for (int missDurLoop = maxDurationFromDB + 1; missDurLoop <= endDuration; missDurLoop++) {
									reportAl_030.add(tableDDL + "(" + tableName
									        + ")" + "," + subset + ",age" + age
									        + ",duration " + missDurLoop + ","
									        + rateCol + " missing.");
								}

							}

							if (faceAmtDDL != null) {
								if (endDuration > maxDurationFromDB) {
									maxDurationFromDB = endDuration;
								}

								faceAmtCheck(age, startDuration, maxDurationFromDB,
								        conn,  subset);
							}
						}
						
					} else // duration high value found
					{
						if (hvFlag) {
							successFlag = true;
						}

					}
				}
			}
		} finally{
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
		}

	}

	/**
	 * Method ageDurationCheckUltTbl
	 * 
	 * @param subset
	 * @param startAgeVal
	 * @param endAgeVal
	 * @throws Exception
	 */

	public void ageDurationCheckUltTbl(Connection conn, String subset,
	        int startAgeVal, int endAgeVal) throws Exception {

		Environment environment = iBrccUnit.getEnvironment();
		tableDDL = td.getDDLName();
		tableName = AVManager.getTableName(environment.getId(),
		        td.getTableName()).trim();
	

		int startAge = startAgeVal;
		int endAge = endAgeVal;

		int ageDiff = -1;
		int maxAgeFromDB = 0;
		int size = 0;

		if (reportAl_029 == null) {
			reportAl_029 = new ArrayList<String>();
		}

		ResultSet rs = null;
		PreparedStatement stmt = null;

		try {

			String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
			        + "." + td.getDDLName() + " " + whereClauseStr + " "
			        + buildFaceAmtWhereClause(subset) + " " + " and "
			        + AGECOL_TBL029 + " = " + age_hv;
						
			stmt = conn.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
			rs = stmt.executeQuery();
			rs.next();
			size = rs.getInt(1);
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
			if (size == 0) // no Age high values found
			{

				reportAl_029.add(tableDDL + "(" + tableName + ")" + ","
				        + subset + ",age" + age_hv + "," + rateCol
				        + " missing.");
				// successFlag = false;
				// hvFoundFlag = false;

				if ((startAge < 999) && (endAge < 999)) {
					successUltFlag = true;
					query = "Select MAX(" + AGECOL_TBL029 + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td.getDDLName() + " " + whereClauseStr + " "
					        + buildFaceAmtWhereClause(subset) + " " + " and "
					        + AGECOL_TBL029 + " >= " + startAge;

					stmt = conn.prepareStatement(query);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
					rs = stmt.executeQuery();

					while (rs.next()) {
						maxAgeFromDB = rs.getInt(1);
					}
					Utils.closeResultSet(rs);
					Utils.closePreparedStatement(stmt);
					ageDiff = endAge - maxAgeFromDB;

					if (ageDiff <= 0) // All ages available
					{
						// durationCheck(subset,stmt,rs,startAge,endAge,false);

					} else // some Ages missing
					{
						successUltFlag = false;
						if ((maxAgeFromDB == 0) || (maxAgeFromDB < startAge)) {
							maxAgeFromDB = startAge - 1;
						}
						for (int ageLoop = maxAgeFromDB + 1; ageLoop <= endAge; ageLoop++) {
							reportAl_029.add(tableDDL + "(" + tableName + ")"
							        + "," + subset + ",age" + ageLoop + ","
							        + rateCol + " missing.");

						}

						// durationCheck(subset,stmt,rs,startAge,maxAgeFromDB,false);

					}

				} else {
					successUltFlag = false;
				}

			} else // Age high value found
			{
				// durationCheck(subset,stmt,rs,startAge,endAge,true);

			}

		

		} finally {

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
		}

	}

	/**
	 * Method getReportSelTbl
	 * 
	 * @return
	 * @throws Exception
	 */

	public CSCRtfTable getReportSelTbl() throws Exception {

		TableDescriptor td_Sel = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(selectTblID);
		String tableDDL_Sel = td_Sel.getDDLName();
		String tableName_Sel = AVManager.getTableName(
		        iBrccUnit.getEnvironment().getId(), td_Sel.getTableName()).trim();

		table = new CSCRtfTable(1);
		BrccRtf brccRtf = iBrccUnit.getBrccRtf();
		HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
		String cbName = iBrccUnit.getCheckboxName().toUpperCase();

		if (!reportNode.containsKey(cbName)) {
			table.addCSCHeaderCell(iBrccUnit.getCheckboxName().toUpperCase(),
			        table.subHeading, 1, 1);

		}
		String temp = "";

		if (successFlag == true) {
			table.addCSCHeaderCell("Continuity Check Successful for "
			        + tableDDL_Sel + "(" + tableName_Sel + ")",
			        table.subHeading, 1, 1);
			table.addCSCCell("");
		} else {
			table.addCSCHeaderCell(
			        "Continuity Check Complete. Missing Information Noted.",
			        table.subHeading, 1, 1);
		}

		if (selPtrHash != null) {
			temp = "";
			Enumeration enum_Sel = selPtrHash.keys();

			while (enum_Sel.hasMoreElements()) {
				temp += enum_Sel.nextElement() + ",";
			}

			if (temp.length() > 0) {
				temp = temp.substring(0, (temp.length() - 1));
			}
			table.addCSCCell(tableDDL_Sel + "(" + tableName_Sel + ")"
			        + " Subsets : " + temp, 1, 1);

		}

		if ((reportAl_030 != null) && !reportAl_030.isEmpty()) {
			table.addCSCCell("");
			table.addCSCHeaderCell("Rate Information missing as follows :",
			        table.subHeading1, 1, 1);

			for (int i = 0; i < reportAl_030.size(); i++) {
				table.addCSCCell(reportAl_030.get(i));

			}

		}
		table.addCSCCell("");

		String nodeStr = selectTblID;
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

		return table;

	}

	/**
	 * Method getReportUltTbl
	 * 
	 * @return
	 * @throws Exception
	 */

	public CSCRtfTable getReportUltTbl() throws Exception {

		TableDescriptor td_Ult = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(ultTblID);
		String tableDDL_Ult = td_Ult.getDDLName();
		String tableName_Ult = AVManager.getTableName(
		        iBrccUnit.getEnvironment().getId(), td_Ult.getTableName()).trim();

		table = new CSCRtfTable(1);
		BrccRtf brccRtf = iBrccUnit.getBrccRtf();
		HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
		String cbName = iBrccUnit.getCheckboxName().toUpperCase();

		if (!reportNode.containsKey(cbName)) {

			table.addCSCHeaderCell(iBrccUnit.getCheckboxName().toUpperCase(),
			        table.subHeading, 1, 1);

		}

		String temp = "";

		if (successUltFlag == true) {
			table.addCSCHeaderCell("Continuity Check Successful for "
			        + tableDDL_Ult + "(" + tableName_Ult + ")",
			        table.subHeading, 1, 1);
			table.addCSCCell("");
		} else {
			table.addCSCHeaderCell(
			        "Continuity Check Complete. Missing Information Noted.",
			        table.subHeading, 1, 1);
		}

		if (ultPtrHash != null) {
			temp = "";
			Enumeration enum_Ult = ultPtrHash.keys();

			while (enum_Ult.hasMoreElements()) {
				temp += enum_Ult.nextElement() + ",";
			}

			if (temp.length() > 0) {
				temp = temp.substring(0, (temp.length() - 1));
			}
			table.addCSCCell(tableDDL_Ult + "(" + tableName_Ult + ")"
			        + " Subsets : " + temp, 1, 1);
		}

		// if (hvFoundFlag == false || successFlag == false)
		if ((reportAl_029 != null) && !reportAl_029.isEmpty()) {
			table.addCSCCell("");
			table.addCSCHeaderCell("Rate Information missing as follows :",
			        table.subHeading1, 1, 1);

			for (int i = 0; i < reportAl_029.size(); i++) {
				table.addCSCCell(reportAl_029.get(i));
			}

		}
		table.addCSCCell("");
		String nodeStr = ultTblID;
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

		return table;

	}

}
