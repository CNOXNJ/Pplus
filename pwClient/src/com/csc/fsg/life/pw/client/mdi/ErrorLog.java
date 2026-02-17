/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.StringTokenizer;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.JTableHeader;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.*;

/**
 * @author: Muralidhar R Gandham
 */
/* Modifications: T0091,ENH961, WMABASEIXI-3671, WMABASEIXI-4574 */
// ENH961 - show both old and new images
// WMABASEIXI-3671 - remove enable of audit/error frame
// WMABASEIXI-4574 - make error log look more like audit log
			
public class ErrorLog extends JInternalFrame implements ActionListener {

	private JButton _exportAudit = null;

	private JScrollPane ivjFieldScrollPane = null;

	private JScrollPane ivjErrordScrollPane = null;

	private JScrollPane ivjTableScrollPane = null;

	//private HyperLinkLabel ivjHeading = null;

	private StringBuffer _tableStream = null;

	private String _targetEnv = null;

	private ProductWizardApplet _parent = null;

	private RCMTableGenerator tableGenerator = null;

	private JTextPane ivjErrorBox = null;

	private Hashtable<String, String> filter = new Hashtable<String, String>();

	private static Log _log = PWClientLogManager.getLog();

	private JPanel _contentPane = null;

	private JPanel _buttonsPanel;

	/**
	 * Constructor ErrorLog
	 */

	public ErrorLog() {

		super();
		initialize();
	}

	/**
	 * Constructor ErrorLog
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 */

	public ErrorLog(String title, boolean resizable, boolean closable,
	        boolean maximizable, boolean iconifiable) {
		super(title, resizable, closable, maximizable, iconifiable);
	}

	/**
	 * Constructor ErrorLog
	 * 
	 * @param applet
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param stream
	 * @param envSchema
	 */

	public ErrorLog(ProductWizardApplet applet, String title,
	        boolean resizable, boolean closable, boolean maximizable,
	        boolean iconifiable, StringBuffer stream, String envSchema) {

		super(title, resizable, closable, maximizable, iconifiable);
		_parent = applet;
		_tableStream = stream;
		_targetEnv = envSchema;
		initialize();
	}

