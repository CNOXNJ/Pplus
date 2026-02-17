/*
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.actions;

import java.awt.Dimension;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.manage.*;
import com.csc.fsg.life.xg.ui.manage.MapsDisplayHelper.*;
import com.csc.fsg.life.xg.ui.xgtable.XGTable;

/**
 * The Class ActionMapsManager.
 */
public class ActionMapsManager extends AbstractAction {

	private static final long serialVersionUID = 8837033362595594080L;
	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);

	/** The Constant UPDATE. */
	public static final String UPDATE = "Edit";

	/** The Constant UNLOCK. */
	public static final String UNLOCK = "Unlock";
	public static final String DELETE = "Delete";
	public static final String OPEN = "Open";

	private MapsManagerFrame mapsManagerFrame;
	private XGApplet applet;

	/**
	 * The Constructor.
	 * 
	 * @param commandString the command string
	 * @param mapsManagerFrame the maps manager frame
	 */
	public ActionMapsManager(String commandString,
			MapsManagerFrame mapsManagerFrame) {

		super(commandString);
		setEnabled(false);
		this.mapsManagerFrame = mapsManagerFrame;
		applet = mapsManagerFrame.getParentFrame();
	}

	/**
	 * Action performed.
	 * 
	 * @param event the event
	 * @see ActionListener#actionPerformed(ActionEvent)
	 */
	public void actionPerformed(ActionEvent event) {

		String command = event.getActionCommand();
		if (UPDATE.equals(command)) {
			new MapInfoUpdateFrame(mapsManagerFrame);
		} else if (UNLOCK.equals(command)) {
			unlockMap();
		} else if (OPEN.equals(command)) {
			MapsTable mapsTable = mapsManagerFrame.getMapsTable();
			int selectedRow = mapsTable.getSelectedRow();
			String selectedMap = (String) mapsTable.getValueAt(selectedRow, 1);
			mapsManagerFrame.openMap(selectedMap);
		} else if (DELETE.equals(command)) {
			deleteMaps();
		}
	}

	public void deleteMaps() {
		MapsTable mapsTable = mapsManagerFrame.getMapsTable();
		int rowCount = mapsTable.getRowCount();
		MapsTableModel model = (MapsTableModel) mapsTable.getModel();
		List<String> mapsToDelete = new ArrayList<String>();
		Vector<Vector<String>> deletedRows = new Vector<Vector<String>>();
		for (int i = 0; i < rowCount; i++) {
			ManagerRow row = model.getRow(i);
			Boolean delFlag = (Boolean) row.getValue(0);
			if (delFlag.booleanValue()) {
				String deleteMap = row.getValue(1).toString();
				mapsToDelete.add(deleteMap);
				Vector<String> deletedRow = new Vector<String>();
				deletedRow.add(deleteMap);
				deletedRows.add(deletedRow);
			}
		}
		if (mapsToDelete.isEmpty()) {
			// get the current selection
			int selectedRow = mapsTable.getSelectedRow();
			String selectedMap = (String) mapsTable.getValueAt(selectedRow, 1);
			mapsToDelete.add(selectedMap);
			Vector<String> deletedRow = new Vector<String>();
			deletedRow.add(selectedMap);
			deletedRows.add(deletedRow);
			
		}
		JScrollPane pane = new JScrollPane();
		pane.setPreferredSize(new Dimension(350, 150));
		pane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		pane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		Vector<String> cols = new Vector<String>();
		cols.add("Map");
		pane.getViewport().add(new XGTable(deletedRows, cols));
		int option = JOptionPane.showConfirmDialog(applet, pane, "Delete following map(s)...",
				 JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
		if (option == JOptionPane.YES_OPTION) {

			List<List<String>> send = new ArrayList<List<String>>();
			send.add(mapsToDelete);
			List result;
			Object status = "";
			try {
				result = (List<Vector<String>>) HttpObjectComm.postObject(applet.getServerURL()
						+ "servlet/DeleteMapServlet", send, false, applet.getWaitCursor());
				deletedRows.clear();
				deletedRows.addAll(result);
				pane.getViewport().add(new XGTable(deletedRows, cols));
				status = pane;
			} catch (Exception e) {
				status = e.getMessage();
			}
			JOptionPane.showInternalMessageDialog(mapsManagerFrame, status, "Map(s) delete result", JOptionPane.PLAIN_MESSAGE);
			applet.getDNDFrame().reloadMapsManager();
			return;
		}
	}

	/**
	 * Unlock the maps.
	 */
	public void unlockMap() {

		try {
			MapsTable mapsTable = mapsManagerFrame.getMapsTable();
			ListSelectionModel selectionModel = mapsTable.getSelectionModel();

			int minIndex = selectionModel.getMinSelectionIndex();
			ManagerModel model = (ManagerModel) mapsTable.getModel();
			ManagerRow row = model.getRow(minIndex);
			List<Object> maps = new ArrayList<Object>();
			maps.add(row.getValue(1));

			List<Object> reqList = new ArrayList<Object>();
			reqList.add("UNLOCKMAPS");
			reqList.add(maps);

			List resList = (ArrayList) HttpObjectComm.postObject(applet.getServerURL()
					+ "servlet/ManagerServlet", reqList, true, applet.getWaitCursor());
			String message = (String) resList.get(0);
			JOptionPane.showMessageDialog(applet, message);

			// update the maps info table with latest info
			// String[] columns = (String[]) resList.get(1);
			Vector rows = (Vector) resList.get(2);
			MapsTableModel managerModel2 = (MapsTableModel) mapsTable.getModel();
			managerModel2.setRowsVector(rows);
			mapsTable.setDimensions();
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(applet, "Unable to unlock Map :"
					+ e.getMessage());
		}
	}
}
