package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the AHFS1 table.
**/
public class Ahfs1ModelImpl 
	extends BaseBusinessObject
	implements Ahfs1Model
{

	private String companyCode;
	private String policyNumber;
	private Integer policyFileCode;
	private String agentId;
	private Integer agentFileCode;
	private String distribAgentId;
	private Integer distribFileCode;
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
	private String nonDistAcctId;
	private String legacyId;
	private String payInd;
	private String paymentAccount;
	private String earningsDirInd;
	private String contraPremiumInd;

	/**
	   Creates a new Ahfs1ModelImpl object.
	**/
	public Ahfs1ModelImpl()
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
	   Creates a new Ahfs1ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Ahfs1ModelImpl(Ahfs1Model model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		policyFileCode = model.getPolicyFileCode();
		agentId = model.getAgentId();
		agentFileCode = model.getAgentFileCode();
		distribAgentId = model.getDistribAgentId();
		distribFileCode = model.getDistribFileCode();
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
		nonDistAcctId = model.getNonDistAcctId();
		legacyId = model.getLegacyId();
		payInd = model.getPayInd();
		paymentAccount = model.getPaymentAccount();
		earningsDirInd = model.getEarningsDirInd();
		contraPremiumInd = model.getContraPremiumInd();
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
#renderdoc(pcolumnName: COMPANY_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: companyCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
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
#renderdoc(pcolumnName: POLICY_NUMBER columnType: CHAR precision: 15 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: policyNumber modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return this.policyNumber;
	}	
	
	/**
	 *  Sets a new value to the policyFileCode property.
	 *	@param value New value for policyFileCode property.
	 *  @see #getPolicyFileCode
	 */
	public void setPolicyFileCode(Integer value)
	{
		this.policyFileCode = value;
	}

	/**
	 *  Returns the current value of the policyFileCode property.
#renderdoc(pcolumnName: POLICY_FILE_CODE columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: policyFileCode modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the policyFileCode property.
	 *  @see #setPolicyFileCode
	 */
	public Integer getPolicyFileCode()
	{
		return this.policyFileCode;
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
#renderdoc(pcolumnName: AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: agentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the agentFileCode property.
	 *	@param value New value for agentFileCode property.
	 *  @see #getAgentFileCode
	 */
	public void setAgentFileCode(Integer value)
	{
		this.agentFileCode = value;
	}

	/**
	 *  Returns the current value of the agentFileCode property.
#renderdoc(pcolumnName: AGENT_FILE_CODE columnType: INTEGER precision: 9 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: agentFileCode modelColumnType: Integer modelColumnSize: 11 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentFileCode property.
	 *  @see #setAgentFileCode
	 */
	public Integer getAgentFileCode()
	{
		return this.agentFileCode;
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
#renderdoc(pcolumnName: DISTRIB_AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: distribAgentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distribAgentId property.
	 *  @see #setDistribAgentId
	 */
	public String getDistribAgentId()
	{
		return this.distribAgentId;
	}	
	
	/**
	 *  Sets a new value to the distribFileCode property.
	 *	@param value New value for distribFileCode property.
	 *  @see #getDistribFileCode
	 */
	public void setDistribFileCode(Integer value)
	{
		this.distribFileCode = value;
	}

	/**
	 *  Returns the current value of the distribFileCode property.
#renderdoc(pcolumnName: DISTRIB_FILE_CODE columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: distribFileCode modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distribFileCode property.
	 *  @see #setDistribFileCode
	 */
	public Integer getDistribFileCode()
	{
		return this.distribFileCode;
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
#renderdoc(pcolumnName: DISTRIB_ACCT_ID columnType: CHAR precision: 6 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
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
	 *  Sets a new value to the legacyId property.
	 *	@param value New value for legacyId property.
	 *  @see #getLegacyId
	 */
	public void setLegacyId(String value)
	{
		this.legacyId = value;
	}

	/**
	 *  Returns the current value of the legacyId property.
#renderdoc(pcolumnName: LEGACY_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: legacyId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the legacyId property.
	 *  @see #setLegacyId
	 */
	public String getLegacyId()
	{
		return this.legacyId;
	}	
	
	/**
	 *  Sets a new value to the payInd property.
	 *	@param value New value for payInd property.
	 *  @see #getPayInd
	 */
	public void setPayInd(String value)
	{
		this.payInd = value;
	}

	/**
	 *  Returns the current value of the payInd property.
#renderdoc(pcolumnName: PAY_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: payInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the payInd property.
	 *  @see #setPayInd
	 */
	public String getPayInd()
	{
		return this.payInd;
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
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\npolicyNumber: ");
        buf.append(policyNumber);
		buf.append("\npolicyFileCode: ");
        buf.append(policyFileCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentFileCode: ");
        buf.append(agentFileCode);
		buf.append("\ndistribAgentId: ");
        buf.append(distribAgentId);
		buf.append("\ndistribFileCode: ");
        buf.append(distribFileCode);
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
		buf.append("\nnonDistAcctId: ");
        buf.append(nonDistAcctId);
		buf.append("\nlegacyId: ");
        buf.append(legacyId);
		buf.append("\npayInd: ");
        buf.append(payInd);
		buf.append("\npaymentAccount: ");
        buf.append(paymentAccount);
		buf.append("\nearningsDirInd: ");
        buf.append(earningsDirInd);
		buf.append("\ncontraPremiumInd: ");
        buf.append(contraPremiumInd);
        return buf.toString();
    }
}
