package com.csc.fsg.life.xg.servlet.translation;

import java.io.*;
import java.util.*;

import javax.servlet.http.*;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.api.ITranslationSystem;
import com.csc.fsg.life.xg.db.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.serverutils.RulesUtil;
import com.csc.fsg.life.xg.servlet.*;
import com.csc.fsg.life.xg.utils.StringSortComparator;

public class TranslationInfoServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = -3517268013920379147L;

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws Exception {
	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) throws Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {
		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			String envKey = sessionData.getUserData().getEnvironment();
			List info = (List) getObjectFromClient(req, false);
			String purpose = (String) info.get(0);

			VariationInfo helper = new VariationInfo(envKey);

			// Gets a list of all rules and all functions.
			if (purpose.equals("ALLFUNCTIONS")) {
				List<Object> functionNames = helper.getAllFunctions();
				List<String> rulesnFuncNames = RulesUtil.getInstance(envKey).getAllLabelsList();
				functionNames.add(rulesnFuncNames);
				sendObjectToClient(res, functionNames, false);
			}

			// Gets a list of all translation names.
			else if (purpose.equals("TRANSLATIONS")) {
				List<String> translationNames = helper.getAllTranslationNames();
				Collections.sort(translationNames, new StringSortComparator());
				Map<String, List<String>> listMap = new HashMap<String, List<String>>();
				listMap.put(TranslationModel.NATIVE_SYSTEM, translationNames);
				obtainExternalTranslationNames(listMap);
				sendObjectToClient(res, listMap, false);
			}

			// Gets a list of all function names or all rules names.
			else if (purpose.equals("FUNCTIONS") || purpose.equals("RULES")) {
				List<String> rules = helper.getExistingRuleFunctions(purpose.equals("RULES"));
				sendObjectToClient(res, rules, false);
			}

			// Get info on a single rule or a single function.
			else if (purpose.equals("RULE") || purpose.equals("FUNCTION")) {
				RuleFunction fullRuleFunction = RulesUtil.getInstance(envKey).getFullRuleFunction((String) info.get(1));
				sendObjectToClient(res, fullRuleFunction, false);
			}

			// Gets the Primitive for a single translation.
			else if (purpose.equals("TRANSLATION_PRIMITIVE")) {
				Primitive p = helper.getTranslationFunction((String) info.get(1));
				sendObjectToClient(res, p, false);
			} else if (purpose.equals("ALLVARIATIONS")) {
				List<String> variations = helper.getAllVariationNames();
				sendObjectToClient(res, variations, false);
			}
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}

	private void obtainExternalTranslationNames(
			Map<String, List<String>> listMap) throws Exception {

		ApplicationConfig envMgr = EnvironmentFactory.getApplicationConfig();
		Properties eAdapters = envMgr.getExternalTranslationAdapters();
		Enumeration<Object> keys = eAdapters.keys();
		int len = eAdapters.size();
		for (int i = 0; i < len; i++) {
			String name = (String) keys.nextElement();
			String impl = eAdapters.getProperty(name);
			ClassLoader cl = EnvironmentInitializer.class.getClassLoader();
			ITranslationSystem its = (ITranslationSystem) cl.loadClass(impl).newInstance();
			List<String> names = its.getTranslationNames();
			Collections.sort(names, new StringSortComparator());
			listMap.put(name, names);
		}
	}
}
