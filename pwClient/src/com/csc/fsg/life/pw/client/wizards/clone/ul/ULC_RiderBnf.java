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
 * Class ULC_RiderBnf
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULC_RiderBnf extends JPanel implements ItemListener {

	private JCheckBox _riderBenifitAvail = null;

	private JCheckBox _premiumDisability = null;

	private HyperLinkLabel _riderBenifitAvailLink = null;

	private HyperLinkLabel _premiumDisabilityLink = null;

	private JPanel _mainPanel = null;

	public static final String RIDER_BENIFIT_AVAILABILITY = "T007X";

	public static final String PREMIUM_DISABILITY = "T058X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULC_RiderBnf
	 */

	public ULC_RiderBnf() {

		super();
		initialize();
	}

	/**
	 * Constructor ULC_RiderBnf
	 *
	 * @param applet
	 */

	public ULC_RiderBnf(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getRiderBenifitAvail() {

		if (_riderBenifitAvail == null) {
			try {
				_riderBenifitAvail = new JCheckBox();
				_riderBenifitAvail.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _riderBenifitAvail;
	}

	private JCheckBox getPremiumDisability() {

		if (_premiumDisability == null) {
			try {
				_premiumDisability = new JCheckBox();
				_premiumDisability.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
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

	private HyperLinkLabel getRiderBenifitAvailLink() {

		if (_riderBenifitAvailLink == null) {
			try {
				_riderBenifitAvailLink = new HyperLinkLabel(
				        "Riders and Benefits", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T007X.htm");
				_riderBenifitAvailLink.setName("_riderBenifitAvailLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _riderBenifitAvailLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULC_RiderBnf.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("riderBenifitAvailChk", getRiderBenifitAvail());
		compMap.put("riderBenifitAvailLink", getRiderBenifitAvailLink());
		compMap.put("premiumDisabilityChk", getPremiumDisability());
		compMap.put("premiumDisabilityLink", getPremiumDisabilityLink());
		return compMap;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULC_RiderBnf");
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

		if (checkBox.equals(_riderBenifitAvail)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RIDER_BENIFIT_AVAILABILITY + "-1-"
				        + RIDER_BENIFIT_AVAILABILITY + "- -B-U"));
			} else {
				tables.remove((RIDER_BENIFIT_AVAILABILITY + "-1-"
				        + RIDER_BENIFIT_AVAILABILITY + "- -B-U"));
			}
		} else if (checkBox.equals(_premiumDisability)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PREMIUM_DISABILITY + "-1-" + PREMIUM_DISABILITY + "- -B-U"));
			} else {
				tables
				        .remove((PREMIUM_DISABILITY + "-1-"
				                + PREMIUM_DISABILITY + "- -B-U"));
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

		getRiderBenifitAvail().setSelected(false);
		getPremiumDisability().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			ULC_RiderBnf aULC_RiderBnf;

			aULC_RiderBnf = new ULC_RiderBnf();
			frame.setContentPane(aULC_RiderBnf);
			frame.setSize(aULC_RiderBnf.getSize());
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
