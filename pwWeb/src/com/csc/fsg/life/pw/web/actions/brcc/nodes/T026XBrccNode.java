/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.sql.*;
import java.util.ArrayList;


import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091, CCCV-E768 */

/**
 * Class T026XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T026XBrccNode extends ZLevelNode {

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		Connection conn = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

			ArrayList<String> tblPtrs = new ArrayList<String>();
			tblPtrs.add("MAXIMUM_DURATION");
			super.durCol = "MAXIMUM_DURATION";

			rateCol = "issue state";

			td = environment.getTableDescMgr().getTableDescriptor(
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
					durationCheck((String) linkValues.get(i), conn);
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

		String temp = "";

		String[] str;
		String subsets = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}
		if (subsets.length() > 0) {
			subsets = subsets.substring(0, (subsets.length() - 1));
		}

		whereClause.append(" where TABLE_SUBSET ='" + subset + "'"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'"
		        + " and PRODUCT_PREFIX='" + iBrccUnit.getProductPrefix() + "'"
		        + " and ( ISSUE_STATE ='" + iBrccUnit.getIssueState()
		        + "' or ISSUE_STATE LIKE ? )");

		ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
		        .getEnvironment().getId(), this.currTblID, "H");

		for (int j = 0; j < brccObjs.size(); j++) {
			BrccFilterObject obj = brccObjs.get(j);
			String filterName = obj.getFilter_name().trim();
			String ddlName = obj.getDdlName().trim();

			temp = "";

			str = iBrccUnit.getFilterParameter(filterName);

			if (str != null) {

				if (filterName.equalsIgnoreCase(BrccConstants.AGE)
				        || filterName.equalsIgnoreCase(BrccConstants.DURATION)) {
					whereClause.append(" and ((" + ddlName + ">=" + str[0]
					        + " and " + ddlName + " <=" + str[1] + ") or ("
					        + ddlName + " = 999))");
				} else if (filterName
				        .equalsIgnoreCase(BrccConstants.FACE_AMOUNT)) {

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

				} else {

					for (String element : str) {
						temp += "'" + element + "',";
					}

					if (temp.length() > 0) {

						temp = temp.substring(0, (temp.length() - 1));

						whereClause.append(" and (" + ddlName + " in (" + temp
						        + ") " + "OR " + ddlName + " LIKE ? " + ")");

					}
				}
			}

		}

		return whereClause.toString();

	}

	/**
	 * Method durationCheck
	 * 
	 * @param subset
	 * @throws Exception
	 */

	public void durationCheck(String subset, Connection conn) throws Exception {

		String[] filterStr = iBrccUnit
		        .getFilterParameter(BrccConstants.DURATION);
		int startDuration = 999;
		int endDuration = 999;

		startDuration = Integer.parseInt(filterStr[0]);
		endDuration = Integer.parseInt(filterStr[1]);

		int maxDurationFromDB = 0;
		int durationDiff = 0;

		if (reportAl == null) {
			reportAl = new ArrayList<String>();
		}

		String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
		        + "." + td.getDDLName() + " " + whereClauseStr + " "
		        + buildFaceAmtWhereClause(subset) + " and " + durCol + " = "
		        + dur_hv;

		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			ps = conn.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
			rs = ps.executeQuery();

			rs.next();
			int size = rs.getInt(1);
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			if (size == 0) {
				successFlag = false;

				reportAl.add(tableDDL + "(" + tableName + ")" + "," + subset
				        + ",duration " + dur_hv + " missing.");

				if ((startDuration != 999) && (endDuration != 999)) {
					query = "Select MAX(" + durCol + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td.getDDLName() + " " + whereClauseStr + " "
					        + buildFaceAmtWhereClause(subset);

					ps = conn.prepareStatement(query);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
					rs = ps.executeQuery();

					while (rs.next())
						maxDurationFromDB = rs.getInt(1);

					durationDiff = endDuration - maxDurationFromDB;
					if (durationDiff > 0) // ***some durations missing
					{
						if ((maxDurationFromDB == 0)
						        || (maxDurationFromDB < startDuration)) {
							maxDurationFromDB = startDuration - 1;
						}

						for (int missDurLoop = maxDurationFromDB + 1; missDurLoop <= endDuration; missDurLoop++) {
							reportAl.add(tableDDL + "(" + tableName + ")" + ","
							        + subset + ",duration " + missDurLoop
							        + " missing.");
						}
					}
				}
			}

	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
		}

	}

}
