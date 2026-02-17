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
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class TLC_Fees
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLC_Fees extends JPanel implements ItemListener {

	private JCheckBox _transactionFee = null;

	private HyperLinkLabel _transactionFeeLink = null;

	public static final String TRANSACTION_FEE = "T022X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private JPanel _mainPanel = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLC_Fees
	 */

	public TLC_Fees() {

		super();
		initialize();
	}

	/**
	 * Constructor TLC_Fees
	 *
	 * @param applet
	 */

	public TLC_Fees(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getTransactionFee() {

		if (_transactionFee == null) {
			try {
				_transactionFee = new JCheckBox();
				_transactionFee.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _transactionFee;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLC_Fees");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private HyperLinkLabel getTransactionFeeLink() {

		if (_transactionFeeLink == null) {
			try {
				_transactionFeeLink = new HyperLinkLabel("Fees", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT22T.htm");

				_transactionFeeLink.setName("_transactionFeeLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _transactionFeeLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("transactionFeeChk", getTransactionFee());
		compMap.put("transactionFeeLink", getTransactionFeeLink());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLC_Fees.pls.txt"), initMap());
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

		if (checkBox.equals(_transactionFee)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "- -B-T"));
			} else {
				tables
				        .remove((TRANSACTION_FEE + "-1-" + TRANSACTION_FEE + "- -B-T"));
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
		getTransactionFee().setSelected(false);
	}

}
