package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the AVENV table.
**/
public class AvenvModelImpl 
	extends BaseBusinessObject
	implements AvenvModel
{

	private String envrnmntKey;
	private String envrnmntId;
	private String envrnmntDesc;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;

	/**
	   Creates a new AvenvModelImpl object.
	**/
	public AvenvModelImpl()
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
	   Creates a new AvenvModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AvenvModelImpl(AvenvModel model)
	{
		envrnmntKey = model.getEnvrnmntKey();
		envrnmntId = model.getEnvrnmntId();
		envrnmntDesc = model.getEnvrnmntDesc();
		lstChangedBy = model.getLstChangedBy();
		lstChangeDate = model.getLstChangeDate();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the envrnmntKey property.
	 *	@param value New value for envrnmntKey property.
	 *  @see #getEnvrnmntKey
	 */
	public void setEnvrnmntKey(String value)
	{
		this.envrnmntKey = value;
	}

	/**
	 *  Returns the current value of the envrnmntKey property.
     *
     *
	 *	@return The value of the envrnmntKey property.
	 *  @see #setEnvrnmntKey
	 */
@MetaData (size=25)
	public String getEnvrnmntKey()
	{
		return this.envrnmntKey;
	}	
	
	/**
	 *  Sets a new value to the envrnmntId property.
	 *	@param value New value for envrnmntId property.
	 *  @see #getEnvrnmntId
	 */
	public void setEnvrnmntId(String value)
	{
		this.envrnmntId = value;
	}

	/**
	 *  Returns the current value of the envrnmntId property.
     *
     *
	 *	@return The value of the envrnmntId property.
	 *  @see #setEnvrnmntId
	 */
@MetaData (size=33)
	public String getEnvrnmntId()
	{
		return this.envrnmntId;
	}	
	
	/**
	 *  Sets a new value to the envrnmntDesc property.
	 *	@param value New value for envrnmntDesc property.
	 *  @see #getEnvrnmntDesc
	 */
	public void setEnvrnmntDesc(String value)
	{
		this.envrnmntDesc = value;
	}

	/**
	 *  Returns the current value of the envrnmntDesc property.
     *
     *
	 *	@return The value of the envrnmntDesc property.
	 *  @see #setEnvrnmntDesc
	 */
@MetaData (size=60)
	public String getEnvrnmntDesc()
	{
		return this.envrnmntDesc;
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
		buf.append("\nenvrnmntKey: ");
        buf.append(envrnmntKey);
		buf.append("\nenvrnmntId: ");
        buf.append(envrnmntId);
		buf.append("\nenvrnmntDesc: ");
        buf.append(envrnmntDesc);
		buf.append("\nlstChangedBy: ");
        buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
        buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
