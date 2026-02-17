/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.util.Vector;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.DAOModelState;
import com.csc.fsg.life.xg.ui.translation.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.TranslationModel;
import com.csc.fsg.life.xg.ui.xgtable.TransDataRow;

public class TranslRowDeleteAction extends TranslationAction {

	private static final long serialVersionUID = -7407991822844165018L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private TranslationFrame frame;

	public TranslRowDeleteAction(String name, Icon icon) {
		super(name, icon);
	}

	public TranslRowDeleteAction(TranslationFrame frame, String name, Icon icon)
			throws Exception {
		super(name, icon);
		this.frame = frame;
	}

	public void actionPerformed(ActionEvent ae) {
		try {
			// get the selected rows
			JTable table = frame.getDataPanel().getTable();
			int[] rows = table.getSelectedRows();
			int noRows = rows.length;
			if (noRows <= 0) {
				JOptionPane.showMessageDialog(applet, "No rows are selected to delete");
				return;
			}

			TransDataModel transDataModel = (TransDataModel) table.getModel();
			Vector rowObjects = transDataModel.getRowsVector();
			TransDataRow row = null;

			TranslationModel model = frame.getModel();
			for (int i = noRows - 1; i >= 0; i--) {
				row = (TransDataRow) (transDataModel.getRow(rows[i]));

				// if row's State is READ_FROM_DB or READ_FROM_DB_UPDATED,
				// change the state to READ_FROM_DB_DELETED
				// and remove the row from the view

				if (row.getState() == DAOModelState.READ_FROM_DB
						|| row.getState() == DAOModelState.READ_FROM_DB_UPDATED) {
					// change the state to READ_FROM_DB_DELETED
					row.setState(DAOModelState.READ_FROM_DB_DELETED);

					// add it to data of the TranslationModel
					model.addRow(row.getState(), row.getId(), row.getColumnValues());
				}

				// if the deleted row is last row insert a new row,
				// this should be done before removing the row from the view
				if (rows[i] == (rowObjects.size() - 1)) {
					rowObjects.add(new TransDataRow(transDataModel.getColumns()));
					int rowIndex = rows[i] + 1;
					transDataModel.fireTableRowsInserted(rowIndex, rowIndex);
				}

				// remove from the view
				transDataModel.removeRow(rows[i]);
			}
		} catch (Exception e) {
			log.error("", e);
		}
	}
}
