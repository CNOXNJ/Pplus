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
   Used to convert a boolean value to a display string.
   
   For example, a boolean value of true will display "Yes",
   while a boolean value of false will display "No".
**/
public class BooleanDisplayConverter implements Converter
{
	/** Constant for the JSF component type. **/
    protected static Log log = LogFactory.getLog("com.csc.fsg");
    
    /**
     * Receives the input string value, formats it according to a
     * locale and returns an object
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
     * Receives the object value from a form, and if it is a boolean,
     * retrieve display value from AVM.
     */
    public String getAsString(FacesContext context,
							  UIComponent  component,
                              Object       value)
		throws ConverterException
    {
		// If value is null, just return it.
		if (value == null)
			return null;
        
		if (value instanceof Boolean) {
            Boolean bool = (Boolean) value;
            
            UserContext userContext = FacesUtils.getSessionData().getUserContext();
            
            if (bool.booleanValue())
                return AllowableValuesHelper.getDisplayValue(userContext, "YesNo", "Y");
            else
                return AllowableValuesHelper.getDisplayValue(userContext, "YesNo", "N");
        }
		
        return value.toString();
	}
}
