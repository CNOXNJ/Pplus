/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.utils;

import java.lang.reflect.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * The Class ObjectFromClass.
 */
public class ObjectFromClass {

	private transient static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	
	/**
	 * Gets the object.
	 * 
	 * @param classref the class reference
	 * @return the object
	 */
	public static Object getObject(Class<?> classref) {

		if (classref == null) {
			return null;
		}

		try {
			Object o = classref.newInstance();
			return o;
		} catch (Exception e) {
			log.error("", e);
			return null;
		}
	}

	/**
	 * Gets the object.
	 * 
	 * @param classRef the class reference
	 * @param args the arguments
	 * @return the object
	 */
	public static Object getObject(Class<?> classRef, Object[] args) {

		if (classRef == null || args == null) {
			return null;
		}

		Object o = null;

		try {
			Class[] argsClass = new Class[args.length];
			for (int i = 0; i < args.length; i++) {
				argsClass[i] = args[i].getClass();
			}

			Constructor<?> con = classRef.getConstructor(argsClass);

			if (con != null) {
				o = con.newInstance(args);
			} else {
				log.info(" Constructor is returning null");
			}
			return o;
		} catch (Exception e) {
			log.error("", e);
			return null;
		}
	}
}
