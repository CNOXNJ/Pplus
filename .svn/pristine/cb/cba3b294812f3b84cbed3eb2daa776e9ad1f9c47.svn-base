package com.csc.fsg.life.xg.servlet.common;

import java.io.*;
import java.lang.reflect.Method;

import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

public class DynamicClassCreator {

	public static boolean classExists(String className, String envKey) {

		// any class in a package is not generated.
		if (className.startsWith("com."))
			return true;

		String directory = EnvironmentInitializer.getInstance(envKey).getSrcFunctionsDir();
		File file = new File(directory + className + ".class");
		return file.exists();
	}

	public static int createClass(String className, String body, String type,
			String envKey) throws Exception {

		String directory = EnvironmentInitializer.getInstance(envKey).getSrcFunctionsDir();
		File file = new File(directory + className + ".class");
		if (file.exists())
			return -1;

		return createClassProcess(className, body, type, envKey);
	}

	public static int createClassProcess(String className, String body,
			String type, String envKey) throws Exception {

		EnvironmentInitializer eInitializer = EnvironmentInitializer.getInstance(envKey);
		String directory = eInitializer.getSrcFunctionsDir();

		//String javaclasspath = System.getProperty("java.class.path");
		String javaclasspath = eInitializer.getClasspath();
		// com.sun.tools.javac.Main javac = new com.sun.tools.javac.Main();
		Class mainClass = Class.forName("com.sun.tools.javac.Main");

		File file = new File(directory + className + ".java");
		PrintWriter out = new PrintWriter(new FileOutputStream(file));

		if (!type.equals("CUSTOM"))
			createBody(className, body, type, out);
		else
			out.println(body);

		out.flush();
		out.close();

		String[] args = new String[] { "-classpath", javaclasspath, "-d",
				directory, file.getAbsoluteFile().toString() };

		System.out.println("Class Path to compile Dynamic classes \n"+javaclasspath);

		// int status = javac.compile(args);
		Class[] paramClasses = new Class[1];
		paramClasses[0] = args.getClass();
		Method m = mainClass.getMethod("compile", paramClasses);
		Integer ret = (Integer) m.invoke(mainClass.newInstance(),
				new Object[] { args });
		int status = ret.intValue();

		if (!type.equals("CUSTOM"))
			file.delete();

		return status;
	}

	private static void createBody(String className, String body, String type,
			PrintWriter out) {

		out.println("import com.csc.fsg.life.xg.function.*;");
		out.println("import com.csc.fsg.life.xg.function.transformations.*;");
		out.println("import com.csc.fsg.life.xg.utils.* ;");
		out.println("import com.csc.fsg.life.common.*;");
		out.println("import com.csc.fsg.life.xg.exceptions.*;");
		out.println("import com.csc.fsg.life.xg.servlet.translation.*;");
		out.println("import com.csc.fsg.life.xg.*;");
		out.println("import com.csc.fsg.life.xg.api.*;");
		out.println("import java.util.* ;");
		out.println("import com.csc.fsg.life.xg.treemodels.*;\n\n");

		if (type.equals("TRANSFORMATION")) {
			out.println("public class "
							+ className
							+ " extends BaseTransformation implements java.io.Serializable{\n");
			out.println(body + "}\n");

		} else if (type.equals("TRANSLATION")) {
			out.println("public class "
							+ className
							+ " extends BaseTranslation implements java.io.Serializable {\n");
			out.println(body + "}\n");

		} else if (type.equals("RULE") || type.equals("FUNCTION")) {
			// Set interface.
			String functyp = "IXGRule";
			String funcret = "boolean";
			if (type.equals("FUNCTION")) {
				functyp = "IXGFunction";
				funcret = "Object";
			}

			out.println("public class " + className);
			out.println("  implements " + functyp);
			out.println("{    ");
			out.println("  public " + funcret
							+ " evaluate(IXGContext context)");
			out.println("     throws XGException");
			out.println("  {   ");
			out.println("     try { ");
			out.println("    " + body);
			out.println("     } ");
// SHK 10/04/2011 121754
			if (funcret.equals("boolean")) {
				out.println(" catch(ArrayIndexOutOfBoundsException aioobe) { return true; } ");
			} else {
				out.println(" catch(ArrayIndexOutOfBoundsException aioobe) { return \"\"; } ");
			}
// SHK 10/04/2011 121754
			//out.println("     catch (XGException xg) { throw xg; } ");
			out.println("     catch (Throwable e) { ");
			out.println("       ExceptionObject eo = new ExceptionObject(); ");
			out.println("       eo.setException(e);  ");
			out.println("       XGException xge = new XGException(e.getMessage()); ");
			out.println("       xge.addException(eo); ");
			out.println("       throw xge; ");
			out.println("     } ");
			out.println("  }  ");
			out.println("}    ");
		}

	}

}
