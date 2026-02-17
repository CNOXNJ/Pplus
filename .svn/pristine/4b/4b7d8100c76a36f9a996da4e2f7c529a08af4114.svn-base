package com.csc.fsg.life.webapp.session;

import java.io.Serializable;

/**
 * The base class used to provide a representation of an application navigation
 * event, stored in the Navigation History facility.<br>
 * Only generic attributes are stored in this class. Any project-specific
 * information must be stored in a subclass specific to that project.
 */
public class NavigationHistoryEvent
	implements Serializable
{
	private static final long serialVersionUID = 2347387345312600948L;

	protected String pageUrl = null;

	/**
	 * Constructor.
	 */
	protected NavigationHistoryEvent(String pageUrl)
	{
		this.pageUrl = pageUrl.trim();
	}

	/**
	 * @return Current value of the property <em>pageUrl</em>.
	 */
	public String getPageUrl()
	{
		return pageUrl;
	}

	/**
	 * @return A flag indicating whether the given <em>object</em> is to be
	 *         considered equal to <em>this</em>.
	 */
	@Override
	public boolean equals(Object object)
	{
		if (object == this)
			return true;

		if (object == null || !(object instanceof NavigationHistoryEvent))
			return false;

		NavigationHistoryEvent that = (NavigationHistoryEvent) object;
		return (pageUrl.equals(that.pageUrl));
	}

	/**
	 * Override of <code>hashCode()</code> is provided, because of custom
	 * implementation of <code>equals()</code>.
	 */
	@Override
	public int hashCode()
	{
		return super.hashCode() * 31 + pageUrl.hashCode();
	}
}
