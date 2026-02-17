/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi.brcc;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JCheckBox;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.common.util.BrccConstants;

/* Modifications: T0091 */

/**
 * Class BrccAnnCategGUI
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccAnnCategGUI {

	private JPanel annuityPanel = null;

	private String panelName = "AnnuityPanel";

	public JCheckBox annuitysurrCBox = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor BrccAnnCategGUI
	 */

	public BrccAnnCategGUI() {
		super();
		initialize();
	}

	private void initialize() {
		getAnnuityPanel();
	}

	private void handleException(java.lang.Throwable exception, String panelName) {
		_log.error(exception.getMessage(), exception);
	}

	/**
	 * Method getAnnuitysurrCBox
	 * 
	 * @return
	 */

	public JCheckBox getAnnuitysurrCBox() {

		if (annuitysurrCBox == null) {
			try {
				annuitysurrCBox = new JCheckBox("Surrenders");
				annuitysurrCBox.setName(BrccConstants.Surrenders);
				annuitysurrCBox.setActionCommand(BrccConstants.A_SURRND);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return annuitysurrCBox;
	}

	public JPanel getAnnuityPanel() {

		if (annuityPanel == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();
				compMap.put("surrCBox", getAnnuitysurrCBox());

				annuityPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("BrccAnnCategGUI.pls.txt"), compMap);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return annuityPanel;
	}

}
