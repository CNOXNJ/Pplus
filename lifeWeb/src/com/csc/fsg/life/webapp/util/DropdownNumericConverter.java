package com.csc.fsg.life.webapp.util;

import java.text.*;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.convert.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.biz.meta.*;


/**
 * <b>Deprecated.</b>
 * As of implementation of MyFaces 1.1.5, this class has been deprecated, and should 
 * no longer be used.<br> 
 * Originally it was introduced to handle formatting of core values of type String,
 * which were used to represent Long values.  Currently instances of Long are used
 * directly for SelectItem values, and there is no need to express them as formatted 
 * Strings.<p>
 * Used to convert a system value to a display value for dropdown controls,
 * which are mapped to long integer fields.
 */
@Deprecated
public class DropdownNumericConverter
	implements Converter
{
    /** Standard Apache Commons Logger. **/
	protected static Log log = LogFactory.getLog("com.csc.fsg");

	/**
	 * Receives the string value of an input number, formats it according to a
	 * locale and returns an object.
	 * 
	 * @param context JSF context.
	 * @param component UI component for the value being converted.
	 * @param newValue New value reqeusted for conversion.
	 * @return The converted value.
	 * @exception ConverterException Thrown when the value can't be converted.
	 */
	public Object getAsObject(FacesContext context, UIComponent component, String newValue) 
		throws ConverterException
	{	
		long numValue;
		
		try
		{
			numValue = Long.parseLong(newValue);
		}
		catch (NumberFormatException e)
		{
			return newValue;
		}
		
		return new Long(numValue);
	}

	/**
	 * Receives the object value from a form, formats it according to a locale
	 * and returns a String version for output.
	 * 
	 * @param context JSF context.
	 * @param component UI component for the value being converted.
	 * @param value Value reqeusted for conversion.
	 * @return The converted value.
	 * @exception ConverterException Thrown when the value can't be converted.
	 */
	public String getAsString(FacesContext context, UIComponent component, Object value) 
		throws ConverterException
	{
		// If no value supplied on call, then exit
		if (value == null)
			return null;

		// If the value is not a Long, then exit
		if (!(value instanceof Long))
			return value.toString();

		MetaData metaData = FacesUtils.getMetaData(component);
		if (metaData == null)
			return value.toString();

		// Build format mask, and format the value
		int len = metaData.size();
		StringBuffer buf = new StringBuffer();
		for (int i = 0; i < len; i++)
			buf.append('0');

		NumberFormat formatter = new DecimalFormat(buf.toString());
		return formatter.format(((Long) value).longValue());
	}
}
