package com.csc.fsg.life.webapp.navigation;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.webapp.event.EventConditionHandler;

/* Modifications: ENHT0085 */

/**
 * Represents an item used for navigation. It is used as a part of a hierarchy
 * of navigation items that can then be rendered.
 */
public class NavigationItem implements Serializable{
	
	/** unique id of this item. */
	private String id = null;

	/** display label. */
	private String label = null;

	/** url to forward to when this item is selected. */
	private String url = null;

	/** fromOutcome DataCollect item that triggers to this page. */
	private String fromOutcome = null;

	/** whether or not this item should display as selected. */
	private boolean active = false;

	/** whether or not this item should display as enabled. */
	private boolean enabled = true;
	
    /** whether or not this item should be visible. */
    private boolean visible = true;
    
    /** whether or not this item can be clicked */
    private boolean clickable = true;
    
	/** message associated with this item */
	private String message = null;
	
	/** whether or not this item should display based on security */
	private boolean securityAccess = true;

	/** parent of this item, if exists. */
	private NavigationItem parent = null;

	/** collection of NavigationItems that are children of this item. */
	private List<NavigationItem> children = null;

	/** functional identifier used for security. */
	private String functionalIdentifier;

	/** business event type used for security. */
	private String businessEventType;
	
	/** product code used for security. */
	private String productCode;

	/** optional event condition handler */
	private EventConditionHandler eventConditionHandler = null;

	/**
	 * Creates a new empty navigation item.
	 */
	public NavigationItem() {
	}

	/**
	 * Returns the Active property.
	 * 
	 * @return the Active property.
	 * @see #setActive
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * Sets the Active property.
	 * 
	 * @param active the new value for the Active property.
	 * @see #isActive
	 */
	public void setActive(boolean active) {
		this.active = active;
	}

	/**
	 * Returns the Enabled property.
	 * 
	 * @return the Enabled property.
	 * @see #setEnabled
	 */
	public boolean isEnabled() {
		return enabled;
	}

	/**
	 * Sets the Enabled property.
	 * 
	 * @param enabled the new value for the Enabled property.
	 * @see #isEnabled
	 */
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	/**
     * Sets the Clickable property.
     * 
     * @param enabled the new value for the Clickable property.
     * @see #isClickable
     */
	public void setClickable(boolean clickable) {
	    this.clickable = clickable;
	}
	
	/**
     * Returns the Clickable property.
     * 
     * @return the Clickable property.
     * @see #setClickable
     */
    public boolean isClickable() {
        return clickable;
    }
    
	/**
	 * Returns the Message property.
	 * 
	 * @return the Message property.
	 * @see #setMessage
	 */
	public String getMessage() {
		return message;
	}
	
	/**
	 * Sets the Message property.
	 * 
	 * @param message the new value for the Message property.
	 * @see #getMessage
	 */
	public void setMessage(String message) {
		this.message = message;
	}
	
	/**
	 * Returns the SecurityAccess property.
	 * 
	 * @return true if user has sufficient permissions for this item.
	 * @see #setSecurityAccess
	 */
	public boolean hasSecurityAccess() {
		return securityAccess;
	}

	/**
	 * Sets the SecurityAccess property.
	 * 
	 * @param securityAccess the new value for the SecurityAccess property.
	 * @see #isEnabled
	 */
	public void setSecurityAccess(boolean securityAccess) {
		this.securityAccess = securityAccess;
	}
	
	/**
	 * Returns the Id property.
	 * 
	 * @return the Id property.
	 * @see #setId
	 */
	public String getId() {
		return id;
	}

	/**
	 * Sets the Id property.
	 * 
	 * @param id the new value for the Id property.
	 * @see #getId
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * Returns the Label property.
	 * 
	 * @return the Label property.
	 * @see #setLabel
	 */
	public String getLabel() {
		return label;
	}

	/**
	 * Sets the Label property.
	 * 
	 * @param label the new value for the Label property.
	 * @see #getLabel
	 */
	public void setLabel(String label) {
		this.label = label;
	}

	/**
	 * Returns the Url property. 
	 * 
	 * @return the Url property.
	 * @see #setUrl
	 */
	public String getUrl() {
		return url;
	}
	
	/**
	 * Sets the FromOutcome property.
	 * 
	 * @param fromOutcome the new value for the FromOutcome property.
	 * @see #getFromOutcome
	 */
	public void setFromOutcome(String fromOutcome) {
		this.fromOutcome = fromOutcome;
	}

	/**
	 * Returns the FromOutcome property. 
	 * 
	 * @return the FromOutcome property.
	 * @see #setFromOutcome
	 */
	public String getFromOutcome() {
		return fromOutcome;
	}
	
	/**
	 * Sets the Url property.
	 * 
	 * @param url the new value for the Url property.
	 * @see #getUrl
	 */
	public void setUrl(String url) {
		this.url = url;
	}

