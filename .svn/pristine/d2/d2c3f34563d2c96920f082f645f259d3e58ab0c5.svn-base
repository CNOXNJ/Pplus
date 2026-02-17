package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the POLHIST_PREMIUM table.
**/
public class Polhist_premiumModelImpl 
	extends BaseBusinessObject
	implements Polhist_premiumModel
{

	private String companyCode;
	private String policyNumber;
	private Integer fileCode;
	private String insuredLastName;
	private String policyStatus;
	private String coverageQualifier;
	private String cvgType;
	private Date cvgEffDte;
	private Date cvgAppSignDte;
	private String cvgPlanCode;
	private String cvgPiece;
	private String premiumCategory;
	private String commissionIndicator;
	private String multiplePymtInd;
	private String ten35Indicator;
	private String initialPaymentIndicator;
	private Double percentOverride;
	private Integer durationOverride;
	private Integer durationAdjustment;
	private Double surrenderedAmount;
	private Integer surrdByFileCode;
	private String userArea1;
	private String userArea2;
	private String trxDescription;
	private String percentOverrideIndicator;
	private String specialClassCode;
	private String premiumClassCode;
	private String sequenceCapIndicator;
	private Date planFirstDepositDate;
	private Double premiumRateFactor;
	private String contraPremiumInd;
	private String commRteVarCdeA;
	private String commRteVarCdeB;
	private String commRteVarCdeC;
	private String nonStandardIndicator;
	private String specialClassCommissionCode;
	private String specialClassCommissionInd;
	private Double specialClassPremium;
	private String ratingFactorCommissionCode;
	private String ratingFactorCommissionInd;
	private Double ratingFactorPremium;
	private Double basisAmount;
	private Date priorPaidToDate;
	private Date paidToDate;
	private Double totalPolicyCommissions;
	private Date lastFinActivityDate;
	private String premiumDuration;

	/**
	   Creates a new Polhist_premiumModelImpl object.
	**/
	public Polhist_premiumModelImpl()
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
	   Creates a new Polhist_premiumModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Polhist_premiumModelImpl(Polhist_premiumModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		fileCode = model.getFileCode();
		insuredLastName = model.getInsuredLastName();
		policyStatus = model.getPolicyStatus();
		coverageQualifier = model.getCoverageQualifier();
		cvgType = model.getCvgType();
		cvgEffDte = model.getCvgEffDte();
		cvgAppSignDte = model.getCvgAppSignDte();
		cvgPlanCode = model.getCvgPlanCode();
		cvgPiece = model.getCvgPiece();
		premiumCategory = model.getPremiumCategory();
		commissionIndicator = model.getCommissionIndicator();
		multiplePymtInd = model.getMultiplePymtInd();
		ten35Indicator = model.getTen35Indicator();
		initialPaymentIndicator = model.getInitialPaymentIndicator();
		percentOverride = model.getPercentOverride();
		durationOverride = model.getDurationOverride();
		durationAdjustment = model.getDurationAdjustment();
		surrenderedAmount = model.getSurrenderedAmount();
		surrdByFileCode = model.getSurrdByFileCode();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		trxDescription = model.getTrxDescription();
		percentOverrideIndicator = model.getPercentOverrideIndicator();
		specialClassCode = model.getSpecialClassCode();
		premiumClassCode = model.getPremiumClassCode();
		sequenceCapIndicator = model.getSequenceCapIndicator();
		planFirstDepositDate = model.getPlanFirstDepositDate();
		premiumRateFactor = model.getPremiumRateFactor();
		contraPremiumInd = model.getContraPremiumInd();
		commRteVarCdeA = model.getCommRteVarCdeA();
		commRteVarCdeB = model.getCommRteVarCdeB();
		commRteVarCdeC = model.getCommRteVarCdeC();
		nonStandardIndicator = model.getNonStandardIndicator();
		specialClassCommissionCode = model.getSpecialClassCommissionCode();
		specialClassCommissionInd = model.getSpecialClassCommissionInd();
		specialClassPremium = model.getSpecialClassPremium();
		ratingFactorCommissionCode = model.getRatingFactorCommissionCode();
		ratingFactorCommissionInd = model.getRatingFactorCommissionInd();
		ratingFactorPremium = model.getRatingFactorPremium();
		basisAmount = model.getBasisAmount();
		priorPaidToDate = model.getPriorPaidToDate();
		paidToDate = model.getPaidToDate();
		totalPolicyCommissions = model.getTotalPolicyCommissions();
		lastFinActivityDate = model.getLastFinActivityDate();
		premiumDuration = model.getPremiumDuration();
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
	 *  Sets a new value to the cvgType property.
	 *	@param value New value for cvgType property.
	 *  @see #getCvgType
	 */
	public void setCvgType(String value)
	{
		this.cvgType = value;
	}

	/**
	 *  Returns the current value of the cvgType property.
#renderdoc($columnData)
	 *	@return The value of the cvgType property.
	 *  @see #setCvgType
	 */
	public String getCvgType()
	{
		return this.cvgType;
	}	
	
	/**
	 *  Sets a new value to the cvgEffDte property.
	 *	@param value New value for cvgEffDte property.
	 *  @see #getCvgEffDte
	 */
	public void setCvgEffDte(Date value)
	{
		this.cvgEffDte = value;
	}

	/**
	 *  Returns the current value of the cvgEffDte property.
#renderdoc($columnData)
	 *	@return The value of the cvgEffDte property.
	 *  @see #setCvgEffDte
	 */
	public Date getCvgEffDte()
	{
		return this.cvgEffDte;
	}	
	
	/**
	 *  Sets a new value to the cvgAppSignDte property.
	 *	@param value New value for cvgAppSignDte property.
	 *  @see #getCvgAppSignDte
	 */
	public void setCvgAppSignDte(Date value)
	{
		this.cvgAppSignDte = value;
	}

	/**
	 *  Returns the current value of the cvgAppSignDte property.
#renderdoc($columnData)
	 *	@return The value of the cvgAppSignDte property.
	 *  @see #setCvgAppSignDte
	 */
	public Date getCvgAppSignDte()
	{
		return this.cvgAppSignDte;
	}	
	
	/**
	 *  Sets a new value to the cvgPlanCode property.
	 *	@param value New value for cvgPlanCode property.
	 *  @see #getCvgPlanCode
	 */
	public void setCvgPlanCode(String value)
	{
		this.cvgPlanCode = value;
	}

	/**
	 *  Returns the current value of the cvgPlanCode property.
#renderdoc($columnData)
	 *	@return The value of the cvgPlanCode property.
	 *  @see #setCvgPlanCode
	 */
	public String getCvgPlanCode()
	{
		return this.cvgPlanCode;
	}	
	
	/**
	 *  Sets a new value to the cvgPiece property.
	 *	@param value New value for cvgPiece property.
	 *  @see #getCvgPiece
	 */
	public void setCvgPiece(String value)
	{
		this.cvgPiece = value;
	}

	/**
	 *  Returns the current value of the cvgPiece property.
#renderdoc($columnData)
	 *	@return The value of the cvgPiece property.
	 *  @see #setCvgPiece
	 */
	public String getCvgPiece()
	{
		return this.cvgPiece;
	}	
	
	/**
	 *  Sets a new value to the premiumCategory property.
	 *	@param value New value for premiumCategory property.
	 *  @see #getPremiumCategory
	 */
	public void setPremiumCategory(String value)
	{
		this.premiumCategory = value;
	}

	/**
	 *  Returns the current value of the premiumCategory property.
#renderdoc($columnData)
	 *	@return The value of the premiumCategory property.
	 *  @see #setPremiumCategory
	 */
	public String getPremiumCategory()
	{
		return this.premiumCategory;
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
	 *  Sets a new value to the multiplePymtInd property.
	 *	@param value New value for multiplePymtInd property.
	 *  @see #getMultiplePymtInd
	 */
	public void setMultiplePymtInd(String value)
	{
		this.multiplePymtInd = value;
	}

	/**
	 *  Returns the current value of the multiplePymtInd property.
#renderdoc($columnData)
	 *	@return The value of the multiplePymtInd property.
	 *  @see #setMultiplePymtInd
	 */
	public String getMultiplePymtInd()
	{
		return this.multiplePymtInd;
	}	
	
	/**
	 *  Sets a new value to the ten35Indicator property.
	 *	@param value New value for ten35Indicator property.
	 *  @see #getTen35Indicator
	 */
	public void setTen35Indicator(String value)
	{
		this.ten35Indicator = value;
	}

	/**
	 *  Returns the current value of the ten35Indicator property.
#renderdoc($columnData)
	 *	@return The value of the ten35Indicator property.
	 *  @see #setTen35Indicator
	 */
	public String getTen35Indicator()
	{
		return this.ten35Indicator;
	}	
	
	/**
	 *  Sets a new value to the initialPaymentIndicator property.
	 *	@param value New value for initialPaymentIndicator property.
	 *  @see #getInitialPaymentIndicator
	 */
	public void setInitialPaymentIndicator(String value)
	{
		this.initialPaymentIndicator = value;
	}

	/**
	 *  Returns the current value of the initialPaymentIndicator property.
#renderdoc($columnData)
	 *	@return The value of the initialPaymentIndicator property.
	 *  @see #setInitialPaymentIndicator
	 */
	public String getInitialPaymentIndicator()
	{
		return this.initialPaymentIndicator;
	}	
	
	/**
	 *  Sets a new value to the percentOverride property.
	 *	@param value New value for percentOverride property.
	 *  @see #getPercentOverride
	 */
	public void setPercentOverride(Double value)
	{
		this.percentOverride = value;
	}

	/**
	 *  Returns the current value of the percentOverride property.
#renderdoc($columnData)
	 *	@return The value of the percentOverride property.
	 *  @see #setPercentOverride
	 */
	public Double getPercentOverride()
	{
		return this.percentOverride;
	}	
	
	/**
	 *  Sets a new value to the durationOverride property.
	 *	@param value New value for durationOverride property.
	 *  @see #getDurationOverride
	 */
	public void setDurationOverride(Integer value)
	{
		this.durationOverride = value;
	}

	/**
	 *  Returns the current value of the durationOverride property.
#renderdoc($columnData)
	 *	@return The value of the durationOverride property.
	 *  @see #setDurationOverride
	 */
	public Integer getDurationOverride()
	{
		return this.durationOverride;
	}	
	
	/**
	 *  Sets a new value to the durationAdjustment property.
	 *	@param value New value for durationAdjustment property.
	 *  @see #getDurationAdjustment
	 */
	public void setDurationAdjustment(Integer value)
	{
		this.durationAdjustment = value;
	}

	/**
	 *  Returns the current value of the durationAdjustment property.
#renderdoc($columnData)
	 *	@return The value of the durationAdjustment property.
	 *  @see #setDurationAdjustment
	 */
	public Integer getDurationAdjustment()
	{
		return this.durationAdjustment;
	}	
	
	/**
	 *  Sets a new value to the surrenderedAmount property.
	 *	@param value New value for surrenderedAmount property.
	 *  @see #getSurrenderedAmount
	 */
	public void setSurrenderedAmount(Double value)
	{
		this.surrenderedAmount = value;
	}

	/**
	 *  Returns the current value of the surrenderedAmount property.
#renderdoc($columnData)
	 *	@return The value of the surrenderedAmount property.
	 *  @see #setSurrenderedAmount
	 */
	public Double getSurrenderedAmount()
	{
		return this.surrenderedAmount;
	}	
	
	/**
	 *  Sets a new value to the surrdByFileCode property.
	 *	@param value New value for surrdByFileCode property.
	 *  @see #getSurrdByFileCode
	 */
	public void setSurrdByFileCode(Integer value)
	{
		this.surrdByFileCode = value;
	}

	/**
	 *  Returns the current value of the surrdByFileCode property.
#renderdoc($columnData)
	 *	@return The value of the surrdByFileCode property.
	 *  @see #setSurrdByFileCode
	 */
	public Integer getSurrdByFileCode()
	{
		return this.surrdByFileCode;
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
	 *  Sets a new value to the trxDescription property.
	 *	@param value New value for trxDescription property.
	 *  @see #getTrxDescription
	 */
	public void setTrxDescription(String value)
	{
		this.trxDescription = value;
	}

	/**
	 *  Returns the current value of the trxDescription property.
#renderdoc($columnData)
	 *	@return The value of the trxDescription property.
	 *  @see #setTrxDescription
	 */
	public String getTrxDescription()
	{
		return this.trxDescription;
	}	
	
	/**
	 *  Sets a new value to the percentOverrideIndicator property.
	 *	@param value New value for percentOverrideIndicator property.
	 *  @see #getPercentOverrideIndicator
	 */
	public void setPercentOverrideIndicator(String value)
	{
		this.percentOverrideIndicator = value;
	}

	/**
	 *  Returns the current value of the percentOverrideIndicator property.
#renderdoc($columnData)
	 *	@return The value of the percentOverrideIndicator property.
	 *  @see #setPercentOverrideIndicator
	 */
	public String getPercentOverrideIndicator()
	{
		return this.percentOverrideIndicator;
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
	 *  Sets a new value to the sequenceCapIndicator property.
	 *	@param value New value for sequenceCapIndicator property.
	 *  @see #getSequenceCapIndicator
	 */
	public void setSequenceCapIndicator(String value)
	{
		this.sequenceCapIndicator = value;
	}

	/**
	 *  Returns the current value of the sequenceCapIndicator property.
#renderdoc($columnData)
	 *	@return The value of the sequenceCapIndicator property.
	 *  @see #setSequenceCapIndicator
	 */
	public String getSequenceCapIndicator()
	{
		return this.sequenceCapIndicator;
	}	
	
	/**
	 *  Sets a new value to the planFirstDepositDate property.
	 *	@param value New value for planFirstDepositDate property.
	 *  @see #getPlanFirstDepositDate
	 */
	public void setPlanFirstDepositDate(Date value)
	{
		this.planFirstDepositDate = value;
	}

	/**
	 *  Returns the current value of the planFirstDepositDate property.
#renderdoc($columnData)
	 *	@return The value of the planFirstDepositDate property.
	 *  @see #setPlanFirstDepositDate
	 */
	public Date getPlanFirstDepositDate()
	{
		return this.planFirstDepositDate;
	}	
	
	/**
	 *  Sets a new value to the premiumRateFactor property.
	 *	@param value New value for premiumRateFactor property.
	 *  @see #getPremiumRateFactor
	 */
	public void setPremiumRateFactor(Double value)
	{
		this.premiumRateFactor = value;
	}

	/**
	 *  Returns the current value of the premiumRateFactor property.
#renderdoc($columnData)
	 *	@return The value of the premiumRateFactor property.
	 *  @see #setPremiumRateFactor
	 */
	public Double getPremiumRateFactor()
	{
		return this.premiumRateFactor;
	}	
	
	/**
	 *  Sets a new value to the contraPremiumInd property.
	 *	@param value New value for contraPremiumInd property.
	 *  @see #getContraPremiumInd
	 */
	public void setContraPremiumInd(String value)
	{
		this.contraPremiumInd = value;
	}

	/**
	 *  Returns the current value of the contraPremiumInd property.
#renderdoc($columnData)
	 *	@return The value of the contraPremiumInd property.
	 *  @see #setContraPremiumInd
	 */
	public String getContraPremiumInd()
	{
		return this.contraPremiumInd;
	}	
	
	/**
	 *  Sets a new value to the commRteVarCdeA property.
	 *	@param value New value for commRteVarCdeA property.
	 *  @see #getCommRteVarCdeA
	 */
	public void setCommRteVarCdeA(String value)
	{
		this.commRteVarCdeA = value;
	}

	/**
	 *  Returns the current value of the commRteVarCdeA property.
#renderdoc($columnData)
	 *	@return The value of the commRteVarCdeA property.
	 *  @see #setCommRteVarCdeA
	 */
	public String getCommRteVarCdeA()
	{
		return this.commRteVarCdeA;
	}	
	
	/**
	 *  Sets a new value to the commRteVarCdeB property.
	 *	@param value New value for commRteVarCdeB property.
	 *  @see #getCommRteVarCdeB
	 */
	public void setCommRteVarCdeB(String value)
	{
		this.commRteVarCdeB = value;
	}

	/**
	 *  Returns the current value of the commRteVarCdeB property.
#renderdoc($columnData)
	 *	@return The value of the commRteVarCdeB property.
	 *  @see #setCommRteVarCdeB
	 */
	public String getCommRteVarCdeB()
	{
		return this.commRteVarCdeB;
	}	
	
	/**
	 *  Sets a new value to the commRteVarCdeC property.
	 *	@param value New value for commRteVarCdeC property.
	 *  @see #getCommRteVarCdeC
	 */
	public void setCommRteVarCdeC(String value)
	{
		this.commRteVarCdeC = value;
	}

	/**
	 *  Returns the current value of the commRteVarCdeC property.
#renderdoc($columnData)
	 *	@return The value of the commRteVarCdeC property.
	 *  @see #setCommRteVarCdeC
	 */
	public String getCommRteVarCdeC()
	{
		return this.commRteVarCdeC;
	}	
	
	/**
	 *  Sets a new value to the nonStandardIndicator property.
	 *	@param value New value for nonStandardIndicator property.
	 *  @see #getNonStandardIndicator
	 */
	public void setNonStandardIndicator(String value)
	{
		this.nonStandardIndicator = value;
	}

	/**
	 *  Returns the current value of the nonStandardIndicator property.
#renderdoc($columnData)
	 *	@return The value of the nonStandardIndicator property.
	 *  @see #setNonStandardIndicator
	 */
	public String getNonStandardIndicator()
	{
		return this.nonStandardIndicator;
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
	 *  Sets a new value to the specialClassCommissionInd property.
	 *	@param value New value for specialClassCommissionInd property.
	 *  @see #getSpecialClassCommissionInd
	 */
	public void setSpecialClassCommissionInd(String value)
	{
		this.specialClassCommissionInd = value;
	}

	/**
	 *  Returns the current value of the specialClassCommissionInd property.
#renderdoc($columnData)
	 *	@return The value of the specialClassCommissionInd property.
	 *  @see #setSpecialClassCommissionInd
	 */
	public String getSpecialClassCommissionInd()
	{
		return this.specialClassCommissionInd;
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
	 *  Sets a new value to the ratingFactorCommissionInd property.
	 *	@param value New value for ratingFactorCommissionInd property.
	 *  @see #getRatingFactorCommissionInd
	 */
	public void setRatingFactorCommissionInd(String value)
	{
		this.ratingFactorCommissionInd = value;
	}

	/**
	 *  Returns the current value of the ratingFactorCommissionInd property.
#renderdoc($columnData)
	 *	@return The value of the ratingFactorCommissionInd property.
	 *  @see #setRatingFactorCommissionInd
	 */
	public String getRatingFactorCommissionInd()
	{
		return this.ratingFactorCommissionInd;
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
	 *  Sets a new value to the basisAmount property.
	 *	@param value New value for basisAmount property.
	 *  @see #getBasisAmount
	 */
	public void setBasisAmount(Double value)
	{
		this.basisAmount = value;
	}

	/**
	 *  Returns the current value of the basisAmount property.
#renderdoc($columnData)
	 *	@return The value of the basisAmount property.
	 *  @see #setBasisAmount
	 */
	public Double getBasisAmount()
	{
		return this.basisAmount;
	}	
	
	/**
	 *  Sets a new value to the priorPaidToDate property.
	 *	@param value New value for priorPaidToDate property.
	 *  @see #getPriorPaidToDate
	 */
	public void setPriorPaidToDate(Date value)
	{
		this.priorPaidToDate = value;
	}

	/**
	 *  Returns the current value of the priorPaidToDate property.
#renderdoc($columnData)
	 *	@return The value of the priorPaidToDate property.
	 *  @see #setPriorPaidToDate
	 */
	public Date getPriorPaidToDate()
	{
		return this.priorPaidToDate;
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
	 *  Sets a new value to the totalPolicyCommissions property.
	 *	@param value New value for totalPolicyCommissions property.
	 *  @see #getTotalPolicyCommissions
	 */
	public void setTotalPolicyCommissions(Double value)
	{
		this.totalPolicyCommissions = value;
	}

	/**
	 *  Returns the current value of the totalPolicyCommissions property.
#renderdoc($columnData)
	 *	@return The value of the totalPolicyCommissions property.
	 *  @see #setTotalPolicyCommissions
	 */
	public Double getTotalPolicyCommissions()
	{
		return this.totalPolicyCommissions;
	}	
	
	/**
	 *  Sets a new value to the lastFinActivityDate property.
	 *	@param value New value for lastFinActivityDate property.
	 *  @see #getLastFinActivityDate
	 */
	public void setLastFinActivityDate(Date value)
	{
		this.lastFinActivityDate = value;
	}

	/**
	 *  Returns the current value of the lastFinActivityDate property.
#renderdoc($columnData)
	 *	@return The value of the lastFinActivityDate property.
	 *  @see #setLastFinActivityDate
	 */
	public Date getLastFinActivityDate()
	{
		return this.lastFinActivityDate;
	}	
	
	/**
	 *  Sets a new value to the premiumDuration property.
	 *	@param value New value for premiumDuration property.
	 *  @see #getPremiumDuration
	 */
	public void setPremiumDuration(String value)
	{
		this.premiumDuration = value;
	}

	/**
	 *  Returns the current value of the premiumDuration property.
#renderdoc($columnData)
	 *	@return The value of the premiumDuration property.
	 *  @see #setPremiumDuration
	 */
	public String getPremiumDuration()
	{
		return this.premiumDuration;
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
		buf.append("\ncvgType: ");
        buf.append(cvgType);
		buf.append("\ncvgEffDte: ");
        buf.append(cvgEffDte);
		buf.append("\ncvgAppSignDte: ");
        buf.append(cvgAppSignDte);
		buf.append("\ncvgPlanCode: ");
        buf.append(cvgPlanCode);
		buf.append("\ncvgPiece: ");
        buf.append(cvgPiece);
		buf.append("\npremiumCategory: ");
        buf.append(premiumCategory);
		buf.append("\ncommissionIndicator: ");
        buf.append(commissionIndicator);
		buf.append("\nmultiplePymtInd: ");
        buf.append(multiplePymtInd);
		buf.append("\nten35Indicator: ");
        buf.append(ten35Indicator);
		buf.append("\ninitialPaymentIndicator: ");
        buf.append(initialPaymentIndicator);
		buf.append("\npercentOverride: ");
        buf.append(percentOverride);
		buf.append("\ndurationOverride: ");
        buf.append(durationOverride);
		buf.append("\ndurationAdjustment: ");
        buf.append(durationAdjustment);
		buf.append("\nsurrenderedAmount: ");
        buf.append(surrenderedAmount);
		buf.append("\nsurrdByFileCode: ");
        buf.append(surrdByFileCode);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nuserArea2: ");
        buf.append(userArea2);
		buf.append("\ntrxDescription: ");
        buf.append(trxDescription);
		buf.append("\npercentOverrideIndicator: ");
        buf.append(percentOverrideIndicator);
		buf.append("\nspecialClassCode: ");
        buf.append(specialClassCode);
		buf.append("\npremiumClassCode: ");
        buf.append(premiumClassCode);
		buf.append("\nsequenceCapIndicator: ");
        buf.append(sequenceCapIndicator);
		buf.append("\nplanFirstDepositDate: ");
        buf.append(planFirstDepositDate);
		buf.append("\npremiumRateFactor: ");
        buf.append(premiumRateFactor);
		buf.append("\ncontraPremiumInd: ");
        buf.append(contraPremiumInd);
		buf.append("\ncommRteVarCdeA: ");
        buf.append(commRteVarCdeA);
		buf.append("\ncommRteVarCdeB: ");
        buf.append(commRteVarCdeB);
		buf.append("\ncommRteVarCdeC: ");
        buf.append(commRteVarCdeC);
		buf.append("\nnonStandardIndicator: ");
        buf.append(nonStandardIndicator);
		buf.append("\nspecialClassCommissionCode: ");
        buf.append(specialClassCommissionCode);
		buf.append("\nspecialClassCommissionInd: ");
        buf.append(specialClassCommissionInd);
		buf.append("\nspecialClassPremium: ");
        buf.append(specialClassPremium);
		buf.append("\nratingFactorCommissionCode: ");
        buf.append(ratingFactorCommissionCode);
		buf.append("\nratingFactorCommissionInd: ");
        buf.append(ratingFactorCommissionInd);
		buf.append("\nratingFactorPremium: ");
        buf.append(ratingFactorPremium);
		buf.append("\nbasisAmount: ");
        buf.append(basisAmount);
		buf.append("\npriorPaidToDate: ");
        buf.append(priorPaidToDate);
		buf.append("\npaidToDate: ");
        buf.append(paidToDate);
		buf.append("\ntotalPolicyCommissions: ");
        buf.append(totalPolicyCommissions);
		buf.append("\nlastFinActivityDate: ");
        buf.append(lastFinActivityDate);
		buf.append("\npremiumDuration: ");
        buf.append(premiumDuration);
        return buf.toString();
    }
}
