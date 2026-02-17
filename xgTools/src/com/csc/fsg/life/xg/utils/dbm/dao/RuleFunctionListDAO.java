package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;
import java.util.List;

import javax.sql.DataSource;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.RuleFunctionListModel;

public class RuleFunctionListDAO extends DataAccessor {

	/**
	 * @param envKey
	 */
	public RuleFunctionListDAO(String envKey) {
		super(envKey);
	}

	public DAOModelCollection<RuleFunctionListModel> getList(
			Connection aConnection, List aArrayList) throws SQLException,
			Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String sql = "  SELECT " + schemaName + ".XGRULE.XGID, " + schemaName
				+ ".XGRULE.XGLABEL, " + schemaName + ".XGRULE.HANDLER_CLASS, "
				+ schemaName + ".XGRULE.EXPRESS_CLASS, " + schemaName
				+ ".XGRULE.TYPE, " + schemaName + ".XGRULE.RULE_LEVEL, "
				+ schemaName + ".XGRULE.COMPLEX_IND FROM " + schemaName
				+ ".XGRULE   WHERE " + schemaName + ".XGRULE.TYPE = '?'";
		ResultSet rs = null;
		DAOModelCollection<RuleFunctionListModel> list = new DAOModelCollection<RuleFunctionListModel>(
				new RuleFunctionListModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		if (aArrayList == null)
			throw new SQLException("Parameter List null.");
		int paramsize = aArrayList.size();
		if (paramsize != 1)
			throw new SQLException("Parameters expected are not sent properly.");
		for (int i = 1; i <= paramsize; i++) {

			prepStmt.setObject(i, aArrayList.get(i - 1));
		}
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			RuleFunctionListModel model = new RuleFunctionListModel();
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
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setDbCopy((RuleFunctionListModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<RuleFunctionListModel> getList(List aArrayList)
			throws SQLException, Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		DataSource ds = env.getJndiDataSource();
		Connection aConnection = ds.getConnection();

		try {
			return getList(aConnection, aArrayList);
		} catch (SQLException e) {
			throw e;
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}
}
