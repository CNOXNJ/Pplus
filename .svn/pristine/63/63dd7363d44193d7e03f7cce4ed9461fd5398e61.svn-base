package com.csc.fsg.life.webapp.util;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

import javax.faces.component.StateHolder;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.ConverterException;

/* Modifications: CCCV-D973, CCCV-E577, ENHT0111 */

/**
 * A JSF converter for percent values.
 */
public class PercentConverter extends LifeConverter implements StateHolder
{
	// The JSF id for this converter.  Must be same as defined in faces-config.xml.
	public final static String CONVERTER_ID = "PercentConverter";
	
	private boolean transientFlag = false;
	
	private int scale = 1;
	
	private boolean displayZeroes = true;
		
    public int getScale() {
		return scale;
	}

	public void setScale(int scale) {
		this.scale = scale;
	}

    public boolean isDisplayZeroes() {
		return displayZeroes;
	}

	public void setDisplayZeroes(boolean displayZeroes) {
		this.displayZeroes = displayZeroes;
	}
	
	/**
     * Receives the string value of an input number, formats it according to a
     * locale and returns an object.
     */
    public Object getAsObject(FacesContext context, UIComponent component, String newValue)
            throws ConverterException
    {
		Locale usersLocale = updateLocale(context);

        if (newValue == null)
            return newValue;

        // if not suppress the display of zeroes and spaces, return null
        newValue = newValue.trim();
        if (displayZeroes && newValue.length() == 0)
            return null;
        
        // convert spaces to zeroes
        newValue = newValue.trim();
        if (newValue.length() == 0)
            return new Double(0);
        
        NumberFormat numberFormat = NumberFormat.getPercentInstance(usersLocale);
        if (numberFormat instanceof DecimalFormat) {
            DecimalFormat df = (DecimalFormat) numberFormat;
            df.setNegativePrefix("(");
            df.setNegativeSuffix("%)");
        }
        Number numericValue = null;
        try {
            numericValue = numberFormat.parse(newValue);
            numericValue = new Double(numericValue.doubleValue() * 100);
        } catch (ParseException pe) {
            // number is not a percent, so try to simply convert to double
            try {
                numericValue = new Double(newValue);
            } catch(Exception e) {
                pe.printStackTrace();
                throw new ConverterException("Unable to parse " + newValue, pe);
            }
        }

        return numericValue;
    }

    /**
     * Receives the object value from a form, formats it according to a locale
     * and returns a String version for output.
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
        
        // format the value as a percent
        NumberFormat numberFormat = NumberFormat.getPercentInstance(usersLocale);
        numberFormat.setMinimumFractionDigits(scale); 
        numberFormat.setMaximumFractionDigits(scale);
        if (numberFormat instanceof DecimalFormat) {
            DecimalFormat df = (DecimalFormat) numberFormat;
            df.setNegativePrefix("(");
            df.setNegativeSuffix("%)");
        }
        
        String num = null;
        try {
           num = numberFormat.format(inputVal / 100);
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
        this.scale = ((Integer) values[0]).intValue();
        this.displayZeroes = ((Boolean) values[1]).booleanValue();
    }

    public Object saveState(FacesContext facesContext)
    {
        Object[] values = new Object[2];
        values[0] = new Integer(getScale());
        values[1] = new Boolean(isDisplayZeroes());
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
