/*
 * Technical Enhancement #T0107 (Re-Mapper)
 * Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ui.manage;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
import javax.swing.table.TableColumn;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.actions.ActionConstants;
import com.csc.fsg.life.xg.ui.actions.ActionExportImport;
import com.csc.fsg.life.xg.ui.clientutils.MenuBuilder;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtable.XGTable;

/**
 * The Class ExportManagerFrame.
 */
public class ExpImpManagerFrame {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private static final int MAP_NAME_COLUMN = 1;
	private XGTable xgTable;
	private JTextField nameTF;
	private RoundedButton button;
	private XGApplet applet;
	private JInternalFrame expImpManager;
	private String title = ActionConstants.IMPORT;
	private DNDFrame dndFrame;
	private JTextField filterField;
	private ExportImportModel managerModel;

	/**
	 * This is the xxx default constructor.
	 *
	 * @param isExport the is export
	 * @param dndFrame the dnd frame
	 */
	public ExpImpManagerFrame(DNDFrame dndFrame, boolean isExport) {

		if (isExport) {
			title = ActionConstants.EXPORT;
		}
		this.dndFrame = dndFrame;
		applet = dndFrame.getParentFrame();
		initComponents();
	}

	/**
	 * Inits the components.
	 */
	private void initComponents() {

		try {

			JScrollPane tableScroll = getTableScroll();

			JPanel contentPane = new JPanel(new BorderLayout());
			contentPane.add(getFilterPanel(), BorderLayout.NORTH);
			contentPane.add(tableScroll, BorderLayout.CENTER);
			contentPane.add(getButtonsPanel(), BorderLayout.SOUTH);
			expImpManager = new JInternalFrame(title + " Maps Manager", true, false, true, true);
			expImpManager.setFrameIcon(dndFrame.getParentFrame().getCscIcon());;
			expImpManager.addInternalFrameListener(new InternalFrameAdapter() {

				@Override
				public void internalFrameDeactivated(InternalFrameEvent e) {

					// int i = JOptionPane.showConfirmDialog(applet, "Close this
					// dialog ?");
					// if( i == JOptionPane.YES_OPTION ){
					// impExpFrame.dispose();
					// } else{
					// applet.getDesktopPane().moveToFront(impExpFrame);
					// try {
					// impExpFrame.setSelected(true);
					// } catch (PropertyVetoException e1) {
					// e1.printStackTrace();
					// }
					// }
				}
			});
			expImpManager.setIconifiable(true);
			expImpManager.setContentPane(contentPane);
			Utils.setRelativeSize(expImpManager, applet, 2, 3);
			expImpManager.setMinimumSize(expImpManager.getSize());

			applet.getDesktopPane().add(expImpManager, Integer.valueOf(2));
			expImpManager.setVisible(true);

			JMenu menu = dndFrame.getMainMenuBar().getMenu(MenuBuilder.MANAGE_MENU);
			// Import position is 0 and export position is 1 in the menu
			if (ActionConstants.IMPORT.equals(title)) {
				menu.getItem(0).setEnabled(false);
			} else {
				menu.getItem(1).setEnabled(false);
			}
		} catch (Exception e) {
			log.error("", e);
			JOptionPane.showMessageDialog(dndFrame, e.getMessage());
		}
	}

	private JPanel getFilterPanel() {

		JPanel filterPanel = new JPanel();
		BoxLayout boxLayout = new BoxLayout(filterPanel, BoxLayout.X_AXIS);
		filterPanel.setLayout(boxLayout);

		filterField = new JTextField(50);
		filterField.setMaximumSize(new Dimension(filterField.getMaximumSize().width, filterField.getPreferredSize().height));
		filterField.requestFocus();
		filterField.addKeyListener(new KeyAdapter() {

			@Override
			public void keyReleased(KeyEvent e) {

				SwingUtilities.invokeLater(new Runnable() {

					public void run() {

						filter();
					}
				});
			}
		});
		final JCheckBox selection = new JCheckBox("Selected");
		selection.addChangeListener(new ChangeListener() {

			public void stateChanged(ChangeEvent e) {

				if (selection.isSelected()) {
					filterField.setEditable(false);

					int rowCount = managerModel.getRowCount();
					Vector<ManagerRow> maps = new Vector<ManagerRow>();
					for (int i = 0; i < rowCount; i++) {
						ManagerRow row = managerModel.getRow(i);
						if (((Boolean) managerModel.getValueAt(i, 0)).booleanValue()) {
							maps.add(row);
						}
					}
					ExportImportModel tempModel = new ExportImportModel(maps, managerModel.columnNames);
					xgTable.setModel(tempModel);
				} else {
					filterField.setEditable(true);
					xgTable.setModel(managerModel);
				}
				initColumnSizes(xgTable);
			}
		});

		Dimension prefSize = new Dimension(10, filterField.getPreferredSize().height + 10);
		Dimension maxSize = new Dimension(Short.MAX_VALUE, filterField.getPreferredSize().height + 10);

		filterPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		filterPanel.add(new JLabel("Filter :"));
		filterPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		filterPanel.add(filterField);
		filterPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		filterPanel.add(selection);
		filterPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		filterPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		return filterPanel;
	}

