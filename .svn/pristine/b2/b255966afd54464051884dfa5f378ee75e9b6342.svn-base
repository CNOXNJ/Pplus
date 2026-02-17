package com.csc.fsg.life.xg.utils.dbm.dao;

import java.sql.*;
import java.util.*;

import javax.sql.DataSource;

import com.csc.fsg.life.dao.dataaccessor.*;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.utils.dbm.model.JoinXGFUNC_XGTLTBL_XGTLCOLModel;

public class JoinXGFUNC_XGTLTBL_XGTLCOLDAO extends DataAccessor {

	/**
	 * @param envKey
	 */
	public JoinXGFUNC_XGTLTBL_XGTLCOLDAO(String envKey) {
		super(envKey);
	}

	public DAOModelCollection<JoinXGFUNC_XGTLTBL_XGTLCOLModel> getList(
			Connection aConnection, List aArrayList) throws SQLException,
			Exception {
		return getList(aConnection, false, aArrayList);
	}

	/**
	 * Gets a list of all variation names.
	 */
	public Map<String, List<String>> getVariationList(Connection aConnection)
			throws SQLException {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();
		String sql = "SELECT F.XGLABEL, T.HANDLER_CLASS "
				+ "FROM "
				+ schemaName
				+ ".XGFUNC F, "
				+ schemaName
				+ ".XGTLTBL T "
				+ "WHERE F.TYPE='L' AND F.XGID = T.FUNCTION_ID AND T.VARIATION <> '' ORDER BY T.VARIATION";

		PreparedStatement prepStmt = aConnection.prepareStatement(sql);
		ResultSet rs = prepStmt.executeQuery();
		Map<String, List<String>> variations = new HashMap<String, List<String>>();
		while (rs.next()) {
			String nextTrans = DAOUtils.getString(rs.getString("XGLABEL"));
			String nextVar = DAOUtils.getString(rs.getString("HANDLER_CLASS"));
			List<String> lvars = variations.get(nextTrans);
			if (lvars == null) {
				lvars = new ArrayList<String>();
				variations.put(nextTrans, lvars);
			}
			lvars.add(nextVar);
		}
		rs.close();
		prepStmt.close();
		return variations;
	}

