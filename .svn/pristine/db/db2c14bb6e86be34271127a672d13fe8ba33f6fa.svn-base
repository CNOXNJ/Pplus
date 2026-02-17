/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;


import com.csc.fsg.life.pw.common.util.BrccConstants;
import com.csc.fsg.life.pw.web.actions.brcc.BrccRtf;
import com.csc.fsg.life.pw.web.actions.plansummary.CSCRtfTable;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091 */

/**
 * Class T022XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T022XBrccNode extends ZLevelNode {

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
			conn =  DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			linkValues = iBrccUnit.getLinkValues();
			boolean rowFlag = getRowSize(linkValues, conn);
			iBrccUnit.setSuccessFlag(rowFlag);
			getMidLevelReport(rowFlag);
		} finally {
			DBConnMgr.getInstance().releaseConnection(conn);
		}

	}

	/**
	 * Method getMidLevelReport
	 * 
	 * @param rowsPresent
	 * @throws Exception
	 */

	public void getMidLevelReport(boolean rowsPresent) throws Exception {

		
			table = new CSCRtfTable(4);

			BrccRtf brccRtf = iBrccUnit.getBrccRtf();
			HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
			String cbName = iBrccUnit.getCheckboxName().toUpperCase();

			if (!reportNode.containsKey(cbName)) {
				table.addCSCHeaderCell(cbName, table.subHeading, 1, 4);

			}

			if (rowsPresent) {
				table.addCSCHeaderCell("Continuity Check Successful for "
				        + tableDDL + "(" + tableName + ") ", table.subHeading,
				        1, 4);
			} else {
				table
				        .addCSCHeaderCell(
				                "Continuity Check Complete. Missing Information Noted.",
				                table.subHeading, 1, 4);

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
