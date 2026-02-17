package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/**
 * Data transfer interface that represents data in the TOBAO table.
 */
public interface TobaoModel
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
	 * Sets a new value to the basePlanCode property.
	 * 
	 * @param value
	 *        New value for basePlanCode property.
	 * @see #getBasePlanCode
	 */
	public void setBasePlanCode(String value);

	/**
	 * Returns the current value of the basePlanCode property.
	 * 
	 * @return The value of the basePlanCode property.
	 * @see #setBasePlanCode
	 */
	@MetaData(size = 6)
	public String getBasePlanCode();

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
	 * Sets a new value to the bandingDef property.
	 * 
	 * @param value
	 *        New value for bandingDef property.
	 * @see #getBandingDef
	 */
	public void setBandingDef(String value);

	/**
	 * Returns the current value of the bandingDef property.
	 * 
	 * @return The value of the bandingDef property.
	 * @see #setBandingDef
	 */
	@MetaData(size = 1)
	public String getBandingDef();

	/**
	 * Sets a new value to the bandingMethod property.
	 * 
	 * @param value
	 *        New value for bandingMethod property.
	 * @see #getBandingMethod
	 */
	public void setBandingMethod(String value);

	/**
	 * Returns the current value of the bandingMethod property.
	 * 
	 * @return The value of the bandingMethod property.
	 * @see #setBandingMethod
	 */
	@MetaData(size = 1)
	public String getBandingMethod();

	/**
	 * Sets a new value to the commRateDurDef property.
	 * 
	 * @param value
	 *        New value for commRateDurDef property.
	 * @see #getCommRateDurDef
	 */
	public void setCommRateDurDef(String value);

	/**
	 * Returns the current value of the commRateDurDef property.
	 * 
	 * @return The value of the commRateDurDef property.
	 * @see #setCommRateDurDef
	 */
	@MetaData(size = 1)
	public String getCommRateDurDef();

	/**
	 * Sets a new value to the coverageInd property.
	 * 
	 * @param value
	 *        New value for coverageInd property.
	 * @see #getCoverageInd
	 */
	public void setCoverageInd(String value);

	/**
	 * Returns the current value of the coverageInd property.
	 * 
	 * @return The value of the coverageInd property.
	 * @see #setCoverageInd
	 */
	@MetaData(size = 1)
	public String getCoverageInd();

	/**
	 * Sets a new value to the premiumInd property.
	 * 
	 * @param value
	 *        New value for premiumInd property.
	 * @see #getPremiumInd
	 */
	public void setPremiumInd(String value);

	/**
	 * Returns the current value of the premiumInd property.
	 * 
	 * @return The value of the premiumInd property.
	 * @see #setPremiumInd
	 */
	@MetaData(size = 1)
	public String getPremiumInd();

	/**
	 * Sets a new value to the minPremEndDur property.
	 * 
	 * @param value
	 *        New value for minPremEndDur property.
	 * @see #getMinPremEndDur
	 */
	public void setMinPremEndDur(Integer value);

	/**
	 * Returns the current value of the minPremEndDur property.
	 * 
	 * @return The value of the minPremEndDur property.
	 * @see #setMinPremEndDur
	 */
	@MetaData(size = 5)
	public Integer getMinPremEndDur();

	/**
	 * Sets a new value to the coiBegDur property.
	 * 
	 * @param value
	 *        New value for coiBegDur property.
	 * @see #getCoiBegDur
	 */
	public void setCoiBegDur(Integer value);

	/**
	 * Returns the current value of the coiBegDur property.
	 * 
	 * @return The value of the coiBegDur property.
	 * @see #setCoiBegDur
	 */
	@MetaData(size = 5)
	public Integer getCoiBegDur();

	/**
	 * Sets a new value to the coiEndDur property.
	 * 
	 * @param value
	 *        New value for coiEndDur property.
	 * @see #getCoiEndDur
	 */
	public void setCoiEndDur(Integer value);

	/**
	 * Returns the current value of the coiEndDur property.
	 * 
	 * @return The value of the coiEndDur property.
	 * @see #setCoiEndDur
	 */
	@MetaData(size = 5)
	public Integer getCoiEndDur();

	/**
	 * Sets a new value to the tableSubset property.
	 * 
	 * @param value
	 *        New value for tableSubset property.
	 * @see #getTableSubset
	 */
	public void setTableSubset(String value);

	/**
	 * Returns the current value of the tableSubset property.
	 * 
	 * @return The value of the tableSubset property.
	 * @see #setTableSubset
	 */
	@MetaData(size = 3)
	public String getTableSubset();

	/**
	 * Sets a new value to the chrbkInd property.
	 * 
	 * @param value
	 *        New value for chrbkInd property.
	 * @see #getChrbkInd
	 */
	public void setChrbkInd(String value);

	/**
	 * Returns the current value of the chrbkInd property.
	 * 
	 * @return The value of the chrbkInd property.
	 * @see #setChrbkInd
	 */
	@MetaData(size = 1)
	public String getChrbkInd();

	/**
	 * Sets a new value to the chrbkMaxDur property.
	 * 
	 * @param value
	 *        New value for chrbkMaxDur property.
	 * @see #getChrbkMaxDur
	 */
	public void setChrbkMaxDur(Integer value);

	/**
	 * Returns the current value of the chrbkMaxDur property.
	 * 
	 * @return The value of the chrbkMaxDur property.
	 * @see #setChrbkMaxDur
	 */
	@MetaData(size = 5)
	public Integer getChrbkMaxDur();

	/**
	 * Sets a new value to the chrbkBasis property.
	 * 
	 * @param value
	 *        New value for chrbkBasis property.
	 * @see #getChrbkBasis
	 */
	public void setChrbkBasis(String value);

	/**
	 * Returns the current value of the chrbkBasis property.
	 * 
	 * @return The value of the chrbkBasis property.
	 * @see #setChrbkBasis
	 */
	@MetaData(size = 4)
	public String getChrbkBasis();

	/**
	 * Sets a new value to the chrbkCntrl property.
	 * 
	 * @param value
	 *        New value for chrbkCntrl property.
	 * @see #getChrbkCntrl
	 */
	public void setChrbkCntrl(String value);

	/**
	 * Returns the current value of the chrbkCntrl property.
	 * 
	 * @return The value of the chrbkCntrl property.
	 * @see #setChrbkCntrl
	 */
	@MetaData(size = 1)
	public String getChrbkCntrl();

	/**
	 * Sets a new value to the chrbkDurDef property.
	 * 
	 * @param value
	 *        New value for chrbkDurDef property.
	 * @see #getChrbkDurDef
	 */
	public void setChrbkDurDef(String value);

	/**
	 * Returns the current value of the chrbkDurDef property.
	 * 
	 * @return The value of the chrbkDurDef property.
	 * @see #setChrbkDurDef
	 */
	@MetaData(size = 1)
	public String getChrbkDurDef();

	/**
	 * Sets a new value to the ageDef property.
	 * 
	 * @param value
	 *        New value for ageDef property.
	 * @see #getAgeDef
	 */
	public void setAgeDef(String value);

	/**
	 * Returns the current value of the ageDef property.
	 * 
	 * @return The value of the ageDef property.
	 * @see #setAgeDef
	 */
	@MetaData(size = 1)
	public String getAgeDef();

	/**
	 * Sets a new value to the highWaterInd property.
	 * 
	 * @param value
	 *        New value for highWaterInd property.
	 * @see #getHighWaterInd
	 */
	public void setHighWaterInd(String value);

	/**
	 * Returns the current value of the highWaterInd property.
	 * 
	 * @return The value of the highWaterInd property.
	 * @see #setHighWaterInd
	 */
	@MetaData(size = 1)
	public String getHighWaterInd();
}
