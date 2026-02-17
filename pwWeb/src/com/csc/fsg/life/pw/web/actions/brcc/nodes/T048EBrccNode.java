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
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.avm.AVManager;

/* Modifications: T0091 */

/**
 * Class T048EBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T048EBrccNode extends MidLevelNode {

	/**
	 * Constructor T048EBrccNode
	 */

	public T048EBrccNode() {
	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

			td1 = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(
			        this.currTblID);
			tableDDL = td1.getDDLName();
		
			tableName = AVManager.getTableName(environment.getId(),
			        td1.getTableName()).trim();

			String className = this.nextTblID;
			linkValues = iBrccUnit.getLinkValues();
			int pos = className.indexOf("/");

			if (pos != -1) {
				String splClass = className.substring(0, pos);
				String stdClass = className.substring(pos + 1);

				String[] splClassValues = iBrccUnit
				        .getFilterParameter(BrccConstants.SPL_CLASS);

				if (splClassValues.length > 0) {
					this.nextTblID = splClass;
				} else {
					this.nextTblID = stdClass;
				}
			}

			ArrayList<String> tblPtrs = getTblPtrs(td1);

			StringBuffer cond = new StringBuffer();
			buildWhereClause(linkValues, cond);

			conn =  DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);

			String selQuery = "SELECT * FROM "+environment.getSchema()+"."+tableName;
			ps = conn.prepareStatement(selQuery + cond.toString());

			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + cond.toString());
			rs = ps.executeQuery();

			Vector<Row> rowVect = td1.hydrateFrom(rs, environment.getId(), false, false);

			if (rowVect.size() == 0)
				successFlag = false;

			ArrayList<String> ptrValues = getTblPtrValues(rowVect, tblPtrs, td1);
			if (ptrValues.isEmpty())
				successFlag = false;

			if (!successFlag) {
				iBrccUnit.setSuccessFlag(false);
				getReport();
			} else {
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

	public boolean buildWhereClause(ArrayList al, StringBuffer whereClause)
	        throws Exception {

		boolean param_2 = false;
		String retStr = "";
		String[] str;
		String faceAmtDDL = null;

		String subsets = "";
		String temp = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}

		subsets = subsets.substring(0, (subsets.length() - 1));
		whereClause.append(" where  TABLE_SUBSET in (" + subsets
		        + ") and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'"
		        + " and (COV_PLAN_CODE= '" + iBrccUnit.getPlanCode()
		        + "' or COV_PLAN_CODE  LIKE ? )");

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
				filterNames.add(filterName.trim());
			}
			if (ddlName != null) {
				DDLNames.add(ddlName.trim());
			}

			str = iBrccUnit.getFilterParameter(filterName.trim());

			if (str != null) {

				if (filterName.trim().equalsIgnoreCase(
				        BrccConstants.FACE_AMOUNT)) {
					faceAmtDDL = ddlName;

				} else if (filterName.trim().equalsIgnoreCase(
				        BrccConstants.POL_EFFECTIVE_DATE)) {
					whereClause.append(" and " + ddlName.trim()
					        + " =(select MAX (" + ddlName.trim() + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td1.getDDLName() + " where " + ddlName.trim()
					        + " <= '" + str[0] + "' and COMPANY_CODE='"
					        + iBrccUnit.getCompanyCode()
					        + "' and (COV_PLAN_CODE= '"
					        + iBrccUnit.getPlanCode()
					        + "' or COV_PLAN_CODE  =? ))");
					param_2 = true;
				} else {

					for (String element : str) {
						temp += "'" + element + "',";
					}

					if (temp.length() > 0) {
						temp = temp.substring(0, (temp.length() - 1));

						whereClause.append(" and (" + ddlName.trim() + " in ("
						        + temp + ") " + " OR " + ddlName + " LIKE ? "
						        + " )");
					}

				}
			}

		}

		retStr = whereClause.toString();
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

		return param_2;
	}

}
