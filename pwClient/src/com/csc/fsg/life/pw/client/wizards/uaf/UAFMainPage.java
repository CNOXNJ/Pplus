/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.uaf;

import java.awt.Component;
import java.awt.event.*;
import java.beans.PropertyChangeListener;
import java.io.Serializable;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Map.Entry;

import javax.swing.*;
import javax.swing.event.*;
import javax.swing.text.JTextComponent;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.table.*;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.util.JComponentUtil;
import com.csc.fsg.life.pw.client.util.PlanClientDO;
import com.csc.fsg.life.pw.client.wizards.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.stream.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.common.wizards.WizardConstants;
import com.toedter.calendar.JDateChooser;

/* Modifications: T0103, T0091, ENH961, WMABASEIXI-3501, CCCV-E814, WMABASEIXI-3860,T0120 */
// CCCV-E814 - use dispose to close frame

/**
 * Class UAFMainPage: Update Available Funds Wizard Main Page
 */

public class UAFMainPage implements ActionListener, ItemListener,
        PropertyChangeListener {

	public static final int UAF_TBL_NUM_COLS = 1;

	public static final String UAF_TBL_NAME = "UAF";

	public static final String UAF_TBL_ID = "UAF";

	public static final String DISPLAY_DATE_FORMAT = "MM-dd-yyyy";

	public static final String WIZARD_NAME = "Update Available Funds Wizard";

	public static final String SUCCESS = "SUCCESS";

	// refactor plan key.
	/*
	public static final String PROMPT_COMPANY = "Company";

	public static final String PROMPT_PRODUCT = "Product";

	public static final String PROMPT_PLANCODE = "Plan Code";

	public static final String PROMPT_LOB = "Line of Business";

	public static final String PROMPT_ISSUE_STATE = "Issue State";

	public static final String PROMPT_PLAN_EFFDATE = "Plan Effective Date";
	*/
	public static final String PROMPT_STATCO = "Statutory Company";
	
	public static final String PROMPT_MEMCODE = "Memo Code";

	public static final String PROMPT_FUND = "Select Fund";

	// refactor plan key.	
	/*
	public static final int COMPANY = 0;

	public static final int PRODUCT = 1;

	public static final int PLAN = 2;

	public static final int LOB = 3;

	public static final int STATE = 4;

	public static final int PLAN_EFF_DATE = 5;
	*/
	public static final int STATCO = 30;

	public static final int FUNDLOB = 31;

	public static final int FUNDSTATE = 32;

	public static final int MEMCODE = 33;

	private JScrollPane _uafScroll = null;

	private JPanel _uafPanel = null;

	private JScrollPane _mainScroll = null;

	private JPanel _mainPanel = null;

	private JScrollPane _tableScroll = null;

	private JPanel _tablePanel = null;

	private JPanel _commandPanel1 = null;

	private JPanel _commandPanel2 = null;

	private JButton _cancelButton = null;

	private JButton _resetButton = null;

	private JButton _finishButton = null;

	private JButton _addFundsButton = null;

	private JButton _deleteFundsButton = null;

	private JComboBox _projectNameCombo = null;

	private JTextComponent _projectComboText = null;

	private JLabel _envLabel = null;
	// refactor plan key.
	protected PlanClientDO planClientData = null;
	/*
	private JComboBox _companyCombo = null;

	private JComboBox _productCombo = null;

	private JComboBox _planCombo = null;

	private JComboBox _stateCombo = null;

	private JComboBox _memCodeCombo = null;

	private JComboBox _lobCombo = null;

	private JComboBox _effDateCombo = null;
	*/

	private JComboBox _memCodeCombo = null;

	private JComboBox _statcoCombo = null;
	
	private JComboBox _fundLobCombo = null;

	protected JDateChooser _fundDateChooser = null;

	private JComboBox _fundStateCombo = null;

	private HyperLinkLabel _helpLink = null;

	private UAFInternalFrame _inter = null;

	private ProductWizardApplet _parent = null;

	private String helpURL = "";

	private WizTable _uafTable = null;

	// refactor plan key.
	protected PlanCriteriaTO planCriteria;
	/*

	protected String _schema;

	protected String _planType = "B";

	protected String _company;

	protected String _product;

	protected String _plan;

	protected String _lob;

	protected String _state;

	protected String _effDate;
	*/
	protected String _statco;
	
	protected String _memCode = "**";

	protected String _fundLob;

	protected String _fundState;

	protected String _subset;

	// refactor plan key.
	protected PlanCriteriaTO userPlanCriteria;
	//private PlanObject _userPlan = null;

	private Vector<String> _funds = new Vector<String>();

	private ArrayList<String> _availFunds = new ArrayList<String>();

	private HashSet<String> _chosenFunds = new HashSet<String>();

	/*
	private static NVPair companyPrompt = new NVPair(PROMPT_COMPANY, null);

	private static NVPair productPrompt = new NVPair(PROMPT_PRODUCT, null);

	private static NVPair planCodePrompt = new NVPair(PROMPT_PLANCODE, null);

	private static NVPair issueStatePrompt = new NVPair(PROMPT_ISSUE_STATE,
	        null);

	private static NVPair lobPrompt = new NVPair(PROMPT_LOB, null);

	private static NVPair planEffDatePrompt = new NVPair(PROMPT_PLAN_EFFDATE,
	        null);
	*/

	private static NVPair statcoPrompt = new NVPair(PROMPT_STATCO, null);
	
	private static NVPair memCodePrompt = new NVPair(PROMPT_MEMCODE, null);

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor UAFMainPage
	 */

	public UAFMainPage() {

		super();
		_parent = new ProductWizardApplet();
		initialize();
	}

	/**
	 * Constructor UAFMainPage
	 * 
	 * @param papp
	 * @param lg
	 * @param interlob
	 */

	public UAFMainPage(ProductWizardApplet papp,
			UAFInternalFrame interlob, boolean isPayout,
			PlanTO plan) {

		super();
		_parent = papp;
		_inter = interlob;
		// refactor plan key.
		planCriteria = new PlanCriteriaTO();
		planCriteria.setEnvironment(interlob.getEnvSchema());
		planCriteria.setUserName(papp.getUserId());
		// payout context changes plan type
		if ( isPayout ) {
			planCriteria.setPlanType("W");
		}
		else {
			planCriteria.setPlanType("B");
		}
		planClientData = new PlanClientDO(this);
		userPlanCriteria = (plan != null) ? new PlanCriteriaTO(plan) : null; 
		//_userPlan = userPlan;
		// if ( _userPlan != null ) {
		// _userPlan.setIssueState(
		// Utils.replaceWCHighValues(_userPlan.getIssueState()) );
		// _userPlan.setLOB( Utils.replaceWCHighValues(_userPlan.getLOB()) );
		// }

		initialize();
	}

	/**
	 * Method getAddFundsButton
	 * 
	 * @return
	 */

	private JButton getAddFundsButton() {

		if (_addFundsButton == null) {
			try {
				_addFundsButton = new JButton("Add Fund");
				_addFundsButton.setName("AddMoreFundsBut1");
				_addFundsButton
				        .setToolTipText("Add an additional fund to the table");
				_addFundsButton.addActionListener(this);
				_addFundsButton.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _addFundsButton;
	}

	/**
	 * Method getDeleteFundsButton
	 * 
	 * @return
	 */

	private JButton getDeleteFundsButton() {

		if (_deleteFundsButton == null) {
			try {
				_deleteFundsButton = new JButton("Delete Fund");
				_deleteFundsButton.setName("DeleteFundsButton");
				_deleteFundsButton
				        .setToolTipText("Delete selected fund(s) from the table");
				_deleteFundsButton.addActionListener(this);
				_deleteFundsButton.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _deleteFundsButton;
	}

	/**
	 * Method getResetBut
	 * 
	 * @return
	 */

	private JButton getResetBut() {

		if (_resetButton == null) {
			try {
				_resetButton = new JButton("Reset");
				_resetButton.setName("ResetBut");
				_resetButton
				        .setToolTipText("Erase input and reset all values back to their original state");
				_resetButton.addActionListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _resetButton;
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

	/**
	 * Method getFinishBut
	 * 
	 * @return
	 */

	private JButton getFinishBut() {

		if (_finishButton == null) {
			try {
				_finishButton = new JButton();
				_finishButton.setName("FinishBut");
				_finishButton.setText("Finish");
				_finishButton
				        .setToolTipText("Save your changes and Exit the Wizard");
				_finishButton.addActionListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _finishButton;
	}

	/**
	 * Method getMainScroll: get scroll for the "main" subpanel
	 * 
	 * @return
	 */

	private JScrollPane getMainScroll() {

		if (_mainScroll == null) {
			try {
				_mainScroll = new JScrollPane(getMainPanel());
				_mainScroll.setName("MainScroll");
				_mainScroll.getViewport().setScrollMode(
				        JViewport.BACKINGSTORE_SCROLL_MODE);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _mainScroll;
	}

	/*
	 * get the "main" subpanel
	 */
	private JPanel getMainPanel() {
		if (_mainPanel == null) {
			try {
				_mainPanel = PanelBuilderFactory
				        .createPanel(getClass().getResource(
				                "UAFMainPage_Main.pls.txt"), initMainMap());
				_mainPanel.setName("PanelInScroll");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _mainPanel;
	}

	/**
	 * Method getTableScroll: get scroll for the table subpanel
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
				_uafTable.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _tableScroll;
	}

	private void createTable() {
		try {
			_uafTable = new UAFTableManager(_parent).buildTable(
			        buildTableData(), UAF_TBL_NUM_COLS, UAF_TBL_NAME,
			        UAF_TBL_ID);
			_uafTable.setEnabled(false);
			_uafTable.getColumnModel().getColumn(0).setPreferredWidth(207);
			_tableScroll.setViewportView(_uafTable);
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
				_tablePanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("UAFMainPage_Table.pls.txt"),
				        initTableMap());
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
	private Map<String, Object> initTableMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		return compMap;
	}

	/*
	 * Init the PLS map for the "main" subpanel
	 */
	private Map<String, Object> initMainMap() {
		// refactor plan key.
		Map<String, Object> compMap = planClientData.toHashMap("Combo");
		compMap.put("envLabel", getEnvLabel());
		compMap.put("statcoCodeCombo", getStatcoCombo());
		compMap.put("memCodeCombo", getmemCodeCombo());
		compMap.put("fundLobCombo", getFundLobCombo());
		compMap.put("fundEffDate", getFundDateChooser());
		compMap.put("fundStateCombo", getFundStateCombo());
		return compMap;
		/*
		Map compMap = new HashMap();

		compMap.put("envLabel", getEnvLabel());
		compMap.put("compCodeCombo", getCompanyCombo());
		compMap.put("productCodeCombo", getProductCombo());
		compMap.put("planCodeCombo", getPlanCombo());
		compMap.put("stateCodeCombo", getStateCombo());
		compMap.put("lobCodeCombo", getLobCombo());
		compMap.put("effDateCombo", getEffDateCombo());
		compMap.put("statcoCodeCombo", getStatcoCombo());
		compMap.put("memCodeCombo", getmemCodeCombo());
		compMap.put("fundLobCombo", getFundLobCombo());
		compMap.put("fundEffDate", getFundDateChooser());
		compMap.put("fundStateCombo", getFundStateCombo());

		return compMap;
		*/
	}

	private Object getHelpLinkLbl() {
		if (_helpLink == null) {
			try {
				_helpLink = new HyperLinkLabel(
				        " Update Available Funds Wizard Help", _parent,
				        ClientConfig.getInstance().getWizardsHelpPathURL()+"UpdateAvailableFundsWizard.htm");
				_helpLink.setName("HelpLinkLabel");
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _helpLink;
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

	// refactor plan key.
	/*
	private JComboBox getCompanyCombo() {

		if (_companyCombo == null) {
			try {
				_companyCombo = new JComboBox();
				_companyCombo.setName("PROC_COMP");
				resetComboBox(COMPANY);
				_companyCombo.setEditable(false);
				_companyCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _companyCombo;
	}

	private JComboBox getProductCombo() {

		if (_productCombo == null) {
			try {
				_productCombo = new JComboBox();
				_productCombo.setName("PRODUCTS");
				resetComboBox(PRODUCT);
				_productCombo.setEditable(false);
				_productCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _productCombo;
	}

	private JComboBox getPlanCombo() {

		if (_planCombo == null) {
			try {
				_planCombo = new JComboBox();
				_planCombo.setName("PLANS");
				resetComboBox(PLAN);
				_planCombo.setEditable(false);
				_planCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _planCombo;
	}

	private JComboBox getStateCombo() {

		if (_stateCombo == null) {
			try {
				_stateCombo = new JComboBox();
				_stateCombo.setName("STATES");
				resetComboBox(STATE);
				_stateCombo.setEditable(false);
				_stateCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _stateCombo;
	}

	private JComboBox getLobCombo() {

		if (_lobCombo == null) {
			try {
				_lobCombo = new JComboBox();
				_lobCombo.setName("LOBS");
				resetComboBox(LOB);
				_lobCombo.setEditable(false);
				_lobCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _lobCombo;
	}

	private JComboBox getEffDateCombo() {

		if (_effDateCombo == null) {
			try {
				_effDateCombo = new JComboBox();
				_effDateCombo.setName("PRODUCTS");
				resetComboBox(PLAN_EFF_DATE);
				_effDateCombo.setEditable(false);
				_effDateCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _effDateCombo;
	}
	*/

	private JComboBox getStatcoCombo() {

		if (_statcoCombo == null) {
			try {
				_statcoCombo = new JComboBox();
				_statcoCombo.setName("STATCO");
				resetComboBox(STATCO);
				_statcoCombo.setEditable(false);
				_statcoCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _statcoCombo;
	}

	private JComboBox getFundLobCombo() {

		if (_fundLobCombo == null) {
			try {
				_fundLobCombo = new JComboBox();
				_fundLobCombo.setName("FUNDLOB");
				resetComboBox(FUNDLOB);
				_fundLobCombo.setEditable(false);
				_fundLobCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _fundLobCombo;
	}

	protected JDateChooser getFundDateChooser() {
		if (_fundDateChooser == null) {
			try {
				_fundDateChooser = new JDateChooser(new Date(),DISPLAY_DATE_FORMAT);
				_fundDateChooser.addPropertyChangeListener(this);
				JComponentUtil.setEnabled(_fundDateChooser, false);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fundDateChooser;
	}

	private JComboBox getFundStateCombo() {

		if (_fundStateCombo == null) {
			try {
				_fundStateCombo = new JComboBox();
				_fundStateCombo.setName("FUNDSTATE");
				resetComboBox(FUNDSTATE);
				_fundStateCombo.setEditable(false);
				_fundStateCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _fundStateCombo;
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
									planCriteria.setProjectName(project);
									planClientData.getCompanyCodesCombo().setEnabled(true);
								} else {
									planCriteria.setProjectName(null);
									planClientData.getCompanyCodesCombo().setEnabled(false);
								}
							}
						});
					}
				}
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
			getUafScroll();
		} catch (java.lang.Throwable _ex) {
			handleException(_ex);
		}
	}

	/**
	 * @return Returns the outermost scroll.
	 */
	public JScrollPane getUafScroll() {
		if (_uafScroll == null) {
			_uafScroll = new JScrollPane(getUafPanel());
		}
		return _uafScroll;
	}

	/**
	 * @return Returns the outermost panel.
	 */
	public JPanel getUafPanel() {
		if (_uafPanel == null) {
			_uafPanel = PanelBuilderFactory.createPanel(getClass().getResource(
			        "UAFMainPage.pls.txt"), initMap());
		}
		return _uafPanel;
	}

	/*
	 * Init the PLS map for the outermost panel
	 */
	protected Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		// compMap.put("topTextPane", getTopTextPane());

		compMap.put("helpLinkLbl", getHelpLinkLbl());

		// compMap.put("projNameTextPane", getProjectTextPane());
		compMap.put("projNameCombo", getProjectCombo());

		compMap.put("mainPanel", getMainScroll());
		compMap.put("tablePanel", getTableScroll());

		// compMap.put("commandPanel1", getCommandPanel1());
		compMap.put("addFundButton", getAddFundsButton());
		compMap.put("deleteFundButton", getDeleteFundsButton());

		compMap.put("commandPanel2", getCommandPanel2());

		return compMap;
	}

	/*
	 * private JTextPane getProjectTextPane() { if (_projectTextPane == null) {
	 * _projectTextPane = new JTextPane(); _projectTextPane.setText("Select an
	 * existing Project Name or Enter a new Project Name");
	 * _projectTextPane.setEditable(false); } return _projectTextPane; } private
	 * JTextPane getTopTextPane() { if (_topTextPane == null) { _topTextPane =
	 * new JTextPane(); _topTextPane.setText(" This page allows you to add funds
	 * to the fund availability table (T010X)." + "\n Funds added here will be
	 * saved to the WIP. " + "\n Funds are added by selecting a plan and then
	 * entering Fund Pointer Information for Table T010X.");
	 * _topTextPane.setEditable(false); } return _topTextPane; }
	 */
	/*
	 * Init the left-hand buttons panel
	 */
	protected JPanel getCommandPanel1() {

		if (_commandPanel1 == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("addFundButton", getAddFundsButton());
				compMap.put("deleteFundButton", getDeleteFundsButton());

				_commandPanel1 = PanelBuilderFactory.createPanel(getClass()
				        .getResource("UAFMainPage_Commands.pls.txt"), compMap);
				_commandPanel1.setName("CommandPanel1");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _commandPanel1;
	}

	/*
	 * Init the right-hand buttons panel
	 */
	protected JPanel getCommandPanel2() {

		if (_commandPanel2 == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("resetButton", getResetBut());
				compMap.put("cancelButton", getCancelBut());
				compMap.put("finishButton", getFinishBut());

				_commandPanel2 = PanelBuilderFactory.createPanel(getClass()
				        .getResource("ResetCancelFinish.pls.txt"), compMap);
				_commandPanel2.setName("CommandPanel2");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _commandPanel2;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param ae
	 */

	public void actionPerformed(ActionEvent ae) {

		// add a fund to the table
		if (ae.getSource().equals(_addFundsButton)) {
			_uafTable.insertAtEnd();
		}

		// delete a fund from the table
		if (ae.getSource().equals(_deleteFundsButton)) {
			if (_uafTable.getSelectedRowCount() == 0) {
				errorMessage("Please select a row.");
			} else {
				_uafTable.deleteRows();
			}
		}

		// finish the wizard
		if (ae.getSource().equals(_finishButton)) {
			finish();
		}

		// cancel the wizard
		if (ae.getSource().equals(_cancelButton)) {
			int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);

			if (userResponse == CscModalDialog.OPTION_YES) {
				_inter.dispose();
				_inter = null;
			}
		}

		// reset the wizard
		if (ae.getSource().equals(_resetButton)) {
			resetFields();
			resetTable();
		}
	}

	/*
	 * (re)create the funds table
	 */
	private void resetTable() {
		if (_uafTable != null) {
			_uafTable.getCscModel().cleanup();
			_uafTable = null;
		}
		createTable();
		_uafTable.setEnabled(false);
		_addFundsButton.setEnabled(false);
		_deleteFundsButton.setEnabled(false);
		_finishButton.setEnabled(false);
	}

	/*
	 * Build data structs for an empty table
	 */
	private Object[] buildTableData() {
		Object[] tableData = new Object[2];

		Vector<String> dummyFundNumbers = new Vector<String>();
		dummyFundNumbers.add("1");

		HashMap<String, Serializable> metaData = new HashMap<String, Serializable>();
		if (_funds.size() > 0)
			metaData.put("fundNumbers", _funds);
		else
			metaData.put("fundNumbers", dummyFundNumbers);
		metaData.put("helpURL", helpURL);

		tableData[0] = metaData;

		Vector data = new Vector();
		tableData[1] = data;

		return tableData;
	}

	/**
	 * Method resetFields: reset to initial state
	 */

	public void resetFields() {
		_projectNameCombo.setSelectedIndex(-1);
		resetComboBox(PlanClientDO.COMPANY_CODE_INDEX);
		resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
		resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
		resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
		resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
		resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);
		resetComboBox(STATCO);
		resetComboBox(FUNDLOB);
		resetComboBox(FUNDSTATE);
		getCompanies();
	}

	/**
	 * Method itemStateChanged
	 * 
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) {

		if (e.getStateChange() == ItemEvent.SELECTED) {
			/*
			 * Summary of action for N serial combo boxes: reset box n+1 if (
			 * box n selection represents a choice ) { save selection get
			 * choices for box n+1 enable box n+1 }
			 */
			if (e.getSource().equals(_projectNameCombo)) {
				// editable project box treated slightly different
				String project = (String) _projectNameCombo.getSelectedItem();
				if (project != null && project.length() > 0)
					planClientData.getCompanyCodesCombo().setEnabled(true);
				else
					planClientData.getCompanyCodesCombo().setEnabled(false);
			} else if ( e.getSource().equals(planClientData.getCompanyCodesCombo()) ) {
				resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
				if ( planClientData.getCompanyCodesCombo().getSelectedIndex() > 0 ) {
					NVPair p = (NVPair) planClientData.getCompanyCodesCombo().getSelectedItem();				
					planCriteria.setCompanyCode(p.getValue());
					getProducts();
					planClientData.getProductCodesCombo().setEnabled(true);
				}
			} else if ( e.getSource().equals(planClientData.getProductCodesCombo()) ) {
				resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
				if ( planClientData.getProductCodesCombo().getSelectedIndex() > 0 ) {
					NVPair p = (NVPair) planClientData.getProductCodesCombo().getSelectedItem();				
					planCriteria.setProductCode(p.getValue());
					getPlans();
					planClientData.getPlanCodesCombo().setEnabled(true);
				}
			} else if ( e.getSource().equals(planClientData.getPlanCodesCombo()) ) {
				// bypass client Id and asset account
//				resetComboBox(PlanClientDO.CLIENT_ID_INDEX);
				resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
				if ( planClientData.getPlanCodesCombo().getSelectedIndex() > 0 ) {
					NVPair p = (NVPair) planClientData.getPlanCodesCombo().getSelectedItem();				
					planCriteria.setPlanCode(p.getValue());
					getStates();
					planClientData.getIssueStatesCombo().setEnabled(true);
				}
			} else if ( e.getSource().equals(planClientData.getIssueStatesCombo()) ) {
				resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
				if ( planClientData.getIssueStatesCombo().getSelectedIndex() > 0 ) {
					NVPair p = (NVPair) planClientData.getIssueStatesCombo().getSelectedItem();				
					planCriteria.setIssueState(p.getValue());
					getLobs();
					planClientData.getLinesOfBusinessCombo().setEnabled(true);
				}
			} else if ( e.getSource().equals(planClientData.getLinesOfBusinessCombo()) ) {
				resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);
				if ( planClientData.getLinesOfBusinessCombo().getSelectedIndex() > 0 ) {
					NVPair p = (NVPair) planClientData.getLinesOfBusinessCombo().getSelectedItem();				
					planCriteria.setLineOfBusiness(p.getValue());
					getEffDates();
					planClientData.getEffectiveDatesCombo().setEnabled(true);
				}
			} else if ( e.getSource().equals(planClientData.getEffectiveDatesCombo()) ) {
				resetComboBox(STATCO);
				resetComboBox(MEMCODE);
				if ( planClientData.getEffectiveDatesCombo().getSelectedIndex() > 0 ) {
					String displayDate = (String) planClientData.getEffectiveDatesCombo().getSelectedItem();
					String dbDate = displayDate;

					// translate display date format to db date format
					try {
						SimpleDateFormat displayFmt = new SimpleDateFormat(
						        DISPLAY_DATE_FORMAT);
						Date dt = displayFmt.parse(displayDate);
						SimpleDateFormat dbFmt = new SimpleDateFormat(
						        Constants.DB_DATE_FORMAT);
						dbDate = dbFmt.format(dt);
					} catch (Exception ex) {
						handleException(ex);
					}

					planCriteria.setEffectiveDate(dbDate.trim());
					getSubset(); // plan key complete, get T010X subset
					getStatcos();
					getMemoCodes();
					_statcoCombo.setEnabled(true);
					if (!planCriteria.getProductCode().startsWith("U"))
						_memCodeCombo.setEnabled(true);
				}
			} else if (e.getSource().equals(_statcoCombo)) {
				resetComboBox(FUNDLOB);
				if (_statcoCombo.getSelectedIndex() > 0) {
					NVPair p = (NVPair) _statcoCombo.getSelectedItem();
					_statco = p.getValue();
					getFundLobs();
					_fundLobCombo.setEnabled(true);
				}
			} else if (e.getSource().equals(_fundLobCombo)) {
				resetComboBox(FUNDSTATE);
				JComponentUtil.setEnabled(_fundDateChooser, false);
				if (_fundLobCombo.getSelectedIndex() > 0) {
					NVPair p = (NVPair) _fundLobCombo.getSelectedItem();
					_fundLob = p.getValue();
					JComponentUtil.setEnabled(_fundDateChooser, true);
					getFundStates();
					_fundStateCombo.setEnabled(true);
				}
			} else if (e.getSource().equals(_memCodeCombo)) {
				if (_memCodeCombo.getSelectedIndex() > 0) {
					NVPair p = (NVPair) _memCodeCombo.getSelectedItem();
					_memCode = p.getValue();
				}else{
					_memCode="**";
				}
			} else if (e.getSource().equals(_fundStateCombo)) {
				_uafTable.setEnabled(false);
				_addFundsButton.setEnabled(false);
				_deleteFundsButton.setEnabled(false);
				resetTable();
				if (_fundStateCombo.getSelectedIndex() > 0) {
					NVPair p = (NVPair) _fundStateCombo.getSelectedItem();
					_fundState = p.getValue();
					// set up the table
					getAvailableFunds();
					getAllFunds();
					resetTable();
					_uafTable.setEnabled(true);
					_addFundsButton.setEnabled(true);
					_deleteFundsButton.setEnabled(true);
					_finishButton.setEnabled(true);
					_uafTable.insertAtEnd();
				}
			}
		}
	}

	public void propertyChange(java.beans.PropertyChangeEvent evt) {
		String evName = evt.getPropertyName();
		if (evName.equals("date")) {
			resetComboBox(FUNDSTATE);
			getFundStates();
			_fundStateCombo.setEnabled(true);
		}
	}

//	private boolean isAuthorized(String compName) {
//
//		int index = compName.indexOf("-");
//
//		if (index != -1) {
//			compName = compName.substring(0, index);
//		}
//
//		if (_parent.getUser().isPermitted(_inter.getEnvSchema(),
//		        compName.trim(), "009", PolicyConstants.UPDATE))
//			return true;
//
//		return false;
//		// int auth = _parent.getUser().getAuthority(_inter.getEnvSchema(),
//		// compName.trim(), "010");
//		//		
//		// if ((auth == 0) || (auth == 1)) {
//		// return false;
//		// }
//		// return true;
//	}

	// WMABASEIXI-3501 - rewrite success parsing
	private boolean parseResults(String res) {
		if ( (res != null) && res.startsWith("Success") )
			return false; // success
		return true; // error
	}

	/**
	 * Method sendgf
	 */

	public void sendgf() {

		StringBuffer data = new StringBuffer();
		String fundData = ((WizTableModel) _uafTable.getCscModel())
		        .prepareDataForSave();
		if (fundData.startsWith("NODATA")) {
			return;
		}
		data.append(fundData);

		sendData(data.toString());
	}

	public void finish() {
		convertRows();
		if (!isValidInput()) {
			return;
		}

		// create T010X row object for each fund
		T010XStream stream = new T010XStream();
		Iterator<String> it = _chosenFunds.iterator();
		while (it.hasNext()) {
			Table010XRow row = new Table010XRow();
			row.setCompanyCode(planCriteria.getCompanyCode());
			row.setProductPrefix(planCriteria.getProductPrefix());
			row.setTableSubset(_subset);
			row.setStatutoryCode(_statco);
			row.setStateCode(_fundState);
			row.setLob(_fundLob);
			row.setEffectiveDate(getFundEffDate());
			if (planCriteria.getProductPrefix().equalsIgnoreCase("U"))
				row.setMemoCode("  ");
			else
				row.setMemoCode(_memCode);
			row.setFundNumber(it.next());
			row.setTerminationDate("9999-12-31");
			stream.addRow(row);
		}

		sendData(stream.toStream());
	}

	protected String getFundEffDate() {
		Date dt = getFundDateChooser().getDate();
		SimpleDateFormat fmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
		String sdate = fmt.format(dt);
		return sdate;
	}

	/*
	 * Change table data into objects we can manipulate
	 */
	private void convertRows() {
		CscTableModel model = (CscTableModel) _uafTable.getModel();

		_chosenFunds.clear();
		int numRows = model.getRowCount();
		for (int i = 0; i < numRows; i++) {
			Row modelRow = model.getRow(i);
			// fund in table as "<num>-<name>"
			String numAndName = ((CscString) modelRow.getColumn(0)).getValue();
			if (!numAndName.equals(PROMPT_FUND)) {
				String[] tokens = numAndName.split("-");
				_chosenFunds.add(tokens[0]); // save fund number
			}
		}
	}

	/**
	 * Method sendData
	 * 
	 * @param data
	 * @return
	 */

	public void sendData(String data) {

		String schema = _inter.getEnvSchema();
		//String company = _inter.getActiveCompany();
		WizardController wc = new WizardController(_parent);
		String result = wc.sendData("T010X", planCriteria, data);
		//String result = wc.sendData(schema, company, "T010X", data,	getProjectName());

		String res = result.toString().trim();
		boolean isError = parseResults(res);
		res = res.replace('~', ' ');
		if (!isError) {
			CscModalDialog.showInfo("Data saved to WIP successfully.", WIZARD_NAME);
			_inter.dispose();
			_inter = null;
		} else {
			CscModalDialog.showError("Error while saving to WIP.\n" + res, WIZARD_NAME);
		}

		// } catch (Throwable t) {
		// handleException(t);
		// }
	}

	/**
	 * Method getProjectName
	 * 
	 * @return
	 */

	public String getProjectName() {
		return (String) _projectNameCombo.getSelectedItem();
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

		if (_chosenFunds.size() < 1) {
			errorMessage("You must specify at least one fund.");
			return false;
		}

		return true;
	}

	private void errorMessage(String msg) {
		CscModalDialog.showError(msg, WIZARD_NAME);
	}

	/**
	 * Method showDoc
	 * 
	 * @param urlAtt
	 */

	public void showDoc(String urlAtt) {
		// WMABASEIXI-3860 - call showHelpDocument
		_parent.showHelpDocument( helpURL + urlAtt.trim());
	}

	private String getFieldData(String field) {
		return getFieldData(field, null);
	}
	
	private String getFieldData(String field, HashMap<String, String> parameters) {
		WizardController wc = new WizardController(_parent);
		String response = wc.getFieldData("T010X", field, planCriteria, parameters);
		if ( response.endsWith("\n") )
			response = response.substring(0, response.length()-1);
		return response;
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
		String sprojects = getFieldData(PlanCriteriaTO.PROJECT_NAME_KEY);
		if (sprojects.startsWith(WizardConstants.ERROR))
			return sprojects;

		ListStream ls = new ListStream();
		ls.fromStream(sprojects);
		List projects = ls.getList();
		Iterator it = projects.iterator();
		while (it.hasNext()) {
			getProjectCombo().addItem(((String) (it.next())).trim());
		}
		getProjectCombo().setSelectedIndex(-1);

		return SUCCESS;
	}

	/*
	 * get data for the company combo
	 */
	private String getCompanies()
	{
		String scomp = getFieldData(PlanCriteriaTO.COMPANY_CODE_KEY);
		if (scomp.startsWith(WizardConstants.ERROR))
			return scomp;

		MapStream ms = new MapStream();
		ms.fromStream(scomp);
		Map companies = ms.getMap();
		Set entries = companies.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String ccode = (String) entry.getKey();
		//	if (isAuthorized(ccode)) {
				// use NVPair so we can retrieve code easily later
				NVPair nv = new NVPair(ccode + "-" + entry.getValue(), ccode);
				planClientData.getCompanyCodesCombo().addItem(nv);
				if ( userPlanCriteria != null && ccode.equals(userPlanCriteria.getCompanyCode()) )
					selection = nv;
		//	}
		}

		if (selection != null) {
			planClientData.getCompanyCodesCombo().setSelectedItem(selection);
			planClientData.getCompanyCodesCombo().setEnabled(true);
		}

		return SUCCESS;
	}

	/*
	 * get data for the product combo
	 */
	private String getProducts()
	{
		String sprod = getFieldData(PlanCriteriaTO.PRODUCT_CODE_KEY);
		if (sprod.startsWith(WizardConstants.ERROR))
			return sprod;

		MapStream ms = new MapStream();
		ms.fromStream(sprod);
		Map products = ms.getMap();
		Set entries = products.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			// allow only Annuity products
			if (code.startsWith("A")|| code.startsWith("U")) {
				NVPair nv = new NVPair(code + "-" + entry.getValue(), code);
				planClientData.getProductCodesCombo().addItem(nv);
				if ( userPlanCriteria != null && code.equals(userPlanCriteria.getProductCode()) )
					selection = nv;
			}
		}

		if (selection != null) {
			planClientData.getProductCodesCombo().setSelectedItem(selection);
			planClientData.getProductCodesCombo().setEnabled(true);
		}

		return SUCCESS;
	}

	/*
	 * get data for the plan combo
	 */
	private String getPlans()
	{
		String response = getFieldData(PlanCriteriaTO.PLAN_CODE_KEY);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		MapStream ms = new MapStream();
		ms.fromStream(response);
		Map plans = ms.getMap();
		Set entries = plans.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			// use NVPair so we can retrieve code easily later
			NVPair nv = new NVPair(code + "-" + entry.getValue(), code);
			planClientData.getPlanCodesCombo().addItem(nv);
			if ( userPlanCriteria != null && code.equals(userPlanCriteria.getPlanCode()) )
				selection = nv;
		}

		if ( selection != null ) {
			planClientData.getPlanCodesCombo().setSelectedItem(selection);
			planClientData.getPlanCodesCombo().setEnabled(true);
		}

		return SUCCESS;
	}

	/*
	 * get data for the state combo
	 */
	private String getStates()
	{
		String response = getFieldData(PlanCriteriaTO.ISSUE_STATE_KEY);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		MapStream ms = new MapStream();
		ms.fromStream(response);
		Map states = ms.getMap();
		Set entries = states.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			// use NVPair so we can retrieve code easily later
			NVPair nv = new NVPair(code + "-" + entry.getValue(), code);
			planClientData.getIssueStatesCombo().addItem(nv);
			if ( userPlanCriteria != null && code.equals(userPlanCriteria.getIssueState()) )
				selection = nv;
		}

		if (selection != null) {
			planClientData.getIssueStatesCombo().setSelectedItem(selection);
			planClientData.getIssueStatesCombo().setEnabled(true);
		}

		return SUCCESS;
	}

	/*
	 * get data for the lob combo
	 */
	private String getLobs()
	{
		String response = getFieldData(PlanCriteriaTO.LINE_OF_BUSINESS_KEY);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		MapStream ms = new MapStream();
		ms.fromStream(response);
		Map lobs = ms.getMap();
		Set entries = lobs.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			// use NVPair so we can retrieve code easily later
			NVPair nv = new NVPair(code + "-" + entry.getValue(), code);
			planClientData.getLinesOfBusinessCombo().addItem(nv);
			if ( userPlanCriteria != null && code.equals(userPlanCriteria.getLineOfBusiness()) )
				selection = nv;
		}

		if (selection != null) {
			planClientData.getLinesOfBusinessCombo().setSelectedItem(selection);
			planClientData.getLinesOfBusinessCombo().setEnabled(true);
		}

		return SUCCESS;
	}

	/*
	 * get data for the effective date combo
	 */
	private String getEffDates()
	{
		String response = getFieldData(PlanCriteriaTO.EFFECTIVE_DATE_KEY);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		ListStream ls = new ListStream();
		ls.fromStream(response);
		List dates = ls.getList();
		Iterator it = dates.iterator();
		String selection = null;
		while (it.hasNext()) {
			String date = (String) it.next();
			String displayDate = date;

			// translate db date format to display date format
			try {
				SimpleDateFormat dbfmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date dt = dbfmt.parse(date);
				SimpleDateFormat displayFmt = new SimpleDateFormat(
				        DISPLAY_DATE_FORMAT);
				displayDate = displayFmt.format(dt);
			} catch (Exception e) {
				handleException(e);
			}

			planClientData.getEffectiveDatesCombo().addItem( displayDate );
			if ( userPlanCriteria != null && date.equals(userPlanCriteria.getEffectiveDate()) )
				selection = displayDate;
		}

		if (selection != null) {
			planClientData.getEffectiveDatesCombo().setSelectedItem(selection);
			planClientData.getEffectiveDatesCombo().setEnabled(true);
		}

		return SUCCESS;
	}

	/*
	 * Get T010X subset based on plan key. Needed for T010X key.
	 */
	private String getSubset()
	{
		planCriteria.setTablePtrId("010");
		String response = getFieldData(WizardConstants.SUBSET_FIELD);
		planCriteria.setTablePtrId(null);
		/*
		MapStream msparms = new MapStream();
		msparms.put(WizardConstants.PLANTYPE_FIELD, _planType);
		msparms.put(WizardConstants.COMPANY_FIELD, _company);
		msparms.put(WizardConstants.PRODUCT_FIELD, _product);
		msparms.put(WizardConstants.PLAN_FIELD, _plan);
		msparms.put(WizardConstants.STATE_FIELD, _state);
		msparms.put(WizardConstants.LOB_FIELD, _lob);
		msparms.put(WizardConstants.EFFDATE_FIELD, _effDate);
		msparms.put(WizardConstants.TABLE_FIELD, "010");
		String response = getData(WizardConstants.SUBSET_FIELD, msparms.toStream());
		*/
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		ListStream ls = new ListStream();
		ls.fromStream(response);
		List dates = ls.getList();
		Iterator it = dates.iterator();
		if (it.hasNext()) {
			_subset = ((String) (it.next())).trim();
		}

		return SUCCESS;
	}

	/*
	 * get data for the statutory company combo
	 */
	private String getStatcos()
	{
		String response = getFieldData(WizardConstants.STATCO_FIELD);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		MapStream ms = new MapStream();
		ms.fromStream(response);
		Map statcos = ms.getMap();
		Set entries = statcos.entrySet();
		Iterator it = entries.iterator();
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			// use NVPair so we can retrieve code easily later
			if(!(code.trim().equalsIgnoreCase(""))){
				NVPair nv = new NVPair(code + "-" + entry.getValue(), code);
				getStatcoCombo().addItem(nv);
			}
		}

		return SUCCESS;
	}

	/*
	 * get data for the fund lob combo
	 */
	private String getFundLobs()
	{
		String response = getFieldData(WizardConstants.ALLLOBS_FIELD);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		MapStream ms = new MapStream();
		ms.fromStream(response);
		Map fundLob = ms.getMap();
		Set entries = fundLob.entrySet();
		Iterator it = entries.iterator();
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			// use NVPair so we can retrieve code easily later
			NVPair nv = new NVPair(code + "-" + entry.getValue(), code);
			getFundLobCombo().addItem(nv);
		}

		return SUCCESS;
	}

	/*
	 * get data for the fund state combo
	 */
	private String getFundStates()
	{
		String response = getFieldData(WizardConstants.AVMSTATE_FIELD);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		MapStream ms = new MapStream();
		ms.fromStream(response);
		Map fundState = ms.getMap();
		Set entries = fundState.entrySet();
		Iterator it = entries.iterator();
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			// use NVPair so we can retrieve code easily later
			NVPair nv = new NVPair(code + "-" + entry.getValue(), code);
			getFundStateCombo().addItem(nv);
		}

		return SUCCESS;
	}

	/*
	 * get data for the funds combo in table
	 */
	private String getAllFunds() {
		String response = getFieldData(WizardConstants.ALLFUNDS_FIELD);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		_funds.clear();
		_funds.add(PROMPT_FUND);

		Vector<String> tmpFunds = new Vector<String>();
		MapStream ms = new MapStream();
		ms.fromStream(response);
		Map<String,String> funds = ms.getMap();
		Set<Entry<String,String>> entries = funds.entrySet();
		Iterator<Entry<String,String>> it = entries.iterator();
		while (it.hasNext()) {
			Entry<String,String> entry = it.next();
			String fundNum = entry.getKey();
			// add only if not already available
			if (!_availFunds.contains(fundNum))
				tmpFunds.add(fundNum + "-" + entry.getValue());
		}

		Collections.sort(tmpFunds, new FundStringComparator());
		_funds.addAll(tmpFunds);

		return SUCCESS;
	}

	class FundStringComparator implements java.util.Comparator<Object> {
		public int compare(Object o1, Object o2) {
			String s1 = (String) o1;
			String s2 = (String) o2;
			String[] s1a = s1.split("-");
			String[] s2a = s2.split("-");
			return Integer.parseInt(s1a[0].trim()) - Integer.parseInt(s2a[0].trim());
		}
	}

	/*
	 * Get funds already available.
	 */
	private String getAvailableFunds()
	{
		HashMap<String, String> parameters = new HashMap<String, String>();
		parameters.put(WizardConstants.SUBSET_FIELD, _subset);
		parameters.put(WizardConstants.STATCO_FIELD, _statco);
		parameters.put(PlanCriteriaTO.ISSUE_STATE_KEY, _fundState);
		parameters.put(PlanCriteriaTO.LINE_OF_BUSINESS_KEY, _fundLob);
		parameters.put(PlanCriteriaTO.EFFECTIVE_DATE_KEY, getFundEffDate());
		String response = getFieldData(WizardConstants.AVAILFUND_FIELD, parameters);
		/*
		MapStream msparms = new MapStream();
		msparms.put(WizardConstants.COMPANY_FIELD, _company);
		msparms.put(WizardConstants.PRODUCT_FIELD, _product);
		msparms.put(WizardConstants.SUBSET_FIELD, _subset);
		msparms.put(WizardConstants.STATCO_FIELD, _statco);
		msparms.put(WizardConstants.STATE_FIELD, _fundState);
		msparms.put(WizardConstants.LOB_FIELD, _fundLob);
		msparms.put(WizardConstants.EFFDATE_FIELD, getFundEffDate());
		String response = getData(WizardConstants.AVAILFUND_FIELD, msparms.toStream());
		*/
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		_availFunds.clear();
		ListStream ls = new ListStream();
		ls.fromStream(response);
		List<String> funds = ls.getList();
		Iterator<String> it = funds.iterator();
		while (it.hasNext()) {
			_availFunds.add(it.next().trim());
		}

		return SUCCESS;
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
			planCriteria.setCompanyCode(null);
			planClientData.resetCompanyCodesCombo();
			break;
		case PlanClientDO.PRODUCT_CODE_INDEX:
			planCriteria.setProductCode(null);
			planClientData.resetProductCodesCombo();
			break;
		case PlanClientDO.PLAN_CODE_INDEX:
			planCriteria.setPlanCode(null);
			planClientData.resetPlanCodesCombo();
			break;
		case PlanClientDO.LINE_OF_BUSINESS_INDEX:
			planCriteria.setLineOfBusiness(null);
			planClientData.resetLinesOfBusinessCombo();
			break;
		case PlanClientDO.ISSUE_STATE_INDEX:
			planCriteria.setIssueState(null);
			planClientData.resetIssueStatesCombo();
			break;
		case PlanClientDO.EFFECTIVE_DATE_INDEX:
			planCriteria.setEffectiveDate(null);
			planClientData.resetEffectiveDatesCombo();
			break;
			case STATCO:
				_statco = null;
				_statcoCombo.removeAllItems();
				_statcoCombo.addItem(statcoPrompt);
				_statcoCombo.setEnabled(false);
				break;
			case FUNDLOB:
				_fundLob = null;
				_fundLobCombo.removeAllItems();
			_fundLobCombo.addItem(PlanClientDO.LINE_OF_BUSINESS_NVPAIR);
				_fundLobCombo.setEnabled(false);
				break;
			case FUNDSTATE:
				_fundState = null;
				_fundStateCombo.removeAllItems();
			_fundStateCombo.addItem(PlanClientDO.ISSUE_STATE_NVPAIR);
				_fundStateCombo.setEnabled(false);
				break;
			case MEMCODE:
				_memCode = null;
				_memCodeCombo.removeAllItems();
				_memCodeCombo.addItem(memCodePrompt);
				_memCodeCombo.setEnabled(false);
				break;
		}
	}
	
	private JComboBox getmemCodeCombo() {
		if (_memCodeCombo == null) {
			try {
				_memCodeCombo = new JComboBox();
				_memCodeCombo.setName("MEMCODE");
				resetComboBox(MEMCODE);
				_memCodeCombo.setEditable(false);
				_memCodeCombo.addItemListener(this);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _memCodeCombo;
	}
	
	private String getMemoCodes() {
		String response = getFieldData(WizardConstants.MEMCODE_FIELD);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		MapStream ms = new MapStream();
		ms.fromStream(response);
		Map memCodes = ms.getMap();
		Set entries = memCodes.entrySet();
		Iterator it = entries.iterator();
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			// use NVPair so we can retrieve code easily later
			if (!(code.trim().equalsIgnoreCase(""))) {
				NVPair nv = new NVPair(code + "-" + entry.getValue(), code);
				getmemCodeCombo().addItem(nv);
			}
		}
		return SUCCESS;
	}
	
	public JComboBox getCompanyCombo() {
		return planClientData.getCompanyCodesCombo();
	}
}