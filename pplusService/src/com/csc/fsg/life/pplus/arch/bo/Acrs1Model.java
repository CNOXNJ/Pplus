package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the ACRS1 table.
**/
public interface Acrs1Model 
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
	 *  Sets a new value to the agentProfile property.  
	 *  @param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value);
	
	/**
	 *  Returns the current value of the agentProfile property.
	 *  @return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	@MetaData (size=3)	
	public String getAgentProfile();
	
	/**
	 *  Sets a new value to the terminationDte property.  
	 *  @param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value);
	
	/**
	 *  Returns the current value of the terminationDte property.
	 *  @return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	@MetaData (size=10)	
	public Date getTerminationDte();
	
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
	 *  Sets a new value to the coveragePlanCode property.  
	 *  @param value New value for coveragePlanCode property.
	 *  @see #getCoveragePlanCode
	 */
	public void setCoveragePlanCode(String value);
	
	/**
	 *  Returns the current value of the coveragePlanCode property.
	 *  @return The value of the coveragePlanCode property.
	 *  @see #setCoveragePlanCode
	 */
	@MetaData (size=6)	
	public String getCoveragePlanCode();
	
	/**
	 *  Sets a new value to the productCode property.  
	 *  @param value New value for productCode property.
	 *  @see #getProductCode
	 */
	public void setProductCode(String value);
	
	/**
	 *  Returns the current value of the productCode property.
	 *  @return The value of the productCode property.
	 *  @see #setProductCode
	 */
	@MetaData (size=2)	
	public String getProductCode();
	
	/**
	 *  Sets a new value to the commRateOride property.  
	 *  @param value New value for commRateOride property.
	 *  @see #getCommRateOride
	 */
	public void setCommRateOride(Double value);
	
	/**
	 *  Returns the current value of the commRateOride property.
	 *  @return The value of the commRateOride property.
	 *  @see #setCommRateOride
	 */
	@MetaData (size=7, scale=2)
	public Double getCommRateOride();
	
	/**
	 *  Sets a new value to the tblEntOride property.  
	 *  @param value New value for tblEntOride property.
	 *  @see #getTblEntOride
	 */
	public void setTblEntOride(String value);
	
	/**
	 *  Returns the current value of the tblEntOride property.
	 *  @return The value of the tblEntOride property.
	 *  @see #setTblEntOride
	 */
	@MetaData (size=3)	
	public String getTblEntOride();
	
	/**
	 *  Sets a new value to the overrideIndicator property.  
	 *  @param value New value for overrideIndicator property.
	 *  @see #getOverrideIndicator
	 */
	public void setOverrideIndicator(String value);
	
	/**
	 *  Returns the current value of the overrideIndicator property.
	 *  @return The value of the overrideIndicator property.
	 *  @see #setOverrideIndicator
	 */
	@MetaData (size=1)	
	public String getOverrideIndicator();
	

}
