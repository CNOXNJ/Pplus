package com.csc.fsg.life.tools.xml.test;

import java.util.*;
import com.csc.fsg.life.tools.xml.*;

/**
   Unit Testing code for Xml Tools.
**/
public class TestCopyBookToSchemaTool
	extends TestXmlTool
{
	
	/**
	   Test Driver.
	**/
	public static void main(String argv[])
		throws Exception
	{
		// Test building the schema
		CopyBookToSchemaTool schmeaTool = new CopyBookToSchemaTool();
		System.out.println("Testing with copybook: " + argv[0]);
		System.out.println(schmeaTool.getSchema(argv[0]));
	}
	
}
