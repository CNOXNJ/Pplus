package com.csc.fsg.life.webapp.util;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.support.MutableSortDefinition;
import org.springframework.beans.support.PropertyComparator;

/**
 * Helper class for sorting a list of objects by a specified property.
 */
public class SortHelper implements Serializable {
	
	/** True to sort ascending, false for descending. */
	protected boolean ascending = false;

	/** Property in object to sort by. */
	protected String sort = "";
	
	/**
	 * Create an empty sort helper object.
	 */
    public SortHelper() {
        // default constructor
    }
    
	/**
	 * Create a sort helper on the specified property and diretion.
	 * @param sort The property on the object to sort by.
	 * @param ascending The sort direction.
	 */
    public SortHelper(String sort, boolean ascending) {
        this.sort = sort;
        this.ascending = ascending;
    }
    
	/**
	 * Returns the Sort property.  The property of the object to sort on.
	 * @return the Sort property.
	 * @see #setSort
	 */
	public String getSort() {
		return sort;
	}

	/**
	 * Sets the Sort property.
	 * @param sort the new value for the Sort property.
	 * @see #getSort
	 */
	public void setSort(String sort) {
		this.sort = sort;
	}
	
	/**
	 * Returns the Ascending property.
	 * @return the Ascending property.
	 * @see #setAscending
	 */
    public boolean isAscending()
    {
        return ascending;
    }

	/**
	 * Sets the Ascending property.
	 * @param ascending the new value for the Ascending property.
	 * @see #isAscending
	 */
    public void setAscending(boolean ascending)
    {
        this.ascending = ascending;
    }
    
	/**
	 * Do the sort on the specified list of objects.
	 * @param objects The list of objects.
	 */
    public void sort(List objects)
    {
    	PropertyComparator.sort(objects, new MutableSortDefinition(sort, true, ascending));
    }
}
