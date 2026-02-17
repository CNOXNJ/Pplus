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
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComboBox;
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
import javax.swing.event.InternalFrameAdapter;
import javax.swing.event.InternalFrameEvent;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.TableColumn;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.communication.HttpObjectComm;
import com.csc.fsg.life.xg.tablemodels.ManagerRow;
import com.csc.fsg.life.xg.ui.XGApplet;
import com.csc.fsg.life.xg.ui.clientutils.MenuBuilder;
import com.csc.fsg.life.xg.ui.clientutils.RoundedButton;
import com.csc.fsg.life.xg.ui.clientutils.Utils;
import com.csc.fsg.life.xg.ui.mapper.DNDFrame;
import com.csc.fsg.life.xg.ui.xgtable.XGTable;

/**
 * The Class DataSourceManagerFrame. Used for maintaining the map data sources.
 */
public class DataSourceManagerFrame implements ActionListener {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	private XGTable xgTable = null;
	private RoundedButton updateBtn = null;
	private XGApplet applet;
	private DNDFrame dndFrame;
	private JInternalFrame dsManagerFrame;
	private JTextField filterField;
	private JComboBox comboBox;
	private String filterSource;
	private String filterText;
	private Vector<ManagerRow> rowObjects = null;
	private String[] columnNames = null;
	private boolean matchCase = false;
	private String rowValue;
	private ManagerModel managerModel;

	/**
	 * This is the default constructor.
	 *
	 * @param dndFrame the dnd frame
	 */
	public DataSourceManagerFrame(DNDFrame dndFrame) {

		this.dndFrame = dndFrame;
		applet = dndFrame.getParentFrame();
		applet.setDataSourceManager(this);
		initComponents();
	}

