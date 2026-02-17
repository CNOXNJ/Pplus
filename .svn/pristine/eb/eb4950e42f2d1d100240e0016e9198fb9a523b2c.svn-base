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
 * Class AC_Tax
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AC_Tax extends JPanel implements ItemListener {

	private JCheckBox _localAnnuityTax = null;

	private JCheckBox _stateAnnuityTax = null;

	private JCheckBox _taxWithHold = null;

	private JCheckBox _withHoldingTax = null;

	private JCheckBox _canadianTax = null;

	private JCheckBox _canadianFactors = null;

	private HyperLinkLabel _localAnnuityTaxLink = null;

	private HyperLinkLabel _stateAnnuityTaxLink = null;

	private HyperLinkLabel _taxWithHoldLink = null;

	private HyperLinkLabel _withHoldingTaxLink = null;

	private HyperLinkLabel _canadianTaxLink = null;

	private HyperLinkLabel _canadianFactorsLink = null;

	private JPanel _mainPanel = null;

	public static final String ANNUITY_TAXES = "TAB6F";

	public static final String TAX_WITH_HOLDING_SPEC = "TAD1F";

	public static final String WITH_HOLDING_TAX_SPEC = "TXW1X";

	public static final String CANADIAN_TAX = "TAC1F";

	public static final String CANADIAN_FACTORS = "TAC2F";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor AC_Tax
	 */

	public AC_Tax() {

		super();
		initialize();
	}

	/**
	 * Constructor AC_Tax
	 *
	 * @param applet
	 */

	public AC_Tax(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getLocalAnnuityTax() {

		if (_localAnnuityTax == null) {
			try {
				_localAnnuityTax = new JCheckBox();
				_localAnnuityTax.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _localAnnuityTax;
	}

	private JCheckBox getStateAnnuityTax() {

		if (_stateAnnuityTax == null) {
			try {
				_stateAnnuityTax = new JCheckBox();
				_stateAnnuityTax.addItemListener(this);

			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _stateAnnuityTax;
	}

	private JCheckBox getTaxWithHold() {

		if (_taxWithHold == null) {
			try {
				_taxWithHold = new JCheckBox();
				_taxWithHold.addItemListener(this);

			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _taxWithHold;
	}

	private JCheckBox getWithHoldingTax() {

		if (_withHoldingTax == null) {
			try {
				_withHoldingTax = new JCheckBox();
				_withHoldingTax.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _withHoldingTax;
	}

	private JCheckBox getCanadianTax() {

		if (_canadianTax == null) {
			try {
				_canadianTax = new JCheckBox();
				_canadianTax.addItemListener(this);

			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _canadianTax;
	}

	private JCheckBox getCanadianFactors() {

		if (_canadianFactors == null) {
			try {
				_canadianFactors = new JCheckBox();
				_canadianFactors.addItemListener(this);

			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _canadianFactors;
	}

	private HyperLinkLabel getLocalAnnuityTaxLink() {

		if (_localAnnuityTaxLink == null) {
			try {
				_localAnnuityTaxLink = new HyperLinkLabel("Local Taxes",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAB6F.htm");
				_localAnnuityTaxLink.setName("_localAnnuityTaxLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _localAnnuityTaxLink;
	}

	private HyperLinkLabel getStateAnnuityTaxLink() {

		if (_stateAnnuityTaxLink == null) {
			try {
				_stateAnnuityTaxLink = new HyperLinkLabel("State Taxes",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAB6F.htm");
				_stateAnnuityTaxLink.setName("_stateAnnuityTaxLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _stateAnnuityTaxLink;
	}

	private HyperLinkLabel getTaxWithHoldLink() {

		if (_taxWithHoldLink == null) {
			try {
				_taxWithHoldLink = new HyperLinkLabel("Federal Withholding",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAD1F.htm");
				_taxWithHoldLink.setName("_taxWithHoldLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _taxWithHoldLink;
	}

	private HyperLinkLabel getWithHoldingTaxLink() {

		if (_withHoldingTaxLink == null) {
			try {
				_withHoldingTaxLink = new HyperLinkLabel(
				        "Withholding tax rates", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAB9F.htm");
				_withHoldingTaxLink.setName("_withHoldingTaxLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _withHoldingTaxLink;
	}

	private HyperLinkLabel getCanadianTaxLink() {

		if (_canadianTaxLink == null) {
			try {
				_canadianTaxLink = new HyperLinkLabel(
				        "Tax on partial and full dispositions", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAC1F.htm");
				_canadianTaxLink.setName("_canadianTaxLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _canadianTaxLink;
	}

	private HyperLinkLabel getCanadianFactorsLink() {

		if (_canadianFactorsLink == null) {
			try {
				_canadianFactorsLink = new HyperLinkLabel(
				        "Minimum and Maximum tabular values", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAC2F.htm");
				_canadianFactorsLink.setName("_canadianFactorsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _canadianFactorsLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("AC_Tax.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("localTaxChk", getLocalAnnuityTax());
		compMap.put("localTaxLink", getLocalAnnuityTaxLink());
		compMap.put("stateTaxChk", getStateAnnuityTax());
		compMap.put("stateTaxLink", getStateAnnuityTaxLink());
		compMap.put("federalWithholdChk", getTaxWithHold());
		compMap.put("federalWithholdLink", getTaxWithHoldLink());
		compMap.put("withholdingTaxRateChk", getWithHoldingTax());
		compMap.put("withholdingTaxRateLink", getWithHoldingTaxLink());
		compMap.put("canadianAnnuityChk", getCanadianTax());
		compMap.put("canadianAnnuityLink", getCanadianTaxLink());
		compMap.put("minMaxTabValueChk", getCanadianFactors());
		compMap.put("minMaxTabValueLink", getCanadianFactorsLink());
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("AC_Tax");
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

		if (checkBox.equals(_localAnnuityTax)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((ANNUITY_TAXES + "-1-" + ANNUITY_TAXES + "- -B-A"));
			} else {
				tables
				        .remove((ANNUITY_TAXES + "-1-" + ANNUITY_TAXES + "- -B-A"));
			}
		} else if (checkBox.equals(_stateAnnuityTax)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((ANNUITY_TAXES + "-1-" + ANNUITY_TAXES + "-S-B-A"));
			} else {
				tables
				        .remove((ANNUITY_TAXES + "-1-" + ANNUITY_TAXES + "-S-B-A"));
			}
		} else if (checkBox.equals(_taxWithHold)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((TAX_WITH_HOLDING_SPEC + "-1-"
				        + TAX_WITH_HOLDING_SPEC + "- -B-A"));
			} else {
				tables.remove((TAX_WITH_HOLDING_SPEC + "-1-"
				        + TAX_WITH_HOLDING_SPEC + "- -B-A"));
			}
		} else if (checkBox.equals(_withHoldingTax)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((WITH_HOLDING_TAX_SPEC + "-1-"
				        + WITH_HOLDING_TAX_SPEC + "- -B-A"));
			} else {
				tables.remove((WITH_HOLDING_TAX_SPEC + "-1-"
				        + WITH_HOLDING_TAX_SPEC + "- -B-A"));
			}
		} else if (checkBox.equals(_canadianFactors)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((CANADIAN_FACTORS + "-1-" + CANADIAN_FACTORS + "- -B-A"));
			} else {
				tables
				        .remove((CANADIAN_FACTORS + "-1-" + CANADIAN_FACTORS + "- -B-A"));
			}
		} else if (checkBox.equals(_canadianTax)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((CANADIAN_TAX + "-1-" + CANADIAN_TAX + "- -B-A"));
			} else {
				tables.remove((CANADIAN_TAX + "-1-" + CANADIAN_TAX + "- -B-A"));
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

		getLocalAnnuityTax().setSelected(false);
		getStateAnnuityTax().setSelected(false);
		getTaxWithHold().setSelected(false);
		getWithHoldingTax().setSelected(false);
		getCanadianFactors().setSelected(false);
		getCanadianTax().setSelected(false);

	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			AC_Tax aTLC_Tax;

			aTLC_Tax = new AC_Tax();
			frame.setContentPane(aTLC_Tax);
			frame.setSize(aTLC_Tax.getSize());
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
