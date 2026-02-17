package com.csc.fsg.life.webapp.util;

import java.text.SimpleDateFormat;
import java.util.Date;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.ConverterException;

/**
   A JSF converter for Date values.
**/
public class DateConverter
	extends LifeConverter
{
	private static final char decoration = '/';
	
    private SimpleDateFormat decoratedFormat = new SimpleDateFormat("MM/dd/yyyy");
    private SimpleDateFormat plainFormat = new SimpleDateFormat("MMddyyyy");
    
    /**
     * Receives the string value of a Date, formats it according to a
     * locale and returns an object.
     */
    public Object getAsObject(FacesContext context, UIComponent component, String newValue)
        throws ConverterException
    {
        if (newValue == null || newValue.trim().length() == 0) 
        	return null;
        
        Date result = null;
        try {
        	if (newValue.indexOf(decoration) < 0)
        		result = plainFormat.parse(newValue);
        	else
        		result = decoratedFormat.parse(newValue);
        } 
        catch(Exception e) {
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
        
        String result = null;
        try {
            result = decoratedFormat.format(value);
        } catch(Exception e) {
            throw new ConverterException(e);
        }
        
        return result;
    }
}
