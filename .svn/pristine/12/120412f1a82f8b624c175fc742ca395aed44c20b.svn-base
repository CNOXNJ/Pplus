package com.csc.fsg.life.tools.xml.test;

import java.util.*;
import java.io.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xml.*;

/**
 * Unit Testing code for Xml Tools.
 */
public class TestClassToSchemaTool extends TestXmlTool {

	/**
	 * Test Driver.
	 * 
	 * @param argv the argv
	 * @throws Exception the exception
	 */
	public static void main(String argv[]) throws Exception {

		// Build the abstract type map.
		Map<ObjectFieldRef, List<Class>> abstractMap = new HashMap<ObjectFieldRef, List<Class>>();
		Set<ObjectFieldRef> skippedSet = new HashSet<ObjectFieldRef>();

		if (argv.length > 2) {
			System.out.println("Meta Data: " + argv[2]);
			FileInputStream is = new FileInputStream(argv[2]);
			MetaData meta = new MetaData();
			meta.buildMaps(is, abstractMap, skippedSet);
		} else {
			buildMaps(abstractMap, skippedSet);
		}

		// Test building the schema
		ClassToSchemaTool schmeaTool = new ClassToSchemaTool(abstractMap,
				skippedSet);
		String schema = schmeaTool.getSchema(argv[0]);
		if (argv.length > 1)
			writeFile(argv[1], schema);
		else
			System.out.println(schema);
	}

	/**
	 * Write a file.
	 * 
	 * @param filename the filename
	 * @param contents the contents
	 * @throws IOException the IO exception
	 */
	public static void writeFile(String filename, String contents)
			throws IOException {

		BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
		writer.write(contents, 0, contents.length());
		writer.close();
	}
}
