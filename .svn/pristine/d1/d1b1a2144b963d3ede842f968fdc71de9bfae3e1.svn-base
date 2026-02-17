package com.csc.fsg.life.webapp.util;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.el.ValueBinding;
import javax.faces.webapp.UIComponentTag;

/**
   Tag for the LifeBeanInit JSF component.
**/
public class LifeBeanInitTag
	extends UIComponentTag
{
	private String bean;

	/**
	   Sets the Bean property.
	   @param bean the new value for the Bean property.
	**/
	public void setBean(String bean) {
		this.bean = bean;
	}

	protected void setProperties(UIComponent component)
	{
		System.out.println("LifeBeanInitTag.setProperties()");
		super.setProperties(component);

		FacesContext context = getFacesContext();
		if (bean != null)
		{
			System.out.println("LifeBeanInitTag.setProperties() - bean - " + bean);
			if (UIComponentTag.isValueReference(bean))
			{
				ValueBinding vb = context.getApplication().createValueBinding(bean);
				component.setValueBinding("bean", vb);
			}
		}
	}

	public String getComponentType() {
		return "com.csc.fsg.life.webapp.util.LifeBeanInit";
	}

	public String getRendererType() {
		return null;
	}
}


