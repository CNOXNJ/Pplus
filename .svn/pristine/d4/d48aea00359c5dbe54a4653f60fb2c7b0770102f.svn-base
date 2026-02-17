/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.ActionEvent;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.ui.translation.*;
import com.csc.fsg.life.xg.ui.xgtable.TransDataRow;

public class TranslTableResetAction extends TranslationAction {

	private static final long serialVersionUID = 6176274148763409387L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private TranslationFrame frame;

	public TranslTableResetAction(String name, Icon icon) {
		super(name, icon);
	}

	public TranslTableResetAction(TranslationFrame frame, String name, Icon icon) {
		super(name, icon);
		this.frame = frame;
	}

	public void actionPerformed(ActionEvent ae) {
		try {
			// clear the data in TranlationModel not the initial data
			JTable table = frame.getDataPanel().getTable();
			TransDataModel transDataModel = (TransDataModel) table.getModel();
			Vector rowObjects = transDataModel.getRowsVector();
			rowObjects.clear();

			// Reload the table model with any rows that may have previously
			// been deleted.
			TranslationModel model = frame.getModel();
			for (Iterator itt = model.getOriginalData().iterator(); itt.hasNext();) {
				TransDataRow row = new TransDataRow(transDataModel.getColumns(), (TLJets) itt.next());
				rowObjects.add(row);
			}
			// add blank row
			TransDataRow row = new TransDataRow(transDataModel.getColumns());
			rowObjects.add(row);

			// Let UI know the table model has completely changed.
			transDataModel.fireTableDataChanged();
		} catch (Exception e) {
			log.error("", e);
		}
	}
}
