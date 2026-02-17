package com.csc.fsg.life.webapp.wizard;

import java.io.Serializable;

/* Modifications: ENH860, ENHT0085, ENH855 */

/**
 * Represents a single page in a wizard's navigation tree.
 */
public class WizardPage implements Serializable
{
	/** id of the page. */
	private String id;

	/**
	 * Represents occurrence of a page for the given id. Combination of id and
	 * occurrenceNbr is unique. OccurrenceNbr value of 0 indicates that multiple
	 * occurrences are not supported for this page.
	 */
	private int occurrenceNbr = 0;

	/** level of the page in the navigation tree. */
	private int level = 0;

	/** the label to display in the navigation tree. */
	private String label;

	/** the action to take when this item is invoked. */
	private String action;

	/** whether or not this item should be displayed. */
	private boolean active = true;

	/**
	 * Indicates whether or not this item should be displayed, when considering
	 * page hierarchy-related dependencies. <br>
	 * This property is intended to be used to determine which pages are to be
	 * displayed, when taking into account not only value of individual pages'
	 * <em>active</em> attribute, but also other considerations, such as
	 * whether this page's parents are visible.
	 */
	private boolean rendered = true;

	/** whether or not this item can be invoked. */
	private boolean disabled = false;

	/** whether or not this item has been logically deleted. */
	private boolean isLogicallyDeleted = false;

	/**
	 * Constructs a WizardPage object.
	 * 
	 * @param id
	 *        The page ID.
	 * @param label
	 *        The page display label.
	 * @param action
	 *        The action to take when the page item is selected.
	 * @param active
	 *        A flag indicating true if this page is the active one.
	 * @param disabled
	 *        a boolean -- true if this page is disabled.
	 */
	WizardPage(String id, String label, String action, boolean active, boolean disabled)
	{
		this.id = id;
		this.occurrenceNbr = 0;
		this.level = 0;
		this.label = label;
		this.action = action;
		this.active = active;
		this.disabled = disabled;
	}

	/**
	 * Constructs a WizardPage object.
	 * 
	 * @param id
	 *        The page ID.
	 * @param occurrenceNbr
	 *        The occurrence of the page for the given page ID.
	 * @param level
	 *        The level of the page in the navigation tree.
	 * @param label
	 *        The page display label.
	 * @param action
	 *        The action to take when the page item is selected.
	 * @param active
	 *        A flag indicating true if this page is the active one.
	 * @param disabled
	 *        a boolean -- true if this page is disabled.
	 */
	WizardPage(String id, int occurrenceNbr, int level, String label, String action, boolean active, boolean disabled)
	{
		this(id, label, action, active, disabled);
		this.level = level;
		if (isValidOccurrenceNbr(occurrenceNbr))
			this.occurrenceNbr = occurrenceNbr;
	}

	/**
	 * Copy constructor.
	 * 
	 * @param page
	 *        The page, whose contents are copied to the new page.
	 */
	WizardPage(WizardPage page)
	{
		this.id = page.id;
		this.occurrenceNbr = page.occurrenceNbr;
		this.level = page.level;
		this.label = page.label;
		this.action = page.action;
		this.active = page.active;
		this.disabled = page.disabled;
	}

	/**
	 * Sets the occurrenceNbr property.
	 * 
	 * @param occurrenceNbr
	 *        the new value for the occurrenceNbr property.
	 */
	void setOccurrenceNbr(int occurrenceNbr)
	{
		this.occurrenceNbr = occurrenceNbr;
	}

	/**
	 * Returns the Id property.
	 * 
	 * @return the Id property.
	 * @see #setId
	 */
	public String getId()
	{
		return id;
	}

	/**
	 * Returns the occurrenceNbr property.
	 * 
	 * @return The occurrenceNbr property.
	 * @see #setOccurrenceNbr
	 */
	public int getOccurrenceNbr()
	{
		return occurrenceNbr;
	}

