package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;

/* Modifications: ENH907 */

abstract public class RerenderElementHolderSpec
	extends AbstractCodeSpec
{
	private List<RerenderElementSpec> rerenderElements = new ArrayList<RerenderElementSpec>();

	/**
	 * Constructor.
	 */
	public RerenderElementHolderSpec()
	{
		super();
	}

	/**
	 * Add <em>mainform</em> to the list of elements to rerender.
	 */
	public void addRerenderMainform()
	{
		rerenderElements.add(new RerenderElementSpec("mainform"));
	}

	/**
	 * Add <em>errorMessages</em> to the list of elements to rerender.
	 */
	public void addRerenderMessages()
	{
		rerenderElements.add(new RerenderElementSpec("errorMessages"));
	}

	/**
	 * Add <em>rerenderElement</em> to the list of &lt;rerender.element&gt; tag
	 * specifications.
	 */
	public void addRerenderElement(RerenderElementSpec rerenderElement)
	{
		rerenderElements.add(rerenderElement);
	}

	/**
	 * @return The list of specs of the element &lt;rerender.element&gt;.
	 */
	public List<RerenderElementSpec> getRerenderElements()
	{
		return rerenderElements;
	}

	/**
	 * @return A string containing names of all &lt;rerender.element&rt; tags,
	 *         separated by the ',' character.
	 */
	public String getRerender()
	{
		if (rerenderElements.isEmpty())
			return null;

		StringBuffer buf = new StringBuffer();
		for (RerenderElementSpec rerenderElement : rerenderElements)
		{
			if (buf.length() > 0)
				buf.append(',');
			buf.append(rerenderElement.getSimpleId());
		}

		return buf.toString();
	}

	/**
	 * Display value of all attributes for debugging purposes.
	 */
	@Override
	void dumpAttributes(int debugLevel)
	{
		System.out.print("    rerender = " + getRerender());
	}
}
