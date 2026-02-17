package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the FINRA table.
**/
public class FinraModelImpl 
	extends BaseBusinessObject
	implements FinraModel
{

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String stateCode;
	private String finraSeriesCode;
	private Date finraTermDt;
	private String licenseNumber;
	private Date finraEffDt;
	private String finraTermReason;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;

	/**
	   Creates a new FinraModelImpl object.
	**/
	public FinraModelImpl()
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
	   Creates a new FinraModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public FinraModelImpl(FinraModel model)
	{
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		stateCode = model.getStateCode();
		finraSeriesCode = model.getFinraSeriesCode();
		finraTermDt = model.getFinraTermDt();
		licenseNumber = model.getLicenseNumber();
		finraEffDt = model.getFinraEffDt();
		finraTermReason = model.getFinraTermReason();
		lastChgOperator = model.getLastChgOperator();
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
	 *  Sets a new value to the finraSeriesCode property.
	 *	@param value New value for finraSeriesCode property.
	 *  @see #getFinraSeriesCode
	 */
	public void setFinraSeriesCode(String value)
	{
		this.finraSeriesCode = value;
	}

	/**
	 *  Returns the current value of the finraSeriesCode property.
#renderdoc($columnData)
	 *	@return The value of the finraSeriesCode property.
	 *  @see #setFinraSeriesCode
	 */
	public String getFinraSeriesCode()
	{
		return this.finraSeriesCode;
	}	
	
	/**
	 *  Sets a new value to the finraTermDt property.
	 *	@param value New value for finraTermDt property.
	 *  @see #getFinraTermDt
	 */
	public void setFinraTermDt(Date value)
	{
		this.finraTermDt = value;
	}

	/**
	 *  Returns the current value of the finraTermDt property.
#renderdoc($columnData)
	 *	@return The value of the finraTermDt property.
	 *  @see #setFinraTermDt
	 */
	public Date getFinraTermDt()
	{
		return this.finraTermDt;
	}	
	
	/**
	 *  Sets a new value to the licenseNumber property.
	 *	@param value New value for licenseNumber property.
	 *  @see #getLicenseNumber
	 */
	public void setLicenseNumber(String value)
	{
		this.licenseNumber = value;
	}

	/**
	 *  Returns the current value of the licenseNumber property.
#renderdoc($columnData)
	 *	@return The value of the licenseNumber property.
	 *  @see #setLicenseNumber
	 */
	public String getLicenseNumber()
	{
		return this.licenseNumber;
	}	
	
	/**
	 *  Sets a new value to the finraEffDt property.
	 *	@param value New value for finraEffDt property.
	 *  @see #getFinraEffDt
	 */
	public void setFinraEffDt(Date value)
	{
		this.finraEffDt = value;
	}

	/**
	 *  Returns the current value of the finraEffDt property.
#renderdoc($columnData)
	 *	@return The value of the finraEffDt property.
	 *  @see #setFinraEffDt
	 */
	public Date getFinraEffDt()
	{
		return this.finraEffDt;
	}	
	
	/**
	 *  Sets a new value to the finraTermReason property.
	 *	@param value New value for finraTermReason property.
	 *  @see #getFinraTermReason
	 */
	public void setFinraTermReason(String value)
	{
		this.finraTermReason = value;
	}

	/**
	 *  Returns the current value of the finraTermReason property.
#renderdoc($columnData)
	 *	@return The value of the finraTermReason property.
	 *  @see #setFinraTermReason
	 */
	public String getFinraTermReason()
	{
		return this.finraTermReason;
	}	
	
	/**
	 *  Sets a new value to the lastChgOperator property.
	 *	@param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value)
	{
		this.lastChgOperator = value;
	}

	/**
	 *  Returns the current value of the lastChgOperator property.
#renderdoc($columnData)
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	public String getLastChgOperator()
	{
		return this.lastChgOperator;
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
		buf.append("\nfinraSeriesCode: ");
        buf.append(finraSeriesCode);
		buf.append("\nfinraTermDt: ");
        buf.append(finraTermDt);
		buf.append("\nlicenseNumber: ");
        buf.append(licenseNumber);
		buf.append("\nfinraEffDt: ");
        buf.append(finraEffDt);
		buf.append("\nfinraTermReason: ");
        buf.append(finraTermReason);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
