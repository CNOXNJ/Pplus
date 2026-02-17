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
 * Class TLR_AcceleratedBenifit
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLR_AcceleratedBenifit extends JPanel implements ItemListener {

	private JCheckBox _transactionFees = null;

	private JCheckBox _interestSpec = null;

	public static final String INTEREST_SPEC = "TT24T";

	public static final String TRANSACTION_FEES = "T022X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private JPanel _mainPanel = null;

	private ProductWizardApplet _applet = null;

	private HyperLinkLabel _transactionFeeLbl;

	private HyperLinkLabel _interestSpecLbl;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLR_AcceleratedBenifit
	 */

	public TLR_AcceleratedBenifit() {

		super();
		initialize();
	}

	/**
	 * Constructor TLR_AcceleratedBenifit
	 *
	 * @param applet
	 */

	public TLR_AcceleratedBenifit(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getTransactionFees() {

		if (_transactionFees == null) {
			try {
				_transactionFees = new JCheckBox();
				_transactionFees.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _transactionFees;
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

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLR_AcceleratedBenifit");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLR_AcceleratedBenifit.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private HyperLinkLabel getTransactionFeeLink() {

		if (_transactionFeeLbl == null) {
			try {
				_transactionFeeLbl = new HyperLinkLabel("Transaction Fees",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT22T.htm");
				_transactionFeeLbl.setName("transactionFeeLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _transactionFeeLbl;
	}

	private HyperLinkLabel getInterestSpecLink() {

		if (_interestSpecLbl == null) {
			try {
				_interestSpecLbl = new HyperLinkLabel(
				        "Interest Specifications", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT24T.htm");
				_interestSpecLbl.setName("_interestSpecLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _interestSpecLbl;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("transactionFeeChk", getTransactionFees());
		compMap.put("transactionFeeLink", getTransactionFeeLink());
		compMap.put("intSpecificationChk", getInterestSpec());
		compMap.put("intSpecificationLink", getInterestSpecLink());
		return compMap;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_transactionFees)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((TRANSACTION_FEES + "-1-" + TRANSACTION_FEES + "- -R-T"));
			} else {
				tables
				        .remove((TRANSACTION_FEES + "-1-" + TRANSACTION_FEES + "- -R-T"));
			}
		} else if (checkBox.equals(_interestSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((INTEREST_SPEC + "-1-" + INTEREST_SPEC + "- -R-T"));
			} else {
				tables
				        .remove((INTEREST_SPEC + "-1-" + INTEREST_SPEC + "- -R-T"));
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

		getTransactionFees().setSelected(false);
		getInterestSpec().setSelected(false);

	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLR_AcceleratedBenifit aTLR_AcceleratedBenifit;

			aTLR_AcceleratedBenifit = new TLR_AcceleratedBenifit();
			frame.setContentPane(aTLR_AcceleratedBenifit);
			frame.setSize(aTLR_AcceleratedBenifit.getSize());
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
