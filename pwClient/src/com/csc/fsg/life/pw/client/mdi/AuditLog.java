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
import java.util.Iterator;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.Map.Entry;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.JTableHeader;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.table.AuditRowHeaderRenderer;
import com.csc.fsg.life.pw.client.table.AuditRowHeaderTableModel;
import com.csc.fsg.life.pw.client.table.AuditRowHeaderMouseListener;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: ENH874, T0091, ENH960, ENH961, WMABASEIXI-2073, CCCV-E805, WMABASEIXI-3751,T0120 */
// ENH960 - add report button
// CCCV-E805 - enable purge only if user has update permission
// ENHAUDITSECURITY - enable purge only if user has purge permission

/**
 * Insert the type's description here. Creation date: (04/18/2001 5:06:44 PM)
 * 
 * @author: Administrator
 */



public class AuditLog extends JInternalFrame implements ActionListener {

	private JButton _exportAudit = null;

	private JButton _report = null;

	private JButton _purge = null;

	private JButton _pageUp = null;

	private JButton _pageDown = null;

	private JLabel _pageNumLabel = null;

	private JScrollPane _fieldScrollPane = null;

	private JPanel _contentPane = null;

	private JScrollPane _tableScrollPane = null;

	//private HyperLinkLabel _heading = null;

	private StringBuffer _tableStream = null;

	private String _targetEnvId = null;
	private String _targetSchema = null;

	private ProductWizardApplet _parent = null;
	
	private Map<String, String> _filterParams = null;

	private HttpComm _httpComm = null;

	private RCMTableGenerator tableGenerator = null;

	private Hashtable<String, String> filter = null;

	private JPanel _buttonsPanel;
	private JPanel _buttonsPanel2;

	private static Log _log = PWClientLogManager.getLog();
	
	private String pagingFirstKey = null;
	private String pagingLastKey = null;
	private String pagingNextInd = "";
	private String pagingPreviousInd = "";
	private String pageNumber = "0";
	private String numPages = "0";
	private String numRows = "0";

	private String errorMsg = null;
	
	private JTable _rowHeader = null;
	
	private boolean canPurge = false;
	
	/**
	 * Constructor AuditLog
	 */

	public AuditLog() {

		super();
		initialize();
	}

