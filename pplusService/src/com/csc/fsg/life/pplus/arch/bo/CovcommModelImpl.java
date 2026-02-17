package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the COVCOMM table.
**/
public class CovcommModelImpl 
	extends BaseBusinessObject
	implements CovcommModel
{

	private String companyCode;
	private String policyNumber;
	private String coverageQualifier;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String coveragePhase;
	private String coverageType;
	private String statusCode;
	private Date statusDte;
	private Date appSignedDte;
	private Date effectiveDte;
	private Date issueDte;
	private String planCode;
	private String producerGrpCode;
	private String specialClassCode;
	private String premiumClassCode;
	private Integer issueAge;
	private Double modalPremium;
	private Double faceAmount;
	private Double cat1Prem;
	private Double cat2Prem;
	private Double cat3Prem;
	private Double regularPremiums;
	private Double dumpInPremiums;
	private Double cat1NoncomPrem;
	private Double renewCat1Prem;
	private Double renewCat2Prem;
	private Double renewCat3Prem;
	private Double renewRegPrem;
	private Double renewDumpinPrem;
	private Double renewNoncomPrem;
	private Double coiBasis;
	private String userArea1;
	private String userArea2;
	private String nonStandardInd;
	private Double nonStandardPrem;
	private String specClassComCde;
	private Double specClassPremium;
	private String ratingFacComCde;
	private Double ratingFacPremium;
	private String flatExtraComCde;
	private Double flatExtraPremium;
	private String underwritStCode;
	private String advanceIndicator;
	private String commOptionCode;
	private Date insuredDob;
	private String signingAgent;
	private Date covHoRecvdDate;
	private String covIssueState;
	private String covResidentState;
	private String covApplnState;
	private String covDeliveryState;
	private String covIssueCounty;

	/**
	   Creates a new CovcommModelImpl object.
	**/
	public CovcommModelImpl()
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
	   Creates a new CovcommModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public CovcommModelImpl(CovcommModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		coverageQualifier = model.getCoverageQualifier();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		coveragePhase = model.getCoveragePhase();
		coverageType = model.getCoverageType();
		statusCode = model.getStatusCode();
		statusDte = model.getStatusDte();
		appSignedDte = model.getAppSignedDte();
		effectiveDte = model.getEffectiveDte();
		issueDte = model.getIssueDte();
		planCode = model.getPlanCode();
		producerGrpCode = model.getProducerGrpCode();
		specialClassCode = model.getSpecialClassCode();
		premiumClassCode = model.getPremiumClassCode();
		issueAge = model.getIssueAge();
		modalPremium = model.getModalPremium();
		faceAmount = model.getFaceAmount();
		cat1Prem = model.getCat1Prem();
		cat2Prem = model.getCat2Prem();
		cat3Prem = model.getCat3Prem();
		regularPremiums = model.getRegularPremiums();
		dumpInPremiums = model.getDumpInPremiums();
		cat1NoncomPrem = model.getCat1NoncomPrem();
		renewCat1Prem = model.getRenewCat1Prem();
		renewCat2Prem = model.getRenewCat2Prem();
		renewCat3Prem = model.getRenewCat3Prem();
		renewRegPrem = model.getRenewRegPrem();
		renewDumpinPrem = model.getRenewDumpinPrem();
		renewNoncomPrem = model.getRenewNoncomPrem();
		coiBasis = model.getCoiBasis();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		nonStandardInd = model.getNonStandardInd();
		nonStandardPrem = model.getNonStandardPrem();
		specClassComCde = model.getSpecClassComCde();
		specClassPremium = model.getSpecClassPremium();
		ratingFacComCde = model.getRatingFacComCde();
		ratingFacPremium = model.getRatingFacPremium();
		flatExtraComCde = model.getFlatExtraComCde();
		flatExtraPremium = model.getFlatExtraPremium();
		underwritStCode = model.getUnderwritStCode();
		advanceIndicator = model.getAdvanceIndicator();
		commOptionCode = model.getCommOptionCode();
		insuredDob = model.getInsuredDob();
		signingAgent = model.getSigningAgent();
		covHoRecvdDate = model.getCovHoRecvdDate();
		covIssueState = model.getCovIssueState();
		covResidentState = model.getCovResidentState();
		covApplnState = model.getCovApplnState();
		covDeliveryState = model.getCovDeliveryState();
		covIssueCounty = model.getCovIssueCounty();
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
	 *  Sets a new value to the coveragePhase property.
	 *	@param value New value for coveragePhase property.
	 *  @see #getCoveragePhase
	 */
	public void setCoveragePhase(String value)
	{
		this.coveragePhase = value;
	}

	/**
	 *  Returns the current value of the coveragePhase property.
#renderdoc($columnData)
	 *	@return The value of the coveragePhase property.
	 *  @see #setCoveragePhase
	 */
	public String getCoveragePhase()
	{
		return this.coveragePhase;
	}	
	
	/**
	 *  Sets a new value to the coverageType property.
	 *	@param value New value for coverageType property.
	 *  @see #getCoverageType
	 */
	public void setCoverageType(String value)
	{
		this.coverageType = value;
	}

	/**
	 *  Returns the current value of the coverageType property.
#renderdoc($columnData)
	 *	@return The value of the coverageType property.
	 *  @see #setCoverageType
	 */
	public String getCoverageType()
	{
		return this.coverageType;
	}	
	
	/**
	 *  Sets a new value to the statusCode property.
	 *	@param value New value for statusCode property.
	 *  @see #getStatusCode
	 */
	public void setStatusCode(String value)
	{
		this.statusCode = value;
	}

	/**
	 *  Returns the current value of the statusCode property.
#renderdoc($columnData)
	 *	@return The value of the statusCode property.
	 *  @see #setStatusCode
	 */
	public String getStatusCode()
	{
		return this.statusCode;
	}	
	
	/**
	 *  Sets a new value to the statusDte property.
	 *	@param value New value for statusDte property.
	 *  @see #getStatusDte
	 */
	public void setStatusDte(Date value)
	{
		this.statusDte = value;
	}

	/**
	 *  Returns the current value of the statusDte property.
#renderdoc($columnData)
	 *	@return The value of the statusDte property.
	 *  @see #setStatusDte
	 */
	public Date getStatusDte()
	{
		return this.statusDte;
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
	 *  Sets a new value to the issueDte property.
	 *	@param value New value for issueDte property.
	 *  @see #getIssueDte
	 */
	public void setIssueDte(Date value)
	{
		this.issueDte = value;
	}

	/**
	 *  Returns the current value of the issueDte property.
#renderdoc($columnData)
	 *	@return The value of the issueDte property.
	 *  @see #setIssueDte
	 */
	public Date getIssueDte()
	{
		return this.issueDte;
	}	
	
	/**
	 *  Sets a new value to the planCode property.
	 *	@param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value)
	{
		this.planCode = value;
	}

	/**
	 *  Returns the current value of the planCode property.
#renderdoc($columnData)
	 *	@return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return this.planCode;
	}	
	
	/**
	 *  Sets a new value to the producerGrpCode property.
	 *	@param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value)
	{
		this.producerGrpCode = value;
	}

	/**
	 *  Returns the current value of the producerGrpCode property.
#renderdoc($columnData)
	 *	@return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	public String getProducerGrpCode()
	{
		return this.producerGrpCode;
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
	 *  Sets a new value to the cat1NoncomPrem property.
	 *	@param value New value for cat1NoncomPrem property.
	 *  @see #getCat1NoncomPrem
	 */
	public void setCat1NoncomPrem(Double value)
	{
		this.cat1NoncomPrem = value;
	}

	/**
	 *  Returns the current value of the cat1NoncomPrem property.
#renderdoc($columnData)
	 *	@return The value of the cat1NoncomPrem property.
	 *  @see #setCat1NoncomPrem
	 */
	public Double getCat1NoncomPrem()
	{
		return this.cat1NoncomPrem;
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
	 *  Sets a new value to the renewRegPrem property.
	 *	@param value New value for renewRegPrem property.
	 *  @see #getRenewRegPrem
	 */
	public void setRenewRegPrem(Double value)
	{
		this.renewRegPrem = value;
	}

	/**
	 *  Returns the current value of the renewRegPrem property.
#renderdoc($columnData)
	 *	@return The value of the renewRegPrem property.
	 *  @see #setRenewRegPrem
	 */
	public Double getRenewRegPrem()
	{
		return this.renewRegPrem;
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
	 *  Sets a new value to the renewNoncomPrem property.
	 *	@param value New value for renewNoncomPrem property.
	 *  @see #getRenewNoncomPrem
	 */
	public void setRenewNoncomPrem(Double value)
	{
		this.renewNoncomPrem = value;
	}

	/**
	 *  Returns the current value of the renewNoncomPrem property.
#renderdoc($columnData)
	 *	@return The value of the renewNoncomPrem property.
	 *  @see #setRenewNoncomPrem
	 */
	public Double getRenewNoncomPrem()
	{
		return this.renewNoncomPrem;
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
	 *  Sets a new value to the specClassPremium property.
	 *	@param value New value for specClassPremium property.
	 *  @see #getSpecClassPremium
	 */
	public void setSpecClassPremium(Double value)
	{
		this.specClassPremium = value;
	}

	/**
	 *  Returns the current value of the specClassPremium property.
#renderdoc($columnData)
	 *	@return The value of the specClassPremium property.
	 *  @see #setSpecClassPremium
	 */
	public Double getSpecClassPremium()
	{
		return this.specClassPremium;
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
	 *  Sets a new value to the flatExtraComCde property.
	 *	@param value New value for flatExtraComCde property.
	 *  @see #getFlatExtraComCde
	 */
	public void setFlatExtraComCde(String value)
	{
		this.flatExtraComCde = value;
	}

	/**
	 *  Returns the current value of the flatExtraComCde property.
#renderdoc($columnData)
	 *	@return The value of the flatExtraComCde property.
	 *  @see #setFlatExtraComCde
	 */
	public String getFlatExtraComCde()
	{
		return this.flatExtraComCde;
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
	 *  Sets a new value to the underwritStCode property.
	 *	@param value New value for underwritStCode property.
	 *  @see #getUnderwritStCode
	 */
	public void setUnderwritStCode(String value)
	{
		this.underwritStCode = value;
	}

	/**
	 *  Returns the current value of the underwritStCode property.
#renderdoc($columnData)
	 *	@return The value of the underwritStCode property.
	 *  @see #setUnderwritStCode
	 */
	public String getUnderwritStCode()
	{
		return this.underwritStCode;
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
	 *  Sets a new value to the covHoRecvdDate property.
	 *	@param value New value for covHoRecvdDate property.
	 *  @see #getCovHoRecvdDate
	 */
	public void setCovHoRecvdDate(Date value)
	{
		this.covHoRecvdDate = value;
	}

	/**
	 *  Returns the current value of the covHoRecvdDate property.
#renderdoc($columnData)
	 *	@return The value of the covHoRecvdDate property.
	 *  @see #setCovHoRecvdDate
	 */
	public Date getCovHoRecvdDate()
	{
		return this.covHoRecvdDate;
	}	
	
	/**
	 *  Sets a new value to the covIssueState property.
	 *	@param value New value for covIssueState property.
	 *  @see #getCovIssueState
	 */
	public void setCovIssueState(String value)
	{
		this.covIssueState = value;
	}

	/**
	 *  Returns the current value of the covIssueState property.
#renderdoc($columnData)
	 *	@return The value of the covIssueState property.
	 *  @see #setCovIssueState
	 */
	public String getCovIssueState()
	{
		return this.covIssueState;
	}	
	
	/**
	 *  Sets a new value to the covResidentState property.
	 *	@param value New value for covResidentState property.
	 *  @see #getCovResidentState
	 */
	public void setCovResidentState(String value)
	{
		this.covResidentState = value;
	}

	/**
	 *  Returns the current value of the covResidentState property.
#renderdoc($columnData)
	 *	@return The value of the covResidentState property.
	 *  @see #setCovResidentState
	 */
	public String getCovResidentState()
	{
		return this.covResidentState;
	}	
	
	/**
	 *  Sets a new value to the covApplnState property.
	 *	@param value New value for covApplnState property.
	 *  @see #getCovApplnState
	 */
	public void setCovApplnState(String value)
	{
		this.covApplnState = value;
	}

	/**
	 *  Returns the current value of the covApplnState property.
#renderdoc($columnData)
	 *	@return The value of the covApplnState property.
	 *  @see #setCovApplnState
	 */
	public String getCovApplnState()
	{
		return this.covApplnState;
	}	
	
	/**
	 *  Sets a new value to the covDeliveryState property.
	 *	@param value New value for covDeliveryState property.
	 *  @see #getCovDeliveryState
	 */
	public void setCovDeliveryState(String value)
	{
		this.covDeliveryState = value;
	}

	/**
	 *  Returns the current value of the covDeliveryState property.
#renderdoc($columnData)
	 *	@return The value of the covDeliveryState property.
	 *  @see #setCovDeliveryState
	 */
	public String getCovDeliveryState()
	{
		return this.covDeliveryState;
	}	
	
	/**
	 *  Sets a new value to the covIssueCounty property.
	 *	@param value New value for covIssueCounty property.
	 *  @see #getCovIssueCounty
	 */
	public void setCovIssueCounty(String value)
	{
		this.covIssueCounty = value;
	}

	/**
	 *  Returns the current value of the covIssueCounty property.
#renderdoc($columnData)
	 *	@return The value of the covIssueCounty property.
	 *  @see #setCovIssueCounty
	 */
	public String getCovIssueCounty()
	{
		return this.covIssueCounty;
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
		buf.append("\ncoverageQualifier: ");
        buf.append(coverageQualifier);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\ncoveragePhase: ");
        buf.append(coveragePhase);
		buf.append("\ncoverageType: ");
        buf.append(coverageType);
		buf.append("\nstatusCode: ");
        buf.append(statusCode);
		buf.append("\nstatusDte: ");
        buf.append(statusDte);
		buf.append("\nappSignedDte: ");
        buf.append(appSignedDte);
		buf.append("\neffectiveDte: ");
        buf.append(effectiveDte);
		buf.append("\nissueDte: ");
        buf.append(issueDte);
		buf.append("\nplanCode: ");
        buf.append(planCode);
		buf.append("\nproducerGrpCode: ");
        buf.append(producerGrpCode);
		buf.append("\nspecialClassCode: ");
        buf.append(specialClassCode);
		buf.append("\npremiumClassCode: ");
        buf.append(premiumClassCode);
		buf.append("\nissueAge: ");
        buf.append(issueAge);
		buf.append("\nmodalPremium: ");
        buf.append(modalPremium);
		buf.append("\nfaceAmount: ");
        buf.append(faceAmount);
		buf.append("\ncat1Prem: ");
        buf.append(cat1Prem);
		buf.append("\ncat2Prem: ");
        buf.append(cat2Prem);
		buf.append("\ncat3Prem: ");
        buf.append(cat3Prem);
		buf.append("\nregularPremiums: ");
        buf.append(regularPremiums);
		buf.append("\ndumpInPremiums: ");
        buf.append(dumpInPremiums);
		buf.append("\ncat1NoncomPrem: ");
        buf.append(cat1NoncomPrem);
		buf.append("\nrenewCat1Prem: ");
        buf.append(renewCat1Prem);
		buf.append("\nrenewCat2Prem: ");
        buf.append(renewCat2Prem);
		buf.append("\nrenewCat3Prem: ");
        buf.append(renewCat3Prem);
		buf.append("\nrenewRegPrem: ");
        buf.append(renewRegPrem);
		buf.append("\nrenewDumpinPrem: ");
        buf.append(renewDumpinPrem);
		buf.append("\nrenewNoncomPrem: ");
        buf.append(renewNoncomPrem);
		buf.append("\ncoiBasis: ");
        buf.append(coiBasis);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nuserArea2: ");
        buf.append(userArea2);
		buf.append("\nnonStandardInd: ");
        buf.append(nonStandardInd);
		buf.append("\nnonStandardPrem: ");
        buf.append(nonStandardPrem);
		buf.append("\nspecClassComCde: ");
        buf.append(specClassComCde);
		buf.append("\nspecClassPremium: ");
        buf.append(specClassPremium);
		buf.append("\nratingFacComCde: ");
        buf.append(ratingFacComCde);
		buf.append("\nratingFacPremium: ");
        buf.append(ratingFacPremium);
		buf.append("\nflatExtraComCde: ");
        buf.append(flatExtraComCde);
		buf.append("\nflatExtraPremium: ");
        buf.append(flatExtraPremium);
		buf.append("\nunderwritStCode: ");
        buf.append(underwritStCode);
		buf.append("\nadvanceIndicator: ");
        buf.append(advanceIndicator);
		buf.append("\ncommOptionCode: ");
        buf.append(commOptionCode);
		buf.append("\ninsuredDob: ");
        buf.append(insuredDob);
		buf.append("\nsigningAgent: ");
        buf.append(signingAgent);
		buf.append("\ncovHoRecvdDate: ");
        buf.append(covHoRecvdDate);
		buf.append("\ncovIssueState: ");
        buf.append(covIssueState);
		buf.append("\ncovResidentState: ");
        buf.append(covResidentState);
		buf.append("\ncovApplnState: ");
        buf.append(covApplnState);
		buf.append("\ncovDeliveryState: ");
        buf.append(covDeliveryState);
		buf.append("\ncovIssueCounty: ");
        buf.append(covIssueCounty);
        return buf.toString();
    }
}
