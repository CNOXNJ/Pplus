package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the LICENSE table.
**/
public class LicenseModelImpl 
	extends BaseBusinessObject
	implements LicenseModel
{

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String stateCode;
	private String licenseType;
	private String licenseNumber;
	private String corporateAgentId;
	private String countryCode;
	private String residentInd;
	private Date licExpirationDte;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;

	/**
	   Creates a new LicenseModelImpl object.
	**/
	public LicenseModelImpl()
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
	   Creates a new LicenseModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public LicenseModelImpl(LicenseModel model)
	{
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		stateCode = model.getStateCode();
		licenseType = model.getLicenseType();
		licenseNumber = model.getLicenseNumber();
		corporateAgentId = model.getCorporateAgentId();
		countryCode = model.getCountryCode();
		residentInd = model.getResidentInd();
		licExpirationDte = model.getLicExpirationDte();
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
	 *  Sets a new value to the licenseType property.
	 *	@param value New value for licenseType property.
	 *  @see #getLicenseType
	 */
	public void setLicenseType(String value)
	{
		this.licenseType = value;
	}

	/**
	 *  Returns the current value of the licenseType property.
#renderdoc($columnData)
	 *	@return The value of the licenseType property.
	 *  @see #setLicenseType
	 */
	public String getLicenseType()
	{
		return this.licenseType;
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
	 *  Sets a new value to the corporateAgentId property.
	 *	@param value New value for corporateAgentId property.
	 *  @see #getCorporateAgentId
	 */
	public void setCorporateAgentId(String value)
	{
		this.corporateAgentId = value;
	}

	/**
	 *  Returns the current value of the corporateAgentId property.
#renderdoc($columnData)
	 *	@return The value of the corporateAgentId property.
	 *  @see #setCorporateAgentId
	 */
	public String getCorporateAgentId()
	{
		return this.corporateAgentId;
	}	
	
	/**
	 *  Sets a new value to the countryCode property.
	 *	@param value New value for countryCode property.
	 *  @see #getCountryCode
	 */
	public void setCountryCode(String value)
	{
		this.countryCode = value;
	}

	/**
	 *  Returns the current value of the countryCode property.
#renderdoc($columnData)
	 *	@return The value of the countryCode property.
	 *  @see #setCountryCode
	 */
	public String getCountryCode()
	{
		return this.countryCode;
	}	
	
	/**
	 *  Sets a new value to the residentInd property.
	 *	@param value New value for residentInd property.
	 *  @see #getResidentInd
	 */
	public void setResidentInd(String value)
	{
		this.residentInd = value;
	}

	/**
	 *  Returns the current value of the residentInd property.
#renderdoc($columnData)
	 *	@return The value of the residentInd property.
	 *  @see #setResidentInd
	 */
	public String getResidentInd()
	{
		return this.residentInd;
	}	
	
	/**
	 *  Sets a new value to the licExpirationDte property.
	 *	@param value New value for licExpirationDte property.
	 *  @see #getLicExpirationDte
	 */
	public void setLicExpirationDte(Date value)
	{
		this.licExpirationDte = value;
	}

	/**
	 *  Returns the current value of the licExpirationDte property.
#renderdoc($columnData)
	 *	@return The value of the licExpirationDte property.
	 *  @see #setLicExpirationDte
	 */
	public Date getLicExpirationDte()
	{
		return this.licExpirationDte;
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
		buf.append("\nlicenseType: ");
        buf.append(licenseType);
		buf.append("\nlicenseNumber: ");
        buf.append(licenseNumber);
		buf.append("\ncorporateAgentId: ");
        buf.append(corporateAgentId);
		buf.append("\ncountryCode: ");
        buf.append(countryCode);
		buf.append("\nresidentInd: ");
        buf.append(residentInd);
		buf.append("\nlicExpirationDte: ");
        buf.append(licExpirationDte);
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
