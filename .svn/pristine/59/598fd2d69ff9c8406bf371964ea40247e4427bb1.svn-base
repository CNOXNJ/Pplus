/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.annuity;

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
 * Class AC_Fees
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AC_Fees extends JPanel implements ItemListener {

	private JCheckBox _paymentLoads = null;

	private JCheckBox _adminPaymentLoads = null;

	private JCheckBox _SECPaymentLoads = null;

	private JCheckBox _transactionFee = null;

	private JCheckBox _surrenderPenality = null;

	private JCheckBox _adminCharges = null;

	private JCheckBox _salesCharges = null;

	private HyperLinkLabel _paymentLoadsLink = null;

	private HyperLinkLabel _adminPaymentLoadsLink = null;

	private HyperLinkLabel _SECPaymentLoadsLink = null;

	private HyperLinkLabel _transactionFeeLink = null;

	private HyperLinkLabel _surrenderPenalityLink = null;

	private HyperLinkLabel _adminChargesLink = null;

	private HyperLinkLabel _salesChargesLink = null;

	public static final String PAYMENT_LOADS = "TA19F";

	public static final String TRANSACTION_FEE = "TA22F";

	public static final String SURRENDER_PENALITY_SPEC = "TAB1F";

	public static final String ADMIN_SALES_CHARGES = "TAB3F";

	private JPanel _mainPanel = null;

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor AC_Fees
	 */

	public AC_Fees() {

		super();
		initialize();
	}

	/**
	 * Constructor AC_Fees
	 *
	 * @param applet
	 */

	public AC_Fees(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getAdminPaymentLoads() {

		if (_adminPaymentLoads == null) {
			try {
				_adminPaymentLoads = new JCheckBox();
				_adminPaymentLoads.addItemListener(this);
			} catch (Throwable ivjExc) {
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

			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _paymentLoads;
	}

	private JCheckBox getSECPaymentLoads() {

		if (_SECPaymentLoads == null) {
			try {
				_SECPaymentLoads = new JCheckBox();
				_SECPaymentLoads.addItemListener(this);

			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _SECPaymentLoads;
	}

	private JCheckBox getTransactionFee() {

		if (_transactionFee == null) {
			try {
				_transactionFee = new JCheckBox();
				_transactionFee.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _transactionFee;
	}

	private JCheckBox getSurrenderPenality() {

		if (_surrenderPenality == null) {
			try {
				_surrenderPenality = new JCheckBox();
				_surrenderPenality.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _surrenderPenality;
	}

	private JCheckBox getAdminCharges() {

		if (_adminCharges == null) {
			try {
				_adminCharges = new JCheckBox();
				_adminCharges.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminCharges;
	}

	private JCheckBox getSalesCharges() {

		if (_salesCharges == null) {
			try {
				_salesCharges = new JCheckBox();
				_salesCharges.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _salesCharges;
	}

	private HyperLinkLabel getPaymentLoadsLink() {

		if (_paymentLoadsLink == null) {
			try {
				_paymentLoadsLink = new HyperLinkLabel("Sales Payment Loads",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TA19F.htm");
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
				        "Administrative Payment Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TA19F.htm");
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
				        "Fees on Transactions", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TA22F.htm");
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
				        "Surrender Penalities", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAB1F.htm");
				_surrenderPenalityLink.setName("_surrenderPenalityLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _surrenderPenalityLink;
	}

	private HyperLinkLabel getAdminChargesLink() {

		if (_adminChargesLink == null) {
			try {
				_adminChargesLink = new HyperLinkLabel(
				        "Administrative Charges", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAB3F.htm");
				_adminChargesLink.setName("_adminChargesLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminChargesLink;
	}

	private HyperLinkLabel getSalesChargesLink() {

		if (_salesChargesLink == null) {
			try {
				_salesChargesLink = new HyperLinkLabel("Sales Charges",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAB3F.htm");
				_salesChargesLink.setName("_salesChargesLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _salesChargesLink;
	}

	private HyperLinkLabel getSECPaymentLoadsLink() {

		if (_SECPaymentLoadsLink == null) {
			try {
				_SECPaymentLoadsLink = new HyperLinkLabel("SEC Maximum Loads",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TA19F.htm");
				_SECPaymentLoadsLink.setName("_SECPaymentLoadsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _SECPaymentLoadsLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("AC_Fees.pls.txt"), initMap());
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
		compMap.put("adminChargesChk", getAdminCharges());
		compMap.put("adminChargesLink", getAdminChargesLink());
		compMap.put("salesChargesChk", getSalesCharges());
		compMap.put("salesChargesLink", getSalesChargesLink());
		compMap.put("secMaxLoadsChk", getSECPaymentLoads());
		compMap.put("secMaxLoadsLink", getSECPaymentLoadsLink());
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {
		try {
			tables = new ArrayList<String>();
			setName("AC_Fees");
			add(getMainPanel());
		} catch (Throwable ivjExc) {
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
				tables.add((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-S-B-A"));
			} else {
				tables
				        .remove((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-S-B-A"));
			}
		} else if (checkBox.equals(_adminPaymentLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-A-B-A"));
			} else {
				tables
				        .remove((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-A-B-A"));
			}
		} else if (checkBox.equals(_SECPaymentLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-B-B-A"));
			} else {
				tables
				        .remove((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "-B-B-A"));
			}
		} else if (checkBox.equals(_transactionFee)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "- -B-A"));
			} else {
				tables
				        .remove((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "- -B-A"));
			}
		} else if (checkBox.equals(_surrenderPenality)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((SURRENDER_PENALITY_SPEC + "-1-"
				        + SURRENDER_PENALITY_SPEC + "- -B-A"));
			} else {
				tables.remove((SURRENDER_PENALITY_SPEC + "-1-"
				        + SURRENDER_PENALITY_SPEC + "- -B-A"));
			}
		} else if (checkBox.equals(_adminCharges)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ADMIN_SALES_CHARGES + "-1-" + ADMIN_SALES_CHARGES + "-A-B-A"));
			} else {
				tables.remove((ADMIN_SALES_CHARGES + "-1-"
				        + ADMIN_SALES_CHARGES + "-A-B-A"));
			}
		} else if (checkBox.equals(_salesCharges)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ADMIN_SALES_CHARGES + "-1-" + ADMIN_SALES_CHARGES + "-S-B-A"));
			} else {
				tables.remove((ADMIN_SALES_CHARGES + "-1-"
				        + ADMIN_SALES_CHARGES + "-S-B-A"));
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
		getAdminCharges().setSelected(false);
		getSalesCharges().setSelected(false);
		getSECPaymentLoads().setSelected(false);
		getTransactionFee().setSelected(false);
		getSurrenderPenality().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			AC_Fees aClonePlan;

			aClonePlan = new AC_Fees();
			frame.setContentPane(aClonePlan);
			frame.setSize(aClonePlan.getSize());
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
