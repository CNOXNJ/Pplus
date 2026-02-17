package com.csc.fsg.life.webapp.pplus.session;

import java.io.*;

import com.csc.fsg.life.pplus.context.*;
import com.csc.fsg.life.webapp.session.NavigationHistoryEvent;

/**
 * This class provides a representation of an application navigation event,
 * stored in the Navigation History facility.
 */
class PPlusNavigationHistoryEvent extends NavigationHistoryEvent
	implements Serializable
{
	private static final long serialVersionUID = 8234232034682361239L;

	private NavigationContextImage contextImage = null;
	//private String pageUrl = null;
	private boolean isNavigationToPendingEventsSupported = false;
	private boolean isNavigationToErrorEventsSupported = false;

	/**
	 * Constructor.
	 */
	PPlusNavigationHistoryEvent(PPlusUserContext userContext, String pageUrl, boolean isNavigationToPendingEventsSupported, boolean isNavigationToErrorEventsSupported)
	{
		super(pageUrl);
		
		if (userContext == null || pageUrl == null)
			throw (new IllegalArgumentException());

		contextImage = new NavigationContextImage(userContext);
		this.pageUrl = pageUrl.trim();
		this.isNavigationToPendingEventsSupported = isNavigationToPendingEventsSupported;
		this.isNavigationToErrorEventsSupported = isNavigationToErrorEventsSupported;
	}
	
	/**
	 * @return Current value of the property <em>pageUrl</em>.
	 
	public String getPageUrl()
	{
		return pageUrl;
	}*/

	/**
	 * @return A flag indicating whether the page associated with the user
	 *         context corresponding to this history event should be displayed
	 *         in browser's top frame, i.e. with no quick tabs.
	 */
	boolean isRenderedInTopFrame()
	{
		return contextImage.isRenderedInTopFrame();
	}

	/**
	 * @return Current value of the property
	 *         <em>isNavigationToPendingEventsSupported</em>.
	 */
	public boolean isNavigationToPendingEventsSupported()
	{
		return isNavigationToPendingEventsSupported;
	}

	/**
	 * @return Current value of the property
	 *         <em>isNavigationToErrorEventsSupported</em>.
	 */
	public boolean isNavigationToErrorEventsSupported()
	{
		return isNavigationToErrorEventsSupported;
	}

	/**
	 * Use values stored in the associated instance of Context Image to restore
	 * the given <em>userContext</em> to the state equivalent to that at the
	 * time the Context Image was captured.
	 * 
	 * @return The restored value of <em>mode</em>.
	 */
	int restoreContext(PPlusUserContext userContext)
	{
		return contextImage.restoreContext(userContext);
	}

	/**
	 * @return A flag indicating whether the given <em>object</em> is to be
	 *         considered equal to <em>this</em>.
	 
	@Override
	public boolean equals(Object object)
	{
		if (object == this)
			return true;

		if (object == null || !(object instanceof PPlusNavigationHistoryEvent))
			return false;

		PPlusNavigationHistoryEvent that = (PPlusNavigationHistoryEvent) object;
		return (pageUrl.equals(that.pageUrl));
	}*/

	/**
	 * Override of <code>hashCode()</code> is provided, because of custom
	 * implementation of <code>equals()</code>.
	 
	@Override
	public int hashCode()
	{
		int hash = 1;
		hash = hash * 31 + pageUrl.hashCode();
		return hash;
	}*/
}
