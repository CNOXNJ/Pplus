package com.csc.fsg.life.webapp.pplus.navigation;

import com.csc.fsg.life.webapp.navigation.*;
import com.csc.fsg.life.webapp.pplus.common.*;
import com.csc.fsg.life.webapp.util.*;

public class PendingEventsNavigationHandler
	extends PPlusBaseBackingBean
	implements NavigationHandler
{
	private static final long serialVersionUID = -4849657623193009213L;

	/**
	 * Implement this method and return a string used to navigate to a page
	 * (globally) in JSF.
	 */
	@Override
	public String navigate()
	{
		// Force the Pending Events page to be initialized every time it is
		// accessed through navigation tabs.
		FacesUtils.resetManagedBean("PendingEventsBackingBean");
		return "PendingEvents";
	}
}
