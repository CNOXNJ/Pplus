package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;

import javax.sql.DataSource;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.XGTLJETModel;

public class XGTLJETDAO extends DataAccessor {

	public XGTLJETDAO() {

	}

	/**
	 * @param envKey
	 */
	public XGTLJETDAO(String envKey) {

		super(envKey);
	}

	public int insert(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String insertValues = ".XGTLJET (FUNCTN, PARM_FIELD_01, PARM_FIELD_02, PARM_FIELD_03, PARM_FIELD_04, PARM_FIELD_05, PARM_FIELD_06, PARM_FIELD_07, PARM_FIELD_08, PARM_FIELD_09, PARM_FIELD_10, LAST_CHNG_DT, LAST_CHNG_USER) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? ) ";
		String sql = "INSERT INTO " + schemaName + insertValues;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGTLJETModel.getFunctn() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGTLJETModel.getFunctn());

		if (aXGTLJETModel.getParmField01() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGTLJETModel.getParmField01());

		if (aXGTLJETModel.getParmField02() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGTLJETModel.getParmField02());

		if (aXGTLJETModel.getParmField03() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGTLJETModel.getParmField03());

		if (aXGTLJETModel.getParmField04() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGTLJETModel.getParmField04());

		if (aXGTLJETModel.getParmField05() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGTLJETModel.getParmField05());

		if (aXGTLJETModel.getParmField06() == null)
			prepStmt.setNull(7, Types.VARCHAR);
		else
			prepStmt.setString(7, aXGTLJETModel.getParmField06());

		if (aXGTLJETModel.getParmField07() == null)
			prepStmt.setNull(8, Types.VARCHAR);
		else
			prepStmt.setString(8, aXGTLJETModel.getParmField07());

		if (aXGTLJETModel.getParmField08() == null)
			prepStmt.setNull(9, Types.VARCHAR);
		else
			prepStmt.setString(9, aXGTLJETModel.getParmField08());

		if (aXGTLJETModel.getParmField09() == null)
			prepStmt.setNull(10, Types.VARCHAR);
		else
			prepStmt.setString(10, aXGTLJETModel.getParmField09());

		if (aXGTLJETModel.getParmField10() == null)
			prepStmt.setNull(11, Types.VARCHAR);
		else
			prepStmt.setString(11, aXGTLJETModel.getParmField10());

		if (aXGTLJETModel.getLastChngDt() == null)
			prepStmt.setNull(12, Types.DATE);
		else
			prepStmt.setDate(12, aXGTLJETModel.getLastChngDt());

