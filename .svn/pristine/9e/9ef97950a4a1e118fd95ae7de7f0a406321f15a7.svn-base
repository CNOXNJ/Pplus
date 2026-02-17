/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import org.apache.commons.logging.Log;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.CscModalDialog;


/* Modifications:  ENH961, CCCV-E814 */
// CCCV-E814 - rewritten to call applet for number of open views, and give exit warning
//    allowing user to exit with open views.

/**
 * Class ActionExit
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionExit extends AbstractAction {

	ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionExit
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionExit(String text, ProductWizardApplet applet) {

		super(text);
		setEnabled(true);
		_applet = applet;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		int numOpenViews = _applet.getNumOpenViews();
		if ( numOpenViews > 0 ) {
			String msg = null;
			if ( numOpenViews == 1 )
				msg = "You have 1 open view.";
			else
				msg = "You have " + numOpenViews + " open views.";
			msg += "\nDo you want to exit anyway?";
			int response = CscModalDialog.askYesNo(msg, "Logout Warning", CscModalDialog.WARNING_MESSAGE);
			if ( response != CscModalDialog.OPTION_YES )
				return;
		}

		if (_applet.isApplication()) {
			System.exit(0);
		} else {
			_applet.sendBrowserRequest("jsp/login.jsp", "_self");
		}
	}
}
