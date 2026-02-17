package com.csc.fsg.life.xg.servlet.transformation;

import java.io.*;
import java.util.*;

import javax.servlet.http.*;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.dbtable.Primitive;
import com.csc.fsg.life.xg.serverutils.*;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;

public class TransformationInfoServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = -5306305799918303417L;

	public void processFormRequest(HttpServletRequest req, HttpServletResponse res) throws Exception {
	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req, HttpServletResponse res) throws Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {

		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			String envKey = sessionData.getUserData().getEnvironment();
			List info = (List) getObjectFromClient(req, false);
			String purpose = (String) info.get(0);

			if (purpose.equals("INITIALINFO")) {
				List<String> functionNames = getAllFunctionNames(envKey);
				sendObjectToClient(res, functionNames, false);
			} else if (purpose.equals("FUNCTIONINFO")) {
				String functionName = (String) info.get(1);
				Primitive function = getTransformationFunction(functionName, envKey);
				sendObjectToClient(res, function, false);
			}
		} catch (Throwable e) {
			sendErrorToClient(res, e);
		}
	}

	/**
	 * getAllFunctionNames returns a list of Translation Function names as
	 * Strings
	 * 
	 * @param envKey
	 * @return ArrayList
	 */
	private List<String> getAllFunctionNames(String envKey) throws Exception {
		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		return utilInstance.getTransformationNames();
	}

	/**
	 * getTranslationFunction returns the primitive object representing the
	 * transformation function
	 * 
	 * @param envKey
	 * @param String functionName
	 * @return Primitive
	 */
	private Primitive getTransformationFunction(String functionName, String envKey) throws Exception {

		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		Primitive function = utilInstance.getPrimitiveFunction(functionName, true);

		if (function.getHandlerClassPath() != null) {
			Object obj = CreateFunctionObject.getObject(function.getHandlerClassPath(), envKey);
			function.setHandlerClass(obj);
		}

		return function;
	}
}
