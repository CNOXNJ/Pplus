package com.csc.fsg.life.tools.xml.test;

import java.util.*;
import java.io.*;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xml.*;

/**
 * Unit Testing code for Xml Tools.
 */
public class TestXmlTool {

	/**
	 * Builds the maps.
	 * 
	 * @param abstractMap the abstract map
	 * @param skippedSet the skipped set
	 * @throws IOException the IO exception
	 * @throws ParserConfigurationException the parser configuration exception
	 * @throws SAXException the SAX exception
	 * @throws ClassNotFoundException the class not found exception
	 */
	public static void buildMaps(Map<ObjectFieldRef, List<Class>> abstractMap, Set<ObjectFieldRef> skippedSet)
			throws ParserConfigurationException, IOException, SAXException,
			ClassNotFoundException {

		ClassLoader cl = Thread.currentThread().getContextClassLoader();
		String metadata = "com/csc/fsg/life/tools/xml/test/ClassMetaData.xml";
		System.out.println("Meta Data: " + metadata);
		InputStream is = cl.getResourceAsStream(metadata);
		MetaData meta = new MetaData();
		meta.buildMaps(is, abstractMap, skippedSet);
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
