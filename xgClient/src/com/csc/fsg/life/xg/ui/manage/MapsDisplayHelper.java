/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.manage;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.*;
import com.csc.fsg.life.xg.tablemodels.*;
import com.csc.fsg.life.xg.ui.*;
import com.csc.fsg.life.xg.ui.actions.ActionMapsManager;
import com.csc.fsg.life.xg.ui.xgtable.*;

public class MapsDisplayHelper {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	static final int DELETE_COLUMN = 0;
	static final int MAP_NAME_COLUMN = 1;
	static final int LOCK_COLUMN = 2;
	static final int LAST_CHANGED_BY = 3;
	static final int TIME_MODIFIED = 4;
	static final int DESCRIPTION_COLUMN = 5;
	private final MapsManagerFrame frame;
	private final XGApplet applet;

	public MapsDisplayHelper(XGApplet applet, MapsManagerFrame frame) {
		this.applet = applet;
		this.frame = frame;
	}

	public MapsTable getMapsTable() {
		final MapsTable mapsTable = new MapsTable();
		mapsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		// mapsTable.setRowHeight(20);
		mapsTable.setColumnSelectionAllowed(false);
		mapsTable.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);
		mapsTable.getTableHeader().setReorderingAllowed(false);

		// Selection mode
		updateSelectionModel(mapsTable);

