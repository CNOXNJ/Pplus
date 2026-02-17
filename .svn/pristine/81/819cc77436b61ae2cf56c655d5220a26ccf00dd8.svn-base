package com.csc.fsg.life.webapp.util;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.convert.*;


/**
 * This converter is used to standardize handling of blank dropdown selections,
 * for text fields. Whenever the selection value is null, empty string, or any
 * number of spaces, it will be replaced by exactly one space.
 */
public class EmptyStringConverter
	implements Converter
{
	/**
	 * @param context
	 * @param component
	 * @param newValue
	 * @return Object
	 * @exception ConverterException
	 */
	public Object getAsObject(FacesContext context, UIComponent component, String newValue) 
		throws ConverterException
	{
		return newValue;
	}

	/**
	 * @param context
	 * @param component
	 * @param value
	 * @return String
	 * @exception ConverterException
	 */
	public String getAsString(FacesContext context, UIComponent component, Object value) 
		throws ConverterException
	{
		if (value == null || value instanceof String)
		{
			String stringValue = (String) value;
			if (stringValue == null || stringValue.trim().length() == 0)
				return " ";
		}

		return value.toString();
	}
}
