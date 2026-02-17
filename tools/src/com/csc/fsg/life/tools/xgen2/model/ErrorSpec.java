package com.csc.fsg.life.tools.xgen2.model;

/**
 *  This class represents a Error associated
 *	with a particular field
 *
 * @author     Geoffrey Longo
 * @created    September 7, 2001
 */
public class ErrorSpec extends AbstractCodeSpec
{
	// Instance Variables
	private String code = null;
	private String description = null;
	private String type = null;

    public static final String ERROR_Regular = "Regular";
    public static final String ERROR_JBO     = "JBO";
    public static final String ERROR_IE      = "IE";

	/**
	 *  Constructor for the OTAAllowableValue object
	 */
	public ErrorSpec()
	{
	}

	/**
	 *  Sets the Code attribute of the ErrorSpec object
	 *
	 * @param  code  The new Code value
	 */
	public void setCode(String code)
	{
		this.code = code;
	}

	/**
	 *  Sets the Description attribute of the ErrorSpec object
	 *
	 * @param  description  The new Description value
	 */
	public void setDescription(String description)
	{
		this.description = description;
	}

	/**
	 *  Gets the Code attribute of the ErrorSpec object
	 *
	 * @return    The Code value
	 */
	public String getCode()
	{
		return code;
	}

	public String getDescription()
	{
		return "No Error Message Generator!";
	}

	public String getType()
	{
		return type;
	}

	public void setType(String s)
	{
		this.type = s;
	}

	/**
	 *  Prints out all attributes to console
	 */
	public void dumpAttributes(int debugLevel)
	{
		System.out.println("  Error= " + getCode() + "    " + getDescription());
	}
}

