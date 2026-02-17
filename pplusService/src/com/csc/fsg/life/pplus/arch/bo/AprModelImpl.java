package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the APR table.
**/
public class AprModelImpl 
	extends BaseBusinessObject
	implements AprModel
{

	private String mstrAgentId;
	private String mstrCompanyCode;
	private String prsnlCompanyCode;
	private String prsnlAgentId;
	private String companyCode;
	private String agentId;
	private Date effectiveDte;
	private Date terminationDte;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Date lastStatChgDte;
	private Date inactiveBeginDte;
	private Date inactiveEndDte;
	private String agentStatus;
	private String taxNumber;
	private String taxSuffix;
	private String payeeInd;
	private String inactReasonCode;
	private String termReasonCode;
	private String holdCode;
	private Date holdEffectiveDte;
	private String lastName;
	private String firstName;
	private String namePrefix;
	private String nameSuffix;
	private String sexCode;
	private Date birthDte;
	private String corporateName;
	private String employeeInd;
	private String agencyNumber;
	private Date prDbBalEffDte;
	private Double advanceBalance;
	private String advIntRateCode;
	private Date advIntCalcDte;
	private Double pendingAdvBal;
	private Double pendingAdvCr;
	private Double maxAdvBal;
	private Double protectCommLim;
	private Double accountBalance;
	private String deferralType;
	private String deferalDef;
	private Double deferralAmtPct;
	private String frequencyCode;
	private Date lastIntCalcDte;
	private String interestRateCode;
	private Date nextDeferralDte;
	private String adminCode;
	private String salAllowFrCode;
	private Date beginDte;
	private Date endDte;
	private Double salartAllowAmt;
	private Date nextSalaryDte;
	private Date lastActivityDte;
	private String payNameCode;
	private String payAddrCode;
	private Integer transRouteNum;
	private String accountNumber;
	private String userArea1;
	private String userArea2;
	private String corpTaxNumber;
	private String corpTaxSuffix;
	private Double pendPrAcctAdj;
	private String netCommissionInd;
	private Date netCommEligDte;
	private Double retainCommBal;
	private Double minCheckOverride;
	private String minChkOrideInd;
	private Integer nextFileCode;
	private String regionCode;
	private String ssnVerifyInd;
	private String termAlert;
	private String agentType;
	private Timestamp timeStamp;
	private String templateInd;
	private String templateId;
	private String middleName;
	private String crdNumber;
	private Date nasdLastVerDate;
	private String fieldLocation;
	private String distTblTermInd;
	private Date serviceDate;
	private String eoPolicyNumber;
	private Date eoEffectiveDate;
	private Date eoEndDate;
// SHK
	private String revertBalanceTo;
	private String salesForceId;
// SHK

	/**
	   Creates a new AprModelImpl object.
	**/
	public AprModelImpl()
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
        setAgentStatus(getDefaultString("agentStatus", AprModel.class));
	}

	/**
	   Creates a new AprModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AprModelImpl(AprModel model)
	{
		mstrAgentId = model.getMstrAgentId();
		mstrCompanyCode = model.getMstrCompanyCode();
		prsnlCompanyCode = model.getPrsnlCompanyCode();
		prsnlAgentId = model.getPrsnlAgentId();
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		effectiveDte = model.getEffectiveDte();
		terminationDte = model.getTerminationDte();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		lastStatChgDte = model.getLastStatChgDte();
		inactiveBeginDte = model.getInactiveBeginDte();
		inactiveEndDte = model.getInactiveEndDte();
		agentStatus = model.getAgentStatus();
		taxNumber = model.getTaxNumber();
		taxSuffix = model.getTaxSuffix();
		payeeInd = model.getPayeeInd();
		inactReasonCode = model.getInactReasonCode();
		termReasonCode = model.getTermReasonCode();
		holdCode = model.getHoldCode();
		holdEffectiveDte = model.getHoldEffectiveDte();
		lastName = model.getLastName();
		firstName = model.getFirstName();
		namePrefix = model.getNamePrefix();
		nameSuffix = model.getNameSuffix();
		sexCode = model.getSexCode();
		birthDte = model.getBirthDte();
		corporateName = model.getCorporateName();
		employeeInd = model.getEmployeeInd();
		agencyNumber = model.getAgencyNumber();
		prDbBalEffDte = model.getPrDbBalEffDte();
		advanceBalance = model.getAdvanceBalance();
		advIntRateCode = model.getAdvIntRateCode();
		advIntCalcDte = model.getAdvIntCalcDte();
		pendingAdvBal = model.getPendingAdvBal();
		pendingAdvCr = model.getPendingAdvCr();
		maxAdvBal = model.getMaxAdvBal();
		protectCommLim = model.getProtectCommLim();
		accountBalance = model.getAccountBalance();
		deferralType = model.getDeferralType();
		deferalDef = model.getDeferalDef();
		deferralAmtPct = model.getDeferralAmtPct();
		frequencyCode = model.getFrequencyCode();
		lastIntCalcDte = model.getLastIntCalcDte();
		interestRateCode = model.getInterestRateCode();
		nextDeferralDte = model.getNextDeferralDte();
		adminCode = model.getAdminCode();
		salAllowFrCode = model.getSalAllowFrCode();
		beginDte = model.getBeginDte();
		endDte = model.getEndDte();
		salartAllowAmt = model.getSalartAllowAmt();
		nextSalaryDte = model.getNextSalaryDte();
		lastActivityDte = model.getLastActivityDte();
		payNameCode = model.getPayNameCode();
		payAddrCode = model.getPayAddrCode();
		transRouteNum = model.getTransRouteNum();
		accountNumber = model.getAccountNumber();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		corpTaxNumber = model.getCorpTaxNumber();
		corpTaxSuffix = model.getCorpTaxSuffix();
		pendPrAcctAdj = model.getPendPrAcctAdj();
		netCommissionInd = model.getNetCommissionInd();
		netCommEligDte = model.getNetCommEligDte();
		retainCommBal = model.getRetainCommBal();
		minCheckOverride = model.getMinCheckOverride();
		minChkOrideInd = model.getMinChkOrideInd();
		nextFileCode = model.getNextFileCode();
		regionCode = model.getRegionCode();
		ssnVerifyInd = model.getSsnVerifyInd();
		termAlert = model.getTermAlert();
		agentType = model.getAgentType();
		timeStamp = model.getTimeStamp();
		templateInd = model.getTemplateInd();
		templateId = model.getTemplateId();
		middleName = model.getMiddleName();
		crdNumber = model.getCrdNumber();
		nasdLastVerDate = model.getNasdLastVerDate();
		fieldLocation = model.getFieldLocation();
		distTblTermInd = model.getDistTblTermInd();
		serviceDate = model.getServiceDate();
		eoPolicyNumber = model.getEoPolicyNumber();
		eoEffectiveDate = model.getEoEffectiveDate();
		eoEndDate = model.getEoEndDate();
// SHK
		revertBalanceTo = model.getRevertBalanceTo();
		salesForceId = model.getSalesForceId();
// SHK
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
	 *  Sets a new value to the prsnlCompanyCode property.
	 *	@param value New value for prsnlCompanyCode property.
	 *  @see #getPrsnlCompanyCode
	 */
	public void setPrsnlCompanyCode(String value)
	{
		this.prsnlCompanyCode = value;
	}

	/**
	 *  Returns the current value of the prsnlCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the prsnlCompanyCode property.
	 *  @see #setPrsnlCompanyCode
	 */
	public String getPrsnlCompanyCode()
	{
		return this.prsnlCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the prsnlAgentId property.
	 *	@param value New value for prsnlAgentId property.
	 *  @see #getPrsnlAgentId
	 */
	public void setPrsnlAgentId(String value)
	{
		this.prsnlAgentId = value;
	}

	/**
	 *  Returns the current value of the prsnlAgentId property.
#renderdoc($columnData)
	 *	@return The value of the prsnlAgentId property.
	 *  @see #setPrsnlAgentId
	 */
	public String getPrsnlAgentId()
	{
		return this.prsnlAgentId;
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
	 *  Sets a new value to the terminationDte property.
	 *	@param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value)
	{
		this.terminationDte = value;
	}

	/**
	 *  Returns the current value of the terminationDte property.
#renderdoc($columnData)
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return this.terminationDte;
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
	 *  Sets a new value to the inactiveBeginDte property.
	 *	@param value New value for inactiveBeginDte property.
	 *  @see #getInactiveBeginDte
	 */
	public void setInactiveBeginDte(Date value)
	{
		this.inactiveBeginDte = value;
	}

	/**
	 *  Returns the current value of the inactiveBeginDte property.
#renderdoc($columnData)
	 *	@return The value of the inactiveBeginDte property.
	 *  @see #setInactiveBeginDte
	 */
	public Date getInactiveBeginDte()
	{
		return this.inactiveBeginDte;
	}	
	
	/**
	 *  Sets a new value to the inactiveEndDte property.
	 *	@param value New value for inactiveEndDte property.
	 *  @see #getInactiveEndDte
	 */
	public void setInactiveEndDte(Date value)
	{
		this.inactiveEndDte = value;
	}

	/**
	 *  Returns the current value of the inactiveEndDte property.
#renderdoc($columnData)
	 *	@return The value of the inactiveEndDte property.
	 *  @see #setInactiveEndDte
	 */
	public Date getInactiveEndDte()
	{
		return this.inactiveEndDte;
	}	
	
	/**
	 *  Sets a new value to the agentStatus property.
	 *	@param value New value for agentStatus property.
	 *  @see #getAgentStatus
	 */
	public void setAgentStatus(String value)
	{
		this.agentStatus = value;
	}

	/**
	 *  Returns the current value of the agentStatus property.
#renderdoc($columnData)
	 *	@return The value of the agentStatus property.
	 *  @see #setAgentStatus
	 */
	public String getAgentStatus()
	{
		return this.agentStatus;
	}	
	
	/**
	 *  Sets a new value to the taxNumber property.
	 *	@param value New value for taxNumber property.
	 *  @see #getTaxNumber
	 */
	public void setTaxNumber(String value)
	{
		this.taxNumber = value;
	}

	/**
	 *  Returns the current value of the taxNumber property.
#renderdoc($columnData)
	 *	@return The value of the taxNumber property.
	 *  @see #setTaxNumber
	 */
	public String getTaxNumber()
	{
		return this.taxNumber;
	}	
	
	/**
	 *  Sets a new value to the taxSuffix property.
	 *	@param value New value for taxSuffix property.
	 *  @see #getTaxSuffix
	 */
	public void setTaxSuffix(String value)
	{
		this.taxSuffix = value;
	}

	/**
	 *  Returns the current value of the taxSuffix property.
#renderdoc($columnData)
	 *	@return The value of the taxSuffix property.
	 *  @see #setTaxSuffix
	 */
	public String getTaxSuffix()
	{
		return this.taxSuffix;
	}	
	
	/**
	 *  Sets a new value to the payeeInd property.
	 *	@param value New value for payeeInd property.
	 *  @see #getPayeeInd
	 */
	public void setPayeeInd(String value)
	{
		this.payeeInd = value;
	}

	/**
	 *  Returns the current value of the payeeInd property.
#renderdoc($columnData)
	 *	@return The value of the payeeInd property.
	 *  @see #setPayeeInd
	 */
	public String getPayeeInd()
	{
		return this.payeeInd;
	}	
	
	/**
	 *  Sets a new value to the inactReasonCode property.
	 *	@param value New value for inactReasonCode property.
	 *  @see #getInactReasonCode
	 */
	public void setInactReasonCode(String value)
	{
		this.inactReasonCode = value;
	}

	/**
	 *  Returns the current value of the inactReasonCode property.
#renderdoc($columnData)
	 *	@return The value of the inactReasonCode property.
	 *  @see #setInactReasonCode
	 */
	public String getInactReasonCode()
	{
		return this.inactReasonCode;
	}	
	
	/**
	 *  Sets a new value to the termReasonCode property.
	 *	@param value New value for termReasonCode property.
	 *  @see #getTermReasonCode
	 */
	public void setTermReasonCode(String value)
	{
		this.termReasonCode = value;
	}

	/**
	 *  Returns the current value of the termReasonCode property.
#renderdoc($columnData)
	 *	@return The value of the termReasonCode property.
	 *  @see #setTermReasonCode
	 */
	public String getTermReasonCode()
	{
		return this.termReasonCode;
	}	
	
	/**
	 *  Sets a new value to the holdCode property.
	 *	@param value New value for holdCode property.
	 *  @see #getHoldCode
	 */
	public void setHoldCode(String value)
	{
		this.holdCode = value;
	}

	/**
	 *  Returns the current value of the holdCode property.
#renderdoc($columnData)
	 *	@return The value of the holdCode property.
	 *  @see #setHoldCode
	 */
	public String getHoldCode()
	{
		return this.holdCode;
	}	
	
	/**
	 *  Sets a new value to the holdEffectiveDte property.
	 *	@param value New value for holdEffectiveDte property.
	 *  @see #getHoldEffectiveDte
	 */
	public void setHoldEffectiveDte(Date value)
	{
		this.holdEffectiveDte = value;
	}

	/**
	 *  Returns the current value of the holdEffectiveDte property.
#renderdoc($columnData)
	 *	@return The value of the holdEffectiveDte property.
	 *  @see #setHoldEffectiveDte
	 */
	public Date getHoldEffectiveDte()
	{
		return this.holdEffectiveDte;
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
	 *  Sets a new value to the sexCode property.
	 *	@param value New value for sexCode property.
	 *  @see #getSexCode
	 */
	public void setSexCode(String value)
	{
		this.sexCode = value;
	}

	/**
	 *  Returns the current value of the sexCode property.
#renderdoc($columnData)
	 *	@return The value of the sexCode property.
	 *  @see #setSexCode
	 */
	public String getSexCode()
	{
		return this.sexCode;
	}	
	
	/**
	 *  Sets a new value to the birthDte property.
	 *	@param value New value for birthDte property.
	 *  @see #getBirthDte
	 */
	public void setBirthDte(Date value)
	{
		this.birthDte = value;
	}

	/**
	 *  Returns the current value of the birthDte property.
#renderdoc($columnData)
	 *	@return The value of the birthDte property.
	 *  @see #setBirthDte
	 */
	public Date getBirthDte()
	{
		return this.birthDte;
	}	
	
	/**
	 *  Sets a new value to the corporateName property.
	 *	@param value New value for corporateName property.
	 *  @see #getCorporateName
	 */
	public void setCorporateName(String value)
	{
		this.corporateName = value;
	}

	/**
	 *  Returns the current value of the corporateName property.
#renderdoc($columnData)
	 *	@return The value of the corporateName property.
	 *  @see #setCorporateName
	 */
	public String getCorporateName()
	{
		return this.corporateName;
	}	
	
	/**
	 *  Sets a new value to the employeeInd property.
	 *	@param value New value for employeeInd property.
	 *  @see #getEmployeeInd
	 */
	public void setEmployeeInd(String value)
	{
		this.employeeInd = value;
	}

	/**
	 *  Returns the current value of the employeeInd property.
#renderdoc($columnData)
	 *	@return The value of the employeeInd property.
	 *  @see #setEmployeeInd
	 */
	public String getEmployeeInd()
	{
		return this.employeeInd;
	}	
	
	/**
	 *  Sets a new value to the agencyNumber property.
	 *	@param value New value for agencyNumber property.
	 *  @see #getAgencyNumber
	 */
	public void setAgencyNumber(String value)
	{
		this.agencyNumber = value;
	}

	/**
	 *  Returns the current value of the agencyNumber property.
#renderdoc($columnData)
	 *	@return The value of the agencyNumber property.
	 *  @see #setAgencyNumber
	 */
	public String getAgencyNumber()
	{
		return this.agencyNumber;
	}	
	
	/**
	 *  Sets a new value to the prDbBalEffDte property.
	 *	@param value New value for prDbBalEffDte property.
	 *  @see #getPrDbBalEffDte
	 */
	public void setPrDbBalEffDte(Date value)
	{
		this.prDbBalEffDte = value;
	}

	/**
	 *  Returns the current value of the prDbBalEffDte property.
#renderdoc($columnData)
	 *	@return The value of the prDbBalEffDte property.
	 *  @see #setPrDbBalEffDte
	 */
	public Date getPrDbBalEffDte()
	{
		return this.prDbBalEffDte;
	}	
	
	/**
	 *  Sets a new value to the advanceBalance property.
	 *	@param value New value for advanceBalance property.
	 *  @see #getAdvanceBalance
	 */
	public void setAdvanceBalance(Double value)
	{
		this.advanceBalance = value;
	}

	/**
	 *  Returns the current value of the advanceBalance property.
#renderdoc($columnData)
	 *	@return The value of the advanceBalance property.
	 *  @see #setAdvanceBalance
	 */
	public Double getAdvanceBalance()
	{
		return this.advanceBalance;
	}	
	
	/**
	 *  Sets a new value to the advIntRateCode property.
	 *	@param value New value for advIntRateCode property.
	 *  @see #getAdvIntRateCode
	 */
	public void setAdvIntRateCode(String value)
	{
		this.advIntRateCode = value;
	}

	/**
	 *  Returns the current value of the advIntRateCode property.
#renderdoc($columnData)
	 *	@return The value of the advIntRateCode property.
	 *  @see #setAdvIntRateCode
	 */
	public String getAdvIntRateCode()
	{
		return this.advIntRateCode;
	}	
	
	/**
	 *  Sets a new value to the advIntCalcDte property.
	 *	@param value New value for advIntCalcDte property.
	 *  @see #getAdvIntCalcDte
	 */
	public void setAdvIntCalcDte(Date value)
	{
		this.advIntCalcDte = value;
	}

	/**
	 *  Returns the current value of the advIntCalcDte property.
#renderdoc($columnData)
	 *	@return The value of the advIntCalcDte property.
	 *  @see #setAdvIntCalcDte
	 */
	public Date getAdvIntCalcDte()
	{
		return this.advIntCalcDte;
	}	
	
	/**
	 *  Sets a new value to the pendingAdvBal property.
	 *	@param value New value for pendingAdvBal property.
	 *  @see #getPendingAdvBal
	 */
	public void setPendingAdvBal(Double value)
	{
		this.pendingAdvBal = value;
	}

	/**
	 *  Returns the current value of the pendingAdvBal property.
#renderdoc($columnData)
	 *	@return The value of the pendingAdvBal property.
	 *  @see #setPendingAdvBal
	 */
	public Double getPendingAdvBal()
	{
		return this.pendingAdvBal;
	}	
	
	/**
	 *  Sets a new value to the pendingAdvCr property.
	 *	@param value New value for pendingAdvCr property.
	 *  @see #getPendingAdvCr
	 */
	public void setPendingAdvCr(Double value)
	{
		this.pendingAdvCr = value;
	}

	/**
	 *  Returns the current value of the pendingAdvCr property.
#renderdoc($columnData)
	 *	@return The value of the pendingAdvCr property.
	 *  @see #setPendingAdvCr
	 */
	public Double getPendingAdvCr()
	{
		return this.pendingAdvCr;
	}	
	
	/**
	 *  Sets a new value to the maxAdvBal property.
	 *	@param value New value for maxAdvBal property.
	 *  @see #getMaxAdvBal
	 */
	public void setMaxAdvBal(Double value)
	{
		this.maxAdvBal = value;
	}

	/**
	 *  Returns the current value of the maxAdvBal property.
#renderdoc($columnData)
	 *	@return The value of the maxAdvBal property.
	 *  @see #setMaxAdvBal
	 */
	public Double getMaxAdvBal()
	{
		return this.maxAdvBal;
	}	
	
	/**
	 *  Sets a new value to the protectCommLim property.
	 *	@param value New value for protectCommLim property.
	 *  @see #getProtectCommLim
	 */
	public void setProtectCommLim(Double value)
	{
		this.protectCommLim = value;
	}

	/**
	 *  Returns the current value of the protectCommLim property.
#renderdoc($columnData)
	 *	@return The value of the protectCommLim property.
	 *  @see #setProtectCommLim
	 */
	public Double getProtectCommLim()
	{
		return this.protectCommLim;
	}	
	
	/**
	 *  Sets a new value to the accountBalance property.
	 *	@param value New value for accountBalance property.
	 *  @see #getAccountBalance
	 */
	public void setAccountBalance(Double value)
	{
		this.accountBalance = value;
	}

	/**
	 *  Returns the current value of the accountBalance property.
#renderdoc($columnData)
	 *	@return The value of the accountBalance property.
	 *  @see #setAccountBalance
	 */
	public Double getAccountBalance()
	{
		return this.accountBalance;
	}	
	
	/**
	 *  Sets a new value to the deferralType property.
	 *	@param value New value for deferralType property.
	 *  @see #getDeferralType
	 */
	public void setDeferralType(String value)
	{
		this.deferralType = value;
	}

	/**
	 *  Returns the current value of the deferralType property.
#renderdoc($columnData)
	 *	@return The value of the deferralType property.
	 *  @see #setDeferralType
	 */
	public String getDeferralType()
	{
		return this.deferralType;
	}	
	
	/**
	 *  Sets a new value to the deferalDef property.
	 *	@param value New value for deferalDef property.
	 *  @see #getDeferalDef
	 */
	public void setDeferalDef(String value)
	{
		this.deferalDef = value;
	}

	/**
	 *  Returns the current value of the deferalDef property.
#renderdoc($columnData)
	 *	@return The value of the deferalDef property.
	 *  @see #setDeferalDef
	 */
	public String getDeferalDef()
	{
		return this.deferalDef;
	}	
	
	/**
	 *  Sets a new value to the deferralAmtPct property.
	 *	@param value New value for deferralAmtPct property.
	 *  @see #getDeferralAmtPct
	 */
	public void setDeferralAmtPct(Double value)
	{
		this.deferralAmtPct = value;
	}

	/**
	 *  Returns the current value of the deferralAmtPct property.
#renderdoc($columnData)
	 *	@return The value of the deferralAmtPct property.
	 *  @see #setDeferralAmtPct
	 */
	public Double getDeferralAmtPct()
	{
		return this.deferralAmtPct;
	}	
	
	/**
	 *  Sets a new value to the frequencyCode property.
	 *	@param value New value for frequencyCode property.
	 *  @see #getFrequencyCode
	 */
	public void setFrequencyCode(String value)
	{
		this.frequencyCode = value;
	}

	/**
	 *  Returns the current value of the frequencyCode property.
#renderdoc($columnData)
	 *	@return The value of the frequencyCode property.
	 *  @see #setFrequencyCode
	 */
	public String getFrequencyCode()
	{
		return this.frequencyCode;
	}	
	
	/**
	 *  Sets a new value to the lastIntCalcDte property.
	 *	@param value New value for lastIntCalcDte property.
	 *  @see #getLastIntCalcDte
	 */
	public void setLastIntCalcDte(Date value)
	{
		this.lastIntCalcDte = value;
	}

	/**
	 *  Returns the current value of the lastIntCalcDte property.
#renderdoc($columnData)
	 *	@return The value of the lastIntCalcDte property.
	 *  @see #setLastIntCalcDte
	 */
	public Date getLastIntCalcDte()
	{
		return this.lastIntCalcDte;
	}	
	
	/**
	 *  Sets a new value to the interestRateCode property.
	 *	@param value New value for interestRateCode property.
	 *  @see #getInterestRateCode
	 */
	public void setInterestRateCode(String value)
	{
		this.interestRateCode = value;
	}

	/**
	 *  Returns the current value of the interestRateCode property.
#renderdoc($columnData)
	 *	@return The value of the interestRateCode property.
	 *  @see #setInterestRateCode
	 */
	public String getInterestRateCode()
	{
		return this.interestRateCode;
	}	
	
	/**
	 *  Sets a new value to the nextDeferralDte property.
	 *	@param value New value for nextDeferralDte property.
	 *  @see #getNextDeferralDte
	 */
	public void setNextDeferralDte(Date value)
	{
		this.nextDeferralDte = value;
	}

	/**
	 *  Returns the current value of the nextDeferralDte property.
#renderdoc($columnData)
	 *	@return The value of the nextDeferralDte property.
	 *  @see #setNextDeferralDte
	 */
	public Date getNextDeferralDte()
	{
		return this.nextDeferralDte;
	}	
	
	/**
	 *  Sets a new value to the adminCode property.
	 *	@param value New value for adminCode property.
	 *  @see #getAdminCode
	 */
	public void setAdminCode(String value)
	{
		this.adminCode = value;
	}

	/**
	 *  Returns the current value of the adminCode property.
#renderdoc($columnData)
	 *	@return The value of the adminCode property.
	 *  @see #setAdminCode
	 */
	public String getAdminCode()
	{
		return this.adminCode;
	}	
	
	/**
	 *  Sets a new value to the salAllowFrCode property.
	 *	@param value New value for salAllowFrCode property.
	 *  @see #getSalAllowFrCode
	 */
	public void setSalAllowFrCode(String value)
	{
		this.salAllowFrCode = value;
	}

	/**
	 *  Returns the current value of the salAllowFrCode property.
#renderdoc($columnData)
	 *	@return The value of the salAllowFrCode property.
	 *  @see #setSalAllowFrCode
	 */
	public String getSalAllowFrCode()
	{
		return this.salAllowFrCode;
	}	
	
	/**
	 *  Sets a new value to the beginDte property.
	 *	@param value New value for beginDte property.
	 *  @see #getBeginDte
	 */
	public void setBeginDte(Date value)
	{
		this.beginDte = value;
	}

	/**
	 *  Returns the current value of the beginDte property.
#renderdoc($columnData)
	 *	@return The value of the beginDte property.
	 *  @see #setBeginDte
	 */
	public Date getBeginDte()
	{
		return this.beginDte;
	}	
	
	/**
	 *  Sets a new value to the endDte property.
	 *	@param value New value for endDte property.
	 *  @see #getEndDte
	 */
	public void setEndDte(Date value)
	{
		this.endDte = value;
	}

	/**
	 *  Returns the current value of the endDte property.
#renderdoc($columnData)
	 *	@return The value of the endDte property.
	 *  @see #setEndDte
	 */
	public Date getEndDte()
	{
		return this.endDte;
	}	
	
	/**
	 *  Sets a new value to the salartAllowAmt property.
	 *	@param value New value for salartAllowAmt property.
	 *  @see #getSalartAllowAmt
	 */
	public void setSalartAllowAmt(Double value)
	{
		this.salartAllowAmt = value;
	}

	/**
	 *  Returns the current value of the salartAllowAmt property.
#renderdoc($columnData)
	 *	@return The value of the salartAllowAmt property.
	 *  @see #setSalartAllowAmt
	 */
	public Double getSalartAllowAmt()
	{
		return this.salartAllowAmt;
	}	
	
	/**
	 *  Sets a new value to the nextSalaryDte property.
	 *	@param value New value for nextSalaryDte property.
	 *  @see #getNextSalaryDte
	 */
	public void setNextSalaryDte(Date value)
	{
		this.nextSalaryDte = value;
	}

	/**
	 *  Returns the current value of the nextSalaryDte property.
#renderdoc($columnData)
	 *	@return The value of the nextSalaryDte property.
	 *  @see #setNextSalaryDte
	 */
	public Date getNextSalaryDte()
	{
		return this.nextSalaryDte;
	}	
	
	/**
	 *  Sets a new value to the lastActivityDte property.
	 *	@param value New value for lastActivityDte property.
	 *  @see #getLastActivityDte
	 */
	public void setLastActivityDte(Date value)
	{
		this.lastActivityDte = value;
	}

	/**
	 *  Returns the current value of the lastActivityDte property.
#renderdoc($columnData)
	 *	@return The value of the lastActivityDte property.
	 *  @see #setLastActivityDte
	 */
	public Date getLastActivityDte()
	{
		return this.lastActivityDte;
	}	
	
	/**
	 *  Sets a new value to the payNameCode property.
	 *	@param value New value for payNameCode property.
	 *  @see #getPayNameCode
	 */
	public void setPayNameCode(String value)
	{
		this.payNameCode = value;
	}

	/**
	 *  Returns the current value of the payNameCode property.
#renderdoc($columnData)
	 *	@return The value of the payNameCode property.
	 *  @see #setPayNameCode
	 */
	public String getPayNameCode()
	{
		return this.payNameCode;
	}	
	
	/**
	 *  Sets a new value to the payAddrCode property.
	 *	@param value New value for payAddrCode property.
	 *  @see #getPayAddrCode
	 */
	public void setPayAddrCode(String value)
	{
		this.payAddrCode = value;
	}

	/**
	 *  Returns the current value of the payAddrCode property.
#renderdoc($columnData)
	 *	@return The value of the payAddrCode property.
	 *  @see #setPayAddrCode
	 */
	public String getPayAddrCode()
	{
		return this.payAddrCode;
	}	
	
	/**
	 *  Sets a new value to the transRouteNum property.
	 *	@param value New value for transRouteNum property.
	 *  @see #getTransRouteNum
	 */
	public void setTransRouteNum(Integer value)
	{
		this.transRouteNum = value;
	}

	/**
	 *  Returns the current value of the transRouteNum property.
#renderdoc($columnData)
	 *	@return The value of the transRouteNum property.
	 *  @see #setTransRouteNum
	 */
	public Integer getTransRouteNum()
	{
		return this.transRouteNum;
	}	
	
	/**
	 *  Sets a new value to the accountNumber property.
	 *	@param value New value for accountNumber property.
	 *  @see #getAccountNumber
	 */
	public void setAccountNumber(String value)
	{
		this.accountNumber = value;
	}

	/**
	 *  Returns the current value of the accountNumber property.
#renderdoc($columnData)
	 *	@return The value of the accountNumber property.
	 *  @see #setAccountNumber
	 */
	public String getAccountNumber()
	{
		return this.accountNumber;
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
	 *  Sets a new value to the corpTaxNumber property.
	 *	@param value New value for corpTaxNumber property.
	 *  @see #getCorpTaxNumber
	 */
	public void setCorpTaxNumber(String value)
	{
		this.corpTaxNumber = value;
	}

	/**
	 *  Returns the current value of the corpTaxNumber property.
#renderdoc($columnData)
	 *	@return The value of the corpTaxNumber property.
	 *  @see #setCorpTaxNumber
	 */
	public String getCorpTaxNumber()
	{
		return this.corpTaxNumber;
	}	
	
	/**
	 *  Sets a new value to the corpTaxSuffix property.
	 *	@param value New value for corpTaxSuffix property.
	 *  @see #getCorpTaxSuffix
	 */
	public void setCorpTaxSuffix(String value)
	{
		this.corpTaxSuffix = value;
	}

	/**
	 *  Returns the current value of the corpTaxSuffix property.
#renderdoc($columnData)
	 *	@return The value of the corpTaxSuffix property.
	 *  @see #setCorpTaxSuffix
	 */
	public String getCorpTaxSuffix()
	{
		return this.corpTaxSuffix;
	}	
	
	/**
	 *  Sets a new value to the pendPrAcctAdj property.
	 *	@param value New value for pendPrAcctAdj property.
	 *  @see #getPendPrAcctAdj
	 */
	public void setPendPrAcctAdj(Double value)
	{
		this.pendPrAcctAdj = value;
	}

	/**
	 *  Returns the current value of the pendPrAcctAdj property.
#renderdoc($columnData)
	 *	@return The value of the pendPrAcctAdj property.
	 *  @see #setPendPrAcctAdj
	 */
	public Double getPendPrAcctAdj()
	{
		return this.pendPrAcctAdj;
	}	
	
	/**
	 *  Sets a new value to the netCommissionInd property.
	 *	@param value New value for netCommissionInd property.
	 *  @see #getNetCommissionInd
	 */
	public void setNetCommissionInd(String value)
	{
		this.netCommissionInd = value;
	}

	/**
	 *  Returns the current value of the netCommissionInd property.
#renderdoc($columnData)
	 *	@return The value of the netCommissionInd property.
	 *  @see #setNetCommissionInd
	 */
	public String getNetCommissionInd()
	{
		return this.netCommissionInd;
	}	
	
	/**
	 *  Sets a new value to the netCommEligDte property.
	 *	@param value New value for netCommEligDte property.
	 *  @see #getNetCommEligDte
	 */
	public void setNetCommEligDte(Date value)
	{
		this.netCommEligDte = value;
	}

	/**
	 *  Returns the current value of the netCommEligDte property.
#renderdoc($columnData)
	 *	@return The value of the netCommEligDte property.
	 *  @see #setNetCommEligDte
	 */
	public Date getNetCommEligDte()
	{
		return this.netCommEligDte;
	}	
	
	/**
	 *  Sets a new value to the retainCommBal property.
	 *	@param value New value for retainCommBal property.
	 *  @see #getRetainCommBal
	 */
	public void setRetainCommBal(Double value)
	{
		this.retainCommBal = value;
	}

	/**
	 *  Returns the current value of the retainCommBal property.
#renderdoc($columnData)
	 *	@return The value of the retainCommBal property.
	 *  @see #setRetainCommBal
	 */
	public Double getRetainCommBal()
	{
		return this.retainCommBal;
	}	
	
	/**
	 *  Sets a new value to the minCheckOverride property.
	 *	@param value New value for minCheckOverride property.
	 *  @see #getMinCheckOverride
	 */
	public void setMinCheckOverride(Double value)
	{
		this.minCheckOverride = value;
	}

	/**
	 *  Returns the current value of the minCheckOverride property.
#renderdoc($columnData)
	 *	@return The value of the minCheckOverride property.
	 *  @see #setMinCheckOverride
	 */
	public Double getMinCheckOverride()
	{
		return this.minCheckOverride;
	}	
	
	/**
	 *  Sets a new value to the minChkOrideInd property.
	 *	@param value New value for minChkOrideInd property.
	 *  @see #getMinChkOrideInd
	 */
	public void setMinChkOrideInd(String value)
	{
		this.minChkOrideInd = value;
	}

	/**
	 *  Returns the current value of the minChkOrideInd property.
#renderdoc($columnData)
	 *	@return The value of the minChkOrideInd property.
	 *  @see #setMinChkOrideInd
	 */
	public String getMinChkOrideInd()
	{
		return this.minChkOrideInd;
	}	
	
	/**
	 *  Sets a new value to the nextFileCode property.
	 *	@param value New value for nextFileCode property.
	 *  @see #getNextFileCode
	 */
	public void setNextFileCode(Integer value)
	{
		this.nextFileCode = value;
	}

	/**
	 *  Returns the current value of the nextFileCode property.
#renderdoc($columnData)
	 *	@return The value of the nextFileCode property.
	 *  @see #setNextFileCode
	 */
	public Integer getNextFileCode()
	{
		return this.nextFileCode;
	}	
	
	/**
	 *  Sets a new value to the regionCode property.
	 *	@param value New value for regionCode property.
	 *  @see #getRegionCode
	 */
	public void setRegionCode(String value)
	{
		this.regionCode = value;
	}

	/**
	 *  Returns the current value of the regionCode property.
#renderdoc($columnData)
	 *	@return The value of the regionCode property.
	 *  @see #setRegionCode
	 */
	public String getRegionCode()
	{
		return this.regionCode;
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
	 *  Sets a new value to the termAlert property.
	 *	@param value New value for termAlert property.
	 *  @see #getTermAlert
	 */
	public void setTermAlert(String value)
	{
		this.termAlert = value;
	}

	/**
	 *  Returns the current value of the termAlert property.
#renderdoc($columnData)
	 *	@return The value of the termAlert property.
	 *  @see #setTermAlert
	 */
	public String getTermAlert()
	{
		return this.termAlert;
	}	
	
	/**
	 *  Sets a new value to the agentType property.
	 *	@param value New value for agentType property.
	 *  @see #getAgentType
	 */
	public void setAgentType(String value)
	{
		this.agentType = value;
	}

	/**
	 *  Returns the current value of the agentType property.
#renderdoc($columnData)
	 *	@return The value of the agentType property.
	 *  @see #setAgentType
	 */
	public String getAgentType()
	{
		return this.agentType;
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
	 *  Sets a new value to the templateInd property.
	 *	@param value New value for templateInd property.
	 *  @see #getTemplateInd
	 */
	public void setTemplateInd(String value)
	{
		this.templateInd = value;
	}

	/**
	 *  Returns the current value of the templateInd property.
#renderdoc($columnData)
	 *	@return The value of the templateInd property.
	 *  @see #setTemplateInd
	 */
	public String getTemplateInd()
	{
		return this.templateInd;
	}	
	
	/**
	 *  Sets a new value to the templateId property.
	 *	@param value New value for templateId property.
	 *  @see #getTemplateId
	 */
	public void setTemplateId(String value)
	{
		this.templateId = value;
	}

	/**
	 *  Returns the current value of the templateId property.
#renderdoc($columnData)
	 *	@return The value of the templateId property.
	 *  @see #setTemplateId
	 */
	public String getTemplateId()
	{
		return this.templateId;
	}	
	
	/**
	 *  Sets a new value to the middleName property.
	 *	@param value New value for middleName property.
	 *  @see #getMiddleName
	 */
	public void setMiddleName(String value)
	{
		this.middleName = value;
	}

	/**
	 *  Returns the current value of the middleName property.
#renderdoc($columnData)
	 *	@return The value of the middleName property.
	 *  @see #setMiddleName
	 */
	public String getMiddleName()
	{
		return this.middleName;
	}	
	
	/**
	 *  Sets a new value to the crdNumber property.
	 *	@param value New value for crdNumber property.
	 *  @see #getCrdNumber
	 */
	public void setCrdNumber(String value)
	{
		this.crdNumber = value;
	}

	/**
	 *  Returns the current value of the crdNumber property.
#renderdoc($columnData)
	 *	@return The value of the crdNumber property.
	 *  @see #setCrdNumber
	 */
	public String getCrdNumber()
	{
		return this.crdNumber;
	}	
	
	/**
	 *  Sets a new value to the nasdLastVerDate property.
	 *	@param value New value for nasdLastVerDate property.
	 *  @see #getNasdLastVerDate
	 */
	public void setNasdLastVerDate(Date value)
	{
		this.nasdLastVerDate = value;
	}

	/**
	 *  Returns the current value of the nasdLastVerDate property.
#renderdoc($columnData)
	 *	@return The value of the nasdLastVerDate property.
	 *  @see #setNasdLastVerDate
	 */
	public Date getNasdLastVerDate()
	{
		return this.nasdLastVerDate;
	}	
	
	/**
	 *  Sets a new value to the fieldLocation property.
	 *	@param value New value for fieldLocation property.
	 *  @see #getFieldLocation
	 */
	public void setFieldLocation(String value)
	{
		this.fieldLocation = value;
	}

	/**
	 *  Returns the current value of the fieldLocation property.
#renderdoc($columnData)
	 *	@return The value of the fieldLocation property.
	 *  @see #setFieldLocation
	 */
	public String getFieldLocation()
	{
		return this.fieldLocation;
	}	
	
	/**
	 *  Sets a new value to the distTblTermInd property.
	 *	@param value New value for distTblTermInd property.
	 *  @see #getDistTblTermInd
	 */
	public void setDistTblTermInd(String value)
	{
		this.distTblTermInd = value;
	}

	/**
	 *  Returns the current value of the distTblTermInd property.
#renderdoc($columnData)
	 *	@return The value of the distTblTermInd property.
	 *  @see #setDistTblTermInd
	 */
	public String getDistTblTermInd()
	{
		return this.distTblTermInd;
	}	
	
	/**
	 *  Sets a new value to the serviceDate property.
	 *	@param value New value for serviceDate property.
	 *  @see #getServiceDate
	 */
	public void setServiceDate(Date value)
	{
		this.serviceDate = value;
	}

	/**
	 *  Returns the current value of the serviceDate property.
#renderdoc($columnData)
	 *	@return The value of the serviceDate property.
	 *  @see #setServiceDate
	 */
	public Date getServiceDate()
	{
		return this.serviceDate;
	}	
	
	/**
	 *  Sets a new value to the eoPolicyNumber property.
	 *	@param value New value for eoPolicyNumber property.
	 *  @see #getEoPolicyNumber
	 */
	public void setEoPolicyNumber(String value)
	{
		this.eoPolicyNumber = value;
	}

	/**
	 *  Returns the current value of the eoPolicyNumber property.
#renderdoc($columnData)
	 *	@return The value of the eoPolicyNumber property.
	 *  @see #setEoPolicyNumber
	 */
	public String getEoPolicyNumber()
	{
		return this.eoPolicyNumber;
	}	
	
	/**
	 *  Sets a new value to the eoEffectiveDate property.
	 *	@param value New value for eoEffectiveDate property.
	 *  @see #getEoEffectiveDate
	 */
	public void setEoEffectiveDate(Date value)
	{
		this.eoEffectiveDate = value;
	}

	/**
	 *  Returns the current value of the eoEffectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the eoEffectiveDate property.
	 *  @see #setEoEffectiveDate
	 */
	public Date getEoEffectiveDate()
	{
		return this.eoEffectiveDate;
	}	
	
	/**
	 *  Sets a new value to the eoEndDate property.
	 *	@param value New value for eoEndDate property.
	 *  @see #getEoEndDate
	 */
	public void setEoEndDate(Date value)
	{
		this.eoEndDate = value;
	}

	/**
	 *  Returns the current value of the eoEndDate property.
#renderdoc($columnData)
	 *	@return The value of the eoEndDate property.
	 *  @see #setEoEndDate
	 */
	public Date getEoEndDate()
	{
		return this.eoEndDate;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nmstrAgentId: ");
        buf.append(mstrAgentId);
		buf.append("\nmstrCompanyCode: ");
        buf.append(mstrCompanyCode);
		buf.append("\nprsnlCompanyCode: ");
        buf.append(prsnlCompanyCode);
		buf.append("\nprsnlAgentId: ");
        buf.append(prsnlAgentId);
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\neffectiveDte: ");
        buf.append(effectiveDte);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nlastStatChgDte: ");
        buf.append(lastStatChgDte);
		buf.append("\ninactiveBeginDte: ");
        buf.append(inactiveBeginDte);
		buf.append("\ninactiveEndDte: ");
        buf.append(inactiveEndDte);
		buf.append("\nagentStatus: ");
        buf.append(agentStatus);
		buf.append("\ntaxNumber: ");
        buf.append(taxNumber);
		buf.append("\ntaxSuffix: ");
        buf.append(taxSuffix);
		buf.append("\npayeeInd: ");
        buf.append(payeeInd);
		buf.append("\ninactReasonCode: ");
        buf.append(inactReasonCode);
		buf.append("\ntermReasonCode: ");
        buf.append(termReasonCode);
		buf.append("\nholdCode: ");
        buf.append(holdCode);
		buf.append("\nholdEffectiveDte: ");
        buf.append(holdEffectiveDte);
		buf.append("\nlastName: ");
        buf.append(lastName);
		buf.append("\nfirstName: ");
        buf.append(firstName);
		buf.append("\nnamePrefix: ");
        buf.append(namePrefix);
		buf.append("\nnameSuffix: ");
        buf.append(nameSuffix);
		buf.append("\nsexCode: ");
        buf.append(sexCode);
		buf.append("\nbirthDte: ");
        buf.append(birthDte);
		buf.append("\ncorporateName: ");
        buf.append(corporateName);
		buf.append("\nemployeeInd: ");
        buf.append(employeeInd);
		buf.append("\nagencyNumber: ");
        buf.append(agencyNumber);
		buf.append("\nprDbBalEffDte: ");
        buf.append(prDbBalEffDte);
		buf.append("\nadvanceBalance: ");
        buf.append(advanceBalance);
		buf.append("\nadvIntRateCode: ");
        buf.append(advIntRateCode);
		buf.append("\nadvIntCalcDte: ");
        buf.append(advIntCalcDte);
		buf.append("\npendingAdvBal: ");
        buf.append(pendingAdvBal);
		buf.append("\npendingAdvCr: ");
        buf.append(pendingAdvCr);
		buf.append("\nmaxAdvBal: ");
        buf.append(maxAdvBal);
		buf.append("\nprotectCommLim: ");
        buf.append(protectCommLim);
		buf.append("\naccountBalance: ");
        buf.append(accountBalance);
		buf.append("\ndeferralType: ");
        buf.append(deferralType);
		buf.append("\ndeferalDef: ");
        buf.append(deferalDef);
		buf.append("\ndeferralAmtPct: ");
        buf.append(deferralAmtPct);
		buf.append("\nfrequencyCode: ");
        buf.append(frequencyCode);
		buf.append("\nlastIntCalcDte: ");
        buf.append(lastIntCalcDte);
		buf.append("\ninterestRateCode: ");
        buf.append(interestRateCode);
		buf.append("\nnextDeferralDte: ");
        buf.append(nextDeferralDte);
		buf.append("\nadminCode: ");
        buf.append(adminCode);
		buf.append("\nsalAllowFrCode: ");
        buf.append(salAllowFrCode);
		buf.append("\nbeginDte: ");
        buf.append(beginDte);
		buf.append("\nendDte: ");
        buf.append(endDte);
		buf.append("\nsalartAllowAmt: ");
        buf.append(salartAllowAmt);
		buf.append("\nnextSalaryDte: ");
        buf.append(nextSalaryDte);
		buf.append("\nlastActivityDte: ");
        buf.append(lastActivityDte);
		buf.append("\npayNameCode: ");
        buf.append(payNameCode);
		buf.append("\npayAddrCode: ");
        buf.append(payAddrCode);
		buf.append("\ntransRouteNum: ");
        buf.append(transRouteNum);
		buf.append("\naccountNumber: ");
        buf.append(accountNumber);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nuserArea2: ");
        buf.append(userArea2);
		buf.append("\ncorpTaxNumber: ");
        buf.append(corpTaxNumber);
		buf.append("\ncorpTaxSuffix: ");
        buf.append(corpTaxSuffix);
		buf.append("\npendPrAcctAdj: ");
        buf.append(pendPrAcctAdj);
		buf.append("\nnetCommissionInd: ");
        buf.append(netCommissionInd);
		buf.append("\nnetCommEligDte: ");
        buf.append(netCommEligDte);
		buf.append("\nretainCommBal: ");
        buf.append(retainCommBal);
		buf.append("\nminCheckOverride: ");
        buf.append(minCheckOverride);
		buf.append("\nminChkOrideInd: ");
        buf.append(minChkOrideInd);
		buf.append("\nnextFileCode: ");
        buf.append(nextFileCode);
		buf.append("\nregionCode: ");
        buf.append(regionCode);
		buf.append("\nssnVerifyInd: ");
        buf.append(ssnVerifyInd);
		buf.append("\ntermAlert: ");
        buf.append(termAlert);
		buf.append("\nagentType: ");
        buf.append(agentType);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\ntemplateInd: ");
        buf.append(templateInd);
		buf.append("\ntemplateId: ");
        buf.append(templateId);
		buf.append("\nmiddleName: ");
        buf.append(middleName);
		buf.append("\ncrdNumber: ");
        buf.append(crdNumber);
		buf.append("\nnasdLastVerDate: ");
        buf.append(nasdLastVerDate);
		buf.append("\nfieldLocation: ");
        buf.append(fieldLocation);
		buf.append("\ndistTblTermInd: ");
        buf.append(distTblTermInd);
		buf.append("\nserviceDate: ");
        buf.append(serviceDate);
		buf.append("\neoPolicyNumber: ");
        buf.append(eoPolicyNumber);
		buf.append("\neoEffectiveDate: ");
        buf.append(eoEffectiveDate);
		buf.append("\neoEndDate: ");
        buf.append(eoEndDate);
// SHK
		buf.append("\nrevertBalanceTo: ");
        buf.append(revertBalanceTo);
		buf.append("\nsalesForceId: ");
        buf.append(salesForceId);
// SHK
        return buf.toString();
    }
// SHK
	/**
	 *  Sets a new value to the revertBalanceTo property.
	 *  @param value New value for revertBalanceTo property.
	 *  @see #getRevertBalanceTo
	 */
	public void setRevertBalanceTo(String value) {
		this.revertBalanceTo = value;
	}

	/**
	 *  Returns the current value of the revertBalanceTo property.
#renderdoc(pcolumnName: REVERT_BALANCE_TO columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: revertBalanceTo modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *  @return The value of the revertBalanceTo property.
	 *  @see #setRevertBalanceTo
	 */
	public String getRevertBalanceTo() {
		return this.revertBalanceTo;
	}

	/**
	 *  Sets a new value to the salesForceId property.
	 *  @param value New value for salesForceId property.
	 *  @see #getSalesForceId
	 */
	public void setSalesForceId(String value) {
		this.salesForceId = value;
	}

	/**
	 *  Returns the current value of the salesForceId property.
#renderdoc(pcolumnName: ENTITY_ID columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: salesForceId modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *  @return The value of the salesForceId property.
	 *  @see #setSalesForceId
	 */
	public String getSalesForceId() {
		return this.salesForceId;
	}
// SHK
}
