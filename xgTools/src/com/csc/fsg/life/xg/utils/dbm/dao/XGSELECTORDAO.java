package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.XGSELECTORModel;

public class XGSELECTORDAO extends DataAccessor {

	public XGSELECTORDAO() {
	}

	/**
	 * @param envKey
	 */
	public XGSELECTORDAO(String envKey) {
		super(envKey);
	}

	public int insert(Connection aConnection, DAOModel aDAOModel)
			throws SQLException {
		XGSELECTORModel aXGSELECTORModel = (XGSELECTORModel) aDAOModel;
		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();
		String insertValues = ".XGSEL (DATA_SOURCE_ID, SOURCE_PATH, TARGET_PATH, SELECTOR_TYPE, SELECTOR_FUNCTN) VALUES (?, ?, ?, ?, ?) ";
		String sql = "INSERT INTO " + schemaName + insertValues;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);

		if (aXGSELECTORModel.getDataSourceId() == null)
			prepStmt.setInt(1, DAOUtils.getDefaultInteger());
		else
			prepStmt.setInt(1, aXGSELECTORModel.getDataSourceId().intValue());

		if (aXGSELECTORModel.getSourcePath() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGSELECTORModel.getSourcePath());

		if (aXGSELECTORModel.getTargetPath() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGSELECTORModel.getTargetPath());

		if (aXGSELECTORModel.getSelectorType() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGSELECTORModel.getSelectorType());

		if (aXGSELECTORModel.getSelectorFunctn() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGSELECTORModel.getSelectorFunctn());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int update(Connection aConnection, DAOModel aDAOModel, String aString)
			throws SQLException {
		XGSELECTORModel aXGSELECTORModel = (XGSELECTORModel) aDAOModel;
		if (!aXGSELECTORModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");
		if (hasChangedSinceLastRead(aConnection, aXGSELECTORModel.getDbCopy(),
				aString))
			throw new SQLException("Cannot Update Obsolete Data.");
		String schemaName = aString;
		String updateSets = ".XGSEL SET" + " DATA_SOURCE_ID = ? , "
				+ " SOURCE_PATH = ? , " + " TARGET_PATH = ? , "
				+ " SELECTOR_TYPE = ? , " + " SELECTOR_FUNCTN = ?  "
				+ "WHERE XGID = ? ";
		String sql = "UPDATE " + schemaName + updateSets;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGSELECTORModel.getDataSourceId() == null)
			prepStmt.setInt(1, DAOUtils.getDefaultInteger());
		else
			prepStmt.setInt(1, aXGSELECTORModel.getDataSourceId().intValue());

		if (aXGSELECTORModel.getSourcePath() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGSELECTORModel.getSourcePath());

		if (aXGSELECTORModel.getTargetPath() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGSELECTORModel.getTargetPath());

		if (aXGSELECTORModel.getSelectorType() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGSELECTORModel.getSelectorType());

		if (aXGSELECTORModel.getSelectorFunctn() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGSELECTORModel.getSelectorFunctn());

		if (aXGSELECTORModel.getXgid() == null)
			prepStmt.setInt(6, DAOUtils.getDefaultInteger());
		else
			prepStmt.setInt(6, aXGSELECTORModel.getXgid().intValue());

		result = prepStmt.executeUpdate();
		prepStmt.close();
		return result;
	}

