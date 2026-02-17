/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
package com.csc.fsg.life.xg.ui.xgtable;

import java.awt.event.KeyEvent;
import java.util.Vector;

import javax.swing.KeyStroke;
import javax.swing.table.DefaultTableColumnModel;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.tablemodels.IXgRow;
import com.csc.fsg.life.xg.ui.translation.TransDataModel;

public class TranslDataTable extends XGTable {

	private static final long serialVersionUID = 2002211003096791777L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	public TranslDataTable() {
		super();
		//setRowHeight(20);
		setRowSelectionAllowed(true);
		setColumnSelectionAllowed(false);
		getTableHeader().setReorderingAllowed(false);
	}

	public void setColumnModel(XGColumn[] columns) throws Exception {
		DefaultTableColumnModel model = new DefaultTableColumnModel();
		XGColumn column = null;
		for (int i = 0; i < columns.length; i++) {
			column = columns[i];
			model.addColumn(column);
			column.setHeaderValue(column.getName());
		}
		setColumnModel(model);
	}

	public boolean isEditing() {
		boolean status = super.isEditing();
		try {
			if (status) {
				int rowIndex = getEditingRow();
				TransDataModel model = (TransDataModel) getModel();
				Vector<IXgRow> rowObjects = model.getRowsVector();
				// System.out.println("rowIndex:"+rowIndex);
				// System.out.println("size:"+(rowObjects.size()-1));
				// System.out.println("rowIndex:"+rowIndex);

				if (rowIndex == (rowObjects.size() - 1)) {
					rowObjects.add(new TransDataRow(model.getColumns()));
					int row = rowIndex + 1;
					model.fireTableRowsInserted(row, row);
				}
			}
		} catch (Exception e) {
			log.error("", e);
		}
		return status;
	}

	protected boolean processKeyBinding(KeyStroke ks, KeyEvent e,
			int condition, boolean pressed) {

		boolean retValue = super.processKeyBinding(ks, e, condition, pressed);

		if ((getEditorComponent() != null) && ks.isOnKeyRelease()) {
			getEditorComponent().requestFocus();
		}
		return retValue;
	}
}
