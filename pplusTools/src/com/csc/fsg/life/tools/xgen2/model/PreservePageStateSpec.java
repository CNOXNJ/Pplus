package com.csc.fsg.life.tools.xgen2.model;

public class PreservePageStateSpec
	extends AbstractCodeSpec
{
	private String page = null;

	/**
	 * Prints out all attributes to console
	 */
	@Override
	public void dumpAttributes(int debugLevel)
	{
		System.out.println("  PreservePageState= " + page);
	}

	public String getPage()
	{
		return page;
	}

	public void setPage(String page)
	{
		this.page = page;
	}
}
