/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import java.awt.Dimension;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Icon;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.wizards.ResIntRateInternalFrame;

/* Modifications: WMABASEIXI-2220 */

/**
 * Class ActionUpdateReserveInterestRates
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionUpdateReserveInterestRates extends AbstractAction {

	ProductWizardApplet _applet;

	ResIntRateInternalFrame uif;

	/**
	 * Constructor ActionUpdateReserveInterestRates
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionUpdateReserveInterestRates(String text,
	        ProductWizardApplet applet) {

		super(text);
		init(applet);
	}

	/**
	 * Constructor ActionUpdateReserveInterestRates
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionUpdateReserveInterestRates(String text, Icon icon,
	        ProductWizardApplet applet) {

		super(text, icon);
		init(applet);
	}

	private void init(ProductWizardApplet applet) {

		setEnabled(false);
		_applet = applet;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		Dimension d = _applet.getSize();
		Double dw = new Double(0.9 * d.getWidth());
		Double dh = new Double(0.9 * d.getHeight());
		Dimension id = new Dimension(dw.intValue(), dh.intValue());

		// WMABASEIXI-2220 - select frame
		try {
			uif = new ResIntRateInternalFrame("URR", true, true, true, true,
			        id, _applet);
			uif.setVisible(true);
			_applet.getDesktopPane().add(uif, new Integer(2));
			_applet.getDesktopPane().moveToFront(uif);
			uif.setSelected(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			CscModalDialog.showError(ex.getMessage(), "Error Creating Wizard");
		}

	}
}
