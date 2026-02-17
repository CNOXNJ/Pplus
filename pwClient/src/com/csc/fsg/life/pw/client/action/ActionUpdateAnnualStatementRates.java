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
import com.csc.fsg.life.pw.client.wizards.ASUInternalFrame;

/* Modifications: WMABASEIXI-2220 */

/**
 * Class ActionUpdateAnnualStatementRates
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionUpdateAnnualStatementRates extends AbstractAction {

	ProductWizardApplet _applet;

	ASUInternalFrame asi;

	/**
	 * Constructor ActionUpdateAnnualStatementRates
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionUpdateAnnualStatementRates(String text,
	        ProductWizardApplet applet) {

		super(text);
		init(applet);
	}

	/**
	 * Constructor ActionUpdateAnnualStatementRates
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionUpdateAnnualStatementRates(String text, Icon icon,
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
			asi = new ASUInternalFrame("ASU", true, true, true, true, id,
			        _applet);
			asi.setVisible(true);
			_applet.getDesktopPane().add(asi, new Integer(2));
			_applet.getDesktopPane().moveToFront(asi);
			asi.setSelected(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			CscModalDialog.showError(ex.getMessage(), "Error Creating Wizard");
		}
	}
}
