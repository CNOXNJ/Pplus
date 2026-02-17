package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AGENCY table.
**/
public interface AgencyModel 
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
	 *  Sets a new value to the agencyNumber property.  
	 *  @param value New value for agencyNumber property.
	 *  @see #getAgencyNumber
	 */
	public void setAgencyNumber(String value);
	
	/**
	 *  Returns the current value of the agencyNumber property.
	 *  @return The value of the agencyNumber property.
	 *  @see #setAgencyNumber
	 */
	@MetaData (size=6)	
	public String getAgencyNumber();
	
	/**
	 *  Sets a new value to the effectiveDte property.  
	 *  @param value New value for effectiveDte property.
	 *  @see #getEffectiveDte
	 */
	public void setEffectiveDte(Date value);
	
	/**
	 *  Returns the current value of the effectiveDte property.
	 *  @return The value of the effectiveDte property.
	 *  @see #setEffectiveDte
	 */
	public Date getEffectiveDte();
	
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
	public Date getTerminationDte();
	
	/**
	 *  Sets a new value to the lastChgOperator property.  
	 *  @param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value);
	
	/**
	 *  Returns the current value of the lastChgOperator property.
	 *  @return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	@MetaData (size=8)	
	public String getLastChgOperator();
	
	/**
	 *  Sets a new value to the agencyType property.  
	 *  @param value New value for agencyType property.
	 *  @see #getAgencyType
	 */
	public void setAgencyType(String value);
	
	/**
	 *  Returns the current value of the agencyType property.
	 *  @return The value of the agencyType property.
	 *  @see #setAgencyType
	 */
	@MetaData (size=1)	
	public String getAgencyType();
	
	/**
	 *  Sets a new value to the agencyState property.  
	 *  @param value New value for agencyState property.
	 *  @see #getAgencyState
	 */
	public void setAgencyState(String value);
	
	/**
	 *  Returns the current value of the agencyState property.
	 *  @return The value of the agencyState property.
	 *  @see #setAgencyState
	 */
	@MetaData (size=3)	
	public String getAgencyState();
	
	/**
	 *  Sets a new value to the managementAgent property.  
	 *  @param value New value for managementAgent property.
	 *  @see #getManagementAgent
	 */
	public void setManagementAgent(String value);
	
	/**
	 *  Returns the current value of the managementAgent property.
	 *  @return The value of the managementAgent property.
	 *  @see #setManagementAgent
	 */
	@MetaData (size=10)	
	public String getManagementAgent();
	
	/**
	 *  Sets a new value to the advIntRateCode property.  
	 *  @param value New value for advIntRateCode property.
	 *  @see #getAdvIntRateCode
	 */
	public void setAdvIntRateCode(String value);
	
	/**
	 *  Returns the current value of the advIntRateCode property.
	 *  @return The value of the advIntRateCode property.
	 *  @see #setAdvIntRateCode
	 */
	@MetaData (size=2)	
	public String getAdvIntRateCode();
	
	/**
	 *  Sets a new value to the secIntRateCode property.  
	 *  @param value New value for secIntRateCode property.
	 *  @see #getSecIntRateCode
	 */
	public void setSecIntRateCode(String value);
	
	/**
	 *  Returns the current value of the secIntRateCode property.
	 *  @return The value of the secIntRateCode property.
	 *  @see #setSecIntRateCode
	 */
	@MetaData (size=2)	
	public String getSecIntRateCode();
	
	/**
	 *  Sets a new value to the agencyName property.  
	 *  @param value New value for agencyName property.
	 *  @see #getAgencyName
	 */
	public void setAgencyName(String value);
	
	/**
	 *  Returns the current value of the agencyName property.
	 *  @return The value of the agencyName property.
	 *  @see #setAgencyName
	 */
	@MetaData (size=80)	
	public String getAgencyName();
	
	/**
	 *  Sets a new value to the userArea1 property.  
	 *  @param value New value for userArea1 property.
	 *  @see #getUserArea1
	 */
	public void setUserArea1(String value);
	
	/**
	 *  Returns the current value of the userArea1 property.
	 *  @return The value of the userArea1 property.
	 *  @see #setUserArea1
	 */
	@MetaData (size=60)	
	public String getUserArea1();
	
	/**
	 *  Sets a new value to the userArea2 property.  
	 *  @param value New value for userArea2 property.
	 *  @see #getUserArea2
	 */
	public void setUserArea2(String value);
	
	/**
	 *  Returns the current value of the userArea2 property.
	 *  @return The value of the userArea2 property.
	 *  @see #setUserArea2
	 */
	@MetaData (size=60)	
	public String getUserArea2();
	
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
	 *  Sets a new value to the aprCounter property.  
	 *  @param value New value for aprCounter property.
	 *  @see #getAprCounter
	 */
	public void setAprCounter(Integer value);
	
	/**
	 *  Returns the current value of the aprCounter property.
	 *  @return The value of the aprCounter property.
	 *  @see #setAprCounter
	 */
	@MetaData (size=9)	
	public Integer getAprCounter();
	
	/**
	 *  Sets a new value to the dartTranslate property.  
	 *  @param value New value for dartTranslate property.
	 *  @see #getDartTranslate
	 */
	public void setDartTranslate(String value);
	
	/**
	 *  Returns the current value of the dartTranslate property.
	 *  @return The value of the dartTranslate property.
	 *  @see #setDartTranslate
	 */
	@MetaData (size=5)	
	public String getDartTranslate();
	
	/**
	 *  Sets a new value to the dartEffectiveDte property.  
	 *  @param value New value for dartEffectiveDte property.
	 *  @see #getDartEffectiveDte
	 */
	public void setDartEffectiveDte(Date value);
	
	/**
	 *  Returns the current value of the dartEffectiveDte property.
	 *  @return The value of the dartEffectiveDte property.
	 *  @see #setDartEffectiveDte
	 */
	public Date getDartEffectiveDte();
	
	/**
	 *  Sets a new value to the dartTerminDte property.  
	 *  @param value New value for dartTerminDte property.
	 *  @see #getDartTerminDte
	 */
	public void setDartTerminDte(Date value);
	
	/**
	 *  Returns the current value of the dartTerminDte property.
	 *  @return The value of the dartTerminDte property.
	 *  @see #setDartTerminDte
	 */
	public Date getDartTerminDte();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)	
	public Timestamp getTimeStamp();
	

}
