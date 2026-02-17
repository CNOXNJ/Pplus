package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the POLHIST table.
**/
public class PolhistModelImpl 
	extends BaseBusinessObject
	implements PolhistModel
{

	private String companyCode;
	private String policyNumber;
	private Integer fileCode;
	private String agentId;
	private String agentProfile;
	private String trxCode;
	private Date effectiveDate;
	private Integer dateProcessed;
	private Integer timeProcessed;
	private String groupProcessIndicator;
	private String operId;
	private String termId;
	private String originatorCode;
	private String onlineDeletedRevisedInd;
	private String sortClassCode;
	private Integer sortSequence;
	private Date sortDate;
	private Date processDate;
	private String systemSourceCode;
	private String reversalCode;
	private Date reversalDate;
	private Integer reversalFileCode;
	private String sourceOfTrxCode;
	private Double trxAmount;
	private Long adminSequenceNo;
	private String coverageSequenceNo;
	private String explodeIndicator;
	private String productCode;
	private String clientControlNumber;
	private String clientIdNumber;
	private String admnPostNumber;
	private Date origEffectiveDate;
	private String recordType;
	private String actionInd;
	private Date historyProcessDate;
	private String errorArea;
	private Integer fundNumber;
	private String tradePartnerIdNum;
	private String clearinghouseName;
	private String tradePartnerCtlNum;
	private String clearinghouseCtlNum;
	private String distribCustAcctNum;
	private String distribTrxIdNum;
	private String applicationCtlNum;

	/**
	   Creates a new PolhistModelImpl object.
	**/
	public PolhistModelImpl()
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
	   Creates a new PolhistModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PolhistModelImpl(PolhistModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		fileCode = model.getFileCode();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		trxCode = model.getTrxCode();
		effectiveDate = model.getEffectiveDate();
		dateProcessed = model.getDateProcessed();
		timeProcessed = model.getTimeProcessed();
		groupProcessIndicator = model.getGroupProcessIndicator();
		operId = model.getOperId();
		termId = model.getTermId();
		originatorCode = model.getOriginatorCode();
		onlineDeletedRevisedInd = model.getOnlineDeletedRevisedInd();
		sortClassCode = model.getSortClassCode();
		sortSequence = model.getSortSequence();
		sortDate = model.getSortDate();
		processDate = model.getProcessDate();
		systemSourceCode = model.getSystemSourceCode();
		reversalCode = model.getReversalCode();
		reversalDate = model.getReversalDate();
		reversalFileCode = model.getReversalFileCode();
		sourceOfTrxCode = model.getSourceOfTrxCode();
		trxAmount = model.getTrxAmount();
		adminSequenceNo = model.getAdminSequenceNo();
		coverageSequenceNo = model.getCoverageSequenceNo();
		explodeIndicator = model.getExplodeIndicator();
		productCode = model.getProductCode();
		clientControlNumber = model.getClientControlNumber();
		clientIdNumber = model.getClientIdNumber();
		admnPostNumber = model.getAdmnPostNumber();
		origEffectiveDate = model.getOrigEffectiveDate();
		recordType = model.getRecordType();
		actionInd = model.getActionInd();
		historyProcessDate = model.getHistoryProcessDate();
		errorArea = model.getErrorArea();
		fundNumber = model.getFundNumber();
		tradePartnerIdNum = model.getTradePartnerIdNum();
		clearinghouseName = model.getClearinghouseName();
		tradePartnerCtlNum = model.getTradePartnerCtlNum();
		clearinghouseCtlNum = model.getClearinghouseCtlNum();
		distribCustAcctNum = model.getDistribCustAcctNum();
		distribTrxIdNum = model.getDistribTrxIdNum();
		applicationCtlNum = model.getApplicationCtlNum();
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
#renderdoc($columnData)
	 *	@return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}	
	
	/**
	 *  Sets a new value to the trxCode property.
	 *	@param value New value for trxCode property.
	 *  @see #getTrxCode
	 */
	public void setTrxCode(String value)
	{
		this.trxCode = value;
	}

	/**
	 *  Returns the current value of the trxCode property.
#renderdoc($columnData)
	 *	@return The value of the trxCode property.
	 *  @see #setTrxCode
	 */
	public String getTrxCode()
	{
		return this.trxCode;
	}	
	
	/**
	 *  Sets a new value to the effectiveDate property.
	 *	@param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 *  Returns the current value of the effectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
	}	
	
	/**
	 *  Sets a new value to the dateProcessed property.
	 *	@param value New value for dateProcessed property.
	 *  @see #getDateProcessed
	 */
	public void setDateProcessed(Integer value)
	{
		this.dateProcessed = value;
	}

	/**
	 *  Returns the current value of the dateProcessed property.
#renderdoc($columnData)
	 *	@return The value of the dateProcessed property.
	 *  @see #setDateProcessed
	 */
	public Integer getDateProcessed()
	{
		return this.dateProcessed;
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
#renderdoc($columnData)
	 *	@return The value of the timeProcessed property.
	 *  @see #setTimeProcessed
	 */
	public Integer getTimeProcessed()
	{
		return this.timeProcessed;
	}	
	
	/**
	 *  Sets a new value to the groupProcessIndicator property.
	 *	@param value New value for groupProcessIndicator property.
	 *  @see #getGroupProcessIndicator
	 */
	public void setGroupProcessIndicator(String value)
	{
		this.groupProcessIndicator = value;
	}

	/**
	 *  Returns the current value of the groupProcessIndicator property.
#renderdoc($columnData)
	 *	@return The value of the groupProcessIndicator property.
	 *  @see #setGroupProcessIndicator
	 */
	public String getGroupProcessIndicator()
	{
		return this.groupProcessIndicator;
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
#renderdoc($columnData)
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
#renderdoc($columnData)
	 *	@return The value of the termId property.
	 *  @see #setTermId
	 */
	public String getTermId()
	{
		return this.termId;
	}	
	
	/**
	 *  Sets a new value to the originatorCode property.
	 *	@param value New value for originatorCode property.
	 *  @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value)
	{
		this.originatorCode = value;
	}

	/**
	 *  Returns the current value of the originatorCode property.
#renderdoc($columnData)
	 *	@return The value of the originatorCode property.
	 *  @see #setOriginatorCode
	 */
	public String getOriginatorCode()
	{
		return this.originatorCode;
	}	
	
	/**
	 *  Sets a new value to the onlineDeletedRevisedInd property.
	 *	@param value New value for onlineDeletedRevisedInd property.
	 *  @see #getOnlineDeletedRevisedInd
	 */
	public void setOnlineDeletedRevisedInd(String value)
	{
		this.onlineDeletedRevisedInd = value;
	}

	/**
	 *  Returns the current value of the onlineDeletedRevisedInd property.
#renderdoc($columnData)
	 *	@return The value of the onlineDeletedRevisedInd property.
	 *  @see #setOnlineDeletedRevisedInd
	 */
	public String getOnlineDeletedRevisedInd()
	{
		return this.onlineDeletedRevisedInd;
	}	
	
	/**
	 *  Sets a new value to the sortClassCode property.
	 *	@param value New value for sortClassCode property.
	 *  @see #getSortClassCode
	 */
	public void setSortClassCode(String value)
	{
		this.sortClassCode = value;
	}

	/**
	 *  Returns the current value of the sortClassCode property.
#renderdoc($columnData)
	 *	@return The value of the sortClassCode property.
	 *  @see #setSortClassCode
	 */
	public String getSortClassCode()
	{
		return this.sortClassCode;
	}	
	
	/**
	 *  Sets a new value to the sortSequence property.
	 *	@param value New value for sortSequence property.
	 *  @see #getSortSequence
	 */
	public void setSortSequence(Integer value)
	{
		this.sortSequence = value;
	}

	/**
	 *  Returns the current value of the sortSequence property.
#renderdoc($columnData)
	 *	@return The value of the sortSequence property.
	 *  @see #setSortSequence
	 */
	public Integer getSortSequence()
	{
		return this.sortSequence;
	}	
	
	/**
	 *  Sets a new value to the sortDate property.
	 *	@param value New value for sortDate property.
	 *  @see #getSortDate
	 */
	public void setSortDate(Date value)
	{
		this.sortDate = value;
	}

	/**
	 *  Returns the current value of the sortDate property.
#renderdoc($columnData)
	 *	@return The value of the sortDate property.
	 *  @see #setSortDate
	 */
	public Date getSortDate()
	{
		return this.sortDate;
	}	
	
	/**
	 *  Sets a new value to the processDate property.
	 *	@param value New value for processDate property.
	 *  @see #getProcessDate
	 */
	public void setProcessDate(Date value)
	{
		this.processDate = value;
	}

	/**
	 *  Returns the current value of the processDate property.
#renderdoc($columnData)
	 *	@return The value of the processDate property.
	 *  @see #setProcessDate
	 */
	public Date getProcessDate()
	{
		return this.processDate;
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
	 *  Sets a new value to the reversalCode property.
	 *	@param value New value for reversalCode property.
	 *  @see #getReversalCode
	 */
	public void setReversalCode(String value)
	{
		this.reversalCode = value;
	}

	/**
	 *  Returns the current value of the reversalCode property.
#renderdoc($columnData)
	 *	@return The value of the reversalCode property.
	 *  @see #setReversalCode
	 */
	public String getReversalCode()
	{
		return this.reversalCode;
	}	
	
	/**
	 *  Sets a new value to the reversalDate property.
	 *	@param value New value for reversalDate property.
	 *  @see #getReversalDate
	 */
	public void setReversalDate(Date value)
	{
		this.reversalDate = value;
	}

	/**
	 *  Returns the current value of the reversalDate property.
#renderdoc($columnData)
	 *	@return The value of the reversalDate property.
	 *  @see #setReversalDate
	 */
	public Date getReversalDate()
	{
		return this.reversalDate;
	}	
	
	/**
	 *  Sets a new value to the reversalFileCode property.
	 *	@param value New value for reversalFileCode property.
	 *  @see #getReversalFileCode
	 */
	public void setReversalFileCode(Integer value)
	{
		this.reversalFileCode = value;
	}

	/**
	 *  Returns the current value of the reversalFileCode property.
#renderdoc($columnData)
	 *	@return The value of the reversalFileCode property.
	 *  @see #setReversalFileCode
	 */
	public Integer getReversalFileCode()
	{
		return this.reversalFileCode;
	}	
	
	/**
	 *  Sets a new value to the sourceOfTrxCode property.
	 *	@param value New value for sourceOfTrxCode property.
	 *  @see #getSourceOfTrxCode
	 */
	public void setSourceOfTrxCode(String value)
	{
		this.sourceOfTrxCode = value;
	}

	/**
	 *  Returns the current value of the sourceOfTrxCode property.
#renderdoc($columnData)
	 *	@return The value of the sourceOfTrxCode property.
	 *  @see #setSourceOfTrxCode
	 */
	public String getSourceOfTrxCode()
	{
		return this.sourceOfTrxCode;
	}	
	
	/**
	 *  Sets a new value to the trxAmount property.
	 *	@param value New value for trxAmount property.
	 *  @see #getTrxAmount
	 */
	public void setTrxAmount(Double value)
	{
		this.trxAmount = value;
	}

	/**
	 *  Returns the current value of the trxAmount property.
#renderdoc($columnData)
	 *	@return The value of the trxAmount property.
	 *  @see #setTrxAmount
	 */
	public Double getTrxAmount()
	{
		return this.trxAmount;
	}	
	
	/**
	 *  Sets a new value to the adminSequenceNo property.
	 *	@param value New value for adminSequenceNo property.
	 *  @see #getAdminSequenceNo
	 */
	public void setAdminSequenceNo(Long value)
	{
		this.adminSequenceNo = value;
	}

	/**
	 *  Returns the current value of the adminSequenceNo property.
#renderdoc($columnData)
	 *	@return The value of the adminSequenceNo property.
	 *  @see #setAdminSequenceNo
	 */
	public Long getAdminSequenceNo()
	{
		return this.adminSequenceNo;
	}	
	
	/**
	 *  Sets a new value to the coverageSequenceNo property.
	 *	@param value New value for coverageSequenceNo property.
	 *  @see #getCoverageSequenceNo
	 */
	public void setCoverageSequenceNo(String value)
	{
		this.coverageSequenceNo = value;
	}

	/**
	 *  Returns the current value of the coverageSequenceNo property.
#renderdoc($columnData)
	 *	@return The value of the coverageSequenceNo property.
	 *  @see #setCoverageSequenceNo
	 */
	public String getCoverageSequenceNo()
	{
		return this.coverageSequenceNo;
	}	
	
	/**
	 *  Sets a new value to the explodeIndicator property.
	 *	@param value New value for explodeIndicator property.
	 *  @see #getExplodeIndicator
	 */
	public void setExplodeIndicator(String value)
	{
		this.explodeIndicator = value;
	}

	/**
	 *  Returns the current value of the explodeIndicator property.
#renderdoc($columnData)
	 *	@return The value of the explodeIndicator property.
	 *  @see #setExplodeIndicator
	 */
	public String getExplodeIndicator()
	{
		return this.explodeIndicator;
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
	 *  Sets a new value to the clientControlNumber property.
	 *	@param value New value for clientControlNumber property.
	 *  @see #getClientControlNumber
	 */
	public void setClientControlNumber(String value)
	{
		this.clientControlNumber = value;
	}

	/**
	 *  Returns the current value of the clientControlNumber property.
#renderdoc($columnData)
	 *	@return The value of the clientControlNumber property.
	 *  @see #setClientControlNumber
	 */
	public String getClientControlNumber()
	{
		return this.clientControlNumber;
	}	
	
	/**
	 *  Sets a new value to the clientIdNumber property.
	 *	@param value New value for clientIdNumber property.
	 *  @see #getClientIdNumber
	 */
	public void setClientIdNumber(String value)
	{
		this.clientIdNumber = value;
	}

	/**
	 *  Returns the current value of the clientIdNumber property.
#renderdoc($columnData)
	 *	@return The value of the clientIdNumber property.
	 *  @see #setClientIdNumber
	 */
	public String getClientIdNumber()
	{
		return this.clientIdNumber;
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
#renderdoc($columnData)
	 *	@return The value of the admnPostNumber property.
	 *  @see #setAdmnPostNumber
	 */
	public String getAdmnPostNumber()
	{
		return this.admnPostNumber;
	}	
	
	/**
	 *  Sets a new value to the origEffectiveDate property.
	 *	@param value New value for origEffectiveDate property.
	 *  @see #getOrigEffectiveDate
	 */
	public void setOrigEffectiveDate(Date value)
	{
		this.origEffectiveDate = value;
	}

	/**
	 *  Returns the current value of the origEffectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the origEffectiveDate property.
	 *  @see #setOrigEffectiveDate
	 */
	public Date getOrigEffectiveDate()
	{
		return this.origEffectiveDate;
	}	
	
	/**
	 *  Sets a new value to the recordType property.
	 *	@param value New value for recordType property.
	 *  @see #getRecordType
	 */
	public void setRecordType(String value)
	{
		this.recordType = value;
	}

	/**
	 *  Returns the current value of the recordType property.
#renderdoc($columnData)
	 *	@return The value of the recordType property.
	 *  @see #setRecordType
	 */
	public String getRecordType()
	{
		return this.recordType;
	}	
	
	/**
	 *  Sets a new value to the actionInd property.
	 *	@param value New value for actionInd property.
	 *  @see #getActionInd
	 */
	public void setActionInd(String value)
	{
		this.actionInd = value;
	}

	/**
	 *  Returns the current value of the actionInd property.
#renderdoc($columnData)
	 *	@return The value of the actionInd property.
	 *  @see #setActionInd
	 */
	public String getActionInd()
	{
		return this.actionInd;
	}	
	
	/**
	 *  Sets a new value to the historyProcessDate property.
	 *	@param value New value for historyProcessDate property.
	 *  @see #getHistoryProcessDate
	 */
	public void setHistoryProcessDate(Date value)
	{
		this.historyProcessDate = value;
	}

	/**
	 *  Returns the current value of the historyProcessDate property.
#renderdoc($columnData)
	 *	@return The value of the historyProcessDate property.
	 *  @see #setHistoryProcessDate
	 */
	public Date getHistoryProcessDate()
	{
		return this.historyProcessDate;
	}	
	
	/**
	 *  Sets a new value to the errorArea property.
	 *	@param value New value for errorArea property.
	 *  @see #getErrorArea
	 */
	public void setErrorArea(String value)
	{
		this.errorArea = value;
	}

	/**
	 *  Returns the current value of the errorArea property.
#renderdoc($columnData)
	 *	@return The value of the errorArea property.
	 *  @see #setErrorArea
	 */
	public String getErrorArea()
	{
		return this.errorArea;
	}	
	
	/**
	 *  Sets a new value to the fundNumber property.
	 *	@param value New value for fundNumber property.
	 *  @see #getFundNumber
	 */
	public void setFundNumber(Integer value)
	{
		this.fundNumber = value;
	}

	/**
	 *  Returns the current value of the fundNumber property.
#renderdoc($columnData)
	 *	@return The value of the fundNumber property.
	 *  @see #setFundNumber
	 */
	public Integer getFundNumber()
	{
		return this.fundNumber;
	}	
	
	/**
	 *  Sets a new value to the tradePartnerIdNum property.
	 *	@param value New value for tradePartnerIdNum property.
	 *  @see #getTradePartnerIdNum
	 */
	public void setTradePartnerIdNum(String value)
	{
		this.tradePartnerIdNum = value;
	}

	/**
	 *  Returns the current value of the tradePartnerIdNum property.
#renderdoc($columnData)
	 *	@return The value of the tradePartnerIdNum property.
	 *  @see #setTradePartnerIdNum
	 */
	public String getTradePartnerIdNum()
	{
		return this.tradePartnerIdNum;
	}	
	
	/**
	 *  Sets a new value to the clearinghouseName property.
	 *	@param value New value for clearinghouseName property.
	 *  @see #getClearinghouseName
	 */
	public void setClearinghouseName(String value)
	{
		this.clearinghouseName = value;
	}

	/**
	 *  Returns the current value of the clearinghouseName property.
#renderdoc($columnData)
	 *	@return The value of the clearinghouseName property.
	 *  @see #setClearinghouseName
	 */
	public String getClearinghouseName()
	{
		return this.clearinghouseName;
	}	
	
	/**
	 *  Sets a new value to the tradePartnerCtlNum property.
	 *	@param value New value for tradePartnerCtlNum property.
	 *  @see #getTradePartnerCtlNum
	 */
	public void setTradePartnerCtlNum(String value)
	{
		this.tradePartnerCtlNum = value;
	}

	/**
	 *  Returns the current value of the tradePartnerCtlNum property.
#renderdoc($columnData)
	 *	@return The value of the tradePartnerCtlNum property.
	 *  @see #setTradePartnerCtlNum
	 */
	public String getTradePartnerCtlNum()
	{
		return this.tradePartnerCtlNum;
	}	
	
	/**
	 *  Sets a new value to the clearinghouseCtlNum property.
	 *	@param value New value for clearinghouseCtlNum property.
	 *  @see #getClearinghouseCtlNum
	 */
	public void setClearinghouseCtlNum(String value)
	{
		this.clearinghouseCtlNum = value;
	}

	/**
	 *  Returns the current value of the clearinghouseCtlNum property.
#renderdoc($columnData)
	 *	@return The value of the clearinghouseCtlNum property.
	 *  @see #setClearinghouseCtlNum
	 */
	public String getClearinghouseCtlNum()
	{
		return this.clearinghouseCtlNum;
	}	
	
	/**
	 *  Sets a new value to the distribCustAcctNum property.
	 *	@param value New value for distribCustAcctNum property.
	 *  @see #getDistribCustAcctNum
	 */
	public void setDistribCustAcctNum(String value)
	{
		this.distribCustAcctNum = value;
	}

	/**
	 *  Returns the current value of the distribCustAcctNum property.
#renderdoc($columnData)
	 *	@return The value of the distribCustAcctNum property.
	 *  @see #setDistribCustAcctNum
	 */
	public String getDistribCustAcctNum()
	{
		return this.distribCustAcctNum;
	}	
	
	/**
	 *  Sets a new value to the distribTrxIdNum property.
	 *	@param value New value for distribTrxIdNum property.
	 *  @see #getDistribTrxIdNum
	 */
	public void setDistribTrxIdNum(String value)
	{
		this.distribTrxIdNum = value;
	}

	/**
	 *  Returns the current value of the distribTrxIdNum property.
#renderdoc($columnData)
	 *	@return The value of the distribTrxIdNum property.
	 *  @see #setDistribTrxIdNum
	 */
	public String getDistribTrxIdNum()
	{
		return this.distribTrxIdNum;
	}	
	
	/**
	 *  Sets a new value to the applicationCtlNum property.
	 *	@param value New value for applicationCtlNum property.
	 *  @see #getApplicationCtlNum
	 */
	public void setApplicationCtlNum(String value)
	{
		this.applicationCtlNum = value;
	}

	/**
	 *  Returns the current value of the applicationCtlNum property.
#renderdoc($columnData)
	 *	@return The value of the applicationCtlNum property.
	 *  @see #setApplicationCtlNum
	 */
	public String getApplicationCtlNum()
	{
		return this.applicationCtlNum;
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
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\ntrxCode: ");
        buf.append(trxCode);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\ndateProcessed: ");
        buf.append(dateProcessed);
		buf.append("\ntimeProcessed: ");
        buf.append(timeProcessed);
		buf.append("\ngroupProcessIndicator: ");
        buf.append(groupProcessIndicator);
		buf.append("\noperId: ");
        buf.append(operId);
		buf.append("\ntermId: ");
        buf.append(termId);
		buf.append("\noriginatorCode: ");
        buf.append(originatorCode);
		buf.append("\nonlineDeletedRevisedInd: ");
        buf.append(onlineDeletedRevisedInd);
		buf.append("\nsortClassCode: ");
        buf.append(sortClassCode);
		buf.append("\nsortSequence: ");
        buf.append(sortSequence);
		buf.append("\nsortDate: ");
        buf.append(sortDate);
		buf.append("\nprocessDate: ");
        buf.append(processDate);
		buf.append("\nsystemSourceCode: ");
        buf.append(systemSourceCode);
		buf.append("\nreversalCode: ");
        buf.append(reversalCode);
		buf.append("\nreversalDate: ");
        buf.append(reversalDate);
		buf.append("\nreversalFileCode: ");
        buf.append(reversalFileCode);
		buf.append("\nsourceOfTrxCode: ");
        buf.append(sourceOfTrxCode);
		buf.append("\ntrxAmount: ");
        buf.append(trxAmount);
		buf.append("\nadminSequenceNo: ");
        buf.append(adminSequenceNo);
		buf.append("\ncoverageSequenceNo: ");
        buf.append(coverageSequenceNo);
		buf.append("\nexplodeIndicator: ");
        buf.append(explodeIndicator);
		buf.append("\nproductCode: ");
        buf.append(productCode);
		buf.append("\nclientControlNumber: ");
        buf.append(clientControlNumber);
		buf.append("\nclientIdNumber: ");
        buf.append(clientIdNumber);
		buf.append("\nadmnPostNumber: ");
        buf.append(admnPostNumber);
		buf.append("\norigEffectiveDate: ");
        buf.append(origEffectiveDate);
		buf.append("\nrecordType: ");
        buf.append(recordType);
		buf.append("\nactionInd: ");
        buf.append(actionInd);
		buf.append("\nhistoryProcessDate: ");
        buf.append(historyProcessDate);
		buf.append("\nerrorArea: ");
        buf.append(errorArea);
		buf.append("\nfundNumber: ");
        buf.append(fundNumber);
		buf.append("\ntradePartnerIdNum: ");
        buf.append(tradePartnerIdNum);
		buf.append("\nclearinghouseName: ");
        buf.append(clearinghouseName);
		buf.append("\ntradePartnerCtlNum: ");
        buf.append(tradePartnerCtlNum);
		buf.append("\nclearinghouseCtlNum: ");
        buf.append(clearinghouseCtlNum);
		buf.append("\ndistribCustAcctNum: ");
        buf.append(distribCustAcctNum);
		buf.append("\ndistribTrxIdNum: ");
        buf.append(distribTrxIdNum);
		buf.append("\napplicationCtlNum: ");
        buf.append(applicationCtlNum);
        return buf.toString();
    }
}
