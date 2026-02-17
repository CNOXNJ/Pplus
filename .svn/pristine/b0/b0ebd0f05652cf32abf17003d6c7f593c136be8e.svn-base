package com.csc.fsg.life.tools.xgen2.gen;

import com.csc.fsg.life.tools.xgen2.model.*;

/* Modifications: ENH907 */

/**
   Base class used to name data types - override if necessary.
**/
public class DataTypeNamer
{

	/**
	   Gets the java data type as a string.
	   @return data type.
	**/
	public String getJavaDataType(FieldSpec fs)
	{
		if (fs.isDoubleType())
			return "Double";
		return getAxDataType(fs);
	}


	/**
	   Gets the Ax level data type.  We have more types at
	   the Ax level than in regular Java.
	**/
	public String getAxDataType(FieldSpec fs)
	{
		if (fs instanceof DropdownFieldSpec) {
			if (((DropdownFieldSpec)fs).isMultiSelect())
				return "List";
		}

		int dataType = fs.getDataType();
		switch (dataType)
		{
		case FieldSpec.DATATYPE_CURRENCY: return "FSCurrency";
		case FieldSpec.DATATYPE_PERCENT : return "Percent";
		case FieldSpec.DATATYPE_UNIT	: return "Double";
		case FieldSpec.DATATYPE_INT     : return "Long";
		case FieldSpec.DATATYPE_STRING  : return "String";
		case FieldSpec.DATATYPE_DATE    : return "Date";
		case FieldSpec.DATATYPE_DATE_EFFECTIVE: return "Date";
		case FieldSpec.DATATYPE_DATE_9  : return "String";
		case FieldSpec.DATATYPE_DATE_MMDD: return "String";
		case FieldSpec.DATATYPE_DOUBLE : return "Double";
		case FieldSpec.DATATYPE_TIMESTAMP : return "String";
		default: throw new Error("Unhandled data type in getAxDataType(): " + dataType);
		}
	}

	/**
	 *  Gets the JBO DataType attribute of the FieldSpec object.
	 *  This will match getDataType() in some cases, but will, for example,
	 *  return "Double" for FSCurrency and Percent types.
	 *
	 * @return    The DataType value
	 */
	public String getFsDataType(FieldSpec fs)
	{
		int dataType = fs.getDataType();

		if (fs.isDoubleType())
			return "FSReal";

		switch (dataType)
		{
		case FieldSpec.DATATYPE_INT   : return "FSInteger";
		case FieldSpec.DATATYPE_UNIT  : return "FSReal";
		case FieldSpec.DATATYPE_STRING: return "FSString";
		case FieldSpec.DATATYPE_DATE  : return "FSDate";
		case FieldSpec.DATATYPE_DATE_EFFECTIVE: return "FSDate";
		case FieldSpec.DATATYPE_DATE_9: return "FSString";
		case FieldSpec.DATATYPE_DATE_MMDD: return "FSString";
		case FieldSpec.DATATYPE_DOUBLE : return "FSReal";
		case FieldSpec.DATATYPE_TIMESTAMP : return "FSDate";
		default: throw new Error("Unhandled data type in getFSDataType(): " + dataType);
		}
	}

	/**
	 *  Gets the JBO DataType attribute of the FieldSpec object.
	 *  This will match getDataType() in some cases, but will, for example,
	 *  return "Double" for FSCurrency and Percent types.
	 *
	 * @return    The DataType value
	 */
	public String getJboDataType(FieldSpec fs)
	{
		int dataType = fs.getDataType();

        if (fs.getControlType() == FieldSpec.CONTROLTYPE_CHECKBOX) {
        	if (fs.getDataType() == FieldSpec.DATATYPE_STRING)
        		return "String";
        	else
        		return "boolean";
        }

		if (fs.isDoubleType())
			return "Double";

		if (fs instanceof DropdownFieldSpec) {
			if (((DropdownFieldSpec)fs).isMultiSelect())
				return "List";
		}

		if (fs.isUserAreaType())
			return "List";

		switch (dataType)
		{
    		case FieldSpec.DATATYPE_INT   : return "Long";
    		case FieldSpec.DATATYPE_STRING: return "String";
    		case FieldSpec.DATATYPE_UNIT  : return "Double";
    		case FieldSpec.DATATYPE_DATE  : return "Date";
    		case FieldSpec.DATATYPE_DATE_EFFECTIVE: return "Date";
    		case FieldSpec.DATATYPE_DATE_9: return "String";
    		case FieldSpec.DATATYPE_DATE_MMDD: return "String";
    		case FieldSpec.DATATYPE_DOUBLE : return "Double";
    		case FieldSpec.DATATYPE_TIMESTAMP : return "String";
            case FieldSpec.DATATYPE_PERCENT_AMOUNT : return "Double";
            case FieldSpec.DATATYPE_BOOLEAN : return "boolean";
            case FieldSpec.DATATYPE_FILE : return "ArrayList<UploadItem>";
    		default: throw new Error("Unhandled data type in getJboDataType(): " + dataType);
		}
	}

}
