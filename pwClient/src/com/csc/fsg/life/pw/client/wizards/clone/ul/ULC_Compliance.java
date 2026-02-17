/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.ul;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class ULC_Compliance
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULC_Compliance extends JPanel implements ItemListener {

	private JCheckBox _adminPaymentLoads = null;

	private JCheckBox _paymentLoads = null;

	private JCheckBox _transactionFee = null;

	private JCheckBox _adminRiskLoad = null;

	private JCheckBox _riskLoad = null;

	private JCheckBox _adminPolicyLoads = null;

	private JCheckBox _policyLoads = null;

	private JCheckBox _adminAnniversaryLoads = null;

	private JCheckBox _anniversaryLoads = null;

	private HyperLinkLabel _adminPaymentLoadsLink = null;

	private HyperLinkLabel _paymentLoadsLink = null;

	private HyperLinkLabel _transactionFeeLink = null;

	private HyperLinkLabel _adminRiskLoadLink = null;

	private HyperLinkLabel _riskLoadLink = null;

	private HyperLinkLabel _adminPolicyLoadsLink = null;

	private HyperLinkLabel _policyLoadsLink = null;

	private HyperLinkLabel _adminAnniversaryLoadsLink = null;

	private HyperLinkLabel _anniversaryLoadsLink = null;

	private JPanel _mainPanel = null;

	public static final String PAYMENT_LOADS = "T019E";

	public static final String TRANSACTION_FEE = "T022X";

	public static final String RISK_LOAD = "T031E";

	public static final String POLICY_INCREASE_LOADS = "T037E";

	public static final String ANNIVERSARY_LOADS = "T054E";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULC_Compliance
	 */

	public ULC_Compliance() {

		super();
		initialize();
	}

	/**
	 * Constructor ULC_Compliance
	 *
	 * @param applet
	 */

	public ULC_Compliance(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private javax.swing.JCheckBox getAdminPaymentLoads() {

		if (_adminPaymentLoads == null) {
			try {
				_adminPaymentLoads = new javax.swing.JCheckBox();
				_adminPaymentLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminPaymentLoads;
	}

	private javax.swing.JCheckBox getPaymentLoads() {

		if (_paymentLoads == null) {
			try {
				_paymentLoads = new javax.swing.JCheckBox();
				_paymentLoads.addItemListener(this);

			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _paymentLoads;
	}

	private javax.swing.JCheckBox getTransactionFee() {

		if (_transactionFee == null) {
			try {
				_transactionFee = new javax.swing.JCheckBox();
				_transactionFee.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _transactionFee;
	}

	private javax.swing.JCheckBox getAdminRiskLoad() {

		if (_adminRiskLoad == null) {
			try {
				_adminRiskLoad = new javax.swing.JCheckBox();
				_adminRiskLoad.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminRiskLoad;
	}

	private javax.swing.JCheckBox getRiskLoad() {

		if (_riskLoad == null) {
			try {
				_riskLoad = new javax.swing.JCheckBox();
				_riskLoad.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _riskLoad;
	}

	private javax.swing.JCheckBox getAdminPolicyLoads() {

		if (_adminPolicyLoads == null) {
			try {
				_adminPolicyLoads = new javax.swing.JCheckBox();
				_adminPolicyLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminPolicyLoads;
	}

	private javax.swing.JCheckBox getPolicyLoads() {

		if (_policyLoads == null) {
			try {
				_policyLoads = new javax.swing.JCheckBox();
				_policyLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _policyLoads;
	}

	private javax.swing.JCheckBox getAdminAnniversaryLoads() {

		if (_adminAnniversaryLoads == null) {
			try {
				_adminAnniversaryLoads = new javax.swing.JCheckBox();
				_adminAnniversaryLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminAnniversaryLoads;
	}

	private javax.swing.JCheckBox getAnniversaryLoads() {

		if (_anniversaryLoads == null) {
			try {
				_anniversaryLoads = new javax.swing.JCheckBox();
				_anniversaryLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _anniversaryLoads;
	}

	private HyperLinkLabel getAnniversaryLoadsLink() {

		if (_anniversaryLoadsLink == null) {
			try {
				_anniversaryLoadsLink = new HyperLinkLabel(
				        "Guideline Sales Anniversary Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T054E.htm");
				_anniversaryLoadsLink.setName("_anniversaryLoadsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _anniversaryLoadsLink;
	}

	private HyperLinkLabel getAdminAnniversaryLoadsLink() {

		if (_adminAnniversaryLoadsLink == null) {
			try {
				_adminAnniversaryLoadsLink = new HyperLinkLabel(
				        "Guideline Administrative Anniversary Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T054E.htm");
				_adminAnniversaryLoadsLink
				        .setName("_adminAnniversaryLoadsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminAnniversaryLoadsLink;
	}

	private HyperLinkLabel getRiskLoadLink() {

		if (_riskLoadLink == null) {
			try {
				_riskLoadLink = new HyperLinkLabel(
				        "Guideline Sales Risk Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm");
				_riskLoadLink.setName("_riskLoadLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _riskLoadLink;
	}

	private HyperLinkLabel getAdminRiskLoadLink() {

		if (_adminRiskLoadLink == null) {
			try {
				_adminRiskLoadLink = new HyperLinkLabel(
				        "Guideline Administrative Risk Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm");
				_adminRiskLoadLink.setName("_adminRiskLoadLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminRiskLoadLink;
	}

	private HyperLinkLabel getPaymentLoadsLink() {

		if (_paymentLoadsLink == null) {
			try {
				_paymentLoadsLink = new HyperLinkLabel("Guideline Sales Loads",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T019E.htm");
				_paymentLoadsLink.setName("_paymentLoadsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _paymentLoadsLink;
	}

	private HyperLinkLabel getAdminPaymentLoadsLink() {

		if (_adminPaymentLoadsLink == null) {
			try {
				_adminPaymentLoadsLink = new HyperLinkLabel(
				        "Guideline Administrative Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T019E.htm");
				_adminPaymentLoadsLink.setName("_adminPaymentLoadsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminPaymentLoadsLink;
	}

	private HyperLinkLabel getTransactionFeeLink() {

		if (_transactionFeeLink == null) {
			try {
				_transactionFeeLink = new HyperLinkLabel(
				        "Guideline Transaction Fees", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T022E.htm");
				_transactionFeeLink.setName("_transactionFeeLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _transactionFeeLink;
	}

	private HyperLinkLabel getPolicyLoadsLink() {

		if (_policyLoadsLink == null) {
			try {
				_policyLoadsLink = new HyperLinkLabel(
				        "Guideline Increase Sales Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T037E.htm");
				_policyLoadsLink.setName("_policyLoadsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _policyLoadsLink;
	}

	private HyperLinkLabel getAdminPolicyLoadsLink() {

		if (_adminPolicyLoadsLink == null) {
			try {
				_adminPolicyLoadsLink = new HyperLinkLabel(
				        "Guideline Increase Administrative Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T037E.htm");
				_adminPolicyLoadsLink.setName("_adminPolicyLoadsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminPolicyLoadsLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULC_Compliance.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("salesLoadsChk", getAnniversaryLoads());
		compMap.put("salesLoadsLink", getAnniversaryLoadsLink());
		compMap.put("adminLoadsChk", getAdminAnniversaryLoads());
		compMap.put("adminLoadsLink", getAdminAnniversaryLoadsLink());
		compMap.put("riskLoadsChk", getRiskLoad());
		compMap.put("riskLoadsLink", getRiskLoadLink());
		compMap.put("adminRiskLoadsChk", getAdminRiskLoad());
		compMap.put("adminRiskLoadsLink", getAdminRiskLoadLink());
		compMap.put("guidelineSaleLoadsChk", getPaymentLoads());
		compMap.put("guidelineSaleLoadsLink", getPaymentLoadsLink());
		compMap.put("guidelineAdminLoadsChk", getAdminPaymentLoads());
		compMap.put("guidelineAdminLoadsLink", getAdminPaymentLoadsLink());
		compMap.put("guidelineFeeChk", getTransactionFee());
		compMap.put("guidelineFeeLink", getTransactionFeeLink());
		compMap.put("guidelineIncreaseSaleLoadChk", getPolicyLoads());
		compMap.put("guidelineIncreaseSaleLoadLink", getPolicyLoadsLink());
		compMap.put("guidelineIncreaseAdminLoadChk", getAdminPolicyLoads());
		compMap
		        .put("guidelineIncreaseAdminLoadLink",
		                getAdminPolicyLoadsLink());
		return compMap;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULC_Compliance");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_paymentLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-U-B-U"));
			} else {
				tables
				        .remove((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-U-B-U"));
			}
		} else if (checkBox.equals(_adminPaymentLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-C-B-U"));
			} else {
				tables
				        .remove((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-C-B-U"));
			}
		} else if (checkBox.equals(_policyLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((POLICY_INCREASE_LOADS + "-1-"
				        + POLICY_INCREASE_LOADS + "-U-B-U"));
			} else {
				tables.remove((POLICY_INCREASE_LOADS + "-1-"
				        + POLICY_INCREASE_LOADS + "-U-B-U"));
			}
		} else if (checkBox.equals(_adminPolicyLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((POLICY_INCREASE_LOADS + "-1-"
				        + POLICY_INCREASE_LOADS + "-C-B-U"));
			} else {
				tables.remove((POLICY_INCREASE_LOADS + "-1-"
				        + POLICY_INCREASE_LOADS + "-C-B-U"));
			}
		} else if (checkBox.equals(_transactionFee)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "-C-B-U"));
			} else {
				tables
				        .remove((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "-C-B-U"));
			}
		} else if (checkBox.equals(_riskLoad)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-U-B-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-U-B-U"));
			}
		} else if (checkBox.equals(_adminRiskLoad)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-C-B-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-C-B-U"));
			}
		} else if (checkBox.equals(_anniversaryLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ANNIVERSARY_LOADS + "-1-" + ANNIVERSARY_LOADS + "-C-B-U"));
			} else {
				tables
				        .remove((ANNIVERSARY_LOADS + "-1-" + ANNIVERSARY_LOADS + "-C-B-U"));
			}
		} else if (checkBox.equals(_adminAnniversaryLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ANNIVERSARY_LOADS + "-1-" + ANNIVERSARY_LOADS + "-U-B-U"));
			} else {
				tables
				        .remove((ANNIVERSARY_LOADS + "-1-" + ANNIVERSARY_LOADS + "-U-B-U"));
			}
		}

	}

	/**
	 * Method getTableNames
	 *
	 * @return
	 */

	public String getTableNames() {

		tableNames = new StringBuffer("");
		if (tables != null) {
			for (int i = 0; i < tables.size(); i++) {
				if (i == 0) {
					tableNames.append(tables.get(i));
				} else {
					tableNames.append("\t" + tables.get(i));
				}
			}
		}
		return tableNames.toString();
	}

	/**
	 * Method resetAll
	 */

	public void resetAll() {

		getPaymentLoads().setSelected(false);
		getAdminPaymentLoads().setSelected(false);
		getAnniversaryLoads().setSelected(false);
		getAdminAnniversaryLoads().setSelected(false);
		getRiskLoad().setSelected(false);
		getAdminRiskLoad().setSelected(false);
		getTransactionFee().setSelected(false);
		getPolicyLoads().setSelected(false);
		getAdminPolicyLoads().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new javax.swing.JFrame();
			ULC_Compliance aULC_Compliance;

			aULC_Compliance = new ULC_Compliance();
			frame.setContentPane(aULC_Compliance);
			frame.setSize(aULC_Compliance.getSize());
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
			System.err
			        .println("Exception occurred in main() of javax.swing.JPanel");
			exception.printStackTrace(System.out);
		}
	}
}