	public DAOModelCollection<JoinXGFUNC_XGTLTBL_XGTLCOLModel> getList(
			Connection aConnection, boolean byType, List aArrayList)
			throws SQLException, Exception {

		EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
		String schemaName = env.getDbSchema();

		String sql = "SELECT "
				+ schemaName
				+ ".XGFUNC.XGID AS XGFUNC_ID, XGLABEL AS XGFUNC_LABEL, "
				+ schemaName
				+ ".XGFUNC.TYPE AS FUNCTION_TYPE, COMPLEX_IND, "
				+ schemaName
				+ ".XGFUNC.HANDLER_CLASS AS XGFUNC_HANDLER, DESCRIPTION,"
				+ schemaName
				+ ".XGFUNC.EXPRESS_CLASS AS XGEXPRESS_CLASS, DESCRIPTION,"
				+ schemaName
				+ ".XGTLTBL.XGID AS XGTLTBL_ID, FUNCTION_ID, VARIATION, TABLE_NAME, "
				+ schemaName
				+ ".XGTLTBL.HANDLER_CLASS AS XGTLTBL_HANDLER,"
				+ schemaName
				+ ".XGTLCOL.XGID AS XGTLCOL_ID, TABLE_NAME_ID, COLUMN_NAME, DISPLAY_NAME, "
				+ schemaName
				+ ".XGTLCOL.TYPE AS XGTLCOL_TYPE, DATA_TYPE, MAX_LENGTH, EXTERNAL_SYSTEM, EXTERNAL_NAME, LINK_STATUS FROM "
				+ schemaName + ".XGFUNC " + "INNER JOIN " + schemaName
				+ ".XGTLTBL ON (" + schemaName + ".XGFUNC.XGID = " + schemaName
				+ ".XGTLTBL.FUNCTION_ID) " + "INNER JOIN " + schemaName
				+ ".XGTLCOL ON (" + schemaName + ".XGTLTBL.XGID = "
				+ schemaName + ".XGTLCOL.TABLE_NAME_ID) ";

		// By Type or By Label.
		if (byType)
			sql += "WHERE " + schemaName + ".XGFUNC.TYPE = ?  ";
		else
			sql += "WHERE " + schemaName + ".XGFUNC.XGLABEL = ?  ";

		ResultSet rs = null;
		DAOModelCollection<JoinXGFUNC_XGTLTBL_XGTLCOLModel> list = new DAOModelCollection<JoinXGFUNC_XGTLTBL_XGTLCOLModel>(
				new JoinXGFUNC_XGTLTBL_XGTLCOLModel().getModelName());
		PreparedStatement prepStmt = aConnection.prepareStatement(sql);

		// Error check parameters.
		if (aArrayList == null)
			throw new SQLException("Parameter List null.");
		int paramsize = aArrayList.size();
		if (paramsize != 1)
			throw new SQLException("Parameters expected are not sent properly.");

		// Set parameter
		prepStmt.setObject(1, aArrayList.get(0));

		rs = prepStmt.executeQuery();
		while (rs.next()) {
			JoinXGFUNC_XGTLTBL_XGTLCOLModel model = new JoinXGFUNC_XGTLTBL_XGTLCOLModel();
			model.setXgfuncId(DAOUtils.getInteger(rs.getInt("XGFUNC_ID")));
			model.setXgfuncLabel(DAOUtils.getString(rs
					.getString("XGFUNC_LABEL")));
			model.setFunctionType(DAOUtils.getString(rs
					.getString("FUNCTION_TYPE")));
			model
					.setComplexInd(DAOUtils.getString(rs
							.getString("COMPLEX_IND")));
			model.setXgfuncHandler(DAOUtils.getString(rs
					.getString("XGFUNC_HANDLER")));
			model.setXgExpressClass(DAOUtils.getString(rs
					.getString("XGEXPRESS_CLASS")));
			model.setDescription(DAOUtils
					.getString(rs.getString("DESCRIPTION")));
			model.setXgtltblId(DAOUtils.getInteger(rs.getInt("XGTLTBL_ID")));
			model.setFunctionId(DAOUtils.getInteger(rs.getInt("FUNCTION_ID")));
			model.setVariation(DAOUtils.getString(rs.getString("VARIATION")));
			model.setTableName(DAOUtils.getString(rs.getString("TABLE_NAME")));
			model.setXgtltblHandler(DAOUtils.getString(rs
					.getString("XGTLTBL_HANDLER")));
			model.setXgtlcolId(DAOUtils.getInteger(rs.getInt("XGTLCOL_ID")));
			model.setTableNameId(DAOUtils
					.getInteger(rs.getInt("TABLE_NAME_ID")));
			model
					.setColumnName(DAOUtils.getString(rs
							.getString("COLUMN_NAME")));
			model.setDisplayName(DAOUtils.getString(rs
					.getString("DISPLAY_NAME")));
			model.setXgtlcolType(DAOUtils.getString(rs
					.getString("XGTLCOL_TYPE")));
			model.setDataType(DAOUtils.getInteger(rs.getInt("DATA_TYPE")));
			model.setMaxLength(DAOUtils.getInteger(rs.getInt("MAX_LENGTH")));
			model.setExternalSystem(DAOUtils.getString(rs
					.getString("EXTERNAL_SYSTEM")));
			model.setExternalName(DAOUtils.getString(rs
					.getString("EXTERNAL_NAME")));
			model
					.setLinkStatus(DAOUtils.getString(rs
							.getString("LINK_STATUS")));
			model.setModelState(DAOModel.READ_FROM_DB);
			model.setDbCopy((JoinXGFUNC_XGTLTBL_XGTLCOLModel) model
					.createCopy());
			list.add(model);
		}
		rs.close();
		prepStmt.close();
		return list;
	}

	public DAOModelCollection<JoinXGFUNC_XGTLTBL_XGTLCOLModel> getList(
			List aArrayList) throws SQLException, Exception {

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
