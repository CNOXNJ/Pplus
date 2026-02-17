package com.csc.fsg.life.tools;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.util.StringUtils;

public class RefactorClustering {

	public static void main(String[] args) {
		if (args.length < 1) {
			System.out.println("Must supply a directory path");
			return;
		}

		try {
			File file = new File(args[0]);
			new RefactorClustering().readFile(file);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void readFile(File file) throws FileNotFoundException {

		// make sure file exists
		if (!file.exists())
			throw new FileNotFoundException(file.getAbsolutePath());

		if (!file.isDirectory())
			parseFile(file);
		else {
			File[] files = file.listFiles();

			for (int i = 0; i < files.length; i++) {
				if (files[i].isDirectory())
					readFile(files[i]);
				else
					parseFile(files[i]);
			}
		}
	}

	private void parseFile(File file) {

		// make sure we only deal with custom backing bean java files
		if (!file.getAbsolutePath().endsWith(".java")
				|| !file.getName().contains("Custom")
				|| (!file.getName().contains("BackingBean") && !file.getName().contains("BB")))
			return;

		System.out.println("Reading file: " + file.getAbsolutePath());
		BufferedReader reader = null;

		try {
			reader = new BufferedReader(new FileReader(file));

			StringBuffer code = new StringBuffer();
			String line = null;
			
			List<String> serviceDeclarations = new ArrayList<String>();
			List<String> commentBuffer = new ArrayList<String>();
			String serviceInvocationBuffer = null;
			
			boolean fileUpdated = false;
			boolean commentStarted = false;
			boolean serviceMethodStarted = false;
			boolean serviceInvocationStarted = false;
			while ((line = reader.readLine()) != null) {

				if (commentStarted) {
					if (line.trim().endsWith("*/"))
						commentStarted = false;
					commentBuffer.add(line);
				} else if (line.trim().startsWith("/*")) {
					commentStarted = true;
					commentBuffer.add(line);
				} else if (serviceMethodStarted) {
					if (line.trim().equals("}"))
						serviceMethodStarted = false;
				} else if (line.contains("public") && line.contains("Service")) {
					serviceMethodStarted = true;
					commentBuffer.clear();
				} else if (line.endsWith("Service;") && !line.contains("=") && !line.startsWith("import")) {
					serviceDeclarations.add(line);
				} else if (line.trim().endsWith("Service") && !line.trim().startsWith("//")) {
					serviceInvocationStarted = true;
					serviceInvocationBuffer = line;
				} else if (line.contains("Service.") || (serviceInvocationStarted && line.trim().startsWith("."))) {
					if (serviceInvocationStarted) {
						serviceInvocationStarted = false;
						
						String s = serviceInvocationBuffer.trim();
						String service = s.substring(s.lastIndexOf(" ")).trim();
						String serviceName = "get" + StringUtils.capitalize(service) + "()";
						
						String l = serviceInvocationBuffer.replace(service, serviceName);
						
						code.append(l + line.trim() + "\n");
						
						serviceInvocationBuffer = null;;
					} else {
						Matcher matcher = Pattern.compile("(\\S+Service)\\.").matcher(line);
						matcher.find();
						String group1 = matcher.group(1);
						
						// check for any casting
						if (group1.startsWith("("))
							group1 = group1.substring(group1.lastIndexOf(")")+1);
						
						// remove "=" if necessary
						if (group1.startsWith("="))
							group1 = group1.substring(1);
						
						String serviceName = "get" + StringUtils.capitalize(group1) + "()";
						line = line.replace(group1, serviceName);
						code.append(line + "\n");
					}
					fileUpdated = true;
				} else if (line.startsWith("}")) {					
					for (int i = 0; i < serviceDeclarations.size(); i++) {
						String decl = serviceDeclarations.get(i);
						
						String serviceClass = decl.trim();
						if (serviceClass.startsWith("private") || 
								serviceClass.startsWith("protected") ||
								serviceClass.startsWith("public"))
							serviceClass = serviceClass.substring(serviceClass.indexOf(" ")+1, serviceClass.lastIndexOf(" "));
						else
							serviceClass = serviceClass.substring(0, serviceClass.lastIndexOf(" "));
						String serviceName = StringUtils.uncapitalize(serviceClass);
						
						StringBuffer sb = new StringBuffer();
						sb.append("\n\t/**");
						sb.append("\n\t * Get " + serviceClass + ".");
						sb.append("\n\t */");
						sb.append("\n\tpublic " + serviceClass + " get" + serviceClass + "() {");
						sb.append("\n\t\treturn (" + serviceClass + ")getService(\"" + serviceName + "\");");
						sb.append("\n\t}");
						
						code.append(sb.toString() + "\n");
						fileUpdated = true;
					}
					code.append(line);
				} else {
					if (commentBuffer.size() > 0) {
						for (int i = 0; i < commentBuffer.size(); i++) {
							String comment = commentBuffer.get(i);
							code.append(comment + "\n");
						}
						commentBuffer.clear();
					}
						
					code.append(line + "\n");
				}
			}

			if (fileUpdated)
				writeFile(code.toString(), file.getAbsolutePath());
			else 
				System.out.println("No changes needed in file: " + file.getAbsolutePath());
			
			System.out.println("Done\n");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// dispose all the resources after using them.
			try {
				reader.close();
			} catch (Exception e) {
			}
		}
	}

	private void writeFile(String contents, String path) {
		System.out.println("Writing file: " + path);
		Writer output = null;
		try {
			output = new BufferedWriter(new FileWriter(path));
			output.write(contents);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// flush and close both "output" and its underlying FileWriter
			try {
				output.flush();
				output.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}