	private JButton getExportAudit() {

		if (_exportAudit == null) {
			try {
				_exportAudit = new JButton();
				_exportAudit.setName("ExportError");
				_exportAudit.setText("Export...");
				_exportAudit.addActionListener(this);
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _exportAudit;

	}

	private JScrollPane getFieldScrollPane() {

		if (ivjFieldScrollPane == null) {
			try {
				ivjFieldScrollPane = new JScrollPane();
				ivjFieldScrollPane.setName("FieldScrollPane");
				ivjFieldScrollPane.setAutoscrolls(true);
				ivjTableScrollPane
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
			} catch (java.lang.Throwable ivjExc) {
				// user code begin {2}
				// user code end
				handleException(ivjExc);
			}
		}
		return ivjFieldScrollPane;
	}

//	private HyperLinkLabel getHeading() {
//
//		if (ivjHeading == null) {
//			try {
//				ivjHeading = new HyperLinkLabel("Error Log", _parent,
//						ClientConfig.getInstance().getRCMHelpFileURL()  + "#ErrorLog");
//				ivjHeading.setName("Error Log");
//				ivjHeading.setHorizontalAlignment(SwingConstants.CENTER);
//			} catch (java.lang.Throwable ivjExc) {
//				handleException(ivjExc);
//			}
//		}
//		return ivjHeading;
//	}

	private JScrollPane getTableScrollPane() {

		if (ivjTableScrollPane == null) {
			try {
				ivjTableScrollPane = new JScrollPane();
				ivjTableScrollPane.setName("TableScrollPane");
				ivjTableScrollPane.setAutoscrolls(true);
				ivjTableScrollPane
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
				tableGenerator = new RCMTableGenerator();
				tableGenerator.setError(true);
				final JTable table = tableGenerator
				        .getRCMErrorTable(_tableStream);

				// JTable table = new JTable();

				/* Required for displaying the bottom grid */
				// changed for key and mouse actions
				table.getSelectionModel().addListSelectionListener(
				        new ListSelectionListener() {

					        public void valueChanged(ListSelectionEvent le) {

						        if (le.getValueIsAdjusting() == false) {
							        JTable bottomGrid = getBottomGrid(table);
							        JTable bottomRowHeader = getBottomRowHeader(bottomGrid);

							        bottomGrid
							                .setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
							        bottomGrid.getTableHeader()
							                .setReorderingAllowed(false);
							        bottomGrid.setRowHeight(20);
							        getFieldScrollPane().setViewportView(
							                bottomGrid);
							        getFieldScrollPane().setRowHeaderView(
							                bottomRowHeader);

							        // use table header of row header table for
							        // scroll pane corner
							        JTableHeader corner = bottomRowHeader
							                .getTableHeader();
							        corner.setReorderingAllowed(false);
							        corner.setResizingAllowed(false);
							        getFieldScrollPane().setCorner(
							                        ScrollPaneConstants.UPPER_LEFT_CORNER,
							                        corner);

							        ivjErrorBox.setText((tableGenerator
							                .getErrorMessageForErrorField(table
							                        .getSelectedRow())).trim());
						        }
					        }
				        });
				// end here

				table.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
				getTableScrollPane().setViewportView(table);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return ivjTableScrollPane;
	}
	
	private JTable getBottomRowHeader(JTable table) {
		// create a row header linked to main table model
		RCMRowHeaderTableModel headerData = new RCMRowHeaderTableModel(table);
		JTable rowHeader = new JTable(headerData);

		LookAndFeel.installColorsAndFont(rowHeader, "TableHeader.background",
		        "TableHeader.foreground", "TableHeader.font");

		Dimension d = rowHeader.getPreferredScrollableViewportSize();
		d.width = 60;
		rowHeader.setPreferredScrollableViewportSize(d);

		rowHeader.setRowHeight(table.getRowHeight());
		rowHeader.setDefaultRenderer(Object.class, new RCMRowHeaderRenderer());
		rowHeader.getTableHeader().getColumnModel().getColumn(0)
		        .setHeaderValue("");
		return rowHeader;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {

			setName("ErrorLog");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("Error Log " + _targetEnv);
			setContentPane(get_contentPane());
			//_parent.setFrameBounds(this);
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
			int width = (int) (screen.getWidth() * 0.9);
			int height = (int) (screen.getHeight() * 0.50);
			setBounds(ProductWizardApplet.DEFAULT_FRAME_X - 125,
					ProductWizardApplet.DEFAULT_FRAME_Y, width, height);

			requestFocus();
			setVisible(true);
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private JPanel get_contentPane() {

		if (_contentPane == null) {
			try {
				_contentPane = PanelBuilderFactory.createPanel(getClass()
				        .getResource("ErrorLog.pls.txt"), initMap());
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}

		return _contentPane;
	}

	private JScrollPane getErrorScroll() {
		if (ivjErrordScrollPane == null) {
			try {
				ivjErrordScrollPane = new JScrollPane();
				ivjErrordScrollPane.setName("ivjErrordScrollPane");
				ivjErrordScrollPane.setAutoscrolls(true);

				ivjErrorBox = new JTextPane();
				ivjErrorBox.setEditable(false);
				ivjErrordScrollPane.setViewportView(ivjErrorBox);

				ivjErrordScrollPane
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
			} catch (java.lang.Throwable ivjExc) {
				// user code begin {2}
				// user code end
				handleException(ivjExc);
			}
		}
		return ivjErrordScrollPane;
	}

	private Map<String, Object> initMap() {
		HashMap<String, Object> compMap = new HashMap<String, Object>();

		//compMap.put("errorLogLink", getHeading());
		compMap.put("mainScroll", getTableScrollPane());
		compMap.put("errorScroll", getErrorScroll());
		compMap.put("imageScroll", getFieldScrollPane());
		compMap.put("buttonsPanel", getButtonsPanel());

		return compMap;
	}

	private JPanel getButtonsPanel() {
		if (_buttonsPanel == null) {
			HashMap<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("exportAuditButton", getExportAudit());

			_buttonsPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ErrorLog_Buttons.pls.txt"), compMap);
		}
		return _buttonsPanel;
	}

	/**
	 * Method setFilter
	 * 
	 * @param _filter
	 */

	public void setFilter(Hashtable<String, String> _filter) {
		this.filter = _filter;
	}

	/**
	 * Method getFilter
	 * 
	 * @return
	 */

	public Hashtable<String, String> getFilter() {
		return this.filter;
	}

	private JTable getBottomGrid(JTable table) {

		// int numCols = table.getColumnCount();
		// TableModel model = table.getModel();
		int index = table.getSelectedRow();
		JTable bottomGrid = tableGenerator.getAuditBottomGrid(index);

		bottomGrid.setRowSelectionAllowed(false);
		return bottomGrid;
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new javax.swing.JFrame();
			ErrorLog aAuditLog;

			aAuditLog = new ErrorLog();
			frame.setContentPane(aAuditLog);
			frame.setSize(aAuditLog.getSize());
			frame.addWindowListener(new java.awt.event.WindowAdapter() {

				public void windowClosing(java.awt.event.WindowEvent e) {
					System.exit(0);
				}

			});
			frame.setVisible(true);
			java.awt.Insets insets = frame.getInsets();

			frame.setSize(frame.getWidth() + insets.left + insets.right, frame
			        .getHeight()
			        + insets.top + insets.bottom);
			frame.setVisible(true);
		} catch (Throwable exception) {
			exception.printStackTrace(System.out);
		}
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param ae
	 */

	public void actionPerformed(ActionEvent ae) {

		if (ae.getActionCommand().equalsIgnoreCase("Sort/Filter")) {
			dispose();
		} else if (ae.getSource() == getExportAudit()) {
			
			String[] array = new String[9];
			int i = 0;

			for (Enumeration<String> e = getFilter().keys(); e.hasMoreElements();) {
				String key = e.nextElement();
				String value = getFilter().get(key);

				array[i++] = key + "=" + getActualValueString(value);
			}
			_parent.setAuditFilter(array);
			_parent.sendBrowserRequest("jsp/ErrorExport.jsp", "Error Log Export");
			
		}
	}

	private String getActualValueString(String translatedValue) {

		if (translatedValue.trim().length() == 0) {
			return translatedValue;
		}

		StringTokenizer st = new StringTokenizer(translatedValue, "\t");
		int index = -1;
		String token = null;
		String retValue = "";

		while (st.hasMoreTokens()) {
			token = st.nextToken();
			index = token.indexOf("-");
			if (index != -1) {
				retValue = retValue + token.substring(0, index - 1) + "\t";
			} else {
				retValue = retValue + token + "\t";
			}
		}
		return (retValue.trim());
	}

}
