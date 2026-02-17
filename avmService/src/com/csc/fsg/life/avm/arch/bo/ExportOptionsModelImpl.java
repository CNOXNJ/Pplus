package com.csc.fsg.life.avm.arch.bo;

import java.util.*;


public class ExportOptionsModelImpl
	implements ExportOptionsModel
{
	private String applId;
	private String applKey;
	private String fromEnvKey;
	private String fromEnvId;
	private String toEnvKey;
	private String exportOption;
	private String exportDesc;
	private Date exportChgDate;
	private String exportProject;
	private String exportType;

	/**
	 * @return the applId
	 */
	public String getApplId()
	{
		return applId;
	}

	/**
	 * @param applId
	 *            the applId to set
	 */
	public void setApplId(String applId)
	{
		this.applId = applId;
	}

	/**
	 * @return the applKey
	 */
	public String getApplKey()
	{
		return applKey;
	}

	/**
	 * @param applKey
	 *            the applKey to set
	 */
	public void setApplKey(String applKey)
	{
		this.applKey = applKey;
	}

	/**
	 * @return the exportChgDate
	 */
	public Date getExportChgDate()
	{
		return exportChgDate;
	}

	/**
	 * @param exportChgDate
	 *            the exportChgDate to set
	 */
	public void setExportChgDate(Date exportChgDate)
	{
		this.exportChgDate = exportChgDate;
	}

	/**
	 * @return the exportDesc
	 */
	public String getExportDesc()
	{
		return exportDesc;
	}

	/**
	 * @param exportDesc
	 *            the exportDesc to set
	 */
	public void setExportDesc(String exportDesc)
	{
		this.exportDesc = exportDesc;
	}

	/**
	 * @return the exportOption
	 */
	public String getExportOption()
	{
		return exportOption;
	}

	/**
	 * @param exportOption
	 *            the exportOption to set
	 */
	public void setExportOption(String exportOption)
	{
		this.exportOption = exportOption;
	}

	/**
	 * @return the exportProject
	 */
	public String getExportProject()
	{
		return exportProject;
	}

	/**
	 * @param exportProject
	 *            the exportProject to set
	 */
	public void setExportProject(String exportProject)
	{
		this.exportProject = exportProject;
	}

	/**
	 * @return the exportType
	 */
	public String getExportType()
	{
		return exportType;
	}

	/**
	 * @param exportType
	 *            the exportType to set
	 */
	public void setExportType(String exportType)
	{
		this.exportType = exportType;
	}

	/**
	 * @return the fromEnvId
	 */
	public String getFromEnvId()
	{
		return fromEnvId;
	}

	/**
	 * @param fromEnvId
	 *            the fromEnvId to set
	 */
	public void setFromEnvId(String fromEnvId)
	{
		this.fromEnvId = fromEnvId;
	}

	/**
	 * @return the fromEnvKey
	 */
	public String getFromEnvKey()
	{
		return fromEnvKey;
	}

	/**
	 * @param fromEnvKey
	 *            the fromEnvKey to set
	 */
	public void setFromEnvKey(String fromEnvKey)
	{
		this.fromEnvKey = fromEnvKey;
	}

	/**
	 * @return the toEnvKey
	 */
	public String getToEnvKey()
	{
		return toEnvKey;
	}

	/**
	 * @param toEnvKey
	 *            the toEnvKey to set
	 */
	public void setToEnvKey(String toEnvKey)
	{
		this.toEnvKey = toEnvKey;
	}
}
