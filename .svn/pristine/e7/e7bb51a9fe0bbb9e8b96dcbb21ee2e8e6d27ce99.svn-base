package com.csc.fsg.life.xg.serverutils;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.function.FunctionObject;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.utils.ObjectFromClass;

public class CreateFunctionObject {

	private static final Log log = LogFactory.getLog(CreateFunctionObject.class);

	private CreateFunctionObject() {
		super();
	}

	private static Map<String, FunctionObject> functionCache = new HashMap<String, FunctionObject>();

	public static FunctionObject getObject(String path, String envKey)
			throws XGException {

		// Get from the cache if available
		FunctionObject funcObj = functionCache.get(path);
		if (funcObj != null)
			return funcObj;

		funcObj = new FunctionObject();
		Class<?> c;
		try {
			c = Class.forName(path, true, EnvironmentInitializer.getInstance(envKey).getXgClassLoader());
		} catch (Throwable ex) {
			if ((ex instanceof ClassNotFoundException)
			        || (ex instanceof NoClassDefFoundError)) {
				// If handler class does not exist, try to recreate it
				// from its XML expression
				ClassRebuilder.dynamicallyCreateClass(path, envKey);
				try {
					c = Class.forName(path, true, EnvironmentInitializer.getInstance(envKey).getXgClassLoader());
				} catch (Throwable e) {
					throw new XGException("Error building transformation/translation class: "
					        + path + " "
					        + e.getClass().getName() + " " + e.getMessage());
				}
			} else {
				throw new XGException("Error building transformation/translation class: "
				        + path + " "
				        + ex.getClass().getName() + " " + ex.getMessage());
			}
		}

		Object[] obj = getValues(c);

		funcObj.setControlValues((String[]) obj[0]);
		funcObj.setFunctionType(((Integer) obj[1]).intValue());
		funcObj.setDefaultValue((String) obj[2]);
		funcObj.setName((String) obj[3]);
		funcObj.setParameterCount(((Integer) obj[4]).intValue());
		funcObj.setReturnType((String) obj[5]);
		funcObj.setReturnTypeAsInt(((Integer) obj[6]).intValue());
		funcObj.setParamTypesAsInt((int[]) obj[7]);
		funcObj.setParamTypes((String[]) obj[8]);
		funcObj.setParamNames((String[]) obj[9]);
		funcObj.setMinParameterCount(((Integer) obj[10]).intValue());
		funcObj.setMaxParameterCount(((Integer) obj[11]).intValue());
		funcObj.setIsPathType(((Boolean) obj[12]).booleanValue());

		// Cache the function object built.
		functionCache.put(path, funcObj);

		return funcObj;
	}

	private static Object[] getValues(Class<?> c) {

		String[] methodNames = { "getControlValues", "getFunctionType",
				"getDefaultValue", "getName", "getParameterCount",
				"getReturnType", "getReturnTypeAsInt", "getParamTypesAsInt",
				"getParameterTypes", "getParameterNames",
				"getMinParameterCount", "getMaxParameterCount", "isPathType" };

		Object[] objects = new Object[methodNames.length];

		for (int i = 0; i < methodNames.length; i++) {

			Method me = null;
			try {
				Class<?>[] nullClass = null;
				me = c.getMethod(methodNames[i], nullClass);

				if (me != null) {
					Object[] nullObject = null;
					objects[i] = me.invoke(ObjectFromClass.getObject(c), nullObject);
				} else {
					log.warn("Method Name null " + methodNames[i]);
				}
			} catch (Exception ex) {
				if (me != null)
					log.error(me.getName(), ex);
				else 
					log.error("", ex);
			}
		}
		return objects;
	}
}
