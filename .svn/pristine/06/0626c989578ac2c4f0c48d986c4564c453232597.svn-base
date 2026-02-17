package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

/* Modifications: ENH907 */

/**
 * This class represents an instance of the tag <em>ajax.features</em>.
 */
public class AjaxFeaturesSpec
{
	// List of specifications for the element <poll>.
	private List<PollSpec> polls = new ArrayList<PollSpec>();

	// List of specifications for the element <js.function>.
	private List<JsFunctionSpec> jsFunctions = new ArrayList<JsFunctionSpec>();

	/**
	 * Constructor
	 */
	public AjaxFeaturesSpec()
	{
	}

	/**
	 * Add a specification for a <poll> element to this page.
	 */
	public void addPoll(PollSpec spec)
	{
		polls.add(spec);
	}

	/**
	 * @return A list of all specifications for all <poll> elements in this
	 *         page.
	 */
	public List<PollSpec> getPolls()
	{
		return polls;
	}

	/**
	 * @return A flag indicating whether the current page has any &lt;poll&gt;
	 *         elements defined.
	 */
	public boolean hasPolls()
	{
		return polls != null && !polls.isEmpty();
	}

	/**
	 * Add a specification for a <js.function> element to this page.
	 */
	public void addJsFunction(JsFunctionSpec jsFunction)
	{
		jsFunctions.add(jsFunction);
	}

	/**
	 * @return A list of all specifications for all <js.function> elements in
	 *         this page.
	 */
	public List<JsFunctionSpec> getJsFunctions()
	{
		return jsFunctions;
	}

	/**
	 * @return A flag indicating whether the current page has any &lt;poll&gt;
	 *         elements defined.
	 */
	public boolean hasJsFunctions()
	{
		return jsFunctions != null && !jsFunctions.isEmpty();
	}
}
