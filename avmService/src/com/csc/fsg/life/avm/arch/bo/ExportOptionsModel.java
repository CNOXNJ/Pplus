package com.csc.fsg.life.avm.arch.bo;

import java.util.*;


public interface ExportOptionsModel
{
	/**
	 * @return the applId
	 */
	public String getApplId();

	/**
	 * @param applId
	 *            the applId to set
	 */
	public void setApplId(String applId);

	/**
	 * @return the applKey
	 */
	public String getApplKey();

	/**
	 * @param applKey
	 *            the applKey to set
	 */
	public void setApplKey(String applKey);

	/**
	 * @return the exportChgDate
	 */
	public Date getExportChgDate();

	/**
	 * @param exportChgDate
	 *            the exportChgDate to set
	 */
	public void setExportChgDate(Date exportChgDate);

	/**
	 * @return the exportDesc
	 */
	public String getExportDesc();

	/**
	 * @param exportDesc
	 *            the exportDesc to set
	 */
	public void setExportDesc(String exportDesc);

	/**
	 * @return the exportOption
	 */
	public String getExportOption();

	/**
	 * @param exportOption
	 *            the exportOption to set
	 */
	public void setExportOption(String exportOption);

	/**
	 * @return the exportProject
	 */
	public String getExportProject();

	/**
	 * @param exportProject
	 *            the exportProject to set
	 */
	public void setExportProject(String exportProject);

	/**
	 * @return the exportType
	 */
	public String getExportType();

	/**
	 * @param exportType
	 *            the exportType to set
	 */
	public void setExportType(String exportType);

	/**
	 * @return the fromEnvId
	 */
	public String getFromEnvId();

	/**
	 * @param fromEnvId
	 *            the fromEnvId to set
	 */
	public void setFromEnvId(String fromEnvId);

	/**
	 * @return the fromEnvKey
	 */
	public String getFromEnvKey();

	/**
	 * @param fromEnvKey
	 *            the fromEnvKey to set
	 */
	public void setFromEnvKey(String fromEnvKey);

	/**
	 * @return the toEnvKey
	 */
	public String getToEnvKey();

	/**
	 * @param toEnvKey
	 *            the toEnvKey to set
	 */
	public void setToEnvKey(String toEnvKey);
}
