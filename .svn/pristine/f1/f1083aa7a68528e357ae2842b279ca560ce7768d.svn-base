package com.csc.fsg.life.webapp.util;


import java.io.*;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.el.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.biz.exception.*;


/**
   JSF component for tag used to initialize backing bean.
 */
public class LifeBeanInit
	extends UIComponentBase
{
	/** Constant for the JSF component type. **/
	public static final String COMPONENT_TYPE = "com.csc.fsg.life.webapp.util.WmaBeanInit";

    /** Standard Apache Commons Logger. **/
    protected static Log log = LogFactory.getLog("com.csc.fsg");

	private Object m_bean;

	/**
	   Creates a new instance of this component. 
	**/
	public LifeBeanInit()
	{
	}

	/**
	   Sets the Bean property.  That is the backing bean to initialize.
	   @param bean the new value for the Bean property.
	   @see #getBean
	**/
	public void setBean(Object bean)
	{
		m_bean = bean;
	}
	
	/**
	   Returns the Bean property.
	   @return the Bean property.
	   @see #setBean
	**/
	public Object getBean()
	{
		if (m_bean != null) return m_bean;
		
		Object returnObject = null;
		ValueBinding vb = getValueBinding("bean");
		if (vb != null)
			returnObject = vb.getValue(getFacesContext());
		
		return returnObject;
	}

	/**
	   If the bean is a LifeInitBean, then call it's init() method.
	**/
	public void encodeBegin(FacesContext context)
		throws IOException
	{
		Object bean = getBean();
		
        try 
        {
    		if ((bean != null) && (bean instanceof LifeInitBean))
    			((LifeInitBean)bean).init();
        } 
        catch(BusinessException e) 
        {
			log.error(e.getMessage(), e);
			FacesUtils.addErrorMessages(e);
        }
        catch(Exception e) 
        {
			String errorMsg = e.getMessage();
			if (errorMsg == null)
				errorMsg = e.toString();
			log.error(errorMsg, e);
			FacesUtils.addErrorMessage(errorMsg);
        }
		
		super.encodeBegin(context);
	}

	public String getFamily() {
		return "javax.faces.Data";
	}

}
