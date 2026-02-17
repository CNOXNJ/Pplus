package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the PAYEE table.
**/
public class PayeeModelImpl 
	extends BaseBusinessObject
	implements PayeeModel
{

	private String companyCode;
	private String agentId;
	private String payeeTaxId;
	private Date effectiveDte;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Date lastStatChgDte;
	private String payeeStatus;
	private String payeePayMethod;
	private Integer payeeTransRoute;
	private String payeeAcctNumber;
	private String lastName;
	private String firstName;
	private String namePrefix;
	private String nameSuffix;
	private String addressLine1;
	private String addressLine2;
	private String addressLine3;
	private String addressLine4;
	private String cityCode;
	private String stateCode;
	private String zipPostalCode;
	private String countryCode;
	private String payeeDefCode;
	private String firstYrRenCode;
	private Double payeeAmount;
	private String taxableInd;
	private String corpName;
	private String payCode;
	private String userArea1;
	private String userArea2;
	private Timestamp timeStamp;
	private String ssnVerifyInd;
	private Integer assgPriorityNum;
	private String assgHoldInd;
	private String assgPayFrequency;
	private Double assgBalance;
	private Double assgMinAmtOvr;
	private Date assgNextPayDte;

	/**
	   Creates a new PayeeModelImpl object.
	**/
	public PayeeModelImpl()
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
	   Creates a new PayeeModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PayeeModelImpl(PayeeModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		payeeTaxId = model.getPayeeTaxId();
		effectiveDte = model.getEffectiveDte();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		lastStatChgDte = model.getLastStatChgDte();
		payeeStatus = model.getPayeeStatus();
		payeePayMethod = model.getPayeePayMethod();
		payeeTransRoute = model.getPayeeTransRoute();
		payeeAcctNumber = model.getPayeeAcctNumber();
		lastName = model.getLastName();
		firstName = model.getFirstName();
		namePrefix = model.getNamePrefix();
		nameSuffix = model.getNameSuffix();
		addressLine1 = model.getAddressLine1();
		addressLine2 = model.getAddressLine2();
		addressLine3 = model.getAddressLine3();
		addressLine4 = model.getAddressLine4();
		cityCode = model.getCityCode();
		stateCode = model.getStateCode();
		zipPostalCode = model.getZipPostalCode();
		countryCode = model.getCountryCode();
		payeeDefCode = model.getPayeeDefCode();
		firstYrRenCode = model.getFirstYrRenCode();
		payeeAmount = model.getPayeeAmount();
		taxableInd = model.getTaxableInd();
		corpName = model.getCorpName();
		payCode = model.getPayCode();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		timeStamp = model.getTimeStamp();
		ssnVerifyInd = model.getSsnVerifyInd();
		assgPriorityNum = model.getAssgPriorityNum();
		assgHoldInd = model.getAssgHoldInd();
		assgPayFrequency = model.getAssgPayFrequency();
		assgBalance = model.getAssgBalance();
		assgMinAmtOvr = model.getAssgMinAmtOvr();
		assgNextPayDte = model.getAssgNextPayDte();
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
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
#renderdoc($columnData)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the payeeTaxId property.
	 *	@param value New value for payeeTaxId property.
	 *  @see #getPayeeTaxId
	 */
	public void setPayeeTaxId(String value)
	{
		this.payeeTaxId = value;
	}

	/**
	 *  Returns the current value of the payeeTaxId property.
#renderdoc($columnData)
	 *	@return The value of the payeeTaxId property.
	 *  @see #setPayeeTaxId
	 */
	public String getPayeeTaxId()
	{
		return this.payeeTaxId;
	}	
	
	/**
	 *  Sets a new value to the effectiveDte property.
	 *	@param value New value for effectiveDte property.
	 *  @see #getEffectiveDte
	 */
	public void setEffectiveDte(Date value)
	{
		this.effectiveDte = value;
	}

	/**
	 *  Returns the current value of the effectiveDte property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDte property.
	 *  @see #setEffectiveDte
	 */
	public Date getEffectiveDte()
	{
		return this.effectiveDte;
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
	 *  Sets a new value to the lastStatChgDte property.
	 *	@param value New value for lastStatChgDte property.
	 *  @see #getLastStatChgDte
	 */
	public void setLastStatChgDte(Date value)
	{
		this.lastStatChgDte = value;
	}

	/**
	 *  Returns the current value of the lastStatChgDte property.
#renderdoc($columnData)
	 *	@return The value of the lastStatChgDte property.
	 *  @see #setLastStatChgDte
	 */
	public Date getLastStatChgDte()
	{
		return this.lastStatChgDte;
	}	
	
	/**
	 *  Sets a new value to the payeeStatus property.
	 *	@param value New value for payeeStatus property.
	 *  @see #getPayeeStatus
	 */
	public void setPayeeStatus(String value)
	{
		this.payeeStatus = value;
	}

	/**
	 *  Returns the current value of the payeeStatus property.
#renderdoc($columnData)
	 *	@return The value of the payeeStatus property.
	 *  @see #setPayeeStatus
	 */
	public String getPayeeStatus()
	{
		return this.payeeStatus;
	}	
	
	/**
	 *  Sets a new value to the payeePayMethod property.
	 *	@param value New value for payeePayMethod property.
	 *  @see #getPayeePayMethod
	 */
	public void setPayeePayMethod(String value)
	{
		this.payeePayMethod = value;
	}

	/**
	 *  Returns the current value of the payeePayMethod property.
#renderdoc($columnData)
	 *	@return The value of the payeePayMethod property.
	 *  @see #setPayeePayMethod
	 */
	public String getPayeePayMethod()
	{
		return this.payeePayMethod;
	}	
	
	/**
	 *  Sets a new value to the payeeTransRoute property.
	 *	@param value New value for payeeTransRoute property.
	 *  @see #getPayeeTransRoute
	 */
	public void setPayeeTransRoute(Integer value)
	{
		this.payeeTransRoute = value;
	}

	/**
	 *  Returns the current value of the payeeTransRoute property.
#renderdoc($columnData)
	 *	@return The value of the payeeTransRoute property.
	 *  @see #setPayeeTransRoute
	 */
	public Integer getPayeeTransRoute()
	{
		return this.payeeTransRoute;
	}	
	
	/**
	 *  Sets a new value to the payeeAcctNumber property.
	 *	@param value New value for payeeAcctNumber property.
	 *  @see #getPayeeAcctNumber
	 */
	public void setPayeeAcctNumber(String value)
	{
		this.payeeAcctNumber = value;
	}

	/**
	 *  Returns the current value of the payeeAcctNumber property.
#renderdoc($columnData)
	 *	@return The value of the payeeAcctNumber property.
	 *  @see #setPayeeAcctNumber
	 */
	public String getPayeeAcctNumber()
	{
		return this.payeeAcctNumber;
	}	
	
	/**
	 *  Sets a new value to the lastName property.
	 *	@param value New value for lastName property.
	 *  @see #getLastName
	 */
	public void setLastName(String value)
	{
		this.lastName = value;
	}

	/**
	 *  Returns the current value of the lastName property.
#renderdoc($columnData)
	 *	@return The value of the lastName property.
	 *  @see #setLastName
	 */
	public String getLastName()
	{
		return this.lastName;
	}	
	
	/**
	 *  Sets a new value to the firstName property.
	 *	@param value New value for firstName property.
	 *  @see #getFirstName
	 */
	public void setFirstName(String value)
	{
		this.firstName = value;
	}

	/**
	 *  Returns the current value of the firstName property.
#renderdoc($columnData)
	 *	@return The value of the firstName property.
	 *  @see #setFirstName
	 */
	public String getFirstName()
	{
		return this.firstName;
	}	
	
	/**
	 *  Sets a new value to the namePrefix property.
	 *	@param value New value for namePrefix property.
	 *  @see #getNamePrefix
	 */
	public void setNamePrefix(String value)
	{
		this.namePrefix = value;
	}

	/**
	 *  Returns the current value of the namePrefix property.
#renderdoc($columnData)
	 *	@return The value of the namePrefix property.
	 *  @see #setNamePrefix
	 */
	public String getNamePrefix()
	{
		return this.namePrefix;
	}	
	
	/**
	 *  Sets a new value to the nameSuffix property.
	 *	@param value New value for nameSuffix property.
	 *  @see #getNameSuffix
	 */
	public void setNameSuffix(String value)
	{
		this.nameSuffix = value;
	}

	/**
	 *  Returns the current value of the nameSuffix property.
#renderdoc($columnData)
	 *	@return The value of the nameSuffix property.
	 *  @see #setNameSuffix
	 */
	public String getNameSuffix()
	{
		return this.nameSuffix;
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
	 *  Sets a new value to the payeeDefCode property.
	 *	@param value New value for payeeDefCode property.
	 *  @see #getPayeeDefCode
	 */
	public void setPayeeDefCode(String value)
	{
		this.payeeDefCode = value;
	}

	/**
	 *  Returns the current value of the payeeDefCode property.
#renderdoc($columnData)
	 *	@return The value of the payeeDefCode property.
	 *  @see #setPayeeDefCode
	 */
	public String getPayeeDefCode()
	{
		return this.payeeDefCode;
	}	
	
	/**
	 *  Sets a new value to the firstYrRenCode property.
	 *	@param value New value for firstYrRenCode property.
	 *  @see #getFirstYrRenCode
	 */
	public void setFirstYrRenCode(String value)
	{
		this.firstYrRenCode = value;
	}

	/**
	 *  Returns the current value of the firstYrRenCode property.
#renderdoc($columnData)
	 *	@return The value of the firstYrRenCode property.
	 *  @see #setFirstYrRenCode
	 */
	public String getFirstYrRenCode()
	{
		return this.firstYrRenCode;
	}	
	
	/**
	 *  Sets a new value to the payeeAmount property.
	 *	@param value New value for payeeAmount property.
	 *  @see #getPayeeAmount
	 */
	public void setPayeeAmount(Double value)
	{
		this.payeeAmount = value;
	}

	/**
	 *  Returns the current value of the payeeAmount property.
#renderdoc($columnData)
	 *	@return The value of the payeeAmount property.
	 *  @see #setPayeeAmount
	 */
	public Double getPayeeAmount()
	{
		return this.payeeAmount;
	}	
	
	/**
	 *  Sets a new value to the taxableInd property.
	 *	@param value New value for taxableInd property.
	 *  @see #getTaxableInd
	 */
	public void setTaxableInd(String value)
	{
		this.taxableInd = value;
	}

	/**
	 *  Returns the current value of the taxableInd property.
#renderdoc($columnData)
	 *	@return The value of the taxableInd property.
	 *  @see #setTaxableInd
	 */
	public String getTaxableInd()
	{
		return this.taxableInd;
	}	
	
	/**
	 *  Sets a new value to the corpName property.
	 *	@param value New value for corpName property.
	 *  @see #getCorpName
	 */
	public void setCorpName(String value)
	{
		this.corpName = value;
	}

	/**
	 *  Returns the current value of the corpName property.
#renderdoc($columnData)
	 *	@return The value of the corpName property.
	 *  @see #setCorpName
	 */
	public String getCorpName()
	{
		return this.corpName;
	}	
	
	/**
	 *  Sets a new value to the payCode property.
	 *	@param value New value for payCode property.
	 *  @see #getPayCode
	 */
	public void setPayCode(String value)
	{
		this.payCode = value;
	}

	/**
	 *  Returns the current value of the payCode property.
#renderdoc($columnData)
	 *	@return The value of the payCode property.
	 *  @see #setPayCode
	 */
	public String getPayCode()
	{
		return this.payCode;
	}	
	
	/**
	 *  Sets a new value to the userArea1 property.
	 *	@param value New value for userArea1 property.
	 *  @see #getUserArea1
	 */
	public void setUserArea1(String value)
	{
		this.userArea1 = value;
	}

	/**
	 *  Returns the current value of the userArea1 property.
#renderdoc($columnData)
	 *	@return The value of the userArea1 property.
	 *  @see #setUserArea1
	 */
	public String getUserArea1()
	{
		return this.userArea1;
	}	
	
	/**
	 *  Sets a new value to the userArea2 property.
	 *	@param value New value for userArea2 property.
	 *  @see #getUserArea2
	 */
	public void setUserArea2(String value)
	{
		this.userArea2 = value;
	}

	/**
	 *  Returns the current value of the userArea2 property.
#renderdoc($columnData)
	 *	@return The value of the userArea2 property.
	 *  @see #setUserArea2
	 */
	public String getUserArea2()
	{
		return this.userArea2;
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
	 *  Sets a new value to the ssnVerifyInd property.
	 *	@param value New value for ssnVerifyInd property.
	 *  @see #getSsnVerifyInd
	 */
	public void setSsnVerifyInd(String value)
	{
		this.ssnVerifyInd = value;
	}

	/**
	 *  Returns the current value of the ssnVerifyInd property.
#renderdoc($columnData)
	 *	@return The value of the ssnVerifyInd property.
	 *  @see #setSsnVerifyInd
	 */
	public String getSsnVerifyInd()
	{
		return this.ssnVerifyInd;
	}	
	
	/**
	 *  Sets a new value to the assgPriorityNum property.
	 *	@param value New value for assgPriorityNum property.
	 *  @see #getAssgPriorityNum
	 */
	public void setAssgPriorityNum(Integer value)
	{
		this.assgPriorityNum = value;
	}

	/**
	 *  Returns the current value of the assgPriorityNum property.
#renderdoc($columnData)
	 *	@return The value of the assgPriorityNum property.
	 *  @see #setAssgPriorityNum
	 */
	public Integer getAssgPriorityNum()
	{
		return this.assgPriorityNum;
	}	
	
	/**
	 *  Sets a new value to the assgHoldInd property.
	 *	@param value New value for assgHoldInd property.
	 *  @see #getAssgHoldInd
	 */
	public void setAssgHoldInd(String value)
	{
		this.assgHoldInd = value;
	}

	/**
	 *  Returns the current value of the assgHoldInd property.
#renderdoc($columnData)
	 *	@return The value of the assgHoldInd property.
	 *  @see #setAssgHoldInd
	 */
	public String getAssgHoldInd()
	{
		return this.assgHoldInd;
	}	
	
	/**
	 *  Sets a new value to the assgPayFrequency property.
	 *	@param value New value for assgPayFrequency property.
	 *  @see #getAssgPayFrequency
	 */
	public void setAssgPayFrequency(String value)
	{
		this.assgPayFrequency = value;
	}

	/**
	 *  Returns the current value of the assgPayFrequency property.
#renderdoc($columnData)
	 *	@return The value of the assgPayFrequency property.
	 *  @see #setAssgPayFrequency
	 */
	public String getAssgPayFrequency()
	{
		return this.assgPayFrequency;
	}	
	
	/**
	 *  Sets a new value to the assgBalance property.
	 *	@param value New value for assgBalance property.
	 *  @see #getAssgBalance
	 */
	public void setAssgBalance(Double value)
	{
		this.assgBalance = value;
	}

	/**
	 *  Returns the current value of the assgBalance property.
#renderdoc($columnData)
	 *	@return The value of the assgBalance property.
	 *  @see #setAssgBalance
	 */
	public Double getAssgBalance()
	{
		return this.assgBalance;
	}	
	
	/**
	 *  Sets a new value to the assgMinAmtOvr property.
	 *	@param value New value for assgMinAmtOvr property.
	 *  @see #getAssgMinAmtOvr
	 */
	public void setAssgMinAmtOvr(Double value)
	{
		this.assgMinAmtOvr = value;
	}

	/**
	 *  Returns the current value of the assgMinAmtOvr property.
#renderdoc($columnData)
	 *	@return The value of the assgMinAmtOvr property.
	 *  @see #setAssgMinAmtOvr
	 */
	public Double getAssgMinAmtOvr()
	{
		return this.assgMinAmtOvr;
	}	
	
	/**
	 *  Sets a new value to the assgNextPayDte property.
	 *	@param value New value for assgNextPayDte property.
	 *  @see #getAssgNextPayDte
	 */
	public void setAssgNextPayDte(Date value)
	{
		this.assgNextPayDte = value;
	}

	/**
	 *  Returns the current value of the assgNextPayDte property.
#renderdoc($columnData)
	 *	@return The value of the assgNextPayDte property.
	 *  @see #setAssgNextPayDte
	 */
	public Date getAssgNextPayDte()
	{
		return this.assgNextPayDte;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\npayeeTaxId: ");
        buf.append(payeeTaxId);
		buf.append("\neffectiveDte: ");
        buf.append(effectiveDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nlastStatChgDte: ");
        buf.append(lastStatChgDte);
		buf.append("\npayeeStatus: ");
        buf.append(payeeStatus);
		buf.append("\npayeePayMethod: ");
        buf.append(payeePayMethod);
		buf.append("\npayeeTransRoute: ");
        buf.append(payeeTransRoute);
		buf.append("\npayeeAcctNumber: ");
        buf.append(payeeAcctNumber);
		buf.append("\nlastName: ");
        buf.append(lastName);
		buf.append("\nfirstName: ");
        buf.append(firstName);
		buf.append("\nnamePrefix: ");
        buf.append(namePrefix);
		buf.append("\nnameSuffix: ");
        buf.append(nameSuffix);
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
		buf.append("\npayeeDefCode: ");
        buf.append(payeeDefCode);
		buf.append("\nfirstYrRenCode: ");
        buf.append(firstYrRenCode);
		buf.append("\npayeeAmount: ");
        buf.append(payeeAmount);
		buf.append("\ntaxableInd: ");
        buf.append(taxableInd);
		buf.append("\ncorpName: ");
        buf.append(corpName);
		buf.append("\npayCode: ");
        buf.append(payCode);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nuserArea2: ");
        buf.append(userArea2);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\nssnVerifyInd: ");
        buf.append(ssnVerifyInd);
		buf.append("\nassgPriorityNum: ");
        buf.append(assgPriorityNum);
		buf.append("\nassgHoldInd: ");
        buf.append(assgHoldInd);
		buf.append("\nassgPayFrequency: ");
        buf.append(assgPayFrequency);
		buf.append("\nassgBalance: ");
        buf.append(assgBalance);
		buf.append("\nassgMinAmtOvr: ");
        buf.append(assgMinAmtOvr);
		buf.append("\nassgNextPayDte: ");
        buf.append(assgNextPayDte);
        return buf.toString();
    }
}
