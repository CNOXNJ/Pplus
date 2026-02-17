package com.csc.fsg.life.pw.web.avm.avverify;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;

/* Modifications: T0103,V-E190, V-E105, T0091, CCCV-E768 */
// T0103 - IOTokenizer moved to common

public class BusinessRulesData {

	/*
	private static Vector getTableDDLNames(String envId,
			String companyCode, String pp) {

		Vector tableDDLNames = null;
		Iterator iterator = null;

		try {
			tableDDLNames = new Vector();
			
			Hashtable tbD = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
					.getTableDescriptors();

			iterator = tbD.values().iterator();
			String ddlName = null;

			while (iterator.hasNext()) {
				ddlName = ((TableDescriptor) (iterator.next())).getDDLName();
				String prodPrefix = SpecialHandling.getInstance().getProductPrefix(ddlName);
				if (prodPrefix==null || prodPrefix.equals(pp) || prodPrefix.equals("C") ) 
				    tableDDLNames.add(ddlName);
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		}
		return tableDDLNames;
	}
	*/

	public static Set<String> getTableNames(String envId, String companyCode, String pp) {

		Set<String> tableDDLNames = null;
		Iterator<TableDescriptor> iterator = null;

		
			// use sorted set
		tableDDLNames = new TreeSet<String>();
		
		Hashtable<String, TableDescriptor> tbD = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
				.getTableDescriptors();

		iterator = tbD.values().iterator();
		String ddlName = null;

		while (iterator.hasNext()) {
			ddlName = (iterator.next()).getDDLName();
			String prodPrefix = SpecialHandling.getInstance().getProductPrefix(ddlName);
			if (prodPrefix==null || prodPrefix.equals(pp) || prodPrefix.equals("C") ) 
			    tableDDLNames.add(ddlName);
		}
		
		return tableDDLNames;
	}

	/*private static Log _log = PWServerLogManager.getLog(BusinessRulesData.class
			.getPackage().getName());*/

	/* Obsolete: use other methods that do not pull all data into memory at once.
	public static TreeMap getBusinessRulesData(String envId, String company,
			String pp) throws Exception {

		Connection conn = null;
		Vector tableDDLNames = null;
		Statement stmt = null;
		ResultSet rs = null;
		tableDDLNames = getTableDDLNames(envId, company, pp);

		TreeMap busRuleData = new TreeMap();
		DBConnMgr dbConnMgr = null;
		try {
			long stTime = System.currentTimeMillis();
			dbConnMgr = DBConnMgr.getInstance();
			conn = dbConnMgr.getConnection(envId,DBConnMgr.BUSINESS_RULES);
			stmt = conn.createStatement();

			_log.debug("Connection " + conn);
			String schema = EnvironmentManager.getInstance().getEnvironment(envId).getSchema();
			for (int i = 0; i < tableDDLNames.size(); i++) {

				String tableName = ((String) tableDDLNames.get(i)).trim();
				StringBuffer query = new StringBuffer("SELECT * FROM " + schema
						+ "." + tableName + " where COMPANY_CODE = '" + company
						+ "' ");

				if (SpecialHandling.getInstance().isPlanRelatedCombinedTable(
						tableName))
					query.append(" AND PRODUCT_PREFIX = '" + pp + "' ");

				rs = stmt.executeQuery(query.toString());

				ResultSetMetaData rsmd = rs.getMetaData();

				int colCount = rsmd.getColumnCount();

				ArrayList colNames = new ArrayList();
				for (int cc = 1; cc <= colCount; cc++) {
					String columnName = rsmd.getColumnName(cc);
					busRuleData.put(tableName + AVManager.PIPE + columnName,
							new ArrayList());
					colNames.add(columnName);
				}

				int rowCount = 0;
				while (rs.next()) {
					rowCount++;
					for (int m = 0; m < colNames.size(); m++) {
						String columnName = (String) colNames.get(m);
						String value = rs.getString(columnName);

						value = HighValueHandler.convertHVToAsterisk(value,
								envId);

						// if (Utils.startsWithByte(value,
						// Constants.DB2V8_HIGHVALUE_BYTE_FROM_MAINFRAME) ||
						// Utils.startsWithByte(value,
						// Constants.QUESTIONMARK_BYTE_FROM_MAINFRAME) ||
						// Utils.startsWithByte(value,
						// Constants.HIGHVALUE_BYTE_FROM_MAINFRAME ) )
						// {
						// value = Utils.buildString(value.length(),'*');
						// }

						ArrayList list = (ArrayList) busRuleData.get(tableName
								+ AVManager.PIPE + columnName);
						if (!list.contains(value))
							list.add(value);
						busRuleData.put(
								tableName + AVManager.PIPE + columnName, list);
					}
				}

				Utils.closeResultSet(rs);

			}

			_log.debug("Business Rule Data retrieved!!! in "
					+ ((System.currentTimeMillis() - stTime) / 60000)
					+ " minutes");

		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		} finally {
			Utils.closeStatement(stmt);
			dbConnMgr.releaseConnection(conn);
		}
		return busRuleData;
	}
	*/
	
