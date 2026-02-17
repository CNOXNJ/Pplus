package com.csc.fsg.life.tools.xml;

import java.util.*;
import com.csc.fsg.life.tools.copybook.model.*;



/**
   A utility class to help manage simple types for
   COBOL copybooks in schemas.
**/
public class CopyBookSimpleTypeUtil
{
	private static Map builtInTypes = new HashMap();
	static
	{
		builtInTypes.put("NUMERIC", "num");
		builtInTypes.put("ALPHANUM", "string");
		builtInTypes.put("COMP-1",  "double");
		builtInTypes.put("COMP-2",  "double");
		builtInTypes.put("COMP-X",  "double");
		builtInTypes.put("BINARY",  "string");
		builtInTypes.put("PACKED",  "double");
		builtInTypes.put("INDEX",   "double");
		builtInTypes.put("POINTER", "double");
		builtInTypes.put("PROCPTR", "double");
	};

	private Set<String> usedSimpleTypes = new HashSet<String>();
	private StringBuffer simpleTypesBuf = new StringBuffer();
	

	/**
	 **/
	public String getSimpleTypes()
	{
		return simpleTypesBuf.toString();
	}
	
	/**
	   Gets the name of the simple type used by this field.
	   If this field isn't a simple type then this throws a
	   IllegalStateException.  Be sure this is a simple type
	   before calling it.
	**/
	public String getSimpleType(FieldDefinitionEntry field)
	{
		String dt = field.getDataType();
		String simpleType = (String)builtInTypes.get(dt);
		if ((simpleType == null) &&	field.isSigned())
		{
			dt = dt.substring(1);
			simpleType = (String)builtInTypes.get(dt);
		}

		if (simpleType == null)
			throw new IllegalStateException("Invalid data type as simple type: " +
											field.getDataType());

		// If this is a number and 
		// if there is no precision, make it a long.
		if (simpleType.equals("num"))
		{
			if (field.getDataScale() == 0)
				simpleType = "long";
			else
				simpleType = "double";
		}

		return buildSimpleType(field, simpleType);
	}

	/**
	   Build the schema simple type for a specific field.
	   and returns that type name.
	**/
	public String buildSimpleType(FieldDefinitionEntry field, String simpleType)
	{
		int scale = field.getDataScale();
		int len = field.getFieldLength();
		String scaleStr = "";
		if (scale > 0)
			scaleStr = "." + scale;
		String signStr = "";
		if (field.isSigned())
			signStr = "S";
		String typeName = capitalizeFirstChar(simpleType) + signStr + len + scaleStr +"Type";

		if (usedSimpleTypes.contains(typeName) == false)
		{
			usedSimpleTypes.add(typeName);
			simpleTypesBuf.append("<xsd:simpleType name=\"" +  typeName + "\">\n");
			simpleTypesBuf.append("  <xsd:restriction base=\"xsd:" + simpleType + "\">\n");
			
			if (simpleType.equals("string"))
			{
				simpleTypesBuf.append("    <xsd:minLength value=\"0\" fixed=\"true\"/>\n");
				simpleTypesBuf.append("    <xsd:maxLength value=\"" + len + "\" fixed=\"true\"/>\n");
			}
			else if (simpleType.equals("long"))
			{
				simpleTypesBuf.append("    <xsd:totalDigits value=\"" + len + "\" fixed=\"true\"/>\n");
			}
			else if (simpleType.equals("double"))
			{
				String minStr = "";
				String maxStr = buildMaxStr(len, scale);

				if (field.isSigned())
					minStr = "-" + maxStr;
				else
					minStr = "0";
				
				simpleTypesBuf.append("    <xsd:totalDigits value=\"" + len + "\" fixed=\"true\"/>\n");
				simpleTypesBuf.append("    <xsd:fractionDigits value=\"" + scale + "\" fixed=\"true\"/>\n");
				simpleTypesBuf.append("    <xsd:minInclusive value=\"" + minStr + "\" fixed=\"true\"/>\n");
				simpleTypesBuf.append("    <xsd:maxInclusive value=\"" + maxStr + "\" fixed=\"true\"/>\n");
			}
			else
				throw new IllegalStateException("Un-coded simple type: " + simpleType);
				
			simpleTypesBuf.append("  </xsd:restriction>\n");
			simpleTypesBuf.append("</xsd:simpleType>\n\n");
		}
		
		return typeName;
	}

	private String buildMaxStr(int len, int scale)
	{
		StringBuffer buf = new StringBuffer();
		for(int i = 0; i <len-scale; i++)
			buf.append("9");
		if (scale > 0)
		{
			buf.append(".");
			for(int i = 0; i < scale; i++)
				buf.append("9");
		}
		return buf.toString();
	}
	
	protected String capitalizeFirstChar(String s)
	{
		StringBuffer sb = new StringBuffer(s);
		if (sb.length() > 0) {
			sb.setCharAt(0, Character.toUpperCase(sb.charAt(0)) );
		}
		return sb.toString();
	}
	

}
