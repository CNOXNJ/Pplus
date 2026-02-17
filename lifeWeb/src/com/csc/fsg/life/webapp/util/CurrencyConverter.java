package com.csc.fsg.life.webapp.util;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

import javax.faces.component.StateHolder;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.ConverterException;

/* Modifications: ENHT0111 */

/**
 * JSF converter to convert a currency to/from a string.
 */
public class CurrencyConverter
	extends LifeConverter implements StateHolder
{
	private boolean transientFlag = false;
	
	private boolean displayZeroes = true;
	
    public boolean isDisplayZeroes() {
		return displayZeroes;
	}

	public void setDisplayZeroes(boolean displayZeroes) {
		this.displayZeroes = displayZeroes;
	}

	/**
     * Receives the string value of an input component from the submitted form, 
     * and returns a number suitable for use when populating the model.
     */
    public Object getAsObject(FacesContext context, UIComponent component, String newValue)
		throws ConverterException
    {       
		Locale usersLocale = updateLocale(context);

        if (newValue == null)
            return newValue;

        // convert spaces to zeroes
        newValue = newValue.trim();
        if (newValue.length() == 0)
            return new Double(0);
        
        // format value as a Double
        NumberFormat numberFormat = NumberFormat.getCurrencyInstance(usersLocale);
        Number numericValue = null;
        try {
            numericValue = numberFormat.parse(newValue);
        } catch (ParseException pe) {
            // number is not a currency, so try to simply convert to double
            try {
                numericValue = new Double(newValue);
            } catch(Exception e) {
                pe.printStackTrace();
                throw new ConverterException("Unable to parse " + newValue, pe);
            }
        }

        // since Number can contain both Longs and Doubles, force conversion to Double
        return new Double(numericValue.doubleValue());
    }

    /**
     * Receives the value from a model object, and returns a String that is suitable
     * for display.
     */
    public String getAsString(FacesContext context, UIComponent component,
                              Object value) throws ConverterException
    {
		Locale usersLocale = updateLocale(context);
        
        // make sure we have a value
        if (value == null)
           return null;

		// If there is no value as a string, return null.  
		// If we don't check this here then the ConverterException below will be thrown.
		if (value.toString().length() == 0)
			return null;

        // create a Double from the given value
        double inputVal = 0;
        try {
           inputVal = new Double(value.toString()).doubleValue();                          
        } catch (Exception ce) {
           ce.printStackTrace();
           throw new ConverterException("Class cast exception", ce);
        }

        // suppress the display of zeroes, if necessary
        if (!displayZeroes && inputVal == 0)
            return "";
        
        // format the value as a currency
        NumberFormat numberFormat = NumberFormat.getCurrencyInstance(usersLocale);
        String num = null;
        try {
           num = numberFormat.format(inputVal);
        } catch(Exception pe) {
           pe.printStackTrace();
           throw new ConverterException("Unable to format " + inputVal, pe);
        }

        return num;
    }
    
    // STATE SAVE/RESTORE
    public void restoreState(FacesContext facesContext, Object state)
    {
        Object[] values = (Object[]) state;
        this.displayZeroes = ((Boolean) values[0]).booleanValue();
    }

    public Object saveState(FacesContext facesContext)
    {
        Object[] values = new Object[1];
        values[0] = new Boolean(isDisplayZeroes());
        return values;
    }

    public boolean isTransient()
    {
        return transientFlag;
    }

    public void setTransient(boolean aTransient)
    {
        transientFlag = aTransient;
    }
}
