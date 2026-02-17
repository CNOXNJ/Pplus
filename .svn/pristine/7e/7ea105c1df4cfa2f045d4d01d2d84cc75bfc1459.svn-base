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
 * Class ULC_ResrProjections
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULC_ResrProjections extends JPanel implements ItemListener {

	private JCheckBox _projectionSpec = null;

	private HyperLinkLabel _projectionSpecLink = null;

	private JPanel _mainPanel = null;

	public static final String PROJECTION_SPEC = "T097X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULC_ResrProjections
	 */

	public ULC_ResrProjections() {

		super();
		initialize();
	}

	/**
	 * Constructor ULC_ResrProjections
	 *
	 * @param applet
	 */

	public ULC_ResrProjections(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getProjectionSpec() {

		if (_projectionSpec == null) {
			try {
				_projectionSpec = new JCheckBox();
				_projectionSpec.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _projectionSpec;
	}

	private HyperLinkLabel getProjectionSpecLink() {

		if (_projectionSpecLink == null) {
			try {
				_projectionSpecLink = new HyperLinkLabel(
				        "Projection Specifications", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T097X.htm");
				_projectionSpecLink.setName("_projectionSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _projectionSpecLink;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULC_ResrProjections");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULC_ResrProjections.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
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

		if (checkBox.equals(_projectionSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PROJECTION_SPEC + "-1-" + PROJECTION_SPEC + "- -B-U"));
			} else {
				tables
				        .remove((PROJECTION_SPEC + "-1-" + PROJECTION_SPEC + "- -B-U"));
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
		getProjectionSpec().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			ULC_ResrProjections aULC_ResrProjections;

			aULC_ResrProjections = new ULC_ResrProjections();
			frame.setContentPane(aULC_ResrProjections);
			frame.setSize(aULC_ResrProjections.getSize());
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
