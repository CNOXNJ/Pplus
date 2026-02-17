/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;

import java.util.HashMap;
import java.util.Map;

import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;

/* Modifications: T0091, T0111 */

/**
 * Class FirstScreen
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FirstScreen extends JPanel {

	private ClonePlan _clonePlan = null;

	private JPanel _crsPanel = null;

	private JScrollPane _crsScroll = null;

	private JScrollPane mainScroll = null;

	private JPanel panelInScroll = null;

	public ButtonsPanl buttonsPanel = null;

	private CloneMainFrame cmf = null;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor FirstScreen
	 * 
	 * @param cm
	 * @param applet
	 */

	public FirstScreen(CloneMainFrame cm, ProductWizardApplet applet) {

		super();
		cmf = cm;
		_applet = applet;
		initialize();
	}

	/**
	 * Constructor FirstScreen
	 */

	public FirstScreen() {

		super();
		initialize();
	}

	/**
	 * Method getMainScroll
	 * 
	 * @return
	 */

	public JScrollPane getMainScroll() {

		if (mainScroll == null) {
			try {
				mainScroll = new JScrollPane(getPanelInScroll());
				mainScroll
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return mainScroll;
	}

	/**
	 * Method getPanelInScroll
	 * 
	 * @return
	 */

	public JPanel getPanelInScroll() {

		if (panelInScroll == null) {
			try {
				panelInScroll = PanelBuilderFactory.createPanelWithEmptyBorder(
				        getClass().getResource(
				                "ClonePlanScr_PanelInScroll.pls.txt"),
				        new HashMap<String, Object>());
				Object cc = PanelBuilderFactory.createCellConstraints(1, 1);
				panelInScroll.add(getClonePlan().get_ccsPanel(), cc);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return panelInScroll;
	}

	public JScrollPane get_crsScroll() {
		if (_crsScroll == null) {
			_crsScroll = new JScrollPane(get_crsPanel());
		}
		return _crsScroll;
	}

	protected JPanel get_crsPanel() {
		if (_crsPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("mainPanel", getMainScroll());
			compMap.put("buttonsPanel", getButtonsPanl().get_buttonPanel());

			_crsPanel = PanelBuilderFactory.createPanel(getClass().getResource(
			        "FirstScreen.pls.txt"), compMap);
		}
		return _crsPanel;
	}

	public ButtonsPanl getButtonsPanl() {
		if (buttonsPanel == null) {
			buttonsPanel = new ButtonsPanl(_applet, cmf);
		}
		return buttonsPanel;
	}

	private void initialize() {

		try {
			get_crsScroll();
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	/**
	 * Method getClonePlan
	 * 
	 * @return
	 */

	public ClonePlan getClonePlan() {
		if (_clonePlan == null) {
			_clonePlan = new ClonePlan(_applet, getButtonsPanl(), cmf
			        .isPayout());
		}
		return _clonePlan;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

}
