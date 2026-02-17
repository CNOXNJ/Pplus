package com.csc.fsg.life.tools.xml.test;

import java.util.*;
import java.io.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xml.*;

/**
 * Unit Testing code for Xml Tools.
 */
public class TestFull extends TestXmlTool {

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
		buildMaps(abstractMap, skippedSet);

		// Arguements:
		String className = argv[0];
		String testDir = argv[1];

		// 1.Build the schema
		ClassToSchemaTool schmeaTool = new ClassToSchemaTool(abstractMap,
				skippedSet);
		ClassUtil util = new ClassUtil(className);
		String schema = schmeaTool.getSchema(className);

		// Output the schema to the test dir.
		String schemaFile = testDir + File.separator + util.getName() + ".xsd";
		System.out.println("Schema File: " + schemaFile);
		writeFile(schemaFile, schema);

		// 2. Build the XML document.
		TestBean bean = TestBean.buildTestBean();
		ObjectToXmlTool docTool = new ObjectToXmlTool(abstractMap, skippedSet);
		Document doc = docTool.buildDocument(bean, schemaFile);

		// Output XML document to test dir.
		XmlWriter writer = new XmlWriter(doc);
		StringBuffer xmlDoc = new StringBuffer();
		writer.printDOM(doc, xmlDoc);
		String testFile = testDir + File.separator + "test.xml";
		System.out.println("Test File: " + testFile);
		writeFile(testFile, xmlDoc.toString());

		// 3. Rebuild XML into object from test dir.
		XmlToObjectTool tool = new XmlToObjectTool();
		TestBean bean2 = (TestBean) tool.buildObject(testFile);

		// 4. Compare object built with original.
		if (bean.equals(bean2))
			System.out.println("Success.");
		else
			System.out.println("Failure - original and re-built beans different.");
	}
}
