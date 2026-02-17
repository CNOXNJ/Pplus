package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the AVAPPL table.
**/
public class AvcacheModelImpl 
	extends BaseBusinessObject
	implements AvcacheModel
{

	private String applKey;
	private Long cacheind;
	private Timestamp timeStamp;

	/**
	   Creates a new AvcacheModelImpl object.
	**/
	public AvcacheModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new AvapplModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AvcacheModelImpl(AvcacheModel model)
	{
		applKey = model.getApplKey();
		cacheind = model.getCacheind();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the applKey property.
	 *	@param value New value for applKey property.
	 *  @see #getApplKey
	 */
	public void setApplKey(String value)
	{
		this.applKey = value;
	}

	/**
	 *  Returns the current value of the applKey property.
     *
     *
	 *	@return The value of the applKey property.
	 *  @see #setApplKey
	 */
@MetaData (size=25)
	public String getApplKey()
	{
		return this.applKey;
	}	
	
	/**
	 *  Sets a new value to the cacheind property.
	 *	@param value New value for cacheind property.
	 *  @see #getCacheind
	 */
	public void setCacheind(Long value)
	{
		this.cacheind = value;
	}

	/**
	 *  Returns the current value of the cacheind property.
     *
     *
	 *	@return The value of the cacheind property.
	 *  @see #setCacheind
	 */
@MetaData (size=15)
	public Long getCacheind()
	{
		return this.cacheind;
	}	
	
	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *  Returns the current value of the timeStamp property.
     *
     *
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
@MetaData (size=26)
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	
	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\napplKey: ");
        buf.append(applKey);
		buf.append("\ncacheind: ");
        buf.append(cacheind);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
