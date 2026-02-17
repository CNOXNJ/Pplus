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
 * Class AC_Reserves
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AC_Reserves extends JPanel implements ItemListener {

	private JCheckBox _reserveSpec = null;

	private JCheckBox _projectionSpec = null;

	private HyperLinkLabel _reserveSpecLink = null;

	private HyperLinkLabel _projectionSpecLink = null;

	private JPanel _mainPanel = null;

	public static final String RESERVES_PLAN_SPEC = "TA59F";

	public static final String PROJECTION_SPEC = "T097X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor AC_Reserves
	 */

	public AC_Reserves() {

		super();
		initialize();
	}

	/**
	 * Constructor AC_Reserves
	 *
	 * @param applet
	 */

	public AC_Reserves(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getReserveSpec() {

		if (_reserveSpec == null) {
			try {
				_reserveSpec = new JCheckBox();
				_reserveSpec.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _reserveSpec;
	}

	private JCheckBox getProjectionSpec() {

		if (_projectionSpec == null) {
			try {
				_projectionSpec = new JCheckBox();
				_projectionSpec.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _projectionSpec;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("AC_Reserves");
			add(getMainPanel());
		} catch (Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private HyperLinkLabel getReserveSpecLink() {
		if (_reserveSpecLink == null) {
			try {
				_reserveSpecLink = new HyperLinkLabel("Reserve", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TA59F.htm");
				_reserveSpecLink.setName("_reserveSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _reserveSpecLink;
	}

	private HyperLinkLabel getProjectionSpecLink() {

		if (_projectionSpecLink == null) {
			try {
				_projectionSpecLink = new HyperLinkLabel("Projected values",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T097X.htm");
				_projectionSpecLink.setName("_projectionSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _projectionSpecLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("AC_Reserves.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("reserveSpecChk", getReserveSpec());
		compMap.put("reserveSpecLink", getReserveSpecLink());
		compMap.put("projectionSpecChk", getProjectionSpec());
		compMap.put("projectionSpecLink", getProjectionSpecLink());
		return compMap;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_reserveSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((RESERVES_PLAN_SPEC + "-1-" + RESERVES_PLAN_SPEC + "- -B-A"));
			} else {
				tables
				        .remove((RESERVES_PLAN_SPEC + "-1-"
				                + RESERVES_PLAN_SPEC + "- -B-A"));
			}
		} else if (checkBox.equals(_projectionSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PROJECTION_SPEC + "-1-" + PROJECTION_SPEC + "- -B-A"));
			} else {
				tables
				        .remove((PROJECTION_SPEC + "-1-" + PROJECTION_SPEC + "- -B-A"));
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

		getReserveSpec().setSelected(false);
		getProjectionSpec().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			AC_Reserves aTLC_Tax;

			aTLC_Tax = new AC_Reserves();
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
