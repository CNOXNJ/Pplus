package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the POLHIST_COVERAGE_ADD table.
**/
public class Polhist_coverage_addModelImpl 
	extends BaseBusinessObject
	implements Polhist_coverage_addModel
{

	private String companyCode;
	private String policyNumber;
	private Integer fileCode;
	private String insuredLastName;
	private String policyStatus;
	private String coverageQualifier;
	private String oldCoverageQualifier;
	private String oldCvgType;
	private Date oldCvgEffDte;
	private Date oldCvgAppSignDte;
	private String oldCvgPlanCode;
	private String coverageType;
	private Double modalPremium;
	private Double coverageFace;
	private Integer issueAge;
	private String advanceIndicator;
	private String specialCaseIndicator;
	private Date issueDate;
	private String coveragePlanCode;
	private String specialClassCode;
	private String premiumClassCode;
	private String producerGroupCode;
	private Date applicationSignedDate;
	private Double totalAdvances;
	private Double totalRecoupments;
	private String nonStandardInd;
	private Double nonStandardPremium;
	private String specialClassCommissionCode;
	private Double specialClassPremium;
	private String ratingFactorCommissionCode;
	private Double ratingFactorPremium;
	private String flatExtraCommissionCode;
	private Double flatExtraPremium;
	private String underwritingStatusCode;
	private String agentConflictOverrideInd;
	private String commissionOptionCode;
	private Date insuredDob;
	private String signingAgent;
	private String planId;
	private String userArea1;
	private String userArea2;
	private Date covHoRecvdDate;
	private String covIssueState;
	private String covResidentState;
	private String covApplnState;
	private String covDeliveryState;
	private String covIssueCounty;

	/**
	   Creates a new Polhist_coverage_addModelImpl object.
	**/
	public Polhist_coverage_addModelImpl()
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
	   Creates a new Polhist_coverage_addModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Polhist_coverage_addModelImpl(Polhist_coverage_addModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		fileCode = model.getFileCode();
		insuredLastName = model.getInsuredLastName();
		policyStatus = model.getPolicyStatus();
		coverageQualifier = model.getCoverageQualifier();
		oldCoverageQualifier = model.getOldCoverageQualifier();
		oldCvgType = model.getOldCvgType();
		oldCvgEffDte = model.getOldCvgEffDte();
		oldCvgAppSignDte = model.getOldCvgAppSignDte();
		oldCvgPlanCode = model.getOldCvgPlanCode();
		coverageType = model.getCoverageType();
		modalPremium = model.getModalPremium();
		coverageFace = model.getCoverageFace();
		issueAge = model.getIssueAge();
		advanceIndicator = model.getAdvanceIndicator();
		specialCaseIndicator = model.getSpecialCaseIndicator();
		issueDate = model.getIssueDate();
		coveragePlanCode = model.getCoveragePlanCode();
		specialClassCode = model.getSpecialClassCode();
		premiumClassCode = model.getPremiumClassCode();
		producerGroupCode = model.getProducerGroupCode();
		applicationSignedDate = model.getApplicationSignedDate();
		totalAdvances = model.getTotalAdvances();
		totalRecoupments = model.getTotalRecoupments();
		nonStandardInd = model.getNonStandardInd();
		nonStandardPremium = model.getNonStandardPremium();
		specialClassCommissionCode = model.getSpecialClassCommissionCode();
		specialClassPremium = model.getSpecialClassPremium();
		ratingFactorCommissionCode = model.getRatingFactorCommissionCode();
		ratingFactorPremium = model.getRatingFactorPremium();
		flatExtraCommissionCode = model.getFlatExtraCommissionCode();
		flatExtraPremium = model.getFlatExtraPremium();
		underwritingStatusCode = model.getUnderwritingStatusCode();
		agentConflictOverrideInd = model.getAgentConflictOverrideInd();
		commissionOptionCode = model.getCommissionOptionCode();
		insuredDob = model.getInsuredDob();
		signingAgent = model.getSigningAgent();
		planId = model.getPlanId();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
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
	 *  Sets a new value to the oldCoverageQualifier property.
	 *	@param value New value for oldCoverageQualifier property.
	 *  @see #getOldCoverageQualifier
	 */
	public void setOldCoverageQualifier(String value)
	{
		this.oldCoverageQualifier = value;
	}

	/**
	 *  Returns the current value of the oldCoverageQualifier property.
#renderdoc($columnData)
	 *	@return The value of the oldCoverageQualifier property.
	 *  @see #setOldCoverageQualifier
	 */
	public String getOldCoverageQualifier()
	{
		return this.oldCoverageQualifier;
	}	
	
	/**
	 *  Sets a new value to the oldCvgType property.
	 *	@param value New value for oldCvgType property.
	 *  @see #getOldCvgType
	 */
	public void setOldCvgType(String value)
	{
		this.oldCvgType = value;
	}

	/**
	 *  Returns the current value of the oldCvgType property.
#renderdoc($columnData)
	 *	@return The value of the oldCvgType property.
	 *  @see #setOldCvgType
	 */
	public String getOldCvgType()
	{
		return this.oldCvgType;
	}	
	
	/**
	 *  Sets a new value to the oldCvgEffDte property.
	 *	@param value New value for oldCvgEffDte property.
	 *  @see #getOldCvgEffDte
	 */
	public void setOldCvgEffDte(Date value)
	{
		this.oldCvgEffDte = value;
	}

	/**
	 *  Returns the current value of the oldCvgEffDte property.
#renderdoc($columnData)
	 *	@return The value of the oldCvgEffDte property.
	 *  @see #setOldCvgEffDte
	 */
	public Date getOldCvgEffDte()
	{
		return this.oldCvgEffDte;
	}	
	
	/**
	 *  Sets a new value to the oldCvgAppSignDte property.
	 *	@param value New value for oldCvgAppSignDte property.
	 *  @see #getOldCvgAppSignDte
	 */
	public void setOldCvgAppSignDte(Date value)
	{
		this.oldCvgAppSignDte = value;
	}

	/**
	 *  Returns the current value of the oldCvgAppSignDte property.
#renderdoc($columnData)
	 *	@return The value of the oldCvgAppSignDte property.
	 *  @see #setOldCvgAppSignDte
	 */
	public Date getOldCvgAppSignDte()
	{
		return this.oldCvgAppSignDte;
	}	
	
	/**
	 *  Sets a new value to the oldCvgPlanCode property.
	 *	@param value New value for oldCvgPlanCode property.
	 *  @see #getOldCvgPlanCode
	 */
	public void setOldCvgPlanCode(String value)
	{
		this.oldCvgPlanCode = value;
	}

	/**
	 *  Returns the current value of the oldCvgPlanCode property.
#renderdoc($columnData)
	 *	@return The value of the oldCvgPlanCode property.
	 *  @see #setOldCvgPlanCode
	 */
	public String getOldCvgPlanCode()
	{
		return this.oldCvgPlanCode;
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
	 *  Sets a new value to the coverageFace property.
	 *	@param value New value for coverageFace property.
	 *  @see #getCoverageFace
	 */
	public void setCoverageFace(Double value)
	{
		this.coverageFace = value;
	}

	/**
	 *  Returns the current value of the coverageFace property.
#renderdoc($columnData)
	 *	@return The value of the coverageFace property.
	 *  @see #setCoverageFace
	 */
	public Double getCoverageFace()
	{
		return this.coverageFace;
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
	 *  Sets a new value to the producerGroupCode property.
	 *	@param value New value for producerGroupCode property.
	 *  @see #getProducerGroupCode
	 */
	public void setProducerGroupCode(String value)
	{
		this.producerGroupCode = value;
	}

	/**
	 *  Returns the current value of the producerGroupCode property.
#renderdoc($columnData)
	 *	@return The value of the producerGroupCode property.
	 *  @see #setProducerGroupCode
	 */
	public String getProducerGroupCode()
	{
		return this.producerGroupCode;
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
	 *  Sets a new value to the totalAdvances property.
	 *	@param value New value for totalAdvances property.
	 *  @see #getTotalAdvances
	 */
	public void setTotalAdvances(Double value)
	{
		this.totalAdvances = value;
	}

	/**
	 *  Returns the current value of the totalAdvances property.
#renderdoc($columnData)
	 *	@return The value of the totalAdvances property.
	 *  @see #setTotalAdvances
	 */
	public Double getTotalAdvances()
	{
		return this.totalAdvances;
	}	
	
	/**
	 *  Sets a new value to the totalRecoupments property.
	 *	@param value New value for totalRecoupments property.
	 *  @see #getTotalRecoupments
	 */
	public void setTotalRecoupments(Double value)
	{
		this.totalRecoupments = value;
	}

	/**
	 *  Returns the current value of the totalRecoupments property.
#renderdoc($columnData)
	 *	@return The value of the totalRecoupments property.
	 *  @see #setTotalRecoupments
	 */
	public Double getTotalRecoupments()
	{
		return this.totalRecoupments;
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
	 *  Sets a new value to the commissionOptionCode property.
	 *	@param value New value for commissionOptionCode property.
	 *  @see #getCommissionOptionCode
	 */
	public void setCommissionOptionCode(String value)
	{
		this.commissionOptionCode = value;
	}

	/**
	 *  Returns the current value of the commissionOptionCode property.
#renderdoc($columnData)
	 *	@return The value of the commissionOptionCode property.
	 *  @see #setCommissionOptionCode
	 */
	public String getCommissionOptionCode()
	{
		return this.commissionOptionCode;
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
		buf.append("\nfileCode: ");
        buf.append(fileCode);
		buf.append("\ninsuredLastName: ");
        buf.append(insuredLastName);
		buf.append("\npolicyStatus: ");
        buf.append(policyStatus);
		buf.append("\ncoverageQualifier: ");
        buf.append(coverageQualifier);
		buf.append("\noldCoverageQualifier: ");
        buf.append(oldCoverageQualifier);
		buf.append("\noldCvgType: ");
        buf.append(oldCvgType);
		buf.append("\noldCvgEffDte: ");
        buf.append(oldCvgEffDte);
		buf.append("\noldCvgAppSignDte: ");
        buf.append(oldCvgAppSignDte);
		buf.append("\noldCvgPlanCode: ");
        buf.append(oldCvgPlanCode);
		buf.append("\ncoverageType: ");
        buf.append(coverageType);
		buf.append("\nmodalPremium: ");
        buf.append(modalPremium);
		buf.append("\ncoverageFace: ");
        buf.append(coverageFace);
		buf.append("\nissueAge: ");
        buf.append(issueAge);
		buf.append("\nadvanceIndicator: ");
        buf.append(advanceIndicator);
		buf.append("\nspecialCaseIndicator: ");
        buf.append(specialCaseIndicator);
		buf.append("\nissueDate: ");
        buf.append(issueDate);
		buf.append("\ncoveragePlanCode: ");
        buf.append(coveragePlanCode);
		buf.append("\nspecialClassCode: ");
        buf.append(specialClassCode);
		buf.append("\npremiumClassCode: ");
        buf.append(premiumClassCode);
		buf.append("\nproducerGroupCode: ");
        buf.append(producerGroupCode);
		buf.append("\napplicationSignedDate: ");
        buf.append(applicationSignedDate);
		buf.append("\ntotalAdvances: ");
        buf.append(totalAdvances);
		buf.append("\ntotalRecoupments: ");
        buf.append(totalRecoupments);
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
		buf.append("\nunderwritingStatusCode: ");
        buf.append(underwritingStatusCode);
		buf.append("\nagentConflictOverrideInd: ");
        buf.append(agentConflictOverrideInd);
		buf.append("\ncommissionOptionCode: ");
        buf.append(commissionOptionCode);
		buf.append("\ninsuredDob: ");
        buf.append(insuredDob);
		buf.append("\nsigningAgent: ");
        buf.append(signingAgent);
		buf.append("\nplanId: ");
        buf.append(planId);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nuserArea2: ");
        buf.append(userArea2);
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
