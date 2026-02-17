package com.csc.fsg.life.webapp.pplus.iconbar;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.iconbar.IconBarState;

public class PPlusIconBarState
	implements IconBarState
{
	// Icons
	public static final int    ICON_EXIT         = 0;
	public static final int    ICON_MAIN         = 1;
	public static final int    ICON_SEARCH       = 3;
	public static final int    ICON_PENDING_EVENT= 4;
	public static final int    ICON_ERROR_EVENT  = 5;
	public static final int    ICON_COUNT        = 6;

	/**
	   Gets the state for a specific icon.
	**/
	public int getState(int icon, UserContext uc)
	{
		PPlusUserContext userContext = (PPlusUserContext)uc;

		// If not logged in then all icons disabled.
		if ( ! userContext.isLoggedIn() )
			return STATE_DISABLED;
				
		return STATE_NORMAL;
	}
	
}
