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
 * Class PAY_Rates
 */

public class PAY_Rates extends JPanel implements ItemListener,
        IWizardOptionalPanel {

	private JCheckBox _payoutInterest = null;

	private JCheckBox _assumedInterest = null;

	private HyperLinkLabel _payoutInterestLink = null;

	private HyperLinkLabel _assumedInterestLink = null;

	private JPanel _mainPanel = null;

	public static final String PAYOUT_INTEREST = "TW24X";

	public static final String ASSUMED_INTEREST = "TW65X";

	public static final String T025X_TABLE = "T025X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor PAY_Rates
	 */

	public PAY_Rates() {
		super();
		initialize();
	}

	/**
	 * Constructor PAY_Rates
	 *
	 * @param applet
	 */

	public PAY_Rates(ProductWizardApplet applet) {
		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getPayoutInterest() {

		if (_payoutInterest == null) {
			try {
				_payoutInterest = new JCheckBox();
				_payoutInterest.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _payoutInterest;
	}

	private JCheckBox getAssumedInterest() {

		if (_assumedInterest == null) {
			try {
				_assumedInterest = new JCheckBox();
				_assumedInterest.addItemListener(this);

			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _assumedInterest;
	}

	private HyperLinkLabel getPayoutInterestLink() {

		if (_payoutInterestLink == null) {
			try {
				_payoutInterestLink = new HyperLinkLabel("Payout Interest",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW24X.htm");
				_payoutInterestLink.setName("_payoutInterestLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _payoutInterestLink;
	}

	private HyperLinkLabel getAssumedInterestLink() {

		if (_assumedInterestLink == null) {
			try {
				_assumedInterestLink = new HyperLinkLabel("Assumed Interest",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW65X.htm");
				_assumedInterestLink.setName("_assumedInterestLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _assumedInterestLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("PAY_Rates.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("payoutInterestChk", getPayoutInterest());
		compMap.put("payoutInterestLink", getPayoutInterestLink());
		compMap.put("assumedInterestChk", getAssumedInterest());
		compMap.put("assumedInterestLink", getAssumedInterestLink());
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("PAY_Rates");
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

		if (checkBox.equals(_payoutInterest)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PAYOUT_INTEREST + "-1-" + PAYOUT_INTEREST + "- -W-A"));
				tables.add((PAYOUT_INTEREST + "-2-" + T025X_TABLE + "-G-W-A"));
				tables.add((PAYOUT_INTEREST + "-2-" + T025X_TABLE + "-E-W-A"));
				tables.add((PAYOUT_INTEREST + "-2-" + T025X_TABLE + "-S-W-A"));
				tables.add((PAYOUT_INTEREST + "-2-" + T025X_TABLE + "-C-W-A"));
			} else {
				tables
				        .remove((PAYOUT_INTEREST + "-1-" + PAYOUT_INTEREST + "- -W-A"));
				tables
				        .remove((PAYOUT_INTEREST + "-2-" + T025X_TABLE + "-G-W-A"));
				tables
				        .remove((PAYOUT_INTEREST + "-2-" + T025X_TABLE + "-E-W-A"));
				tables
				        .remove((PAYOUT_INTEREST + "-2-" + T025X_TABLE + "-S-W-A"));
				tables
				        .remove((PAYOUT_INTEREST + "-2-" + T025X_TABLE + "-C-W-A"));
			}
		} else if (checkBox.equals(_assumedInterest)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ASSUMED_INTEREST + "-1-" + ASSUMED_INTEREST + "- -W-A"));
			} else {
				tables
				        .remove((ASSUMED_INTEREST + "-1-" + ASSUMED_INTEREST + "- -W-A"));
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
		getPayoutInterest().setSelected(false);
		getAssumedInterest().setSelected(false);
	}

	public String getCategory() {
		return "Rates Information";
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			PAY_Rates aTLC_Rates;

			aTLC_Rates = new PAY_Rates();
			frame.setContentPane(aTLC_Rates);
			frame.setSize(aTLC_Rates.getSize());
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
