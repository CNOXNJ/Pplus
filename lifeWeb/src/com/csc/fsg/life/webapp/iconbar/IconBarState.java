package com.csc.fsg.life.webapp.iconbar;

import java.util.*;

import javax.faces.context.*;
import javax.servlet.*;
import javax.servlet.http.*;

import org.springframework.context.*;
import org.springframework.web.context.support.*;
import org.springframework.web.jsf.*;

import com.csc.fsg.life.context.UserContext;

/**
   Interface for icon bar state objects that indicate
   the state of the icons.  Each application needs to 
   define the logic behind realizing the state of each icon
   it supports.
**/
public interface IconBarState
{
	/** Constant for the noraml icon state. **/
	public static final int    STATE_NORMAL    = 0;
	/** Constant for the blink icon state. **/
	public static final int    STATE_BLINK     = 1;
	/** Constant for the disabled icon state. **/
	public static final int    STATE_DISABLED  = 2;
	/** Constant for the blink 2 icon state. **/
	public static final int    STATE_BLINK_2   = 3;

	/**
	   Constants for icon state text. 
	**/
	public static final String[] stateText = { "STATE_NORMAL", "STATE_BLINK", "STATE_DISABLED", "STATE_BLINK_2" };

	/**
	   Gets the state for a specific icon.  Should be
	   one of the STATE_ constants in this interface.
	   @param icon The integer identifier for the icon to check.
	   @param userContext The current context - usefull for determining state.
	   @return The state constant - defined above.
	**/
	public int getState(int icon, UserContext userContext);
	
}
