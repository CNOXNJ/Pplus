package com.csc.fsg.life.avm.arch.bo;

public class FieldPageIndexModelImpl
	extends AvpfldModelImpl
	implements FieldPageIndexModel
{
	private String applKey;
	private String envrnmntId;
	private String pageId;
	private String pageDesc;

	/**
	 * Constructor.
	 */
	public FieldPageIndexModelImpl()
	{
		super();
	}

	/**
	 * Sets a new value to the applKey property.
	 * 
	 * @param value
	 *            New value for applKey property.
	 */
	public void setApplKey(String value)
	{
		applKey = value;
	}

	/**
	 * Returns the current value of the applKey property.
	 * 
	 * @return String The value of the applKey property.
	 */
	public String getApplKey()
	{
		return applKey;
	}
	
	/**
	 * Sets a new value to the envrnmntId property.
	 * 
	 * @param value
	 *            New value for envrnmntId property.
	 */
	public void setEnvrnmntId(String value)
	{
		envrnmntId = value;
	}

	/**
	 * Returns the current value of the envrnmntId property.
	 * 
	 * @return String The value of the envrnmntId property.
	 */
	public String getEnvrnmntId()
	{
		return envrnmntId;
	}
	
	/**
	 * Sets a new value to the pageId property.
	 * 
	 * @param value
	 *            New value for pageId property.
	 */
	public void setPageId(String value)
	{
		pageId = value;
	}

	/**
	 * Returns the current value of the pageId property.
	 * 
	 * @return String The value of the pageId property.
	 */
	public String getPageId()
	{
		return pageId;
	}

	/**
	 * Sets a new value to the pageDesc property.
	 * 
	 * @param value
	 *            New value for pageDesc property.
	 */
	public void setPageDesc(String value)
	{
		pageDesc = value;
	}

	/**
	 * Returns the current value of the pageDesc property.
	 * 
	 * @return String The value of the pageDesc property.
	 */
	public String getPageDesc()
	{
		return pageDesc;
	}
}
