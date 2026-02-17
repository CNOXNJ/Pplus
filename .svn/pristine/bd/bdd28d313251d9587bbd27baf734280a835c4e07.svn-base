package com.csc.fsg.life.xg.ui.translation;

import java.util.Vector;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.tablemodels.IXgRow;
import com.csc.fsg.life.xg.tablemodels.XGTableModel;
import com.csc.fsg.life.xg.ui.xgtable.*;

public class TransDataModel extends XGTableModel {

	private static final long serialVersionUID = 6228216569247392214L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	private XGColumn[] columns = null;

	public TransDataModel() {
		super();
	}

	// has to be removed
	public TransDataModel(String[] columnNames, Vector<IXgRow> rowObjects) {
		super(rowObjects, columnNames);
	}

	public TransDataModel(XGColumn[] columns, Vector<IXgRow> rowObjects) {
		super(rowObjects, TransDataModel.getColumnNames(columns));
		this.columns = columns;
	}

	public int getColumnCount() {
		return columnNames.length;
	}

	public TransDataRow getDataRow(int index) {
		return (TransDataRow) super.getRow(index);
	}

	public XGColumn[] getColumns() {
		return columns;
	}

	private static String[] getColumnNames(XGColumn[] cols) {
		String[] colNames = new String[cols.length];
		for (int i = 0; i < cols.length; i++) {
			colNames[i] = cols[i].getName();
		}
		return colNames;
	}

	/**
	 * Reset all row values in the table.
	 */
	public void resetValues() {
		for (int i = 0; i < rowObjects.size(); i++) {
			TransDataRow row = (TransDataRow) rowObjects.get(i);
			row.resetValues();
		}
		fireTableDataChanged();
	}

	public void setValueAt(Object aValue, int rowIndex, int columnIndex) {
		super.setValueAt(aValue, rowIndex, columnIndex);
		try {
			// if row is last row, add a new row
			if (rowIndex == (rowObjects.size() - 1)) {
				rowObjects.add(new TransDataRow(columns));
				int row = rowIndex + 1;
				fireTableRowsInserted(row, row);
			}
		} catch (Exception e) {
			log.error("", e);
		}
	}

	public boolean isCellEditable(int rowIndex, int columnIndex) {
		return true;
	}
}
