package com.csc.fsg.life.webapp.util;

import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Locale;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.ConverterException;


/**
   JSF converter to convert a currency/percent to/from a string.
**/
public class PercentCurrencyConverter
	extends LifeConverter
{
	private int scale = 1;
	
    public int getScale() {
		return scale;
	}

	public void setScale(int scale) {
		this.scale = scale;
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

    	if(newValue.contains("$")){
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
    	}else {
            // convert spaces to zeroes
            newValue = newValue.trim();
            if (newValue.length() == 0)
                return new Double(0);
            
            NumberFormat numberFormat = NumberFormat.getPercentInstance(usersLocale);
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

        // suppress the display of zeroes
        if (inputVal == 0)
            return "";
        
        if(value.toString().contains("$")){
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
    	}else {
            // format the value as a percent
            NumberFormat numberFormat = NumberFormat.getPercentInstance(usersLocale);
            numberFormat.setMinimumFractionDigits(scale); 
            numberFormat.setMaximumFractionDigits(scale);
            
            String num = null;
            try {
               num = numberFormat.format(inputVal / 100);
            } catch(Exception pe) {
               pe.printStackTrace();
               throw new ConverterException("Unable to format " + inputVal, pe);
            }

            return num;
    	}
    }
}
