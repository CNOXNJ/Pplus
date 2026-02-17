package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;
import java.util.Iterator;

import javax.sql.DataSource;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.XGDSRCModel;
import com.csc.fsg.life.xg.utils.dbm.model.XGSELECTORModel;

public class XGDSRCDAO extends DataAccessor {

	/**
	 * @param envKey
	 */
	public XGDSRCDAO(String envKey) {

		super(envKey);
	}

	public int insert(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String insertValues = ".XGDSRC (XGLABEL, DATA_SOURCE, TYPE, ALIAS_PATH, SCHEMA_ROOT, XGSYSTEM, DESCRIPTION) VALUES (?, ?, ?, ?, ?, ?, ?) ";
		String sql = "INSERT INTO " + schemaName + insertValues;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGDSRCModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGDSRCModel.getLabel());

		if (aXGDSRCModel.getDataSource() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGDSRCModel.getDataSource());

		if (aXGDSRCModel.getType() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGDSRCModel.getType());

		if (aXGDSRCModel.getAliasPath() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGDSRCModel.getAliasPath());

		if (aXGDSRCModel.getSchemaRoot() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGDSRCModel.getSchemaRoot());

		if (aXGDSRCModel.getSystem() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGDSRCModel.getSystem());

		if (aXGDSRCModel.getDescription() == null)
			prepStmt.setNull(7, Types.VARCHAR);
		else
			prepStmt.setString(7, aXGDSRCModel.getDescription());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int insert(DAOModel aDAOModel) throws SQLException, Exception {

		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return insert(aConnection, aXGDSRCModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int update(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aDAOModel;
		if (!aXGDSRCModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String updateSets = ".XGDSRC SET XGID = ? , DATA_SOURCE = ? , TYPE = ? , ALIAS_PATH = ? , SCHEMA_ROOT = ? , XGSYSTEM = ?, DESCRIPTION = ?  "
				+ "WHERE XGLABEL = ?  ";
		String sql = "UPDATE " + schemaName + updateSets;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGDSRCModel.getId() == null)
			prepStmt.setNull(1, Types.INTEGER);
		else
			prepStmt.setInt(1, aXGDSRCModel.getId().intValue());

		if (aXGDSRCModel.getDataSource() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGDSRCModel.getDataSource());

		if (aXGDSRCModel.getType() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGDSRCModel.getType());

		if (aXGDSRCModel.getAliasPath() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGDSRCModel.getAliasPath());

		if (aXGDSRCModel.getSchemaRoot() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGDSRCModel.getSchemaRoot());

		if (aXGDSRCModel.getSystem() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGDSRCModel.getSystem());

		if (aXGDSRCModel.getDescription() == null)
			prepStmt.setNull(7, Types.VARCHAR);
		else
			prepStmt.setString(7, aXGDSRCModel.getDescription());

		if (aXGDSRCModel.getLabel() == null)
			prepStmt.setNull(8, Types.VARCHAR);
		else
			prepStmt.setString(8, aXGDSRCModel.getLabel());

		result = prepStmt.executeUpdate();
		prepStmt.close();
		return result;
	}

	public int update(DAOModel aDAOModel) throws SQLException, Exception {

		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return update(aConnection, aXGDSRCModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int delete(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aDAOModel;
		if (!aXGDSRCModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String deleteTable = ".XGDSRC ";
		String deleteWhere = "WHERE XGLABEL = ? ";
		String sql = "DELETE FROM " + schemaName + deleteTable + deleteWhere;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGDSRCModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGDSRCModel.getLabel());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int delete(DAOModel aDAOModel) throws SQLException, Exception {

		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return delete(aConnection, aXGDSRCModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGDSRCModel> getList(Connection aConnection,
			DAOModel aDAOModel) throws SQLException, Exception {

		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aDAOModel;
		String selectColumns = "SELECT XGID, XGLABEL, DATA_SOURCE, TYPE, ALIAS_PATH, SCHEMA_ROOT, XGSYSTEM, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGDSRC ";
		String selectWhere = "WHERE XGLABEL = ? ";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGDSRCModel> list = new DAOModelCollection<XGDSRCModel>(
				aXGDSRCModel.getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGDSRCModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGDSRCModel.getLabel());

		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGDSRCModel model = new XGDSRCModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model
					.setDataSource(DAOUtils.getString(rs
							.getString("DATA_SOURCE")));
			model.setType(DAOUtils.getString(rs.getString("TYPE")));
			model.setAliasPath(DAOUtils.getString(rs.getString("ALIAS_PATH")));
			model
					.setSchemaRoot(DAOUtils.getString(rs
							.getString("SCHEMA_ROOT")));
			model.setSystem(DAOUtils.getString(rs.getString("XGSYSTEM")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGDSRCModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGDSRCModel> getList(DAOModel aDAOModel)
			throws SQLException, Exception {

		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection, aXGDSRCModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGDSRCModel> getList(Connection aConnection)
			throws SQLException {

		String selectColumns = "SELECT XGID, XGLABEL, DATA_SOURCE, TYPE, ALIAS_PATH, SCHEMA_ROOT, XGSYSTEM, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGDSRC ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGDSRCModel> list = new DAOModelCollection<XGDSRCModel>(
				new XGDSRCModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGDSRCModel model = new XGDSRCModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model
					.setDataSource(DAOUtils.getString(rs
							.getString("DATA_SOURCE")));
			model.setType(DAOUtils.getString(rs.getString("TYPE")));
			model.setAliasPath(DAOUtils.getString(rs.getString("ALIAS_PATH")));
			model
					.setSchemaRoot(DAOUtils.getString(rs
							.getString("SCHEMA_ROOT")));
			model.setSystem(DAOUtils.getString(rs.getString("XGSYSTEM")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGDSRCModel) model.createCopy());
			list.add(model);

		}
		rs.close();
		prepStmt.close();

		for (Iterator<XGDSRCModel> itt = list.iterator(); itt.hasNext();) {
			XGDSRCModel nextSrc = itt.next();
			XGSELECTORDAO selectorDao = new XGSELECTORDAO(envKey);
			DAOModelCollection<XGSELECTORModel> selectorElements = selectorDao
					.getList(aConnection, nextSrc.getId());
			nextSrc.setSelectorModels(selectorElements);
		}

		return list;
	}

	public DAOModelCollection<XGDSRCModel> getList() throws SQLException {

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

	public DAOModelCollection<XGDSRCModel> getKeyList(Connection aConnection)
			throws SQLException, Exception {

		String selectColumns = "SELECT XGLABEL FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGDSRC ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGDSRCModel> list = new DAOModelCollection<XGDSRCModel>(
				new XGDSRCModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGDSRCModel model = new XGDSRCModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setDbCopy((XGDSRCModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGDSRCModel> getKeyList() throws SQLException,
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

	public XGDSRCModel getCloneModel(DAOModel aDAOModel) {

		XGDSRCModel oldXGDSRCModel = (XGDSRCModel) aDAOModel;
		XGDSRCModel aXGDSRCModel = (XGDSRCModel) oldXGDSRCModel.createCopy();
		aXGDSRCModel.setLabel(null);
		return aXGDSRCModel;
	}

	public boolean checkForDuplicate(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		boolean result = false;
		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aDAOModel;
		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectColumns = "SELECT XGLABEL FROM ";
		String selectTable = ".XGDSRC ";
		String selectWhere = "WHERE XGLABEL = ?";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;

		PreparedStatement prepStmt = aConnection.prepareStatement(sql);

		if (aXGDSRCModel.getLabel() == null) {
			prepStmt.setNull(1, Types.VARCHAR);
		} else {
			prepStmt.setString(1, aXGDSRCModel.getLabel());
		}

		rs = prepStmt.executeQuery();

		while (rs.next()) {
			result = true;
			break;
		}
		rs.close();
		prepStmt.close();
		return result;
	}
}
