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
import com.csc.fsg.life.pw.client.wizards.uam.UAMInternalFrame;
import com.csc.fsg.life.pw.client.wizards.unreg.UnregInternalFrame;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;

/* Modifications: ENH992 */
// ENH992 - added class

/**
 * Class ActionUnregSubsets: Action to create an Unregistered Subsets
 * Wizard
 */

public class ActionUnregSubsets extends AbstractAction {

	ProductWizardApplet _applet;

	/**
	 * Constructor ActionUnregSubsets
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionUnregSubsets(String text, ProductWizardApplet applet) {

		super(text);
		init(applet);
	}

	/**
	 * Constructor ActionUnregSubsets
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionUnregSubsets(String text, Icon icon,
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
		UnregInternalFrame iframe = null;
		try {
			iframe = new UnregInternalFrame("Unregistered Subsets", true, true, true, true,
					_applet);
			iframe.setVisible(true);
			_applet.getDesktopPane().add(iframe, new Integer(2));
			_applet.getDesktopPane().moveToFront(iframe);
			iframe.setSelected(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			CscModalDialog.showError(ex.getMessage(), "Error Creating Wizard");
		}
	}
}
