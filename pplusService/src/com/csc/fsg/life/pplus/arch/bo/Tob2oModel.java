package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/**
 * Data transfer interface that represents data in the TOB2O table.
 */
public interface Tob2oModel
	extends UserContextAware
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
	 * Sets a new value to the baseCovPlanCd property.
	 * 
	 * @param value
	 *        New value for baseCovPlanCd property.
	 * @see #getBaseCovPlanCd
	 */
	public void setBaseCovPlanCd(String value);

	/**
	 * Returns the current value of the baseCovPlanCd property.
	 * 
	 * @return The value of the baseCovPlanCd property.
	 * @see #setBaseCovPlanCd
	 */
	@MetaData(size = 6)
	public String getBaseCovPlanCd();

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
	 * Sets a new value to the levelIndicator property.
	 * 
	 * @param value
	 *        New value for levelIndicator property.
	 * @see #getLevelIndicator
	 */
	public void setLevelIndicator(Integer value);

	/**
	 * Returns the current value of the levelIndicator property.
	 * 
	 * @return The value of the levelIndicator property.
	 * @see #setLevelIndicator
	 */
	@MetaData(size = 4)
	public Integer getLevelIndicator();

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
	 * Sets a new value to the agentRoleCode property.
	 * 
	 * @param value
	 *        New value for agentRoleCode property.
	 * @see #getAgentRoleCode
	 */
	public void setAgentRoleCode(String value);

	/**
	 * Returns the current value of the agentRoleCode property.
	 * 
	 * @return The value of the agentRoleCode property.
	 * @see #setAgentRoleCode
	 */
	@MetaData(size = 2)
	public String getAgentRoleCode();

	/**
	 * Sets a new value to the issueState property.
	 * 
	 * @param value
	 *        New value for issueState property.
	 * @see #getIssueState
	 */
	public void setIssueState(String value);

	/**
	 * Returns the current value of the issueState property.
	 * 
	 * @return The value of the issueState property.
	 * @see #setIssueState
	 */
	@MetaData(size = 3)
	public String getIssueState();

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
	 * Sets a new value to the commRateTbl1 property.
	 * 
	 * @param value
	 *        New value for commRateTbl1 property.
	 * @see #getCommRateTbl1
	 */
	public void setCommRateTbl1(String value);

	/**
	 * Returns the current value of the commRateTbl1 property.
	 * 
	 * @return The value of the commRateTbl1 property.
	 * @see #setCommRateTbl1
	 */
	@MetaData(size = 3)
	public String getCommRateTbl1();

	/**
	 * Sets a new value to the commRateTbl2 property.
	 * 
	 * @param value
	 *        New value for commRateTbl2 property.
	 * @see #getCommRateTbl2
	 */
	public void setCommRateTbl2(String value);

	/**
	 * Returns the current value of the commRateTbl2 property.
	 * 
	 * @return The value of the commRateTbl2 property.
	 * @see #setCommRateTbl2
	 */
	@MetaData(size = 3)
	public String getCommRateTbl2();

	/**
	 * Sets a new value to the commRateTbl3 property.
	 * 
	 * @param value
	 *        New value for commRateTbl3 property.
	 * @see #getCommRateTbl3
	 */
	public void setCommRateTbl3(String value);

	/**
	 * Returns the current value of the commRateTbl3 property.
	 * 
	 * @return The value of the commRateTbl3 property.
	 * @see #setCommRateTbl3
	 */
	@MetaData(size = 3)
	public String getCommRateTbl3();

	/**
	 * Sets a new value to the commCalcRule property.
	 * 
	 * @param value
	 *        New value for commCalcRule property.
	 * @see #getCommCalcRule
	 */
	public void setCommCalcRule(String value);

	/**
	 * Returns the current value of the commCalcRule property.
	 * 
	 * @return The value of the commCalcRule property.
	 * @see #setCommCalcRule
	 */
	@MetaData(size = 1)
	public String getCommCalcRule();

	/**
	 * Sets a new value to the referralFee property.
	 * 
	 * @param value
	 *        New value for referralFee property.
	 * @see #getReferralFee
	 */
	public void setReferralFee(String value);

	/**
	 * Returns the current value of the referralFee property.
	 * 
	 * @return The value of the referralFee property.
	 * @see #setReferralFee
	 */
	@MetaData(size = 1)
	public String getReferralFee();

	/**
	 * Sets a new value to the commMaxDuration property.
	 * 
	 * @param value
	 *        New value for commMaxDuration property.
	 * @see #getCommMaxDuration
	 */
	public void setCommMaxDuration(Integer value);

	/**
	 * Returns the current value of the commMaxDuration property.
	 * 
	 * @return The value of the commMaxDuration property.
	 * @see #setCommMaxDuration
	 */
	@MetaData(size = 5)
	public Integer getCommMaxDuration();

	/**
	 * Sets a new value to the expAllowRule property.
	 * 
	 * @param value
	 *        New value for expAllowRule property.
	 * @see #getExpAllowRule
	 */
	public void setExpAllowRule(String value);

	/**
	 * Returns the current value of the expAllowRule property.
	 * 
	 * @return The value of the expAllowRule property.
	 * @see #setExpAllowRule
	 */
	@MetaData(size = 1)
	public String getExpAllowRule();

	/**
	 * Sets a new value to the expAllowDur property.
	 * 
	 * @param value
	 *        New value for expAllowDur property.
	 * @see #getExpAllowDur
	 */
	public void setExpAllowDur(Integer value);

	/**
	 * Returns the current value of the expAllowDur property.
	 * 
	 * @return The value of the expAllowDur property.
	 * @see #setExpAllowDur
	 */
	@MetaData(size = 5)
	public Integer getExpAllowDur();

	/**
	 * Sets a new value to the expAllowTbl property.
	 * 
	 * @param value
	 *        New value for expAllowTbl property.
	 * @see #getExpAllowTbl
	 */
	public void setExpAllowTbl(String value);

	/**
	 * Returns the current value of the expAllowTbl property.
	 * 
	 * @return The value of the expAllowTbl property.
	 * @see #setExpAllowTbl
	 */
	@MetaData(size = 3)
	public String getExpAllowTbl();

	/**
	 * Sets a new value to the serFeeMaxDur property.
	 * 
	 * @param value
	 *        New value for serFeeMaxDur property.
	 * @see #getSerFeeMaxDur
	 */
	public void setSerFeeMaxDur(Integer value);

	/**
	 * Returns the current value of the serFeeMaxDur property.
	 * 
	 * @return The value of the serFeeMaxDur property.
	 * @see #setSerFeeMaxDur
	 */
	@MetaData(size = 5)
	public Integer getSerFeeMaxDur();
}