	/*
	 * Get distinct values for each column in a table.
	 * Provide user feedback for long result set loops.
	 */
	public static Map<String, TreeSet<String>> getTableData(String envId, String company,
			String pp, String tableName, IResponse out) throws Exception {

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		Map<String, TreeSet<String>> tableData = new TreeMap<String, TreeSet<String>>();
		DBConnMgr dbConnMgr = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			conn = dbConnMgr.getConnection(envId,DBConnMgr.BUSINESS_RULES);
			stmt = conn.createStatement();

			String schema = EnvironmentManager.getInstance().getEnvironment(envId).getSchema();
			
			StringBuffer query = new StringBuffer("SELECT * FROM " + schema
					+ "." + tableName + " where COMPANY_CODE = '" + company
					+ "' ");

			if (SpecialHandling.getInstance().isPlanRelatedCombinedTable(
					tableName))
				query.append(" AND PRODUCT_PREFIX = '" + pp + "' ");

			rs = stmt.executeQuery(query.toString());

			ResultSetMetaData rsmd = rs.getMetaData();

			int colCount = rsmd.getColumnCount();

			ArrayList<String> colNames = new ArrayList<String>();
			for (int cc = 1; cc <= colCount; cc++) {
				String columnName = rsmd.getColumnName(cc);
				tableData.put(columnName, new TreeSet<String>());
				colNames.add(columnName);
			}

			int rowCount = 0;
			while (rs.next()) {
				rowCount++;
				if ( (rowCount % 5000) == 0 ) {
					out.println("*",true);
					if ( (rowCount % 200000) == 0 )
						out.println("<BR>",true);
				}
				for (int m = 0; m < colNames.size(); m++) {
					String columnName = colNames.get(m);
					String value = rs.getString(columnName);

					value = HighValueHandler.convertHVToAsterisk(value,
							envId);

					Set<String> set = tableData.get(columnName);
					set.add(value);
				}
			}

			
		
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			dbConnMgr.releaseConnection(conn);
		}
		return tableData;
	}


	/*
	 * Get distinct values for specified columns in a table.
	 * Provide user feedback for long result set loops.
	 */
	public static Map<String, TreeSet<String>> getTableAVData(String envId, String company,
			String pp, String tableName, Map<String, Hashtable<String, String>> avColumns, IResponse out) throws Exception {

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		Map<String, TreeSet<String>> tableData = new TreeMap<String, TreeSet<String>>();
		DBConnMgr dbConnMgr = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			conn = dbConnMgr.getConnection(envId,DBConnMgr.BUSINESS_RULES);
			stmt = conn.createStatement();

			String schema = EnvironmentManager.getInstance().getEnvironment(envId).getSchema();
			rs = getData(stmt, company, schema, tableName, pp);

			Iterator<String> itColumns = avColumns.keySet().iterator();
			while ( itColumns.hasNext() ) {
				tableData.put(itColumns.next(), new TreeSet<String>());
			}

			int rowCount = 0;
			
			rowCount = setDataToMap(rowCount, rs, avColumns, tableData, envId, out);
			
			if(EnvironmentManager.getInstance().getEnvironment(envId).isCompDesigner())
				if(rowCount == 0){
					rs = getData(stmt, Constants.MASTER_COMPANY_CODE, schema, tableName, pp);
					rowCount = setDataToMap(rowCount, rs, avColumns, tableData, envId, out);
				}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			dbConnMgr.releaseConnection(conn);
		}
		return tableData;
	}

	private static int setDataToMap(int rowCount, ResultSet rs,
			Map<String, Hashtable<String, String>> avColumns, Map<String, TreeSet<String>> tableData, String envId, IResponse out) throws SQLException {
		
			while (rs.next()) {
				rowCount++;
				if ( (rowCount % 5000) == 0 ) {
					out.println("*", true);
					if ( (rowCount % 200000) == 0 )
						out.println("<BR>", true);
				}
				Iterator<String> itCol = avColumns.keySet().iterator();
				while ( itCol.hasNext() ) {
					String columnName = itCol.next();
					String value = rs.getString(columnName);

					value = HighValueHandler.convertHVToAsterisk(value,
							envId);

					Set<String> set = tableData.get(columnName);
					set.add(value);
				}
			}
		return rowCount;
	}

	private static ResultSet getData(Statement stmt, String company,
			String schema, String tableName, String pp) throws SQLException {
		StringBuffer query = new StringBuffer("SELECT * FROM " + schema
				+ "." + tableName + " where COMPANY_CODE = '" + company
				+ "' ");
			
		if (SpecialHandling.getInstance().isPlanRelatedCombinedTable(
				tableName))
			query.append(" AND PRODUCT_PREFIX = '" + pp + "' ");
	
		return stmt.executeQuery(query.toString());
	}

	/*
	 * Get values for specified column in a table that are not in allowable values.
	 * TODO: handle high values.
	 */
	public static Set<String> getBadColumnData(String envId, String company,
			String pp, String tableName, String columnName, Hashtable av) throws Exception {

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		Set<String> columnData = new TreeSet<String>();
		DBConnMgr dbConnMgr = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			conn = dbConnMgr.getConnection(envId,DBConnMgr.BUSINESS_RULES);
			stmt = conn.createStatement();

			String schema = EnvironmentManager.getInstance().getEnvironment(envId).getSchema();
			StringBuffer query = new StringBuffer("SELECT " + columnName
					+ " FROM " + schema	+ "." + tableName
					+ " where COMPANY_CODE = '" + company + "' ");

			if (SpecialHandling.getInstance().isPlanRelatedCombinedTable(tableName))
				query.append(" AND PRODUCT_PREFIX = '" + pp + "' ");

			if ( av.keySet().contains(AVManager.MIN_VALUES) ) {
				String sMin = (String) av.get(AVManager.MIN_VALUES);
				IOTokenizer minTokenizer = new IOTokenizer(sMin, AVManager.PIPE);
				String sMax = (String) av.get(AVManager.MAX_VALUES);
				IOTokenizer maxTokenizer = new IOTokenizer(sMax, AVManager.PIPE);

				ArrayList<String> minValues = new ArrayList<String>();
				ArrayList<String> maxValues = new ArrayList<String>();

				while (minTokenizer.hasMoreTokens()) {
					String minToken = minTokenizer.nextToken();
					String maxToken = maxTokenizer.nextToken();
					if (minToken.trim().length() > 0) {
						minValues.add(minToken);
						maxValues.add(maxToken);
					}
				}

				if (!minValues.isEmpty() && !maxValues.isEmpty()) {
					query.append(" AND (");
					for (int k = 0; k < minValues.size(); k++) {
						double minValue = Double.parseDouble(minValues.get(k)
						        .toString());
						double maxValue = Double.parseDouble(maxValues.get(k)
						        .toString());

						query.append(" ((" + columnName + " >= " + minValues.get(k).toString() + ")");
						query.append(" AND (" + columnName + " <= " + maxValues.get(k).toString() + "))");
						if ( k < (minValues.size()-1) )
							query.append(" OR ");
					}
					query.append(")");
				}
			} else {
				query.append(" AND " + columnName + " NOT IN (");
				Iterator itav = av.entrySet().iterator();
				while ( itav.hasNext() ) {
					Map.Entry entry = (Map.Entry) itav.next();
					query.append(" '" + entry.getKey() + "'");
					if ( itav.hasNext() )
						query.append(",");
				}
				query.append(")");
			}

			rs = stmt.executeQuery(query.toString());

			while (rs.next()) {
				String value = rs.getString(1);
				value = HighValueHandler.convertHVToAsterisk(value,	envId);
				columnData.add(value);
			}


		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			dbConnMgr.releaseConnection(conn);
		}
		return columnData;
	}

	/*
	 * Get distinct values for specified column in a table.
	 */
	public static Set<String> getColumnData(String envId, String company,
			String pp, String tableName, String columnName) throws Exception {

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		Set<String> columnData = new TreeSet<String>();
		DBConnMgr dbConnMgr = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			conn = dbConnMgr.getConnection(envId,DBConnMgr.BUSINESS_RULES);
			stmt = conn.createStatement();

			String schema = EnvironmentManager.getInstance().getEnvironment(envId).getSchema();
			StringBuffer query = new StringBuffer("SELECT " + columnName
					+ " FROM " + schema	+ "." + tableName
					+ " where COMPANY_CODE = '" + company + "' ");

			if (SpecialHandling.getInstance().isPlanRelatedCombinedTable(tableName))
				query.append(" AND PRODUCT_PREFIX = '" + pp + "' ");

			rs = stmt.executeQuery(query.toString());

			while (rs.next()) {
				String value = rs.getString(1);
				value = HighValueHandler.convertHVToAsterisk(value,	envId);
				columnData.add(value);
			}


		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			dbConnMgr.releaseConnection(conn);
		}
		return columnData;
	}

	// public static void main(String s[])
	// {
	// try{
	// //BusinessRulesData.getBusinessRulesData();
	// }catch (Exception e) {
	// e.printStackTrace();
	// }
	//		
	// }
}
