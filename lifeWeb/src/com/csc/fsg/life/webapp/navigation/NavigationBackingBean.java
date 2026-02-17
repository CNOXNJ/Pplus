package com.csc.fsg.life.webapp.navigation;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.event.EventConditionHandler;
import com.csc.fsg.life.webapp.event.EventConditionResult;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: ENHT0085 */

/**
 * Backing bean responsible for maintaining and rendering a 
 * hierarchy of navigation items. 
 */
public class NavigationBackingBean 
	extends BaseBackingBean 
{
	/** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");


    /** Key to use when storing initialized indicator in request */
    private static final String INIT_REQUEST_KEY = "navigation.initialized";
    
	/** count of the number of navigation rows rendered */
	private int rowCount = 0;

    /** map of navigation handlers */
	private Map navigationHandlerMap = new HashMap();

    /** selected navigation item */
	private String selectedNavItem;
    
    /** current navigation hierarchy to render */
    private NavigationHierarchy navigationHierarchy = null;
    
    /**
     * Initialize the navigation hierarchy.
     */
    private void initialize(){
        
        // determine which navigation hierarchy to display
        navigationHierarchy = determineHierarchy();
        
        // if already initialized, bail
        if (isInitialized())
            return;
        
        // check security and event conditions if necessary
        if (navigationHierarchy.isRefreshRequired()) {
            refreshPermissions(navigationHierarchy.getNavigationItems());           
            navigationHierarchy.setRefreshRequired(false);
        }
        
        // pull selected navigation item from request
        selectedNavItem = (String)FacesUtils.getRequestValue("selectedNavItem");
        
        // if a navigation item is passed in, then use it
        log.info("selectedNavItem in renderedOutput: " + selectedNavItem);
        NavigationItem matchingItem;
        if (selectedNavItem != null)
            matchingItem = findItemById(navigationHierarchy.getNavigationItems(), selectedNavItem);
        else {
            // no specified item so match via URL.
            String viewId = scrubUrl(FacesContext.getCurrentInstance().getViewRoot().getViewId());
            log.info("Scrubbed view id: " + viewId);
            
            matchingItem = findItemByUrl(navigationHierarchy.getNavigationItems(), viewId);
        }
        
        // if we are coming from the quick view and we do not have a matching tab, add one
        if (matchingItem == null && FacesUtils.getRequestValue("quickview") != null && !hasQuickView()) {
            List<NavigationItem> navigationItems = navigationHierarchy.getNavigationItems();
            matchingItem = new NavigationItem();
            matchingItem.setLabel("Quick View");
            matchingItem.setClickable(false);
            NavigationItem childItem = new NavigationItem();
            childItem.setClickable(false);
            matchingItem.addChild(childItem);
            navigationItems.add(matchingItem);
        } else if (matchingItem != null) {
            removeQuickView();
        }
        
        log.info(((matchingItem == null) ? "No matching item" : ("Found Item: " + matchingItem)));
        
        if (isMatchingItemValid(matchingItem)) {
            resetItems(navigationHierarchy.getNavigationItems(), matchingItem);
            updateItemState(matchingItem);
        }
        
        setInitialized(true);
    }

    /**
     * determine if matching item found is null or not
     * @param matchingItem
     * @return
     */
    protected boolean isMatchingItemValid(NavigationItem matchingItem) {
		if(matchingItem!=null)
			return true;
		return false;
	}
    
    private boolean hasQuickView()
    {
        List<NavigationItem> navigationItems = navigationHierarchy.getNavigationItems();
        for (Iterator<NavigationItem> itt = navigationItems.iterator(); itt.hasNext();) {
            NavigationItem item = itt.next();
            if (item.getLabel().equalsIgnoreCase("Quick View"))
                return true;
        }
        
        return false;
    }
    
    private void removeQuickView()
    {
        List<NavigationItem> navigationItems = navigationHierarchy.getNavigationItems();
        for (Iterator<NavigationItem> itt = navigationItems.iterator(); itt.hasNext();) {
            NavigationItem item = itt.next();
            if (item.getLabel().equalsIgnoreCase("Quick View")) {
                itt.remove();
                break;
            }
        }
    }
    
    /**
     * Check to see if the navigation hierarchy has already been initialized.
     */
    public boolean isInitialized() {
        Boolean init = (Boolean)FacesUtils.getRequestValue(INIT_REQUEST_KEY);
        return init != null && init.booleanValue();
    }
    
    /**
     * Set the flag indicating if the navigation hierarchy has been initialized.
     */
    public void setInitialized(boolean init) {
        FacesUtils.setRequestAttribute(INIT_REQUEST_KEY, new Boolean(init));
    }
    
    public void setRefreshRequired(boolean refreshRequired) {
        if (navigationHierarchy != null)
            navigationHierarchy.setRefreshRequired(refreshRequired);
    }
    
	/**
	 * Returns the NavigationHandlerMap property.
	 * 
	 * @return the NavigationHandlerMap property.
	 * @see #setNavigationHandlerMap
	 */
	public Map getNavigationHandlerMap() {
		return navigationHandlerMap;
	}

	/**
	 * Sets the NavigationHandlerMap property. Typically, this will be injected
	 * via Spring.
	 * 
	 * @param m	the new value for the NavigationHandlerMap property.
	 * @see #getNavigationHandlerMap
	 */
	public void setNavigationHandlerMap(Map m) {
		navigationHandlerMap = m;
	}
    
	/**
	 * Get the rendered output for the navigation structure.
	 */
	public String getRenderedOutput() {
		
        rowCount = 0;
        
        // make sure the hierarchy is initialized
        initialize();
        
		// Render the navigation tabs
        StringBuffer sb = new StringBuffer();
        HttpServletRequest request = FacesUtils.getServletRequest();
		String context = request.getContextPath();
		renderNavigationItems(sb, navigationHierarchy.getNavigationItems(),	context);
        
		return sb.toString();
	}

	/**
	 * Render the given navigation items as an unordered list.
	 * 
	 * @param sb		buffer containing rendered HTML
	 * @param items		list of navigation items to render
	 * @param context	web application context
	 */
	protected void renderNavigationItems(StringBuffer sb, List<NavigationItem> items, String context) {
		rowCount++;

		String rowId = "navRow" + rowCount;
		sb.append("<ul class=\"" + rowId + "\" id=\"" + rowId + "\">");

		NavigationItem activeItem = null;
		for (int i = 0; i < items.size(); i++) {
			NavigationItem item = items.get(i);

			// if the user does not have permission to view this item, do not render it
			if (!item.hasSecurityAccess() || !item.isVisible())
				continue;
			
			// if we are not enabled, set the style to disabled
			if (item.isActive()) {
				// store the active item so we can render its children later
				activeItem = item;
				sb.append("<li class=\"selectedNavItem" + rowCount + "\"");
			} else if (!item.isEnabled())
				sb.append("<li class=\"disabledNavItem" + rowCount + "\"");
			else
				sb.append("<li");
			
            sb.append(" id=\"" + item.getId() + "\"");

			// add the message as a tooltip if one exists
			if (item.getMessage() != null)
				sb.append(" title=\"" + item.getMessage() + "\"");
           
			sb.append(">");

			sb.append("<a href=\"#\" ");
			if (item.isEnabled() && item.isClickable()) {
				sb.append("onclick=\"return dynamicNavigationHandler('" + item.getId() + "');\"");
                sb.append(" onmouseout=\"hideTabMenu()\" onmouseover=\"showTabMenu('" + item.getId() + "')\"");
            } else
				sb.append("onclick=\"return false;\"");

			// adjust the z-index of the item if it is not active to ensure
			// proper overlapping
			if (!item.isActive())
				sb.append(" style=\"z-index:" + (99 - i) + "\"");

			if (item.getLabel() == null) {
			    sb.append("id='quickview'></a>");
			    sb.append("<script>");
			    sb.append("var title = document.getElementById('title').innerHTML;");
			    sb.append("document.getElementById('quickview').innerHTML = title;");
			    sb.append("</script>");
			} else
			    sb.append(">" + item.getLabel() + "</a>");
            
            // since we have active children, show them in a menu
            if (!item.isActive() && item.hasActiveChildren()) {
                sb.append("<div style='display: none' id='" + item.getId() + "_menu'>");
                
                List<NavigationItem> children = item.getChildren();
                for (Iterator<NavigationItem> itt = children.iterator(); itt.hasNext();) {
                    NavigationItem ni = itt.next();
                    if (ni.isEnabled() && ni.hasSecurityAccess()) {
                        sb.append("<a href=\"#\" ");
                        sb.append("onclick=\"return dynamicNavigationHandler('" + ni.getId() + "');\"");
                        sb.append(">" + ni.getLabel() + "</a>");
                    }
                }
                
                sb.append("</div>");
            }
            
            sb.append("</li>");
		}

		// close list
		sb.append("</ul>");

		// render the children of the active item
		if (activeItem != null && activeItem.hasActiveChildren())
			renderNavigationItems(sb, activeItem.getChildren(), context);
	}

	/**
	 * Gets the dynamic navigation handler for this item.
	 */
	private NavigationHandler getHandler(NavigationItem item) {
		// See if the item has a handler.
		NavigationHandler handler = (NavigationHandler) navigationHandlerMap.get(item.getId());
		if (handler != null)
			return handler;

		// If no handler, check first child for handler.
		if (item.hasActiveChildren())
			return getHandler(item.getFirstActiveChild());

		// At this point, if no children, then no handler
		return null;
	}

	/**
	 * Remove any URL parameters and extension from the URL to a get a proper
	 * prefix.
	 */
	private String scrubUrl(String url) {
		if (url == null)
			return "";
		int dotIdx = url.indexOf('.');
		if (dotIdx > 0)
			return url.substring(0, dotIdx);
		return url;
	}

	/**
	 * Finds the NavigationItem with a matching URL
	 * 
	 * @param items
	 * @param url
	 */
	private NavigationItem findItemByUrl(List<NavigationItem> items, String url) {
		Iterator<NavigationItem> itemsItt = items.iterator();
		while (itemsItt.hasNext()) {
			NavigationItem item = itemsItt.next();
			String itemUrl = scrubUrl(item.getUrl());

			if (url.equalsIgnoreCase(itemUrl))
				return item;
			else if (item.hasChildren()) {
				NavigationItem childItem = findItemByUrl(item.getChildren(), url);
				if (childItem != null)
					return childItem;
			}
		}

		return null;
	}

	/**
	 * Finds the NavigationItem with a matching ID
	 * 
	 * @param items	List of items to look through
	 * @param id	id of item to find
	 */
	private NavigationItem findItemById(List<NavigationItem> items, String id) {
		Iterator<NavigationItem> itemsItt = items.iterator();
		while (itemsItt.hasNext()) {
			NavigationItem item = itemsItt.next();

			if (id.equalsIgnoreCase(item.getId()))
				return item;
			else if (item.hasChildren()) {
				NavigationItem childItem = findItemById(item.getChildren(), id);
				if (childItem != null)
					return childItem;
			}
		}

		return null;
	}

    /**
     * Mark the specified NavigationItem as active (including any parents) and
     * reset all children.
     * 
     * @param items list of items to reset
     * @param activeItem the item to make active
     */
    private void resetItems(List<NavigationItem> items, NavigationItem activeItem) {
                
        Iterator<NavigationItem> itemsItt = items.iterator();
        while (itemsItt.hasNext()) {
            NavigationItem item = itemsItt.next();
            
            if (item == activeItem) {
                item.setActive(true);

                if (item.hasParent())
                    makeParentActive(item.getParent());

                if (item.hasChildren())
                    resetChildren(item);

            } else {
                item.setActive(false);

                if (item.hasChildren())
                    resetItems(item.getChildren(), activeItem);
            }
        }
    }

	/**
	 * Mark the first child as active, and all others as inactive.
	 * 
	 * @param parent   item whose children are to be reset
	 */
	private void resetChildren(NavigationItem parent) {
		int i = 0;
        
        boolean activeItemDisabled = false;
		Iterator<NavigationItem> itemsItt = parent.getChildren().iterator();
		while (itemsItt.hasNext()) {
			NavigationItem item = itemsItt.next();
			
			if (i == 0) {
				item.setActive(true);

				if (item.hasChildren())
					resetChildren(item);

			} else {
				item.setActive(false);
			}
            
            // if the item was marked as active, but due to security or event conditions
            // is disabled, set flag so that the next enabled item can be made active
            if (item.isActive() && (!item.isEnabled() || !item.hasSecurityAccess())) {
                activeItemDisabled = true;
                item.setActive(false);
            }
            
            if (activeItemDisabled && item.isEnabled() && item.hasSecurityAccess()) {
                item.setActive(true);
                activeItemDisabled = false;
            }
            
			i++;
		}
	}

	/**
	 * Mark the parent NavigationItem as active, and continue up the chain until
	 * an item has no parent.
	 * 
	 * @param parent	Navigation item
	 */
	private void makeParentActive(NavigationItem parent) {
		parent.setActive(true);

		if (parent.hasParent())
			makeParentActive(parent.getParent());
	}

	/**
	 * Determine the navigation hierarchy to display based on the context of the
	 * user's session.
	 */
	protected NavigationHierarchy determineHierarchy() {
		return (NavigationHierarchy) getBean("navigationHierarchy");
	}

	/**
	 * Controls dynamic tab submit.  This is invoked when a navigation
	 * item is clicked on by a user.
	 */
	public String submit() {
        log.info("Dynamic submit: " + getSelectedNavItem());
                
	    // make sure the hierarchy is initialized
        initialize();
        
        // get the selected navigation item
		NavigationItem navItem = 
            findItemById(navigationHierarchy.getNavigationItems(), getSelectedNavItem());
		
		// invoke the navigation handler to determine action
		NavigationHandler handler = getHandler(navItem);
		if (handler != null)
			return handler.navigate();
		
		// no handler or children, so simply navigate to the item's url
		if (!navItem.hasChildren()) {
			String url = navItem.getUrl();
            resetManagedBean(url);
            
            return LifeNavigationHandler.URL_PREFIX + url;
        }
		
        // item has children, so navigate to first active child
		NavigationItem firstActiveChild = navItem.getFirstActiveChild();
        String url = firstActiveChild.getUrl();
        log.info("Redirecting to url: " + url);
        resetManagedBean(url);
        
		return LifeNavigationHandler.URL_PREFIX + url;
	}

    /**
     * Reset the managed bean by removing it from its associated scope.  This
     * will force the bean to be reinstantiated.
     * 
     * @param url the url of the view whose managed bean we wish to reset
     */
    private void resetManagedBean(String url)
    {
        String managedBean = FacesUtils.getManagedBeanNameFromView(url);
        FacesUtils.resetManagedBean(managedBean);
    }
    
	/**
	 * Update the state of the given nav item and its children.
	 * <p>
     * If there are event conditions associated with the item,
	 * invoke them to determine if the item should be disabled.
	 * 
	 * @param navItem  item whose state needs updating
	 */
	private void updateItemState(NavigationItem navItem) {
		
		if (!navItem.hasChildren())
			return;
		
		List<NavigationItem> items = navItem.getChildren();
		boolean activeItemDisabled = false;
		for (Iterator<NavigationItem> iter = items.iterator(); iter.hasNext();) {
			NavigationItem item = iter.next();
			
			// if the item was marked as active, but due to security or event conditions
			// is disabled, set flag so that the next enabled item can be made active
			if (item.isActive() && (!item.isEnabled() || !item.hasSecurityAccess())) {
				activeItemDisabled = true;
				item.setActive(false);
			}
			
			if (activeItemDisabled && item.isEnabled() && item.hasSecurityAccess()) {
				item.setActive(true);
				activeItemDisabled = false;
			}
		}
	}
	   
	/**
	 * Invoke event condition handler if necessary.
	 */
	private void checkEventConditions(NavigationItem item) {
		UserContext userContext = getUserContext();
		
		EventConditionHandler eventCondHandler = item.getEventConditionHandler();
		if (eventCondHandler != null) {
			EventConditionResult result = eventCondHandler.isEventEnabled(userContext, getSessionData());
// SHK 08/08/2014 136543 START
			if (result == null) {
				return;
			}
// SHK 08/08/2014 136543 END
			item.setEnabled(result.isEnabled());
			item.setMessage(result.getMessage());
		}
	}
	
	/**
	 * Check to see if the user has sufficient security permissions
	 * to access the given item.
	 */
	private void checkSecurity(NavigationItem item) {
		
		// get the functional identifier, event type, product code for authorization check
		String functionalIdentifier = item.getFunctionalIdentifier();
		String businessEventType = item.getBusinessEventType();
		String productCode = item.getProductCode();

		// check for businessEventType INQUIRY.UPDATE
		// use INQUIRY as businessEventType for INQUIRY.UPDATE as tab
		// security will check for whether user group have inquiry access 
		// to this event...
		// update check will be performed at page level security
		if (businessEventType != null && businessEventType.trim().length() > 0)
			if (businessEventType.indexOf('.') != -1)
				businessEventType = businessEventType.substring(0, businessEventType.indexOf('.'));

		// security authorization check
		UserContext userContext = getUserContext();
		BaseSecurityManager baseSecurityManager = userContext.getSecurityManager();
		if (!baseSecurityManager.hasAddInquiryUpdateAuthority(userContext,
				functionalIdentifier, businessEventType, productCode))
			item.setSecurityAccess(false);
	}
	
	/**
	 * Check authorization and event conditions on each item in the given
     * list.
	 */
	protected void refreshPermissions(List<NavigationItem> items) {
		for (Iterator<NavigationItem> itt = items.iterator();itt.hasNext();) {
			NavigationItem item = itt.next();
			checkSecurity(item);
			
			if (item.hasSecurityAccess()) {
                if (item.hasChildren())
                    refreshPermissions(item.getChildren());
                
                checkEventConditions(item);
                customPermissions(item);
			}
            
            // if no active children, mark it so it will be hidden
            if (item.hasChildren() && !item.hasActiveChildren())
                item.setVisible(false);
		}
	}

	public void customPermissions(NavigationItem item) {
		
	}

	/**
	 * Returns the SelectedNavItem property.
	 * 
	 * @return the SelectedNavItem property.
	 * @see #setSelectedNavItem
	 */
	public String getSelectedNavItem() {
		return selectedNavItem;
	}

	/**
	 * Sets the SelectedNavItem property.
	 * 
	 * @param item the new value for the SelectedNavItem property.
	 * @see #getSelectedNavItem
	 */
	public void setSelectedNavItem(String item) {
		selectedNavItem = item;
	}
}
