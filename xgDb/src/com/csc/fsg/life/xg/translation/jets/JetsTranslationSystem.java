package com.csc.fsg.life.xg.translation.jets;

import java.sql.*;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * @author manand This class adds the new system ‘Jets’ with the translation
 *         data.
 */
public class JetsTranslationSystem implements ITranslationSystem {

	private static final Log log = LogFactory.getLog(JetsTranslationSystem.class);
	private List<String> translationNames;
	private JetsAdapterConfig jetsConfig = null;

	/**
	 * Constructor for JetsTranslationSystem.
	 */
	public JetsTranslationSystem() throws XGException {
		super();
		try {
			initializeConfig();
		} catch (Exception e) {
			throw new XGException(e.toString());
		}
		translationNames = new ArrayList<String>();
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationSystem#getSystemName()
	 */
	public String getSystemName() {
		return jetsConfig.getSystemName();
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationSystem#isModifiable()
	 */
	public boolean isModifiable() {
		return true;
	}

	/**
	 * The method reads the jets schema name from jetsadapterconfig.xml.
	 */
	private void initializeConfig() throws Exception {
		// ApplicationContext appContext = new
		// ClassPathXmlApplicationContext("jetsadapter-config.xml");
		jetsConfig = (JetsAdapterConfig) EnvironmentFactory.getAppContext().getBean("jetsAdapterConfig");
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationSystem#getTranslationNames() The
	 *      method returns a list of the available translation names for this
	 *      system.
	 */
	public List<String> getTranslationNames() throws XGException {
		Connection conn = null;
		ArrayList<String> translNames = new ArrayList<String>();
		ResultSet rs = null;
		PreparedStatement prepStmt = null;
		try {
			EnvironmentBean jetsEnv = jetsConfig.getDbSource();
			conn = jetsEnv.getJndiDataSource().getConnection();
			String schema = jetsEnv.getDbSchema();
			String sql = "SELECT DISTINCT FUNCTN FROM " + schema + ".KTRN";
			prepStmt = conn.prepareStatement(sql);
			rs = prepStmt.executeQuery();
			while (rs.next()) {
				translNames.add(rs.getString("FUNCTN"));
			}
		} catch (Exception e) {
			throw new XGException(e.toString());
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepStmt);
			ConnUtils.releaseConnection(conn);
		}
		translationNames.addAll(translNames);
		return translationNames;
	}

	public void setTranslationNames(List<String> transNames) {
		this.translationNames = transNames;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationSystem#getTranslation(String)
	 *      The method returns the specific translation from the system for a
	 *      given function name as a input parameter.
	 */
	public ITranslationModel getTranslation(String name) throws XGException {
		JetsTranslationModel aJetsTransModel = new JetsTranslationModel(
				jetsConfig);
		try {
			getTransl(name, aJetsTransModel);
		} catch (Exception e) {
			throw new XGException(e.toString());
		}
		return aJetsTransModel;
	}

	private void getTransl(String functionName,
			JetsTranslationModel aJetsTransModel) throws Exception {
		Connection conn = null;
		int colCount = 0;
		ArrayList<ITranslationDataRow> jetsData = new ArrayList<ITranslationDataRow>();
		try {
			EnvironmentBean jetsEnv = jetsConfig.getDbSource();
			conn = jetsEnv.getJndiDataSource().getConnection();
			// String schema = jetsEnv.getDbSchema();
			ArrayList<ITranslationColumn> colModels = getList(conn, functionName);

			if (colModels != null) {
				colCount = colModels.size();
			}
			if (colCount == 0) {
				throw new Exception(
						"Translation for given function does not exist");
			}
			aJetsTransModel.setColumnCount(colCount);
			aJetsTransModel.setColumnData(colModels);
			aJetsTransModel.setFunctionName(functionName);
			getData(conn, functionName, colCount, jetsData);
			if (!jetsData.isEmpty()) {
				aJetsTransModel.setInitialData(jetsData);
			}
		} catch (Exception e) {
			log.error("", e);
		} finally {
			ConnUtils.releaseConnection(conn);
		}
	}

	private ArrayList<ITranslationColumn> getList(Connection aConnection,
			String functionName) throws Exception {
		String sql = "SELECT * FROM " + jetsConfig.getDbSource().getDbSchema()
				+ ".KTRN WHERE FUNCTN = ?";
		ResultSet rs = null;
		PreparedStatement prepStmt = null;
		ArrayList<ITranslationColumn> list = new ArrayList<ITranslationColumn>();
		if (functionName == null)
			throw new SQLException("Translation Name not given.");
		try {
			prepStmt = aConnection.prepareStatement(sql);
			prepStmt.setObject(1, functionName);
			rs = prepStmt.executeQuery();
			while (rs.next()) {
				JetsTranslationColumn jetsColumn = new JetsTranslationColumn();
				jetsColumn.setColumnSize(rs.getInt("FIELD_LTH"));
				jetsColumn.setName(rs.getString("FIELD_NAME").trim());
				jetsColumn.setDisplayName(rs.getString("FIELD_NAME").trim());
				String str = rs.getString("FIELD_MASK");
				if (str.startsWith("X"))
					jetsColumn.setColumnType(Types.CHAR);
				else
					jetsColumn.setColumnType(Types.INTEGER);
				list.add(jetsColumn);
			}
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepStmt);
		}
		return list;
	}

	private void getData(Connection conn, String functionName, int colCount,
			ArrayList<ITranslationDataRow> jetsData) throws Exception {
		StringBuffer sb = new StringBuffer();
		sb = sb.append("SELECT ");
		String PREFIX = "PARM_FIELD_";
		for (int i = 1; i <= colCount; i++) {
			if (i > 1)
				sb.append(", ");
			if (i <= 9) {
				sb.append(PREFIX + "0" + i);
			} else {
				sb.append(PREFIX + i);
			}
		}
		sb.append(" FROM " + jetsConfig.getDbSource().getDbSchema()).append(".TRNS WHERE FUNCTN = ? ");
		String sql = sb.toString();
		ResultSet rs = null;
		PreparedStatement prepStmt = conn.prepareStatement(sql);
		try {
			prepStmt.setObject(1, functionName);
			rs = prepStmt.executeQuery();
			int j = 1;
			while (rs.next()) {
				JetsTranslationDataRow jetsRow = new JetsTranslationDataRow();
				jetsRow.setFunctionName(functionName);
				jetsRow.setRowId(Integer.toString(j));
				j++;
				jetsRow.setColumnCount(colCount);
				ArrayList<String> colValues = new ArrayList<String>();
				for (int c = 1; c <= colCount; c++) {
					if (c <= 9)
						colValues.add(rs.getString(PREFIX + "0" + c).trim());
					else
						colValues.add(rs.getString(PREFIX + c).trim());
				}
				jetsRow.setValue(colValues);
				jetsData.add(jetsRow);
			}
		} finally {
			ConnUtils.closeResultSet(rs);
			ConnUtils.closePreparedStatement(prepStmt);
		}
	}
}
