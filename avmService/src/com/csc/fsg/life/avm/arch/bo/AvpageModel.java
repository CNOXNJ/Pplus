package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AVPAGE table.
**/
public interface AvpageModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the pageKey property.  
	 *  @param value New value for pageKey property.
	 *  @see #getPageKey
	 */
	public void setPageKey(String value);
	
	/**
	 *  Returns the current value of the pageKey property.
     *
     *
	 *  @return The value of the pageKey property.
	 *  @see #setPageKey
	 */
	@MetaData (size=25)
	public String getPageKey();
	
	/**
	 *  Sets a new value to the pageId property.  
	 *  @param value New value for pageId property.
	 *  @see #getPageId
	 */
	public void setPageId(String value);
	
	/**
	 *  Returns the current value of the pageId property.
     *
     *
	 *  @return The value of the pageId property.
	 *  @see #setPageId
	 */
	@MetaData (size=100)
	public String getPageId();
	
	/**
	 *  Sets a new value to the pageDesc property.  
	 *  @param value New value for pageDesc property.
	 *  @see #getPageDesc
	 */
	public void setPageDesc(String value);
	
	/**
	 *  Returns the current value of the pageDesc property.
     *
     *
	 *  @return The value of the pageDesc property.
	 *  @see #setPageDesc
	 */
	@MetaData (size=70)
	public String getPageDesc();
	
	/**
	 *  Sets a new value to the applKey property.  
	 *  @param value New value for applKey property.
	 *  @see #getApplKey
	 */
	public void setApplKey(String value);
	
	/**
	 *  Returns the current value of the applKey property.
     *
     *
	 *  @return The value of the applKey property.
	 *  @see #setApplKey
	 */
	@MetaData (size=25)
	public String getApplKey();
	
	/**
	 *  Sets a new value to the lstChangedBy property.  
	 *  @param value New value for lstChangedBy property.
	 *  @see #getLstChangedBy
	 */
	public void setLstChangedBy(String value);
	
	/**
	 *  Returns the current value of the lstChangedBy property.
     *
     *
	 *  @return The value of the lstChangedBy property.
	 *  @see #setLstChangedBy
	 */
	@MetaData (size=10)
	public String getLstChangedBy();
	
	/**
	 *  Sets a new value to the lstChangeDate property.  
	 *  @param value New value for lstChangeDate property.
	 *  @see #getLstChangeDate
	 */
	public void setLstChangeDate(Date value);
	
	/**
	 *  Returns the current value of the lstChangeDate property.
	 *  @return The value of the lstChangeDate property.
	 *  @see #setLstChangeDate
	 */
	public Date getLstChangeDate();
	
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
