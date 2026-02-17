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
import javax.swing.Icon;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;

/**
 * Class ActionAllowableValues
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications:  ENHUI */

public class ActionAllowableValues extends AbstractAction {

	ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionAllowableValues
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionAllowableValues(String text, ProductWizardApplet applet) {

		super(text);
		init(applet);
	}

	/**
	 * Constructor ActionAllowableValues
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionAllowableValues(String text, Icon icon,
	        ProductWizardApplet applet) {

		super(text, icon);
		init(applet);
	}

	private void init(ProductWizardApplet applet) {

		setEnabled(true);
		_applet = applet;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
		_applet.sendBrowserRequest("jsp/AVDirect.jsp", "Allowable Values");
	}
}
