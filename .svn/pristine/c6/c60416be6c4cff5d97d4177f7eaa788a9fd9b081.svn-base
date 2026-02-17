/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.uam;

import java.awt.Component;
import java.awt.event.*;
import java.io.Serializable;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.*;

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

/* Modifications: T0103, T0091, ENHUI, ENH961, CCCV-E814, WMABASEIXI-3860 ,T0120*/
// CCCV-E814 - use dispose to close frame

/**
 * Class UAMMainPage: Update Allocation Model Wizard Main Page
 */

public class UAMMainPage implements ActionListener, ItemListener {

	public static final int UAM_TBL_NUM_COLS = 5;

	public static final String UAM_TBL_NAME = "UAM";

	public static final String UAM_TBL_ID = "UAM";

	public static final String DISPLAY_DATE_FORMAT = "MM-dd-yyyy";

	public static final String WIZARD_NAME = "Allocation Model Wizard";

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

	public static final int MODEL = 30;

	public static final int MODEL_NAME = 31;

	private JScrollPane _uamScroll = null;

	private JPanel _uamPanel = null;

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

	private JButton _deleteFundButton = null;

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

	private JComboBox _lobCombo = null;

	private JComboBox _effDateCombo = null;
	*/
	private JComboBox _modelCodeCombo = null;

	private JTextComponent _modelCodeComboText = null;

	private JComboBox _modelNameCombo = null;

	private JTextComponent _modelNameComboText = null;

	protected JDateChooser _modelDateChooser = null;

	private HyperLinkLabel _helpLink = null;

	private UAMInternalFrame _inter = null;

	private ProductWizardApplet _parent = null;

	private String helpURL = "";

	private WizTable _uamTable = null;

	// refactor plan key.
	protected PlanCriteriaTO planCriteria;
	protected PlanCriteriaTO userPlanCriteria;
	/*
	protected String _schema;

	protected String _planType = "B";

	protected String _company;

	protected String _product;

	protected String _plan;

	protected String _lob;

	protected String _state;

	protected String _effDate;
	private PlanObject _userPlan = null;
	*/
	protected String _modelCode;

	protected String _modelName;

	protected String _modelEffDate;

	Vector<String> _funds = new Vector<String>();

	Vector<String> _allocTypes = new Vector<String>();

	HashMap<String, FundBean> _fundsMap = new HashMap<String, FundBean>();

	ArrayList<UAMTableRow> _tableRows = new ArrayList<UAMTableRow>();

	UAMSendData _sendData = new UAMSendData();

	private JTextPane _topTextPane;
	
	private JTextArea _infoTextPane;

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

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor UAMMainPage
	 */

	public UAMMainPage() {

		super();
		_parent = new ProductWizardApplet();
		initialize();
	}

	/**
	 * Constructor UAMMainPage
	 * 
	 * @param papp
	 * @param lg
	 * @param interlob
	 */

