/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;
import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.AbstractAction;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;

/**
 * Class ActionWizardHelp
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: T0091, ENHUI*/

public class ActionWizardHelp extends AbstractAction {

	ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionWizardHelp
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionWizardHelp(String text, ProductWizardApplet applet) {

		super(text);
		_applet = applet;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
		_applet.sendBrowserRequest(ClientConfig.getInstance().getWizardsHelpFileURL(), "Wizard Help");
	}
}