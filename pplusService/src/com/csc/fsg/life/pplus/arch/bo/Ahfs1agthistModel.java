package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AHFS1 table.
**/
public interface Ahfs1agthistModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
     *
     *
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the policyNumber property.  
	 *  @param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Returns the current value of the policyNumber property.
     *
     *
	 *  @return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	@MetaData (size=15)
	public String getPolicyNumber();
	
	/**
	 *  Sets a new value to the policyFileCode property.  
	 *  @param value New value for policyFileCode property.
	 *  @see #getPolicyFileCode
	 */
	public void setPolicyFileCode(Integer value);
	
	/**
	 *  Returns the current value of the policyFileCode property.
     *
     *
	 *  @return The value of the policyFileCode property.
	 *  @see #setPolicyFileCode
	 */
	@MetaData (size=7)
	public Integer getPolicyFileCode();
	
	/**
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
     *
     *
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	@MetaData (size=10)
	public String getAgentId();
	
	/**
	 *  Sets a new value to the agentFileCode property.  
	 *  @param value New value for agentFileCode property.
	 *  @see #getAgentFileCode
	 */
	public void setAgentFileCode(Integer value);
	
	/**
	 *  Returns the current value of the agentFileCode property.
     *
     *
	 *  @return The value of the agentFileCode property.
	 *  @see #setAgentFileCode
	 */
	@MetaData (size=11)
	public Integer getAgentFileCode();
	
	/**
	 *  Sets a new value to the distribAgentId property.  
	 *  @param value New value for distribAgentId property.
	 *  @see #getDistribAgentId
	 */
	public void setDistribAgentId(String value);
	
	/**
	 *  Returns the current value of the distribAgentId property.
     *
     *
	 *  @return The value of the distribAgentId property.
	 *  @see #setDistribAgentId
	 */
	@MetaData (size=10)
	public String getDistribAgentId();
	
	/**
	 *  Sets a new value to the distribFileCode property.  
	 *  @param value New value for distribFileCode property.
	 *  @see #getDistribFileCode
	 */
	public void setDistribFileCode(Integer value);
	
	/**
	 *  Returns the current value of the distribFileCode property.
     *
     *
	 *  @return The value of the distribFileCode property.
	 *  @see #setDistribFileCode
	 */
	@MetaData (size=7)
	public Integer getDistribFileCode();
	
	/**
	 *  Sets a new value to the distribAcctId property.  
	 *  @param value New value for distribAcctId property.
	 *  @see #getDistribAcctId
	 */
	public void setDistribAcctId(String value);
	
	/**
	 *  Returns the current value of the distribAcctId property.
     *
     *
	 *  @return The value of the distribAcctId property.
	 *  @see #setDistribAcctId
	 */
	@MetaData (size=6)
	public String getDistribAcctId();
	
	/**
	 *  Sets a new value to the postingDte property.  
	 *  @param value New value for postingDte property.
	 *  @see #getPostingDte
	 */
	public void setPostingDte(Date value);
	
	/**
	 *  Returns the current value of the postingDte property.
	 *  @return The value of the postingDte property.
	 *  @see #setPostingDte
	 */
	public Date getPostingDte();
	
	/**
	 *  Sets a new value to the distribAmt property.  
	 *  @param value New value for distribAmt property.
	 *  @see #getDistribAmt
	 */
	public void setDistribAmt(Double value);
	
	/**
	 *  Returns the current value of the distribAmt property.
     *
     *
	 *  @return The value of the distribAmt property.
	 *  @see #setDistribAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getDistribAmt();
	
	/**
	 *  Sets a new value to the postingAmt property.  
	 *  @param value New value for postingAmt property.
	 *  @see #getPostingAmt
	 */
	public void setPostingAmt(Double value);
	
	/**
	 *  Returns the current value of the postingAmt property.
     *
     *
	 *  @return The value of the postingAmt property.
	 *  @see #setPostingAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getPostingAmt();
	
	/**
	 *  Sets a new value to the postingAmtSign property.  
	 *  @param value New value for postingAmtSign property.
	 *  @see #getPostingAmtSign
	 */
	public void setPostingAmtSign(String value);
	
	/**
	 *  Returns the current value of the postingAmtSign property.
     *
     *
	 *  @return The value of the postingAmtSign property.
	 *  @see #setPostingAmtSign
	 */
	@MetaData (size=1)
	public String getPostingAmtSign();
	
	/**
	 *  Sets a new value to the distribSplit property.  
	 *  @param value New value for distribSplit property.
	 *  @see #getDistribSplit
	 */
	public void setDistribSplit(Integer value);
	
	/**
	 *  Returns the current value of the distribSplit property.
     *
     *
	 *  @return The value of the distribSplit property.
	 *  @see #setDistribSplit
	 */
	@MetaData (size=5)
	public Integer getDistribSplit();
	
	/**
	 *  Sets a new value to the distribRoundInd property.  
	 *  @param value New value for distribRoundInd property.
	 *  @see #getDistribRoundInd
	 */
	public void setDistribRoundInd(String value);
	
	/**
	 *  Returns the current value of the distribRoundInd property.
     *
     *
	 *  @return The value of the distribRoundInd property.
	 *  @see #setDistribRoundInd
	 */
	@MetaData (size=1)
	public String getDistribRoundInd();
	
	/**
	 *  Sets a new value to the distTableId property.  
	 *  @param value New value for distTableId property.
	 *  @see #getDistTableId
	 */
	public void setDistTableId(String value);
	
	/**
	 *  Returns the current value of the distTableId property.
     *
     *
	 *  @return The value of the distTableId property.
	 *  @see #setDistTableId
	 */
	@MetaData (size=3)
	public String getDistTableId();
	
	/**
	 *  Sets a new value to the debitCreditInd property.  
	 *  @param value New value for debitCreditInd property.
	 *  @see #getDebitCreditInd
	 */
	public void setDebitCreditInd(String value);
	
	/**
	 *  Returns the current value of the debitCreditInd property.
     *
     *
	 *  @return The value of the debitCreditInd property.
	 *  @see #setDebitCreditInd
	 */
	@MetaData (size=1)
	public String getDebitCreditInd();
	
	/**
	 *  Sets a new value to the distMemoCode property.  
	 *  @param value New value for distMemoCode property.
	 *  @see #getDistMemoCode
	 */
	public void setDistMemoCode(String value);
	
	/**
	 *  Returns the current value of the distMemoCode property.
     *
     *
	 *  @return The value of the distMemoCode property.
	 *  @see #setDistMemoCode
	 */
	@MetaData (size=2)
	public String getDistMemoCode();
	
	/**
	 *  Sets a new value to the sourceSystemCode property.  
	 *  @param value New value for sourceSystemCode property.
	 *  @see #getSourceSystemCode
	 */
	public void setSourceSystemCode(String value);
	
	/**
	 *  Returns the current value of the sourceSystemCode property.
     *
     *
	 *  @return The value of the sourceSystemCode property.
	 *  @see #setSourceSystemCode
	 */
	@MetaData (size=2)
	public String getSourceSystemCode();
	
	/**
	 *  Sets a new value to the distribAccessDte property.  
	 *  @param value New value for distribAccessDte property.
	 *  @see #getDistribAccessDte
	 */
	public void setDistribAccessDte(Date value);
	
	/**
	 *  Returns the current value of the distribAccessDte property.
	 *  @return The value of the distribAccessDte property.
	 *  @see #setDistribAccessDte
	 */
	public Date getDistribAccessDte();
	
	/**
	 *  Sets a new value to the compElemntOrGrp property.  
	 *  @param value New value for compElemntOrGrp property.
	 *  @see #getCompElemntOrGrp
	 */
	public void setCompElemntOrGrp(String value);
	
	/**
	 *  Returns the current value of the compElemntOrGrp property.
     *
     *
	 *  @return The value of the compElemntOrGrp property.
	 *  @see #setCompElemntOrGrp
	 */
	@MetaData (size=6)
	public String getCompElemntOrGrp();
	
	/**
	 *  Sets a new value to the productOrGroup property.  
	 *  @param value New value for productOrGroup property.
	 *  @see #getProductOrGroup
	 */
	public void setProductOrGroup(String value);
	
	/**
	 *  Returns the current value of the productOrGroup property.
     *
     *
	 *  @return The value of the productOrGroup property.
	 *  @see #setProductOrGroup
	 */
	@MetaData (size=8)
	public String getProductOrGroup();
	
	/**
	 *  Sets a new value to the postingId property.  
	 *  @param value New value for postingId property.
	 *  @see #getPostingId
	 */
	public void setPostingId(Integer value);
	
	/**
	 *  Returns the current value of the postingId property.
     *
     *
	 *  @return The value of the postingId property.
	 *  @see #setPostingId
	 */
	@MetaData (size=8)
	public Integer getPostingId();
	
	/**
	 *  Sets a new value to the nonDistAcctId property.  
	 *  @param value New value for nonDistAcctId property.
	 *  @see #getNonDistAcctId
	 */
	public void setNonDistAcctId(String value);
	
	/**
	 *  Returns the current value of the nonDistAcctId property.
     *
     *
	 *  @return The value of the nonDistAcctId property.
	 *  @see #setNonDistAcctId
	 */
	@MetaData (size=6)
	public String getNonDistAcctId();
	
	/**
	 *  Sets a new value to the legacyId property.  
	 *  @param value New value for legacyId property.
	 *  @see #getLegacyId
	 */
	public void setLegacyId(String value);
	
	/**
	 *  Returns the current value of the legacyId property.
     *
     *
	 *  @return The value of the legacyId property.
	 *  @see #setLegacyId
	 */
	@MetaData (size=10)
	public String getLegacyId();
	
	/**
	 *  Sets a new value to the payInd property.  
	 *  @param value New value for payInd property.
	 *  @see #getPayInd
	 */
	public void setPayInd(String value);
	
	/**
	 *  Returns the current value of the payInd property.
     *
     *
	 *  @return The value of the payInd property.
	 *  @see #setPayInd
	 */
	@MetaData (size=1)
	public String getPayInd();
	
	/**
	 *  Sets a new value to the paymentAccount property.  
	 *  @param value New value for paymentAccount property.
	 *  @see #getPaymentAccount
	 */
	public void setPaymentAccount(String value);
	
	/**
	 *  Returns the current value of the paymentAccount property.
     *
     *
	 *  @return The value of the paymentAccount property.
	 *  @see #setPaymentAccount
	 */
	@MetaData (size=2)
	public String getPaymentAccount();
	
	/**
	 *  Sets a new value to the earningsDirInd property.  
	 *  @param value New value for earningsDirInd property.
	 *  @see #getEarningsDirInd
	 */
	public void setEarningsDirInd(String value);
	
	/**
	 *  Returns the current value of the earningsDirInd property.
     *
     *
	 *  @return The value of the earningsDirInd property.
	 *  @see #setEarningsDirInd
	 */
	@MetaData (size=1)
	public String getEarningsDirInd();
	
	/**
	 *  Sets a new value to the contraPremiumInd property.  
	 *  @param value New value for contraPremiumInd property.
	 *  @see #getContraPremiumInd
	 */
	public void setContraPremiumInd(String value);
	
	/**
	 *  Returns the current value of the contraPremiumInd property.
     *
     *
	 *  @return The value of the contraPremiumInd property.
	 *  @see #setContraPremiumInd
	 */
	@MetaData (size=1)
	public String getContraPremiumInd();
	

	
	
	/**
	 *  Returns the current value of the reversalCode property.
     *
     *
	 *	@return The value of the reversalCode property.
	 *  @see #setReversalCode
	 */
	@MetaData (size=8)
	public String getReversalCode();
		
	
	/**
	 *  Sets a new value to the reversalCode property.
	 *	@param value New value for reversalCode property.
	 *  @see #getReversalCode
	 */
	public void setReversalCode(String value);
	


}
