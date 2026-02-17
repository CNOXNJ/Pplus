package com.csc.fsg.life.pw.client.wizards.uam;

import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JComboBox;
import javax.swing.table.TableCellEditor;
import javax.swing.DefaultCellEditor;
import javax.swing.table.TableCellRenderer;

import com.csc.fsg.life.pw.client.table.CscAutoComboBoxEditor;
import com.csc.fsg.life.pw.client.table.CscComboBoxEditor;
import com.csc.fsg.life.pw.client.table.CscDouble;
import com.csc.fsg.life.pw.client.table.CscStringRenderer;
import com.csc.fsg.life.pw.client.table.CscStringColumn;
import com.csc.fsg.life.pw.client.table.ICscTable;
import com.csc.fsg.life.pw.client.table.Row;
import com.csc.fsg.life.pw.client.table.WizTable;
import com.csc.fsg.life.pw.client.util.AutoCompletion;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: T0091 */

/**
 * Extension of WizTable which gives unique cell renderers and cell editors for
 * the DCA type cells in the UAM Wizard table.
 */
public class UamTable extends WizTable {

	private static final int DCA_PERCENT_COL = 3;

	private static final int DCA_TYPE_COL = 4;

	public UamTable(StringBuffer input, char delim, ICscTable itable)
	        throws Exception {
		super(input, delim, itable);
	}

	public TableCellRenderer getCellRenderer(int row, int column) {
		if (column != DCA_TYPE_COL)
			return super.getCellRenderer(row, column);

		// create unique renderer for cell
		CscStringRenderer renderer = new CscStringRenderer("");

		// enable the renderer based on DCA percent value
		Row modelRow = _model.getRow(row);
		double value = ((CscDouble) modelRow.getColumn(DCA_PERCENT_COL))
		        .getValue();
		if (value == 0)
			renderer.setEnabled(false);
		else
			renderer.setEnabled(true);

		return renderer;
	}

	public TableCellEditor getCellEditor(int row, int column) {
		if (column != DCA_TYPE_COL)
			return super.getCellEditor(row, column);

		CscStringColumn dcaTypeColumn = (CscStringColumn) getColumnModel()
		        .getColumn(column);

		// create unique combo box
		JComboBox combo = new JComboBox();
		ArrayList<Object> types = dcaTypeColumn.getNameValuePairs();
		Iterator<Object> it = types.iterator();
		while (it.hasNext()) {
			combo.addItem(it.next());
		}

		// create unique editor for cell
		AutoCompletion.enable(combo);
		CscAutoComboBoxEditor editor = new CscAutoComboBoxEditor(combo, this,
		        false, CscComboBoxEditor.TYPE_STRING);

		// enable the editor based on DCA percent value
		Row modelRow = _model.getRow(row);
		double value = ((CscDouble) modelRow.getColumn(DCA_PERCENT_COL))
		        .getValue();
		if (value == 0)
			editor.getComponent().setEnabled(false);
		else
			editor.getComponent().setEnabled(true);

		return editor;
	}

}
