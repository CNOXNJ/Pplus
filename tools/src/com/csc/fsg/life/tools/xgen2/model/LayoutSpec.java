package com.csc.fsg.life.tools.xgen2.model;

public class LayoutSpec extends AbstractCodeSpec
{
	private int numColumns;
	private boolean isEqualColumnWidth;

	public LayoutSpec(String name, int numColumns, boolean isEqualColumnWidth)
	{
		setName(name);
		this.numColumns = numColumns;
		this.isEqualColumnWidth = isEqualColumnWidth;
	}

	public void dumpAttributes(int debugLevel)
	{
		System.out.println("Layout: " + getName());
	}

	public int getNumColumns()
	{
		return numColumns;
	}

	public boolean isEqualColumnWidth()
	{
		return isEqualColumnWidth;
	}
}