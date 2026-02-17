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
import com.csc.fsg.life.pw.common.util.Constants;

/**
 * Class ActionImportAnnualStmtRates
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
 
 /* Modifications:  ENHUI */

public class ActionImportAnnualStmtRates extends AbstractAction {

	ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionImportAnnualStmtRates
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionImportAnnualStmtRates(String text, ProductWizardApplet applet) {

		super(text);
		_applet = applet;
		setEnabled(false);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
		_applet.setImportTarget(Constants.IMPORT_TABLE26);
		_applet.setImportFilterType(_applet.getCurrentFrame().getFilterType());
		_applet.sendBrowserRequest("jsp/import.jsp?projectname="+ _applet.getCurrentFrame().getProject(), Constants.IMPORT_TABLE26);
	}
}
