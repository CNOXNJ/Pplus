package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AGTCC table.
**/
public interface AgtccModel 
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
	 *  Sets a new value to the commType property.  
	 *  @param value New value for commType property.
	 *  @see #getCommType
	 */
	public void setCommType(String value);
	
	/**
	 *  Returns the current value of the commType property.
	 *  @return The value of the commType property.
	 *  @see #setCommType
	 */
	@MetaData (size=2)	
	public String getCommType();
	
	/**
	 *  Sets a new value to the commNum property.  
	 *  @param value New value for commNum property.
	 *  @see #getCommNum
	 */
	public void setCommNum(String value);
	
	/**
	 *  Returns the current value of the commNum property.
	 *  @return The value of the commNum property.
	 *  @see #setCommNum
	 */
	@MetaData (size=50)	
	public String getCommNum();
	

}
