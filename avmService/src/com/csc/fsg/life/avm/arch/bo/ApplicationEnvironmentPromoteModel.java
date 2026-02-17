package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;


public interface ApplicationEnvironmentPromoteModel
{
	/**
	 * @return String The exportLocation
	 */
	public String getExportLocation();

	/**
	 * @param exportLocation
	 *            The exportLocation to set
	 */
	public void setExportLocation(String exportLocation);

	/**
	 * @return String The exportFileName
	 */
	public String getExportFileName();

	/**
	 * @param exportFileName
	 *            The exportFileName to set
	 */
	public void setExportFileName(String exportFileName);

	/**
	 * @return String The applicationKey
	 */
	public String getApplicationKey();

	/**
	 * @param applicationKey
	 *            The applicationKey to set
	 */
	public void setApplicationKey(String applicationKey);

	/**
	 * @return String The environmentKey
	 */
	public String getEnvironmentKey();

	/**
	 * @param environmentKey
	 *            The environmentKey to set
	 */
	public void setEnvironmentKey(String environmentKey);

	/**
	 * @return String The toEnvironmentId
	 */
	public String getToEnvironmentId();

	/**
	 * @param toEnvironmentId
	 *            The toEnvironmentId to set
	 */
	public void setToEnvironmentId(String toEnvironmentId);

	/**
	 * @return String The promotionOption
	 * 
	 */
	@MetaData (size=1, avref="PromoteOption", forceAvmBase=true)
	public String getPromotionOption();

	/**
	 * @param promotionOption
	 *            The promotionOption to set
	 */
	public void setPromotionOption(String promotionOption);

	/**
	 * @return String The promotionDesc
	 */
	public String getPromotionDesc();

	/**
	 * @param promotionDesc
	 *            The promotionDesc to set
	 */
	public void setPromotionDesc(String promotionDesc);

	/**
	 * @return Date The promotionChgDate
	 */
	public Date getPromotionChgDate();

	/**
	 * @param promotionChgDate
	 *            The promotionChgDate to set
	 */
	public void setPromotionChgDate(Date promotionChgDate);

	/**
	 * @return String The promotionProject
	 */
	public String getPromotionProject();

	/**
	 * @param promotionProject
	 *            The promotionProject to set
	 */
	public void setPromotionProject(String promotionProject);

	/**
	 * @return the promoteAvalfldModelList
	 */
	public List getPromoteAvalfldModelList();
}
