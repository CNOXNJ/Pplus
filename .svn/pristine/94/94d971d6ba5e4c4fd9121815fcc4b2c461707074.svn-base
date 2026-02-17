/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.Vector;
import java.util.Date;
import java.util.Calendar;

import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JTextPane;
import javax.swing.ListModel;
import javax.swing.SwingUtilities;

import org.apache.commons.logging.Log;

import com.toedter.calendar.JDateChooser;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.util.ListChooser;
import com.csc.fsg.life.pw.client.util.WizardCustomDocumentUpd;
import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: T0091, ENH961, CCCV-E501, CCCV-E814, WMABASEIXI-3860, WMABASEIXI-4569 */
// CCCV-E501 - remove checking of productSystem
// CCCV-E814 - use dispose to close frame

/**
 * Class IntRateUpdate
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class IntRateUpdate {

	
	private JPanel _intRateSDPanel = null;
	
	public static final String DISPLAY_DATE_FORMAT = "MM-dd-yyyy";

	private JScrollPane _intRateScroll = null;

	private JPanel _intRatePanel = null;

	private JScrollPane _intRateMainScroll = null;

	private JPanel _intRateMainPanel = null;

	private HyperLinkLabel _intRatelblProcessingCompany = null;

	private JComboBox _intRatechoPlanCrt1 = null;

	private HyperLinkLabel _intRatelblProducts = null;

	private JComboBox _intRatechoPlanCrt2 = null;

	private JRadioButton _intRaterdoPlanCrt1 = null;

	private HyperLinkLabel _intRatelblPlans = null;

	private ListChooser _intRatepnlPlanCrt11 = null;

	private JButton _intRatebtnViewFunds1 = null;

	private JRadioButton _intRaterdoPlanCrt2 = null;

	private HyperLinkLabel _intRatelbllssueState = null;

	private ListChooser _intRatepnlPlanCrt12 = null;

	private JButton _intRatebtnViewFunds2 = null;

	private ButtonGroup rdoButtonGroupPlan = null;

	private HyperLinkLabel _intRatelblFunds = null;

	private ListChooser _intRatepnlFundCrt1 = null;

	private JButton _intRatebtnSelectRates = null;

	private HyperLinkLabel _intRatelblIssueStates = null;

	private ListChooser _intRatepnlRateCrt11 = null;

	private JButton _intRatebtnSelectDates = null;

	private JRadioButton _intRaterdoIntRate = null;

	private HyperLinkLabel _intRatelblIntRateEffective = null;

	private JPanel _intRatepnlDateSelection2 = null;

	private JRadioButton _intRaterdoRecPer = null;

	private HyperLinkLabel _intRatelblRctPeriod = null;

	private JPanel _intRatepnlDateSelection3 = null;

	private JDateChooser _intRateEffDateFrom = null;

	private JDateChooser _intRateEffDateTo = null;

	private JDateChooser _recPerStartDateFrom = null;

	private JDateChooser _recPerStartDateTo = null;

	private JCheckBox _intRatechkDateSelection = null;

	private ButtonGroup rdoButtonGroupDate = null;

	private HyperLinkLabel _intRatelblEffectiveDate = null;

	private JDateChooser _renewalEffDateChooser = null;

	private ListChooser _SDIList = null;

	private HyperLinkLabel _intRatelblInterestRate = null;

	private JTextField _intRatetxtRenewalRate = null;

	private HyperLinkLabel _intRatelblInterestRate1 = null;

	private JTextField _intRatetxtInitialRate = null;

	private JButton _intRatebtnReset = null;

	private JButton _intRatebtnCancel = null;

	private JButton _intRatebtnFinish = null;

	private JTextPane _intRateTopTextPane = null;

	private IntRateInternalFrame inter = null;

	private ProductWizardApplet pApplet = null;

	private int intDateFill = 0;

	public boolean isReset = true;

	private boolean StaticServerDataStream = false;

	public DefaultListModel BlankListModel;

//	private static final String Dash = "~";

	private String ErrorField = " Company Code ";

	private String[][] HelpURLArray;

	private JTextPane _intRateBottomTextPane;

	private JTextPane _intRateFundTextPane;

	private JTextPane _intRateIssStTextPane;

	private JTextPane _intRateDateSelectTextPane;

	private JTextPane _intRateRctPeriodTextPane;

	private JTextPane _intRateIREffectiveTextPane;

	private JTextPane _intRateMostRecentTextPane;

	private JTextPane _intRateRenewalTextPane;

	private JTextPane _intRatePlanTextPane;

	private JScrollPane _intRateOuterScroll;

	private JPanel _intRateOuterPanel;

	private static Log _log = PWClientLogManager.getLog();
	
	/**
	 * Constructor IntRateUpdate
	 *
	 * @param papp
	 * @param lg
	 * @param interlob
	 */

	public IntRateUpdate(ProductWizardApplet papp, IntRateInternalFrame interlob) {

		super();
		pApplet = papp;
		inter = interlob;
		initialize();
	}

	/**
	 * Method CheckDateGreaterThan
	 *
	 * @return
	 */

	public boolean CheckDateGreaterThan() {

		Date intRateFrom = getIntRateEffDateFrom().getDate();
		Date intRateTo = getIntRateEffDateTo().getDate();
		Date recPerFrom = getRecPerStartDateFrom().getDate();
		Date recPerTo = getRecPerStartDateTo().getDate();

		if (intRateFrom.after(intRateTo)) {
			CscModalDialog.showInfo("Interest Rate Effective From Date must be less than Through Date",
			                "Int Rate Update Wizard");
			return false;
		}

		if (recPerFrom.after(recPerTo)) {
			CscModalDialog.showInfo("Receipt Period Start From Date must be less than Through Date",
			                "Int Rate Update Wizard");
			return false;
		}

		return true;

	} // m-CheckDate

	private void doStartUp() {

		rdoButtonGroupPlan = new ButtonGroup();
		rdoButtonGroupDate = new ButtonGroup();
		BlankListModel = new DefaultListModel();
	}

	private JButton getbtnCancel() {

		if (_intRatebtnCancel == null) {
			try {
				_intRatebtnCancel = new JButton("Cancel");
				_intRatebtnCancel.setName("btnCancel");
				_intRatebtnCancel.setActionCommand("btnCancel");
				_intRatebtnCancel.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatebtnCancel;
	}

	private JButton getbtnFinish() {

		if (_intRatebtnFinish == null) {
			try {
				_intRatebtnFinish = new JButton("Finish");
				_intRatebtnFinish.setName("btnFinish");
				_intRatebtnFinish.setActionCommand("btnFinish");
				_intRatebtnFinish.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatebtnFinish;
	}

	private JButton getbtnReset() {

		if (_intRatebtnReset == null) {
			try {
				_intRatebtnReset = new JButton("Reset");
				_intRatebtnReset.setName("btnReset");
				_intRatebtnReset.setActionCommand("btnReset");
				_intRatebtnReset.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatebtnReset;
	}

	private JButton getbtnSelectDates() {

		if (_intRatebtnSelectDates == null) {
			try {
				_intRatebtnSelectDates = new JButton("Select Dates");
				_intRatebtnSelectDates.setName("btnSelectDates");
				_intRatebtnSelectDates.setActionCommand("btnSelectDates");
				_intRatebtnSelectDates.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatebtnSelectDates;
	}

	private JButton getbtnSelectRates() {

		if (_intRatebtnSelectRates == null) {
			try {
				_intRatebtnSelectRates = new JButton("Select Rates");
				_intRatebtnSelectRates.setName("btnSelectRates");
				_intRatebtnSelectRates.setActionCommand("btnSelectRates");
				_intRatebtnSelectRates.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatebtnSelectRates;
	}

	private JButton getbtnViewFunds1() {

		if (_intRatebtnViewFunds1 == null) {
			try {
				_intRatebtnViewFunds1 = new JButton("View Funds");
				_intRatebtnViewFunds1.setName("btnViewFunds1");
				_intRatebtnViewFunds1.setActionCommand("btnViewFunds1");
				_intRatebtnViewFunds1.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatebtnViewFunds1;
	}

	private JButton getbtnViewFunds2() {

		if (_intRatebtnViewFunds2 == null) {
			try {
				_intRatebtnViewFunds2 = new JButton("View Funds");
				_intRatebtnViewFunds2.setName("btnViewFunds2");
				_intRatebtnViewFunds2.setActionCommand("btnViewFunds2");
				_intRatebtnViewFunds2.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatebtnViewFunds2;
	}

	private JCheckBox getchkDateSelection() {

		if (_intRatechkDateSelection == null) {
			try {
				_intRatechkDateSelection = new JCheckBox("Most Recent");
				_intRatechkDateSelection.setName("chkDateSelection");
				_intRatechkDateSelection.setEnabled(false);
				_intRatechkDateSelection.setActionCommand("chkDateSelection");
				_intRatechkDateSelection.addActionListener(new chkBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatechkDateSelection;
	}

	private JDateChooser getIntRateEffDateFrom() {
		if (_intRateEffDateFrom == null) {
			try {
				_intRateEffDateFrom = new JDateChooser(new Date(),DISPLAY_DATE_FORMAT);
				        
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _intRateEffDateFrom;
	}

	private JDateChooser getIntRateEffDateTo() {
		if (_intRateEffDateTo == null) {
			try {
				_intRateEffDateTo = new JDateChooser(new Date(),DISPLAY_DATE_FORMAT);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _intRateEffDateTo;
	}

	private JDateChooser getRecPerStartDateFrom() {
		if (_recPerStartDateFrom == null) {
			try {
				_recPerStartDateFrom = new JDateChooser(new Date(),DISPLAY_DATE_FORMAT);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _recPerStartDateFrom;
	}

	private JDateChooser getRecPerStartDateTo() {
		if (_recPerStartDateTo == null) {
			try {
				_recPerStartDateTo = new JDateChooser(new Date(),DISPLAY_DATE_FORMAT);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _recPerStartDateTo;
	}

	/**
	 * Method getchoPlanCrt1
	 *
	 * @return
	 */

	public JComboBox getchoPlanCrt1() {

		if (_intRatechoPlanCrt1 == null) {
			try {
				_intRatechoPlanCrt1 = new JComboBox();
				_intRatechoPlanCrt1.setName("choPlanCrt1");
				_intRatechoPlanCrt1.setActionCommand("choPlanCrt1");
				_intRatechoPlanCrt1.addItem("No data from database");
				_intRatechoPlanCrt1.addItemListener(new choItemHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatechoPlanCrt1;
	}

	/**
	 * Method getchoPlanCrt2
	 *
	 * @return
	 */

	public JComboBox getchoPlanCrt2() {

		if (_intRatechoPlanCrt2 == null) {
			try {
				_intRatechoPlanCrt2 = new JComboBox();
				_intRatechoPlanCrt2.setName("choPlanCrt2");
				_intRatechoPlanCrt2.setActionCommand("choPlanCrt2");
				_intRatechoPlanCrt2.addItemListener(new choItemHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatechoPlanCrt2;
	}

	private JDateChooser getRenewalEffDateChooser() {
		if (_renewalEffDateChooser == null) {
			try {
				_renewalEffDateChooser = new JDateChooser(new Date(),DISPLAY_DATE_FORMAT);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _renewalEffDateChooser;
	}

	/**
	 * Method getData
	 *
	 * @param Field
	 * @param params
	 * @return
	 */

	public String getData(String field, String params) {

		String schema = inter.getEnvSchema();
		String company = inter.getActiveCompany();
		WizardController wc = new WizardController(pApplet);
		String results = wc.getFieldData(schema, company, "T025X", field,
		        params);
		parseData(results.toString(), field);
		return results.toString();
	}

	private HyperLinkLabel getlblEffectiveDate() {

		if (_intRatelblEffectiveDate == null) {
			try {
				_intRatelblEffectiveDate = new HyperLinkLabel(
				        "Renewal Effective Date", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T025X.htm#INT_RT_EFF_DT");
				_intRatelblEffectiveDate.setName("INT_RT_EFF_DT_025");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblEffectiveDate;
	}

	private HyperLinkLabel getlblFunds() {

		if (_intRatelblFunds == null) {
			try {
				_intRatelblFunds = new HyperLinkLabel("Fund(s)", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T024X.htm#FUND_NUMBER");
				_intRatelblFunds.setName("FUND_NUMBER_010");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblFunds;
	}

	private HyperLinkLabel getlblInterestRate() {

		if (_intRatelblInterestRate == null) {
			try {
				_intRatelblInterestRate = new HyperLinkLabel(
				        "Renewal Interest Rate", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T025X.htm#INTEREST_RATE");
				_intRatelblInterestRate.setName("INTEREST_RATE_025");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblInterestRate;
	}

	private HyperLinkLabel getlblInterestRate1() {

		if (_intRatelblInterestRate1 == null) {
			try {
				_intRatelblInterestRate1 = new HyperLinkLabel(
				        "Initial Interest Rate", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T025X.htm#INTEREST_RATE");
				_intRatelblInterestRate1.setName("INTEREST_RATE_025");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblInterestRate1;
	}

	private HyperLinkLabel getlblIntRateEffective() {

		if (_intRatelblIntRateEffective == null) {
			try {
				_intRatelblIntRateEffective = new HyperLinkLabel(
				        "Interest Rate Effective Date(s)", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T025X.htm#INT_RT_EFF_DT");
				_intRatelblIntRateEffective.setName("INT_RT_EFF_DT_025");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblIntRateEffective;
	}

	private HyperLinkLabel getlblIssueStates() {

		if (_intRatelblIssueStates == null) {
			try {
				_intRatelblIssueStates = new HyperLinkLabel("Issue State(s)",
				        pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T025X.htm#ISSUE_STATE");
				_intRatelblIssueStates.setName("ISSUE_STATE_025");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblIssueStates;
	}

	private HyperLinkLabel getlbllssueState() {

		if (_intRatelbllssueState == null) {
			try {
				_intRatelbllssueState = new HyperLinkLabel(
				        "Issue State Plan Variations", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T025X.htm#ISSUE_STATE");
				_intRatelbllssueState.setName("ISSUE_STATE");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelbllssueState;
	}

	private HyperLinkLabel getlblPlans() {

		if (_intRatelblPlans == null) {
			try {
				_intRatelblPlans = new HyperLinkLabel("Plan(s)", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T000X.htm#PLAN_CODE");
				_intRatelblPlans.setName("PLAN_CODE");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblPlans;
	}

	private HyperLinkLabel getlblProcessingCompany() {

		if (_intRatelblProcessingCompany == null) {
			try {
				_intRatelblProcessingCompany = new HyperLinkLabel(
				        "Processing Company", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T025X.htm#COMPANY_CODE");
				_intRatelblProcessingCompany.setName("COMPANY_CODE");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblProcessingCompany;
	}

	private HyperLinkLabel getlblProducts() {

		if (_intRatelblProducts == null) {
			try {
				_intRatelblProducts = new HyperLinkLabel("Product(s)", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T025X.htm#PRODUCT_PREFIX");
				_intRatelblProducts.setName("PRODUCT_CODE");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblProducts;
	}

	private HyperLinkLabel getlblRctPeriod() {

		if (_intRatelblRctPeriod == null) {
			try {
				_intRatelblRctPeriod = new HyperLinkLabel(
				        "Receipt Period Start Date", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T025X.htm#RCPT_PERD_STRT_DT");
				_intRatelblRctPeriod.setName("RCPT_PERD_STRT_DT_025");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatelblRctPeriod;
	}

	private JPanel getpnlDateSelection2() {

		if (_intRatepnlDateSelection2 == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("fromDate", getIntRateEffDateFrom());
				compMap.put("toDate", getIntRateEffDateTo());

				_intRatepnlDateSelection2 = PanelBuilderFactory.createPanel(
				        getClass().getResource("IntRateUpdate_Dates.pls.txt"),
				        compMap);
				_intRatepnlDateSelection2.setName("pnlDateSelection2");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatepnlDateSelection2;
	}

	private JPanel getpnlDateSelection3() {

		if (_intRatepnlDateSelection3 == null) {
			try {

				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("fromDate", getRecPerStartDateFrom());
				compMap.put("toDate", getRecPerStartDateTo());

				_intRatepnlDateSelection3 = PanelBuilderFactory.createPanel(
				        getClass().getResource("IntRateUpdate_Dates.pls.txt"),
				        compMap);
				_intRatepnlDateSelection3.setName("pnlDateSelection3");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatepnlDateSelection3;
	}

	private ListChooser getpnlFundCrt1() {

		if (_intRatepnlFundCrt1 == null) {
			try {
				_intRatepnlFundCrt1 = new ListChooser(500, 200);
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatepnlFundCrt1;
	}

	private JPanel getOuterPanel() {

		if (_intRateOuterPanel == null) {
			try {
				HashMap<String, Object> compMap = new HashMap<String, Object>();
				compMap.put("bottomTextPane", getBottomTextPane());
				compMap.put("mainPanel", getMainPanel());
				compMap.put("topTextPane", getTopTextPane());

				_intRateOuterPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("IntRateUpdate_Outer.pls.txt"), compMap);
				_intRateOuterPanel.setName("pnlPanelInScroll");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRateOuterPanel;
	}

	private JPanel getMainPanel() {

		if (_intRateMainPanel == null) {
			try {
				_intRateMainPanel = PanelBuilderFactory
				        .createPanelWithEmptyBorder(getClass().getResource(
				                "IntRateUpdate_Main.pls.txt"), initMap());
				_intRateMainPanel.setName("pnlPanelInScroll");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRateMainPanel;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("pcCompanyLbl", getlblProcessingCompany());
		compMap.put("pcCompanyCombo", getchoPlanCrt1());
		compMap.put("pcProductLbl", getlblProducts());
		compMap.put("pcProductCombo", getchoPlanCrt2());

		compMap.put("pcPlanTextPane", getPlanTextPane());
		compMap.put("pcPlanRadio", getrdoPlanCrt1());
		compMap.put("pcPlanLbl", getlblPlans());
		compMap.put("pcPlanList", getpnlPlanCrt11().getMainPanel());
		compMap.put("pcPlanButton", getbtnViewFunds1());
		rdoButtonGroupPlan.add(getrdoPlanCrt1());

		compMap.put("pcIssStRadio", getrdoPlanCrt2());
		compMap.put("pcIssStLbl", getlbllssueState());
		compMap.put("pcIssStList", getpnlPlanCrt12().getMainPanel());
		compMap.put("pcIssStButton", getbtnViewFunds2());
		rdoButtonGroupPlan.add(getrdoPlanCrt2());

		compMap.put("fcFundTextPane", getFundTextPane());
		compMap.put("fcFundLbl", getlblFunds());
		compMap.put("fcFundList", getpnlFundCrt1().getMainPanel());
		compMap.put("fcFundButton", getbtnSelectRates());

		compMap.put("rcIssStTextPane", getIssStTextPane());
		compMap.put("rcIssStLbl", getlblIssueStates());
		compMap.put("rcIssStList", getpnlRateCrt11().getMainPanel());
		compMap.put("rcIssStButton", getbtnSelectDates());

		compMap.put("dateSelectTextPane", getDateSelectTextPane());
		compMap.put("intRateEffDateRadio", getrdoIntRate());
		compMap.put("rcptPrdStDateRadio", getrdoRecPer());
		rdoButtonGroupDate.add(getrdoIntRate());
		rdoButtonGroupDate.add(getrdoRecPer());

		compMap.put("intRateEffDateTextPane", getIntRateEffectiveTextPane());
		compMap.put("intRateEffDateLbl", getlblIntRateEffective());
		compMap.put("intRateEffDatePanel", getpnlDateSelection2());
		compMap.put("rcptPrdStDateTextPane", getRctPeriodTextPane());
		compMap.put("rcptPrdStDateLbl", getlblRctPeriod());
		compMap.put("rcptPrdStDatePanel", getpnlDateSelection3());
		compMap.put("mostRecentTextPane", getMostRecentTextPane());
		compMap.put("mostRecentCBox", getchkDateSelection());

		compMap.put("SDpanel", getSDpanel());	

		compMap.put("renewalTextPane", getRenewalTextPane());
		compMap.put("renEffDateLbl", getlblEffectiveDate());
		compMap.put("renEffDate", getRenewalEffDateChooser());

		compMap.put("renIntRateLbl", getlblInterestRate());
		compMap.put("renIntRateText", gettxtRenewalRate());

		compMap.put("iniIntRateLbl", getlblInterestRate1());
		compMap.put("iniIntRateText", gettxtInitialRate());

		return compMap;
	}
	
	private JPanel getSDpanel() {
		if(_intRateSDPanel==null){
			try {
				HashMap<String, Object> compMap = new HashMap<String, Object>();
				compMap.put("rcSDIList", getSDIList().getMainPanel());
			
				_intRateSDPanel = PanelBuilderFactory
						.createPanelWithEmptyBorder(getClass().getResource(
								"IntRateUpdate_SD.pls.txt"), compMap);
				_intRateSDPanel.setName("SDPanelinScroll");
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRateSDPanel;				
	}


	private JTextPane getPlanTextPane() {
		if (_intRatePlanTextPane == null) {
			_intRatePlanTextPane = new JTextPane();
			_intRatePlanTextPane
			        .setText("Respond to the following questions to identify the Plan(s) or State Specific Plan(s) that are to be updated with new interest rates. ");
			_intRatePlanTextPane.setEditable(false);
		}
		return _intRatePlanTextPane;
	}

	private JTextPane getRenewalTextPane() {
		if (_intRateRenewalTextPane == null) {
			_intRateRenewalTextPane = new JTextPane();
			_intRateRenewalTextPane
			        .setText("To automatically update the table(s) selected, enter the Renewal Effective Date, the Renewal Rate and the interest rate for New Deposits (New Money). "
			                + "\nThe New Money rate will use the Renewal Rate Effective date as its Receipt Period Start Date. ");
			_intRateRenewalTextPane.setEditable(false);
		}
		return _intRateRenewalTextPane;
	}

	private JTextPane getMostRecentTextPane() {
		if (_intRateMostRecentTextPane == null) {
			_intRateMostRecentTextPane = new JTextPane();
			_intRateMostRecentTextPane
			        .setText("Select only the most recent rate entry for each Receipt Period Start Date bucket, or include all rates for each Receipt Period Start Date bucket? ");
			_intRateMostRecentTextPane.setEditable(false);
		}
		return _intRateMostRecentTextPane;
	}

	private JTextPane getRctPeriodTextPane() {
		if (_intRateRctPeriodTextPane == null) {
			_intRateRctPeriodTextPane = new JTextPane();
			_intRateRctPeriodTextPane
			        .setText("Identify the rate blocks/buckets to be updated by selecting a specific Receipt Period Start Date or a range of Receipt Period Start Dates. ");
			_intRateRctPeriodTextPane.setEditable(false);
		}
		return _intRateRctPeriodTextPane;
	}

	private JTextPane getIntRateEffectiveTextPane() {
		if (_intRateIREffectiveTextPane == null) {
			_intRateIREffectiveTextPane = new JTextPane();
			_intRateIREffectiveTextPane
			        .setText("To locate interest rates that are due to renew this period (Week, Month, Quarter, Year), select Interest Rate Effective Date(s) that may be coming up for renewal. ");
			_intRateIREffectiveTextPane.setEditable(false);
		}
		return _intRateIREffectiveTextPane;
	}

	private JTextPane getDateSelectTextPane() {
		if (_intRateDateSelectTextPane == null) {
			_intRateDateSelectTextPane = new JTextPane();
			_intRateDateSelectTextPane
			        .setText("What date is to be used to locate rate entries that are due to renew? "
			                + "\n(The response will determine which of the following sets of dates will be used to further define the rates to be updated.) ");
			_intRateDateSelectTextPane.setEditable(false);
		}
		return _intRateDateSelectTextPane;
	}

	private JTextPane getIssStTextPane() {
		if (_intRateIssStTextPane == null) {
			_intRateIssStTextPane = new JTextPane();
			_intRateIssStTextPane
			        .setText("The Rate Selection Criteria specified below will be used to select specific entries on the Declared Interest Rate table (T025X) based on the Issue State identified in the table and/or a specified date or date range. "
			                + "If Plan and Fund Criteria have been specified, the Wizard will identify the specific declared interest rate subsets associated with the Plan(s) or Fund(s) identified by accessing the Interest Specification table(T024X). "
			                + "The Wizard will search the entries located for rates that meet the Issue State and Date criteria specified below. "
			                + "If no Plan or Fund Criteria has been specified, The system will search all subsets included in the Declared Interest Rate table (T025X) and return all the entries that meet the Issue State and Date criteria specified below. ");
			_intRateIssStTextPane.setEditable(false);
		}
		return _intRateIssStTextPane;
	}

	private JTextPane getFundTextPane() {
		if (_intRateFundTextPane == null) {
			_intRateFundTextPane = new JTextPane();
			_intRateFundTextPane
			        .setText("The Interest Rate Update Wizard will select declared interest rate subsets from the Interest Specification table (T024X) for a specific fund or for a group of funds, regardless of plan or product, and identify the plan or plans associated with the subsets located. "
			                + "If the specific Plan Criteria is entered in combination with specific Fund Criteria, the Wizard will select only those interest rate subsets that are associated with the plan and fund combination(s) identified. ");
			_intRateFundTextPane.setEditable(false);
		}
		return _intRateFundTextPane;
	}

	private JTextPane getTopTextPane() {
		if (_intRateTopTextPane == null) {
			_intRateTopTextPane = new JTextPane();
			_intRateTopTextPane
			        .setText("The Interest Rate Update Wizard is designed to assist in identifying the specific declared interest rate entries to be updated when defining new or renewal interest rates. "
			                + "\n\nThis Wizard provides the ability to identify a specific Plan, Fund or Effective date for which interest rates are to be updated. "
			                + "For each Plan, Fund or Date identified, the Wizard will access the Plan table to identify Interest Rate specifics that are used to locate funds and/or declared interest rate entries associated with the funds identified. "
			                + "The Wizard will then locate the Declared Interest Rate entries for the funds identified. "
			                + "The Wizard will filter the results based on either 'Receipt Period Start Date(s)' or 'Interest Rate Effective Date(s)' to locate specific rate entries that are due to renew or be updated. "
			                + "\n\nThe interest rate entries that match the selection criteria can then be exported to a file that can be used by a spreadsheet application. "
			                + "The data exported can be edited to enter new or renewal interest rates. "
			                + "The modified spreadsheet can be used to import the new rates into the Declared Interest Rate table. ");
			_intRateTopTextPane.setEditable(false);
		}
		return _intRateTopTextPane;
	}

	private JTextPane getBottomTextPane() {
		if (_intRateBottomTextPane == null) {
			_intRateBottomTextPane = new JTextPane();
			_intRateBottomTextPane
			        .setText("The Interest Rate Wizard is complete. "
			                + "Press the Finish button to search for entries on the Declared Interest Rate table (T025X) that meet the search criteria specified. "
			                + "When all interest rate entries have been located, the Wizard will create an Interest Rate Update file and the Export page of the Import/Export Wizard will be displayed to identify the file format and target application to export the Interest Rate Update file to. "
			                + "The Interest Rate Update file can then be edited in your target application (Browser, Excel or Lotus 123) and imported back into your selected environment using the Import function provided in the Import/Export Wizard. ");
			_intRateBottomTextPane.setEditable(false);
		}
		return _intRateBottomTextPane;
	}

	/**
	 * Method getpnlPlanCrt11
	 *
	 * @return
	 */

	public ListChooser getpnlPlanCrt11() {

		if (_intRatepnlPlanCrt11 == null) {
			try {
				_intRatepnlPlanCrt11 = new ListChooser(500, 200);
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatepnlPlanCrt11;
	}

	/**
	 * Method getpnlPlanCrt12
	 *
	 * @return
	 */

	public ListChooser getpnlPlanCrt12() {

		if (_intRatepnlPlanCrt12 == null) {
			try {
				_intRatepnlPlanCrt12 = new ListChooser(500, 200);
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatepnlPlanCrt12;
	}

	private ListChooser getpnlRateCrt11() {

		if (_intRatepnlRateCrt11 == null) {
			try {
				_intRatepnlRateCrt11 = new ListChooser(500, 200);
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatepnlRateCrt11;
	}

	private ListChooser getSDIList() {

		if (_SDIList == null) {
			try {
				_SDIList = new ListChooser(500, 200);
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _SDIList;
	}

	private JRadioButton getrdoIntRate() {

		if (_intRaterdoIntRate == null) {
			try {
				_intRaterdoIntRate = new JRadioButton(
				        "Interest Rate Effective Date");
				_intRaterdoIntRate.setName("rdoIntRate");
				_intRaterdoIntRate.setActionCommand("rdoIntRate");
				_intRaterdoIntRate.addActionListener(new rdoBtnHandler());
				_intRaterdoIntRate.setSelected(true);
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRaterdoIntRate;
	}

	private JRadioButton getrdoPlanCrt1() {

		if (_intRaterdoPlanCrt1 == null) {
			try {
				_intRaterdoPlanCrt1 = new JRadioButton(
				        "Select the plan(s) for which declared interest rates are to be updated.");
				_intRaterdoPlanCrt1.setName("rdoPlanCrt1");
				_intRaterdoPlanCrt1.setActionCommand("rdoPlanCrt1");
				_intRaterdoPlanCrt1.addActionListener(new rdoBtnHandler());
				_intRaterdoPlanCrt1.setSelected(true);
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRaterdoPlanCrt1;
	}

	private JRadioButton getrdoPlanCrt2() {

		if (_intRaterdoPlanCrt2 == null) {
			try {
				_intRaterdoPlanCrt2 = new JRadioButton(
				        "Select the Issue State plan variation(s) for which rates are to be updated.");
				_intRaterdoPlanCrt2.setName("rdoPlanCrt2");
				_intRaterdoPlanCrt2.setActionCommand("rdoPlanCrt2");
				_intRaterdoPlanCrt2.addActionListener(new rdoBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRaterdoPlanCrt2;
	}

	private JRadioButton getrdoRecPer() {

		if (_intRaterdoRecPer == null) {
			try {
				_intRaterdoRecPer = new JRadioButton(
				        "Receipt Period Start Date");
				_intRaterdoRecPer.setName("rdoRecPer");
				_intRaterdoRecPer.setActionCommand("rdoRecPer");
				_intRaterdoRecPer.addActionListener(new rdoBtnHandler());
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRaterdoRecPer;
	}

	/**
	 * Method getscoMainScroll
	 *
	 * @return
	 */

	public JScrollPane getOuterScroll() {

		if (_intRateOuterScroll == null) {
			try {
				_intRateOuterScroll = new JScrollPane(getOuterPanel());
				_intRateOuterScroll.setName("scoOuterScroll");
				_intRateOuterScroll
				        .setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
				// WMABASEIXI-4569 - scroll to top
				SwingUtilities.invokeLater(new Runnable() {
					public void run() {
						_intRateOuterScroll.getVerticalScrollBar().setValue(0);
					}
				});
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRateOuterScroll;
	}

	/**
	 * Method getscoMainScroll
	 *
	 * @return
	 */

	public JScrollPane getMainScroll() {

		if (_intRateMainScroll == null) {
			try {
				_intRateMainScroll = new JScrollPane(getMainPanel());
				_intRateMainScroll.setName("scoMainScroll");
				_intRateMainScroll
				        .setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRateMainScroll;
	}

	private JTextField gettxtInitialRate() {

		if (_intRatetxtInitialRate == null) {
			try {
				_intRatetxtInitialRate = new JTextField();
				_intRatetxtInitialRate.setName("txtInitialRate");
				_intRatetxtInitialRate.setDocument(new WizardCustomDocumentUpd(
				        1, 5));
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatetxtInitialRate;
	}

	private JTextField gettxtRenewalRate() {

		if (_intRatetxtRenewalRate == null) {
			try {
				_intRatetxtRenewalRate = new JTextField();
				_intRatetxtRenewalRate.setName("txtRenewalRate");
				_intRatetxtRenewalRate.setDocument(new WizardCustomDocumentUpd(
				        1, 5));
			} catch (java.lang.Throwable _intRateExc) {
				handleException(_intRateExc);
			}
		}
		return _intRatetxtRenewalRate;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			

			doStartUp();

			get_intRateScroll();

			setDisableEnable(_intRatepnlDateSelection3, false);
			setDisableEnable(_intRatepnlDateSelection2, true);
			setDisableEnable(_intRatepnlPlanCrt11.getMainPanel(), true);
			setDisableEnable(_intRatepnlPlanCrt12.getMainPanel(), false);

			_intRatechkDateSelection.setSelected(true);

			if (!StaticServerDataStream) {
				resetAll();
			}

			_intRatetxtInitialRate.setText("00.000");
			_intRatetxtRenewalRate.setText("00.000");

			getbtnFinish().setEnabled(false);
		} catch (java.lang.Throwable _intRateExc) {
			handleException(_intRateExc);
		}
	}

	protected JScrollPane get_intRateScroll() {
		if (_intRateScroll == null) {
			_intRateScroll = new JScrollPane(get_intRatePanel());
		}
		return _intRateScroll;
	}

	protected JPanel get_intRatePanel() {
		if (_intRatePanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("outerPanel", getOuterScroll());
			compMap.put("commandPanel", getCommandPanel());

			_intRatePanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("IntRateUpdate.pls.txt"), compMap);
		}
		return _intRatePanel;
	}

	private JPanel getCommandPanel() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("resetButton", getbtnReset());
		compMap.put("cancelButton", getbtnCancel());
		compMap.put("finishButton", getbtnFinish());

		return PanelBuilderFactory.createPanel(getClass().getResource(
		        "ResetCancelFinish.pls.txt"), compMap);
	}

//	private String padUnPad(String str, String token, char padding,
//	        boolean isPadd) {
//
//		int maxFundDigits = 0;
//		StringTokenizer ParseToken = new StringTokenizer(str, token);
//		StringBuffer strBuf = new StringBuffer();
//		String strToken = "";
//
//		if (token.trim().equalsIgnoreCase("null")) {
//			strToken = str;
//		} else {
//			strToken = ((String) ParseToken.nextElement()).trim();
//		}
//
//		if (isPadd == true) {
//			if (strToken.length() < maxFundDigits) {
//				for (int i = strToken.length(); i < maxFundDigits; i++) {
//					strBuf.append(padding);
//				}
//			}
//
//			strBuf.append(strToken);
//		} else {
//
//			if (strToken.length() <= maxFundDigits) {
//				for (int i = 0; i < maxFundDigits; i++) {
//					if (!(strToken.charAt(i) == padding)) {
//						strBuf.append(strToken.substring(i));
//						break;
//					}
//				}
//			}
//
//		}
//
//		if (!token.trim().equals("null")) {
//			strBuf.append(token);
//			strBuf.append(((String) ParseToken.nextElement()).trim());
//		}
//
//		// println("padUnPad Return:"+strBuf.toString());
//		return strBuf.toString();
//	}

	/**
	 * Method parseData
	 *
	 * @param data
	 */

	public void parseData(String data, String field) {

		if (data.trim().equalsIgnoreCase("NODATA")) {
			String ErrorMessage = ErrorField + "not found.";

			if (ErrorField.trim().equalsIgnoreCase("Issue State")) {
				if (getpnlPlanCrt11().getList1().getModel().getSize() <= 0) {
					CscModalDialog.showError(ErrorMessage,"Int Rate Update Wizard");
					_intRatechoPlanCrt2.setSelectedIndex(0);
					return;
				} else {
					data = "ISSUE_STATE\t***~All States"; // spr
					resetPlans();
				}
			} else {
				CscModalDialog.showError(ErrorMessage,"Int Rate Update Wizard");
				return;
			}

		}

		try {

			StringTokenizer tokenizer = new StringTokenizer(data, "\n");

			while (tokenizer.hasMoreTokens()) {
				String line = tokenizer.nextToken();

				putDataIntoList(line);
			}
		} catch (java.lang.Throwable _intRateExc) {
			handleException(_intRateExc);
		}

	}

	/**
	 * Method putDataIntoList
	 *
	 * @param list
	 */

	public void putDataIntoList(String list) {

		try {
			ListChooser pnlPlan = null;
			JComboBox cmb = null;
			int i = 1;
			DefaultListModel listmodel = new DefaultListModel();
			int CompType = 0;
			String dataField = "";
			String tmpFunds = "";

			if (list.startsWith("Funds")) {
				StringTokenizer LineToken = new StringTokenizer(list, "\t");

				tmpFunds = LineToken.nextToken() + "\t";

				while (LineToken.hasMoreTokens()) {
					String st = LineToken.nextToken();

//					if (!st.startsWith("*"))
//						st = padUnPad(st, Dash, '0', true);
					tmpFunds += st + "\t";
				}
				list = tmpFunds;
			}

			StringTokenizer LineToken = new StringTokenizer(list, "\t");

			while (LineToken.hasMoreTokens()) {

				String st = LineToken.nextToken();

				if (i == 1) {

					if (st.equalsIgnoreCase("PRODUCT_CODE")) {
						CompType = 1;
						cmb = getchoPlanCrt2();
						cmb.removeAllItems();
						cmb.addItem("Select Product");
					} else if (st.equalsIgnoreCase("PLANS")) {
						CompType = 2;
						pnlPlan = getpnlPlanCrt11();
						resetPlans();
						resetIssueState();
						resetFunds();
						resetIssueStateSelection();
						dataField = "PLANS";
					} else if (st.equalsIgnoreCase("ISSUE_STATE")) {
						CompType = 2;
						pnlPlan = getpnlPlanCrt12();
						resetIssueState();
						resetFunds();
						resetIssueStateSelection();
					} else if (st.equalsIgnoreCase("Funds")) {
						CompType = 2;
						pnlPlan = getpnlFundCrt1();
						resetFunds();
						resetIssueStateSelection();
					} else if (st.equalsIgnoreCase("IssueSState")) {
						CompType = 2;
						pnlPlan = getpnlRateCrt11();
						resetIssueStateSelection();
						getbtnFinish().setEnabled(true);
					} else if (st.equalsIgnoreCase("SettlDateInd")) {
						CompType = 2;
						pnlPlan = getSDIList();
						resetSDISelection();
					}
					i++;
				} else {
					switch (CompType) {

						case 1:
							int tilde = st.indexOf("~");

							if (tilde != 1) {
								st = st.substring(0, tilde) + "---"
								        + st.substring(tilde + 1);
							}
							cmb.addItem(st);
							break;
						case 2:

							if (dataField.equals("PLANS")) {
								char[] planArray = st.toCharArray();
								StringBuffer sb = new StringBuffer();

								for (char ch : planArray) {
									if (ch != '~') {
										sb.append(ch);
									} else {
										sb.append("---");
									}

								}

								if (!listmodel.contains(sb.toString())) {
									listmodel.addElement(sb.toString());
								}

							} else {
								int tild = st.indexOf("~");

								if (tild != -1) {
									st = st.substring(0, tild) + "---"
									        + st.substring(tild + 1);
								}

								if (!listmodel.contains(st)) {
									listmodel.addElement(st);
								}
							}
							break;
					}
					i++;
				}
			}
			if (CompType == 2) {
				pnlPlan.addListElements(listmodel);
			}

		} catch (java.lang.Throwable _intRateExc) {
			handleException(_intRateExc);
		}
	}

	private void resetAll() {

		try {
			resetProduct();
			resetPlans();
			resetIssueState();
			resetFunds();
			resetIssueStateSelection();
			resetIntRateDate();
			resetRecPerDate();
			resetRenewalDate();
			resetRenewalIntRate();
			resetMostRecent();
			_intRaterdoIntRate.setSelected(true);
			_intRatechkDateSelection.setSelected(true);
			_intRatechoPlanCrt1.setSelectedIndex(0);
		} catch (Exception ex) {
			handleException(ex);
		}
	}

	private void resetFunds() {
		_intRatepnlFundCrt1.initLists();
	}

	private void resetIntRateDate() {
		Date now = new Date();
		_intRateEffDateFrom.setDate(now);
		_intRateEffDateTo.setDate(now);
	}

	private void resetIssueState() {
		_intRatepnlPlanCrt12.initLists();
	}

	private void resetIssueStateSelection() {
		_intRatepnlRateCrt11.initLists();
	}

	private void resetSDISelection() {
		_SDIList.initLists();
	}

	private void resetMostRecent() {
		_intRaterdoPlanCrt1.setSelected(true);
	}

	private void resetPlans() {
		_intRatepnlPlanCrt11.initLists();
	}

	private void resetProduct() {

		_intRatechoPlanCrt2.removeAllItems();
		_intRatechoPlanCrt2.addItem("Select Product");
	}

	private void resetRecPerDate() {
		GregorianCalendar cal = new GregorianCalendar();
		_recPerStartDateTo.setDate(cal.getTime());
		cal.add(Calendar.YEAR, -100);
		_recPerStartDateFrom.setDate(cal.getTime());
	}

	private void resetRenewalDate() {
		Date now = new Date();
		_renewalEffDateChooser.setDate(now);
	}

	private void resetRenewalIntRate() {

		_intRatetxtInitialRate.setText("00.000");
		_intRatetxtRenewalRate.setText("00.000");
	}

	private void setDisableEnable(JPanel pnl, boolean action) {

		for (int i = 0; i < pnl.getComponentCount(); i++) {
			Component c = pnl.getComponent(i);

			if (c instanceof JPanel) {
				JPanel tmp = (JPanel) c;

				for (int j = 0; j < tmp.getComponentCount(); j++) {
					tmp.getComponent(j).setEnabled(action);
				}
			} else {
				c.setEnabled(action);
			}
		}
	}

	/**
	 * Method setHelpURLArray
	 *
	 * @param arr
	 */

	public void setHelpURLArray(String[][] arr) {
		HelpURLArray = arr;
	}

	private boolean validateData() {

		if (!CheckDateGreaterThan()) {
			return false;
		}

		return true;

	}

	/**
	 * Method vectorToString
	 *
	 * @param v
	 * @return
	 */

	public String vectorToString(Vector<String> v) {

		StringBuffer toSend = new StringBuffer();

		try {

			for (int vecIndex = 0; vecIndex < v.size(); vecIndex++) {
				toSend.append(v.elementAt(vecIndex).toString() + "\t");
			}
		} catch (java.lang.Throwable _intRateExc) {
			handleException(_intRateExc);
		}

		return toSend.toString();
	}

	// Action Classes (Internal Classes)

	/**
	 * Class rdoBtnHandler
	 *
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class rdoBtnHandler implements ActionListener {

		/**
		 * Method actionPerformed
		 *
		 * @param ae
		 */

		public void actionPerformed(ActionEvent ae) {

			JRadioButton rdoTemp = (JRadioButton) ae.getSource();

			if (rdoTemp.getName().equals("rdoPlanCrt1")) {
				setDisableEnable(_intRatepnlPlanCrt11.getMainPanel(), true);
				setDisableEnable(_intRatepnlPlanCrt12.getMainPanel(), false);
			}
			if (rdoTemp.getName().equals("rdoPlanCrt2")) {
				setDisableEnable(_intRatepnlPlanCrt11.getMainPanel(), false);
				setDisableEnable(_intRatepnlPlanCrt12.getMainPanel(), true);
			}
			if (rdoTemp.getName().equals("rdoIntRate")) {
				setDisableEnable(_intRatepnlDateSelection3, false);
				setDisableEnable(_intRatepnlDateSelection2, true);
				_intRatechkDateSelection.setEnabled(false);
			}
			if (rdoTemp.getName().equals("rdoRecPer")) {
				setDisableEnable(_intRatepnlDateSelection2, false);
				setDisableEnable(_intRatepnlDateSelection3, true);
				_intRatechkDateSelection.setEnabled(true);
			}
		}
	}

	/**
	 * Class cmdBtnHandler
	 *
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class cmdBtnHandler implements ActionListener {

		/**
		 * Method actionPerformed
		 *
		 * @param ae
		 */

		public void actionPerformed(ActionEvent ae) {

			JButton btnTemp = (JButton) ae.getSource();

			String UserSelection = "Nothing";
			JList lstSelected = new JList();
			JList lstSelected1 = new JList();

			if (btnTemp.getText().equals("View Funds")) {
				if (_intRaterdoPlanCrt1.isSelected()) {
					lstSelected = _intRatepnlPlanCrt11.getList2();
					UserSelection = "Plans\t";
				} else {
					lstSelected = _intRatepnlPlanCrt12.getList2();
					UserSelection = "ISSUE_STATE\t";
				}

				ListModel lm = lstSelected.getModel();
				int items = lm.getSize();

				if (items == 0) {
					CscModalDialog.showInfo("Plans or Issue State not selected", "Int Rate Update Wizard");
					return;
				}

				for (int i = 0; i < items; i++) {
					String tmp = (String) lm.getElementAt(i);

					if (tmp != null) {
						if (UserSelection.startsWith("ISSUE_STATE")) {
							UserSelection += tmp.trim().substring(0, 2) + "\t";
						} else {
							UserSelection += tmp.trim() + "\t";
						}
					}
				}

				if (!StaticServerDataStream) {
					String params = "COMPANY_CODE\t"
					        + (((String) _intRatechoPlanCrt1.getSelectedItem())
					                .trim().substring(0, 3));

					params += "\nPRODUCT_CODE\t"
					        + (((String) _intRatechoPlanCrt2.getSelectedItem())
					                .trim().substring(0, 2));
					params += "\n" + UserSelection;
					ErrorField = " Funds ";
					getData("Funds", params);
				}
				// getMainScroll().getVerticalScrollBar().setValue(1250);
			}

			if (btnTemp.getText().equals("Select Rates")) {

				if (_intRaterdoPlanCrt1.isSelected()) {
					lstSelected = _intRatepnlPlanCrt11.getList2();
					UserSelection = "Plans\t";
				} else {
					lstSelected = _intRatepnlPlanCrt12.getList2();
					UserSelection = "ISSUE_STATE\t";
				}

				ListModel lm = lstSelected.getModel();
				int items = lm.getSize();

				if (items == 0) {
					CscModalDialog.showInfo("Plans or Issue State not selected", "Int Rate Update Wizard");
					return;
				}

				for (int i = 0; i < items; i++) {
					String tmp = (String) lm.getElementAt(i);

					if (tmp != null) {
						if (UserSelection.startsWith("ISSUE_STATE")) {
							UserSelection += tmp.trim().substring(0, 2) + "\t";
						} else {
							UserSelection += tmp.trim() + "\t";
						}
					}
				}

				lstSelected1 = _intRatepnlFundCrt1.getList2();
				ListModel lm2 = lstSelected1.getModel();
				int fundsize = lm2.getSize();
				String UserFund = "Funds\t";

				if (fundsize == 0) {
					CscModalDialog.showInfo("Funds not selected", "Int Rate Update Wizard");
					return;
				}

				for (int i = 0; i < fundsize; i++) {
					String ftmp = (String) lm2.getElementAt(i);

					if ((ftmp != null) && (ftmp.length() >= 3)) {
						int ind = ftmp.trim().indexOf("---");
						String fundNo = ftmp.trim().substring(0, ind);

//						fundNo = padUnPad(fundNo, "null", '0',
//						        false);
						UserFund += fundNo + "\t";
					}
				}

				if (!StaticServerDataStream) {
					String params = "COMPANY_CODE\t"
					        + (((String) _intRatechoPlanCrt1.getSelectedItem())
					                .trim().substring(0, 3));

					params += "\nPRODUCT_CODE\t"
					        + (((String) _intRatechoPlanCrt2.getSelectedItem())
					                .trim().substring(0, 2));
					params += "\n" + UserSelection;
					params += "\n" + UserFund;
					ErrorField = " Issue State ";
					getData("IssueSState", params);

					params = "COMPANY_CODE\t"
					        + (((String) _intRatechoPlanCrt1.getSelectedItem())
					                .trim().substring(0, 3));

					params += "\nPRODUCT_CODE\t"
					        + (((String) _intRatechoPlanCrt2.getSelectedItem())
					                .trim().substring(0, 2));
					ErrorField = " Settlement Date Indicator ";
					getData("SettlDateInd", params);
				}
				// getMainScroll().getVerticalScrollBar().setValue(1800);
			}
			if (btnTemp.getText().equals("Select Dates")) {
				lstSelected1 = _intRatepnlRateCrt11.getList2();
				ListModel lm2 = lstSelected1.getModel();
				int StateSize = lm2.getSize();

				if (StateSize == 0) {
					CscModalDialog.showInfo("Issue State not selected", "Int Rate Update Wizard");
					return;
				}
				// getMainScroll().getVerticalScrollBar().setValue(2100);
			}
			if (btnTemp.getName().equals("btnCancel")) {
				int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);
		
				if (userResponse == CscModalDialog.OPTION_YES) {
					inter.dispose();
					inter = null;
				}
			} else if (btnTemp.getName().equals("btnReset")) {
				isReset = true;
				resetAll();
				isReset = false;
			} else if (btnTemp.getName().equals("btnFinish")) {

				if (StaticServerDataStream) {
					pApplet.sendBrowserRequest("jsp/updExport.jsp" + "?"+ "CompanyCode=VCS\tProductCode=P3\t","Interest Rate Update" );
				}

				lstSelected1 = _intRatepnlRateCrt11.getList2();
				ListModel lm2 = lstSelected1.getModel();
				int StateSize = lm2.getSize();

				if (StateSize == 0) {
					CscModalDialog.showInfo("Issue State not selected", "Int Rate Update Wizard");
					return;
				}

				String productPrefix = ((String) _intRatechoPlanCrt2.getSelectedItem()).trim().substring(0, 1);
				
				if( !productPrefix.equals("U") ){//				
					if (_SDIList.getList2().getModel().getSize() == 0) {
						CscModalDialog.showInfo("Settlement Date Indicator not selected",
								"Int Rate Update Wizard");
						return;
					}
				}
			

				if (!validateData()) {
					return;
				}

				if (_intRaterdoPlanCrt1.isSelected()) {
					lstSelected = _intRatepnlPlanCrt11.getList2();
					UserSelection = "Plans\t";
				} else {
					lstSelected = _intRatepnlPlanCrt12.getList2();
					UserSelection = "ISSUE_STATE\t";
				}

				ListModel lm = lstSelected.getModel();
				int items = lm.getSize();

				if (items == 0) {
					CscModalDialog.showInfo("Plans or Issue State not selected", "Int Rate Update Wizard");
					return;
				}

				for (int i = 0; i < items; i++) {
					String tmp = (String) lm.getElementAt(i);

					if (tmp != null) {
						if (UserSelection.startsWith("ISSUE_STATE")) {
							UserSelection += tmp.trim().substring(0, 2) + "\t";
						} else {
							UserSelection += tmp.trim() + "\t";
						}
					}
				}

				lstSelected1 = _intRatepnlFundCrt1.getList2();
				ListModel lm3 = lstSelected1.getModel();
				int fundsize = lm3.getSize();
				String UserFund = "Funds\t";

				if (fundsize == 0) {
					CscModalDialog.showInfo("Funds not selected", "Int Rate Update Wizard");
					return;
				}

				for (int i = 0; i < fundsize; i++) {
					String ftmp = (String) lm3.getElementAt(i);

					if ((ftmp != null) && (ftmp.length() >= 3)) {
						int ind = ftmp.trim().indexOf("---");
						String fundNo = ftmp.trim().substring(0, ind);

//						fundNo = padUnPad(fundNo, "null", '0',
//						        false);
						UserFund += fundNo + "\t";
					}
				} // for

				lstSelected = _intRatepnlRateCrt11.getList2();

				String UserState = "IssueSState\t";

				lm = lstSelected.getModel();
				items = lm.getSize();

				for (int i = 0; i < items; i++) {
					String tmp = (String) lm.getElementAt(i);

					if (tmp != null) {
						UserState += tmp.trim().substring(0, 2) + "\t";
					}
				}

				
				String UserSDI;
				if(productPrefix.equals("U")){
					UserSDI = "SettlDateInd\t"+"*" + "\t";
				}
				else
				{
					lstSelected = _SDIList.getList2();
					UserSDI = "SettlDateInd\t";
					lm = lstSelected.getModel();
					items = lm.getSize();

					for (int i = 0; i < items; i++) {
						String tmp = (String) lm.getElementAt(i);
						if (tmp != null) {
							UserSDI += tmp.trim().substring(0, 1) + "\t";
						}
					}
				}

				String OtherInfo = "Finish\t";

				SimpleDateFormat fmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date date = null;
				String sdate = null;

				if (_intRaterdoIntRate.isSelected()) {
					date = getIntRateEffDateFrom().getDate();
					sdate = fmt.format(date);
					OtherInfo += "InterestRateDate\t" + sdate;
					date = getIntRateEffDateTo().getDate();
					sdate = fmt.format(date);
					OtherInfo += "\t" + sdate + "\t";
				} else {
					date = getRecPerStartDateFrom().getDate();
					sdate = fmt.format(date);
					OtherInfo += "ReceiptStartDate\t" + sdate;
					date = getRecPerStartDateTo().getDate();
					sdate = fmt.format(date);
					OtherInfo += "\t" + sdate + "\t";
				} // else

				if ((getrdoIntRate().isSelected() == false)
				        && (_intRatechkDateSelection.isSelected() == true)) {
					OtherInfo += "MostRecent\ttrue\t";
				} else {
					OtherInfo += "MostRecent\tfalse\t";
				}

				date = getRenewalEffDateChooser().getDate();
				sdate = fmt.format(date);
				OtherInfo += "RenewalEffDate\t" + sdate + "\t";

				OtherInfo += "RenewalIntRate\t"
				        + _intRatetxtRenewalRate.getText() + "\t";
				OtherInfo += "InitialIntRate\t"
				        + _intRatetxtInitialRate.getText() + "\t";

				if (!StaticServerDataStream) {
					String params = "COMPANY_CODE\t"
					        + (((String) _intRatechoPlanCrt1.getSelectedItem())
					                .trim().substring(0, 3));

					params += "\nPRODUCT_CODE\t"
					        + (((String) _intRatechoPlanCrt2.getSelectedItem())
					                .trim().substring(0, 2));
					params += "\n" + UserSelection;
					params += "\n" + UserFund;
					params += "\n" + UserState;
					params += "\n" + UserSDI;
					params += "\n" + OtherInfo;

					String path = "jsp/updExport.jsp";

					params = "IRUWizardManager\n" + inter.getEnvSchema() + "\n"
					        + params;

					params = params.replace('\t', '^');
					params = params.replace('\n', '$');

					/**
					 * Set Variables to ProductWizardApplet so that u can access
					 * it from updExport.jsp through ProductWizard.jsp flow will
					 * be 1. set data : from ResIntRate -> set variables of
					 * ProductWizardApplet.java 2. get data :updExport.jsp ->
					 * ProductWizard.jsp -> ProductWizardApplet.java;
					 */

					pApplet.setIntRateUpdateWizardParams(params);
					params = "IRUWizardManager";
					pApplet.sendBrowserRequest(path + "?"+ params, "Update Int Rates Import");
					
				}

			}

		}
	}

	/**
	 * Class choItemHandler
	 *
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class choItemHandler implements ItemListener {

		/**
		 * Method itemStateChanged
		 *
		 * @param ie
		 */

		public void itemStateChanged(ItemEvent ie) {

			JComboBox choTemp = (JComboBox) ie.getSource();

			if (!isReset) {

				if (choTemp.getName().equals("choPlanCrt1")
				        && (_intRatechoPlanCrt1.getSelectedIndex() >= 0)) {
					if (ie.getStateChange() == ItemEvent.SELECTED) {
						String params = "COMPANY_CODE\t"
						        + (((String) _intRatechoPlanCrt1
						                .getSelectedItem()).trim().substring(0,
						                3));
						
						if (!StaticServerDataStream ) {
							if(_intRatechoPlanCrt1.getSelectedIndex() > 0){
								isReset = true;
								ErrorField = " Product Code ";

								getData("Products", params);
								isReset = false;								
							}else{
								resetAll();
							}
						}			
					}
				} else if (choTemp.getName().equalsIgnoreCase("choPlanCrt2")
				        && (_intRatechoPlanCrt2.getSelectedIndex() >= 0)) {
					if (ie.getStateChange() == ItemEvent.SELECTED) {
						String params = "COMPANY_CODE\t"
						        + (((String) _intRatechoPlanCrt1
						                .getSelectedItem()).trim().substring(0,
						                3));

						params += "\nPRODUCT_CODE\t"
						        + (((String) _intRatechoPlanCrt2
						                .getSelectedItem()).trim().substring(0,
						                2));
						if (((String) _intRatechoPlanCrt2
				                .getSelectedItem()).trim().substring(0,1).startsWith("U")){
							getSDIList().getList1().setEnabled(false);
							getSDIList().getList2().setEnabled(false);
						}else{
							getSDIList().getList1().setEnabled(true);
							getSDIList().getList2().setEnabled(true);
						}
						if (!StaticServerDataStream ) {
							if(_intRatechoPlanCrt2.getSelectedIndex() > 0){
								ErrorField = " Plans ";
								getData("Plans", params);

								ErrorField = " Issue State ";
								getData("IssueState", params);								
							}else{
								resetPlans();
								resetIssueState();
								resetFunds();
								resetIssueStateSelection();
								resetIntRateDate();
								resetRecPerDate();
								resetRenewalDate();
								resetRenewalIntRate();
								resetMostRecent();
							}
						}						
					}
				} else if (intDateFill == 5) {
					if (ie.getStateChange() == ItemEvent.SELECTED) {
						CheckDateGreaterThan();
					}
				}
			}
		}

	}

	/**
	 * Class chkBtnHandler
	 *
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class chkBtnHandler implements ActionListener {

		/**
		 * Method actionPerformed
		 *
		 * @param ae
		 */

		public void actionPerformed(ActionEvent ae) {
			// JCheckBox chkTemp = (JCheckBox) ae.getSource();
		}
	}

	/**
	 * Class lblMouseHandler
	 *
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class lblMouseHandler extends MouseAdapter {

		/**
		 * Method mouseClicked
		 *
		 * @param me
		 */

		public void mouseClicked(MouseEvent me) {

			String helpURL = null;
			JLabel lblTmp = (JLabel) me.getSource();

			for (String[] element : HelpURLArray) {
				if (element[0].trim().equalsIgnoreCase(
				        lblTmp.getName().trim())) {
					helpURL = element[1].trim();
				}
			}

			if ((helpURL == null) || helpURL.trim().equals("null")) {
				CscModalDialog.showError("No Help Found for this item...", "Int Rate Update Wizard");
			} else {
				// WMABASEIXI-3860 - call showHelpDocument
				pApplet.showHelpDocument(helpURL);
			}
		}
	}

}