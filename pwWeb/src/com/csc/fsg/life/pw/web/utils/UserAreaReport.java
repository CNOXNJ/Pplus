package com.csc.fsg.life.pw.web.utils;

import java.io.*;
import java.sql.*;
import java.util.*;

import com.csc.fsg.life.pw.common.util.Utils;

public class UserAreaReport {

	public static String driver = "COM.ibm.db2.jdbc.app.DB2Driver";

	public static String url = "jdbc:db2:DB2G";

	public static String username = "DB2XUSR";

	public static String password = "";

	public static String schema = "VCSTST07";

	public static String fileName = "C:\\userArea.html";

	public static String searchColumn = "USER_AREA";

	public static String searchCondition = "!=' '";

	private static byte HIGHVALUE_BYTE = (byte) 0x9f;

	private static final byte ASTERISK_BYTE = (byte) 0x2A;

	public static final String[] pwTablesList = { "FAVCH", "FAVRU", "FAVTI",
	        "T000X", "T000XA", "T001X", "T001X1", "T002X", "T004E", "T005E",
	        "T006E", "T007X", "T008X", "T009X", "T010X", "T011X", "T012X",
	        "T013E", "T014X", "T015X", "T016X", "T018X", "T019E", "T020E",
	        "T021X", "T022X", "T023X", "T024X", "T025X", "T026X", "T027E",
	        "T028E", "T029E", "T030E", "T031E", "T032E", "T033E", "T034E",
	        "T035E", "T036X", "T037E", "T038X", "T039X", "T040X", "T042E",
	        "T043E", "T045X", "T046E", "T047X", "T048E", "T049X", "T049X1",
	        "T051X", "T051X1", "T052E", "T053E", "T054E", "T055X", "T055X1",
	        "T056E", "T057X", "T058X", "T060X", "T064E", "T065E", "T066X",
	        "T071X", "T080X", "T085X", "T088X", "T089E", "T090X", "T097X",
	        "T0C5X", "T105X", "T107X", "T108X", "T112X", "T116X", "T204B",
	        "T205B", "T210B", "T211B", "T222B", "T224B", "T225B", "TA04F",
	        "TA19F", "TA22F", "TA33F", "TA59F", "TA61F", "TA62F", "TAB1F",
	        "TAB2F", "TAB3F", "TAB6F", "TAB7F", "TAB8F", "TAC1F", "TAC2F",
	        "TAD1F", "TAD2F", "TAD3F", "TAE1F", "TAE2F", "TAE3F", "TAE4F",
	        "TE04Z", "TEC4Z", "TEC5Z", "TED7Z", "TH01H", "TH11H", "TH12H",
	        "TH13H", "TH21H", "TH22H", "TH23H", "TT04T", "TT06T", "TT15T",
	        "TT19T", "TT24T", "TT33T", "TT67T", "TT72T", "TT73T", "TT74T",
	        "TT76T", "TT78T", "TT79T", "TT81T", "TT82T", "TT84T", "TTB1T",
	        "TTB3T", "TTB4T", "TTB5T", "TTB6T", "TTB7T", "TTC1T", "TTC7T",
	        "TXW1X" };

	public static void printReport() {
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {

			Class.forName(driver);
			conn = DriverManager.getConnection(url, username, password);

			retrieveHighValue(conn, schema);

			ResultSet rsColumns = null;
			DatabaseMetaData meta = conn.getMetaData();

			HashMap userAreaTables = new HashMap();

			for (int i = 0; i < pwTablesList.length; i++) {
				String tableName = pwTablesList[i];
				rsColumns = meta.getColumns(null, schema, tableName.trim(),
				        searchColumn);
				while (rsColumns.next())
					userAreaTables.put(tableName, tableName.trim());
				rsColumns.close();
			}

			stmt = conn.createStatement();

			PrintStream ps = new PrintStream(new java.io.FileOutputStream(
			        new File(fileName)));
			ps.println("<HTML>");
			ps.println("<H2><CENTER><Font color = 'green'><U>" + searchColumn
			        + " REPORT FOR " + schema + "</U></font></CENTER></h2>");

			Iterator iter = userAreaTables.keySet().iterator();

			while (iter.hasNext()) {

				String tableName = iter.next().toString().trim();

				// GET KEY COLUMN NAMES
				ArrayList colNames = new ArrayList();
				// ResultSet pkeylist = conn.getMetaData().getPrimaryKeys(null,
				// schema, tableName);
				ResultSet pkeylist = conn.getMetaData().getIndexInfo(null,
				        schema, tableName, true, false);
				if (pkeylist != null) {
					while (pkeylist.next()) {
						String col = pkeylist.getString(9);
						if (col != null && !colNames.contains(col)) {
							colNames.add(col);
						}
					}
					pkeylist.close();
				}

				// GET DATA iF USER AREA IS NOT BLANK
				StringBuffer query = new StringBuffer("SELECT * FROM " + schema
				        + "." + tableName + " where " + searchColumn
				        + searchCondition);
				StringBuffer orderBy = new StringBuffer(" order by  ");
				for (int m = 0; m < colNames.size(); m++) {
					if (m != 0)
						orderBy.append(" , ");
					String columnName = (String) colNames.get(m);
					if (columnName != null)
						orderBy.append(columnName);
				}

				orderBy.append(" desc ");

				System.out.println(query.toString() + orderBy.toString());
				rs = stmt.executeQuery(query.toString() + orderBy.toString());

				boolean headers = true;
				boolean haveValues = false;
				while (rs.next()) {
					haveValues = true;
					if (headers) {
						ps.println("<tr><td><B><Font color = 'blue'>");
						ps.println(tableName);
						ps.println("</B></font></td></tr><BR>");

						if (colNames.isEmpty()) {
							ps
							        .println("<font color = 'red'>Could not read primary keys. Printing all column headers</font>");
							ResultSet allcolrs = conn.getMetaData().getColumns(
							        null, schema, tableName, null);
							if (allcolrs != null) {
								while (allcolrs.next())
									colNames.add(allcolrs
									        .getString("COLUMN_NAME"));
								allcolrs.close();
							}
						}

						ps.println("<table border=\"2\">");
						ps.print("<tr>");
						for (int m = 0; m < colNames.size(); m++)
							ps.println("<td>" + (String) colNames.get(m)
							        + "</td>");

						ps.println("</tr>");
						headers = false;
					}

					ps.print("<tr>");
					for (int m = 0; m < colNames.size(); m++) {
						String columnName = (String) colNames.get(m);
						String value = rs.getString(columnName);
						value = convertHVToAsterisk(value, schema);
						ps.println("<td>" + value + "</td>");
					}
					ps.print("</tr>");

				}
				if (haveValues) {
					ps.print("</table>");
					ps.println("<BR>");
				}
				rs.close();
			}

			ps.flush();
			ps.close();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (stmt != null)
					stmt.close();
				if (conn != null)
					conn.close();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
		}
	}