	public int delete(Connection aConnection, DAOModel aDAOModel, String aString)
			throws SQLException {
		XGSELECTORModel aXGSELECTORModel = (XGSELECTORModel) aDAOModel;
		if (!aXGSELECTORModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");
		String schemaName = aString;
		String deleteTable = ".XGSEL ";
		String deleteWhere = "WHERE XGID = ? ";
		String sql = "DELETE FROM " + schemaName + deleteTable + deleteWhere;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGSELECTORModel.getXgid() == null)
			prepStmt.setInt(1, DAOUtils.getDefaultInteger());
		else
			prepStmt.setInt(1, aXGSELECTORModel.getXgid().intValue());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public DAOModelCollection<XGSELECTORModel> getList(Connection aConnection,
			DAOModel aDAOModel, String aString) throws SQLException {
		XGSELECTORModel aXGSELECTORModel = (XGSELECTORModel) aDAOModel;
		String selectColumns = "SELECT XGID, DATA_SOURCE_ID, SOURCE_PATH, TARGET_PATH, SELECTOR_TYPE, SELECTOR_FUNCTN FROM ";
		String schemaName = aString;
		String selectTable = ".XGSEL ";
		String selectWhere = "WHERE XGID = ? ";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGSELECTORModel> list = new DAOModelCollection<XGSELECTORModel>(
				aXGSELECTORModel.getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGSELECTORModel.getXgid() == null)
			prepStmt.setInt(1, DAOUtils.getDefaultInteger());
		else
			prepStmt.setInt(1, aXGSELECTORModel.getXgid().intValue());

		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGSELECTORModel model = new XGSELECTORModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setXgid(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setDataSourceId(DAOUtils.getInteger(rs
					.getInt("DATA_SOURCE_ID")));
			model
					.setSourcePath(DAOUtils.getString(rs
							.getString("SOURCE_PATH")));
			model
					.setTargetPath(DAOUtils.getString(rs
							.getString("TARGET_PATH")));
			model.setSelectorType(DAOUtils.getString(rs
					.getString("SELECTOR_TYPE")));
			model.setSelectorFunctn(DAOUtils.getString(rs
					.getString("SELECTOR_FUNCTN")));
			model.setDbCopy((XGSELECTORModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGSELECTORModel> getList(Connection aConnection,
			Integer dataSource) throws SQLException {
		String selectColumns = "SELECT XGID, DATA_SOURCE_ID, SOURCE_PATH, TARGET_PATH, SELECTOR_TYPE, SELECTOR_FUNCTN FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGSEL ";
		// String selectWhere = "WHERE 1 = 1";
		String selectWhere = "WHERE DATA_SOURCE_ID  = " + dataSource + " ";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGSELECTORModel> list = new DAOModelCollection<XGSELECTORModel>(
				new XGSELECTORModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGSELECTORModel model = new XGSELECTORModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setXgid(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setDataSourceId(DAOUtils.getInteger(rs
					.getInt("DATA_SOURCE_ID")));
			model
					.setSourcePath(DAOUtils.getString(rs
							.getString("SOURCE_PATH")));
			model
					.setTargetPath(DAOUtils.getString(rs
							.getString("TARGET_PATH")));
			model.setSelectorType(DAOUtils.getString(rs
					.getString("SELECTOR_TYPE")));
			model.setSelectorFunctn(DAOUtils.getString(rs
					.getString("SELECTOR_FUNCTN")));
			model.setDbCopy((XGSELECTORModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGSELECTORModel> getKeyList(
			Connection aConnection, String aString) throws SQLException {
		String selectColumns = "SELECT XGID FROM ";
		String schemaName = aString;
		String selectTable = ".XGSEL ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGSELECTORModel> list = new DAOModelCollection<XGSELECTORModel>(
				new XGSELECTORModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGSELECTORModel model = new XGSELECTORModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setXgid(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setDbCopy((XGSELECTORModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public XGSELECTORModel getCloneModel(DAOModel aDAOModel, String aString) {
		XGSELECTORModel oldXGSELECTORModel = (XGSELECTORModel) aDAOModel;
		XGSELECTORModel aXGSELECTORModel = (XGSELECTORModel) oldXGSELECTORModel
				.createCopy();
		aXGSELECTORModel.setXgid(null);
		return aXGSELECTORModel;
	}

	public boolean hasChangedSinceLastRead(Connection aConnection,
			DAOModel aDAOModel, String aString) throws SQLException {
		boolean hasChanged = false;
		XGSELECTORModel aXGSELECTORModel = (XGSELECTORModel) aDAOModel;
		String selectColumns = "SELECT  COUNT(*)  FROM ";
		String schemaName = aString;
		String selectTable = ".XGSEL ";
		String selectWhere = "WHERE XGID = ?  AND " + " TIME_STAMP = ?";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		// DAOModelCollection list = new DAOModelCollection(
		// aXGSELECTORModel.getModelName() );
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGSELECTORModel.getXgid() == null)
			prepStmt.setInt(1, DAOUtils.getDefaultInteger());
		else
			prepStmt.setInt(1, aXGSELECTORModel.getXgid().intValue());

		rs = prepStmt.executeQuery();
		while (rs.next()) {
			if (rs.getInt(1) != 1)
				hasChanged = true;
		}
		rs.close();
		prepStmt.close();
		return hasChanged;
	}
}
