/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import java.sql.*;

import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderT000X;
import com.csc.fsg.life.pw.web.actions.brcc.*;

import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.plansummary.*;
import com.csc.fsg.life.pw.web.avm.AVManager;

/* Modifications: T0103, T0091 , CCCV-E768, CCCV-E806*/

/**
 * Class T031EBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T031EBrccNode extends ZLevelNode {

	private ArrayList<String> tblPtrVarArray = null;

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		Connection conn = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

			ageCol = "MAX_ISSUE_AGE";
			durCol = "MAX_DURATION";
			rateCol = "fee(percent)";

			td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(
			        this.currTblID);
			tableDDL = td.getDDLName();
			
			tableName = AVManager.getTableName(environment.getId(),
			        td.getTableName()).trim();

			linkValues = iBrccUnit.getLinkValues();

			ArrayList<String> reportIncrArray = new ArrayList<String>();
			ArrayList<String> midLevlReportIncrArray = new ArrayList<String>();
			ArrayList<String> reportArray = new ArrayList<String>();
			ArrayList<String> midLevlReportArray = new ArrayList<String>();

			reportAl = new ArrayList<String>();

			if (iBrccUnit.getCategorySelection().equals(
			        BrccConstants.Projection_Guideline_TAMRA_MPT)
			        || iBrccUnit.getCategorySelection().equals(
			                BrccConstants.Projection_Guideline_TAMRA_MPT_ADMIN)
			        || iBrccUnit.getCategorySelection().equals(
			                BrccConstants.Projection_Guideline_TAMRA_MPT_SALES)
			        || iBrccUnit.getCategorySelection().equals(
			                BrccConstants.Tabular_Guideline_TAMRA)) {
				
			} else {
				linkValues = getTblSubsetVariations();
			}

			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);

			for (int i = 0; i < linkValues.size(); i++) {

				boolean rowFlag = getRowSize((String) linkValues.get(i), " ",
				        conn);

				if (rowFlag) {
					whereClauseStr = buildWhereClause(linkValues,
					        (String) linkValues.get(i), " ");
					ageDurationCheck(conn, (String) linkValues.get(i), " ");
					iBrccUnit.setSuccessFlag(successFlag);
					reportArray.add((String) linkValues.get(i));

				} else {
					successFlag = false;
					iBrccUnit.setSuccessFlag(false);
					midLevlReportArray.add((String) linkValues.get(i));
				}
			}

			getReport("\" \" ", reportArray);
			getMidLevelReport("\" \" ", midLevlReportArray);
			successFlag = true;

			for (int i = 0; i < linkValues.size(); i++) {

				boolean rowFlag = getRowSize((String) linkValues.get(i), "I",
				        conn);

				if (rowFlag) {

					whereClauseStr = buildWhereClause(linkValues,
					        (String) linkValues.get(i), "I");
					ageDurationCheck(conn, (String) linkValues.get(i), "I");
					iBrccUnit.setSuccessFlag(successFlag);
					reportIncrArray.add((String) linkValues.get(i));
				} else {
					successFlag = false;
					iBrccUnit.setSuccessFlag(false);
					midLevlReportIncrArray.add((String) linkValues.get(i));
				}

			}

			getReport(" I ", reportIncrArray);
			getMidLevelReport(" I ", midLevlReportIncrArray);

		
		} finally {
			DBConnMgr.getInstance().releaseConnection(conn);
		}

	}

	/**
	 * Method buildWhereClause
	 * 
	 * @param al
	 * @param subset
	 * @param polIncCode
	 * @return
	 * @throws Exception
	 */

	private String buildWhereClause(ArrayList al, String subset,
	        String polIncCode) throws Exception {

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

		whereClause.append(" where  COMPANY_CODE='" + iBrccUnit.getCompanyCode()
		        + "' and" + " TABLE_SUBSET = '" + subset + "'"
		        + " and POL_INCREASE_CODE = '" + polIncCode + "'");

		ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
		        .getEnvironment().getId(), this.currTblID, "H");
		for (int j = 0; j < brccObjs.size(); j++) {

			BrccFilterObject obj = brccObjs.get(j);
			String filterName = obj.getFilter_name().trim();
			String ddlName = obj.getDdlName().trim();

			temp = "";
			str = iBrccUnit.getFilterParameter(filterName);

			if (str != null) {

				if (filterName.equalsIgnoreCase(BrccConstants.FACE_AMOUNT)
				        && !str[0].trim().equals("")) {

					faceAmtDDL = ddlName;

				} else if (filterName.trim().equalsIgnoreCase(
				        BrccConstants.POL_EFFECTIVE_DATE)) {
					whereClause
					        .append(" and " + ddlName.trim()
					                + " =(select MAX (" + ddlName.trim()
					                + ") from " + iBrccUnit.getEnvironment().getSchema()
					                + "." + td.getDDLName() + " where "
					                + ddlName.trim() + " <= '" + str[0]
					                + "' and COMPANY_CODE='"
					                + iBrccUnit.getCompanyCode()
					                + "' and TABLE_SUBSET in('" + subset + "')"
					                + " and POL_INCREASE_CODE = '" + polIncCode
					                + "' )");

				} else if (!(filterName.equalsIgnoreCase(BrccConstants.AGE)
				        || filterName.equalsIgnoreCase(BrccConstants.DURATION) || filterName
				        .equalsIgnoreCase(BrccConstants.FACE_AMOUNT))) {

					for (String element : str) {
						temp += "'" + element + "',";
					}

					if (temp.length() > 0) {

						temp = temp.substring(0, (temp.length() - 1));

						whereClause.append(" and (" + ddlName + " in (" + temp
						        + ") " + " OR " + ddlName + " LIKE ? " + ")");

					}

				}
			}

		}
		return whereClause.toString();

	}

	/**
	 * Method ageDurationCheck
	 * 
	 * @param subset
	 * @param polIncCode
	 * @throws Exception
	 */

	public void ageDurationCheck(Connection conn, String subset,
	        String polIncCode) throws Exception {

		whereClauseStr = whereClauseStr + " and POL_INCREASE_CODE = '"
		        + polIncCode + "'";

		String[] filterStr = iBrccUnit.getFilterParameter(BrccConstants.AGE);
		int startAge = Integer.parseInt(filterStr[0]);
		int endAge = Integer.parseInt(filterStr[1]);

		int ageDiff = -1;
		int maxAgeFromDB = 0;
		int size = 0;

		PreparedStatement stmt = null;
		ResultSet rs = null;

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

				if (polIncCode.equals("I")) {
					reportAl.add(tableDDL + "(" + tableName + ")" + ","
					        + subset + ",Policy Increase Code I,age" + age_hv
					        + "," + rateCol + " missing.");
				} else {
					reportAl.add(tableDDL + "(" + tableName + ")" + ","
					        + subset + ",age" + age_hv + "," + rateCol
					        + " missing.");
				}

				// successFlag = false;
				// hvFoundFlag = false;

				if ((startAge != 999) && (endAge != 999)) {
					successFlag = true;
					query = "Select MAX(" + ageCol + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td.getDDLName() + " " + whereClauseStr + " "
					        + buildFaceAmtWhereClause(subset) + " " + " and "
					        + ageCol + " >= " + startAge;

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
						        false, polIncCode);

					} else // some Ages missing
					{
						successFlag = false;
						if ((maxAgeFromDB == 0) || (maxAgeFromDB < startAge)) {
							maxAgeFromDB = startAge - 1;
						}
						for (int ageLoop = maxAgeFromDB + 1; ageLoop <= endAge; ageLoop++) {
							if (polIncCode.equals("I")) {
								reportAl
								        .add(tableDDL
								                + "("
								                + tableName
								                + ")"
								                + ","
								                + subset
								                + ",Policy Increase Code I, age"
								                + ageLoop + "," + rateCol
								                + " missing.");
							} else {
								reportAl.add(tableDDL + "(" + tableName + ")"
								        + "," + subset + ",age" + ageLoop + ","
								        + rateCol + " missing.");
							}

						}

						durationCheck(subset, conn,  startAge,
						        maxAgeFromDB, false, polIncCode);

					}

				} else {
					successFlag = false;
				}

			} else // Age high value found
			{

				durationCheck(subset, conn,  startAge, endAge, true,
				        polIncCode);

			}

	
		} finally {

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
		}

	}

	/**
	 * Method durationCheck
	 * 
	 * @param subset
	 * @param stmt
	 * @param rs
	 * @param startAge
	 * @param endAge
	 * @param hvFlag
	 * @param polIncCode
	 * @throws Exception
	 */

	public void durationCheck(String subset, Connection conn,
	         int startAge, int endAge,
	        boolean hvFlag, String polIncCode) throws Exception {

		

			String[] filterStr = iBrccUnit
			        .getFilterParameter(BrccConstants.DURATION);
			int startDuration = Integer.parseInt(filterStr[0]);
			int endDuration = Integer.parseInt(filterStr[1]);

			int maxDurationFromDB = 0;
			int durationDiff = 0;

			PreparedStatement ps = null;
			ResultSet rs = null;
			try {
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
					Utils.closePreparedStatement(ps);
					
					if (size == 0) // *** Age highvalue present but duration
					// highvalue not present
					{
						successFlag = false;
						if (polIncCode.equals("I")) {
							reportAl.add(tableDDL + "(" + tableName + ")" + ","
							        + subset + ",Policy Increase Code I,age"
							        + age_hv + ",duration " + dur_hv + ","
							        + rateCol + " missing.");
						} else {
							reportAl.add(tableDDL + "(" + tableName + ")" + ","
							        + subset + ",age" + age_hv + ",duration "
							        + dur_hv + "," + rateCol + " missing.");
						}

						if ((startDuration != 999) && (endDuration != 999)) {
							query = "Select MAX(" + durCol + ") from "
							        + iBrccUnit.getEnvironment().getSchema() + "."
							        + td.getDDLName() + " " + whereClauseStr + " "
							        + buildFaceAmtWhereClause(subset) + " "
							        + " and " + ageCol + " = " + age_hv;

							ps = conn.prepareStatement(query);
							BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
							rs = ps.executeQuery();

							while (rs.next()) {
								maxDurationFromDB = rs.getInt(1);

							}
							Utils.closeResultSet(rs);
							Utils.closePreparedStatement(ps);
							durationDiff = endDuration - maxDurationFromDB;

							if (durationDiff > 0) // *** Age high value present
							// and some durations missing
							{

								if ((maxDurationFromDB == 0)
								        || (maxDurationFromDB < startDuration)) {
									maxDurationFromDB = startDuration - 1;
								}

								for (int missDurLoop = maxDurationFromDB + 1; missDurLoop <= endDuration; missDurLoop++) {
									if (polIncCode.equals("I")) {
										reportAl.add(tableDDL + "(" + tableName
										        + ")" + "," + subset
										        + ",Policy Increase Code I, age"
										        + age_hv + ",duration "
										        + missDurLoop + "," + rateCol
										        + " missing.");
									} else {
										reportAl.add(tableDDL + "(" + tableName
										        + ")" + "," + subset + ",age"
										        + age_hv + ",duration "
										        + missDurLoop + "," + rateCol
										        + " missing.");
									}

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
						Utils.closePreparedStatement(ps);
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
										if (polIncCode.equals("I")) {
											reportAl
											        .add(tableDDL
											                + "("
											                + tableName
											                + ")"
											                + ","
											                + subset
											                + ",Policy Increase Code I, age"
											                + age + ",duration "
											                + missDurLoop + ","
											                + rateCol + " missing.");
										} else {
											reportAl.add(tableDDL + "(" + tableName
											        + ")" + "," + subset + ",age"
											        + age + ",duration "
											        + missDurLoop + "," + rateCol
											        + " missing.");
										}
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
			} finally {
				Utils.closeResultSet(rs);
				Utils.closePreparedStatement(ps);
			}

	

	}

	/**
	 * Method getReport
	 * 
	 * @param polIncrCode
	 * @param linkValues
	 * @throws Exception
	 */

	public void getReport(String polIncrCode, ArrayList<String> linkValues)
	        throws Exception {

		

			table = new CSCRtfTable(1);

			BrccRtf brccRtf = iBrccUnit.getBrccRtf();
			HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
			String cbName = iBrccUnit.getCheckboxName().toUpperCase();

			if (linkValues.size() > 0) {
				if (!reportNode.containsKey(cbName)) {
					table.addCSCHeaderCell(cbName, table.subHeading, 1, 1);
					table.addCSCCell("");

				}

				String temp = "";

				for (int i = 0; i < linkValues.size(); i++) {
					temp += linkValues.get(i) + ",";
				}

				if (successFlag == true) {
					if (iBrccUnit.getVariance().equals("3")) {
						table
						        .addCSCHeaderCell(
						                "Continuity Check Successful for "
						                        + tableDDL
						                        + "("
						                        + tableName
						                        + ") Percent of Guaranteed Cost of Insurance and Policy Increase code - "
						                        + polIncrCode,
						                table.subHeading1, 1, 1);
					} else if (iBrccUnit.getVariance().equals("4")) {
						table
						        .addCSCHeaderCell(
						                "Continuity Check Successful for "
						                        + tableDDL
						                        + "("
						                        + tableName
						                        + ") Contagion Factor and Policy Increase Code - "
						                        + polIncrCode,
						                table.subHeading1, 1, 1);
					} else {
						table.addCSCHeaderCell(
						        "Continuity Check Successful for " + tableDDL
						                + "(" + tableName
						                + ") and Policy Increase Code - "
						                + polIncrCode, table.subHeading1, 1, 1);
					}
					// table.addCSCCell("");
				} else {
					if (iBrccUnit.getVariance().equals("3")) {
						table
						        .addCSCHeaderCell(
						                "Continuity Check Complete. Missing Information Noted for "
						                        + tableDDL
						                        + "("
						                        + tableName
						                        + ") Percent of Guaranteed Cost of Insurance and Policy Increase Code - "
						                        + polIncrCode,
						                table.subHeading1, 1, 1);
					} else if (iBrccUnit.getVariance().equals("4")) {
						table
						        .addCSCHeaderCell(
						                "Continuity Check Complete. Missing Information Noted for "
						                        + tableDDL
						                        + "("
						                        + tableName
						                        + ") Contagion Factor and Policy Increase Code - "
						                        + polIncrCode,
						                table.subHeading1, 1, 1);
					} else {
						table
						        .addCSCHeaderCell(
						                "Continuity Check Complete. Missing Information Noted and Policy Increase Code - "
						                        + polIncrCode,
						                table.subHeading1, 1, 1);
					}
				}
				if (temp.length() > 0) {
					temp = temp.substring(0, (temp.length() - 1));
				}
				table.addCSCCell(tableDDL + "(" + tableName + ")"
				        + " Subsets : " + temp, 1, 1);

				if (reportAl.size() > 0) {

					table.addCSCHeaderCell(
					        "Rate Information missing as follows :",
					        table.subHeading1, 1, 1);

					for (int i = 0; i < reportAl.size(); i++) {
						table.addCSCCell( reportAl.get(i));
					}

				}
				table.addCSCCell("");

				String nodeStr = null;

				if (iBrccUnit.getVariance().equals(
				        BrccConstants.Projection_Guideline_TAMRA_MPT)) {
					nodeStr = currTblID + "-" + iBrccUnit.getVariance() + "-"
					        + polIncrCode;
				} else {
					nodeStr = currTblID + "-" + polIncrCode;
				}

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

	private ArrayList<String> getTblSubsetVariations() throws Exception {

		Connection connLocal = null;
		PreparedStatement stmtLocal = null;
		ResultSet rsLocal = null;

		try {
			String variance = "";

			if (iBrccUnit.getVariance().equals("S")) {
				variance = "'S','U'";
			} else if (iBrccUnit.getVariance().equals("A")) {
				variance = "'A','C'";
			} else if (iBrccUnit.getVariance().equals("J")) {
				variance = "J";
			} else if (iBrccUnit.getVariance().equals("Q")) {
				variance = "Q";
			}

			// refactor plan sql.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(iBrccUnit.getPlanCriteria());
			planCriteria.setEnvironment(iBrccUnit.getEnvironment().getId());
			planCriteria.setTablePtrId(currTblID);
			planCriteria.setTablePtrVar(variance);
			String query = new SQLBuilderT000X(planCriteria).buildSelectColumnStatement(PlanCriteriaTO.TABLE_PTR_SUBSET_NAME);
			/*
			String query = "Select distinct TABLE_PTR_SUBSET from "
			        + iBrccUnit.getEnvironment().getApplSchema() + ".T000X"
			        + " where COMPANY_CODE='" + iBrccUnit.getCompanyCode()
			        + "'" + " and PRODUCT_PREFIX='"
			        + iBrccUnit.getProductPrefix() + "'" + " and PLAN_CODE= '"
			        + iBrccUnit.getPlanCode() + "'" + " and ISSUE_STATE= '"
			        + iBrccUnit.getIssueState() + "'"
			        + " and LINE_OF_BUSINESS= '" + iBrccUnit.getLob() + "'"
			        + " and EFFECTIVE_DATE= '" + iBrccUnit.getEffectiveDate()
			        + "'" + " and TABLE_PTR_ID= '" + this.currTblID + "'"
			        + " and TABLE_PTR_VAR in ( " + variance + " )";
			*/
			/*
			 * if(iBrccUnit.getTableZeroVariance() != null) query +=" and
			 * TABLE_PTR_VAR IN ("+iBrccUnit.getTableZeroVariance().trim()+")";
			 */

			connLocal = DBConnMgr.getInstance().getConnection(
					iBrccUnit.getEnvironment().getId(),DBConnMgr.APPL);
			stmtLocal = connLocal.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmtLocal, query);
			rsLocal = stmtLocal.executeQuery();

			tblPtrVarArray = new ArrayList<String>();

			while (rsLocal.next()) {
				tblPtrVarArray
				        .add(rsLocal.getString("TABLE_PTR_SUBSET").trim());
			}

	
		} finally {
			Utils.closeResultSet(rsLocal);
			Utils.closePreparedStatement(stmtLocal);
			DBConnMgr.getInstance().releaseConnection(connLocal);
		}

		return tblPtrVarArray;
	}

	/**
	 * Method getRowSize
	 * 
	 * @param subset
	 * @param polIncCode
	 * @return
	 * @throws Exception
	 */

	public boolean getRowSize(String subset, String polIncCode, Connection conn)
	        throws Exception {

		StringBuffer whereClause = new StringBuffer();
		String retStr = "";
		boolean retFlag = true;
		String[] str;

		ResultSet rs = null;
		PreparedStatement stmt = null;

		String faceAmtDDL = null;
		String temp = "";

		whereClause.append(" where TABLE_SUBSET in ('" + subset + "')"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'"
		        + " and POL_INCREASE_CODE = '" + polIncCode + "'");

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
						        + "' and TABLE_SUBSET in('" + subset + "')"
						        + " and POL_INCREASE_CODE = '" + polIncCode
						        + "' )");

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
							        + " LIKE ? " + ")");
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
			        + iBrccUnit.getEnvironment().getSchema() + "." + td.getDDLName() + " ";

			retStr = whereClause.toString();
			retStr = selectCl + retStr;

			stmt = conn.prepareStatement(retStr);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, retStr);

			rs = stmt.executeQuery();
			rs.next();
			int size = rs.getInt(1);

			if (size == 0)
				retFlag = false;

	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}

		return retFlag;

	}

	/**
	 * Method getMidLevelReport
	 * 
	 * @param polIncrCode
	 * @param linkValues
	 * @throws Exception
	 */

	public void getMidLevelReport(String polIncrCode, ArrayList<String> linkValues)
	        throws Exception {

		

			table = new CSCRtfTable(4);

			BrccRtf brccRtf = iBrccUnit.getBrccRtf();
			HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
			String cbName = iBrccUnit.getCheckboxName().toUpperCase();

			if (linkValues.size() > 0) {

				if (!reportNode.containsKey(cbName)) {
					table.addCSCHeaderCell(cbName, table.subHeading, 1, 4);
					// table.addCSCHeaderCell("Continuity Check Complete.
					// Missing Information Noted.",table.subHeading,1,4);
					table.addCSCCell("", 1, 4);
				}
				// SPR 2405
				// table.addCSCHeaderCell("Continuity Check Complete. Missing
				// Information Noted.",table.subHeading,1,4);

				// table.addCSCCell("",1,4);
				if (iBrccUnit.getVariance().equals("3")) {
					table
					        .addCSCHeaderCell(
					                "Continuity Check Complete. Missing Information Noted for "
					                        + tableDDL
					                        + "("
					                        + tableName
					                        + ") Percent of Guaranteed Cost of Insurance and Policy Increase Code - "
					                        + polIncrCode, table.subHeading1,
					                1, 4);
				} else if (iBrccUnit.getVariance().equals("4")) {
					table
					        .addCSCHeaderCell(
					                "Continuity Check Complete. Missing Information Noted for "
					                        + tableDDL
					                        + "("
					                        + tableName
					                        + ") Contagion Factor and Policy Increase Code - "
					                        + polIncrCode, table.subHeading1,
					                1, 4);
				} else {
					table
					        .addCSCHeaderCell(
					                "Continuity Check Complete. Missing Information Noted and Policy Increase Code - "
					                        + polIncrCode, table.subHeading1,
					                1, 4);
				}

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
				if (temp.length() > 0) {
					temp = temp.substring(0, (temp.length() - 1));
				}

				table.addCSCCell(tableDDL + "(" + tableName + ") Subsets :"
				        + temp, 1, 4);

				table.addCSCCell("", 1, 4);

				table.addCSCCell("");
				table.addCSCHeaderCell("Filter Name", table.subHeading1, 1, 1);
				table.addCSCHeaderCell("DDL Name", table.subHeading1, 1, 1);
				table.addCSCCell("");

				for (int j = 0; j < filterNames.size(); j++) {
					String filterName = filterNames.get(j);

					if (filterName.equalsIgnoreCase(BrccConstants.AGE)) {
						filterName = BrccConstants.AGE_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.CALC_TYPE)) {
						filterName = BrccConstants.CALC_TYPE_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.DURATION)) {
						filterName = BrccConstants.DURATION_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
						filterName = BrccConstants.POL_EFFECTIVE_DATE_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.FACE_AMOUNT)) {
						filterName = BrccConstants.FACE_AMOUNT_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.POL_TYPE)) {
						filterName = BrccConstants.POL_TYPE_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.PRM_CLASS)) {
						filterName = BrccConstants.PRM_CLASS_FILTERNAME;
					} else if (filterName.equalsIgnoreCase(BrccConstants.SEX)) {
						filterName = BrccConstants.SEX_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.SPL_CLASS)) {
						filterName = BrccConstants.SPL_CLASS_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.TRX_CODE)) {
						filterName = BrccConstants.TRX_CODE_FILTERNAME;
					}

					table.addCSCCell("");
					table.addCSCCell(filterName);
					table.addCSCCell(ddlNames.get(j));
					table.addCSCCell("");
				}

				table.addCSCCell("", 1, 4);
				table.addCSCCell("", 1, 4);

				String nodeStr = currTblID + "-" + nextTblID + "-"
				        + polIncrCode;

				/*
				 * if(!reportNodeAl.contains(nodeStr) ||
				 * !reportNodeAl.contains(iBrccUnit.getCheckboxName().toUpperCase())) {
				 * brccRtf.addReportNodeID(iBrccUnit.getCheckboxName().toUpperCase());
				 * brccRtf.addReportNodeID(nodeStr);
				 * brccRtf.addReportTable(table); }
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

}
