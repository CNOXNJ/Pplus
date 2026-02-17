package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the TOBDO table.
**/
public interface TobdoModel 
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
	 *  Sets a new value to the payNameCode property.  
	 *  @param value New value for payNameCode property.
	 *  @see #getPayNameCode
	 */
	public void setPayNameCode(String value);
	
	/**
	 *  Returns the current value of the payNameCode property.
	 *  @return The value of the payNameCode property.
	 *  @see #setPayNameCode
	 */
	@MetaData (size=1)	
	public String getPayNameCode();
	
	/**
	 *  Sets a new value to the effectiveDate property.  
	 *  @param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value);
	
	/**
	 *  Returns the current value of the effectiveDate property.
	 *  @return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate();
	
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
	@MetaData (size=8)	
	public String getUserArea();
	
	/**
	 *  Sets a new value to the plmaInd property.  
	 *  @param value New value for plmaInd property.
	 *  @see #getPlmaInd
	 */
	public void setPlmaInd(String value);
	
	/**
	 *  Returns the current value of the plmaInd property.
	 *  @return The value of the plmaInd property.
	 *  @see #setPlmaInd
	 */
	@MetaData (size=1)	
	public String getPlmaInd();
	
	/**
	 *  Sets a new value to the apptReqmtsInd property.  
	 *  @param value New value for apptReqmtsInd property.
	 *  @see #getApptReqmtsInd
	 */
	public void setApptReqmtsInd(String value);
	
	/**
	 *  Returns the current value of the apptReqmtsInd property.
	 *  @return The value of the apptReqmtsInd property.
	 *  @see #setApptReqmtsInd
	 */
	@MetaData (size=1)	
	public String getApptReqmtsInd();
	
	/**
	 *  Sets a new value to the licWindowsDays property.  
	 *  @param value New value for licWindowsDays property.
	 *  @see #getLicWindowsDays
	 */
	public void setLicWindowsDays(Integer value);
	
	/**
	 *  Returns the current value of the licWindowsDays property.
	 *  @return The value of the licWindowsDays property.
	 *  @see #setLicWindowsDays
	 */
	@MetaData (size=5)	
	public Integer getLicWindowsDays();
	
	/**
	 *  Sets a new value to the valSeverity property.  
	 *  @param value New value for valSeverity property.
	 *  @see #getValSeverity
	 */
	public void setValSeverity(String value);
	
	/**
	 *  Returns the current value of the valSeverity property.
	 *  @return The value of the valSeverity property.
	 *  @see #setValSeverity
	 */
	@MetaData (size=1)	
	public String getValSeverity();
	

}