	public ArrayList getTablesList(Connection conn, String match) {
		ArrayList tablesList = new ArrayList();

		try {
			DatabaseMetaData meta = conn.getMetaData();
			ResultSet rsTables = meta.getTables(null, schema, match, null);

			while (rsTables.next())
				tablesList.add(rsTables.getString(3));

			rsTables.close();
		} catch (SQLException e) {

			e.printStackTrace();
		}
		return tablesList;
	}

	public static void main(String[] args) {

		if (args.length < 6) {
			System.out
			        .println("Usage: java UserAreaTest <dburl> <username> <password> <schema> <driver> <filename(Absolute-path)> ");
			System.out
			        .println("example: java UserAreaTest <jdbc:db2:DB2G> <XXXXX> <XX> <VCSTST07> <COM.ibm.db2.jdbc.app.DB2Driver> <c:\\report.html> ");
			System.exit(1);
		}

		url = args[0];
		username = args[1];
		password = args[2];
		schema = args[3];
		driver = args[4];
		fileName = args[5];

		System.out.println(url + " " + username + " " + password + " " + schema
		        + " " + driver + " " + fileName);

		System.out.println("Genarating the report.Please wait...");
		printReport();
		System.out.println("Done.please check the report at " + fileName);

	}

	public static void retrieveHighValue(Connection conn, String schema)
	        throws Exception {

		PreparedStatement iStmt = null;
		Statement stmt = null;
		ResultSet rs = null;

		byte hvByte = (byte) 0xff;
		byte[] hvBytes = new byte[3];
		for (int i = 0; i < 3; i++)
			hvBytes[i] = hvByte;

		String sqlDel = "DELETE FROM " + schema
		        + ".T000X WHERE COMPANY_CODE = 'ZZZ' AND PRODUCT_PREFIX = 'Z'";

		String sql = "INSERT INTO "
		        + schema
		        + ".T000X "
		        + "( COMPANY_CODE, PRODUCT_PREFIX, PRODUCT_SUFFIX, PLAN_CODE, ISSUE_STATE, LINE_OF_BUSINESS, "
		        + "EFFECTIVE_DATE, USER_AREA, PLAN_TYPE, TABLE_PTR_ID, TABLE_PTR_VAR, TABLE_PTR_SUBSET) "
		        + "VALUES('ZZZ', 'Z', 'Z', 'ZZZZZZ', 'ZZZ', ?, '20000103', 'Z', 'Z', 'ZZZ', 'Z', 'ZZZ')";

		System.out.println(sql);
		try {
			stmt = conn.createStatement();
			stmt.execute(sqlDel);

			iStmt = conn.prepareStatement(sql);
			iStmt.setBytes(1, hvBytes);
			iStmt.execute();

			sql = "SELECT LINE_OF_BUSINESS FROM " + schema
			        + ".T000X WHERE COMPANY_CODE = 'ZZZ'";
			rs = stmt.executeQuery(sql);

			String highValueString = null;
			while (rs.next())
				highValueString = rs.getString(1);

			hvBytes = highValueString.getBytes();
			HIGHVALUE_BYTE = hvBytes[0];

			stmt.execute(sqlDel);

			System.out.println("Highvalue char/byte from " + schema + " is "
			        + highValueString + "/" + Integer.toHexString(hvBytes[0]));

		} catch (Exception ex) {
			throw new Exception(
			        "Exception while finding the highValue for schema "
			                + schema + " \n" + ex.getMessage());
		} finally {

			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			Utils.closePreparedStatement(iStmt);
		}

	}

	public static String convertHVToAsterisk(String s, String environment) {

		if (s == null || s.length() == 0)
			return s;

		byte bytes[] = s.getBytes();
		for (int i = 0; i < bytes.length; i++) {
			if ((byte) (bytes[i] & 0xff) == HIGHVALUE_BYTE)
				bytes[i] = ASTERISK_BYTE;
		}

		return new String(bytes);
	}

}
