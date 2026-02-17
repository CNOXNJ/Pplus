package com.csc.fsg.life.tools.pplusgen.gen;

import com.csc.fsg.life.tools.xgen2.gen.DataTypeNamer;
import com.csc.fsg.life.tools.xgen2.model.AllowableValuesSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;


/**
   Pplus specific variable namer.
**/
public class PPlusDataTypeNamer
	extends DataTypeNamer
{

	/**
	   Gets the Ax level data type.  We have more types at
	   the Ax level than in regular Java.
	**/
	public String getAxDataType(FieldSpec fs)
	{
		int dataType = fs.getDataType();
		if (dataType == FieldSpec.DATATYPE_INT)
		{
			AllowableValuesSpec avs = fs.getAllowableValuesSpec();
			if (avs.hasAllowableValues())
				return "String";
			else
				return "Long";
		}

		// Else fallback to base class
		return super.getAxDataType(fs);
	}

	/**
	 *  Gets the JBO DataType attribute of the PPLUSField object.
	 *  This will match getDataType() in some cases, but will, for example,
	 *  return "Double" for Currency and Percent types.
	 *
	 * @return    The DataType value
	 */
	public String getFsDataType(FieldSpec fs)
	{
		int dataType = fs.getDataType();

		if (dataType == FieldSpec.DATATYPE_INT)
		{
			AllowableValuesSpec avs = fs.getAllowableValuesSpec();
			if (avs.hasAllowableValues())
				return "FSString";
			else
				return "FSInteger";
		}

		// Else fallback to base class
		return super.getFsDataType(fs);
	}

	/**
	 *  Gets the JBO DataType attribute of the PPLUS Field object.
	 *  This will match getDataType() in some cases, but will, for example,
	 *  return "Double" for Currency and Percent types.
	 *
	 * @return    The DataType value
	 */
	public String getJboDataType(FieldSpec fs)
	{
		int dataType = fs.getDataType();

		if (fs.isUserAreaType())
			return "List";

		if (dataType == FieldSpec.DATATYPE_INT)
		{
			AllowableValuesSpec avs = fs.getAllowableValuesSpec();
			if (avs.hasAllowableValues())
				return "String";
			else
				return "Long";
		}

		// Else fallback to base class
		return super.getJboDataType(fs);
	}

}
