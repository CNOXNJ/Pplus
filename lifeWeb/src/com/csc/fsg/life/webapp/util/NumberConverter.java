package com.csc.fsg.life.webapp.util;

import java.lang.reflect.Method;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.faces.convert.ConverterException;
import javax.faces.el.ValueBinding;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.meta.MetaDataHelper;

/* Modifications: ENHT0111 */

/**
 * Unlike the JSF number converter, this converter finds the type the
 * object/attribute is expecting and converts to that type.
 */
public class NumberConverter implements Converter
{
    /** Standard Apache Commons Logger. */
    protected static Log log = LogFactory.getLog("com.csc.fsg");
    
    /**
     * Receives the string value of an input number and converts it to the appropriate 
	 * type.
     */
    public Object getAsObject(FacesContext context, UIComponent component, String newValue)
		throws ConverterException
    {       
        if (newValue == null)
            return newValue;

		// Discover the type required.
		Class propType = getPropertyType(context, component);

		// If we don't know the type assume a Long.
		if (propType == null) {
			log.error("Unknown type for component/value: " + component.getId() + " / " + newValue + 
					  " ... assuming Long.");
			propType = Long.class;
		}

        try {
			if (propType == String.class)
				return newValue.trim();
			else {
				// If the value is empty, then turn to 0.
				if (newValue.trim().length() == 0)
					newValue = "0";

				if (propType == Long.class || propType == long.class)
					return new Long(newValue);
				else if (propType == Integer.class)
					return new Integer(newValue);
				else if (propType == Short.class)
					return new Short(newValue);
				else {
					String errorMsg = "Unknown numeric type: " + propType.getName();
					log.error(errorMsg);
					throw new ConverterException("Unable to parse " + newValue + " " + errorMsg);
				}
			}
        } 
		catch (NumberFormatException nfe) {
			String errorMsg = "Exception while converting to numeric type: " + propType.getName();
			log.error(errorMsg);
            throw new ConverterException("Unable to parse " + newValue, nfe);
        }
    }

	/**
	 * Gets the type for the specified component. The type is obtain from the
	 * object/attribute the component is bound to via its value binding
	 * expression.
	 */
	private Class getPropertyType(FacesContext context, UIComponent component)
	{
		// Get the value binding expression for the output field
		ValueBinding vb = component.getValueBinding("value");
		String expr = vb.getExpressionString();
		
		// If it isn't an expression then bail
		if (expr == null)
			return null;

		// If there isn't a property, then bail.
		int propIdx = expr.lastIndexOf(".");
		if (propIdx <= 0)
			return null;

		// Build the object expression.
		String objExpr = expr.substring(0, propIdx) + "}";
		String propName = expr.substring(propIdx + 1, (expr.length() - 1));
		
		// Get the object holding this property.
		Object o = FacesUtils.getValueBinding(objExpr).getValue(context);

		// Get the method off of that class for getter.
		Method getter = MetaDataHelper.getGetMethod(o.getClass(), propName);
		if (getter == null)
			return null;

		// Get the return type.
		return getter.getReturnType();
	}

    /**
     * Receives the object numeric value (Short, Long, Integer, etc.) from an object and 
     * and returns a String version for output.
     */
    public String getAsString(FacesContext context, 
							  UIComponent  component,
                              Object       value) 
		throws ConverterException
    {
        // make sure we have a value
        if (value == null)
			return null;
		
        return value.toString();
    }
}
