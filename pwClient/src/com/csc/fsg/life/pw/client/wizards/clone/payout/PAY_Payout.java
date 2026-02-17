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
 * Class PAY_Payout
 */

public class PAY_Payout extends JPanel implements ItemListener,
        IWizardOptionalPanel {

	private JCheckBox _payoutProcessing = null;

	private JCheckBox _payoutControls = null;

	private HyperLinkLabel _payoutProcessingLink = null;

	private HyperLinkLabel _payoutControlsLink = null;

	private JPanel _mainPanel = null;

	public static final String PAYOUT_PROCESSING = "TW04X";

	public static final String PAYOUT_CONTROLS = "TW05X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor PAY_Payout
	 */

	public PAY_Payout() {
		super();
		initialize();
	}

	/**
	 * Constructor PAY_Payout
	 *
	 * @param applet
	 */

	public PAY_Payout(ProductWizardApplet applet) {
		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getPayoutProcessing() {

		if (_payoutProcessing == null) {
			try {
				_payoutProcessing = new JCheckBox();
				_payoutProcessing.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _payoutProcessing;
	}

	private JCheckBox getPayoutControls() {

		if (_payoutControls == null) {
			try {
				_payoutControls = new JCheckBox();
				_payoutControls.addItemListener(this);

			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _payoutControls;
	}

	private HyperLinkLabel getPayoutProcessingLink() {

		if (_payoutProcessingLink == null) {
			try {
				_payoutProcessingLink = new HyperLinkLabel(
				        "Payout Plan Processing", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW04X.htm");
				_payoutProcessingLink.setName("_payoutProcessingLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _payoutProcessingLink;
	}

	private HyperLinkLabel getPayoutControlsLink() {

		if (_payoutControlsLink == null) {
			try {
				_payoutControlsLink = new HyperLinkLabel("Payout Controls",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW05X.htm");
				_payoutControlsLink.setName("_payoutControlsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _payoutControlsLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("PAY_Payout.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("payoutProcessingChk", getPayoutProcessing());
		compMap.put("payoutProcessingLink", getPayoutProcessingLink());
		compMap.put("payoutControlsChk", getPayoutControls());
		compMap.put("payoutControlsLink", getPayoutControlsLink());
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("PAY_Payout");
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

		if (checkBox.equals(_payoutProcessing)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PAYOUT_PROCESSING + "-1-" + PAYOUT_PROCESSING + "- -W-A"));
			} else {
				tables
				        .remove((PAYOUT_PROCESSING + "-1-" + PAYOUT_PROCESSING + "- -W-A"));
			}
		} else if (checkBox.equals(_payoutControls)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PAYOUT_CONTROLS + "-1-" + PAYOUT_CONTROLS + "- -W-A"));
			} else {
				tables
				        .remove((PAYOUT_CONTROLS + "-1-" + PAYOUT_CONTROLS + "- -W-A"));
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
		getPayoutProcessing().setSelected(false);
		getPayoutControls().setSelected(false);
	}

	public String getCategory() {
		return "Payout Information";
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			PAY_Payout aTLC_Payout;

			aTLC_Payout = new PAY_Payout();
			frame.setContentPane(aTLC_Payout);
			frame.setSize(aTLC_Payout.getSize());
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
