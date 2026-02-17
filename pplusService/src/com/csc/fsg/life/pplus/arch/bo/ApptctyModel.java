package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the APPTCTY table.
**/
public interface ApptctyModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the mstrCompanyCode property.  
	 *  @param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value);
	
	/**
	 *  Returns the current value of the mstrCompanyCode property.
	 *  @return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	@MetaData (size=3)	
	public String getMstrCompanyCode();
	
	/**
	 *  Sets a new value to the mstrAgentId property.  
	 *  @param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value);
	
	/**
	 *  Returns the current value of the mstrAgentId property.
	 *  @return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	@MetaData (size=10)	
	public String getMstrAgentId();
	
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
	 *  Sets a new value to the countyCode property.  
	 *  @param value New value for countyCode property.
	 *  @see #getCountyCode
	 */
	public void setCountyCode(String value);
	
	/**
	 *  Returns the current value of the countyCode property.
	 *  @return The value of the countyCode property.
	 *  @see #setCountyCode
	 */
	@MetaData (size=6)	
	public String getCountyCode();
	
	/**
	 *  Sets a new value to the countyTermDt property.  
	 *  @param value New value for countyTermDt property.
	 *  @see #getCountyTermDt
	 */
	public void setCountyTermDt(Date value);
	
	/**
	 *  Returns the current value of the countyTermDt property.
	 *  @return The value of the countyTermDt property.
	 *  @see #setCountyTermDt
	 */
	public Date getCountyTermDt();
	
	/**
	 *  Sets a new value to the countyEffDt property.  
	 *  @param value New value for countyEffDt property.
	 *  @see #getCountyEffDt
	 */
	public void setCountyEffDt(Date value);
	
	/**
	 *  Returns the current value of the countyEffDt property.
	 *  @return The value of the countyEffDt property.
	 *  @see #setCountyEffDt
	 */
	public Date getCountyEffDt();
	
	/**
	 *  Sets a new value to the countyStatus property.  
	 *  @param value New value for countyStatus property.
	 *  @see #getCountyStatus
	 */
	public void setCountyStatus(String value);
	
	/**
	 *  Returns the current value of the countyStatus property.
	 *  @return The value of the countyStatus property.
	 *  @see #setCountyStatus
	 */
	@MetaData (size=1)	
	public String getCountyStatus();
	
	/**
	 *  Sets a new value to the countyTermReason property.  
	 *  @param value New value for countyTermReason property.
	 *  @see #getCountyTermReason
	 */
	public void setCountyTermReason(String value);
	
	/**
	 *  Returns the current value of the countyTermReason property.
	 *  @return The value of the countyTermReason property.
	 *  @see #setCountyTermReason
	 */
	@MetaData (size=2)	
	public String getCountyTermReason();
	
	/**
	 *  Sets a new value to the lastChangeOper property.  
	 *  @param value New value for lastChangeOper property.
	 *  @see #getLastChangeOper
	 */
	public void setLastChangeOper(String value);
	
	/**
	 *  Returns the current value of the lastChangeOper property.
	 *  @return The value of the lastChangeOper property.
	 *  @see #setLastChangeOper
	 */
	@MetaData (size=8)	
	public String getLastChangeOper();
	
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
	 *  Sets a new value to the userArea property.  
	 *  @param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value);
	
	/**
	 *  Returns the current value of the userArea property.
	 *  @return The value of the userArea property.
	 *  @see #setUserArea
	 */
	@MetaData (size=60)	
	public String getUserArea();
	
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
