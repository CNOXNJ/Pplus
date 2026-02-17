package com.csc.fsg.life.tools.xml.test;

import java.util.*;
import java.io.*;
import javax.xml.parsers.ParserConfigurationException;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xml.*;

/**
   Unit Testing code for Xml Tools.
**/
public class TestXmlTool
{
	
	/**
	 **/
	public static void buildMaps(Map<ObjectFieldRef, List<Class>> abstractMap, Set<ObjectFieldRef> skippedSet)
		throws ParserConfigurationException,
			   IOException,
			   SAXException,
			   ClassNotFoundException
	{
		ClassLoader cl = Thread.currentThread().getContextClassLoader();
		String metadata = "com/csc/fsg/life/tools/xml/test/ClassMetaData.xml";
		System.out.println("Meta Data: " + metadata);
		InputStream is = cl.getResourceAsStream(metadata);
		MetaData meta = new MetaData();
		meta.buildMaps(is, abstractMap, skippedSet);
	}
	
	
	/**
	   Write a file.
	**/
	public static void writeFile(String filename, String contents)
		throws IOException
	{
		BufferedWriter writer = new BufferedWriter( new FileWriter(filename) );
		writer.write( contents, 0, contents.length());
		writer.close();
	}


}

