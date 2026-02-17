package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the CONTED table.
**/
public interface ContedModel 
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
	 *  Sets a new value to the productTraining property.  
	 *  @param value New value for productTraining property.
	 *  @see #getProductTraining
	 */
	public void setProductTraining(String value);
	
	/**
	 *  Returns the current value of the productTraining property.
	 *  @return The value of the productTraining property.
	 *  @see #setProductTraining
	 */
	@MetaData (size=6)	
	public String getProductTraining();
	
	/**
	 *  Sets a new value to the ceuEffectiveDt property.  
	 *  @param value New value for ceuEffectiveDt property.
	 *  @see #getCeuEffectiveDt
	 */
	public void setCeuEffectiveDt(Date value);
	
	/**
	 *  Returns the current value of the ceuEffectiveDt property.
	 *  @return The value of the ceuEffectiveDt property.
	 *  @see #setCeuEffectiveDt
	 */
	public Date getCeuEffectiveDt();
	
	/**
	 *  Sets a new value to the ceuExpirationDt property.  
	 *  @param value New value for ceuExpirationDt property.
	 *  @see #getCeuExpirationDt
	 */
	public void setCeuExpirationDt(Date value);
	
	/**
	 *  Returns the current value of the ceuExpirationDt property.
	 *  @return The value of the ceuExpirationDt property.
	 *  @see #setCeuExpirationDt
	 */
	public Date getCeuExpirationDt();
	
	/**
	 *  Sets a new value to the courseHours property.  
	 *  @param value New value for courseHours property.
	 *  @see #getCourseHours
	 */
	public void setCourseHours(Integer value);
	
	/**
	 *  Returns the current value of the courseHours property.
	 *  @return The value of the courseHours property.
	 *  @see #setCourseHours
	 */
	@MetaData (size=5)	
	public Integer getCourseHours();
	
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
// SHK
	@MetaData (size=20)	
	public String getCourseNumber();
	public void setCourseNumber(String value);
// SHK
}
