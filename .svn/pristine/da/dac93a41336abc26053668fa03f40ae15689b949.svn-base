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

/* Modifications: T0091 */

/**
 * Class T049XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T049XBrccNode extends MidLevelNode {

	private TableDescriptor td = null;

	/**
	 * Constructor T049XBrccNode
	 */

	public T049XBrccNode() {

		super();

	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		td = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(
		        this.currTblID);
		ArrayList linkValues = iBrccUnit.getLinkValues();
		Vector<Row> t49Rows = getT49Rows(linkValues);
		HashMap<String, String> tableTypes = checkTableTypes(t49Rows);
		ArrayList sendTo49X1 = new ArrayList();
		sendTo49X1.add(tableTypes);
		iBrccUnit.pushLinkValuesToNext(sendTo49X1);
	}

	private Vector<Row> getT49Rows(ArrayList linkValues) throws Exception {

		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;
		Vector<Row> rowVect = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

			String subsets = "";

			for (int i = 0; i < linkValues.size(); i++) {
				subsets += "'" + linkValues.get(i) + "',";
			}
			if (subsets.length() > 0) {
				subsets = subsets.substring(0, (subsets.length() - 1));
			}

			String cond = "where TABLE_SUBSET in (" + subsets + ")"
			        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'";

	
			String selQuery = "Select * from "+environment.getSchema()+"."+tableName;

			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			ps = conn.prepareStatement(selQuery + cond);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + cond);
			rs = ps.executeQuery();

			rowVect = td1.hydrateFrom(rs, environment.getId(), false, false);

		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
		return rowVect;

	}

	private HashMap<String, String> checkTableTypes(Vector<Row> t49Rows) throws Exception {

		ColumnDescriptor scDesc;
		java.lang.reflect.Method getMethod;
		String tableSubset = "";
		String tableType = "";
		String selectPeriod = "";
		HashMap<String, String> subsets = new HashMap<String, String>();

		for (int i = 0; i < t49Rows.size(); i++) {
			Object[] args = new Object[0];
			Hashtable<String, ColumnDescriptor> ht = td.getColumnDescriptorsTable();

			scDesc = ht.get("TABLE_TYPE");
			getMethod = scDesc.getGetterMethod();
			tableType = getMethod.invoke(t49Rows.elementAt(i), args).toString();

			scDesc = ht.get("SELECT_PERIOD");
			getMethod = scDesc.getGetterMethod();
			selectPeriod = getMethod.invoke(t49Rows.elementAt(i), args)
			        .toString();

			scDesc = ht.get("TABLE_SUBSET");
			getMethod = scDesc.getGetterMethod();
			tableSubset = getMethod.invoke(t49Rows.elementAt(i), args)
			        .toString();

			String tabType = "";

			if (tableType.equals(BrccConstants.AGGREGATE)) {
				tabType = BrccConstants.AGGREGATE;
			} else if (tableType.equals(BrccConstants.SELECT_ULT)) {
				tabType = selectPeriod;
			}

			if (!subsets.containsKey(tableSubset)) {
				subsets.put(tableSubset, tabType);
			}
		}

		return subsets;
	}

}
