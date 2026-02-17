package com.csc.fsg.life.webapp.util;

import java.io.*;
import java.text.*;
import java.util.*;

import javax.faces.application.*;
import javax.faces.context.*;

/* Modifications: ENHT0085 */

/**
   Utility class to help manage errors in JSF.
**/
public class FacesErrorUtil implements Serializable
{

	private String bundleName;
	

	/**
	   Creates a new FacesErrorUtil object for the specified bundle name.
	   @param bundleName the resource bundler to use.
	**/
	public FacesErrorUtil(String bundleName)
	{
		this.bundleName = bundleName;
	}

	private void buildBundle()
	{
		FacesContext context = FacesContext.getCurrentInstance();
		Locale locale = context.getViewRoot().getLocale();
		ResourceBundle rb = ResourceBundle.getBundle(bundleName, locale);
	}
	
	/**
	   Add a message from the resource bundle, to the Faces Context for display in the UI.
	   @param messageKey The message ID to use in the bundle.
	**/
	public void addBundleMessage(String messageKey) { addBundleMessage(messageKey, null); }

	/**
	   Add a message from the resource bundle, to the Faces Context for display in the UI.
	   @param messageKey The message ID to use in the bundle.
	   @param p A parameter to the message.
	**/
	public void addBundleMessage(String messageKey, Object p)
	{
		buildBundle();
		
		// Get message from resource bundle.
		String msg = getMessage(messageKey, p);
		
		addMessage(msg);
	}
	
	/**
	   Add message to the Faces Context for display in the UI.
	   @param msg The message to add to JSF context.
	**/
	public static void addMessage(String msg)
	{
		FacesContext context = FacesContext.getCurrentInstance();
		FacesMessage fmsg = new FacesMessage(FacesMessage.SEVERITY_ERROR, msg, msg);
		context.addMessage(null, fmsg);
	}
	
	/**
	   Get a message text associated with the given key.
	   @param messageKey The message ID to use in the bundle.
	   @return the message text associated with the given key.
	 */
	public String getMessage(String messageKey)
	{
		buildBundle();
		ResourceBundle rb = ResourceBundle.getBundle(bundleName);
		return rb.getString(messageKey);
	}
    
    /**
	   Get a message text associated with the given key and replace any
	   parameters.
	   @param messageKey The message ID to use in the bundle.
	   @param p A parameter to the message.
	   @return the message text associated with the given key with the paremter replaced.
	*/
    public String getMessage(String messageKey, Object p)
    {
        buildBundle();
        ResourceBundle rb = ResourceBundle.getBundle(bundleName);
        String msg = rb.getString(messageKey);
        
        // If a param was specified, then use it.
        if (p != null)
        {
            Object param[] = {p};
            msg = MessageFormat.format(msg, param);
        }
        
        return msg;
    }
}
