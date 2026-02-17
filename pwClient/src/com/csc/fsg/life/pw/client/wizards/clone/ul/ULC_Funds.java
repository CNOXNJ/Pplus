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
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class ULC_Funds
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULC_Funds extends JPanel implements ItemListener {

	private JCheckBox _fundPointer = null;

	private JCheckBox _postingMethodCtrl = null;

	private JCheckBox _interestSpec = null;

	private JCheckBox _fundTransfer = null;

	private HyperLinkLabel _fundPointerLink = null;

	private HyperLinkLabel _postingMethodCtrlLink = null;

	private HyperLinkLabel _interestSpecLink = null;

	private HyperLinkLabel _fundTransferLink = null;

	public static final String FUND_POINTER = "T010X";

	public static final String FUND_TRANSFER_CONTROL = "T040X";

	public static final String INTEREST_SPEC = "T024X";

	public static final String POSTING_METHOD_CONTROL = "T023X";

	private JPanel _mainPanel = null;

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULC_Funds
	 */

	public ULC_Funds() {

		super();
		initialize();
	}

	/**
	 * Constructor ULC_Funds
	 *
	 * @param applet
	 */

	public ULC_Funds(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getFundPointer() {

		if (_fundPointer == null) {
			try {
				_fundPointer = new JCheckBox();
				_fundPointer.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fundPointer;
	}

	private JCheckBox getPostingMethodCtrl() {

		if (_postingMethodCtrl == null) {
			try {
				_postingMethodCtrl = new JCheckBox();
				_postingMethodCtrl.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _postingMethodCtrl;
	}

	private JCheckBox getInterestSpec() {

		if (_interestSpec == null) {
			try {
				_interestSpec = new JCheckBox();
				_interestSpec.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _interestSpec;
	}

	private JCheckBox getFundTransfer() {

		if (_fundTransfer == null) {
			try {

				_fundTransfer = new JCheckBox();
				_fundTransfer.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fundTransfer;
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
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T040X.htm#MIN_REMAIN_BAL");
				_fundTransferLink.setName("_fundTransferLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _fundTransferLink;
	}

	private HyperLinkLabel getInterestSpecLink() {

		if (_interestSpecLink == null) {
			try {
				_interestSpecLink = new HyperLinkLabel("Fund Characteristics",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T024X.htm");
				_interestSpecLink.setName("_interestSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _interestSpecLink;
	}

	private HyperLinkLabel getPostingMethodCtrlLink() {

		if (_postingMethodCtrlLink == null) {
			try {
				_postingMethodCtrlLink = new HyperLinkLabel("Posted", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T023X.htm");
				_postingMethodCtrlLink.setName("_postingMethodCtrlLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _postingMethodCtrlLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULC_Funds.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("investmentFundChk", getFundPointer());
		compMap.put("investmentFundLink", getFundPointerLink());
		compMap.put("minAmountChk", getFundTransfer());
		compMap.put("minAmountLink", getFundTransferLink());
		compMap.put("fundCharacteristicsChk", getInterestSpec());
		compMap.put("fundCharacteristicsLink", getInterestSpecLink());
		compMap.put("postedChk", getPostingMethodCtrl());
		compMap.put("postedLink", getPostingMethodCtrlLink());
		return compMap;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULC_Funds");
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

		if (checkBox.equals(_fundPointer)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((FUND_POINTER + "-1-" + FUND_POINTER + "- -B-U"));
			} else {
				tables.remove((FUND_POINTER + "-1-" + FUND_POINTER + "- -B-U"));
			}
		} else if (checkBox.equals(_postingMethodCtrl)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((POSTING_METHOD_CONTROL + "-1-"
				        + POSTING_METHOD_CONTROL + "- -B-U"));
			} else {
				tables.remove((POSTING_METHOD_CONTROL + "-1-"
				        + POSTING_METHOD_CONTROL + "- -B-U"));
			}
		} else if (checkBox.equals(_interestSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((INTEREST_SPEC + "-1-" + INTEREST_SPEC + "- -B-U"));
			} else {
				tables
				        .remove((INTEREST_SPEC + "-1-" + INTEREST_SPEC + "- -B-U"));
			}
		} else if (checkBox.equals(_fundTransfer)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((FUND_TRANSFER_CONTROL + "-1-"
				        + FUND_TRANSFER_CONTROL + "- -B-U"));
			} else {
				tables.remove((FUND_TRANSFER_CONTROL + "-1-"
				        + FUND_TRANSFER_CONTROL + "- -B-U"));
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
		getInterestSpec().setSelected(false);
		getPostingMethodCtrl().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			ULC_Funds aULC_Funds;

			aULC_Funds = new ULC_Funds();
			frame.setContentPane(aULC_Funds);
			frame.setSize(aULC_Funds.getSize());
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
