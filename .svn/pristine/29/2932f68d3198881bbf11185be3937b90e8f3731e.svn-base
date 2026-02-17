/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Icon;
import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;

/* Modifications: CCCV-D506, ENH961, WMABASEIXI-4651, WMABASEIXI-4684 */

/**
 * Class ActionSaveToWIP
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionSaveToWIP extends AbstractAction {

	private ProductWizardApplet _applet = null;

	private EnvironmentFrame ef = null;

	private String _schema = null;

	private HttpComm httpComm = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionSaveToWIP
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionSaveToWIP(String text, ProductWizardApplet applet) {

		super(text);
		setEnabled(false);
		_applet = applet;
	}

	/**
	 * Constructor ActionSaveToWIP
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionSaveToWIP(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon);
		setEnabled(false);
		_applet = applet;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		ef = _applet.getCurrentFrame();
		_schema = ef.getEnvironmentElement().getSchema();
		String target = ef.getPromotionTarget();
		_log.debug("In the ActionSaveToWIP,EnvironmentFrame '" + ef + "'");
		_log.debug("In the ActionSaveToWIP,Environment Schema '" + _schema
		        + "'");

		try {
			int chosenOption = CscModalDialog.askYesNo("Do you want to defer the Promotion of the package?" ,
	                "Defer Promotion", CscModalDialog.QUESTION_MESSAGE);
			if (chosenOption == CscModalDialog.OPTION_YES) {
				StringBuffer results = new StringBuffer();

				httpComm = _applet.getHttpComm();
				httpComm.addFormParameter("Environment", _schema);
				httpComm.addFormParameter("TargetEnv", target);
				httpComm.addFormParameter("OPERATION", "BULK_EXCLUDE");
				httpComm
				        .addFormParameter(Actions.ACTION, Actions.ExcludeAction);
				int rc = httpComm.postForm(results, false);

				if (rc == 200) {
					CscModalDialog.showInfo("The package has been successfully deferred for Promotion.",
					                "Defer Promotion");
					ef.dispose();
					// WMABASEIXI-4651 - call resetFilterPage
					_applet.getToolsFrame().resetFilterPage(true);
				}
				// rpy
				else{
					// WMABASEIXI-4684 - tweak dialog title
					CscModalDialog.handleErrorResponse(rc, httpComm, "Defer Promotion Results");
				}
			}
		} catch (Exception ex) {
			_log.error(ex.getClass().getName() + ": " + ex.getMessage(), ex);
		}
	}
}