	/**
	 * Constructor AuditLog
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

	public AuditLog(ProductWizardApplet applet, String title,
	        boolean resizable, boolean closable, boolean maximizable,
	        boolean iconifiable, StringBuffer stream, String envId, String envSchema,
	        Map<String, String> filterParams, HttpComm httpComm) {

		super(title, resizable, closable, maximizable, iconifiable);
		_parent = applet;
		parseStream(stream);
		_targetEnvId = envId;
		_targetSchema = envSchema;
		_filterParams = filterParams;
		_httpComm = httpComm;
		canPurge = _parent.getUser().hasEnvPermission(_targetSchema, User.AUDIT_PURGE);
		initialize();
		enableButtons();
		if ( errorMsg != null )
			dispose();
	}

	private void parseStream(StringBuffer stream) {
		
		if ( stream.toString().startsWith("ERROR") ) {
			errorMsg = stream.substring(5);
		} else {
			int index = stream.indexOf("\n");
			String pagingInfo = stream.substring(0, index);
			_tableStream = stream.delete(0, index+1);
			
			String[] tokens = pagingInfo.split("\t");
			pagingFirstKey = tokens[0];
			pagingLastKey = tokens[1];
			pagingNextInd = tokens[2];
			pagingPreviousInd = tokens[3];
			pageNumber = tokens[4];
			numPages = tokens[5];
			numRows = tokens[6];
		}
	}
	
	private void enableButtons() {
		getPageUp().setEnabled(pagingPreviousInd.equals(Constants.PAGING_PREV));
		getPageDown().setEnabled(pagingNextInd.equals(Constants.PAGING_NEXT));
		getPageNumLabel().setText("Page " + pageNumber + " of " + numPages);
		getPurge().setEnabled(canPurge);
	}
	
	private JButton getExportAudit() {

		if (_exportAudit == null) {
			try {
				_exportAudit = new JButton();
				_exportAudit.setName("ExportAudit");
				_exportAudit.setText("Export...");
				_exportAudit.addActionListener(this);
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _exportAudit;
	}
	
	private JButton getReport() {

		if (_report == null) {
			try {
				_report = new JButton();
				_report.setName("Report");
				_report.setText("Report...");
				_report.addActionListener(this);
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _report;
	}

	private JButton getPurge() {
		if (_purge == null) {
			try {
				_purge = new JButton();
				_purge.setName("Purge");
				_purge.setText("Purge");
				_purge.addActionListener(this);
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _purge;
	}

	private JButton getPageUp() {
		if (_pageUp == null) {
			try {
				_pageUp = new JButton();
				_pageUp.setName("PageUp");
				_pageUp.setText("Page Up");
				_pageUp.addActionListener(this);
				_pageUp.setIcon(ImageLoader.UP_ICON);
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _pageUp;
	}

	private JButton getPageDown() {
		if (_pageDown == null) {
			try {
				_pageDown = new JButton();
				_pageDown.setName("PageDown");
				_pageDown.setText("Page Down");
				_pageDown.addActionListener(this);
				_pageDown.setIcon(ImageLoader.DOWNICON);
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _pageDown;
	}

	private JLabel getPageNumLabel() {
		if (_pageNumLabel == null) {
			try {
				_pageNumLabel = new JLabel();
				_pageNumLabel.setName("pageNumLabel");
				_pageNumLabel.setText("");
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _pageNumLabel;
	}

	private JScrollPane getFieldScrollPane() {

		if (_fieldScrollPane == null) {
			try {
				_fieldScrollPane = new JScrollPane();
				_fieldScrollPane.setName("FieldScrollPane");
				_fieldScrollPane.setAutoscrolls(true);
				_fieldScrollPane
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _fieldScrollPane;
	}

//	private HyperLinkLabel getHeading() {
//
//		if (_heading == null) {
//			try {
//				_heading = new HyperLinkLabel("Audit Log", _parent,
//						ClientConfig.getInstance().getRCMHelpFileURL()  + "#AuditLog");
//				_heading.setName("Audit Log");
//				_heading.setHorizontalAlignment(SwingConstants.CENTER);
//			} catch (java.lang.Throwable _exc) {
//				handleException(_exc);
//			}
//		}
//		return _heading;
//	}

	private JPanel get_contentPane() {

		if (_contentPane == null) {
			try {
				_contentPane = PanelBuilderFactory.createPanel(getClass()
				        .getResource("AuditLog.pls.txt"), initMap());
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _contentPane;
	}

	private Map<String, Object> initMap() {
		HashMap<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("mainScroll", getTableScrollPane());
		compMap.put("imageScroll", getFieldScrollPane());
		compMap.put("buttonsPanel", getButtonsPanel());
		//compMap.put("auditLink", getHeading());
		compMap.put("buttonsPanel2", getButtonsPanel2());

		return compMap;
	}

	private JPanel getButtonsPanel() {
		if (_buttonsPanel == null) {
			HashMap<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("export", getExportAudit());
			compMap.put("report", getReport());
			compMap.put("purge", getPurge());

			_buttonsPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("AuditLog_Buttons.pls.txt"), compMap);
		}
		return _buttonsPanel;
	}

	private JPanel getButtonsPanel2() {
		if (_buttonsPanel2 == null) {
			HashMap<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("pageNumLabel", getPageNumLabel());
			compMap.put("pageUp", getPageUp());
			compMap.put("pageDown", getPageDown());

			_buttonsPanel2 = PanelBuilderFactory.createPanel(getClass()
			        .getResource("AuditLog_Buttons2.pls.txt"), compMap);
		}
		return _buttonsPanel2;
	}

	private JScrollPane getTableScrollPane() {

		if (_tableScrollPane == null) {
			try {
				_tableScrollPane = new JScrollPane();
				_tableScrollPane.setName("TableScrollPane");
				_tableScrollPane.setAutoscrolls(true);
				_tableScrollPane
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
				if ( errorMsg != null ) {
					CscModalDialog.showInfo(errorMsg, "Audit Data Results");
				} else {
					createTable();
				}
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _tableScrollPane;
	}

	private void createTable() {

		try {
			tableGenerator = new RCMTableGenerator();
			final JTable table = tableGenerator.getRCMTable(_tableStream);

			/* Required for displaying the bottom grid */
			// changed for key and mouse actions
			table.getSelectionModel().addListSelectionListener(
			        new ListSelectionListener() {

				        public void valueChanged(ListSelectionEvent le) {

					        if (le.getValueIsAdjusting() == false) { // WMA
						        // TT
						        // SPR#
						        // 567/568
						        JTable bottomGrid = getBottomGrid(table);
						        JTable bottomRowHeader = getBottomRowHeader(bottomGrid);

						        bottomGrid
						                .setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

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
						        _fieldScrollPane
						                .setCorner(
						                        ScrollPaneConstants.UPPER_LEFT_CORNER,
						                        corner);
					        }
				        }
			        });
			// end here

			table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
			_tableScrollPane.setViewportView(table);

