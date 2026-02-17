package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the APPTCTY table.
**/
public class ApptctyModelImpl 
	extends BaseBusinessObject
	implements ApptctyModel
{

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String stateCode;
	private String statCompanyCode;
	private String apptType;
	private String countyCode;
	private Date countyTermDt;
	private Date countyEffDt;
	private String countyStatus;
	private String countyTermReason;
	private String lastChangeOper;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;

	/**
	   Creates a new ApptctyModelImpl object.
	**/
	public ApptctyModelImpl()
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
	   Creates a new ApptctyModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public ApptctyModelImpl(ApptctyModel model)
	{
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		stateCode = model.getStateCode();
		statCompanyCode = model.getStatCompanyCode();
		apptType = model.getApptType();
		countyCode = model.getCountyCode();
		countyTermDt = model.getCountyTermDt();
		countyEffDt = model.getCountyEffDt();
		countyStatus = model.getCountyStatus();
		countyTermReason = model.getCountyTermReason();
		lastChangeOper = model.getLastChangeOper();
		lastChangeDte = model.getLastChangeDte();
		userArea = model.getUserArea();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value)
	{
		this.mstrCompanyCode = value;
	}

	/**
	 *  Returns the current value of the mstrCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	public String getMstrCompanyCode()
	{
		return this.mstrCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the mstrAgentId property.
	 *	@param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value)
	{
		this.mstrAgentId = value;
	}

	/**
	 *  Returns the current value of the mstrAgentId property.
#renderdoc($columnData)
	 *	@return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	public String getMstrAgentId()
	{
		return this.mstrAgentId;
	}	
	
	/**
	 *  Sets a new value to the stateCode property.
	 *	@param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value)
	{
		this.stateCode = value;
	}

	/**
	 *  Returns the current value of the stateCode property.
#renderdoc($columnData)
	 *	@return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	public String getStateCode()
	{
		return this.stateCode;
	}	
	
	/**
	 *  Sets a new value to the statCompanyCode property.
	 *	@param value New value for statCompanyCode property.
	 *  @see #getStatCompanyCode
	 */
	public void setStatCompanyCode(String value)
	{
		this.statCompanyCode = value;
	}

	/**
	 *  Returns the current value of the statCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the statCompanyCode property.
	 *  @see #setStatCompanyCode
	 */
	public String getStatCompanyCode()
	{
		return this.statCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the apptType property.
	 *	@param value New value for apptType property.
	 *  @see #getApptType
	 */
	public void setApptType(String value)
	{
		this.apptType = value;
	}

	/**
	 *  Returns the current value of the apptType property.
#renderdoc($columnData)
	 *	@return The value of the apptType property.
	 *  @see #setApptType
	 */
	public String getApptType()
	{
		return this.apptType;
	}	
	
	/**
	 *  Sets a new value to the countyCode property.
	 *	@param value New value for countyCode property.
	 *  @see #getCountyCode
	 */
	public void setCountyCode(String value)
	{
		this.countyCode = value;
	}

	/**
	 *  Returns the current value of the countyCode property.
#renderdoc($columnData)
	 *	@return The value of the countyCode property.
	 *  @see #setCountyCode
	 */
	public String getCountyCode()
	{
		return this.countyCode;
	}	
	
	/**
	 *  Sets a new value to the countyTermDt property.
	 *	@param value New value for countyTermDt property.
	 *  @see #getCountyTermDt
	 */
	public void setCountyTermDt(Date value)
	{
		this.countyTermDt = value;
	}

	/**
	 *  Returns the current value of the countyTermDt property.
#renderdoc($columnData)
	 *	@return The value of the countyTermDt property.
	 *  @see #setCountyTermDt
	 */
	public Date getCountyTermDt()
	{
		return this.countyTermDt;
	}	
	
	/**
	 *  Sets a new value to the countyEffDt property.
	 *	@param value New value for countyEffDt property.
	 *  @see #getCountyEffDt
	 */
	public void setCountyEffDt(Date value)
	{
		this.countyEffDt = value;
	}

	/**
	 *  Returns the current value of the countyEffDt property.
#renderdoc($columnData)
	 *	@return The value of the countyEffDt property.
	 *  @see #setCountyEffDt
	 */
	public Date getCountyEffDt()
	{
		return this.countyEffDt;
	}	
	
	/**
	 *  Sets a new value to the countyStatus property.
	 *	@param value New value for countyStatus property.
	 *  @see #getCountyStatus
	 */
	public void setCountyStatus(String value)
	{
		this.countyStatus = value;
	}

	/**
	 *  Returns the current value of the countyStatus property.
#renderdoc($columnData)
	 *	@return The value of the countyStatus property.
	 *  @see #setCountyStatus
	 */
	public String getCountyStatus()
	{
		return this.countyStatus;
	}	
	
	/**
	 *  Sets a new value to the countyTermReason property.
	 *	@param value New value for countyTermReason property.
	 *  @see #getCountyTermReason
	 */
	public void setCountyTermReason(String value)
	{
		this.countyTermReason = value;
	}

	/**
	 *  Returns the current value of the countyTermReason property.
#renderdoc($columnData)
	 *	@return The value of the countyTermReason property.
	 *  @see #setCountyTermReason
	 */
	public String getCountyTermReason()
	{
		return this.countyTermReason;
	}	
	
	/**
	 *  Sets a new value to the lastChangeOper property.
	 *	@param value New value for lastChangeOper property.
	 *  @see #getLastChangeOper
	 */
	public void setLastChangeOper(String value)
	{
		this.lastChangeOper = value;
	}

	/**
	 *  Returns the current value of the lastChangeOper property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeOper property.
	 *  @see #setLastChangeOper
	 */
	public String getLastChangeOper()
	{
		return this.lastChangeOper;
	}	
	
	/**
	 *  Sets a new value to the lastChangeDte property.
	 *	@param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value)
	{
		this.lastChangeDte = value;
	}

	/**
	 *  Returns the current value of the lastChangeDte property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
	}	
	
	/**
	 *  Sets a new value to the userArea property.
	 *	@param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value)
	{
		this.userArea = value;
	}

	/**
	 *  Returns the current value of the userArea property.
#renderdoc($columnData)
	 *	@return The value of the userArea property.
	 *  @see #setUserArea
	 */
	public String getUserArea()
	{
		return this.userArea;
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
#renderdoc($columnData)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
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
		buf.append("\nmstrCompanyCode: ");
        buf.append(mstrCompanyCode);
		buf.append("\nmstrAgentId: ");
        buf.append(mstrAgentId);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\nstatCompanyCode: ");
        buf.append(statCompanyCode);
		buf.append("\napptType: ");
        buf.append(apptType);
		buf.append("\ncountyCode: ");
        buf.append(countyCode);
		buf.append("\ncountyTermDt: ");
        buf.append(countyTermDt);
		buf.append("\ncountyEffDt: ");
        buf.append(countyEffDt);
		buf.append("\ncountyStatus: ");
        buf.append(countyStatus);
		buf.append("\ncountyTermReason: ");
        buf.append(countyTermReason);
		buf.append("\nlastChangeOper: ");
        buf.append(lastChangeOper);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
