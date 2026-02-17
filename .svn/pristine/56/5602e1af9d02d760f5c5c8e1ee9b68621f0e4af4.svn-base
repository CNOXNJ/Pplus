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
 * Class TLR_ModePremium
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLR_ModePremium extends JPanel implements ItemListener {

	private JCheckBox _standardClass = null;

	private JCheckBox _policyFee = null;

	private JCheckBox _specialClass = null;

	private JCheckBox _premiumdisability = null;

	private JCheckBox _fractionalPremium = null;

	private JPanel _mainPanel = null;

	private HyperLinkLabel _standardClassLbl = null;

	private HyperLinkLabel _policyFeeLbl = null;

	private HyperLinkLabel _specialClassLbl = null;

	private HyperLinkLabel _premiumdisabilityLbl = null;

	private HyperLinkLabel _fractionalPremiumLbl = null;

	private static final String STANDARD_CLASS = "TT74T";

	private static final String SPECIAL_CLASS = "T012X";

	private static final String POLICY_FEES = "TT76T";

	private static final String FRACTIONAL_PREMIUM = "TT78T";

	private static final String PREMIUM_DISABILITY = "T058X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLR_ModePremium
	 */

	public TLR_ModePremium() {

		super();
		initialize();
	}

	/**
	 * Constructor TLR_ModePremium
	 *
	 * @param applet
	 */

	public TLR_ModePremium(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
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

	private JCheckBox getPremiumdisability() {

		if (_premiumdisability == null) {
			try {
				_premiumdisability = new JCheckBox();
				_premiumdisability.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _premiumdisability;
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

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLR_ModePremium");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private HyperLinkLabel getStandardClassLbl() {

		if (_standardClassLbl == null) {
			try {
				_standardClassLbl = new HyperLinkLabel(
				        "Standard Premium Rates", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT74T.htm");

				_standardClassLbl.setName("standardClassLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _standardClassLbl;
	}

	private HyperLinkLabel getSpecialClassLbl() {

		if (_specialClassLbl == null) {
			try {
				_specialClassLbl = new HyperLinkLabel("Special Class", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT75T.htm");

				_specialClassLbl.setName("specialClassLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _specialClassLbl;
	}

	private HyperLinkLabel getFractionalPremiumLbl() {

		if (_fractionalPremiumLbl == null) {
			try {
				_fractionalPremiumLbl = new HyperLinkLabel("Partial Premium",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT78T.htm");

				_fractionalPremiumLbl.setName("fractionalPremiumLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _fractionalPremiumLbl;
	}

	private HyperLinkLabel getPolicyFeeLbl() {

		if (_policyFeeLbl == null) {
			try {
				_policyFeeLbl = new HyperLinkLabel("Policy Fee", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT76T.htm");

				_policyFeeLbl.setName("policyFeeLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _policyFeeLbl;
	}

	private HyperLinkLabel getPremiumdisabilityLbl() {

		if (_premiumdisabilityLbl == null) {
			try {
				_premiumdisabilityLbl = new HyperLinkLabel(
				        "Premium for Applicant/Payor Waivers", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB9T.htm");

				_premiumdisabilityLbl.setName("premiumdisabilityLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _premiumdisabilityLbl;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("standarPremRatesChk", getStandardClass());
		compMap.put("standarPremRatesLink", getStandardClassLbl());
		compMap.put("specialClassPremRatesChk", getSpecialClass());
		compMap.put("specialClassPremRatesLink", getSpecialClassLbl());
		compMap.put("partialPremiumChk", getFractionalPremium());
		compMap.put("partialPremiumLink", getFractionalPremiumLbl());
		compMap.put("policyFeeChk", getPolicyFee());
		compMap.put("policyFeeLink", getPolicyFeeLbl());
		compMap.put("premiumdisabilityChk", getPremiumdisability());
		compMap.put("premiumdisabilityLink", getPremiumdisabilityLbl());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLR_ModePremium.pls.txt"), initMap());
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

		if (checkBox.equals(_standardClass)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((STANDARD_CLASS + "-1-" + STANDARD_CLASS + "- -R-T"));
			} else {
				tables
				        .remove((STANDARD_CLASS + "-1-" + STANDARD_CLASS + "- -R-T"));
			}
		} else if (checkBox.equals(_specialClass)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "- -R-T"));
			} else {
				tables
				        .remove((SPECIAL_CLASS + "-1-" + SPECIAL_CLASS + "- -R-T"));
			}
		} else if (checkBox.equals(_policyFee)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((POLICY_FEES + "-1-" + POLICY_FEES + "- -R-T"));
			} else {
				tables.remove((POLICY_FEES + "-1-" + POLICY_FEES + "- -R-T"));
			}
		} else if (checkBox.equals(_fractionalPremium)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((FRACTIONAL_PREMIUM + "-1-" + FRACTIONAL_PREMIUM + "- -R-T"));
			} else {
				tables
				        .remove((FRACTIONAL_PREMIUM + "-1-"
				                + FRACTIONAL_PREMIUM + "- -R-T"));
			}
		} else if (checkBox.equals(_premiumdisability)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PREMIUM_DISABILITY + "-1-" + PREMIUM_DISABILITY + "- -R-T"));
			} else {
				tables
				        .remove((PREMIUM_DISABILITY + "-1-"
				                + PREMIUM_DISABILITY + "- -R-T"));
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
		getPolicyFee().setSelected(false);
		getSpecialClass().setSelected(false);
		getStandardClass().setSelected(false);
		getPremiumdisability().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLR_ModePremium aModePremium;

			aModePremium = new TLR_ModePremium();
			frame.setContentPane(aModePremium);
			frame.setSize(aModePremium.getSize());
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
