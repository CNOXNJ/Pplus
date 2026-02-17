package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the AVFLD table.
**/
public class AvfldModelImpl 
	extends BaseBusinessObject
	implements AvfldModel
{

	private String fieldKey;
	private String fieldName;
	private String fieldDesc;
	private String fieldType;
	private String listDefault;
	private Double rangeDefault;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;

	/**
	   Creates a new AvfldModelImpl object.
	**/
	public AvfldModelImpl()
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
	   Creates a new AvfldModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AvfldModelImpl(AvfldModel model)
	{
		fieldKey = model.getFieldKey();
		fieldName = model.getFieldName();
		fieldDesc = model.getFieldDesc();
		fieldType = model.getFieldType();
		listDefault = model.getListDefault();
		rangeDefault = model.getRangeDefault();
		lstChangedBy = model.getLstChangedBy();
		lstChangeDate = model.getLstChangeDate();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the fieldKey property.
	 *	@param value New value for fieldKey property.
	 *  @see #getFieldKey
	 */
	public void setFieldKey(String value)
	{
		this.fieldKey = value;
	}

	/**
	 *  Returns the current value of the fieldKey property.
     *
     *
	 *	@return The value of the fieldKey property.
	 *  @see #setFieldKey
	 */
@MetaData (size=25)
	public String getFieldKey()
	{
		return this.fieldKey;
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
	 *  Sets a new value to the fieldDesc property.
	 *	@param value New value for fieldDesc property.
	 *  @see #getFieldDesc
	 */
	public void setFieldDesc(String value)
	{
		this.fieldDesc = value;
	}

	/**
	 *  Returns the current value of the fieldDesc property.
     *
     *
	 *	@return The value of the fieldDesc property.
	 *  @see #setFieldDesc
	 */
@MetaData (size=60)
	public String getFieldDesc()
	{
		return this.fieldDesc;
	}	
	
	/**
	 *  Sets a new value to the fieldType property.
	 *	@param value New value for fieldType property.
	 *  @see #getFieldType
	 */
	public void setFieldType(String value)
	{
		this.fieldType = value;
	}

	/**
	 *  Returns the current value of the fieldType property.
     *
     *
	 *	@return The value of the fieldType property.
	 *  @see #setFieldType
	 */
@MetaData (size=1)
	public String getFieldType()
	{
		return this.fieldType;
	}	
	
	/**
	 *  Sets a new value to the listDefault property.
	 *	@param value New value for listDefault property.
	 *  @see #getListDefault
	 */
	public void setListDefault(String value)
	{
		this.listDefault = value;
	}

	/**
	 *  Returns the current value of the listDefault property.
     *
     *
	 *	@return The value of the listDefault property.
	 *  @see #setListDefault
	 */
@MetaData (size=25)
	public String getListDefault()
	{
		return this.listDefault;
	}	
	
    /**
     * Get the value of listDefault
     */
    public String getListDefaultEncoded()
    {
        if (listDefault != null && listDefault.trim().length() == 0)
            return AvvalModel.SPACE_VALUE;
        
        return this.listDefault;
    }

    /**
     * Set the value of listDefault
     */
    public void setListDefaultEncoded(String listDefault)
    {
        if (listDefault != null && listDefault.equals(AvvalModel.SPACE_VALUE))
            this.listDefault = " ";
        else
            this.listDefault = listDefault;
    }

	/**
	 *  Sets a new value to the rangeDefault property.
	 *	@param value New value for rangeDefault property.
	 *  @see #getRangeDefault
	 */
	public void setRangeDefault(Double value)
	{
		this.rangeDefault = value;
	}

	/**
	 *  Returns the current value of the rangeDefault property.
     *
     *
	 *	@return The value of the rangeDefault property.
	 *  @see #setRangeDefault
	 */
@MetaData (size=27, scale=12)
	public Double getRangeDefault()
	{
		return this.rangeDefault;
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
		buf.append("\nfieldKey: ");
        buf.append(fieldKey);
		buf.append("\nfieldName: ");
        buf.append(fieldName);
		buf.append("\nfieldDesc: ");
        buf.append(fieldDesc);
		buf.append("\nfieldType: ");
        buf.append(fieldType);
		buf.append("\nlistDefault: ");
        buf.append(listDefault);
		buf.append("\nrangeDefault: ");
        buf.append(rangeDefault);
		buf.append("\nlstChangedBy: ");
        buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
        buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
