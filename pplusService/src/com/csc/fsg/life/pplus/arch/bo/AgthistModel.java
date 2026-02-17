package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the AGTHIST table.
**/
public interface AgthistModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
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
	 *  @return The value of the agentFileCode property.
	 *  @see #setAgentFileCode
	 */
	@MetaData (size=11)	
	public Integer getAgentFileCode();
	
	/**
	 *  Sets a new value to the transId property.  
	 *  @param value New value for transId property.
	 *  @see #getTransId
	 */
	public void setTransId(String value);
	
	/**
	 *  Returns the current value of the transId property.
	 *  @return The value of the transId property.
	 *  @see #setTransId
	 */
	@MetaData (size=4)	
	public String getTransId();
	
	/**
	 *  Sets a new value to the reversalCode property.  
	 *  @param value New value for reversalCode property.
	 *  @see #getReversalCode
	 */
	public void setReversalCode(String value);
	
	/**
	 *  Returns the current value of the reversalCode property.
	 *  @return The value of the reversalCode property.
	 *  @see #setReversalCode
	 */
	@MetaData (size=1)	
	public String getReversalCode();
	
	/**
	 *  Sets a new value to the reversalDte property.  
	 *  @param value New value for reversalDte property.
	 *  @see #getReversalDte
	 */
	public void setReversalDate(Date value);
	
	/**
	 *  Returns the current value of the reversalDte property.
	 *  @return The value of the reversalDte property.
	 *  @see #setReversalDte
	 */
	public Date getReversalDate();
	
	/**
	 *  Sets a new value to the effectiveDte property.  
	 *  @param value New value for effectiveDte property.
	 *  @see #getEffectiveDte
	 */
	public void setEffectiveDate(Date value);
	
	/**
	 *  Returns the current value of the effectiveDte property.
	 *  @return The value of the effectiveDte property.
	 *  @see #setEffectiveDte
	 */
	public Date getEffectiveDate();
	
	/**
	 *  Sets a new value to the processDte property.  
	 *  @param value New value for processDte property.
	 *  @see #getProcessDte
	 */
	public void setProcessDate(Date value);
	
	/**
	 *  Returns the current value of the processDte property.
	 *  @return The value of the processDte property.
	 *  @see #setProcessDte
	 */
	public Date getProcessDate();
	
	/**
	 *  Sets a new value to the paidAgentLevel property.  
	 *  @param value New value for paidAgentLevel property.
	 *  @see #getPaidAgentLevel
	 */
	public void setPaidAgentLevel(Integer value);
	
	/**
	 *  Returns the current value of the paidAgentLevel property.
	 *  @return The value of the paidAgentLevel property.
	 *  @see #setPaidAgentLevel
	 */
	@MetaData (size=4)	
	public Integer getPaidAgentLevel();
	
	/**
	 *  Sets a new value to the coverageSeqNo property.  
	 *  @param value New value for coverageSeqNo property.
	 *  @see #getCoverageSeqNo
	 */
	public void setCoverageSeqNo(String value);
	
	/**
	 *  Returns the current value of the coverageSeqNo property.
	 *  @return The value of the coverageSeqNo property.
	 *  @see #setCoverageSeqNo
	 */
	@MetaData (size=2)	
	public String getCoverageSeqNo();
	
	/**
	 *  Sets a new value to the producerGrpCode property.  
	 *  @param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value);
	
	/**
	 *  Returns the current value of the producerGrpCode property.
	 *  @return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	@MetaData (size=2)	
	public String getProducerGrpCode();
	
	/**
	 *  Sets a new value to the payIndicator property.  
	 *  @param value New value for payIndicator property.
	 *  @see #getPayIndicator
	 */
	public void setPayIndicator(String value);
	
	/**
	 *  Returns the current value of the payIndicator property.
	 *  @return The value of the payIndicator property.
	 *  @see #setPayIndicator
	 */
	@MetaData (size=1)	
	public String getPayIndicator();
	
	/**
	 *  Sets a new value to the undoRedoInd property.  
	 *  @param value New value for undoRedoInd property.
	 *  @see #getUndoRedoInd
	 */
	public void setUndoRedoInd(String value);
	
	/**
	 *  Returns the current value of the undoRedoInd property.
	 *  @return The value of the undoRedoInd property.
	 *  @see #setUndoRedoInd
	 */
	@MetaData (size=1)	
	public String getUndoRedoInd();
	
	/**
	 *  Sets a new value to the writingAgentId property.  
	 *  @param value New value for writingAgentId property.
	 *  @see #getWritingAgentId
	 */
	public void setWritingAgentId(String value);
	
	/**
	 *  Returns the current value of the writingAgentId property.
	 *  @return The value of the writingAgentId property.
	 *  @see #setWritingAgentId
	 */
	@MetaData (size=10)	
	public String getWritingAgentId();
	
	/**
	 *  Sets a new value to the writingAgentPro property.  
	 *  @param value New value for writingAgentPro property.
	 *  @see #getWritingAgentPro
	 */
	public void setWritingAgentPro(String value);
	
	/**
	 *  Returns the current value of the writingAgentPro property.
	 *  @return The value of the writingAgentPro property.
	 *  @see #setWritingAgentPro
	 */
	@MetaData (size=3)	
	public String getWritingAgentPro();
	
	/**
	 *  Sets a new value to the agentNumEarned property.  
	 *  @param value New value for agentNumEarned property.
	 *  @see #getAgentNumEarned
	 */
	public void setAgentNumEarned(String value);
	
	/**
	 *  Returns the current value of the agentNumEarned property.
	 *  @return The value of the agentNumEarned property.
	 *  @see #setAgentNumEarned
	 */
	@MetaData (size=13)	
	public String getAgentNumEarned();
	
	/**
	 *  Sets a new value to the payDescriptCode property.  
	 *  @param value New value for payDescriptCode property.
	 *  @see #getPayDescriptCode
	 */
	public void setPayDescriptCode(String value);
	
	/**
	 *  Returns the current value of the payDescriptCode property.
	 *  @return The value of the payDescriptCode property.
	 *  @see #setPayDescriptCode
	 */
	@MetaData (size=2)	
	public String getPayDescriptCode();
	
	/**
	 *  Sets a new value to the advancePlanCode property.  
	 *  @param value New value for advancePlanCode property.
	 *  @see #getAdvancePlanCode
	 */
	public void setAdvancePlanCode(String value);
	
	/**
	 *  Returns the current value of the advancePlanCode property.
	 *  @return The value of the advancePlanCode property.
	 *  @see #setAdvancePlanCode
	 */
	@MetaData (size=6)	
	public String getAdvancePlanCode();
	
	/**
	 *  Sets a new value to the coveragePlanCode property.  
	 *  @param value New value for coveragePlanCode property.
	 *  @see #getCoveragePlanCode
	 */
	public void setCoveragePlanCode(String value);
	
	/**
	 *  Returns the current value of the coveragePlanCode property.
	 *  @return The value of the coveragePlanCode property.
	 *  @see #setCoveragePlanCode
	 */
	@MetaData (size=6)	
	public String getCoveragePlanCode();
	
	/**
	 *  Sets a new value to the basisAmount property.  
	 *  @param value New value for basisAmount property.
	 *  @see #getBasisAmount
	 */
	public void setBasisAmount(Double value);
	
	/**
	 *  Returns the current value of the basisAmount property.
	 *  @return The value of the basisAmount property.
	 *  @see #setBasisAmount
	 */
	@MetaData (size=13, scale=2)
	public Double getBasisAmount();
	
	/**
	 *  Sets a new value to the originalTrxCode property.  
	 *  @param value New value for originalTrxCode property.
	 *  @see #getOriginalTrxCode
	 */
	public void setOriginalTrxCode(String value);
	
	/**
	 *  Returns the current value of the originalTrxCode property.
	 *  @return The value of the originalTrxCode property.
	 *  @see #setOriginalTrxCode
	 */
	@MetaData (size=4)	
	public String getOriginalTrxCode();
	
	/**
	 *  Sets a new value to the policyDuration property.  
	 *  @param value New value for policyDuration property.
	 *  @see #getPolicyDuration
	 */
	public void setPolicyDuration(Integer value);
	
	/**
	 *  Returns the current value of the policyDuration property.
	 *  @return The value of the policyDuration property.
	 *  @see #setPolicyDuration
	 */
	@MetaData (size=4)	
	public Integer getPolicyDuration();
	
	/**
	 *  Sets a new value to the retainAmtOffset property.  
	 *  @param value New value for retainAmtOffset property.
	 *  @see #getRetainAmtOffset
	 */
	public void setRetainAmtOffset(Double value);
	
	/**
	 *  Returns the current value of the retainAmtOffset property.
	 *  @return The value of the retainAmtOffset property.
	 *  @see #setRetainAmtOffset
	 */
	@MetaData (size=13, scale=2)
	public Double getRetainAmtOffset();
	
	/**
	 *  Sets a new value to the commCalcRule property.  
	 *  @param value New value for commCalcRule property.
	 *  @see #getCommCalcRule
	 */
	public void setCommCalcRule(String value);
	
	/**
	 *  Returns the current value of the commCalcRule property.
	 *  @return The value of the commCalcRule property.
	 *  @see #setCommCalcRule
	 */
	@MetaData (size=1)	
	public String getCommCalcRule();
	
	/**
	 *  Sets a new value to the commPctSplit property.  
	 *  @param value New value for commPctSplit property.
	 *  @see #getCommPctSplit
	 */
	public void setCommPctSplit(Double value);
	
	/**
	 *  Returns the current value of the commPctSplit property.
	 *  @return The value of the commPctSplit property.
	 *  @see #setCommPctSplit
	 */
	@MetaData (size=7, scale=2)
	public Double getCommPctSplit();
	
	/**
	 *  Sets a new value to the commissionSource property.  
	 *  @param value New value for commissionSource property.
	 *  @see #getCommissionSource
	 */
	public void setCommissionSource(String value);
	
	/**
	 *  Returns the current value of the commissionSource property.
	 *  @return The value of the commissionSource property.
	 *  @see #setCommissionSource
	 */
	@MetaData (size=1)	
	public String getCommissionSource();
	
	/**
	 *  Sets a new value to the commissionMethod property.  
	 *  @param value New value for commissionMethod property.
	 *  @see #getCommissionMethod
	 */
	public void setCommissionMethod(String value);
	
	/**
	 *  Returns the current value of the commissionMethod property.
	 *  @return The value of the commissionMethod property.
	 *  @see #setCommissionMethod
	 */
	@MetaData (size=1)	
	public String getCommissionMethod();
	
	/**
	 *  Sets a new value to the pctPdNumMonPd property.  
	 *  @param value New value for pctPdNumMonPd property.
	 *  @see #getPctPdNumMonPd
	 */
	public void setPctPdNumMonPd(Double value);
	
	/**
	 *  Returns the current value of the pctPdNumMonPd property.
	 *  @return The value of the pctPdNumMonPd property.
	 *  @see #setPctPdNumMonPd
	 */
	@MetaData (size=7, scale=2)
	public Double getPctPdNumMonPd();
	
	/**
	 *  Sets a new value to the pctMonUseCode property.  
	 *  @param value New value for pctMonUseCode property.
	 *  @see #getPctMonUseCode
	 */
	public void setPctMonUseCode(String value);
	
	/**
	 *  Returns the current value of the pctMonUseCode property.
	 *  @return The value of the pctMonUseCode property.
	 *  @see #setPctMonUseCode
	 */
	@MetaData (size=1)	
	public String getPctMonUseCode();
	
	/**
	 *  Sets a new value to the premiumAmount property.  
	 *  @param value New value for premiumAmount property.
	 *  @see #getPremiumAmount
	 */
	public void setPremiumAmount(Double value);
	
	/**
	 *  Returns the current value of the premiumAmount property.
	 *  @return The value of the premiumAmount property.
	 *  @see #setPremiumAmount
	 */
	@MetaData (size=13, scale=2)
	public Double getPremiumAmount();
	
	/**
	 *  Sets a new value to the paymentSource property.  
	 *  @param value New value for paymentSource property.
	 *  @see #getPaymentSource
	 */
	public void setPaymentSource(String value);
	
	/**
	 *  Returns the current value of the paymentSource property.
	 *  @return The value of the paymentSource property.
	 *  @see #setPaymentSource
	 */
	@MetaData (size=2)	
	public String getPaymentSource();
	
	/**
	 *  Sets a new value to the commissionRate property.  
	 *  @param value New value for commissionRate property.
	 *  @see #getCommissionRate
	 */
	public void setCommissionRate(Double value);
	
	/**
	 *  Returns the current value of the commissionRate property.
	 *  @return The value of the commissionRate property.
	 *  @see #setCommissionRate
	 */
	@MetaData (size=13, scale=5)
	public Double getCommissionRate();
	
	/**
	 *  Sets a new value to the entryDefCode property.  
	 *  @param value New value for entryDefCode property.
	 *  @see #getEntryDefCode
	 */
	public void setEntryDefCode(String value);
	
	/**
	 *  Returns the current value of the entryDefCode property.
	 *  @return The value of the entryDefCode property.
	 *  @see #setEntryDefCode
	 */
	@MetaData (size=1)	
	public String getEntryDefCode();
	
	/**
	 *  Sets a new value to the amountPaid property.  
	 *  @param value New value for amountPaid property.
	 *  @see #getAmountPaid
	 */
	public void setAmountPaid(Double value);
	
	/**
	 *  Returns the current value of the amountPaid property.
	 *  @return The value of the amountPaid property.
	 *  @see #setAmountPaid
	 */
	@MetaData (size=13, scale=2)
	public Double getAmountPaid();
	
	/**
	 *  Sets a new value to the revertCode property.  
	 *  @param value New value for revertCode property.
	 *  @see #getRevertCode
	 */
	public void setRevertCode(String value);
	
	/**
	 *  Returns the current value of the revertCode property.
	 *  @return The value of the revertCode property.
	 *  @see #setRevertCode
	 */
	@MetaData (size=1)	
	public String getRevertCode();
	
	/**
	 *  Sets a new value to the paymentAccount property.  
	 *  @param value New value for paymentAccount property.
	 *  @see #getPaymentAccount
	 */
	public void setPaymentAccount(String value);
	
	/**
	 *  Returns the current value of the paymentAccount property.
	 *  @return The value of the paymentAccount property.
	 *  @see #setPaymentAccount
	 */
	@MetaData (size=2)	
	public String getPaymentAccount();
	
	/**
	 *  Sets a new value to the paidAgtRoleCd property.  
	 *  @param value New value for paidAgtRoleCd property.
	 *  @see #getPaidAgtRoleCd
	 */
	public void setPaidAgtRoleCd(String value);
	
	/**
	 *  Returns the current value of the paidAgtRoleCd property.
	 *  @return The value of the paidAgtRoleCd property.
	 *  @see #setPaidAgtRoleCd
	 */
	@MetaData (size=2)	
	public String getPaidAgtRoleCd();
	
	/**
	 *  Sets a new value to the paidAgentProfile property.  
	 *  @param value New value for paidAgentProfile property.
	 *  @see #getPaidAgentProfile
	 */
	public void setPaidAgentProfile(String value);
	
	/**
	 *  Returns the current value of the paidAgentProfile property.
	 *  @return The value of the paidAgentProfile property.
	 *  @see #setPaidAgentProfile
	 */
	@MetaData (size=3)	
	public String getPaidAgentProfile();
	
	/**
	 *  Sets a new value to the paySubordAgent property.  
	 *  @param value New value for paySubordAgent property.
	 *  @see #getPaySubordAgent
	 */
	public void setPaySubordAgent(String value);
	
	/**
	 *  Returns the current value of the paySubordAgent property.
	 *  @return The value of the paySubordAgent property.
	 *  @see #setPaySubordAgent
	 */
	@MetaData (size=13)	
	public String getPaySubordAgent();
	
	/**
	 *  Sets a new value to the paySubordLevel property.  
	 *  @param value New value for paySubordLevel property.
	 *  @see #getPaySubordLevel
	 */
	public void setPaySubordLevel(Integer value);
	
	/**
	 *  Returns the current value of the paySubordLevel property.
	 *  @return The value of the paySubordLevel property.
	 *  @see #setPaySubordLevel
	 */
	@MetaData (size=4)	
	public Integer getPaySubordLevel();
	
	/**
	 *  Sets a new value to the referralFeeInd property.  
	 *  @param value New value for referralFeeInd property.
	 *  @see #getReferralFeeInd
	 */
	public void setReferralFeeInd(String value);
	
	/**
	 *  Returns the current value of the referralFeeInd property.
	 *  @return The value of the referralFeeInd property.
	 *  @see #setReferralFeeInd
	 */
	@MetaData (size=1)	
	public String getReferralFeeInd();
	
	/**
	 *  Sets a new value to the holdCode property.  
	 *  @param value New value for holdCode property.
	 *  @see #getHoldCode
	 */
	public void setHoldCode(String value);
	
	/**
	 *  Returns the current value of the holdCode property.
	 *  @return The value of the holdCode property.
	 *  @see #setHoldCode
	 */
	@MetaData (size=1)	
	public String getHoldCode();
	
	/**
	 *  Sets a new value to the recoupmentDte property.  
	 *  @param value New value for recoupmentDte property.
	 *  @see #getRecoupmentDte
	 */
	public void setRecoupmentDate(Date value);
	
	/**
	 *  Returns the current value of the recoupmentDte property.
	 *  @return The value of the recoupmentDte property.
	 *  @see #setRecoupmentDte
	 */
	public Date getRecoupmentDate();
	
	/**
	 *  Sets a new value to the surrenderedComm property.  
	 *  @param value New value for surrenderedComm property.
	 *  @see #getSurrenderedComm
	 */
	public void setSurrenderedComm(Double value);
	
	/**
	 *  Returns the current value of the surrenderedComm property.
	 *  @return The value of the surrenderedComm property.
	 *  @see #setSurrenderedComm
	 */
	@MetaData (size=13, scale=2)
	public Double getSurrenderedComm();
	
	/**
	 *  Sets a new value to the acctgGenerInd property.  
	 *  @param value New value for acctgGenerInd property.
	 *  @see #getAcctgGenerInd
	 */
	public void setAcctgGenerInd(String value);
	
	/**
	 *  Returns the current value of the acctgGenerInd property.
	 *  @return The value of the acctgGenerInd property.
	 *  @see #setAcctgGenerInd
	 */
	@MetaData (size=1)	
	public String getAcctgGenerInd();
	
	/**
	 *  Sets a new value to the deductionOccur property.  
	 *  @param value New value for deductionOccur property.
	 *  @see #getDeductionOccur
	 */
	public void setDeductionOccur(Integer value);
	
	/**
	 *  Returns the current value of the deductionOccur property.
	 *  @return The value of the deductionOccur property.
	 *  @see #setDeductionOccur
	 */
	@MetaData (size=4)	
	public Integer getDeductionOccur();
	
	/**
	 *  Sets a new value to the miscDescription property.  
	 *  @param value New value for miscDescription property.
	 *  @see #getMiscDescription
	 */
	public void setMiscDescription(String value);
	
	/**
	 *  Returns the current value of the miscDescription property.
	 *  @return The value of the miscDescription property.
	 *  @see #setMiscDescription
	 */
	@MetaData (size=40)	
	public String getMiscDescription();
	
	/**
	 *  Sets a new value to the accountNumber property.  
	 *  @param value New value for accountNumber property.
	 *  @see #getAccountNumber
	 */
	public void setAccountNumber(String value);
	
	/**
	 *  Returns the current value of the accountNumber property.
	 *  @return The value of the accountNumber property.
	 *  @see #setAccountNumber
	 */
	@MetaData (size=11)	
	public String getAccountNumber();
	
	/**
	 *  Sets a new value to the checkDate property.  
	 *  @param value New value for checkDate property.
	 *  @see #getCheckDate
	 */
	public void setCheckDate(Date value);
	
	/**
	 *  Returns the current value of the checkDate property.
	 *  @return The value of the checkDate property.
	 *  @see #setCheckDate
	 */
	public Date getCheckDate();
	
	/**
	 *  Sets a new value to the checkNumber property.  
	 *  @param value New value for checkNumber property.
	 *  @see #getCheckNumber
	 */
	public void setCheckNumber(Integer value);
	
	/**
	 *  Returns the current value of the checkNumber property.
	 *  @return The value of the checkNumber property.
	 *  @see #setCheckNumber
	 */
	@MetaData (size=8)	
	public Integer getCheckNumber();
	
	/**
	 *  Sets a new value to the debitCreditCode property.  
	 *  @param value New value for debitCreditCode property.
	 *  @see #getDebitCreditCode
	 */
	public void setDebitCreditCode(String value);
	
	/**
	 *  Returns the current value of the debitCreditCode property.
	 *  @return The value of the debitCreditCode property.
	 *  @see #setDebitCreditCode
	 */
	@MetaData (size=1)	
	public String getDebitCreditCode();
	
	/**
	 *  Sets a new value to the initialAdvAmt property.  
	 *  @param value New value for initialAdvAmt property.
	 *  @see #getInitialAdvAmt
	 */
	public void setInitialAdvAmt(Double value);
	
	/**
	 *  Returns the current value of the initialAdvAmt property.
	 *  @return The value of the initialAdvAmt property.
	 *  @see #setInitialAdvAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getInitialAdvAmt();
	
	/**
	 *  Sets a new value to the offsetRecoupTot property.  
	 *  @param value New value for offsetRecoupTot property.
	 *  @see #getOffsetRecoupTot
	 */
	public void setOffsetRecoupTot(Double value);
	
	/**
	 *  Returns the current value of the offsetRecoupTot property.
	 *  @return The value of the offsetRecoupTot property.
	 *  @see #setOffsetRecoupTot
	 */
	@MetaData (size=13, scale=2)
	public Double getOffsetRecoupTot();
	
	/**
	 *  Sets a new value to the schedRecoupDate property.  
	 *  @param value New value for schedRecoupDate property.
	 *  @see #getSchedRecoupDate
	 */
	public void setSchedRecoupDate(Date value);
	
	/**
	 *  Returns the current value of the schedRecoupDate property.
	 *  @return The value of the schedRecoupDate property.
	 *  @see #setSchedRecoupDate
	 */
	public Date getSchedRecoupDate();
	
	/**
	 *  Sets a new value to the advanceToDate property.  
	 *  @param value New value for advanceToDate property.
	 *  @see #getAdvanceToDate
	 */
	public void setAdvanceToDate(Date value);
	
	/**
	 *  Returns the current value of the advanceToDate property.
	 *  @return The value of the advanceToDate property.
	 *  @see #setAdvanceToDate
	 */
	public Date getAdvanceToDate();
	
	/**
	 *  Sets a new value to the userArea1 property.  
	 *  @param value New value for userArea1 property.
	 *  @see #getUserArea1
	 */
	public void setUserArea1(String value);
	
	/**
	 *  Returns the current value of the userArea1 property.
	 *  @return The value of the userArea1 property.
	 *  @see #setUserArea1
	 */
	@MetaData (size=60)	
	public String getUserArea1();
	
	/**
	 *  Sets a new value to the advEffectDate property.  
	 *  @param value New value for advEffectDate property.
	 *  @see #getAdvEffectDate
	 */
	public void setAdvEffectDate(Date value);
	
	/**
	 *  Returns the current value of the advEffectDate property.
	 *  @return The value of the advEffectDate property.
	 *  @see #setAdvEffectDate
	 */
	public Date getAdvEffectDate();
	
	/**
	 *  Sets a new value to the expAllCalcRule property.  
	 *  @param value New value for expAllCalcRule property.
	 *  @see #getExpAllCalcRule
	 */
	public void setExpAllCalcRule(String value);
	
	/**
	 *  Returns the current value of the expAllCalcRule property.
	 *  @return The value of the expAllCalcRule property.
	 *  @see #setExpAllCalcRule
	 */
	@MetaData (size=1)	
	public String getExpAllCalcRule();
	
	/**
	 *  Sets a new value to the fundNumber property.  
	 *  @param value New value for fundNumber property.
	 *  @see #getFundNumber
	 */
	public void setFundNumber(String value);
	
	/**
	 *  Returns the current value of the fundNumber property.
	 *  @return The value of the fundNumber property.
	 *  @see #setFundNumber
	 */
	@MetaData (size=3)	
	public String getFundNumber();
	
	/**
	 *  Sets a new value to the prodPctSplit property.  
	 *  @param value New value for prodPctSplit property.
	 *  @see #getProdPctSplit
	 */
	public void setProdPctSplit(String value);
	
	/**
	 *  Returns the current value of the prodPctSplit property.
	 *  @return The value of the prodPctSplit property.
	 *  @see #setProdPctSplit
	 */
	@MetaData (size=3)	
	public String getProdPctSplit();
	
	/**
	 *  Sets a new value to the abcValuationMthd property.  
	 *  @param value New value for abcValuationMthd property.
	 *  @see #getAbcValuationMthd
	 */
	public void setAbcValuationMthd(String value);
	
	/**
	 *  Returns the current value of the abcValuationMthd property.
	 *  @return The value of the abcValuationMthd property.
	 *  @see #setAbcValuationMthd
	 */
	@MetaData (size=1)	
	public String getAbcValuationMthd();
	
	/**
	 *  Sets a new value to the paymentFileCode property.  
	 *  @param value New value for paymentFileCode property.
	 *  @see #getPaymentFileCode
	 */
	public void setPaymentFileCode(Integer value);
	
	/**
	 *  Returns the current value of the paymentFileCode property.
	 *  @return The value of the paymentFileCode property.
	 *  @see #setPaymentFileCode
	 */
	@MetaData (size=7)	
	public Integer getPaymentFileCode();
