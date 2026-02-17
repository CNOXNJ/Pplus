package com.csc.fsg.life.xg.controller;

import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

public class SchemaController {
	
	private static final Log log = LogFactory.getLog(SchemaController.class);
	public SchemaController() {

	}

	public List<String> getAvailableSchemaNames(String envKey) {

		// read the directory specified in the xmlg-config.xml.xml and populate
		// the array list.
		ArrayList<String> schemaNames = new ArrayList<String>();
		try {
			String directory = EnvironmentInitializer.getInstance(envKey).getSchemasDir();

			if (directory != null && directory.trim().length() != 0) {
				File location = new File(directory);
				if (!location.exists()) {
					throw new Exception("schema files directory does not exist");
				}
				if (!location.isDirectory()) {
					throw new Exception(
							"schema files 'dir' value is not a valid directory");
				}

				File[] xsdFiles = location.listFiles(new FileFilter() {

					public boolean accept(File f) {

						String extension = getExtension(f);

						if (extension == null || extension.length() == 0) {
							return false;
						}

						if (extension.equalsIgnoreCase("XSD")) {
							return true;
						}
						return false;
					}

				});
				for (File element : xsdFiles) {
					schemaNames.add(element.getAbsolutePath());
				}
			}
		} catch (Exception ex) {
			log.error("", ex);
		}
		return schemaNames;
	}

	public static String getExtension(File f) {
		String ext = null;
		String s = f.getName();
		int i = s.lastIndexOf('.');

		if (i > 0 && i < s.length() - 1) {
			ext = s.substring(i + 1).toLowerCase();
		}
		return ext;
	}
}
