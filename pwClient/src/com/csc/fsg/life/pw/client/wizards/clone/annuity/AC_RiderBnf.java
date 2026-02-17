/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.annuity;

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
 * Class AC_RiderBnf
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AC_RiderBnf extends JPanel implements ItemListener {

	private JCheckBox _premiumDisability = null;

	private JCheckBox _premiumPlan = null;

	private HyperLinkLabel _premiumDisabilityLink = null;

	private HyperLinkLabel _premiumPlanLink = null;

	public static final String PREMIUM_WAIVER_DISABILITY = "T058X";

	public static final String PREMIUM_WAIVER_PLAN = "TAB7F";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private JPanel _mainPanel = null;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor AC_RiderBnf
	 */

	public AC_RiderBnf() {

		super();
		initialize();
	}

	/**
	 * Constructor AC_RiderBnf
	 *
	 * @param applet
	 */

	public AC_RiderBnf(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getPremiumPlan() {

		if (_premiumPlan == null) {
			try {
				_premiumPlan = new JCheckBox();
				_premiumPlan.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _premiumPlan;
	}

	private JCheckBox getPremiumDisability() {

		if (_premiumDisability == null) {
			try {
				_premiumDisability = new JCheckBox();
				_premiumDisability.addItemListener(this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _premiumDisability;
	}

	private HyperLinkLabel getPremiumDisabilityLink() {

		if (_premiumDisabilityLink == null) {
			try {
				_premiumDisabilityLink = new HyperLinkLabel("Premium Waiver",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T058X.htm");
				_premiumDisabilityLink.setName("_premiumDisabilityLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _premiumDisabilityLink;
	}

	private HyperLinkLabel getPremiumPlanLink() {

		if (_premiumPlanLink == null) {
			try {
				_premiumPlanLink = new HyperLinkLabel("Premium Waiver",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAB7F.htm");
				_premiumPlanLink.setName("_premiumPlanLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _premiumPlanLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("AC_RiderBnf.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("premiumDisabilityChk", getPremiumDisability());
		compMap.put("premiumDisabilityLink", getPremiumDisabilityLink());
		compMap.put("premiumPlanChk", getPremiumPlan());
		compMap.put("premiumPlanLink", getPremiumPlanLink());
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("AC_RiderBnf");
			add(getMainPanel());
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

		if (checkBox.equals(_premiumPlan)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PREMIUM_WAIVER_PLAN + "-1-" + PREMIUM_WAIVER_PLAN + "- -B-A"));
			} else {
				tables.remove((PREMIUM_WAIVER_PLAN + "-1-"
				        + PREMIUM_WAIVER_PLAN + "- -B-A"));
			}
		} else if (checkBox.equals(_premiumDisability)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PREMIUM_WAIVER_DISABILITY + "-1-"
				        + PREMIUM_WAIVER_DISABILITY + "- -B-A"));
			} else {
				tables.remove((PREMIUM_WAIVER_DISABILITY + "-1-"
				        + PREMIUM_WAIVER_DISABILITY + "- -B-A"));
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

		getPremiumDisability().setSelected(false);
		getPremiumPlan().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			AC_RiderBnf aTLC_Tax;

			aTLC_Tax = new AC_RiderBnf();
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
