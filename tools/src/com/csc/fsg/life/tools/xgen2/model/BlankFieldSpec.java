package com.csc.fsg.life.tools.xgen2.model;


/**
 **/
public class BlankFieldSpec extends LayoutFieldSpec
{

	/**
	 **/
	public BlankFieldSpec()
	{
		super("");
	}


	public void dumpAttributes(int debugLevel)
	{
		super.dumpAttributes(debugLevel);
		System.out.println("");
	}

}
