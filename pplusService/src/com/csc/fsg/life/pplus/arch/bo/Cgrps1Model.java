package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the CGRPS1 table.
**/
public interface Cgrps1Model 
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
	 *  Sets a new value to the compElement property.  
	 *  @param value New value for compElement property.
	 *  @see #getCompElement
	 */
	public void setCompElement(String value);
	
	/**
	 *  Returns the current value of the compElement property.
     *
     *
	 *  @return The value of the compElement property.
	 *  @see #setCompElement
	 */
	@MetaData (size=6)
	public String getCompElement();
	
	/**
	 *  Sets a new value to the groupPriority property.  
	 *  @param value New value for groupPriority property.
	 *  @see #getGroupPriority
	 */
	public void setGroupPriority(Integer value);
	
	/**
	 *  Returns the current value of the groupPriority property.
     *
     *
	 *  @return The value of the groupPriority property.
	 *  @see #setGroupPriority
	 */
	@MetaData (size=11)
	public Integer getGroupPriority();
	
	/**
	 *  Sets a new value to the distGroup property.  
	 *  @param value New value for distGroup property.
	 *  @see #getDistGroup
	 */
	public void setDistGroup(String value);
	
	/**
	 *  Returns the current value of the distGroup property.
     *
     *
	 *  @return The value of the distGroup property.
	 *  @see #setDistGroup
	 */
	@MetaData (size=6)
	public String getDistGroup();
	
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
