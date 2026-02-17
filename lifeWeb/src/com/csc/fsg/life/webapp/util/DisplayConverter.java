package com.csc.fsg.life.webapp.util;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.ConverterException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.context.UserContext;


/**
 * Used to convert a system value to a display value for read-only display on
 * the page.
 */
public class DisplayConverter implements Converter
{
    /** Standard Apache Commons Logger. */
    protected static Log log = LogFactory.getLog("com.csc.fsg");
    
    /**
     * Receives the string value of an input number, formats it according to a
     * locale and returns an object.
     */
    public Object getAsObject(FacesContext context,
							  UIComponent  component,
							  String       newValue)
		throws ConverterException
    {
		// Output Only, no need to convert on way back.
        return newValue;
    }

    /**
     * Receives the object value, formats it according to a locale
     * and returns a String version for output.
     */
    public String getAsString(FacesContext context,
							  UIComponent  component,
                              Object       value)
		throws ConverterException
    {
		// If value is null, just return it.
		if (value == null)
			return null;
		
		// Get the object this component is bound to.
		Object o = FacesUtils.getComponentObject(component);
		if (o == null)
			return value.toString();

		// Get the property name from the expression.
		String propName = FacesUtils.getComponentProperty(component);
		if (propName == null)
			return value.toString();

		// Translate the value and return it.
		UserContext userContext = FacesUtils.getSessionData().getUserContext();
        
        String val = value.toString().trim();
		return AllowableValuesHelper.getDisplayValue(userContext, o.getClass(), propName, val);
	}

}
