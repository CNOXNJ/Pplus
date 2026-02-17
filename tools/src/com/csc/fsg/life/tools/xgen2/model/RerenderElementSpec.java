package com.csc.fsg.life.tools.xgen2.model;

/* Modifications: ENH907 */

public class RerenderElementSpec
	extends AbstractCodeSpec
{
	/**
	 * Constructor.
	 */
	public RerenderElementSpec(String name)
	{
		setName(name);
	}

	/**
	 * Display value of all attributes for debugging purposes.
	 */
	@Override
	void dumpAttributes(int debugLevel)
	{
		System.out.print("  rerender.element " + getName());
	}
}
