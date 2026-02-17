package com.csc.fsg.life.xg.servlet.rules;

import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.serverutils.ClassRebuilder;
import com.csc.fsg.life.xg.serverutils.RulesUtil;
import com.csc.fsg.life.xg.servlet.*;

public class RulesBaseServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 1L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	/**
	 * @see XGBaseHttpServlet#processTSVRequest(BufferedReader,
	 *      HttpServletRequest, HttpServletResponse)
	 */
	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) throws ServletException, IOException,
			Exception {
	}

	/**
	 * @see XGBaseHttpServlet#processFormRequest(HttpServletRequest,
	 *      HttpServletResponse)
	 */
	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws ServletException, IOException,
			Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		ArrayList responses = new ArrayList();
		RuleFunction ruleFunc = null;
		String message = "SUCCESS";

		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			String envKey = sessionData.getUserData().getEnvironment();
			ArrayList toDoList = (ArrayList) getObjectFromClient(req, false);
			String toDo = (String) toDoList.get(0);

			if (toDo.equals("VALIDATE")) {
				String valid;
				String type = (String) toDoList.get(2);
				int i = -1;

				if (!type.equals("CUSTOM")) {
					i = RuleValidation.validate((String) toDoList.get(1));
				} else {
					i = RuleValidation.validate((String) toDoList.get(1), (String) toDoList.get(3), envKey);
				}

				if (i == 0) {
					valid = "true";
				} else {
					valid = "false";
				}

				sendObjectToClient(res, valid, false);

			} else if (toDo.equals("SAVENDYNAMICCLASS")) {
				int status = 0;

				try {
					ruleFunc = (RuleFunction) toDoList.get(1);
					String xmlExpr = ruleFunc.getExpression();

					Expression expr = Expression.parse(xmlExpr);
					String typ = ruleFunc.getType();
					String exprCode = expr.toCode((typ.equals("R") ? true
							: false));

					if (log.isDebugEnabled()) {
						log.debug(Constants.NEXTLINE);
						log.debug("Rule expression: ");
						log.debug("--------------------------------------------------");
						log.debug(xmlExpr);
						log.debug("--------------------------------------------------");
						
						log.debug(Constants.NEXTLINE);
						log.debug("Rule Code: ");
						log.debug("--------------------------------------------------");
						log.debug(exprCode);
						log.debug("--------------------------------------------------");
					}

					ClassRebuilder.dynamicallyCreateClass(ruleFunc, envKey);
					saveRuleFunction(ruleFunc, envKey);
									
				} catch (Exception e) {
					log.error(e);
					message = e.getMessage();
				}
				responses.add(0, message);
				responses.add(1, ruleFunc);
				sendObjectToClient(res, responses, false);
			}
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}

	/**
	 * this method saves a Rule or Function to the database and persists it's
	 * document object
	 * 
	 * @param envKey
	 * @param RuleFunction rule or function
	 * @return boolean success
	 */
	private boolean saveRuleFunction(RuleFunction ruleFunc, String envKey)
			throws Exception {
		try{
			if (ruleFunc != null && !ruleFunc.isDefault())
				RulesUtil.getInstance(envKey).updateRuleList(ruleFunc,true);
		}
		catch (Exception e) {
			return false;
		}
		return true;
	}
}
