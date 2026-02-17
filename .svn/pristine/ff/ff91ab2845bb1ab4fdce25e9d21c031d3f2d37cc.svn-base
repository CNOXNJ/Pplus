/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.common.util.*;

/* Modifications: T0091 */

/**
 * Class TT74TBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TT74TBrccNode extends MidLevelNode {

	/**
	 * Constructor TT74TBrccNode
	 */

	public TT74TBrccNode() {

		super();
		specialHandling = true;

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
		String retStr = "";
		String[] str;
		String faceAmtDDL = null;
		String subsets = "";
		String temp = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}

		subsets = subsets.substring(0, (subsets.length() - 1));
		whereClause.append(" where TABLE_SUBSET in (" + subsets + ")"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'");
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
					whereClause.append(" and " + ddlName + " =(select MAX ("
					        + ddlName + ") from " + iBrccUnit.getEnvironment().getSchema()
					        + "." + td1.getDDLName() + " where " + ddlName
					        + " <= '" + str[0] + "' and COMPANY_CODE='"
					        + iBrccUnit.getCompanyCode()
					        + "' and TABLE_SUBSET in(" + subsets + "))");
				} else if (!(filterName.equalsIgnoreCase(BrccConstants.AGE)
				        || filterName.equalsIgnoreCase(BrccConstants.DURATION) || filterName
				        .equalsIgnoreCase(BrccConstants.FACE_AMOUNT))) {

					for (String element : str) {
						temp += "'" + element + "',";
					}

					if (temp.length() > 0) {
						temp = temp.substring(0, (temp.length() - 1));

						whereClause.append(" and (" + ddlName + " in (" + temp
						        + ") " + " OR " + ddlName + " LIKE ? " + " )");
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

		retStr = whereClause.toString();
		return retStr;

	}

}
