package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;

import javax.sql.DataSource;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.XGMAPModel;

public class XGMAPDAO extends DataAccessor {

	/**
	 * @param envKey
	 */
	public XGMAPDAO(String envKey) {

		super(envKey);
	}

	public int insert2(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGMAPModel aXGMAPModel = (XGMAPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String insertValues = ".XGMAP (XGLABEL, VIRTUAL_ROOT, LAST_CHNG_USER,ERROR_RULE_ID, DESCRIPTION) VALUES (?, ?, ?, ?, ?) ";
		String sql = "INSERT INTO " + schemaName + insertValues;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);

		if (aXGMAPModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGMAPModel.getLabel());

		if (aXGMAPModel.getVirtualRoot() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGMAPModel.getVirtualRoot());

		if (aXGMAPModel.getLastChangeUser() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGMAPModel.getLastChangeUser());

		if (aXGMAPModel.getErrorRuleId() == null)
			prepStmt.setNull(4, Types.INTEGER);
		else
			prepStmt.setInt(4, aXGMAPModel.getErrorRuleId().intValue());

		if (aXGMAPModel.getDescription() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGMAPModel.getDescription());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int insert2(DAOModel aDAOModel) throws SQLException, Exception {

		XGMAPModel aXGMAPModel = (XGMAPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return insert(aConnection, aXGMAPModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int update2(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGMAPModel aXGMAPModel = (XGMAPModel) aDAOModel;
		if (!aXGMAPModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();
		String updateSets = ".XGMAP SET " + " VIRTUAL_ROOT = ? , "
				+ " LAST_CHNG_USER = ? , " + " ERROR_RULE_ID = ? , "
				+ " LAST_CHNG_TIME = ? , " + " DESCRIPTION = ?  "
				+ "WHERE XGLABEL = ?  ";
		String sql = "UPDATE " + schemaName + updateSets;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);

		if (aXGMAPModel.getVirtualRoot() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGMAPModel.getVirtualRoot());

		if (aXGMAPModel.getLastChangeUser() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGMAPModel.getLastChangeUser());

		if (aXGMAPModel.getErrorRuleId() == null)
			prepStmt.setNull(3, Types.INTEGER);
		else
			prepStmt.setInt(3, aXGMAPModel.getErrorRuleId().intValue());

		if (aXGMAPModel.getLastChangeTime() == null)
			prepStmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
		else
			prepStmt.setTimestamp(4, aXGMAPModel.getLastChangeTime());

		if (aXGMAPModel.getDescription() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGMAPModel.getDescription());

		if (aXGMAPModel.getLabel() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGMAPModel.getLabel());

		result = prepStmt.executeUpdate();
		prepStmt.close();
		return result;
	}

	public int update2(DAOModel aDAOModel) throws SQLException, Exception {

		XGMAPModel aXGMAPModel = (XGMAPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return update(aConnection, aXGMAPModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int delete2(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGMAPModel aXGMAPModel = (XGMAPModel) aDAOModel;
		if (!aXGMAPModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String deleteTable = ".XGMAP ";
		String deleteWhere = "WHERE XGLABEL = ? ";
		String sql = "DELETE FROM " + schemaName + deleteTable + deleteWhere;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGMAPModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGMAPModel.getLabel());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int delete2(DAOModel aDAOModel) throws SQLException, Exception {

		XGMAPModel aXGMAPModel = (XGMAPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return delete(aConnection, aXGMAPModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGMAPModel> getList2(Connection aConnection,
			DAOModel aDAOModel) throws SQLException {

		XGMAPModel aXGMAPModel = (XGMAPModel) aDAOModel;
		String selectColumns = "SELECT XGID, XGLABEL, VIRTUAL_ROOT, LAST_CHNG_USER, ERROR_RULE_ID, LAST_CHNG_TIME, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGMAP ";
		String selectWhere = "WHERE XGLABEL = ? ";
		boolean useWhere = true;
		if (aXGMAPModel.getLabel() == null)
			useWhere = false;
		String sql = selectColumns + schemaName + selectTable;
		if (useWhere)
			sql += selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGMAPModel> list = new DAOModelCollection<XGMAPModel>(
				aXGMAPModel.getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGMAPModel.getLabel() != null)
			prepStmt.setString(1, aXGMAPModel.getLabel());

		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGMAPModel model = new XGMAPModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setVirtualRoot(DAOUtils.getString(rs
					.getString("VIRTUAL_ROOT")));
			model.setLastChangeUser(DAOUtils.getString(rs
					.getString("LAST_CHNG_USER")));
			model.setErrorRuleId(DAOUtils
					.getInteger(rs.getInt("ERROR_RULE_ID")));
			model.setLastChangeTime(rs.getTimestamp("LAST_CHNG_TIME"));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGMAPModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGMAPModel> getList2(DAOModel aDAOModel)
			throws SQLException {

		XGMAPModel aXGMAPModel = (XGMAPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList2(aConnection, aXGMAPModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGMAPModel> getList2(Connection aConnection)
			throws SQLException {

		String selectColumns = "SELECT XGID, XGLABEL, VIRTUAL_ROOT, LAST_CHNG_USER,ERROR_RULE_ID, LAST_CHNG_TIME, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGMAP ";
		String selectWhere = "WHERE 1 = 1 ";
		String orderBy = "ORDER BY XGLABEL";
		String sql = selectColumns + schemaName + selectTable + selectWhere
				+ orderBy;
		ResultSet rs = null;
		DAOModelCollection<XGMAPModel> list = new DAOModelCollection<XGMAPModel>(
				new XGMAPModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGMAPModel model = new XGMAPModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setVirtualRoot(DAOUtils.getString(rs
					.getString("VIRTUAL_ROOT")));
			model.setLastChangeUser(DAOUtils.getString(rs
					.getString("LAST_CHNG_USER")));
			model.setErrorRuleId(DAOUtils
					.getInteger(rs.getInt("ERROR_RULE_ID")));
			model.setLastChangeTime(rs.getTimestamp("LAST_CHNG_TIME"));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGMAPModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGMAPModel> getList2() throws SQLException {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList2(aConnection);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGMAPModel> getKeyList2(Connection aConnection)
			throws SQLException, Exception {

		String selectColumns = "SELECT XGLABEL FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGMAP ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGMAPModel> list = new DAOModelCollection<XGMAPModel>(
				new XGMAPModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGMAPModel model = new XGMAPModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setDbCopy((XGMAPModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGMAPModel> getKeyList2() throws SQLException,
			Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList2(aConnection);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public XGMAPModel getCloneModel2(DAOModel aDAOModel) {

		XGMAPModel oldXGMAPModel = (XGMAPModel) aDAOModel;
		XGMAPModel aXGMAPModel = (XGMAPModel) oldXGMAPModel.createCopy();
		aXGMAPModel.setLabel(null);
		return aXGMAPModel;
	}
}
