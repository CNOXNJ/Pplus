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
public class AvapplModelImpl 
	extends BaseBusinessObject
	implements AvapplModel
{

	private String applKey;
	private String applId;
	private String applDesc;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;

	/**
	   Creates a new AvapplModelImpl object.
	**/
	public AvapplModelImpl()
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
	public AvapplModelImpl(AvapplModel model)
	{
		applKey = model.getApplKey();
		applId = model.getApplId();
		applDesc = model.getApplDesc();
		lstChangedBy = model.getLstChangedBy();
		lstChangeDate = model.getLstChangeDate();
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
	 *  Sets a new value to the applId property.
	 *	@param value New value for applId property.
	 *  @see #getApplId
	 */
	public void setApplId(String value)
	{
		this.applId = value;
	}

	/**
	 *  Returns the current value of the applId property.
     *
     *
	 *	@return The value of the applId property.
	 *  @see #setApplId
	 */
@MetaData (size=15)
	public String getApplId()
	{
		return this.applId;
	}	
	
	/**
	 *  Sets a new value to the applDesc property.
	 *	@param value New value for applDesc property.
	 *  @see #getApplDesc
	 */
	public void setApplDesc(String value)
	{
		this.applDesc = value;
	}

	/**
	 *  Returns the current value of the applDesc property.
     *
     *
	 *	@return The value of the applDesc property.
	 *  @see #setApplDesc
	 */
@MetaData (size=60)
	public String getApplDesc()
	{
		return this.applDesc;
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
		buf.append("\napplKey: ");
        buf.append(applKey);
		buf.append("\napplId: ");
        buf.append(applId);
		buf.append("\napplDesc: ");
        buf.append(applDesc);
		buf.append("\nlstChangedBy: ");
        buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
        buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
