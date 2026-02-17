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
import com.csc.fsg.life.pw.client.wizards.FundInternalFrame;

/* Modifications: WMABASEIXI-2220 */

/**
 * Class ActionAddNewFund
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionAddNewFund extends AbstractAction {

	ProductWizardApplet _applet;

	FundInternalFrame fif;

	/**
	 * Constructor ActionAddNewFund
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionAddNewFund(String text, ProductWizardApplet applet) {

		super(text);
		init(applet);
	}

	/**
	 * Constructor ActionAddNewFund
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionAddNewFund(String text, Icon icon, ProductWizardApplet applet) {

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
			fif = new FundInternalFrame("Fund", true, true, true, true, id,
			        _applet);
			fif.setVisible(true);
			_applet.getDesktopPane().add(fif, new Integer(2));
			_applet.getDesktopPane().moveToFront(fif);
			fif.setSelected(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			CscModalDialog.showError(ex.getMessage(), "Error Creating Wizard");
		}

	}
}
