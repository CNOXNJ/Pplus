package com.csc.fsg.life.xg.serverutils;

import java.util.*;

import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.servlet.common.DynamicClassCreator;

/**
 * The Class ClassRebuilder.
 */
public class ClassRebuilder {

	/**
	 * Dynamically creates java class at runtime.
	 * 
	 * @param rulefunc the rulefunc
	 * @param envKey the environment key
	 * 
	 * @throws XGException the XG exception
	 */
	public static boolean dynamicallyCreateClass(RuleFunction rulefunc, String envKey) throws XGException {

		int status = 0;
		try {
			String xmlExpr = rulefunc.getExpression();
			Expression expr = Expression.parse(xmlExpr);
			buildInnerClasses(envKey, expr);

			String typ = rulefunc.getType();
			String exprCode = expr.toCode(typ.equals("R") ? true : false);
			String transfType = typ.equals("R") ? "RULE" : "FUNCTION";
			if (!DynamicClassCreator.classExists(rulefunc.getName(), envKey))
				status = DynamicClassCreator.createClass(rulefunc.getName(), exprCode, transfType, envKey);

		} catch (Exception ex) {
			throw new XGException("Error dynamically rebuilding rule/function class: " + rulefunc.getName() + " " + ex.toString());
		}

		if (status != 0)
			throw new XGException("Dynamic build of missing rule/function " + rulefunc.getName() + " failed.");

		return true;
	}

	/**
	 * Builds classes used in an expression.
	 * 
	 * @param envKey the env key
	 * @param expr the expr
	 * 
	 * @throws XGException the XG exception
	 */
	private static void buildInnerClasses(String envKey, Expression expr) throws XGException {

		// The subordinates must be built in reverse of nested order
		// so that lower-level ones are there when the higher-level ones
		// are built. Therefore, the top level number is set to 99 and we
		// decrease it as we go lower in the Expression's tree.

		Set<String> subordinates = new TreeSet<String>();
		parseForSubordinates(expr, subordinates, 99);
		for (String s : subordinates) {

			// Remove the level number from the String.
			String className = s.substring(2);

			// This test only looks in the generated class directory.
			// Classes from compiled packages will be weeded out in
			// the createTransformation method, which knows their
			// handler class name.
			if (!DynamicClassCreator.classExists(className, envKey))
				dynamicallyCreateClass(className, envKey);
		}
	}

	/**
	 * Parses the expression for subordinates.
	 * 
	 * @param expr the expression
	 * @param subordinates the subordinates
	 * @param level the level
	 */
	private static void parseForSubordinates(Expression expr, Set<String> subordinates, int level) {

		subordinates.add(String.valueOf(level) + expr.getFuncName());
		List<Parameter> l = expr.getParams();
		for (Parameter p : l) {
			if (p.getType().equals("E"))
				parseForSubordinates((Expression) p.getValue(), subordinates, level - 1);
		}
	}

	/**
	 * Dynamically creates java class at runtime.
	 * 
	 * @param className the class name
	 * @param envKey the environment key
	 * 
	 * @throws XGException the XG exception
	 */
	public static boolean dynamicallyCreateClass(String className, String envKey) throws XGException {

		try {

			FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
			// if className length is more than 25 chars it is a translation
			if (className.length() <= 25) {
				Primitive transformation = utilInstance.getTransformation(className, true);
				if (transformation != null) {
					createTransformation(transformation, className, envKey);
					return true;
				}
			}

			// If the list is empty, it's a translation.
			String funcName = utilInstance.getTranslationLabelByVariation(className);
			if (funcName == null)
				return false;
			createTranslation(className, funcName, envKey);
			return true;
		} catch (Exception ex) {

			throw new XGException("Error dynamically rebuilding function class: " + className + " " + ex.toString());
		}
	}

