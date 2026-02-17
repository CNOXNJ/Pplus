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
 * Class ULC_CostOfInsurance
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULC_CostOfInsurance extends JPanel implements ItemListener {

	private JCheckBox _specialClass = null;

	private JCheckBox _standardCost = null;

	private JCheckBox _adminRiskLoad = null;

	private JCheckBox _riskLoad = null;

	private JCheckBox _contagionFactor = null;

	private JCheckBox _percentGuaranteedCOI = null;

	private HyperLinkLabel _adminRiskLoadLbl = null;

	private HyperLinkLabel _salesRiskLoadLbl = null;

	private HyperLinkLabel _guaranteedCOILbl = null;

	private HyperLinkLabel _contagionFactorLbl = null;

	private HyperLinkLabel _specialClassLbl = null;

	private HyperLinkLabel _costOfRiskLbl = null;

	private JPanel _mainPanel = null;

	public static final String SPECIAL_CLASS = "T012X";

	public static final String STANDARD_COST = "T028E";

	public static final String RISK_LOAD = "T031E";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULC_CostOfInsurance
	 */

	public ULC_CostOfInsurance() {

		super();
		initialize();
	}

	/**
	 * Constructor ULC_CostOfInsurance
	 *
	 * @param applet
	 */

	public ULC_CostOfInsurance(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getSpecialClass() {

		if (_specialClass == null) {
			try {
				_specialClass = new JCheckBox();
				_specialClass.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _specialClass;
	}

	private JCheckBox getStandardCost() {

		if (_standardCost == null) {
			try {
				_standardCost = new JCheckBox();
				_standardCost.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _standardCost;
	}

	private JCheckBox getAdminRiskLoad() {

		if (_adminRiskLoad == null) {
			try {
				_adminRiskLoad = new JCheckBox();
				_adminRiskLoad.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminRiskLoad;
	}

	private JCheckBox getRiskLoad() {

		if (_riskLoad == null) {
			try {
				_riskLoad = new JCheckBox();
				_riskLoad.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _riskLoad;
	}

	private JCheckBox getContagionFactor() {

		if (_contagionFactor == null) {
			try {
				_contagionFactor = new JCheckBox();
				_contagionFactor.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _contagionFactor;
	}

	private JCheckBox getPercentGuaranteedCOI() {

		if (_percentGuaranteedCOI == null) {
			try {
				_percentGuaranteedCOI = new JCheckBox();
				_percentGuaranteedCOI.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _percentGuaranteedCOI;
	}

	private HyperLinkLabel getStandardCostLink() {

		if (_costOfRiskLbl == null) {
			try {
				_costOfRiskLbl = new HyperLinkLabel("Cost of Risk", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T028E.htm#");
				_costOfRiskLbl.setName("costOfRiskLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _costOfRiskLbl;
	}

	private HyperLinkLabel getAdminRiskLoadLink() {

		if (_adminRiskLoadLbl == null) {
			try {
				_adminRiskLoadLbl = new HyperLinkLabel(
				        "Current Administrative Risk Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm#");
				_adminRiskLoadLbl.setName("adminRiskLoadLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminRiskLoadLbl;
	}

	private HyperLinkLabel getRiskLoadLink() {

		if (_salesRiskLoadLbl == null) {
			try {
				_salesRiskLoadLbl = new HyperLinkLabel(
				        "Current Sales Risk Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm#");
				_salesRiskLoadLbl.setName("salesRiskLoadLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _salesRiskLoadLbl;
	}

	private HyperLinkLabel getPercentGuaranteedCOILink() {

		if (_guaranteedCOILbl == null) {
			try {
				_guaranteedCOILbl = new HyperLinkLabel(
				        "Percent of Guaranteed COI", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm#");
				_guaranteedCOILbl.setName("guaranteedCOILbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _guaranteedCOILbl;
	}

	private HyperLinkLabel getContagionFactorLink() {

		if (_contagionFactorLbl == null) {
			try {
				_contagionFactorLbl = new HyperLinkLabel("Contagion Factor",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm#CONTAGION_FACTOR");
				_contagionFactorLbl.setName("contagionFactorLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _contagionFactorLbl;
	}

	private HyperLinkLabel getSpecialClassLink() {

		if (_specialClassLbl == null) {
			try {
				_specialClassLbl = new HyperLinkLabel(
				        "Sub-Standard Table Ratings", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T012X.htm#");
				_specialClassLbl.setName("specialClassLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _specialClassLbl;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULC_CostOfInsurance");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULC_CostOfInsurance.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("costOfRiskChk", getStandardCost());
		compMap.put("costOfRiskLink", getStandardCostLink());
		compMap.put("salesRiskLoadChk", getRiskLoad());
		compMap.put("salesRiskLoadLink", getRiskLoadLink());
		compMap.put("adminRiskLoadChk", getAdminRiskLoad());
		compMap.put("adminRiskLoadLink", getAdminRiskLoadLink());
		compMap.put("guaranteedCOIChk", getPercentGuaranteedCOI());
		compMap.put("guaranteedCOILink", getPercentGuaranteedCOILink());
		compMap.put("contagionFactorChk", getContagionFactor());
		compMap.put("contagionFactorLink", getContagionFactorLink());
		compMap.put("subStndTblRatingChk", getSpecialClass());
		compMap.put("subStndTblRatingLink", getSpecialClassLink());
		return compMap;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_specialClass)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "- -B-U"));
			} else {
				tables
				        .remove((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "- -B-U"));
			}
		} else if (checkBox.equals(_standardCost)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((STANDARD_COST + "-1-" + STANDARD_COST + "- -B-U"));
			} else {
				tables
				        .remove((STANDARD_COST + "-1-" + STANDARD_COST + "- -B-U"));
			}
		} else if (checkBox.equals(_contagionFactor)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-Q-B-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-Q-B-U"));
			}
		} else if (checkBox.equals(_percentGuaranteedCOI)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-J-B-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-J-B-U"));
			}
		} else if (checkBox.equals(_riskLoad)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-S-B-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-S-B-U"));
			}
		} else if (checkBox.equals(_adminRiskLoad)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-A-B-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-A-B-U"));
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

		getContagionFactor().setSelected(false);
		getPercentGuaranteedCOI().setSelected(false);
		getSpecialClass().setSelected(false);
		getStandardCost().setSelected(false);
		getRiskLoad().setSelected(false);
		getAdminRiskLoad().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			ULC_CostOfInsurance aULC_CostOfInsurance;

			aULC_CostOfInsurance = new ULC_CostOfInsurance();
			frame.setContentPane(aULC_CostOfInsurance);
			frame.setSize(aULC_CostOfInsurance.getSize());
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
