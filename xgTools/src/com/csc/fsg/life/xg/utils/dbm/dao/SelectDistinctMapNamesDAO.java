package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;

import javax.sql.DataSource;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.SelectDistinctMapNamesModel;

public class SelectDistinctMapNamesDAO extends DataAccessor {

	/**
	 * @param envKey
	 */
	public SelectDistinctMapNamesDAO(String envKey) {
		super(envKey);
	}

	public DAOModelCollection<SelectDistinctMapNamesModel> getList(
			Connection aConnection) throws SQLException, Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String sql = "  SELECT DISTINCT XGLABEL FROM " + schemaName + ".XGMAP";
		ResultSet rs = null;
		DAOModelCollection<SelectDistinctMapNamesModel> list = new DAOModelCollection<SelectDistinctMapNamesModel>(
				new SelectDistinctMapNamesModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		rs = prepStmt.executeQuery();
		while (rs.next()) {
			SelectDistinctMapNamesModel model = new SelectDistinctMapNamesModel();
			model.setLabel(DAOUtils.getString(rs.getString("XGLABEL")));
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setDbCopy((SelectDistinctMapNamesModel) model.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<SelectDistinctMapNamesModel> getList()
			throws SQLException, Exception {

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
}
