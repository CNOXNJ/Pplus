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
 * Class ULR_DeathBenefit
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULR_DeathBenefit extends JPanel implements ItemListener {

	private JCheckBox _maleDBUValues = null;

	private JCheckBox _femaleDBUValues = null;

	private JCheckBox _childDBUValues = null;

	private HyperLinkLabel _maleSpouseLink = null;

	private HyperLinkLabel _femaleSpouseLink = null;

	private HyperLinkLabel _childRiderLink = null;

	private JPanel _mainPanel = null;

	public static final String DEATH_BENEFIT_UNIT_VALUES = "T085X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULR_DeathBenefit
	 */

	public ULR_DeathBenefit() {

		super();
		initialize();
	}

	/**
	 * Constructor ULR_DeathBenefit
	 *
	 * @param applet
	 */

	public ULR_DeathBenefit(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getMaleDBUValues() {

		if (_maleDBUValues == null) {
			try {
				_maleDBUValues = new JCheckBox();
				_maleDBUValues.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _maleDBUValues;
	}

	private JCheckBox getFemaleDBUValues() {

		if (_femaleDBUValues == null) {
			try {
				_femaleDBUValues = new JCheckBox();
				_femaleDBUValues.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _femaleDBUValues;
	}

	private JCheckBox getChildDBUValues() {

		if (_childDBUValues == null) {
			try {
				_childDBUValues = new JCheckBox();
				_childDBUValues.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _childDBUValues;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULR_DeathBenefit.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private HyperLinkLabel getMaleSposueLink() {

		if (_maleSpouseLink == null) {
			try {
				_maleSpouseLink = new HyperLinkLabel(
				        "Death Benefit Unit Values", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T085X.htm#DTH_BNFT_UNIT_VAL");
				_maleSpouseLink.setName("maleSpouseLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _maleSpouseLink;
	}

	private HyperLinkLabel getFemaleSposueLink() {

		if (_femaleSpouseLink == null) {
			try {
				_femaleSpouseLink = new HyperLinkLabel(
				        "Death Benefit Unit Values", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T085X.htm#DTH_BNFT_UNIT_VAL");
				_femaleSpouseLink.setName("femaleSpouseLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _femaleSpouseLink;
	}

	private HyperLinkLabel getChildRiderLink() {

		if (_childRiderLink == null) {
			try {
				_childRiderLink = new HyperLinkLabel(
				        "Death Benefit Unit Values", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T085X.htm#DTH_BNFT_UNIT_VAL");
				_childRiderLink.setName("_childRiderLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _childRiderLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("maleSpouseChk", getMaleDBUValues());
		compMap.put("maleSpouseLink", getMaleSposueLink());
		compMap.put("femaleSpouseChk", getFemaleDBUValues());
		compMap.put("femaleSpouseLink", getFemaleSposueLink());
		compMap.put("childRiderChk", getChildDBUValues());
		compMap.put("childRiderLink", getChildRiderLink());

		return compMap;
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULR_DeathBenefit");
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

		if (checkBox.equals(_childDBUValues)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "-K-R-U"));
			} else {
				tables.remove((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "-K-R-U"));
			}
		} else if (checkBox.equals(_femaleDBUValues)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "-J-R-U"));
			} else {
				tables.remove((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "-J-R-U"));
			}
		} else if (checkBox.equals(_maleDBUValues)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "-I-R-U"));
			} else {
				tables.remove((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "-I-R-U"));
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

		getFemaleDBUValues().setSelected(false);
		getMaleDBUValues().setSelected(false);
		getChildDBUValues().setSelected(false);
	}

}
