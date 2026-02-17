package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;

import javax.sql.DataSource;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.XGFUNCModel;

public class XGFUNCDAO extends DataAccessor {

	/**
	 * @param envKey
	 */
	public XGFUNCDAO(String envKey) {
		super(envKey);
	}

	public int insert(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String insertValues = ".XGFUNC (XGLABEL, TYPE, COMPLEX_IND, HANDLER_CLASS,EXPRESS_CLASS, DESCRIPTION) VALUES (?, ?, ?, ?, ?, ?) ";
		String sql = "INSERT INTO " + schemaName + insertValues;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGFUNCModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGFUNCModel.getLabel());

		if (aXGFUNCModel.getType() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGFUNCModel.getType());

		if (aXGFUNCModel.getComplexInd() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGFUNCModel.getComplexInd());

		if (aXGFUNCModel.getHandlerClass() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGFUNCModel.getHandlerClass());

		if (aXGFUNCModel.getExpressionClass() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGFUNCModel.getExpressionClass());

		if (aXGFUNCModel.getDescription() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGFUNCModel.getDescription());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int insert(DAOModel aDAOModel) throws SQLException, Exception {
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return insert(aConnection, aXGFUNCModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int update(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aDAOModel;
		if (!aXGFUNCModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String updateSets = ".XGFUNC SET" + " XGID = ? , " + " TYPE = ? , "
				+ " COMPLEX_IND = ? , " + " HANDLER_CLASS = ? , "
				+ " EXPRESS_CLASS = ? , " + " DESCRIPTION = ?  "
				+ "WHERE XGLABEL = ?  ";
		String sql = "UPDATE " + schemaName + updateSets;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGFUNCModel.getId() == null)
			prepStmt.setNull(1, Types.INTEGER);
		else
			prepStmt.setInt(1, aXGFUNCModel.getId().intValue());

		if (aXGFUNCModel.getType() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGFUNCModel.getType());

		if (aXGFUNCModel.getComplexInd() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGFUNCModel.getComplexInd());

		if (aXGFUNCModel.getHandlerClass() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGFUNCModel.getHandlerClass());

		if (aXGFUNCModel.getExpressionClass() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGFUNCModel.getExpressionClass());

		if (aXGFUNCModel.getDescription() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGFUNCModel.getDescription());

		if (aXGFUNCModel.getLabel() == null)
			prepStmt.setNull(7, Types.VARCHAR);
		else
			prepStmt.setString(7, aXGFUNCModel.getLabel());

		result = prepStmt.executeUpdate();
		prepStmt.close();
		return result;
	}

	public int update(DAOModel aDAOModel) throws SQLException, Exception {
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return update(aConnection, aXGFUNCModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int delete(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aDAOModel;
		if (!aXGFUNCModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String deleteTable = ".XGFUNC ";
		String deleteWhere = "WHERE XGLABEL = ? ";
		String sql = "DELETE FROM " + schemaName + deleteTable + deleteWhere;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGFUNCModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGFUNCModel.getLabel());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int delete(DAOModel aDAOModel) throws SQLException, Exception {
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return delete(aConnection, aXGFUNCModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGFUNCModel> getList(Connection aConnection,
			DAOModel aDAOModel) throws SQLException, Exception {
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aDAOModel;
		String selectColumns = "SELECT XGID, XGLABEL, TYPE, COMPLEX_IND, HANDLER_CLASS, EXPRESS_CLASS, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGFUNC ";
		String selectWhere = "WHERE XGLABEL = ? ";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGFUNCModel> list = new DAOModelCollection<XGFUNCModel>(
				aXGFUNCModel.getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGFUNCModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGFUNCModel.getLabel());

		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGFUNCModel model = new XGFUNCModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setType(DAOUtils.getString(rs.getString("TYPE")));
			model
					.setComplexInd(DAOUtils.getString(rs
							.getString("COMPLEX_IND")));
			model.setHandlerClass(DAOUtils.getString(rs
					.getString("HANDLER_CLASS")));
			model.setExpressionClass(DAOUtils.getString(rs
					.getString("EXPRESS_CLASS")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGFUNCModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGFUNCModel> getList(DAOModel aDAOModel)
			throws SQLException, Exception {
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection, aXGFUNCModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGFUNCModel> getList(Connection aConnection)
			throws SQLException, Exception {
		String selectColumns = "SELECT XGID, XGLABEL, TYPE, COMPLEX_IND, HANDLER_CLASS, EXPRESS_CLASS, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGFUNC ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGFUNCModel> list = new DAOModelCollection<XGFUNCModel>(
				new XGFUNCModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGFUNCModel model = new XGFUNCModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setType(DAOUtils.getString(rs.getString("TYPE")));
			model
					.setComplexInd(DAOUtils.getString(rs
							.getString("COMPLEX_IND")));
			model.setHandlerClass(DAOUtils.getString(rs
					.getString("HANDLER_CLASS")));
			model.setExpressionClass(DAOUtils.getString(rs
					.getString("EXPRESS_CLASS")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGFUNCModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGFUNCModel> getList() throws SQLException,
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

	public DAOModelCollection<XGFUNCModel> getKeyList(Connection aConnection)
			throws SQLException, Exception {
		String selectColumns = "SELECT XGLABEL FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGFUNC ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGFUNCModel> list = new DAOModelCollection<XGFUNCModel>(
				new XGFUNCModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGFUNCModel model = new XGFUNCModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setDbCopy((XGFUNCModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGFUNCModel> getKeyList() throws SQLException,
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

	public XGFUNCModel getCloneModel(DAOModel aDAOModel) {
		XGFUNCModel oldXGFUNCModel = (XGFUNCModel) aDAOModel;
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) oldXGFUNCModel.createCopy();
		aXGFUNCModel.setLabel(null);
		return aXGFUNCModel;
	}
}
