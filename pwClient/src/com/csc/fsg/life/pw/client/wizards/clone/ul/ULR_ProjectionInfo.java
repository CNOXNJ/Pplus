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
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class ULR_ProjectionInfo
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULR_ProjectionInfo extends JPanel implements ItemListener {

	private JCheckBox _projectionSpec = null;

	private JPanel _mainPanel = null;

	public static final String PROJECTION_SPEC = "T097X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private HyperLinkLabel _projectionTableLink = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULR_ProjectionInfo
	 */

	public ULR_ProjectionInfo() {

		super();
		initialize();
	}

	/**
	 * Constructor ULR_ProjectionInfo
	 *
	 * @param applet
	 */

	public ULR_ProjectionInfo(ProductWizardApplet applet) {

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

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULR_ProjectionInfo");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

	}

	private HyperLinkLabel getprojectionTableLink() {

		if (_projectionTableLink == null) {
			try {
				_projectionTableLink = new HyperLinkLabel("Projection Table",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T097X.htm");
				_projectionTableLink.setName("projectionTableLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _projectionTableLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("projectionTableChk", getProjectionSpec());
		compMap.put("projectionTableLink", getprojectionTableLink());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULR_ProjectionInfo.pls.txt"), initMap());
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

		if (checkBox.equals(_projectionSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PROJECTION_SPEC + "-1-" + PROJECTION_SPEC + "- -R-U"));
			} else {
				tables
				        .remove((PROJECTION_SPEC + "-1-" + PROJECTION_SPEC + "- -R-U"));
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

}
