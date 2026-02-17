package com.csc.fsg.life.avm.arch.bo;

public class PromoteAvalfldModelImpl
	extends AvalfldModelImpl
	implements PromoteAvalfldModel
{
	private String pageId;
	private String fieldName;

	/**
	 * Constructor.
	 */
	public PromoteAvalfldModelImpl()
	{
		super();
	}

	/**
	 * @return String The value of fieldName.
	 */
	public String getFieldName()
	{
		return fieldName;
	}

	/**
	 * @param fieldName
	 *            The fieldName to set.
	 */
	public void setFieldName(String fieldName)
	{
		this.fieldName = fieldName;
	}

	/**
	 * @return String The pageId.
	 */
	public String getPageId()
	{
		return pageId;
	}

	/**
	 * @param pageId
	 *            The pageId to set
	 */
	public void setPageId(String pageId)
	{
		this.pageId = pageId;
	}
}
