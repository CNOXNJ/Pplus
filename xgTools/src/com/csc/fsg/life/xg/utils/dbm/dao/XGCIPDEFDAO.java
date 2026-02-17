package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;

import javax.sql.DataSource;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.XGCIPDEFModel;

public class XGCIPDEFDAO extends DataAccessor {

	public XGCIPDEFDAO() {
	}

	/**
	 * @param envKey
	 */
	public XGCIPDEFDAO(String envKey) {
		super(envKey);
	}

	public int insert(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String insertValues = ".XGCIPDEF (SYSTEM_NAME, COPYBOOK_NAME, DESCRIPTION) VALUES (?, ?, ?) ";
		String sql = "INSERT INTO " + schemaName + insertValues;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGCIPDEFModel.getSystemName() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGCIPDEFModel.getSystemName());

		if (aXGCIPDEFModel.getCopybookName() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGCIPDEFModel.getCopybookName());

		if (aXGCIPDEFModel.getDescription() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGCIPDEFModel.getDescription());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int insert(DAOModel aDAOModel) throws SQLException, Exception {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return insert(aConnection, aXGCIPDEFModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int update(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aDAOModel;
		if (!aXGCIPDEFModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String updateSets = ".XGCIPDEF SET" + " XGID = ? , "
				+ " DESCRIPTION = ?  " + "WHERE SYSTEM_NAME = ?  AND "
				+ "COPYBOOK_NAME = ?  ";
		String sql = "UPDATE " + schemaName + updateSets;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGCIPDEFModel.getId() == null)
			prepStmt.setNull(1, Types.INTEGER);
		else
			prepStmt.setInt(1, aXGCIPDEFModel.getId().intValue());

		if (aXGCIPDEFModel.getDescription() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGCIPDEFModel.getDescription());

		if (aXGCIPDEFModel.getSystemName() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGCIPDEFModel.getSystemName());

		if (aXGCIPDEFModel.getCopybookName() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGCIPDEFModel.getCopybookName());

		result = prepStmt.executeUpdate();
		prepStmt.close();
		return result;
	}

	public int update(DAOModel aDAOModel) throws SQLException, Exception {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return update(aConnection, aXGCIPDEFModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int delete(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aDAOModel;
		if (!aXGCIPDEFModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String deleteTable = ".XGCIPDEF ";
		String deleteWhere = "WHERE SYSTEM_NAME = ?  AND "
				+ "COPYBOOK_NAME = ? ";
		String sql = "DELETE FROM " + schemaName + deleteTable + deleteWhere;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGCIPDEFModel.getSystemName() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGCIPDEFModel.getSystemName());

		if (aXGCIPDEFModel.getCopybookName() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGCIPDEFModel.getCopybookName());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int delete(DAOModel aDAOModel) throws SQLException, Exception {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return delete(aConnection, aXGCIPDEFModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGCIPDEFModel> getList(Connection aConnection,
			DAOModel aDAOModel) throws SQLException, Exception {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aDAOModel;
		String selectColumns = "SELECT XGID, SYSTEM_NAME, COPYBOOK_NAME, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGCIPDEF ";
		String selectWhere = "WHERE SYSTEM_NAME = ?  AND "
				+ "COPYBOOK_NAME = ? ";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGCIPDEFModel> list = new DAOModelCollection<XGCIPDEFModel>(
				aXGCIPDEFModel.getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGCIPDEFModel.getSystemName() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGCIPDEFModel.getSystemName());

		if (aXGCIPDEFModel.getCopybookName() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGCIPDEFModel.getCopybookName());

		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGCIPDEFModel model = new XGCIPDEFModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model
					.setSystemName(DAOUtils.getString(rs
							.getString("SYSTEM_NAME")));
			model.setCopybookName(DAOUtils.getString(rs
					.getString("COPYBOOK_NAME")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGCIPDEFModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGCIPDEFModel> getList(DAOModel aDAOModel)
			throws SQLException, Exception {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection, aXGCIPDEFModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGCIPDEFModel> getList(Connection aConnection)
			throws SQLException, Exception {
		String selectColumns = "SELECT XGID, SYSTEM_NAME, COPYBOOK_NAME, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGCIPDEF ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGCIPDEFModel> list = new DAOModelCollection<XGCIPDEFModel>(
				new XGCIPDEFModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGCIPDEFModel model = new XGCIPDEFModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model
					.setSystemName(DAOUtils.getString(rs
							.getString("SYSTEM_NAME")));
			model.setCopybookName(DAOUtils.getString(rs
					.getString("COPYBOOK_NAME")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGCIPDEFModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGCIPDEFModel> getList() throws SQLException,
			Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGCIPDEFModel> getKeyList(Connection aConnection)
			throws SQLException, Exception {
		String selectColumns = "SELECT SYSTEM_NAME, COPYBOOK_NAME FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGCIPDEF ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGCIPDEFModel> list = new DAOModelCollection<XGCIPDEFModel>(
				new XGCIPDEFModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGCIPDEFModel model = new XGCIPDEFModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model
					.setSystemName(DAOUtils.getString(rs
							.getString("SYSTEM_NAME")));
			model.setCopybookName(DAOUtils.getString(rs
					.getString("COPYBOOK_NAME")));
			model.setDbCopy((XGCIPDEFModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGCIPDEFModel> getKeyList() throws SQLException,
			Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public XGCIPDEFModel getCloneModel(DAOModel aDAOModel) {
		XGCIPDEFModel oldXGCIPDEFModel = (XGCIPDEFModel) aDAOModel;
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) oldXGCIPDEFModel
				.createCopy();
		aXGCIPDEFModel.setSystemName(null);
		aXGCIPDEFModel.setCopybookName(null);
		return aXGCIPDEFModel;
	}
}
