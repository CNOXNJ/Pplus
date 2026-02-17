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
 * Class PAY_Tax
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PAY_Tax extends JPanel implements ItemListener,
        IWizardOptionalPanel {

	private JCheckBox _stateAnnuityTax = null;

	private HyperLinkLabel _stateAnnuityTaxLink = null;

	private JPanel _mainPanel = null;

	public static final String ANNUITY_TAXES = "TAB6F";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor PAY_Tax
	 */

	public PAY_Tax() {

		super();
		initialize();
	}

	/**
	 * Constructor PAY_Tax
	 *
	 * @param applet
	 */

	public PAY_Tax(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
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

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("PAY_Tax.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("stateTaxChk", getStateAnnuityTax());
		compMap.put("stateTaxLink", getStateAnnuityTaxLink());
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("PAY_Tax");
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

		if (checkBox.equals(_stateAnnuityTax)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((ANNUITY_TAXES + "-1-" + ANNUITY_TAXES + "- -W-A"));
			} else {
				tables
				        .remove((ANNUITY_TAXES + "-1-" + ANNUITY_TAXES + "- -W-A"));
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
		getStateAnnuityTax().setSelected(false);
	}

	public String getCategory() {
		return "Tax Information";
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			PAY_Tax aTLC_Tax;

			aTLC_Tax = new PAY_Tax();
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
