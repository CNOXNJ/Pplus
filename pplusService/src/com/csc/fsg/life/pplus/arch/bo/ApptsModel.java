package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the APPTS table.
**/
public interface ApptsModel 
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
	 *  Sets a new value to the stateCode property.  
	 *  @param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value);
	
	/**
	 *  Returns the current value of the stateCode property.
	 *  @return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	@MetaData (size=3)	
	public String getStateCode();
	
	/**
	 *  Sets a new value to the statCompanyCode property.  
	 *  @param value New value for statCompanyCode property.
	 *  @see #getStatCompanyCode
	 */
	public void setStatCompanyCode(String value);
	
	/**
	 *  Returns the current value of the statCompanyCode property.
	 *  @return The value of the statCompanyCode property.
	 *  @see #setStatCompanyCode
	 */
	@MetaData (size=3)	
	public String getStatCompanyCode();
	
	/**
	 *  Sets a new value to the apptType property.  
	 *  @param value New value for apptType property.
	 *  @see #getApptType
	 */
	public void setApptType(String value);
	
	/**
	 *  Returns the current value of the apptType property.
	 *  @return The value of the apptType property.
	 *  @see #setApptType
	 */
	@MetaData (size=1)	
	public String getApptType();
	
	/**
	 *  Sets a new value to the entryNumber property.  
	 *  @param value New value for entryNumber property.
	 *  @see #getEntryNumber
	 */
	public void setEntryNumber(Integer value);
	
	/**
	 *  Returns the current value of the entryNumber property.
	 *  @return The value of the entryNumber property.
	 *  @see #setEntryNumber
	 */
	@MetaData (size=6)	
	public Integer getEntryNumber();
	
	/**
	 *  Sets a new value to the lobCode property.  
	 *  @param value New value for lobCode property.
	 *  @see #getLobCode
	 */
	public void setLobCode(String value);
	
	/**
	 *  Returns the current value of the lobCode property.
	 *  @return The value of the lobCode property.
	 *  @see #setLobCode
	 */
	@MetaData (size=3)	
	public String getLobCode();
	
	/**
	 *  Sets a new value to the lobEffectiveDate property.  
	 *  @param value New value for lobEffectiveDate property.
	 *  @see #getLobEffectiveDate
	 */
	public void setLobEffectiveDate(Date value);
	
	/**
	 *  Returns the current value of the lobEffectiveDate property.
	 *  @return The value of the lobEffectiveDate property.
	 *  @see #setLobEffectiveDate
	 */
	public Date getLobEffectiveDate();
	
	/**
	 *  Sets a new value to the lobTermDate property.  
	 *  @param value New value for lobTermDate property.
	 *  @see #getLobTermDate
	 */
	public void setLobTermDate(Date value);
	
	/**
	 *  Returns the current value of the lobTermDate property.
	 *  @return The value of the lobTermDate property.
	 *  @see #setLobTermDate
	 */
	public Date getLobTermDate();
	
	/**
	 *  Sets a new value to the lobApptStatus property.  
	 *  @param value New value for lobApptStatus property.
	 *  @see #getLobApptStatus
	 */
	public void setLobApptStatus(String value);
	
	/**
	 *  Returns the current value of the lobApptStatus property.
	 *  @return The value of the lobApptStatus property.
	 *  @see #setLobApptStatus
	 */
	@MetaData (size=1)	
	public String getLobApptStatus();
	
	/**
	 *  Sets a new value to the lobPriorStatus property.  
	 *  @param value New value for lobPriorStatus property.
	 *  @see #getLobPriorStatus
	 */
	public void setLobPriorStatus(String value);
	
	/**
	 *  Returns the current value of the lobPriorStatus property.
	 *  @return The value of the lobPriorStatus property.
	 *  @see #setLobPriorStatus
	 */
	@MetaData (size=1)	
	public String getLobPriorStatus();
	
	/**
	 *  Sets a new value to the lobTermReason property.  
	 *  @param value New value for lobTermReason property.
	 *  @see #getLobTermReason
	 */
	public void setLobTermReason(String value);
	
	/**
	 *  Returns the current value of the lobTermReason property.
	 *  @return The value of the lobTermReason property.
	 *  @see #setLobTermReason
	 */
	@MetaData (size=2)	
	public String getLobTermReason();
	

}