		mapsTable.addKeyListener(new KeyAdapter() {
			public void keyPressed(KeyEvent keyEvent) {
				if (keyEvent.getKeyCode() == KeyEvent.VK_DELETE
						&& mapsTable.getSelectedRowCount() > 0) {

					ActionMapsManager actionMapManager = new ActionMapsManager(
							ActionMapsManager.DELETE, frame);
					actionMapManager.deleteMaps();

				}
			}
		});
		mapsTable.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				super.mouseClicked(e);
				String lockedUser = (String) mapsTable.getValueAt(mapsTable
						.getSelectedRow(), LOCK_COLUMN);
				if (e.getClickCount() == 2) {
					if (mapsTable.getSelectedColumn() == MAP_NAME_COLUMN) {

						String selectedMap = (String) mapsTable.getValueAt(
								mapsTable.getSelectedRow(), MAP_NAME_COLUMN);

						frame.openMap(selectedMap);
					} else if (mapsTable.getSelectedColumn() == LOCK_COLUMN) {
						if (applet.hasUpdateAuthority() && lockedUser != null
								&& lockedUser.trim().length() > 0) {

							int option = JOptionPane.showConfirmDialog(applet,
							"Do you want to unlock the map?");
							if (option == JOptionPane.YES_OPTION) {
								
								ActionMapsManager actionMapManager = new ActionMapsManager(
										ActionMapsManager.UNLOCK, frame);
								actionMapManager.unlockMap();
							}
						}

					} else if (mapsTable.getSelectedColumn() == DESCRIPTION_COLUMN) {
						if (applet.hasUpdateAuthority()
								&& (lockedUser == null || lockedUser.trim().length() == 0)) {

							new MapInfoUpdateFrame(frame);
						}
					} else {
						return;
					}

				}
			}
		});
		loadData(mapsTable);
		return mapsTable;
	}

	private void updateSelectionModel(final XGTable xgTable) {
		ListSelectionModel lsm = xgTable.getSelectionModel();
		lsm.addListSelectionListener(new ListSelectionListener() {

			public void valueChanged(ListSelectionEvent e) {

				// Ignore extra messages.
				if (e.getValueIsAdjusting())
					return;

				ListSelectionModel lsm = (ListSelectionModel) e.getSource();
				if (lsm.isSelectionEmpty()) {

					frame.unlockBtn.setEnabled(false);
					frame.openButton.setEnabled(false);
					frame.delButton.setEnabled(false);
				} else {

					frame.openButton.setEnabled(true);
					frame.delButton.setEnabled(applet.hasUpdateAuthority());
					int selectionIndex = lsm.getMinSelectionIndex();
					MapsTableModel model = (MapsTableModel) xgTable.getModel();
					ManagerRow row = model.getRow(selectionIndex);
					String lockedBy = (String) row.getValue(LOCK_COLUMN);
					if (lockedBy != null && lockedBy.trim().length() > 0) {
						frame.unlockBtn.setEnabled(applet.hasUpdateAuthority());
					} else {
						frame.unlockBtn.setEnabled(false);
					}
				}
			}
		});
	}

	/**
	 * Loads maps data.
	 */
	private MapsTableModel loadData(MapsTable mapsTable) {
		MapsTableModel mapsModel = null;
		try {
			List<String> reqList = new ArrayList<String>();
			reqList.add("MAPS");

            List resList = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/ManagerServlet", reqList, true, applet
                    .getWaitCursor());
			String[] columns = (String[]) resList.get(0);
			Vector<ManagerRow> rows = (Vector<ManagerRow>) resList.get(1);
			UserData userData = (UserData) resList.get(2);
			applet.setUserData(userData);
			mapsModel = new MapsTableModel(rows, columns) {

				private static final long serialVersionUID = -5640193523594228461L;

				public boolean isCellEditable(int rowIndex, int columnIndex) {
					if (columnIndex == DELETE_COLUMN)
						return true;
					return false;
				}

				public Class getColumnClass(int columnIndex) {
					if (columnIndex == DELETE_COLUMN)
						return Boolean.class;
					return super.getColumnClass(columnIndex);
				}

			};
			mapsTable.setModel(mapsModel);
			mapsTable.setDimensions();
		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(applet, "Unable to load the Maps Manager." + ex.getMessage());
		}
		return mapsModel;
	}
    public class MyTableHeaderRenderer extends JLabel implements TableCellRenderer {

		private static final long serialVersionUID = -6693399460168985781L;

		public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int rowIndex, int vColIndex) {
			// Configure the component with the specified value
			setFont(new Font("verdana", Font.BOLD, 12));
			setForeground(Color.BLACK);
			setBackground(Color.WHITE);
			setBorder(BorderFactory.createEtchedBorder());
			setText(value.toString());
			setHorizontalAlignment(JLabel.CENTER);
			setIcon(null);
			setToolTipText((String) value);
			return this;
		}
	}

	public class MapsTableModel extends ManagerModel {

		private static final long serialVersionUID = -7695132568994659966L;

		public MapsTableModel(Vector<ManagerRow> rowObjects, String[] columnNames) {
			super(rowObjects, columnNames);
		}

		public boolean isCellEditable(int rowIndex, int columnIndex) {
			if (columnIndex == MapsDisplayHelper.DELETE_COLUMN)
				return true;
			return false;
		}

		public Class<?> getColumnClass(int columnIndex) {
			if (columnIndex == MapsDisplayHelper.DELETE_COLUMN)
				return Boolean.class;
			return super.getColumnClass(columnIndex);
		}
	}

	public class MapsTable extends XGTable {

		private static final long serialVersionUID = 4200693132589407676L;

		public void setDimensions() {
            Dimension tableDim = new Dimension(getPreferredSize().width, getPreferredScrollableViewportSize().height);
			setPreferredScrollableViewportSize(tableDim);

			// Customize Header
			MyTableHeaderRenderer headerRenderer = new MyTableHeaderRenderer();
			for (int i = 0; i < getModel().getColumnCount(); i++) {
				TableColumn column = getColumnModel().getColumn(i);
				column.setHeaderRenderer(headerRenderer);
			}
			initColumnSizes();
			updateUI();
		}

		private void initColumnSizes() {

			TableColumn column = null;

			// Delete
			column = getColumnModel().getColumn(DELETE_COLUMN);
			column.setPreferredWidth(50);
			column.setMaxWidth(50);

			// Map name
			column = getColumnModel().getColumn(MAP_NAME_COLUMN);
			column.setPreferredWidth(200);

			// Status
			column = getColumnModel().getColumn(LOCK_COLUMN);
			column.setPreferredWidth(80);

			// Last change user
			column = getColumnModel().getColumn(LAST_CHANGED_BY);
			column.setPreferredWidth(80);

			// Last change time
			column = getColumnModel().getColumn(TIME_MODIFIED);
			column.setPreferredWidth(100);

			// description
			column = getColumnModel().getColumn(DESCRIPTION_COLUMN);
			column.setPreferredWidth(300);
		}
       public Component prepareRenderer(TableCellRenderer renderer, int rowIndex, int vColIndex) {
    	   
			Component c = super.prepareRenderer(renderer, rowIndex, vColIndex);
			String lockedUser = (String) getValueAt(rowIndex, LOCK_COLUMN);
			Object valueAt = getValueAt(rowIndex, vColIndex);
			
			if (lockedUser != null && lockedUser.trim().length() > 0) {
				c.setBackground(Color.yellow);
			} else if (rowIndex % 2 == 0 && !isCellSelected(rowIndex, vColIndex)) {
				c.setBackground(new Color(250,250,250));
			} else if (isCellSelected(rowIndex, vColIndex)) {
			} else {
				c.setBackground(Color.WHITE);
			}
			
			if (vColIndex == MAP_NAME_COLUMN) {
				setToolTipText("Double click on the map " + valueAt + " to open");
			} else if (vColIndex == LOCK_COLUMN) {
				if (lockedUser.equals("")) {
					setToolTipText("Map is not locked");
				} else {
					setToolTipText("Double click the user " + valueAt + " to unlock the map");
				}
			} else if (vColIndex == LAST_CHANGED_BY) {
				setToolTipText("Map was last changed by " + valueAt);
			} else if (vColIndex == TIME_MODIFIED) {
				setToolTipText("Map was last changed at " + valueAt);
			} else if (vColIndex == DESCRIPTION_COLUMN) {
				setToolTipText("Double click to change the description");
			} else if (vColIndex == DELETE_COLUMN) {
				if (isCellSelected(rowIndex, vColIndex)) {
					
					setToolTipText("Uncheck the box to undelete");
				} else {
					setToolTipText("Check the box to delete and Press the Delete Button");
				}
			}
			return c;
		}
	}
}
