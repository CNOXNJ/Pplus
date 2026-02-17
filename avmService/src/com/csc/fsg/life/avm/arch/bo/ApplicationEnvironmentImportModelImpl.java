package com.csc.fsg.life.avm.arch.bo;

import java.util.*;


public class ApplicationEnvironmentImportModelImpl
	implements ApplicationEnvironmentImportModel
{
	private String importLocation;
	private String importFileName;
	private String applicationKey;
	private String environmentKey;
	private String fromEnvironmentId;
	private String exportOption;
	private String exportDesc;
	private Date exportChgDate;
	private String exportProject;

	private List promoteAvalfldModelList = new ArrayList();

	/**
	 * @return String The importLocation
	 */
	public String getImportLocation()
	{
		return importLocation;
	}

	/**
	 * @param importLocation
	 *            The importLocation to set
	 */
	public void setImportLocation(String importLocation)
	{
		this.importLocation = importLocation;
	}

	/**
	 * @return String The importFileName
	 */
	public String getImportFileName()
	{
		return importFileName;
	}

	/**
	 * @param importFileName
	 *            The importFileName to set
	 */
	public void setImportFileName(String importFileName)
	{
		this.importFileName = importFileName;
	}

	/**
	 * @return String The applicationKey
	 */
	public String getApplicationKey()
	{
		return applicationKey;
	}

	/**
	 * @param applicationKey
	 *            The applicationKey to set
	 */
	public void setApplicationKey(String applicationKey)
	{
		this.applicationKey = applicationKey;
	}

	/**
	 * @return String The environmentKey
	 */
	public String getEnvironmentKey()
	{
		return environmentKey;
	}

	/**
	 * @param environmentKey
	 *            The environmentKey to set
	 */
	public void setEnvironmentKey(String environmentKey)
	{
		this.environmentKey = environmentKey;
	}

	/**
	 * @return String The fromEnvironmentId
	 */
	public String getFromEnvironmentId()
	{
		return fromEnvironmentId;
	}

	/**
	 * @param fromEnvironmentId
	 *            The fromEnvironmentId to set
	 */
	public void setFromEnvironmentId(String fromEnvironmentId)
	{
		this.fromEnvironmentId = fromEnvironmentId;
	}

	/**
	 * @return String The exportOption
	 */
	public String getExportOption()
	{
		return exportOption;
	}

	/**
	 * @param exportOption
	 *            The exportOption to set
	 */
	public void setExportOption(String exportOption)
	{
		this.exportOption = exportOption;
	}

	/**
	 * @return String The exportDesc
	 */
	public String getExportDesc()
	{
		return exportDesc;
	}

	/**
	 * @param exportDesc
	 *            The exportDesc to set
	 */
	public void setExportDesc(String exportDesc)
	{
		this.exportDesc = exportDesc;
	}

	/**
	 * @return Date The exportChgDate
	 */
	public Date getExportChgDate()
	{
		return exportChgDate;
	}

	/**
	 * @param exportChgDate
	 *            The exportChgDate to set
	 */
	public void setExportChgDate(Date exportChgDate)
	{
		this.exportChgDate = exportChgDate;
	}

	/**
	 * @return String The exportProject
	 */
	public String getExportProject()
	{
		return exportProject;
	}

	/**
	 * @param exportProject
	 *            The exportProject to set
	 */
	public void setExportProject(String exportProject)
	{
		this.exportProject = exportProject;
	}

	/**
	 * @return the promoteAvalfldModelList
	 */
	public List getPromoteAvalfldModelList()
	{
		return promoteAvalfldModelList;
	}
}
