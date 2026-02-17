package com.csc.fsg.life.webapp.avm.common;

import com.csc.fsg.life.webapp.navigation.*;

/* Modifications: ENHT0085 */

public class AvmNavigationBackingBean extends NavigationBackingBean {

	private NavigationHierarchy mainNavigationHierarchy = null;

	public NavigationHierarchy getMainNavigationHierarchy() {
		if (mainNavigationHierarchy == null)
			mainNavigationHierarchy = (NavigationHierarchy)getBean("mainNavigationHierarchy");

		return mainNavigationHierarchy;
	}
	
	/**
     * Determine the navigation hierarchy to display based on
     * the context of the user's session.
     */
    protected NavigationHierarchy determineHierarchy()
    {
        return getMainNavigationHierarchy();
    }

}
