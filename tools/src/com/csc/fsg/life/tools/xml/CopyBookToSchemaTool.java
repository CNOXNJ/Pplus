package com.csc.fsg.life.tools.xml;

import java.util.*;
import java.io.*;
import com.csc.fsg.life.tools.copybook.parser.*;
import com.csc.fsg.life.tools.copybook.model.*;


/**
   This class converts a copybook to an xml schema.
**/
public class CopyBookToSchemaTool
	extends XmlTool
{
	
	/**
	   @param copyBookName The copybook to generate a schema for.  This
	   should be the full/relative path to the copybook on the file system.
	**/
	public String getSchema(String copybook)
		throws CopybookInterpreterException
	{
		// Build the copy book data structures.
		CopybookInterpreter parser = new CopybookInterpreter();
		File copybookFile = new File(copybook);
		String copybookName = copybookFile.getName();
		int idx = copybookName.lastIndexOf(".");
		if (idx > 0)
			copybookName = copybookName.substring(0, idx);
		copybookName = copybookName.toUpperCase();
		FieldDefinitionEntry[] fields = parser.interpretCopybook(copybookFile);
		CopyBookMapModel fieldMap = new CopyBookMapModel(fields, new HashMap());
		CopyBookSchemaVisitor visitor = new CopyBookSchemaVisitor(fieldMap, copybookName);
		
		// Build a root element for the copybook.
		StringBuffer schema = new StringBuffer();
		schema.append("<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n");
		schema.append("<xsd:schema xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\">\n\n");

		// Put out the root element
		String rootName = copybookName;
		schema.append("<xsd:element name=\"" + rootName + "\" " +
					  "type=\"" + visitor.getTypeName(null) + "\"/>\n\n");

		
		// Call method to recurse on fields.
		CopyBookSchemaVisitor.VisitorData data = new CopyBookSchemaVisitor.VisitorData();
		visitor.visit(data);
		
		//String complexTypes = buildFields(fieldMap, rootName, "");
		schema.append(visitor.getSimpleTypes());
		schema.append(data.schema.toString());
		
		schema.append("</xsd:schema>\n");
	
		return schema.toString();
	}

}
