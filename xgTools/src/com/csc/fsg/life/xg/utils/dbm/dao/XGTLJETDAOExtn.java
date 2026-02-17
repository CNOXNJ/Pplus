package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;
import java.util.Vector;

import javax.sql.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.dao.model.DAOModelCollection;
import com.csc.fsg.life.xg.db.ConnUtils;
import com.csc.fsg.life.xg.db.EnvironmentBean;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.utils.dbm.model.XGTLJETModel;

public class XGTLJETDAOExtn extends XGTLJETDAO {

	private static Log log = LogFactory.getLog(XGTLJETDAOExtn.class);
	/**
	 * @param envKey
	 */
	public XGTLJETDAOExtn(String envKey) {

		super(envKey);
	}

	public int delete(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGTLJETModel aXGTLJETModel = (XGTLJETModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String deleteTable = ".XGTLJET ";
		String deleteWhere = "WHERE FUNCTN = ? ";
		String sql = "DELETE FROM " + schemaName + deleteTable + deleteWhere;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGTLJETModel.getFunctn() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGTLJETModel.getFunctn());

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
		String selectWhere = "WHERE FUNCTN = ? ";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGTLJETModel> list = new DAOModelCollection<XGTLJETModel>(
				aXGTLJETModel.getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGTLJETModel.getFunctn() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGTLJETModel.getFunctn());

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

	public Vector<Vector<Object>> getList(Connection aConnection,
			String[] columnNames, String funName) throws SQLException,
			Exception {

		StringBuffer sb = new StringBuffer();
		sb.append("SELECT ");
		for (int i = 0; i < columnNames.length; i++) {
			if (i != 0) {
				sb.append(", ");
			}
			sb.append(columnNames[i]);
			if (i == (columnNames.length - 1)) {
				sb.append(" FROM ");
			}
		}
		String selectColumns = sb.toString();

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGTLJET ";
		String selectWhere = "WHERE FUNCTN = ? ";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		if (log.isDebugEnabled()){
			log.debug(sql);
		}
		ResultSet rs = null;
		Vector<Vector<Object>> data = new Vector<Vector<Object>>();
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (funName == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, funName);

		rs = prepStmt.executeQuery();
		Vector<Object> row = null;
		while (rs.next()) {
			row = new Vector<Object>();
			for (int i = 0; i < columnNames.length; i++) {
				row.add(i, rs.getObject(columnNames[i]));
			}
			data.add(row);
		}
		rs.close();
		prepStmt.close();
		return data;
	}

	public Vector<Vector<Object>> getList(String[] columnNames, String funName)
			throws SQLException, Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection, columnNames, funName);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public String getList(Connection aConnection, List<String> columnNames,
			List<String> columnValues, String outColumn, String function)
			throws SQLException, Exception {

		String outValue = null;
		String selectColumns = "SELECT " + outColumn + " FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGTLJET ";
		String selectWhere = "WHERE ";
		StringBuffer sb = new StringBuffer();

		for (int i = 0; i < columnNames.size(); i++) {
			if (i == 0) {
				sb.append(columnNames.get(i)).append(" = '").append(
						columnValues.get(i)).append("'");
			} else {
				sb.append(" AND ").append(columnNames.get(i)).append(" = '")
						.append(columnValues.get(i)).append("'");
			}
		}
		sb.append(" AND FUNCTN ='").append(function).append("'");

		String sql = selectColumns + schemaName + selectTable + selectWhere
				+ sb.toString();
		ResultSet rs = null;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();

		while (rs.next()) {
			outValue = rs.getString(outColumn);
		}
		rs.close();
		prepStmt.close();
		return outValue;
	}

	public String getList(List<String> columnNames, List<String> columnValues,
			String outColumn, String function) throws SQLException, Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection, columnNames, columnValues, outColumn,
					function);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int insertBatch(Connection connection, List<XGTLJETModel> insertList)
			throws SQLException {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String insertValues = ".XGTLJET (FUNCTN, PARM_FIELD_01, PARM_FIELD_02, PARM_FIELD_03, PARM_FIELD_04, PARM_FIELD_05, PARM_FIELD_06, PARM_FIELD_07, PARM_FIELD_08, PARM_FIELD_09, PARM_FIELD_10, LAST_CHNG_DT, LAST_CHNG_USER) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) ";
		String sql = "INSERT INTO " + schemaName + insertValues;
		int result = 0;
		PreparedStatement prepStmt = connection.prepareStatement(sql);

		for (int i = 0; i < insertList.size(); i++) {
			XGTLJETModel aXGTLJETModel = insertList.get(i);
			setValues(prepStmt, aXGTLJETModel);
			prepStmt.addBatch();
		}
		int results[] = prepStmt.executeBatch();

		for (int i = 0; i < results.length; i++) {
			if (results[i] == SUCCESS_NO_INFO || results[i] >= 0) {
				result++;
			} else {
				if (results[i] == EXECUTE_FAILED) {
					throw new SQLException("Batch update of JET table failed");
				}
			}
		}
		prepStmt.close();
		return result;
	}

	private void setValues(PreparedStatement prepStmt,
			XGTLJETModel aXGTLJETModel) throws SQLException {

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
	}
}
