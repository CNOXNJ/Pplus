package com.csc.fsg.life.webapp.pplus.navigation;

import com.csc.fsg.life.webapp.navigation.*;
import com.csc.fsg.life.webapp.pplus.common.*;
import com.csc.fsg.life.webapp.util.*;

public class ErrorEventsNavigationHandler
	extends PPlusBaseBackingBean
	implements NavigationHandler
{
	private static final long serialVersionUID = -6689283471230954305L;

	/**
	 * Implement this method and return a string used to navigate to a page
	 * (globally) in JSF.
	 */
	@Override
	public String navigate()
	{
		// Force the Pending Events page to be initialized every time it is
		// accessed through navigation tabs.
		FacesUtils.resetManagedBean("ErrorEventsBackingBean");
		return "ErrorEvents";
	}
}
