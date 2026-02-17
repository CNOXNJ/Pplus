package com.csc.fsg.life.tools.xml;


/**
   Base class for XML Tools.  Holds utility functions.
**/
public class XmlTool
{

	/**
	   Flag used for debugging.
	**/
	static final boolean DEBUG = false;
	
	/**
	   Used for debugging.
	**/
	public void log(String msg)
	{
		if (DEBUG) System.out.println(msg);
	}

	/**
	   Builds a string that is a schema reference to an element
	   with an optional occurrence.
	**/
	static public String buildOptionalElementRef(String name, String type, String indent)
	{
		return buildElementRef(name, type,
							   "minOccurs=\"0\" maxOccurs=\"1\"", indent);
	}

	/**
	   Builds a string that is a schema reference to an element.
	**/
	static public String buildElementRef(String name, String type,
								  String options, String indent)
	{
		return
			indent + "<xsd:element name=\"" + name + "\" \n" + 
			indent + "             type=\"" + type + "\" " +
			options + " /> \n";
	}

	/**
	   Builds a string that is an optional schema attribute.
	**/
	static public String buildAttribute(String name, String type, String otherAttrs)
	{
		return "  <xsd:attribute " +
			"name=\"" + name + "\" " +
			"type=\"" + type + "\" " +
			"use=\"optional\" " + otherAttrs + "/>\n";
	}
}
