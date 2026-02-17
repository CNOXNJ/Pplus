
package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.administration.CreateCompanyPanel;
import com.csc.fsg.life.pw.client.util.CscModalDialog;

/* Modifications: T0091, WMABASEIXI-2220 */

public class ActionCreateCompany extends AbstractAction {

	private ProductWizardApplet _applet;
	

	public ActionCreateCompany(String text, ProductWizardApplet applet,boolean enabled) {
		super(text);
		_applet = applet;
		setEnabled(enabled);
	}

	public void actionPerformed(ActionEvent e) {
		CreateCompanyPanel panel = new CreateCompanyPanel(_applet);
		_applet.getDesktopPane().add(panel, new Integer(2));
		_applet.getDesktopPane().moveToFront(panel);
		// WMABASEIXI-2220 - select frame
		try {
			panel.setSelected(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			CscModalDialog.showError(ex.getMessage(), "Error Creating Frame");
		}
	}		
}
