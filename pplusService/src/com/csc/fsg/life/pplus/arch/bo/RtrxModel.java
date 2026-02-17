package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the RTRX table.
**/
public interface RtrxModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCd property.  
	 *  @param value New value for companyCd property.
	 *  @see #getCompanyCd
	 */
	public void setCompanyCd(String value);
	
	/**
	 *  Returns the current value of the companyCd property.
     *
     *  @@MetaData (size=3)
     *
	 *  @return The value of the companyCd property.
	 *  @see #setCompanyCd
	 */
	public String getCompanyCd();
	
	/**
	 *  Sets a new value to the policyNum property.  
	 *  @param value New value for policyNum property.
	 *  @see #getPolicyNum
	 */
	public void setPolicyNum(String value);
	
	/**
	 *  Returns the current value of the policyNum property.
     *
     *  @@MetaData (size=15)
     *
	 *  @return The value of the policyNum property.
	 *  @see #setPolicyNum
	 */
	public String getPolicyNum();
	
	/**
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
     *
     *  @@MetaData (size=10)
     *
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId();
	
	/**
	 *  Sets a new value to the agentProfile property.  
	 *  @param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value);
	
	/**
	 *  Returns the current value of the agentProfile property.
     *
     *  @@MetaData (size=3)
     *
	 *  @return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile();
	
	/**
	 *  Sets a new value to the trxCd property.  
	 *  @param value New value for trxCd property.
	 *  @see #getTrxCd
	 */
	public void setTrxCd(String value);
	
	/**
	 *  Returns the current value of the trxCd property.
     *
     *  @@MetaData (size=4)
     *
	 *  @return The value of the trxCd property.
	 *  @see #setTrxCd
	 */
	public String getTrxCd();
	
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
	 *  Sets a new value to the dtProcessed property.  
	 *  @param value New value for dtProcessed property.
	 *  @see #getDtProcessed
	 */
	public void setDtProcessed(Integer value);
	
	/**
	 *  Returns the current value of the dtProcessed property.
     *
     *  @@MetaData (size=9)
     *
	 *  @return The value of the dtProcessed property.
	 *  @see #setDtProcessed
	 */
	public Integer getDtProcessed();
	
	/**
	 *  Sets a new value to the timeProcessed property.  
	 *  @param value New value for timeProcessed property.
	 *  @see #getTimeProcessed
	 */
	public void setTimeProcessed(Integer value);
	
	/**
	 *  Returns the current value of the timeProcessed property.
     *
     *  @@MetaData (size=9)
     *
	 *  @return The value of the timeProcessed property.
	 *  @see #setTimeProcessed
	 */
	public Integer getTimeProcessed();
	
	/**
	 *  Sets a new value to the groupProcessInd property.  
	 *  @param value New value for groupProcessInd property.
	 *  @see #getGroupProcessInd
	 */
	public void setGroupProcessInd(String value);
	
	/**
	 *  Returns the current value of the groupProcessInd property.
     *
     *  @@MetaData (size=1)
     *
	 *  @return The value of the groupProcessInd property.
	 *  @see #setGroupProcessInd
	 */
	public String getGroupProcessInd();
	
	/**
	 *  Sets a new value to the operId property.  
	 *  @param value New value for operId property.
	 *  @see #getOperId
	 */
	public void setOperId(String value);
	
	/**
	 *  Returns the current value of the operId property.
     *
     *  @@MetaData (size=4)
     *
	 *  @return The value of the operId property.
	 *  @see #setOperId
	 */
	public String getOperId();
	
	/**
	 *  Sets a new value to the termId property.  
	 *  @param value New value for termId property.
	 *  @see #getTermId
	 */
	public void setTermId(String value);
	
	/**
	 *  Returns the current value of the termId property.
     *
     *  @@MetaData (size=4)
     *
	 *  @return The value of the termId property.
	 *  @see #setTermId
	 */
	public String getTermId();
	
	/**
	 *  Sets a new value to the originatorCd property.  
	 *  @param value New value for originatorCd property.
	 *  @see #getOriginatorCd
	 */
	public void setOriginatorCd(String value);
	
	/**
	 *  Returns the current value of the originatorCd property.
     *
     *  @@MetaData (size=8)
     *
	 *  @return The value of the originatorCd property.
	 *  @see #setOriginatorCd
	 */
	public String getOriginatorCd();
	
	/**
	 *  Sets a new value to the onlineDelRevInd property.  
	 *  @param value New value for onlineDelRevInd property.
	 *  @see #getOnlineDelRevInd
	 */
	public void setOnlineDelRevInd(String value);
	
	/**
	 *  Returns the current value of the onlineDelRevInd property.
     *
     *  @@MetaData (size=1)
     *
	 *  @return The value of the onlineDelRevInd property.
	 *  @see #setOnlineDelRevInd
	 */
	public String getOnlineDelRevInd();
	
	/**
	 *  Sets a new value to the sortClassCd property.  
	 *  @param value New value for sortClassCd property.
	 *  @see #getSortClassCd
	 */
	public void setSortClassCd(String value);
	
	/**
	 *  Returns the current value of the sortClassCd property.
     *
     *  @@MetaData (size=1)
     *
	 *  @return The value of the sortClassCd property.
	 *  @see #setSortClassCd
	 */
	public String getSortClassCd();
	
	/**
	 *  Sets a new value to the sortSeq property.  
	 *  @param value New value for sortSeq property.
	 *  @see #getSortSeq
	 */
	public void setSortSeq(Integer value);
	
	/**
	 *  Returns the current value of the sortSeq property.
     *
     *  @@MetaData (size=5)
     *
	 *  @return The value of the sortSeq property.
	 *  @see #setSortSeq
	 */
	public Integer getSortSeq();
	
	/**
	 *  Sets a new value to the sortDtR property.  
	 *  @param value New value for sortDtR property.
	 *  @see #getSortDtR
	 */
	public void setSortDtR(Date value);
	
	/**
	 *  Returns the current value of the sortDtR property.
	 *  @return The value of the sortDtR property.
	 *  @see #setSortDtR
	 */
	public Date getSortDtR();
	
	/**
	 *  Sets a new value to the fileCd property.  
	 *  @param value New value for fileCd property.
	 *  @see #getFileCd
	 */
	public void setFileCd(Integer value);
	
	/**
	 *  Returns the current value of the fileCd property.
     *
     *  @@MetaData (size=7)
     *
	 *  @return The value of the fileCd property.
	 *  @see #setFileCd
	 */
	public Integer getFileCd();
	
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
	public Date getProcessDtR();
	
	/**
	 *  Sets a new value to the sysSourceCd property.  
	 *  @param value New value for sysSourceCd property.
	 *  @see #getSysSourceCd
	 */
	public void setSysSourceCd(String value);
	
	/**
	 *  Returns the current value of the sysSourceCd property.
     *
     *  @@MetaData (size=2)
     *
	 *  @return The value of the sysSourceCd property.
	 *  @see #setSysSourceCd
	 */
	public String getSysSourceCd();
	
	/**
	 *  Sets a new value to the revCd property.  
	 *  @param value New value for revCd property.
	 *  @see #getRevCd
	 */
	public void setRevCd(String value);
	
	/**
	 *  Returns the current value of the revCd property.
     *
     *  @@MetaData (size=1)
     *
	 *  @return The value of the revCd property.
	 *  @see #setRevCd
	 */
	public String getRevCd();
	
	/**
	 *  Sets a new value to the revDtR property.  
	 *  @param value New value for revDtR property.
	 *  @see #getRevDtR
	 */
	public void setRevDtR(Date value);
	
	/**
	 *  Returns the current value of the revDtR property.
	 *  @return The value of the revDtR property.
	 *  @see #setRevDtR
	 */
	public Date getRevDtR();
	
	/**
	 *  Sets a new value to the revFileCd property.  
	 *  @param value New value for revFileCd property.
	 *  @see #getRevFileCd
	 */
	public void setRevFileCd(Integer value);
	
	/**
	 *  Returns the current value of the revFileCd property.
     *
     *  @@MetaData (size=7)
     *
	 *  @return The value of the revFileCd property.
	 *  @see #setRevFileCd
	 */
	public Integer getRevFileCd();
	
	/**
	 *  Sets a new value to the sourceOfTrxCd property.  
	 *  @param value New value for sourceOfTrxCd property.
	 *  @see #getSourceOfTrxCd
	 */
	public void setSourceOfTrxCd(String value);
	
	/**
	 *  Returns the current value of the sourceOfTrxCd property.
     *
     *  @@MetaData (size=1)
     *
	 *  @return The value of the sourceOfTrxCd property.
	 *  @see #setSourceOfTrxCd
	 */
	public String getSourceOfTrxCd();
	
	/**
	 *  Sets a new value to the trxAmt property.  
	 *  @param value New value for trxAmt property.
	 *  @see #getTrxAmt
	 */
	public void setTrxAmt(Double value);
	
	/**
	 *  Returns the current value of the trxAmt property.
     *
     *  @@MetaData (size=13, scale=2)
     *
	 *  @return The value of the trxAmt property.
	 *  @see #setTrxAmt
	 */
	public Double getTrxAmt();
	
	/**
	 *  Sets a new value to the adminSeqNo property.  
	 *  @param value New value for adminSeqNo property.
	 *  @see #getAdminSeqNo
	 */
	public void setAdminSeqNo(Long value);
	
	/**
	 *  Returns the current value of the adminSeqNo property.
     *
     *  @@MetaData (size=13)
     *
	 *  @return The value of the adminSeqNo property.
	 *  @see #setAdminSeqNo
	 */
	public Long getAdminSeqNo();
	
	/**
	 *  Sets a new value to the covSeqNo property.  
	 *  @param value New value for covSeqNo property.
	 *  @see #getCovSeqNo
	 */
	public void setCovSeqNo(String value);
	
	/**
	 *  Returns the current value of the covSeqNo property.
     *
     *  @@MetaData (size=2)
     *
	 *  @return The value of the covSeqNo property.
	 *  @see #setCovSeqNo
	 */
	public String getCovSeqNo();
	
	/**
	 *  Sets a new value to the explodeInd property.  
	 *  @param value New value for explodeInd property.
	 *  @see #getExplodeInd
	 */
	public void setExplodeInd(String value);
	
	/**
	 *  Returns the current value of the explodeInd property.
     *
     *  @@MetaData (size=1)
     *
	 *  @return The value of the explodeInd property.
	 *  @see #setExplodeInd
	 */
	public String getExplodeInd();
	
	/**
	 *  Sets a new value to the prodCdPrefix property.  
	 *  @param value New value for prodCdPrefix property.
	 *  @see #getProdCdPrefix
	 */
	public void setProdCdPrefix(String value);
	
	/**
	 *  Returns the current value of the prodCdPrefix property.
     *
     *  @@MetaData (size=1)
     *
	 *  @return The value of the prodCdPrefix property.
	 *  @see #setProdCdPrefix
	 */
	public String getProdCdPrefix();
	
	/**
	 *  Sets a new value to the prodCdSuffix property.  
	 *  @param value New value for prodCdSuffix property.
	 *  @see #getProdCdSuffix
	 */
	public void setProdCdSuffix(String value);
	
	/**
	 *  Returns the current value of the prodCdSuffix property.
     *
     *  @@MetaData (size=1)
     *
	 *  @return The value of the prodCdSuffix property.
	 *  @see #setProdCdSuffix
	 */
	public String getProdCdSuffix();
	
	/**
	 *  Sets a new value to the clientControlNum property.  
	 *  @param value New value for clientControlNum property.
	 *  @see #getClientControlNum
	 */
	public void setClientControlNum(String value);
	
	/**
	 *  Returns the current value of the clientControlNum property.
     *
     *  @@MetaData (size=18)
     *
	 *  @return The value of the clientControlNum property.
	 *  @see #setClientControlNum
	 */
	public String getClientControlNum();
	
	/**
	 *  Sets a new value to the clientIdNum property.  
	 *  @param value New value for clientIdNum property.
	 *  @see #getClientIdNum
	 */
	public void setClientIdNum(String value);
	
	/**
	 *  Returns the current value of the clientIdNum property.
     *
     *  @@MetaData (size=15)
     *
	 *  @return The value of the clientIdNum property.
	 *  @see #setClientIdNum
	 */
	public String getClientIdNum();
	
	/**
	 *  Sets a new value to the admnPostNumber property.  
	 *  @param value New value for admnPostNumber property.
	 *  @see #getAdmnPostNumber
	 */
	public void setAdmnPostNumber(String value);
	
	/**
	 *  Returns the current value of the admnPostNumber property.
     *
     *  @@MetaData (size=12)
     *
	 *  @return The value of the admnPostNumber property.
	 *  @see #setAdmnPostNumber
	 */
	public String getAdmnPostNumber();
	
	/**
	 *  Sets a new value to the errArea property.  
	 *  @param value New value for errArea property.
	 *  @see #getErrArea
	 */
	public void setErrArea(String value);
	
	/**
	 *  Returns the current value of the errArea property.
     *
     *  @@MetaData (size=40)
     *
	 *  @return The value of the errArea property.
	 *  @see #setErrArea
	 */
	public String getErrArea();
	
	/**
	 *  Sets a new value to the fundNumber property.  
	 *  @param value New value for fundNumber property.
	 *  @see #getFundNumber
	 */
	public void setFundNumber(String value);
	
	/**
	 *  Returns the current value of the fundNumber property.
     *
     *  @@MetaData (size=3)
     *
	 *  @return The value of the fundNumber property.
	 *  @see #setFundNumber
	 */
	public String getFundNumber();
	
	/**
	 *  Sets a new value to the tradePtnrIdNum property.  
	 *  @param value New value for tradePtnrIdNum property.
	 *  @see #getTradePtnrIdNum
	 */
	public void setTradePtnrIdNum(String value);
	
	/**
	 *  Returns the current value of the tradePtnrIdNum property.
     *
     *  @@MetaData (size=20)
     *
	 *  @return The value of the tradePtnrIdNum property.
	 *  @see #setTradePtnrIdNum
	 */
	public String getTradePtnrIdNum();
	
	/**
	 *  Sets a new value to the clrngHouseName property.  
	 *  @param value New value for clrngHouseName property.
	 *  @see #getClrngHouseName
	 */
	public void setClrngHouseName(String value);
	
	/**
	 *  Returns the current value of the clrngHouseName property.
     *
     *  @@MetaData (size=30)
     *
	 *  @return The value of the clrngHouseName property.
	 *  @see #setClrngHouseName
	 */
	public String getClrngHouseName();
	
	/**
	 *  Sets a new value to the tradePtnrCtlNum property.  
	 *  @param value New value for tradePtnrCtlNum property.
	 *  @see #getTradePtnrCtlNum
	 */
	public void setTradePtnrCtlNum(String value);
	
	/**
	 *  Returns the current value of the tradePtnrCtlNum property.
     *
     *  @@MetaData (size=30)
     *
	 *  @return The value of the tradePtnrCtlNum property.
	 *  @see #setTradePtnrCtlNum
	 */
	public String getTradePtnrCtlNum();
	
	/**
	 *  Sets a new value to the clrngHousCtlNum property.  
	 *  @param value New value for clrngHousCtlNum property.
	 *  @see #getClrngHousCtlNum
	 */
	public void setClrngHousCtlNum(String value);
	
	/**
	 *  Returns the current value of the clrngHousCtlNum property.
     *
     *  @@MetaData (size=30)
     *
	 *  @return The value of the clrngHousCtlNum property.
	 *  @see #setClrngHousCtlNum
	 */
	public String getClrngHousCtlNum();
	
	/**
	 *  Sets a new value to the distrCustActNum property.  
	 *  @param value New value for distrCustActNum property.
	 *  @see #getDistrCustActNum
	 */
	public void setDistrCustActNum(String value);
	
	/**
	 *  Returns the current value of the distrCustActNum property.
     *
     *  @@MetaData (size=30)
     *
	 *  @return The value of the distrCustActNum property.
	 *  @see #setDistrCustActNum
	 */
	public String getDistrCustActNum();
	
	/**
	 *  Sets a new value to the distrTrxIdNum property.  
	 *  @param value New value for distrTrxIdNum property.
	 *  @see #getDistrTrxIdNum
	 */
	public void setDistrTrxIdNum(String value);
	
	/**
	 *  Returns the current value of the distrTrxIdNum property.
     *
     *  @@MetaData (size=30)
     *
	 *  @return The value of the distrTrxIdNum property.
	 *  @see #setDistrTrxIdNum
	 */
	public String getDistrTrxIdNum();
	
	/**
	 *  Sets a new value to the applCtlNum property.  
	 *  @param value New value for applCtlNum property.
	 *  @see #getApplCtlNum
	 */
	public void setApplCtlNum(String value);
	
	/**
	 *  Returns the current value of the applCtlNum property.
     *
     *  @@MetaData (size=20)
     *
	 *  @return The value of the applCtlNum property.
	 *  @see #setApplCtlNum
	 */
	public String getApplCtlNum();
	
	/**
	 *  Sets a new value to the transactInfo property.  
	 *  @param value New value for transactInfo property.
	 *  @see #getTransactInfo
	 */
	public void setTransactInfo(String value);
	
	/**
	 *  Returns the current value of the transactInfo property.
     *
     *  @@MetaData (size=4100)
     *
	 *  @return The value of the transactInfo property.
	 *  @see #setTransactInfo
	 */
	public String getTransactInfo();
	

}
