package com.csc.fsg.life.tools;

import java.io.*;

public class RefactorAnnotations {

	public static void main(String[] args) {
		if (args.length < 1) {
			System.out.println("Must supply a directory path");
			return;
		}

		try {
			File file = new File(args[0]);
			new RefactorAnnotations().readFile(file);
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
		
		// make sure we only deal with java files
		if (!file.getAbsolutePath().endsWith(".java") || file.getName().contains("RefactorAnnotations"))
			return;
		
		System.out.println("Reading file: " + file.getAbsolutePath());
		BufferedReader reader = null;

		try {
			reader = new BufferedReader(new FileReader(file));

			StringBuffer code = new StringBuffer();
			StringBuffer metaData = new StringBuffer();
			String line = null;
			boolean packageFound = false;
			boolean classDeclarationFound = false;
			boolean metaDataStarted = false;
			boolean insertMetaData = false;
			while ((line = reader.readLine()) != null) {

				// look for commons attribute
				if (line.contains("@@MetaData") || line.contains("@@ServiceMetaData") || metaDataStarted) {

					if (line.contains(")"))
						metaDataStarted = false;
					else
						metaDataStarted = true;

					// remove any javadoc asterisks
					line = line.replaceAll("\\*", "");

					// trim spaces
					line = line.trim();

					// remove extra @ sign
					if (line.startsWith("@"))
						line = line.substring(1);
					metaData.append(line);
				} else {
					// append the code
					if (insertMetaData) {
						if (metaData.length() > 0) {
							if (classDeclarationFound)
								code.append("\t");
							code.append(metaData + "\n");
						}
						code.append(line + "\n");

						if (line.contains("interface"))
							classDeclarationFound = true;
						
						// clear out metaData buffer
						metaData = new StringBuffer();

						insertMetaData = false;
					} else {
						code.append(line + "\n");
						if (packageFound) {
							code.append("import com.csc.fsg.life.biz.meta.*;\n");
							packageFound = false;
						}

						if (line.contains("package"))
							packageFound = true;

						if (line.contains("interface"))
							classDeclarationFound = true;
					}

					if (line.contains("*/"))
						insertMetaData = true;
					metaDataStarted = false;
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
			//System.out.println(contents);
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
