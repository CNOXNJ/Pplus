package com.csc.fsg.life.webapp.sliders;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.el.*;
import javax.faces.webapp.*;


/**
   JSF Tag for quick tab.  Needed for JSP rendering, not used
   when rendering with Facelets.
 */
public class QuickTabAreaTag
	extends UIComponentTag
{
	private String backingBean;
	private String resizeHandler;
	private String scriptTrigger;
	private String activeTab;
	private int width = 0;
	
	/**
	 * Return fully-qualified class name to the JSF component collaborating with
	 * this tag.
	 * @return String
	 */
	public String getComponentType()
	{
		return "com.csc.fsg.life.webapp.sliders.QuickTabArea";
	}

	/**
	 * @return String
	 */
	public String getRendererType()
	{
		return null;
	}

	/**
	   Sets the BackingBean property.
	   @param backingBean the new value for the BackingBean property.
	**/
	public void setBackingBean(String backingBean)
	{
		this.backingBean = backingBean;
	}

	/**
	   Sets the ResizeHandler property.
	   @param resizeHandler the new value for the ResizeHandler property.
	**/
	public void setResizeHandler(String resizeHandler)
	{
		this.resizeHandler = resizeHandler;
	}

	/**
	   Sets the ScriptTrigger property.
	   @param scriptTrigger the new value for the ScriptTrigger property.
	**/
	public void setScriptTrigger(String scriptTrigger)
	{
		this.scriptTrigger = scriptTrigger;
	}

	/**
	   Sets the ActiveTab property.
	   @param activeTab the new value for the ActiveTab property.
	**/
	public void setActiveTab(String activeTab)
	{
		this.activeTab = activeTab;
	}

	/**
	   Sets the Width property.
	   @param w the new value for the Width property.
	   @see #getWidth
	**/
	public void setWidth(int w)
	{
		width = w;
	}

	/**
	   Returns the Width property.
	   @return the Width property.
	   @see #setWidth
	**/
	public int getWidth()
	{
		return width;
	}
	
	/**
	 * Build attribute values for the QuickTabArea JSF component
	 * @param component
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

		if (resizeHandler != null)
			component.getAttributes().put("resizeHandler", resizeHandler);

		if (scriptTrigger != null)
			component.getAttributes().put("scriptTrigger", scriptTrigger);

		if (activeTab != null)
			component.getAttributes().put("activeTab", activeTab);

		component.getAttributes().put("width", new Integer(width));
	}
}