	/**
	 * Creates the translation.
	 * 
	 * @param varName the translation variation
	 * @param funcName the function name
	 * @param envKey the environment key
	 * 
	 * @throws Exception the exception
	 */
	private static void createTranslation(String varName, String funcName, String envKey) throws Exception {

		StringBuffer bodyBuffer = new StringBuffer();

		FunctionsUtil utilInstance = FunctionsUtil.getInstance(envKey);
		Primitive translation = utilInstance.getTranslation(funcName);
		TranslationModel translationModel = utilInstance.getTranslationExpression(translation);
		Variation variation = translationModel.getVariation(varName);

		List<String> inputList = variation.getInputColumns();

		bodyBuffer.append("public static Object process(ArrayList paramList) throws Exception{\n\n");
		bodyBuffer.append("String functionName = \"" + funcName + "\";\n");
		bodyBuffer.append("ArrayList inputColumns = new ArrayList();\n");

		bodyBuffer.append("String outputColumn = \"" + variation.getOutputColumn() + "\";\n");

		for (int i = 0; i < inputList.size(); i++) {
			bodyBuffer.append("inputColumns.add(\"" + inputList.get(i) + "\");\n");
		}

		bodyBuffer.append("return TranslationHelper.getTranslatedValue(functionName,inputColumns,outputColumn,paramList);\n");
		bodyBuffer.append("}\n");

		bodyBuffer.append("\npublic  String getName() {\n\n");
		bodyBuffer.append("return \"" + varName + "\";\n }\n\n");

		bodyBuffer.append("\npublic  int getParameterCount() {\n\n");
		bodyBuffer.append("return " + inputList.size() + ";\n }\n\n");

		bodyBuffer.append("\npublic  int getMaxParameterCount() {\n\n");
		bodyBuffer.append("return " + inputList.size() + ";\n }\n\n");

		bodyBuffer.append("\npublic  int getMinParameterCount() {\n\n");
		bodyBuffer.append("return " + inputList.size() + ";\n }\n\n");

		bodyBuffer.append("\npublic  String getReturnType() {\n\n");
		bodyBuffer.append("return Datatypes.getLabel(getReturnTypeAsInt());\n }\n\n");

		bodyBuffer.append("\npublic  int getReturnTypeAsInt() {\n\n");
		bodyBuffer.append("return Datatypes.STRING;\n }\n\n");

		bodyBuffer.append("\npublic  int[] getParamTypesAsInt() {\n\n");
		bodyBuffer.append("int count = getParameterCount();\n");
		bodyBuffer.append("int[] types = new int[count];\n");
		bodyBuffer.append("for (int i=0;i<count;i++)\n");
		bodyBuffer.append("types[i]= Datatypes.STRING;\n");
		bodyBuffer.append("return types;\n }");

		bodyBuffer.append("\npublic  String[] getParameterTypes() {\n\n");
		bodyBuffer.append("int[] paramTypes = getParamTypesAsInt();\n");
		bodyBuffer.append("int count = getParameterCount();\n");
		bodyBuffer.append("String[] types = new String[count];\n");
		bodyBuffer.append("for (int i=0;i<count;i++)\n");
		bodyBuffer.append("types[i] = Datatypes.getLabel(paramTypes[i]);\n");
		bodyBuffer.append("return types;\n}");

		bodyBuffer.append("\npublic  String[] getParameterNames() {\n\n");
		bodyBuffer.append("ArrayList iList = new ArrayList();\n");

		for (int i = 0; i < inputList.size(); i++) {
			String inputCol = inputList.get(i);
			bodyBuffer.append("iList.add(\"" + variation.getColumnDisplayName(inputCol).toLowerCase() + "\");\n");
		}
		bodyBuffer.append("int count = iList.size();\n");
		bodyBuffer.append("String[] names = new String[count];\n");
		bodyBuffer.append("for (int j=0;j<count;j++)\n");
		bodyBuffer.append("names[j] = (String)iList.get(j);\n");
		bodyBuffer.append("return names;\n }\n\n");

		bodyBuffer.append("\npublic  int getFunctionType() {\n\n");
		bodyBuffer.append("return TRANSLATE;\n }\n\n");

		int status = DynamicClassCreator.createClass(varName, bodyBuffer.toString(), "TRANSLATION", envKey);
		if (status != 0)
			throw new XGException("Dynamic build of missing translation " + varName + " failed.");
	}

