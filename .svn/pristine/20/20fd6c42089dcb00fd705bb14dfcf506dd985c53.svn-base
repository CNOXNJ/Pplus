package com.csc.fsg.life.xg.servlet.transformation;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.*;

import javax.servlet.http.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.webapp.xg.common.SessionData;
import com.csc.fsg.life.webapp.xg.lib.action.XGActionServlet;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.servlet.XGBaseHttpServlet;
import com.csc.fsg.life.xg.servlet.common.*;

public class TransformationBaseServlet extends XGBaseHttpServlet {

	private static final long serialVersionUID = 1171430990952788214L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void processTSVRequest(
			BufferedReader br, 
			HttpServletRequest req,
			HttpServletResponse res) 
			throws Exception {
	}

	public void processFormRequest(
			HttpServletRequest req,
			HttpServletResponse res) 
			throws Exception {
	}

	public void doPost(HttpServletRequest req, HttpServletResponse res) {
		
		try {
			// Check if the session is valild or not.
			SessionData sessionData = XGActionServlet.getSessionData(req);
			String envKey = sessionData.getUserData().getEnvironment();
			List list = (List) getObjectFromClient(req, false);

			String exprName = (String) list.get(0);
			String exprXML = (String) list.get(1);

			Expression expr = Expression.parse(exprXML);
			String exprCode = buildFunction(expr, exprName);

			//log.info(exprCode);

			int status = DynamicClassCreator.createClass(exprName, exprCode,
					"TRANSFORMATION", envKey);

			String message = "SUCCESS";
			if (status != 0)
				message = "FAILED";

			if (message.equals("SUCCESS"))
				updateTable((Primitive) list.get(2), exprXML, envKey);

			sendObjectToClient(res, message, false);
		} catch (Throwable e) {
			try {
				log.error("", e);
				sendObjectToClient(res, e.getMessage(), false);
			} catch (IOException ex) {
				log.error("", ex);
			}
		}
	}

	private String buildFunction(Expression expression, String functionName) {
		
		StringBuffer funParameterTypesAsInt = new StringBuffer(
				"\n\npublic  int[] getParamTypesAsInt() {  \n\nArrayList paramTypes = new ArrayList(); \n\n");

		StringBuffer funParameterTypes = new StringBuffer(
				"\n\npublic  String[] getParameterTypes() {  \n\nArrayList paramTypes = new ArrayList(); \n\n");

		StringBuffer funParameterNames = new StringBuffer(
				"\n\npublic  String[] getParameterNames() { \n\nArrayList paraNames = new ArrayList(); \n\n");

		// Iterate and gather parameter info.
		int parameterCount = analyzeExpression(expression,
				funParameterTypesAsInt, funParameterTypes, funParameterNames);

		String expr_code = expression.toCode(false);
		StringBuffer functionBuffer = new StringBuffer();
		functionBuffer.append("\n\n");
		functionBuffer.append(expr_code);
		functionBuffer.append("\n}");

		StringBuffer bodyBuffer = new StringBuffer();
		bodyBuffer.append("\n\npublic  String getName() { \n\nreturn \""
				+ functionName + "\" ;\n } \n\n");

		bodyBuffer.append("\n\npublic static Object process(IXGContext context, List paramList) throws XGException { ");
		bodyBuffer.append("\n" + functionBuffer.toString());
		bodyBuffer.append("\n\npublic int getParameterCount() {\n\n	return "
				+ parameterCount + ";\n\n}");
		bodyBuffer.append("\n\npublic int getMaxParameterCount() {\n\n	return "
				+ parameterCount + ";\n\n}");
		bodyBuffer.append("\n\npublic int getMinParameterCount() {\n\n	return "
				+ parameterCount + ";\n\n}");
		bodyBuffer.append("\n\npublic int getTransformType() {\n\n	return "
				+ " BaseTransformation.CUSTOM_FUNCTION" + ";\n\n}");
		bodyBuffer.append("\n\npublic  String getReturnType() {\n\n	return new "
						+ expression.getFuncName() + "().getReturnType();\n\n}");
		bodyBuffer.append("\n\npublic int getReturnTypeAsInt() {\n\n	return new "
						+ expression.getFuncName()
						+ "().getReturnTypeAsInt();\n\n}");

		funParameterNames.append(" \n\nString[] pNames= new String[paraNames.size()];\n\n");
		funParameterNames.append(" for (int i =0;i<paraNames.size();i++)\n");
		funParameterNames.append(" \tpNames[i] = (String)paraNames.get(i);\n\n");
		funParameterNames.append(" return pNames;\n }\n");

		funParameterTypesAsInt.append(" \n\nint[] pTypes= new int[paramTypes.size()];\n\n");
		funParameterTypesAsInt.append("try {\n");
		funParameterTypesAsInt.append(" for (int i =0;i<paramTypes.size();i++)\n");
		funParameterTypesAsInt.append(" \tpTypes[i] = Integer.parseInt((String)paramTypes.get(i));\n\n");
		funParameterTypesAsInt.append("}\ncatch(Exception e) {}\n");
		funParameterTypesAsInt.append(" return pTypes;\n }\n");

		funParameterTypes.append(" \n\nString[] pTypes= new String[paramTypes.size()];\n\n");
		funParameterTypes.append("try {\n");
		funParameterTypes.append(" for (int i =0;i<paramTypes.size();i++)\n");
		funParameterTypes.append(" \tpTypes[i] = (String)paramTypes.get(i);\n\n");
		funParameterTypes.append("}\ncatch(Exception e) {}\n");
		funParameterTypes.append(" return pTypes;\n }\n");

		bodyBuffer.append(funParameterNames.toString() + "\n\n");
		bodyBuffer.append(funParameterTypes.toString() + "\n\n");
		bodyBuffer.append(funParameterTypesAsInt.toString());

		return bodyBuffer.toString();
	}

	private int analyzeExpression(Expression e, StringBuffer funParameterTypesAsInt,
			StringBuffer funParameterTypes, StringBuffer funParameterNames) {
		
		int parameterCount = 0;
		for (Parameter p : e.getParams()) {
			if (p.isExpression()) {
				Expression expr = (Expression) p.getValue();

				// Recurse.
				parameterCount += analyzeExpression(expr, funParameterTypesAsInt, 
						funParameterTypes, funParameterNames);
			} else if (p.isVariable()) {
				
				String dataType = p.getDataType();
				String paramName = p.getValue().toString();
				funParameterTypesAsInt.append("paramTypes.add(\"" + dataType + "\");\n");
				funParameterTypes.append("paramTypes.add(\"" + dataType + "\");\n");
				funParameterNames.append("paraNames.add(\"" + paramName + "\");\n");
				parameterCount++;
			}
		}
		return parameterCount;
	}

	private boolean updateTable(Primitive func, String expressClass,
			String envKey) throws Exception {
		
		CommonHelper helper = new CommonHelper(envKey);
		func.setExpressionClass(expressClass);
		return helper.updateFunction(func);
	}
}