//	
//	/**
//	 *  Sets a new value to the paymentEffecDate property.  
//	 *  @param value New value for paymentEffecDate property.
//	 *  @see #getPaymentEffecDate
//	 */
//	public void setPaymentEffecDate(Date value);
//	
//	/**
//	 *  Returns the current value of the paymentEffecDate property.
//	 *  @return The value of the paymentEffecDate property.
//	 *  @see #setPaymentEffecDate
//	 */
//	public Date getPaymentEffecDate();
//	
	/**
	 *  Sets a new value to the tradePtnrIdNum property.  
	 *  @param value New value for tradePtnrIdNum property.
	 *  @see #getTradePtnrIdNum
	 */
	public void setTradePtnrIdNum(String value);
	
	/**
	 *  Returns the current value of the tradePtnrIdNum property.
	 *  @return The value of the tradePtnrIdNum property.
	 *  @see #setTradePtnrIdNum
	 */
	@MetaData (size=20)	
	public String getTradePtnrIdNum();
	
	/**
	 *  Sets a new value to the clrngHouseName property.  
	 *  @param value New value for clrngHouseName property.
	 *  @see #getClrngHouseName
	 */
	public void setClrngHouseName(String value);
	
	/**
	 *  Returns the current value of the clrngHouseName property.
	 *  @return The value of the clrngHouseName property.
	 *  @see #setClrngHouseName
	 */
	@MetaData (size=30)	
	public String getClrngHouseName();
	
	/**
	 *  Sets a new value to the tradePtnrCtlNum property.  
	 *  @param value New value for tradePtnrCtlNum property.
	 *  @see #getTradePtnrCtlNum
	 */
	public void setTradePtnrCtlNum(String value);
	
	/**
	 *  Returns the current value of the tradePtnrCtlNum property.
	 *  @return The value of the tradePtnrCtlNum property.
	 *  @see #setTradePtnrCtlNum
	 */
	@MetaData (size=30)	
	public String getTradePtnrCtlNum();
	
	/**
	 *  Sets a new value to the clrngHousCtlNum property.  
	 *  @param value New value for clrngHousCtlNum property.
	 *  @see #getClrngHousCtlNum
	 */
	public void setClrngHousCtlNum(String value);
	
	/**
	 *  Returns the current value of the clrngHousCtlNum property.
	 *  @return The value of the clrngHousCtlNum property.
	 *  @see #setClrngHousCtlNum
	 */
	@MetaData (size=30)	
	public String getClrngHousCtlNum();
	
	/**
	 *  Sets a new value to the distrCustActNum property.  
	 *  @param value New value for distrCustActNum property.
	 *  @see #getDistrCustActNum
	 */
	public void setDistrCustActNum(String value);
	
	/**
	 *  Returns the current value of the distrCustActNum property.
	 *  @return The value of the distrCustActNum property.
	 *  @see #setDistrCustActNum
	 */
	@MetaData (size=30)	
	public String getDistrCustActNum();
	
	/**
	 *  Sets a new value to the distrTrxIdNum property.  
	 *  @param value New value for distrTrxIdNum property.
	 *  @see #getDistrTrxIdNum
	 */
	public void setDistrTrxIdNum(String value);
	
	/**
	 *  Returns the current value of the distrTrxIdNum property.
	 *  @return The value of the distrTrxIdNum property.
	 *  @see #setDistrTrxIdNum
	 */
	@MetaData (size=30)	
	public String getDistrTrxIdNum();
	
	/**
	 *  Sets a new value to the applCtlNum property.  
	 *  @param value New value for applCtlNum property.
	 *  @see #getApplCtlNum
	 */
	public void setApplCtlNum(String value);
	
	/**
	 *  Returns the current value of the applCtlNum property.
	 *  @return The value of the applCtlNum property.
	 *  @see #setApplCtlNum
	 */
	@MetaData (size=20)	
	public String getApplCtlNum();
	
	/**
	 *  Sets a new value to the planEffDate property.  
	 *  @param value New value for planEffDate property.
	 *  @see #getPlanEffDate
	 */
	public void setPlanEffDate(Date value);
	
	/**
	 *  Returns the current value of the planEffDate property.
	 *  @return The value of the planEffDate property.
	 *  @see #setPlanEffDate
	 */
	public Date getPlanEffDate();
	
	/**
	 *  Sets a new value to the undrAcceptDate property.  
	 *  @param value New value for undrAcceptDate property.
	 *  @see #getUndrAcceptDate
	 */
	public void setUndrAcceptDate(Date value);
	
	/**
	 *  Returns the current value of the undrAcceptDate property.
	 *  @return The value of the undrAcceptDate property.
	 *  @see #setUndrAcceptDate
	 */
	public Date getUndrAcceptDate();
	
	/**
	 *  Sets a new value to the planName property.  
	 *  @param value New value for planName property.
	 *  @see #getPlanName
	 */
	public void setPlanName(String value);
	
	/**
	 *  Returns the current value of the planName property.
	 *  @return The value of the planName property.
	 *  @see #setPlanName
	 */
	@MetaData (size=80)	
	public String getPlanName();
	
	/**
	 *  Sets a new value to the planStateCode property.  
	 *  @param value New value for planStateCode property.
	 *  @see #getPlanStateCode
	 */
	public void setPlanStateCode(String value);
	
	/**
	 *  Returns the current value of the planStateCode property.
	 *  @return The value of the planStateCode property.
	 *  @see #setPlanStateCode
	 */
	@MetaData (size=3)	
	public String getPlanStateCode();
	
	/**
	 *  Sets a new value to the commOptionCode property.  
	 *  @param value New value for commOptionCode property.
	 *  @see #getCommOptionCode
	 */
	public void setCommOptionCode(String value);
	
	/**
	 *  Returns the current value of the commOptionCode property.
	 *  @return The value of the commOptionCode property.
	 *  @see #setCommOptionCode
	 */
	@MetaData (size=4)	
	public String getCommOptionCode();
	
	/**
	 *  Sets a new value to the bandedTotPrem property.  
	 *  @param value New value for bandedTotPrem property.
	 *  @see #getBandedTotPrem
	 */
	public void setBandedTotPrem(Double value);
	
	/**
	 *  Returns the current value of the bandedTotPrem property.
	 *  @return The value of the bandedTotPrem property.
	 *  @see #setBandedTotPrem
	 */
	@MetaData (size=13, scale=2)
	public Double getBandedTotPrem();
	
	/**
	 *  Sets a new value to the admnClassCode property.  
	 *  @param value New value for admnClassCode property.
	 *  @see #getAdmnClassCode
	 */
	public void setAdmnClassCode(String value);
	
	/**
	 *  Returns the current value of the admnClassCode property.
	 *  @return The value of the admnClassCode property.
	 *  @see #setAdmnClassCode
	 */
	@MetaData (size=2)	
	public String getAdmnClassCode();
	
	/**
	 *  Sets a new value to the admnPostNumber property.  
	 *  @param value New value for admnPostNumber property.
	 *  @see #getAdmnPostNumber
	 */
	public void setAdmnPostNumber(String value);
	
	/**
	 *  Returns the current value of the admnPostNumber property.
	 *  @return The value of the admnPostNumber property.
	 *  @see #setAdmnPostNumber
	 */
	@MetaData (size=12)	
	public String getAdmnPostNumber();
	
	/**
	 *  Sets a new value to the regionNumber property.  
	 *  @param value New value for regionNumber property.
	 *  @see #getRegionNumber
	 */
	public void setRegionNumber(String value);
	
	/**
	 *  Returns the current value of the regionNumber property.
	 *  @return The value of the regionNumber property.
	 *  @see #setRegionNumber
	 */
	@MetaData (size=5)	
	public String getRegionNumber();
	
	/**
	 *  Sets a new value to the waccIndicator property.  
	 *  @param value New value for waccIndicator property.
	 *  @see #getWaccIndicator
	 */
	public void setWaccIndicator(String value);
	
	/**
	 *  Returns the current value of the waccIndicator property.
	 *  @return The value of the waccIndicator property.
	 *  @see #setWaccIndicator
	 */
	@MetaData (size=1)	
	public String getWaccIndicator();
	
	/**
	 *  Sets a new value to the contractType property.  
	 *  @param value New value for contractType property.
	 *  @see #getContractType
	 */
	public void setContractType(String value);
	
	/**
	 *  Returns the current value of the contractType property.
	 *  @return The value of the contractType property.
	 *  @see #setContractType
	 */
	@MetaData (size=6)	
	public String getContractType();
	
	/**
	 *  Sets a new value to the billingIndicator property.  
	 *  @param value New value for billingIndicator property.
	 *  @see #getBillingIndicator
	 */
	public void setBillingIndicator(String value);
	
	/**
	 *  Returns the current value of the billingIndicator property.
	 *  @return The value of the billingIndicator property.
	 *  @see #setBillingIndicator
	 */
	@MetaData (size=1)	
	public String getBillingIndicator();
	
	/**
	 *  Sets a new value to the billingClientNum property.  
	 *  @param value New value for billingClientNum property.
	 *  @see #getBillingClientNum
	 */
	public void setBillingClientNum(String value);
	
	/**
	 *  Returns the current value of the billingClientNum property.
	 *  @return The value of the billingClientNum property.
	 *  @see #setBillingClientNum
	 */
	@MetaData (size=15)	
	public String getBillingClientNum();
	
	/**
	 *  Sets a new value to the ficaInd property.  
	 *  @param value New value for ficaInd property.
	 *  @see #getFicaInd
	 */
	public void setFicaInd(String value);
	
	/**
	 *  Returns the current value of the ficaInd property.
	 *  @return The value of the ficaInd property.
	 *  @see #setFicaInd
	 */
	@MetaData (size=1)	
	public String getFicaInd();
	
	/**
	 *  Sets a new value to the translNumber property.  
	 *  @param value New value for translNumber property.
	 *  @see #getTranslNumber
	 */
	public void setTranslNumber(String value);
	
	/**
	 *  Returns the current value of the translNumber property.
	 *  @return The value of the translNumber property.
	 *  @see #setTranslNumber
	 */
	@MetaData (size=12)	
	public String getTranslNumber();
	
	/**
	 *  Sets a new value to the planId property.  
	 *  @param value New value for planId property.
	 *  @see #getPlanId
	 */
	public void setPlanId(String value);
	
	/**
	 *  Returns the current value of the planId property.
	 *  @return The value of the planId property.
	 *  @see #setPlanId
	 */
	@MetaData (size=15)	
	public String getPlanId();
	
	/**
	 *  Sets a new value to the planFirstPremDt property.  
	 *  @param value New value for planFirstPremDt property.
	 *  @see #getPlanFirstPremDt
	 */
	public void setPlanFirstPremDate(Date value);
	
	/**
	 *  Returns the current value of the planFirstPremDt property.
	 *  @return The value of the planFirstPremDt property.
	 *  @see #setPlanFirstPremDt
	 */
	public Date getPlanFirstPremDate();
	
	/**
	 *  Sets a new value to the ten35Ind property.  
	 *  @param value New value for ten35Ind property.
	 *  @see #getTen35Ind
	 */
	public void setTen35Ind(String value);
	
	/**
	 *  Returns the current value of the ten35Ind property.
	 *  @return The value of the ten35Ind property.
	 *  @see #setTen35Ind
	 */
	@MetaData (size=1)	
	public String getTen35Ind();
	
	/**
	 *  Sets a new value to the productType property.  
	 *  @param value New value for productType property.
	 *  @see #getProductType
	 */
	public void setProductType(String value);
	
	/**
	 *  Returns the current value of the productType property.
	 *  @return The value of the productType property.
	 *  @see #setProductType
	 */
	@MetaData (size=10)	
	public String getProductType();
	
	/**
	 *  Sets a new value to the positionTypeInd property.  
	 *  @param value New value for positionTypeInd property.
	 *  @see #getPositionTypeInd
	 */
	public void setPositionTypeInd(String value);
	
	/**
	 *  Returns the current value of the positionTypeInd property.
	 *  @return The value of the positionTypeInd property.
	 *  @see #setPositionTypeInd
	 */
	@MetaData (size=2)	
	public String getPositionTypeInd();
	
	/**
	 *  Sets a new value to the detCompElement property.  
	 *  @param value New value for detCompElement property.
	 *  @see #getDetCompElement
	 */
	public void setDetCompElement(String value);
	
	/**
	 *  Returns the current value of the detCompElement property.
	 *  @return The value of the detCompElement property.
	 *  @see #setDetCompElement
	 */
	@MetaData (size=6)	
	public String getDetCompElement();
	
	/**
	 *  Sets a new value to the detCompEleDesc property.  
	 *  @param value New value for detCompEleDesc property.
	 *  @see #getDetCompEleDesc
	 */
	public void setDetCompEleDesc(String value);
	
	/**
	 *  Returns the current value of the detCompEleDesc property.
	 *  @return The value of the detCompEleDesc property.
	 *  @see #setDetCompEleDesc
	 */
	@MetaData (size=6)	
	public String getDetCompEleDesc();
	
	/**
	 *  Sets a new value to the vestingPercent property.  
	 *  @param value New value for vestingPercent property.
	 *  @see #getVestingPercent
	 */
	public void setVestingPercent(Double value);
	
	/**
	 *  Returns the current value of the vestingPercent property.
	 *  @return The value of the vestingPercent property.
	 *  @see #setVestingPercent
	 */
	@MetaData (size=13, scale=3)
	public Double getVestingPercent();
	
	/**
	 *  Sets a new value to the receiverId property.  
	 *  @param value New value for receiverId property.
	 *  @see #getReceiverId
	 */
	public void setReceiverId(String value);
	
	/**
	 *  Returns the current value of the receiverId property.
	 *  @return The value of the receiverId property.
	 *  @see #setReceiverId
	 */
	@MetaData (size=10)	
	public String getReceiverId();
	
	/**
	 *  Sets a new value to the assigneeTaxId property.  
	 *  @param value New value for assigneeTaxId property.
	 *  @see #getAssigneeTaxId
	 */
	public void setAssigneeTaxId(String value);
	
	/**
	 *  Returns the current value of the assigneeTaxId property.
	 *  @return The value of the assigneeTaxId property.
	 *  @see #setAssigneeTaxId
	 */
	@MetaData (size=16)	
	public String getAssigneeTaxId();
	
	/**
	 *  Sets a new value to the decreaseTaxInc property.  
	 *  @param value New value for decreaseTaxInc property.
	 *  @see #getDecreaseTaxInc
	 */
	public void setDecreaseTaxInc(String value);
	
	/**
	 *  Returns the current value of the decreaseTaxInc property.
	 *  @return The value of the decreaseTaxInc property.
	 *  @see #setDecreaseTaxInc
	 */
	@MetaData (size=1)	
	public String getDecreaseTaxInc();
	
	/**
	 *  Sets a new value to the contraPremiumInd property.  
	 *  @param value New value for contraPremiumInd property.
	 *  @see #getContraPremiumInd
	 */
	public void setContraPremiumInd(String value);
	
	/**
	 *  Returns the current value of the contraPremiumInd property.
	 *  @return The value of the contraPremiumInd property.
	 *  @see #setContraPremiumInd
	 */
	@MetaData (size=1)	
	public String getContraPremiumInd();
	
	/**
	 *  Sets a new value to the commRteVarCdeA property.  
	 *  @param value New value for commRteVarCdeA property.
	 *  @see #getCommRteVarCdeA
	 */
	public void setCommRteVarCdeA(String value);
	
	/**
	 *  Returns the current value of the commRteVarCdeA property.
	 *  @return The value of the commRteVarCdeA property.
	 *  @see #setCommRteVarCdeA
	 */
	@MetaData (size=2)	
	public String getCommRteVarCdeA();
	
	/**
	 *  Sets a new value to the commRteVarCdeB property.  
	 *  @param value New value for commRteVarCdeB property.
	 *  @see #getCommRteVarCdeB
	 */
	public void setCommRteVarCdeB(String value);
	
	/**
	 *  Returns the current value of the commRteVarCdeB property.
	 *  @return The value of the commRteVarCdeB property.
	 *  @see #setCommRteVarCdeB
	 */
	@MetaData (size=2)	
	public String getCommRteVarCdeB();
	
	/**
	 *  Sets a new value to the commRteVarCdeC property.  
	 *  @param value New value for commRteVarCdeC property.
	 *  @see #getCommRteVarCdeC
	 */
	public void setCommRteVarCdeC(String value);
	
	/**
	 *  Returns the current value of the commRteVarCdeC property.
	 *  @return The value of the commRteVarCdeC property.
	 *  @see #setCommRteVarCdeC
	 */
	@MetaData (size=2)	
	public String getCommRteVarCdeC();
	
	
	public void setNsfIndicator(String value);
	@MetaData (size=1)	
	public String getNsfIndicator();
	

}