	/**
	 * Creates the transformation.
	 * 
	 * @param model the model
	 * @param className the class name
	 * @param envKey the environment key
	 * 
	 * @throws Exception the exception
	 */
	private static void createTransformation(Primitive model, String className, String envKey) throws Exception {

		// When recreating a class from XGRULE, we get here because we didn't
		// find a class in the generated class directory. If that class
		// is in a compiled package, we don't need to create it.
		if (model.getHandlerClassPath().startsWith("com")) {
			return;
		}

		String exprXML = model.getExpressionClass();
		Expression expr = Expression.parse(exprXML);
		buildInnerClasses(envKey, expr);

		String exprCode = buildFunction(expr, className);

		int status = DynamicClassCreator.createClass(className, exprCode, "TRANSFORMATION", envKey);
		if (status != 0)
			throw new XGException("Dynamic build of missing transformation " + className + " failed.");
	}

	/**
	 * Builds the function.
	 * 
	 * @param expression the expression
	 * @param functionName the function name
	 * 
	 * @return the string
	 */
	private static String buildFunction(Expression expression, String functionName) {

		StringBuffer funParameterTypesAsInt = new StringBuffer(
				"\n\npublic  int[] getParamTypesAsInt() {  \n\nArrayList paramTypes = new ArrayList(); \n\n");

		StringBuffer funParameterTypes = new StringBuffer(
				"\n\npublic  String[] getParameterTypes() {  \n\nArrayList paramTypes = new ArrayList(); \n\n");

		StringBuffer funParameterNames = new StringBuffer(
				"\n\npublic  String[] getParameterNames() { \n\nArrayList paraNames = new ArrayList(); \n\n");

		// Iterate and gather parameter info.
		int parameterCount = analyzeExpression(expression, funParameterTypesAsInt, funParameterTypes, funParameterNames);

		String expr_code = expression.toCode(false);
		StringBuffer functionBuffer = new StringBuffer();
		functionBuffer.append("\n\n");
		functionBuffer.append(expr_code);
		functionBuffer.append("\n}");

		StringBuffer bodyBuffer = new StringBuffer();
		bodyBuffer.append("\n\npublic  String getName() { \n\nreturn \"" + functionName + "\" ;\n } \n\n");

		bodyBuffer.append("\n\npublic static Object process(IXGContext context, List paramList) throws XGException { ");
		bodyBuffer.append("\n" + functionBuffer.toString());
		bodyBuffer.append("\n\npublic int getParameterCount() {\n\n   return " + parameterCount + ";\n\n}");
		bodyBuffer.append("\n\npublic int getMaxParameterCount() {\n\n    return " + parameterCount + ";\n\n}");
		bodyBuffer.append("\n\npublic int getMinParameterCount() {\n\n    return " + parameterCount + ";\n\n}");
		bodyBuffer
				.append("\n\npublic int getTransformType() {\n\n    return " + " BaseTransformation.CUSTOM_FUNCTION" + ";\n\n}");
		bodyBuffer.append("\n\npublic  String getReturnType() {\n\n   return new " + expression.getFuncName()
				+ "().getReturnType();\n\n}");
		bodyBuffer.append("\n\npublic int getReturnTypeAsInt() {\n\n  return new " + expression.getFuncName()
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

	/**
	 * Analyze expression.
	 * 
	 * @param e the expression
	 * @param funParameterTypesAsInt the function parameter types as int
	 * @param funParameterTypes the function parameter types
	 * @param funParameterNames the function parameter names
	 * 
	 * @return the int
	 */
	private static int analyzeExpression(Expression e, StringBuffer funParameterTypesAsInt, StringBuffer funParameterTypes,
			StringBuffer funParameterNames) {

		int parameterCount = 0;

		for (Iterator<Parameter> itt = e.getParams().iterator(); itt.hasNext();) {
			Parameter p = itt.next();
			if (p.isExpression()) {
				Expression expr = (Expression) p.getValue();

				// Recurse.
				parameterCount += analyzeExpression(expr, funParameterTypesAsInt, funParameterTypes, funParameterNames);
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
}
