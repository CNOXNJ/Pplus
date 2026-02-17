package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the AVPFLD table.
**/
public class AvpfldModelImpl 
	extends BaseBusinessObject
	implements AvpfldModel
{

	private String pageKey;
	private String fieldName;
	private String envrnmntKey;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;

	/**
	   Creates a new AvpfldModelImpl object.
	**/
	public AvpfldModelImpl()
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
	   Creates a new AvpfldModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AvpfldModelImpl(AvpfldModel model)
	{
		pageKey = model.getPageKey();
		fieldName = model.getFieldName();
		envrnmntKey = model.getEnvrnmntKey();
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
	 *  Sets a new value to the fieldName property.
	 *	@param value New value for fieldName property.
	 *  @see #getFieldName
	 */
	public void setFieldName(String value)
	{
		this.fieldName = value;
	}

	/**
	 *  Returns the current value of the fieldName property.
     *
     *
	 *	@return The value of the fieldName property.
	 *  @see #setFieldName
	 */
@MetaData (size=80)
	public String getFieldName()
	{
		return this.fieldName;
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
		buf.append("\nfieldName: ");
        buf.append(fieldName);
		buf.append("\nenvrnmntKey: ");
        buf.append(envrnmntKey);
		buf.append("\nlstChangedBy: ");
        buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
        buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
