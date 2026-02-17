package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the DTRX table.
**/
public class DtrxModelImpl 
	extends BaseBusinessObject
	implements DtrxModel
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
	   Creates a new DtrxModelImpl object.
	**/
	public DtrxModelImpl()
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
	   Creates a new DtrxModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public DtrxModelImpl(DtrxModel model)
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
#renderdoc(pcolumnName: AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: AGENT_PROFILE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agentProfile modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: TRX_CD columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: trxCd modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: GROUP_PROCESS_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: groupProcessInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: OPER_ID columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: operId modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: TERM_ID columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: termId modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: ONLINE_DEL_REV_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: onlineDelRevInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: SORT_CLASS_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sortClassCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: SORT_SEQ columnType: INTEGER precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sortSeq modelColumnType: Integer modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: SORT_DT_R columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sortDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: SYS_SOURCE_CD columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sysSourceCd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: REV_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: revCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: REV_DT_R columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: revDtR modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: REV_FILE_CD columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: revFileCd modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: SOURCE_OF_TRX_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sourceOfTrxCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: TRX_AMT columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: trxAmt modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: ADMIN_SEQ_NO columnType: LONG precision: 11 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: adminSeqNo modelColumnType: Long modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: COV_SEQ_NO columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: covSeqNo modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: EXPLODE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: explodeInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: PROD_CD_PREFIX columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: prodCdPrefix modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: PROD_CD_SUFFIX columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: prodCdSuffix modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: CLIENT_CONTROL_NUM columnType: CHAR precision: 18 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: clientControlNum modelColumnType: String modelColumnSize: 18 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: CLIENT_ID_NUM columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: clientIdNum modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: ERR_AREA columnType: CHAR precision: 40 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: errArea modelColumnType: String modelColumnSize: 40 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: TRANSACT_INFO columnType: VARCHAR precision: 4100 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: transactInfo modelColumnType: String modelColumnSize: 4100 sortIndex: -1 inputOutputType: 0)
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
