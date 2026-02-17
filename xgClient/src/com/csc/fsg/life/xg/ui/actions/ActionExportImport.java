/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.event.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.tablemodels.*;
import com.csc.fsg.life.xg.ui.*;
import com.csc.fsg.life.xg.ui.manage.*;
import com.csc.fsg.life.xg.ui.manage.ExpImpManagerFrame.*;

/**
 * The Class ActionExportImport, Used by export/import maps functionality.
 */
public class ActionExportImport extends AbstractAction {

	private static final long serialVersionUID = 8301073384955300350L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private XGApplet applet;
	private ExpImpManagerFrame eiManager;

	private final String title;

	/**
	 * The Constructor.
	 * 
	 * @param expImpManagerFrame the exp imp manager frame
	 * @param title the title
	 */
	public ActionExportImport(String title,
			ExpImpManagerFrame expImpManagerFrame) {

		super(title);
		this.title = title;
		setEnabled(false);

		this.eiManager = expImpManagerFrame;
		applet = expImpManagerFrame.getApplet();

	}

	/**
	 * Action performed.
	 * 
	 * @param event the event
	 * @see ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent event) {

		String command = event.getActionCommand();
		performAction(command);
	}

	/**
	 * Exports the maps.
	 * 
	 * @param operation the operation
	 */
	private void performAction(String operation) {

		try {
			ExportImportModel exportImportModel = (ExportImportModel) eiManager.getXgTable().getModel();

			int rowCount = exportImportModel.getRowCount();
			List<String> maps = new ArrayList<String>();
			for (int i = 0; i < rowCount; i++) {
				ManagerRow row = exportImportModel.getRow(i);
				if (((Boolean) exportImportModel.getValueAt(i, 0)).booleanValue()) {
					maps.add(row.getValue(1).toString());
					System.out.println(row.getValue(1));
				}
			}
			if (maps.isEmpty()) {
				if (title.equals(ActionConstants.IMPORT)) {
					JOptionPane.showMessageDialog(applet, "Select at least one items");
					return;
				}
				int option = JOptionPane.showConfirmDialog(applet, title
						+ " all ?");
				if (option != JOptionPane.YES_OPTION) {
					JOptionPane.showMessageDialog(applet, "Select one or more items");
					return;
				}
				for (int i = 0; i < rowCount; i++) {
					ManagerRow row = exportImportModel.getRow(i);
					maps.add(row.getValue(1).toString());
					System.out.println(row.getValue(1));
				}
			}

			ArrayList<Object> reqList = new ArrayList<Object>();
			reqList.add(operation.toUpperCase());
			reqList.add(maps);
			reqList.add(eiManager.getName());

			List resList = (List) HttpObjectComm.postObject(applet.getServerURL()
					+ "servlet/ManagerServlet", reqList, true, applet.getWaitCursor());
			String message = (String) resList.get(0);
			JOptionPane.showMessageDialog(eiManager.getExpImpManager(), message);
		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(eiManager.getExpImpManager(), operation
					+ " maps failed reason :" + ex.getMessage());
		}
	}
}
