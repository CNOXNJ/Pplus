package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.sql.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.dao.model.DAOModelCollection;
import com.csc.fsg.life.xg.db.ConnUtils;
import com.csc.fsg.life.xg.db.EnvironmentBean;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.utils.dbm.model.XGRULEModel;

public class XGRULEDAO extends DataAccessor {

	private static Log log = LogFactory.getLog(XGRULEDAO.class);
	/**
	 * @param envKey
	 */
	public XGRULEDAO(String envKey) {

		super(envKey);
	}

	public int insert(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGRULEModel aXGRULEModel = (XGRULEModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String insertValues = ".XGRULE (XGLABEL, HANDLER_CLASS, EXPRESS_CLASS, TYPE, RULE_LEVEL, COMPLEX_IND, DESCRIPTION) VALUES (?, ?, ?, ?, ?, ?, ?) ";
		String sql = "INSERT INTO " + schemaName + insertValues;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGRULEModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGRULEModel.getLabel());

		if (aXGRULEModel.getHandlerClass() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGRULEModel.getHandlerClass());

		if (aXGRULEModel.getExpressClass() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGRULEModel.getExpressClass());

		if (aXGRULEModel.getType() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGRULEModel.getType());

		if (aXGRULEModel.getRuleLevel() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGRULEModel.getRuleLevel());

		if (aXGRULEModel.getComplexInd() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGRULEModel.getComplexInd());

		if (aXGRULEModel.getDescription() == null)
			prepStmt.setNull(7, Types.VARCHAR);
		else
			prepStmt.setString(7, aXGRULEModel.getDescription());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int insert(DAOModel aDAOModel) throws SQLException, Exception {

		XGRULEModel aXGRULEModel = (XGRULEModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return insert(aConnection, aXGRULEModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int update(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGRULEModel aXGRULEModel = (XGRULEModel) aDAOModel;
		if (!aXGRULEModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String updateSets = ".XGRULE SET XGID = ? , HANDLER_CLASS = ? , EXPRESS_CLASS = ? , TYPE = ? , RULE_LEVEL = ? , COMPLEX_IND = ?, DESCRIPTION = ? WHERE XGLABEL = ? ";
		String sql = "UPDATE " + schemaName + updateSets;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGRULEModel.getId() == null)
			prepStmt.setNull(1, Types.INTEGER);
		else
			prepStmt.setInt(1, aXGRULEModel.getId().intValue());

		if (aXGRULEModel.getHandlerClass() == null)
			prepStmt.setNull(2, Types.VARCHAR);
		else
			prepStmt.setString(2, aXGRULEModel.getHandlerClass());

		if (aXGRULEModel.getExpressClass() == null)
			prepStmt.setNull(3, Types.VARCHAR);
		else
			prepStmt.setString(3, aXGRULEModel.getExpressClass());

		if (aXGRULEModel.getType() == null)
			prepStmt.setNull(4, Types.VARCHAR);
		else
			prepStmt.setString(4, aXGRULEModel.getType());

		if (aXGRULEModel.getRuleLevel() == null)
			prepStmt.setNull(5, Types.VARCHAR);
		else
			prepStmt.setString(5, aXGRULEModel.getRuleLevel());

		if (aXGRULEModel.getComplexInd() == null)
			prepStmt.setNull(6, Types.VARCHAR);
		else
			prepStmt.setString(6, aXGRULEModel.getComplexInd());

		if (aXGRULEModel.getDescription() == null)
			prepStmt.setNull(7, Types.VARCHAR);
		else
			prepStmt.setString(7, aXGRULEModel.getDescription());

		if (aXGRULEModel.getLabel() == null)
			prepStmt.setNull(8, Types.VARCHAR);
		else
			prepStmt.setString(8, aXGRULEModel.getLabel());

		result = prepStmt.executeUpdate();
		prepStmt.close();
		return result;
	}

	public int update(DAOModel aDAOModel) throws SQLException, Exception {

		XGRULEModel aXGRULEModel = (XGRULEModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return update(aConnection, aXGRULEModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public int delete(Connection aConnection, DAOModel aDAOModel)
			throws SQLException, Exception {

		XGRULEModel aXGRULEModel = (XGRULEModel) aDAOModel;
		if (!aXGRULEModel.isPrimaryKeysNotNull())
			throw new SQLException("Primary key field(s) has null value(s)");

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String deleteTable = ".XGRULE ";
		String deleteWhere = "WHERE XGLABEL = ? ";
		String sql = "DELETE FROM " + schemaName + deleteTable + deleteWhere;
		int result = 0;
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aXGRULEModel.getLabel() == null)
			prepStmt.setNull(1, Types.VARCHAR);
		else
			prepStmt.setString(1, aXGRULEModel.getLabel());

		result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		prepStmt.close();
		return result;
	}

	public int delete(DAOModel aDAOModel) throws SQLException, Exception {

		XGRULEModel aXGRULEModel = (XGRULEModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return delete(aConnection, aXGRULEModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public XGRULEModel getRule(DAOModel aDAOModel) throws SQLException,
			Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			XGRULEModel aXGRULEModel = (XGRULEModel) aDAOModel;
			String selectColumns = "SELECT XGID, XGLABEL, HANDLER_CLASS, EXPRESS_CLASS, TYPE, RULE_LEVEL, COMPLEX_IND, DESCRIPTION  FROM ";
			String schemaName = env.getDbSchema();

			String selectTable = ".XGRULE ";
			String selectWhere = "WHERE TYPE = ? AND RULE_LEVEL like ? AND XGLABEL = ? ";
			String sql = selectColumns + schemaName + selectTable + selectWhere;
			PreparedStatement prepStmt = aConnection.prepareStatement(sql);

			if (aXGRULEModel.getType() == null)
				throw new Exception("Must have rule type.");

			prepStmt.setString(1, aXGRULEModel.getType());

			if (aXGRULEModel.getRuleLevel() == null)
				throw new Exception("Must have rule level.");

			prepStmt.setString(2, aXGRULEModel.getRuleLevel());

			if (aXGRULEModel.getLabel() == null)
				throw new Exception("Must have rule label.");

			prepStmt.setString(3, aXGRULEModel.getLabel());

			ResultSet rs = prepStmt.executeQuery();
			rs.next();
			XGRULEModel model = new XGRULEModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setHandlerClass(DAOUtils.getString(rs
					.getString("HANDLER_CLASS")));
			model.setExpressClass(DAOUtils.getString(rs
					.getString("EXPRESS_CLASS")));
			model.setType(DAOUtils.getString(rs.getString("TYPE")));
			model.setRuleLevel(DAOUtils.getString(rs.getString("RULE_LEVEL")));
			model
					.setComplexInd(DAOUtils.getString(rs
							.getString("COMPLEX_IND")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGRULEModel) model.createCopy());

			rs.close();
			prepStmt.close();
			return model;
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGRULEModel> getList(Connection aConnection,
			DAOModel aDAOModel) throws SQLException, Exception {

		XGRULEModel aXGRULEModel = (XGRULEModel) aDAOModel;

		List<String> labels = new ArrayList<String>();
		if (aXGRULEModel.getLabel() == null) {
			return getListByName(aConnection, labels);
		}
		labels.add(aXGRULEModel.getLabel());
		return getListByName(aConnection, labels);
	}

	public DAOModelCollection<XGRULEModel> getListByName(
			Connection aConnection, List<String> labels) throws SQLException {

		String selectColumns = "SELECT XGID, XGLABEL, HANDLER_CLASS, EXPRESS_CLASS, TYPE, RULE_LEVEL, COMPLEX_IND, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGRULE ";

		String selectWhere = "";
		if (labels.size() > 0) {
			int count = 0;
			for (Iterator<String> itt = labels.iterator(); itt.hasNext(); count++) {
				if (count == 0)
					selectWhere = "WHERE XGLABEL  IN ('" + itt.next() + "'";
				else
					selectWhere += ", '" + itt.next() + "'";
			}
			selectWhere += ")";
		}

		String sql = selectColumns + schemaName + selectTable + selectWhere;
		if (log.isDebugEnabled()){
			log.debug("sql: " + sql);
		}

		ResultSet rs = null;
		DAOModelCollection<XGRULEModel> list = new DAOModelCollection<XGRULEModel>(
				new XGRULEModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);

		rs = prepStmt.executeQuery();

		processResults(rs, list);

		rs.close();
		prepStmt.close();
		return list;
	}

	private void processResults(ResultSet rs,
			DAOModelCollection<XGRULEModel> list) throws SQLException {

		while (rs.next()) {
			XGRULEModel model = new XGRULEModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setHandlerClass(DAOUtils.getString(rs
					.getString("HANDLER_CLASS")));
			model.setExpressClass(DAOUtils.getString(rs
					.getString("EXPRESS_CLASS")));
			model.setType(DAOUtils.getString(rs.getString("TYPE")));
			model.setRuleLevel(DAOUtils.getString(rs.getString("RULE_LEVEL")));
			model
					.setComplexInd(DAOUtils.getString(rs
							.getString("COMPLEX_IND")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGRULEModel) model.createCopy());
			list.add(model);
		}
	}

	public DAOModelCollection<XGRULEModel> getList(DAOModel aDAOModel)
			throws SQLException, Exception {

		XGRULEModel aXGRULEModel = (XGRULEModel) aDAOModel;

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection, aXGRULEModel);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	public DAOModelCollection<XGRULEModel> getList(Connection aConnection)
			throws SQLException, Exception {

		String selectColumns = "SELECT XGID, XGLABEL, HANDLER_CLASS, EXPRESS_CLASS, TYPE, RULE_LEVEL, COMPLEX_IND, DESCRIPTION FROM ";

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String selectTable = ".XGRULE ";
		String selectWhere = "WHERE 1 = 1";
		String sql = selectColumns + schemaName + selectTable + selectWhere;
		ResultSet rs = null;
		DAOModelCollection<XGRULEModel> list = new DAOModelCollection<XGRULEModel>(
				new XGRULEModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			XGRULEModel model = new XGRULEModel();
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setId(DAOUtils.getInteger(rs.getInt("XGID")));
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setHandlerClass(DAOUtils.getString(rs
					.getString("HANDLER_CLASS")));
			model.setExpressClass(DAOUtils.getString(rs
					.getString("EXPRESS_CLASS")));
			model.setType(DAOUtils.getString(rs.getString("TYPE")));
			model.setRuleLevel(DAOUtils.getString(rs.getString("RULE_LEVEL")));
			model
					.setComplexInd(DAOUtils.getString(rs
							.getString("COMPLEX_IND")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setDbCopy((XGRULEModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<XGRULEModel> getList() throws SQLException,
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

	public List<String> getLabelList() throws SQLException, Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();
		try {

			String selectColumns = "SELECT XGLABEL FROM ";
			String schemaName = env.getDbSchema();
			String selectTable = ".XGRULE ";
			String selectWhere = "WHERE 1 = 1";
			String sql = selectColumns + schemaName + selectTable + selectWhere;
			ResultSet rs = null;
			List<String> labelList = new ArrayList<String>();
			PreparedStatement prepStmt = aConnection.prepareStatement(sql);
			rs = prepStmt.executeQuery();
			while (rs.next()) {
				labelList.add(rs.getString("XGLABEL").trim());
			}
			rs.close();
			prepStmt.close();
			return labelList;

		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}

	}

	public DAOModelCollection<XGRULEModel> getKeyList() throws SQLException,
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

	public XGRULEModel getCloneModel(DAOModel aDAOModel) {

		XGRULEModel oldXGRULEModel = (XGRULEModel) aDAOModel;
		XGRULEModel aXGRULEModel = (XGRULEModel) oldXGRULEModel.createCopy();
		aXGRULEModel.setLabel(null);
		return aXGRULEModel;
	}
}
