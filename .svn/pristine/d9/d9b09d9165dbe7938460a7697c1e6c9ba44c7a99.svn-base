package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.copybook.install.*;
import com.csc.fsg.life.xg.db.*;

public class CipDefDao {

	private static Log log = LogFactory.getLog(CipDefDao.class);
	// SQL COMMAND FRAGMENTS
	private final static String INSERT_CIPDEF = "insert into ";
	private final static String VALUES_CIPDEF = " (data_source,xgsystem,xglabel,type) values(?, ?, ?,?)";

	// Database Info
	private String schema;
	private String envKey;

	public CipDefDao(String envKey) {

		this.envKey = envKey;
	}

	public int storeCopybookDescription(String copybookName, Library library)
			throws DataBaseException {

		int cpy_id = -1;
		Connection conn = null;
		ResultSet rs = null;
		PreparedStatement prepstmt = null;

		try {
			conn = getConnection();
			schema = getDbSchema();

			StringBuffer addSQL = new StringBuffer();
			addSQL.append(INSERT_CIPDEF);
			addSQL.append(schema);
			addSQL.append('.');
			addSQL.append("XGDSRC");
			addSQL.append(VALUES_CIPDEF);
			prepstmt = conn.prepareStatement(addSQL.toString());
			if (log.isDebugEnabled()){
				log.debug(addSQL.toString());
			}

			String currentSystem = library.getSystem();

			prepstmt.setString(1, copybookName);
			prepstmt.setString(2, currentSystem);
			String desc = library.getDescription();
			if ((desc == null) || (desc.trim().length() == 0))
				desc = currentSystem + "-" + copybookName;
			prepstmt.setString(3, desc);
			prepstmt.setString(4, "C");

			// execute the SQL
			int updateCount = prepstmt.executeUpdate();

			if (updateCount > 0) {
				Statement s = conn.createStatement();
				rs = s.executeQuery("SELECT XGID FROM " + schema + "."
						+ "XGDSRC" + " WHERE DATA_SOURCE LIKE'%" + copybookName
						+ "' AND XGSYSTEM='" + library.getSystem()
						+ "' AND TYPE='C'");
				if (rs.next())
					cpy_id = rs.getInt(1);
			}
			log.info("INSERTED " + updateCount + " RECORDS OF "
						+ copybookName + " INTO XGDSRC");

		} catch (SQLException sqlE) {
			// Build and throw an sql exception message
			String dbE = "SQL Exception while adding a Batched Prepared Statment for copybook: "
					+ copybookName;
			log.error(dbE, sqlE);
			throw new DataBaseException(dbE);
		} catch (Exception cmE) {
			// Build and throw a connection manager exception message
			String dbE = "ConnMgrException while connecting to database";
			log.error(dbE, cmE);
			throw new DataBaseException(dbE);
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepstmt);
			ConnUtils.releaseConnection(conn);
		}
		return cpy_id;
	}

	private final Connection getConnection() throws SQLException {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		javax.sql.DataSource ds = env.getJndiDataSource();
		return ds.getConnection();
	}

	private final String getDbSchema() {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		return env.getDbSchema();
	}

	public int selectCopybookDescRecord(String copybookName, String systemName)
			throws SQLException {

		int returnValue = -1;
		Connection conn = null;
		ResultSet rs = null;
		Statement stmt = null;
		try {
			conn = getConnection();
			schema = getDbSchema();

			copybookName = copybookName.trim().toUpperCase();
			systemName = systemName.trim().toUpperCase();

			// create SQL to SELECT THE copybook DESCRIPTION
			StringBuffer selectSQL = new StringBuffer();
			selectSQL.append("SELECT XGID FROM ");
			selectSQL.append(schema);
			selectSQL.append('.');
			selectSQL.append("XGDSRC");
			selectSQL.append(" WHERE DATA_SOURCE LIKE '%").append(copybookName)
					.append("%'");
			selectSQL.append(" AND XGSYSTEM ='").append(systemName).append("'");
			selectSQL.append(" AND TYPE = 'C'");

			stmt = conn.createStatement();

			// execute the SQL
			rs = stmt.executeQuery(selectSQL.toString());

			if (rs.next()) {
				returnValue = rs.getInt(1);
			}
		} catch (SQLException sqlE) {
			log.error("", sqlE);
			throw sqlE;
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closeStatement(stmt);
			ConnUtils.releaseConnection(conn);
		}
		return returnValue;
	}
}
