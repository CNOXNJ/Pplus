/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.payout;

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
import com.csc.fsg.life.pw.client.wizards.clone.IWizardOptionalPanel;

/* Modifications: T0091 */

/**
 * Class PAY_Fees
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PAY_Fees extends JPanel implements ItemListener,
        IWizardOptionalPanel {

	private JCheckBox _setupFees = null;

	private JCheckBox _transactionFee = null;

	private JCheckBox _surrenderPenality = null;

	private HyperLinkLabel _setupFeesLink = null;

	private HyperLinkLabel _transactionFeeLink = null;

	private HyperLinkLabel _surrenderPenalityLink = null;

	public static final String PAYMENT_LOADS = "TA19F";

	public static final String TRANSACTION_FEE = "TA22F";

	public static final String SURRENDER_PENALITY_SPEC = "TAB1F";

	public static final String SURRENDER_PENALITY_CALC = "TAB2F";

	public static final String SURRENDER_WITHDRAWAL_LIMITS = "TA33F";

	private JPanel _mainPanel = null;

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor PAY_Fees
	 */

	public PAY_Fees() {

		super();
		initialize();
	}

	/**
	 * Constructor PAY_Fees
	 *
	 * @param applet
	 */

	public PAY_Fees(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getSetupFees() {

		if (_setupFees == null) {
			try {
				_setupFees = new JCheckBox();
				_setupFees.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _setupFees;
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

	private HyperLinkLabel getSetupFeesLink() {

		if (_setupFeesLink == null) {
			try {
				_setupFeesLink = new HyperLinkLabel("Sales Payment Loads",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TA19F.htm");
				_setupFeesLink.setName("_setupFeesLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _setupFeesLink;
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

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("PAY_Fees.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("setupFeesChk", getSetupFees());
		compMap.put("setupFeesLink", getSetupFeesLink());
		compMap.put("feeOnTransactionChk", getTransactionFee());
		compMap.put("feeOnTransactionLink", getTransactionFeeLink());
		compMap.put("surrenderPenalitiesChk", getSurrenderPenality());
		compMap.put("surrenderPenalitiesLink", getSurrenderPenalityLink());
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {
		try {
			tables = new ArrayList<String>();
			setName("PAY_Fees");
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

		if (checkBox.equals(_setupFees)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "- -W-A"));
			} else {
				tables
				        .remove((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "- -W-A"));
			}
		} else if (checkBox.equals(_transactionFee)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "- -W-A"));
			} else {
				tables
				        .remove((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "- -W-A"));
			}
		} else if (checkBox.equals(_surrenderPenality)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((SURRENDER_PENALITY_SPEC + "-1-"
				        + SURRENDER_PENALITY_SPEC + "- -W-A"));
				tables.add((SURRENDER_PENALITY_SPEC + "-2-"
				        + SURRENDER_PENALITY_CALC + "- -W-A"));
				tables.add((SURRENDER_PENALITY_SPEC + "-2-"
				        + SURRENDER_WITHDRAWAL_LIMITS + "- -W-A"));
			} else {
				tables.remove((SURRENDER_PENALITY_SPEC + "-1-"
				        + SURRENDER_PENALITY_SPEC + "- -W-A"));
				tables.remove((SURRENDER_PENALITY_SPEC + "-2-"
				        + SURRENDER_PENALITY_CALC + "- -W-A"));
				tables.remove((SURRENDER_PENALITY_SPEC + "-2-"
				        + SURRENDER_WITHDRAWAL_LIMITS + "- -W-A"));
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

		getSetupFees().setSelected(false);
		getTransactionFee().setSelected(false);
		getSurrenderPenality().setSelected(false);
	}

	public String getCategory() {
		return "Fees, Loads and Charges Information";
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			PAY_Fees aClonePlan;

			aClonePlan = new PAY_Fees();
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
