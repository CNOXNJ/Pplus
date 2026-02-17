/*
 * Created on Apr 25, 2005 To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;

import javax.swing.*;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.administration.*;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.wizards.ResIntRateInternalFrame;

/* Modifications: WMABASEIXI-2220 */

/**
 * @author smunigun To change the template for this generated type comment go to
 *         Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
public class ActionVerifyAV extends AbstractAction {

	private ProductWizardApplet applet;

	public ActionVerifyAV(String name, Icon icon, ProductWizardApplet applet) {
		super(name, icon);
		this.applet = applet;
	}

	public void actionPerformed(ActionEvent e) {
		AVVerifyPanel avp = new AVVerifyPanel(applet);
		applet.getDesktopPane().add(avp, new Integer(2));
		applet.getDesktopPane().moveToFront(avp);
		// WMABASEIXI-2220 - select frame
		try {
			avp.setSelected(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			CscModalDialog.showError(ex.getMessage(), "Frame error");
		}
	}

}
