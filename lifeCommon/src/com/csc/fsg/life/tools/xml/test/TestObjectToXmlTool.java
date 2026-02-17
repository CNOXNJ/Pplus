package com.csc.fsg.life.tools.xml.test;

import java.util.*;

import org.w3c.dom.*;

import com.csc.fsg.life.common.util.ObjectFieldRef;
import com.csc.fsg.life.tools.xml.*;

/**
 * Unit Testing code for Xml Tools.
 */
public class TestObjectToXmlTool extends TestXmlTool {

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

		// Build and display the sample instance.
		TestBean bean = TestBean.buildTestBean();
		System.out.println(bean.toString());

		// Build the object.
		String schema = "d:/temp/TestBean.xsd";
		ObjectToXmlTool docTool = new ObjectToXmlTool(abstractMap, skippedSet);
		Document doc = docTool.buildDocument(bean, schema);

		// Output the result.
		XmlWriter writer = new XmlWriter(doc);
		StringBuffer sb = new StringBuffer();
		writer.printDOM(doc, sb);
		System.out.println(sb.toString());
	}
}
