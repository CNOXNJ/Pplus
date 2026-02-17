/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.utils;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;

public class Introspect {

	private transient static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	
	public Introspect() {

		super();
	}

	public static void logMethods(Object source) {

		StringBuffer output = new StringBuffer(
				"\n************METHODS*************\n");

		try {

			Class<? extends Object> c = source.getClass();
			Method[] publicMethods = c.getMethods();

			for (Method method : publicMethods) {
				if (method.getParameterTypes().length == 0
						&& (!method.getReturnType().getName().equals("void"))) {
					output.append("\n");
					// log.debug(""+method.getReturnType().isPrimitive());
					// JDK5, arguments should be Object[] or cast to Object[]
					Object[] vargs = null;
					if (method.getReturnType().isPrimitive()) {
						output.append(method.getName() + " : "
								+ method.invoke(source, vargs));
					} else {
						Object retValue = method.invoke(source, vargs);
						// log.debug("----------DESCRIBING INNER
						// VARIABLES---------");

						if (retValue != null && shouldContinue(retValue)) {
							// log.debug("%%%"+retValue.getClass());
							if (retValue instanceof String)
								output.append(method.getName() + " : "
										+ retValue);
							else if ((retValue.getClass() != null)) {
								// log.debug("get class
								// "+retValue.getClass());

								if ((retValue.getClass().getPackage() != null)) {
									log(retValue);
								}
							}
							// log.debug("---------------------END---------------------");
						} else {
							output.append(method.getName() + " : " + retValue);
						}
					}
				} else {
					// output.append("\n");
					// output.append(method.getName()+" : Needs
					// arguments");
				}
			}
			output.append("\ntoString : " + source.toString());

		} catch (Exception e) {
			log.error("Exception in method processing", e);
		}
		output.append("\n\n************END*************");
		log.info(output.toString());
	}

	public static boolean shouldContinue(Object retValue) {

		final String className = retValue.getClass().getName();
		if (className.equals("java.lang.Class"))
			return false;
		if (className.equals("java.lang.Object"))
			return false;
		if (className.equals("java.lang.String"))
			return false;
		if (className.startsWith("java."))
			return false;

		return true;
	}

	public static void logFields(Object source) {

		StringBuffer output = new StringBuffer("************FIELDS(" + source
				+ ")*************\n");
		try {

			Class<? extends Object> c = source.getClass();
			Field[] publicFields = c.getFields();

			for (int i = 0; i < publicFields.length; i++) {
				output.append("\n");
				output.append(publicFields[i].getName() + " : "
						+ publicFields[i].get(source));
			}

		} catch (Exception e) {
			log.error("", e);
		}
		log.info(output.toString());
	}

	public static void log(Object source) {

		logFields(source);
		logMethods(source);
	}

	// public static void main(String[] args) {
	//
	// String hello = "murali";
	// Introspect.log(hello);
	// // Introspect.log(new javax.swing.UIManager());
	// }
}
