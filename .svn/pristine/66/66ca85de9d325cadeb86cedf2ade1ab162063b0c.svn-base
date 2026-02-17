/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;
import java.util.Iterator;
import java.util.List;

import javax.swing.AbstractAction;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.CscSwingWorker;
import com.csc.fsg.life.pw.client.util.TaskFrame;
import com.csc.fsg.life.pw.common.stream.ListStream;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: ENH961 */

/**
 * Class ActionPromotion
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionPromotion extends AbstractAction {

	private String _packageId = "";
	private String _packageName = "";

	private ProductWizardApplet _applet;

	private String env;

	private String targetSchema = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionPromotion
	 * 
	 * @param text
	 * @param applet
	 * @param packageName
	 * @param env
	 * @param target
	 */

	public ActionPromotion(String text, ProductWizardApplet applet,
	        String packageId, String packageName, String envVar, String target) {

		super(text);
		setEnabled(false);
		_packageId = packageId;
		_packageName = packageName;
		_applet = applet;
		this.env = envVar;
		targetSchema = target;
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

	// ENH961 - rewritten to use TaskFrame
	public void perform() {

		try {
			HttpComm httpComm = _applet.getHttpComm();
			httpComm.addFormParameter("User", _applet.getUserId());
			httpComm.addFormParameter("packageName", _packageName);
			httpComm.addFormParameter("packageId", _packageId);
			httpComm.addFormParameter("Environment", env);
			httpComm.addFormParameter("TargetEnv", targetSchema);
			StringBuffer results = new StringBuffer();
			EnvironmentFrame ef = _applet.getCurrentFrame();

			if (ef.isControl_forceCompValidation_Pressed())
				httpComm.addFormParameter("forceCompValidation", "YES");
			
			if (ef.isShift_bypassGLV_Pressed())
				httpComm.addFormParameter("byPassGLV", "YES");
			
			if (ef.is_M_bypassMinPlanValidation_Pressed())
				httpComm.addFormParameter("byPassMinPlanStructValidation", "YES");
			
			if (ef.is_U_bypassULGuideLineLGen_Pressed())
				httpComm.addFormParameter("byPassULGuideLinesGen", "YES");
			
			if (ef.is_R_bypassReservesGenaration_Pressed())
				httpComm.addFormParameter("byPassReservesGen", "YES");

			httpComm.addFormParameter(Actions.ACTION, Actions.PromotionAction);
			//int rc = httpComm.postForm(results, false);
			TaskFrame dlg = new TaskFrame(_applet, "Promote", httpComm);
			dlg.setVisible(true);
			if ( dlg.isSuccessful() ) {
				ef.dispose();
				_applet.getToolsFrame().resetFilterPage(true);
			}
		} catch (Exception exception) {
			_log.error("Action Exception:ActionPromotion in actionPerformed() "
			        + exception.getMessage());
		}
	}

}
