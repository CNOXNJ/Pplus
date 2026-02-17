
package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;


import javax.swing.*;
import javax.swing.AbstractAction;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.client.util.HttpComm;

/** CCCV-D988(1)- to add audit for guideline generation */
/* Modifications: ENH961 */

public class ActionRegen extends AbstractAction {

	private ProductWizardApplet _applet;
	private CscTreeNode _node;
	private String _function = null;
	private static Log _log = PWClientLogManager.getLog();


	public ActionRegen(String text, ProductWizardApplet applet,CscTreeNode node,String function) {
		super(text);
		_applet = applet;
		_node = node;
		_function = function;
		setEnabled(false);
		
	}

	public void actionPerformed(ActionEvent e) {

		EnvironmentFrame ef = _applet.getCurrentFrame();
		String environment = ef.getEnvironmentElement().getEnvironmentSchema();
		String company = _node.getCompanyCode();
		/** CCCV-D988(1)- to add audit for guideline generation */
		String project = ef.getEnvFrame().getProject();
		HttpComm httpComm = _applet.getHttpComm();
		
		try {
			httpComm.addFormParameter("environment", environment);
			httpComm.addFormParameter("company", company);
			httpComm.addFormParameter("function", _function);
			/** CCCV-D988(1)- to add audit for guideline generation */
			httpComm.addFormParameter("project", project);
			
			StringBuffer results = new StringBuffer();
			httpComm.addFormParameter(Actions.ACTION, Actions.RegenAction);
			int rc = httpComm.postForm(results, false);

			if (rc == 200 && results.length() != 0) {
				CscDialog cscdialog = new CscDialog("Regenerate "+_function, _applet,   true);
				cscdialog.addInformation(results.toString());
				cscdialog.show();
			} else {
				CscModalDialog.handleErrorResponse(rc, httpComm, "Action Error");
			}
		} catch (Exception ex) {
			_log.error(ex.getMessage(), ex);
		}
		
	}
}
