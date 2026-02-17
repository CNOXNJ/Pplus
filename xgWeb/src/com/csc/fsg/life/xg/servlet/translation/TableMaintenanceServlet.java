/**
 * Created on Nov 5, 2002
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
public class TableMaintenanceServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 1685900226378183134L;
	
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
			
			String tableName = (String) getObjectFromClient(req, false);
			TableHelper tableHelper = new TableHelper(sd.getUserData().getEnvironment());
			
			TranslationTableModel tableModel = tableHelper.getTableModel(tableName);
			sendObjectToClient(res,tableModel,false);	
			
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}
}
