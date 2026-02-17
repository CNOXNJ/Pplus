/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;

import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;

import com.csc.fsg.life.pw.client.table.CscTableHeaderRenderer;

/* Modifications: ENH874, T0091, ENH961, WMABASEIXI-4574 */

/**
 * Class RCMTableGenerator
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RCMTableGenerator {

	private JTable table = null;

	private Vector<String> columnNames = null;

	private Vector<Vector<String>> data = null;

	private Hashtable<String, Vector<String>> tableData = null;

	private int rowNumber = 0;

	private Vector<Vector<String>> rows = null;

	private Vector<String> rowVector = null;

	private boolean isError = false;

	/**
	 * Constructor RCMTableGenerator
	 */

	public RCMTableGenerator() {
	}

	/**
	 * Method setError
	 * 
	 * @param error
	 */

	public void setError(boolean error) {
		isError = error;
	}

	/**
	 * Method getErrorMessage
	 * 
	 * @param index
	 * @return
	 */

	public String getErrorMessage(int index) {

		String errorMessage = getErrorMessageForErrorField(index);

		return errorMessage;
	}

	/**
	 * Method getAuditBottomGrid
	 * 
	 * @param index
	 * @return
	 */

	// WMA TT SPR# 567/568 - Refactored method.
	public JTable getAuditBottomGrid(int index) {

		columnNames = getColumnNamesForBottomGrid(index);
		data = getRowDataForBottomGrid(index);

		RCMAuditTableModel myModel = new RCMAuditTableModel(columnNames, data);

		table = new JTable(myModel);
		table.setRowHeight(20);

		ArrayList<String> indices = getChangedColumnIndices(index);
		CscTableHeaderRenderer tblHdrRenderer = new CscTableHeaderRenderer();
		TableColumn tc = null;

		for (int i = 0; i < columnNames.size(); i++) {
			tc = table.getColumnModel().getColumn(i);
			tc.setPreferredWidth(150);
			tc.setHeaderRenderer(tblHdrRenderer);
			tc.setHeaderValue(tc.getHeaderValue());
			if ((indices != null) && (indices.contains(String.valueOf(i)))) {
				tc.setCellRenderer(new ColorColumnRenderer(new Color(255, 236,
				        139, 255), Color.blue));
			} else {
				tc.setCellRenderer(new ColorColumnRenderer(new Color(245, 245,
				        245, 255), Color.black));
			}
		}

		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		return table;

	}

	/**
	 * Method getRCMTable
	 * 
	 * @param tableStream
	 * @return
	 */

	// WMA TT SPR# 569 - Display grid lines.
	public JTable getRCMTable(StringBuffer tableStream) {

		columnNames = parseBufferForColumnNames();
		data = parseBufferForRowData(tableStream);
		//table = new JTable(data, columnNames);

		RCMAuditTableModel myModel = new RCMAuditTableModel(columnNames, data);

		table = new JTable(myModel);
		table.setRowHeight(20);

		TableColumn tc = null;

		for (int i = 0; i < columnNames.size(); i++) {
			tc = table.getColumnModel().getColumn(i);
			// ENH874 - Widen columns to show timestamp
			tc.setPreferredWidth(130);
			tc.setCellRenderer(new ColorColumnRenderer(new Color(245, 245, 245,
			        255), Color.black));
		}

		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		return table;

	}

	/**
	 * Method getRCMErrorTable
	 * 
	 * @param tableStream
	 * @return
	 */

	public JTable getRCMErrorTable(StringBuffer tableStream) {

		columnNames = getWIPColumnNames();
		data = getErrorRows(tableStream);
		//table = new JTable(data, columnNames);

		RCMAuditTableModel myModel = new RCMAuditTableModel(columnNames, data);

		table = new JTable(myModel);
		// WMABASEIXI-4574 - widen columns
		table.setRowHeight(20);

		TableColumn tc = null;

		for (int i = 0; i < columnNames.size(); i++) {
			tc = table.getColumnModel().getColumn(i);
			tc.setPreferredWidth(130);
			tc.setCellRenderer(new ColorColumnRenderer(new Color(245, 245, 245,
			        255), Color.black));
		}
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		return table;

	}

	// ENH874 - put timestamp first
	private Vector<String> parseBufferForColumnNames() {

		Vector<String> columnNames = new Vector<String>();

		columnNames.addElement("D_T_STAMP");
		columnNames.addElement("PROJECT_NAME");
		columnNames.addElement("PACKAGE_ID");
		columnNames.addElement("TABLE_NAME");
		columnNames.addElement("ACTION");
		columnNames.addElement("TABLE_SUBSET");
		columnNames.addElement("PROMOTE_USER_ID");
		columnNames.addElement("CHANGE_USER_ID");
		columnNames.addElement("COMPANY_CODE");
		columnNames.addElement("PRODUCT_PREFIX");

		return columnNames;
	}

	private Vector<Vector<String>> parseBufferForRowData(StringBuffer stream) {

		tableData = new Hashtable<String, Vector<String>>();
		Vector<Vector<String>> data = new Vector<Vector<String>>();
		StringTokenizer tokenizer = new StringTokenizer(stream.toString(), "\n");
		int tokenCount = tokenizer.countTokens();

		if (tokenizer.hasMoreTokens()) {
			for (int i = 0; i < tokenCount; i++) {
				data.addElement(getRowVector(tokenizer.nextToken()));
			}
		}
		return data;
	}

	// ENH874 - put timestamp first
	private Vector<String> getWIPColumnNames() {

		Vector<String> columnNames = new Vector<String>();

		columnNames.addElement("D_T_STAMP");
		columnNames.addElement("PROJECT_NAME");
		columnNames.addElement("PACKAGE_ID");
		columnNames.addElement("TABLE_NAME");
		columnNames.addElement("ACTION");
		columnNames.addElement("TABLE_SUBSET");
		columnNames.addElement("CHANGE_USER_ID");
		columnNames.addElement("PROMOTION_ID");
		columnNames.addElement("COMPANY_CODE");
		columnNames.addElement("PRODUCT_PREFIX");
		return columnNames;
	}

	private Vector<Vector<String>> getErrorRows(StringBuffer stream) {

		Vector<Vector<String>> data = new Vector<Vector<String>>();

		tableData = new Hashtable<String, Vector<String>>();
		StringTokenizer tokenizer = new StringTokenizer(stream.toString(), "\n");
		int tokenCount = tokenizer.countTokens();

		if (tokenizer.hasMoreTokens()) {
			for (int i = 0; i < tokenCount; i++) {
				data.addElement(getErrorRowVector(tokenizer.nextToken()));
			}
		}
		return data;
	}

	private Vector<String> getRowVector(String row) {

		Vector<String> rowVector = new Vector<String>();
		Vector<String> tableVector = new Vector<String>();

		if (row != null) {
			int start = 0;
			int end;
			String s;

			for (int i = 0; i < 14; i++) {
				if (i < 10) {
					end = row.indexOf("\t", start);
					s = row.substring(start, end).trim();
					start = ++end;
					rowVector.addElement((s));
				} else if (i == 10) {
					// Old Data is stored at this Index 10
					// to avoid missing the Data like Loan Indicator if it is
					// coming as empty from backend
					end = row.indexOf("NEW_DATA$", start);
					s = row.substring(start, end);
					start = ++end;
					tableVector.addElement(s);
					// Changed or New Data is stored at this Index 11
				} else if (i == 11) {
					end = row.indexOf("META_DATA$", start);
					start += 8 + "\t".length();
					s = row.substring(start, end);
					start = ++end;
					tableVector.addElement(s);
				} else if (i == 12) {
					start = start + 9 + "\t".length();
					s = row.substring(start).trim();
					tableVector.addElement(s);
					tableData.put("ROW" + rowNumber, tableVector);
					rowNumber++;
				}
			}
		}
		return rowVector;
	}

	private Vector<String> getErrorRowVector(String row) {

		Vector<String> rowVector = new Vector<String>();
		Vector<String> tableVector = new Vector<String>();

		if (row != null) {
			int start = 0;
			int end;
			String s;

			for (int i = 0; i < 14; i++) {
				if (i < 10) {
					end = row.indexOf("\t", start);
					// WMABASEIXI-4574 - trim data
					s = row.substring(start, end).trim();
					start = ++end;
					rowVector.addElement((s));
				} else if (i == 10) {
					end = row.indexOf("NEW_DATA$", start);
					s = row.substring(start, end);
					start = ++end;
					tableVector.addElement(s);
				} else if (i == 11) {
					end = row.indexOf("META_DATA$", start);
					start += 8 + "\t".length();
					s = row.substring(start, end);
					start = ++end;
					tableVector.addElement(s);
				} else if (i == 12) {
					end = row.indexOf("ERROR_DATA$", start);
					start += 9 + "\t".length();
					s = row.substring(start, end);
					start = ++end;
					tableVector.addElement(s);
				} else if (i == 13) {
					start = start + 10 + "\t".length();
					s = row.substring(start);
					tableVector.addElement(s);
					tableData.put("ROW" + rowNumber, tableVector);
					rowNumber++;
				}
			}
		}
		return rowVector;
	}

	/**
	 * Method getErrorMessageForErrorField
	 * 
	 * @param index
	 * @return
	 */

	public String getErrorMessageForErrorField(int index) {

		Vector<String> oldNewMetaData = tableData.get("ROW" + index);
		String errorData = oldNewMetaData.elementAt(3);

		return errorData;
	}

	private Vector<String> getColumnNamesForBottomGrid(int index) {

		Vector<String> oldNewMetaData =  tableData.get("ROW" + index);
		String metaData = oldNewMetaData.elementAt(2);

		return getColumnsFromMetaData(metaData);
	}

	private Vector<Vector<String>> getRowDataForBottomGrid(int index) {

		rows = new Vector<Vector<String>>();
		Vector<String> oldNewMetaData = tableData.get("ROW" + index);
		String oldData = oldNewMetaData.elementAt(0);
		String newData = oldNewMetaData.elementAt(1);

		// ENH961 - show old image in error case also
		//if (!isError) {
			getGridData(oldData);
		//}
		getGridData(newData);
		return rows;
	}

	private ArrayList<String> getChangedColumnIndices(int index) {

		// ENH961 - do in error case also
		//if (isError) {
		//	return null;
		//}

		Vector<String> oldNewMetaData = tableData.get("ROW" + index);
		String oldData = oldNewMetaData.elementAt(0);
		String newData = oldNewMetaData.elementAt(1);

		if ((oldData.trim().length() == 0) || (newData.trim().length() == 0)) {
			return null;
		}

		oldData = oldData.trim().toUpperCase();
		newData = newData.trim().toUpperCase();

		if (oldData.equals(newData)) {
			return null;
		}

		Vector<String> oldRowVector = rows.elementAt(0);
		Vector<String> newRowVector = rows.elementAt(1);

		if ((oldRowVector == null) || (newRowVector == null)) {
			return null;
		}

		String oldTemp = null;
		String newTemp = null;
		ArrayList<String> changedColumns = new ArrayList<String>();

		for (int i = 0; i < columnNames.size(); i++) {
			oldTemp = (oldRowVector.elementAt(i)).trim().toUpperCase();
			newTemp = (newRowVector.elementAt(i)).trim().toUpperCase();
			if (!oldTemp.equals(newTemp)) {
				changedColumns.add(String.valueOf(i));
			}
		}

		return changedColumns;
	}

	private Vector<String> getColumnsFromMetaData(String metaData) {

		Vector<String> rowVector = new Vector<String>();

		if ((metaData != null) && !metaData.trim().equals("")) {
			int start = 0;
			int end;
			String s;

			end = metaData.indexOf("\t", start);
			s = metaData.substring(start, end);
			start = ++end;
			int length = Integer.parseInt(s);

			for (int i = 0; i < length; i++) {
				if (i < (length - 1)) {
					end = metaData.indexOf("\t", start);
					s = metaData.substring(start, end);
					start = ++end;
				} else {
					s = (metaData.substring(start)).trim();
				}
				rowVector.addElement(s);
			}
		}
		return rowVector;
	}

	private Vector<String> getGridData(String row) {

		rowVector = new Vector<String>();
		if ((row != null) && (row.trim().length() != 0)) {
			int start = 0;
			int end;
			String s = null;

			for (int i = 0; i < columnNames.size(); i++) {
				if (i < (columnNames.size() - 1)) {
					end = row.indexOf("\t", start);
					s = row.substring(start, end);
					start = ++end;
				} else {
					s = (row.substring(start)).trim();
				}
				rowVector.addElement(getDisplayValue(s));

			}
		}
		if (row.trim().length() == 0) {
			for (int i = 0; i < columnNames.size(); i++) {
				rowVector.addElement("");
			}
		}
		rows.addElement(rowVector);
		return rowVector;
	}

	private String getDisplayValue(String value) {

		// if (startsWithByte(value, Constants.HIGHVALUE_BYTE_FROM_MAINFRAME)||
		// startsWithByte(value, Constants.QUESTIONMARK_BYTE_FROM_MAINFRAME)||
		// startsWithByte(value, Constants.DB2V8_HIGHVALUE_BYTE_FROM_MAINFRAME))
		// {
		// int len = value.length();
		// StringBuffer sb = new StringBuffer(len);
		//
		// for (int i = 0; i < len; i++) {
		// sb.append("*");
		// }
		//
		// value = sb.toString();
		// }
		return value;
	}

	/**
	 * Method startsWithByte
	 * 
	 * @param s
	 * @param b1
	 * @return
	 */

	static boolean startsWithByte(String s, byte b1) {

		if (s.length() == 0) {
			return false;
		}

		byte b[] = s.getBytes();
		byte b2 = (byte) (b[0] & 0xff);

		return b1 == b2;
	}

	/**
	 * Class ColorColumnRenderer
	 * 
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class ColorColumnRenderer extends DefaultTableCellRenderer {

		Color bkgndColor, fgndColor;

		/**
		 * Constructor ColorColumnRenderer
		 * 
		 * @param bkgnd
		 * @param foregnd
		 */

		public ColorColumnRenderer(Color bkgnd, Color foregnd) {

			super();
			bkgndColor = bkgnd;
			fgndColor = foregnd;
		}

		/**
		 * Method getTableCellRendererComponent
		 * 
		 * @param table
		 * @param value
		 * @param isSelected
		 * @param hasFocus
		 * @param row
		 * @param column
		 * @return
		 */

		public Component getTableCellRendererComponent(JTable table,
		        Object value, boolean isSelected, boolean hasFocus, int row,
		        int column) {

			Component cell = super.getTableCellRendererComponent(table, value,
			        isSelected, hasFocus, row, column);

			cell.setBackground(bkgndColor);
			cell.setForeground(fgndColor);
			if (isSelected) {
				setBackground(Color.GRAY);
				setForeground(Color.WHITE);
			}
			setFont(table.getFont().deriveFont(Font.ITALIC).deriveFont(12.0f));
			return cell;
		}
	}
}
