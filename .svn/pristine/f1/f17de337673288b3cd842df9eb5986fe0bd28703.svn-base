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
import com.csc.fsg.life.pw.client.wizards.clone.CloneMainFrame;

/* Modifications: WMABASEIXI-2220 */

/**
 * Class ActionClonePlan
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionClonePlan extends AbstractAction {

	ProductWizardApplet _applet;

	CloneMainFrame cif;

	private boolean _isPayoutContext = false;

	/**
	 * Constructor ActionClonePlan
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionClonePlan(String text, ProductWizardApplet applet,
	        boolean isPayout) {

		super(text);
		init(applet, isPayout);
	}

	/**
	 * Constructor ActionClonePlan
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionClonePlan(String text, Icon icon, ProductWizardApplet applet,
	        boolean isPayout) {

		super(text, icon);
		init(applet, isPayout);
	}

	private void init(ProductWizardApplet applet, boolean isPayout) {

		setEnabled(false);
		_applet = applet;
		_isPayoutContext = isPayout;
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

		String title = (_isPayoutContext) ? "Clone A Payout Plan"
		        : "Clone A Plan";
		cif = new CloneMainFrame(title, true, true, true, true, id, _applet,
		        _isPayoutContext);
		cif.setVisible(true);
		_applet.getDesktopPane().add(cif, new Integer(2));
		_applet.getDesktopPane().moveToFront(cif);
		// WMABASEIXI-2220 - select frame
		try {
			cif.setSelected(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			CscModalDialog.showError(ex.getMessage(), "Error Creating Wizard");
		}
	}
}
