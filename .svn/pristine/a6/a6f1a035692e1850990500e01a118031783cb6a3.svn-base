package com.csc.fsg.life.webapp.util;

import javax.el.ELContext;
import javax.el.ELException;
import javax.el.PropertyNotFoundException;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

import com.sun.faces.el.ManagedBeanELResolver;
import com.sun.faces.util.MessageUtils;

public class CustomManagedBeanResolver extends ManagedBeanELResolver {
	
	@Override
	public void setValue(ELContext context, Object base, Object property, Object value) 
		throws ELException
	{
        if (base == null && property == null) {
            String message = MessageUtils.getExceptionMessageString
                (MessageUtils.NULL_PARAMETERS_ERROR_MESSAGE_ID, "base and property");
            throw new PropertyNotFoundException(message);
        }
        
        // If the base is null, resolve the property in a similar manner to the ScopedAttributeELResolver.
        // This is needed to make the tomahawk saveState tag work properly when saving the state of
        // an entire bean.
        if (base == null) {
        	context.setPropertyResolved(true);
	        String attribute = (String)property;
	        FacesContext facesContext = (FacesContext)context.getContext(FacesContext.class);
	        ExternalContext ec = facesContext.getExternalContext();
	        if (ec.getRequestMap().get(attribute) != null) {
	            ec.getRequestMap().put(attribute, value);
	        } else if (ec.getSessionMap().get(attribute) != null) {
	            ec.getSessionMap().put(attribute, value);
	        } else if (ec.getApplicationMap().get(attribute) != null) {
	            ec.getApplicationMap().put(attribute, value);
	        } else {
	            // if the property doesn't exist in any of the scopes, put it in
	            // request scope.
	            ec.getRequestMap().put(attribute, value);
	        }
        }
	}
}