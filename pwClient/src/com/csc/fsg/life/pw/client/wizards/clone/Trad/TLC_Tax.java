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
 * Class TLC_Tax
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLC_Tax extends JPanel implements ItemListener {

	private JCheckBox _withholdTax = null;

	private JCheckBox _withholdTaxSpec = null;

	private HyperLinkLabel _withholdTaxLink = null;

	private HyperLinkLabel _withholdTaxSpecLink = null;

	private static final String STATE_WITHHOLD_TAXES = "TT15T";

	private static final String WITHHOLDING_TAX_SPEC = "TXW1X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private JPanel _mainPanel = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLC_Tax
	 */

	public TLC_Tax() {

		super();
		initialize();
	}

	/**
	 * Constructor TLC_Tax
	 *
	 * @param applet
	 */

	public TLC_Tax(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getWithholdTax() {

		if (_withholdTax == null) {
			try {
				_withholdTax = new JCheckBox();
				_withholdTax.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _withholdTax;
	}

	private JCheckBox getWithholdTaxSpec() {

		if (_withholdTaxSpec == null) {
			try {
				_withholdTaxSpec = new JCheckBox();
				_withholdTaxSpec.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _withholdTaxSpec;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLC_Tax");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private HyperLinkLabel getWithholdTaxLink() {

		if (_withholdTaxLink == null) {
			try {
				_withholdTaxLink = new HyperLinkLabel("State Withholding",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT15T.htm");
				_withholdTaxLink.setName("_withholdTaxLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _withholdTaxLink;
	}

	private HyperLinkLabel getWithholdTaxSpecLink() {

		if (_withholdTaxSpecLink == null) {
			try {
				_withholdTaxSpecLink = new HyperLinkLabel(
				        "Federal Withholding", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTC2T.htm");
				_withholdTaxSpecLink.setName("_withholdTaxSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _withholdTaxSpecLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("withholdTaxChk", getWithholdTax());
		compMap.put("withholdTaxLink", getWithholdTaxLink());
		compMap.put("withholdTaxSpecChk", getWithholdTaxSpec());
		compMap.put("withholdTaxSpecLink", getWithholdTaxSpecLink());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLC_Tax.pls.txt"), initMap());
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

		if (checkBox.equals(_withholdTax)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((STATE_WITHHOLD_TAXES + "-1-"
				                + STATE_WITHHOLD_TAXES + "-W-B-T"));
			} else {
				tables.remove((STATE_WITHHOLD_TAXES + "-1-"
				        + STATE_WITHHOLD_TAXES + "-W-B-T"));
			}
		} else if (checkBox.equals(_withholdTaxSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((WITHHOLDING_TAX_SPEC + "-1-"
				                + WITHHOLDING_TAX_SPEC + "- -B-T"));
			} else {
				tables.remove((WITHHOLDING_TAX_SPEC + "-1-"
				        + WITHHOLDING_TAX_SPEC + "- -B-T"));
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

		getWithholdTax().setSelected(false);
		getWithholdTaxSpec().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLC_Tax aTLC_Tax;

			aTLC_Tax = new TLC_Tax();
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