	/**
	 * Determine whether the given integer is a valid occurrenceNbr number.
	 * 
	 * @param occurrenceNbr
	 *        The value of occurrenceNbr to be validated.
	 * @return A flag indicating whether the given occurrenceNbr is valid.
	 */
	private boolean isValidOccurrenceNbr(int occurrenceNbr)
	{
		if (occurrenceNbr < 0)
			throw new InvalidWizardPageException("Value of Wizard Page id occurrence must be a non-negative integer.");

		return true;
	}

	/**
	 * @return A flag indicating whether multiple occurrences of this page are
	 *         allowed.
	 */
	public boolean areMultipleInstancesAllowed()
	{
		return (occurrenceNbr > 0);
	}

	/**
	 * Returns the Level property.
	 * 
	 * @return the Level property.
	 * @see #setLevel
	 */
	public int getLevel()
	{
		return level;
	}

	/**
	 * Sets the Level property.
	 * 
	 * @param level
	 *        the new value for the Level property.
	 * @see #getLevel
	 */
	void setLevel(int level)
	{
		this.level = level;
	}

	/**
	 * Returns the Action property.
	 * 
	 * @return the Action property.
	 * @see #setAction
	 */
	public String getAction()
	{
		return action;
	}

	/**
	 * Sets the Action property.
	 * 
	 * @param action
	 *        the new value for the Action property.
	 * @see #getAction
	 */
	void setAction(String action)
	{
		this.action = action;
	}

	/**
	 * Returns the Active property.
	 * 
	 * @return the Active property.
	 * @see #setActive
	 */
	public boolean isActive()
	{
		return active;
	}

	/**
	 * Sets the Active property.
	 * 
	 * @param active
	 *        the new value for the Active property.
	 * @see #isActive
	 */
	public void setActive(boolean active)
	{
		// Can't change the active attribute of a logically deleted page.
		if (!isLogicallyDeleted)
			this.active = active;
	}

	/**
	 * Returns the rendered property.
	 * 
	 * @return the rendered property.
	 * @see #setRendered
	 */
	boolean isRendered()
	{
		return rendered;
	}

	/**
	 * Sets the rendered property.
	 * 
	 * @param rendered
	 *        the new value for the rendered property.
	 * @see #isRendered
	 */
	void setRendered(boolean rendered)
	{
		this.rendered = rendered;
	}

	/**
	 * Returns the Disabled property.
	 * 
	 * @return the Disabled property.
	 * @see #setDisabled
	 */
	public boolean isDisabled()
	{
		return disabled;
	}

	/**
	 * Sets the Disabled property.
	 * 
	 * @param disabled
	 *        the new value for the Disabled property.
	 * @see #isDisabled
	 */
	void setDisabled(boolean disabled)
	{
		this.disabled = disabled;
	}

	/**
	 * Returns the logicallyDeleted property.
	 * 
	 * @return the logicallyDeleted property.
	 * @see #setLogicallyDeleted
	 */
	public boolean isLogicallyDeleted()
	{
		return isLogicallyDeleted;
	}

	/**
	 * Sets the logicallyDeleted property.
	 * 
	 * @param logicallyDeleted
	 *        the new value for the logicallyDeleted property.
	 * @see #isLogicallyDeleted
	 */
	void setLogicallyDeleted(boolean isLogicallyDeleted)
	{
		this.isLogicallyDeleted = isLogicallyDeleted;

		// Page, which has been logically can't be active.
		if (isLogicallyDeleted)
			active = false;
	}

	/**
	 * Returns the Label property.
	 * 
	 * @return the Label property.
	 * @see #setLabel
	 */
	public String getLabel()
	{
		if (areMultipleInstancesAllowed())
			return label + " " + getOccurrenceNbr();
		else
			return label;
	}

	/**
	 * Sets the Label property.
	 * 
	 * @param label
	 *        the new value for the Label property.
	 * @see #getLabel
	 */
	void setLabel(String label)
	{
		this.label = label;
	}
}
