package com.csc.fsg.life.webapp.session;

import java.io.Serializable;
import java.util.EmptyStackException;

/**
 * A facility used to keep track of navigation expressed as an ordered sequence
 * of <code>NavigationHistoryEvent</code>, stored in an instance of
 * <code>NavigationHistoryStack</code>.<br>
 * Any project-specific navigation history information must be stored in a
 * subclass specific to that project.
 */
public class NavigationHistory
	implements Serializable
{
	private static final long serialVersionUID = 7752837462387562903L;

	protected int maxHistoryLength = 0;
	protected NavigationHistoryStack history = null;

	/**
	 * @param maxHistoryLength
	 *        New value of the property <em>maxHistoryLength</em>.
	 */
	public void setMaxHistoryLength(int maxHistoryLength)
	{
		this.maxHistoryLength = maxHistoryLength;
		if (history == null && maxHistoryLength > 0)
			history = new NavigationHistoryStack(maxHistoryLength);
	}

	/**
	 * @return Current value of the property <em>maxHistoryLength</em>.
	 */
	protected int getMaxHistoryLength()
	{
		return maxHistoryLength;
	}

	/**
	 * Push <code>event</code> onto the history stack.
	 */
	protected void pushEvent(NavigationHistoryEvent event)
	{
		history.push(event);
	}

	/**
	 * Remove the topmost history event from the stack, and return it to the
	 * caller.
	 * 
	 * @return The topmost history event, which has just been removed from the
	 *         stack.
	 */
	protected NavigationHistoryEvent popEvent()
		throws EmptyStackException
	{
		return history.pop();
	}

	/**
	 * @return The topmost history event; the event will remain on the history
	 *         stack.
	 */
	protected NavigationHistoryEvent peekEvent()
		throws EmptyStackException
	{
		return history.peek();
	}

	/**
	 * @return The second topmost history event; the event will remain on the
	 *         history stack.
	 */
	protected NavigationHistoryEvent peekPreviousEvent()
		throws EmptyStackException
	{
		return history.peekPrevious();
	}

	/**
	 * @return A flag indicating whether the history stack is empty.
	 */
	protected boolean isHistoryEmpty()
	{
		return history == null || history.isEmpty();
	}
}