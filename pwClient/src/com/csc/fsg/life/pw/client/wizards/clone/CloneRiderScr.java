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
 * Class CloneRiderScr
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CloneRiderScr {

	private JPanel _crsPanel = null;

	private JScrollPane _crsScroll = null;

	private CloneRider _cloneRider = null;

	private JPanel panelInScroll = null;

	private JScrollPane mainScroll = null;

	private ProductWizardApplet _applet;

	private RiderButtonsPanel riderButtonsPanel = null;

	private CloneRiderInternalFrame cif = null;

	public static final int LOG_INDEX = 13;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor CloneRiderScr
	 */

	public CloneRiderScr() {

		super();
		initialize();
	}

	/**
	 * Constructor CloneRiderScr
	 * 
	 * @param applet
	 * @param crf
	 */

	public CloneRiderScr(ProductWizardApplet applet, CloneRiderInternalFrame crf) {

		super();
		_applet = applet;
		cif = crf;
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
				                "CloneRiderScr_PanelInScroll.pls.txt"),
				        new HashMap<String, Object>());
				Object cc = PanelBuilderFactory.createCellConstraints(1, 1);
				panelInScroll.add(getCloneRider().get_ccsPanel(), cc);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return panelInScroll;
	}

	private void initialize() {

		try {
			get_crsScroll();
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	/**
	 * Method getCloneRider
	 * 
	 * @return
	 */

	public CloneRider getCloneRider() {
		if (_cloneRider == null) {
			_cloneRider = new CloneRider(_applet, getRiderButtonsPanl());
		}
		return _cloneRider;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	/**
	 * Method getRiderButtonsPanl
	 * 
	 * @return
	 */

	public RiderButtonsPanel getRiderButtonsPanl() {
		if (riderButtonsPanel == null) {
			riderButtonsPanel = new RiderButtonsPanel(_applet, cif);
		}
		return riderButtonsPanel;
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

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
			compMap.put("ridersPanel", getRiderButtonsPanl().get_buttonPanel());

			_crsPanel = PanelBuilderFactory.createPanel(getClass().getResource(
			        "CloneRiderScr.pls.txt"), compMap);
		}
		return _crsPanel;
	}
}
