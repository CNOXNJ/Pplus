package com.csc.fsg.life.xg.servlet.translation;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

import javax.servlet.http.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.Primitive;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;
import com.csc.fsg.life.xg.servlet.common.*;

public class TranslationBaseServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 1517919494239449360L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws Exception {
	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) throws Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {
		String message = "SUCCESS";
		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			String envKey = sessionData.getUserData().getEnvironment();
			List info = (List) getObjectFromClient(req, false);
			String purpose = (String) info.get(0);

			if (!purpose.equals("FUNCTIONNAMESnTABLE")) {
				int status = DynamicClassCreator.createClass((String) info.get(1), (String) info.get(2), "TRANSLATION", envKey);
				if (status != 0) {
					message = "FAILED";
				}

				if (message.equals("SUCCESS")) {
					updateTable((Primitive) info.get(3), envKey);
				}

				sendObjectToClient(res, message, false);
			}
		} catch (Throwable e) {
			try {
				log.error("", e);
				sendObjectToClient(res, e.getMessage(), false);
			} catch (IOException ex) {
				log.error("", ex);
			}
		}
	}

	private boolean updateTable(Primitive func, String envKey) throws Exception {
		CommonHelper helper = new CommonHelper(envKey);
		return helper.updateFunction(func);
	}
}
