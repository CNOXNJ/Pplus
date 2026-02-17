package com.csc.fsg.life.tools.xgen2.model;

/**
 *  This class represents a single AllowableValue
 *
 * @author     Geoffrey Longo
 * @created    August 16, 2001
 */
public class AllowableValueSpec
{
	// Instance Variables
	private String core = null;
	private String display = null;
	private boolean isDefault = false;

	public AllowableValueSpec(String core, String display)
	{
		this.core = core;
		this.display = display;
	}

	public AllowableValueSpec(String core, String display, boolean isDefault)
	{
		this.core = core;
		this.display = display;
		this.isDefault = isDefault;
	}

	public AllowableValueSpec(AllowableValuesSpec parent)
	{
	}

	/**
	 *  Sets the Core attribute of the OTAAllowableValue object
	 *
	 * @param  core  The new Core value
	 */
	public void setCore(String core)
	{
		this.core = core.trim();
		if (this.core.length() == 0)
			this.core = " ";
	}

	/**
	 *  Sets the Display attribute of the OTAAllowableValue object
	 *
	 * @param  display  The new Display value
	 */
	public void setDisplay(String display)
	{
		this.display = display;
	}

	public void setIsDefault(boolean isDefault)
	{
		this.isDefault = isDefault;
	}

	/**
	 *  Gets the Core attribute of the OTAAllowableValue object
	 *
	 * @return    The Core value
	 */
	public String getCore()
	{
		return core;
	}

	/**
	 *  Gets the Display attribute of the OTAAllowableValue object
	 *
	 * @return    The Display value
	 */
	public String getDisplay()
	{
		return display;
	}
	
	public boolean isDefault()
	{
		return isDefault;
	}

	/**
	 *	Prints out all attributes to console
	 */
	public void dumpAttributes()
	{
		System.out.println("  Allowable Value = " + core + "  " + display);
	}
}