			// add row header to table scroll pane
			initRowHeader(table);
			if (_rowHeader != null) {
				_tableScrollPane.setRowHeaderView(_rowHeader);

				// use table header of row header table for scroll pane corner
				JTableHeader corner = _rowHeader.getTableHeader();
				corner.setReorderingAllowed(false);
				corner.setResizingAllowed(false);
				_tableScrollPane.setCorner(JScrollPane.UPPER_LEFT_CORNER, corner);
			}
		} catch (java.lang.Throwable _exc) {
			handleException(_exc);
		}
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			setName("AuditLog");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("Audit Log " + _targetEnvId);
			setContentPane(get_contentPane());

			//_parent.setFrameBounds(this);
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
			int width = (int) (screen.getWidth() * 0.9);
			int height = (int) (screen.getHeight() * 0.65);
			setBounds(ProductWizardApplet.DEFAULT_FRAME_X - 125,
					ProductWizardApplet.DEFAULT_FRAME_Y, width, height);
			
			requestFocus();
			setVisible(true);
		} catch (java.lang.Throwable _exc) {
			handleException(_exc);
		}
	}

	private JTable getBottomGrid(JTable table) {

		int index = table.getSelectedRow();
		JTable bottomGrid = tableGenerator.getAuditBottomGrid(index);

		bottomGrid.setRowSelectionAllowed(false);
		return bottomGrid;
	}

	// WMA TT SPR# 567/568 - Added new method to display rowHeader.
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

	/**
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			AuditLog aAuditLog;

			aAuditLog = new AuditLog();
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

		/*
		if ( ae.getSource() == _close ) {
			_parent.getToolsFrame().enableTab(ToolsFrame.TITLE_AUDIT_ERROR,
			        true);
			dispose();
		} else
		*/
		if ( ae.getSource() == _exportAudit ) {
		
			String[] array = new String[9];
			int i = 0;

			for (Enumeration<String> e = getFilter().keys(); e.hasMoreElements();) {
				String key = e.nextElement();
				String value = getFilter().get(key);

				array[i++] = key + "=" + getActualValueString(key, value);
			}
			_parent.setAuditFilter(array);
			_parent.sendBrowserRequest("jsp/AuditExport.jsp", "Audit/Error Export");
				
		
		} else if ( ae.getSource() == _report ) {			
			String[] array = new String[10];
			int i = 0;

			for (Enumeration<String> e = getFilter().keys(); e.hasMoreElements();) {
				String key = e.nextElement();
				String value = getFilter().get(key);

				array[i++] = key + "=" + getActualValueString(key, value);
			}
			array[i++] = "format=report"; 
			_parent.setAuditFilter(array);
			
			// WMABASEIXI-3751 - pass row count to jsp
			String sParams = "?rowCount=" + numRows;
			_parent.sendBrowserRequest("jsp/AuditReport.jsp" + sParams, "Audit Report");
				
			
		} else if ( ae.getSource() == _purge ) {
			purge();
		} else if ( ae.getSource() == _pageDown ) {
			getNewPage(Constants.PAGING_NEXT);
		} else if ( ae.getSource() == _pageUp ) {
			getNewPage(Constants.PAGING_PREV);
		}
	}
	
	private void purge()
	{
		// WMABASEIXI-4572 - warning tweaks
		String message = "WARNING: Audit Purge permanently removes the audit entries specified by the current audit filter.";
		if ( numRows.equals("1") ) {
			message += "\nThis purge will remove " + numRows + " audit row."
				+ "\n\nExport and Report buttons may be used to save a copy of this entry before purging."
				+ "\n\nPurge the audit entry?";
		} else {
			message += "\nThis purge will remove " + numRows + " audit rows."
				+ "\n\nExport and Report buttons may be used to save a copy of these entries before purging."
				+ "\n\nPurge the audit entries?";
		}
		int confirm = CscModalDialog.askYesNo(message, "Audit Purge", CscModalDialog.WARNING_MESSAGE);

		if (confirm != CscModalDialog.OPTION_YES)
			return;

		try {
			Iterator<Entry<String,String>> it = _filterParams.entrySet().iterator();
			while ( it.hasNext() ) {
				Entry<String,String> entry =  it.next();
				_httpComm.addFormParameter(entry.getKey(),
						entry.getValue());
			}
			_httpComm.addFormParameter(Actions.ACTION, Actions.AuditPurgeAction);
			StringBuffer results = new StringBuffer();
			int rc = _httpComm.postForm(results, false);

			if (rc == 200) {
				String answer = results.toString();
				int index = answer.indexOf('\n');
				if ( index != -1 )
					answer = answer.substring(0, index);
				message = "Purge removed " + answer + " audit ";
				if ( answer.equals("1") )
					message += "row.";
				else
					message += "rows.";
				CscModalDialog.showInfo(message,"Audit Purge Successful");
				_parent.getToolsFrame().resetAuditFilterPage();
				dispose();
			} else if ((rc == 500)
					&& _httpComm.getMessage().equals(
							HttpComm.SESSION_EXPIRED_ERROR_HEADER)) {
				CscModalDialog.sessionExpired();
			} else if ((rc == 500)
					&& (_httpComm.getMessage() != null && _httpComm
							.getMessage().trim().length() > 0)) {

				String errMessage = "Runtime Exception: "
						+ _httpComm.getMessage();

				displayError(errMessage, "Error");
			} else {
				displayError("Error " + rc + " while purging audit data.", "Error");
			}
		} catch (Exception exception) {
			displayError(exception.getMessage(), "Exception while purging audit data");
		}
	}

	private void getNewPage(String pagingMode) {
		if ( pagingMode.equals(Constants.PAGING_NEXT) && pageNumber.equals(numPages) )
			return;
		if ( pagingMode.equals(Constants.PAGING_PREV) && pageNumber.equals("1") )
			return;

		// How do I get this to take affect immediately?
		getPageUp().setEnabled(false);
		getPageDown().setEnabled(false);
		
		try {
			Iterator<Entry<String,String>> it = _filterParams.entrySet().iterator();
			while ( it.hasNext() ) {
				Entry<String,String> entry =  it.next();
				_httpComm.addFormParameter(entry.getKey(),
						entry.getValue());
			}

			_httpComm.addFormParameter("PAGING_MODE", pagingMode);
			if ( pagingMode.equals(Constants.PAGING_NEXT) )
				_httpComm.addFormParameter("PAGING_KEY", pagingLastKey);
			else
				_httpComm.addFormParameter("PAGING_KEY", pagingFirstKey);
			_httpComm.addFormParameter("PAGE_NUMBER", pageNumber);
			_httpComm.addFormParameter("NUM_PAGES", numPages);
			_httpComm.addFormParameter("NUM_ROWS", numRows);

			_httpComm.addFormParameter(Actions.ACTION, Actions.AuditInfoAction);

			StringBuffer tableData = new StringBuffer();
			int rc = _httpComm.postForm(tableData, false);

			if (rc == 200) {
				if (tableData.length() != 0) {
					parseStream(tableData);
					if ( errorMsg != null ) {
						CscModalDialog.showInfo(errorMsg, "Audit Data Results");
						errorMsg = null;
					} else {
						createTable();
					}
				}
			} else if ((rc == 500)
					&& _httpComm.getMessage().equals(
							HttpComm.SESSION_EXPIRED_ERROR_HEADER)) {
				CscModalDialog.sessionExpired();
			} else if ((rc == 500)
					&& (_httpComm.getMessage() != null && _httpComm
							.getMessage().trim().length() > 0)) {

				String errMessage = "Runtime Exception: "
						+ _httpComm.getMessage();

				displayError(errMessage, "Error");
			} else {
				displayError("Error " + rc + " while retrieving audit data.", "Error");
			}
		} catch (Exception exception) {
			displayError(exception.getMessage(), "Exception while retrieving audit data");
		}
		enableButtons();
	}
	
	private String getActualValueString(String key, String translatedValue) {

		if (translatedValue.trim().length() == 0) {
			return translatedValue;
		}
		
		// WMABASEIXI-2073 - don't parse dates
		if ( "StDate".equals(key) || "EndDate".equals(key) )
			return translatedValue;		// don't parse dates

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
	
	private void displayError(String msg, String title) {
		CscModalDialog.showError(msg, title);
	}

	private void initRowHeader(JTable mainTable) {
		// create a row header linked to main table model
		AuditRowHeaderTableModel headerData = new AuditRowHeaderTableModel(mainTable);
		_rowHeader = new JTable(headerData);
		_rowHeader.addMouseListener(new AuditRowHeaderMouseListener(_rowHeader,
				mainTable));

		LookAndFeel.installColorsAndFont(_rowHeader, "TableHeader.background",
				"TableHeader.foreground", "TableHeader.font");

		_rowHeader.setIntercellSpacing(new Dimension(0, 0));

		resizeRowHeaders();

		_rowHeader.setRowHeight(mainTable.getRowHeight());
		_rowHeader.setDefaultRenderer(Object.class, new AuditRowHeaderRenderer());

		// set header value for use in scroll pane corner
		// no header because we shrink the width too small
		_rowHeader.getTableHeader().getColumnModel().getColumn(0)
				.setHeaderValue("");
	}

	// Resize row header width based on number of columns.
	public void resizeRowHeaders() {
		Dimension d = _rowHeader.getPreferredScrollableViewportSize();
		int maxRowNum = _rowHeader.getModel().getRowCount();
		String sMaxRowNum = Integer.toString(maxRowNum);
		int maxDigits = (sMaxRowNum.length() > 1) ? sMaxRowNum.length() : 2;
		// allow 8 pixels per digit
		d.width = 3 + (maxDigits * 8) + 3;
		_rowHeader.setPreferredScrollableViewportSize(d);
	}
}
