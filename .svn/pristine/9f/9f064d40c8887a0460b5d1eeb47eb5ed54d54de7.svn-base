package com.csc.fsg.life.tools.xml;

import java.util.*;
import java.io.*;
import javax.xml.parsers.*;
import org.xml.sax.SAXException;
import org.xml.sax.InputSource;
import org.w3c.dom.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xml.ClassToSchemaTool;
import com.csc.fsg.life.tools.xml.MetaData;

/**
   Generates a schema for each class found in the list file.
**/
public class ClassToSchemaFromList
{
	/**
	   Main entry point for tool.
	**/
	public static void main(String args[])
		throws IOException,
			   ParserConfigurationException,
			   SAXException
	{
        if (args.length < 2) 
		{
            System.out.println("Usage <list-file> <out-directory>");
            return;
        }

		String listFile = args[0];
		String outDir = args[1] + "\\";

		// Parse the meta data into a list of schemas.
		List<SchemaData> schemas = new ArrayList<SchemaData>();
		Document doc = getDocument(listFile);
		NodeList schemaNodes = doc.getElementsByTagName("schema");
		for (int i = 0; i < schemaNodes.getLength(); i++) 
		{
			Element schemaNode = (Element) schemaNodes.item(i);
			SchemaData sd = new SchemaData();
			sd.className = schemaNode.getAttribute("class");
			sd.metaData = schemaNode.getAttribute("metadata");
			sd.schemaName = schemaNode.getAttribute("schemaname");
			schemas.add(sd);
		}

		// Iterator over the schemas and generate each one.
		for(Iterator<SchemaData> itt = schemas.iterator(); itt.hasNext();)
		{
			SchemaData sd = itt.next();

			System.out.println("\nGenerating Schema for: " + sd.className);
			System.out.println("---------------------------------------------------------------------------------------------");

			try
			{
				// Build the meta data file.
				ClassLoader cl = Thread.currentThread().getContextClassLoader();
				System.out.println("Parsing Meta Data: " + sd.metaData);
				InputStream is = cl.getResourceAsStream(sd.metaData);
				MetaData meta = new MetaData();
				Map<ObjectFieldRef, List<Class>> abstractMap = new HashMap<ObjectFieldRef, List<Class>>();
				Set<ObjectFieldRef> skippedSet = new HashSet<ObjectFieldRef>();
				meta.buildMaps(is, abstractMap, skippedSet);
				
				// Build the schema
				System.out.println("Building Schema ....");
				ClassToSchemaTool schmeaTool = new ClassToSchemaTool(abstractMap, skippedSet);
				String schema = schmeaTool.getSchema(sd.className);
				
				// Write the schema to a file.
				String filename = outDir + sd.schemaName;
				System.out.println("Writing schema to: " + filename);
				writeFile(filename, schema);
			}
			catch(Exception e)
			{
				System.out.println("ERROR generating schema: " + e.getMessage());
				e.printStackTrace();
			}
		}
	}


	public static class SchemaData
	{
		public String className;
		public String schemaName;
		public String metaData;
	}

	/**
	   Build a DOM document from the sepcified file in the file system.
	**/
	static private Document getDocument(String filename)
		throws IOException,
			   ParserConfigurationException,
			   SAXException
	{
        // Locate the map file.
        File f = new File(filename);
        if (!f.exists()) {
            return null;
        }

        // Parse the file.
        InputSource input = new InputSource(new FileInputStream(filename));
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder docBuilder = dbf.newDocumentBuilder();
		Document document = docBuilder.parse(input);
		
		return document;
	}

	/**
	 * Write a file.
	 * 
	 * @param filename the filename
	 * @param contents the contents
	 * @throws IOException the IO exception
	 */
	private static void writeFile(String filename, String contents)
		throws IOException 
	{
		BufferedWriter writer = new BufferedWriter(new FileWriter(filename));
		writer.write(contents, 0, contents.length());
		writer.close();
	}

}
