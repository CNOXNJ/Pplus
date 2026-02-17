/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.unreg;

import java.awt.Component;
import java.awt.event.*;
import java.io.Serializable;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.table.AbstractTableModel;
import javax.swing.text.JTextComponent;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.action.ActionExit;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.table.*;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.util.JComponentUtil;
import com.csc.fsg.life.pw.client.util.PlanClientDO;
import com.csc.fsg.life.pw.client.util.TaskFrame;
import com.csc.fsg.life.pw.client.wizards.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.stream.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.common.wizards.WizardConstants;
import com.toedter.calendar.JDateChooser;

/* Modifications: ENH992, CCCV-E814,T0120 */
// ENH992 - added class
// CCCV-E814 - use dispose to close frame

/**
 * Class UnregMainPage: Unregistered Orphans Wizard Main Page
 */

public class UnregMainPage implements ActionListener, ItemListener, TableModelListener {

	public static final int TBL_NUM_COLS = 5;

	public static final String WIZARD_NAME = "Unregistered Subsets Wizard";

	public static final String SUCCESS = "SUCCESS";

	public static final String PROMPT_COMPANY = "Company";

	public static final String PROMPT_PRODUCT_PREFIX = "Product Prefix";

	public static final int COMPANY_CODE_INDEX = 0;

	public static final int PRODUCT_CODE_INDEX = 1;

	private JScrollPane _unregScroll = null;
	private JPanel _unregPanel = null;

	private JPanel _inputPanel = null;
	
	private JTextArea _textArea = null;
	private JScrollPane _textAreaScroll = null;

	private JScrollPane _tableScroll = null;
	private JPanel _tablePanel = null;

	private JPanel _buttonPanel = null;
	private JButton _cancelButton = null;
	private JButton _selectAllButton = null;
	private JButton _deselectAllButton = null;
	private JButton _registerButton = null;
	private JButton _deleteButton = null;

	private JComboBox _projectNameCombo = null;

	//private JTextComponent _projectComboText = null;

	private JLabel _envLabel = null;

	private JComboBox _companyCombo = null;

	private JComboBox _productPrefixCombo = null;

	private UnregInternalFrame _inter = null;

	private ProductWizardApplet _parent = null;

	private JTable _unregTable = null;

	protected String _envId;
	protected String _company;
	protected String _productPrefix;

	private Object[][] tableRows = null;
	private AbstractTableModel tableModel = null;
	private static Object[] columnNames = { "Table", "Table Name", "Unregistered Orphan Subset", "Has Children", "Select" };

	private static NVPair companyPrompt = new NVPair(PROMPT_COMPANY, null);

	private static String productPrompt = PROMPT_PRODUCT_PREFIX;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor UnregMainPage
	 */

	public UnregMainPage() {

		super();
		_parent = new ProductWizardApplet();
		initialize();
	}

	/**
	 * Constructor UnregMainPage
	 * 
	 * @param papp
	 * @param lg
	 * @param interlob
	 */

	public UnregMainPage(ProductWizardApplet papp, UnregInternalFrame inter, String envId) {

		super();
		_parent = papp;
		_inter = inter;
		_envId = envId;
		initialize();
	}

	/**
	 * Method getCancelBut
	 * 
	 * @return
	 */

