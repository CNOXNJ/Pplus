package com.csc.fsg.life.tools.xml;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.InputStreamReader;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;

public class SpringComponentScanResolver {
	public static void main(String[] args) throws Exception {
		String configDir = null;
		String configFile = null;
		String configScanFile = null;
		String excludedBeans = ";";
		for (int i = 0; i < args.length; i++) {
			switch (i) {
			case 0:
				configDir = args[i];
				break;
			case 1:
				configFile = args[i];
				break;
			case 2:
				configScanFile = args[i];
				break;
			default:
				excludedBeans = excludedBeans + args[i] + ";";
				break;
			}
		}
		String configLocation = configDir + File.separatorChar + configFile;
		String configLocationScan = configDir + File.separatorChar
				+ configScanFile;

		String scanStatement = scanStatementFound(configLocation);
		if (scanStatement != null) {
			createScanFile(configLocationScan, scanStatement);
			
			ApplicationContext applicationContext = new FileSystemXmlApplicationContext(
					configLocationScan);

			File f = new File(configLocationScan);
			f.delete();
			
			BeanFactory beanFactory = (BeanFactory) applicationContext;
			String[] beanNames = applicationContext.getBeanDefinitionNames();

			StringBuffer sb = new StringBuffer();
			for (int i = 0; i < beanNames.length; i++) {
				if (!beanNames[i].startsWith("org.springframework")
						&& !excludedBeans.contains(";" + beanNames[i] + ";")) {
					sb.append("  <bean id=\"" + beanNames[i] + "\" class=\""
							+ beanFactory.getType(beanNames[i]).getName()
							+ "\" />" + "\n");
				}
			}
			
			updateConfigFile(configLocation, sb);
		} else {
			System.out.println("context:component-scan not found in \""
					+ configLocation + "\"");
		}
	}

	public static String scanStatementFound(String fname) throws Exception {
		String line;
		BufferedReader reader = null;
		try {
			FileInputStream fis = new FileInputStream(fname);
			reader = new BufferedReader(new InputStreamReader(fis));
			while ((line = reader.readLine()) != null) {
				if (line.contains("context:component-scan")) {
					return line;
				}
			}
		} catch (Throwable e) {
			throw new Exception("Cannot read \"" + fname + "\"");
		} finally {
			try {
				reader.close();
			} catch (Exception e2) {
			}
		}
		return null;
	}

	public static void updateConfigFile(String fname, StringBuffer beans) throws Exception {
		String line;
		StringBuffer sb = new StringBuffer();
		BufferedReader reader = null;
		try {
			FileInputStream fis = new FileInputStream(fname);
			reader = new BufferedReader(new InputStreamReader(fis));
			while ((line = reader.readLine()) != null) {
				if (line.contains("context:component-scan")) {
					sb.append(beans);
				} else {
					sb.append(line + "\n");
				}
			}
		} catch (Throwable e) {
			throw new Exception("Cannot read \"" + fname + "\"");
		} finally {
			try {
				reader.close();
			} catch (Exception e2) {
			}
		}

		BufferedWriter out = null;
		try {
			out = new BufferedWriter(new FileWriter(
					fname));
			out.write(sb.toString());
		} catch (Exception e) {
			throw new Exception("Cannot update \"" + fname + "\"");
		} finally {
			try {
				out.close();
			} catch (Exception e) {
			}			
		}
	}

	public static void createScanFile(String fname, String scanLine) throws Exception {
		StringBuffer sb = new StringBuffer();
		try {
			sb
					.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n"
							+ "<beans xmlns=\"http://www.springframework.org/schema/beans\"\n"
							+ "    xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xmlns:context=\"http://www.springframework.org/schema/context\"\n"
							+ "    xsi:schemaLocation=\"http://www.springframework.org/schema/beans\n"
							+ "        http://www.springframework.org/schema/beans/spring-beans-2.5.xsd\n"
							+ "        http://www.springframework.org/schema/context\n"
							+ "        http://www.springframework.org/schema/context/spring-context-2.5.xsd\">\n\n"

					);
			sb.append(scanLine + "\n");
			sb.append("</beans>\n");
			BufferedWriter out = new BufferedWriter(new FileWriter(fname));
			out.write(sb.toString());
			out.close();
		} catch (Throwable e) {
			throw new Exception("Cannot create \"" + fname + "\"");
		}
	}
}