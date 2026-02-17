package com.csc.fsg.life.pw.client.table;

import java.awt.datatransfer.ClipboardOwner;
import java.beans.PropertyChangeListener;
import java.beans.VetoableChangeListener;
import java.io.BufferedReader;
import java.io.StringReader;
import java.util.*;

import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.AbstractCellEditor;
import org.apache.commons.logging.Log;

import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.IHttpCommReader;

/* Modifications: T0091, ENH961 */

/**
 * @author CT07492 This extension of CscTable customizes the behavior for Wizard
 *         use.
 */
public class WizTable extends CscTable implements ClipboardOwner,
        PropertyChangeListener, VetoableChangeListener, IHttpCommReader {

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor CscTable
	 * 
	 * @param input
	 * @param delim
	 * @param itable
	 * @throws Exception
	 */
	public WizTable(StringBuffer input, char delim, ICscTable itable)
	        throws Exception {

		super();

		try {
			_delim = delim;
			_itable = itable;
			_bcs = _itable.getBooleanChangeSupport();
			_clipboard = _itable.getClipboard();
			setMultilineHeader(false);
			init(input);
			setRowHeight(20);
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		}
	}

	/**
	 * Method save
	 */

	public void save() {
		_model.save(true);
	}

	/**
	 * Method insertAtEnd
	 */

	public void insertAtEnd() {

		try {
			Row r = new WizRow(this, _columns, _cols, getSubset());

			r.copyFieldsFromTemplate(getFirstRow(), _columns, _cols);

			/*
			 * int index = getSelectedRow(); if (index != -1) {
			 * _model.insertRow(index + 1, r); } else { index = getRowCount() -
			 * 1; _model.addRow(r); } setRowSelectionInterval(index + 1, index +
			 * 1);
			 */
			_model.addRow(r);
			setRowSelectionInterval(getRowCount() - 1, getRowCount() - 1);
		} catch (DataException dx) {
			dx.setTableName(_name);
			CscModalDialog.showError(dx.getDetails(), dx.getTitle());
		} catch (Exception e) {
			CscModalDialog.showError("Error inserting row", "Error");
		}
	}

	private void init(StringBuffer input) throws Exception {

		BufferedReader br = null;

		try {
			br = new BufferedReader(new StringReader(input.toString()));
			init(br);
		} catch (DataException e) {
			e.setTableName(_name);
			throw e;
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		} finally {
			if (br != null) {
				br.close();
			}

			br = null;
		}
	}

	private void init(BufferedReader br) throws Exception {

		try {

			_descriptors = new StringBuffer();

			parseTableDesriptor(br);
			parseColumnDesriptors(br);

			setAutoCreateColumnsFromModel(false);
			setModel(new WizTableModel(this, _cols, br, _delim, _bcs));
			setColumnModel(buildColumnModel());
			_model = (WizTableModel) getModel();
			_lines += _model.getRowCount();

			_validProject = true;

			setRowSelectionAllowed(!isReadOnly());
			setColumnSelectionAllowed(false);
			getTableHeader().setReorderingAllowed(false);
			getSelectionModel().setSelectionMode(
			        ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
			setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

			_initDone = true;

			this.updateUI();

		} catch (DataException e) {
			e.setTableName(_name);
			throw e;
		}
	}

	protected void disableEditing() {
		// do nothing
	}

	protected void enableEditing() {
		// do nothing
	}

	/**
	 * Method deleteRows - override CscTable implementation
	 */

	public void deleteRows() {
		if (isEditing()) {
			AbstractCellEditor editor = (AbstractCellEditor) getCellEditor(
			        getEditingRow(), getEditingColumn());
			editor.stopCellEditing();
		}

		int rows[] = getSelectedRows();

		for (int i = rows.length - 1; i >= 0; i--) {
			_model.deleteRow(rows[i]);
		}
		clearSelection();
	}
	
	public void insertAtEnd(ArrayList<String> trxlist, String model) {

		try {
			
			for (CscColumn _col : _cols)
				_col.resetReadOnly();
			
			if (trxlist!=null && !trxlist.isEmpty()){
				if (trxlist.contains("NA"))
					_cols[1].setReadOnly();
				
				if (trxlist.contains("RB"))
					_cols[2].setReadOnly();
				
				if (trxlist.contains("GC")){
					_cols[3].setReadOnly();
					_cols[4].setReadOnly();
				}
				
				if (trxlist.contains("NA") && trxlist.contains("RB") && trxlist.contains("GC") ){
					for (CscColumn _col : _cols)
						_col.setReadOnly();
				}
			}
			
			Row r = new WizRow(this, _columns, _cols, getSubset());
			r.copyFieldsFromTemplate(getFirstRow(), _columns, _cols);
			_model.addRow(r);
			setRowSelectionInterval(getRowCount() - 1, getRowCount() - 1);
		} catch (DataException dx) {
			dx.setTableName(_name);
			CscModalDialog.showError(dx.getDetails(),dx.getTitle());
		} catch (Exception e) {
			CscModalDialog.showError("Error inserting row", "Error");
		}
	}

}
