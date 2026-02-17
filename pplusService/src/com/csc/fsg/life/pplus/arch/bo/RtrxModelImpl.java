package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the RTRX table.
**/
public class RtrxModelImpl 
	extends BaseBusinessObject
	implements RtrxModel
{

	private String companyCd;
	private String policyNum;
	private String agentId;
	private String agentProfile;
	private String trxCd;
	private Date effDtR;
	private Integer dtProcessed;
	private Integer timeProcessed;
	private String groupProcessInd;
	private String operId;
	private String termId;
	private String originatorCd;
	private String onlineDelRevInd;
	private String sortClassCd;
	private Integer sortSeq;
	private Date sortDtR;
	private Integer fileCd;
	private Date processDtR;
	private String sysSourceCd;
	private String revCd;
	private Date revDtR;
	private Integer revFileCd;
	private String sourceOfTrxCd;
	private Double trxAmt;
	private Long adminSeqNo;
	private String covSeqNo;
	private String explodeInd;
	private String prodCdPrefix;
	private String prodCdSuffix;
	private String clientControlNum;
	private String clientIdNum;
	private String admnPostNumber;
	private String errArea;
	private String fundNumber;
	private String tradePtnrIdNum;
	private String clrngHouseName;
	private String tradePtnrCtlNum;
	private String clrngHousCtlNum;
	private String distrCustActNum;
	private String distrTrxIdNum;
	private String applCtlNum;
	private String transactInfo;

	/**
	   Creates a new RtrxModelImpl object.
	**/
	public RtrxModelImpl()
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
	   Creates a new RtrxModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public RtrxModelImpl(RtrxModel model)
	{
		companyCd = model.getCompanyCd();
		policyNum = model.getPolicyNum();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		trxCd = model.getTrxCd();
		effDtR = model.getEffDtR();
		dtProcessed = model.getDtProcessed();
		timeProcessed = model.getTimeProcessed();
		groupProcessInd = model.getGroupProcessInd();
		operId = model.getOperId();
		termId = model.getTermId();
		originatorCd = model.getOriginatorCd();
		onlineDelRevInd = model.getOnlineDelRevInd();
		sortClassCd = model.getSortClassCd();
		sortSeq = model.getSortSeq();
		sortDtR = model.getSortDtR();
		fileCd = model.getFileCd();
		processDtR = model.getProcessDtR();
		sysSourceCd = model.getSysSourceCd();
		revCd = model.getRevCd();
		revDtR = model.getRevDtR();
		revFileCd = model.getRevFileCd();
		sourceOfTrxCd = model.getSourceOfTrxCd();
		trxAmt = model.getTrxAmt();
		adminSeqNo = model.getAdminSeqNo();
		covSeqNo = model.getCovSeqNo();
		explodeInd = model.getExplodeInd();
		prodCdPrefix = model.getProdCdPrefix();
		prodCdSuffix = model.getProdCdSuffix();
		clientControlNum = model.getClientControlNum();
		clientIdNum = model.getClientIdNum();
		admnPostNumber = model.getAdmnPostNumber();
		errArea = model.getErrArea();
		fundNumber = model.getFundNumber();
		tradePtnrIdNum = model.getTradePtnrIdNum();
		clrngHouseName = model.getClrngHouseName();
		tradePtnrCtlNum = model.getTradePtnrCtlNum();
		clrngHousCtlNum = model.getClrngHousCtlNum();
		distrCustActNum = model.getDistrCustActNum();
		distrTrxIdNum = model.getDistrTrxIdNum();
		applCtlNum = model.getApplCtlNum();
		transactInfo = model.getTransactInfo();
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
     *
     *  @@MetaData (size=3)
     *
	 *	@return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	public String getCompanyCd()
	{
		return this.companyCd;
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
     *
     *  @@MetaData (size=15)
     *
	 *	@return The value of the policyNum property.
	 *  @see #setPolicyNum
	 */
	public String getPolicyNum()
	{
		return this.policyNum;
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
     *
     *  @@MetaData (size=10)
     *
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the agentProfile property.
	 *	@param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		this.agentProfile = value;
	}

	/**
	 *  Returns the current value of the agentProfile property.
     *
     *  @@MetaData (size=3)
     *
	 *	@return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}	
	
	/**
	 *  Sets a new value to the trxCd property.
	 *	@param value New value for trxCd property.
	 *  @see #getTrxCd
	 */
	public void setTrxCd(String value)
	{
		this.trxCd = value;
	}

	/**
	 *  Returns the current value of the trxCd property.
     *
     *  @@MetaData (size=4)
     *
	 *	@return The value of the trxCd property.
	 *  @see #setTrxCd
	 */
	public String getTrxCd()
	{
		return this.trxCd;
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
	 *	@return The value of the effDtR property.
	 *  @see #setEffDtR
	 */
	public Date getEffDtR()
	{
		return this.effDtR;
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
     *
     *  @@MetaData (size=9)
     *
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
     *
     *  @@MetaData (size=9)
     *
	 *	@return The value of the timeProcessed property.
	 *  @see #setTimeProcessed
	 */
	public Integer getTimeProcessed()
	{
		return this.timeProcessed;
	}	
	
	/**
	 *  Sets a new value to the groupProcessInd property.
	 *	@param value New value for groupProcessInd property.
	 *  @see #getGroupProcessInd
	 */
	public void setGroupProcessInd(String value)
	{
		this.groupProcessInd = value;
	}

	/**
	 *  Returns the current value of the groupProcessInd property.
     *
     *  @@MetaData (size=1)
     *
	 *	@return The value of the groupProcessInd property.
	 *  @see #setGroupProcessInd
	 */
	public String getGroupProcessInd()
	{
		return this.groupProcessInd;
	}	
	
	/**
	 *  Sets a new value to the operId property.
	 *	@param value New value for operId property.
	 *  @see #getOperId
	 */
	public void setOperId(String value)
	{
		this.operId = value;
	}

	/**
	 *  Returns the current value of the operId property.
     *
     *  @@MetaData (size=4)
     *
	 *	@return The value of the operId property.
	 *  @see #setOperId
	 */
	public String getOperId()
	{
		return this.operId;
	}	
	
	/**
	 *  Sets a new value to the termId property.
	 *	@param value New value for termId property.
	 *  @see #getTermId
	 */
	public void setTermId(String value)
	{
		this.termId = value;
	}

	/**
	 *  Returns the current value of the termId property.
     *
     *  @@MetaData (size=4)
     *
	 *	@return The value of the termId property.
	 *  @see #setTermId
	 */
	public String getTermId()
	{
		return this.termId;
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
     *
     *  @@MetaData (size=8)
     *
	 *	@return The value of the originatorCd property.
	 *  @see #setOriginatorCd
	 */
	public String getOriginatorCd()
	{
		return this.originatorCd;
	}	
	
	/**
	 *  Sets a new value to the onlineDelRevInd property.
	 *	@param value New value for onlineDelRevInd property.
	 *  @see #getOnlineDelRevInd
	 */
	public void setOnlineDelRevInd(String value)
	{
		this.onlineDelRevInd = value;
	}

	/**
	 *  Returns the current value of the onlineDelRevInd property.
     *
     *  @@MetaData (size=1)
     *
	 *	@return The value of the onlineDelRevInd property.
	 *  @see #setOnlineDelRevInd
	 */
	public String getOnlineDelRevInd()
	{
		return this.onlineDelRevInd;
	}	
	
	/**
	 *  Sets a new value to the sortClassCd property.
	 *	@param value New value for sortClassCd property.
	 *  @see #getSortClassCd
	 */
	public void setSortClassCd(String value)
	{
		this.sortClassCd = value;
	}

	/**
	 *  Returns the current value of the sortClassCd property.
     *
     *  @@MetaData (size=1)
     *
	 *	@return The value of the sortClassCd property.
	 *  @see #setSortClassCd
	 */
	public String getSortClassCd()
	{
		return this.sortClassCd;
	}	
	
	/**
	 *  Sets a new value to the sortSeq property.
	 *	@param value New value for sortSeq property.
	 *  @see #getSortSeq
	 */
	public void setSortSeq(Integer value)
	{
		this.sortSeq = value;
	}

	/**
	 *  Returns the current value of the sortSeq property.
     *
     *  @@MetaData (size=5)
     *
	 *	@return The value of the sortSeq property.
	 *  @see #setSortSeq
	 */
	public Integer getSortSeq()
	{
		return this.sortSeq;
	}	
	
	/**
	 *  Sets a new value to the sortDtR property.
	 *	@param value New value for sortDtR property.
	 *  @see #getSortDtR
	 */
	public void setSortDtR(Date value)
	{
		this.sortDtR = value;
	}

	/**
	 *  Returns the current value of the sortDtR property.
	 *	@return The value of the sortDtR property.
	 *  @see #setSortDtR
	 */
	public Date getSortDtR()
	{
		return this.sortDtR;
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
     *
     *  @@MetaData (size=7)
     *
	 *	@return The value of the fileCd property.
	 *  @see #setFileCd
	 */
	public Integer getFileCd()
	{
		return this.fileCd;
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
	 *	@return The value of the processDtR property.
	 *  @see #setProcessDtR
	 */
	public Date getProcessDtR()
	{
		return this.processDtR;
	}	
	
	/**
	 *  Sets a new value to the sysSourceCd property.
	 *	@param value New value for sysSourceCd property.
	 *  @see #getSysSourceCd
	 */
	public void setSysSourceCd(String value)
	{
		this.sysSourceCd = value;
	}

	/**
	 *  Returns the current value of the sysSourceCd property.
     *
     *  @@MetaData (size=2)
     *
	 *	@return The value of the sysSourceCd property.
	 *  @see #setSysSourceCd
	 */
	public String getSysSourceCd()
	{
		return this.sysSourceCd;
	}	
	
	/**
	 *  Sets a new value to the revCd property.
	 *	@param value New value for revCd property.
	 *  @see #getRevCd
	 */
	public void setRevCd(String value)
	{
		this.revCd = value;
	}

	/**
	 *  Returns the current value of the revCd property.
     *
     *  @@MetaData (size=1)
     *
	 *	@return The value of the revCd property.
	 *  @see #setRevCd
	 */
	public String getRevCd()
	{
		return this.revCd;
	}	
	
	/**
	 *  Sets a new value to the revDtR property.
	 *	@param value New value for revDtR property.
	 *  @see #getRevDtR
	 */
	public void setRevDtR(Date value)
	{
		this.revDtR = value;
	}

	/**
	 *  Returns the current value of the revDtR property.
	 *	@return The value of the revDtR property.
	 *  @see #setRevDtR
	 */
	public Date getRevDtR()
	{
		return this.revDtR;
	}	
	
	/**
	 *  Sets a new value to the revFileCd property.
	 *	@param value New value for revFileCd property.
	 *  @see #getRevFileCd
	 */
	public void setRevFileCd(Integer value)
	{
		this.revFileCd = value;
	}

	/**
	 *  Returns the current value of the revFileCd property.
     *
     *  @@MetaData (size=7)
     *
	 *	@return The value of the revFileCd property.
	 *  @see #setRevFileCd
	 */
	public Integer getRevFileCd()
	{
		return this.revFileCd;
	}	
	
	/**
	 *  Sets a new value to the sourceOfTrxCd property.
	 *	@param value New value for sourceOfTrxCd property.
	 *  @see #getSourceOfTrxCd
	 */
	public void setSourceOfTrxCd(String value)
	{
		this.sourceOfTrxCd = value;
	}

	/**
	 *  Returns the current value of the sourceOfTrxCd property.
     *
     *  @@MetaData (size=1)
     *
	 *	@return The value of the sourceOfTrxCd property.
	 *  @see #setSourceOfTrxCd
	 */
	public String getSourceOfTrxCd()
	{
		return this.sourceOfTrxCd;
	}	
	
	/**
	 *  Sets a new value to the trxAmt property.
	 *	@param value New value for trxAmt property.
	 *  @see #getTrxAmt
	 */
	public void setTrxAmt(Double value)
	{
		this.trxAmt = value;
	}

	/**
	 *  Returns the current value of the trxAmt property.
     *
     *  @@MetaData (size=13, scale=2)
     *
	 *	@return The value of the trxAmt property.
	 *  @see #setTrxAmt
	 */
	public Double getTrxAmt()
	{
		return this.trxAmt;
	}	
	
	/**
	 *  Sets a new value to the adminSeqNo property.
	 *	@param value New value for adminSeqNo property.
	 *  @see #getAdminSeqNo
	 */
	public void setAdminSeqNo(Long value)
	{
		this.adminSeqNo = value;
	}

	/**
	 *  Returns the current value of the adminSeqNo property.
     *
     *  @@MetaData (size=13)
     *
	 *	@return The value of the adminSeqNo property.
	 *  @see #setAdminSeqNo
	 */
	public Long getAdminSeqNo()
	{
		return this.adminSeqNo;
	}	
	
	/**
	 *  Sets a new value to the covSeqNo property.
	 *	@param value New value for covSeqNo property.
	 *  @see #getCovSeqNo
	 */
	public void setCovSeqNo(String value)
	{
		this.covSeqNo = value;
	}

	/**
	 *  Returns the current value of the covSeqNo property.
     *
     *  @@MetaData (size=2)
     *
	 *	@return The value of the covSeqNo property.
	 *  @see #setCovSeqNo
	 */
	public String getCovSeqNo()
	{
		return this.covSeqNo;
	}	
	
	/**
	 *  Sets a new value to the explodeInd property.
	 *	@param value New value for explodeInd property.
	 *  @see #getExplodeInd
	 */
	public void setExplodeInd(String value)
	{
		this.explodeInd = value;
	}

	/**
	 *  Returns the current value of the explodeInd property.
     *
     *  @@MetaData (size=1)
     *
	 *	@return The value of the explodeInd property.
	 *  @see #setExplodeInd
	 */
	public String getExplodeInd()
	{
		return this.explodeInd;
	}	
	
	/**
	 *  Sets a new value to the prodCdPrefix property.
	 *	@param value New value for prodCdPrefix property.
	 *  @see #getProdCdPrefix
	 */
	public void setProdCdPrefix(String value)
	{
		this.prodCdPrefix = value;
	}

	/**
	 *  Returns the current value of the prodCdPrefix property.
     *
     *  @@MetaData (size=1)
     *
	 *	@return The value of the prodCdPrefix property.
	 *  @see #setProdCdPrefix
	 */
	public String getProdCdPrefix()
	{
		return this.prodCdPrefix;
	}	
	
	/**
	 *  Sets a new value to the prodCdSuffix property.
	 *	@param value New value for prodCdSuffix property.
	 *  @see #getProdCdSuffix
	 */
	public void setProdCdSuffix(String value)
	{
		this.prodCdSuffix = value;
	}

	/**
	 *  Returns the current value of the prodCdSuffix property.
     *
     *  @@MetaData (size=1)
     *
	 *	@return The value of the prodCdSuffix property.
	 *  @see #setProdCdSuffix
	 */
	public String getProdCdSuffix()
	{
		return this.prodCdSuffix;
	}	
	
	/**
	 *  Sets a new value to the clientControlNum property.
	 *	@param value New value for clientControlNum property.
	 *  @see #getClientControlNum
	 */
	public void setClientControlNum(String value)
	{
		this.clientControlNum = value;
	}

	/**
	 *  Returns the current value of the clientControlNum property.
     *
     *  @@MetaData (size=18)
     *
	 *	@return The value of the clientControlNum property.
	 *  @see #setClientControlNum
	 */
	public String getClientControlNum()
	{
		return this.clientControlNum;
	}	
	
	/**
	 *  Sets a new value to the clientIdNum property.
	 *	@param value New value for clientIdNum property.
	 *  @see #getClientIdNum
	 */
	public void setClientIdNum(String value)
	{
		this.clientIdNum = value;
	}

	/**
	 *  Returns the current value of the clientIdNum property.
     *
     *  @@MetaData (size=15)
     *
	 *	@return The value of the clientIdNum property.
	 *  @see #setClientIdNum
	 */
	public String getClientIdNum()
	{
		return this.clientIdNum;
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
     *
     *  @@MetaData (size=12)
     *
	 *	@return The value of the admnPostNumber property.
	 *  @see #setAdmnPostNumber
	 */
	public String getAdmnPostNumber()
	{
		return this.admnPostNumber;
	}	
	
	/**
	 *  Sets a new value to the errArea property.
	 *	@param value New value for errArea property.
	 *  @see #getErrArea
	 */
	public void setErrArea(String value)
	{
		this.errArea = value;
	}

	/**
	 *  Returns the current value of the errArea property.
     *
     *  @@MetaData (size=40)
     *
	 *	@return The value of the errArea property.
	 *  @see #setErrArea
	 */
	public String getErrArea()
	{
		return this.errArea;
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
     *
     *  @@MetaData (size=3)
     *
	 *	@return The value of the fundNumber property.
	 *  @see #setFundNumber
	 */
	public String getFundNumber()
	{
		return this.fundNumber;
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
     *
     *  @@MetaData (size=20)
     *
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
     *
     *  @@MetaData (size=30)
     *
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
     *
     *  @@MetaData (size=30)
     *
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
     *
     *  @@MetaData (size=30)
     *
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
     *
     *  @@MetaData (size=30)
     *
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
     *
     *  @@MetaData (size=30)
     *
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
     *
     *  @@MetaData (size=20)
     *
	 *	@return The value of the applCtlNum property.
	 *  @see #setApplCtlNum
	 */
	public String getApplCtlNum()
	{
		return this.applCtlNum;
	}	
	
	/**
	 *  Sets a new value to the transactInfo property.
	 *	@param value New value for transactInfo property.
	 *  @see #getTransactInfo
	 */
	public void setTransactInfo(String value)
	{
		this.transactInfo = value;
	}

	/**
	 *  Returns the current value of the transactInfo property.
     *
     *  @@MetaData (size=4100)
     *
	 *	@return The value of the transactInfo property.
	 *  @see #setTransactInfo
	 */
	public String getTransactInfo()
	{
		return this.transactInfo;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCd: ");
        buf.append(companyCd);
		buf.append("\npolicyNum: ");
        buf.append(policyNum);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\ntrxCd: ");
        buf.append(trxCd);
		buf.append("\neffDtR: ");
        buf.append(effDtR);
		buf.append("\ndtProcessed: ");
        buf.append(dtProcessed);
		buf.append("\ntimeProcessed: ");
        buf.append(timeProcessed);
		buf.append("\ngroupProcessInd: ");
        buf.append(groupProcessInd);
		buf.append("\noperId: ");
        buf.append(operId);
		buf.append("\ntermId: ");
        buf.append(termId);
		buf.append("\noriginatorCd: ");
        buf.append(originatorCd);
		buf.append("\nonlineDelRevInd: ");
        buf.append(onlineDelRevInd);
		buf.append("\nsortClassCd: ");
        buf.append(sortClassCd);
		buf.append("\nsortSeq: ");
        buf.append(sortSeq);
		buf.append("\nsortDtR: ");
        buf.append(sortDtR);
		buf.append("\nfileCd: ");
        buf.append(fileCd);
		buf.append("\nprocessDtR: ");
        buf.append(processDtR);
		buf.append("\nsysSourceCd: ");
        buf.append(sysSourceCd);
		buf.append("\nrevCd: ");
        buf.append(revCd);
		buf.append("\nrevDtR: ");
        buf.append(revDtR);
		buf.append("\nrevFileCd: ");
        buf.append(revFileCd);
		buf.append("\nsourceOfTrxCd: ");
        buf.append(sourceOfTrxCd);
		buf.append("\ntrxAmt: ");
        buf.append(trxAmt);
		buf.append("\nadminSeqNo: ");
        buf.append(adminSeqNo);
		buf.append("\ncovSeqNo: ");
        buf.append(covSeqNo);
		buf.append("\nexplodeInd: ");
        buf.append(explodeInd);
		buf.append("\nprodCdPrefix: ");
        buf.append(prodCdPrefix);
		buf.append("\nprodCdSuffix: ");
        buf.append(prodCdSuffix);
		buf.append("\nclientControlNum: ");
        buf.append(clientControlNum);
		buf.append("\nclientIdNum: ");
        buf.append(clientIdNum);
		buf.append("\nadmnPostNumber: ");
        buf.append(admnPostNumber);
		buf.append("\nerrArea: ");
        buf.append(errArea);
		buf.append("\nfundNumber: ");
        buf.append(fundNumber);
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
		buf.append("\ntransactInfo: ");
        buf.append(transactInfo);
        return buf.toString();
    }
}
