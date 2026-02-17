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
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscDialog;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.CscSwingWorker;

/**
 * Class ActionValidatePlan
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961 */

public class ActionValidatePlan extends AbstractAction {

	private ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionValidatePlan
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionValidatePlan(String text, ProductWizardApplet applet) {

		super(text);
		init(applet);
	}

	/**
	 * Constructor ActionValidatePlan
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionValidatePlan(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon);
		init(applet);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		// _applet.getWaitCursor().on();
		final CscSwingWorker worker = new CscSwingWorker() {

			public Object construct() {

				try {
					perform();
					// _applet.getWaitCursor().off();
				} catch (Exception ex) {
					_log.error(ex.getMessage(), ex);
				}
				return "TRUE";
			}

			// Runs on the event-dispatching thread.
			public void finished() {
			}
		};

		worker.start();
	}

	/**
	 * Method perform
	 */

	public void perform() {

		EnvironmentFrame ef = _applet.getCurrentFrame();
		String srcEnv = ef.getEnvironmentElement().getSchema();
		String targetEnv = ef.getPromotionTarget();
		HttpComm httpComm = _applet.getHttpComm();
		CscTree tree = ef.getTree();

		try {
			httpComm.addFormParameter("Environment", srcEnv);
			if ((targetEnv != null) && (ef.getFilterType()).equals("Promotion")) {
				httpComm.addFormParameter("TargetEnv", targetEnv);
			}

			if (tree != null) {
				Object path[] = tree.getSelectionPath().getPath();

				for (int i = 2; i < path.length; i++) {
					switch (i) {

						case 2:
							httpComm.addFormParameter("Project", "" + path[i]);
							break;
						case 3:
							httpComm.addFormParameter("Company", "" + path[i]);
							break;
						case 4:
							httpComm.addFormParameter("Product", "" + path[i]);
							break;
						default:
							break;
					}
				}
			}

			StringBuffer results = new StringBuffer();
			httpComm.addFormParameter(Actions.ACTION, Actions.ValidateAction);
			int rc = httpComm.postForm(results, false);

			if ((rc == 200) && (results.length() != 0)) {

				CscDialog cscdialog = new CscDialog("ValidatePlan", _applet,
				        true);

				cscdialog.addInformation(results.toString());
				cscdialog.show();
			} else if ((rc == 200) && (results.length() == 0)) {
				CscModalDialog.showInfo("Selected Plan is Valid",
				        "Validate Plan Result");
				// rpy
			} else {
				CscModalDialog.handleErrorResponse(rc, httpComm, "Action Error");
			}
		} catch (Exception ex) {
			_log.error(ex.getMessage(), ex);
		}
	}

	private void init(ProductWizardApplet applet) {

		setEnabled(true);
		_applet = applet;
	}
}
