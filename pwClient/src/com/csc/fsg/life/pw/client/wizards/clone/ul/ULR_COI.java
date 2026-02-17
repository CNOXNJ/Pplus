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
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class ULR_COI
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULR_COI extends JPanel implements ItemListener {

	private JCheckBox _adminRiskLoad = null;

	private JCheckBox _salesRiskLoad = null;

	private JCheckBox _guaranteedCOI = null;

	private JCheckBox _contagionFactor = null;

	private JCheckBox _tableRating = null;

	private JCheckBox _spouseCostOfRisk = null;

	private JCheckBox _spouseTableRating = null;

	private JCheckBox _costOfRisk = null;

	private HyperLinkLabel _adminRiskLoadLbl = null;

	private HyperLinkLabel _salesRiskLoadLbl = null;

	private HyperLinkLabel _guaranteedCOILbl = null;

	private HyperLinkLabel _contagionFactorLbl = null;

	private HyperLinkLabel _tableRatingLbl = null;

	private HyperLinkLabel _spouseCostOfRiskLbl = null;

	private HyperLinkLabel _spouseTableRatingLbl = null;

	private HyperLinkLabel _costOfRiskLbl = null;

	private JPanel _mainPanel = null;

	public static final String STANDARD_CLASS = "T028E";

	public static final String RISK_LOAD = "T031E";

	public static final String SPECIAL_CLASS = "T012X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULR_COI
	 */

	public ULR_COI() {

		super();
		initialize();
	}

	/**
	 * Constructor ULR_COI
	 *
	 * @param applet
	 */

	public ULR_COI(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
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

	private JCheckBox getSalesRiskLoad() {

		if (_salesRiskLoad == null) {
			try {
				_salesRiskLoad = new JCheckBox();
				_salesRiskLoad.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _salesRiskLoad;
	}

	private JCheckBox getGuaranteedCOI() {

		if (_guaranteedCOI == null) {
			try {
				_guaranteedCOI = new JCheckBox();
				_guaranteedCOI.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _guaranteedCOI;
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

	private JCheckBox getTableRating() {

		if (_tableRating == null) {
			try {
				_tableRating = new JCheckBox();
				_tableRating.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _tableRating;
	}

	private JCheckBox getSpouseCostOfRisk() {

		if (_spouseCostOfRisk == null) {
			try {
				_spouseCostOfRisk = new JCheckBox();
				_spouseCostOfRisk.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _spouseCostOfRisk;
	}

	private JCheckBox getSpouseTableRating() {

		if (_spouseTableRating == null) {
			try {
				_spouseTableRating = new JCheckBox();
				_spouseTableRating.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _spouseTableRating;
	}

	private JCheckBox getCostOfRisk() {

		if (_costOfRisk == null) {
			try {
				_costOfRisk = new JCheckBox();
				_costOfRisk.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _costOfRisk;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULR_COI");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

	}

	private HyperLinkLabel getCostOfRiskLink() {

		if (_costOfRiskLbl == null) {
			try {
				_costOfRiskLbl = new HyperLinkLabel("Cost of Risk", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T028E.htm");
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
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm");
				_adminRiskLoadLbl.setName("adminRiskLoadLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminRiskLoadLbl;
	}

	private HyperLinkLabel getSalesRiskLoadLink() {

		if (_salesRiskLoadLbl == null) {
			try {
				_salesRiskLoadLbl = new HyperLinkLabel(
				        "Current Sales Risk Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm");
				_salesRiskLoadLbl.setName("salesRiskLoadLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _salesRiskLoadLbl;
	}

	private HyperLinkLabel getGuaranteedCOILink() {

		if (_guaranteedCOILbl == null) {
			try {
				_guaranteedCOILbl = new HyperLinkLabel(
				        "Percent of Guaranteed COI", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm");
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
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T031E.htm");
				_contagionFactorLbl.setName("contagionFactorLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _contagionFactorLbl;
	}

	private HyperLinkLabel getTableRatingLink() {

		if (_tableRatingLbl == null) {
			try {
				_tableRatingLbl = new HyperLinkLabel(
				        "Sub-Standard Table Ratings", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T012X.htm");
				_tableRatingLbl.setName("tableRatingLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _tableRatingLbl;
	}

	private HyperLinkLabel getSpouseCostOfRiskLink() {

		if (_spouseCostOfRiskLbl == null) {
			try {
				_spouseCostOfRiskLbl = new HyperLinkLabel(
				        "Spouse Cost of Risk", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T028E.htm");
				_spouseCostOfRiskLbl.setName("spouseCostOfRiskLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _spouseCostOfRiskLbl;
	}

	private HyperLinkLabel getSpouseTableRatingLink() {

		if (_spouseTableRatingLbl == null) {
			try {
				_spouseTableRatingLbl = new HyperLinkLabel(
				        "Spouse Sub-Standard Table Ratings", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T012X.htm");
				_spouseTableRatingLbl.setName("spouseTableRatingLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _spouseTableRatingLbl;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("costOfRiskChk", getCostOfRisk());
		compMap.put("costOfRiskLink", getCostOfRiskLink());
		compMap.put("adminRiskLoadChk", getAdminRiskLoad());
		compMap.put("adminRiskLoadLink", getAdminRiskLoadLink());
		compMap.put("salesRiskLoadChk", getSalesRiskLoad());
		compMap.put("salesRiskLoadLink", getSalesRiskLoadLink());
		compMap.put("guaranteedCOIChk", getGuaranteedCOI());
		compMap.put("guaranteedCOILink", getGuaranteedCOILink());
		compMap.put("contagionFactorChk", getContagionFactor());
		compMap.put("contagionFactorLink", getContagionFactorLink());
		compMap.put("subStndTblRatingChk", getTableRating());
		compMap.put("subStndTblRatingLink", getTableRatingLink());
		compMap.put("spouseCostOfRiskChk", getSpouseCostOfRisk());
		compMap.put("spouseCostOfRiskLink", getSpouseCostOfRiskLink());
		compMap.put("spouseSubStndTblRatingChk", getSpouseTableRating());
		compMap.put("spouseSubStndTblRatingLink", getSpouseTableRatingLink());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULR_COI.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_adminRiskLoad)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-A-R-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-A-R-U"));
			}
		} else if (checkBox.equals(_salesRiskLoad)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-S-R-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-S-R-U"));
			}
		} else if (checkBox.equals(_guaranteedCOI)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-J-R-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-J-R-U"));
			}
		} else if (checkBox.equals(_contagionFactor)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RISK_LOAD + "-1-" + RISK_LOAD + "-Q-R-U"));
			} else {
				tables.remove((RISK_LOAD + "-1-" + RISK_LOAD + "-Q-R-U"));
			}
		} else if (checkBox.equals(_tableRating)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "- -R-U"));
			} else {
				tables
				        .remove((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "- -R-U"));
			}
		} else if (checkBox.equals(_spouseCostOfRisk)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((STANDARD_CLASS + "-1-" + STANDARD_CLASS + "-H-R-U"));
			} else {
				tables
				        .remove((STANDARD_CLASS + "-1-" + STANDARD_CLASS + "-H-R-U"));
			}
		} else if (checkBox.equals(_spouseTableRating)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "-H-R-U"));
			} else {
				tables
				        .remove((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "-H-R-U"));
			}
		} else if (checkBox.equals(_costOfRisk)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((STANDARD_CLASS + "-1-" + STANDARD_CLASS + "- -R-U"));
			} else {
				tables
				        .remove((STANDARD_CLASS + "-1-" + STANDARD_CLASS + "- -R-U"));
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

		getAdminRiskLoad().setSelected(false);
		getContagionFactor().setSelected(false);
		getCostOfRisk().setSelected(false);
		getGuaranteedCOI().setSelected(false);
		getSalesRiskLoad().setSelected(false);

		getSpouseCostOfRisk().setSelected(false);
		getSpouseTableRating().setSelected(false);
		getTableRating().setSelected(false);
	}

}
