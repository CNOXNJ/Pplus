package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/**'
   Data transfer class that represents data in the APAY table.
**/
public class ApayModelImpl 
	extends BaseBusinessObject
	implements ApayModel
{

	private String companyCd;
	private String paidAgentId;
	private Date processDtR;
	private Date effDtR;
	private String policyNum;
	private String coverageSeqNo;
	private String paidAgentLevel;
	private String transId;
	private Integer dtProcessed;
	private Integer timeProcessed;
	private String writAgtRoleCd;
	private String writingAgentId;
	private String writingAgentPro;
	private String agentNumEarned;
	private String payDescription;
	private String originalTrxCd;
	private String originatorCd;
	private Date issDtR;
	private String statCompanyCd;
	private String distributorNum;
	private String agencyNum;
	private String advancePlanCd;
	private Double retAmtOffset;
	private String commCalcRul;
	private Integer fileCd;
	private String reversalCd;
	private Integer agentFileCd;
	private String prodGroupCd;
	private String commPctSplitA;
	private String fundNumber;
	private String prodPctSplit;
	private String miscRptData1;
	private String miscRptData2;
	private String coveragePlanCd;
	private Date policyEffDtR;
	private Date premiumDueDtR;
	private String ppNmpA;
	private String pctMonUseCd;
	private Double premiumAmt;
	private Double basisAmt;
	private String paymentSource;
	private String businessCd;
	private String commRateA;
	private String memoCd;
	private String sourceCd;
	private String reportToStmnt;
	private String adjEarningsInd;
	private String entryDefCd;
	private Double amtPaid;
	private String advanceBasis;
	private Integer paymentFileCd;
	private Date paymentEffDt;
	private String revertCd;
	private String paymentAccount;
	private Integer duration;
	private String insuredLastNm;
	private String paymentMode;
	private String accountNum;
	private String issState;
	private String paidAgentNum;
	private String paySubAgent;
	private Integer paySubLevel;
	private Integer dedOccurrence;
	private String billingClientNum;
	private String referralFeeInd;
	private String expAllowCalcRul;
	private String premiumCategory;
	private Date checkDt;
	private String checkNum;
	private String debitCreditCd;
	private String acctgGenInd;
	private String lobCd;
	private String holdCd;
	private String commMethod;
	private String marketGroupCd;
	private String agtPayRecContr;
	private String tradePtnrIdNum;
	private String clrngHouseName;
	private String tradePtnrCtlNum;
	private String clrngHousCtlNum;
	private String distrCustActNum;
	private String distrTrxIdNum;
	private String applCtlNum;
	private Date planEffDate;
	private Date undrAcceptDate;
	private String planName;
	private String planStateCode;
	private String commOptionCode;
	private Double bandedTotPrem;
	private String admnClassCode;
	private String admnPostNumber;
	private String regionNumber;
	private String waccIndicator;
	private String contractType;
	private String billingIndicator;
	private String ficaInd;
	private String translNumber;
	private String planId;
	private Date planFirstPremDt;
	private String ten35Ind;
	private String productType;
	private String positionTypeInd;
	private String distribAgentId;
	private String distribAcctId;
	private Date postingDte;
	private Double distribAmt;
	private Double postingAmt;
	private String postingAmtSign;
	private Integer distribSplit;
	private String distribRoundInd;
	private String distTableId;
	private String debitCreditInd;
	private String distMemoCode;
	private String sourceSystemCode;
	private Date distribAccessDte;
	private String compElemntOrGrp;
	private String productOrGroup;
	private Integer postingId;
	private String detailCompElemnt;
	private String nonDistAcctId;
	private String payProcessInd;
	private String primaryAcctInd;
	private Double vestingPercent;
	private Integer numberOfLives;
	private String receiverId;
	private String statementAgent;
	private String payRecordType;
	private String assigneeTaxId;
	private String decreaseTaxInc;
	private String earningsDirInd;
	private String contraPremiumInd;
	private String commRteVarCdeA;
	private String commRteVarCdeB;
	private String commRteVarCdeC;
	private String productCode;
	private String updtCheckAmtInd;

	/**
	   Creates a new ApayModelImpl object.
	**/
	public ApayModelImpl()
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
	   Creates a new ApayModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public ApayModelImpl(ApayModel model)
	{
		companyCd = model.getCompanyCd();
		paidAgentId = model.getPaidAgentId();
		processDtR = model.getProcessDtR();
		effDtR = model.getEffDtR();
		policyNum = model.getPolicyNum();
		coverageSeqNo = model.getCoverageSeqNo();
		paidAgentLevel = model.getPaidAgentLevel();
		transId = model.getTransId();
		dtProcessed = model.getDtProcessed();
		timeProcessed = model.getTimeProcessed();
		writAgtRoleCd = model.getWritAgtRoleCd();
		writingAgentId = model.getWritingAgentId();
		writingAgentPro = model.getWritingAgentPro();
		agentNumEarned = model.getAgentNumEarned();
		payDescription = model.getPayDescription();
		originalTrxCd = model.getOriginalTrxCd();
		originatorCd = model.getOriginatorCd();
		issDtR = model.getIssDtR();
		statCompanyCd = model.getStatCompanyCd();
		distributorNum = model.getDistributorNum();
		agencyNum = model.getAgencyNum();
		advancePlanCd = model.getAdvancePlanCd();
		retAmtOffset = model.getRetAmtOffset();
		commCalcRul = model.getCommCalcRul();
		fileCd = model.getFileCd();
		reversalCd = model.getReversalCd();
		agentFileCd = model.getAgentFileCd();
		prodGroupCd = model.getProdGroupCd();
		commPctSplitA = model.getCommPctSplitA();
		fundNumber = model.getFundNumber();
		prodPctSplit = model.getProdPctSplit();
		miscRptData1 = model.getMiscRptData1();
		miscRptData2 = model.getMiscRptData2();
		coveragePlanCd = model.getCoveragePlanCd();
		policyEffDtR = model.getPolicyEffDtR();
		premiumDueDtR = model.getPremiumDueDtR();
		ppNmpA = model.getPpNmpA();
		pctMonUseCd = model.getPctMonUseCd();
		premiumAmt = model.getPremiumAmt();
		basisAmt = model.getBasisAmt();
		paymentSource = model.getPaymentSource();
		businessCd = model.getBusinessCd();
		commRateA = model.getCommRateA();
		memoCd = model.getMemoCd();
		sourceCd = model.getSourceCd();
		reportToStmnt = model.getReportToStmnt();
		adjEarningsInd = model.getAdjEarningsInd();
		entryDefCd = model.getEntryDefCd();
		amtPaid = model.getAmtPaid();
		advanceBasis = model.getAdvanceBasis();
		paymentFileCd = model.getPaymentFileCd();
		paymentEffDt = model.getPaymentEffDt();
		revertCd = model.getRevertCd();
		paymentAccount = model.getPaymentAccount();
		duration = model.getDuration();
		insuredLastNm = model.getInsuredLastNm();
		paymentMode = model.getPaymentMode();
		accountNum = model.getAccountNum();
		issState = model.getIssState();
		paidAgentNum = model.getPaidAgentNum();
		paySubAgent = model.getPaySubAgent();
		paySubLevel = model.getPaySubLevel();
		dedOccurrence = model.getDedOccurrence();
		billingClientNum = model.getBillingClientNum();
		referralFeeInd = model.getReferralFeeInd();
		expAllowCalcRul = model.getExpAllowCalcRul();
		premiumCategory = model.getPremiumCategory();
		checkDt = model.getCheckDt();
		checkNum = model.getCheckNum();
		debitCreditCd = model.getDebitCreditCd();
		acctgGenInd = model.getAcctgGenInd();
		lobCd = model.getLobCd();
		holdCd = model.getHoldCd();
		commMethod = model.getCommMethod();
		marketGroupCd = model.getMarketGroupCd();
		agtPayRecContr = model.getAgtPayRecContr();
		tradePtnrIdNum = model.getTradePtnrIdNum();
		clrngHouseName = model.getClrngHouseName();
		tradePtnrCtlNum = model.getTradePtnrCtlNum();
		clrngHousCtlNum = model.getClrngHousCtlNum();
		distrCustActNum = model.getDistrCustActNum();
		distrTrxIdNum = model.getDistrTrxIdNum();
		applCtlNum = model.getApplCtlNum();
		planEffDate = model.getPlanEffDate();
		undrAcceptDate = model.getUndrAcceptDate();
		planName = model.getPlanName();
		planStateCode = model.getPlanStateCode();
		commOptionCode = model.getCommOptionCode();
		bandedTotPrem = model.getBandedTotPrem();
		admnClassCode = model.getAdmnClassCode();
		admnPostNumber = model.getAdmnPostNumber();
		regionNumber = model.getRegionNumber();
		waccIndicator = model.getWaccIndicator();
		contractType = model.getContractType();
		billingIndicator = model.getBillingIndicator();
		ficaInd = model.getFicaInd();
		translNumber = model.getTranslNumber();
		planId = model.getPlanId();
		planFirstPremDt = model.getPlanFirstPremDt();
		ten35Ind = model.getTen35Ind();
		productType = model.getProductType();
		positionTypeInd = model.getPositionTypeInd();
		distribAgentId = model.getDistribAgentId();
		distribAcctId = model.getDistribAcctId();
		postingDte = model.getPostingDte();
		distribAmt = model.getDistribAmt();
		postingAmt = model.getPostingAmt();
		postingAmtSign = model.getPostingAmtSign();
		distribSplit = model.getDistribSplit();
		distribRoundInd = model.getDistribRoundInd();
		distTableId = model.getDistTableId();
		debitCreditInd = model.getDebitCreditInd();
		distMemoCode = model.getDistMemoCode();
		sourceSystemCode = model.getSourceSystemCode();
		distribAccessDte = model.getDistribAccessDte();
		compElemntOrGrp = model.getCompElemntOrGrp();
		productOrGroup = model.getProductOrGroup();
		postingId = model.getPostingId();
		detailCompElemnt = model.getDetailCompElemnt();
		nonDistAcctId = model.getNonDistAcctId();
		payProcessInd = model.getPayProcessInd();
		primaryAcctInd = model.getPrimaryAcctInd();
		vestingPercent = model.getVestingPercent();
		numberOfLives = model.getNumberOfLives();
		receiverId = model.getReceiverId();
		statementAgent = model.getStatementAgent();
		payRecordType = model.getPayRecordType();
		assigneeTaxId = model.getAssigneeTaxId();
		decreaseTaxInc = model.getDecreaseTaxInc();
		earningsDirInd = model.getEarningsDirInd();
		contraPremiumInd = model.getContraPremiumInd();
		commRteVarCdeA = model.getCommRteVarCdeA();
		commRteVarCdeB = model.getCommRteVarCdeB();
		commRteVarCdeC = model.getCommRteVarCdeC();
		productCode = model.getProductCode();
		updtCheckAmtInd = model.getUpdtCheckAmtInd();
	}

	/**
	 *  Sets a new value to the companyCd property.
	 *	@param value New value for companyCd property.
	 *  @see #getCompanyCd
	 */
	public void setCompanyCd(String value)
	{
		this.companyCd = value;
	}

	/**
	 *  Returns the current value of the companyCd property.
#renderdoc(pcolumnName: COMPANY_CD columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: companyCd modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	public String getCompanyCd()
	{
		return this.companyCd;
	}	
	
	/**
	 *  Sets a new value to the paidAgentId property.
	 *	@param value New value for paidAgentId property.
	 *  @see #getPaidAgentId
	 */
	public void setPaidAgentId(String value)
	{
		this.paidAgentId = value;
	}

	/**
	 *  Returns the current value of the paidAgentId property.
#renderdoc(pcolumnName: PAID_AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paidAgentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paidAgentId property.
	 *  @see #setPaidAgentId
	 */
	public String getPaidAgentId()
	{
		return this.paidAgentId;
	}	
	
	/**
	 *  Sets a new value to the processDtR property.
	 *	@param value New value for processDtR property.
	 *  @see #getProcessDtR
	 */
	public void setProcessDtR(Date value)
	{
		this.processDtR = value;
	}

	/**
	 *  Returns the current value of the processDtR property.
#renderdoc(pcolumnName: PROCESS_DT_R columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: processDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the processDtR property.
	 *  @see #setProcessDtR
	 */
	public Date getProcessDtR()
	{
		return this.processDtR;
	}	
	
	/**
	 *  Sets a new value to the effDtR property.
	 *	@param value New value for effDtR property.
	 *  @see #getEffDtR
	 */
	public void setEffDtR(Date value)
	{
		this.effDtR = value;
	}

	/**
	 *  Returns the current value of the effDtR property.
#renderdoc(pcolumnName: EFF_DT_R columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: effDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the effDtR property.
	 *  @see #setEffDtR
	 */
	public Date getEffDtR()
	{
		return this.effDtR;
	}	
	
	/**
	 *  Sets a new value to the policyNum property.
	 *	@param value New value for policyNum property.
	 *  @see #getPolicyNum
	 */
	public void setPolicyNum(String value)
	{
		this.policyNum = value;
	}

	/**
	 *  Returns the current value of the policyNum property.
#renderdoc(pcolumnName: POLICY_NUM columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: policyNum modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the policyNum property.
	 *  @see #setPolicyNum
	 */
	public String getPolicyNum()
	{
		return this.policyNum;
	}	
	
	/**
	 *  Sets a new value to the coverageSeqNo property.
	 *	@param value New value for coverageSeqNo property.
	 *  @see #getCoverageSeqNo
	 */
	public void setCoverageSeqNo(String value)
	{
		this.coverageSeqNo = value;
	}

	/**
	 *  Returns the current value of the coverageSeqNo property.
#renderdoc(pcolumnName: COVERAGE_SEQ_NO columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: coverageSeqNo modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the coverageSeqNo property.
	 *  @see #setCoverageSeqNo
	 */
	public String getCoverageSeqNo()
	{
		return this.coverageSeqNo;
	}	
	
	/**
	 *  Sets a new value to the paidAgentLevel property.
	 *	@param value New value for paidAgentLevel property.
	 *  @see #getPaidAgentLevel
	 */
	public void setPaidAgentLevel(String value)
	{
		this.paidAgentLevel = value;
	}

	/**
	 *  Returns the current value of the paidAgentLevel property.
#renderdoc(pcolumnName: PAID_AGENT_LEVEL columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paidAgentLevel modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paidAgentLevel property.
	 *  @see #setPaidAgentLevel
	 */
	public String getPaidAgentLevel()
	{
		return this.paidAgentLevel;
	}	
	
	/**
	 *  Sets a new value to the transId property.
	 *	@param value New value for transId property.
	 *  @see #getTransId
	 */
	public void setTransId(String value)
	{
		this.transId = value;
	}

	/**
	 *  Returns the current value of the transId property.
#renderdoc(pcolumnName: TRANS_ID columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: transId modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the transId property.
	 *  @see #setTransId
	 */
	public String getTransId()
	{
		return this.transId;
	}	
	
	/**
	 *  Sets a new value to the dtProcessed property.
	 *	@param value New value for dtProcessed property.
	 *  @see #getDtProcessed
	 */
	public void setDtProcessed(Integer value)
	{
		this.dtProcessed = value;
	}

	/**
	 *  Returns the current value of the dtProcessed property.
#renderdoc(pcolumnName: DT_PROCESSED columnType: INTEGER precision: 7 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: dtProcessed modelColumnType: Integer modelColumnSize: 9 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the dtProcessed property.
	 *  @see #setDtProcessed
	 */
	public Integer getDtProcessed()
	{
		return this.dtProcessed;
	}	
	
	/**
	 *  Sets a new value to the timeProcessed property.
	 *	@param value New value for timeProcessed property.
	 *  @see #getTimeProcessed
	 */
	public void setTimeProcessed(Integer value)
	{
		this.timeProcessed = value;
	}

	/**
	 *  Returns the current value of the timeProcessed property.
#renderdoc(pcolumnName: TIME_PROCESSED columnType: INTEGER precision: 7 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: timeProcessed modelColumnType: Integer modelColumnSize: 9 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the timeProcessed property.
	 *  @see #setTimeProcessed
	 */
	public Integer getTimeProcessed()
	{
		return this.timeProcessed;
	}	
	
	/**
	 *  Sets a new value to the writAgtRoleCd property.
	 *	@param value New value for writAgtRoleCd property.
	 *  @see #getWritAgtRoleCd
	 */
	public void setWritAgtRoleCd(String value)
	{
		this.writAgtRoleCd = value;
	}

	/**
	 *  Returns the current value of the writAgtRoleCd property.
#renderdoc(pcolumnName: WRIT_AGT_ROLE_CD columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: writAgtRoleCd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the writAgtRoleCd property.
	 *  @see #setWritAgtRoleCd
	 */
	public String getWritAgtRoleCd()
	{
		return this.writAgtRoleCd;
	}	
	
	/**
	 *  Sets a new value to the writingAgentId property.
	 *	@param value New value for writingAgentId property.
	 *  @see #getWritingAgentId
	 */
	public void setWritingAgentId(String value)
	{
		this.writingAgentId = value;
	}

	/**
	 *  Returns the current value of the writingAgentId property.
#renderdoc(pcolumnName: WRITING_AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: writingAgentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the writingAgentId property.
	 *  @see #setWritingAgentId
	 */
	public String getWritingAgentId()
	{
		return this.writingAgentId;
	}	
	
	/**
	 *  Sets a new value to the writingAgentPro property.
	 *	@param value New value for writingAgentPro property.
	 *  @see #getWritingAgentPro
	 */
	public void setWritingAgentPro(String value)
	{
		this.writingAgentPro = value;
	}

	/**
	 *  Returns the current value of the writingAgentPro property.
#renderdoc(pcolumnName: WRITING_AGENT_PRO columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: writingAgentPro modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the writingAgentPro property.
	 *  @see #setWritingAgentPro
	 */
	public String getWritingAgentPro()
	{
		return this.writingAgentPro;
	}	
	
	/**
	 *  Sets a new value to the agentNumEarned property.
	 *	@param value New value for agentNumEarned property.
	 *  @see #getAgentNumEarned
	 */
	public void setAgentNumEarned(String value)
	{
		this.agentNumEarned = value;
	}

	/**
	 *  Returns the current value of the agentNumEarned property.
#renderdoc(pcolumnName: AGENT_NUM_EARNED columnType: CHAR precision: 13 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agentNumEarned modelColumnType: String modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentNumEarned property.
	 *  @see #setAgentNumEarned
	 */
	public String getAgentNumEarned()
	{
		return this.agentNumEarned;
	}	
	
	/**
	 *  Sets a new value to the payDescription property.
	 *	@param value New value for payDescription property.
	 *  @see #getPayDescription
	 */
	public void setPayDescription(String value)
	{
		this.payDescription = value;
	}

	/**
	 *  Returns the current value of the payDescription property.
#renderdoc(pcolumnName: PAY_DESCRIPTION columnType: CHAR precision: 100 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: payDescription modelColumnType: String modelColumnSize: 100 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the payDescription property.
	 *  @see #setPayDescription
	 */
	public String getPayDescription()
	{
		return this.payDescription;
	}	
	
	/**
	 *  Sets a new value to the originalTrxCd property.
	 *	@param value New value for originalTrxCd property.
	 *  @see #getOriginalTrxCd
	 */
	public void setOriginalTrxCd(String value)
	{
		this.originalTrxCd = value;
	}

	/**
	 *  Returns the current value of the originalTrxCd property.
#renderdoc(pcolumnName: ORIGINAL_TRX_CD columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: originalTrxCd modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the originalTrxCd property.
	 *  @see #setOriginalTrxCd
	 */
	public String getOriginalTrxCd()
	{
		return this.originalTrxCd;
	}	
	
	/**
	 *  Sets a new value to the originatorCd property.
	 *	@param value New value for originatorCd property.
	 *  @see #getOriginatorCd
	 */
	public void setOriginatorCd(String value)
	{
		this.originatorCd = value;
	}

	/**
	 *  Returns the current value of the originatorCd property.
#renderdoc(pcolumnName: ORIGINATOR_CD columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: originatorCd modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the originatorCd property.
	 *  @see #setOriginatorCd
	 */
	public String getOriginatorCd()
	{
		return this.originatorCd;
	}	
	
	/**
	 *  Sets a new value to the issDtR property.
	 *	@param value New value for issDtR property.
	 *  @see #getIssDtR
	 */
	public void setIssDtR(Date value)
	{
		this.issDtR = value;
	}

	/**
	 *  Returns the current value of the issDtR property.
#renderdoc(pcolumnName: ISS_DT_R columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: issDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the issDtR property.
	 *  @see #setIssDtR
	 */
	public Date getIssDtR()
	{
		return this.issDtR;
	}	
	
	/**
	 *  Sets a new value to the statCompanyCd property.
	 *	@param value New value for statCompanyCd property.
	 *  @see #getStatCompanyCd
	 */
	public void setStatCompanyCd(String value)
	{
		this.statCompanyCd = value;
	}

	/**
	 *  Returns the current value of the statCompanyCd property.
#renderdoc(pcolumnName: STAT_COMPANY_CD columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: statCompanyCd modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the statCompanyCd property.
	 *  @see #setStatCompanyCd
	 */
	public String getStatCompanyCd()
	{
		return this.statCompanyCd;
	}	
	
	/**
	 *  Sets a new value to the distributorNum property.
	 *	@param value New value for distributorNum property.
	 *  @see #getDistributorNum
	 */
	public void setDistributorNum(String value)
	{
		this.distributorNum = value;
	}

	/**
	 *  Returns the current value of the distributorNum property.
#renderdoc(pcolumnName: DISTRIBUTOR_NUM columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distributorNum modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distributorNum property.
	 *  @see #setDistributorNum
	 */
	public String getDistributorNum()
	{
		return this.distributorNum;
	}	
	
	/**
	 *  Sets a new value to the agencyNum property.
	 *	@param value New value for agencyNum property.
	 *  @see #getAgencyNum
	 */
	public void setAgencyNum(String value)
	{
		this.agencyNum = value;
	}

	/**
	 *  Returns the current value of the agencyNum property.
#renderdoc(pcolumnName: AGENCY_NUM columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agencyNum modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agencyNum property.
	 *  @see #setAgencyNum
	 */
	public String getAgencyNum()
	{
		return this.agencyNum;
	}	
	
	/**
	 *  Sets a new value to the advancePlanCd property.
	 *	@param value New value for advancePlanCd property.
	 *  @see #getAdvancePlanCd
	 */
	public void setAdvancePlanCd(String value)
	{
		this.advancePlanCd = value;
	}

	/**
	 *  Returns the current value of the advancePlanCd property.
#renderdoc(pcolumnName: ADVANCE_PLAN_CD columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: advancePlanCd modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the advancePlanCd property.
	 *  @see #setAdvancePlanCd
	 */
	public String getAdvancePlanCd()
	{
		return this.advancePlanCd;
	}	
	
	/**
	 *  Sets a new value to the retAmtOffset property.
	 *	@param value New value for retAmtOffset property.
	 *  @see #getRetAmtOffset
	 */
	public void setRetAmtOffset(Double value)
	{
		this.retAmtOffset = value;
	}

	/**
	 *  Returns the current value of the retAmtOffset property.
#renderdoc(pcolumnName: RET_AMT_OFFSET columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: retAmtOffset modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the retAmtOffset property.
	 *  @see #setRetAmtOffset
	 */
	public Double getRetAmtOffset()
	{
		return this.retAmtOffset;
	}	
	
	/**
	 *  Sets a new value to the commCalcRul property.
	 *	@param value New value for commCalcRul property.
	 *  @see #getCommCalcRul
	 */
	public void setCommCalcRul(String value)
	{
		this.commCalcRul = value;
	}

	/**
	 *  Returns the current value of the commCalcRul property.
#renderdoc(pcolumnName: COMM_CALC_RUL columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commCalcRul modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commCalcRul property.
	 *  @see #setCommCalcRul
	 */
	public String getCommCalcRul()
	{
		return this.commCalcRul;
	}	
	
	/**
	 *  Sets a new value to the fileCd property.
	 *	@param value New value for fileCd property.
	 *  @see #getFileCd
	 */
	public void setFileCd(Integer value)
	{
		this.fileCd = value;
	}

	/**
	 *  Returns the current value of the fileCd property.
#renderdoc(pcolumnName: FILE_CD columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: fileCd modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the fileCd property.
	 *  @see #setFileCd
	 */
	public Integer getFileCd()
	{
		return this.fileCd;
	}	
	
	/**
	 *  Sets a new value to the reversalCd property.
	 *	@param value New value for reversalCd property.
	 *  @see #getReversalCd
	 */
	public void setReversalCd(String value)
	{
		this.reversalCd = value;
	}

	/**
	 *  Returns the current value of the reversalCd property.
#renderdoc(pcolumnName: REVERSAL_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: reversalCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the reversalCd property.
	 *  @see #setReversalCd
	 */
	public String getReversalCd()
	{
		return this.reversalCd;
	}	
	
	/**
	 *  Sets a new value to the agentFileCd property.
	 *	@param value New value for agentFileCd property.
	 *  @see #getAgentFileCd
	 */
	public void setAgentFileCd(Integer value)
	{
		this.agentFileCd = value;
	}

	/**
	 *  Returns the current value of the agentFileCd property.
#renderdoc(pcolumnName: AGENT_FILE_CD columnType: INTEGER precision: 9 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agentFileCd modelColumnType: Integer modelColumnSize: 11 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentFileCd property.
	 *  @see #setAgentFileCd
	 */
	public Integer getAgentFileCd()
	{
		return this.agentFileCd;
	}	
	
	/**
	 *  Sets a new value to the prodGroupCd property.
	 *	@param value New value for prodGroupCd property.
	 *  @see #getProdGroupCd
	 */
	public void setProdGroupCd(String value)
	{
		this.prodGroupCd = value;
	}

	/**
	 *  Returns the current value of the prodGroupCd property.
#renderdoc(pcolumnName: PROD_GROUP_CD columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: prodGroupCd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the prodGroupCd property.
	 *  @see #setProdGroupCd
	 */
	public String getProdGroupCd()
	{
		return this.prodGroupCd;
	}	
	
	/**
	 *  Sets a new value to the commPctSplitA property.
	 *	@param value New value for commPctSplitA property.
	 *  @see #getCommPctSplitA
	 */
	public void setCommPctSplitA(String value)
	{
		this.commPctSplitA = value;
	}

	/**
	 *  Returns the current value of the commPctSplitA property.
#renderdoc(pcolumnName: COMM_PCT_SPLIT_A columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commPctSplitA modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commPctSplitA property.
	 *  @see #setCommPctSplitA
	 */
	public String getCommPctSplitA()
	{
		return this.commPctSplitA;
	}	
	
	/**
	 *  Sets a new value to the fundNumber property.
	 *	@param value New value for fundNumber property.
	 *  @see #getFundNumber
	 */
	public void setFundNumber(String value)
	{
		this.fundNumber = value;
	}

	/**
	 *  Returns the current value of the fundNumber property.
#renderdoc(pcolumnName: FUND_NUMBER columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: fundNumber modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the fundNumber property.
	 *  @see #setFundNumber
	 */
	public String getFundNumber()
	{
		return this.fundNumber;
	}	
	
	/**
	 *  Sets a new value to the prodPctSplit property.
	 *	@param value New value for prodPctSplit property.
	 *  @see #getProdPctSplit
	 */
	public void setProdPctSplit(String value)
	{
		this.prodPctSplit = value;
	}

	/**
	 *  Returns the current value of the prodPctSplit property.
#renderdoc(pcolumnName: PROD_PCT_SPLIT columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: prodPctSplit modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the prodPctSplit property.
	 *  @see #setProdPctSplit
	 */
	public String getProdPctSplit()
	{
		return this.prodPctSplit;
	}	
	
	/**
	 *  Sets a new value to the miscRptData1 property.
	 *	@param value New value for miscRptData1 property.
	 *  @see #getMiscRptData1
	 */
	public void setMiscRptData1(String value)
	{
		this.miscRptData1 = value;
	}

	/**
	 *  Returns the current value of the miscRptData1 property.
#renderdoc(pcolumnName: MISC_RPT_DATA1 columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: miscRptData1 modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the miscRptData1 property.
	 *  @see #setMiscRptData1
	 */
	public String getMiscRptData1()
	{
		return this.miscRptData1;
	}	
	
	/**
	 *  Sets a new value to the miscRptData2 property.
	 *	@param value New value for miscRptData2 property.
	 *  @see #getMiscRptData2
	 */
	public void setMiscRptData2(String value)
	{
		this.miscRptData2 = value;
	}

	/**
	 *  Returns the current value of the miscRptData2 property.
#renderdoc(pcolumnName: MISC_RPT_DATA2 columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: miscRptData2 modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the miscRptData2 property.
	 *  @see #setMiscRptData2
	 */
	public String getMiscRptData2()
	{
		return this.miscRptData2;
	}	
	
	/**
	 *  Sets a new value to the coveragePlanCd property.
	 *	@param value New value for coveragePlanCd property.
	 *  @see #getCoveragePlanCd
	 */
	public void setCoveragePlanCd(String value)
	{
		this.coveragePlanCd = value;
	}

	/**
	 *  Returns the current value of the coveragePlanCd property.
#renderdoc(pcolumnName: COVERAGE_PLAN_CD columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: coveragePlanCd modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the coveragePlanCd property.
	 *  @see #setCoveragePlanCd
	 */
	public String getCoveragePlanCd()
	{
		return this.coveragePlanCd;
	}	
	
	/**
	 *  Sets a new value to the policyEffDtR property.
	 *	@param value New value for policyEffDtR property.
	 *  @see #getPolicyEffDtR
	 */
	public void setPolicyEffDtR(Date value)
	{
		this.policyEffDtR = value;
	}

	/**
	 *  Returns the current value of the policyEffDtR property.
#renderdoc(pcolumnName: POLICY_EFF_DT_R columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: policyEffDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the policyEffDtR property.
	 *  @see #setPolicyEffDtR
	 */
	public Date getPolicyEffDtR()
	{
		return this.policyEffDtR;
	}	
	
	/**
	 *  Sets a new value to the premiumDueDtR property.
	 *	@param value New value for premiumDueDtR property.
	 *  @see #getPremiumDueDtR
	 */
	public void setPremiumDueDtR(Date value)
	{
		this.premiumDueDtR = value;
	}

	/**
	 *  Returns the current value of the premiumDueDtR property.
#renderdoc(pcolumnName: PREMIUM_DUE_DT_R columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: premiumDueDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the premiumDueDtR property.
	 *  @see #setPremiumDueDtR
	 */
	public Date getPremiumDueDtR()
	{
		return this.premiumDueDtR;
	}	
	
	/**
	 *  Sets a new value to the ppNmpA property.
	 *	@param value New value for ppNmpA property.
	 *  @see #getPpNmpA
	 */
	public void setPpNmpA(String value)
	{
		this.ppNmpA = value;
	}

	/**
	 *  Returns the current value of the ppNmpA property.
#renderdoc(pcolumnName: PP_NMP_A columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: ppNmpA modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the ppNmpA property.
	 *  @see #setPpNmpA
	 */
	public String getPpNmpA()
	{
		return this.ppNmpA;
	}	
	
	/**
	 *  Sets a new value to the pctMonUseCd property.
	 *	@param value New value for pctMonUseCd property.
	 *  @see #getPctMonUseCd
	 */
	public void setPctMonUseCd(String value)
	{
		this.pctMonUseCd = value;
	}

	/**
	 *  Returns the current value of the pctMonUseCd property.
#renderdoc(pcolumnName: PCT_MON_USE_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: pctMonUseCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the pctMonUseCd property.
	 *  @see #setPctMonUseCd
	 */
	public String getPctMonUseCd()
	{
		return this.pctMonUseCd;
	}	
	
	/**
	 *  Sets a new value to the premiumAmt property.
	 *	@param value New value for premiumAmt property.
	 *  @see #getPremiumAmt
	 */
	public void setPremiumAmt(Double value)
	{
		this.premiumAmt = value;
	}

	/**
	 *  Returns the current value of the premiumAmt property.
#renderdoc(pcolumnName: PREMIUM_AMT columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: premiumAmt modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the premiumAmt property.
	 *  @see #setPremiumAmt
	 */
	public Double getPremiumAmt()
	{
		return this.premiumAmt;
	}	
	
	/**
	 *  Sets a new value to the basisAmt property.
	 *	@param value New value for basisAmt property.
	 *  @see #getBasisAmt
	 */
	public void setBasisAmt(Double value)
	{
		this.basisAmt = value;
	}

	/**
	 *  Returns the current value of the basisAmt property.
#renderdoc(pcolumnName: BASIS_AMT columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: basisAmt modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the basisAmt property.
	 *  @see #setBasisAmt
	 */
	public Double getBasisAmt()
	{
		return this.basisAmt;
	}	
	
	/**
	 *  Sets a new value to the paymentSource property.
	 *	@param value New value for paymentSource property.
	 *  @see #getPaymentSource
	 */
	public void setPaymentSource(String value)
	{
		this.paymentSource = value;
	}

	/**
	 *  Returns the current value of the paymentSource property.
#renderdoc(pcolumnName: PAYMENT_SOURCE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paymentSource modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paymentSource property.
	 *  @see #setPaymentSource
	 */
	public String getPaymentSource()
	{
		return this.paymentSource;
	}	
	
	/**
	 *  Sets a new value to the businessCd property.
	 *	@param value New value for businessCd property.
	 *  @see #getBusinessCd
	 */
	public void setBusinessCd(String value)
	{
		this.businessCd = value;
	}

	/**
	 *  Returns the current value of the businessCd property.
#renderdoc(pcolumnName: BUSINESS_CD columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: businessCd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the businessCd property.
	 *  @see #setBusinessCd
	 */
	public String getBusinessCd()
	{
		return this.businessCd;
	}	
	
	/**
	 *  Sets a new value to the commRateA property.
	 *	@param value New value for commRateA property.
	 *  @see #getCommRateA
	 */
	public void setCommRateA(String value)
	{
		this.commRateA = value;
	}

	/**
	 *  Returns the current value of the commRateA property.
#renderdoc(pcolumnName: COMM_RATE_A columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commRateA modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commRateA property.
	 *  @see #setCommRateA
	 */
	public String getCommRateA()
	{
		return this.commRateA;
	}	
	
	/**
	 *  Sets a new value to the memoCd property.
	 *	@param value New value for memoCd property.
	 *  @see #getMemoCd
	 */
	public void setMemoCd(String value)
	{
		this.memoCd = value;
	}

	/**
	 *  Returns the current value of the memoCd property.
#renderdoc(pcolumnName: MEMO_CD columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: memoCd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the memoCd property.
	 *  @see #setMemoCd
	 */
	public String getMemoCd()
	{
		return this.memoCd;
	}	
	
	/**
	 *  Sets a new value to the sourceCd property.
	 *	@param value New value for sourceCd property.
	 *  @see #getSourceCd
	 */
	public void setSourceCd(String value)
	{
		this.sourceCd = value;
	}

	/**
	 *  Returns the current value of the sourceCd property.
#renderdoc(pcolumnName: SOURCE_CD columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sourceCd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the sourceCd property.
	 *  @see #setSourceCd
	 */
	public String getSourceCd()
	{
		return this.sourceCd;
	}	
	
	/**
	 *  Sets a new value to the reportToStmnt property.
	 *	@param value New value for reportToStmnt property.
	 *  @see #getReportToStmnt
	 */
	public void setReportToStmnt(String value)
	{
		this.reportToStmnt = value;
	}

	/**
	 *  Returns the current value of the reportToStmnt property.
#renderdoc(pcolumnName: REPORT_TO_STMNT columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: reportToStmnt modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the reportToStmnt property.
	 *  @see #setReportToStmnt
	 */
	public String getReportToStmnt()
	{
		return this.reportToStmnt;
	}	
	
	/**
	 *  Sets a new value to the adjEarningsInd property.
	 *	@param value New value for adjEarningsInd property.
	 *  @see #getAdjEarningsInd
	 */
	public void setAdjEarningsInd(String value)
	{
		this.adjEarningsInd = value;
	}

	/**
	 *  Returns the current value of the adjEarningsInd property.
#renderdoc(pcolumnName: ADJ_EARNINGS_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: adjEarningsInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the adjEarningsInd property.
	 *  @see #setAdjEarningsInd
	 */
	public String getAdjEarningsInd()
	{
		return this.adjEarningsInd;
	}	
	
	/**
	 *  Sets a new value to the entryDefCd property.
	 *	@param value New value for entryDefCd property.
	 *  @see #getEntryDefCd
	 */
	public void setEntryDefCd(String value)
	{
		this.entryDefCd = value;
	}

	/**
	 *  Returns the current value of the entryDefCd property.
#renderdoc(pcolumnName: ENTRY_DEF_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: entryDefCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the entryDefCd property.
	 *  @see #setEntryDefCd
	 */
	public String getEntryDefCd()
	{
		return this.entryDefCd;
	}	
	
	/**
	 *  Sets a new value to the amtPaid property.
	 *	@param value New value for amtPaid property.
	 *  @see #getAmtPaid
	 */
	public void setAmtPaid(Double value)
	{
		this.amtPaid = value;
	}

	/**
	 *  Returns the current value of the amtPaid property.
#renderdoc(pcolumnName: AMT_PAID columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: amtPaid modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the amtPaid property.
	 *  @see #setAmtPaid
	 */
	public Double getAmtPaid()
	{
		return this.amtPaid;
	}	
	
	/**
	 *  Sets a new value to the advanceBasis property.
	 *	@param value New value for advanceBasis property.
	 *  @see #getAdvanceBasis
	 */
	public void setAdvanceBasis(String value)
	{
		this.advanceBasis = value;
	}

	/**
	 *  Returns the current value of the advanceBasis property.
#renderdoc(pcolumnName: ADVANCE_BASIS columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: advanceBasis modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the advanceBasis property.
	 *  @see #setAdvanceBasis
	 */
	public String getAdvanceBasis()
	{
		return this.advanceBasis;
	}	
	
	/**
	 *  Sets a new value to the paymentFileCd property.
	 *	@param value New value for paymentFileCd property.
	 *  @see #getPaymentFileCd
	 */
	public void setPaymentFileCd(Integer value)
	{
		this.paymentFileCd = value;
	}

	/**
	 *  Returns the current value of the paymentFileCd property.
#renderdoc(pcolumnName: PAYMENT_FILE_CD columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paymentFileCd modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paymentFileCd property.
	 *  @see #setPaymentFileCd
	 */
	public Integer getPaymentFileCd()
	{
		return this.paymentFileCd;
	}	
	
	/**
	 *  Sets a new value to the paymentEffDt property.
	 *	@param value New value for paymentEffDt property.
	 *  @see #getPaymentEffDt
	 */
	public void setPaymentEffDt(Date value)
	{
		this.paymentEffDt = value;
	}

	/**
	 *  Returns the current value of the paymentEffDt property.
#renderdoc(pcolumnName: PAYMENT_EFF_DT columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paymentEffDt modelColumnType: Date modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paymentEffDt property.
	 *  @see #setPaymentEffDt
	 */
	public Date getPaymentEffDt()
	{
		return this.paymentEffDt;
	}	
	
	/**
	 *  Sets a new value to the revertCd property.
	 *	@param value New value for revertCd property.
	 *  @see #getRevertCd
	 */
	public void setRevertCd(String value)
	{
		this.revertCd = value;
	}

	/**
	 *  Returns the current value of the revertCd property.
#renderdoc(pcolumnName: REVERT_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: revertCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the revertCd property.
	 *  @see #setRevertCd
	 */
	public String getRevertCd()
	{
		return this.revertCd;
	}	
	
	/**
	 *  Sets a new value to the paymentAccount property.
	 *	@param value New value for paymentAccount property.
	 *  @see #getPaymentAccount
	 */
	public void setPaymentAccount(String value)
	{
		this.paymentAccount = value;
	}

	/**
	 *  Returns the current value of the paymentAccount property.
#renderdoc(pcolumnName: PAYMENT_ACCOUNT columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paymentAccount modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paymentAccount property.
	 *  @see #setPaymentAccount
	 */
	public String getPaymentAccount()
	{
		return this.paymentAccount;
	}	
	
	/**
	 *  Sets a new value to the duration property.
	 *	@param value New value for duration property.
	 *  @see #getDuration
	 */
	public void setDuration(Integer value)
	{
		this.duration = value;
	}

	/**
	 *  Returns the current value of the duration property.
#renderdoc(pcolumnName: DURATION columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: duration modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the duration property.
	 *  @see #setDuration
	 */
	public Integer getDuration()
	{
		return this.duration;
	}	
	
	/**
	 *  Sets a new value to the insuredLastNm property.
	 *	@param value New value for insuredLastNm property.
	 *  @see #getInsuredLastNm
	 */
	public void setInsuredLastNm(String value)
	{
		this.insuredLastNm = value;
	}

	/**
	 *  Returns the current value of the insuredLastNm property.
#renderdoc(pcolumnName: INSURED_LAST_NM columnType: CHAR precision: 35 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: insuredLastNm modelColumnType: String modelColumnSize: 35 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the insuredLastNm property.
	 *  @see #setInsuredLastNm
	 */
	public String getInsuredLastNm()
	{
		return this.insuredLastNm;
	}	
	
	/**
	 *  Sets a new value to the paymentMode property.
	 *	@param value New value for paymentMode property.
	 *  @see #getPaymentMode
	 */
	public void setPaymentMode(String value)
	{
		this.paymentMode = value;
	}

	/**
	 *  Returns the current value of the paymentMode property.
#renderdoc(pcolumnName: PAYMENT_MODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paymentMode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paymentMode property.
	 *  @see #setPaymentMode
	 */
	public String getPaymentMode()
	{
		return this.paymentMode;
	}	
	
	/**
	 *  Sets a new value to the accountNum property.
	 *	@param value New value for accountNum property.
	 *  @see #getAccountNum
	 */
	public void setAccountNum(String value)
	{
		this.accountNum = value;
	}

	/**
	 *  Returns the current value of the accountNum property.
#renderdoc(pcolumnName: ACCOUNT_NUM columnType: CHAR precision: 11 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: accountNum modelColumnType: String modelColumnSize: 11 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the accountNum property.
	 *  @see #setAccountNum
	 */
	public String getAccountNum()
	{
		return this.accountNum;
	}	
	
	/**
	 *  Sets a new value to the issState property.
	 *	@param value New value for issState property.
	 *  @see #getIssState
	 */
	public void setIssState(String value)
	{
		this.issState = value;
	}

	/**
	 *  Returns the current value of the issState property.
#renderdoc(pcolumnName: ISS_STATE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: issState modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the issState property.
	 *  @see #setIssState
	 */
	public String getIssState()
	{
		return this.issState;
	}	
	
	/**
	 *  Sets a new value to the paidAgentNum property.
	 *	@param value New value for paidAgentNum property.
	 *  @see #getPaidAgentNum
	 */
	public void setPaidAgentNum(String value)
	{
		this.paidAgentNum = value;
	}

	/**
	 *  Returns the current value of the paidAgentNum property.
#renderdoc(pcolumnName: PAID_AGENT_NUM columnType: CHAR precision: 13 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paidAgentNum modelColumnType: String modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paidAgentNum property.
	 *  @see #setPaidAgentNum
	 */
	public String getPaidAgentNum()
	{
		return this.paidAgentNum;
	}	
	
	/**
	 *  Sets a new value to the paySubAgent property.
	 *	@param value New value for paySubAgent property.
	 *  @see #getPaySubAgent
	 */
	public void setPaySubAgent(String value)
	{
		this.paySubAgent = value;
	}

	/**
	 *  Returns the current value of the paySubAgent property.
#renderdoc(pcolumnName: PAY_SUB_AGENT columnType: CHAR precision: 13 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paySubAgent modelColumnType: String modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paySubAgent property.
	 *  @see #setPaySubAgent
	 */
	public String getPaySubAgent()
	{
		return this.paySubAgent;
	}	
	
	/**
	 *  Sets a new value to the paySubLevel property.
	 *	@param value New value for paySubLevel property.
	 *  @see #getPaySubLevel
	 */
	public void setPaySubLevel(Integer value)
	{
		this.paySubLevel = value;
	}

	/**
	 *  Returns the current value of the paySubLevel property.
#renderdoc(pcolumnName: PAY_SUB_LEVEL columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paySubLevel modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paySubLevel property.
	 *  @see #setPaySubLevel
	 */
	public Integer getPaySubLevel()
	{
		return this.paySubLevel;
	}	
	
	/**
	 *  Sets a new value to the dedOccurrence property.
	 *	@param value New value for dedOccurrence property.
	 *  @see #getDedOccurrence
	 */
	public void setDedOccurrence(Integer value)
	{
		this.dedOccurrence = value;
	}

	/**
	 *  Returns the current value of the dedOccurrence property.
#renderdoc(pcolumnName: DED_OCCURRENCE columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: dedOccurrence modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the dedOccurrence property.
	 *  @see #setDedOccurrence
	 */
	public Integer getDedOccurrence()
	{
		return this.dedOccurrence;
	}	
	
	/**
	 *  Sets a new value to the billingClientNum property.
	 *	@param value New value for billingClientNum property.
	 *  @see #getBillingClientNum
	 */
	public void setBillingClientNum(String value)
	{
		this.billingClientNum = value;
	}

	/**
	 *  Returns the current value of the billingClientNum property.
#renderdoc(pcolumnName: BILLING_CLIENT_NUM columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: billingClientNum modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the billingClientNum property.
	 *  @see #setBillingClientNum
	 */
	public String getBillingClientNum()
	{
		return this.billingClientNum;
	}	
	
	/**
	 *  Sets a new value to the referralFeeInd property.
	 *	@param value New value for referralFeeInd property.
	 *  @see #getReferralFeeInd
	 */
	public void setReferralFeeInd(String value)
	{
		this.referralFeeInd = value;
	}

	/**
	 *  Returns the current value of the referralFeeInd property.
#renderdoc(pcolumnName: REFERRAL_FEE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: referralFeeInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the referralFeeInd property.
	 *  @see #setReferralFeeInd
	 */
	public String getReferralFeeInd()
	{
		return this.referralFeeInd;
	}	
	
	/**
	 *  Sets a new value to the expAllowCalcRul property.
	 *	@param value New value for expAllowCalcRul property.
	 *  @see #getExpAllowCalcRul
	 */
	public void setExpAllowCalcRul(String value)
	{
		this.expAllowCalcRul = value;
	}

	/**
	 *  Returns the current value of the expAllowCalcRul property.
#renderdoc(pcolumnName: EXP_ALLOW_CALC_RUL columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: expAllowCalcRul modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the expAllowCalcRul property.
	 *  @see #setExpAllowCalcRul
	 */
	public String getExpAllowCalcRul()
	{
		return this.expAllowCalcRul;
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
#renderdoc(pcolumnName: PREMIUM_CATEGORY columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: premiumCategory modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the premiumCategory property.
	 *  @see #setPremiumCategory
	 */
	public String getPremiumCategory()
	{
		return this.premiumCategory;
	}	
	
	/**
	 *  Sets a new value to the checkDt property.
	 *	@param value New value for checkDt property.
	 *  @see #getCheckDt
	 */
	public void setCheckDt(Date value)
	{
		this.checkDt = value;
	}

	/**
	 *  Returns the current value of the checkDt property.
#renderdoc(pcolumnName: CHECK_DT columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: checkDt modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the checkDt property.
	 *  @see #setCheckDt
	 */
	public Date getCheckDt()
	{
		return this.checkDt;
	}	
	
	/**
	 *  Sets a new value to the checkNum property.
	 *	@param value New value for checkNum property.
	 *  @see #getCheckNum
	 */
	public void setCheckNum(String value)
	{
		this.checkNum = value;
	}

	/**
	 *  Returns the current value of the checkNum property.
#renderdoc(pcolumnName: CHECK_NUM columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: checkNum modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the checkNum property.
	 *  @see #setCheckNum
	 */
	public String getCheckNum()
	{
		return this.checkNum;
	}	
	
	/**
	 *  Sets a new value to the debitCreditCd property.
	 *	@param value New value for debitCreditCd property.
	 *  @see #getDebitCreditCd
	 */
	public void setDebitCreditCd(String value)
	{
		this.debitCreditCd = value;
	}

	/**
	 *  Returns the current value of the debitCreditCd property.
#renderdoc(pcolumnName: DEBIT_CREDIT_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: debitCreditCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the debitCreditCd property.
	 *  @see #setDebitCreditCd
	 */
	public String getDebitCreditCd()
	{
		return this.debitCreditCd;
	}	
	
	/**
	 *  Sets a new value to the acctgGenInd property.
	 *	@param value New value for acctgGenInd property.
	 *  @see #getAcctgGenInd
	 */
	public void setAcctgGenInd(String value)
	{
		this.acctgGenInd = value;
	}

	/**
	 *  Returns the current value of the acctgGenInd property.
#renderdoc(pcolumnName: ACCTG_GEN_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: acctgGenInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the acctgGenInd property.
	 *  @see #setAcctgGenInd
	 */
	public String getAcctgGenInd()
	{
		return this.acctgGenInd;
	}	
	
	/**
	 *  Sets a new value to the lobCd property.
	 *	@param value New value for lobCd property.
	 *  @see #getLobCd
	 */
	public void setLobCd(String value)
	{
		this.lobCd = value;
	}

	/**
	 *  Returns the current value of the lobCd property.
#renderdoc(pcolumnName: LOB_CD columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lobCd modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lobCd property.
	 *  @see #setLobCd
	 */
	public String getLobCd()
	{
		return this.lobCd;
	}	
	
	/**
	 *  Sets a new value to the holdCd property.
	 *	@param value New value for holdCd property.
	 *  @see #getHoldCd
	 */
	public void setHoldCd(String value)
	{
		this.holdCd = value;
	}

	/**
	 *  Returns the current value of the holdCd property.
#renderdoc(pcolumnName: HOLD_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: holdCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the holdCd property.
	 *  @see #setHoldCd
	 */
	public String getHoldCd()
	{
		return this.holdCd;
	}	
	
	/**
	 *  Sets a new value to the commMethod property.
	 *	@param value New value for commMethod property.
	 *  @see #getCommMethod
	 */
	public void setCommMethod(String value)
	{
		this.commMethod = value;
	}

	/**
	 *  Returns the current value of the commMethod property.
#renderdoc(pcolumnName: COMM_METHOD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commMethod modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commMethod property.
	 *  @see #setCommMethod
	 */
	public String getCommMethod()
	{
		return this.commMethod;
	}	
	
	/**
	 *  Sets a new value to the marketGroupCd property.
	 *	@param value New value for marketGroupCd property.
	 *  @see #getMarketGroupCd
	 */
	public void setMarketGroupCd(String value)
	{
		this.marketGroupCd = value;
	}

	/**
	 *  Returns the current value of the marketGroupCd property.
#renderdoc(pcolumnName: MARKET_GROUP_CD columnType: CHAR precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: marketGroupCd modelColumnType: String modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the marketGroupCd property.
	 *  @see #setMarketGroupCd
	 */
	public String getMarketGroupCd()
	{
		return this.marketGroupCd;
	}	
	
	/**
	 *  Sets a new value to the agtPayRecContr property.
	 *	@param value New value for agtPayRecContr property.
	 *  @see #getAgtPayRecContr
	 */
	public void setAgtPayRecContr(String value)
	{
		this.agtPayRecContr = value;
	}

	/**
	 *  Returns the current value of the agtPayRecContr property.
#renderdoc(pcolumnName: AGT_PAY_REC_CONTR columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agtPayRecContr modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agtPayRecContr property.
	 *  @see #setAgtPayRecContr
	 */
	public String getAgtPayRecContr()
	{
		return this.agtPayRecContr;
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
#renderdoc(pcolumnName: TRADE_PTNR_ID_NUM columnType: CHAR precision: 20 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: tradePtnrIdNum modelColumnType: String modelColumnSize: 20 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: CLRNG_HOUSE_NAME columnType: CHAR precision: 30 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: clrngHouseName modelColumnType: String modelColumnSize: 30 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the clrngHouseName property.
	 *  @see #setClrngHouseName
	 */
	public String getClrngHouseName()
	{
		return this.clrngHouseName;
	}	
	
	/**
	 *  Sets a new value to the tradePtnrCtlNum property.
	 *	@param value New value for tradePtnrCtlNum property.
	 *  @see #getTradePtnrCtlNum
	 */
	public void setTradePtnrCtlNum(String value)
	{
		this.tradePtnrCtlNum = value;
	}

	/**
	 *  Returns the current value of the tradePtnrCtlNum property.
#renderdoc(pcolumnName: TRADE_PTNR_CTL_NUM columnType: CHAR precision: 30 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: tradePtnrCtlNum modelColumnType: String modelColumnSize: 30 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the tradePtnrCtlNum property.
	 *  @see #setTradePtnrCtlNum
	 */
	public String getTradePtnrCtlNum()
	{
		return this.tradePtnrCtlNum;
	}	
	
	/**
	 *  Sets a new value to the clrngHousCtlNum property.
	 *	@param value New value for clrngHousCtlNum property.
	 *  @see #getClrngHousCtlNum
	 */
	public void setClrngHousCtlNum(String value)
	{
		this.clrngHousCtlNum = value;
	}

	/**
	 *  Returns the current value of the clrngHousCtlNum property.
#renderdoc(pcolumnName: CLRNG_HOUS_CTL_NUM columnType: CHAR precision: 30 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: clrngHousCtlNum modelColumnType: String modelColumnSize: 30 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the clrngHousCtlNum property.
	 *  @see #setClrngHousCtlNum
	 */
	public String getClrngHousCtlNum()
	{
		return this.clrngHousCtlNum;
	}	
	
	/**
	 *  Sets a new value to the distrCustActNum property.
	 *	@param value New value for distrCustActNum property.
	 *  @see #getDistrCustActNum
	 */
	public void setDistrCustActNum(String value)
	{
		this.distrCustActNum = value;
	}

	/**
	 *  Returns the current value of the distrCustActNum property.
#renderdoc(pcolumnName: DISTR_CUST_ACT_NUM columnType: CHAR precision: 30 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distrCustActNum modelColumnType: String modelColumnSize: 30 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distrCustActNum property.
	 *  @see #setDistrCustActNum
	 */
	public String getDistrCustActNum()
	{
		return this.distrCustActNum;
	}	
	
	/**
	 *  Sets a new value to the distrTrxIdNum property.
	 *	@param value New value for distrTrxIdNum property.
	 *  @see #getDistrTrxIdNum
	 */
	public void setDistrTrxIdNum(String value)
	{
		this.distrTrxIdNum = value;
	}

	/**
	 *  Returns the current value of the distrTrxIdNum property.
#renderdoc(pcolumnName: DISTR_TRX_ID_NUM columnType: CHAR precision: 30 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distrTrxIdNum modelColumnType: String modelColumnSize: 30 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distrTrxIdNum property.
	 *  @see #setDistrTrxIdNum
	 */
	public String getDistrTrxIdNum()
	{
		return this.distrTrxIdNum;
	}	
	
	/**
	 *  Sets a new value to the applCtlNum property.
	 *	@param value New value for applCtlNum property.
	 *  @see #getApplCtlNum
	 */
	public void setApplCtlNum(String value)
	{
		this.applCtlNum = value;
	}

	/**
	 *  Returns the current value of the applCtlNum property.
#renderdoc(pcolumnName: APPL_CTL_NUM columnType: CHAR precision: 20 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: applCtlNum modelColumnType: String modelColumnSize: 20 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the applCtlNum property.
	 *  @see #setApplCtlNum
	 */
	public String getApplCtlNum()
	{
		return this.applCtlNum;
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
#renderdoc(pcolumnName: PLAN_EFF_DATE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planEffDate modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planEffDate property.
	 *  @see #setPlanEffDate
	 */
	public Date getPlanEffDate()
	{
		return this.planEffDate;
	}	
	
	/**
	 *  Sets a new value to the undrAcceptDate property.
	 *	@param value New value for undrAcceptDate property.
	 *  @see #getUndrAcceptDate
	 */
	public void setUndrAcceptDate(Date value)
	{
		this.undrAcceptDate = value;
	}

	/**
	 *  Returns the current value of the undrAcceptDate property.
#renderdoc(pcolumnName: UNDR_ACCEPT_DATE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: undrAcceptDate modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the undrAcceptDate property.
	 *  @see #setUndrAcceptDate
	 */
	public Date getUndrAcceptDate()
	{
		return this.undrAcceptDate;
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
#renderdoc(pcolumnName: PLAN_NAME columnType: CHAR precision: 80 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planName modelColumnType: String modelColumnSize: 80 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planName property.
	 *  @see #setPlanName
	 */
	public String getPlanName()
	{
		return this.planName;
	}	
	
	/**
	 *  Sets a new value to the planStateCode property.
	 *	@param value New value for planStateCode property.
	 *  @see #getPlanStateCode
	 */
	public void setPlanStateCode(String value)
	{
		this.planStateCode = value;
	}

	/**
	 *  Returns the current value of the planStateCode property.
#renderdoc(pcolumnName: PLAN_STATE_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planStateCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planStateCode property.
	 *  @see #setPlanStateCode
	 */
	public String getPlanStateCode()
	{
		return this.planStateCode;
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
#renderdoc(pcolumnName: COMM_OPTION_CODE columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commOptionCode modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commOptionCode property.
	 *  @see #setCommOptionCode
	 */
	public String getCommOptionCode()
	{
		return this.commOptionCode;
	}	
	
	/**
	 *  Sets a new value to the bandedTotPrem property.
	 *	@param value New value for bandedTotPrem property.
	 *  @see #getBandedTotPrem
	 */
	public void setBandedTotPrem(Double value)
	{
		this.bandedTotPrem = value;
	}

	/**
	 *  Returns the current value of the bandedTotPrem property.
#renderdoc(pcolumnName: BANDED_TOT_PREM columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: bandedTotPrem modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the bandedTotPrem property.
	 *  @see #setBandedTotPrem
	 */
	public Double getBandedTotPrem()
	{
		return this.bandedTotPrem;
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
#renderdoc(pcolumnName: ADMN_CLASS_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: admnClassCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the admnClassCode property.
	 *  @see #setAdmnClassCode
	 */
	public String getAdmnClassCode()
	{
		return this.admnClassCode;
	}	
	
	/**
	 *  Sets a new value to the admnPostNumber property.
	 *	@param value New value for admnPostNumber property.
	 *  @see #getAdmnPostNumber
	 */
	public void setAdmnPostNumber(String value)
	{
		this.admnPostNumber = value;
	}

	/**
	 *  Returns the current value of the admnPostNumber property.
#renderdoc(pcolumnName: ADMN_POST_NUMBER columnType: CHAR precision: 12 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: admnPostNumber modelColumnType: String modelColumnSize: 12 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the admnPostNumber property.
	 *  @see #setAdmnPostNumber
	 */
	public String getAdmnPostNumber()
	{
		return this.admnPostNumber;
	}	
	
	/**
	 *  Sets a new value to the regionNumber property.
	 *	@param value New value for regionNumber property.
	 *  @see #getRegionNumber
	 */
	public void setRegionNumber(String value)
	{
		this.regionNumber = value;
	}

	/**
	 *  Returns the current value of the regionNumber property.
#renderdoc(pcolumnName: REGION_NUMBER columnType: CHAR precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: regionNumber modelColumnType: String modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the regionNumber property.
	 *  @see #setRegionNumber
	 */
	public String getRegionNumber()
	{
		return this.regionNumber;
	}	
	
	/**
	 *  Sets a new value to the waccIndicator property.
	 *	@param value New value for waccIndicator property.
	 *  @see #getWaccIndicator
	 */
	public void setWaccIndicator(String value)
	{
		this.waccIndicator = value;
	}

	/**
	 *  Returns the current value of the waccIndicator property.
#renderdoc(pcolumnName: WACC_INDICATOR columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: waccIndicator modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the waccIndicator property.
	 *  @see #setWaccIndicator
	 */
	public String getWaccIndicator()
	{
		return this.waccIndicator;
	}	
	
	/**
	 *  Sets a new value to the contractType property.
	 *	@param value New value for contractType property.
	 *  @see #getContractType
	 */
	public void setContractType(String value)
	{
		this.contractType = value;
	}

	/**
	 *  Returns the current value of the contractType property.
#renderdoc(pcolumnName: CONTRACT_TYPE columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: contractType modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the contractType property.
	 *  @see #setContractType
	 */
	public String getContractType()
	{
		return this.contractType;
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
#renderdoc(pcolumnName: BILLING_INDICATOR columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: billingIndicator modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the billingIndicator property.
	 *  @see #setBillingIndicator
	 */
	public String getBillingIndicator()
	{
		return this.billingIndicator;
	}	
	
	/**
	 *  Sets a new value to the ficaInd property.
	 *	@param value New value for ficaInd property.
	 *  @see #getFicaInd
	 */
	public void setFicaInd(String value)
	{
		this.ficaInd = value;
	}

	/**
	 *  Returns the current value of the ficaInd property.
#renderdoc(pcolumnName: FICA_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: ficaInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the ficaInd property.
	 *  @see #setFicaInd
	 */
	public String getFicaInd()
	{
		return this.ficaInd;
	}	
	
	/**
	 *  Sets a new value to the translNumber property.
	 *	@param value New value for translNumber property.
	 *  @see #getTranslNumber
	 */
	public void setTranslNumber(String value)
	{
		this.translNumber = value;
	}

	/**
	 *  Returns the current value of the translNumber property.
#renderdoc(pcolumnName: TRANSL_NUMBER columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: translNumber modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the translNumber property.
	 *  @see #setTranslNumber
	 */
	public String getTranslNumber()
	{
		return this.translNumber;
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
#renderdoc(pcolumnName: PLAN_ID columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planId modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planId property.
	 *  @see #setPlanId
	 */
	public String getPlanId()
	{
		return this.planId;
	}	
	
	/**
	 *  Sets a new value to the planFirstPremDt property.
	 *	@param value New value for planFirstPremDt property.
	 *  @see #getPlanFirstPremDt
	 */
	public void setPlanFirstPremDt(Date value)
	{
		this.planFirstPremDt = value;
	}

	/**
	 *  Returns the current value of the planFirstPremDt property.
#renderdoc(pcolumnName: PLAN_FIRST_PREM_DT columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planFirstPremDt modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planFirstPremDt property.
	 *  @see #setPlanFirstPremDt
	 */
	public Date getPlanFirstPremDt()
	{
		return this.planFirstPremDt;
	}	
	
	/**
	 *  Sets a new value to the ten35Ind property.
	 *	@param value New value for ten35Ind property.
	 *  @see #getTen35Ind
	 */
	public void setTen35Ind(String value)
	{
		this.ten35Ind = value;
	}

	/**
	 *  Returns the current value of the ten35Ind property.
#renderdoc(pcolumnName: TEN35_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: ten35Ind modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the ten35Ind property.
	 *  @see #setTen35Ind
	 */
	public String getTen35Ind()
	{
		return this.ten35Ind;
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
#renderdoc(pcolumnName: PRODUCT_TYPE columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: productType modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the productType property.
	 *  @see #setProductType
	 */
	public String getProductType()
	{
		return this.productType;
	}	
	
	/**
	 *  Sets a new value to the positionTypeInd property.
	 *	@param value New value for positionTypeInd property.
	 *  @see #getPositionTypeInd
	 */
	public void setPositionTypeInd(String value)
	{
		this.positionTypeInd = value;
	}

	/**
	 *  Returns the current value of the positionTypeInd property.
#renderdoc(pcolumnName: POSITION_TYPE_IND columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: positionTypeInd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the positionTypeInd property.
	 *  @see #setPositionTypeInd
	 */
	public String getPositionTypeInd()
	{
		return this.positionTypeInd;
	}	
	
	/**
	 *  Sets a new value to the distribAgentId property.
	 *	@param value New value for distribAgentId property.
	 *  @see #getDistribAgentId
	 */
	public void setDistribAgentId(String value)
	{
		this.distribAgentId = value;
	}

	/**
	 *  Returns the current value of the distribAgentId property.
#renderdoc(pcolumnName: DISTRIB_AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distribAgentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distribAgentId property.
	 *  @see #setDistribAgentId
	 */
	public String getDistribAgentId()
	{
		return this.distribAgentId;
	}	
	
	/**
	 *  Sets a new value to the distribAcctId property.
	 *	@param value New value for distribAcctId property.
	 *  @see #getDistribAcctId
	 */
	public void setDistribAcctId(String value)
	{
		this.distribAcctId = value;
	}

	/**
	 *  Returns the current value of the distribAcctId property.
#renderdoc(pcolumnName: DISTRIB_ACCT_ID columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distribAcctId modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distribAcctId property.
	 *  @see #setDistribAcctId
	 */
	public String getDistribAcctId()
	{
		return this.distribAcctId;
	}	
	
	/**
	 *  Sets a new value to the postingDte property.
	 *	@param value New value for postingDte property.
	 *  @see #getPostingDte
	 */
	public void setPostingDte(Date value)
	{
		this.postingDte = value;
	}

	/**
	 *  Returns the current value of the postingDte property.
#renderdoc(pcolumnName: POSTING_DTE columnType: DATE precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: postingDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the postingDte property.
	 *  @see #setPostingDte
	 */
	public Date getPostingDte()
	{
		return this.postingDte;
	}	
	
	/**
	 *  Sets a new value to the distribAmt property.
	 *	@param value New value for distribAmt property.
	 *  @see #getDistribAmt
	 */
	public void setDistribAmt(Double value)
	{
		this.distribAmt = value;
	}

	/**
	 *  Returns the current value of the distribAmt property.
#renderdoc(pcolumnName: DISTRIB_AMT columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distribAmt modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distribAmt property.
	 *  @see #setDistribAmt
	 */
	public Double getDistribAmt()
	{
		return this.distribAmt;
	}	
	
	/**
	 *  Sets a new value to the postingAmt property.
	 *	@param value New value for postingAmt property.
	 *  @see #getPostingAmt
	 */
	public void setPostingAmt(Double value)
	{
		this.postingAmt = value;
	}

	/**
	 *  Returns the current value of the postingAmt property.
#renderdoc(pcolumnName: POSTING_AMT columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: postingAmt modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the postingAmt property.
	 *  @see #setPostingAmt
	 */
	public Double getPostingAmt()
	{
		return this.postingAmt;
	}	
	
	/**
	 *  Sets a new value to the postingAmtSign property.
	 *	@param value New value for postingAmtSign property.
	 *  @see #getPostingAmtSign
	 */
	public void setPostingAmtSign(String value)
	{
		this.postingAmtSign = value;
	}

	/**
	 *  Returns the current value of the postingAmtSign property.
#renderdoc(pcolumnName: POSTING_AMT_SIGN columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: postingAmtSign modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the postingAmtSign property.
	 *  @see #setPostingAmtSign
	 */
	public String getPostingAmtSign()
	{
		return this.postingAmtSign;
	}	
	
	/**
	 *  Sets a new value to the distribSplit property.
	 *	@param value New value for distribSplit property.
	 *  @see #getDistribSplit
	 */
	public void setDistribSplit(Integer value)
	{
		this.distribSplit = value;
	}

	/**
	 *  Returns the current value of the distribSplit property.
#renderdoc(pcolumnName: DISTRIB_SPLIT columnType: INTEGER precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distribSplit modelColumnType: Integer modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distribSplit property.
	 *  @see #setDistribSplit
	 */
	public Integer getDistribSplit()
	{
		return this.distribSplit;
	}	
	
	/**
	 *  Sets a new value to the distribRoundInd property.
	 *	@param value New value for distribRoundInd property.
	 *  @see #getDistribRoundInd
	 */
	public void setDistribRoundInd(String value)
	{
		this.distribRoundInd = value;
	}

	/**
	 *  Returns the current value of the distribRoundInd property.
#renderdoc(pcolumnName: DISTRIB_ROUND_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distribRoundInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distribRoundInd property.
	 *  @see #setDistribRoundInd
	 */
	public String getDistribRoundInd()
	{
		return this.distribRoundInd;
	}	
	
	/**
	 *  Sets a new value to the distTableId property.
	 *	@param value New value for distTableId property.
	 *  @see #getDistTableId
	 */
	public void setDistTableId(String value)
	{
		this.distTableId = value;
	}

	/**
	 *  Returns the current value of the distTableId property.
#renderdoc(pcolumnName: DIST_TABLE_ID columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distTableId modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distTableId property.
	 *  @see #setDistTableId
	 */
	public String getDistTableId()
	{
		return this.distTableId;
	}	
	
	/**
	 *  Sets a new value to the debitCreditInd property.
	 *	@param value New value for debitCreditInd property.
	 *  @see #getDebitCreditInd
	 */
	public void setDebitCreditInd(String value)
	{
		this.debitCreditInd = value;
	}

	/**
	 *  Returns the current value of the debitCreditInd property.
#renderdoc(pcolumnName: DEBIT_CREDIT_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: debitCreditInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the debitCreditInd property.
	 *  @see #setDebitCreditInd
	 */
	public String getDebitCreditInd()
	{
		return this.debitCreditInd;
	}	
	
	/**
	 *  Sets a new value to the distMemoCode property.
	 *	@param value New value for distMemoCode property.
	 *  @see #getDistMemoCode
	 */
	public void setDistMemoCode(String value)
	{
		this.distMemoCode = value;
	}

	/**
	 *  Returns the current value of the distMemoCode property.
#renderdoc(pcolumnName: DIST_MEMO_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distMemoCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distMemoCode property.
	 *  @see #setDistMemoCode
	 */
	public String getDistMemoCode()
	{
		return this.distMemoCode;
	}	
	
	/**
	 *  Sets a new value to the sourceSystemCode property.
	 *	@param value New value for sourceSystemCode property.
	 *  @see #getSourceSystemCode
	 */
	public void setSourceSystemCode(String value)
	{
		this.sourceSystemCode = value;
	}

	/**
	 *  Returns the current value of the sourceSystemCode property.
#renderdoc(pcolumnName: SOURCE_SYSTEM_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sourceSystemCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the sourceSystemCode property.
	 *  @see #setSourceSystemCode
	 */
	public String getSourceSystemCode()
	{
		return this.sourceSystemCode;
	}	
	
	/**
	 *  Sets a new value to the distribAccessDte property.
	 *	@param value New value for distribAccessDte property.
	 *  @see #getDistribAccessDte
	 */
	public void setDistribAccessDte(Date value)
	{
		this.distribAccessDte = value;
	}

	/**
	 *  Returns the current value of the distribAccessDte property.
#renderdoc(pcolumnName: DISTRIB_ACCESS_DTE columnType: DATE precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distribAccessDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distribAccessDte property.
	 *  @see #setDistribAccessDte
	 */
	public Date getDistribAccessDte()
	{
		return this.distribAccessDte;
	}	
	
	/**
	 *  Sets a new value to the compElemntOrGrp property.
	 *	@param value New value for compElemntOrGrp property.
	 *  @see #getCompElemntOrGrp
	 */
	public void setCompElemntOrGrp(String value)
	{
		this.compElemntOrGrp = value;
	}

	/**
	 *  Returns the current value of the compElemntOrGrp property.
#renderdoc(pcolumnName: COMP_ELEMNT_OR_GRP columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: compElemntOrGrp modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the compElemntOrGrp property.
	 *  @see #setCompElemntOrGrp
	 */
	public String getCompElemntOrGrp()
	{
		return this.compElemntOrGrp;
	}	
	
	/**
	 *  Sets a new value to the productOrGroup property.
	 *	@param value New value for productOrGroup property.
	 *  @see #getProductOrGroup
	 */
	public void setProductOrGroup(String value)
	{
		this.productOrGroup = value;
	}

	/**
	 *  Returns the current value of the productOrGroup property.
#renderdoc(pcolumnName: PRODUCT_OR_GROUP columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: productOrGroup modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the productOrGroup property.
	 *  @see #setProductOrGroup
	 */
	public String getProductOrGroup()
	{
		return this.productOrGroup;
	}	
	
	/**
	 *  Sets a new value to the postingId property.
	 *	@param value New value for postingId property.
	 *  @see #getPostingId
	 */
	public void setPostingId(Integer value)
	{
		this.postingId = value;
	}

	/**
	 *  Returns the current value of the postingId property.
#renderdoc(pcolumnName: POSTING_ID columnType: INTEGER precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: postingId modelColumnType: Integer modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the postingId property.
	 *  @see #setPostingId
	 */
	public Integer getPostingId()
	{
		return this.postingId;
	}	
	
	/**
	 *  Sets a new value to the detailCompElemnt property.
	 *	@param value New value for detailCompElemnt property.
	 *  @see #getDetailCompElemnt
	 */
	public void setDetailCompElemnt(String value)
	{
		this.detailCompElemnt = value;
	}

	/**
	 *  Returns the current value of the detailCompElemnt property.
#renderdoc(pcolumnName: DETAIL_COMP_ELEMNT columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: detailCompElemnt modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the detailCompElemnt property.
	 *  @see #setDetailCompElemnt
	 */
	public String getDetailCompElemnt()
	{
		return this.detailCompElemnt;
	}	
	
	/**
	 *  Sets a new value to the nonDistAcctId property.
	 *	@param value New value for nonDistAcctId property.
	 *  @see #getNonDistAcctId
	 */
	public void setNonDistAcctId(String value)
	{
		this.nonDistAcctId = value;
	}

	/**
	 *  Returns the current value of the nonDistAcctId property.
#renderdoc(pcolumnName: NON_DIST_ACCT_ID columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: nonDistAcctId modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the nonDistAcctId property.
	 *  @see #setNonDistAcctId
	 */
	public String getNonDistAcctId()
	{
		return this.nonDistAcctId;
	}	
	
	/**
	 *  Sets a new value to the payProcessInd property.
	 *	@param value New value for payProcessInd property.
	 *  @see #getPayProcessInd
	 */
	public void setPayProcessInd(String value)
	{
		this.payProcessInd = value;
	}

	/**
	 *  Returns the current value of the payProcessInd property.
#renderdoc(pcolumnName: PAY_PROCESS_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: payProcessInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the payProcessInd property.
	 *  @see #setPayProcessInd
	 */
	public String getPayProcessInd()
	{
		return this.payProcessInd;
	}	
	
	/**
	 *  Sets a new value to the primaryAcctInd property.
	 *	@param value New value for primaryAcctInd property.
	 *  @see #getPrimaryAcctInd
	 */
	public void setPrimaryAcctInd(String value)
	{
		this.primaryAcctInd = value;
	}

	/**
	 *  Returns the current value of the primaryAcctInd property.
#renderdoc(pcolumnName: PRIMARY_ACCT_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: primaryAcctInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the primaryAcctInd property.
	 *  @see #setPrimaryAcctInd
	 */
	public String getPrimaryAcctInd()
	{
		return this.primaryAcctInd;
	}	
	
	/**
	 *  Sets a new value to the vestingPercent property.
	 *	@param value New value for vestingPercent property.
	 *  @see #getVestingPercent
	 */
	public void setVestingPercent(Double value)
	{
		this.vestingPercent = value;
	}

	/**
	 *  Returns the current value of the vestingPercent property.
#renderdoc(pcolumnName: VESTING_PERCENT columnType: DECIMAL precision: 11 scale: 3 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: vestingPercent modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the vestingPercent property.
	 *  @see #setVestingPercent
	 */
	public Double getVestingPercent()
	{
		return this.vestingPercent;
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
#renderdoc(pcolumnName: NUMBER_OF_LIVES columnType: INTEGER precision: 7 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: numberOfLives modelColumnType: Integer modelColumnSize: 9 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the numberOfLives property.
	 *  @see #setNumberOfLives
	 */
	public Integer getNumberOfLives()
	{
		return this.numberOfLives;
	}	
	
	/**
	 *  Sets a new value to the receiverId property.
	 *	@param value New value for receiverId property.
	 *  @see #getReceiverId
	 */
	public void setReceiverId(String value)
	{
		this.receiverId = value;
	}

	/**
	 *  Returns the current value of the receiverId property.
#renderdoc(pcolumnName: RECEIVER_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: receiverId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the receiverId property.
	 *  @see #setReceiverId
	 */
	public String getReceiverId()
	{
		return this.receiverId;
	}	
	
	/**
	 *  Sets a new value to the statementAgent property.
	 *	@param value New value for statementAgent property.
	 *  @see #getStatementAgent
	 */
	public void setStatementAgent(String value)
	{
		this.statementAgent = value;
	}

	/**
	 *  Returns the current value of the statementAgent property.
#renderdoc(pcolumnName: STATEMENT_AGENT columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: statementAgent modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the statementAgent property.
	 *  @see #setStatementAgent
	 */
	public String getStatementAgent()
	{
		return this.statementAgent;
	}	
	
	/**
	 *  Sets a new value to the payRecordType property.
	 *	@param value New value for payRecordType property.
	 *  @see #getPayRecordType
	 */
	public void setPayRecordType(String value)
	{
		this.payRecordType = value;
	}

	/**
	 *  Returns the current value of the payRecordType property.
#renderdoc(pcolumnName: PAY_RECORD_TYPE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: payRecordType modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the payRecordType property.
	 *  @see #setPayRecordType
	 */
	public String getPayRecordType()
	{
		return this.payRecordType;
	}	
	
	/**
	 *  Sets a new value to the assigneeTaxId property.
	 *	@param value New value for assigneeTaxId property.
	 *  @see #getAssigneeTaxId
	 */
	public void setAssigneeTaxId(String value)
	{
		this.assigneeTaxId = value;
	}

	/**
	 *  Returns the current value of the assigneeTaxId property.
#renderdoc(pcolumnName: ASSIGNEE_TAX_ID columnType: CHAR precision: 16 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: assigneeTaxId modelColumnType: String modelColumnSize: 16 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the assigneeTaxId property.
	 *  @see #setAssigneeTaxId
	 */
	public String getAssigneeTaxId()
	{
		return this.assigneeTaxId;
	}	
	
	/**
	 *  Sets a new value to the decreaseTaxInc property.
	 *	@param value New value for decreaseTaxInc property.
	 *  @see #getDecreaseTaxInc
	 */
	public void setDecreaseTaxInc(String value)
	{
		this.decreaseTaxInc = value;
	}

	/**
	 *  Returns the current value of the decreaseTaxInc property.
#renderdoc(pcolumnName: DECREASE_TAX_INC columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: decreaseTaxInc modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the decreaseTaxInc property.
	 *  @see #setDecreaseTaxInc
	 */
	public String getDecreaseTaxInc()
	{
		return this.decreaseTaxInc;
	}	
	
	/**
	 *  Sets a new value to the earningsDirInd property.
	 *	@param value New value for earningsDirInd property.
	 *  @see #getEarningsDirInd
	 */
	public void setEarningsDirInd(String value)
	{
		this.earningsDirInd = value;
	}

	/**
	 *  Returns the current value of the earningsDirInd property.
#renderdoc(pcolumnName: EARNINGS_DIR_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: earningsDirInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the earningsDirInd property.
	 *  @see #setEarningsDirInd
	 */
	public String getEarningsDirInd()
	{
		return this.earningsDirInd;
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
#renderdoc(pcolumnName: CONTRA_PREMIUM_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: contraPremiumInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: COMM_RTE_VAR_CDE_A columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commRteVarCdeA modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: COMM_RTE_VAR_CDE_B columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commRteVarCdeB modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: COMM_RTE_VAR_CDE_C columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commRteVarCdeC modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commRteVarCdeC property.
	 *  @see #setCommRteVarCdeC
	 */
	public String getCommRteVarCdeC()
	{
		return this.commRteVarCdeC;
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
#renderdoc(pcolumnName: PRODUCT_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: productCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the productCode property.
	 *  @see #setProductCode
	 */
	public String getProductCode()
	{
		return this.productCode;
	}	
	
	/**
	 *  Sets a new value to the updtCheckAmtInd property.
	 *	@param value New value for updtCheckAmtInd property.
	 *  @see #getUpdtCheckAmtInd
	 */
	public void setUpdtCheckAmtInd(String value)
	{
		this.updtCheckAmtInd = value;
	}

	/**
	 *  Returns the current value of the updtCheckAmtInd property.
#renderdoc(pcolumnName: UPDT_CHECK_AMT_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: updtCheckAmtInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the updtCheckAmtInd property.
	 *  @see #setUpdtCheckAmtInd
	 */
	public String getUpdtCheckAmtInd()
	{
		return this.updtCheckAmtInd;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCd: ");
        buf.append(companyCd);
		buf.append("\npaidAgentId: ");
        buf.append(paidAgentId);
		buf.append("\nprocessDtR: ");
        buf.append(processDtR);
		buf.append("\neffDtR: ");
        buf.append(effDtR);
		buf.append("\npolicyNum: ");
        buf.append(policyNum);
		buf.append("\ncoverageSeqNo: ");
        buf.append(coverageSeqNo);
		buf.append("\npaidAgentLevel: ");
        buf.append(paidAgentLevel);
		buf.append("\ntransId: ");
        buf.append(transId);
		buf.append("\ndtProcessed: ");
        buf.append(dtProcessed);
		buf.append("\ntimeProcessed: ");
        buf.append(timeProcessed);
		buf.append("\nwritAgtRoleCd: ");
        buf.append(writAgtRoleCd);
		buf.append("\nwritingAgentId: ");
        buf.append(writingAgentId);
		buf.append("\nwritingAgentPro: ");
        buf.append(writingAgentPro);
		buf.append("\nagentNumEarned: ");
        buf.append(agentNumEarned);
		buf.append("\npayDescription: ");
        buf.append(payDescription);
		buf.append("\noriginalTrxCd: ");
        buf.append(originalTrxCd);
		buf.append("\noriginatorCd: ");
        buf.append(originatorCd);
		buf.append("\nissDtR: ");
        buf.append(issDtR);
		buf.append("\nstatCompanyCd: ");
        buf.append(statCompanyCd);
		buf.append("\ndistributorNum: ");
        buf.append(distributorNum);
		buf.append("\nagencyNum: ");
        buf.append(agencyNum);
		buf.append("\nadvancePlanCd: ");
        buf.append(advancePlanCd);
		buf.append("\nretAmtOffset: ");
        buf.append(retAmtOffset);
		buf.append("\ncommCalcRul: ");
        buf.append(commCalcRul);
		buf.append("\nfileCd: ");
        buf.append(fileCd);
		buf.append("\nreversalCd: ");
        buf.append(reversalCd);
		buf.append("\nagentFileCd: ");
        buf.append(agentFileCd);
		buf.append("\nprodGroupCd: ");
        buf.append(prodGroupCd);
		buf.append("\ncommPctSplitA: ");
        buf.append(commPctSplitA);
		buf.append("\nfundNumber: ");
        buf.append(fundNumber);
		buf.append("\nprodPctSplit: ");
        buf.append(prodPctSplit);
		buf.append("\nmiscRptData1: ");
        buf.append(miscRptData1);
		buf.append("\nmiscRptData2: ");
        buf.append(miscRptData2);
		buf.append("\ncoveragePlanCd: ");
        buf.append(coveragePlanCd);
		buf.append("\npolicyEffDtR: ");
        buf.append(policyEffDtR);
		buf.append("\npremiumDueDtR: ");
        buf.append(premiumDueDtR);
		buf.append("\nppNmpA: ");
        buf.append(ppNmpA);
		buf.append("\npctMonUseCd: ");
        buf.append(pctMonUseCd);
		buf.append("\npremiumAmt: ");
        buf.append(premiumAmt);
		buf.append("\nbasisAmt: ");
        buf.append(basisAmt);
		buf.append("\npaymentSource: ");
        buf.append(paymentSource);
		buf.append("\nbusinessCd: ");
        buf.append(businessCd);
		buf.append("\ncommRateA: ");
        buf.append(commRateA);
		buf.append("\nmemoCd: ");
        buf.append(memoCd);
		buf.append("\nsourceCd: ");
        buf.append(sourceCd);
		buf.append("\nreportToStmnt: ");
        buf.append(reportToStmnt);
		buf.append("\nadjEarningsInd: ");
        buf.append(adjEarningsInd);
		buf.append("\nentryDefCd: ");
        buf.append(entryDefCd);
		buf.append("\namtPaid: ");
        buf.append(amtPaid);
		buf.append("\nadvanceBasis: ");
        buf.append(advanceBasis);
		buf.append("\npaymentFileCd: ");
        buf.append(paymentFileCd);
		buf.append("\npaymentEffDt: ");
        buf.append(paymentEffDt);
		buf.append("\nrevertCd: ");
        buf.append(revertCd);
		buf.append("\npaymentAccount: ");
        buf.append(paymentAccount);
		buf.append("\nduration: ");
        buf.append(duration);
		buf.append("\ninsuredLastNm: ");
        buf.append(insuredLastNm);
		buf.append("\npaymentMode: ");
        buf.append(paymentMode);
		buf.append("\naccountNum: ");
        buf.append(accountNum);
		buf.append("\nissState: ");
        buf.append(issState);
		buf.append("\npaidAgentNum: ");
        buf.append(paidAgentNum);
		buf.append("\npaySubAgent: ");
        buf.append(paySubAgent);
		buf.append("\npaySubLevel: ");
        buf.append(paySubLevel);
		buf.append("\ndedOccurrence: ");
        buf.append(dedOccurrence);
		buf.append("\nbillingClientNum: ");
        buf.append(billingClientNum);
		buf.append("\nreferralFeeInd: ");
        buf.append(referralFeeInd);
		buf.append("\nexpAllowCalcRul: ");
        buf.append(expAllowCalcRul);
		buf.append("\npremiumCategory: ");
        buf.append(premiumCategory);
		buf.append("\ncheckDt: ");
        buf.append(checkDt);
		buf.append("\ncheckNum: ");
        buf.append(checkNum);
		buf.append("\ndebitCreditCd: ");
        buf.append(debitCreditCd);
		buf.append("\nacctgGenInd: ");
        buf.append(acctgGenInd);
		buf.append("\nlobCd: ");
        buf.append(lobCd);
		buf.append("\nholdCd: ");
        buf.append(holdCd);
		buf.append("\ncommMethod: ");
        buf.append(commMethod);
		buf.append("\nmarketGroupCd: ");
        buf.append(marketGroupCd);
		buf.append("\nagtPayRecContr: ");
        buf.append(agtPayRecContr);
		buf.append("\ntradePtnrIdNum: ");
        buf.append(tradePtnrIdNum);
		buf.append("\nclrngHouseName: ");
        buf.append(clrngHouseName);
		buf.append("\ntradePtnrCtlNum: ");
        buf.append(tradePtnrCtlNum);
		buf.append("\nclrngHousCtlNum: ");
        buf.append(clrngHousCtlNum);
		buf.append("\ndistrCustActNum: ");
        buf.append(distrCustActNum);
		buf.append("\ndistrTrxIdNum: ");
        buf.append(distrTrxIdNum);
		buf.append("\napplCtlNum: ");
        buf.append(applCtlNum);
		buf.append("\nplanEffDate: ");
        buf.append(planEffDate);
		buf.append("\nundrAcceptDate: ");
        buf.append(undrAcceptDate);
		buf.append("\nplanName: ");
        buf.append(planName);
		buf.append("\nplanStateCode: ");
        buf.append(planStateCode);
		buf.append("\ncommOptionCode: ");
        buf.append(commOptionCode);
		buf.append("\nbandedTotPrem: ");
        buf.append(bandedTotPrem);
		buf.append("\nadmnClassCode: ");
        buf.append(admnClassCode);
		buf.append("\nadmnPostNumber: ");
        buf.append(admnPostNumber);
		buf.append("\nregionNumber: ");
        buf.append(regionNumber);
		buf.append("\nwaccIndicator: ");
        buf.append(waccIndicator);
		buf.append("\ncontractType: ");
        buf.append(contractType);
		buf.append("\nbillingIndicator: ");
        buf.append(billingIndicator);
		buf.append("\nficaInd: ");
        buf.append(ficaInd);
		buf.append("\ntranslNumber: ");
        buf.append(translNumber);
		buf.append("\nplanId: ");
        buf.append(planId);
		buf.append("\nplanFirstPremDt: ");
        buf.append(planFirstPremDt);
		buf.append("\nten35Ind: ");
        buf.append(ten35Ind);
		buf.append("\nproductType: ");
        buf.append(productType);
		buf.append("\npositionTypeInd: ");
        buf.append(positionTypeInd);
		buf.append("\ndistribAgentId: ");
        buf.append(distribAgentId);
		buf.append("\ndistribAcctId: ");
        buf.append(distribAcctId);
		buf.append("\npostingDte: ");
        buf.append(postingDte);
		buf.append("\ndistribAmt: ");
        buf.append(distribAmt);
		buf.append("\npostingAmt: ");
        buf.append(postingAmt);
		buf.append("\npostingAmtSign: ");
        buf.append(postingAmtSign);
		buf.append("\ndistribSplit: ");
        buf.append(distribSplit);
		buf.append("\ndistribRoundInd: ");
        buf.append(distribRoundInd);
		buf.append("\ndistTableId: ");
        buf.append(distTableId);
		buf.append("\ndebitCreditInd: ");
        buf.append(debitCreditInd);
		buf.append("\ndistMemoCode: ");
        buf.append(distMemoCode);
		buf.append("\nsourceSystemCode: ");
        buf.append(sourceSystemCode);
		buf.append("\ndistribAccessDte: ");
        buf.append(distribAccessDte);
		buf.append("\ncompElemntOrGrp: ");
        buf.append(compElemntOrGrp);
		buf.append("\nproductOrGroup: ");
        buf.append(productOrGroup);
		buf.append("\npostingId: ");
        buf.append(postingId);
		buf.append("\ndetailCompElemnt: ");
        buf.append(detailCompElemnt);
		buf.append("\nnonDistAcctId: ");
        buf.append(nonDistAcctId);
		buf.append("\npayProcessInd: ");
        buf.append(payProcessInd);
		buf.append("\nprimaryAcctInd: ");
        buf.append(primaryAcctInd);
		buf.append("\nvestingPercent: ");
        buf.append(vestingPercent);
		buf.append("\nnumberOfLives: ");
        buf.append(numberOfLives);
		buf.append("\nreceiverId: ");
        buf.append(receiverId);
		buf.append("\nstatementAgent: ");
        buf.append(statementAgent);
		buf.append("\npayRecordType: ");
        buf.append(payRecordType);
		buf.append("\nassigneeTaxId: ");
        buf.append(assigneeTaxId);
		buf.append("\ndecreaseTaxInc: ");
        buf.append(decreaseTaxInc);
		buf.append("\nearningsDirInd: ");
        buf.append(earningsDirInd);
		buf.append("\ncontraPremiumInd: ");
        buf.append(contraPremiumInd);
		buf.append("\ncommRteVarCdeA: ");
        buf.append(commRteVarCdeA);
		buf.append("\ncommRteVarCdeB: ");
        buf.append(commRteVarCdeB);
		buf.append("\ncommRteVarCdeC: ");
        buf.append(commRteVarCdeC);
		buf.append("\nproductCode: ");
        buf.append(productCode);
		buf.append("\nupdtCheckAmtInd: ");
        buf.append(updtCheckAmtInd);
        return buf.toString();
    }	
}
