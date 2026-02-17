package com.csc.fsg.life.pw.web.utils;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.avm.*;

/* Modifications: T0091 */

public class DataNameReader {

	private HashMap<String, ArrayList<DataNameData>> dataNameRecords = null;

	private String dbDriver = "COM.ibm.db2.jdbc.app.DB2Driver";

	private String dbURL = "jdbc:db2:PW_PROTO";

	private String userName = "db2admin";

	private String password = "DB2@min5";

	private String schema = "APPL";

	private String mf_environment = "DB2G.VCSTST51";

	public DataNameReader() {
		dbDriver = RowDescUtils.DN_DRIVER;
		dbURL = RowDescUtils.DN_DBURL;
		userName = RowDescUtils.DN_USER;
		password = RowDescUtils.DN_PASSWORD;
		schema = RowDescUtils.DN_SCHEMA;
		mf_environment = RowDescUtils.BR_SCHEMA;

	}

	public void init(String system) throws Exception {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		dataNameRecords = new HashMap<String, ArrayList<DataNameData>>();
		ArrayList<String> tablesList = RowDescUtils.getTableList();

		try {
			Class.forName(dbDriver);
			conn = DriverManager.getConnection(dbURL, userName, password);
			stmt = conn.createStatement();

			String environment = mf_environment;

			// CHECK IF THE ENVIRONMENT EXISTS ..ELSE TAKE BASE AS ENVIRONMENT
			rs = stmt.executeQuery("SELECT ENVIRONMENT FROM " + schema
					+ ".DATANAME WHERE SYSTEM = '"+system+"' AND ENVIRONMENT = '" + environment
					+ "' fetch first row only");
			if (!rs.next())
				environment = "BASE";
			Utils.closeResultSet(rs);

			StringBuffer query = new StringBuffer("SELECT * FROM " + schema
					+ ".DATANAME WHERE SYSTEM = '"+system+"' AND ENVIRONMENT = '" + environment
					+ "' AND STPTABLE IN ( ");

			int size = tablesList.size();

			for (int i = 0; i < size; i++) {
				if (i < (size - 1))
					query.append(" '" + tablesList.get(i) + "',");
				else
					query.append(" '" + tablesList.get(i) + "'");
			}

			query.append(" ) ORDER BY STPTABLE ");

			//	_log.debug("Query " + query.toString());

			rs = stmt.executeQuery(query.toString());

			ArrayList<DataNameData> dnRecords = new ArrayList<DataNameData>();

			while (rs.next()) {
				String tableName = DAOUtils.getString(rs.getString("STPTABLE"));
				String ddlName = DAOUtils.getString(rs.getString("DDLNAME"));
				String pp = DAOUtils.getString(rs.getString("PRODUCT_PREFIX"));
				int attr = rs.getInt("ATTRIBUTE");
				String tableId = DAOUtils.getString(rs.getString("TABLEID"));
				String tabZeroVar = DAOUtils.getString(rs
						.getString("TABLE_ZERO_VARIATION"));
				String brcc = DAOUtils.getString(rs.getString("BRCC_FILTER"));
   			    int displayOrder = rs.getInt("DISPLAY_ORDER");

				DataNameData dataName = new DataNameData(tableName, ddlName,
						pp, displayOrder, null, attr, tableId, tabZeroVar,
						brcc, null);
				dnRecords.add(dataName);
			}

			for (int i = 0; i < size; i++) {
				String tableName = tablesList.get(i);
				ArrayList<DataNameData> list = new ArrayList<DataNameData>();
				for (int j = 0; j < dnRecords.size(); j++) {
					DataNameData fd = dnRecords.get(j);
					if (fd.getStpTable().trim().equals(tableName))
						list.add(fd);
				}
				dataNameRecords.put(tableName, list);
			}

		} catch (Exception e) {
			throw e;
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			if (conn!=null)
			conn.close();
			//DBConnMgr.getInstance().releaseConnection(conn);
		}
	}


	private ArrayList<DataNameData> getDNRecords4Table(String tableName) {
		return dataNameRecords.get(tableName);
	}

	private ArrayList<DataNameData> getDNRecords4Col(String columnName,
			ArrayList<DataNameData>dnRecords4Table) {
		ArrayList<DataNameData> list = new ArrayList<DataNameData>();
		for (int n = 0; n < dnRecords4Table.size(); n++) {
			DataNameData ad = dnRecords4Table.get(n);
			if (ad.getDdlName().trim().equals(columnName))
				list.add(ad);
		}
		return list;
	}

	public FieldMetaData getMetaData(String tableName, String colName,
			int dataType, int columnSize, int decimalDigits, int position,
			boolean isKey) {
		ArrayList<DataNameData> dnRecords4Col = getDNRecords4Col(colName,
				getDNRecords4Table(tableName));
		for (int i=0;i<dnRecords4Col.size();i++){
		    DataNameData dnd = dnRecords4Col.get(i);
		    dnd.setDataType(SpecialHandling.getInstance().translateDataType(dataType,columnSize,decimalDigits));
		}
		FieldMetaData metaData = new FieldMetaData(colName, (position + 1),
				dataType, columnSize, decimalDigits, isKey, dnRecords4Col);
		return metaData;
	}

}