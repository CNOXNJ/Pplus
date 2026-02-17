package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;

import javax.sql.DataSource;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.XGCIPModel;

public class XGCIPDAO extends DataAccessor {

	public XGCIPDAO() {
	}

	/**
	 * @param envKey
	 */
	public XGCIPDAO(String envKey) {
		super(envKey);
	}

	public int insert(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {
		XGCIPModel aXGCIPModel = (XGCIPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String insertValues = ".XGCIP (COPYBOOK_ID, FIELD_ID, FIELD_NAME, PARENT_FIELD_ID, FIELD_TYPE, FIELD_OFFSET, DATA_LTH, DATA_TYPE, DATA_SCALE, NUM_OF_OCCURS, REDEF_FIELD_ID) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
		String sql = "INSERT INTO " + schemaName + insertValues;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGCIPModel.getCopybookId() == null)
			prepStmt.setNull(1, Types.INTEGER);
		else
			prepStmt.setInt(1, aXGCIPModel.getCopybookId().intValue());

		if (aXGCIPModel.getFieldId() == null)
			prepStmt.setNull(2, Types.INTEGER);
		else
			prepStmt.setInt(2, aXGCIPModel.getFieldId().intValue());

		if (aXGCIPModel.getFieldName() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGCIPModel.getFieldName());

		if (aXGCIPModel.getParentFieldId() == null)
			prepStmt.setNull(4, Types.INTEGER);
		else
			prepStmt.setInt(4, aXGCIPModel.getParentFieldId().intValue());

		if (aXGCIPModel.getFieldType() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGCIPModel.getFieldType());

		if (aXGCIPModel.getFieldOffset() == null)
			prepStmt.setNull(6, Types.INTEGER);
		else
			prepStmt.setInt(6, aXGCIPModel.getFieldOffset().intValue());

		if (aXGCIPModel.getDataLth() == null)
			prepStmt.setNull(7, Types.INTEGER);
		else
			prepStmt.setInt(7, aXGCIPModel.getDataLth().intValue());

		if (aXGCIPModel.getDataType() == null)
			prepStmt.setNull(8, Types.VARCHAR);
		else
			prepStmt.setString(8, aXGCIPModel.getDataType());

		if (aXGCIPModel.getDataScale() == null)
			prepStmt.setNull(9, Types.INTEGER);
		else
			prepStmt.setInt(9, aXGCIPModel.getDataScale().intValue());

		if (aXGCIPModel.getNumOfOccurs() == null)
			prepStmt.setNull(10, Types.INTEGER);
		else
			prepStmt.setInt(10, aXGCIPModel.getNumOfOccurs().intValue());

		if (aXGCIPModel.getRedefFieldId() == null)
			prepStmt.setNull(11, Types.INTEGER);
		else
			prepStmt.setInt(11, aXGCIPModel.getRedefFieldId().intValue());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int insert(DAOModel aDAOModel) throws SQLException, Exception {
		XGCIPModel aXGCIPModel = (XGCIPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return insert(aConnection, aXGCIPModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int update(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {
		XGCIPModel aXGCIPModel = (XGCIPModel) aDAOModel;
		if (!aXGCIPModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String updateSets = ".XGCIP SET" + " FIELD_NAME = ? , "
				+ " PARENT_FIELD_ID = ? , " + " FIELD_TYPE = ? , "
				+ " FIELD_OFFSET = ? , " + " DATA_LTH = ? , "
				+ " DATA_TYPE = ? , " + " DATA_SCALE = ? , "
				+ " NUM_OF_OCCURS = ? , " + " REDEF_FIELD_ID = ?  "
				+ "WHERE COPYBOOK_ID = ?  AND " + "FIELD_ID = ?  ";
		String sql = "UPDATE " + schemaName + updateSets;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGCIPModel.getFieldName() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGCIPModel.getFieldName());

		if (aXGCIPModel.getParentFieldId() == null)
			prepStmt.setNull(2, Types.INTEGER);
		else
			prepStmt.setInt(2, aXGCIPModel.getParentFieldId().intValue());

		if (aXGCIPModel.getFieldType() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGCIPModel.getFieldType());

		if (aXGCIPModel.getFieldOffset() == null)
			prepStmt.setNull(4, Types.INTEGER);
		else
			prepStmt.setInt(4, aXGCIPModel.getFieldOffset().intValue());

		if (aXGCIPModel.getDataLth() == null)
			prepStmt.setNull(5, Types.INTEGER);
		else
			prepStmt.setInt(5, aXGCIPModel.getDataLth().intValue());

		if (aXGCIPModel.getDataType() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGCIPModel.getDataType());

		if (aXGCIPModel.getDataScale() == null)
			prepStmt.setNull(7, Types.INTEGER);
		else
			prepStmt.setInt(7, aXGCIPModel.getDataScale().intValue());

		if (aXGCIPModel.getNumOfOccurs() == null)
			prepStmt.setNull(8, Types.INTEGER);
		else
			prepStmt.setInt(8, aXGCIPModel.getNumOfOccurs().intValue());

		if (aXGCIPModel.getRedefFieldId() == null)
			prepStmt.setNull(9, Types.INTEGER);
		else
			prepStmt.setInt(9, aXGCIPModel.getRedefFieldId().intValue());

		if (aXGCIPModel.getCopybookId() == null)
			prepStmt.setNull(10, Types.INTEGER);
		else
			prepStmt.setInt(10, aXGCIPModel.getCopybookId().intValue());

		if (aXGCIPModel.getFieldId() == null)
			prepStmt.setNull(11, Types.INTEGER);
		else
			prepStmt.setInt(11, aXGCIPModel.getFieldId().intValue());

		result = prepStmt.executeUpdate();
		prepStmt.close();
		return result;
	}

	public int update(DAOModel aDAOModel) throws SQLException, Exception {
		XGCIPModel aXGCIPModel = (XGCIPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return update(aConnection, aXGCIPModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int delete(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {
		XGCIPModel aXGCIPModel = (XGCIPModel) aDAOModel;
		if (!aXGCIPModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String deleteTable = ".XGCIP ";
		String deleteWhere = "WHERE COPYBOOK_ID = ?  AND " + "FIELD_ID = ? ";
		String sql = "DELETE FROM " + schemaName + deleteTable + deleteWhere;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGCIPModel.getCopybookId() == null)
			prepStmt.setNull(1, Types.INTEGER);
		else
			prepStmt.setInt(1, aXGCIPModel.getCopybookId().intValue());

		if (aXGCIPModel.getFieldId() == null)
			prepStmt.setNull(2, Types.INTEGER);
		else
			prepStmt.setInt(2, aXGCIPModel.getFieldId().intValue());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int delete(DAOModel aDAOModel) throws SQLException, Exception {
		XGCIPModel aXGCIPModel = (XGCIPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return delete(aConnection, aXGCIPModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGCIPModel> getList(Connection aConnection,
			DAOModel aDAOModel) throws SQLException, Exception {
		XGCIPModel aXGCIPModel = (XGCIPModel) aDAOModel;
		String selectColumns = "SELECT COPYBOOK_ID, FIELD_ID, FIELD_NAME, PARENT_FIELD_ID, FIELD_TYPE, FIELD_OFFSET, DATA_LTH, DATA_TYPE, DATA_SCALE, NUM_OF_OCCURS, REDEF_FIELD_ID FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGCIP ";
		String selectWhere = "WHERE COPYBOOK_ID = ?  AND " + "FIELD_ID = ? ";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGCIPModel> list = new DAOModelCollection<XGCIPModel>(
				aXGCIPModel.getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGCIPModel.getCopybookId() == null)
			prepStmt.setNull(1, Types.INTEGER);
		else
			prepStmt.setInt(1, aXGCIPModel.getCopybookId().intValue());

		if (aXGCIPModel.getFieldId() == null)
			prepStmt.setNull(2, Types.INTEGER);
		else
			prepStmt.setInt(2, aXGCIPModel.getFieldId().intValue());

		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGCIPModel model = new XGCIPModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setCopybookId(DAOUtils.getInteger(rs.getInt("COPYBOOK_ID")));
			model.setFieldId(DAOUtils.getInteger(rs.getInt("FIELD_ID")));
			model.setFieldName(DAOUtils.getString(rs.getString("FIELD_NAME")));
			model.setParentFieldId(DAOUtils.getInteger(rs
					.getInt("PARENT_FIELD_ID")));
			model.setFieldType(DAOUtils.getString(rs.getString("FIELD_TYPE")));
			model
					.setFieldOffset(DAOUtils.getInteger(rs
							.getInt("FIELD_OFFSET")));
			model.setDataLth(DAOUtils.getInteger(rs.getInt("DATA_LTH")));
			model.setDataType(DAOUtils.getString(rs.getString("DATA_TYPE")));
			model.setDataScale(DAOUtils.getInteger(rs.getInt("DATA_SCALE")));
			model.setNumOfOccurs(DAOUtils
					.getInteger(rs.getInt("NUM_OF_OCCURS")));
			model.setRedefFieldId(DAOUtils.getInteger(rs
					.getInt("REDEF_FIELD_ID")));
			model.setDbCopy((XGCIPModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGCIPModel> getList(DAOModel aDAOModel)
			throws SQLException, Exception {
		XGCIPModel aXGCIPModel = (XGCIPModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection, aXGCIPModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGCIPModel> getList(Connection aConnection)
			throws SQLException, Exception {
		String selectColumns = "SELECT COPYBOOK_ID, FIELD_ID, FIELD_NAME, PARENT_FIELD_ID, FIELD_TYPE, FIELD_OFFSET, DATA_LTH, DATA_TYPE, DATA_SCALE, NUM_OF_OCCURS, REDEF_FIELD_ID FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGCIP ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGCIPModel> list = new DAOModelCollection<XGCIPModel>(
				new XGCIPModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGCIPModel model = new XGCIPModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setCopybookId(DAOUtils.getInteger(rs.getInt("COPYBOOK_ID")));
			model.setFieldId(DAOUtils.getInteger(rs.getInt("FIELD_ID")));
			model.setFieldName(DAOUtils.getString(rs.getString("FIELD_NAME")));
			model.setParentFieldId(DAOUtils.getInteger(rs
					.getInt("PARENT_FIELD_ID")));
			model.setFieldType(DAOUtils.getString(rs.getString("FIELD_TYPE")));
			model
					.setFieldOffset(DAOUtils.getInteger(rs
							.getInt("FIELD_OFFSET")));
			model.setDataLth(DAOUtils.getInteger(rs.getInt("DATA_LTH")));
			model.setDataType(DAOUtils.getString(rs.getString("DATA_TYPE")));
			model.setDataScale(DAOUtils.getInteger(rs.getInt("DATA_SCALE")));
			model.setNumOfOccurs(DAOUtils
					.getInteger(rs.getInt("NUM_OF_OCCURS")));
			model.setRedefFieldId(DAOUtils.getInteger(rs
					.getInt("REDEF_FIELD_ID")));
			model.setDbCopy((XGCIPModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGCIPModel> getList() throws SQLException,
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

	public DAOModelCollection<XGCIPModel> getKeyList(Connection aConnection)
			throws SQLException, Exception {
		String selectColumns = "SELECT COPYBOOK_ID, FIELD_ID FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGCIP ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGCIPModel> list = new DAOModelCollection<XGCIPModel>(
				new XGCIPModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGCIPModel model = new XGCIPModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setCopybookId(DAOUtils.getInteger(rs.getInt("COPYBOOK_ID")));
			model.setFieldId(DAOUtils.getInteger(rs.getInt("FIELD_ID")));
			model.setDbCopy((XGCIPModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGCIPModel> getKeyList() throws SQLException,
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

	public XGCIPModel getCloneModel(DAOModel aDAOModel) {
		XGCIPModel oldXGCIPModel = (XGCIPModel) aDAOModel;
		XGCIPModel aXGCIPModel = (XGCIPModel) oldXGCIPModel.createCopy();
		aXGCIPModel.setCopybookId(null);
		aXGCIPModel.setFieldId(null);
		return aXGCIPModel;
	}
}
