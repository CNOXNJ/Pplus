package com.csc.fsg.life.pw.web.utils;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.avm.FieldMetaData;

/* Modifications: T0091 */

public class TableDescriptorGenerator {

	private int numberOfColumns;

	private Connection con;

	private DatabaseMetaData dbm;

	private String schemaName;

	private String tableName;

	private ArrayList<String> primaryKeyList;

	private ArrayList<ColumnInfo> columns;

	private HashMap<String, Integer> columnDataTypes = null;

	private DataNameReader dnr = null;

	public TableDescriptorGenerator() throws ClassNotFoundException, SQLException {
		initConnection();
	}

	private void initConnection() throws ClassNotFoundException, SQLException {
		Class.forName(RowDescUtils.BR_DRIVER);
		con = DriverManager.getConnection(RowDescUtils.BR_URL,
				RowDescUtils.BR_USER, RowDescUtils.BR_PASSWORD);
		System.out.println("Connection Opened.");
		schemaName = RowDescUtils.BR_SCHEMA.toUpperCase();
		dbm = con.getMetaData();
	}

	public void drive(String tableName) throws Exception {
		init();
		this.tableName = tableName;
		this.loadColumnInfo();
		this.loadPrimaryKeys();
		this.genTableDescp();
		this.genTableRowDescp();
	}

	private void init() {
		numberOfColumns = 0;
		tableName = null;
		if (columns != null)
			columns.clear();
		else
			columns = new ArrayList<ColumnInfo>();
		if (primaryKeyList != null)
			primaryKeyList.clear();
		else
			primaryKeyList = new ArrayList<String>();
		if (columnDataTypes != null)
			columnDataTypes.clear();
		else
			columnDataTypes = new HashMap<String, Integer>();
	}

	private void loadColumnInfo() {
		ResultSet rs = null;
		try {
			if (schemaName.indexOf(".") != -1)
				schemaName = schemaName.substring(schemaName.indexOf(".") + 1);
			rs = dbm.getColumns(null, schemaName, tableName, null);
			while (rs.next()) {
				ColumnInfo colInfo = getColumnInfo(rs);
				columns.add(colInfo);
			}
			numberOfColumns = columns.size();
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
		}
	}

	private ColumnInfo getColumnInfo(ResultSet rs) throws SQLException {
		ColumnInfo columnInfo = new ColumnInfo();
//		columnInfo.setColumnName(rs.getString("COLUMN_NAME"));
//		columnInfo.setDataType(rs.getShort("DATA_TYPE"));
//		columnInfo.setTypeName(rs.getString("TYPE_NAME"));
//		columnInfo.setColumnSize(rs.getInt("COLUMN_SIZE"));
//		columnInfo.setDecimalDigits(rs.getShort("DECIMAL_DIGITS"));
		columnInfo.setColumnName( rs.getString( 4 ) );
		columnInfo.setDataType( rs.getShort( 5 ) );
		columnInfo.setColumnSize( rs.getInt( 7 ) );
		columnInfo.setDecimalDigits( rs.getShort( 9 ) );
		return columnInfo;
	}

	private void loadPrimaryKeys() throws Exception {
      // this revision should work for either case.  it is known to work with non-PK
      // CD tables
		// ResultSet pkeylist = dbm.getPrimaryKeys(null, schemaName, tableName);
		ResultSet pkeylist = dbm.getBestRowIdentifier(null, schemaName, tableName, 0, false);

		String primaryKey = "";
		if (pkeylist != null) {
			while (pkeylist.next()) {
				// primaryKey = pkeylist.getString(4);   use this if running getPrimaryKeys
				primaryKey = pkeylist.getString(2);
				if (primaryKey != null) {
					primaryKeyList.add(primaryKey);
				}
			}
		}
	}