		if (aXGTLJETModel.getLastChngUser() == null)
			prepStmt.setNull(13, Types.VARCHAR);
		else
			prepStmt.setString(13, aXGTLJETModel.getLastChngUser());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int insert(DAOModel aDAOModel) throws SQLException, Exception {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return insert(aConnection, aXGTLJETModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int update(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aDAOModel;
		if (!aXGTLJETModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String updateSets = ".XGTLJET SET" + " FUNCTN = ? , "
				+ " PARM_FIELD_01 = ? , " + " PARM_FIELD_02 = ? , "
				+ " PARM_FIELD_03 = ? , " + " PARM_FIELD_04 = ? , "
				+ " PARM_FIELD_05 = ? , " + " PARM_FIELD_06 = ? , "
				+ " PARM_FIELD_07 = ? , " + " PARM_FIELD_08 = ? , "
				+ " PARM_FIELD_09 = ? , " + " PARM_FIELD_10 = ? , "
				+ " LAST_CHNG_DT = ? , " + " LAST_CHNG_USER = ?  "
				+ "WHERE XGID = ?  ";
		String sql = "UPDATE " + schemaName + updateSets;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGTLJETModel.getFunctn() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGTLJETModel.getFunctn());

		if (aXGTLJETModel.getParmField01() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGTLJETModel.getParmField01());

		if (aXGTLJETModel.getParmField02() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGTLJETModel.getParmField02());

		if (aXGTLJETModel.getParmField03() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGTLJETModel.getParmField03());

		if (aXGTLJETModel.getParmField04() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGTLJETModel.getParmField04());

		if (aXGTLJETModel.getParmField05() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGTLJETModel.getParmField05());

		if (aXGTLJETModel.getParmField06() == null)
			prepStmt.setNull(7, Types.VARCHAR);
		else
			prepStmt.setString(7, aXGTLJETModel.getParmField06());

		if (aXGTLJETModel.getParmField07() == null)
			prepStmt.setNull(8, Types.VARCHAR);
		else
			prepStmt.setString(8, aXGTLJETModel.getParmField07());

		if (aXGTLJETModel.getParmField08() == null)
			prepStmt.setNull(9, Types.VARCHAR);
		else
			prepStmt.setString(9, aXGTLJETModel.getParmField08());

		if (aXGTLJETModel.getParmField09() == null)
			prepStmt.setNull(10, Types.VARCHAR);
		else
			prepStmt.setString(10, aXGTLJETModel.getParmField09());

		if (aXGTLJETModel.getParmField10() == null)
			prepStmt.setNull(11, Types.VARCHAR);
		else
			prepStmt.setString(11, aXGTLJETModel.getParmField10());

		if (aXGTLJETModel.getLastChngDt() == null)
			prepStmt.setNull(12, Types.DATE);
		else
			prepStmt.setDate(12, aXGTLJETModel.getLastChngDt());

		if (aXGTLJETModel.getLastChngUser() == null)
			prepStmt.setNull(13, Types.VARCHAR);
		else
			prepStmt.setString(13, aXGTLJETModel.getLastChngUser());

		if (aXGTLJETModel.getId() == null)
			prepStmt.setNull(14, Types.INTEGER);
		else
			prepStmt.setInt(14, aXGTLJETModel.getId().intValue());

		result = prepStmt.executeUpdate();
		prepStmt.close();
		return result;
	}

	public int update(DAOModel aDAOModel) throws SQLException, Exception {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return update(aConnection, aXGTLJETModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int delete(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aDAOModel;
		if (!aXGTLJETModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String deleteTable = ".XGTLJET ";
		String deleteWhere = "WHERE XGID = ? ";
		String sql = "DELETE FROM " + schemaName + deleteTable + deleteWhere;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGTLJETModel.getId() == null)
			prepStmt.setNull(1, Types.INTEGER);
		else
			prepStmt.setInt(1, aXGTLJETModel.getId().intValue());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int delete(DAOModel aDAOModel) throws SQLException, Exception {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return delete(aConnection, aXGTLJETModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGTLJETModel> getList(Connection aConnection,
			DAOModel aDAOModel) throws SQLException, Exception {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aDAOModel;
		String selectColumns = "SELECT XGID, FUNCTN, PARM_FIELD_01, PARM_FIELD_02, PARM_FIELD_03, PARM_FIELD_04, PARM_FIELD_05, PARM_FIELD_06, PARM_FIELD_07, PARM_FIELD_08, PARM_FIELD_09, PARM_FIELD_10, LAST_CHNG_DT, LAST_CHNG_USER FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGTLJET ";
		String selectWhere = "WHERE XGID = ? ";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGTLJETModel> list = new DAOModelCollection<XGTLJETModel>(
				aXGTLJETModel.getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGTLJETModel.getId() == null)
			prepStmt.setNull(1, Types.INTEGER);
		else
			prepStmt.setInt(1, aXGTLJETModel.getId().intValue());

		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGTLJETModel model = new XGTLJETModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setFunctn(DAOUtils.getString(rs.getString("FUNCTN")));
			model.setParmField01(DAOUtils.getString(rs
					.getString("PARM_FIELD_01")));
			model.setParmField02(DAOUtils.getString(rs
					.getString("PARM_FIELD_02")));
			model.setParmField03(DAOUtils.getString(rs
					.getString("PARM_FIELD_03")));
			model.setParmField04(DAOUtils.getString(rs
					.getString("PARM_FIELD_04")));
			model.setParmField05(DAOUtils.getString(rs
					.getString("PARM_FIELD_05")));
			model.setParmField06(DAOUtils.getString(rs
					.getString("PARM_FIELD_06")));
			model.setParmField07(DAOUtils.getString(rs
					.getString("PARM_FIELD_07")));
			model.setParmField08(DAOUtils.getString(rs
					.getString("PARM_FIELD_08")));
			model.setParmField09(DAOUtils.getString(rs
					.getString("PARM_FIELD_09")));
			model.setParmField10(DAOUtils.getString(rs
					.getString("PARM_FIELD_10")));
			model.setLastChngDt(rs.getDate("LAST_CHNG_DT"));
			model.setLastChngUser(DAOUtils.getString(rs
					.getString("LAST_CHNG_USER")));
			model.setDbCopy((XGTLJETModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGTLJETModel> getList(DAOModel aDAOModel)
			throws SQLException, Exception {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection, aXGTLJETModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGTLJETModel> getList(Connection aConnection)
			throws SQLException, Exception {

		String selectColumns = "SELECT XGID, FUNCTN, PARM_FIELD_01, PARM_FIELD_02, PARM_FIELD_03, PARM_FIELD_04, PARM_FIELD_05, PARM_FIELD_06, PARM_FIELD_07, PARM_FIELD_08, PARM_FIELD_09, PARM_FIELD_10, LAST_CHNG_DT, LAST_CHNG_USER FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGTLJET ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGTLJETModel> list = new DAOModelCollection<XGTLJETModel>(
				new XGTLJETModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGTLJETModel model = new XGTLJETModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setFunctn(DAOUtils.getString(rs.getString("FUNCTN")));
			model.setParmField01(DAOUtils.getString(rs
					.getString("PARM_FIELD_01")));
			model.setParmField02(DAOUtils.getString(rs
					.getString("PARM_FIELD_02")));
			model.setParmField03(DAOUtils.getString(rs
					.getString("PARM_FIELD_03")));
			model.setParmField04(DAOUtils.getString(rs
					.getString("PARM_FIELD_04")));
			model.setParmField05(DAOUtils.getString(rs
					.getString("PARM_FIELD_05")));
			model.setParmField06(DAOUtils.getString(rs
					.getString("PARM_FIELD_06")));
			model.setParmField07(DAOUtils.getString(rs
					.getString("PARM_FIELD_07")));
			model.setParmField08(DAOUtils.getString(rs
					.getString("PARM_FIELD_08")));
			model.setParmField09(DAOUtils.getString(rs
					.getString("PARM_FIELD_09")));
			model.setParmField10(DAOUtils.getString(rs
					.getString("PARM_FIELD_10")));
			model.setLastChngDt(rs.getDate("LAST_CHNG_DT"));
			model.setLastChngUser(DAOUtils.getString(rs
					.getString("LAST_CHNG_USER")));
			model.setDbCopy((XGTLJETModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGTLJETModel> getList() throws SQLException,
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

	public DAOModelCollection<XGTLJETModel> getKeyList(Connection aConnection)
			throws SQLException, Exception {

		String selectColumns = "SELECT XGID FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGTLJET ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGTLJETModel> list = new DAOModelCollection<XGTLJETModel>(
				new XGTLJETModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGTLJETModel model = new XGTLJETModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setDbCopy((XGTLJETModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGTLJETModel> getKeyList() throws SQLException,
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

	public XGTLJETModel getCloneModel(DAOModel aDAOModel) {

		XGTLJETModel oldXGTLJETModel = (XGTLJETModel) aDAOModel;
		XGTLJETModel aXGTLJETModel = (XGTLJETModel) oldXGTLJETModel
				.createCopy();
		aXGTLJETModel.setId(null);
		return aXGTLJETModel;
	}
}
