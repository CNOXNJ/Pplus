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
 * Class ULR_Compliance
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULR_Compliance extends JPanel implements ItemListener {

	private JCheckBox _guidelineRider = null;

	private HyperLinkLabel _tamraLink = null;

	public static final String GUIDELINE_RIDER = "T048E";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private JPanel _mainPanel = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULR_Compliance
	 */

	public ULR_Compliance() {

		super();
		initialize();
	}

	/**
	 * Constructor ULR_Compliance
	 *
	 * @param applet
	 */

	public ULR_Compliance(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getGuidelineRider() {

		if (_guidelineRider == null) {
			try {
				_guidelineRider = new JCheckBox();
				_guidelineRider.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _guidelineRider;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULR_Compliance");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private HyperLinkLabel getTamraLink() {

		if (_tamraLink == null) {
			try {
				_tamraLink = new HyperLinkLabel("Guideline Premium", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T048E.htm");
				_tamraLink.setName("tamraLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _tamraLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("tamraChk", getGuidelineRider());
		compMap.put("tamraLink", getTamraLink());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULR_Compliance.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		if (e.getStateChange() == ItemEvent.SELECTED) {
			tables.add((GUIDELINE_RIDER + "-1-" + GUIDELINE_RIDER + "- -R-U"));
		} else {
			tables
			        .remove((GUIDELINE_RIDER + "-1-" + GUIDELINE_RIDER + "- -R-U"));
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
		getGuidelineRider().setSelected(false);
	}

}
