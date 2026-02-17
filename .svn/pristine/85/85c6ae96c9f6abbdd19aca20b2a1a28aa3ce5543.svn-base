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

/* Modifications: T0091, CCCV-E768 */

/**
 * Class T066XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T066XBrccNode extends ZLevelNode {

	/**
	 * Constructor T066XBrccNode
	 */

	public T066XBrccNode() {

		super();
		super.ageCol = "MAX_AGE";
		super.durCol = "MAX_DURATION";
		super.face_amt_hv = "99999999";
		super.rateCol = "cash value/thousand";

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
		        + "' and" + " PRODUCT_PREFIX = '"
		        + iBrccUnit.getProductPrefix() + "' and" + " TABLE_SUBSET = '"
		        + subset + "'");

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
						        + ") " + " OR " + ddlName + " LIKE ? " + ")");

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

		String faceAmt = iBrccUnit.getPolFaceAmt();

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

		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			for (int i = startDur; i <= endDur; i++) {

				String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
				        + "." + td.getDDLName() + " " + whereClauseStr + " and "
				        + durCol + " >= " + i + " and " + ageCol + " = " + age
				        + " and " + faceAmtDDL + " = " + face_amt_hv;
				stmt = conn.prepareStatement(query);
				BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
				rs = stmt.executeQuery();

				rs.next();
				int size = rs.getInt(1);

				Utils.closeResultSet(rs);
				Utils.closePreparedStatement(stmt);
				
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
						query = "Select MAX(" + durCol + ") from "
						        + iBrccUnit.getEnvironment() .getSchema()+ "."
						        + td.getDDLName() + " " + whereClauseStr + " and "
						        + durCol + " >= " + i + " and " + ageCol + " = "
						        + age + " and " + faceAmtDDL + " >= "
						        + iBrccUnit.getPolFaceAmt();
						stmt = conn.prepareStatement(query);
						BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
						rs = stmt.executeQuery();

						rs.next();
						int maxDurForFaceAmt = rs.getInt(1);

						int durDiff = maxDurForFaceAmt - endDur;

						if (durDiff > 0) {
							// report that for maxDurForFaceAmt upto endDur
							// age - du rmissing
							if (maxDurForFaceAmt == 0) {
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
						Utils.closePreparedStatement(stmt);
					}
				} 

			}
		} finally  {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
		}

	}

}
