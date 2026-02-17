package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the APRS2 table.
**/
public interface Aprs2Model 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)	
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	@MetaData (size=10)	
	public String getAgentId();
	
	/**
	 *  Sets a new value to the sequenceNumber property.  
	 *  @param value New value for sequenceNumber property.
	 *  @see #getSequenceNumber
	 */
	public void setSequenceNumber(Integer value);
	
	/**
	 *  Returns the current value of the sequenceNumber property.
	 *  @return The value of the sequenceNumber property.
	 *  @see #setSequenceNumber
	 */
	@MetaData (size=4)	
	public Integer getSequenceNumber();
	
	/**
	 *  Sets a new value to the achievementCode property.  
	 *  @param value New value for achievementCode property.
	 *  @see #getAchievementCode
	 */
	public void setAchievementCode(String value);
	
	/**
	 *  Returns the current value of the achievementCode property.
	 *  @return The value of the achievementCode property.
	 *  @see #setAchievementCode
	 */
	@MetaData (size=2)	
	public String getAchievementCode();
	
	/**
	 *  Sets a new value to the achievementYears property.  
	 *  @param value New value for achievementYears property.
	 *  @see #getAchievementYears
	 */
	public void setAchievementYears(Integer value);
	
	/**
	 *  Returns the current value of the achievementYears property.
	 *  @return The value of the achievementYears property.
	 *  @see #setAchievementYears
	 */
	@MetaData (size=4)	
	public Integer getAchievementYears();
	
	/**
	 *  Sets a new value to the achievementDte property.  
	 *  @param value New value for achievementDte property.
	 *  @see #getAchievementDte
	 */
	public void setAchievementDte(Integer value);
	
	/**
	 *  Returns the current value of the achievementDte property.
	 *  @return The value of the achievementDte property.
	 *  @see #setAchievementDte
	 */
	@MetaData (size=8)	
	public Integer getAchievementDte();
	

}
