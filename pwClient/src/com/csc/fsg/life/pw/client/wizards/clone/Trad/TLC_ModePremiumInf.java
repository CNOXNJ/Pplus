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
 * Class TLC_ModePremiumInf
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLC_ModePremiumInf extends JPanel implements ItemListener {

	private JCheckBox _premiumRules = null;

	private JCheckBox _standardClass = null;

	private JCheckBox _specialClass = null;

	private JCheckBox _policyFee = null;

	private JCheckBox _increasePolicyFee = null;

	private JCheckBox _fractionalPremium = null;

	private JCheckBox _initialTolerance = null;

	private JCheckBox _modeTolerance = null;

	private JCheckBox _subsequentTolerance = null;

	private HyperLinkLabel _premiumRulesLink = null;

	private HyperLinkLabel _standardClassLink = null;

	private HyperLinkLabel _specialClassLink = null;

	private HyperLinkLabel _policyFeeLink = null;

	private HyperLinkLabel _increasePolicyFeeLink = null;

	private HyperLinkLabel _fractionalPremiumLink = null;

	private HyperLinkLabel _initialToleranceLink = null;

	private HyperLinkLabel _modeToleranceLink = null;

	private HyperLinkLabel _subsequentToleranceLink = null;

	private JPanel _mainPanel = null;

	private static final String PREMIUM_RULES = "TT73T";

	private static final String STANDARD_CLASS = "TT74T";

	private static final String SPECIAL_CLASS = "T012X";

	private static final String POLICY_FEES = "TT76T";

	private static final String FRACTIONAL_PREMIUM = "TT78T";

	private static final String TOLERANCE = "TT79T";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLC_ModePremiumInf
	 */

	public TLC_ModePremiumInf() {

		super();
		initialize();
	}

	/**
	 * Constructor TLC_ModePremiumInf
	 *
	 * @param applet
	 */

	public TLC_ModePremiumInf(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getPremiumRules() {

		if (_premiumRules == null) {
			try {
				_premiumRules = new JCheckBox();
				_premiumRules.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _premiumRules;
	}

	private JCheckBox getStandardClass() {

		if (_standardClass == null) {
			try {
				_standardClass = new JCheckBox();
				_standardClass.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _standardClass;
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

	private JCheckBox getPolicyFee() {

		if (_policyFee == null) {
			try {
				_policyFee = new JCheckBox();
				_policyFee.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _policyFee;
	}

	private JCheckBox getIncreasePolicyFee() {

		if (_increasePolicyFee == null) {
			try {
				_increasePolicyFee = new JCheckBox();
				_increasePolicyFee.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _increasePolicyFee;
	}

	private JCheckBox getFractionalPremium() {

		if (_fractionalPremium == null) {
			try {
				_fractionalPremium = new JCheckBox();
				_fractionalPremium.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fractionalPremium;
	}

	private JCheckBox getInitialTolerance() {

		if (_initialTolerance == null) {
			try {
				_initialTolerance = new JCheckBox();
				_initialTolerance.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _initialTolerance;
	}

	private JCheckBox getModeTolerance() {

		if (_modeTolerance == null) {
			try {
				_modeTolerance = new JCheckBox();
				_modeTolerance.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _modeTolerance;
	}

	private JCheckBox getSubsequentTolerance() {

		if (_subsequentTolerance == null) {
			try {
				_subsequentTolerance = new JCheckBox();
				_subsequentTolerance.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _subsequentTolerance;
	}

	private void handleException(java.lang.Throwable exception) {

		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLC_ModePremiumInf");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLC_ModePremiumInf.pls.txt"), initMap());
		}
		return _mainPanel;

	}

	private HyperLinkLabel getPremiumRulesLink() {

		if (_premiumRulesLink == null) {
			try {
				_premiumRulesLink = new HyperLinkLabel(
				        "Mode Premium Calculation", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT73T.htm");

				_premiumRulesLink.setName("_premiumRulesLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _premiumRulesLink;
	}

	private HyperLinkLabel getStandardClassLink() {

		if (_standardClassLink == null) {
			try {
				_standardClassLink = new HyperLinkLabel(
				        "Standard Premium Rates", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT74T.htm");
				_standardClassLink.setName("_standardClassLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _standardClassLink;
	}

	private HyperLinkLabel getSpecialClassLink() {

		if (_specialClassLink == null) {
			try {
				_specialClassLink = new HyperLinkLabel("Special Class",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT75T.htm");
				_specialClassLink.setName("_specialClassLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _specialClassLink;
	}

	private HyperLinkLabel getPolicyFeeLink() {

		if (_policyFeeLink == null) {
			try {
				_policyFeeLink = new HyperLinkLabel("Policy Fees", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT76T.htm");
				_policyFeeLink.setName("_policyFeeLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _policyFeeLink;
	}

	private HyperLinkLabel getIncreasePolicyFeeLink() {

		if (_increasePolicyFeeLink == null) {
			try {
				_increasePolicyFeeLink = new HyperLinkLabel(
				        "Increase Policy Fees", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT76T.htm");
				_increasePolicyFeeLink.setName("_increasePolicyFeeLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _increasePolicyFeeLink;
	}

	private HyperLinkLabel getFractionalPremiumLink() {

		if (_fractionalPremiumLink == null) {
			try {
				_fractionalPremiumLink = new HyperLinkLabel("Partial Premium",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT78T.htm");
				_fractionalPremiumLink.setName("_fractionalPremiumLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _fractionalPremiumLink;
	}

	private HyperLinkLabel getInitialToleranceLink() {

		if (_initialToleranceLink == null) {
			try {
				_initialToleranceLink = new HyperLinkLabel(
				        "Tolerance for Initial Payments", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT79T.htm");
				_initialToleranceLink.setName("_initialToleranceLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _initialToleranceLink;
	}

	private HyperLinkLabel getSubsequentToleranceLink() {

		if (_subsequentToleranceLink == null) {
			try {
				_subsequentToleranceLink = new HyperLinkLabel(
				        "Tolerance for Subsequent Payments", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT79T.htm");
				_subsequentToleranceLink.setName("_subsequentToleranceLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _subsequentToleranceLink;
	}

	private HyperLinkLabel getModeToleranceLink() {

		if (_modeToleranceLink == null) {
			try {
				_modeToleranceLink = new HyperLinkLabel("Tolerance", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT79T.htm");
				_modeToleranceLink.setName("_modeToleranceLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _modeToleranceLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("premiumRulesChk", getPremiumRules());
		compMap.put("premiumRulesLink", getPremiumRulesLink());
		compMap.put("standardClassChk", getStandardClass());
		compMap.put("standardClassLink", getStandardClassLink());
		compMap.put("specialClassChk", getSpecialClass());
		compMap.put("specialClassLink", getSpecialClassLink());
		compMap.put("policyFeeChk", getPolicyFee());
		compMap.put("policyFeeLink", getPolicyFeeLink());
		compMap.put("increasePolicyFeeChk", getIncreasePolicyFee());
		compMap.put("increasePolicyFeeLink", getIncreasePolicyFeeLink());
		compMap.put("fractionalPremiumChk", getFractionalPremium());
		compMap.put("fractionalPremiumLink", getFractionalPremiumLink());
		compMap.put("initialToleranceChk", getInitialTolerance());
		compMap.put("initialToleranceLink", getInitialToleranceLink());
		compMap.put("subsequentToleranceChk", getSubsequentTolerance());
		compMap.put("subsequentToleranceLink", getSubsequentToleranceLink());
		compMap.put("modeToleranceChk", getModeTolerance());
		compMap.put("modeToleranceLink", getModeToleranceLink());
		return compMap;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_premiumRules)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PREMIUM_RULES + "-1-" + PREMIUM_RULES + "- -B-T"));
			} else {
				tables
				        .remove((PREMIUM_RULES + "-1-" + PREMIUM_RULES + "- -B-T"));
			}
		} else if (checkBox.equals(_standardClass)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((STANDARD_CLASS + "-1-" + STANDARD_CLASS + "- -B-T"));
			} else {
				tables
				        .remove((STANDARD_CLASS + "-1-" + STANDARD_CLASS + "- -B-T"));
			}
		} else if (checkBox.equals(_specialClass)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "- -B-T"));
			} else {
				tables
				        .remove((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "- -B-T"));
			}
		} else if (checkBox.equals(_policyFee)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((POLICY_FEES + "-1-" + POLICY_FEES + "-B-B-T"));
			} else {
				tables.remove((POLICY_FEES + "-1-" + POLICY_FEES + "-B-B-T"));
			}
		} else if (checkBox.equals(_increasePolicyFee)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((POLICY_FEES + "-1-" + POLICY_FEES + "-I-B-T"));
			} else {
				tables.remove((POLICY_FEES + "-1-" + POLICY_FEES + "-I-B-T"));
			}
		} else if (checkBox.equals(_fractionalPremium)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((FRACTIONAL_PREMIUM + "-1-" + FRACTIONAL_PREMIUM + "- -B-T"));
			} else {
				tables
				        .remove((FRACTIONAL_PREMIUM + "-1-"
				                + FRACTIONAL_PREMIUM + "- -B-T"));
			}
		} else if (checkBox.equals(_initialTolerance)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((TOLERANCE + "-1-" + TOLERANCE + "-E-B-T"));
			} else {
				tables.remove((TOLERANCE + "-1-" + TOLERANCE + "-E-B-T"));
			}
		} else if (checkBox.equals(_modeTolerance)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((TOLERANCE + "-1-" + TOLERANCE + "-D-B-T"));
			} else {
				tables.remove((TOLERANCE + "-1-" + TOLERANCE + "-D-B-T"));
			}
		} else if (checkBox.equals(_subsequentTolerance)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((TOLERANCE + "-1-" + TOLERANCE + "-F-B-T"));
			} else {
				tables.remove((TOLERANCE + "-1-" + TOLERANCE + "-F-B-T"));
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

		getFractionalPremium().setSelected(false);
		getIncreasePolicyFee().setSelected(false);
		getInitialTolerance().setSelected(false);
		getModeTolerance().setSelected(false);
		getPolicyFee().setSelected(false);
		getPremiumRules().setSelected(false);

		getSpecialClass().setSelected(false);
		getStandardClass().setSelected(false);
		getSubsequentTolerance().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLC_ModePremiumInf aTLC_ModePremiumInf;

			aTLC_ModePremiumInf = new TLC_ModePremiumInf();
			frame.setContentPane(aTLC_ModePremiumInf);
			frame.setSize(aTLC_ModePremiumInf.getSize());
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
