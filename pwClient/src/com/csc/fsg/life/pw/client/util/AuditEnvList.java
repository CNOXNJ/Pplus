/*
 * Created on Jan 3, 2007
 *
 * TODO To change the template for this generated file go to
 * Window - Preferences - Java - Code Style - Code Templates
 */
package com.csc.fsg.life.pw.client.util;

import java.util.Vector;
import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.common.EnvironmentElement;

/* Modifications: T0091, ENH961 */

/**
 * @author smunigun
 * 
 * TODO To change the template for this generated type comment go to Window -
 * Preferences - Java - Code Style - Code Templates
 */
public class AuditEnvList {

	public static void getAuditEnvironments(Vector<EnvironmentElement> sourceEnvs,
			HttpComm _httpComm, ProductWizardApplet _parent) {

		try {

			StringBuffer results = new StringBuffer();
			_httpComm.addFormParameter(Actions.ACTION,
					Actions.AuditEnvironmentsAction);
			int rc = _httpComm.postForm(results, false);

			if (rc != 200) {
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}

			if (results.length() != 0) {
				String[] tokens = results.toString().split("\\n");
				for (String envEleStr : tokens) {
					if (envEleStr.trim().length() > 0) {
						String[] envTokens = envEleStr.split("\\t");
						EnvironmentElement ele = new EnvironmentElement(0,
								envTokens[1], envTokens[0]);
						sourceEnvs.addElement(ele);
					}
				}
			}

		} catch (Exception e) {
			PWClientLogManager.getLog().info(e.getStackTrace());
			CscModalDialog.showError( e.getMessage(),
					"Error while getting external audit environments");
			return;
		}
	}
}