	public UAMMainPage(ProductWizardApplet papp,
			UAMInternalFrame interlob, boolean isPayout,
			PlanTO plan) {

		super();
		_parent = papp;
		_inter = interlob;
		// refactor plan key.
		planCriteria = new PlanCriteriaTO();
		planCriteria.setEnvironment(interlob.getEnvSchema());
		planCriteria.setUserName(papp.getUserId());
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
	 * Method getDeleteFundButton
	 * 
	 * @return
	 */

	private JButton getDeleteFundButton() {

		if (_deleteFundButton == null) {
			try {
				_deleteFundButton = new JButton("Delete Fund");
				_deleteFundButton.setName("DeleteFundButton");
				_deleteFundButton
				        .setToolTipText("Delete selected fund(s) from the table");
				_deleteFundButton.addActionListener(this);
				_deleteFundButton.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _deleteFundButton;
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
	 * Method getMainScroll: get the scroll for the "main" subpanel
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
				                "UAMMainPage_Main.pls.txt"), initMainMap());
				_mainPanel.setName("PanelInScroll");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _mainPanel;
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
				_uamTable.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _tableScroll;
	}

	private void createTable() {
		try {
			UAMTableManager tm = new UAMTableManager(_parent);
			_uamTable = tm.buildTable(buildTableData(), UAM_TBL_NUM_COLS,
			        UAM_TBL_NAME, UAM_TBL_ID);

			_uamTable.getColumnModel().getColumn(0).setPreferredWidth(207);
			_uamTable.getColumnModel().getColumn(1).setPreferredWidth(113);
			_uamTable.getColumnModel().getColumn(2).setPreferredWidth(135);
			_uamTable.getColumnModel().getColumn(3).setPreferredWidth(135);
			_uamTable.getColumnModel().getColumn(4).setPreferredWidth(112);

			_tableScroll.setViewportView(_uamTable);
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
				        .getResource("UAMMainPage_Table.pls.txt"),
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
	private Map<String,Object> initTableMap() {
		Map<String,Object> compMap = new HashMap<String,Object>();
		return compMap;
	}

	/*
	 * Init the PLS map for the "main" subpanel
	 */
	private Map<String,Object> initMainMap() {
		// refactor plan key.
		Map<String,Object> compMap = planClientData.toHashMap("Combo");
		compMap.put("envLabel", getEnvLabel());
		compMap.put("modelCodeCombo", getModelCodeCombo());
		compMap.put("modelNameCombo", getModelNameCombo());
		compMap.put("modelEffDate", getModelDateChooser());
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
		compMap.put("modelCodeCombo", getModelCodeCombo());
		compMap.put("modelNameCombo", getModelNameCombo());
		compMap.put("modelEffDate", getModelDateChooser());

		return compMap;
		*/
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

	private JComboBox getModelCodeCombo() {

		if (_modelCodeCombo == null) {
			try {
				_modelCodeCombo = new JComboBox();
				_modelCodeCombo.setName("MODELS");
				_modelCodeCombo.setEditable(true);
				//_modelCodeCombo.addItemListener(this);
				// set our editor which capitalizes an checks for max length
				_modelCodeCombo.setEditor(new WizComboBoxEditor(true, 6));
				// save the text field of the combo box.
				// we need it so we can tell when the user has typed something
				Component[] comps = _modelCodeCombo.getComponents();
				for (Component comp : comps) {
					if (comp instanceof JTextComponent) {
						_modelCodeComboText = (JTextComponent) comp;
						// add a listener that enables/disables when the user
						// types
						_modelCodeComboText
						        .addCaretListener(new CaretListener() {
							        public void caretUpdate(CaretEvent te) {
								        String model = _modelCodeComboText
								                .getText();
								        if (model != null
								                && model.trim().length() > 0) {
									        JComponentUtil.setEnabled(
									                _modelNameCombo, true);
								        } else {
									        JComponentUtil.setEnabled(
									                _modelNameCombo, false);
								        }
							        }
						        });
					}
				}
				_modelCodeCombo.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _modelCodeCombo;
	}

	private JComboBox getModelNameCombo() {

		if (_modelNameCombo == null) {
			try {
				_modelNameCombo = new JComboBox();
				_modelNameCombo.setName("MODELNAME");
				_modelNameCombo.setEditable(true);
				_modelNameCombo.addItemListener(this);
				// set our editor which capitalizes an checks for max length
			//	_modelNameCombo.setEditor(new WizComboBoxEditor(true, 20));
				// save the text field of the combo box.
				// we need it so we can tell when the user has typed something
				Component[] comps = _modelNameCombo.getComponents();
				for (Component comp : comps) {
					if (comp instanceof JTextComponent) {
						_modelNameComboText = (JTextComponent) comp;
						// add a listener that enables/disables when the user
						// types
						_modelNameComboText
						        .addCaretListener(new CaretListener() {
							        public void caretUpdate(CaretEvent te) {
								        String model = _modelNameComboText
								                .getText();
								        if (model != null
								                && model.trim().length() > 0) {
									        JComponentUtil.setEnabled(
									                _modelDateChooser, true);
									        _uamTable.setEnabled(true);
									        _addFundsButton.setEnabled(true);
									        _deleteFundButton.setEnabled(true);
									        
									        if (_uamTable.getRowCount() < 1){
										        _uamTable.insertAtEnd(trxs,_modelCode);
										  //      _infoTextPane.setText("");
										  //      updateStatus();
										        
									        }
								        } else {
									        JComponentUtil.setEnabled(
									                _modelDateChooser, false);
									        _uamTable.setEnabled(false);
									        _addFundsButton.setEnabled(false);
									        _deleteFundButton.setEnabled(false);
									        if (_uamTable.getRowCount() == 1) {
										        _uamTable.selectAll();
										        _uamTable.deleteRows();
									        }
								        }
							        }
						        });
					}
				}
				_modelNameCombo.setEnabled(false);
			} catch (java.lang.Throwable _ex) {
				handleException(_ex);
			}
		}
		return _modelNameCombo;
	}

	protected JDateChooser getModelDateChooser() {
		if (_modelDateChooser == null) {
			try {
				_modelDateChooser = new JDateChooser(new Date(),DISPLAY_DATE_FORMAT);
				JComponentUtil.setEnabled(_modelDateChooser, false);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _modelDateChooser;
	}
	
	private void updateStatus(){
		
		if (trxs.isEmpty())
			return;
		
		StringBuffer msg = new StringBuffer("Note:");
	        
        boolean isNAExists = trxs.contains("NA");
        boolean isRBExists = trxs.contains("RB");
        boolean isGCExists = trxs.contains("GC");
        
        if (!isNAExists && !isRBExists && !isGCExists)
        	return;
        
        boolean b = false;
        
        msg.append("The Model Code '"+_modelCode+"' already has");
        if (isNAExists){
        	msg.append(" 'NA' ");
        	b = true;
        }
        
        if (isRBExists) {
        	if (b)
        		msg.append("and");
        	msg.append(" 'RB' ");
        	b = true;
        }
        
        if (isGCExists) {
        	if (b)
        		msg.append("and");
        	msg.append(" 'GC' ");
        	b = true;
        }
        
         msg.append("Trx code(s).");
        
        if (trxs.size()<3)
        {
        	b = false;
	        msg.append(" Only");
	        
	        if (!isNAExists){
	        	msg.append(" 'NA' ");
	        	b = true;
	        }
	        
	        if (!isRBExists) {
	        	if (b)
	        		msg.append("and");
	        	msg.append(" 'RB' ");
	        	b = true;
	        }
	        
	        if (!isGCExists) {
	        	if (b)
	        		msg.append("and");
	        	msg.append(" 'GC' ");
	        }
	        
	    	msg.append("can be added.");
        }
       
        //_infoTextPane.setForeground(java.awt.Color.blue);

        _infoTextPane.setText(msg.toString());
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
			getUamScroll();
		} catch (java.lang.Throwable _ex) {
			handleException(_ex);
		}
	}

	/**
	 * @return Returns the outermost scroll.
	 */
	public JScrollPane getUamScroll() {
		if (_uamScroll == null) {
			_uamScroll = new JScrollPane(getUamPanel());
		}
		return _uamScroll;
	}

	/**
	 * @return Returns the outermost panel.
	 */
	public JPanel getUamPanel() {
		if (_uamPanel == null) {
			_uamPanel = PanelBuilderFactory.createPanel(getClass().getResource(
			        "UAMMainPage.pls.txt"), initMap());
		}
		return _uamPanel;
	}

	/*
	 * Init the PLS map for the outermost panel
	 */
	protected Map<String,Object> initMap() {
		Map<String,Object> compMap = new HashMap<String,Object>();

		compMap.put("topTextPane", getTopTextPane());

		compMap.put("helpLinkLbl", getHelpLinkLbl());
		// compMap.put("projNameTextPane", getProjectTextPane());
		compMap.put("projNameCombo", getProjectCombo());

		compMap.put("mainPanel", getMainScroll());
		compMap.put("infoTextPane", getInfoTextPane());
		compMap.put("tablePanel", getTableScroll());

		compMap.put("commandPanel1", getCommandPanel1());
		compMap.put("commandPanel2", getCommandPanel2());

		return compMap;
	}

	private Object getHelpLinkLbl() {
		if (_helpLink == null) {
			try {
				_helpLink = new HyperLinkLabel(" Allocation Model Wizard Help",
				        _parent, ClientConfig.getInstance().getWizardsHelpPathURL()+"AllocationModel.htm");
				_helpLink.setName("HelpLinkLabel");
			} catch (java.lang.Throwable _exc) {
				handleException(_exc);
			}
		}
		return _helpLink;
	}

	private JTextPane getTopTextPane() {
		if (_topTextPane == null) {
			_topTextPane = new JTextPane();
			// WMA TT SPR #249
			_topTextPane
			        .setText(" This Wizard assists in adding Allocation Models. This Wizard corresponds to tables TW64X and TW66X. "
			                + "\n The total allocation percentage of all funds for a transaction (Payment, Asset Rebalance, DCA-Destination) in a model code entry must equal 100%."
			                + "\n The funds to be added are extracted from the Fund Availability Table (T010X).");
			_topTextPane.setEditable(false);
		}
		return _topTextPane;
	}
	
	private JTextArea getInfoTextPane() {
		if (_infoTextPane == null) {
			_infoTextPane = new JTextArea();
			_infoTextPane.setText("");
			_infoTextPane.setEditable(false);
		}
		return _infoTextPane;
	}

	/*
	 * private JTextPane getProjectTextPane() { if (_projectTextPane == null) {
	 * _projectTextPane = new JTextPane(); _projectTextPane.setText("Select the
	 * Project Name or Enter a new Project Name ");
	 * _projectTextPane.setEditable(false); } return _projectTextPane; }
	 */
	/*
	 * Init the left-hand buttons panel
	 */
	protected JPanel getCommandPanel1() {

		if (_commandPanel1 == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("addFundButton", getAddFundsButton());
				compMap.put("deleteFundButton", getDeleteFundButton());

				_commandPanel1 = PanelBuilderFactory.createPanel(getClass()
				        .getResource("UAMMainPage_Commands.pls.txt"), compMap);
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
				Map<String,Object> compMap = new HashMap<String,Object>();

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
			_uamTable.insertAtEnd(trxs,_modelCode);
		}

		// delete a fund from the table
		if (ae.getSource().equals(_deleteFundButton)) {
			if (_uamTable.getSelectedRowCount() == 0) {
				errorMessage("Please select a row.");
			} else {
				_uamTable.deleteRows();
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
		if (_uamTable != null) {
			_uamTable.getCscModel().cleanup();
			_uamTable = null;
		}
		createTable();
		_uamTable.setEnabled(false);
		_addFundsButton.setEnabled(false);
		_deleteFundButton.setEnabled(false);
	}

	/*
	 * Build data structs for an empty table
	 */
	private Object[] buildTableData() {
		Object[] tableData = new Object[2];

		Vector<String> dummyFundNumbers = new Vector<String>();
		dummyFundNumbers.add("1");

		Vector<String> dcaAllocTypes = new Vector<String>();
		dcaAllocTypes.add("D");

		HashMap<String, Serializable> metaData = new HashMap<String, Serializable>();
		if (_funds.size() > 0)
			metaData.put("fundNumbers", _funds);
		else
			metaData.put("fundNumbers", dummyFundNumbers);
		if (_allocTypes.size() > 0)
			metaData.put("dcaAllocTypes", _allocTypes);
		else
			metaData.put("dcaAllocTypes", dcaAllocTypes);
		metaData.put("helpURL", helpURL);

		tableData[0] = metaData;

		Vector data = new Vector();
		/*
		 * Vector row; row = new Vector(); if ( _funds.size() > 0 ) row.add(
		 * _funds.get(0) ); // Fund Number else row.add("1"); // Fund Number
		 * row.add("0"); // Payment % row.add("0"); // Asset Rebalance %
		 * row.add("0"); // Dollar Cost Averaging % if ( _allocTypes.size() > 0 )
		 * row.add( _allocTypes.get(0) ); // DCA Allocation Type else
		 * row.add("D"); // DCA Allocation Type data.add(row);
		 */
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
		resetComboBox(MODEL);
		resetComboBox(MODEL_NAME);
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
				// bypass client id and asset account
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
				resetComboBox(MODEL);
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

					getModels();
					_modelCodeCombo.setEnabled(true);
					getFunds();
					getAllocTypes();
					resetTable();
				}
			} else if (e.getSource().equals(_modelCodeCombo)) {
				resetComboBox(MODEL_NAME);
				String model = (String) (_modelCodeCombo.getSelectedItem());
				if (model != null) {
					model = model.trim();
					if (model.length() > 0) {
						_modelCode = model.toUpperCase();
						getModelNames();
						_modelNameCombo.setEnabled(true);
					}
				}
			} else if (e.getSource().equals(_modelNameCombo)) {
				String nameAndTrx = (String) (_modelNameCombo.getSelectedItem());
				if (nameAndTrx != null) {
					String[] tokens = nameAndTrx.split("-");
					String name = tokens[0].trim();
					if (name.length() > 0) {
						_modelName = name.toUpperCase();
						JComponentUtil.setEnabled(_modelDateChooser, true);
						_uamTable.setEnabled(true);
						_addFundsButton.setEnabled(true);
						_deleteFundButton.setEnabled(true);
						if (_uamTable.getRowCount() < 1)
							_uamTable.insertAtEnd(trxs,_modelCode);
					} else {
						_uamTable.setEnabled(false);
						_addFundsButton.setEnabled(false);
						_deleteFundButton.setEnabled(false);
						if (_uamTable.getRowCount() == 1) {
							_uamTable.selectAll();
							_uamTable.deleteRows();
						}
					}
				}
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
//		if (_parent.getUser().isPermitted(_inter.getEnvSchema(),
//		        compName.trim(), "W66", PolicyConstants.UPDATE))
//			return true;
//
//		return false;
//		//		
//		// int auth = _parent.getUser().getAuthority(_inter.getEnvSchema(),
//		// compName.trim(), "W66");
//		//		
//		// if ((auth == 0) || (auth == 1)) {
//		// return false;
//		// }
//		// return true;
//	}

	private boolean parseResults(String res) {
		if (res.length() == 0) {
			return true; // error
		}

		ArrayList<String> msgs = new ArrayList<String>();

		StringTokenizer st = new StringTokenizer(res, Constants.SEOL);
		while (st.hasMoreTokens()) {
			msgs.add(st.nextToken());
		}
		for (int i = 0; i < msgs.size(); i++) {
			String line = msgs.get(i);
			String message = line.substring(line.indexOf(Constants.STILDE) + 1);
			if (!message.startsWith("Success")) {
				return true; // error
			}
		}
		return false; // no error
	}

	public void finish() {
		convertRows();
		if (!isValidInput()) {
			return;
		}

		// set the plan key sendData members
		_sendData.setPlanCriteria(planCriteria);

		// set the TW64X key sendData members
		_sendData.setModelCode(_modelCode);
		_sendData.setModelName(_modelName);
		_sendData.setModelEffDate(getModelDate());

		// convert table rows to sendData
		_sendData.clearPayments();
		_sendData.clearAssets();
		_sendData.clearDcas();

		Iterator<UAMTableRow> it = _tableRows.iterator();
		while (it.hasNext()) {
			UAMTableRow row = it.next();
			if (row.getPaymentPercent() > 0.0) {
				FundAllocation fa = new FundAllocation();
				fa.setFundNumber(row.getFund());
				fa.setAllocType("D");
				fa.setAllocPct(Double.toString(row.getPaymentPercent()));
				_sendData.addPaymentFund(fa);
			}
			if (row.getAssetRebalancePercent() > 0.0) {
				FundAllocation fa = new FundAllocation();
				fa.setFundNumber(row.getFund());
				fa.setAllocType("B");
				fa.setAllocPct(Double.toString(row.getAssetRebalancePercent()));
				_sendData.addAssetFund(fa);
			}
			if (row.getDcaPercent() > 0.0) {
				FundAllocation fa = new FundAllocation();
				fa.setFundNumber(row.getFund());
				fa.setAllocType(row.getDcaType());
				fa.setAllocPct(Double.toString(row.getDcaPercent()));
				_sendData.addDcaFund(fa);
			}
		}

		sendData(_sendData.toStream());

		// exit the wizard
		_inter.dispose();
		_inter = null;
	}

	/*
	 * Change table data into objects we can manipulate
	 */
	private void convertRows() {
		CscTableModel model = (CscTableModel) _uamTable.getModel();

		_tableRows.clear();
		int numRows = model.getRowCount();
		for (int i = 0; i < numRows; i++) {
			Row modelRow = model.getRow(i);

			// fund in table as "<num>-<name>"
			String numAndName = ((CscString) modelRow.getColumn(0)).getValue();
			if (!numAndName.equals(PROMPT_FUND)) {
				UAMTableRow row = new UAMTableRow();
				String[] tokens = numAndName.split("-");
				row.setFund(tokens[0]);

				row.setPaymentPercent(((CscDouble) modelRow.getColumn(1))
				        .getValue());
				row
				        .setAssetRebalancePercent(((CscDouble) modelRow
				                .getColumn(2)).getValue());
				row.setDcaPercent(((CscDouble) modelRow.getColumn(3))
				        .getValue());

				// dca type in table as "<type>-<name>"
				String typeAndName = ((CscString) modelRow.getColumn(4))
				        .getValue();
				tokens = typeAndName.split("-");
				row.setDcaType(tokens[0]);

				_tableRows.add(row);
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

		WizardController wc = new WizardController(_parent);
		String result = wc.sendData("TW66X", planCriteria, data);
		//String result = wc.sendData(schema, company, "TW66X", data, getProjectName());

		String res = result.toString().trim();
		boolean isError = parseResults(res);
		res = res.replace('~', ' ');
		if (!isError) {
			CscModalDialog.showInfo("Data saved to WIP successfully.", WIZARD_NAME);
		} else {
			errorMessage("Error while saving to WIP.\n" + res);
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

		HashSet<String> funds = new HashSet<String>();

		// check that all percentages add up to 100%
		double paymentPercent = 0.0;
		double assetPercent = 0.0;
		double dcaPercentS = 0.0;
		double dcaPercentD = 0.0;
		int numDcaTypeS = 0;

		Date now = new Date();
		Date modelDate = getModelDateChooser().getDate();
		SimpleDateFormat sdf = new SimpleDateFormat(Constants.DB_DATE_FORMAT);

		int dcaSrcTypeCount = 0;
		int dcaDestTypeCount = 0;
		
		Iterator<UAMTableRow> it = _tableRows.iterator();
		while (it.hasNext()) {
			UAMTableRow row = it.next();

			// check for duplicate funds
			String fund = row.getFund();
			if (funds.contains(fund)) {
				errorMessage("Each fund may appear only once in the table.  Fund "
				        + fund + " appears more than once.");
				return false;
			}
			funds.add(fund);

			// check that eff date of fund <= eff date of model
			Date fundDate = null;
			try {
				FundBean fb = _fundsMap.get(fund);
				fundDate = sdf.parse(fb.getEffDate());
			} catch (Exception e) {
				handleException(e);
			}
			if (fundDate.compareTo(modelDate) > 0
			        && fundDate.compareTo(now) > 0) {
				errorMessage("Fund "
				        + fund
				        + " has an effective date after the model effective date.");
				return false;
			}

			paymentPercent += row.getPaymentPercent();
			assetPercent += row.getAssetRebalancePercent();
			
			String dcaAllocType = row.getDcaType().substring(0, 1);
			if (dcaAllocType.equals("S")) {
				dcaSrcTypeCount++;
				dcaPercentS += row.getDcaPercent();
				if (row.getDcaPercent() > 0.0)
					numDcaTypeS++;
			}
			if (dcaAllocType.equals("D")){
				dcaDestTypeCount++;
				dcaPercentD += row.getDcaPercent();
			}
		}

		if (paymentPercent > 0.0 && paymentPercent != 100.0) {
			errorMessage("Total Payment percentage is " + paymentPercent
			        + "%. The total must be 100%.");
			return false;
		}

		if (assetPercent > 0.0 && assetPercent != 100.0) {
			errorMessage("Total Asset Rebalance percentage is " + assetPercent
			        + "%. The total must be 100%.");
			return false;
		}

		if (dcaPercentD > 0.0 && dcaPercentD != 100.0) {
			errorMessage("Total Dollar Cost Averaging (type D) percentage is "
			        + dcaPercentD + "%. The total must be 100%.");
			return false;
		}
		
		if (dcaPercentD>0.0 && ( dcaDestTypeCount<1 || dcaSrcTypeCount!=1 )){
			errorMessage("Dollar Cost Averaging should have one source allocation type and atleast one destination allocation type.");
			return false;
		}

		if (numDcaTypeS > 1) {
			errorMessage("There must be at most one source fund for Dollar Cost Averaging (Type S). ");
			return false;
		}

		if (paymentPercent == 0.0 && assetPercent == 0.0 && dcaPercentS == 0.0
		        && dcaPercentD == 0.0) {
			errorMessage("You must specify at least one fund allocation.");
			return false;
		}

		return true;
	}

	/**
	 * Method showDoc
	 * 
	 * @param urlAtt
	 */

	public void showDoc(String urlAtt) {
		// WMABASEIXI-3860 - call showHelpDocument
		_parent.showHelpDocument(helpURL + urlAtt.trim());
	}

	private String getFieldData(String field) {
		return getFieldData(field, null);
	}
	
	private String getFieldData(String field, HashMap<String, String> parameters) {
		WizardController wc = new WizardController(_parent);
		String response = wc.getFieldData("TW66X", field, planCriteria, parameters);
		if ( response.endsWith("\n") )
			response = response.substring(0, response.length()-1);
		return response;
	}

	/*
	 * @deprecated use getFieldData(String, HashMap)
	 */
	/*
	public String getData(String field, String params) {

		String schema = _inter.getEnvSchema();
	//	String company = _inter.getActiveCompany();
		WizardController wc = new WizardController(_parent);
		String response = wc.getFieldData(schema, _company, "TW66X", field,
		        params);
		// remove trailing newline
		if (response.endsWith("\n"))
			response = response.substring(0, response.length() - 1);

		return response;
	}
	*/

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
		Map<String, String> companies = ms.getMap();
		Set entries = companies.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String ccode = (String) entry.getKey();
			//if (isAuthorized(ccode)) {
				NVPair nv = new NVPair(ccode + "-" + entry.getValue(), ccode);
				planClientData.getCompanyCodesCombo().addItem(nv);
				if (userPlanCriteria != null && ccode.equals(userPlanCriteria.getCompanyCode()) )
					selection = nv;
			//}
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
		Map<String, String> products = ms.getMap();
		Set entries = products.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			// allow only Annuity products
			if (code.startsWith("A")) {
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
		Map<String, String> plans = ms.getMap();
		Set entries = plans.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
			NVPair nv = new NVPair(code + "-" + entry.getValue(), code);
			planClientData.getPlanCodesCombo().addItem(nv);
			if ( userPlanCriteria != null && code.equals(userPlanCriteria.getPlanCode()) )
				selection = nv;
		}

		if (selection != null) {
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
		Map<String, String> states = ms.getMap();
		Set entries = states.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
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
		Map<String, String> lobs = ms.getMap();
		Set entries = lobs.entrySet();
		Iterator it = entries.iterator();
		NVPair selection = null;
		while (it.hasNext()) {
			Map.Entry entry = (Map.Entry) it.next();
			String code = (String) entry.getKey();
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
	 * get data for the model code combo
	 */
	private String getModels() {
		String response = getFieldData(WizardConstants.MODEL_FIELD);
		/*
		MapStream msparms = new MapStream();
		msparms.put(PlanCriteriaTO.PLAN_TYPE_KEY, planCriteria.getPlanType());
		msparms.put(PlanCriteriaTO.COMPANY_CODE_KEY, planCriteria.getCompanyCode());
		msparms.put(PlanCriteriaTO.PRODUCT_CODE_KEY, planCriteria.getProductCode());
		msparms.put(PlanCriteriaTO.PLAN_CODE_KEY, planCriteria.getPlanCode());
		msparms.put(PlanCriteriaTO.ISSUE_STATE_KEY, planCriteria.getIssueState());
		msparms.put(PlanCriteriaTO.LINE_OF_BUSINESS_KEY, planCriteria.getLineOfBusiness());
		msparms.put(PlanCriteriaTO.EFFECTIVE_DATE_KEY, planCriteria.getEffectiveDate());
		String response = getData(WizardConstants.MODEL_FIELD, msparms.toStream());
		*/
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		ListStream ls = new ListStream();
		ls.fromStream(response);
		List dates = ls.getList();
		Iterator it = dates.iterator();
		while (it.hasNext()) {
			_modelCodeCombo.addItem((it.next()));
		}
		_modelCodeCombo.setSelectedIndex(-1);
		_modelCodeCombo.addItemListener(this);
		return SUCCESS;
	}

	/*
	 * get data for the model name combo
	 */
	private ArrayList<String> trxs = new ArrayList<String>();
	private String getModelNames() {
		HashMap<String, String> parameters = new HashMap<String, String>();
		parameters.put(WizardConstants.MODEL_FIELD, _modelCode);
		String response = getFieldData(WizardConstants.MODELNAME_FIELD, parameters);
		/*
		MapStream msparms = new MapStream();
		msparms.put(WizardConstants.MODEL_FIELD, _modelCode);
		String response = getData(WizardConstants.MODELNAME_FIELD, msparms.toStream());
		*/
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		
				
		ListStream ls = new ListStream();
		ls.fromStream(response);
		List names = ls.getList();
		Iterator it = names.iterator();
		
		trxs.clear();
		ArrayList<String> dupCheck = new ArrayList<String>();
		while (it.hasNext()) {
			
			String nameAndTrx = (String) it.next();
			String[] temp = null;
			
			if (nameAndTrx.indexOf("-")!=-1){
				temp = nameAndTrx.split("-");
				trxs.add(temp[1].trim());
			}
			
			if (temp!=null){
				
				if (!dupCheck.contains(temp[0].trim())){
					_modelNameCombo.addItem(temp[0].trim());
					dupCheck.add(temp[0].trim());
				}
			}else{
				_modelNameCombo.addItem(nameAndTrx);
			}
		}
		_modelNameCombo.setSelectedIndex(-1);
	    _infoTextPane.setText("");
		updateStatus();
		if (trxs.size()==3)
			_finishButton.setEnabled(false);
		return SUCCESS;
	}

	/*
	 * get data for the funds combo in the table
	 */
	private String getFunds()
	{
		String response = getFieldData(WizardConstants.ACTIVEFUND_FIELD);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		FundStream fs = new FundStream();
		fs.fromStream(response);
		List<FundBean> funds = fs.getFunds();
		Iterator<FundBean> it = funds.iterator();

		_funds.removeAllElements();
		_funds.add(PROMPT_FUND);
		Vector<String> tmpFunds = new Vector<String>();

		while (it.hasNext()) {
			FundBean fund =  it.next();
			tmpFunds.add(fund.getNumber() + "-" + fund.getName());
			_fundsMap.put(fund.getNumber(), fund);
		}

		Collections.sort(tmpFunds, new FundStringComparator());
		_funds.addAll(tmpFunds);

		return SUCCESS;
	}

	class FundStringComparator implements java.util.Comparator<String> {
		public int compare(String o1, String o2) {
			String s1 =  o1;
			String s2 =  o2;
			String[] s1a = s1.split("-");
			String[] s2a = s2.split("-");
			return Integer.parseInt(s1a[0]) - Integer.parseInt(s2a[0]);
		}
	}

	/*
	 * get data for the dca alloc type combo in the table
	 */
	private String getAllocTypes()
	{
		String response = getFieldData(WizardConstants.ALLOCTYPE_FIELD);
		if (response.startsWith(WizardConstants.ERROR))
			return response;

		MapStream ms = new MapStream();
		ms.fromStream(response);
		Map<String, String> typesMap = ms.getMap();
		Set types = typesMap.entrySet();
		Iterator it = types.iterator();
		_allocTypes.removeAllElements();
		while (it.hasNext()) {
			Map.Entry type = (Map.Entry) it.next();
			String key = (String) type.getKey();
			// Don't allow "Both"
			if (!key.equals("B"))
				_allocTypes.add(key + "-" + (String) type.getValue());
		}

		return SUCCESS;
	}

	protected String getModelDate() {
		Date dt = getModelDateChooser().getDate();
		SimpleDateFormat fmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
		String sdate = fmt.format(dt);
		return sdate;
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
			case MODEL:
				_modelCode = null;
				_modelCodeCombo.removeAllItems();
				_modelCodeCombo.setEnabled(false);
				break;
			case MODEL_NAME:
				_modelName = null;
				_modelNameCombo.removeAllItems();
				_modelNameCombo.setEnabled(false);
				_infoTextPane.setText("");
				_finishButton.setEnabled(true);
				break;
		}
	}
	
	public JComboBox getCompanyCombo() {
		return planClientData.getCompanyCodesCombo();
	}
}