	private JButton getCancelBut() {

		if (_cancelButton == null) {
			try {
				_cancelButton = new JButton("Cancel");
				_cancelButton.setName("cancelBut");
				_cancelButton.setEnabled(true);
				_cancelButton.setToolTipText("Cancel the Wizard");
				_cancelButton.addActionListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _cancelButton;
	}

	private JButton getSelectAllButton() {

		if (_selectAllButton == null) {
			try {
				_selectAllButton = new JButton();
				_selectAllButton.setName("SelectAll");
				_selectAllButton.setText("Select All");
				_selectAllButton.setToolTipText("Select all unregistered orphan subsets");
				_selectAllButton.addActionListener(this);
				_selectAllButton.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _selectAllButton;
	}

	private JButton getDeselectAllButton() {

		if (_deselectAllButton == null) {
			try {
				_deselectAllButton = new JButton();
				_deselectAllButton.setName("DeselectAll");
				_deselectAllButton.setText("Deselect All");
				_deselectAllButton.setToolTipText("Deselect all unregistered orphan subsets");
				_deselectAllButton.addActionListener(this);
				_deselectAllButton.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _deselectAllButton;
	}

	private JButton getRegisterButton() {

		if (_registerButton == null) {
			try {
				_registerButton = new JButton();
				_registerButton.setName("Register");
				_registerButton.setText("Register selected subset(s)");
				_registerButton.setToolTipText("Turn selected subset(s) into registered orphan subset(s)");
				_registerButton.addActionListener(this);
				_registerButton.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _registerButton;
	}

	private JButton getDeleteButton() {

		if (_deleteButton == null) {
			try {
				_deleteButton = new JButton();
				_deleteButton.setName("Delete");
				_deleteButton.setText("Delete selected subset(s)");
				_deleteButton.setToolTipText("Delete selected subset(s)");
				_deleteButton.addActionListener(this);
				_deleteButton.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _deleteButton;
	}

	/**
	 * Method getTableScroll: get the scroll for the table subpanel
	 * 
	 * @return
	 */

	private JScrollPane getTableScroll() {

		if (_tableScroll == null) {
			try {
				_tableScroll = new JScrollPane(getTablePanel());
				_tableScroll.setName("TableScroll");
				_tableScroll.getViewport().setScrollMode(
				        JViewport.BACKINGSTORE_SCROLL_MODE);
				createTable();
				//_unregTable.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _tableScroll;
	}

	private void createTable() {
		try {
			tableModel = new AbstractTableModel() {
			    public String getColumnName(int col) {
			        return columnNames[col].toString();
			    }
			    public int getRowCount() { return (tableRows == null) ? 0 : tableRows.length; }
			    public int getColumnCount() { return columnNames.length; }
			    public Object getValueAt(int row, int col) {
			    	if ( tableRows == null )
			    		return null;
			        return tableRows[row][col];
			    }
			    public boolean isCellEditable(int row, int col) {
			    	if ( col == 4 )
			    		return true;
			    	return false;
			    }
			    public void setValueAt(Object value, int row, int col) {
			        tableRows[row][col] = value;
			        fireTableCellUpdated(row, col);
			    }
		        /*
		         * JTable uses this method to determine the default renderer/
		         * editor for each cell.  If we didn't implement this method,
		         * then the last column would contain text ("true"/"false"),
		         * rather than a check box.
		         */
		        public Class getColumnClass(int c) {
		        	if ( getRowCount() > 0 )
		        		return getValueAt(0, c).getClass();
		        	return Object.class;
		        }

			};

			tableModel.addTableModelListener(this);
			_unregTable = new JTable(tableModel);

			_unregTable.getColumnModel().getColumn(0).setMinWidth(25);
			_unregTable.getColumnModel().getColumn(0).setPreferredWidth(25);
			_unregTable.getColumnModel().getColumn(1).setPreferredWidth(150);
			_unregTable.getColumnModel().getColumn(2).setPreferredWidth(100);
			_unregTable.getColumnModel().getColumn(3).setMinWidth(25);
			_unregTable.getColumnModel().getColumn(3).setPreferredWidth(25);
			_unregTable.getColumnModel().getColumn(4).setMinWidth(25);
			_unregTable.getColumnModel().getColumn(4).setPreferredWidth(25);

			_tableScroll.setViewportView(_unregTable);
			
			boolean enable = (tableRows != null && tableRows.length > 0);
			getSelectAllButton().setEnabled(enable);
			getDeselectAllButton().setEnabled(enable);
		} catch (java.lang.Throwable _ex) {
			handleException(_ex);
		}
	}

	/*
	 * get the table subpanel
	 */
	private JPanel getTablePanel() {
		if (_tablePanel == null) {
			try {
				_tablePanel = new JPanel();
				/*
				_tablePanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("UnregMainPage_Table.pls.txt"),
				        initTableMap());
				 */
				_tablePanel.setName("PanelInTableScroll");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _tablePanel;
	}

	/*
	 * Init the PLS map for the table subpanel
	 */
	private Map<String,Object> initTableMap() {
		Map<String,Object> compMap = new HashMap<String,Object>();
		return compMap;
	}


	private JLabel getEnvLabel() {

		if (_envLabel == null) {
			try {
				String envName = _parent.getCurrentFrame()
				        .getEnvironmentElement().getName();
				_envLabel = new JLabel(envName);
				_envLabel.setName("ENVIRONMENT");
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _envLabel;
	}

	public JComboBox getCompanyCombo() {

		if (_companyCombo == null) {
			try {
				_companyCombo = new JComboBox();
				_companyCombo.setName("PROC_COMP");
				resetComboBox(COMPANY_CODE_INDEX);
				_companyCombo.setEditable(false);
				_companyCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _companyCombo;
	}

	private JComboBox getProductPrefixCombo() {

		if (_productPrefixCombo == null) {
			try {
				_productPrefixCombo = new JComboBox();
				_productPrefixCombo.setName("PRODUCTS");
				resetComboBox(PRODUCT_CODE_INDEX);
				_productPrefixCombo.setEditable(false);
				_productPrefixCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _productPrefixCombo;
	}

	/**
	 * Method getProjectCombo
	 * 
	 * @return
	 */

	private JComboBox getProjectCombo() {

		if (_projectNameCombo == null) {
			try {
				_projectNameCombo = new JComboBox();
				_projectNameCombo.setName("PROJECT_NAME_CMB");
				_projectNameCombo.setEditable(true);
				_projectNameCombo.addItemListener(this);
				// WMA TT SPR# 618 - use custom editor for project name
				_projectNameCombo.setEditor(new CscProjectComboBoxEditor());
				// save the text field of the combo box.
				// we need it so we can tell when the user has typed something
				/*
				Component[] comps = _projectNameCombo.getComponents();
				for (Component comp : comps) {
					if (comp instanceof JTextComponent) {
						_projectComboText = (JTextComponent) comp;
						// add a listener that enables/disables environments
						// when the user types
						_projectComboText.addCaretListener(new CaretListener() {
							public void caretUpdate(CaretEvent te) {
								String project = _projectComboText.getText();
								if ( project != null && project.trim().length() > 0 ) {
									_projectName = project;
								} else {
									_projectName = null;
								}
							}
						});
					}
				}
				*/
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _projectNameCombo;
	}

	/**
	 * Method initialize
	 */

	public void initialize() {

		try {
			getScroll();
			getProjectCombo().requestFocusInWindow();
		} catch (java.lang.Throwable _ex) {
			handleException(_ex);
		}
	}

	/**
	 * @return Returns the outermost scroll.
	 */
	public JScrollPane getScroll() {
		if (_unregScroll == null) {
			_unregScroll = new JScrollPane(getUnregPanel());
		}
		return _unregScroll;
	}

	/**
	 * @return Returns the outermost panel.
	 */
	public JPanel getUnregPanel() {
		if (_unregPanel == null) {
			_unregPanel = PanelBuilderFactory.createPanel(getClass().getResource(
			        "UnregMainPage.pls.txt"), initMap());
		}
		return _unregPanel;
	}

	/*
	 * Init the PLS map for the outermost panel
	 */
	protected Map<String,Object> initMap() {
		Map<String,Object> compMap = new HashMap<String,Object>();

		compMap.put("textArea", getTextAreaScroll());
		compMap.put("inputPanel", getInputPanel());

		compMap.put("tableScroll", getTableScroll());
		compMap.put("buttonPanel", getButtonPanel());


		return compMap;
	}

	protected JPanel getInputPanel() {
		if (_inputPanel == null) {
			_inputPanel = PanelBuilderFactory.createPanel(getClass().getResource(
			        "UnregMainPage_Input.pls.txt"), initInputMap());
		}
		return _inputPanel;
	}

	protected Map<String,Object> initInputMap() {
		Map<String,Object> compMap = new HashMap<String,Object>();

		compMap.put("projNameCombo", getProjectCombo());
		compMap.put("envLabel", getEnvLabel());
		compMap.put("companyCombo", getCompanyCombo());
		compMap.put("productPrefixCombo", getProductPrefixCombo());
		return compMap;
	}

	protected JTextArea getTextArea() {
		if ( _textArea == null ) {
				String text = 
				  "Unregistered orphan subsets are those subsets that are not registered as orphans in the"
				+ "\nT000XA table, and therefore are not displayed in the orphan tree node. This wizard"
				+ "\nallows you to register the unregistered orphan subsets so that they can be managed"
				+ "\nusing the orphan tree node, or delete the unregistered orphan subsets."
				+ "\n\nAll changes are saved in the WIP. No change for the selected Company and Product"
				+ "\nPrefix can be pending in the WIP when this wizard is run. Note that deleting an"
				+ "\nunregistered orphan subset having children may cause the children to become unregistered"
				+ "\norphan subsets."
				+ "\n\nIn order to proceed, please select a Company and Product Prefix to display a list of"
				+ "\nunregistered orphan subsets.";
			_textArea = new JTextArea(text);
			_textArea.setEditable(false);
			_textArea.setFocusable(false);
			//_textArea.setLineWrap(true);
		}
		return _textArea;
	}
	
	protected JScrollPane getTextAreaScroll() {
		if (_textAreaScroll == null) {
			_textAreaScroll = new JScrollPane(getTextArea());
		}
		return _textAreaScroll;
	}
	
	protected JPanel getButtonPanel() {

		if (_buttonPanel == null) {
			try {
				Map<String,Object> compMap = new HashMap<String,Object>();

				compMap.put("cancelButton", getCancelBut());
				compMap.put("selectAllButton", getSelectAllButton());
				compMap.put("deselectAllButton", getDeselectAllButton());
				compMap.put("registerButton", getRegisterButton());
				compMap.put("deleteButton", getDeleteButton());

				_buttonPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("UnregCommands.pls.txt"), compMap);
				_buttonPanel.setName("buttonPanel");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _buttonPanel;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param ae
	 */

	public void actionPerformed(ActionEvent ae) {

		// finish the wizard
		//if (ae.getSource().equals(_finishButton)) {
		//	finish();
		//}
		if (ae.getSource().equals(_selectAllButton)) {
			if ( tableRows != null ) {
				for (Object[] row : tableRows) {
					row[4] = new Boolean(true);
				}
				tableModel.fireTableDataChanged();
			}
		}

		if (ae.getSource().equals(_deselectAllButton)) {
			if ( tableRows != null ) {
				for (Object[] row : tableRows) {
					row[4] = new Boolean(false);
				}
				tableModel.fireTableDataChanged();
			}
		}
		
		if (ae.getSource().equals(_registerButton)) {
			processSubsets(true);
		}
		
		if (ae.getSource().equals(_deleteButton)) {
			processSubsets(false);
		}
		
		// cancel the wizard
		if (ae.getSource().equals(_cancelButton)) {
			int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);

			if (userResponse == CscModalDialog.OPTION_YES) {
				_inter.dispose();
				_inter = null;
			}
		}
	}

	/*
	 * (re)create the funds table
	 */
	private void resetTable() {
		if (_unregTable != null) {
			_unregTable = null;
		}
		createTable();
		//_unregTable.setEnabled(false);
	}

	/**
	 * Method itemStateChanged
	 * 
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) {

		if (e.getStateChange() == ItemEvent.SELECTED) {
			if (e.getSource().equals(_projectNameCombo)) {
				// editable project box treated slightly different
				/*
				String project = (String) _projectNameCombo.getSelectedItem();
				if (project != null && project.length() > 0)
					getCompanyCombo().setEnabled(true);
				else
					getCompanyCombo().setEnabled(false);
				*/
			} else if ( e.getSource().equals(getCompanyCombo()) ) {
				resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
				if ( getCompanyCombo().getSelectedIndex() > 0 ) {
					NVPair p = (NVPair) getCompanyCombo().getSelectedItem();				
					_company = p.getValue();
					getProducts();
					getProductPrefixCombo().setEnabled(true);
				}
			} else if ( e.getSource().equals(getProductPrefixCombo()) ) {
				tableRows = null;
				if ( getProductPrefixCombo().getSelectedIndex() > 0 ) {
					NVPair p = (NVPair) getProductPrefixCombo().getSelectedItem();				
					_productPrefix = p.getValue();
					getUnregisteredOrphans();
				}
				resetTable();
			}
		}
	}

//	private boolean isAuthorized(String compName) {
//
//		int index = compName.indexOf("-");
//
//		if (index != -1) {
//			compName = compName.substring(0, index);
//		}
//		if (_parent.getUser().isPermitted(_inter.getEnvSchema(), compName.trim(), PolicyConstants.UPDATE))
//			return true;
//
//		return false;
//	}

	/**
	 * Method getProjectName
	 * 
	 * @return
	 */

	public String getProjectName() {
		return (String) _projectNameCombo.getSelectedItem();
	}

	private void errorMessage(String msg) {
		CscModalDialog.showError(msg, WIZARD_NAME);
	}

	/**
	 * Method isValidInput
	 * 
	 * @return
	 */

	public boolean isValidInput() {

		if (getProjectName() == null || getProjectName().trim().length() == 0) {
			errorMessage("Please enter a Project Name.");
			return false;
		}

		return true;
	}

	public String getInitialData() {
		String msg = getProjects();
		if (msg.startsWith(WizardConstants.ERROR))
			return msg;
		resetComboBox(PlanClientDO.COMPANY_CODE_INDEX);
		return getCompanies();
	}

	/*
	 * get data for the project combo
	 */
	private String getProjects()
	{
		HttpComm httpComm = _parent.getHttpComm();
		try {
			httpComm.addFormParameter("environment", _envId);
			httpComm.addFormParameter("command", "GETPROJECTS");
			httpComm.addFormParameter(Actions.ACTION, Actions.UnregisteredSubsetAction);
			StringBuffer results = new StringBuffer();
			int rc = httpComm.postForm(results, false);
			if ( rc == 200 ) {
				ListStream ls = new ListStream();
				ls.fromStream(results.toString());
				List<String> projects = ls.getList();
				for (String item : projects) {
					getProjectCombo().addItem(item.trim());
				}
				getProjectCombo().setSelectedIndex(-1);
			} else {
				CscModalDialog.handleErrorResponse(rc, httpComm, "Get Projects Failed");
			}
		} catch (Exception e) {
			_log.error(e.getClass().getName() + ": " + e.getMessage(), e);
			CscModalDialog.showError("Error getting projects", "Communication Error");
		} finally {
		}


		return SUCCESS;
	}

	/*
	 * get data for the company combo
	 */
	private String getCompanies()
	{
		HttpComm httpComm = _parent.getHttpComm();
		tableRows = null;
		try {
			httpComm.addFormParameter("environment", _envId);
			httpComm.addFormParameter("command", "GETCOMPANIES");
			httpComm.addFormParameter(Actions.ACTION, Actions.UnregisteredSubsetAction);
			StringBuffer results = new StringBuffer();
			int rc = httpComm.postForm(results, false);
			if ( rc == 200 ) {
				MapStream ms = new MapStream();
				ms.fromStream(results.toString());
				Map<String, String> companies = ms.getMap();
				Set entries = companies.entrySet();
				Iterator it = entries.iterator();
				NVPair selection = null;
				while (it.hasNext()) {
					Map.Entry entry = (Map.Entry) it.next();
					String ccode = (String) entry.getKey();
				//	if (isAuthorized(ccode)) {
						NVPair nv = new NVPair(ccode + "-" + entry.getValue(), ccode);
						getCompanyCombo().addItem(nv);
						/*
						if (userPlanCriteria != null && ccode.equals(userPlanCriteria.getCompanyCode()) )
							selection = nv;
						*/
				//	}
				}

				if (selection != null) {
					getCompanyCombo().setSelectedItem(selection);
					getCompanyCombo().setEnabled(true);
				}
			} else {
				CscModalDialog.handleErrorResponse(rc, httpComm, "Get Companies Failed");
			}
		} catch (Exception e) {
			_log.error(e.getClass().getName() + ": " + e.getMessage(), e);
			CscModalDialog.showError("Error getting companies", "Communication Error");
		} finally {
		}

		return SUCCESS;
	}

	/*
	 * get data for the product combo
	 */
	private String getProducts()
	{
		HttpComm httpComm = _parent.getHttpComm();
		tableRows = null;
		try {
			httpComm.addFormParameter("environment", _envId);
			httpComm.addFormParameter("company", _company);
			httpComm.addFormParameter("command", "GETPRODUCTPREFIXES");
			httpComm.addFormParameter(Actions.ACTION, Actions.UnregisteredSubsetAction);
			StringBuffer results = new StringBuffer();
			int rc = httpComm.postForm(results, false);
			if ( rc == 200 ) {
				MapStream ms = new MapStream();
				ms.fromStream(results.toString());
				Map<String, String> pps = ms.getMap();
				Set entries = pps.entrySet();
				Iterator it = entries.iterator();
				while (it.hasNext()) {
					Map.Entry entry = (Map.Entry) it.next();
					String ccode = (String) entry.getKey();
					NVPair nv = new NVPair(ccode + "-" + entry.getValue(), ccode);
					getProductPrefixCombo().addItem(nv);
				}
			} else {
				CscModalDialog.handleErrorResponse(rc, httpComm, "Get Product Prefixes Failed");
			}
		} catch (Exception e) {
			_log.error(e.getClass().getName() + ": " + e.getMessage(), e);
			CscModalDialog.showError("Error getting product prefixes", "Communication Error");
		} finally {
		}
		
		return SUCCESS;
	}
	
	private void getUnregisteredOrphans()
	{
		HttpComm httpComm = _parent.getHttpComm();
		tableRows = null;
		try {
			httpComm.addFormParameter("environment", _envId);
			httpComm.addFormParameter("company", _company);
			httpComm.addFormParameter("productPrefix", _productPrefix);
			httpComm.addFormParameter("command", "LOAD");
			httpComm.addFormParameter(Actions.ACTION, Actions.UnregisteredSubsetAction);
			TaskFrame taskDlg = new TaskFrame(_parent, "Unregistered Orphan Subsets Search", httpComm, false);
			taskDlg.setShowResultsDialog(false);
			taskDlg.setVisible(true);
			if ( taskDlg.isSuccessful() ) {
				UnregisteredSubsetStream stream = new UnregisteredSubsetStream();
				stream.fromStream(taskDlg.getPayload().toString());
				List<UnregisteredSubsetBean> subsets = stream.getSubsets();
				if ( subsets != null && subsets.size() > 0 ) {
					tableRows = new Object[subsets.size()][];
					for (int i=0; i < subsets.size(); i++) {
						UnregisteredSubsetBean bean = subsets.get(i);
						Object[] row = new Object[TBL_NUM_COLS];
						row[0] = bean.getTableDDLName();
						row[1] = bean.getTableName();
						row[2] = bean.getTableSubset();
						row[3] = (bean.getHasChildren()) ? "Yes" : "No";
						row[4] = new Boolean(false);
						tableRows[i] = row;
					}
				} else {
					String msg = "No unregistered orphan subsets found for:"
						+ "\n Environment: " + _envId
						+ "\n Company: " + _company
						+ "\n Product Prefix: " + _productPrefix;
					CscModalDialog.showInfo(msg, "Unregistered Orphan Subsets Search");
				}
			} else {
				CscModalDialog.showError(taskDlg.getResults(), "Unregistered Orphan Subsets Search Error");
				return;
			}
		} catch (Exception e) {
			_log.error(e.getClass().getName() + ": " + e.getMessage(), e);
			CscModalDialog.showError("Error getting unregistered orphan subsets ", "Communication Error");
		} finally {
		}
		
	}
	
	private void processSubsets(boolean register) {
		if ( !isValidInput() )
			return;
		
		List<UnregisteredSubsetBean> subsets = new ArrayList<UnregisteredSubsetBean>();
		for ( Object[] row : tableRows ) {
			if ( ((Boolean)row[4]).booleanValue() ) {
				UnregisteredSubsetBean bean = new UnregisteredSubsetBean();
				bean.setTableDDLName((String)row[0]);
				bean.setTableSubset((String)row[2]);
				subsets.add(bean);
			}
		}
		if ( register )
			registerOrphans(subsets);
		else
			deleteOrphans(subsets);
	}
	
	private void registerOrphans(List<UnregisteredSubsetBean> subsets)
	{
		HttpComm httpComm = _parent.getHttpComm();
		try {
			UnregisteredSubsetStream stream = new UnregisteredSubsetStream();
			stream.addSubsets(subsets);
			
			httpComm.addFormParameter("environment", _envId);
			httpComm.addFormParameter("company", _company);
			httpComm.addFormParameter("productPrefix", _productPrefix);
			httpComm.addFormParameter("subsets", stream.toStream());
			httpComm.addFormParameter("project", getProjectName());
			httpComm.addFormParameter("command", "REGISTER");
			httpComm.addFormParameter(Actions.ACTION, Actions.UnregisteredSubsetAction);
			TaskFrame taskDlg = new TaskFrame(_parent, "Register Orphan Subsets", httpComm, false);
			taskDlg.setVisible(true);
			if ( taskDlg.isSuccessful() ) {
				_inter.dispose();
				_inter = null;
			}
		} catch (Exception e) {
			_log.error(e.getClass().getName() + ": " + e.getMessage(), e);
			CscModalDialog.showError("Error registering orphan subsets: " + e.getMessage(), "Communication Error");
		} finally {
		}
		
	}
	
	private void deleteOrphans(List<UnregisteredSubsetBean> subsets)
	{
		HttpComm httpComm = _parent.getHttpComm();
		try {
			UnregisteredSubsetStream stream = new UnregisteredSubsetStream();
			stream.addSubsets(subsets);
			
			httpComm.addFormParameter("environment", _envId);
			httpComm.addFormParameter("company", _company);
			httpComm.addFormParameter("productPrefix", _productPrefix);
			httpComm.addFormParameter("subsets", stream.toStream());
			httpComm.addFormParameter("project", getProjectName());
			httpComm.addFormParameter("command", "DELETE");
			httpComm.addFormParameter(Actions.ACTION, Actions.UnregisteredSubsetAction);
			TaskFrame taskDlg = new TaskFrame(_parent, "Delete Unregistered Orphan Subsets", httpComm, false);
			taskDlg.setVisible(true);
			if ( taskDlg.isSuccessful() ) {
				_inter.dispose();
				_inter = null;
			}
		} catch (Exception e) {
			_log.error(e.getClass().getName() + ": " + e.getMessage(), e);
			CscModalDialog.showError("Error deleting orphan subsets: " + e.getMessage(), "Communication Error");
		} finally {
		}
		
	}
    
	public void tableChanged(TableModelEvent e) {
		// deselect row id "select" unchecked
		int changedRowNum = e.getFirstRow();
		if ( changedRowNum >= 0 ) {
			Object[] changedRow = tableRows[changedRowNum];
			if ( !((Boolean)changedRow[4]).booleanValue() )
				_unregTable.removeRowSelectionInterval(changedRowNum, changedRowNum);
		}
		
		// enable action buttons if at least one row selected
		boolean enable = false;
		if ( tableRows != null ) {
			for (Object[] row : tableRows) {
				if ( ((Boolean)row[4]).booleanValue() ) {
					enable = true;
					break;
				}
			}
		}
		getRegisterButton().setEnabled(enable);
		getDeleteButton().setEnabled(enable);
    }
	
	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	/**
	 * @param item
	 */

	protected void resetComboBox(int item) {

		switch (item) {

		case PlanClientDO.COMPANY_CODE_INDEX:
			_company = null;
			_companyCombo.removeAllItems();
			_companyCombo.addItem(companyPrompt);
			_companyCombo.setSelectedIndex(0);
			break;
		case PlanClientDO.PRODUCT_CODE_INDEX:
			_productPrefix = null;
			_productPrefixCombo.removeAllItems();
			_productPrefixCombo.addItem(productPrompt);
			_productPrefixCombo.setSelectedIndex(0);
			break;
		}
	}
}