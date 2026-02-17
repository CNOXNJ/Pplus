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
 * Class ULC_TargetProc
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULC_TargetProc extends JPanel implements ItemListener {

	private JCheckBox _adminPaymentLoadTarget = null;

	private JCheckBox _targetSalesLoads = null;

	private JCheckBox _commissionLoadTarget = null;

	private JCheckBox _minimumPaymentTarget = null;

	private JCheckBox _paymentLoadTarget = null;

	private JCheckBox _surrenderTargetChars = null;

	private HyperLinkLabel _adminPaymentLoadTargetLink = null;

	private HyperLinkLabel _targetSalesLoadsLink = null;

	private HyperLinkLabel _surrenderTargetLink = null;

	private HyperLinkLabel _paymentLoadTargetLink = null;

	private HyperLinkLabel _minimumPaymentTargetLink = null;

	private HyperLinkLabel _commissionLoadTargetLink = null;

	private JPanel _mainPanel = null;

	public static final String PAYMENT_LOAD_TARGET = "T020E";

	public static final String TARGET_SPEC = "T052E";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULC_TargetProc
	 */

	public ULC_TargetProc() {

		super();
		initialize();
	}

	/**
	 * Constructor ULC_TargetProc
	 *
	 * @param applet
	 */

	public ULC_TargetProc(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getAdminPaymentLoadTarget() {

		if (_adminPaymentLoadTarget == null) {
			try {
				_adminPaymentLoadTarget = new JCheckBox();
				_adminPaymentLoadTarget.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _adminPaymentLoadTarget;
	}

	private JCheckBox getTargetSalesLoads() {

		if (_targetSalesLoads == null) {
			try {
				_targetSalesLoads = new JCheckBox();
				_targetSalesLoads.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _targetSalesLoads;
	}

	private JCheckBox getCommissionLoadTarget() {

		if (_commissionLoadTarget == null) {
			try {
				_commissionLoadTarget = new JCheckBox();
				_commissionLoadTarget.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _commissionLoadTarget;
	}

	private JCheckBox getMinimumPaymentTarget() {

		if (_minimumPaymentTarget == null) {
			try {
				_minimumPaymentTarget = new JCheckBox();
				_minimumPaymentTarget.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _minimumPaymentTarget;
	}

	private JCheckBox getPaymentLoadTarget() {

		if (_paymentLoadTarget == null) {
			try {
				_paymentLoadTarget = new JCheckBox();
				_paymentLoadTarget.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _paymentLoadTarget;
	}

	private JCheckBox getSurrenderTargetChars() {

		if (_surrenderTargetChars == null) {
			try {
				_surrenderTargetChars = new JCheckBox();
				_surrenderTargetChars.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _surrenderTargetChars;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULC_TargetProc");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULC_TargetProc.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private HyperLinkLabel getTargetAdminLoadLink() {

		if (_adminPaymentLoadTargetLink == null) {
			try {
				_adminPaymentLoadTargetLink = new HyperLinkLabel(
				        "Target Administrative Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T020E.htm#");
				_adminPaymentLoadTargetLink
				        .setName("adminPaymentLoadTargetLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _adminPaymentLoadTargetLink;
	}

	private HyperLinkLabel getTargetSalesLoadLink() {

		if (_targetSalesLoadsLink == null) {
			try {
				_targetSalesLoadsLink = new HyperLinkLabel(
				        "Target Sales Loads", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T020E.htm#");
				_adminPaymentLoadTargetLink.setName("targetSalesLoadsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _targetSalesLoadsLink;
	}

	private HyperLinkLabel getSurrenderTargetLink() {

		if (_surrenderTargetLink == null) {
			try {
				_surrenderTargetLink = new HyperLinkLabel("Surrender Target",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T052E.htm#");
				_adminPaymentLoadTargetLink.setName("surrenderTargetLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _surrenderTargetLink;
	}

	private HyperLinkLabel getMinimumPaymentTargetLink() {

		if (_minimumPaymentTargetLink == null) {
			try {
				_minimumPaymentTargetLink = new HyperLinkLabel(
				        "Minimum Payment Targets", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T052E.htm#");
				_minimumPaymentTargetLink.setName("minimumPaymentTargetLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _minimumPaymentTargetLink;
	}

	private HyperLinkLabel getPaymentLoadTargetLink() {

		if (_paymentLoadTargetLink == null) {
			try {
				_paymentLoadTargetLink = new HyperLinkLabel(
				        "Payment Load Targets", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T052E.htm#");
				_paymentLoadTargetLink.setName("paymentLoadTargetLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _paymentLoadTargetLink;
	}

	private HyperLinkLabel getCommissionLoadTargetLink() {

		if (_commissionLoadTargetLink == null) {
			try {
				_commissionLoadTargetLink = new HyperLinkLabel(
				        "Commission Load Targets", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T052E.htm#");

				_commissionLoadTargetLink.setName("commissionLoadTargetLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _commissionLoadTargetLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("trgtAdmLoadChk", getAdminPaymentLoadTarget());
		compMap.put("trgtAdmLoadLink", getTargetAdminLoadLink());
		compMap.put("trgtSalesLoadChk", getTargetSalesLoads());
		compMap.put("trgtSalesLoadLink", getTargetSalesLoadLink());
		compMap.put("surrTrgtChk", getSurrenderTargetChars());
		compMap.put("surrTrgtLink", getSurrenderTargetLink());
		compMap.put("minTrgtChk", getMinimumPaymentTarget());
		compMap.put("minTrgtLink", getMinimumPaymentTargetLink());
		compMap.put("pymntLoadTrgtChk", getPaymentLoadTarget());
		compMap.put("pymntLoadTrgtLink", getPaymentLoadTargetLink());
		compMap.put("commLoadTrgtChk", getCommissionLoadTarget());
		compMap.put("commLoadTrgtLink", getCommissionLoadTargetLink());

		return compMap;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_targetSalesLoads)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PAYMENT_LOAD_TARGET + "-1-" + PAYMENT_LOAD_TARGET + "-S-B-U"));
			} else {
				tables.remove((PAYMENT_LOAD_TARGET + "-1-"
				        + PAYMENT_LOAD_TARGET + "-S-B-U"));
			}
		} else if (checkBox.equals(_adminPaymentLoadTarget)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PAYMENT_LOAD_TARGET + "-1-" + PAYMENT_LOAD_TARGET + "-A-B-U"));
			} else {
				tables.remove((PAYMENT_LOAD_TARGET + "-1-"
				        + PAYMENT_LOAD_TARGET + "-A-B-U"));
			}
		} else if (checkBox.equals(_commissionLoadTarget)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((TARGET_SPEC + "-1-" + TARGET_SPEC + "-N-B-U"));
			} else {
				tables.remove((TARGET_SPEC + "-1-" + TARGET_SPEC + "-N-B-U"));
			}
		} else if (checkBox.equals(_minimumPaymentTarget)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((TARGET_SPEC + "-1-" + TARGET_SPEC + "-M-B-U"));
			} else {
				tables.remove((TARGET_SPEC + "-1-" + TARGET_SPEC + "-M-B-U"));
			}
		} else if (checkBox.equals(_paymentLoadTarget)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((TARGET_SPEC + "-1-" + TARGET_SPEC + "-P-B-U"));
			} else {
				tables.remove((TARGET_SPEC + "-1-" + TARGET_SPEC + "-P-B-U"));
			}
		} else if (checkBox.equals(_surrenderTargetChars)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((TARGET_SPEC + "-1-" + TARGET_SPEC + "-O-B-U"));
			} else {
				tables.remove((TARGET_SPEC + "-1-" + TARGET_SPEC + "-O-B-U"));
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

		getAdminPaymentLoadTarget().setSelected(false);
		getCommissionLoadTarget().setSelected(false);
		getMinimumPaymentTarget().setSelected(false);
		getPaymentLoadTarget().setSelected(false);
		getSurrenderTargetChars().setSelected(false);
		getTargetSalesLoads().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			ULC_TargetProc aULC_TargetProc;

			aULC_TargetProc = new ULC_TargetProc();
			frame.setContentPane(aULC_TargetProc);
			frame.setSize(aULC_TargetProc.getSize());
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
