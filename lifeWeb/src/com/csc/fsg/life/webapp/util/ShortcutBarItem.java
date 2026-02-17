package com.csc.fsg.life.webapp.util;

import java.io.Serializable;

import com.csc.fsg.life.common.util.ReflectionUtils;

public class ShortcutBarItem
	implements Serializable
{
	private static final long serialVersionUID = -8723748564786240094L;

	private String label = null;
	private String additionalText = null;
	private String action = null;
	private Object actionBean = null;

	/**
	 * Use this constructor if the shortcut is to result in navigation to
	 * another page without invoking an action method.
	 * 
	 * @param label
	 *        Text rendered in the shortcut element.
	 * 
	 * @param additionalText
	 *        Optional text immediately following the shortcut element.
	 * 
	 * @param action
	 *        Navigation outcome for the current page.
	 */
	public ShortcutBarItem(String label, String additionalText, String action)
	{
		this.label = label;
		this.additionalText = additionalText;
		this.action = action;
		this.actionBean = null;
	}

	/**
	 * Use this constructor if the shortcut is supposed to result in an action
	 * method being invoked in <code>actionBean</code>, and navigate to the page
	 * indicated by value returned from the action method.
	 * 
	 * @param label
	 *        Text rendered in the shortcut element.
	 * 
	 * @param additionalText
	 *        Optional text immediately following the shortcut element.
	 * 
	 * @param action
	 *        The action method to be invoked at navigation using this shortcut.
	 *        The method must match the signature
	 *        <code>public String myActionMethod()</code>.
	 * 
	 * @param actionBean
	 *        Object, which must expose a public action method identified by
	 *        <code>action</code>.
	 */
	public ShortcutBarItem(String label, String additionalText, String action, Object actionBean)
	{
		this(label, additionalText, action);
		this.actionBean = actionBean;
	}

	/**
	 * @return Current value of the property <code>label</code>.
	 */
	public String getLabel()
	{
		return label;
	}

	/**
	 * @return Current value of the property <code>additionalText</code>.
	 */
	public String getAdditionalText()
	{
		return additionalText;
	}

	/**
	 * If <code>actionBean</code> is defined, then invoke the action method
	 * identified by <code>action</code>. Otherwise return <code>action</code>.
	 */
	public String action()
	{
		if (actionBean == null)
		{
			return action;
		}
		else
		{
			try
			{
				Object returnValue = ReflectionUtils.invokeMethod(actionBean, action, null, null);
				return (String) returnValue;
			}
			catch (Exception e)
			{
				FacesUtils.addErrorMessage(e.getMessage());
				return null;
			}
		}
	}
}
