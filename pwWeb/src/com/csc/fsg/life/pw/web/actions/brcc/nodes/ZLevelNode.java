/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import java.sql.*;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.actions.brcc.*;

import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.plansummary.*;
import com.csc.fsg.life.pw.web.avm.AVManager;

/* Modifications: T0091, CCCV-E768, WMABASEIXI-4941 */

/**
 * Class ZLevelNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ZLevelNode implements IBrccNode {

	protected ArrayList linkValues = null;

	protected IBrccUnit iBrccUnit = null;

	protected String currTblID = null;

	protected String nextTblID = null;

	protected CSCRtfTable table = null;

	protected boolean successFlag = true;

	protected TableDescriptor td = null;

	protected int age_hv = 999;

	protected int dur_hv = 999;

	protected String whereClauseStr = null;

	protected String ageCol = null;

	protected String durCol = null;

	protected ArrayList<String> reportAl = null;

	protected String rateCol = null;

	protected String face_amt_hv = "999999.99999";

	protected String tableDDL = null;

	protected String tableName = null;

	protected boolean durInMonths = false;

	protected String faceAmtDDL = null;

	protected ArrayList<String> filterNames = null;

	protected ArrayList<String> ddlNames = null;

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		Connection conn = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

	

			td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(this.currTblID);
			tableDDL = td.getDDLName();
			
			tableName = AVManager.getTableName(environment.getId(),
			        td.getTableName()).trim();
			// EnvironmentManager envMgr = EnvironmentManager.getInstance();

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
	 * Method buildWhereClause
	 * 
	 * @param al
	 * @param subset
	 * @return
	 * @throws Exception
	 */

	public String buildWhereClause(ArrayList al, String subset)
	        throws Exception {

		StringBuffer whereClause = new StringBuffer();
		String retStr = "";
		String temp = "";
		String[] str;
		String subsets = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}
		if (subsets.length() > 0) {
			subsets = subsets.substring(0, (subsets.length() - 1));
		}

		whereClause.append(" where  COMPANY_CODE='" + iBrccUnit.getCompanyCode()
		        + "' and" +
		        // " PRODUCT_PREFIX = '"+iBrccUnit.getProductPrefix()+"' and"+
		        " TABLE_SUBSET = '" + subset + "'");

		ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
		        .getEnvironment().getId(), this.currTblID, "H");

		for (int j = 0; j < brccObjs.size(); j++) {
			BrccFilterObject obj = brccObjs.get(j);
			String filterName = obj.getFilter_name().trim();
			String ddlName = obj.getDdlName().trim();

			temp = "";

			str = iBrccUnit.getFilterParameter(filterName);

			if (str != null) {

				if (filterName.equalsIgnoreCase(BrccConstants.FACE_AMOUNT)) {
					faceAmtDDL = ddlName;
				} else if (filterName.trim().equalsIgnoreCase(
				        BrccConstants.POL_EFFECTIVE_DATE)) {
					whereClause.append(" and " + ddlName.trim()
					        + " =(select MAX (" + ddlName.trim() + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td.getDDLName() + " where " + ddlName.trim()
					        + " <= '" + str[0] + "' and COMPANY_CODE='"
					        + iBrccUnit.getCompanyCode()
					        + "' and TABLE_SUBSET in('" + subset + "'))");

				} else if (!(filterName.equalsIgnoreCase(BrccConstants.AGE) || filterName
				        .equalsIgnoreCase(BrccConstants.DURATION))) {

					for (String element : str) {
						temp += "'" + element + "',";
					}

					if (temp.length() > 0) {

						temp = temp.substring(0, (temp.length() - 1));

						whereClause.append(" and (" + ddlName + " in (" + temp
						        + " ) " + " OR " + ddlName + " LIKE ? " + " )");

					}

				}
			}

		}

		retStr = whereClause.toString();
		return retStr;

	}

	/**
	 * Method buildFaceAmtWhereClause
	 * 
	 * @param subset
	 * @return
	 * @throws Exception
	 */

	public String buildFaceAmtWhereClause(String subset) throws Exception {

		String subsets = "";
		String whereClause = "";

		String faceAmt = iBrccUnit
		        .getFilterParameter(BrccConstants.FACE_AMOUNT)[0];

		if ((faceAmtDDL != null) && !faceAmt.equals("")) {
			for (int i = 0; i < linkValues.size(); i++) {
				subsets += "'" + linkValues.get(i) + "',";
			}
			if (subsets.length() > 0) {
				subsets = subsets.substring(0, (subsets.length() - 1));
			}

			if (iBrccUnit.getFaceAmtHVCheck()) {

				whereClause += " and " + faceAmtDDL + "=" + face_amt_hv;
			} else {
				whereClause += " and (" + faceAmtDDL + "=(select MIN ("
				        + faceAmtDDL + ") from " + iBrccUnit.getEnvironment().getSchema()
				        + "." + td.getDDLName() + " "
				        + buildWhereClause(linkValues, subset) + " AND "
				        + faceAmtDDL + " >= " + faceAmt + "))";
			}
		}

		return whereClause;

	}

	/**
	 * Method ageDurationCheck
	 * 
	 * @param subset
	 * @throws Exception
	 */

	public void ageDurationCheck(String subset, Connection conn)
	        throws Exception {

		String[] filterStr = iBrccUnit.getFilterParameter(BrccConstants.AGE);
		int startAge = Integer.parseInt(filterStr[0]);
		int endAge = Integer.parseInt(filterStr[1]);

		int ageDiff = -1;
		int maxAgeFromDB = 0;
		int size = 0;

		if (reportAl == null) {
			reportAl = new ArrayList<String>();
		}

		ResultSet rs = null;
		PreparedStatement stmt = null;

		try {

			String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
			        + "." + td.getDDLName() + " " + whereClauseStr + " "
			        + buildFaceAmtWhereClause(subset) + " " + " and " + ageCol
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

				if ((startAge != 999) && (endAge != 999)) {
					successFlag = true;
					query = "Select MAX(" + ageCol + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td.getDDLName() + " " + whereClauseStr + " "
					        + buildFaceAmtWhereClause(subset) + " " + " and "
					        + ageCol + " >= " + startAge;
					
					Utils.closePreparedStatement(stmt);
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
						durationCheck(subset, conn,  startAge, endAge,
						        false);

					} else // some Ages missing
					{
						successFlag = false;
						if ((maxAgeFromDB == 0) || (maxAgeFromDB < startAge)) {
							maxAgeFromDB = startAge - 1;
						}
						for (int ageLoop = maxAgeFromDB + 1; ageLoop <= endAge; ageLoop++) {
							reportAl.add(tableDDL + "(" + tableName + ")" + ","
							        + subset + ",age" + ageLoop + "," + rateCol
							        + " missing.");

						}

						durationCheck(subset, conn,  startAge,
						        maxAgeFromDB, false);

					}

				} else { // user has entered a start/end age of 999
					successFlag = false;
				}

			} else // Age high value found
			{
				durationCheck(subset, conn,  startAge, endAge, true);

			}

	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
		}

	}

	private void durationCheck(String subset, Connection conn,
	        int startAge, int endAge,
	        boolean hvFlag) throws Exception {

			PreparedStatement ps = null;
			ResultSet rs = null;

			try {
				String[] filterStr = iBrccUnit
				        .getFilterParameter(BrccConstants.DURATION);
				int startDuration = 999;
				int endDuration = 999;

				startDuration = Integer.parseInt(filterStr[0]);
				endDuration = Integer.parseInt(filterStr[1]);

				if (durInMonths) {
					startDuration = Integer.parseInt(getDurInMonths(
					        filterStr).get(0));
					endDuration = Integer.parseInt(getDurInMonths(
					        filterStr).get(1));
				}

				int maxDurationFromDB = 0;
				int durationDiff = 0;

				if (hvFlag) // *** if age highValues is present
				{

					String query = "Select count(*) from "
					        + iBrccUnit.getEnvironment().getSchema() + "." + td.getDDLName()
					        + " " + whereClauseStr + " "
					        + buildFaceAmtWhereClause(subset) + " " + " and "
					        + durCol + " = " + dur_hv + " and " + ageCol + " = "
					        + age_hv;

					ps = conn.prepareStatement(query);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
					rs = ps.executeQuery();

					rs.next();
					int size = rs.getInt(1);

					Utils.closeResultSet(rs);

					if (size == 0) // *** Age highvalue present but duration
					// highvalue not present
					{
						successFlag = false;

						reportAl.add(tableDDL + "(" + tableName + ")" + ","
						        + subset + ",age" + age_hv + ",duration " + dur_hv
						        + "," + rateCol + " missing.");

						if ((startDuration != 999) && (endDuration != 999)) {
							query = "Select MAX(" + durCol + ") from "
							        + iBrccUnit.getEnvironment() .getSchema()+ "."
							        + td.getDDLName() + " " + whereClauseStr + " "
							        + buildFaceAmtWhereClause(subset) + " "
							        + " and " + ageCol + " = " + age_hv;

							Utils.closePreparedStatement(ps);
							ps = conn.prepareStatement(query);
							BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
							rs = ps.executeQuery();

							while (rs.next()) {
								maxDurationFromDB = rs.getInt(1);
							}
							Utils.closeResultSet(rs);

							durationDiff = endDuration - maxDurationFromDB;

							if (durationDiff > 0) // *** Age high value present
							// and some durations missing
							{

								if ((maxDurationFromDB == 0)
								        || (maxDurationFromDB < startDuration)) {
									maxDurationFromDB = startDuration - 1;
								}

								for (int missDurLoop = maxDurationFromDB + 1; missDurLoop <= endDuration; missDurLoop++) {
									reportAl.add(tableDDL + "(" + tableName + ")"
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
						        + iBrccUnit.getEnvironment().getSchema() + "."
						        + td.getDDLName() + " " + whereClauseStr + " "
						        + buildFaceAmtWhereClause(subset) + " " + " and "
						        + durCol + " = " + dur_hv + " and " + ageCol
						        + " >= " + age;

						ps = conn.prepareStatement(query);
						BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
						rs = ps.executeQuery();

						rs.next();
						int size = rs.getInt(1);

						Utils.closeResultSet(rs);

						if (size == 0) // *** Age highvalue not present and
						// duration highvalue also not present
						{
							successFlag = false;
							reportAl.add(tableDDL + "(" + tableName + ")" + ","
							        + subset + ",age" + age + ",duration " + dur_hv
							        + "," + rateCol + " missing.");

							if ((startDuration != 999) && (endDuration != 999)) {
								query = "Select MAX(" + durCol + ") from "
								        + iBrccUnit.getEnvironment().getSchema() + "."
								        + td.getDDLName() + " " + whereClauseStr
								        + " " + buildFaceAmtWhereClause(subset)
								        + " " + " and " + ageCol + " >= " + age;
								Utils.closePreparedStatement(ps);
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
										reportAl.add(tableDDL + "(" + tableName
										        + ")" + "," + subset + ",age" + age
										        + ",duration " + missDurLoop + ","
										        + rateCol + " missing.");
									}

								}

								if (faceAmtDDL != null) {
									if (endDuration > maxDurationFromDB) {
										maxDurationFromDB = endDuration;
									}

									faceAmtCheck(age, startDuration,
									        maxDurationFromDB, conn,  subset);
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
			} catch (Exception e) {
				// TODO Auto-generated catch block
				//e.printStackTrace();
				throw WrapperException.wrap(e);
			}finally{
				Utils.closeResultSet(rs);
				Utils.closePreparedStatement(ps);
			}

	}

	/**
	 * Method faceAmtCheck
	 * 
	 * @param age
	 * @param startDur
	 * @param endDur
	 * @param stmt
	 * @param rs
	 * @param subset
	 * @throws Exception
	 */

	public void faceAmtCheck(int age, int startDur, int endDur,
	        Connection conn,  String subset)
	        throws Exception {

		PreparedStatement ps = null;
		ResultSet rs = null;
		try {
			for (int i = startDur; i <= endDur; i++) {

				String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
				        + "." + td.getDDLName() + " " + whereClauseStr + " and "
				        + durCol + " >= " + i + " and " + ageCol + " = " + age
				        + " and " + faceAmtDDL + " = " + face_amt_hv;

				ps = conn.prepareStatement(query);
				BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
				rs = ps.executeQuery();

				rs.next();
				int size = rs.getInt(1);

				Utils.closeResultSet(rs);
				Utils.closePreparedStatement(ps);
				if (size == 0) // *** face amt hv not present
				{
					if (iBrccUnit.getFaceAmtHVCheck()) // - user asked for hv only
					{
						// report that for this age - dur missing
						reportAl.add(tableDDL + "(" + tableName + ")" + ","
						        + subset + ",age" + age + ",duration " + i + ","
						        + rateCol + " missing.");

					} else // face amt not present - user has entered a value
					{
						query = "Select MAX("
						        + durCol
						        + ") from "
						        + iBrccUnit.getEnvironment().getSchema()
						        + "."
						        + td.getDDLName()
						        + " "
						        + whereClauseStr
						        + " and "
						        + durCol
						        + " >= "
						        + i
						        + " and "
						        + ageCol
						        + " = "
						        + age
						        + " and "
						        + faceAmtDDL
						        + " >= "
						        + iBrccUnit
						                .getFilterParameter(BrccConstants.FACE_AMOUNT)[0];

						ps = conn.prepareStatement(query);
						BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
						rs = ps.executeQuery();

						rs.next();
						int maxDurForFaceAmt = rs.getInt(1);

						int durDiff = maxDurForFaceAmt - endDur;

						if (durDiff > 0) {
							// report that for maxDurForFaceAmt upto endDur
							// age - du rmissing
							if ((maxDurForFaceAmt == 0)
							        || (maxDurForFaceAmt < startDur)) {
								maxDurForFaceAmt = startDur - 1;
							}
							for (int missDurLoop = maxDurForFaceAmt + 1; missDurLoop <= endDur; missDurLoop++) {
								reportAl
								        .add(tableDDL + "(" + tableName + ")" + ","
								                + subset + ",age" + age
								                + ",duration " + missDurLoop + ","
								                + rateCol + " missing.");
							}
						}
						Utils.closeResultSet(rs);
						Utils.closePreparedStatement(ps);
					}
				} 

			}
		} finally  {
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

			BrccRtf brccRtf = iBrccUnit.getBrccRtf();
			HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
			String cbName = iBrccUnit.getCheckboxName().toUpperCase();

			if (!reportNode.containsKey(cbName)) {
				table.addCSCHeaderCell(cbName, table.subHeading, 1, 1);

			}

			String temp = "";

			for (int i = 0; i < linkValues.size(); i++) {
				temp += linkValues.get(i) + ",";
			}

			if (successFlag == true) {
				table.addCSCHeaderCell("Continuity Check Successful for "
				        + tableDDL + "(" + tableName + ")", table.subHeading,
				        1, 1);
				table.addCSCCell("");
			} else {
				table
				        .addCSCHeaderCell(
				                "Continuity Check Complete. Missing Information Noted.",
				                table.subHeading, 1, 1);
			}
			if (temp.length() > 0) {
				temp = temp.substring(0, (temp.length() - 1));
			}
			table.addCSCCell(tableDDL + "(" + tableName + ")" + " Subsets : "
			        + temp, 1, 1);

			// if (hvFoundFlag == false || successFlag == false)
			if ((reportAl != null) && (reportAl.size() > 0)) {
				table.addCSCCell("");
				table.addCSCHeaderCell("Rate Information missing as follows :",
				        table.subHeading1, 1, 1);

				for (int i = 0; i < reportAl.size(); i++) {
					table.addCSCCell( reportAl.get(i));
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
	 * Method setUnitHandle
	 * 
	 * @param iBrccUnit
	 */

	public void setUnitHandle(IBrccUnit iBrccUnit) {

		this.iBrccUnit = iBrccUnit;

	}

	/**
	 * Method getDurInMonths
	 * 
	 * @param duration
	 * @return
	 */

	public ArrayList<String> getDurInMonths(String[] duration) {

		int startDur = Integer.parseInt(duration[0]);
		int endDur = Integer.parseInt(duration[1]);
		int startDurMonths = Integer.parseInt(duration[2]);
		int endDurMonths = Integer.parseInt(duration[3]);

		ArrayList<String> durAl = new ArrayList<String>();

		if (startDur != 999) {
			startDur = (startDur * 12) + startDurMonths;
		}
		durAl.add(startDur + "");
		if (endDur != 999) {
			endDur = (endDur * 12) + endDurMonths;
		}
		durAl.add(endDur + "");

		return durAl;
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

		whereClause.append(" where TABLE_SUBSET in (" + subsets + ")"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'");

		try {

			ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
			        .getEnvironment().getId(), this.currTblID, "H");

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
					} else if (!(filterName.equalsIgnoreCase(BrccConstants.AGE)
					        || filterName
					                .equalsIgnoreCase(BrccConstants.DURATION) || filterName
					        .equalsIgnoreCase(BrccConstants.FACE_AMOUNT))) {

						for (String element : str) {
							temp += "'" + element + "',";
						}

						if (temp.length() > 0) {
							temp = temp.substring(0, (temp.length() - 1));

							whereClause.append(" and (" + ddlName + " in ("
							        + temp + ") " + "OR " + ddlName
							        + "  LIKE ? " + ")");
						}
					}
				}

			}

			String whereCl = whereClause.toString();

			if (faceAmtDDL != null) {
				if (iBrccUnit.getFaceAmtHVCheck()) {
					whereClause
					        .append(" and " + faceAmtDDL + "=" + face_amt_hv);
				} else {
					whereClause.append(" and (" + faceAmtDDL + "=(select MIN ("
					        + faceAmtDDL + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td.getDDLName() + " " +

					        whereCl + " AND " + faceAmtDDL + " >= ");
					if (currTblID.equals("066")) {
						whereClause.append(iBrccUnit.getPolFaceAmt() + "))");
					} else {
						whereClause
						        .append(iBrccUnit
						                .getFilterParameter(BrccConstants.FACE_AMOUNT)[0]
						                + "))");
					}

				}
			}

			String selectCl = "Select COUNT(*) from "
			        + iBrccUnit.getEnvironment(). getSchema() + "." + td.getDDLName() + " ";

			retStr = whereClause.toString();
			retStr = selectCl + retStr;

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

			// table.addCSCCell("",1,4);
			table
			        .addCSCHeaderCell(
			                tableDDL
			                        + "("
			                        + tableName
			                        + ") not finding a match  for the following subsets and filters",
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
				table.addCSCCell(ddlNames.get(j));
				table.addCSCCell("");
			}

			table.addCSCCell("", 1, 4);
			table.addCSCCell("", 1, 4);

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
