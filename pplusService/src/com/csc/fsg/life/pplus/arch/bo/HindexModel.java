package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the HINDEX table.
**/
public interface HindexModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the recordType property.  
	 *  @param value New value for recordType property.
	 *  @see #getRecordType
	 */
	public void setRecordType(String value);
	
	/**
	 *  Returns the current value of the recordType property.
     *
     *
	 *  @return The value of the recordType property.
	 *  @see #setRecordType
	 */
	@MetaData (size=2)
	public String getRecordType();
	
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
	 *  Sets a new value to the agentProfile property.  
	 *  @param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value);
	
	/**
	 *  Returns the current value of the agentProfile property.
     *
     *
	 *  @return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	@MetaData (size=3)
	public String getAgentProfile();
	
	/**
	 *  Sets a new value to the compEffectiveDte property.  
	 *  @param value New value for compEffectiveDte property.
	 *  @see #getCompEffectiveDte
	 */
	public void setCompEffectiveDte(Date value);
	
	/**
	 *  Returns the current value of the compEffectiveDte property.
	 *  @return The value of the compEffectiveDte property.
	 *  @see #setCompEffectiveDte
	 */
	public Date getCompEffectiveDte();
	
	/**
	 *  Sets a new value to the superiorAgentId property.  
	 *  @param value New value for superiorAgentId property.
	 *  @see #getSuperiorAgentId
	 */
	public void setSuperiorAgentId(String value);
	
	/**
	 *  Returns the current value of the superiorAgentId property.
     *
     *
	 *  @return The value of the superiorAgentId property.
	 *  @see #setSuperiorAgentId
	 */
	@MetaData (size=10)
	public String getSuperiorAgentId();
	
	/**
	 *  Sets a new value to the superiorAgtPro property.  
	 *  @param value New value for superiorAgtPro property.
	 *  @see #getSuperiorAgtPro
	 */
	public void setSuperiorAgtPro(String value);
	
	/**
	 *  Returns the current value of the superiorAgtPro property.
     *
     *
	 *  @return The value of the superiorAgtPro property.
	 *  @see #setSuperiorAgtPro
	 */
	@MetaData (size=3)
	public String getSuperiorAgtPro();
	
	/**
	 *  Sets a new value to the lastChgOperator property.  
	 *  @param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value);
	
	/**
	 *  Returns the current value of the lastChgOperator property.
     *
     *
	 *  @return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	@MetaData (size=8)
	public String getLastChgOperator();
	
	/**
	 *  Sets a new value to the lastChangeDte property.  
	 *  @param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value);
	
	/**
	 *  Returns the current value of the lastChangeDte property.
	 *  @return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
     *
     *
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)
	public Timestamp getTimeStamp();
	

}
