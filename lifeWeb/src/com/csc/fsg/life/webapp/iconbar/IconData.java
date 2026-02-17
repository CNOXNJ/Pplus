package com.csc.fsg.life.webapp.iconbar;

import java.util.*;


/**
   Helper class holding data about a single icon.
**/
public class IconData
{
	private String iconName;
	private String iconId;
	private int    iconStateId = -1;
	
	private String iconEnabledText;
	private String iconDisabledText;
	private String iconBlinkText;
	private String iconBlink2Text;
		
	private String iconAction;
	private int iconActionType = 0;

	/** Constant for an icon target of type HTML link. **/
	public final static int TYPE_LINK       = 0;
	/** Constant for an icon target of a JavaScript function. **/
	public final static int TYPE_FUNC       = 1;

	
	/**
	   Returns the IconName property.
	   @return the IconName property.
	   @see #setIconName
	**/
	public String getIconName() { return iconName; }

	/**
	   Sets the IconName property.
	   @param value the new value for the IconName property.
	   @see #getIconName
	**/
	public void setIconName(String value) { iconName = value; }

	/**
	   Returns the IconId property.
	   @return the IconId property.
	   @see #setIconId
	**/
	public String getIconId() { return iconId; }

	/**
	   Sets the IconId property.
	   @param value the new value for the IconId property.
	   @see #getIconId
	**/
	public void setIconId(String value) { iconId = value; }

	/**
	   Returns the IconStateId property.
	   @return the IconStateId property.
	   @see #setIconStateId
	**/
	public int getIconStateId() { return iconStateId; }

	/**
	   Sets the IconStateId property.
	   @param value the new value for the IconStateId property.
	   @see #getIconStateId
	**/
	public void setIconStateId(int value) { iconStateId = value; }

	/**
	   Returns the IconEnabledText property.
	   @return the IconEnabledText property.
	   @see #setIconEnabledText
	**/
	public String getIconEnabledText() { return iconEnabledText; }

	/**
	   Sets the IconEnabledText property.
	   @param value the new value for the IconEnabledText property.
	   @see #getIconEnabledText
	**/
	public void setIconEnabledText(String value) { iconEnabledText = value; }

	/**
	   Returns the IconDisabledText property.
	   @return the IconDisabledText property.
	   @see #setIconDisabledText
	**/
	public String getIconDisabledText() { return iconDisabledText; }

	/**
	   Sets the IconDisabledText property.
	   @param value the new value for the IconDisabledText property.
	   @see #getIconDisabledText
	**/
	public void setIconDisabledText(String value) { iconDisabledText = value; }

	/**
	   Returns the IconBlinkText property.
	   @return the IconBlinkText property.
	   @see #setIconBlinkText
	**/
	public String getIconBlinkText() { return iconBlinkText; }

	/**
	   Sets the IconBlinkText property.
	   @param value the new value for the IconBlinkText property.
	   @see #getIconBlinkText
	**/
	public void setIconBlinkText(String value) { iconBlinkText = value; }

	/**
	   Returns the IconBlink2Text property.
	   @return the IconBlink2Text property.
	   @see #setIconBlink2Text
	**/
	public String getIconBlink2Text() { return iconBlink2Text; }

	/**
	   Sets the IconBlink2Text property.
	   @param value the new value for the IconBlink2Text property.
	   @see #getIconBlink2Text
	**/
	public void setIconBlink2Text(String value) { iconBlink2Text = value; }

	/**
	   Returns the IconAction property.
	   @return the IconAction property.
	   @see #setIconAction
	**/
	public String getIconAction() { return iconAction; }

	/**
	   Sets the IconAction property.
	   @param value the new value for the IconAction property.
	   @see #getIconAction
	**/
	public void setIconAction(String value) { iconAction = value; }

	/**
	   Returns the IconActionType property.
	   @return the IconActionType property.
	   @see #setIconActionType
	**/
	public int getIconActionType() { return iconActionType; }

	/**
	   Sets the IconActionType property.
	   @param value the new value for the IconActionType property.
	   @see #getIconActionType
	**/
	public void setIconActionType(int value) { iconActionType = value; }

	/**
	   Returns the icon for the specified state.
	   @param iconState the state to get an icon for.
	   @return the icon for the specified state.
	**/
	public String getIcon(int iconState)
	{
		if (iconState == IconBarState.STATE_DISABLED)
			return getDisabledIcon();
		else if (iconState == IconBarState.STATE_NORMAL)
			return getIconEnabled();
		else if (iconState == IconBarState.STATE_BLINK)
			return getBlinkIcon();
		else
			return getBlink2Icon();
	}
	
	/**
	   Returns the enabled icon.
	   @return the enabled icon.
	**/
	public String getIconEnabled() { return iconName + ".gif"; }

	/**
	   Returns the disabled icon.
	   @return the disabled icon.
	**/
	public String getDisabledIcon() { return iconName + "_dis.gif"; }

	/**
	   Returns the blinking icon.
	   @return the blinking icon.
	**/
	public String getBlinkIcon() { return iconName + "_blink.gif"; }

	/**
	   Returns the blinking 2 icon.
	   @return the blinking 2 icon.
	**/
	public String getBlink2Icon() { return iconName + "_blink_2.gif"; }

	/**
	   Returns tooltip text for the specified icon state.
	   @param iconState the state to get icon text for.
	   @return tooltip text for the specified icon state.
	**/
	public String getIconText(int iconState)
	{
		if (iconState == IconBarState.STATE_DISABLED)
			return iconDisabledText;
		else if (iconState == IconBarState.STATE_NORMAL)
			return iconEnabledText;
		else if (iconState == IconBarState.STATE_BLINK)
			return iconBlinkText;
		else
			return iconBlink2Text;
	}

	/**
	   Returns the web path to the icon's image file directory.
	   @param context The web application context.
	   @return the web path to the icon's image file directory.
	**/
	public String getIconImageDir(String context)
	{
		return context + "/images/iconbar/";
	}
	
	/**
	   Writes the HTML for this icon based on the state passed in.
	   @param iconState Constant value from IconBarState
	   @param context The web application context.
	**/
	public String render(int iconState, String context)
	{
		StringBuffer buf = new StringBuffer();
			
		// Write out a link if we need one
		String action = "";
		String iconStyle = "iconLinkStyle";
		if (iconState == IconBarState.STATE_DISABLED)
		{
			action = "href=\"#\" onclick=\"return false;\"";
			iconStyle = "iconLinkStyleDisabled";
		}
		else
		{
			if (iconActionType == TYPE_LINK)
				action = "href=\"" + context + iconAction + "\" onclick=\"wait(); return true;\"";
			else if (iconActionType == TYPE_FUNC)
				action = "href=\"#\" onClick=\"" + iconAction + "\"";
		}

		buf.append("<a class=\"" + iconStyle + "\" " + action +  ">\n" );

		// The icon itself    
		buf.append("<img class=\"iconStyle\" src=\"");
		buf.append(getIconImageDir(context));
		buf.append(getIcon(iconState));
		buf.append("\" id=\"");
		buf.append("IconBar_" + getIconId());
		buf.append("\" name=\"");
		buf.append("IconBar_" + getIconId());
		buf.append("\" alt=\"");
		buf.append(getIconText(iconState));
		buf.append("\">\n" );
  
		// Close the link if we used one above
		if(iconState != IconBarState.STATE_DISABLED)
			buf.append("</a>\n");

		return buf.toString();
	}
}

         
