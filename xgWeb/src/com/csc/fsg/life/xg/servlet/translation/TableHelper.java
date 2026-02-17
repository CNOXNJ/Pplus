package com.csc.fsg.life.xg.servlet.translation;

import java.sql.*;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.tablemodels.IXgRow;
import com.csc.fsg.life.xg.tablemodels.translation.*;

/**
 * @author mchintal
 */

public class TableHelper {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	protected EnvironmentBean env = null;
	private Connection conn = null;
	protected String envKey;

	public TableHelper(String envKey) {
		this.envKey = envKey;
	}

	protected Connection getConnection() throws SQLException {

		env = EnvironmentFactory.getEnvironment(envKey);
		javax.sql.DataSource ds = env.getJndiDataSource();
		return conn = ds.getConnection();
	}

	public TranslationTableModel getTableModel(String tableName)
			throws Exception {

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			conn = getConnection();
			stmt = conn.createStatement();
			rs = stmt.executeQuery("Select * from " + env.getDbSchema() + "."
					+ tableName);
			TranslationTableModel tableModel = getTableModel(rs);
			tableModel.setTableName(tableName);
			return tableModel;

		} catch (Exception e) {
			log.error("", e);
			
		} finally {
			if (rs != null)
				rs.close();
			if (stmt != null)
				stmt.close();
			ConnUtils.releaseConnection(conn);
		}
		return new TranslationTableModel(new Vector<IXgRow>(),
				new Hashtable<String, Integer>());

	}

	protected TranslationTableModel getTableModel(ResultSet rs)
			throws SQLException {

		Vector<IXgRow> dataRows = new Vector<IXgRow>();
		Map<String, Integer> columnInfo = new Hashtable<String, Integer>(5);

		if (rs != null) {

			ResultSetMetaData rsmd = rs.getMetaData();

			int columnType;
			int columnCount = rsmd.getColumnCount();
			String[] columnNames = new String[columnCount];

			for (int i = 0; i < columnCount; i++) {
				columnNames[i] = rsmd.getColumnName(i + 1);
				columnType = rsmd.getColumnType(i + 1);
				columnInfo.put(columnNames[i], Integer.valueOf(columnType));
			}

			DataRow dataRow = null;

			while (rs.next()) {
				dataRow = new DataRow(columnNames);

				for (int i = 0; i < columnCount; i++)
					dataRow.setInitialValue(rs.getString(i + 1), i);

				dataRows.add(dataRow);
			}

			if (dataRows.isEmpty()) {
				for (int i = 0; i < 10; i++)
					dataRows.add(new DataRow(columnNames));
			}
		}

		TranslationTableModel tableModel = new TranslationTableModel(dataRows,
				columnInfo);
		return tableModel;
	}

	protected Hashtable<String, List<String>> getTranslationTables()
			throws SQLException {
		Connection connection = null;
		Statement stmt = null;
		ResultSet rs = null;

		Hashtable<String, List<String>> tables = new Hashtable<String, List<String>>();

		try {
			connection = getConnection();
			stmt = connection.createStatement();
			rs = stmt.executeQuery("SELECT DISTINCT TABLE_NAME,FUNCTION_NAME from "
					+ env.getDbSchema() + "." + "TRSLTABSNAMES");

			String table = null;
			String function = null;

			if (rs != null) {
				while (rs.next()) {
					table = rs.getString(1);
					function = rs.getString(2);

					if (tables.containsKey(table)) {
						List<String> al = tables.get(table);
						if (!al.contains(function)) {
							al.add(function);
						}

					} else {
						List<String> al = new ArrayList<String>();
						al.add(function);
						tables.put(table, al);
					}
				}
			}
		} catch (Exception e) {
			log.error("", e);
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closeStatement(stmt);
			ConnUtils.releaseConnection(conn);
		}
		return tables;
	}

	public List<String> getTranslationTableNames() {
		return null;
	}
}
