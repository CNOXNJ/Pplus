package com.csc.fsg.life.xg.tablemodels.translation;

import com.csc.fsg.life.xg.tablemodels.IXgRow;
import com.csc.fsg.life.xg.tablemodels.XGTableModel;
import com.csc.fsg.life.xg.utils.Converter;

import java.util.*;
import java.sql.Types;

public class TranslationTableModel extends XGTableModel {

	private static final long serialVersionUID = -5072120763172141843L;
	private String tableName = null;
	private Map<String, Integer> columnInfo = null;
	private String[] colNames = null;
	private boolean tableEditable = true;

	public TranslationTableModel() {
		super();
	}

	public TranslationTableModel(Vector<IXgRow> rowObjects, Map<String, Integer> columnInfo) {
		super(rowObjects);
		this.columnInfo = columnInfo;
		initialize();
	}

	private void initialize() {
		Set<String> set = columnInfo.keySet();
		colNames = Converter.convertToStringArray(set.toArray());
	}

	public int getColumnCount() {
		return colNames.length;
	}

	public Class<?> getColumnClass(int columnIndex) {
		return determineColumnClass(columnIndex);
	}

	public String getColumnName(int columnIndex) {
		return colNames[columnIndex];
	}

	public String[] getColumnNames() {
		return colNames;
	}

	private Class<?> determineColumnClass(int columnIndex) {

		String colName = colNames[columnIndex];
		Integer columnCLS = columnInfo.get(colName);
		int type = columnCLS.intValue();
		switch (type) {
		case Types.CHAR:
		case Types.VARCHAR:
		case Types.LONGVARCHAR:
			return String.class;

		case Types.BIT:
			return Boolean.class;

		case Types.TINYINT:
		case Types.SMALLINT:
		case Types.INTEGER:
			return Integer.class;

		case Types.BIGINT:
			return Long.class;

		case Types.FLOAT:
		case Types.DOUBLE:
			return Double.class;

		case Types.DATE:
			return java.sql.Date.class;

		case Types.TIMESTAMP: // Date Time
			return java.sql.Date.class;

		case Types.DECIMAL: // Currency,Decimal
			return Float.class;

		default:
			return super.getColumnClass(columnIndex);
		}

	}

	public DataRow getDataRow(int index) {
		return (DataRow) super.getRow(index);
	}

	public void resetAllRows() {
		for (int i = 0; i < getRowCount(); i++) {
			for (int j = 0; j < getColumnCount(); j++)
				setValueAt(null, i, j);
		}
	}

	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}

	public boolean isCellEditable(int rowIndex, int columnIndex) {
		return tableEditable;
	}

	public void setTableEditable(boolean tableEditable) {
		this.tableEditable = tableEditable;
	}
}
