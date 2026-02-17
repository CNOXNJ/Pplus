package com.csc.fsg.life.xg.db;

import java.sql.*;

import org.apache.commons.logging.*;

/**
 * @author Sujesh Menon and Raghu G. This class provide various methods for
 *         database connections and query activities..etc.
 */

public class ConnUtils {

	private static final Log log = LogFactory.getLog(ConnUtils.class);

	public static void releaseConnection(Connection conn) {
		try {
			if (conn != null)
				conn.close();
		} catch (Exception e) {
			log.error("", e);
		}
	}

	public static void closeResultSet(ResultSet rs) {
		try {
			if (rs != null)
				rs.close();
		} catch (SQLException e) {
			log.error("", e);
		}
	}

	/**
	 * @return this method returns a Statement object
	 */
	public static Statement createStatement(Connection conn)
			throws SQLException {
		Statement stmt;
		try {
			stmt = conn.createStatement();
		} catch (SQLException e) {
			log.error("", e);
			throw e;
		}
		return (stmt);
	}

	/**
	 * @return this method return a PreparedStatement object
	 */

	public static PreparedStatement createPreparedStatement(Connection conn,
			String sql) throws SQLException {
		PreparedStatement pstmt;

		try {
			pstmt = conn.prepareStatement(sql);
		} catch (SQLException e) {
			log.error("", e);
			throw e;
		}

		return (pstmt);
	}

	/**
	 * This method is to release the statement object's database and JDBC
	 * resources immediately
	 */

	public static void closeStatement(Statement stmt) {
		try {
			if (stmt != null) {
				stmt.close();
			}
		} catch (SQLException e) {
			log.error("", e);
		}
	}

	/**
	 * This method is to release the statement object's database and JDBC
	 * resources immediately
	 */
	public static void closePreparedStatement(PreparedStatement pstmt) {
		try {
			if (pstmt != null)
				pstmt.close();
		} catch (SQLException e) {
			log.error("", e);
		}
	}

	/**
	 * This method is to release the statement object's database and JDBC
	 * resources immediately
	 */
	public static void closeCallableStatement(CallableStatement cstmt) {
		try {
			if (cstmt != null)
				cstmt.close();
		} catch (SQLException e) {
			log.error("", e);
		}
	}

	public static void dump(ResultSet rs) throws Exception {
		try {
			log.info("Getting result set...");
			// rs = stmt.getResultSet();
			ResultSetMetaData rsm = rs.getMetaData();
			// Display names of columns fetched
			int colcount = rsm.getColumnCount();
			log.info(colcount + " column(s) in result");
			int[] coltype = new int[colcount + 1]; // Do not slot 0
			for (int i = 1; i < colcount + 1; i++) {
				log.info(rsm.getColumnName(i) + "   ");
				coltype[i] = rsm.getColumnType(i);
			}
			log.info("-----------------------------------");

			while (rs.next()) {
				for (int j = 1; j < colcount + 1; j++) {
					if (j != 1)
						System.out.print(",");
					switch (coltype[j]) {
					case Types.TINYINT:
						System.out.print("" + rs.getShort(j));
						break;

					case Types.SMALLINT:
						System.out.print("" + rs.getShort(j));
						break;

					case Types.INTEGER:
						System.out.print("" + rs.getInt(j));
						break;

					case Types.BIGINT:
						System.out.print("" + rs.getLong(j));
						break;

					case Types.FLOAT:
						System.out.print("" + rs.getFloat(j));
						break;

					case Types.REAL:
						System.out.print("" + rs.getDouble(j));
						break;

					case Types.DOUBLE:
						System.out.print("" + rs.getDouble(j));
						break;

					case Types.NUMERIC:
						System.out.print("" + rs.getInt(j));
						break;

					case Types.DECIMAL:
						System.out.print("" + rs.getInt(j));
						break;

					case Types.CHAR:
						// System.out.print(""+rs.getByte(j));
						System.out.print("" + rs.getString(j));
						break;

					case Types.VARCHAR:
						System.out.print("" + rs.getString(j));
						break;

					case Types.LONGVARCHAR:
						System.out.print("" + rs.getString(j));
						break;

					case Types.DATE:
						System.out.print("" + rs.getDate(j));
						break;

					case Types.TIME:
						System.out.print("" + rs.getTime(j));
						break;

					case Types.TIMESTAMP:
						System.out.print("" + rs.getTimestamp(j));
						break;

					case Types.BINARY:
					case Types.BIT:
					case Types.VARBINARY:
					case Types.LONGVARBINARY:
						byte b[] = rs.getBytes(j);
						for (int n = 0; n < b.length; n++)
							System.out.print("" + b[n] + "|");
						break;

					case Types.NULL:
						System.out.print("-");
						break;

					case Types.OTHER:
						System.out.print("OTHER");
						break;

					default:
						System.out.print("UNKNOWN-TYPE");
					}
				}
				log.info("");

			}
			log.info("");

			// rs.close();
		} catch (SQLException se) {
			log.error("Error code is: " + se.getErrorCode());
			log.error("SQLState is: " + se.getSQLState(), se);
		}
	}
}