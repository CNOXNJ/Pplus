/*
 * Created on Aug 28, 2006
 */
package com.csc.fsg.life.xg.schema.parser;

import java.util.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class JarClassLoader extends ClassLoader {

	private static final Log log = LogFactory.getLog(JarClassLoader.class);
	private JarResources jarResources;
	private Map<String, Class<?>> classes = new Hashtable<String, Class<?>>();
	private char classNameReplacementChar;

	public JarClassLoader(List<String> jarNames) {
		// Create the JarResource and suck in the .jar file.
		jarResources = new JarResources(jarNames);
	}

	public Class<?> loadClass(String className) throws ClassNotFoundException {
		return (loadClass(className, true));
	}

	public synchronized Class<?> loadClass(String className, boolean resolveIt)
			throws ClassNotFoundException {

		Class<?> result;
		byte[] classBytes;
		log.debug(">> MultiClassLoader.loadClass(" + className + ", "
				+ resolveIt + ")");

		// ----- Check our local cache of classes
		result = classes.get(className);
		if (result != null) {
			log.debug(">> returning cached result.");
			return result;
		}

		// ----- Check with the primordial class loader
		try {
			result = super.findSystemClass(className);
			log.debug(">> returning system class (in CLASSPATH).");
			return result;
		} catch (ClassNotFoundException e) {
			log.debug(">> Not a system class.", e);
		}

		// ----- Try to load it from preferred source
		// Note loadClassBytes() is an abstract method
		classBytes = loadClassBytes(className);
		if (classBytes == null) {
			throw new ClassNotFoundException();
		}

		// ----- Define it (parse the class file)
		result = defineClass(className, classBytes, 0, classBytes.length);
		if (result == null) {
			throw new ClassFormatError();
		}

		// ----- Resolve if necessary
		if (resolveIt)
			resolveClass(result);

		// Done
		classes.put(className, result);
		log.debug(">> Returning newly loaded class.");
		return result;
	}

	protected byte[] loadClassBytes(String className) {
		// Support the MultiClassLoader's class name munging facility.
		className = formatClassName(className);

		// Attempt to get the class data from the JarResource.
		return (jarResources.getResource(className));
	}

	public void setClassNameReplacementChar(char replacement) {
		classNameReplacementChar = replacement;
	}

	protected String formatClassName(String className) {
		if (classNameReplacementChar == '\u0000') {
			// '/' is used to map the package to the path
			return className.replace('.', '/') + ".class";
		}
		// Replace '.' with custom char, such as '_'
		return className.replace('.', classNameReplacementChar) + ".class";
	}
}
