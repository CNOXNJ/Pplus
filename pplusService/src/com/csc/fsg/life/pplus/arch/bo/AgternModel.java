package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AGTERN table.
**/
public interface AgternModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
     *
     *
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
     *
     *
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	@MetaData (size=10)
	public String getAgentId();
	
	/**
	 *  Sets a new value to the segmentId property.  
	 *  @param value New value for segmentId property.
	 *  @see #getSegmentId
	 */
	public void setSegmentId(String value);
	
	/**
	 *  Returns the current value of the segmentId property.
     *
     * 
     *
	 *  @return The value of the segmentId property.
	 *  @see #setSegmentId
	 */
	public String getSegmentId();
	
	/**
	 *  Sets a new value to the loan1 property.  
	 *  @param value New value for loan1 property.
	 *  @see #getLoan1
	 */
	public void setLoan1 (Double value);
	
	/**
	 *  Returns the current value of the loan1 property.
	 *  @return The value of the loan1 property.
	 *  @see #setLoan1
	 */
	public Double getLoan1();
	
	/**
	 *  Sets a new value to the loan2 property.  
	 *  @param value New value for loan2 property.
	 *  @see #getLoan2
	 */
	public void setLoan2 (Double value);
	
	/**
	 *  Returns the current value of the loan2 property.
	 *  @return The value of the loan2 property.
	 *  @see #setLoan2
	 */
	public Double getLoan2();
	
	/**
	 *  Sets a new value to the firstYearLevel01 property.  
	 *  @param value New value for firstYearLevel01 property.
	 *  @see #getFirstYearLevel01
	 */
	public void setFirstYearLevel01(Double value);
	
	/**
	 *  Returns the current value of the firstYearLevel01 property.
	 *  @return The value of the firstYearLevel01 property.
	 *  @see #setFirstYearLevel01
	 */
	public Double getFirstYearLevel01();
	
	/**
	 *  Sets a new value to the firstYearOverrides property.  
	 *  @param value New value for firstYearOverrides property.
	 *  @see #getFirstYearOverrides
	 */
	public void setFirstYearOverrides(Double value);
	
	/**
	 *  Returns the current value of the firstYearOverrides property.
	 *  @return The value of the firstYearOverrides property.
	 *  @see #setFirstYearOverrides
	 */
	public Double getFirstYearOverrides();
	
	
	/**
	 *  Sets a new value to the renewalsLevel01 property.  
	 *  @param value New value for renewalsLevel01 property.
	 *  @see #getRenewalsLevel01
	 */
	public void setRenewalsLevel01(Double value);
	
	/**
	 *  Returns the current value of the renewalsLevel01 property.
	 *  @return The value of the renewalsLevel01 property.
	 *  @see #setRenewalsLevel01
	 */
	public Double getRenewalsLevel01();
	
	/**
	 *  Sets a new value to the renewalsOverrides property.  
	 *  @param value New value for renewalsOverrides property.
	 *  @see #getRenewalsOverrides
	 */
	public void setRenewalsOverrides(Double value);
	
	/**
	 *  Returns the current value of the renewalsOverrides property.
	 *  @return The value of the renewalsOverrides property.
	 *  @see #setRenewalsOverrides
	 */
	public Double getRenewalsOverrides();


	/**
	 *  Sets a new value to the assetBasedLevel01 property.  
	 *  @param value New value for assetBasedLevel01 property.
	 *  @see #getAssetBasedLevel01
	 */
	public void setAssetBasedLevel01(Double value);
	
	/**
	 *  Returns the current value of the assetBasedLevel01 property.
	 *  @return The value of the assetBasedLevel01 property.
	 *  @see #setAssetBasedLevel01
	 */
	public Double getAssetBasedLevel01();
	
	/**
	 *  Sets a new value to the assetBasedOverrides property.  
	 *  @param value New value for assetBasedOverrides property.
	 *  @see #getAssetBasedOverrides
	 */
	public void setAssetBasedOverrides(Double value);
	
	/**
	 *  Returns the current value of the assetBasedOverrides property.
	 *  @return The value of the assetBasedOverrides property.
	 *  @see #setAssetBasedOverrides
	 */
	public Double getAssetBasedOverrides();


	/**
	 *  Sets a new value to the serviceLevel01 property.  
	 *  @param value New value for serviceLevel01 property.
	 *  @see #getServiceLevel01
	 */
	public void setServiceLevel01(Double value);
	
	/**
	 *  Returns the current value of the serviceLevel01 property.
	 *  @return The value of the serviceLevel01 property.
	 *  @see #setServiceLevel01
	 */
	public Double getServiceLevel01();
	
	/**
	 *  Sets a new value to the serviceOverrides property.  
	 *  @param value New value for serviceOverrides property.
	 *  @see #getServiceOverrides
	 */
	public void setServiceOverrides(Double value);
	
	/**
	 *  Returns the current value of the serviceOverrides property.
	 *  @return The value of the serviceOverrides property.
	 *  @see #setServiceOverrides
	 */
	public Double getServiceOverrides();
	

}
