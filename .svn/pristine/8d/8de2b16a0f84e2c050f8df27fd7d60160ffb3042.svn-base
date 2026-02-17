package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the ADDR table.
**/
public class AddrModelImpl 
	extends BaseBusinessObject
	implements AddrModel
{

	private String companyCode;
	private String addressId;
	private Integer recordType;
	private Integer addressType;
	private String physicalRefer;
	private Date effectiveDate;
	private String lastChgOperator;
	private Date lastChgDate;
	private String addressLine1;
	private String addressLine2;
	private String addressLine3;
	private String addressLine4;
	private String cityCode;
	private String stateCode;
	private String zipPostalCode;
	private String countryCode;
	private String referCompCode;
	private String referAddressId;
	private Integer referRecordType;
	private Integer referAddressType;
	private Timestamp timeStamp;

	/**
	   Creates a new AddrModelImpl object.
	**/
	public AddrModelImpl()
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
	   Creates a new AddrModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AddrModelImpl(AddrModel model)
	{
		companyCode = model.getCompanyCode();
		addressId = model.getAddressId();
		recordType = model.getRecordType();
		addressType = model.getAddressType();
		physicalRefer = model.getPhysicalRefer();
		effectiveDate = model.getEffectiveDate();
		lastChgOperator = model.getLastChgOperator();
		lastChgDate = model.getLastChgDate();
		addressLine1 = model.getAddressLine1();
		addressLine2 = model.getAddressLine2();
		addressLine3 = model.getAddressLine3();
		addressLine4 = model.getAddressLine4();
		cityCode = model.getCityCode();
		stateCode = model.getStateCode();
		zipPostalCode = model.getZipPostalCode();
		countryCode = model.getCountryCode();
		referCompCode = model.getReferCompCode();
		referAddressId = model.getReferAddressId();
		referRecordType = model.getReferRecordType();
		referAddressType = model.getReferAddressType();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the addressId property.
	 *	@param value New value for addressId property.
	 *  @see #getAddressId
	 */
	public void setAddressId(String value)
	{
		this.addressId = value;
	}

	/**
	 *  Returns the current value of the addressId property.
#renderdoc($columnData)
	 *	@return The value of the addressId property.
	 *  @see #setAddressId
	 */
	public String getAddressId()
	{
		return this.addressId;
	}	
	
	/**
	 *  Sets a new value to the recordType property.
	 *	@param value New value for recordType property.
	 *  @see #getRecordType
	 */
	public void setRecordType(Integer value)
	{
		this.recordType = value;
	}

	/**
	 *  Returns the current value of the recordType property.
#renderdoc($columnData)
	 *	@return The value of the recordType property.
	 *  @see #setRecordType
	 */
	public Integer getRecordType()
	{
		return this.recordType;
	}	
	
	/**
	 *  Sets a new value to the addressType property.
	 *	@param value New value for addressType property.
	 *  @see #getAddressType
	 */
	public void setAddressType(Integer value)
	{
		this.addressType = value;
	}

	/**
	 *  Returns the current value of the addressType property.
#renderdoc($columnData)
	 *	@return The value of the addressType property.
	 *  @see #setAddressType
	 */
	public Integer getAddressType()
	{
		return this.addressType;
	}	
	
	/**
	 *  Sets a new value to the physicalRefer property.
	 *	@param value New value for physicalRefer property.
	 *  @see #getPhysicalRefer
	 */
	public void setPhysicalRefer(String value)
	{
		this.physicalRefer = value;
	}

	/**
	 *  Returns the current value of the physicalRefer property.
#renderdoc($columnData)
	 *	@return The value of the physicalRefer property.
	 *  @see #setPhysicalRefer
	 */
	public String getPhysicalRefer()
	{
		return this.physicalRefer;
	}	
	
	/**
	 *  Sets a new value to the effectiveDate property.
	 *	@param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 *  Returns the current value of the effectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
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
	 *  Sets a new value to the lastChgDate property.
	 *	@param value New value for lastChgDate property.
	 *  @see #getLastChgDate
	 */
	public void setLastChgDate(Date value)
	{
		this.lastChgDate = value;
	}

	/**
	 *  Returns the current value of the lastChgDate property.
#renderdoc($columnData)
	 *	@return The value of the lastChgDate property.
	 *  @see #setLastChgDate
	 */
	public Date getLastChgDate()
	{
		return this.lastChgDate;
	}	
	
	/**
	 *  Sets a new value to the addressLine1 property.
	 *	@param value New value for addressLine1 property.
	 *  @see #getAddressLine1
	 */
	public void setAddressLine1(String value)
	{
		this.addressLine1 = value;
	}

	/**
	 *  Returns the current value of the addressLine1 property.
#renderdoc($columnData)
	 *	@return The value of the addressLine1 property.
	 *  @see #setAddressLine1
	 */
	public String getAddressLine1()
	{
		return this.addressLine1;
	}	
	
	/**
	 *  Sets a new value to the addressLine2 property.
	 *	@param value New value for addressLine2 property.
	 *  @see #getAddressLine2
	 */
	public void setAddressLine2(String value)
	{
		this.addressLine2 = value;
	}

	/**
	 *  Returns the current value of the addressLine2 property.
#renderdoc($columnData)
	 *	@return The value of the addressLine2 property.
	 *  @see #setAddressLine2
	 */
	public String getAddressLine2()
	{
		return this.addressLine2;
	}	
	
	/**
	 *  Sets a new value to the addressLine3 property.
	 *	@param value New value for addressLine3 property.
	 *  @see #getAddressLine3
	 */
	public void setAddressLine3(String value)
	{
		this.addressLine3 = value;
	}

	/**
	 *  Returns the current value of the addressLine3 property.
#renderdoc($columnData)
	 *	@return The value of the addressLine3 property.
	 *  @see #setAddressLine3
	 */
	public String getAddressLine3()
	{
		return this.addressLine3;
	}	
	
	/**
	 *  Sets a new value to the addressLine4 property.
	 *	@param value New value for addressLine4 property.
	 *  @see #getAddressLine4
	 */
	public void setAddressLine4(String value)
	{
		this.addressLine4 = value;
	}

	/**
	 *  Returns the current value of the addressLine4 property.
#renderdoc($columnData)
	 *	@return The value of the addressLine4 property.
	 *  @see #setAddressLine4
	 */
	public String getAddressLine4()
	{
		return this.addressLine4;
	}	
	
	/**
	 *  Sets a new value to the cityCode property.
	 *	@param value New value for cityCode property.
	 *  @see #getCityCode
	 */
	public void setCityCode(String value)
	{
		this.cityCode = value;
	}

	/**
	 *  Returns the current value of the cityCode property.
#renderdoc($columnData)
	 *	@return The value of the cityCode property.
	 *  @see #setCityCode
	 */
	public String getCityCode()
	{
		return this.cityCode;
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
	 *  Sets a new value to the zipPostalCode property.
	 *	@param value New value for zipPostalCode property.
	 *  @see #getZipPostalCode
	 */
	public void setZipPostalCode(String value)
	{
		this.zipPostalCode = value;
	}

	/**
	 *  Returns the current value of the zipPostalCode property.
#renderdoc($columnData)
	 *	@return The value of the zipPostalCode property.
	 *  @see #setZipPostalCode
	 */
	public String getZipPostalCode()
	{
		return this.zipPostalCode;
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
	 *  Sets a new value to the referCompCode property.
	 *	@param value New value for referCompCode property.
	 *  @see #getReferCompCode
	 */
	public void setReferCompCode(String value)
	{
		this.referCompCode = value;
	}

	/**
	 *  Returns the current value of the referCompCode property.
#renderdoc($columnData)
	 *	@return The value of the referCompCode property.
	 *  @see #setReferCompCode
	 */
	public String getReferCompCode()
	{
		return this.referCompCode;
	}	
	
	/**
	 *  Sets a new value to the referAddressId property.
	 *	@param value New value for referAddressId property.
	 *  @see #getReferAddressId
	 */
	public void setReferAddressId(String value)
	{
		this.referAddressId = value;
	}

	/**
	 *  Returns the current value of the referAddressId property.
#renderdoc($columnData)
	 *	@return The value of the referAddressId property.
	 *  @see #setReferAddressId
	 */
	public String getReferAddressId()
	{
		return this.referAddressId;
	}	
	
	/**
	 *  Sets a new value to the referRecordType property.
	 *	@param value New value for referRecordType property.
	 *  @see #getReferRecordType
	 */
	public void setReferRecordType(Integer value)
	{
		this.referRecordType = value;
	}

	/**
	 *  Returns the current value of the referRecordType property.
#renderdoc($columnData)
	 *	@return The value of the referRecordType property.
	 *  @see #setReferRecordType
	 */
	public Integer getReferRecordType()
	{
		return this.referRecordType;
	}	
	
	/**
	 *  Sets a new value to the referAddressType property.
	 *	@param value New value for referAddressType property.
	 *  @see #getReferAddressType
	 */
	public void setReferAddressType(Integer value)
	{
		this.referAddressType = value;
	}

	/**
	 *  Returns the current value of the referAddressType property.
#renderdoc($columnData)
	 *	@return The value of the referAddressType property.
	 *  @see #setReferAddressType
	 */
	public Integer getReferAddressType()
	{
		return this.referAddressType;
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
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\naddressId: ");
        buf.append(addressId);
		buf.append("\nrecordType: ");
        buf.append(recordType);
		buf.append("\naddressType: ");
        buf.append(addressType);
		buf.append("\nphysicalRefer: ");
        buf.append(physicalRefer);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChgDate: ");
        buf.append(lastChgDate);
		buf.append("\naddressLine1: ");
        buf.append(addressLine1);
		buf.append("\naddressLine2: ");
        buf.append(addressLine2);
		buf.append("\naddressLine3: ");
        buf.append(addressLine3);
		buf.append("\naddressLine4: ");
        buf.append(addressLine4);
		buf.append("\ncityCode: ");
        buf.append(cityCode);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\nzipPostalCode: ");
        buf.append(zipPostalCode);
		buf.append("\ncountryCode: ");
        buf.append(countryCode);
		buf.append("\nreferCompCode: ");
        buf.append(referCompCode);
		buf.append("\nreferAddressId: ");
        buf.append(referAddressId);
		buf.append("\nreferRecordType: ");
        buf.append(referRecordType);
		buf.append("\nreferAddressType: ");
        buf.append(referAddressType);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