	private void filter() {

		String filterText = filterField.getText();

		int defSize = managerModel.getRowCount();

		Vector<ManagerRow> filtered = new Vector<ManagerRow>();
		if (filterText.trim().length() == 0) {
			xgTable.setModel(managerModel);
			initColumnSizes(xgTable);
			return;
		}

		String rhs = filterText.toUpperCase();
		for (int i = 0; i < defSize; i++) {
			String currentElem = (String) managerModel.getValueAt(i, ExpImpManagerFrame.MAP_NAME_COLUMN);

			String lhs = currentElem.toUpperCase();

			if (lhs.indexOf(rhs) != -1) {
				ManagerRow row = managerModel.getRow(i);
				filtered.add(row);
			}
		}
		ExportImportModel filteredMapsModel = new ExportImportModel(filtered, managerModel.columnNames);
		xgTable.setModel(filteredMapsModel);
		initColumnSizes(xgTable);
	}

	private JPanel getButtonsPanel() throws Exception {

		JPanel buttonsPanel = new JPanel();
		BoxLayout boxLayout = new BoxLayout(buttonsPanel, BoxLayout.X_AXIS);
		buttonsPanel.setLayout(boxLayout);

		JLabel label = new JLabel(title + " Name");

		nameTF = new JTextField(15);
		nameTF.setMaximumSize(new Dimension(nameTF.getMaximumSize().width, nameTF.getPreferredSize().height));
		nameTF.addCaretListener(new CaretListener() {

			public void caretUpdate(CaretEvent e) {

				enableControls();
			}
		});
		label.setLabelFor(nameTF);

		button = new RoundedButton(title);
		button.setActionCommand(title);
		button.setAction(new ActionExportImport(title, this));

		RoundedButton cancelBtn = new RoundedButton("Cancel");
		cancelBtn.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				expImpManager.dispose();
				JMenu menu = dndFrame.getMainMenuBar().getMenu(MenuBuilder.MANAGE_MENU);
				// Datasource position is 3 in the menu
				if (ActionConstants.IMPORT.equals(title)) {
					menu.getMenuComponent(0).setEnabled(true);
				} else {
					menu.getMenuComponent(1).setEnabled(true);
				}
			}
		});

		Dimension prefSize = new Dimension(10, button.getPreferredSize().height + 15);
		Dimension maxSize = new Dimension(Short.MAX_VALUE, filterField.getPreferredSize().height + 15);

		buttonsPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		buttonsPanel.add(label);
		buttonsPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		buttonsPanel.add(nameTF);
		buttonsPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		buttonsPanel.add(button);
		buttonsPanel.add(cancelBtn);
		buttonsPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		buttonsPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		return buttonsPanel;

	}

	/**
	 * Loads the import/export data.
	 */
	private void loadData() {

		try {
			List<String> reqList = new ArrayList<String>();
			reqList.add(title.toUpperCase() + "ABLEFILES");

			List resList = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/ManagerServlet", reqList, true, applet.getWaitCursor());
			String[] columns = (String[]) resList.get(0);
			Vector rows = (Vector) resList.get(1);
			managerModel = new ExportImportModel(rows, columns);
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

		JScrollPane tableScroll = new JScrollPane();
		tableScroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		tableScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

		xgTable = new XGTable();
		// xgTable.setRowHeight(20);
		xgTable.setColumnSelectionAllowed(false);
		xgTable.setAutoResizeMode(JTable.AUTO_RESIZE_LAST_COLUMN);
		xgTable.getTableHeader().setReorderingAllowed(false);

		loadData();
		initColumnSizes(xgTable);
		Dimension tableDim = new Dimension(xgTable.getPreferredSize().width, xgTable.getPreferredScrollableViewportSize().height);
		xgTable.setPreferredScrollableViewportSize(tableDim);
		xgTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		Object[] rowIndexes = new Object[managerModel.getRowCount()];
		for (int i = 0; i < rowIndexes.length; i++) {
			rowIndexes[i] = String.valueOf(i + 1);
		}
		JList rowHeader = new JList(rowIndexes);
		rowHeader.setFixedCellWidth(35);

		rowHeader.setFixedCellHeight(xgTable.getRowHeight());
		rowHeader.setCellRenderer(new RowHeaderRenderer(xgTable));

		tableScroll.setRowHeaderView(rowHeader);

		tableScroll.setViewportView(xgTable);
		return tableScroll;
	}

	/**
	 * Enables controls.
	 */
	private void enableControls() {

		String exportName = getName();
		if (exportName != null && exportName.trim().length() > 0) {
			button.setEnabled(true);
		} else
			button.setEnabled(false);
	}

	/**
	 * Inits the table column sizes.
	 *
	 * @param table the table
	 */
	private void initColumnSizes(JTable table) {

		TableColumn column = null;

		column = table.getColumnModel().getColumn(0);
		column.setPreferredWidth(50);
		column.setMaxWidth(50);

		column = table.getColumnModel().getColumn(1);
		column.setPreferredWidth(400);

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
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {

		return nameTF.getText();
	}

	/**
	 * Gets the exp imp manager.
	 *
	 * @return the expImpManager
	 */
	public JInternalFrame getExpImpManager() {

		return expImpManager;
	}

	public class ExportImportModel extends ManagerModel {

		private static final long serialVersionUID = -1955173502884908973L;

		public ExportImportModel(Vector<ManagerRow> rowObjects, String[] columnNames) {

			super(rowObjects, columnNames);
		}

		@Override
		public boolean isCellEditable(int rowIndex, int columnIndex) {

			if (columnIndex == 0)
				return true;
			return false;
		}

		@Override
		public Class<?> getColumnClass(int columnIndex) {

			if (columnIndex == 0)
				return Boolean.class;
			return super.getColumnClass(columnIndex);
		}
	}
}
