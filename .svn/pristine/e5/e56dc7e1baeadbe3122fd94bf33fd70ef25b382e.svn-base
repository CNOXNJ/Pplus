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

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;

/**
 * Class ActionOta
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionOta extends AbstractAction {

	ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionOta
	 * 
	 * @param text
	 * @param applet
	 * @param enabled
	 */

	public ActionOta(String text, ProductWizardApplet applet, boolean enabled) {

		super(text);
		setEnabled(enabled);
		_applet = applet;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		try {
			// _applet.getAppletContext().showDocument( new URL(
			// _applet.getServerUrl() + "ota.html" ) );
			_applet.getAppletContext().showDocument(
			        new URL("http://eh039150:8080/ota/main.jsp"));
		} catch (MalformedURLException x) {
			_log.error(x.getClass().getName() + ": " + x.getMessage(), x);
		}
	}
}
