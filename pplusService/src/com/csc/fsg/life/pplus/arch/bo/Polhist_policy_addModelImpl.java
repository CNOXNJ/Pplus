package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the POLHIST_POLICY_ADD table.
**/
public class Polhist_policy_addModelImpl 
	extends BaseBusinessObject
	implements Polhist_policy_addModel
{

	private String companyCode;
	private String policyNumber;
	private Integer fileCode;
	private String insuredLastName;
	private Double anticipatedAnnualPrem;
	private Double modalPremium;
	private Double coverageFaceAmount;
	private String issueState;
	private Date issueDate;
	private String policyStatus;
	private String statutoryCompanyCode;
	private String productCode;
	private String commissionIndicator;
	private String advanceIndicator;
	private String billingClientNumber;
	private String billingFrequency;
	private String billOptionCode;
	private String beginSkipDate1;
	private Integer numberOfSkips1;
	private String restartBillingDate1;
	private String beginSkipDate2;
	private Integer numberOfSkips2;
	private String restartBillingDate2;
	private String userArea1;
	private String userArea2;
	private Integer issueAge;
	private String coveragePlanCode;
	private String lineOfBusinessCode;
	private String servicingAgencyCode;
	private String servicingAgent;
	private String servicingAgentProfile;
	private Date applicationSignedDate;
	private Double totalPolicyAdvances;
	private Double totalPolicyRecoupments;
	private String marketGroupCode;
	private String commissionMethod;
	private String specialCaseIndicator;
	private String participationCode;
	private String pensionCode;
	private String qualificationCode;
	private String groupIndividualCode;
	private String targetIndicator;
	private String insuredSex;
	private Integer numberOfLives;
	private String jointInd;
	private String premiumClassCode;
	private String specialClassCode;
	private String replacementType;
	private String coverageQualifier;
	private String nonStandardInd;
	private Double nonStandardPremium;
	private String specialClassCommissionCode;
	private Double specialClassPremium;
	private String ratingFactorCommissionCode;
	private Double ratingFactorPremium;
	private String flatExtraCommissionCode;
	private Double flatExtraPremium;
	private Date paidToDate;
	private String underwritingStatusCode;
	private String agentConflictOverrideInd;
	private String deleteOriginationCode;
	private String residentState;
	private String issueCounty;
	private String adminPolicyNumber;
	private Date planEffectiveDate;
	private Date underwritingAcceptDate;
	private String planName;
	private String admnClassCode;
	private Date insuredDob;
	private String signingAgent;
	private String planId;
	private String concurrencyCode;
	private String commOptionCode;

	/**
	   Creates a new Polhist_policy_addModelImpl object.
	**/
	public Polhist_policy_addModelImpl()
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
	   Creates a new Polhist_policy_addModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Polhist_policy_addModelImpl(Polhist_policy_addModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		fileCode = model.getFileCode();
		insuredLastName = model.getInsuredLastName();
		anticipatedAnnualPrem = model.getAnticipatedAnnualPrem();
		modalPremium = model.getModalPremium();
		coverageFaceAmount = model.getCoverageFaceAmount();
		issueState = model.getIssueState();
		issueDate = model.getIssueDate();
		policyStatus = model.getPolicyStatus();
		statutoryCompanyCode = model.getStatutoryCompanyCode();
		productCode = model.getProductCode();
		commissionIndicator = model.getCommissionIndicator();
		advanceIndicator = model.getAdvanceIndicator();
		billingClientNumber = model.getBillingClientNumber();
		billingFrequency = model.getBillingFrequency();
		billOptionCode = model.getBillOptionCode();
		beginSkipDate1 = model.getBeginSkipDate1();
		numberOfSkips1 = model.getNumberOfSkips1();
		restartBillingDate1 = model.getRestartBillingDate1();
		beginSkipDate2 = model.getBeginSkipDate2();
		numberOfSkips2 = model.getNumberOfSkips2();
		restartBillingDate2 = model.getRestartBillingDate2();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		issueAge = model.getIssueAge();
		coveragePlanCode = model.getCoveragePlanCode();
		lineOfBusinessCode = model.getLineOfBusinessCode();
		servicingAgencyCode = model.getServicingAgencyCode();
		servicingAgent = model.getServicingAgent();
		servicingAgentProfile = model.getServicingAgentProfile();
		applicationSignedDate = model.getApplicationSignedDate();
		totalPolicyAdvances = model.getTotalPolicyAdvances();
		totalPolicyRecoupments = model.getTotalPolicyRecoupments();
		marketGroupCode = model.getMarketGroupCode();
		commissionMethod = model.getCommissionMethod();
		specialCaseIndicator = model.getSpecialCaseIndicator();
		participationCode = model.getParticipationCode();
		pensionCode = model.getPensionCode();
		qualificationCode = model.getQualificationCode();
		groupIndividualCode = model.getGroupIndividualCode();
		targetIndicator = model.getTargetIndicator();
		insuredSex = model.getInsuredSex();
		numberOfLives = model.getNumberOfLives();
		jointInd = model.getJointInd();
		premiumClassCode = model.getPremiumClassCode();
		specialClassCode = model.getSpecialClassCode();
		replacementType = model.getReplacementType();
		coverageQualifier = model.getCoverageQualifier();
		nonStandardInd = model.getNonStandardInd();
		nonStandardPremium = model.getNonStandardPremium();
		specialClassCommissionCode = model.getSpecialClassCommissionCode();
		specialClassPremium = model.getSpecialClassPremium();
		ratingFactorCommissionCode = model.getRatingFactorCommissionCode();
		ratingFactorPremium = model.getRatingFactorPremium();
		flatExtraCommissionCode = model.getFlatExtraCommissionCode();
		flatExtraPremium = model.getFlatExtraPremium();
		paidToDate = model.getPaidToDate();
		underwritingStatusCode = model.getUnderwritingStatusCode();
		agentConflictOverrideInd = model.getAgentConflictOverrideInd();
		deleteOriginationCode = model.getDeleteOriginationCode();
		residentState = model.getResidentState();
		issueCounty = model.getIssueCounty();
		adminPolicyNumber = model.getAdminPolicyNumber();
		planEffectiveDate = model.getPlanEffectiveDate();
		underwritingAcceptDate = model.getUnderwritingAcceptDate();
		planName = model.getPlanName();
		admnClassCode = model.getAdmnClassCode();
		insuredDob = model.getInsuredDob();
		signingAgent = model.getSigningAgent();
		planId = model.getPlanId();
		concurrencyCode = model.getConcurrencyCode();
		commOptionCode = model.getCommOptionCode();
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
	 *  Sets a new value to the policyNumber property.
	 *	@param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value)
	{
		this.policyNumber = value;
	}

	/**
	 *  Returns the current value of the policyNumber property.
#renderdoc($columnData)
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return this.policyNumber;
	}	
	
	/**
	 *  Sets a new value to the fileCode property.
	 *	@param value New value for fileCode property.
	 *  @see #getFileCode
	 */
	public void setFileCode(Integer value)
	{
		this.fileCode = value;
	}

	/**
	 *  Returns the current value of the fileCode property.
#renderdoc($columnData)
	 *	@return The value of the fileCode property.
	 *  @see #setFileCode
	 */
	public Integer getFileCode()
	{
		return this.fileCode;
	}	
	
	/**
	 *  Sets a new value to the insuredLastName property.
	 *	@param value New value for insuredLastName property.
	 *  @see #getInsuredLastName
	 */
	public void setInsuredLastName(String value)
	{
		this.insuredLastName = value;
	}

	/**
	 *  Returns the current value of the insuredLastName property.
#renderdoc($columnData)
	 *	@return The value of the insuredLastName property.
	 *  @see #setInsuredLastName
	 */
	public String getInsuredLastName()
	{
		return this.insuredLastName;
	}	
	
	/**
	 *  Sets a new value to the anticipatedAnnualPrem property.
	 *	@param value New value for anticipatedAnnualPrem property.
	 *  @see #getAnticipatedAnnualPrem
	 */
	public void setAnticipatedAnnualPrem(Double value)
	{
		this.anticipatedAnnualPrem = value;
	}

	/**
	 *  Returns the current value of the anticipatedAnnualPrem property.
#renderdoc($columnData)
	 *	@return The value of the anticipatedAnnualPrem property.
	 *  @see #setAnticipatedAnnualPrem
	 */
	public Double getAnticipatedAnnualPrem()
	{
		return this.anticipatedAnnualPrem;
	}	
	
	/**
	 *  Sets a new value to the modalPremium property.
	 *	@param value New value for modalPremium property.
	 *  @see #getModalPremium
	 */
	public void setModalPremium(Double value)
	{
		this.modalPremium = value;
	}

	/**
	 *  Returns the current value of the modalPremium property.
#renderdoc($columnData)
	 *	@return The value of the modalPremium property.
	 *  @see #setModalPremium
	 */
	public Double getModalPremium()
	{
		return this.modalPremium;
	}	
	
	/**
	 *  Sets a new value to the coverageFaceAmount property.
	 *	@param value New value for coverageFaceAmount property.
	 *  @see #getCoverageFaceAmount
	 */
	public void setCoverageFaceAmount(Double value)
	{
		this.coverageFaceAmount = value;
	}

	/**
	 *  Returns the current value of the coverageFaceAmount property.
#renderdoc($columnData)
	 *	@return The value of the coverageFaceAmount property.
	 *  @see #setCoverageFaceAmount
	 */
	public Double getCoverageFaceAmount()
	{
		return this.coverageFaceAmount;
	}	
	
	/**
	 *  Sets a new value to the issueState property.
	 *	@param value New value for issueState property.
	 *  @see #getIssueState
	 */
	public void setIssueState(String value)
	{
		this.issueState = value;
	}

	/**
	 *  Returns the current value of the issueState property.
#renderdoc($columnData)
	 *	@return The value of the issueState property.
	 *  @see #setIssueState
	 */
	public String getIssueState()
	{
		return this.issueState;
	}	
	
	/**
	 *  Sets a new value to the issueDate property.
	 *	@param value New value for issueDate property.
	 *  @see #getIssueDate
	 */
	public void setIssueDate(Date value)
	{
		this.issueDate = value;
	}

	/**
	 *  Returns the current value of the issueDate property.
#renderdoc($columnData)
	 *	@return The value of the issueDate property.
	 *  @see #setIssueDate
	 */
	public Date getIssueDate()
	{
		return this.issueDate;
	}	
	
	/**
	 *  Sets a new value to the policyStatus property.
	 *	@param value New value for policyStatus property.
	 *  @see #getPolicyStatus
	 */
	public void setPolicyStatus(String value)
	{
		this.policyStatus = value;
	}

	/**
	 *  Returns the current value of the policyStatus property.
#renderdoc($columnData)
	 *	@return The value of the policyStatus property.
	 *  @see #setPolicyStatus
	 */
	public String getPolicyStatus()
	{
		return this.policyStatus;
	}	
	
	/**
	 *  Sets a new value to the statutoryCompanyCode property.
	 *	@param value New value for statutoryCompanyCode property.
	 *  @see #getStatutoryCompanyCode
	 */
	public void setStatutoryCompanyCode(String value)
	{
		this.statutoryCompanyCode = value;
	}

	/**
	 *  Returns the current value of the statutoryCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the statutoryCompanyCode property.
	 *  @see #setStatutoryCompanyCode
	 */
	public String getStatutoryCompanyCode()
	{
		return this.statutoryCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the productCode property.
	 *	@param value New value for productCode property.
	 *  @see #getProductCode
	 */
	public void setProductCode(String value)
	{
		this.productCode = value;
	}

	/**
	 *  Returns the current value of the productCode property.
#renderdoc($columnData)
	 *	@return The value of the productCode property.
	 *  @see #setProductCode
	 */
	public String getProductCode()
	{
		return this.productCode;
	}	
	
	/**
	 *  Sets a new value to the commissionIndicator property.
	 *	@param value New value for commissionIndicator property.
	 *  @see #getCommissionIndicator
	 */
	public void setCommissionIndicator(String value)
	{
		this.commissionIndicator = value;
	}

	/**
	 *  Returns the current value of the commissionIndicator property.
#renderdoc($columnData)
	 *	@return The value of the commissionIndicator property.
	 *  @see #setCommissionIndicator
	 */
	public String getCommissionIndicator()
	{
		return this.commissionIndicator;
	}	
	
	/**
	 *  Sets a new value to the advanceIndicator property.
	 *	@param value New value for advanceIndicator property.
	 *  @see #getAdvanceIndicator
	 */
	public void setAdvanceIndicator(String value)
	{
		this.advanceIndicator = value;
	}

	/**
	 *  Returns the current value of the advanceIndicator property.
#renderdoc($columnData)
	 *	@return The value of the advanceIndicator property.
	 *  @see #setAdvanceIndicator
	 */
	public String getAdvanceIndicator()
	{
		return this.advanceIndicator;
	}	
	
	/**
	 *  Sets a new value to the billingClientNumber property.
	 *	@param value New value for billingClientNumber property.
	 *  @see #getBillingClientNumber
	 */
	public void setBillingClientNumber(String value)
	{
		this.billingClientNumber = value;
	}

	/**
	 *  Returns the current value of the billingClientNumber property.
#renderdoc($columnData)
	 *	@return The value of the billingClientNumber property.
	 *  @see #setBillingClientNumber
	 */
	public String getBillingClientNumber()
	{
		return this.billingClientNumber;
	}	
	
	/**
	 *  Sets a new value to the billingFrequency property.
	 *	@param value New value for billingFrequency property.
	 *  @see #getBillingFrequency
	 */
	public void setBillingFrequency(String value)
	{
		this.billingFrequency = value;
	}

	/**
	 *  Returns the current value of the billingFrequency property.
#renderdoc($columnData)
	 *	@return The value of the billingFrequency property.
	 *  @see #setBillingFrequency
	 */
	public String getBillingFrequency()
	{
		return this.billingFrequency;
	}	
	
	/**
	 *  Sets a new value to the billOptionCode property.
	 *	@param value New value for billOptionCode property.
	 *  @see #getBillOptionCode
	 */
	public void setBillOptionCode(String value)
	{
		this.billOptionCode = value;
	}

	/**
	 *  Returns the current value of the billOptionCode property.
#renderdoc($columnData)
	 *	@return The value of the billOptionCode property.
	 *  @see #setBillOptionCode
	 */
	public String getBillOptionCode()
	{
		return this.billOptionCode;
	}	
	
	/**
	 *  Sets a new value to the beginSkipDate1 property.
	 *	@param value New value for beginSkipDate1 property.
	 *  @see #getBeginSkipDate1
	 */
	public void setBeginSkipDate1(String value)
	{
		this.beginSkipDate1 = value;
	}

	/**
	 *  Returns the current value of the beginSkipDate1 property.
#renderdoc($columnData)
	 *	@return The value of the beginSkipDate1 property.
	 *  @see #setBeginSkipDate1
	 */
	public String getBeginSkipDate1()
	{
		return this.beginSkipDate1;
	}	
	
	/**
	 *  Sets a new value to the numberOfSkips1 property.
	 *	@param value New value for numberOfSkips1 property.
	 *  @see #getNumberOfSkips1
	 */
	public void setNumberOfSkips1(Integer value)
	{
		this.numberOfSkips1 = value;
	}

	/**
	 *  Returns the current value of the numberOfSkips1 property.
#renderdoc($columnData)
	 *	@return The value of the numberOfSkips1 property.
	 *  @see #setNumberOfSkips1
	 */
	public Integer getNumberOfSkips1()
	{
		return this.numberOfSkips1;
	}	
	
	/**
	 *  Sets a new value to the restartBillingDate1 property.
	 *	@param value New value for restartBillingDate1 property.
	 *  @see #getRestartBillingDate1
	 */
	public void setRestartBillingDate1(String value)
	{
		this.restartBillingDate1 = value;
	}

	/**
	 *  Returns the current value of the restartBillingDate1 property.
#renderdoc($columnData)
	 *	@return The value of the restartBillingDate1 property.
	 *  @see #setRestartBillingDate1
	 */
	public String getRestartBillingDate1()
	{
		return this.restartBillingDate1;
	}	
	
	/**
	 *  Sets a new value to the beginSkipDate2 property.
	 *	@param value New value for beginSkipDate2 property.
	 *  @see #getBeginSkipDate2
	 */
	public void setBeginSkipDate2(String value)
	{
		this.beginSkipDate2 = value;
	}

	/**
	 *  Returns the current value of the beginSkipDate2 property.
#renderdoc($columnData)
	 *	@return The value of the beginSkipDate2 property.
	 *  @see #setBeginSkipDate2
	 */
	public String getBeginSkipDate2()
	{
		return this.beginSkipDate2;
	}	
	
	/**
	 *  Sets a new value to the numberOfSkips2 property.
	 *	@param value New value for numberOfSkips2 property.
	 *  @see #getNumberOfSkips2
	 */
	public void setNumberOfSkips2(Integer value)
	{
		this.numberOfSkips2 = value;
	}

	/**
	 *  Returns the current value of the numberOfSkips2 property.
#renderdoc($columnData)
	 *	@return The value of the numberOfSkips2 property.
	 *  @see #setNumberOfSkips2
	 */
	public Integer getNumberOfSkips2()
	{
		return this.numberOfSkips2;
	}	
	
	/**
	 *  Sets a new value to the restartBillingDate2 property.
	 *	@param value New value for restartBillingDate2 property.
	 *  @see #getRestartBillingDate2
	 */
	public void setRestartBillingDate2(String value)
	{
		this.restartBillingDate2 = value;
	}

	/**
	 *  Returns the current value of the restartBillingDate2 property.
#renderdoc($columnData)
	 *	@return The value of the restartBillingDate2 property.
	 *  @see #setRestartBillingDate2
	 */
	public String getRestartBillingDate2()
	{
		return this.restartBillingDate2;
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
	 *  Sets a new value to the issueAge property.
	 *	@param value New value for issueAge property.
	 *  @see #getIssueAge
	 */
	public void setIssueAge(Integer value)
	{
		this.issueAge = value;
	}

	/**
	 *  Returns the current value of the issueAge property.
#renderdoc($columnData)
	 *	@return The value of the issueAge property.
	 *  @see #setIssueAge
	 */
	public Integer getIssueAge()
	{
		return this.issueAge;
	}	
	
	/**
	 *  Sets a new value to the coveragePlanCode property.
	 *	@param value New value for coveragePlanCode property.
	 *  @see #getCoveragePlanCode
	 */
	public void setCoveragePlanCode(String value)
	{
		this.coveragePlanCode = value;
	}

	/**
	 *  Returns the current value of the coveragePlanCode property.
#renderdoc($columnData)
	 *	@return The value of the coveragePlanCode property.
	 *  @see #setCoveragePlanCode
	 */
	public String getCoveragePlanCode()
	{
		return this.coveragePlanCode;
	}	
	
	/**
	 *  Sets a new value to the lineOfBusinessCode property.
	 *	@param value New value for lineOfBusinessCode property.
	 *  @see #getLineOfBusinessCode
	 */
	public void setLineOfBusinessCode(String value)
	{
		this.lineOfBusinessCode = value;
	}

	/**
	 *  Returns the current value of the lineOfBusinessCode property.
#renderdoc($columnData)
	 *	@return The value of the lineOfBusinessCode property.
	 *  @see #setLineOfBusinessCode
	 */
	public String getLineOfBusinessCode()
	{
		return this.lineOfBusinessCode;
	}	
	
	/**
	 *  Sets a new value to the servicingAgencyCode property.
	 *	@param value New value for servicingAgencyCode property.
	 *  @see #getServicingAgencyCode
	 */
	public void setServicingAgencyCode(String value)
	{
		this.servicingAgencyCode = value;
	}

	/**
	 *  Returns the current value of the servicingAgencyCode property.
#renderdoc($columnData)
	 *	@return The value of the servicingAgencyCode property.
	 *  @see #setServicingAgencyCode
	 */
	public String getServicingAgencyCode()
	{
		return this.servicingAgencyCode;
	}	
	
	/**
	 *  Sets a new value to the servicingAgent property.
	 *	@param value New value for servicingAgent property.
	 *  @see #getServicingAgent
	 */
	public void setServicingAgent(String value)
	{
		this.servicingAgent = value;
	}

	/**
	 *  Returns the current value of the servicingAgent property.
#renderdoc($columnData)
	 *	@return The value of the servicingAgent property.
	 *  @see #setServicingAgent
	 */
	public String getServicingAgent()
	{
		return this.servicingAgent;
	}	
	
	/**
	 *  Sets a new value to the servicingAgentProfile property.
	 *	@param value New value for servicingAgentProfile property.
	 *  @see #getServicingAgentProfile
	 */
	public void setServicingAgentProfile(String value)
	{
		this.servicingAgentProfile = value;
	}

	/**
	 *  Returns the current value of the servicingAgentProfile property.
#renderdoc($columnData)
	 *	@return The value of the servicingAgentProfile property.
	 *  @see #setServicingAgentProfile
	 */
	public String getServicingAgentProfile()
	{
		return this.servicingAgentProfile;
	}	
	
	/**
	 *  Sets a new value to the applicationSignedDate property.
	 *	@param value New value for applicationSignedDate property.
	 *  @see #getApplicationSignedDate
	 */
	public void setApplicationSignedDate(Date value)
	{
		this.applicationSignedDate = value;
	}

	/**
	 *  Returns the current value of the applicationSignedDate property.
#renderdoc($columnData)
	 *	@return The value of the applicationSignedDate property.
	 *  @see #setApplicationSignedDate
	 */
	public Date getApplicationSignedDate()
	{
		return this.applicationSignedDate;
	}	
	
	/**
	 *  Sets a new value to the totalPolicyAdvances property.
	 *	@param value New value for totalPolicyAdvances property.
	 *  @see #getTotalPolicyAdvances
	 */
	public void setTotalPolicyAdvances(Double value)
	{
		this.totalPolicyAdvances = value;
	}

	/**
	 *  Returns the current value of the totalPolicyAdvances property.
#renderdoc($columnData)
	 *	@return The value of the totalPolicyAdvances property.
	 *  @see #setTotalPolicyAdvances
	 */
	public Double getTotalPolicyAdvances()
	{
		return this.totalPolicyAdvances;
	}	
	
	/**
	 *  Sets a new value to the totalPolicyRecoupments property.
	 *	@param value New value for totalPolicyRecoupments property.
	 *  @see #getTotalPolicyRecoupments
	 */
	public void setTotalPolicyRecoupments(Double value)
	{
		this.totalPolicyRecoupments = value;
	}

	/**
	 *  Returns the current value of the totalPolicyRecoupments property.
#renderdoc($columnData)
	 *	@return The value of the totalPolicyRecoupments property.
	 *  @see #setTotalPolicyRecoupments
	 */
	public Double getTotalPolicyRecoupments()
	{
		return this.totalPolicyRecoupments;
	}	
	
	/**
	 *  Sets a new value to the marketGroupCode property.
	 *	@param value New value for marketGroupCode property.
	 *  @see #getMarketGroupCode
	 */
	public void setMarketGroupCode(String value)
	{
		this.marketGroupCode = value;
	}

	/**
	 *  Returns the current value of the marketGroupCode property.
#renderdoc($columnData)
	 *	@return The value of the marketGroupCode property.
	 *  @see #setMarketGroupCode
	 */
	public String getMarketGroupCode()
	{
		return this.marketGroupCode;
	}	
	
	/**
	 *  Sets a new value to the commissionMethod property.
	 *	@param value New value for commissionMethod property.
	 *  @see #getCommissionMethod
	 */
	public void setCommissionMethod(String value)
	{
		this.commissionMethod = value;
	}

	/**
	 *  Returns the current value of the commissionMethod property.
#renderdoc($columnData)
	 *	@return The value of the commissionMethod property.
	 *  @see #setCommissionMethod
	 */
	public String getCommissionMethod()
	{
		return this.commissionMethod;
	}	
	
	/**
	 *  Sets a new value to the specialCaseIndicator property.
	 *	@param value New value for specialCaseIndicator property.
	 *  @see #getSpecialCaseIndicator
	 */
	public void setSpecialCaseIndicator(String value)
	{
		this.specialCaseIndicator = value;
	}

	/**
	 *  Returns the current value of the specialCaseIndicator property.
#renderdoc($columnData)
	 *	@return The value of the specialCaseIndicator property.
	 *  @see #setSpecialCaseIndicator
	 */
	public String getSpecialCaseIndicator()
	{
		return this.specialCaseIndicator;
	}	
	
	/**
	 *  Sets a new value to the participationCode property.
	 *	@param value New value for participationCode property.
	 *  @see #getParticipationCode
	 */
	public void setParticipationCode(String value)
	{
		this.participationCode = value;
	}

	/**
	 *  Returns the current value of the participationCode property.
#renderdoc($columnData)
	 *	@return The value of the participationCode property.
	 *  @see #setParticipationCode
	 */
	public String getParticipationCode()
	{
		return this.participationCode;
	}	
	
	/**
	 *  Sets a new value to the pensionCode property.
	 *	@param value New value for pensionCode property.
	 *  @see #getPensionCode
	 */
	public void setPensionCode(String value)
	{
		this.pensionCode = value;
	}

	/**
	 *  Returns the current value of the pensionCode property.
#renderdoc($columnData)
	 *	@return The value of the pensionCode property.
	 *  @see #setPensionCode
	 */
	public String getPensionCode()
	{
		return this.pensionCode;
	}	
	
	/**
	 *  Sets a new value to the qualificationCode property.
	 *	@param value New value for qualificationCode property.
	 *  @see #getQualificationCode
	 */
	public void setQualificationCode(String value)
	{
		this.qualificationCode = value;
	}

	/**
	 *  Returns the current value of the qualificationCode property.
#renderdoc($columnData)
	 *	@return The value of the qualificationCode property.
	 *  @see #setQualificationCode
	 */
	public String getQualificationCode()
	{
		return this.qualificationCode;
	}	
	
	/**
	 *  Sets a new value to the groupIndividualCode property.
	 *	@param value New value for groupIndividualCode property.
	 *  @see #getGroupIndividualCode
	 */
	public void setGroupIndividualCode(String value)
	{
		this.groupIndividualCode = value;
	}

	/**
	 *  Returns the current value of the groupIndividualCode property.
#renderdoc($columnData)
	 *	@return The value of the groupIndividualCode property.
	 *  @see #setGroupIndividualCode
	 */
	public String getGroupIndividualCode()
	{
		return this.groupIndividualCode;
	}	
	
	/**
	 *  Sets a new value to the targetIndicator property.
	 *	@param value New value for targetIndicator property.
	 *  @see #getTargetIndicator
	 */
	public void setTargetIndicator(String value)
	{
		this.targetIndicator = value;
	}

	/**
	 *  Returns the current value of the targetIndicator property.
#renderdoc($columnData)
	 *	@return The value of the targetIndicator property.
	 *  @see #setTargetIndicator
	 */
	public String getTargetIndicator()
	{
		return this.targetIndicator;
	}	
	
	/**
	 *  Sets a new value to the insuredSex property.
	 *	@param value New value for insuredSex property.
	 *  @see #getInsuredSex
	 */
	public void setInsuredSex(String value)
	{
		this.insuredSex = value;
	}

	/**
	 *  Returns the current value of the insuredSex property.
#renderdoc($columnData)
	 *	@return The value of the insuredSex property.
	 *  @see #setInsuredSex
	 */
	public String getInsuredSex()
	{
		return this.insuredSex;
	}	
	
	/**
	 *  Sets a new value to the numberOfLives property.
	 *	@param value New value for numberOfLives property.
	 *  @see #getNumberOfLives
	 */
	public void setNumberOfLives(Integer value)
	{
		this.numberOfLives = value;
	}

	/**
	 *  Returns the current value of the numberOfLives property.
#renderdoc($columnData)
	 *	@return The value of the numberOfLives property.
	 *  @see #setNumberOfLives
	 */
	public Integer getNumberOfLives()
	{
		return this.numberOfLives;
	}	
	
	/**
	 *  Sets a new value to the jointInd property.
	 *	@param value New value for jointInd property.
	 *  @see #getJointInd
	 */
	public void setJointInd(String value)
	{
		this.jointInd = value;
	}

	/**
	 *  Returns the current value of the jointInd property.
#renderdoc($columnData)
	 *	@return The value of the jointInd property.
	 *  @see #setJointInd
	 */
	public String getJointInd()
	{
		return this.jointInd;
	}	
	
	/**
	 *  Sets a new value to the premiumClassCode property.
	 *	@param value New value for premiumClassCode property.
	 *  @see #getPremiumClassCode
	 */
	public void setPremiumClassCode(String value)
	{
		this.premiumClassCode = value;
	}

	/**
	 *  Returns the current value of the premiumClassCode property.
#renderdoc($columnData)
	 *	@return The value of the premiumClassCode property.
	 *  @see #setPremiumClassCode
	 */
	public String getPremiumClassCode()
	{
		return this.premiumClassCode;
	}	
	
	/**
	 *  Sets a new value to the specialClassCode property.
	 *	@param value New value for specialClassCode property.
	 *  @see #getSpecialClassCode
	 */
	public void setSpecialClassCode(String value)
	{
		this.specialClassCode = value;
	}

	/**
	 *  Returns the current value of the specialClassCode property.
#renderdoc($columnData)
	 *	@return The value of the specialClassCode property.
	 *  @see #setSpecialClassCode
	 */
	public String getSpecialClassCode()
	{
		return this.specialClassCode;
	}	
	
	/**
	 *  Sets a new value to the replacementType property.
	 *	@param value New value for replacementType property.
	 *  @see #getReplacementType
	 */
	public void setReplacementType(String value)
	{
		this.replacementType = value;
	}

	/**
	 *  Returns the current value of the replacementType property.
#renderdoc($columnData)
	 *	@return The value of the replacementType property.
	 *  @see #setReplacementType
	 */
	public String getReplacementType()
	{
		return this.replacementType;
	}	
	
	/**
	 *  Sets a new value to the coverageQualifier property.
	 *	@param value New value for coverageQualifier property.
	 *  @see #getCoverageQualifier
	 */
	public void setCoverageQualifier(String value)
	{
		this.coverageQualifier = value;
	}

	/**
	 *  Returns the current value of the coverageQualifier property.
#renderdoc($columnData)
	 *	@return The value of the coverageQualifier property.
	 *  @see #setCoverageQualifier
	 */
	public String getCoverageQualifier()
	{
		return this.coverageQualifier;
	}	
	
	/**
	 *  Sets a new value to the nonStandardInd property.
	 *	@param value New value for nonStandardInd property.
	 *  @see #getNonStandardInd
	 */
	public void setNonStandardInd(String value)
	{
		this.nonStandardInd = value;
	}

	/**
	 *  Returns the current value of the nonStandardInd property.
#renderdoc($columnData)
	 *	@return The value of the nonStandardInd property.
	 *  @see #setNonStandardInd
	 */
	public String getNonStandardInd()
	{
		return this.nonStandardInd;
	}	
	
	/**
	 *  Sets a new value to the nonStandardPremium property.
	 *	@param value New value for nonStandardPremium property.
	 *  @see #getNonStandardPremium
	 */
	public void setNonStandardPremium(Double value)
	{
		this.nonStandardPremium = value;
	}

	/**
	 *  Returns the current value of the nonStandardPremium property.
#renderdoc($columnData)
	 *	@return The value of the nonStandardPremium property.
	 *  @see #setNonStandardPremium
	 */
	public Double getNonStandardPremium()
	{
		return this.nonStandardPremium;
	}	
	
	/**
	 *  Sets a new value to the specialClassCommissionCode property.
	 *	@param value New value for specialClassCommissionCode property.
	 *  @see #getSpecialClassCommissionCode
	 */
	public void setSpecialClassCommissionCode(String value)
	{
		this.specialClassCommissionCode = value;
	}

	/**
	 *  Returns the current value of the specialClassCommissionCode property.
#renderdoc($columnData)
	 *	@return The value of the specialClassCommissionCode property.
	 *  @see #setSpecialClassCommissionCode
	 */
	public String getSpecialClassCommissionCode()
	{
		return this.specialClassCommissionCode;
	}	
	
	/**
	 *  Sets a new value to the specialClassPremium property.
	 *	@param value New value for specialClassPremium property.
	 *  @see #getSpecialClassPremium
	 */
	public void setSpecialClassPremium(Double value)
	{
		this.specialClassPremium = value;
	}

	/**
	 *  Returns the current value of the specialClassPremium property.
#renderdoc($columnData)
	 *	@return The value of the specialClassPremium property.
	 *  @see #setSpecialClassPremium
	 */
	public Double getSpecialClassPremium()
	{
		return this.specialClassPremium;
	}	
	
	/**
	 *  Sets a new value to the ratingFactorCommissionCode property.
	 *	@param value New value for ratingFactorCommissionCode property.
	 *  @see #getRatingFactorCommissionCode
	 */
	public void setRatingFactorCommissionCode(String value)
	{
		this.ratingFactorCommissionCode = value;
	}

	/**
	 *  Returns the current value of the ratingFactorCommissionCode property.
#renderdoc($columnData)
	 *	@return The value of the ratingFactorCommissionCode property.
	 *  @see #setRatingFactorCommissionCode
	 */
	public String getRatingFactorCommissionCode()
	{
		return this.ratingFactorCommissionCode;
	}	
	
	/**
	 *  Sets a new value to the ratingFactorPremium property.
	 *	@param value New value for ratingFactorPremium property.
	 *  @see #getRatingFactorPremium
	 */
	public void setRatingFactorPremium(Double value)
	{
		this.ratingFactorPremium = value;
	}

	/**
	 *  Returns the current value of the ratingFactorPremium property.
#renderdoc($columnData)
	 *	@return The value of the ratingFactorPremium property.
	 *  @see #setRatingFactorPremium
	 */
	public Double getRatingFactorPremium()
	{
		return this.ratingFactorPremium;
	}	
	
	/**
	 *  Sets a new value to the flatExtraCommissionCode property.
	 *	@param value New value for flatExtraCommissionCode property.
	 *  @see #getFlatExtraCommissionCode
	 */
	public void setFlatExtraCommissionCode(String value)
	{
		this.flatExtraCommissionCode = value;
	}

	/**
	 *  Returns the current value of the flatExtraCommissionCode property.
#renderdoc($columnData)
	 *	@return The value of the flatExtraCommissionCode property.
	 *  @see #setFlatExtraCommissionCode
	 */
	public String getFlatExtraCommissionCode()
	{
		return this.flatExtraCommissionCode;
	}	
	
	/**
	 *  Sets a new value to the flatExtraPremium property.
	 *	@param value New value for flatExtraPremium property.
	 *  @see #getFlatExtraPremium
	 */
	public void setFlatExtraPremium(Double value)
	{
		this.flatExtraPremium = value;
	}

	/**
	 *  Returns the current value of the flatExtraPremium property.
#renderdoc($columnData)
	 *	@return The value of the flatExtraPremium property.
	 *  @see #setFlatExtraPremium
	 */
	public Double getFlatExtraPremium()
	{
		return this.flatExtraPremium;
	}	
	
	/**
	 *  Sets a new value to the paidToDate property.
	 *	@param value New value for paidToDate property.
	 *  @see #getPaidToDate
	 */
	public void setPaidToDate(Date value)
	{
		this.paidToDate = value;
	}

	/**
	 *  Returns the current value of the paidToDate property.
#renderdoc($columnData)
	 *	@return The value of the paidToDate property.
	 *  @see #setPaidToDate
	 */
	public Date getPaidToDate()
	{
		return this.paidToDate;
	}	
	
	/**
	 *  Sets a new value to the underwritingStatusCode property.
	 *	@param value New value for underwritingStatusCode property.
	 *  @see #getUnderwritingStatusCode
	 */
	public void setUnderwritingStatusCode(String value)
	{
		this.underwritingStatusCode = value;
	}

	/**
	 *  Returns the current value of the underwritingStatusCode property.
#renderdoc($columnData)
	 *	@return The value of the underwritingStatusCode property.
	 *  @see #setUnderwritingStatusCode
	 */
	public String getUnderwritingStatusCode()
	{
		return this.underwritingStatusCode;
	}	
	
	/**
	 *  Sets a new value to the agentConflictOverrideInd property.
	 *	@param value New value for agentConflictOverrideInd property.
	 *  @see #getAgentConflictOverrideInd
	 */
	public void setAgentConflictOverrideInd(String value)
	{
		this.agentConflictOverrideInd = value;
	}

	/**
	 *  Returns the current value of the agentConflictOverrideInd property.
#renderdoc($columnData)
	 *	@return The value of the agentConflictOverrideInd property.
	 *  @see #setAgentConflictOverrideInd
	 */
	public String getAgentConflictOverrideInd()
	{
		return this.agentConflictOverrideInd;
	}	
	
	/**
	 *  Sets a new value to the deleteOriginationCode property.
	 *	@param value New value for deleteOriginationCode property.
	 *  @see #getDeleteOriginationCode
	 */
	public void setDeleteOriginationCode(String value)
	{
		this.deleteOriginationCode = value;
	}

	/**
	 *  Returns the current value of the deleteOriginationCode property.
#renderdoc($columnData)
	 *	@return The value of the deleteOriginationCode property.
	 *  @see #setDeleteOriginationCode
	 */
	public String getDeleteOriginationCode()
	{
		return this.deleteOriginationCode;
	}	
	
	/**
	 *  Sets a new value to the residentState property.
	 *	@param value New value for residentState property.
	 *  @see #getResidentState
	 */
	public void setResidentState(String value)
	{
		this.residentState = value;
	}

	/**
	 *  Returns the current value of the residentState property.
#renderdoc($columnData)
	 *	@return The value of the residentState property.
	 *  @see #setResidentState
	 */
	public String getResidentState()
	{
		return this.residentState;
	}	
	
	/**
	 *  Sets a new value to the issueCounty property.
	 *	@param value New value for issueCounty property.
	 *  @see #getIssueCounty
	 */
	public void setIssueCounty(String value)
	{
		this.issueCounty = value;
	}

	/**
	 *  Returns the current value of the issueCounty property.
#renderdoc($columnData)
	 *	@return The value of the issueCounty property.
	 *  @see #setIssueCounty
	 */
	public String getIssueCounty()
	{
		return this.issueCounty;
	}	
	
	/**
	 *  Sets a new value to the adminPolicyNumber property.
	 *	@param value New value for adminPolicyNumber property.
	 *  @see #getAdminPolicyNumber
	 */
	public void setAdminPolicyNumber(String value)
	{
		this.adminPolicyNumber = value;
	}

	/**
	 *  Returns the current value of the adminPolicyNumber property.
#renderdoc($columnData)
	 *	@return The value of the adminPolicyNumber property.
	 *  @see #setAdminPolicyNumber
	 */
	public String getAdminPolicyNumber()
	{
		return this.adminPolicyNumber;
	}	
	
	/**
	 *  Sets a new value to the planEffectiveDate property.
	 *	@param value New value for planEffectiveDate property.
	 *  @see #getPlanEffectiveDate
	 */
	public void setPlanEffectiveDate(Date value)
	{
		this.planEffectiveDate = value;
	}

	/**
	 *  Returns the current value of the planEffectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the planEffectiveDate property.
	 *  @see #setPlanEffectiveDate
	 */
	public Date getPlanEffectiveDate()
	{
		return this.planEffectiveDate;
	}	
	
	/**
	 *  Sets a new value to the underwritingAcceptDate property.
	 *	@param value New value for underwritingAcceptDate property.
	 *  @see #getUnderwritingAcceptDate
	 */
	public void setUnderwritingAcceptDate(Date value)
	{
		this.underwritingAcceptDate = value;
	}

	/**
	 *  Returns the current value of the underwritingAcceptDate property.
#renderdoc($columnData)
	 *	@return The value of the underwritingAcceptDate property.
	 *  @see #setUnderwritingAcceptDate
	 */
	public Date getUnderwritingAcceptDate()
	{
		return this.underwritingAcceptDate;
	}	
	
	/**
	 *  Sets a new value to the planName property.
	 *	@param value New value for planName property.
	 *  @see #getPlanName
	 */
	public void setPlanName(String value)
	{
		this.planName = value;
	}

	/**
	 *  Returns the current value of the planName property.
#renderdoc($columnData)
	 *	@return The value of the planName property.
	 *  @see #setPlanName
	 */
	public String getPlanName()
	{
		return this.planName;
	}	
	
	/**
	 *  Sets a new value to the admnClassCode property.
	 *	@param value New value for admnClassCode property.
	 *  @see #getAdmnClassCode
	 */
	public void setAdmnClassCode(String value)
	{
		this.admnClassCode = value;
	}

	/**
	 *  Returns the current value of the admnClassCode property.
#renderdoc($columnData)
	 *	@return The value of the admnClassCode property.
	 *  @see #setAdmnClassCode
	 */
	public String getAdmnClassCode()
	{
		return this.admnClassCode;
	}	
	
	/**
	 *  Sets a new value to the insuredDob property.
	 *	@param value New value for insuredDob property.
	 *  @see #getInsuredDob
	 */
	public void setInsuredDob(Date value)
	{
		this.insuredDob = value;
	}

	/**
	 *  Returns the current value of the insuredDob property.
#renderdoc($columnData)
	 *	@return The value of the insuredDob property.
	 *  @see #setInsuredDob
	 */
	public Date getInsuredDob()
	{
		return this.insuredDob;
	}	
	
	/**
	 *  Sets a new value to the signingAgent property.
	 *	@param value New value for signingAgent property.
	 *  @see #getSigningAgent
	 */
	public void setSigningAgent(String value)
	{
		this.signingAgent = value;
	}

	/**
	 *  Returns the current value of the signingAgent property.
#renderdoc($columnData)
	 *	@return The value of the signingAgent property.
	 *  @see #setSigningAgent
	 */
	public String getSigningAgent()
	{
		return this.signingAgent;
	}	
	
	/**
	 *  Sets a new value to the planId property.
	 *	@param value New value for planId property.
	 *  @see #getPlanId
	 */
	public void setPlanId(String value)
	{
		this.planId = value;
	}

	/**
	 *  Returns the current value of the planId property.
#renderdoc($columnData)
	 *	@return The value of the planId property.
	 *  @see #setPlanId
	 */
	public String getPlanId()
	{
		return this.planId;
	}	
	
	/**
	 *  Sets a new value to the concurrencyCode property.
	 *	@param value New value for concurrencyCode property.
	 *  @see #getConcurrencyCode
	 */
	public void setConcurrencyCode(String value)
	{
		this.concurrencyCode = value;
	}

	/**
	 *  Returns the current value of the concurrencyCode property.
#renderdoc($columnData)
	 *	@return The value of the concurrencyCode property.
	 *  @see #setConcurrencyCode
	 */
	public String getConcurrencyCode()
	{
		return this.concurrencyCode;
	}	
	
	/**
	 *  Sets a new value to the commOptionCode property.
	 *	@param value New value for commOptionCode property.
	 *  @see #getCommOptionCode
	 */
	public void setCommOptionCode(String value)
	{
		this.commOptionCode = value;
	}

	/**
	 *  Returns the current value of the commOptionCode property.
#renderdoc($columnData)
	 *	@return The value of the commOptionCode property.
	 *  @see #setCommOptionCode
	 */
	public String getCommOptionCode()
	{
		return this.commOptionCode;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\npolicyNumber: ");
        buf.append(policyNumber);
		buf.append("\nfileCode: ");
        buf.append(fileCode);
		buf.append("\ninsuredLastName: ");
        buf.append(insuredLastName);
		buf.append("\nanticipatedAnnualPrem: ");
        buf.append(anticipatedAnnualPrem);
		buf.append("\nmodalPremium: ");
        buf.append(modalPremium);
		buf.append("\ncoverageFaceAmount: ");
        buf.append(coverageFaceAmount);
		buf.append("\nissueState: ");
        buf.append(issueState);
		buf.append("\nissueDate: ");
        buf.append(issueDate);
		buf.append("\npolicyStatus: ");
        buf.append(policyStatus);
		buf.append("\nstatutoryCompanyCode: ");
        buf.append(statutoryCompanyCode);
		buf.append("\nproductCode: ");
        buf.append(productCode);
		buf.append("\ncommissionIndicator: ");
        buf.append(commissionIndicator);
		buf.append("\nadvanceIndicator: ");
        buf.append(advanceIndicator);
		buf.append("\nbillingClientNumber: ");
        buf.append(billingClientNumber);
		buf.append("\nbillingFrequency: ");
        buf.append(billingFrequency);
		buf.append("\nbillOptionCode: ");
        buf.append(billOptionCode);
		buf.append("\nbeginSkipDate1: ");
        buf.append(beginSkipDate1);
		buf.append("\nnumberOfSkips1: ");
        buf.append(numberOfSkips1);
		buf.append("\nrestartBillingDate1: ");
        buf.append(restartBillingDate1);
		buf.append("\nbeginSkipDate2: ");
        buf.append(beginSkipDate2);
		buf.append("\nnumberOfSkips2: ");
        buf.append(numberOfSkips2);
		buf.append("\nrestartBillingDate2: ");
        buf.append(restartBillingDate2);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nuserArea2: ");
        buf.append(userArea2);
		buf.append("\nissueAge: ");
        buf.append(issueAge);
		buf.append("\ncoveragePlanCode: ");
        buf.append(coveragePlanCode);
		buf.append("\nlineOfBusinessCode: ");
        buf.append(lineOfBusinessCode);
		buf.append("\nservicingAgencyCode: ");
        buf.append(servicingAgencyCode);
		buf.append("\nservicingAgent: ");
        buf.append(servicingAgent);
		buf.append("\nservicingAgentProfile: ");
        buf.append(servicingAgentProfile);
		buf.append("\napplicationSignedDate: ");
        buf.append(applicationSignedDate);
		buf.append("\ntotalPolicyAdvances: ");
        buf.append(totalPolicyAdvances);
		buf.append("\ntotalPolicyRecoupments: ");
        buf.append(totalPolicyRecoupments);
		buf.append("\nmarketGroupCode: ");
        buf.append(marketGroupCode);
		buf.append("\ncommissionMethod: ");
        buf.append(commissionMethod);
		buf.append("\nspecialCaseIndicator: ");
        buf.append(specialCaseIndicator);
		buf.append("\nparticipationCode: ");
        buf.append(participationCode);
		buf.append("\npensionCode: ");
        buf.append(pensionCode);
		buf.append("\nqualificationCode: ");
        buf.append(qualificationCode);
		buf.append("\ngroupIndividualCode: ");
        buf.append(groupIndividualCode);
		buf.append("\ntargetIndicator: ");
        buf.append(targetIndicator);
		buf.append("\ninsuredSex: ");
        buf.append(insuredSex);
		buf.append("\nnumberOfLives: ");
        buf.append(numberOfLives);
		buf.append("\njointInd: ");
        buf.append(jointInd);
		buf.append("\npremiumClassCode: ");
        buf.append(premiumClassCode);
		buf.append("\nspecialClassCode: ");
        buf.append(specialClassCode);
		buf.append("\nreplacementType: ");
        buf.append(replacementType);
		buf.append("\ncoverageQualifier: ");
        buf.append(coverageQualifier);
		buf.append("\nnonStandardInd: ");
        buf.append(nonStandardInd);
		buf.append("\nnonStandardPremium: ");
        buf.append(nonStandardPremium);
		buf.append("\nspecialClassCommissionCode: ");
        buf.append(specialClassCommissionCode);
		buf.append("\nspecialClassPremium: ");
        buf.append(specialClassPremium);
		buf.append("\nratingFactorCommissionCode: ");
        buf.append(ratingFactorCommissionCode);
		buf.append("\nratingFactorPremium: ");
        buf.append(ratingFactorPremium);
		buf.append("\nflatExtraCommissionCode: ");
        buf.append(flatExtraCommissionCode);
		buf.append("\nflatExtraPremium: ");
        buf.append(flatExtraPremium);
		buf.append("\npaidToDate: ");
        buf.append(paidToDate);
		buf.append("\nunderwritingStatusCode: ");
        buf.append(underwritingStatusCode);
		buf.append("\nagentConflictOverrideInd: ");
        buf.append(agentConflictOverrideInd);
		buf.append("\ndeleteOriginationCode: ");
        buf.append(deleteOriginationCode);
		buf.append("\nresidentState: ");
        buf.append(residentState);
		buf.append("\nissueCounty: ");
        buf.append(issueCounty);
		buf.append("\nadminPolicyNumber: ");
        buf.append(adminPolicyNumber);
		buf.append("\nplanEffectiveDate: ");
        buf.append(planEffectiveDate);
		buf.append("\nunderwritingAcceptDate: ");
        buf.append(underwritingAcceptDate);
		buf.append("\nplanName: ");
        buf.append(planName);
		buf.append("\nadmnClassCode: ");
        buf.append(admnClassCode);
		buf.append("\ninsuredDob: ");
        buf.append(insuredDob);
		buf.append("\nsigningAgent: ");
        buf.append(signingAgent);
		buf.append("\nplanId: ");
        buf.append(planId);
		buf.append("\nconcurrencyCode: ");
        buf.append(concurrencyCode);
		buf.append("\ncommOptionCode: ");
        buf.append(commOptionCode);
        return buf.toString();
    }
}
