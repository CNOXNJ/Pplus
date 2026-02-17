package com.csc.fsg.life.webapp.util;

import java.text.*;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.convert.*;
import javax.faces.el.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.biz.meta.*;


/**
 * <b>Deprecated.</b>
 * As of implementation of MyFaces 1.1.5, this class has been deprecated, and should 
 * no longer be used.<br> 
 * Originally it was introduced to handle formatting of core values of type String,
 * which were used to represent Double values.  Currently instances of Double are used
 * directly for SelectItem values, and there is no need to express them as formatted 
 * Strings.<p>
 * Used to convert a system value to a display value for dropdown controls,
 * which are mapped to double fields.
 */
@Deprecated
public class DropdownDoubleConverter
	implements Converter
{
    /** Standard Apache Commons Logger. */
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
		double numValue;
		
		try
		{
			numValue = Double.parseDouble(newValue);
		}
		catch (NumberFormatException e)
		{
			return newValue;
		}
		
		return new Double(numValue);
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
		if (!(value instanceof Double))
			return value.toString();

		// Get the value binding expression for the output field
		ValueBinding vb = component.getValueBinding("value");
		String expr = vb.getExpressionString();

		// If it isn't an expression then exit
		if (expr == null)
			return value.toString();
		int propIdx = expr.lastIndexOf(".");
		if (propIdx <= 0)
			return value.toString();

		// Build the object expression.
		String objExpr = expr.substring(0, propIdx) + "}";
		String propName = expr.substring(propIdx + 1, (expr.length() - 1));

		// Get the object holding this property.
		Object o = FacesUtils.getValueBinding(objExpr).getValue(context);
		if (o == null)
			return value.toString();

		// Get the metadata documenting this property
		MetaData metaData = MetaDataHelper.getMetaData(o.getClass(), propName);
		if (metaData == null)
			return value.toString();
      
        // Build format mask, and format the value
        int len = metaData.size();
        int scale = metaData.scale();
        StringBuffer buf = new StringBuffer();
        for (int i = 0; i < len - scale; i++) {
            buf.append('#');
        }
        if (buf.length() > 0)
        	buf.setCharAt(buf.length() - 1, '0');
        
        buf.append('.');
        
        for (int i = 0; i < scale; i++) {
            buf.append('0');
        }

        NumberFormat formatter = new DecimalFormat(buf.toString());
        return formatter.format(((Double) value).doubleValue());
	}
}
