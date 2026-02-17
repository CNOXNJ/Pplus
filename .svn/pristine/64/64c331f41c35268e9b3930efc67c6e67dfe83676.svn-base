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

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: ENH960, ENH961, WMABASEIXI-3790, WMABASEIXI-3751 */
// ENH960 - added class
// WMABASEIXI-3751 - pass row count to jsp

/**
 * Class ActionExport
 * 
 * @author CSC-FSG,E.Hartford
 */


public class ActionReport extends AbstractAction {

	ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionReport
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionReport(String text, ProductWizardApplet applet) {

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
		
		int rowCount = 0;
		
		try {
			String prjList = _applet.getExportProjects();
			String tables = _applet.getExportTableIds();
			String users = _applet.getExportUserIds();

			HttpComm httpComm = _applet.getHttpComm(); 
			httpComm.addFormParameter("envId", _applet.getExportSource());
			httpComm.addFormParameter("projects", prjList);
			httpComm.addFormParameter("tables", tables);
			httpComm.addFormParameter("users", users);
			httpComm.addFormParameter("format", "report");
			httpComm.addFormParameter("command", "count");
			httpComm.addFormParameter(Actions.ACTION, Actions.RCMExportAction);
			
			StringBuffer sb = new StringBuffer();
			int rc = httpComm.postForm(sb, false);

			if (rc == 200) {
				String response = sb.toString();
				// remove trailing newline
				if (response.endsWith("\n"))
					response = response.substring(0, response.length() - 1);
				rowCount = Integer.parseInt(response);
			} else {
				CscModalDialog.handleErrorResponse(rc, httpComm, "Action Error");
			}

		} catch (Exception ex) {
			_log.error(ex.getMessage(), ex);
		}
		
		String sParams = "?rowCount=" + rowCount;
		
		// WMABASEIXI-3790 - don't test for frame type
		_applet.sendBrowserRequest("jsp/rcmReport.jsp" + sParams, "WIP Report");
	}
}
