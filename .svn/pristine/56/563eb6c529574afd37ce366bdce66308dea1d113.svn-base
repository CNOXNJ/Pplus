package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the AVRNG table.
**/
public class AvrngModelImpl 
	extends BaseBusinessObject
	implements AvrngModel
{

	private String fieldKey;
	private String allrngKey;
	private Double minValue;
	private Double maxValue;
	private String allrngProject = "";
	private String allrngStatus;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;
	private Integer cacheind;

	/**
	   Creates a new AvrngModelImpl object.
	**/
	public AvrngModelImpl()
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
	   Creates a new AvrngModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AvrngModelImpl(AvrngModel model)
	{
		fieldKey = model.getFieldKey();
		allrngKey = model.getAllrngKey();
		minValue = model.getMinValue();
		maxValue = model.getMaxValue();
		allrngProject = model.getAllrngProject();
		allrngStatus = model.getAllrngStatus();
		lstChangedBy = model.getLstChangedBy();
		lstChangeDate = model.getLstChangeDate();
		timeStamp = model.getTimeStamp();
		cacheind = model.getCacheind();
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
	 *  Sets a new value to the allrngKey property.
	 *	@param value New value for allrngKey property.
	 *  @see #getAllrngKey
	 */
	public void setAllrngKey(String value)
	{
		this.allrngKey = value;
	}

	/**
	 *  Returns the current value of the allrngKey property.
     *
     *
	 *	@return The value of the allrngKey property.
	 *  @see #setAllrngKey
	 */
@MetaData (size=25)
	public String getAllrngKey()
	{
		return this.allrngKey;
	}	
	
	/**
	 *  Sets a new value to the minValue property.
	 *	@param value New value for minValue property.
	 *  @see #getMinValue
	 */
	public void setMinValue(Double value)
	{
		this.minValue = value;
	}

	/**
	 *  Returns the current value of the minValue property.
     *
     *
	 *	@return The value of the minValue property.
	 *  @see #setMinValue
	 */
@MetaData (size=27, scale=12)
	public Double getMinValue()
	{
		return this.minValue;
	}	
	
	/**
	 *  Sets a new value to the maxValue property.
	 *	@param value New value for maxValue property.
	 *  @see #getMaxValue
	 */
	public void setMaxValue(Double value)
	{
		this.maxValue = value;
	}

	/**
	 *  Returns the current value of the maxValue property.
     *
     *
	 *	@return The value of the maxValue property.
	 *  @see #setMaxValue
	 */
@MetaData (size=27, scale=12)
	public Double getMaxValue()
	{
		return this.maxValue;
	}	
	
	/**
	 *  Sets a new value to the allrngProject property.
	 *	@param value New value for allrngProject property.
	 *  @see #getAllrngProject
	 */
	public void setAllrngProject(String value)
	{
		this.allrngProject = value;
	}

	/**
	 *  Returns the current value of the allrngProject property.
     *
     *
	 *	@return The value of the allrngProject property.
	 *  @see #setAllrngProject
	 */
@MetaData (size=15)
	public String getAllrngProject()
	{
		return this.allrngProject;
	}	
	
	/**
	 *  Sets a new value to the allrngStatus property.
	 *	@param value New value for allrngStatus property.
	 *  @see #getAllrngStatus
	 */
	public void setAllrngStatus(String value)
	{
		this.allrngStatus = value;
	}

	/**
	 *  Returns the current value of the allrngStatus property.
     *
     *
	 *	@return The value of the allrngStatus property.
	 *  @see #setAllrngStatus
	 */
@MetaData (size=1)
	public String getAllrngStatus()
	{
		return this.allrngStatus;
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
	 *  Sets a new value to the cacheind property.
	 *	@param value New value for cacheind property.
	 *  @see #getCacheind
	 */
	public void setCacheind(Integer value)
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
@MetaData (size=20)
	public Integer getCacheind()
	{
		return this.cacheind;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nfieldKey: ");
        buf.append(fieldKey);
		buf.append("\nallrngKey: ");
        buf.append(allrngKey);
		buf.append("\nminValue: ");
        buf.append(minValue);
		buf.append("\nmaxValue: ");
        buf.append(maxValue);
		buf.append("\nallrngProject: ");
        buf.append(allrngProject);
		buf.append("\nallrngStatus: ");
        buf.append(allrngStatus);
		buf.append("\nlstChangedBy: ");
        buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
        buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\ncacheind: ");
        buf.append(cacheind);
        return buf.toString();
    }
}
