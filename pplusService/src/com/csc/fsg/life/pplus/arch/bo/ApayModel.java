package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;


import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the APAY table.
**/
public interface ApayModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCd property.  
	 *  @param value New value for companyCd property.
	 *  @see #getCompanyCd
	 */
	public void setCompanyCd(String value);
	
	/**
	 *  Returns the current value of the companyCd property.
	 *  @return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	@MetaData (size=3)	
	public String getCompanyCd();
	
	/**
	 *  Sets a new value to the paidAgentId property.  
	 *  @param value New value for paidAgentId property.
	 *  @see #getPaidAgentId
	 */
	public void setPaidAgentId(String value);
	
	/**
	 *  Returns the current value of the paidAgentId property.
	 *  @return The value of the paidAgentId property.
	 *  @see #setPaidAgentId
	 */
	@MetaData (size=10)	
	public String getPaidAgentId();
	
	/**
	 *  Sets a new value to the processDtR property.  
	 *  @param value New value for processDtR property.
	 *  @see #getProcessDtR
	 */
	public void setProcessDtR(Date value);
	
	/**
	 *  Returns the current value of the processDtR property.
	 *  @return The value of the processDtR property.
	 *  @see #setProcessDtR
	 */
	@MetaData (size=10)	
	public Date getProcessDtR();
	
	/**
	 *  Sets a new value to the effDtR property.  
	 *  @param value New value for effDtR property.
	 *  @see #getEffDtR
	 */
	public void setEffDtR(Date value);
	
	/**
	 *  Returns the current value of the effDtR property.
	 *  @return The value of the effDtR property.
	 *  @see #setEffDtR
	 */
	public Date getEffDtR();
	
	/**
	 *  Sets a new value to the policyNum property.  
	 *  @param value New value for policyNum property.
	 *  @see #getPolicyNum
	 */
	public void setPolicyNum(String value);
	
	/**
	 *  Returns the current value of the policyNum property.
	 *  @return The value of the policyNum property.
	 *  @see #setPolicyNum
	 */
	@MetaData (size=15)	
	public String getPolicyNum();
	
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
	 *  Sets a new value to the paidAgentLevel property.  
	 *  @param value New value for paidAgentLevel property.
	 *  @see #getPaidAgentLevel
	 */
	public void setPaidAgentLevel(String value);
	
	/**
	 *  Returns the current value of the paidAgentLevel property.
	 *  @return The value of the paidAgentLevel property.
	 *  @see #setPaidAgentLevel
	 */
	@MetaData (size=2)	
	public String getPaidAgentLevel();
	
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
	 *  Sets a new value to the dtProcessed property.  
	 *  @param value New value for dtProcessed property.
	 *  @see #getDtProcessed
	 */
	public void setDtProcessed(Integer value);
	
	/**
	 *  Returns the current value of the dtProcessed property.
	 *  @return The value of the dtProcessed property.
	 *  @see #setDtProcessed
	 */
	@MetaData (size=9)	
	public Integer getDtProcessed();
	
	/**
	 *  Sets a new value to the timeProcessed property.  
	 *  @param value New value for timeProcessed property.
	 *  @see #getTimeProcessed
	 */
	public void setTimeProcessed(Integer value);
	
	/**
	 *  Returns the current value of the timeProcessed property.
	 *  @return The value of the timeProcessed property.
	 *  @see #setTimeProcessed
	 */
	@MetaData (size=9)	
	public Integer getTimeProcessed();
	
	/**
	 *  Sets a new value to the writAgtRoleCd property.  
	 *  @param value New value for writAgtRoleCd property.
	 *  @see #getWritAgtRoleCd
	 */
	public void setWritAgtRoleCd(String value);
	
	/**
	 *  Returns the current value of the writAgtRoleCd property.
	 *  @return The value of the writAgtRoleCd property.
	 *  @see #setWritAgtRoleCd
	 */
	@MetaData (size=2)	
	public String getWritAgtRoleCd();
	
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
	 *  Sets a new value to the payDescription property.  
	 *  @param value New value for payDescription property.
	 *  @see #getPayDescription
	 */
	public void setPayDescription(String value);
	
	/**
	 *  Returns the current value of the payDescription property.
	 *  @return The value of the payDescription property.
	 *  @see #setPayDescription
	 */
	@MetaData (size=100)	
	public String getPayDescription();
	
	/**
	 *  Sets a new value to the originalTrxCd property.  
	 *  @param value New value for originalTrxCd property.
	 *  @see #getOriginalTrxCd
	 */
	public void setOriginalTrxCd(String value);
	
	/**
	 *  Returns the current value of the originalTrxCd property.
	 *  @return The value of the originalTrxCd property.
	 *  @see #setOriginalTrxCd
	 */
	@MetaData (size=4)	
	public String getOriginalTrxCd();
	
	/**
	 *  Sets a new value to the originatorCd property.  
	 *  @param value New value for originatorCd property.
	 *  @see #getOriginatorCd
	 */
	public void setOriginatorCd(String value);
	
	/**
	 *  Returns the current value of the originatorCd property.
	 *  @return The value of the originatorCd property.
	 *  @see #setOriginatorCd
	 */
	@MetaData (size=8)	
	public String getOriginatorCd();
	
	/**
	 *  Sets a new value to the issDtR property.  
	 *  @param value New value for issDtR property.
	 *  @see #getIssDtR
	 */
	public void setIssDtR(Date value);
	
	/**
	 *  Returns the current value of the issDtR property.
	 *  @return The value of the issDtR property.
	 *  @see #setIssDtR
	 */
	@MetaData (size=10)	
	public Date getIssDtR();
	
	/**
	 *  Sets a new value to the statCompanyCd property.  
	 *  @param value New value for statCompanyCd property.
	 *  @see #getStatCompanyCd
	 */
	public void setStatCompanyCd(String value);
	
	/**
	 *  Returns the current value of the statCompanyCd property.
	 *  @return The value of the statCompanyCd property.
	 *  @see #setStatCompanyCd
	 */
	@MetaData (size=3)	
	public String getStatCompanyCd();
	
	/**
	 *  Sets a new value to the distributorNum property.  
	 *  @param value New value for distributorNum property.
	 *  @see #getDistributorNum
	 */
	public void setDistributorNum(String value);
	
	/**
	 *  Returns the current value of the distributorNum property.
	 *  @return The value of the distributorNum property.
	 *  @see #setDistributorNum
	 */
	@MetaData (size=6)	
	public String getDistributorNum();
	
	/**
	 *  Sets a new value to the agencyNum property.  
	 *  @param value New value for agencyNum property.
	 *  @see #getAgencyNum
	 */
	public void setAgencyNum(String value);
	
	/**
	 *  Returns the current value of the agencyNum property.
	 *  @return The value of the agencyNum property.
	 *  @see #setAgencyNum
	 */
	@MetaData (size=6)	
	public String getAgencyNum();
	
	/**
	 *  Sets a new value to the advancePlanCd property.  
	 *  @param value New value for advancePlanCd property.
	 *  @see #getAdvancePlanCd
	 */
	public void setAdvancePlanCd(String value);
	
	/**
	 *  Returns the current value of the advancePlanCd property.
	 *  @return The value of the advancePlanCd property.
	 *  @see #setAdvancePlanCd
	 */
	@MetaData (size=6)	
	public String getAdvancePlanCd();
	
	/**
	 *  Sets a new value to the retAmtOffset property.  
	 *  @param value New value for retAmtOffset property.
	 *  @see #getRetAmtOffset
	 */
	public void setRetAmtOffset(Double value);
	
	/**
	 *  Returns the current value of the retAmtOffset property.
	 *  @return The value of the retAmtOffset property.
	 *  @see #setRetAmtOffset
	 */
	@MetaData (size=13, scale=2)
	public Double getRetAmtOffset();
	
	/**
	 *  Sets a new value to the commCalcRul property.  
	 *  @param value New value for commCalcRul property.
	 *  @see #getCommCalcRul
	 */
	public void setCommCalcRul(String value);
	
	/**
	 *  Returns the current value of the commCalcRul property.
	 *  @return The value of the commCalcRul property.
	 *  @see #setCommCalcRul
	 */
	@MetaData (size=1)	
	public String getCommCalcRul();
	
	/**
	 *  Sets a new value to the fileCd property.  
	 *  @param value New value for fileCd property.
	 *  @see #getFileCd
	 */
	public void setFileCd(Integer value);
	
	/**
	 *  Returns the current value of the fileCd property.
	 *  @return The value of the fileCd property.
	 *  @see #setFileCd
	 */
	@MetaData (size=7)	
	public Integer getFileCd();
	
	/**
	 *  Sets a new value to the reversalCd property.  
	 *  @param value New value for reversalCd property.
	 *  @see #getReversalCd
	 */
	public void setReversalCd(String value);
	
	/**
	 *  Returns the current value of the reversalCd property.
	 *  @return The value of the reversalCd property.
	 *  @see #setReversalCd
	 */
	@MetaData (size=1)	
	public String getReversalCd();
	
	/**
	 *  Sets a new value to the agentFileCd property.  
	 *  @param value New value for agentFileCd property.
	 *  @see #getAgentFileCd
	 */
	public void setAgentFileCd(Integer value);
	
	/**
	 *  Returns the current value of the agentFileCd property.
	 *  @return The value of the agentFileCd property.
	 *  @see #setAgentFileCd
	 */
	@MetaData (size=11)	
	public Integer getAgentFileCd();
	
	/**
	 *  Sets a new value to the prodGroupCd property.  
	 *  @param value New value for prodGroupCd property.
	 *  @see #getProdGroupCd
	 */
	public void setProdGroupCd(String value);
	
	/**
	 *  Returns the current value of the prodGroupCd property.
	 *  @return The value of the prodGroupCd property.
	 *  @see #setProdGroupCd
	 */
	@MetaData (size=2)	
	public String getProdGroupCd();
	
	/**
	 *  Sets a new value to the commPctSplitA property.  
	 *  @param value New value for commPctSplitA property.
	 *  @see #getCommPctSplitA
	 */
	public void setCommPctSplitA(String value);
	
	/**
	 *  Returns the current value of the commPctSplitA property.
	 *  @return The value of the commPctSplitA property.
	 *  @see #setCommPctSplitA
	 */
	@MetaData (size=3)	
	public String getCommPctSplitA();
	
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
	 *  Sets a new value to the miscRptData1 property.  
	 *  @param value New value for miscRptData1 property.
	 *  @see #getMiscRptData1
	 */
	public void setMiscRptData1(String value);
	
	/**
	 *  Returns the current value of the miscRptData1 property.
	 *  @return The value of the miscRptData1 property.
	 *  @see #setMiscRptData1
	 */
	@MetaData (size=10)	
	public String getMiscRptData1();
	
	/**
	 *  Sets a new value to the miscRptData2 property.  
	 *  @param value New value for miscRptData2 property.
	 *  @see #getMiscRptData2
	 */
	public void setMiscRptData2(String value);
	
	/**
	 *  Returns the current value of the miscRptData2 property.
	 *  @return The value of the miscRptData2 property.
	 *  @see #setMiscRptData2
	 */
	@MetaData (size=10)	
	public String getMiscRptData2();
	
	/**
	 *  Sets a new value to the coveragePlanCd property.  
	 *  @param value New value for coveragePlanCd property.
	 *  @see #getCoveragePlanCd
	 */
	public void setCoveragePlanCd(String value);
	
	/**
	 *  Returns the current value of the coveragePlanCd property.
	 *  @return The value of the coveragePlanCd property.
	 *  @see #setCoveragePlanCd
	 */
	@MetaData (size=6)	
	public String getCoveragePlanCd();
	
	/**
	 *  Sets a new value to the policyEffDtR property.  
	 *  @param value New value for policyEffDtR property.
	 *  @see #getPolicyEffDtR
	 */
	public void setPolicyEffDtR(Date value);
	
	/**
	 *  Returns the current value of the policyEffDtR property.
	 *  @return The value of the policyEffDtR property.
	 *  @see #setPolicyEffDtR
	 */
	@MetaData (size=10)	
	public Date getPolicyEffDtR();
	
	/**
	 *  Sets a new value to the premiumDueDtR property.  
	 *  @param value New value for premiumDueDtR property.
	 *  @see #getPremiumDueDtR
	 */
	public void setPremiumDueDtR(Date value);
	
	/**
	 *  Returns the current value of the premiumDueDtR property.
	 *  @return The value of the premiumDueDtR property.
	 *  @see #setPremiumDueDtR
	 */
	@MetaData (size=10)	
	public Date getPremiumDueDtR();
	
	/**
	 *  Sets a new value to the ppNmpA property.  
	 *  @param value New value for ppNmpA property.
	 *  @see #getPpNmpA
	 */
	public void setPpNmpA(String value);
	
	/**
	 *  Returns the current value of the ppNmpA property.
	 *  @return The value of the ppNmpA property.
	 *  @see #setPpNmpA
	 */
	@MetaData (size=3)	
	public String getPpNmpA();
	
	/**
	 *  Sets a new value to the pctMonUseCd property.  
	 *  @param value New value for pctMonUseCd property.
	 *  @see #getPctMonUseCd
	 */
	public void setPctMonUseCd(String value);
	
	/**
	 *  Returns the current value of the pctMonUseCd property.
	 *  @return The value of the pctMonUseCd property.
	 *  @see #setPctMonUseCd
	 */
	@MetaData (size=1)	
	public String getPctMonUseCd();
	
	/**
	 *  Sets a new value to the premiumAmt property.  
	 *  @param value New value for premiumAmt property.
	 *  @see #getPremiumAmt
	 */
	public void setPremiumAmt(Double value);
	
	/**
	 *  Returns the current value of the premiumAmt property.
	 *  @return The value of the premiumAmt property.
	 *  @see #setPremiumAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getPremiumAmt();
	
	/**
	 *  Sets a new value to the basisAmt property.  
	 *  @param value New value for basisAmt property.
	 *  @see #getBasisAmt
	 */
	public void setBasisAmt(Double value);
	
	/**
	 *  Returns the current value of the basisAmt property.
	 *  @return The value of the basisAmt property.
	 *  @see #setBasisAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getBasisAmt();
	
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
	 *  Sets a new value to the businessCd property.  
	 *  @param value New value for businessCd property.
	 *  @see #getBusinessCd
	 */
	public void setBusinessCd(String value);
	
	/**
	 *  Returns the current value of the businessCd property.
	 *  @return The value of the businessCd property.
	 *  @see #setBusinessCd
	 */
	@MetaData (size=2)	
	public String getBusinessCd();
	
	/**
	 *  Sets a new value to the commRateA property.  
	 *  @param value New value for commRateA property.
	 *  @see #getCommRateA
	 */
	public void setCommRateA(String value);
	
	/**
	 *  Returns the current value of the commRateA property.
	 *  @return The value of the commRateA property.
	 *  @see #setCommRateA
	 */
	@MetaData (size=6)	
	public String getCommRateA();
	
	/**
	 *  Sets a new value to the memoCd property.  
	 *  @param value New value for memoCd property.
	 *  @see #getMemoCd
	 */
	public void setMemoCd(String value);
	
	/**
	 *  Returns the current value of the memoCd property.
	 *  @return The value of the memoCd property.
	 *  @see #setMemoCd
	 */
	@MetaData (size=2)	
	public String getMemoCd();
	
	/**
	 *  Sets a new value to the sourceCd property.  
	 *  @param value New value for sourceCd property.
	 *  @see #getSourceCd
	 */
	public void setSourceCd(String value);
	
	/**
	 *  Returns the current value of the sourceCd property.
	 *  @return The value of the sourceCd property.
	 *  @see #setSourceCd
	 */
	@MetaData (size=2)	
	public String getSourceCd();
	
	/**
	 *  Sets a new value to the reportToStmnt property.  
	 *  @param value New value for reportToStmnt property.
	 *  @see #getReportToStmnt
	 */
	public void setReportToStmnt(String value);
	
	/**
	 *  Returns the current value of the reportToStmnt property.
	 *  @return The value of the reportToStmnt property.
	 *  @see #setReportToStmnt
	 */
	@MetaData (size=1)	
	public String getReportToStmnt();
	
	/**
	 *  Sets a new value to the adjEarningsInd property.  
	 *  @param value New value for adjEarningsInd property.
	 *  @see #getAdjEarningsInd
	 */
	public void setAdjEarningsInd(String value);
	
	/**
	 *  Returns the current value of the adjEarningsInd property.
	 *  @return The value of the adjEarningsInd property.
	 *  @see #setAdjEarningsInd
	 */
	@MetaData (size=1)	
	public String getAdjEarningsInd();
	
	/**
	 *  Sets a new value to the entryDefCd property.  
	 *  @param value New value for entryDefCd property.
	 *  @see #getEntryDefCd
	 */
	public void setEntryDefCd(String value);
	
	/**
	 *  Returns the current value of the entryDefCd property.
	 *  @return The value of the entryDefCd property.
	 *  @see #setEntryDefCd
	 */
	@MetaData (size=1)	
	public String getEntryDefCd();
	
	/**
	 *  Sets a new value to the amtPaid property.  
	 *  @param value New value for amtPaid property.
	 *  @see #getAmtPaid
	 */
	public void setAmtPaid(Double value);
	
	/**
	 *  Returns the current value of the amtPaid property.
	 *  @return The value of the amtPaid property.
	 *  @see #setAmtPaid
	 */
	@MetaData (size=13, scale=2)
	public Double getAmtPaid();
	
	/**
	 *  Sets a new value to the advanceBasis property.  
	 *  @param value New value for advanceBasis property.
	 *  @see #getAdvanceBasis
	 */
	public void setAdvanceBasis(String value);
	
	/**
	 *  Returns the current value of the advanceBasis property.
	 *  @return The value of the advanceBasis property.
	 *  @see #setAdvanceBasis
	 */
	@MetaData (size=1)	
	public String getAdvanceBasis();
	
	/**
	 *  Sets a new value to the paymentFileCd property.  
	 *  @param value New value for paymentFileCd property.
	 *  @see #getPaymentFileCd
	 */
	public void setPaymentFileCd(Integer value);
	
	/**
	 *  Returns the current value of the paymentFileCd property.
	 *  @return The value of the paymentFileCd property.
	 *  @see #setPaymentFileCd
	 */
	@MetaData (size=7)	
	public Integer getPaymentFileCd();
	
	/**
	 *  Sets a new value to the paymentEffDt property.  
	 *  @param value New value for paymentEffDt property.
	 *  @see #getPaymentEffDt
	 */
	public void setPaymentEffDt(Date value);
	
	/**
	 *  Returns the current value of the paymentEffDt property.
	 *  @return The value of the paymentEffDt property.
	 *  @see #setPaymentEffDt
	 */
	@MetaData (size=8)	
	public Date getPaymentEffDt();
	
	/**
	 *  Sets a new value to the revertCd property.  
	 *  @param value New value for revertCd property.
	 *  @see #getRevertCd
	 */
	public void setRevertCd(String value);
	
	/**
	 *  Returns the current value of the revertCd property.
	 *  @return The value of the revertCd property.
	 *  @see #setRevertCd
	 */
	@MetaData (size=1)	
	public String getRevertCd();
	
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
	 *  Sets a new value to the duration property.  
	 *  @param value New value for duration property.
	 *  @see #getDuration
	 */
	public void setDuration(Integer value);
	
	/**
	 *  Returns the current value of the duration property.
	 *  @return The value of the duration property.
	 *  @see #setDuration
	 */
	@MetaData (size=4)	
	public Integer getDuration();
	
	/**
	 *  Sets a new value to the insuredLastNm property.  
	 *  @param value New value for insuredLastNm property.
	 *  @see #getInsuredLastNm
	 */
	public void setInsuredLastNm(String value);
	
	/**
	 *  Returns the current value of the insuredLastNm property.
	 *  @return The value of the insuredLastNm property.
	 *  @see #setInsuredLastNm
	 */
	@MetaData (size=35)	
	public String getInsuredLastNm();
	
	/**
	 *  Sets a new value to the paymentMode property.  
	 *  @param value New value for paymentMode property.
	 *  @see #getPaymentMode
	 */
	public void setPaymentMode(String value);
	
	/**
	 *  Returns the current value of the paymentMode property.
	 *  @return The value of the paymentMode property.
	 *  @see #setPaymentMode
	 */
	@MetaData (size=2)	
	public String getPaymentMode();
	
	/**
	 *  Sets a new value to the accountNum property.  
	 *  @param value New value for accountNum property.
	 *  @see #getAccountNum
	 */
	public void setAccountNum(String value);
	
	/**
	 *  Returns the current value of the accountNum property.
	 *  @return The value of the accountNum property.
	 *  @see #setAccountNum
	 */
	@MetaData (size=11)	
	public String getAccountNum();
	
	/**
	 *  Sets a new value to the issState property.  
	 *  @param value New value for issState property.
	 *  @see #getIssState
	 */
	public void setIssState(String value);
	
	/**
	 *  Returns the current value of the issState property.
	 *  @return The value of the issState property.
	 *  @see #setIssState
	 */
	@MetaData (size=3)	
	public String getIssState();
	
	/**
	 *  Sets a new value to the paidAgentNum property.  
	 *  @param value New value for paidAgentNum property.
	 *  @see #getPaidAgentNum
	 */
	public void setPaidAgentNum(String value);
	
	/**
	 *  Returns the current value of the paidAgentNum property.
	 *  @return The value of the paidAgentNum property.
	 *  @see #setPaidAgentNum
	 */
	@MetaData (size=13)	
	public String getPaidAgentNum();
	
	/**
	 *  Sets a new value to the paySubAgent property.  
	 *  @param value New value for paySubAgent property.
	 *  @see #getPaySubAgent
	 */
	public void setPaySubAgent(String value);
	
	/**
	 *  Returns the current value of the paySubAgent property.
	 *  @return The value of the paySubAgent property.
	 *  @see #setPaySubAgent
	 */
	@MetaData (size=13)	
	public String getPaySubAgent();
	
	/**
	 *  Sets a new value to the paySubLevel property.  
	 *  @param value New value for paySubLevel property.
	 *  @see #getPaySubLevel
	 */
	public void setPaySubLevel(Integer value);
	
	/**
	 *  Returns the current value of the paySubLevel property.
	 *  @return The value of the paySubLevel property.
	 *  @see #setPaySubLevel
	 */
	@MetaData (size=4)	
	public Integer getPaySubLevel();
	
	/**
	 *  Sets a new value to the dedOccurrence property.  
	 *  @param value New value for dedOccurrence property.
	 *  @see #getDedOccurrence
	 */
	public void setDedOccurrence(Integer value);
	
	/**
	 *  Returns the current value of the dedOccurrence property.
	 *  @return The value of the dedOccurrence property.
	 *  @see #setDedOccurrence
	 */
	@MetaData (size=4)	
	public Integer getDedOccurrence();
	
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
	 *  Sets a new value to the expAllowCalcRul property.  
	 *  @param value New value for expAllowCalcRul property.
	 *  @see #getExpAllowCalcRul
	 */
	public void setExpAllowCalcRul(String value);
	
	/**
	 *  Returns the current value of the expAllowCalcRul property.
	 *  @return The value of the expAllowCalcRul property.
	 *  @see #setExpAllowCalcRul
	 */
	@MetaData (size=1)	
	public String getExpAllowCalcRul();
	
	/**
	 *  Sets a new value to the premiumCategory property.  
	 *  @param value New value for premiumCategory property.
	 *  @see #getPremiumCategory
	 */
	public void setPremiumCategory(String value);
	
	/**
	 *  Returns the current value of the premiumCategory property.
	 *  @return The value of the premiumCategory property.
	 *  @see #setPremiumCategory
	 */
	@MetaData (size=1)	
	public String getPremiumCategory();
	
	/**
	 *  Sets a new value to the checkDt property.  
	 *  @param value New value for checkDt property.
	 *  @see #getCheckDt
	 */
	public void setCheckDt(Date value);
	
	/**
	 *  Returns the current value of the checkDt property.
	 *  @return The value of the checkDt property.
	 *  @see #setCheckDt
	 */
	@MetaData (size=10)	
	public Date getCheckDt();
	
	/**
	 *  Sets a new value to the checkNum property.  
	 *  @param value New value for checkNum property.
	 *  @see #getCheckNum
	 */
	public void setCheckNum(String value);
	
	/**
	 *  Returns the current value of the checkNum property.
	 *  @return The value of the checkNum property.
	 *  @see #setCheckNum
	 */
	@MetaData (size=6)	
	public String getCheckNum();
	
	/**
	 *  Sets a new value to the debitCreditCd property.  
	 *  @param value New value for debitCreditCd property.
	 *  @see #getDebitCreditCd
	 */
	public void setDebitCreditCd(String value);
	
	/**
	 *  Returns the current value of the debitCreditCd property.
	 *  @return The value of the debitCreditCd property.
	 *  @see #setDebitCreditCd
	 */
	@MetaData (size=1)	
	public String getDebitCreditCd();
	
	/**
	 *  Sets a new value to the acctgGenInd property.  
	 *  @param value New value for acctgGenInd property.
	 *  @see #getAcctgGenInd
	 */
	public void setAcctgGenInd(String value);
	
	/**
	 *  Returns the current value of the acctgGenInd property.
	 *  @return The value of the acctgGenInd property.
	 *  @see #setAcctgGenInd
	 */
	@MetaData (size=1)	
	public String getAcctgGenInd();
	
	/**
	 *  Sets a new value to the lobCd property.  
	 *  @param value New value for lobCd property.
	 *  @see #getLobCd
	 */
	public void setLobCd(String value);
	
	/**
	 *  Returns the current value of the lobCd property.
	 *  @return The value of the lobCd property.
	 *  @see #setLobCd
	 */
	@MetaData (size=3)	
	public String getLobCd();
	
	/**
	 *  Sets a new value to the holdCd property.  
	 *  @param value New value for holdCd property.
	 *  @see #getHoldCd
	 */
	public void setHoldCd(String value);
	
	/**
	 *  Returns the current value of the holdCd property.
	 *  @return The value of the holdCd property.
	 *  @see #setHoldCd
	 */
	@MetaData (size=1)	
	public String getHoldCd();
	
	/**
	 *  Sets a new value to the commMethod property.  
	 *  @param value New value for commMethod property.
	 *  @see #getCommMethod
	 */
	public void setCommMethod(String value);
	
	/**
	 *  Returns the current value of the commMethod property.
	 *  @return The value of the commMethod property.
	 *  @see #setCommMethod
	 */
	@MetaData (size=1)	
	public String getCommMethod();
	
	/**
	 *  Sets a new value to the marketGroupCd property.  
	 *  @param value New value for marketGroupCd property.
	 *  @see #getMarketGroupCd
	 */
	public void setMarketGroupCd(String value);
	
	/**
	 *  Returns the current value of the marketGroupCd property.
	 *  @return The value of the marketGroupCd property.
	 *  @see #setMarketGroupCd
	 */
	@MetaData (size=5)	
	public String getMarketGroupCd();
	
	/**
	 *  Sets a new value to the agtPayRecContr property.  
	 *  @param value New value for agtPayRecContr property.
	 *  @see #getAgtPayRecContr
	 */
	public void setAgtPayRecContr(String value);
	
	/**
	 *  Returns the current value of the agtPayRecContr property.
	 *  @return The value of the agtPayRecContr property.
	 *  @see #setAgtPayRecContr
	 */
	@MetaData (size=1)	
	public String getAgtPayRecContr();
	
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
	@MetaData (size=10)	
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
	@MetaData (size=10)	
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
	@MetaData (size=10)	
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
	public void setPlanFirstPremDt(Date value);
	
	/**
	 *  Returns the current value of the planFirstPremDt property.
	 *  @return The value of the planFirstPremDt property.
	 *  @see #setPlanFirstPremDt
	 */
	@MetaData (size=10)	
	public Date getPlanFirstPremDt();
	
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
	 *  Sets a new value to the distribAgentId property.  
	 *  @param value New value for distribAgentId property.
	 *  @see #getDistribAgentId
	 */
	public void setDistribAgentId(String value);
	
	/**
	 *  Returns the current value of the distribAgentId property.
	 *  @return The value of the distribAgentId property.
	 *  @see #setDistribAgentId
	 */
	@MetaData (size=10)	
	public String getDistribAgentId();
	
	/**
	 *  Sets a new value to the distribAcctId property.  
	 *  @param value New value for distribAcctId property.
	 *  @see #getDistribAcctId
	 */
	public void setDistribAcctId(String value);
	
	/**
	 *  Returns the current value of the distribAcctId property.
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
	 *  @return The value of the postingId property.
	 *  @see #setPostingId
	 */
	@MetaData (size=8)	
	public Integer getPostingId();
	
	/**
	 *  Sets a new value to the detailCompElemnt property.  
	 *  @param value New value for detailCompElemnt property.
	 *  @see #getDetailCompElemnt
	 */
	public void setDetailCompElemnt(String value);
	
	/**
	 *  Returns the current value of the detailCompElemnt property.
	 *  @return The value of the detailCompElemnt property.
	 *  @see #setDetailCompElemnt
	 */
	@MetaData (size=6)	
	public String getDetailCompElemnt();
	
	/**
	 *  Sets a new value to the nonDistAcctId property.  
	 *  @param value New value for nonDistAcctId property.
	 *  @see #getNonDistAcctId
	 */
	public void setNonDistAcctId(String value);
	
	/**
	 *  Returns the current value of the nonDistAcctId property.
	 *  @return The value of the nonDistAcctId property.
	 *  @see #setNonDistAcctId
	 */
	@MetaData (size=6)	
	public String getNonDistAcctId();
	
	/**
	 *  Sets a new value to the payProcessInd property.  
	 *  @param value New value for payProcessInd property.
	 *  @see #getPayProcessInd
	 */
	public void setPayProcessInd(String value);
	
	/**
	 *  Returns the current value of the payProcessInd property.
	 *  @return The value of the payProcessInd property.
	 *  @see #setPayProcessInd
	 */
	@MetaData (size=1)	
	public String getPayProcessInd();
	
	/**
	 *  Sets a new value to the primaryAcctInd property.  
	 *  @param value New value for primaryAcctInd property.
	 *  @see #getPrimaryAcctInd
	 */
	public void setPrimaryAcctInd(String value);
	
	/**
	 *  Returns the current value of the primaryAcctInd property.
	 *  @return The value of the primaryAcctInd property.
	 *  @see #setPrimaryAcctInd
	 */
	@MetaData (size=1)	
	public String getPrimaryAcctInd();
	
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
	 *  Sets a new value to the numberOfLives property.  
	 *  @param value New value for numberOfLives property.
	 *  @see #getNumberOfLives
	 */
	public void setNumberOfLives(Integer value);
	
	/**
	 *  Returns the current value of the numberOfLives property.
	 *  @return The value of the numberOfLives property.
	 *  @see #setNumberOfLives
	 */
	@MetaData (size=9)	
	public Integer getNumberOfLives();
	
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
	 *  Sets a new value to the statementAgent property.  
	 *  @param value New value for statementAgent property.
	 *  @see #getStatementAgent
	 */
	public void setStatementAgent(String value);
	
	/**
	 *  Returns the current value of the statementAgent property.
	 *  @return The value of the statementAgent property.
	 *  @see #setStatementAgent
	 */
	@MetaData (size=10)	
	public String getStatementAgent();
	
	/**
	 *  Sets a new value to the payRecordType property.  
	 *  @param value New value for payRecordType property.
	 *  @see #getPayRecordType
	 */
	public void setPayRecordType(String value);
	
	/**
	 *  Returns the current value of the payRecordType property.
	 *  @return The value of the payRecordType property.
	 *  @see #setPayRecordType
	 */
	@MetaData (size=1)	
	public String getPayRecordType();
	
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
	 *  Sets a new value to the earningsDirInd property.  
	 *  @param value New value for earningsDirInd property.
	 *  @see #getEarningsDirInd
	 */
	public void setEarningsDirInd(String value);
	
	/**
	 *  Returns the current value of the earningsDirInd property.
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
	
	/**
	 *  Sets a new value to the productCode property.  
	 *  @param value New value for productCode property.
	 *  @see #getProductCode
	 */
	public void setProductCode(String value);
	
	/**
	 *  Returns the current value of the productCode property.
	 *  @return The value of the productCode property.
	 *  @see #setProductCode
	 */
	@MetaData (size=2)	
	public String getProductCode();
	
	/**
	 *  Sets a new value to the updtCheckAmtInd property.  
	 *  @param value New value for updtCheckAmtInd property.
	 *  @see #getUpdtCheckAmtInd
	 */
	public void setUpdtCheckAmtInd(String value);
	
	/**
	 *  Returns the current value of the updtCheckAmtInd property.
	 *  @return The value of the updtCheckAmtInd property.
	 *  @see #setUpdtCheckAmtInd
	 */
	@MetaData (size=1)	
	public String getUpdtCheckAmtInd();
	

}
