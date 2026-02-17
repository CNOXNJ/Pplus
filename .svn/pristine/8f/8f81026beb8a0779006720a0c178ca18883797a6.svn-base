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
 * Class T037EBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T037EBrccNode extends ZLevelNode {

	/**
	 * Constructor T037EBrccNode
	 */

	public T037EBrccNode() {
		super();
		ageCol = "MAX_INCR_ISSUE_AGE";
		rateCol = "charge or face amount";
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
			if (size == 0) {
				reportAl.add(tableDDL + "(" + tableName + ")" + "," + subset
				        + ",age" + age_hv + "," + rateCol + " missing.");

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

					ageDiff = endAge - maxAgeFromDB;

					if (ageDiff > 0) {
						if ((maxAgeFromDB == 0) || (maxAgeFromDB < startAge)) {
							maxAgeFromDB = startAge - 1;
						}
						for (int ageLoop = maxAgeFromDB + 1; ageLoop <= endAge; ageLoop++) {
							reportAl.add(tableDDL + "(" + tableName + ")" + ","
							        + subset + ",age" + ageLoop + "," + rateCol
							        + " missing.");

						}

					} else {
						successFlag = false;
					}

				} else {
					successFlag = true;

				}

			}
	
		} finally {

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);

		}

	}

}
