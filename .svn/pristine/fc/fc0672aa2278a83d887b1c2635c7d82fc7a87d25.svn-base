package com.csc.fsg.life.xg.translation.jets;

import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.DAOModelState;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.xg.api.*;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * @author manand It represents a single translation for a given function name.
 */
public class JetsTranslationModel implements ITranslationModel {

	private static final Log log = LogFactory.getLog(JetsTranslationModel.class);
	private int columnCount;
	private List<ITranslationColumn> colModels;
	private List<ITranslationDataRow> initialData;
	private List<ITranslationDataRow> changedRows;
	private String functionName;
	private static final String DATE_FORMAT = "yyyy-MM-dd";
	private static final String PREFIX = "PARM_FIELD_";
	private String schema;
	private JetsAdapterConfig jetsConfig = null;

	public JetsTranslationModel(JetsAdapterConfig jetsAdapterConfig) {
		super();
		this.jetsConfig = jetsAdapterConfig;
		init();
	}

	private void init() {
		colModels = new ArrayList<ITranslationColumn>();
		initialData = new ArrayList<ITranslationDataRow>();
		changedRows = new ArrayList<ITranslationDataRow>();
		this.schema = jetsConfig.getDbSource().getDbSchema();
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#getColumnCount()
	 */
	public int getColumnCount() {
		return columnCount;
	}

	public void setColumnCount(int columnCount) {
		this.columnCount = columnCount;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#getColumnData(int) Gets
	 *      the column data for the specified column.
	 */
	public ITranslationColumn getColumnData(int col) {
		return colModels.get(col);

	}

	public void setColumnData(List<ITranslationColumn> colModels) {
		this.colModels = colModels;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#getInitialData() Return a
	 *      list of JetsTranslationDataRow objects, one for each row of data.
	 */
	public List<ITranslationDataRow> getInitialData() {
		return initialData;
	}

	public void setInitialData(List<ITranslationDataRow> initialData) {
		this.initialData = initialData;
	}

	public String getFunctionName() {
		return functionName;
	}

	public void setFunctionName(String functionName) {
		this.functionName = functionName;
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#addChangedRow(int,
	 *      ITranslationDataRow, String) Add each row that needs to be added,
	 *      deleted or updated as a JetsChangedTranslationDataRow object into a
	 *      array list of changed rows.
	 */
	public void addChangedRow(int state, ITranslationDataRow chRow, String user) {
		try {
			JetsChangedTranslationDataRow aJetsChangedRow = new JetsChangedTranslationDataRow(
					user);
			aJetsChangedRow.setModelState(state);
			aJetsChangedRow.setRowId(chRow.getRowId());
			List<String> columnValues = new ArrayList<String>();
			for (int i = 0; i < chRow.getColumnCount(); i++) {
				columnValues.add(chRow.getValueAt(i));
			}
			if (columnValues.size() > getColumnCount()) {
				throw new XGException(
						"The number of column values in translation row exceeds the column count.");
			}
			aJetsChangedRow.setValue(columnValues);
			aJetsChangedRow.setColumnCount(chRow.getColumnCount());
			aJetsChangedRow.setFunctionName(getFunctionName());
			changedRows.add(aJetsChangedRow);
		} catch (Exception e) {
			log.error("", e);
		}
	}

	/**
	 * @see com.csc.fsg.life.xg.api.ITranslationModel#update() This is the main
	 *      method that performs the update operation on the database.
	 */
	public void update() {
		int result = 0;
		int size = changedRows.size();
		Connection aConnection = null;
		try {
			EnvironmentBean jetsEnv = jetsConfig.getDbSource();
			aConnection = jetsEnv.getJndiDataSource().getConnection();
			aConnection.setAutoCommit(false);

			for (int i = 0; i < size; i++) {
				JetsChangedTranslationDataRow aJetsChangedRow = (JetsChangedTranslationDataRow) changedRows.get(i);
				int state = aJetsChangedRow.getModelState();

				if (state == DAOModelState.CREATED_IN_MEMORY) {
					result = insert(aConnection, aJetsChangedRow);
				}
				if (state == DAOModelState.READ_FROM_DB_UPDATED) {
					result = update(aConnection, aJetsChangedRow);
				}
				if (state == DAOModelState.READ_FROM_DB_DELETED) {
					result = delete(aConnection, aJetsChangedRow);
				}
				if (result < 0) {
					aConnection.rollback();
					break;
				}
			}
			aConnection.commit();
		} catch (Exception e) {
			log.error("", e);
		} finally {
			ConnUtils.releaseConnection(aConnection);
		}
	}

	private JetsTranslationDataRow findMatchingJetsRow(
			JetsChangedTranslationDataRow aJetsChangedRow) {
		int size = initialData.size();
		for (int i = 0; i < size; i++) {
			if (((JetsTranslationDataRow) initialData.get(i)).getRowId().equals(aJetsChangedRow.getRowId()))
				return ((JetsTranslationDataRow) initialData.get(i));
		}
		return null;
	}

	private int delete(Connection aConnection,
			JetsChangedTranslationDataRow aJetsChangedRow) throws SQLException,
			Exception {

		JetsTranslationDataRow aJetsRow = findMatchingJetsRow(aJetsChangedRow);

		if (aJetsRow == null)
			return -1;

		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schema).append(".TRNS WHERE FUNCTN = '").append(aJetsRow.getFunctionName()).append("'");
		for (int i = 1; i <= aJetsRow.getColumnCount(); i++) {
			sb.append(" AND ");
			if (i <= 9)
				sb.append(PREFIX + "0" + i);
			else
				sb.append(PREFIX + i);
			sb.append(" = '");
			sb.append(aJetsRow.getValueAt(i - 1)).append("'");
		}
		String sql = sb.toString();
		PreparedStatement prepStmt = null;
		int result;
		try {
			prepStmt = aConnection.prepareStatement(sql);
			result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		} finally {
			ConnUtils.closePreparedStatement(prepStmt);
		}
		return result;
	}

	private int update(Connection aConnection,
			JetsChangedTranslationDataRow aJetsChangedRow) throws SQLException,
			Exception {

		JetsTranslationDataRow aJetsRow = findMatchingJetsRow(aJetsChangedRow);

		if (aJetsRow == null)
			return -1;

		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schema).append(".TRNS SET").append(" FUNCTN = '").append(aJetsChangedRow.getFunctionName()).append("'");
		for (int i = 1; i <= aJetsChangedRow.getColumnCount(); i++) {
			sb.append(", ");
			if (i <= 9)
				sb.append(PREFIX + "0" + i);
			else
				sb.append(PREFIX + i);
			sb.append(" = '");
			sb.append(aJetsChangedRow.getValueAt(i - 1)).append("'");
		}
		Calendar cal = Calendar.getInstance();
		SimpleDateFormat dateFormat = new SimpleDateFormat(DATE_FORMAT);
		sb.append(", LAST_CHNG_DT = '").append(dateFormat.format(cal.getTime())).append("'");
		sb.append(", LAST_CHNG_USER = '").append(aJetsChangedRow.getUser()).append("'");
		sb.append(" WHERE FUNCTN = '").append(aJetsRow.getFunctionName()).append("'");
		for (int i = 1; i <= aJetsRow.getColumnCount(); i++) {
			sb.append(" AND ");
			if (i <= 9)
				sb.append(PREFIX + "0" + i);
			else
				sb.append(PREFIX + i);
			sb.append(" = '");
			sb.append(aJetsRow.getValueAt(i - 1)).append("'");
		}
		final String sql = sb.toString();
		PreparedStatement prepStmt = null;
		int result;
		try {
			prepStmt = aConnection.prepareStatement(sql);
			result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		} finally {
			ConnUtils.closePreparedStatement(prepStmt);
		}
		return result;
	}

	private int insert(Connection aConnection,
			JetsChangedTranslationDataRow aJetsChangedRow) throws SQLException,
			Exception {
		StringBuffer sb = new StringBuffer();
		int colCount = aJetsChangedRow.getColumnCount();
		sb.append("INSERT INTO ").append(schema).append(".TRNS (FUNCTN, ");
		for (int i = 1; i <= colCount; i++) {
			if (i <= 9)
				sb.append(PREFIX + "0" + i);
			else
				sb.append(PREFIX + i);
			sb.append(", ");
		}
		sb.append("LAST_CHNG_DT, LAST_CHNG_USER) VALUES (");
		for (int i = 1; i <= colCount + 3; i++) {
			if (i > 1)
				sb.append(", ");
			sb.append("?");
		}
		sb.append(")");
		String sql = sb.toString();
		PreparedStatement prepStmt = null;
		int result;
		try {
			prepStmt = aConnection.prepareStatement(sql);
			int j = 1;
			prepStmt.setString(j++, aJetsChangedRow.getFunctionName());
			for (int i = 0; i < colCount; i++) {
				if (aJetsChangedRow.getValueAt(i) == null)
					prepStmt.setNull(j++, Types.VARCHAR);
				else
					prepStmt.setString(j++, (aJetsChangedRow.getValueAt(i)));
			}

			prepStmt.setDate(j++, new java.sql.Date(new java.util.Date().getTime()));
			prepStmt.setString(j++, aJetsChangedRow.getUser());
			result = DAOUtils.getIntFromBoolean(prepStmt.execute(), prepStmt);
		} finally {
			ConnUtils.closePreparedStatement(prepStmt);
		}
		return result;
	}
}