	/**
	 * Inits the components.
	 */
	private void initComponents() {

		try {

			JScrollPane mainScroll = getTableScroll();
			JPanel contentPane = new JPanel(new BorderLayout());
			contentPane.add(getFilterPanel(), BorderLayout.NORTH);
			contentPane.add(mainScroll, BorderLayout.CENTER);
			contentPane.add(getButtonsPanel(), BorderLayout.SOUTH);

			dsManagerFrame = new JInternalFrame("Data Source Manager", true, false, true, true);
			dsManagerFrame.setFrameIcon(dndFrame.getParentFrame().getCscIcon());

			dsManagerFrame.addInternalFrameListener(new InternalFrameAdapter() {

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
			dsManagerFrame.setIconifiable(true);
			dsManagerFrame.setContentPane(contentPane);
			Utils.setRelativeSize(dsManagerFrame, applet, 4, 4);
			dsManagerFrame.setMinimumSize(dsManagerFrame.getSize());

			applet.getDesktopPane().add(dsManagerFrame, Integer.valueOf(2));
			dsManagerFrame.setVisible(true);

			JMenu menu = dndFrame.getMainMenuBar().getMenu(MenuBuilder.MANAGE_MENU);
			// Datasource position is 4(counting from 0, it becomes 3) in the
			// menu
			menu.getMenuComponent(3).setEnabled(false);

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

	private JPanel getButtonsPanel() {

		JPanel buttonPanel = new JPanel();

		RoundedButton addBtn = new RoundedButton("Add");
		addBtn.setActionCommand("Add");
		addBtn.addActionListener(this);
		addBtn.setEnabled(applet.hasUpdateAuthority());

		updateBtn = new RoundedButton("Update");
		updateBtn.addActionListener(this);
		updateBtn.setEnabled(false);


		RoundedButton cancelBtn = new RoundedButton("Cancel");
		cancelBtn.setActionCommand("Cancel");
		cancelBtn.addActionListener(this);

		buttonPanel.add(addBtn);
		buttonPanel.add(updateBtn);
		buttonPanel.add(cancelBtn);
		buttonPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		return buttonPanel;
	}

	private JPanel getFilterPanel() {

		String[] filterStrings = {"System", "Name", "Type", "Data Source"};
		comboBox = new JComboBox(filterStrings);
		comboBox.setMaximumSize(comboBox.getPreferredSize());
		comboBox.setSelectedIndex(0);
		comboBox.addActionListener(this);

		filterField = new JTextField(15);
		filterField.setMaximumSize(new Dimension(filterField.getMaximumSize().width, comboBox.getPreferredSize().height));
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

		JPanel filterPanel = new JPanel();
		BoxLayout boxLayout = new BoxLayout(filterPanel, BoxLayout.X_AXIS);
		filterPanel.setLayout(boxLayout);

		Dimension prefSize = new Dimension(10, comboBox.getPreferredSize().height + 10);
		Dimension maxSize = new Dimension(Short.MAX_VALUE, comboBox.getPreferredSize().height + 10);

		filterPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		JLabel filterLabel = new JLabel("Filter :");
		filterPanel.add(filterLabel);
		filterPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		filterPanel.add(comboBox);
		filterPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		filterPanel.add(filterField, BorderLayout.CENTER);
		filterPanel.add(new Box.Filler(prefSize, prefSize, maxSize));
		filterPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY));
		return filterPanel;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see java.awt.event.ActionListener#actionPerformed(java.awt.event.ActionEvent)
	 */
	public void actionPerformed(ActionEvent e) {

		String command = e.getActionCommand();

		if ("Add".equals(command)) {

			try {
				applet.setDataSource(null);
				applet.setDataSourceUpdate(false);
				applet.getAppletContext().showDocument(new URL(applet.getServerURL() + "jsp/dataSource.jsp"), "Manage XMLG DataSource");
			} catch (MalformedURLException x) {
			}
		} else if ("Update".equals(command)) {
			try {
				ListSelectionModel selectionModel = xgTable.getSelectionModel();

				int minIndex = selectionModel.getMinSelectionIndex();
				ManagerModel model = (ManagerModel) xgTable.getModel();
				ManagerRow row = model.getRow(minIndex);

				applet.setDataSource(row);
				applet.setDataSourceUpdate(true);
				applet.getAppletContext().showDocument(new URL(applet.getServerURL() + "jsp/dataSource.jsp"), "Manage XMLG DataSource");
			} catch (MalformedURLException x) {
			}
		} else if ("Cancel".equals(command)) {
			JMenu menu = dndFrame.getMainMenuBar().getMenu(MenuBuilder.MANAGE_MENU);
			// Datasource position is 3 in the menu
			menu.getItem(3).setEnabled(true);
			dsManagerFrame.dispose();
		} else {
			JComboBox cb = (JComboBox) e.getSource();
			filterSource = (String) cb.getSelectedItem();
			SwingUtilities.invokeLater(new Runnable() {

				public void run() {

					filter();
				}
			});
		}
	}

	/**
	 * Loads the data sources data.
	 */
	public void loadData() {

		try {
			List<String> reqList = new ArrayList<String>();
			reqList.add("DATASOURCES");

			List resList = (List) HttpObjectComm.postObject(applet.getServerURL() + "servlet/ManagerServlet", reqList, true, applet.getWaitCursor());
			String[] columns = (String[]) resList.get(0);
			columnNames = columns.clone();
			Vector<ManagerRow> rows = (Vector<ManagerRow>) resList.get(1);
			rowObjects = (Vector<ManagerRow>) rows.clone();
			managerModel = new ManagerModel(rows, columns);
			xgTable.setModel(managerModel);
			initColumnSizes(xgTable);
		} catch (Exception ex) {
			log.error("", ex);
			JOptionPane.showMessageDialog(dsManagerFrame, "Unable to load the Maps Manager." + ex.getMessage());
		}
	}

	/**
	 * This method initializes ScrollPane for table.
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

				if (applet.hasUpdateAuthority()) {

					// Ignore extra messages.
					if (e.getValueIsAdjusting())
						return;

					ListSelectionModel lsm = (ListSelectionModel) e.getSource();
					if (lsm.isSelectionEmpty()) {
						updateBtn.setEnabled(false);
					} else {
						updateBtn.setEnabled(true);
					}
				}
			}
		});
		loadData();
		Dimension tableDim = new Dimension(xgTable.getPreferredSize().width, xgTable.getPreferredScrollableViewportSize().height);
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
		return scrollPane;
	}

	/**
	 * Inits the table column sizes.
	 *
	 * @param table the table
	 */
	private void initColumnSizes(JTable table) {

		TableColumn column = null;

		// System
		column = table.getColumnModel().getColumn(0);
		column.setPreferredWidth(50);

		// Name
		column = table.getColumnModel().getColumn(1);
		column.setPreferredWidth(200);

		// Type
		column = table.getColumnModel().getColumn(2);
		column.setPreferredWidth(30);

		// Data Source
		column = table.getColumnModel().getColumn(3);
		column.setPreferredWidth(150);

		// Alias Path
		column = table.getColumnModel().getColumn(4);
		column.setPreferredWidth(100);

		// Schema Root
		column = table.getColumnModel().getColumn(5);
		column.setPreferredWidth(100);

		// Description
		column = table.getColumnModel().getColumn(6);
		column.setPreferredWidth(200);
	}

	private void filter() {

		filterSource = (String) comboBox.getSelectedItem();
		filterText = filterField.getText();
		int numRows = rowObjects.size();
		Vector<ManagerRow> filtered = new Vector<ManagerRow>();

		String rhs = matchCase ? filterText : filterText.toUpperCase();
		for (int i = 0; i < numRows; i++) {
			ManagerRow mr;
			try {
				mr = rowObjects.get(i);
				if (filterSource.trim().equalsIgnoreCase("System")) {
					rowValue = (String) mr.getValue(0);
				} else if (filterSource.trim().equalsIgnoreCase("Name")) {
					rowValue = (String) mr.getValue(1);
				} else if (filterSource.trim().equalsIgnoreCase("Type")) {
					rowValue = (String) mr.getValue(2);
				} else if (filterSource.trim().equalsIgnoreCase("Data Source")) {
					rowValue = (String) mr.getValue(3);
				}
				String lhs = matchCase ? rowValue : rowValue.toUpperCase();
				if (lhs.indexOf(rhs) != -1) {
					filtered.add(mr);
				}

			} catch (Exception e) {
				log.error("", e);
			}
		}
		ManagerModel model = new ManagerModel(filtered, columnNames);
		xgTable.setModel(model);
		initColumnSizes(xgTable);

	}

	/**
	 * Gets the data source manager frame.
	 *
	 * @return the dsManagerFrame
	 */
	public JInternalFrame getDsManagerFrame() {

		return dsManagerFrame;
	}
}
