package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the PCR table.
**/
public class PcrModelImpl 
	extends BaseBusinessObject
	implements PcrModel
{

	private String companyCode;
	private String policyNumber;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Date policyEffectDte;
	private String pcrStatus;
	private Date pcrStatusDte;
	private Date policyIssueDte;
	private Date initPremEffDte;
	private Date lastFinActDte;
	private Date lastNfinActDte;
	private String systemSourceCode;
	private String statCompCode;
	private String productCode;
	private Integer policyDuration;
	private String policyStatus;
	private String billClientNum;
	private String billOptionCode;
	private String billingFrequency;
	private String billSkipInfo1;
	private String billSkipInfo2;
	private String coveragePlanCode;
	private String advanceIndicator;
	private String restrictionCode;
	private String abcIndicator;
	private Integer issueAge;
	private String issueState;
	private String insuredLastName;
	private Double maxAdvanceAmt;
	private Double advanceBalAmt;
	private Double anticAnnualPrem;
	private Double modalPremium;
	private Double regularPremiums;
	private Double dumpInPremiums;
	private Double cat1Prem;
	private Double cat2Prem;
	private Double cat3Prem;
	private Double surrRegPrem;
	private Double surrDumpinPrem;
	private Double nonCommPrem;
	private Double renewRegPremium;
	private Double renewDumpinPrem;
	private Double renewCat1Prem;
	private Double renewCat2Prem;
	private Double renewCat3Prem;
	private Double renewSurrRegPr;
	private Double renSurrDumpPrm;
	private Double renNonCommPrem;
	private Double coiBasis;
	private Double currYrAdvBal;
	private Double maxAdvBastoDte;
	private String userArea1;
	private String userArea2;
	private Integer maxSeqNum;
	private Integer businessCode;
	private Date restrictEffDate;
	private String lobCode;
	private String serviceAgyCode;
	private String servicingAgent;
	private String serviceAgtPro;
	private Date appSignedDte;
	private Date abcEffectiveDte;
	private String netCommissionInd;
	private Date netCommEligDte;
	private Double retainCommBal;
	private String marketGroupCode;
	private String billingIndicator;
	private String commissionMethod;
	private Integer fileCode;
	private Date earliRecoupDte;
	private Date policyAnnDte;
	private Date historyCntlDte;
	private String premiumClassCode;
	private String insuredSex;
	private String targetIndicator;
	private Integer coverageCounter;
	private String jointInd;
	private Double faceAmount;
	private String pensionCode;
	private String participationCode;
	private String qualificationCode;
	private String groupIndCode;
	private String specialCaseInd;
	private String premiumIndicator;
	private String specialClassCode;
	private String replacementType;
	private Date commissionEndDte;
	private String nonStandardInd;
	private Double nonStandardPrem;
	private String specClassComCde;
	private Double specClassPrem;
	private String ratingFacComCde;
	private Double ratingFacPremium;
	private String flatExtComCodes;
	private Double flatExtraPremium;
	private Date paidToDate;
	private String underwritStatCde;
	private String abcValuationMthd;
	private Date lastAbcValDte;
	private Date nextAbcValDte;
	private String residentState;
	private String issueCounty;
	private Date archiveDate;
	private String grpFirstPolNum;
	private Integer nextProdGrpCtr;
	private String tradePtnrIdNum;
	private String clrngHouseName;
	private Date planEffDate;
	private Date underAcceptDate;
	private String planName;
	private String commOptionCode;
	private String admnClassCode;
	private Date insuredDob;
	private String planId;
	private String highWaterMark;
	private String origSignAgent;
	private Double highWaterPAmt;
	private Double annualAccumPrem;
	private String concurrencyCode;
	private Timestamp timeStamp;
	private String productType;
	private Integer numberOfLives;
	private Date pcrHoRecvdDate;
	private String pcrApplnState;
	private String pcrDeliveryState;

	/**
	   Creates a new PcrModelImpl object.
	**/
	public PcrModelImpl()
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
	   Creates a new PcrModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PcrModelImpl(PcrModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		policyEffectDte = model.getPolicyEffectDte();
		pcrStatus = model.getPcrStatus();
		pcrStatusDte = model.getPcrStatusDte();
		policyIssueDte = model.getPolicyIssueDte();
		initPremEffDte = model.getInitPremEffDte();
		lastFinActDte = model.getLastFinActDte();
		lastNfinActDte = model.getLastNfinActDte();
		systemSourceCode = model.getSystemSourceCode();
		statCompCode = model.getStatCompCode();
		productCode = model.getProductCode();
		policyDuration = model.getPolicyDuration();
		policyStatus = model.getPolicyStatus();
		billClientNum = model.getBillClientNum();
		billOptionCode = model.getBillOptionCode();
		billingFrequency = model.getBillingFrequency();
		billSkipInfo1 = model.getBillSkipInfo1();
		billSkipInfo2 = model.getBillSkipInfo2();
		coveragePlanCode = model.getCoveragePlanCode();
		advanceIndicator = model.getAdvanceIndicator();
		restrictionCode = model.getRestrictionCode();
		abcIndicator = model.getAbcIndicator();
		issueAge = model.getIssueAge();
		issueState = model.getIssueState();
		insuredLastName = model.getInsuredLastName();
		maxAdvanceAmt = model.getMaxAdvanceAmt();
		advanceBalAmt = model.getAdvanceBalAmt();
		anticAnnualPrem = model.getAnticAnnualPrem();
		modalPremium = model.getModalPremium();
		regularPremiums = model.getRegularPremiums();
		dumpInPremiums = model.getDumpInPremiums();
		cat1Prem = model.getCat1Prem();
		cat2Prem = model.getCat2Prem();
		cat3Prem = model.getCat3Prem();
		surrRegPrem = model.getSurrRegPrem();
		surrDumpinPrem = model.getSurrDumpinPrem();
		nonCommPrem = model.getNonCommPrem();
		renewRegPremium = model.getRenewRegPremium();
		renewDumpinPrem = model.getRenewDumpinPrem();
		renewCat1Prem = model.getRenewCat1Prem();
		renewCat2Prem = model.getRenewCat2Prem();
		renewCat3Prem = model.getRenewCat3Prem();
		renewSurrRegPr = model.getRenewSurrRegPr();
		renSurrDumpPrm = model.getRenSurrDumpPrm();
		renNonCommPrem = model.getRenNonCommPrem();
		coiBasis = model.getCoiBasis();
		currYrAdvBal = model.getCurrYrAdvBal();
		maxAdvBastoDte = model.getMaxAdvBastoDte();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		maxSeqNum = model.getMaxSeqNum();
		businessCode = model.getBusinessCode();
		restrictEffDate = model.getRestrictEffDate();
		lobCode = model.getLobCode();
		serviceAgyCode = model.getServiceAgyCode();
		servicingAgent = model.getServicingAgent();
		serviceAgtPro = model.getServiceAgtPro();
		appSignedDte = model.getAppSignedDte();
		abcEffectiveDte = model.getAbcEffectiveDte();
		netCommissionInd = model.getNetCommissionInd();
		netCommEligDte = model.getNetCommEligDte();
		retainCommBal = model.getRetainCommBal();
		marketGroupCode = model.getMarketGroupCode();
		billingIndicator = model.getBillingIndicator();
		commissionMethod = model.getCommissionMethod();
		fileCode = model.getFileCode();
		earliRecoupDte = model.getEarliRecoupDte();
		policyAnnDte = model.getPolicyAnnDte();
		historyCntlDte = model.getHistoryCntlDte();
		premiumClassCode = model.getPremiumClassCode();
		insuredSex = model.getInsuredSex();
		targetIndicator = model.getTargetIndicator();
		coverageCounter = model.getCoverageCounter();
		jointInd = model.getJointInd();
		faceAmount = model.getFaceAmount();
		pensionCode = model.getPensionCode();
		participationCode = model.getParticipationCode();
		qualificationCode = model.getQualificationCode();
		groupIndCode = model.getGroupIndCode();
		specialCaseInd = model.getSpecialCaseInd();
		premiumIndicator = model.getPremiumIndicator();
		specialClassCode = model.getSpecialClassCode();
		replacementType = model.getReplacementType();
		commissionEndDte = model.getCommissionEndDte();
		nonStandardInd = model.getNonStandardInd();
		nonStandardPrem = model.getNonStandardPrem();
		specClassComCde = model.getSpecClassComCde();
		specClassPrem = model.getSpecClassPrem();
		ratingFacComCde = model.getRatingFacComCde();
		ratingFacPremium = model.getRatingFacPremium();
		flatExtComCodes = model.getFlatExtComCodes();
		flatExtraPremium = model.getFlatExtraPremium();
		paidToDate = model.getPaidToDate();
		underwritStatCde = model.getUnderwritStatCde();
		abcValuationMthd = model.getAbcValuationMthd();
		lastAbcValDte = model.getLastAbcValDte();
		nextAbcValDte = model.getNextAbcValDte();
		residentState = model.getResidentState();
		issueCounty = model.getIssueCounty();
		archiveDate = model.getArchiveDate();
		grpFirstPolNum = model.getGrpFirstPolNum();
		nextProdGrpCtr = model.getNextProdGrpCtr();
		tradePtnrIdNum = model.getTradePtnrIdNum();
		clrngHouseName = model.getClrngHouseName();
		planEffDate = model.getPlanEffDate();
		underAcceptDate = model.getUnderAcceptDate();
		planName = model.getPlanName();
		commOptionCode = model.getCommOptionCode();
		admnClassCode = model.getAdmnClassCode();
		insuredDob = model.getInsuredDob();
		planId = model.getPlanId();
		highWaterMark = model.getHighWaterMark();
		origSignAgent = model.getOrigSignAgent();
		highWaterPAmt = model.getHighWaterPAmt();
		annualAccumPrem = model.getAnnualAccumPrem();
		concurrencyCode = model.getConcurrencyCode();
		timeStamp = model.getTimeStamp();
		productType = model.getProductType();
		numberOfLives = model.getNumberOfLives();
		pcrHoRecvdDate = model.getPcrHoRecvdDate();
		pcrApplnState = model.getPcrApplnState();
		pcrDeliveryState = model.getPcrDeliveryState();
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
	 *  Sets a new value to the policyEffectDte property.
	 *	@param value New value for policyEffectDte property.
	 *  @see #getPolicyEffectDte
	 */
	public void setPolicyEffectDte(Date value)
	{
		this.policyEffectDte = value;
	}

	/**
	 *  Returns the current value of the policyEffectDte property.
#renderdoc($columnData)
	 *	@return The value of the policyEffectDte property.
	 *  @see #setPolicyEffectDte
	 */
	public Date getPolicyEffectDte()
	{
		return this.policyEffectDte;
	}	
	
	/**
	 *  Sets a new value to the pcrStatus property.
	 *	@param value New value for pcrStatus property.
	 *  @see #getPcrStatus
	 */
	public void setPcrStatus(String value)
	{
		this.pcrStatus = value;
	}

	/**
	 *  Returns the current value of the pcrStatus property.
#renderdoc($columnData)
	 *	@return The value of the pcrStatus property.
	 *  @see #setPcrStatus
	 */
	public String getPcrStatus()
	{
		return this.pcrStatus;
	}	
	
	/**
	 *  Sets a new value to the pcrStatusDte property.
	 *	@param value New value for pcrStatusDte property.
	 *  @see #getPcrStatusDte
	 */
	public void setPcrStatusDte(Date value)
	{
		this.pcrStatusDte = value;
	}

	/**
	 *  Returns the current value of the pcrStatusDte property.
#renderdoc($columnData)
	 *	@return The value of the pcrStatusDte property.
	 *  @see #setPcrStatusDte
	 */
	public Date getPcrStatusDte()
	{
		return this.pcrStatusDte;
	}	
	
	/**
	 *  Sets a new value to the policyIssueDte property.
	 *	@param value New value for policyIssueDte property.
	 *  @see #getPolicyIssueDte
	 */
	public void setPolicyIssueDte(Date value)
	{
		this.policyIssueDte = value;
	}

	/**
	 *  Returns the current value of the policyIssueDte property.
#renderdoc($columnData)
	 *	@return The value of the policyIssueDte property.
	 *  @see #setPolicyIssueDte
	 */
	public Date getPolicyIssueDte()
	{
		return this.policyIssueDte;
	}	
	
	/**
	 *  Sets a new value to the initPremEffDte property.
	 *	@param value New value for initPremEffDte property.
	 *  @see #getInitPremEffDte
	 */
	public void setInitPremEffDte(Date value)
	{
		this.initPremEffDte = value;
	}

	/**
	 *  Returns the current value of the initPremEffDte property.
#renderdoc($columnData)
	 *	@return The value of the initPremEffDte property.
	 *  @see #setInitPremEffDte
	 */
	public Date getInitPremEffDte()
	{
		return this.initPremEffDte;
	}	
	
	/**
	 *  Sets a new value to the lastFinActDte property.
	 *	@param value New value for lastFinActDte property.
	 *  @see #getLastFinActDte
	 */
	public void setLastFinActDte(Date value)
	{
		this.lastFinActDte = value;
	}

	/**
	 *  Returns the current value of the lastFinActDte property.
#renderdoc($columnData)
	 *	@return The value of the lastFinActDte property.
	 *  @see #setLastFinActDte
	 */
	public Date getLastFinActDte()
	{
		return this.lastFinActDte;
	}	
	
	/**
	 *  Sets a new value to the lastNfinActDte property.
	 *	@param value New value for lastNfinActDte property.
	 *  @see #getLastNfinActDte
	 */
	public void setLastNfinActDte(Date value)
	{
		this.lastNfinActDte = value;
	}

	/**
	 *  Returns the current value of the lastNfinActDte property.
#renderdoc($columnData)
	 *	@return The value of the lastNfinActDte property.
	 *  @see #setLastNfinActDte
	 */
	public Date getLastNfinActDte()
	{
		return this.lastNfinActDte;
	}	
	
	/**
	 *  Sets a new value to the systemSourceCode property.
	 *	@param value New value for systemSourceCode property.
	 *  @see #getSystemSourceCode
	 */
	public void setSystemSourceCode(String value)
	{
		this.systemSourceCode = value;
	}

	/**
	 *  Returns the current value of the systemSourceCode property.
#renderdoc($columnData)
	 *	@return The value of the systemSourceCode property.
	 *  @see #setSystemSourceCode
	 */
	public String getSystemSourceCode()
	{
		return this.systemSourceCode;
	}	
	
	/**
	 *  Sets a new value to the statCompCode property.
	 *	@param value New value for statCompCode property.
	 *  @see #getStatCompCode
	 */
	public void setStatCompCode(String value)
	{
		this.statCompCode = value;
	}

	/**
	 *  Returns the current value of the statCompCode property.
#renderdoc($columnData)
	 *	@return The value of the statCompCode property.
	 *  @see #setStatCompCode
	 */
	public String getStatCompCode()
	{
		return this.statCompCode;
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
	 *  Sets a new value to the policyDuration property.
	 *	@param value New value for policyDuration property.
	 *  @see #getPolicyDuration
	 */
	public void setPolicyDuration(Integer value)
	{
		this.policyDuration = value;
	}

	/**
	 *  Returns the current value of the policyDuration property.
#renderdoc($columnData)
	 *	@return The value of the policyDuration property.
	 *  @see #setPolicyDuration
	 */
	public Integer getPolicyDuration()
	{
		return this.policyDuration;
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
	 *  Sets a new value to the billClientNum property.
	 *	@param value New value for billClientNum property.
	 *  @see #getBillClientNum
	 */
	public void setBillClientNum(String value)
	{
		this.billClientNum = value;
	}

	/**
	 *  Returns the current value of the billClientNum property.
#renderdoc($columnData)
	 *	@return The value of the billClientNum property.
	 *  @see #setBillClientNum
	 */
	public String getBillClientNum()
	{
		return this.billClientNum;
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
	 *  Sets a new value to the billSkipInfo1 property.
	 *	@param value New value for billSkipInfo1 property.
	 *  @see #getBillSkipInfo1
	 */
	public void setBillSkipInfo1(String value)
	{
		this.billSkipInfo1 = value;
	}

	/**
	 *  Returns the current value of the billSkipInfo1 property.
#renderdoc($columnData)
	 *	@return The value of the billSkipInfo1 property.
	 *  @see #setBillSkipInfo1
	 */
	public String getBillSkipInfo1()
	{
		return this.billSkipInfo1;
	}	
	
	/**
	 *  Sets a new value to the billSkipInfo2 property.
	 *	@param value New value for billSkipInfo2 property.
	 *  @see #getBillSkipInfo2
	 */
	public void setBillSkipInfo2(String value)
	{
		this.billSkipInfo2 = value;
	}

	/**
	 *  Returns the current value of the billSkipInfo2 property.
#renderdoc($columnData)
	 *	@return The value of the billSkipInfo2 property.
	 *  @see #setBillSkipInfo2
	 */
	public String getBillSkipInfo2()
	{
		return this.billSkipInfo2;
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
	 *  Sets a new value to the restrictionCode property.
	 *	@param value New value for restrictionCode property.
	 *  @see #getRestrictionCode
	 */
	public void setRestrictionCode(String value)
	{
		this.restrictionCode = value;
	}

	/**
	 *  Returns the current value of the restrictionCode property.
#renderdoc($columnData)
	 *	@return The value of the restrictionCode property.
	 *  @see #setRestrictionCode
	 */
	public String getRestrictionCode()
	{
		return this.restrictionCode;
	}	
	
	/**
	 *  Sets a new value to the abcIndicator property.
	 *	@param value New value for abcIndicator property.
	 *  @see #getAbcIndicator
	 */
	public void setAbcIndicator(String value)
	{
		this.abcIndicator = value;
	}

	/**
	 *  Returns the current value of the abcIndicator property.
#renderdoc($columnData)
	 *	@return The value of the abcIndicator property.
	 *  @see #setAbcIndicator
	 */
	public String getAbcIndicator()
	{
		return this.abcIndicator;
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
	 *  Sets a new value to the maxAdvanceAmt property.
	 *	@param value New value for maxAdvanceAmt property.
	 *  @see #getMaxAdvanceAmt
	 */
	public void setMaxAdvanceAmt(Double value)
	{
		this.maxAdvanceAmt = value;
	}

	/**
	 *  Returns the current value of the maxAdvanceAmt property.
#renderdoc($columnData)
	 *	@return The value of the maxAdvanceAmt property.
	 *  @see #setMaxAdvanceAmt
	 */
	public Double getMaxAdvanceAmt()
	{
		return this.maxAdvanceAmt;
	}	
	
	/**
	 *  Sets a new value to the advanceBalAmt property.
	 *	@param value New value for advanceBalAmt property.
	 *  @see #getAdvanceBalAmt
	 */
	public void setAdvanceBalAmt(Double value)
	{
		this.advanceBalAmt = value;
	}

	/**
	 *  Returns the current value of the advanceBalAmt property.
#renderdoc($columnData)
	 *	@return The value of the advanceBalAmt property.
	 *  @see #setAdvanceBalAmt
	 */
	public Double getAdvanceBalAmt()
	{
		return this.advanceBalAmt;
	}	
	
	/**
	 *  Sets a new value to the anticAnnualPrem property.
	 *	@param value New value for anticAnnualPrem property.
	 *  @see #getAnticAnnualPrem
	 */
	public void setAnticAnnualPrem(Double value)
	{
		this.anticAnnualPrem = value;
	}

	/**
	 *  Returns the current value of the anticAnnualPrem property.
#renderdoc($columnData)
	 *	@return The value of the anticAnnualPrem property.
	 *  @see #setAnticAnnualPrem
	 */
	public Double getAnticAnnualPrem()
	{
		return this.anticAnnualPrem;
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
	 *  Sets a new value to the regularPremiums property.
	 *	@param value New value for regularPremiums property.
	 *  @see #getRegularPremiums
	 */
	public void setRegularPremiums(Double value)
	{
		this.regularPremiums = value;
	}

	/**
	 *  Returns the current value of the regularPremiums property.
#renderdoc($columnData)
	 *	@return The value of the regularPremiums property.
	 *  @see #setRegularPremiums
	 */
	public Double getRegularPremiums()
	{
		return this.regularPremiums;
	}	
	
	/**
	 *  Sets a new value to the dumpInPremiums property.
	 *	@param value New value for dumpInPremiums property.
	 *  @see #getDumpInPremiums
	 */
	public void setDumpInPremiums(Double value)
	{
		this.dumpInPremiums = value;
	}

	/**
	 *  Returns the current value of the dumpInPremiums property.
#renderdoc($columnData)
	 *	@return The value of the dumpInPremiums property.
	 *  @see #setDumpInPremiums
	 */
	public Double getDumpInPremiums()
	{
		return this.dumpInPremiums;
	}	
	
	/**
	 *  Sets a new value to the cat1Prem property.
	 *	@param value New value for cat1Prem property.
	 *  @see #getCat1Prem
	 */
	public void setCat1Prem(Double value)
	{
		this.cat1Prem = value;
	}

	/**
	 *  Returns the current value of the cat1Prem property.
#renderdoc($columnData)
	 *	@return The value of the cat1Prem property.
	 *  @see #setCat1Prem
	 */
	public Double getCat1Prem()
	{
		return this.cat1Prem;
	}	
	
	/**
	 *  Sets a new value to the cat2Prem property.
	 *	@param value New value for cat2Prem property.
	 *  @see #getCat2Prem
	 */
	public void setCat2Prem(Double value)
	{
		this.cat2Prem = value;
	}

	/**
	 *  Returns the current value of the cat2Prem property.
#renderdoc($columnData)
	 *	@return The value of the cat2Prem property.
	 *  @see #setCat2Prem
	 */
	public Double getCat2Prem()
	{
		return this.cat2Prem;
	}	
	
	/**
	 *  Sets a new value to the cat3Prem property.
	 *	@param value New value for cat3Prem property.
	 *  @see #getCat3Prem
	 */
	public void setCat3Prem(Double value)
	{
		this.cat3Prem = value;
	}

	/**
	 *  Returns the current value of the cat3Prem property.
#renderdoc($columnData)
	 *	@return The value of the cat3Prem property.
	 *  @see #setCat3Prem
	 */
	public Double getCat3Prem()
	{
		return this.cat3Prem;
	}	
	
	/**
	 *  Sets a new value to the surrRegPrem property.
	 *	@param value New value for surrRegPrem property.
	 *  @see #getSurrRegPrem
	 */
	public void setSurrRegPrem(Double value)
	{
		this.surrRegPrem = value;
	}

	/**
	 *  Returns the current value of the surrRegPrem property.
#renderdoc($columnData)
	 *	@return The value of the surrRegPrem property.
	 *  @see #setSurrRegPrem
	 */
	public Double getSurrRegPrem()
	{
		return this.surrRegPrem;
	}	
	
	/**
	 *  Sets a new value to the surrDumpinPrem property.
	 *	@param value New value for surrDumpinPrem property.
	 *  @see #getSurrDumpinPrem
	 */
	public void setSurrDumpinPrem(Double value)
	{
		this.surrDumpinPrem = value;
	}

	/**
	 *  Returns the current value of the surrDumpinPrem property.
#renderdoc($columnData)
	 *	@return The value of the surrDumpinPrem property.
	 *  @see #setSurrDumpinPrem
	 */
	public Double getSurrDumpinPrem()
	{
		return this.surrDumpinPrem;
	}	
	
	/**
	 *  Sets a new value to the nonCommPrem property.
	 *	@param value New value for nonCommPrem property.
	 *  @see #getNonCommPrem
	 */
	public void setNonCommPrem(Double value)
	{
		this.nonCommPrem = value;
	}

	/**
	 *  Returns the current value of the nonCommPrem property.
#renderdoc($columnData)
	 *	@return The value of the nonCommPrem property.
	 *  @see #setNonCommPrem
	 */
	public Double getNonCommPrem()
	{
		return this.nonCommPrem;
	}	
	
	/**
	 *  Sets a new value to the renewRegPremium property.
	 *	@param value New value for renewRegPremium property.
	 *  @see #getRenewRegPremium
	 */
	public void setRenewRegPremium(Double value)
	{
		this.renewRegPremium = value;
	}

	/**
	 *  Returns the current value of the renewRegPremium property.
#renderdoc($columnData)
	 *	@return The value of the renewRegPremium property.
	 *  @see #setRenewRegPremium
	 */
	public Double getRenewRegPremium()
	{
		return this.renewRegPremium;
	}	
	
	/**
	 *  Sets a new value to the renewDumpinPrem property.
	 *	@param value New value for renewDumpinPrem property.
	 *  @see #getRenewDumpinPrem
	 */
	public void setRenewDumpinPrem(Double value)
	{
		this.renewDumpinPrem = value;
	}

	/**
	 *  Returns the current value of the renewDumpinPrem property.
#renderdoc($columnData)
	 *	@return The value of the renewDumpinPrem property.
	 *  @see #setRenewDumpinPrem
	 */
	public Double getRenewDumpinPrem()
	{
		return this.renewDumpinPrem;
	}	
	
	/**
	 *  Sets a new value to the renewCat1Prem property.
	 *	@param value New value for renewCat1Prem property.
	 *  @see #getRenewCat1Prem
	 */
	public void setRenewCat1Prem(Double value)
	{
		this.renewCat1Prem = value;
	}

	/**
	 *  Returns the current value of the renewCat1Prem property.
#renderdoc($columnData)
	 *	@return The value of the renewCat1Prem property.
	 *  @see #setRenewCat1Prem
	 */
	public Double getRenewCat1Prem()
	{
		return this.renewCat1Prem;
	}	
	
	/**
	 *  Sets a new value to the renewCat2Prem property.
	 *	@param value New value for renewCat2Prem property.
	 *  @see #getRenewCat2Prem
	 */
	public void setRenewCat2Prem(Double value)
	{
		this.renewCat2Prem = value;
	}

	/**
	 *  Returns the current value of the renewCat2Prem property.
#renderdoc($columnData)
	 *	@return The value of the renewCat2Prem property.
	 *  @see #setRenewCat2Prem
	 */
	public Double getRenewCat2Prem()
	{
		return this.renewCat2Prem;
	}	
	
	/**
	 *  Sets a new value to the renewCat3Prem property.
	 *	@param value New value for renewCat3Prem property.
	 *  @see #getRenewCat3Prem
	 */
	public void setRenewCat3Prem(Double value)
	{
		this.renewCat3Prem = value;
	}

	/**
	 *  Returns the current value of the renewCat3Prem property.
#renderdoc($columnData)
	 *	@return The value of the renewCat3Prem property.
	 *  @see #setRenewCat3Prem
	 */
	public Double getRenewCat3Prem()
	{
		return this.renewCat3Prem;
	}	
	
	/**
	 *  Sets a new value to the renewSurrRegPr property.
	 *	@param value New value for renewSurrRegPr property.
	 *  @see #getRenewSurrRegPr
	 */
	public void setRenewSurrRegPr(Double value)
	{
		this.renewSurrRegPr = value;
	}

	/**
	 *  Returns the current value of the renewSurrRegPr property.
#renderdoc($columnData)
	 *	@return The value of the renewSurrRegPr property.
	 *  @see #setRenewSurrRegPr
	 */
	public Double getRenewSurrRegPr()
	{
		return this.renewSurrRegPr;
	}	
	
	/**
	 *  Sets a new value to the renSurrDumpPrm property.
	 *	@param value New value for renSurrDumpPrm property.
	 *  @see #getRenSurrDumpPrm
	 */
	public void setRenSurrDumpPrm(Double value)
	{
		this.renSurrDumpPrm = value;
	}

	/**
	 *  Returns the current value of the renSurrDumpPrm property.
#renderdoc($columnData)
	 *	@return The value of the renSurrDumpPrm property.
	 *  @see #setRenSurrDumpPrm
	 */
	public Double getRenSurrDumpPrm()
	{
		return this.renSurrDumpPrm;
	}	
	
	/**
	 *  Sets a new value to the renNonCommPrem property.
	 *	@param value New value for renNonCommPrem property.
	 *  @see #getRenNonCommPrem
	 */
	public void setRenNonCommPrem(Double value)
	{
		this.renNonCommPrem = value;
	}

	/**
	 *  Returns the current value of the renNonCommPrem property.
#renderdoc($columnData)
	 *	@return The value of the renNonCommPrem property.
	 *  @see #setRenNonCommPrem
	 */
	public Double getRenNonCommPrem()
	{
		return this.renNonCommPrem;
	}	
	
	/**
	 *  Sets a new value to the coiBasis property.
	 *	@param value New value for coiBasis property.
	 *  @see #getCoiBasis
	 */
	public void setCoiBasis(Double value)
	{
		this.coiBasis = value;
	}

	/**
	 *  Returns the current value of the coiBasis property.
#renderdoc($columnData)
	 *	@return The value of the coiBasis property.
	 *  @see #setCoiBasis
	 */
	public Double getCoiBasis()
	{
		return this.coiBasis;
	}	
	
	/**
	 *  Sets a new value to the currYrAdvBal property.
	 *	@param value New value for currYrAdvBal property.
	 *  @see #getCurrYrAdvBal
	 */
	public void setCurrYrAdvBal(Double value)
	{
		this.currYrAdvBal = value;
	}

	/**
	 *  Returns the current value of the currYrAdvBal property.
#renderdoc($columnData)
	 *	@return The value of the currYrAdvBal property.
	 *  @see #setCurrYrAdvBal
	 */
	public Double getCurrYrAdvBal()
	{
		return this.currYrAdvBal;
	}	
	
	/**
	 *  Sets a new value to the maxAdvBastoDte property.
	 *	@param value New value for maxAdvBastoDte property.
	 *  @see #getMaxAdvBastoDte
	 */
	public void setMaxAdvBastoDte(Double value)
	{
		this.maxAdvBastoDte = value;
	}

	/**
	 *  Returns the current value of the maxAdvBastoDte property.
#renderdoc($columnData)
	 *	@return The value of the maxAdvBastoDte property.
	 *  @see #setMaxAdvBastoDte
	 */
	public Double getMaxAdvBastoDte()
	{
		return this.maxAdvBastoDte;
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
	 *  Sets a new value to the maxSeqNum property.
	 *	@param value New value for maxSeqNum property.
	 *  @see #getMaxSeqNum
	 */
	public void setMaxSeqNum(Integer value)
	{
		this.maxSeqNum = value;
	}

	/**
	 *  Returns the current value of the maxSeqNum property.
#renderdoc($columnData)
	 *	@return The value of the maxSeqNum property.
	 *  @see #setMaxSeqNum
	 */
	public Integer getMaxSeqNum()
	{
		return this.maxSeqNum;
	}	
	
	/**
	 *  Sets a new value to the businessCode property.
	 *	@param value New value for businessCode property.
	 *  @see #getBusinessCode
	 */
	public void setBusinessCode(Integer value)
	{
		this.businessCode = value;
	}

	/**
	 *  Returns the current value of the businessCode property.
#renderdoc($columnData)
	 *	@return The value of the businessCode property.
	 *  @see #setBusinessCode
	 */
	public Integer getBusinessCode()
	{
		return this.businessCode;
	}	
	
	/**
	 *  Sets a new value to the restrictEffDate property.
	 *	@param value New value for restrictEffDate property.
	 *  @see #getRestrictEffDate
	 */
	public void setRestrictEffDate(Date value)
	{
		this.restrictEffDate = value;
	}

	/**
	 *  Returns the current value of the restrictEffDate property.
#renderdoc($columnData)
	 *	@return The value of the restrictEffDate property.
	 *  @see #setRestrictEffDate
	 */
	public Date getRestrictEffDate()
	{
		return this.restrictEffDate;
	}	
	
	/**
	 *  Sets a new value to the lobCode property.
	 *	@param value New value for lobCode property.
	 *  @see #getLobCode
	 */
	public void setLobCode(String value)
	{
		this.lobCode = value;
	}

	/**
	 *  Returns the current value of the lobCode property.
#renderdoc($columnData)
	 *	@return The value of the lobCode property.
	 *  @see #setLobCode
	 */
	public String getLobCode()
	{
		return this.lobCode;
	}	
	
	/**
	 *  Sets a new value to the serviceAgyCode property.
	 *	@param value New value for serviceAgyCode property.
	 *  @see #getServiceAgyCode
	 */
	public void setServiceAgyCode(String value)
	{
		this.serviceAgyCode = value;
	}

	/**
	 *  Returns the current value of the serviceAgyCode property.
#renderdoc($columnData)
	 *	@return The value of the serviceAgyCode property.
	 *  @see #setServiceAgyCode
	 */
	public String getServiceAgyCode()
	{
		return this.serviceAgyCode;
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
	 *  Sets a new value to the serviceAgtPro property.
	 *	@param value New value for serviceAgtPro property.
	 *  @see #getServiceAgtPro
	 */
	public void setServiceAgtPro(String value)
	{
		this.serviceAgtPro = value;
	}

	/**
	 *  Returns the current value of the serviceAgtPro property.
#renderdoc($columnData)
	 *	@return The value of the serviceAgtPro property.
	 *  @see #setServiceAgtPro
	 */
	public String getServiceAgtPro()
	{
		return this.serviceAgtPro;
	}	
	
	/**
	 *  Sets a new value to the appSignedDte property.
	 *	@param value New value for appSignedDte property.
	 *  @see #getAppSignedDte
	 */
	public void setAppSignedDte(Date value)
	{
		this.appSignedDte = value;
	}

	/**
	 *  Returns the current value of the appSignedDte property.
#renderdoc($columnData)
	 *	@return The value of the appSignedDte property.
	 *  @see #setAppSignedDte
	 */
	public Date getAppSignedDte()
	{
		return this.appSignedDte;
	}	
	
	/**
	 *  Sets a new value to the abcEffectiveDte property.
	 *	@param value New value for abcEffectiveDte property.
	 *  @see #getAbcEffectiveDte
	 */
	public void setAbcEffectiveDte(Date value)
	{
		this.abcEffectiveDte = value;
	}

	/**
	 *  Returns the current value of the abcEffectiveDte property.
#renderdoc($columnData)
	 *	@return The value of the abcEffectiveDte property.
	 *  @see #setAbcEffectiveDte
	 */
	public Date getAbcEffectiveDte()
	{
		return this.abcEffectiveDte;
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
	 *  Sets a new value to the billingIndicator property.
	 *	@param value New value for billingIndicator property.
	 *  @see #getBillingIndicator
	 */
	public void setBillingIndicator(String value)
	{
		this.billingIndicator = value;
	}

	/**
	 *  Returns the current value of the billingIndicator property.
#renderdoc($columnData)
	 *	@return The value of the billingIndicator property.
	 *  @see #setBillingIndicator
	 */
	public String getBillingIndicator()
	{
		return this.billingIndicator;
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
	 *  Sets a new value to the earliRecoupDte property.
	 *	@param value New value for earliRecoupDte property.
	 *  @see #getEarliRecoupDte
	 */
	public void setEarliRecoupDte(Date value)
	{
		this.earliRecoupDte = value;
	}

	/**
	 *  Returns the current value of the earliRecoupDte property.
#renderdoc($columnData)
	 *	@return The value of the earliRecoupDte property.
	 *  @see #setEarliRecoupDte
	 */
	public Date getEarliRecoupDte()
	{
		return this.earliRecoupDte;
	}	
	
	/**
	 *  Sets a new value to the policyAnnDte property.
	 *	@param value New value for policyAnnDte property.
	 *  @see #getPolicyAnnDte
	 */
	public void setPolicyAnnDte(Date value)
	{
		this.policyAnnDte = value;
	}

	/**
	 *  Returns the current value of the policyAnnDte property.
#renderdoc($columnData)
	 *	@return The value of the policyAnnDte property.
	 *  @see #setPolicyAnnDte
	 */
	public Date getPolicyAnnDte()
	{
		return this.policyAnnDte;
	}	
	
	/**
	 *  Sets a new value to the historyCntlDte property.
	 *	@param value New value for historyCntlDte property.
	 *  @see #getHistoryCntlDte
	 */
	public void setHistoryCntlDte(Date value)
	{
		this.historyCntlDte = value;
	}

	/**
	 *  Returns the current value of the historyCntlDte property.
#renderdoc($columnData)
	 *	@return The value of the historyCntlDte property.
	 *  @see #setHistoryCntlDte
	 */
	public Date getHistoryCntlDte()
	{
		return this.historyCntlDte;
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
	 *  Sets a new value to the coverageCounter property.
	 *	@param value New value for coverageCounter property.
	 *  @see #getCoverageCounter
	 */
	public void setCoverageCounter(Integer value)
	{
		this.coverageCounter = value;
	}

	/**
	 *  Returns the current value of the coverageCounter property.
#renderdoc($columnData)
	 *	@return The value of the coverageCounter property.
	 *  @see #setCoverageCounter
	 */
	public Integer getCoverageCounter()
	{
		return this.coverageCounter;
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
	 *  Sets a new value to the faceAmount property.
	 *	@param value New value for faceAmount property.
	 *  @see #getFaceAmount
	 */
	public void setFaceAmount(Double value)
	{
		this.faceAmount = value;
	}

	/**
	 *  Returns the current value of the faceAmount property.
#renderdoc($columnData)
	 *	@return The value of the faceAmount property.
	 *  @see #setFaceAmount
	 */
	public Double getFaceAmount()
	{
		return this.faceAmount;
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
	 *  Sets a new value to the groupIndCode property.
	 *	@param value New value for groupIndCode property.
	 *  @see #getGroupIndCode
	 */
	public void setGroupIndCode(String value)
	{
		this.groupIndCode = value;
	}

	/**
	 *  Returns the current value of the groupIndCode property.
#renderdoc($columnData)
	 *	@return The value of the groupIndCode property.
	 *  @see #setGroupIndCode
	 */
	public String getGroupIndCode()
	{
		return this.groupIndCode;
	}	
	
	/**
	 *  Sets a new value to the specialCaseInd property.
	 *	@param value New value for specialCaseInd property.
	 *  @see #getSpecialCaseInd
	 */
	public void setSpecialCaseInd(String value)
	{
		this.specialCaseInd = value;
	}

	/**
	 *  Returns the current value of the specialCaseInd property.
#renderdoc($columnData)
	 *	@return The value of the specialCaseInd property.
	 *  @see #setSpecialCaseInd
	 */
	public String getSpecialCaseInd()
	{
		return this.specialCaseInd;
	}	
	
	/**
	 *  Sets a new value to the premiumIndicator property.
	 *	@param value New value for premiumIndicator property.
	 *  @see #getPremiumIndicator
	 */
	public void setPremiumIndicator(String value)
	{
		this.premiumIndicator = value;
	}

	/**
	 *  Returns the current value of the premiumIndicator property.
#renderdoc($columnData)
	 *	@return The value of the premiumIndicator property.
	 *  @see #setPremiumIndicator
	 */
	public String getPremiumIndicator()
	{
		return this.premiumIndicator;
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
	 *  Sets a new value to the commissionEndDte property.
	 *	@param value New value for commissionEndDte property.
	 *  @see #getCommissionEndDte
	 */
	public void setCommissionEndDte(Date value)
	{
		this.commissionEndDte = value;
	}

	/**
	 *  Returns the current value of the commissionEndDte property.
#renderdoc($columnData)
	 *	@return The value of the commissionEndDte property.
	 *  @see #setCommissionEndDte
	 */
	public Date getCommissionEndDte()
	{
		return this.commissionEndDte;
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
	 *  Sets a new value to the nonStandardPrem property.
	 *	@param value New value for nonStandardPrem property.
	 *  @see #getNonStandardPrem
	 */
	public void setNonStandardPrem(Double value)
	{
		this.nonStandardPrem = value;
	}

	/**
	 *  Returns the current value of the nonStandardPrem property.
#renderdoc($columnData)
	 *	@return The value of the nonStandardPrem property.
	 *  @see #setNonStandardPrem
	 */
	public Double getNonStandardPrem()
	{
		return this.nonStandardPrem;
	}	
	
	/**
	 *  Sets a new value to the specClassComCde property.
	 *	@param value New value for specClassComCde property.
	 *  @see #getSpecClassComCde
	 */
	public void setSpecClassComCde(String value)
	{
		this.specClassComCde = value;
	}

	/**
	 *  Returns the current value of the specClassComCde property.
#renderdoc($columnData)
	 *	@return The value of the specClassComCde property.
	 *  @see #setSpecClassComCde
	 */
	public String getSpecClassComCde()
	{
		return this.specClassComCde;
	}	
	
	/**
	 *  Sets a new value to the specClassPrem property.
	 *	@param value New value for specClassPrem property.
	 *  @see #getSpecClassPrem
	 */
	public void setSpecClassPrem(Double value)
	{
		this.specClassPrem = value;
	}

	/**
	 *  Returns the current value of the specClassPrem property.
#renderdoc($columnData)
	 *	@return The value of the specClassPrem property.
	 *  @see #setSpecClassPrem
	 */
	public Double getSpecClassPrem()
	{
		return this.specClassPrem;
	}	
	
	/**
	 *  Sets a new value to the ratingFacComCde property.
	 *	@param value New value for ratingFacComCde property.
	 *  @see #getRatingFacComCde
	 */
	public void setRatingFacComCde(String value)
	{
		this.ratingFacComCde = value;
	}

	/**
	 *  Returns the current value of the ratingFacComCde property.
#renderdoc($columnData)
	 *	@return The value of the ratingFacComCde property.
	 *  @see #setRatingFacComCde
	 */
	public String getRatingFacComCde()
	{
		return this.ratingFacComCde;
	}	
	
	/**
	 *  Sets a new value to the ratingFacPremium property.
	 *	@param value New value for ratingFacPremium property.
	 *  @see #getRatingFacPremium
	 */
	public void setRatingFacPremium(Double value)
	{
		this.ratingFacPremium = value;
	}

	/**
	 *  Returns the current value of the ratingFacPremium property.
#renderdoc($columnData)
	 *	@return The value of the ratingFacPremium property.
	 *  @see #setRatingFacPremium
	 */
	public Double getRatingFacPremium()
	{
		return this.ratingFacPremium;
	}	
	
	/**
	 *  Sets a new value to the flatExtComCodes property.
	 *	@param value New value for flatExtComCodes property.
	 *  @see #getFlatExtComCodes
	 */
	public void setFlatExtComCodes(String value)
	{
		this.flatExtComCodes = value;
	}

	/**
	 *  Returns the current value of the flatExtComCodes property.
#renderdoc($columnData)
	 *	@return The value of the flatExtComCodes property.
	 *  @see #setFlatExtComCodes
	 */
	public String getFlatExtComCodes()
	{
		return this.flatExtComCodes;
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
	 *  Sets a new value to the underwritStatCde property.
	 *	@param value New value for underwritStatCde property.
	 *  @see #getUnderwritStatCde
	 */
	public void setUnderwritStatCde(String value)
	{
		this.underwritStatCde = value;
	}

	/**
	 *  Returns the current value of the underwritStatCde property.
#renderdoc($columnData)
	 *	@return The value of the underwritStatCde property.
	 *  @see #setUnderwritStatCde
	 */
	public String getUnderwritStatCde()
	{
		return this.underwritStatCde;
	}	
	
	/**
	 *  Sets a new value to the abcValuationMthd property.
	 *	@param value New value for abcValuationMthd property.
	 *  @see #getAbcValuationMthd
	 */
	public void setAbcValuationMthd(String value)
	{
		this.abcValuationMthd = value;
	}

	/**
	 *  Returns the current value of the abcValuationMthd property.
#renderdoc($columnData)
	 *	@return The value of the abcValuationMthd property.
	 *  @see #setAbcValuationMthd
	 */
	public String getAbcValuationMthd()
	{
		return this.abcValuationMthd;
	}	
	
	/**
	 *  Sets a new value to the lastAbcValDte property.
	 *	@param value New value for lastAbcValDte property.
	 *  @see #getLastAbcValDte
	 */
	public void setLastAbcValDte(Date value)
	{
		this.lastAbcValDte = value;
	}

	/**
	 *  Returns the current value of the lastAbcValDte property.
#renderdoc($columnData)
	 *	@return The value of the lastAbcValDte property.
	 *  @see #setLastAbcValDte
	 */
	public Date getLastAbcValDte()
	{
		return this.lastAbcValDte;
	}	
	
	/**
	 *  Sets a new value to the nextAbcValDte property.
	 *	@param value New value for nextAbcValDte property.
	 *  @see #getNextAbcValDte
	 */
	public void setNextAbcValDte(Date value)
	{
		this.nextAbcValDte = value;
	}

	/**
	 *  Returns the current value of the nextAbcValDte property.
#renderdoc($columnData)
	 *	@return The value of the nextAbcValDte property.
	 *  @see #setNextAbcValDte
	 */
	public Date getNextAbcValDte()
	{
		return this.nextAbcValDte;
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
	 *  Sets a new value to the archiveDate property.
	 *	@param value New value for archiveDate property.
	 *  @see #getArchiveDate
	 */
	public void setArchiveDate(Date value)
	{
		this.archiveDate = value;
	}

	/**
	 *  Returns the current value of the archiveDate property.
#renderdoc($columnData)
	 *	@return The value of the archiveDate property.
	 *  @see #setArchiveDate
	 */
	public Date getArchiveDate()
	{
		return this.archiveDate;
	}	
	
	/**
	 *  Sets a new value to the grpFirstPolNum property.
	 *	@param value New value for grpFirstPolNum property.
	 *  @see #getGrpFirstPolNum
	 */
	public void setGrpFirstPolNum(String value)
	{
		this.grpFirstPolNum = value;
	}

	/**
	 *  Returns the current value of the grpFirstPolNum property.
#renderdoc($columnData)
	 *	@return The value of the grpFirstPolNum property.
	 *  @see #setGrpFirstPolNum
	 */
	public String getGrpFirstPolNum()
	{
		return this.grpFirstPolNum;
	}	
	
	/**
	 *  Sets a new value to the nextProdGrpCtr property.
	 *	@param value New value for nextProdGrpCtr property.
	 *  @see #getNextProdGrpCtr
	 */
	public void setNextProdGrpCtr(Integer value)
	{
		this.nextProdGrpCtr = value;
	}

	/**
	 *  Returns the current value of the nextProdGrpCtr property.
#renderdoc($columnData)
	 *	@return The value of the nextProdGrpCtr property.
	 *  @see #setNextProdGrpCtr
	 */
	public Integer getNextProdGrpCtr()
	{
		return this.nextProdGrpCtr;
	}	
	
	/**
	 *  Sets a new value to the tradePtnrIdNum property.
	 *	@param value New value for tradePtnrIdNum property.
	 *  @see #getTradePtnrIdNum
	 */
	public void setTradePtnrIdNum(String value)
	{
		this.tradePtnrIdNum = value;
	}

	/**
	 *  Returns the current value of the tradePtnrIdNum property.
#renderdoc($columnData)
	 *	@return The value of the tradePtnrIdNum property.
	 *  @see #setTradePtnrIdNum
	 */
	public String getTradePtnrIdNum()
	{
		return this.tradePtnrIdNum;
	}	
	
	/**
	 *  Sets a new value to the clrngHouseName property.
	 *	@param value New value for clrngHouseName property.
	 *  @see #getClrngHouseName
	 */
	public void setClrngHouseName(String value)
	{
		this.clrngHouseName = value;
	}

	/**
	 *  Returns the current value of the clrngHouseName property.
#renderdoc($columnData)
	 *	@return The value of the clrngHouseName property.
	 *  @see #setClrngHouseName
	 */
	public String getClrngHouseName()
	{
		return this.clrngHouseName;
	}	
	
	/**
	 *  Sets a new value to the planEffDate property.
	 *	@param value New value for planEffDate property.
	 *  @see #getPlanEffDate
	 */
	public void setPlanEffDate(Date value)
	{
		this.planEffDate = value;
	}

	/**
	 *  Returns the current value of the planEffDate property.
#renderdoc($columnData)
	 *	@return The value of the planEffDate property.
	 *  @see #setPlanEffDate
	 */
	public Date getPlanEffDate()
	{
		return this.planEffDate;
	}	
	
	/**
	 *  Sets a new value to the underAcceptDate property.
	 *	@param value New value for underAcceptDate property.
	 *  @see #getUnderAcceptDate
	 */
	public void setUnderAcceptDate(Date value)
	{
		this.underAcceptDate = value;
	}

	/**
	 *  Returns the current value of the underAcceptDate property.
#renderdoc($columnData)
	 *	@return The value of the underAcceptDate property.
	 *  @see #setUnderAcceptDate
	 */
	public Date getUnderAcceptDate()
	{
		return this.underAcceptDate;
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
	 *  Sets a new value to the highWaterMark property.
	 *	@param value New value for highWaterMark property.
	 *  @see #getHighWaterMark
	 */
	public void setHighWaterMark(String value)
	{
		this.highWaterMark = value;
	}

	/**
	 *  Returns the current value of the highWaterMark property.
#renderdoc($columnData)
	 *	@return The value of the highWaterMark property.
	 *  @see #setHighWaterMark
	 */
	public String getHighWaterMark()
	{
		return this.highWaterMark;
	}	
	
	/**
	 *  Sets a new value to the origSignAgent property.
	 *	@param value New value for origSignAgent property.
	 *  @see #getOrigSignAgent
	 */
	public void setOrigSignAgent(String value)
	{
		this.origSignAgent = value;
	}

	/**
	 *  Returns the current value of the origSignAgent property.
#renderdoc($columnData)
	 *	@return The value of the origSignAgent property.
	 *  @see #setOrigSignAgent
	 */
	public String getOrigSignAgent()
	{
		return this.origSignAgent;
	}	
	
	/**
	 *  Sets a new value to the highWaterPAmt property.
	 *	@param value New value for highWaterPAmt property.
	 *  @see #getHighWaterPAmt
	 */
	public void setHighWaterPAmt(Double value)
	{
		this.highWaterPAmt = value;
	}

	/**
	 *  Returns the current value of the highWaterPAmt property.
#renderdoc($columnData)
	 *	@return The value of the highWaterPAmt property.
	 *  @see #setHighWaterPAmt
	 */
	public Double getHighWaterPAmt()
	{
		return this.highWaterPAmt;
	}	
	
	/**
	 *  Sets a new value to the annualAccumPrem property.
	 *	@param value New value for annualAccumPrem property.
	 *  @see #getAnnualAccumPrem
	 */
	public void setAnnualAccumPrem(Double value)
	{
		this.annualAccumPrem = value;
	}

	/**
	 *  Returns the current value of the annualAccumPrem property.
#renderdoc($columnData)
	 *	@return The value of the annualAccumPrem property.
	 *  @see #setAnnualAccumPrem
	 */
	public Double getAnnualAccumPrem()
	{
		return this.annualAccumPrem;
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
	 *  Sets a new value to the productType property.
	 *	@param value New value for productType property.
	 *  @see #getProductType
	 */
	public void setProductType(String value)
	{
		this.productType = value;
	}

	/**
	 *  Returns the current value of the productType property.
#renderdoc($columnData)
	 *	@return The value of the productType property.
	 *  @see #setProductType
	 */
	public String getProductType()
	{
		return this.productType;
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
	 *  Sets a new value to the pcrHoRecvdDate property.
	 *	@param value New value for pcrHoRecvdDate property.
	 *  @see #getPcrHoRecvdDate
	 */
	public void setPcrHoRecvdDate(Date value)
	{
		this.pcrHoRecvdDate = value;
	}

	/**
	 *  Returns the current value of the pcrHoRecvdDate property.
#renderdoc($columnData)
	 *	@return The value of the pcrHoRecvdDate property.
	 *  @see #setPcrHoRecvdDate
	 */
	public Date getPcrHoRecvdDate()
	{
		return this.pcrHoRecvdDate;
	}	
	
	/**
	 *  Sets a new value to the pcrApplnState property.
	 *	@param value New value for pcrApplnState property.
	 *  @see #getPcrApplnState
	 */
	public void setPcrApplnState(String value)
	{
		this.pcrApplnState = value;
	}

	/**
	 *  Returns the current value of the pcrApplnState property.
#renderdoc($columnData)
	 *	@return The value of the pcrApplnState property.
	 *  @see #setPcrApplnState
	 */
	public String getPcrApplnState()
	{
		return this.pcrApplnState;
	}	
	
	/**
	 *  Sets a new value to the pcrDeliveryState property.
	 *	@param value New value for pcrDeliveryState property.
	 *  @see #getPcrDeliveryState
	 */
	public void setPcrDeliveryState(String value)
	{
		this.pcrDeliveryState = value;
	}

	/**
	 *  Returns the current value of the pcrDeliveryState property.
#renderdoc($columnData)
	 *	@return The value of the pcrDeliveryState property.
	 *  @see #setPcrDeliveryState
	 */
	public String getPcrDeliveryState()
	{
		return this.pcrDeliveryState;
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
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\npolicyEffectDte: ");
        buf.append(policyEffectDte);
		buf.append("\npcrStatus: ");
        buf.append(pcrStatus);
		buf.append("\npcrStatusDte: ");
        buf.append(pcrStatusDte);
		buf.append("\npolicyIssueDte: ");
        buf.append(policyIssueDte);
		buf.append("\ninitPremEffDte: ");
        buf.append(initPremEffDte);
		buf.append("\nlastFinActDte: ");
        buf.append(lastFinActDte);
		buf.append("\nlastNfinActDte: ");
        buf.append(lastNfinActDte);
		buf.append("\nsystemSourceCode: ");
        buf.append(systemSourceCode);
		buf.append("\nstatCompCode: ");
        buf.append(statCompCode);
		buf.append("\nproductCode: ");
        buf.append(productCode);
		buf.append("\npolicyDuration: ");
        buf.append(policyDuration);
		buf.append("\npolicyStatus: ");
        buf.append(policyStatus);
		buf.append("\nbillClientNum: ");
        buf.append(billClientNum);
		buf.append("\nbillOptionCode: ");
        buf.append(billOptionCode);
		buf.append("\nbillingFrequency: ");
        buf.append(billingFrequency);
		buf.append("\nbillSkipInfo1: ");
        buf.append(billSkipInfo1);
		buf.append("\nbillSkipInfo2: ");
        buf.append(billSkipInfo2);
		buf.append("\ncoveragePlanCode: ");
        buf.append(coveragePlanCode);
		buf.append("\nadvanceIndicator: ");
        buf.append(advanceIndicator);
		buf.append("\nrestrictionCode: ");
        buf.append(restrictionCode);
		buf.append("\nabcIndicator: ");
        buf.append(abcIndicator);
		buf.append("\nissueAge: ");
        buf.append(issueAge);
		buf.append("\nissueState: ");
        buf.append(issueState);
		buf.append("\ninsuredLastName: ");
        buf.append(insuredLastName);
		buf.append("\nmaxAdvanceAmt: ");
        buf.append(maxAdvanceAmt);
		buf.append("\nadvanceBalAmt: ");
        buf.append(advanceBalAmt);
		buf.append("\nanticAnnualPrem: ");
        buf.append(anticAnnualPrem);
		buf.append("\nmodalPremium: ");
        buf.append(modalPremium);
		buf.append("\nregularPremiums: ");
        buf.append(regularPremiums);
		buf.append("\ndumpInPremiums: ");
        buf.append(dumpInPremiums);
		buf.append("\ncat1Prem: ");
        buf.append(cat1Prem);
		buf.append("\ncat2Prem: ");
        buf.append(cat2Prem);
		buf.append("\ncat3Prem: ");
        buf.append(cat3Prem);
		buf.append("\nsurrRegPrem: ");
        buf.append(surrRegPrem);
		buf.append("\nsurrDumpinPrem: ");
        buf.append(surrDumpinPrem);
		buf.append("\nnonCommPrem: ");
        buf.append(nonCommPrem);
		buf.append("\nrenewRegPremium: ");
        buf.append(renewRegPremium);
		buf.append("\nrenewDumpinPrem: ");
        buf.append(renewDumpinPrem);
		buf.append("\nrenewCat1Prem: ");
        buf.append(renewCat1Prem);
		buf.append("\nrenewCat2Prem: ");
        buf.append(renewCat2Prem);
		buf.append("\nrenewCat3Prem: ");
        buf.append(renewCat3Prem);
		buf.append("\nrenewSurrRegPr: ");
        buf.append(renewSurrRegPr);
		buf.append("\nrenSurrDumpPrm: ");
        buf.append(renSurrDumpPrm);
		buf.append("\nrenNonCommPrem: ");
        buf.append(renNonCommPrem);
		buf.append("\ncoiBasis: ");
        buf.append(coiBasis);
		buf.append("\ncurrYrAdvBal: ");
        buf.append(currYrAdvBal);
		buf.append("\nmaxAdvBastoDte: ");
        buf.append(maxAdvBastoDte);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nuserArea2: ");
        buf.append(userArea2);
		buf.append("\nmaxSeqNum: ");
        buf.append(maxSeqNum);
		buf.append("\nbusinessCode: ");
        buf.append(businessCode);
		buf.append("\nrestrictEffDate: ");
        buf.append(restrictEffDate);
		buf.append("\nlobCode: ");
        buf.append(lobCode);
		buf.append("\nserviceAgyCode: ");
        buf.append(serviceAgyCode);
		buf.append("\nservicingAgent: ");
        buf.append(servicingAgent);
		buf.append("\nserviceAgtPro: ");
        buf.append(serviceAgtPro);
		buf.append("\nappSignedDte: ");
        buf.append(appSignedDte);
		buf.append("\nabcEffectiveDte: ");
        buf.append(abcEffectiveDte);
		buf.append("\nnetCommissionInd: ");
        buf.append(netCommissionInd);
		buf.append("\nnetCommEligDte: ");
        buf.append(netCommEligDte);
		buf.append("\nretainCommBal: ");
        buf.append(retainCommBal);
		buf.append("\nmarketGroupCode: ");
        buf.append(marketGroupCode);
		buf.append("\nbillingIndicator: ");
        buf.append(billingIndicator);
		buf.append("\ncommissionMethod: ");
        buf.append(commissionMethod);
		buf.append("\nfileCode: ");
        buf.append(fileCode);
		buf.append("\nearliRecoupDte: ");
        buf.append(earliRecoupDte);
		buf.append("\npolicyAnnDte: ");
        buf.append(policyAnnDte);
		buf.append("\nhistoryCntlDte: ");
        buf.append(historyCntlDte);
		buf.append("\npremiumClassCode: ");
        buf.append(premiumClassCode);
		buf.append("\ninsuredSex: ");
        buf.append(insuredSex);
		buf.append("\ntargetIndicator: ");
        buf.append(targetIndicator);
		buf.append("\ncoverageCounter: ");
        buf.append(coverageCounter);
		buf.append("\njointInd: ");
        buf.append(jointInd);
		buf.append("\nfaceAmount: ");
        buf.append(faceAmount);
		buf.append("\npensionCode: ");
        buf.append(pensionCode);
		buf.append("\nparticipationCode: ");
        buf.append(participationCode);
		buf.append("\nqualificationCode: ");
        buf.append(qualificationCode);
		buf.append("\ngroupIndCode: ");
        buf.append(groupIndCode);
		buf.append("\nspecialCaseInd: ");
        buf.append(specialCaseInd);
		buf.append("\npremiumIndicator: ");
        buf.append(premiumIndicator);
		buf.append("\nspecialClassCode: ");
        buf.append(specialClassCode);
		buf.append("\nreplacementType: ");
        buf.append(replacementType);
		buf.append("\ncommissionEndDte: ");
        buf.append(commissionEndDte);
		buf.append("\nnonStandardInd: ");
        buf.append(nonStandardInd);
		buf.append("\nnonStandardPrem: ");
        buf.append(nonStandardPrem);
		buf.append("\nspecClassComCde: ");
        buf.append(specClassComCde);
		buf.append("\nspecClassPrem: ");
        buf.append(specClassPrem);
		buf.append("\nratingFacComCde: ");
        buf.append(ratingFacComCde);
		buf.append("\nratingFacPremium: ");
        buf.append(ratingFacPremium);
		buf.append("\nflatExtComCodes: ");
        buf.append(flatExtComCodes);
		buf.append("\nflatExtraPremium: ");
        buf.append(flatExtraPremium);
		buf.append("\npaidToDate: ");
        buf.append(paidToDate);
		buf.append("\nunderwritStatCde: ");
        buf.append(underwritStatCde);
		buf.append("\nabcValuationMthd: ");
        buf.append(abcValuationMthd);
		buf.append("\nlastAbcValDte: ");
        buf.append(lastAbcValDte);
		buf.append("\nnextAbcValDte: ");
        buf.append(nextAbcValDte);
		buf.append("\nresidentState: ");
        buf.append(residentState);
		buf.append("\nissueCounty: ");
        buf.append(issueCounty);
		buf.append("\narchiveDate: ");
        buf.append(archiveDate);
		buf.append("\ngrpFirstPolNum: ");
        buf.append(grpFirstPolNum);
		buf.append("\nnextProdGrpCtr: ");
        buf.append(nextProdGrpCtr);
		buf.append("\ntradePtnrIdNum: ");
        buf.append(tradePtnrIdNum);
		buf.append("\nclrngHouseName: ");
        buf.append(clrngHouseName);
		buf.append("\nplanEffDate: ");
        buf.append(planEffDate);
		buf.append("\nunderAcceptDate: ");
        buf.append(underAcceptDate);
		buf.append("\nplanName: ");
        buf.append(planName);
		buf.append("\ncommOptionCode: ");
        buf.append(commOptionCode);
		buf.append("\nadmnClassCode: ");
        buf.append(admnClassCode);
		buf.append("\ninsuredDob: ");
        buf.append(insuredDob);
		buf.append("\nplanId: ");
        buf.append(planId);
		buf.append("\nhighWaterMark: ");
        buf.append(highWaterMark);
		buf.append("\norigSignAgent: ");
        buf.append(origSignAgent);
		buf.append("\nhighWaterPAmt: ");
        buf.append(highWaterPAmt);
		buf.append("\nannualAccumPrem: ");
        buf.append(annualAccumPrem);
		buf.append("\nconcurrencyCode: ");
        buf.append(concurrencyCode);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\nproductType: ");
        buf.append(productType);
		buf.append("\nnumberOfLives: ");
        buf.append(numberOfLives);
		buf.append("\npcrHoRecvdDate: ");
        buf.append(pcrHoRecvdDate);
		buf.append("\npcrApplnState: ");
        buf.append(pcrApplnState);
		buf.append("\npcrDeliveryState: ");
        buf.append(pcrDeliveryState);
        return buf.toString();
    }
}
