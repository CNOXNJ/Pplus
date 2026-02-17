package com.csc.fsg.life.tools.database;

import java.io.*;
import java.sql.*;
import java.util.*;

import com.csc.fsg.life.tools.daogen.exception.*;
import com.csc.fsg.life.tools.database.model.*;


public class TableMetaData {

	public TableMetaData() {
	}

	public static ResultSetMetaData getColumnMetaData(String connSchema,
													  String tableName, 
													  Connection conn,
													  String dataBaseSchema)
		throws SQLException, IOException 
	{
		ResultSetMetaData metaData = null;
		String sql = "select * from " +connSchema + "."+ tableName + " where 1 = 0";
		Statement stmt = conn.createStatement();
		ResultSet rs = stmt.executeQuery(sql);
		metaData = rs.getMetaData();
		return metaData;
	}

	public static List<String> getPrimaryKeys(String connSchema, String tableName, Connection conn)
			throws SQLException, SrcGenBaseException, IOException {
		DatabaseMetaData dbmd = conn.getMetaData();
		String pkeys = "";
		try {
			ResultSet rs = dbmd.getPrimaryKeys(null, connSchema, tableName);
			List<String> primaryKeys = new ArrayList<String>();
			int i = 4; // Fourth string is column name.
			while (rs.next()) {
				// Used index to work around bug in IBM DB2 8.1.6
				String nextCol = rs.getString(i);
				// String nextCol = rs.getString("COLUMN_NAME");
				pkeys += nextCol;
				pkeys += ", ";
				primaryKeys.add(nextCol);
			}
			return primaryKeys;
		} catch (SQLException e) {
			System.out.println("Exception getting primary keys for table: " + connSchema + "."
					+ tableName + " ... primary keys successful: " + pkeys);
			throw e;
		}
	}

	public static List<ColumnData> createColumnDataList(TableDescriptor td, 
											ResultSetMetaData columnMetaData,
											DataModelSqlMapGeneratorProp props)
		throws Exception
	{
		String tableName = td.getName();
		List<ColumnData> list = new ArrayList<ColumnData>();
		int colCount = columnMetaData.getColumnCount();
		for (int i = 1; i <= colCount; i++)
		{
			String colName = columnMetaData.getColumnName(i);
			String colType = columnMetaData.getColumnTypeName(i);
			int type = columnMetaData.getColumnType(i);
			int scale = columnMetaData.getScale(i);
			int dataModelColumnSize = columnMetaData.getColumnDisplaySize(i);
			int precision = columnMetaData.getPrecision(i);

			// Force to DOUBLE if there is scale.
			if ((scale != 0) && (type == java.sql.Types.NUMERIC))
				colType = "Double";

			// Force to Integer if no scale
			if ((scale == 0) && (type == java.sql.Types.DECIMAL))
			{
				if (precision > 9)
				{
					colType = "LONG";
				}
				else
				{
					colType = "INTEGER";
				}
			}

			// Fix type to be sure it is just CHAR
			String colTypeUpper = colType.toUpperCase();
			if (colTypeUpper.startsWith("CHAR"))
				colType = "CHAR";

			// Get any meta-data supplied by the user.
			ColumnDescriptor cd = td.getColumnDescriptor(colName);
			
			ColumnData dataModel = new ColumnData(colName, colType, cd, props);
			//if (colType.equalsIgnoreCase("CHAR"))
			dataModel.setModelColumnSize(dataModelColumnSize);

			dataModel.setPrecision(precision);
			dataModel.setScale(scale);

			if (columnMetaData.isNullable(i) == ResultSetMetaData.columnNullable) {
				dataModel.setNullable(true);
			} else {
				dataModel.setNullable(false);
			}

			list.add(dataModel);
		}
		return list;
	}

	private static int countChar(String str, char c) {
		int result = 0;
		int len = str.length();
		for (int i = 0; i < len; i++) {
			char sc = str.charAt(i);
			if (c == sc)
				result++;
		}
		return result;
	}

	public static void main(String[] args) {
		TableMetaData dbAccess1 = new TableMetaData();
	}
}
