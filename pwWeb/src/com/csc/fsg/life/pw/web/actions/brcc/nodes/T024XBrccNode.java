/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import java.sql.*;

import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.actions.brcc.*;

import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.plansummary.*;
import com.csc.fsg.life.pw.web.avm.AVManager;

/* Modifications: T0091 */

/**
 * Class T024XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T024XBrccNode extends MidLevelNode {

	

	/**
	 * Constructor T024XBrccNode
	 */

	public T024XBrccNode() {

		super();
		super.durInMonths = true;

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

			
			td1 = environment.getTableDescMgr().getTableDescriptor(this.currTblID);
			tableDDL = td1.getDDLName();
			tableName = AVManager.getTableName(environment.getId(),
			        td1.getTableName()).trim();

			linkValues = iBrccUnit.getLinkValues();
			String cond = buildWhereClause(linkValues);

			ArrayList<String> tblPtrs = getTblPtrs(td1);

		
			String selQuery = "SELECT * FROM "+environment.getSchema()+"."+tableDDL;

			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			ps = conn.prepareStatement(selQuery + cond);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + cond);
			rs = ps.executeQuery();

			Vector<Row> rowVect = td1.hydrateFrom(rs, environment.getId(),false,false);
			if (rowVect.size() == 0)
				successFlag = false;

			ptrValues = getTblPtrValues(rowVect, tblPtrs, td1);

			if (!successFlag || ptrValues.isEmpty()) {
				successFlag = false;

				iBrccUnit.setSuccessFlag(false);
				getReport();
			}

			if (successFlag) {
				iBrccUnit.pushLinkValuesToNext(ptrValues);
			}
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
	 * @throws Exception
	 */

	public String buildWhereClause(ArrayList al) throws Exception {

		StringBuffer whereClause = new StringBuffer();
		String[] str;

		String subsets = "";

		HashMap hMap = (HashMap) al.get(0);

		Iterator subsetsIter = hMap.keySet().iterator();

		whereClause.append(" where COMPANY_CODE='" + iBrccUnit.getCompanyCode()
		        + "' AND PRODUCT_PREFIX='" + iBrccUnit.getProductPrefix()
		        + "' AND ");
		while (subsetsIter.hasNext()) {
			String subset = subsetsIter.next().toString();
			String fNumber = hMap.get(subset).toString();

			whereClause.append(" ( TABLE_SUBSET ='" + subset
			        + "' AND FUND_NUMBER =" + fNumber + " ) OR ");
			subsets += "'" + subset + "',";
		}

		if (subsets.length() > 0) {
			subsets = subsets.substring(0, (subsets.length() - 1));
		}

		String whrClause = whereClause.toString();

		whereClause.setLength(0);
		whrClause = whrClause.substring(0, (whrClause.length() - 3));
		whereClause = new StringBuffer(whrClause);

		ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
		        .getEnvironment().getId(), this.currTblID, "H");

		filterNames = new ArrayList<String>();
		DDLNames = new ArrayList<String>();

		for (int j = 0; j < brccObjs.size(); j++) {
			BrccFilterObject obj = brccObjs.get(j);
			String filterName = obj.getFilter_name().trim();
			String ddlName = obj.getDdlName().trim();

			if (filterName != null) {
				filterNames.add(filterName);
			}
			if (ddlName != null) {
				DDLNames.add(ddlName);
			}

			str = iBrccUnit.getFilterParameter(filterName);

			if (str != null) {

				if (filterName.equalsIgnoreCase(BrccConstants.FACE_AMOUNT)) {
					faceAmtDDL = ddlName;
				} else if (filterName
				        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
					whereClause.append(" and " + ddlName + " =(select MAX ("
					        + ddlName + ") from " + iBrccUnit.getEnvironment().getSchema()
					        + "." + td1.getDDLName() + " where " + ddlName
					        + " <= '" + str[0] + "' and COMPANY_CODE='"
					        + iBrccUnit.getCompanyCode()
					        + "' and TABLE_SUBSET in(" + subsets + "))");
				}
				// NOT POSSIBLE -ONLY FILTER VALUES ARE EFFECTIVE_DATE AND
				// DURATION-REMOVED CODE
				else if (!(filterName.equalsIgnoreCase(BrccConstants.AGE) || filterName
				        .equalsIgnoreCase(BrccConstants.DURATION))) {

				}
			}

		}

		String retStr = whereClause.toString();
		if (faceAmtDDL != null) {
			if (iBrccUnit.getFaceAmtHVCheck()) {
				whereClause.append(" and " + faceAmtDDL + "=" + face_amt_hv);
			} else {
				whereClause
				        .append(" and ("
				                + faceAmtDDL
				                + "=(select MIN ("
				                + faceAmtDDL
				                + ") from "
				                + iBrccUnit.getEnvironment().getSchema()
				                + "."
				                + td1.getDDLName()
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
		return retStr;

	}

	/**
	 * Method getReport
	 * 
	 * @throws Exception
	 */

	public void getReport() throws Exception {

		

			if (!successFlag || ptrValues.isEmpty()) {
				td2 = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(this.nextTblID);
				table = new CSCRtfTable(4);
				BrccRtf brccRtf = iBrccUnit.getBrccRtf();
				HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
				String cbName = iBrccUnit.getCheckboxName().toUpperCase();

				if (!reportNode.containsKey(cbName)) {
					table.addCSCHeaderCell(cbName, table.subHeading, 1, 4);

					// table.addCSCHeaderCell("Continuity Check Complete.
					// Missing Information Noted.",table.subHeading,1,4);
				}
				table.addCSCCell("", 1, 4);

				if (noPointers) {
					table.addCSCCell("Pointer from "
					        + tableDDL
					        + "("
					        + tableName
					        + ") to"
					        + td2.getDDLName()
					        + "("
					        + (AVManager.getTableName(iBrccUnit
					                .getEnvironment().getId(), td2.getTableName()))
					                .trim() + ") is N/A", 1, 4);
					table.addCSCCell("", 1, 4);

				} else {
					table
					        .addCSCHeaderCell(
					                tableDDL
					                        + "("
					                        + tableName
					                        + ") not finding a match to "
					                        + td2.getDDLName()
					                        + "("
					                        + (AVManager.getTableName(iBrccUnit
					                                .getEnvironment().getId(), td2
					                                .getTableName())).trim()
					                        + ") for the following subsets,fund number and filters",
					                table.subHeading1, 1, 4);
					HashMap hMap = (HashMap) linkValues.get(0);

					Iterator subsetsIter = hMap.keySet().iterator();
					ArrayList<String> reportArray = new ArrayList<String>();

					while (subsetsIter.hasNext()) {
						String sub = subsetsIter.next().toString();
						String fundNo = (String) hMap.get(sub);

						reportArray.add(tableDDL + "(" + tableName
						        + ") Subset :" + sub + " Fund Number :"
						        + fundNo);
						// temp+=""+sub+",";
					}

					// temp=temp.substring(0,(temp.length()-1));
					// table.addCSCCell(tableDDL+"("+tableName+")"+ "Subsets
					// :"+temp,1,4);

					for (int i = 0; i < reportArray.size(); i++) {
						table.addCSCCell(reportArray.get(i), 1, 4);
					}

					table.addCSCCell("", 1, 4);

					table.addCSCCell("");
					table.addCSCHeaderCell("Filter Name", table.subHeading1, 1,
					        1);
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
						} else if (filterName
						        .equalsIgnoreCase(BrccConstants.SEX)) {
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
						table.addCSCCell(DDLNames.get(j));
						table.addCSCCell("");
					}

					table.addCSCCell("", 1, 4);
				}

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

}
