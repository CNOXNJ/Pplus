package com.csc.fsg.life.webapp.pplus.hierarchy;

import java.util.*;

/**
 * A utility class used to keep track of hierarchy changes in the Hierarchy
 * Management page.
 */
class HierarchyChangeStack
	extends ArrayList<HierarchyChange>
{
	private static final long serialVersionUID = 2175834929934423540L;

	/**
	 * Push the supplied <em>change</em> onto the stack.
	 * 
	 * @param change
	 *        The instance of HierarchyChange to push on the stack.
	 */
	void push(HierarchyChange change)
	{
		add(change);
	}

	/**
	 * Pop the top instance of HierarchyChange, and return it to the caller.
	 * 
	 * @return The popped instance of HierarchyChange.
	 * @exception EmptyStackException
	 */
	HierarchyChange pop()
		throws EmptyStackException
	{
		int n = size();

		if (n <= 0)
			throw new EmptyStackException();
		else
			return remove(n - 1);
	}

	/**
	 * Returns the top instance of HierarchyChange off this stack, without
	 * popping it.
	 * 
	 * @return The top instance of HierarchyChange.
	 * @exception EmptyStackException
	 */
	HierarchyChange peek()
		throws EmptyStackException
	{
		int n = size();
		if (n <= 0)
			throw new EmptyStackException();
		else
			return get(n - 1);
	}
}
