package com.csc.fsg.life.tools.xml;

import java.util.*;
import com.csc.fsg.life.tools.copybook.model.*;


public class CopyBookSchemaVisitor
	extends CopyBookVisitor
{
	private CopyBookSimpleTypeUtil simpleTypeUtil;
	private String copybookName;
	
	/**
	 **/
	public CopyBookSchemaVisitor(CopyBookMapModel fieldMap, String copybookName)
	{
		super(fieldMap);
		this.copybookName = copybookName;
		simpleTypeUtil = new CopyBookSimpleTypeUtil();
	}

	public String getSimpleTypes()
	{
		return simpleTypeUtil.getSimpleTypes();
	}
	
	
	/**
	   Data carried on stack while visiting a copybook.
	 **/
	static public class VisitorData
	{
		public StringBuffer schema = new StringBuffer();
		public StringBuffer schemaElements = new StringBuffer();
		public StringBuffer schemaAttrs = new StringBuffer();
		public boolean inRedefine = false;
	}


	/**
	   Visit a group to build a complex type.
	**/
	protected void visit(FieldDefinitionEntry parent, Object userObject)
	{
		// Parent object.
		VisitorData data = (VisitorData)userObject;
		VisitorData childrenData = new VisitorData();
		
		// Build the schema type.
		String typeName = getTypeName(parent);
		StringBuffer schema = new StringBuffer();
		schema.append("<xsd:complexType name=\"" + typeName + "\">\n");

		// Visit this group.
		super.visit(parent, childrenData);

		// Finish complex type for group.
		if (childrenData.schemaElements.length() > 0)
		{
			schema.append("  <xsd:sequence>\n");
			schema.append(childrenData.schemaElements.toString());
			schema.append("  </xsd:sequence>\n");
		}
		
		schema.append(childrenData.schemaAttrs.toString());
		schema.append("</xsd:complexType>\n\n");

		// Add to parent schema.
		data.schema.append(childrenData.schema.toString());
		data.schema.append(schema.toString());
	}


	/**
	   Visit a re-define group.
	**/
	protected void visitRedefineGroup(List redefineGroup, Object userObject)
	{
		VisitorData data = (VisitorData)userObject;
		data.schemaElements.append("    <xsd:choice>\n");

		data.inRedefine = true;
		
		super.visitRedefineGroup(redefineGroup, userObject);

		data.inRedefine = false;
		
		data.schemaElements.append("    </xsd:choice>\n");
	}

	/**
	   Visit a group to create an refernce to the type before building its
	   children's complex types.
	**/
	protected void visitGroup(FieldDefinitionEntry group, Object userObject)
	{
		VisitorData data = (VisitorData)userObject;
		String fieldName = group.getUniqueFieldName();
		String fieldType = getTypeName(group);

		int max = group.getNbrOfOccurs();
		String options = "minOccurs=\"0\" maxOccurs=\"" + max + "\"";
					
		// Build the elment
		data.schemaElements.append(XmlTool.buildElementRef(fieldName,
														   fieldType,
														   options,
														   "    "));
					
		// Build children fields re-cursively.
		if (group.isGroup())
			super.visitGroup(group, userObject);
	}
	
	/**
	   Visit a field.
	**/
	protected void visitField(FieldDefinitionEntry field, Object userObject)
	{
		VisitorData data = (VisitorData)userObject;

		// If in a re-define or this field has multiple occurrs
		// then treat it as a group.
		if (data.inRedefine || (field.getNbrOfOccurs() > 1))
		{
			visitGroup(field, userObject);
		}
		else
		{
			// Build the attribute
			String fieldName = field.getUniqueFieldName();
			String simpleType = simpleTypeUtil.getSimpleType(field);
			data.schemaAttrs.append(XmlTool.buildAttribute(fieldName, simpleType, ""));
		}
	}

	/**
	   Builds a type name off of a field.  On null, uses the copybook name.
	   @param obj The object must either be a FieldDefinitionEntry or null.
	**/
	public String getTypeName(FieldDefinitionEntry field)
	{
		String name = "";
		if (field != null)
		{
			// If this is a simple field then get the simple type name.
			if ( ! field.isGroup() )
				return simpleTypeUtil.getSimpleType(field);
			
			// Otherwise make the type name from the field name.
			name = field.getUniqueFieldName();
		}
		else
		{
			name = copybookName;
		}
		
		return name + "Type";
	}

}
