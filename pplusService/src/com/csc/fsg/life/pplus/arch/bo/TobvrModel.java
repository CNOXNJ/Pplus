package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/**
 * Data transfer interface that represents data in the TOBVR table.
 */
public interface TobvrModel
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
	 * Sets a new value to the statutoryCompany property.
	 * 
	 * @param value
	 *        New value for statutoryCompany property.
	 * @see #getStatutoryCompany
	 */
	public void setStatutoryCompany(String value);

	/**
	 * Returns the current value of the statutoryCompany property.
	 * 
	 * @return The value of the statutoryCompany property.
	 * @see #setStatutoryCompany
	 */
	@MetaData(size = 3)
	public String getStatutoryCompany();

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
	 * Sets a new value to the lob property.
	 * 
	 * @param value
	 *        New value for lob property.
	 * @see #getLob
	 */
	public void setLob(String value);

	/**
	 * Returns the current value of the lob property.
	 * 
	 * @return The value of the lob property.
	 * @see #setLob
	 */
	@MetaData(size = 3)
	public String getLob();

	/**
	 * Sets a new value to the planCode property.
	 * 
	 * @param value
	 *        New value for planCode property.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value);

	/**
	 * Returns the current value of the planCode property.
	 * 
	 * @return The value of the planCode property.
	 * @see #setPlanCode
	 */
	@MetaData(size = 6)
	public String getPlanCode();

	/**
	 * Sets a new value to the contractType property.
	 * 
	 * @param value
	 *        New value for contractType property.
	 * @see #getContractType
	 */
	public void setContractType(String value);

	/**
	 * Returns the current value of the contractType property.
	 * 
	 * @return The value of the contractType property.
	 * @see #setContractType
	 */
	@MetaData(size = 6)
	public String getContractType();

	/**
	 * Sets a new value to the level property.
	 * 
	 * @param value
	 *        New value for level property.
	 * @see #getLevel
	 */
	public void setLevel(String value);

	/**
	 * Returns the current value of the level property.
	 * 
	 * @return The value of the level property.
	 * @see #setLevel
	 */
	@MetaData(size = 2)
	public String getLevel();

	/**
	 * Sets a new value to the role property.
	 * 
	 * @param value
	 *        New value for role property.
	 * @see #getRole
	 */
	public void setRole(String value);

	/**
	 * Returns the current value of the role property.
	 * 
	 * @return The value of the role property.
	 * @see #setRole
	 */
	@MetaData(size = 2)
	public String getRole();

	/**
	 * Sets a new value to the payType property.
	 * 
	 * @param value
	 *        New value for payType property.
	 * @see #getPayType
	 */
	public void setPayType(String value);

	/**
	 * Returns the current value of the payType property.
	 * 
	 * @return The value of the payType property.
	 * @see #setPayType
	 */
	@MetaData(size = 4)
	public String getPayType();

	/**
	 * Sets a new value to the termReason property.
	 * 
	 * @param value
	 *        New value for termReason property.
	 * @see #getTermReason
	 */
	public void setTermReason(String value);

	/**
	 * Returns the current value of the termReason property.
	 * 
	 * @return The value of the termReason property.
	 * @see #setTermReason
	 */
	@MetaData(size = 2)
	public String getTermReason();

	/**
	 * Sets a new value to the durOfService property.
	 * 
	 * @param value
	 *        New value for durOfService property.
	 * @see #getDurOfService
	 */
	public void setDurOfService(Integer value);

	/**
	 * Returns the current value of the durOfService property.
	 * 
	 * @return The value of the durOfService property.
	 * @see #setDurOfService
	 */
	@MetaData(size = 5)
	public Integer getDurOfService();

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
	 * Sets a new value to the vestDurType property.
	 * 
	 * @param value
	 *        New value for vestDurType property.
	 * @see #getVestDurType
	 */
	public void setVestDurType(String value);

	/**
	 * Returns the current value of the vestDurType property.
	 * 
	 * @return The value of the vestDurType property.
	 * @see #setVestDurType
	 */
	@MetaData(size = 1)
	public String getVestDurType();

	/**
	 * Sets a new value to the vestDur property.
	 * 
	 * @param value
	 *        New value for vestDur property.
	 * @see #getVestDur
	 */
	public void setVestDur(Integer value);

	/**
	 * Returns the current value of the vestDur property.
	 * 
	 * @return The value of the vestDur property.
	 * @see #setVestDur
	 */
	@MetaData(size = 5)
	public Integer getVestDur();

	/**
	 * Sets a new value to the vestPct property.
	 * 
	 * @param value
	 *        New value for vestPct property.
	 * @see #getVestPct
	 */
	public void setVestPct(Double value);

	/**
	 * Returns the current value of the vestPct property.
	 * 
	 * @return The value of the vestPct property.
	 * @see #setVestPct
	 */
	@MetaData(size = 13, scale = 3)
	public Double getVestPct();

	/**
	 * Sets a new value to the reverDateRule property.
	 * 
	 * @param value
	 *        New value for reverDateRule property.
	 * @see #getReverDateRule
	 */
	public void setReverDateRule(String value);

	/**
	 * Returns the current value of the reverDateRule property.
	 * 
	 * @return The value of the reverDateRule property.
	 * @see #setReverDateRule
	 */
	@MetaData(size = 1)
	public String getReverDateRule();
}
