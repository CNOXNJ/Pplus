package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.sql.Timestamp;

import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AVCACHE table.
**/
public interface AvcacheModel 
	extends UserContextAware{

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
	 *  Sets a new value to the cacheind property.  
	 *  @param value New value for cacheind property.
	 *  @see #getCacheind
	 */
	public void setCacheind(Long value);
	
	/**
	 *  Returns the current value of the cacheind property.
     *
	 *  @return The value of the cacheind property.
	 *  @see #setCacheind
	 */
	public Long getCacheind();
	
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
