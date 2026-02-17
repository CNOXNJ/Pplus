package com.csc.fsg.life.webapp.session;

import java.util.ArrayList;
import java.util.EmptyStackException;

/**
 * A utility class used to keep track of page navigation history.
 */
public class NavigationHistoryStack
	extends ArrayList<NavigationHistoryEvent>
{
	private static final long serialVersionUID = -872734069345881223L;

	private int maxSize = 0;

	/**
	 * Constructor.
	 */
	public NavigationHistoryStack(int maxSize)
	{
		if (maxSize >= 0)
			this.maxSize = maxSize;
		else
			this.maxSize = 0;
	}

	/**
	 * Push the supplied <em>event</em> onto the stack.
	 * <p>
	 * This method will always ignore any <em>event</em>, which is equal to the
	 * most recently recorded one.
	 * 
	 * @param event
	 *        The history event to push onto the stack.
	 */
	public void push(NavigationHistoryEvent event)
	{
		push(event, true);
	}

	/**
	 * Push the supplied <em>event</em> onto the stack.
	 * 
	 * @param event
	 *        The history event to push onto the stack.
	 * 
	 * @param isDistinctRequired
	 *        A flag indicating whether to ignore the <em>event</em>, which is
	 *        equal to the most recently recorded one.
	 */
	public void push(NavigationHistoryEvent event, boolean isDistinctRequired)
	{
		if (event == null)
			throw new IllegalArgumentException();

		if (isDistinctRequired && !isDistinctEvent(event))
			return;

		add(event);
		if (size() > maxSize)
			remove(0);
	}

	/**
	 * Pop the top element, and return it to the caller.
	 * 
	 * @return The popped element.
	 * @exception EmptyStackException
	 */
	public NavigationHistoryEvent pop()
		throws EmptyStackException
	{
		int n = size();
		if (n <= 0)
			throw new EmptyStackException();
		else
			return remove(n - 1);
	}

	/**
	 * Returns the topmost element off this stack, without popping it.
	 * 
	 * @return The top element.
	 * @exception EmptyStackException
	 */
	public NavigationHistoryEvent peek()
		throws EmptyStackException
	{
		int n = size();
		if (n <= 0)
			throw new EmptyStackException();
		else
			return get(n - 1);
	}

	/**
	 * Returns the second topmost element off this stack, without popping it.
	 * 
	 * @return The top element.
	 * @exception EmptyStackException
	 */
	public NavigationHistoryEvent peekPrevious()
		throws EmptyStackException
	{
		int n = size();
		if (n <= 1)
			throw new EmptyStackException();
		else
			return get(n - 2);
	}

	/**
	 * @return A flag indicating whether the given <em>event</em> is different
	 *         from the one most recently recorded in history.
	 */
	private boolean isDistinctEvent(NavigationHistoryEvent event)
	{
		if (event == null)
			throw new IllegalArgumentException();

		return isEmpty() || !peek().equals(event);
	}
}
