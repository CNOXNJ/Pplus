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
 * Class ULC_Fees
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULC_Fees extends JPanel implements ItemListener {

	private JCheckBox _adminPaymentLoads = null;

	private JCheckBox _paymentLoads = null;

	private JCheckBox _transactionFee = null;

	private JCheckBox _adminSurrenderPenality = null;

	private JCheckBox _surrenderPenality = null;

	private JCheckBox _adminPolicyLoads = null;

	private JCheckBox _policyLoads = null;

	private JCheckBox _adminAnniversaryLoads = null;

	private JCheckBox _anniversaryLoads = null;

	private HyperLinkLabel _paymentLoadsLink = null;

	private HyperLinkLabel _adminPaymentLoadsLink = null;

	private HyperLinkLabel _transactionFeeLink = null;

	private HyperLinkLabel _surrenderPenalityLink = null;

	private HyperLinkLabel _policyLoadsLink = null;

	private HyperLinkLabel _adminPolicyLoadsLink = null;

	private HyperLinkLabel _anniversaryLoadsLink = null;

	private HyperLinkLabel _adminAnniversaryLoadsLink = null;

	private HyperLinkLabel _adminSurrenderPenalityLink = null;

	private JPanel _mainPanel = null;

	public static final String PAYMENT_LOADS = "T019E";

	public static final String TRANSACTION_FEE = "T022X";

	public static final String SURRENDER_PENALITY_SPEC = "T032E";

	public static final String POLICY_INCREASE_LOADS = "T037E";

	public static final String ANNIVERSARY_LOADS = "T054E";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULC_Fees
	 */

	public ULC_Fees() {

		super();
		initialize();
	}

	/**
	 * Constructor ULC_Fees
	 *
	 * @param applet
	 */

	public ULC_Fees(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getAdminPaymentLoads() {

		if (_adminPaymentLoads == null) {
			try {
				_adminPaymentLoads = new JCheckBox();
				_adminPaymentLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminPaymentLoads;
	}

	private JCheckBox getPaymentLoads() {

		if (_paymentLoads == null) {
			try {
				_paymentLoads = new JCheckBox();
				_paymentLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _paymentLoads;
	}

	private JCheckBox getTransactionFee() {

		if (_transactionFee == null) {
			try {
				_transactionFee = new JCheckBox();
				_transactionFee.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _transactionFee;
	}

	private JCheckBox getAdminSurrenderPenality() {

		if (_adminSurrenderPenality == null) {
			try {
				_adminSurrenderPenality = new JCheckBox();
				_adminSurrenderPenality.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminSurrenderPenality;
	}

	private JCheckBox getSurrenderPenality() {

		if (_surrenderPenality == null) {
			try {
				_surrenderPenality = new JCheckBox();
				_surrenderPenality.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _surrenderPenality;
	}

	private JCheckBox getAdminPolicyLoads() {

		if (_adminPolicyLoads == null) {
			try {
				_adminPolicyLoads = new JCheckBox();
				_adminPolicyLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminPolicyLoads;
	}

	private JCheckBox getPolicyLoads() {

		if (_policyLoads == null) {
			try {
				_policyLoads = new JCheckBox();
				_policyLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _policyLoads;
	}

	private JCheckBox getAdminAnniversaryLoads() {

		if (_adminAnniversaryLoads == null) {
			try {
				_adminAnniversaryLoads = new JCheckBox();
				_adminAnniversaryLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminAnniversaryLoads;
	}

	private JCheckBox getAnniversaryLoads() {

		if (_anniversaryLoads == null) {
			try {
				_anniversaryLoads = new JCheckBox();
				_anniversaryLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _anniversaryLoads;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULC_Fees");
			add(getMainPanel());

		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private HyperLinkLabel getPaymentLoadsLink() {

		if (_paymentLoadsLink == null) {
			try {
				_paymentLoadsLink = new HyperLinkLabel("Current Sales Loads",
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
				        "Current Administrative Loads", _applet,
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
				        "Current Transaction Fee", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T022X.htm#TRX_FEE_AMT");
				_transactionFeeLink.setName("_transactionFeeLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _transactionFeeLink;
	}

	private HyperLinkLabel getSurrenderPenalityLink() {

		if (_surrenderPenalityLink == null) {
			try {
				_surrenderPenalityLink = new HyperLinkLabel(
				        "Current Sales Surrender Penalities", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T032E.htm");
				_surrenderPenalityLink.setName("_surrenderPenalityLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _surrenderPenalityLink;
	}

	private HyperLinkLabel getAdminSurrenderPenalityLink() {

		if (_adminSurrenderPenalityLink == null) {
			try {
				_adminSurrenderPenalityLink = new HyperLinkLabel(
				        "Current Administrative Surrender Penalities", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T032E.htm");
				_adminSurrenderPenalityLink
				        .setName("_adminSurrenderPenalityLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminSurrenderPenalityLink;

	}

	private HyperLinkLabel getPolicyLoadsLink() {

		if (_policyLoadsLink == null) {
			try {
				_policyLoadsLink = new HyperLinkLabel(
				        "Current Sales Loads on Increase", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T037E.htm");
				_policyLoadsLink.setName("_policyLoadsLink ");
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
				        "Administrative Sales Loads on Increase", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T037E.htm");
				_adminPolicyLoadsLink.setName("_adminPolicyLoadsLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminPolicyLoadsLink;

	}

	private HyperLinkLabel getAnniversaryLoadsLink() {

		if (_anniversaryLoadsLink == null) {
			try {
				_anniversaryLoadsLink = new HyperLinkLabel(
				        "Current Sales Anniversary Loads", _applet,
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
				        "Current Administrative Anniversary Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T054E.htm");
				_adminAnniversaryLoadsLink
				        .setName("_adminAnniversaryLoadsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminAnniversaryLoadsLink;

	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULC_Fees.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("salesPaymentLoadChk", getPaymentLoads());
		compMap.put("salesPaymentLoadLink", getPaymentLoadsLink());
		compMap.put("adminPaymentLoadChk", getAdminPaymentLoads());
		compMap.put("adminPaymentLoadLink", getAdminPaymentLoadsLink());
		compMap.put("feeOnTransactionChk", getTransactionFee());
		compMap.put("feeOnTransactionLink", getTransactionFeeLink());
		compMap.put("surrenderPenalitiesChk", getSurrenderPenality());
		compMap.put("surrenderPenalitiesLink", getSurrenderPenalityLink());
		compMap.put("adminSurrenderPenalityChk", getAdminSurrenderPenality());
		compMap.put("adminSurrenderPenalityLink",
		        getAdminSurrenderPenalityLink());
		compMap.put("policyLoadsChk", getPolicyLoads());
		compMap.put("policyLoadsLink", getPolicyLoadsLink());
		compMap.put("adminPolicyLoadsChk", getAdminPolicyLoads());
		compMap.put("adminPolicyLoadsLink", getAdminPolicyLoadsLink());
		compMap.put("anniversaryLoadsChk", getAnniversaryLoads());
		compMap.put("anniversaryLoadsLink", getAnniversaryLoadsLink());
		compMap.put("adminAnniversaryLoadsChk", getAdminAnniversaryLoads());
		compMap
		        .put("adminAnniversaryLoadsLink",
		                getAdminAnniversaryLoadsLink());
		return compMap;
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
				tables.add((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-S-B-U"));
			} else {
				tables
				        .remove((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-S-B-U"));
			}
		} else if (checkBox.equals(_adminPaymentLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-A-B-U"));
			} else {
				tables
				        .remove((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-A-B-U"));
			}
		} else if (checkBox.equals(_policyLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((POLICY_INCREASE_LOADS + "-1-"
				        + POLICY_INCREASE_LOADS + "-S-B-U"));
			} else {
				tables.remove((POLICY_INCREASE_LOADS + "-1-"
				        + POLICY_INCREASE_LOADS + "-S-B-U"));
			}
		} else if (checkBox.equals(_adminPolicyLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((POLICY_INCREASE_LOADS + "-1-"
				        + POLICY_INCREASE_LOADS + "-A-B-U"));
			} else {
				tables.remove((POLICY_INCREASE_LOADS + "-1-"
				        + POLICY_INCREASE_LOADS + "-A-B-U"));
			}
		} else if (checkBox.equals(_transactionFee)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "- -B-U"));
			} else {
				tables
				        .remove((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "- -B-U"));
			}
		} else if (checkBox.equals(_surrenderPenality)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((SURRENDER_PENALITY_SPEC + "-1-"
				        + SURRENDER_PENALITY_SPEC + "-S-B-U"));
			} else {
				tables.remove((SURRENDER_PENALITY_SPEC + "-1-"
				        + SURRENDER_PENALITY_SPEC + "-S-B-U"));
			}
		} else if (checkBox.equals(_adminSurrenderPenality)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((SURRENDER_PENALITY_SPEC + "-1-"
				        + SURRENDER_PENALITY_SPEC + "-A-B-U"));
			} else {
				tables.remove((SURRENDER_PENALITY_SPEC + "-1-"
				        + SURRENDER_PENALITY_SPEC + "-A-B-U"));
			}
		} else if (checkBox.equals(_anniversaryLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ANNIVERSARY_LOADS + "-1-" + ANNIVERSARY_LOADS + "-S-B-U"));
			} else {
				tables
				        .remove((ANNIVERSARY_LOADS + "-1-" + ANNIVERSARY_LOADS + "-S-B-U"));
			}
		} else if (checkBox.equals(_adminAnniversaryLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ANNIVERSARY_LOADS + "-1-" + ANNIVERSARY_LOADS + "-A-B-U"));
			} else {
				tables
				        .remove((ANNIVERSARY_LOADS + "-1-" + ANNIVERSARY_LOADS + "-A-B-U"));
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
		getSurrenderPenality().setSelected(false);
		getAdminSurrenderPenality().setSelected(false);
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
			JFrame frame = new JFrame();
			ULC_Fees aULC_Fees;

			aULC_Fees = new ULC_Fees();
			frame.setContentPane(aULC_Fees);
			frame.setSize(aULC_Fees.getSize());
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
			System.err.println("Exception occurred in main() of JPanel");
			exception.printStackTrace(System.out);
		}
	}
}
