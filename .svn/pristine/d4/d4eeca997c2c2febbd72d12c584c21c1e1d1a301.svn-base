/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.Trad;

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
 * Class TLR_PaidAddition
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLR_PaidAddition extends JPanel implements ItemListener {

	private JCheckBox _paymentLoads = null;

	private JCheckBox _definitionCashValue = null;

	private JCheckBox _surrenderWithdrawal = null;

	private JCheckBox _netSinglePremium = null;

	private JCheckBox _deathBenefit = null;

	public static final String PAYMENT_LOADS = "TT19T";

	public static final String SURRENDER_WITHDRAWAL = "TT33T";

	public static final String NET_SINGLE_PREMIUM = "TT67T";

	public static final String DEATH_BENEFIT_UNIT_VALUES = "T085X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private JPanel _mainPanel = null;

	private HyperLinkLabel _paymentLoadsLbl = null;

	private HyperLinkLabel _definitionCashValueLbl = null;

	private HyperLinkLabel _surrenderWithdrawalLbl = null;

	private HyperLinkLabel _netSinglePremiumLbl = null;

	private HyperLinkLabel _deathBenefitLbl = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLR_PaidAddition
	 */

	public TLR_PaidAddition() {

		super();
		initialize();
	}

	/**
	 * Constructor TLR_PaidAddition
	 *
	 * @param applet
	 */

	public TLR_PaidAddition(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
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

	private JCheckBox getDeathBenefit() {

		if (_deathBenefit == null) {
			try {
				_deathBenefit = new JCheckBox();
				_deathBenefit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _deathBenefit;
	}

	private JCheckBox getDefinitionCashValue() {

		if (_definitionCashValue == null) {
			try {
				_definitionCashValue = new JCheckBox();
				_definitionCashValue.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _definitionCashValue;
	}

	private JCheckBox getSurrenderWithdrawal() {

		if (_surrenderWithdrawal == null) {
			try {
				_surrenderWithdrawal = new JCheckBox();
				_surrenderWithdrawal.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _surrenderWithdrawal;
	}

	private JCheckBox getNetSinglePremium() {

		if (_netSinglePremium == null) {
			try {
				_netSinglePremium = new JCheckBox();
				_netSinglePremium.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _netSinglePremium;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("loadsChk", getPaymentLoads());
		compMap.put("loadsLink", getPaymentLoadsLbl());
		compMap.put("surrenderProcessingChk", getSurrenderWithdrawal());
		compMap.put("surrenderProcessingLink", getSurrenderWithdrawalLbl());
		compMap.put("netPremiumChk", getNetSinglePremium());
		compMap.put("netPremiumLink", getNetSinglePremiumLbl());
		compMap.put("cashValueChk", getDefinitionCashValue());
		compMap.put("cashValueLink", getDefinitionCashValueLbl());
		compMap.put("deathBenefitChk", getDeathBenefit());
		compMap.put("deathBenefitLink", getDeathBenefitLbl());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLR_PaidAddition.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private HyperLinkLabel getPaymentLoadsLbl() {

		if (_paymentLoadsLbl == null) {
			try {
				_paymentLoadsLbl = new HyperLinkLabel("Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT19T.htm");
				_paymentLoadsLbl.setName("paymentLoadsLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _paymentLoadsLbl;
	}

	private HyperLinkLabel getSurrenderWithdrawalLbl() {

		if (_surrenderWithdrawalLbl == null) {
			try {
				_surrenderWithdrawalLbl = new HyperLinkLabel(
				        "Surrender Processing", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT33T.htm");
				_surrenderWithdrawalLbl.setName("surrenderWithdrawalLbl ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _surrenderWithdrawalLbl;
	}

	private HyperLinkLabel getNetSinglePremiumLbl() {

		if (_netSinglePremiumLbl == null) {
			try {
				_netSinglePremiumLbl = new HyperLinkLabel("Net Single Premium",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT67T.htm");
				_netSinglePremiumLbl.setName("netSinglePremiumLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _netSinglePremiumLbl;
	}

	private HyperLinkLabel getDefinitionCashValueLbl() {

		if (_definitionCashValueLbl == null) {
			try {
				_definitionCashValueLbl = new HyperLinkLabel("Cash Value",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT67T.htm");
				_definitionCashValueLbl.setName("definitionCashValueLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _definitionCashValueLbl;
	}

	private HyperLinkLabel getDeathBenefitLbl() {

		if (_deathBenefitLbl == null) {
			try {
				_deathBenefitLbl = new HyperLinkLabel("Death Benefit Values",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB8T.htm");
				_deathBenefitLbl.setName("deathBenefitLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _deathBenefitLbl;
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLR_PaidAddition");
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
				tables.add((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "- -R-T"));
			} else {
				tables
				        .remove((PAYMENT_LOADS + "-1-" + PAYMENT_LOADS + "- -R-T"));
			}
		} else if (checkBox.equals(_definitionCashValue)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((NET_SINGLE_PREMIUM + "-1-" + NET_SINGLE_PREMIUM + "-C-R-T"));
			} else {
				tables
				        .remove((NET_SINGLE_PREMIUM + "-1-"
				                + NET_SINGLE_PREMIUM + "-C-R-T"));
			}
		} else if (checkBox.equals(_surrenderWithdrawal)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((SURRENDER_WITHDRAWAL + "-1-"
				                + SURRENDER_WITHDRAWAL + "- -R-T"));
			} else {
				tables.remove((SURRENDER_WITHDRAWAL + "-1-"
				        + SURRENDER_WITHDRAWAL + "- -R-T"));
			}
		} else if (checkBox.equals(_netSinglePremium)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((NET_SINGLE_PREMIUM + "-1-" + NET_SINGLE_PREMIUM + "- -R-T"));
			} else {
				tables
				        .remove((NET_SINGLE_PREMIUM + "-1-"
				                + NET_SINGLE_PREMIUM + "- -R-T"));
			}
		} else if (checkBox.equals(_deathBenefit)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "- -R-T"));
			} else {
				tables.remove((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "- -R-T"));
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

		getDeathBenefit().setSelected(false);
		getDefinitionCashValue().setSelected(false);
		getNetSinglePremium().setSelected(false);
		getPaymentLoads().setSelected(false);
		getSurrenderWithdrawal().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLR_PaidAddition aPaidAddition;

			aPaidAddition = new TLR_PaidAddition();
			frame.setContentPane(aPaidAddition);
			frame.setSize(aPaidAddition.getSize());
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
