package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the APRS1 table.
**/
public interface Aprs1Model 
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
	 *  Sets a new value to the sequenceNum property.  
	 *  @param value New value for sequenceNum property.
	 *  @see #getSequenceNum
	 */
	public void setSequenceNum(Integer value);
	
	/**
	 *  Returns the current value of the sequenceNum property.
	 *  @return The value of the sequenceNum property.
	 *  @see #setSequenceNum
	 */
	@MetaData (size=4)	
	public Integer getSequenceNum();
	
	/**
	 *  Sets a new value to the deductionType property.  
	 *  @param value New value for deductionType property.
	 *  @see #getDeductionType
	 */
	public void setDeductionType(String value);
	
	/**
	 *  Returns the current value of the deductionType property.
	 *  @return The value of the deductionType property.
	 *  @see #setDeductionType
	 */
	@MetaData (size=2)	
	public String getDeductionType();
	
	/**
	 *  Sets a new value to the deductDescript property.  
	 *  @param value New value for deductDescript property.
	 *  @see #getDeductDescript
	 */
	public void setDeductDescript(String value);
	
	/**
	 *  Returns the current value of the deductDescript property.
	 *  @return The value of the deductDescript property.
	 *  @see #setDeductDescript
	 */
	@MetaData (size=20)	
	public String getDeductDescript();
	
	/**
	 *  Sets a new value to the frequencyCode property.  
	 *  @param value New value for frequencyCode property.
	 *  @see #getFrequencyCode
	 */
	public void setFrequencyCode(String value);
	
	/**
	 *  Returns the current value of the frequencyCode property.
	 *  @return The value of the frequencyCode property.
	 *  @see #setFrequencyCode
	 */
	@MetaData (size=2)	
	public String getFrequencyCode();
	
	/**
	 *  Sets a new value to the deductionAmount property.  
	 *  @param value New value for deductionAmount property.
	 *  @see #getDeductionAmount
	 */
	public void setDeductionAmount(Double value);
	
	/**
	 *  Returns the current value of the deductionAmount property.
	 *  @return The value of the deductionAmount property.
	 *  @see #setDeductionAmount
	 */
	@MetaData (size=13, scale=2)
	public Double getDeductionAmount();
	
	/**
	 *  Sets a new value to the beginDeductDte property.  
	 *  @param value New value for beginDeductDte property.
	 *  @see #getBeginDeductDte
	 */
	public void setBeginDeductDte(Date value);
	
	/**
	 *  Returns the current value of the beginDeductDte property.
	 *  @return The value of the beginDeductDte property.
	 *  @see #setBeginDeductDte
	 */
	@MetaData (size=10)	
	public Date getBeginDeductDte();
	
	/**
	 *  Sets a new value to the endDeductionDte property.  
	 *  @param value New value for endDeductionDte property.
	 *  @see #getEndDeductionDte
	 */
	public void setEndDeductionDte(Date value);
	
	/**
	 *  Returns the current value of the endDeductionDte property.
	 *  @return The value of the endDeductionDte property.
	 *  @see #setEndDeductionDte
	 */
	@MetaData (size=10)	
	public Date getEndDeductionDte();
	
	/**
	 *  Sets a new value to the nextDeductDte property.  
	 *  @param value New value for nextDeductDte property.
	 *  @see #getNextDeductDte
	 */
	public void setNextDeductDte(Date value);
	
	/**
	 *  Returns the current value of the nextDeductDte property.
	 *  @return The value of the nextDeductDte property.
	 *  @see #setNextDeductDte
	 */
	@MetaData (size=10)	
	public Date getNextDeductDte();
	

}
