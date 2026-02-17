/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.manage;

import java.awt.Dimension;
import java.awt.event.*;
import java.util.*;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.TableColumn;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.*;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtable.XGTable;

/**
 * The Class DataSourceManagerFrame.
 */
public class UserManagerFrame implements ActionListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private XGTable xgTable = null;
	private RoundedButton addBtn = null;
	private RoundedButton updateBtn = null;
	private RoundedButton deleteBtn = null;
	private RoundedButton changePassBtn = null;
	private XGApplet applet;
	private DNDFrame dndFrame;
	private JInternalFrame userManager;
	private ManagerModel managerModel;

	/**
	 * This is the default constructor.
	 *
	 * @param dndFrame the dnd frame
	 */
	public UserManagerFrame(DNDFrame dndFrame) {

		this.dndFrame = dndFrame;
		applet = dndFrame.getParentFrame();
		initComponents();
	}

	/**
	 * Inits the components.
	 */
	private void initComponents() {

		try {

			Object[] btns = getButtons();
			JScrollPane tableScroll = getTableScroll();
			JOptionPane jop = new JOptionPane(tableScroll, JOptionPane.PLAIN_MESSAGE, JOptionPane.NO_OPTION, null, btns);
			userManager = jop.createInternalFrame(dndFrame, "User Manager");
			userManager.setClosable(false);
			userManager.setMaximizable(true);
			userManager.setIconifiable(true);
			userManager.setResizable(true);
			userManager.setVisible(true);
			userManager.setFrameIcon(dndFrame.getParentFrame().getCscIcon());
			userManager.updateUI();
			JMenu menu = dndFrame.getMainMenuBar().getMenu(MenuBuilder.MANAGE_MENU);
			// Users position is 5(counting from 0, then it becomes 4) in the menu
			menu.getItem(4).setEnabled(false);
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(dndFrame, e.getMessage());
		}
	}

	/**
	 * Gets the buttons.
	 *
	 * @return the buttons
	 */
	private Object[] getButtons() {

		addBtn = new RoundedButton("Add");
		addBtn.setActionCommand("Add");
		addBtn.addActionListener(this);

		updateBtn = new RoundedButton("Update");
		updateBtn.setEnabled(false);
		updateBtn.setActionCommand("Update");
		updateBtn.addActionListener(this);

		deleteBtn = new RoundedButton("Delete");
		deleteBtn.setEnabled(false);
		deleteBtn.setActionCommand("Delete");
		deleteBtn.addActionListener(this);

		changePassBtn = new RoundedButton("Change Password");
		changePassBtn.setActionCommand("Change Password");
		changePassBtn.addActionListener(this);

		RoundedButton cancelBtn = new RoundedButton("Cancel");
		cancelBtn.setActionCommand("Cancel");
		cancelBtn.addActionListener(this);

		Object[] btns = new Object[]{addBtn, updateBtn, deleteBtn,
				changePassBtn, cancelBtn};
		return btns;
	}

	/**
	 * Loads users data.
	 */
	private void loadData() {

		try {
			List<String> reqList = new ArrayList<String>();
			reqList.add("USERS");

			List resList = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/ManagerServlet", reqList, true, applet.getWaitCursor());
			String[] columns = (String[]) resList.get(0);
			Vector<ManagerRow> rows = (Vector<ManagerRow>) resList.get(1);
			managerModel = new ManagerModel(rows, columns);
			xgTable.setModel(managerModel);

		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(applet, "Unable to load the Maps Manager." + ex.getMessage());
		}
	}

	/**
	 * This method initializes jScrollPane.
	 *
	 * @return javax.swing.JScrollPane
	 */
	private JScrollPane getTableScroll() {

		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
		xgTable = new XGTable();
		xgTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		// xgTable.setRowHeight(20);
		xgTable.setColumnSelectionAllowed(false);
		xgTable.getTableHeader().setReorderingAllowed(false);
		xgTable.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);
		ListSelectionModel lsm = xgTable.getSelectionModel();
		lsm.addListSelectionListener(new ListSelectionListener() {

			public void valueChanged(ListSelectionEvent e) {

				// Ignore extra messages.
				if (e.getValueIsAdjusting())
					return;

				ListSelectionModel lsm = (ListSelectionModel) e.getSource();
				if (lsm.isSelectionEmpty()) {
					updateBtn.setEnabled(false);
					deleteBtn.setEnabled(false);
				} else {
					updateBtn.setEnabled(true);
					deleteBtn.setEnabled(true);
				}
			}
		});
		loadData();
		initColumnSizes(xgTable);
		Dimension tableDim = new Dimension(xgTable.getPreferredSize().width, xgTable.getPreferredScrollableViewportSize().height );
		xgTable.setPreferredScrollableViewportSize(tableDim);

		Object[] rowIndexes = new Object[managerModel.getRowCount()];
		for (int i = 0; i < rowIndexes.length; i++) {
			rowIndexes[i] = String.valueOf(i + 1);
		}
		JList rowHeader = new JList(rowIndexes);
		rowHeader.setFixedCellWidth(35);

		rowHeader.setFixedCellHeight(xgTable.getRowHeight());
		rowHeader.setCellRenderer(new RowHeaderRenderer(xgTable));

		scrollPane.setRowHeaderView(rowHeader);
		scrollPane.setViewportView(xgTable);
		scrollPane.setViewportView(xgTable);
		return scrollPane;
	}

	/**
	 * Inits the table column sizes.
	 *
	 * @param table the table
	 */
	private void initColumnSizes(JTable table) {

		TableColumn column = null;

		// User Id
		column = table.getColumnModel().getColumn(0);
		column.setPreferredWidth(100);

		// First Name
		column = table.getColumnModel().getColumn(1);
		column.setPreferredWidth(200);

		// Last Name
		column = table.getColumnModel().getColumn(2);
		column.setPreferredWidth(200);

		// Middle Initial
		column = table.getColumnModel().getColumn(3);
		column.setPreferredWidth(50);

		// E-Mail ID
		column = table.getColumnModel().getColumn(4);
		column.setPreferredWidth(200);

	}

	/**
	 * Gets the selected row.
	 *
	 * @return the selected row
	 */
	public ManagerRow getSelectedRow() {

		ListSelectionModel selectionModel = xgTable.getSelectionModel();

		int minIndex = selectionModel.getMinSelectionIndex();
		if (minIndex == -1) {
			return null;
		}
		ManagerModel model = (ManagerModel) xgTable.getModel();
		ManagerRow row = model.getRow(minIndex);
		return row;
	}

	/* (non-Javadoc)
	 * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	public void actionPerformed(ActionEvent e) {

		String command = e.getActionCommand();
		if ("Add".equals(command)) {
			new UserInfoFrame(this, false);
		} else if ("Update".equals(command)) {
			new UserInfoFrame(this, true);
		} else if ("Delete".equals(command)) {
			deleteUser();
		} else if ("Change Password".equals(command)) {
			new PasswordChangeDialog(this);
		} else if ("Cancel".equals(command)) {
			userManager.dispose();
			JMenu menu = dndFrame.getMainMenuBar().getMenu(MenuBuilder.MANAGE_MENU);
			// Users position is 5(counting from 0, then it becomes 4) in the menu
			menu.getItem(4).setEnabled(true);
		}
	}

	/**
	 * Delete user.
	 */
	private void deleteUser() {

		try {
			ListSelectionModel selectionModel = xgTable.getSelectionModel();

			int minIndex = selectionModel.getMinSelectionIndex();
			ManagerModel model = (ManagerModel) xgTable.getModel();
			ManagerRow row = model.getRow(minIndex);

			List reqList = new ArrayList();
			reqList.add("DELETEUSER");
			reqList.add(row);

			List resList = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/ManagerServlet", reqList, true, applet.getWaitCursor());
			String message = (String) resList.get(0);
			JOptionPane.showMessageDialog(userManager, message);

			// update the users info table with latest info
			//String[] columns = (String[]) resList.get(1);
			Vector<ManagerRow> rows = (Vector<ManagerRow>) resList.get(2);
			ManagerModel managerModel = (ManagerModel) xgTable.getModel();
			managerModel.setRowsVector(rows);
			xgTable.updateUI();

		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(applet, "Unable to delete user :" + ex.getMessage());
		}
	}

	/**
	 * Gets the dnd frame.
	 *
	 * @return the dndFrame
	 */
	public DNDFrame getDndFrame() {

		return dndFrame;
	}

	/**
	 * Gets the xg table.
	 *
	 * @return the xgTable
	 */
	public XGTable getXgTable() {

		return xgTable;
	}

	/**
	 * Gets the applet.
	 *
	 * @return the applet
	 */
	public XGApplet getApplet() {

		return applet;
	}

	/**
	 * Gets the user manager.
	 *
	 * @return the userManager
	 */
	public JInternalFrame getUserManager() {

		return userManager;
	}
}
