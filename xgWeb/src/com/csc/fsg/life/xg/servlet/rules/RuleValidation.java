package com.csc.fsg.life.xg.servlet.rules;

import java.io.*;
import java.lang.reflect.Method;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

public class RuleValidation {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private RuleValidation() {
		super();
	}

	public static int validate(String rule) throws Exception {

		Class mainClass = Class.forName("com.sun.tools.javac.Main");
		File file = File.createTempFile("jav", ".java", 
				new File(System.getProperty("user.dir")));

		String filename = file.getName();
		String classname = filename.substring(0, filename.length() - 5);

		PrintWriter out = new PrintWriter(new FileOutputStream(file));

		out.println("public class " + classname + " {");
		out.println("    public static void main(String[] args) throws Exception {");
		out.print(rule + "\n return; } }");

		out.flush();
		out.close();

		String[] args = new String[] { 
			"-d", System.getProperty("user.dir"), filename 
		};

		//int status = javac.compile(args);
		Class[] paramClasses = new Class[1];
		paramClasses[0] = args.getClass();
		Method m = mainClass.getMethod("compile", paramClasses);
		Integer ret = (Integer)m.invoke(mainClass.newInstance(),
					new Object[] { args });
		int status = ret.intValue();

		// delete the temp files
		if (file.exists())
			file.delete();
		File tempClass = new File(file.getParent(), classname + ".class");
		if (tempClass.exists())
			tempClass.delete();

		return status;
	}

   public static int validate(String rule, String className, String envKey)
			throws Exception {

		Class mainClass = Class.forName("com.sun.tools.javac.Main");
		EnvironmentInitializer env = EnvironmentInitializer.getInstance(envKey);
		String javaclasspath = env.getClasspath();

		String directory = env.getSrcFunctionsDir();
		File file = new File(directory + File.pathSeparator + className + ".java");

		log.info("Directory " + directory + "ClassName " + className);

		file.deleteOnExit();

		PrintWriter out = new PrintWriter(new FileOutputStream(file));

		out.println(rule);
		out.flush();
		out.close();

		String[] args = 
			new String[] { 
				"-classpath", 
				javaclasspath, 
				"-d",
				directory, 
				file.getAbsoluteFile().toString() };

		//int status = javac.compile(args);
		Class[] paramClasses = new Class[1];
		paramClasses[0] = args.getClass();
		Method m = mainClass.getMethod("compile", paramClasses);
		Integer ret = (Integer)m.invoke(mainClass.newInstance(),
					new Object[] { args });
		int status = ret.intValue();

		// delete the temp files
		if (file.exists())
			file.delete();
		File tempClass = new File(directory + File.pathSeparator + className + ".class");
		if (tempClass.exists())
			tempClass.delete();

		return status;
	}
}
