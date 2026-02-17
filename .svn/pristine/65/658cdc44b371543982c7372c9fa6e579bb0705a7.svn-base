package com.csc.fsg.life.tools;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

public class RefactorClusteringFacesConfig {

	public static void main(String[] args) {
		if (args.length < 1) {
			System.out.println("Must supply a directory path");
			return;
		}

		try {
			File file = new File(args[0]);
			new RefactorClusteringFacesConfig().readFile(file);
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

		// make sure we only deal with faces-config files
		if (!file.getAbsolutePath().endsWith(".xml")
				|| !file.getName().contains("faces-config"))
			return;

		System.out.println("Reading file: " + file.getAbsolutePath());
		BufferedReader reader = null;

		try {
			reader = new BufferedReader(new FileReader(file));

			StringBuffer code = new StringBuffer();
			String line = null;
			boolean managedProperty = false;
			boolean serviceFound = false;
			
			List<String> managedPropertyBuffer = new ArrayList<String>();
			while ((line = reader.readLine()) != null) {
				
				if (managedProperty) {
					if (line.contains("Service")) {
						serviceFound = true;
					} else if (line.trim().startsWith("</managed-property>")) {
						managedProperty = false;
						if (!serviceFound) {
							managedPropertyBuffer.add(line);
							for (int i = 0; i < managedPropertyBuffer.size(); i++) {
								code.append(managedPropertyBuffer.get(i) + "\n");
							}
						}
						managedPropertyBuffer.clear();						
						serviceFound = false;
					} else {
						managedPropertyBuffer.add(line);
					}
				} else if (line.trim().startsWith("<managed-property>")) {
					managedProperty = true;
					managedPropertyBuffer.add(line);
				} else {
					code.append(line + "\n");
				}
			}

			writeFile(code.toString(), file.getAbsolutePath());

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
