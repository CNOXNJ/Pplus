/**
 * Created on Nov 7, 2002
 *
 * To change this generated comment edit the template variable "filecomment":
 * Window>Preferences>Java>Templates.
 * To enable and disable the creation of file comments go to
 * Window>Preferences>Java>Code Generation.
 */
package com.csc.fsg.life.xg.servlet.translation;

import java.io.BufferedReader;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;
import com.csc.fsg.life.xg.tablemodels.translation.TranslationTableModel;

/**
 *
 * Start Here
 * 
 * @author mchintal
 */
public class DataSaveServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 5891803217099950282L;

	public void processFormRequest(
		HttpServletRequest req,
		HttpServletResponse res)
		throws ServletException, IOException, Exception {
	}

	public void processTSVRequest(
		BufferedReader br,
		HttpServletRequest req,
		HttpServletResponse res)
		throws ServletException, IOException, Exception {
	}
	

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {
			// Check if the session is valild or not.
			SessionData sd = XGActionServlet.getSessionData(req);
			String envKey = sd.getUserData().getEnvironment();
			TranslationTableModel tableModel = (TranslationTableModel)getObjectFromClient(req, false);
			DataSaveHelper saveHelper = new DataSaveHelper(tableModel, envKey);
			
			sendObjectToClient(res,new StringBuffer(saveHelper.save()),false);
				
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}
}
