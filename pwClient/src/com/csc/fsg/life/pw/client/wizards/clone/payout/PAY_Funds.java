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
 * Class PAY_Funds
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PAY_Funds extends JPanel implements ItemListener,
        IWizardOptionalPanel {

	private JCheckBox _fundPointer = null;

	private JCheckBox _fundTransfer = null;

	private JCheckBox _allocationModel = null;

	private HyperLinkLabel _fundPointerLink = null;

	private HyperLinkLabel _fundTransferLink = null;

	private HyperLinkLabel _allocationModelLink = null;

	private JPanel _mainPanel = null;

	public static final String FUND_POINTER = "T010X";

	public static final String FUND_TRANSFER_CONTROL = "T040X";

	public static final String ALLOCATION_MODEL = "TW64X";

	// public static final String FUND_ALLOCATION = "TW66X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor PAY_Funds
	 */

	public PAY_Funds() {

		super();
		initialize();
	}

	/**
	 * Constructor PAY_Funds
	 *
	 * @param applet
	 */

	public PAY_Funds(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getFundPointer() {

		if (_fundPointer == null) {
			try {
				_fundPointer = new JCheckBox();
				_fundPointer.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fundPointer;
	}

	private JCheckBox getFundTransfer() {

		if (_fundTransfer == null) {
			try {
				_fundTransfer = new JCheckBox();
				_fundTransfer.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fundTransfer;
	}

	private JCheckBox getAllocationModel() {

		if (_allocationModel == null) {
			try {
				_allocationModel = new JCheckBox();
				_allocationModel.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _allocationModel;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			add(getMainPanel());
			setName("PAY_Funds");
		} catch (Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private HyperLinkLabel getFundPointerLink() {

		if (_fundPointerLink == null) {
			try {
				_fundPointerLink = new HyperLinkLabel("Investment Funds",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T010X.htm");
				_fundPointerLink.setName("_fundPointerLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _fundPointerLink;
	}

	private HyperLinkLabel getFundTransferLink() {

		if (_fundTransferLink == null) {
			try {
				_fundTransferLink = new HyperLinkLabel(
				        "Minimum Amount Remaining", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T040X.htm");
				_fundTransferLink.setName("_fundTransferLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _fundTransferLink;
	}

	private HyperLinkLabel getAllocationModelLink() {

		if (_allocationModelLink == null) {
			try {
				_allocationModelLink = new HyperLinkLabel("Allocation Model",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW64X.htm");
				_allocationModelLink.setName("_allocationModelLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _allocationModelLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("PAY_Funds.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("investmentFundChk", getFundPointer());
		compMap.put("investmentFundLink", getFundPointerLink());
		compMap.put("minAmountChk", getFundTransfer());
		compMap.put("minAmountLink", getFundTransferLink());
		compMap.put("allocationModelChk", getAllocationModel());
		compMap.put("allocationModelLink", getAllocationModelLink());
		return compMap;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_fundPointer)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((FUND_POINTER + "-1-" + FUND_POINTER + "- -W-A"));
			} else {
				tables.remove((FUND_POINTER + "-1-" + FUND_POINTER + "- -W-A"));
			}
		} else if (checkBox.equals(_fundTransfer)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((FUND_TRANSFER_CONTROL + "-1-"
				        + FUND_TRANSFER_CONTROL + "- -W-A"));
			} else {
				tables.remove((FUND_TRANSFER_CONTROL + "-1-"
				        + FUND_TRANSFER_CONTROL + "- -W-A"));
			}
		} else if (checkBox.equals(_allocationModel)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ALLOCATION_MODEL + "-1-" + ALLOCATION_MODEL + "- -W-A"));
				// tables.add((FUND_ALLOCATION + "- -2-W-A"));
			} else {
				tables
				        .remove((ALLOCATION_MODEL + "-1-" + ALLOCATION_MODEL + "- -W-A"));
				// tables.remove((FUND_ALLOCATION + "- -2-W-A"));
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

		getFundPointer().setSelected(false);
		getFundTransfer().setSelected(false);
		getAllocationModel().setSelected(false);
	}

	public String getCategory() {
		return "Fund Information";
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			PAY_Funds aTLC_Funds;

			aTLC_Funds = new PAY_Funds();
			frame.setContentPane(aTLC_Funds);
			frame.setSize(aTLC_Funds.getSize());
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
