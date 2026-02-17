package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/**
 * Data transfer interface that represents data in the TOBEO table.
 */
public interface TobeoModel
	extends BusinessRuleModelKeyView, UserContextAware
{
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
	 * Sets a new value to the statCoCode property.
	 * 
	 * @param value
	 *        New value for statCoCode property.
	 * @see #getStatCoCode
	 */
	public void setStatCoCode(String value);

	/**
	 * Returns the current value of the statCoCode property.
	 * 
	 * @return The value of the statCoCode property.
	 * @see #setStatCoCode
	 */
	@MetaData(size = 3)
	public String getStatCoCode();

	/**
	 * Sets a new value to the variationCode1 property.
	 * 
	 * @param value
	 *        New value for variationCode1 property.
	 * @see #getVariationCode1
	 */
	public void setVariationCode1(String value);

	/**
	 * Returns the current value of the variationCode1 property.
	 * 
	 * @return The value of the variationCode1 property.
	 * @see #setVariationCode1
	 */
	@MetaData(size = 1)
	public String getVariationCode1();

	/**
	 * Sets a new value to the variationCode2 property.
	 * 
	 * @param value
	 *        New value for variationCode2 property.
	 * @see #getVariationCode2
	 */
	public void setVariationCode2(String value);

	/**
	 * Returns the current value of the variationCode2 property.
	 * 
	 * @return The value of the variationCode2 property.
	 * @see #setVariationCode2
	 */
	@MetaData(size = 1)
	public String getVariationCode2();

	/**
	 * Sets a new value to the covPlanCode property.
	 * 
	 * @param value
	 *        New value for covPlanCode property.
	 * @see #getCovPlanCode
	 */
	public void setCovPlanCode(String value);

	/**
	 * Returns the current value of the covPlanCode property.
	 * 
	 * @return The value of the covPlanCode property.
	 * @see #setCovPlanCode
	 */
	@MetaData(size = 6)
	public String getCovPlanCode();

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
	 * Sets a new value to the commOption property.
	 * 
	 * @param value
	 *        New value for commOption property.
	 * @see #getCommOption
	 */
	public void setCommOption(String value);

	/**
	 * Returns the current value of the commOption property.
	 * 
	 * @return The value of the commOption property.
	 * @see #setCommOption
	 */
	@MetaData(size = 4)
	public String getCommOption();

	/**
	 * Sets a new value to the userArea property.
	 * 
	 * @param value
	 *        New value for userArea property.
	 * @see #getUserArea
	 */
	public void setUserArea(String value);

	/**
	 * Returns the current value of the userArea property.
	 * 
	 * @return The value of the userArea property.
	 * @see #setUserArea
	 */
	@MetaData(size = 8)
	public String getUserArea();

	/**
	 * Sets a new value to the abcValFreq property.
	 * 
	 * @param value
	 *        New value for abcValFreq property.
	 * @see #getAbcValFreq
	 */
	public void setAbcValFreq(Integer value);

	/**
	 * Returns the current value of the abcValFreq property.
	 * 
	 * @return The value of the abcValFreq property.
	 * @see #setAbcValFreq
	 */
	@MetaData(size = 4)
	public Integer getAbcValFreq();

	/**
	 * Sets a new value to the abcValMethod property.
	 * 
	 * @param value
	 *        New value for abcValMethod property.
	 * @see #getAbcValMethod
	 */
	public void setAbcValMethod(String value);

	/**
	 * Returns the current value of the abcValMethod property.
	 * 
	 * @return The value of the abcValMethod property.
	 * @see #setAbcValMethod
	 */
	@MetaData(size = 1)
	public String getAbcValMethod();

	/**
	 * Sets a new value to the waitingPeriod property.
	 * 
	 * @param value
	 *        New value for waitingPeriod property.
	 * @see #getWaitingPeriod
	 */
	public void setWaitingPeriod(Integer value);

	/**
	 * Returns the current value of the waitingPeriod property.
	 * 
	 * @return The value of the waitingPeriod property.
	 * @see #setWaitingPeriod
	 */
	@MetaData(size = 5)
	public Integer getWaitingPeriod();

	/**
	 * Sets a new value to the minAssetValue property.
	 * 
	 * @param value
	 *        New value for minAssetValue property.
	 * @see #getMinAssetValue
	 */
	public void setMinAssetValue(Double value);

	/**
	 * Returns the current value of the minAssetValue property.
	 * 
	 * @return The value of the minAssetValue property.
	 * @see #setMinAssetValue
	 */
	@MetaData(size = 13, scale = 2)
	public Double getMinAssetValue();
}
