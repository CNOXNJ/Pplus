package com.csc.fsg.life.pw.client.table;

import java.io.BufferedReader;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.util.BooleanChangeSupport;
import com.csc.fsg.life.pw.client.util.CscDialog;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: T0091, ENH961 */

/**
 * @author CT07492 This extension of CscTableModel implements an additional
 *         method to prepare the data for saving. The CscTableModel.save()
 *         method will not be used by the wizard. Rather, the Wizard itself will
 *         have the job of handling the client-server communication.
 */
public class WizTableModel extends CscTableModel {

	private static Log _log = PWClientLogManager.getLog();

	protected int requiredFieldErrors() {

		int errors = 0;
		try {
			// _table.getStatusBar().setText("Performing required field
			// edits...");

			for (int i = 0; i < _rows.size(); i++) {
				Row row = _rows.get(i);

				if (row.isDeleted()) {
					continue;
				}

				for (int j = 0; j < _cols.length; j++) {
					if (!_cols[j].isHidden() && _cols[j].isRequired()) {
						IError err = (IError) row.getColumn(j);

						if (isBlank(((Object) err).toString())) {
							errors++;
							err.setError("required field");
						} else {
							err.clearError();
						}
					}
				}
			}
		} catch (Exception e) {
			errors++;
			_table.getStatusBar().setText(e.getMessage());
			_log.error(e.getMessage(), e);

		}

		return errors;
	}

	private void init(BufferedReader br) throws Exception {

		String line;

		try {
			while ((line = br.readLine()) != null) // WARNING - never use CR/LF
			// streams with this method
			{
				_rows.add(new WizRow(_table, _columns, _cols, line, _delim));
				_row++;
			}
			_log.debug("table rows: " + _rows.size());

			// rows.trimToSize();
		} catch (Exception e) {
			_log.error(e.getMessage(), e);

			throw e;
		}
	}

	/**
	 * Method prepareDataForSave
	 * 
	 * @return String
	 */

	public String prepareDataForSave() {

		int errors = 0;
		String table = _table.getName();
		StringBuffer sb = new StringBuffer();

		try {
			clearCrossTableEditErrors(table);

			if (hasRequiredFields() && ((errors = requiredFieldErrors()) != 0)) {
				fireTableDataChanged();
				CscModalDialog.showError("Required field value missing in " + errors
				                + " field(s) for " + _table.getName()+" table.", "Required Fields Error");
				return "NODATA";
			}

			if (hasCrossEdits() && ((errors = crossEditErrors()) != 0)) {
				fireTableDataChanged();
				CscModalDialog.showError("Cross edits failed for " + errors
				                + " field(s) in table " + _table.getName(), "Cross Edits Failed");
				return "NODATA";
			}

			if (_sh.hasCrossTableEdits(table)
			        && ((errors = crossTableEditErrors(table)) != 0)) {
				fireTableDataChanged();
				CscModalDialog.showError( "Cross table edits failed for " + errors
				                + " field(s) in table " + _table.getName(), "Cross Edits Failed");
				return "NODATA";
			}

			StringBuffer duplicates = new StringBuffer();

			if (hasDuplicates(duplicates)) {
				CscDialog dialogBox = new CscDialog(
				        "Save failed (Duplicate Records)", _table._itable
				                .getApplet());

				dialogBox.addInformation(duplicates.toString());
				dialogBox.show();
				return "NODATA";
			}

			int validRowCount = 0;

			for (int i = 0; i < _rows.size(); i++) {
				WizRow row = (WizRow) _rows.get(i);

				if (row.isDirty()) {
					validRowCount++;
					sb.append(table).append(Constants.STILDE);
					sb.append(row.toString());
					sb.append(Constants.SEOL);
				}
			}

			if (validRowCount == 0) { // prevent no rows from being sent
				return "NODATA";
			}

			_log.debug("TABLE CHANGES FOLLOW:\n" + sb.toString());

		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		}

		return sb.toString();

	}

	/**
	 * Constructor for WizTableModel.
	 * 
	 * @param table
	 * @param cols
	 * @param br
	 * @param delim
	 * @param bcs
	 * @throws Exception
	 */
	public WizTableModel(CscTable table, CscColumn[] cols, BufferedReader br,
	        char delim, BooleanChangeSupport bcs) throws Exception {
		// super(table, cols, br, delim, log, bcs);
		super();
		_table = table;
		_bcs = bcs;
		_cols = cols;
		_columns = cols.length;
		_delim = delim;
		init(br);
	}

	/**
	 * @see com.csc.fsg.life.pw.common.rules.IDataAccess#getEditValue(int,
	 *      String)
	 */
	public Object getEditValue(int row, String column) throws Exception {
		return super.getEditValue(row, column);
	}

	/**
	 * Method deleteRow - overridden from CscTableModel
	 * 
	 * @param i
	 */

	public void deleteRow(int i) {
		_rows.remove(i);
		fireTableRowsDeleted(i, i);
	}

}
