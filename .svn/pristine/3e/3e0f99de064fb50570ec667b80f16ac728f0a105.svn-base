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

/* Modifications: T0091 , CCCV-E768*/

/**
 * Class T049X1BrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T049X1BrccNode extends ZLevelNode {

	private final String AGE_COL = "ISSUE_AGE";

	private final String DUR_COL = "POLICY_YEAR";

	private ArrayList<String> subsetVal = null;

	private final String DISPLAY = "Number of living";

	private ArrayList<String> ultimateList = null;

	private ArrayList<String> selectList = null;

	private HashMap<String, ArrayList<String>> missingAgeValues = new HashMap<String, ArrayList<String>>();

	private ArrayList<String> missingDurationValues = new ArrayList<String>();

	private ArrayList<String> linkSubsets = new ArrayList<String>();

	/**
	 * Constructor T049X1BrccNode
	 */

	public T049X1BrccNode() {

		super();

	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(this.currTblID);
		TableDescriptor previousTd = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor("049");

		tableDDL = previousTd.getDDLName();
		tableName = AVManager.getTableName(iBrccUnit.getEnvironment().getId(),
		        previousTd.getTableName()).trim();

		linkValues = iBrccUnit.getLinkValues();

		checkIfValuesExist(linkValues);

		iBrccUnit.setSuccessFlag(successFlag);
		getReport();

	}

	/**
	 * Method checkIfValuesExist
	 * 
	 * @param subsetsList
	 * @throws Exception
	 */

	public void checkIfValuesExist(ArrayList subsetsList) throws Exception {
		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {
			HashMap subsets = (HashMap) subsetsList.get(0);
			Iterator subsetsIter = subsets.keySet().iterator();
			String whereClause = "";
			ArrayList<String> aggSubsets = null;
			HashMap<String, String> suSubsets = null;

			while (subsetsIter.hasNext()) {
				String subset = subsetsIter.next().toString();

				linkSubsets.add(subset);
				String tType = subsets.get(subset).toString();

				if (tType.equals(BrccConstants.AGGREGATE)) {
					if (aggSubsets == null) {
						aggSubsets = new ArrayList<String>();
					}
					aggSubsets.add(subset);
				} else {
					if (suSubsets == null) {
						suSubsets = new HashMap<String, String>();
					}
					suSubsets.put(subset, tType);

				}
			}

			String[] ages = iBrccUnit.getFilterParameter(BrccConstants.AGE);

		
			conn =  DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);

			if ((aggSubsets != null) && (aggSubsets.size() > 0)) {

				whereClause = buildWhereClauseForAggregate(aggSubsets, ages);
				String selQuery = "SELECT * FROM "+environment.getSchema()+"."+tableName;
				ps = conn.prepareStatement(selQuery + whereClause);
				BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + whereClause);
				rs = ps.executeQuery();
				Vector<Row> rowVect = td.hydrateFrom(rs, environment.getId(),false,false);
				checkIssueAgeForAgg(rowVect, td, ages);
			}

			if ((suSubsets != null) && (suSubsets.size() > 0))
				checkSU(suSubsets, ages, td, conn);

		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}

	private String buildWhereClauseForAggregate(ArrayList<String> al, String[] ages) {

		StringBuffer whereClause = new StringBuffer();

		String subsets = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}

		if (subsets.length() > 0) {
			subsets = subsets.substring(0, (subsets.length() - 1));
		}

		whereClause.append(" where TABLE_SUBSET in (" + subsets + ")"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'");

		whereClause.append(" and " + AGE_COL + ">=" + ages[0] + " and "
		        + AGE_COL + " <=" + ages[1]);

		return whereClause.toString();

	}

	private void checkSU(HashMap<String, String> suSubsets, String[] ages, TableDescriptor td,
	        Connection conn)

	throws Exception {

		PreparedStatement ps = null;
		ResultSet rs = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

		
			
			String selQuery = "Select * from "+environment.getSchema()+"."+td.getTableName();

			String whereClause = "";
			Iterator<String> iterator = suSubsets.keySet().iterator();

			while (iterator.hasNext()) {
				whereClause = "";
				String subset = iterator.next().toString();

				String select = suSubsets.get(subset).toString();

				int selectPeriod = Integer.parseInt(select);
				int startAge = Integer.parseInt(ages[0]);
				int endAge = Integer.parseInt(ages[1]);

				String[] duration = iBrccUnit
				        .getFilterParameter(BrccConstants.DURATION);
				int startDuration = Integer.parseInt(duration[0]);
				int endDuration = Integer.parseInt(duration[1]);

				separateDurations(startDuration, endDuration, selectPeriod);

				if (selectList != null) {
					String dur = "";

					for (int i = 0; i < selectList.size(); i++) {
						dur += "" + selectList.get(i) + ",";
					}
					if (dur.length() > 0) {
						dur = dur.substring(0, (dur.length() - 1));
					}
					whereClause += "WHERE TABLE_SUBSET ='" + subset
					        + "' and COMPANY_CODE='"
					        + iBrccUnit.getCompanyCode() + "'";
					whereClause += " AND " + AGE_COL + ">=" + startAge
					        + " and " + AGE_COL + " <=" + endAge + " AND "
					        + DUR_COL + " IN (" + dur + ")";

					ps = conn.prepareStatement(selQuery + whereClause);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + whereClause);
					rs = ps.executeQuery();

					Vector<Row> rowVect = td.hydrateFrom(rs, environment.getId(), false, false);

					// Vector rowVect =
					// td.getTableRowsGivenCond(envAgent.getSourceDBAgent(),whereClause.toString());
					whereClause = "";
					checkAgeForSelectPeriod(rowVect, startAge, endAge, subset);
					
					Utils.closeResultSet(rs);
					Utils.closePreparedStatement(ps);
				}

				if (ultimateList != null) {
					int firstUltValue = Integer.parseInt(ultimateList.get(0)
					        .toString());
					int endUltValue = Integer.parseInt(ultimateList.get(
					        ultimateList.size() - 1).toString());

					firstUltValue += startAge;
					endUltValue += endAge;
					if (endUltValue > 131) {
						endUltValue = 131;
					}

					whereClause += "WHERE TABLE_SUBSET ='" + subset
					        + "' and COMPANY_CODE='"
					        + iBrccUnit.getCompanyCode() + "'";
					whereClause += " AND " + AGE_COL + " >= " + firstUltValue
					        + "  AND " + AGE_COL + " <= " + endUltValue
					        + " AND " + DUR_COL + " = " + 999;

					ps = conn.prepareStatement(selQuery + whereClause);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + whereClause);
					rs = ps.executeQuery();
					Vector<Row> rowVect = td.hydrateFrom(rs, environment.getId(), false, false);
					// Vector rowVect =
					// td.getTableRowsGivenCond(envAgent.getSourceDBAgent(),whereClause.toString());
					whereClause = "";
					checkAgeForSUPeriod(rowVect, firstUltValue, endUltValue,
					        subset);

					Utils.closeResultSet(rs);
					Utils.closePreparedStatement(ps);
				}
				
				

			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
		}
	}

	private void checkIssueAgeForAgg(Vector<Row> rows, TableDescriptor td,
	        String[] ageValues) throws Exception {

		ColumnDescriptor scDesc;
		java.lang.reflect.Method getMethod;
		String tableSubset = "TABLE_SUBSET";
		String issueAge = "";
		String subset = "";
		HashMap<String, ArrayList<String>> subsetsWithAge = new HashMap<String, ArrayList<String>>();
		ArrayList<String> ages = null;

		for (int i = 0; i < rows.size(); i++) {

			Object[] args = new Object[0];
			Hashtable<String, ColumnDescriptor> ht = td.getColumnDescriptorsTable();

			scDesc = ht.get(AGE_COL);
			getMethod = scDesc.getGetterMethod();
			issueAge = getMethod.invoke(rows.elementAt(i), args).toString();

			scDesc = ht.get(tableSubset);
			getMethod = scDesc.getGetterMethod();
			subset = getMethod.invoke(rows.elementAt(i), args).toString();

			if (subsetsWithAge.containsKey(subset)) {
				ages = subsetsWithAge.get(subset);
				if (!ages.contains(issueAge)) {
					ages.add(issueAge);
					subsetsWithAge.remove(subset);
					subsetsWithAge.put(subset, ages);
				}
			} else {
				ages = new ArrayList<String>();
				ages.add(issueAge);
				subsetsWithAge.put(subset, ages);
			}

		}

		int startAge = Integer.parseInt(ageValues[0]);
		int endAge = Integer.parseInt(ageValues[1]);

		if (subsetsWithAge.size() > 0) {
			Iterator<String> iterator = subsetsWithAge.keySet().iterator();

			while (iterator.hasNext()) {
				if (subsetVal == null) {
					subsetVal = new ArrayList<String>();
				}
				String subsetValue = iterator.next().toString();

				subsetVal.add(subsetValue);
				ArrayList agesAl = subsetsWithAge.get(subset);

				for (int i = startAge; i <= endAge; i++) {
					if (agesAl.contains(i + "")) {
						successFlag = true;
						continue;
					} else {
						successFlag = false;

						if (missingAgeValues.containsKey(subset)) {
							ArrayList<String> temp = missingAgeValues
							        .get(subset);

							if (!temp.contains(i + "")) {
								temp.add(i + "");
							}
							missingAgeValues.remove(subset);
							missingAgeValues.put(subset, temp);
						} else {
							ArrayList<String> temp = new ArrayList<String>();

							temp.add(i + "");
							missingAgeValues.put(subset, temp);
						}
					}
				}
			}
		} else {
			successFlag = false;
			for (int j = 0; j < linkSubsets.size(); j++) {
				for (int i = startAge; i <= endAge; i++) {
					// missingAgeValues.add(PREVIOUS_DDL+","+linkSubsets.get(j)+",age"+i+","+DISPLAY+"
					// missing.");'

					if (missingAgeValues.containsKey(linkSubsets.get(j))) {
						ArrayList<String> temp = missingAgeValues
						        .get(linkSubsets.get(j));

						if (!temp.contains(i + "")) {
							temp.add(i + "");
						}
						missingAgeValues.remove(linkSubsets.get(j));
						missingAgeValues.put(linkSubsets.get(j), temp);
					} else {
						ArrayList<String> temp = new ArrayList<String>();

						temp.add(i + "");
						missingAgeValues.put(linkSubsets.get(j), temp);
					}
				}
			}

		}

	}

	private void checkAgeForSelectPeriod(Vector<Row> rows, int startAge, int endAge,
	        String tableSubset) throws Exception {

		ColumnDescriptor scDesc;
		java.lang.reflect.Method getMethod;
		HashMap<String, ArrayList<String>> ageHash = new HashMap<String, ArrayList<String>>();
		String age = "";
		String durationVal = "";

		for (int i = 0; i < rows.size(); i++) {

			Object[] args = new Object[0];
			Hashtable<String, ColumnDescriptor> ht = td.getColumnDescriptorsTable();

			scDesc = ht.get(AGE_COL);
			getMethod = scDesc.getGetterMethod();
			age = getMethod.invoke(rows.elementAt(i), args).toString();

			scDesc = ht.get(DUR_COL);
			getMethod = scDesc.getGetterMethod();
			durationVal = getMethod.invoke(rows.elementAt(i), args).toString();

			if (ageHash.containsKey(age)) {
				ArrayList<String> durations = ageHash.get(age);

				if (!durations.contains(durationVal)) {
					durations.add(durationVal);
					ageHash.remove(age);
					ageHash.put(age, durations);
				}
			} else {
				ArrayList<String> durations = new ArrayList<String>();

				durations.add(durationVal);
				ageHash.put(age, durations);
			}
		}

		if (subsetVal == null) {
			subsetVal = new ArrayList<String>();
		}
		subsetVal.add(tableSubset);

		for (int i = startAge; i <= endAge; i++) {
			if (ageHash.containsKey(i + "")) {
				ArrayList duration = ageHash.get(i + "");
				int begDuration = Integer
				        .parseInt(selectList.get(0).toString());
				int endDuration = Integer.parseInt((selectList.get(selectList
				        .size() - 1)).toString());

				for (int j = begDuration; j <= endDuration; j++) {
					if (duration.contains(j + "")) {
						successFlag = true;
						continue;
					} else {
						successFlag = false;
						missingDurationValues
						        .add(tableDDL + "(" + tableName + ")" + ","
						                + tableSubset + ",age" + i
						                + ",duration" + j + "," + DISPLAY
						                + " missing.");
					}
				}
			} else {
				successFlag = false;
				// missingAgeValues.add(PREVIOUS_DDL+","+tableSubset+",age"+i+","+DISPLAY+"
				// missing.");
				if (missingAgeValues.containsKey(tableSubset)) {
					ArrayList<String> temp = missingAgeValues
					        .get(tableSubset);

					if (!temp.contains(i + "")) {
						temp.add(i + "");
					}
					missingAgeValues.remove(tableSubset);
					missingAgeValues.put(tableSubset, temp);
				} else {
					ArrayList<String> temp = new ArrayList<String>();

					temp.add(i + "");
					missingAgeValues.put(tableSubset, temp);
				}
			}

		}
	}

	private void checkAgeForSUPeriod(Vector<Row> rows, int begAge, int lastAge,
	        String tableSubset) throws Exception {

		ColumnDescriptor scDesc;
		java.lang.reflect.Method getMethod;
		ArrayList<String> ages = new ArrayList<String>();
		String age = "";

		for (int i = 0; i < rows.size(); i++) {

			Object[] args = new Object[0];
			Hashtable<String, ColumnDescriptor> ht = td.getColumnDescriptorsTable();

			scDesc = ht.get(AGE_COL);
			getMethod = scDesc.getGetterMethod();
			age = getMethod.invoke(rows.elementAt(i), args).toString();

			if (!ages.contains(age)) {
				ages.add(age);
			}
		}

		for (int j = begAge; j < lastAge; j++) {
			if (!ages.contains(j + "")) {
				successFlag = false;
				if (missingAgeValues.containsKey(tableSubset)) {
					ArrayList<String> temp = missingAgeValues
					        .get(tableSubset);

					if (!temp.contains(j + "")) {
						temp.add(j + "");
					}
					missingAgeValues.remove(tableSubset);
					missingAgeValues.put(tableSubset, temp);
				} else {
					ArrayList<String> temp = new ArrayList<String>();

					temp.add(j + "");
					missingAgeValues.put(tableSubset, temp);
				}
			} else {
				successFlag = true;
				continue;
			}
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

		// table.addCSCHeaderCell(iBrccUnit.getCheckboxName().toUpperCase(),table.subHeading,1,1);

		String temp = "";

		if ((subsetVal != null) && !subsetVal.isEmpty()) {
			for (int i = 0; i < subsetVal.size(); i++) {
				temp += subsetVal.get(i) + ",";
			}

		} else {
			for (int i = 0; i < linkSubsets.size(); i++) {
				temp += linkSubsets.get(i) + ",";
			}

		}
		// SPR 2405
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

			if ((missingAgeValues.size() > 0)
			        || (missingDurationValues.size() > 0)) {
				table.addCSCHeaderCell("Rate Information missing as follows :",
				        table.subHeading1, 1, 1);
				if (missingAgeValues.size() > 0) {
					Iterator<String> iterator = missingAgeValues.keySet().iterator();

					while (iterator.hasNext()) {
						String subset = iterator.next().toString();
						ArrayList ages = missingAgeValues
						        .get(subset);

						for (int i = 0; i < ages.size(); i++) {
							String text = tableDDL + "(" + tableName + ")"
							        + "," + subset + ",age" + ages.get(i) + ","
							        + DISPLAY + " missing.";

							table.addCSCCell(text);
						}

					}

					for (int j = 0; j < missingDurationValues.size(); j++) {
						table.addCSCCell(missingDurationValues.get(j));
					}
				}

				table.addCSCCell("");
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

	private void separateDurations(int startDur, int endDur, int selectPeriod) {

		if (startDur <= selectPeriod) {
			for (int i = startDur; i <= selectPeriod; i++) {
				if (selectList == null) {
					selectList = new ArrayList<String>();
				}
				selectList.add(i + "");
			}
			for (int j = selectPeriod + 1; j <= endDur; j++) {
				if (ultimateList == null) {
					ultimateList = new ArrayList<String>();
				}
				ultimateList.add(j + "");
			}
		} else if (startDur > selectPeriod) {
			for (int k = startDur; k <= endDur; k++) {
				if (ultimateList == null) {
					ultimateList = new ArrayList<String>();
				}
				ultimateList.add(k + "");
			}
		}

	}

}
