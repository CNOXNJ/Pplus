package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the AVPAGE table.
**/
public class AvpageModelImpl 
	extends BaseBusinessObject
	implements AvpageModel
{

	private String pageKey;
	private String pageId;
	private String pageDesc;
	private String applKey;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;

	/**
	   Creates a new AvpageModelImpl object.
	**/
	public AvpageModelImpl()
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
	   Creates a new AvpageModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AvpageModelImpl(AvpageModel model)
	{
		pageKey = model.getPageKey();
		pageId = model.getPageId();
		pageDesc = model.getPageDesc();
		applKey = model.getApplKey();
		lstChangedBy = model.getLstChangedBy();
		lstChangeDate = model.getLstChangeDate();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the pageKey property.
	 *	@param value New value for pageKey property.
	 *  @see #getPageKey
	 */
	public void setPageKey(String value)
	{
		this.pageKey = value;
	}

	/**
	 *  Returns the current value of the pageKey property.
     *
     *
	 *	@return The value of the pageKey property.
	 *  @see #setPageKey
	 */
@MetaData (size=25)
	public String getPageKey()
	{
		return this.pageKey;
	}	
	
	/**
	 *  Sets a new value to the pageId property.
	 *	@param value New value for pageId property.
	 *  @see #getPageId
	 */
	public void setPageId(String value)
	{
		this.pageId = value;
	}

	/**
	 *  Returns the current value of the pageId property.
     *
     *
	 *	@return The value of the pageId property.
	 *  @see #setPageId
	 */
@MetaData (size=100)
	public String getPageId()
	{
		return this.pageId;
	}	
	
	/**
	 *  Sets a new value to the pageDesc property.
	 *	@param value New value for pageDesc property.
	 *  @see #getPageDesc
	 */
	public void setPageDesc(String value)
	{
		this.pageDesc = value;
	}

	/**
	 *  Returns the current value of the pageDesc property.
     *
     *
	 *	@return The value of the pageDesc property.
	 *  @see #setPageDesc
	 */
@MetaData (size=70)
	public String getPageDesc()
	{
		return this.pageDesc;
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
	 *  Sets a new value to the lstChangedBy property.
	 *	@param value New value for lstChangedBy property.
	 *  @see #getLstChangedBy
	 */
	public void setLstChangedBy(String value)
	{
		this.lstChangedBy = value;
	}

	/**
	 *  Returns the current value of the lstChangedBy property.
     *
     *
	 *	@return The value of the lstChangedBy property.
	 *  @see #setLstChangedBy
	 */
@MetaData (size=10)
	public String getLstChangedBy()
	{
		return this.lstChangedBy;
	}	
	
	/**
	 *  Sets a new value to the lstChangeDate property.
	 *	@param value New value for lstChangeDate property.
	 *  @see #getLstChangeDate
	 */
	public void setLstChangeDate(Date value)
	{
		this.lstChangeDate = value;
	}

	/**
	 *  Returns the current value of the lstChangeDate property.
	 *	@return The value of the lstChangeDate property.
	 *  @see #setLstChangeDate
	 */
	public Date getLstChangeDate()
	{
		return this.lstChangeDate;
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
		buf.append("\npageKey: ");
        buf.append(pageKey);
		buf.append("\npageId: ");
        buf.append(pageId);
		buf.append("\npageDesc: ");
        buf.append(pageDesc);
		buf.append("\napplKey: ");
        buf.append(applKey);
		buf.append("\nlstChangedBy: ");
        buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
        buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
