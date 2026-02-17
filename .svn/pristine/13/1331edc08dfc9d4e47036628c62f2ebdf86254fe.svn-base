package com.csc.fsg.life.webapp.util;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.ConverterException;

/**
 * A JSF converter for Timestamp values.
 */
public class TimestampConverter
	extends LifeConverter
{   
	
	SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy hh:mm:ss a z");
	
    /**
     * Receives the string value of a Timestamp, formats it according to a
     * locale and returns an object.
     */
    public Object getAsObject(FacesContext context, UIComponent component, String newValue)
        throws ConverterException
    {
        if (newValue == null || newValue.trim().length() == 0) 
        	return null;
        
        Timestamp result = null;
        try {
        	result = new Timestamp(sdf.parse(newValue).getTime());
        } catch (Exception e) {
        	throw new ConverterException(e);
        }
        
        return result;
    }

    /**
     * Receives the object value from a form, and returns a String 
     * version for display.
     */
    public String getAsString(FacesContext context, UIComponent component, Object value) 
        throws ConverterException
    {
        if (value == null) return "";
        
        String result = "";
        try {
        	result = sdf.format((Timestamp)value);
        } catch (Exception e) {
        	throw new ConverterException(e);
        }
        return result;
    }
}
