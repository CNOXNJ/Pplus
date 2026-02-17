package com.csc.fsg.life.webapp.util;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.convert.*;

/**
 * @see DisplayConverter
 */
public class PPlusDisplayConverter
	extends DisplayConverter
{
	/**
	 * Extend the base method by forcing all output to uppercase.
	 * 
	 * @see DisplayConverter#getAsString(FacesContext, UIComponent, Object)
	 */
	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value)
		throws ConverterException
	{
		String displayValue = super.getAsString(context, component, value);

		if (displayValue == null)
			return null;
		else
			return displayValue.toUpperCase();
	}
}