	private void genTableDescp() throws Exception {
		columnDataTypes.clear();
		RowDescWriter descOut = new RowDescWriter(tableName + "Descriptor.java");

		descOut.write(RowDescUtils.DESCLAIMER);
		descOut.write("/*------------Starting  " + tableName + "*/");
		descOut.write("package com.csc.fsg.life.pw.web.io.descriptor."+RowDescUtils.PRODUCT_SYSTEM.toLowerCase()+";");
		descOut.write("");
		descOut.write("import com.csc.fsg.life.pw.web.io.*;");
		descOut.write("");
		descOut.write("public class " + tableName
				+ "Descriptor extends TableDescriptor{");
		descOut.write("");
		String pagingSql = getPagingSql();
		descOut.write("\tprivate static final String pagingSql = \""
				+ pagingSql + "\";");
		descOut.write("");
		descOut.write("\tpublic void initialize() {");
		if (tableName.equals("T000X")) {
			descOut.write("\t\tsetRowClass(PlanRow.class);");
		} else {
			descOut.write("\t\tsetRowClass(" + tableName + "Row.class);");
		}
		// descOut.write( "\t\tsetRowClass(" + tableName + "Row.class);" );
		descOut.write("\t\tsetTableName(\"" + tableName + "\");");
		if (tableName.length() < 4) {
			throw new Exception("Table DDLName invalid");
		}
		descOut.write("\t\tsetTableId(\""
				+ tableName.substring(tableName.length() - 4, tableName
						.length() - 1) + "\");");
		descOut.write("\t\tsuper.initialize();");
		descOut.write("\t}");
		String xCap = null;
		String x = null;
		descOut.write("");
		descOut.write("\tpublic void initializeColumnDescriptors() {");
		descOut.write("\t\tsuper.initializeColumnDescriptors();");
		int _dataType = -1;
		int _columnSize = -1;
		int _decimalDigits = -1;
		String colName = null;

		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			colName = colInfo.getColumnName();

			x = colName.toLowerCase();
			//if (colInfo != null) {
				_dataType = colInfo.getDataType();
				columnDataTypes.put(colName, new Integer(_dataType));
				if (_dataType == 5) {
					// for SMALLINT fields DB2 expects s9(4)
					_columnSize = colInfo.getColumnSize();
				} else {
					_columnSize = colInfo.getColumnSize();
				}
				_decimalDigits = colInfo.getDecimalDigits();
			//}
			if ((_dataType == -1) || (_columnSize == -1)
					|| (_decimalDigits == -1)) {
				System.out.println("TableDescriptor is wrong for " + tableName);
			}
			/*
			 * if (columns.getColumnTypeName(i).equalsIgnoreCase("Decimal")) {
			 * xDataType = "Decimal"; }
			 */
			xCap = replaceWithFirstCap(x, true);
			boolean isKeyField = isPrimaryKey(colName.toLowerCase());
			FieldMetaData metaData = dnr.getMetaData(tableName, colName,
					_dataType, _columnSize, _decimalDigits, i, isKeyField);

			descOut
					.write("\t\taddColumnDescriptor(new\tColumnDescriptor\t(this,"
							+ "\"get"
							+ xCap
							+ "\","
							+ "\"set"
							+ xCap
							+ "\","
							+ "\"" + metaData + "\"" + "));");
		}

		descOut.write("\t}");
		descOut.write("");

		descOut
				.write("\tpublic String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {");

		descOut.write("\t\tString pagingWhere = null;");
		descOut.write("\t\tString order = null;");

		descOut.write("\t\t if (isNext) {\t\t");

		descOut.write("\t\t\t\t if (isSubsetMode) ");
		descOut.write("\t\t\t\t\t if (locator) ");
		descOut.write("\t\t\t\t\t\tpagingWhere = \""
				+ getPagingWhere(true, true, true) + "\";");
		descOut.write("\t\t\t\t\telse ");
		descOut.write("\t\t\t\t\t\tpagingWhere = \""
				+ getPagingWhere(true, true, false) + "\";");

		descOut.write("\t\t\t\telse ");
		descOut.write("\t\t\t\t\t if (locator) ");
		descOut.write("\t\t\t\t\t\tpagingWhere = \""
				+ getPagingWhere(true, false, true) + "\";");
		descOut.write("\t\t\t\t\telse ");
		descOut.write("\t\t\t\t\t\tpagingWhere = \""
				+ getPagingWhere(true, false, false) + "\";");

		descOut.write("\t\t order = \"" + getOrderByClause(true) + "\"; ");
		descOut.write("\t\t}");

		descOut.write("\t\telse {\t\t");

