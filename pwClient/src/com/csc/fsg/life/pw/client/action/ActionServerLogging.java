/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import com.csc.fsg.life.pw.client.*;
import java.net.*;
import java.awt.event.*;
import javax.swing.*;
import org.apache.commons.logging.Log;
import com.csc.fsg.life.pw.client.PWClientLogManager;

/**
 * Class ActionServerLogging
 */

public class ActionServerLogging extends AbstractAction {

	private static Log _log = PWClientLogManager.getLog();

	ProductWizardApplet _applet;

	/**
	 * Constructor ActionServerLogging
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionServerLogging(String text, ProductWizardApplet applet,
	        boolean enabled) {

		super(text);
		_applet = applet;
		setEnabled(enabled);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		try {
			_applet.getAppletContext().showDocument(
			        new URL(_applet.getServerUrl() + "jsp/logging.jsp"),
			        "csclogging");
		} catch (MalformedURLException x) {
			_log.error(x.getClass().getName() + ": " + x.getMessage(), x);
		}
	}
}
