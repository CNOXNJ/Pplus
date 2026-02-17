package com.csc.fsg.life.webapp.navigation;

import java.io.Serializable;
import java.util.List;

/* Modifications: ENHT0085 */

/**
   Container object for a list of navigation items.
**/
public class NavigationHierarchy implements Serializable
{
    /* collection of navigation items to be displayed */
    protected List<NavigationItem> navigationItems = null;
    
    /** indicates whether or not the hierarchy state needs a refresh */
    private boolean refreshRequired = true;
    
    public boolean isRefreshRequired() {
        return refreshRequired;
    }
    
    public void setRefreshRequired(boolean refreshRequired) {
        this.refreshRequired = refreshRequired;
    }
    
	/**
	   Returns the NavigationItems property.
	   @return the NavigationItems property.
	   @see #setNavigationItems
	**/
    public List<NavigationItem> getNavigationItems()
    {
        return navigationItems;
    }

	/**
	   Sets the NavigationItems property.
	   @param navigationItems the new value for the NavigationItems property.
	   @see #getNavigationItems
	**/
    public void setNavigationItems(List<NavigationItem> navigationItems)
    {
        this.navigationItems = navigationItems;
    }   
}