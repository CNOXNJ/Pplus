package com.csc.fsg.life.webapp.util;

import java.util.Locale;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.meta.MetaData;


/**
 * Base class for converters that contains useful utility methods.
 */
abstract public class LifeConverter
	implements Converter
{

    /** Standard Apache Commons Logger. */
    protected static Log log = LogFactory.getLog("com.csc.fsg");
    

	/**
	 * Updates the local on the context based on value retrieved in the session.
	 * @param context the current faces context.
	 * @return the locale set on the context.
	 */
	protected Locale updateLocale(FacesContext context)
	{
		// For true localization, the locale should be getting pulled 
		// from the ViewRoot, but for the time being use the JDK default 
		// to maintain compatibility
		//Locale usersLocale = context.getViewRoot().getLocale();
		Locale usersLocale = Locale.getDefault();       
        context.getViewRoot().setLocale(usersLocale);

		return usersLocale;
	}

	/**
	   Get the scale for the specified component.   Tries to look for 
	   meta data with the value, if not found returns the default of 1.
	**/
	protected int getScale(UIComponent component)
	{
		int fractionDigits = 1;
		MetaData metaData = FacesUtils.getMetaData(component);
		if ((metaData != null) && (metaData.scale() > 0))
			fractionDigits = metaData.scale();
		
		return fractionDigits;
	}		

}
