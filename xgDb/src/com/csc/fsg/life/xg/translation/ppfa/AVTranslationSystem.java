package com.csc.fsg.life.xg.translation.ppfa;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * @author manand This class adds the new system with the translation data.
 */
public class AVTranslationSystem implements ITranslationSystem {

	private List<String> translationNames;
	private String schema = null;
	private String system = null;
	private PPFAAdapterConfig ppfaConfig = null;

	/**
	 * Constructor for AVTranslationSystem.
	 */
	public AVTranslationSystem() {
		super();
		initializeConfig();
		translationNames = new ArrayList<String>();
	}

	private void initializeConfig() {
		// ApplicationContext appContext = new
		// ClassPathXmlApplicationContext("ppfa-adapter-config.xml");
		ppfaConfig = (PPFAAdapterConfig) EnvironmentFactory.getAppContext().getBean("ppfaAdapterConfig");

		this.system = ppfaConfig.getSystemName();
		this.schema = ppfaConfig.getDbSource().getDbSchema();
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationSystem#getSystemName()
	 */
	public String getSystemName() {
		return system;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationSystem#getTranslationNames()
	 */
	public List<String> getTranslationNames() throws XGException {
		if (translationNames.isEmpty())
			populateTranslationNames();
		return translationNames;
	}

	private void populateTranslationNames() throws XGException {
		Connection conn = null;
		PreparedStatement prepStmt = null;
		ResultSet rs = null;
		try {
			EnvironmentBean ppfaEnv = ppfaConfig.getDbSource();
			conn = ppfaEnv.getJndiDataSource().getConnection();
			String sql = "SELECT DISTINCT ALLOW_DEFN FROM " + schema
					+ ".ALLDEF";
			prepStmt = conn.prepareStatement(sql);
			rs = prepStmt.executeQuery();
			while (rs.next()) {
				translationNames.add(rs.getString("ALLOW_DEFN").trim());
			}
		} catch (SQLException e) {
			throw new XGException(e);
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepStmt);
			ConnUtils.releaseConnection(conn);
		}
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationSystem#isModifiable()
	 */
	public boolean isModifiable() {
		return false;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationSystem#getTranslation(String)
	 */
	public ITranslationModel getTranslation(String name) throws XGException {
		AVTranslationModel aAVTransModel = new AVTranslationModel();
		getTransl(name, aAVTransModel);
		return aAVTransModel;
	}

	private void getTransl(String name, AVTranslationModel aAVTransModel)
			throws XGException {
		Connection conn = null;
		List<ITranslationDataRow> avData = new ArrayList<ITranslationDataRow>();
		try {
			EnvironmentBean ppfaEnv = ppfaConfig.getDbSource();
			conn = ppfaEnv.getJndiDataSource().getConnection();
			aAVTransModel.setFunctionName(name);
			getData(conn, name, avData);
			if (avData.isEmpty()) {
				throw new XGException(
						"Translation for given function does not exist");
			}
			aAVTransModel.setInitialData(avData);
		} catch (SQLException e) {
			throw new XGException(e);
		} finally {
			ConnUtils.releaseConnection(conn);
		}
	}

	private void getData(Connection conn, String name,
			List<ITranslationDataRow> avData) throws SQLException {
		String sql = "SELECT DISTINCT " + schema + ".ALLVALS.ACORD_VALUE, "
				+ schema + ".ALLVALS.SYSTEM_VALUE, " + schema
				+ ".ALLVALS.DESCRIPTION FROM " + schema + ".ALLVALS, " + schema
				+ ".ALLDEF   WHERE ( " + schema
				+ ".ALLDEF.ALLOW_DEFN = ? )   AND ( " + schema
				+ ".ALLDEF.ALLOW_ID = " + schema + ".ALLVALS.ALLOW_ID)";
		ResultSet rs = null;
		PreparedStatement prepStmt = null;
		try {
			prepStmt = conn.prepareStatement(sql);
			prepStmt.setObject(1, name);
			rs = prepStmt.executeQuery();
			int j = 1;
			while (rs.next()) {
				AVTranslationDataRow avRow = new AVTranslationDataRow();
				avRow.setRowId(Integer.toString(j));
				List<String> colValues = new ArrayList<String>();
				colValues.add(DAOUtils.getString(rs.getString("ACORD_VALUE")));
				colValues.add(DAOUtils.getString(rs.getString("SYSTEM_VALUE")));
				colValues.add(DAOUtils.getString(rs.getString("DESCRIPTION")));
				avRow.setValue(colValues);
				avData.add(avRow);
				j++;
			}
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepStmt);
		}
	}
}