	/**
	 * Returns the Parent property.
	 * 
	 * @return the Parent property.
	 * @see #setParent
	 */
	public NavigationItem getParent() {
		return parent;
	}

	/**
	 * Sets the Parent property.
	 * 
	 * @param parent the new value for the Parent property.
	 * @see #getParent
	 */
	public void setParent(NavigationItem parent) {
		this.parent = parent;
	}

	/**
	 * Does this item have a parent?
	 * 
	 * @return true if this item has a parent.
	 */
	public boolean hasParent() {
		return parent != null;
	}

    /**
     * Sets the Visible property.
     * 
     * @param parent the new value for the Visible property.
     * @see #isVisible
     */
    public void setVisible(boolean visible) {
        this.visible = visible;
    }
    
	/**
	 * Is this item visible?
	 * 
	 * @return true if this item is visible.
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * Adds a child item to this item.
	 * 
	 * @param item The item to append to the child list.
	 */
	public void addChild(NavigationItem item) {
		if (children == null)
			children = new ArrayList<NavigationItem>();
		item.setParent(this);
		children.add(item);
	}

	/**
	 * Returns the list of children.
	 * 
	 * @return the list of children items.
	 */
	public List<NavigationItem> getChildren() {
		return children;
	}

	/**
	 * Returns the first child.
	 * 
	 * @return the first child.
	 */
	public NavigationItem getFirstChild() {
		if (!hasChildren())
			return null;

		return children.get(0);
	}
	
	/**
	 * Determine which child item is enabled and has sufficient security
	 * permissions.
	 */
	public NavigationItem getFirstActiveChild() {
		if (!hasChildren())
			return null;
		
		for (Iterator<NavigationItem> iter = children.iterator(); iter.hasNext();) {
			NavigationItem item = iter.next();
			if (item.hasSecurityAccess() && item.isEnabled())
				return item;			
		}
		
		return null;
	}

	/**
	 * Sets the list of children. Overwrites any already set.
	 * 
	 * @param children The list of children.
	 */
	public void setChildren(List<NavigationItem> children) {
		this.children = children;

		// set each child's parent
		Iterator<NavigationItem> childrenItt = children.iterator();
		while (childrenItt.hasNext()) {
			NavigationItem item = childrenItt.next();
			item.setParent(this);
		}
	}

	/**
	 * Returns true if there are children.
	 * 
	 * @return true if there are children.
	 */
	public boolean hasChildren() {
		return (children != null && children.size() > 0);
	}

	/**
	 * Returns true if there are any active children.
	 * 
	 * @return true if there are any active children.
	 */
	public boolean hasActiveChildren() {
		return getFirstActiveChild() != null;
	}
	
	public String toString() {
		StringBuffer buf = new StringBuffer();
		buf.append("id: '");
		buf.append(id);
		buf.append("' label: '");
		buf.append(label);
		buf.append("' url: '");
		buf.append(url);
		buf.append("'");
		return buf.toString();
	}

	/**
	 * Returns the business event type (inquiry, update, change, etc.).
	 * 
	 * @return the businessEventType
	 */
	public String getBusinessEventType() {
		return businessEventType;
	}

	/**
	 * Sets the business event type (inquiry, update, change, etc.).
	 * 
	 * @param businessEventType the businessEventType to set
	 */
	public void setBusinessEventType(String businessEventType) {
		this.businessEventType = businessEventType;
	}

	/**
	 * Returns the functional identifier for this navigation item.
	 * 
	 * @return the functionalIdentifier
	 */
	public String getFunctionalIdentifier() {
		return functionalIdentifier;
	}

	/**
	 * Sets the functional identifier for this navigation item.
	 * 
	 * @param functionalIdentifier the functionalIdentifier to set
	 */
	public void setFunctionalIdentifier(String functionalIdentifier) {
		this.functionalIdentifier = functionalIdentifier;
	}
	
    /**
     * Returns the product code for this navigation item.
     * 
     * @return the productCode
     */
    public String getProductCode()
    {
        return productCode;
    }
    
    /**
     * Sets the product code for this navigation item.
     * 
     * @param productCode the functionalIdentifier to set
     */
    public void setProductCode(String productCode)
    {
        this.productCode = productCode;
    }
    
	/**
	 * Returns the event condition handler for this navigation item.
	 * 
	 * @return the eventConditionHandler
	 */
	public EventConditionHandler getEventConditionHandler() {
		return eventConditionHandler;
	}

	/**
	 * Sets the event condition handler for this navigation item.
	 * 
	 * @param eventConditionHandler the eventConditionHandler to set
	 */
	public void setEventConditionHandler(EventConditionHandler eventConditionHandler) {
		this.eventConditionHandler = eventConditionHandler;
	}
}