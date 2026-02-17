package com.csc.fsg.life.webapp.summarybar;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.el.*;
import javax.faces.webapp.*;


/**
 */
public class SummaryBarTag
	extends UIComponentTag
{
	private String backingBean;

	/**
	 * @return String
	 * 
	 * Return fully-qualified class name to the JSF component collaborating with
	 * this tag.
	 */
	public String getComponentType()
	{
		return "com.csc.fsg.life.webapp.summarybar.SummaryBar";
	}

	/**
	 * @return String
	 */
	public String getRendererType()
	{
		return null;
	}

	/**
	 * @param backingBean
	 */
	public void setBackingBean(String backingBean)
	{
		this.backingBean = backingBean;
	}

	/**
	 * @param component
	 * 
	 * Build attribute values for the SummaryBar JSF component
	 */
	protected void setProperties(UIComponent component)
	{
		super.setProperties(component);

		FacesContext context = getFacesContext();
		if (backingBean != null)
		{
			if (UIComponentTag.isValueReference(backingBean))
			{
				ValueBinding vb = context.getApplication().createValueBinding(backingBean);
				component.setValueBinding("backingBean", vb);
			}
		}
	}
}