		descOut.write("\t\t\t\t if (isSubsetMode) ");
		descOut.write("\t\t\t\t\tpagingWhere = \""
				+ getPagingWhere(false, true, false) + "\";");
		descOut.write("\t\t\t\telse ");
		descOut.write("\t\t\t\t\tpagingWhere = \""
				+ getPagingWhere(false, false, false) + "\";");

		descOut.write("\t\t order = \"" + getOrderByClause(false) + "\";");
		descOut.write("\t\t}");

		descOut
				.write("\t\treturn new String ( pagingSql+schemaName+pagingWhere+order);");

		descOut.write("\t}");
		descOut.write(addPrepareInsertStmt());

		descOut.write("\t");
		descOut.write(addPrepareUpdateStmt());

		descOut.write("\t");
		descOut.write(addPrepareDeleteStmt());

		descOut.write("}");

		descOut.write("/*------------End  " + tableName
				+ "TableDescp.java-----------*/");
		descOut.closeWriter();
	}



	private String getPagingSql() throws Exception {
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT ");
	

		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			sb.append(colInfo.getColumnName());

			if (i != (numberOfColumns - 1)) {
				sb.append(",");
			}
			sb.append("  ");
		}
		sb.append(" FROM ");
		return new String(sb);
	}

	private String addPrepareInsertStmt() throws Exception {
		StringBuffer sb = new StringBuffer();
		sb.append("\tpublic String prepareInsertStmt(String schemaName) {\n");
		sb.append("\t\tStringBuffer sb = new StringBuffer();\n");
		sb.append("\t\tsb.append(\"INSERT INTO \").append(schemaName);\n");

		sb.append("\t\tsb.append(\".").append(tableName).append(" ( \");\n");

		sb.append("\t\tsb.append(\"");

		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			sb.append(colInfo.getColumnName());

			if (i != (numberOfColumns - 1)) {
				sb.append(",");
			}
			sb.append(" ");
		}
		sb.append(")\");\n\t\tsb.append(\" VALUES (");
		for (int i = 0; i < numberOfColumns; i++) {
			sb.append("?");

			if (i != (numberOfColumns - 1)) {
				sb.append(",");
			}
			sb.append(" ");
		}
		sb.append(")\");\n\t\treturn sb.toString();\n\t}\n");
		return new String(sb);
	}

	private String addPrepareUpdateStmt() throws Exception {
		StringBuffer sb = new StringBuffer();
		sb.append("\tpublic String prepareUpdateStmt(String schemaName) {\n");
		sb.append("\t\tStringBuffer sb = new StringBuffer();\n");
		sb.append("\t\tsb.append(\"UPDATE \").append(schemaName);\n");

		sb.append("\t\tsb.append(\".").append(tableName).append(" \");\n");

		sb.append("\t\tsb.append(\" SET ");

		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			sb.append(colInfo.getColumnName());

			if (i != (numberOfColumns - 1)) {
				sb.append(" = ?, ");
			} else
				sb.append(" = ? ");
		}
		sb.append("\");\n\t\tsb.append(\" WHERE ");

		StringBuffer whereClause = new StringBuffer();
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			String columnName = colInfo.getColumnName();
			if (!isPrimaryKey(columnName))
				continue;
			if (whereClause.toString().trim().length() > 0)
				whereClause.append(" AND ");

			whereClause.append(columnName + " = ? ");
		}

		sb.append(whereClause.toString());
		sb.append("\");\n\t\treturn sb.toString();\n\t}\n");
		return new String(sb);
	}

	private String addPrepareDeleteStmt() throws Exception {
		StringBuffer sb = new StringBuffer();
		sb.append("\tpublic String prepareDeleteStmt(String schemaName) {\n");
		sb.append("\t\tStringBuffer sb = new StringBuffer();\n");
		sb.append("\t\tsb.append(\"DELETE FROM \").append(schemaName);\n");
		sb.append("\t\tsb.append(\".").append(tableName).append(" \");\n");
		sb.append("\t\tsb.append(\" WHERE ");

		StringBuffer whereClause = new StringBuffer();
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			String columnName = colInfo.getColumnName();

			if (!isPrimaryKey(columnName))
				continue;

			if (whereClause.toString().trim().length() > 0)
				whereClause.append(" AND ");

			whereClause.append(columnName + " = ? ");
		}

		sb.append(whereClause.toString());
		sb.append("\");\n\t\treturn sb.toString();\n\t}\n");
		return new String(sb);
	}

	private String getPagingWhere(boolean next, boolean subsetMode,
			boolean locator) {
//		StringBuffer sb = new StringBuffer();
//
//		sb.append(".").append(tableName);
//		sb.append(" WHERE ( COMPANY_CODE = ? )");
//
//		if (subsetMode) {
//			if (hasTableSubsetCol)
//				sb.append(" AND ( TABLE_SUBSET = ? )");
//
//			if (hasProductPrefixCol)
//				sb.append(" AND ( PRODUCT_PREFIX = ? )");
//		}
//
//		sb.append(" AND ( ");
//
//		boolean concat = false;
//		for (int i = 0; i < numberOfColumns; i++) {
//			ColumnInfo colInfo = columns.get(i);
//			String columnName = colInfo.getColumnName();
//
//			if (!isPrimaryKey(columnName))
//				continue;
//
//			if (concat)
//				sb.append(" CONCAT ");
//
//			int dType = columnDataTypes.get(columnName).intValue();
//
//			if (dType == 3 || dType == 5 || dType == 91) {
//				sb.append(" CHAR(");
//				sb.append(columnName);
//				sb.append(") ");
//				concat = true;
//			} else {
//				sb.append(" ");
//				sb.append(columnName);
//				concat = true;
//			}
//		}
//
//		if (next) {
//			if (locator)
//				sb.append(" >= ? ");
//			else
//				sb.append(" > ? ");
//		} else {
//			sb.append(" < ? ");
//		}
//
//		sb.append(" ) ");
//		return sb.toString();
		
		String op = " > ";
		if (!next)
			op = " < ";
		
		boolean hasProductPrefix= false;
		boolean hasTableSubset = false;
		List<String> keys = new ArrayList<String>();
		for (int i = 0; i < columns.size(); i++){
			ColumnInfo colInfo = columns.get(i);
			String columnName = colInfo.getColumnName();
			
			if (primaryKeyList.contains(columnName))
			keys.add(columnName);
			
			if (columnName.equalsIgnoreCase("TABLE_SUBSET"))
				hasTableSubset = true;
			
			if (columnName.equalsIgnoreCase("PRODUCT_PREFIX"))
				hasProductPrefix = true;
		}
		
		StringBuffer sb = new StringBuffer();
		sb.append(".").append(tableName);
		sb.append(" WHERE ( COMPANY_CODE = :company_code )");
		
		keys.remove("COMPANY_CODE");

		if (subsetMode) {
			
			if (hasProductPrefix) {
				sb.append(" AND ( PRODUCT_PREFIX = :product_prefix )");
				keys.remove("PRODUCT_PREFIX");
			}
			
			
			if (hasTableSubset){ 
				sb.append(" AND ( TABLE_SUBSET = :table_subset )");
				keys.remove("TABLE_SUBSET");
			}
				
		}

		sb.append(" AND ");
		
		sb.append(" (");
			
		for (int i=0;i<keys.size();i++)
		{
			sb.append(" (");
			
			for (int j=0;j<=i;j++){
				String keyCol = keys.get(j);
				if (j!=i){
					sb.append(keyCol+" = "+":"+keyCol.toLowerCase());
					sb.append(" AND " );
				}
				else
					sb.append(keyCol+op+":"+keyCol.toLowerCase() );
			}
			sb.append(")");
			if (i!=(keys.size()-1))
				sb.append(" OR ");
		}
		
		if (locator){
			sb.append(" OR (");
			for (int i=0;i<keys.size();i++){
				sb.append(keys.get(i)+" = "+":"+keys.get(i).toString().toLowerCase());
				if ( i!=(keys.size()-1))
					sb.append(" AND " );
			}
			sb.append(" ) ");
		}
		sb.append(") ");
		return sb.toString();
	}

	private String getOrderByClause(boolean isAsc) throws Exception {

		StringBuffer sb = new StringBuffer();
		sb.append(" ORDER BY ");

		StringBuffer orderClause = new StringBuffer();
		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			String columnName = colInfo.getColumnName();

			int dType = colInfo.getDataType();
			
			if (!isPrimaryKey(columnName))
				continue;

			if (orderClause.toString().trim().length() > 0)
				orderClause.append(" , ");

			orderClause.append(columnName);

			if (dType==91 && isAsc)
				orderClause.append(" DESC");
			if (!isAsc)
				orderClause.append(" DESC ");
			
		}
		sb.append(orderClause);
		return sb.toString();
	}

	private void genTableRowDescp() throws Exception {

		RowDescWriter rowOut = new RowDescWriter(tableName + "Row.java");
		rowOut.write(RowDescUtils.DESCLAIMER);
		rowOut.write("/*------------Starting  " + tableName + "*/");
		rowOut.write("package com.csc.fsg.life.pw.web.io.descriptor."+RowDescUtils.PRODUCT_SYSTEM.toLowerCase()+";");
		rowOut.write("import com.csc.fsg.life.pw.web.io.Row;");
		rowOut.write("");
		rowOut.write("public class " + tableName + "Row extends Row {");
		String xCap = null;
		String xNoCap = null;
		String x = null;
		String xDataType = "String";

		for (int i = 0; i < numberOfColumns; i++) {
			ColumnInfo colInfo = columns.get(i);
			x = colInfo.getColumnName().toLowerCase();
			/*
			 * if (columns.getColumnTypeName(i).equalsIgnoreCase("Decimal")) {
			 * xDataType = "java.math.BigDecimal"; }
			 */
			xCap = replaceWithFirstCap(x, true);
			xNoCap = replaceWithFirstCap(x, false);
			rowOut.write("public  \t" + xDataType + "\t" + xNoCap + ";");
			rowOut.write("public \t" + xDataType + "\t get" + xCap
					+ "() {\treturn " + xNoCap + ";}");
			rowOut.write("public void set" + xCap + "(\t" + xDataType + "\tnew"
					+ xCap + ") {" + xNoCap + " = new" + xCap + ";}");
		}
		rowOut.write("}");
		rowOut.write("/*------------End  " + tableName
				+ "TableRowDescp.java-----------*/");
		rowOut.closeWriter();
	}

	private String replaceWithFirstCap(String src, boolean firstCap) {
		char in[] = src.toLowerCase().toCharArray();
		int no = 0;
		for (int i = 0; i < in.length; i++) {
			if (i == 0 && firstCap) {
				in[i] = Character.toUpperCase(in[i]);
			}
			if (in[i] == '_') {
				no++;
				for (int j = i; j < in.length - 1; j++) {
					if (i == j) {
						in[j + 1] = Character.toUpperCase(in[j + 1]);
					}
					in[j] = in[j + 1];
				}
			}
		}
		char fin[] = new char[in.length - no];
		for (int x = 0; x < fin.length; x++) {
			fin[x] = in[x];
		}
		return new String(fin);
	}

	private boolean isPrimaryKey(String columnName) {
		boolean res = false;
		for (int i = 0; i < primaryKeyList.size(); i++) {
			if (!columnName.equalsIgnoreCase(primaryKeyList.get(i))) {
				continue;
			}
			res = true;
			break;
		}
		return res;
	}

	public static void main(String[] args) {

		TableDescriptorGenerator trdg = null;
		try {
			ArrayList<String> tableNames = RowDescUtils.getTableList();
			trdg = new TableDescriptorGenerator();
			trdg.loadDataNameInfo();
			for (int i = 0; i < tableNames.size(); i++) {
				long start = System.currentTimeMillis();
				String tableName = tableNames.get(i);
				System.out.println((i + 1)
						+ ". Generating Desc and Row for Table '" + tableName
						+ "'");
				trdg.drive(tableName);
				System.gc();
				System.out.println("\tGenerated: " + tableName);
				System.out
						.println("\tTime taken: "
								+ ((System.currentTimeMillis() - start) / 1000)
								+ "sec");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (trdg != null)
				trdg.destroy();
		}
	}

	public void destroy() {

		if (con != null) {
			try {
				con.close();
			} catch (Exception e) {
			}
			System.out.println("Connection Closed.");
		}

	}

	private void loadDataNameInfo() throws Exception {
		dnr = new DataNameReader();
		dnr.init(RowDescUtils.PRODUCT_SYSTEM);
	}
}