package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.sql.Timestamp;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/**
 * Data transfer interface that represents data in the HIERMNG table.
 */
public interface HiermngModel
	extends UserContextAware
{
	/**
	 * Sets a new value to the taskKey property.
	 * 
	 * @param value
	 *        New value for taskKey property.
	 * @see #getTaskKey
	 */
	public void setTaskKey(Long value);

	/**
	 * Returns the current value of the taskKey property.
	 * 
	 * @return The value of the taskKey property.
	 * @see #setTaskKey
	 */
	@MetaData(size = 13)
	public Long getTaskKey();

	/**
	 * Sets a new value to the taskOrder property.
	 * 
	 * @param value
	 *        New value for taskOrder property.
	 * @see #getTaskOrder
	 */
	public void setTaskOrder(Integer value);

	/**
	 * Returns the current value of the taskOrder property.
	 * 
	 * @return The value of the taskOrder property.
	 * @see #setTaskOrder
	 */
	@MetaData(size = 11)
	public Integer getTaskOrder();

	/**
	 * Sets a new value to the companyCode property.
	 * 
	 * @param value
	 *        New value for companyCode property.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value);

	/**
	 * Returns the current value of the companyCode property.
	 * 
	 * @return The value of the companyCode property.
	 * @see #setCompanyCode
	 */
	@MetaData(size = 3)
	public String getCompanyCode();

	/**
	 * Sets a new value to the agentId property.
	 * 
	 * @param value
	 *        New value for agentId property.
	 * @see #getAgentId
	 */
	public void setAgentId(String value);

	/**
	 * Returns the current value of the agentId property.
	 * 
	 * @return The value of the agentId property.
	 * @see #setAgentId
	 */
	@MetaData(size = 10)
	public String getAgentId();

	/**
	 * Sets a new value to the agentProfile property.
	 * 
	 * @param value
	 *        New value for agentProfile property.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value);

	/**
	 * Returns the current value of the agentProfile property.
	 * 
	 * @return The value of the agentProfile property.
	 * @see #setAgentProfile
	 */
	@MetaData(size = 3)
	public String getAgentProfile();

	/**
	 * Sets a new value to the acrTermDte property.
	 * 
	 * @param value
	 *        New value for acrTermDte property.
	 * @see #getAcrTermDte
	 */
	public void setAcrTermDte(Date value);

	/**
	 * Returns the current value of the acrTermDte property.
	 * 
	 * @return The value of the acrTermDte property.
	 * @see #setAcrTermDte
	 */
	public Date getAcrTermDte();

	/**
	 * Sets a new value to the cmpEffectiveDte property.
	 * 
	 * @param value
	 *        New value for cmpEffectiveDte property.
	 * @see #getCmpEffectiveDte
	 */
	public void setCmpEffectiveDte(Integer value);

	/**
	 * Returns the current value of the cmpEffectiveDte property.
	 * 
	 * @return The value of the cmpEffectiveDte property.
	 * @see #setCmpEffectiveDte
	 */
	public Integer getCmpEffectiveDte();

	/**
	 * Sets a new value to the fromSupAgentId property.
	 * 
	 * @param value
	 *        New value for fromSupAgentId property.
	 * @see #getFromSupAgentId
	 */
	public void setFromSupAgentId(String value);

	/**
	 * Returns the current value of the fromSupAgentId property.
	 * 
	 * @return The value of the fromSupAgentId property.
	 * @see #setFromSupAgentId
	 */
	@MetaData(size = 10)
	public String getFromSupAgentId();

	/**
	 * Sets a new value to the fromSupAgntProf property.
	 * 
	 * @param value
	 *        New value for fromSupAgntProf property.
	 * @see #getFromSupAgntProf
	 */
	public void setFromSupAgntProf(String value);

	/**
	 * Returns the current value of the fromSupAgntProf property.
	 * 
	 * @return The value of the fromSupAgntProf property.
	 * @see #setFromSupAgntProf
	 */
	@MetaData(size = 3)
	public String getFromSupAgntProf();

	/**
	 * Sets a new value to the toSupAgentId property.
	 * 
	 * @param value
	 *        New value for toSupAgentId property.
	 * @see #getToSupAgentId
	 */
	public void setToSupAgentId(String value);

	/**
	 * Returns the current value of the toSupAgentId property.
	 * 
	 * @return The value of the toSupAgentId property.
	 * @see #setToSupAgentId
	 */
	@MetaData(size = 10)
	public String getToSupAgentId();

	/**
	 * Sets a new value to the toSupAgentProf property.
	 * 
	 * @param value
	 *        New value for toSupAgentProf property.
	 * @see #getToSupAgentProf
	 */
	public void setToSupAgentProf(String value);

	/**
	 * Returns the current value of the toSupAgentProf property.
	 * 
	 * @return The value of the toSupAgentProf property.
	 * @see #setToSupAgentProf
	 */
	@MetaData(size = 3)
	public String getToSupAgentProf();

	/**
	 * Sets a new value to the effectiveDate property.
	 * 
	 * @param value
	 *        New value for effectiveDate property.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value);

	/**
	 * Returns the current value of the effectiveDate property.
	 * 
	 * @return The value of the effectiveDate property.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate();

	/**
	 * Sets a new value to the acrTimeStamp property.
	 * 
	 * @param value
	 *        New value for acrTimeStamp property.
	 * @see #getAcrTimeStamp
	 */
	public void setAcrTimeStamp(Timestamp value);

	/**
	 * Returns the current value of the acrTimeStamp property.
	 * 
	 * @return The value of the acrTimeStamp property.
	 * @see #setAcrTimeStamp
	 */
	@MetaData(size = 26)
	public Timestamp getAcrTimeStamp();

	/**
	 * Sets a new value to the hindexTimeStamp property.
	 * 
	 * @param value
	 *        New value for hindexTimeStamp property.
	 * @see #getHindexTimeStamp
	 */
	public void setHindexTimeStamp(Timestamp value);

	/**
	 * Returns the current value of the hindexTimeStamp property.
	 * 
	 * @return The value of the hindexTimeStamp property.
	 * @see #setHindexTimeStamp
	 */
	@MetaData(size = 26)
	public Timestamp getHindexTimeStamp();

	/**
	 * Sets a new value to the statusCode property.
	 * 
	 * @param value
	 *        New value for statusCode property.
	 * @see #getStatusCode
	 */
	public void setStatusCode(String value);

	/**
	 * Returns the current value of the statusCode property.
	 * 
	 * @return The value of the statusCode property.
	 * @see #setStatusCode
	 */
	@MetaData(size = 1)
	public String getStatusCode();

	/**
	 * Sets a new value to the userId property.
	 * 
	 * @param value
	 *        New value for userId property.
	 * @see #getUserId
	 */
	public void setUserId(String value);

	/**
	 * Returns the current value of the userId property.
	 * 
	 * @return The value of the userId property.
	 * @see #setUserId
	 */
	@MetaData(size = 8)
	public String getUserId();

	/**
	 * Sets a new value to the messageArea property.
	 * 
	 * @param value
	 *        New value for messageArea property.
	 * @see #getMessageArea
	 */
	public void setMessageArea(String value);

	/**
	 * Returns the current value of the messageArea property.
	 * 
	 * @return The value of the messageArea property.
	 * @see #setMessageArea
	 */
	@MetaData(size = 60)
	public String getMessageArea();
}
