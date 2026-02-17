/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi.brcc;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JCheckBox;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.common.util.BrccConstants;

/* Modifications: T0091 */

/**
 * Class BrccTLCategGUI
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccTLCategGUI {

	private String panelName = "TraditionalPanel";

	protected JCheckBox cashvalueCBox = null;

	protected JCheckBox dividendsCBox = null;

	protected JCheckBox declaredCBox = null;

	protected JCheckBox paidupaddCBox = null;

	protected JCheckBox paiduptermCBox = null;

	protected JCheckBox separateloanCBox = null;

	protected JCheckBox terminalCBox = null;

	protected JCheckBox premiumsCBox = null;

	protected JPanel traditionalPanel;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor BrccTLCategGUI
	 */

	public BrccTLCategGUI() {

		super();
		initialize();
	}

	private void initialize() {
		getTraditionalPanel();
	}

	public JPanel getTraditionalPanel() {
		if (traditionalPanel == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("cashValCBox", getCashValueCBox());
				compMap.put("dividendsCBox", getDividendsCBox());
				compMap.put("declaredCBox", getDeclaredCBox());
				compMap.put("puaCBox", getPaidupaddCBox());
				compMap.put("puaTerminalCBox", getPaiduptermCBox());
				compMap.put("sepLoanCBox", getSeparateloanCBox());
				compMap.put("terminalCBox", getTerminalCBox());
				compMap.put("premiumsCBox", getPremiumsCBox());

				traditionalPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("BrccTLCategGUI.pls.txt"), compMap);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return traditionalPanel;

	}

	private void handleException(java.lang.Throwable exception, String panelName) {
		_log.error(exception.getMessage(), exception);
	}

	/**
	 * Method getCashValueCBox
	 * 
	 * @return
	 */

	public JCheckBox getCashValueCBox() {

		if (cashvalueCBox == null) {
			try {
				cashvalueCBox = new JCheckBox("Cash Value");
				cashvalueCBox.setName(BrccConstants.CashValue);
				cashvalueCBox.setActionCommand(BrccConstants.T_CSH_VAL);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return cashvalueCBox;
	}

	/**
	 * Method getDividendsCBox
	 * 
	 * @return
	 */

	public JCheckBox getDividendsCBox() {

		if (dividendsCBox == null) {
			try {
				dividendsCBox = new JCheckBox("Dividends");
				dividendsCBox.setName(BrccConstants.Dividends);
				dividendsCBox.setActionCommand(BrccConstants.T_DVNDS);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return dividendsCBox;
	}

	/**
	 * Method getDeclaredCBox
	 * 
	 * @return
	 */

	public JCheckBox getDeclaredCBox() {

		if (declaredCBox == null) {
			try {
				declaredCBox = new JCheckBox("Declared");
				declaredCBox.setName(BrccConstants.Dividends_Declared);
				declaredCBox.setActionCommand(BrccConstants.T_DVNDS_DECL);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return declaredCBox;
	}

	/**
	 * Method getPaidupaddCBox
	 * 
	 * @return
	 */

	public JCheckBox getPaidupaddCBox() {

		if (paidupaddCBox == null) {
			try {
				paidupaddCBox = new JCheckBox("Paid Up Additions");
				paidupaddCBox
				        .setName(BrccConstants.Dividends_Paid_up_additions);
				paidupaddCBox.setActionCommand(BrccConstants.T_DVNDS_PAID_ADDN);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return paidupaddCBox;
	}

	/**
	 * Method getPaiduptermCBox
	 * 
	 * @return
	 */

	public JCheckBox getPaiduptermCBox() {

		if (paiduptermCBox == null) {
			try {
				paiduptermCBox = new JCheckBox("Paid Up Additions Terminal");
				paiduptermCBox
				        .setName(BrccConstants.Dividends_Paid_up_additions_terminal);
				paiduptermCBox
				        .setActionCommand(BrccConstants.T_DVNDS_PAID_ADDN_TERM);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return paiduptermCBox;
	}

	/**
	 * Method getSeparateloanCBox
	 * 
	 * @return
	 */

	public JCheckBox getSeparateloanCBox() {

		if (separateloanCBox == null) {
			try {
				separateloanCBox = new JCheckBox("Separate Loan");
				separateloanCBox.setName(BrccConstants.Dividends_Separate_Loan);
				separateloanCBox
				        .setActionCommand(BrccConstants.T_DVNDS_SEP_LOAN);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return separateloanCBox;
	}

	/**
	 * Method getTerminalCBox
	 * 
	 * @return
	 */

	public JCheckBox getTerminalCBox() {

		if (terminalCBox == null) {
			try {
				terminalCBox = new JCheckBox("Terminal");
				terminalCBox.setName(BrccConstants.Dividends_Terminal);
				terminalCBox.setActionCommand(BrccConstants.T_DVNDS_TERM);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return terminalCBox;
	}

	/**
	 * Method getPremiumsCBox
	 * 
	 * @return
	 */

	public JCheckBox getPremiumsCBox() {

		if (premiumsCBox == null) {
			try {
				premiumsCBox = new JCheckBox("Premiums");
				premiumsCBox.setName(BrccConstants.Premiums);
				premiumsCBox.setActionCommand(BrccConstants.T_PRM);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return premiumsCBox;
	}
}
