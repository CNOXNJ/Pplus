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
 * Class TLC_RiderBnf
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLC_RiderBnf extends JPanel implements ItemListener {

	private JCheckBox _riderBenifitAvail = null;

	private HyperLinkLabel _riderBenifitAvailLink = null;

	private JPanel _mainPanel = null;

	public static final String RIDER_BENIFIT_AVAILABILITY = "T007X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLC_RiderBnf
	 */

	public TLC_RiderBnf() {

		super();
		initialize();
	}

	/**
	 * Constructor TLC_RiderBnf
	 *
	 * @param applet
	 */

	public TLC_RiderBnf(ProductWizardApplet applet) {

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

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLC_RiderBnf");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLC_RiderBnf.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private HyperLinkLabel getRiderBenifitAvailLink() {

		if (_riderBenifitAvailLink == null) {
			try {
				_riderBenifitAvailLink = new HyperLinkLabel(
				        "Riders and Benefits", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT07T.htm");
				_riderBenifitAvailLink.setName("_riderBenifitAvailLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _riderBenifitAvailLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("riderBenifitAvailChk", getRiderBenifitAvail());
		compMap.put("riderBenifitAvailLink", getRiderBenifitAvailLink());
		return compMap;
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
				        + RIDER_BENIFIT_AVAILABILITY + "- -B-T"));
			} else {
				tables.remove((RIDER_BENIFIT_AVAILABILITY + "-1-"
				        + RIDER_BENIFIT_AVAILABILITY + "- -B-T"));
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
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLC_RiderBnf aTLC_RiderBnf;

			aTLC_RiderBnf = new TLC_RiderBnf();
			frame.setContentPane(aTLC_RiderBnf);
			frame.setSize(aTLC_RiderBnf.getSize());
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
