package com.csc.fsg.life.xg.servlet.translation;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;

import javax.servlet.http.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.TranslationModel;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;

public class TranslationServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = -1919088566081067077L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws Exception {
	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) throws Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		List outList = new ArrayList(3);
		try {
			SessionData sd = XGActionServlet.getSessionData(req);
			String envKey = sd.getUserData().getEnvironment();
			List inList = (List) getObjectFromClient(req, true);
			String purpose = (String) inList.get(0);

			if (purpose.equals("SAVE")) {

				log.info("Saving Translation definition");

				TranslationSave translDefSave = new TranslationSave(envKey);
				TranslationModel translationModel = (TranslationModel) inList.get(1);

				String user = sd.getUserData().getUsername();
				outList = translDefSave.save(translationModel, user);
			} else if (purpose.equals("LOAD")) {

				log.info("Loading please wait...");
				TranslationData translDefData = new TranslationData(envKey);
				outList = translDefData.loadData(inList.get(1).toString(), inList.get(2).toString());
			}
			sendObjectToClient(res, outList, true);
		} catch (Throwable e) {
			log.error("", e);
			outList.clear();
			outList.add(e.getMessage());
			try {
				sendObjectToClient(res, outList, true);
			} catch (IOException ex) {
				log.error("", ex);
			}
		}
	}
}
