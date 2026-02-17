package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* $#(c)
 * This software contains trade secrets and confidential information,
 * which are proprietary to Computer Sciences Corporation. The use,
 * reproduction, distribution, or disclosure of this software, in whole
 * or in part, without the express written permission of Computer
 * Sciences Corporation is prohibited. This software is also an
 * unpublished work protected under the copyright laws of the United
 * States of America and other countries. If this software becomes
 * published, the following notice shall apply:
 * 
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 * Interface for MailingLabelRequestAdd object.
 */
public interface MailingLabelRequestAdd
	extends UserContextAware
{
    
    /**
     * Get the value of rdwLength.
     * @return the value of rdwLength.
	 * @see #setRdwLength
     */
    @MetaData (size=4, scale=0, offset=0, required=false)
    public Long getRdwLength();
    	
    /**
     * Set the value of rdwLength.
	 * @param value the new value of rdwLength.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRdwLength
     */
    public void setRdwLength(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=4, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=7, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=22, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=32, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trxCode.
     * @return the value of trxCode.
	 * @see #setTrxCode
     */
    @MetaData (size=4, scale=0, offset=35, required=false)
    public String getTrxCode();
    	
    /**
     * Set the value of trxCode.
	 * @param value the new value of trxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxCode
     */
    public void setTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=39, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of dateProcessed.
     * @return the value of dateProcessed.
	 * @see #setDateProcessed
     */
    @MetaData (size=7, scale=0, offset=47, required=false)
    public Long getDateProcessed();
    	
    /**
     * Set the value of dateProcessed.
	 * @param value the new value of dateProcessed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDateProcessed
     */
    public void setDateProcessed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of timeProcessed.
     * @return the value of timeProcessed.
	 * @see #setTimeProcessed
     */
    @MetaData (size=7, scale=0, offset=51, required=false)
    public Long getTimeProcessed();
    	
    /**
     * Set the value of timeProcessed.
	 * @param value the new value of timeProcessed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeProcessed
     */
    public void setTimeProcessed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of groupProcessIndicator.
     * @return the value of groupProcessIndicator.
	 * @see #setGroupProcessIndicator
     */
    @MetaData (size=1, scale=0, offset=55, required=false)
    public String getGroupProcessIndicator();
    	
    /**
     * Set the value of groupProcessIndicator.
	 * @param value the new value of groupProcessIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupProcessIndicator
     */
    public void setGroupProcessIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of operId.
     * @return the value of operId.
	 * @see #setOperId
     */
    @MetaData (size=4, scale=0, offset=66, required=false)
    public String getOperId();
    	
    /**
     * Set the value of operId.
	 * @param value the new value of operId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOperId
     */
    public void setOperId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termId.
     * @return the value of termId.
	 * @see #setTermId
     */
    @MetaData (size=4, scale=0, offset=70, required=false)
    public String getTermId();
    	
    /**
     * Set the value of termId.
	 * @param value the new value of termId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermId
     */
    public void setTermId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originatorCode.
     * @return the value of originatorCode.
	 * @see #setOriginatorCode
     */
    @MetaData (size=8, scale=0, offset=74, required=false)
    public String getOriginatorCode();
    	
    /**
     * Set the value of originatorCode.
	 * @param value the new value of originatorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginatorCode
     */
    public void setOriginatorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of onlineDeletedRevisedInd.
     * @return the value of onlineDeletedRevisedInd.
	 * @see #setOnlineDeletedRevisedInd
     */
    @MetaData (size=1, scale=0, offset=82, required=false)
    public String getOnlineDeletedRevisedInd();
    	
    /**
     * Set the value of onlineDeletedRevisedInd.
	 * @param value the new value of onlineDeletedRevisedInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOnlineDeletedRevisedInd
     */
    public void setOnlineDeletedRevisedInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sortClassCode.
     * @return the value of sortClassCode.
	 * @see #setSortClassCode
     */
    @MetaData (size=1, scale=0, offset=83, required=false)
    public Long getSortClassCode();
    	
    /**
     * Set the value of sortClassCode.
	 * @param value the new value of sortClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSortClassCode
     */
    public void setSortClassCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of sortSequence.
     * @return the value of sortSequence.
	 * @see #setSortSequence
     */
    @MetaData (size=3, scale=0, offset=84, required=false)
    public Long getSortSequence();
    	
    /**
     * Set the value of sortSequence.
	 * @param value the new value of sortSequence.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSortSequence
     */
    public void setSortSequence(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of sortDate.
     * @return the value of sortDate.
	 * @see #setSortDate
     */
    @MetaData (size=8, scale=0, offset=87, required=false)
    public Date getSortDate();
    	
    /**
     * Set the value of sortDate.
	 * @param value the new value of sortDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSortDate
     */
    public void setSortDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of fileCode.
     * @return the value of fileCode.
	 * @see #setFileCode
     */
    @MetaData (size=5, scale=0, offset=95, required=false)
    public Long getFileCode();
    	
    /**
     * Set the value of fileCode.
	 * @param value the new value of fileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFileCode
     */
    public void setFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=98, required=false)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of systemSourceCode.
     * @return the value of systemSourceCode.
	 * @see #setSystemSourceCode
     */
    @MetaData (size=2, scale=0, offset=106, required=false)
    public String getSystemSourceCode();
    	
    /**
     * Set the value of systemSourceCode.
	 * @param value the new value of systemSourceCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemSourceCode
     */
    public void setSystemSourceCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalCode.
     * @return the value of reversalCode.
	 * @see #setReversalCode
     */
    @MetaData (size=1, scale=0, offset=108, required=false)
    public String getReversalCode();
    	
    /**
     * Set the value of reversalCode.
	 * @param value the new value of reversalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalCode
     */
    public void setReversalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalDate.
     * @return the value of reversalDate.
	 * @see #setReversalDate
     */
    @MetaData (size=8, scale=0, offset=109, required=false)
    public Date getReversalDate();
    	
    /**
     * Set the value of reversalDate.
	 * @param value the new value of reversalDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalDate
     */
    public void setReversalDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalFileCode.
     * @return the value of reversalFileCode.
	 * @see #setReversalFileCode
     */
    @MetaData (size=5, scale=0, offset=117, required=false)
    public Long getReversalFileCode();
    	
    /**
     * Set the value of reversalFileCode.
	 * @param value the new value of reversalFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalFileCode
     */
    public void setReversalFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of sourceOfTrxCode.
     * @return the value of sourceOfTrxCode.
	 * @see #setSourceOfTrxCode
     */
    @MetaData (size=1, scale=0, offset=120, required=false)
    public String getSourceOfTrxCode();
    	
    /**
     * Set the value of sourceOfTrxCode.
	 * @param value the new value of sourceOfTrxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSourceOfTrxCode
     */
    public void setSourceOfTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trxAmount.
     * @return the value of trxAmount.
	 * @see #setTrxAmount
     */
    @MetaData (size=11, scale=2, offset=121, required=false)
    public Double getTrxAmount();
    	
    /**
     * Set the value of trxAmount.
	 * @param value the new value of trxAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxAmount
     */
    public void setTrxAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of adminSequenceNo.
     * @return the value of adminSequenceNo.
	 * @see #setAdminSequenceNo
     */
    @MetaData (size=11, scale=0, offset=127, required=false)
    public Long getAdminSequenceNo();
    	
    /**
     * Set the value of adminSequenceNo.
	 * @param value the new value of adminSequenceNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdminSequenceNo
     */
    public void setAdminSequenceNo(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageSequenceNo.
     * @return the value of coverageSequenceNo.
	 * @see #setCoverageSequenceNo
     */
    @MetaData (size=2, scale=0, offset=133, required=false)
    public String getCoverageSequenceNo();
    	
    /**
     * Set the value of coverageSequenceNo.
	 * @param value the new value of coverageSequenceNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageSequenceNo
     */
    public void setCoverageSequenceNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of explodeIndicator.
     * @return the value of explodeIndicator.
	 * @see #setExplodeIndicator
     */
    @MetaData (size=1, scale=0, offset=135, required=false)
    public String getExplodeIndicator();
    	
    /**
     * Set the value of explodeIndicator.
	 * @param value the new value of explodeIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExplodeIndicator
     */
    public void setExplodeIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productCode.
     * @return the value of productCode.
	 * @see #setProductCode
     */
    @MetaData (size=2, scale=0, offset=136, required=false)
    public String getProductCode();
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductCode
     */
    public void setProductCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of systemYear.
     * @return the value of systemYear.
	 * @see #setSystemYear
     */
    @MetaData (size=2, scale=0, offset=143, required=false)
    public Long getSystemYear();
    	
    /**
     * Set the value of systemYear.
	 * @param value the new value of systemYear.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemYear
     */
    public void setSystemYear(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of systemMonth.
     * @return the value of systemMonth.
	 * @see #setSystemMonth
     */
    @MetaData (size=2, scale=0, offset=145, required=false)
    public Long getSystemMonth();
    	
    /**
     * Set the value of systemMonth.
	 * @param value the new value of systemMonth.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemMonth
     */
    public void setSystemMonth(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of systemDay.
     * @return the value of systemDay.
	 * @see #setSystemDay
     */
    @MetaData (size=2, scale=0, offset=147, required=false)
    public Long getSystemDay();
    	
    /**
     * Set the value of systemDay.
	 * @param value the new value of systemDay.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemDay
     */
    public void setSystemDay(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of hourAndMinute.
     * @return the value of hourAndMinute.
	 * @see #setHourAndMinute
     */
    @MetaData (size=4, scale=0, offset=149, required=false)
    public Long getHourAndMinute();
    	
    /**
     * Set the value of hourAndMinute.
	 * @param value the new value of hourAndMinute.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHourAndMinute
     */
    public void setHourAndMinute(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of internExternInd.
     * @return the value of internExternInd.
	 * @see #setInternExternInd
     */
    @MetaData (size=1, scale=0, offset=153, required=false)
    public String getInternExternInd();
    	
    /**
     * Set the value of internExternInd.
	 * @param value the new value of internExternInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInternExternInd
     */
    public void setInternExternInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of batchCode.
     * @return the value of batchCode.
	 * @see #setBatchCode
     */
    @MetaData (size=2, scale=0, offset=154, required=false)
    public String getBatchCode();
    	
    /**
     * Set the value of batchCode.
	 * @param value the new value of batchCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBatchCode
     */
    public void setBatchCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sequenceNo.
     * @return the value of sequenceNo.
	 * @see #setSequenceNo
     */
    @MetaData (size=5, scale=0, offset=156, required=false)
    public Long getSequenceNo();
    	
    /**
     * Set the value of sequenceNo.
	 * @param value the new value of sequenceNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSequenceNo
     */
    public void setSequenceNo(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of clientIdNumber.
     * @return the value of clientIdNumber.
	 * @see #setClientIdNumber
     */
    @MetaData (size=15, scale=0, offset=161, required=false)
    public String getClientIdNumber();
    	
    /**
     * Set the value of clientIdNumber.
	 * @param value the new value of clientIdNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClientIdNumber
     */
    public void setClientIdNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of admnPostNumber.
     * @return the value of admnPostNumber.
	 * @see #setAdmnPostNumber
     */
    @MetaData (size=12, scale=0, offset=176, required=false)
    public String getAdmnPostNumber();
    	
    /**
     * Set the value of admnPostNumber.
	 * @param value the new value of admnPostNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdmnPostNumber
     */
    public void setAdmnPostNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of origEffectiveDate.
     * @return the value of origEffectiveDate.
	 * @see #setOrigEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=188, required=false)
    public Date getOrigEffectiveDate();
    	
    /**
     * Set the value of origEffectiveDate.
	 * @param value the new value of origEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrigEffectiveDate
     */
    public void setOrigEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of recordType.
     * @return the value of recordType.
	 * @see #setRecordType
     */
    @MetaData (size=1, scale=0, offset=196, required=false)
    public String getRecordType();
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecordType
     */
    public void setRecordType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of actionInd.
     * @return the value of actionInd.
	 * @see #setActionInd
     */
    @MetaData (size=1, scale=0, offset=197, required=false)
    public String getActionInd();
    	
    /**
     * Set the value of actionInd.
	 * @param value the new value of actionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getActionInd
     */
    public void setActionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyProcessDate.
     * @return the value of historyProcessDate.
	 * @see #setHistoryProcessDate
     */
    @MetaData (size=8, scale=0, offset=198, required=false)
    public Date getHistoryProcessDate();
    	
    /**
     * Set the value of historyProcessDate.
	 * @param value the new value of historyProcessDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryProcessDate
     */
    public void setHistoryProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pplusFutureUse.
     * @return the value of pplusFutureUse.
	 * @see #setPplusFutureUse
     */
    @MetaData (size=37, scale=0, offset=206, required=false)
    public String getPplusFutureUse();
    	
    /**
     * Set the value of pplusFutureUse.
	 * @param value the new value of pplusFutureUse.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPplusFutureUse
     */
    public void setPplusFutureUse(String value) throws BusinessObjectException;
    
    /**
     * Get the value of MailingLabelRequestAddErrorCode.
	 * @return the value of MailingLabelRequestAddErrorCode
     */
    @MetaData (size=4, occurrenceCount=10, offset=243)
    public List<MailingLabelRequestAddErrorCode> getMailingLabelRequestAddErrorCode();
    
    /**
     * Create an new instance of MailingLabelRequestAddErrorCodeCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public MailingLabelRequestAddErrorCode createMailingLabelRequestAddErrorCode() throws BusinessObjectException;
    
    /**
	 * Remove an object from the MailingLabelRequestAddErrorCode list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeMailingLabelRequestAddErrorCode(MailingLabelRequestAddErrorCode value) throws BusinessObjectException;
    
    
    /**
     * Get the value of fundNumber.
     * @return the value of fundNumber.
	 * @see #setFundNumber
     */
    @MetaData (size=3, scale=0, offset=283, required=false)
    public String getFundNumber();
    	
    /**
     * Set the value of fundNumber.
	 * @param value the new value of fundNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFundNumber
     */
    public void setFundNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartnerIdNum.
     * @return the value of tradePartnerIdNum.
	 * @see #setTradePartnerIdNum
     */
    @MetaData (size=20, scale=0, offset=324, required=false)
    public String getTradePartnerIdNum();
    	
    /**
     * Set the value of tradePartnerIdNum.
	 * @param value the new value of tradePartnerIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePartnerIdNum
     */
    public void setTradePartnerIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clearinghouseName.
     * @return the value of clearinghouseName.
	 * @see #setClearinghouseName
     */
    @MetaData (size=30, scale=0, offset=344, required=false)
    public String getClearinghouseName();
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartnerCtlNum.
     * @return the value of tradePartnerCtlNum.
	 * @see #setTradePartnerCtlNum
     */
    @MetaData (size=30, scale=0, offset=374, required=false)
    public String getTradePartnerCtlNum();
    	
    /**
     * Set the value of tradePartnerCtlNum.
	 * @param value the new value of tradePartnerCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePartnerCtlNum
     */
    public void setTradePartnerCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clearinghouseCtlNum.
     * @return the value of clearinghouseCtlNum.
	 * @see #setClearinghouseCtlNum
     */
    @MetaData (size=30, scale=0, offset=404, required=false)
    public String getClearinghouseCtlNum();
    	
    /**
     * Set the value of clearinghouseCtlNum.
	 * @param value the new value of clearinghouseCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseCtlNum
     */
    public void setClearinghouseCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distribCustAcctNum.
     * @return the value of distribCustAcctNum.
	 * @see #setDistribCustAcctNum
     */
    @MetaData (size=30, scale=0, offset=434, required=false)
    public String getDistribCustAcctNum();
    	
    /**
     * Set the value of distribCustAcctNum.
	 * @param value the new value of distribCustAcctNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistribCustAcctNum
     */
    public void setDistribCustAcctNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distribTrxIdNum.
     * @return the value of distribTrxIdNum.
	 * @see #setDistribTrxIdNum
     */
    @MetaData (size=30, scale=0, offset=464, required=false)
    public String getDistribTrxIdNum();
    	
    /**
     * Set the value of distribTrxIdNum.
	 * @param value the new value of distribTrxIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistribTrxIdNum
     */
    public void setDistribTrxIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of applicationCtlNum.
     * @return the value of applicationCtlNum.
	 * @see #setApplicationCtlNum
     */
    @MetaData (size=20, scale=0, offset=494, required=false)
    public String getApplicationCtlNum();
    	
    /**
     * Set the value of applicationCtlNum.
	 * @param value the new value of applicationCtlNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApplicationCtlNum
     */
    public void setApplicationCtlNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of fillerFutureUse.
     * @return the value of fillerFutureUse.
	 * @see #setFillerFutureUse
     */
    @MetaData (size=68, scale=0, offset=514, required=false)
    public String getFillerFutureUse();
    	
    /**
     * Set the value of fillerFutureUse.
	 * @param value the new value of fillerFutureUse.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFillerFutureUse
     */
    public void setFillerFutureUse(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originatorId.
     * @return the value of originatorId.
	 * @see #setOriginatorId
     */
    @MetaData (size=8, scale=0, offset=582, required=false)
    public String getOriginatorId();
    	
    /**
     * Set the value of originatorId.
	 * @param value the new value of originatorId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginatorId
     */
    public void setOriginatorId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=590, required=false, avref="StateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of distributionOption.
     * @return the value of distributionOption.
	 * @see #setDistributionOption
     */
    @MetaData (size=1, scale=0, offset=593, required=false)
    public String getDistributionOption();
    	
    /**
     * Set the value of distributionOption.
	 * @param value the new value of distributionOption.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributionOption
     */
    public void setDistributionOption(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentInd.
     * @return the value of agentInd.
	 * @see #setAgentInd
     */
    @MetaData (size=1, scale=0, offset=594, required=false)
    public String getAgentInd();
    	
    /**
     * Set the value of agentInd.
	 * @param value the new value of agentInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentInd
     */
    public void setAgentInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyInd.
     * @return the value of agencyInd.
	 * @see #setAgencyInd
     */
    @MetaData (size=1, scale=0, offset=595, required=false)
    public String getAgencyInd();
    	
    /**
     * Set the value of agencyInd.
	 * @param value the new value of agencyInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyInd
     */
    public void setAgencyInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of orderOption.
     * @return the value of orderOption.
	 * @see #setOrderOption
     */
    @MetaData (size=1, scale=0, offset=596, required=true, avref="SortOption")
    public String getOrderOption();
    	
    /**
     * Set the value of orderOption.
	 * @param value the new value of orderOption.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrderOption
     */
    public void setOrderOption(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nbrOfLabelsR.
     * @return the value of nbrOfLabelsR.
	 * @see #setNbrOfLabelsR
     */
    @MetaData (size=2, scale=0, offset=597, required=true, avref="Number1Through99")
    public String getNbrOfLabelsR();
    	
    /**
     * Set the value of nbrOfLabelsR.
	 * @param value the new value of nbrOfLabelsR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNbrOfLabelsR
     */
    public void setNbrOfLabelsR(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nbrOfLabels.
     * @return the value of nbrOfLabels.
	 * @see #setNbrOfLabels
     */
    @MetaData (size=2, scale=0, offset=597, required=false)
    public Long getNbrOfLabels();
    	
    /**
     * Set the value of nbrOfLabels.
	 * @param value the new value of nbrOfLabels.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNbrOfLabels
     */
    public void setNbrOfLabels(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementCode.
     * @return the value of achievementCode.
	 * @see #setAchievementCode
     */
    @MetaData (size=2, scale=0, offset=599, required=false, avref="AchievementCode")
    public String getAchievementCode();
    	
    /**
     * Set the value of achievementCode.
	 * @param value the new value of achievementCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementCode
     */
    public void setAchievementCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of setPrintOption.
     * @return the value of setPrintOption.
	 * @see #setSetPrintOption
     */
    @MetaData (size=1, scale=0, offset=601, required=false)
    public String getSetPrintOption();
    	
    /**
     * Set the value of setPrintOption.
	 * @param value the new value of setPrintOption.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSetPrintOption
     */
    public void setSetPrintOption(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyStatus.
     * @return the value of agentAgencyStatus.
	 * @see #setAgentAgencyStatus
     */
    @MetaData (size=1, scale=0, offset=602, required=false, avref="AgentAgencyStatus")
    public String getAgentAgencyStatus();
    	
    /**
     * Set the value of agentAgencyStatus.
	 * @param value the new value of agentAgencyStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyStatus
     */
    public void setAgentAgencyStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressOption.
     * @return the value of addressOption.
	 * @see #setAddressOption
     */
    @MetaData (size=1, scale=0, offset=603, required=false)
    public String getAddressOption();
    	
    /**
     * Set the value of addressOption.
	 * @param value the new value of addressOption.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressOption
     */
    public void setAddressOption(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId1.
     * @return the value of agentAgencyId1.
	 * @see #setAgentAgencyId1
     */
    @MetaData (size=10, scale=0, offset=604, required=false)
    public String getAgentAgencyId1();
    	
    /**
     * Set the value of agentAgencyId1.
	 * @param value the new value of agentAgencyId1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId1
     */
    public void setAgentAgencyId1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId2.
     * @return the value of agentAgencyId2.
	 * @see #setAgentAgencyId2
     */
    @MetaData (size=10, scale=0, offset=614, required=false)
    public String getAgentAgencyId2();
    	
    /**
     * Set the value of agentAgencyId2.
	 * @param value the new value of agentAgencyId2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId2
     */
    public void setAgentAgencyId2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId3.
     * @return the value of agentAgencyId3.
	 * @see #setAgentAgencyId3
     */
    @MetaData (size=10, scale=0, offset=624, required=false)
    public String getAgentAgencyId3();
    	
    /**
     * Set the value of agentAgencyId3.
	 * @param value the new value of agentAgencyId3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId3
     */
    public void setAgentAgencyId3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId4.
     * @return the value of agentAgencyId4.
	 * @see #setAgentAgencyId4
     */
    @MetaData (size=10, scale=0, offset=634, required=false)
    public String getAgentAgencyId4();
    	
    /**
     * Set the value of agentAgencyId4.
	 * @param value the new value of agentAgencyId4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId4
     */
    public void setAgentAgencyId4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId5.
     * @return the value of agentAgencyId5.
	 * @see #setAgentAgencyId5
     */
    @MetaData (size=10, scale=0, offset=644, required=false)
    public String getAgentAgencyId5();
    	
    /**
     * Set the value of agentAgencyId5.
	 * @param value the new value of agentAgencyId5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId5
     */
    public void setAgentAgencyId5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId6.
     * @return the value of agentAgencyId6.
	 * @see #setAgentAgencyId6
     */
    @MetaData (size=10, scale=0, offset=654, required=false)
    public String getAgentAgencyId6();
    	
    /**
     * Set the value of agentAgencyId6.
	 * @param value the new value of agentAgencyId6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId6
     */
    public void setAgentAgencyId6(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId7.
     * @return the value of agentAgencyId7.
	 * @see #setAgentAgencyId7
     */
    @MetaData (size=10, scale=0, offset=664, required=false)
    public String getAgentAgencyId7();
    	
    /**
     * Set the value of agentAgencyId7.
	 * @param value the new value of agentAgencyId7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId7
     */
    public void setAgentAgencyId7(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId8.
     * @return the value of agentAgencyId8.
	 * @see #setAgentAgencyId8
     */
    @MetaData (size=10, scale=0, offset=674, required=false)
    public String getAgentAgencyId8();
    	
    /**
     * Set the value of agentAgencyId8.
	 * @param value the new value of agentAgencyId8.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId8
     */
    public void setAgentAgencyId8(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId9.
     * @return the value of agentAgencyId9.
	 * @see #setAgentAgencyId9
     */
    @MetaData (size=10, scale=0, offset=684, required=false)
    public String getAgentAgencyId9();
    	
    /**
     * Set the value of agentAgencyId9.
	 * @param value the new value of agentAgencyId9.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId9
     */
    public void setAgentAgencyId9(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId10.
     * @return the value of agentAgencyId10.
	 * @see #setAgentAgencyId10
     */
    @MetaData (size=10, scale=0, offset=694, required=false)
    public String getAgentAgencyId10();
    	
    /**
     * Set the value of agentAgencyId10.
	 * @param value the new value of agentAgencyId10.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId10
     */
    public void setAgentAgencyId10(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId11.
     * @return the value of agentAgencyId11.
	 * @see #setAgentAgencyId11
     */
    @MetaData (size=10, scale=0, offset=704, required=false)
    public String getAgentAgencyId11();
    	
    /**
     * Set the value of agentAgencyId11.
	 * @param value the new value of agentAgencyId11.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId11
     */
    public void setAgentAgencyId11(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId12.
     * @return the value of agentAgencyId12.
	 * @see #setAgentAgencyId12
     */
    @MetaData (size=10, scale=0, offset=714, required=false)
    public String getAgentAgencyId12();
    	
    /**
     * Set the value of agentAgencyId12.
	 * @param value the new value of agentAgencyId12.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId12
     */
    public void setAgentAgencyId12(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId13.
     * @return the value of agentAgencyId13.
	 * @see #setAgentAgencyId13
     */
    @MetaData (size=10, scale=0, offset=724, required=false)
    public String getAgentAgencyId13();
    	
    /**
     * Set the value of agentAgencyId13.
	 * @param value the new value of agentAgencyId13.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId13
     */
    public void setAgentAgencyId13(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId14.
     * @return the value of agentAgencyId14.
	 * @see #setAgentAgencyId14
     */
    @MetaData (size=10, scale=0, offset=734, required=false)
    public String getAgentAgencyId14();
    	
    /**
     * Set the value of agentAgencyId14.
	 * @param value the new value of agentAgencyId14.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId14
     */
    public void setAgentAgencyId14(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId15.
     * @return the value of agentAgencyId15.
	 * @see #setAgentAgencyId15
     */
    @MetaData (size=10, scale=0, offset=744, required=false)
    public String getAgentAgencyId15();
    	
    /**
     * Set the value of agentAgencyId15.
	 * @param value the new value of agentAgencyId15.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId15
     */
    public void setAgentAgencyId15(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId16.
     * @return the value of agentAgencyId16.
	 * @see #setAgentAgencyId16
     */
    @MetaData (size=10, scale=0, offset=754, required=false)
    public String getAgentAgencyId16();
    	
    /**
     * Set the value of agentAgencyId16.
	 * @param value the new value of agentAgencyId16.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId16
     */
    public void setAgentAgencyId16(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId17.
     * @return the value of agentAgencyId17.
	 * @see #setAgentAgencyId17
     */
    @MetaData (size=10, scale=0, offset=764, required=false)
    public String getAgentAgencyId17();
    	
    /**
     * Set the value of agentAgencyId17.
	 * @param value the new value of agentAgencyId17.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId17
     */
    public void setAgentAgencyId17(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId18.
     * @return the value of agentAgencyId18.
	 * @see #setAgentAgencyId18
     */
    @MetaData (size=10, scale=0, offset=774, required=false)
    public String getAgentAgencyId18();
    	
    /**
     * Set the value of agentAgencyId18.
	 * @param value the new value of agentAgencyId18.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId18
     */
    public void setAgentAgencyId18(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId19.
     * @return the value of agentAgencyId19.
	 * @see #setAgentAgencyId19
     */
    @MetaData (size=10, scale=0, offset=784, required=false)
    public String getAgentAgencyId19();
    	
    /**
     * Set the value of agentAgencyId19.
	 * @param value the new value of agentAgencyId19.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId19
     */
    public void setAgentAgencyId19(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId20.
     * @return the value of agentAgencyId20.
	 * @see #setAgentAgencyId20
     */
    @MetaData (size=10, scale=0, offset=794, required=false)
    public String getAgentAgencyId20();
    	
    /**
     * Set the value of agentAgencyId20.
	 * @param value the new value of agentAgencyId20.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId20
     */
    public void setAgentAgencyId20(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId21.
     * @return the value of agentAgencyId21.
	 * @see #setAgentAgencyId21
     */
    @MetaData (size=10, scale=0, offset=804, required=false)
    public String getAgentAgencyId21();
    	
    /**
     * Set the value of agentAgencyId21.
	 * @param value the new value of agentAgencyId21.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId21
     */
    public void setAgentAgencyId21(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId22.
     * @return the value of agentAgencyId22.
	 * @see #setAgentAgencyId22
     */
    @MetaData (size=10, scale=0, offset=814, required=false)
    public String getAgentAgencyId22();
    	
    /**
     * Set the value of agentAgencyId22.
	 * @param value the new value of agentAgencyId22.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId22
     */
    public void setAgentAgencyId22(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId23.
     * @return the value of agentAgencyId23.
	 * @see #setAgentAgencyId23
     */
    @MetaData (size=10, scale=0, offset=824, required=false)
    public String getAgentAgencyId23();
    	
    /**
     * Set the value of agentAgencyId23.
	 * @param value the new value of agentAgencyId23.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId23
     */
    public void setAgentAgencyId23(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId24.
     * @return the value of agentAgencyId24.
	 * @see #setAgentAgencyId24
     */
    @MetaData (size=10, scale=0, offset=834, required=false)
    public String getAgentAgencyId24();
    	
    /**
     * Set the value of agentAgencyId24.
	 * @param value the new value of agentAgencyId24.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId24
     */
    public void setAgentAgencyId24(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId25.
     * @return the value of agentAgencyId25.
	 * @see #setAgentAgencyId25
     */
    @MetaData (size=10, scale=0, offset=844, required=false)
    public String getAgentAgencyId25();
    	
    /**
     * Set the value of agentAgencyId25.
	 * @param value the new value of agentAgencyId25.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId25
     */
    public void setAgentAgencyId25(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId26.
     * @return the value of agentAgencyId26.
	 * @see #setAgentAgencyId26
     */
    @MetaData (size=10, scale=0, offset=854, required=false)
    public String getAgentAgencyId26();
    	
    /**
     * Set the value of agentAgencyId26.
	 * @param value the new value of agentAgencyId26.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId26
     */
    public void setAgentAgencyId26(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId27.
     * @return the value of agentAgencyId27.
	 * @see #setAgentAgencyId27
     */
    @MetaData (size=10, scale=0, offset=864, required=false)
    public String getAgentAgencyId27();
    	
    /**
     * Set the value of agentAgencyId27.
	 * @param value the new value of agentAgencyId27.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId27
     */
    public void setAgentAgencyId27(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId28.
     * @return the value of agentAgencyId28.
	 * @see #setAgentAgencyId28
     */
    @MetaData (size=10, scale=0, offset=874, required=false)
    public String getAgentAgencyId28();
    	
    /**
     * Set the value of agentAgencyId28.
	 * @param value the new value of agentAgencyId28.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId28
     */
    public void setAgentAgencyId28(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId29.
     * @return the value of agentAgencyId29.
	 * @see #setAgentAgencyId29
     */
    @MetaData (size=10, scale=0, offset=884, required=false)
    public String getAgentAgencyId29();
    	
    /**
     * Set the value of agentAgencyId29.
	 * @param value the new value of agentAgencyId29.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId29
     */
    public void setAgentAgencyId29(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId30.
     * @return the value of agentAgencyId30.
	 * @see #setAgentAgencyId30
     */
    @MetaData (size=10, scale=0, offset=894, required=false)
    public String getAgentAgencyId30();
    	
    /**
     * Set the value of agentAgencyId30.
	 * @param value the new value of agentAgencyId30.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId30
     */
    public void setAgentAgencyId30(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId31.
     * @return the value of agentAgencyId31.
	 * @see #setAgentAgencyId31
     */
    @MetaData (size=10, scale=0, offset=904, required=false)
    public String getAgentAgencyId31();
    	
    /**
     * Set the value of agentAgencyId31.
	 * @param value the new value of agentAgencyId31.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId31
     */
    public void setAgentAgencyId31(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId32.
     * @return the value of agentAgencyId32.
	 * @see #setAgentAgencyId32
     */
    @MetaData (size=10, scale=0, offset=914, required=false)
    public String getAgentAgencyId32();
    	
    /**
     * Set the value of agentAgencyId32.
	 * @param value the new value of agentAgencyId32.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId32
     */
    public void setAgentAgencyId32(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId33.
     * @return the value of agentAgencyId33.
	 * @see #setAgentAgencyId33
     */
    @MetaData (size=10, scale=0, offset=924, required=false)
    public String getAgentAgencyId33();
    	
    /**
     * Set the value of agentAgencyId33.
	 * @param value the new value of agentAgencyId33.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId33
     */
    public void setAgentAgencyId33(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId34.
     * @return the value of agentAgencyId34.
	 * @see #setAgentAgencyId34
     */
    @MetaData (size=10, scale=0, offset=934, required=false)
    public String getAgentAgencyId34();
    	
    /**
     * Set the value of agentAgencyId34.
	 * @param value the new value of agentAgencyId34.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId34
     */
    public void setAgentAgencyId34(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId35.
     * @return the value of agentAgencyId35.
	 * @see #setAgentAgencyId35
     */
    @MetaData (size=10, scale=0, offset=944, required=false)
    public String getAgentAgencyId35();
    	
    /**
     * Set the value of agentAgencyId35.
	 * @param value the new value of agentAgencyId35.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId35
     */
    public void setAgentAgencyId35(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId36.
     * @return the value of agentAgencyId36.
	 * @see #setAgentAgencyId36
     */
    @MetaData (size=10, scale=0, offset=954, required=false)
    public String getAgentAgencyId36();
    	
    /**
     * Set the value of agentAgencyId36.
	 * @param value the new value of agentAgencyId36.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId36
     */
    public void setAgentAgencyId36(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId37.
     * @return the value of agentAgencyId37.
	 * @see #setAgentAgencyId37
     */
    @MetaData (size=10, scale=0, offset=964, required=false)
    public String getAgentAgencyId37();
    	
    /**
     * Set the value of agentAgencyId37.
	 * @param value the new value of agentAgencyId37.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId37
     */
    public void setAgentAgencyId37(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId38.
     * @return the value of agentAgencyId38.
	 * @see #setAgentAgencyId38
     */
    @MetaData (size=10, scale=0, offset=974, required=false)
    public String getAgentAgencyId38();
    	
    /**
     * Set the value of agentAgencyId38.
	 * @param value the new value of agentAgencyId38.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId38
     */
    public void setAgentAgencyId38(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId39.
     * @return the value of agentAgencyId39.
	 * @see #setAgentAgencyId39
     */
    @MetaData (size=10, scale=0, offset=984, required=false)
    public String getAgentAgencyId39();
    	
    /**
     * Set the value of agentAgencyId39.
	 * @param value the new value of agentAgencyId39.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId39
     */
    public void setAgentAgencyId39(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId40.
     * @return the value of agentAgencyId40.
	 * @see #setAgentAgencyId40
     */
    @MetaData (size=10, scale=0, offset=994, required=false)
    public String getAgentAgencyId40();
    	
    /**
     * Set the value of agentAgencyId40.
	 * @param value the new value of agentAgencyId40.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId40
     */
    public void setAgentAgencyId40(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId41.
     * @return the value of agentAgencyId41.
	 * @see #setAgentAgencyId41
     */
    @MetaData (size=10, scale=0, offset=1004, required=false)
    public String getAgentAgencyId41();
    	
    /**
     * Set the value of agentAgencyId41.
	 * @param value the new value of agentAgencyId41.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId41
     */
    public void setAgentAgencyId41(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId42.
     * @return the value of agentAgencyId42.
	 * @see #setAgentAgencyId42
     */
    @MetaData (size=10, scale=0, offset=1014, required=false)
    public String getAgentAgencyId42();
    	
    /**
     * Set the value of agentAgencyId42.
	 * @param value the new value of agentAgencyId42.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId42
     */
    public void setAgentAgencyId42(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId43.
     * @return the value of agentAgencyId43.
	 * @see #setAgentAgencyId43
     */
    @MetaData (size=10, scale=0, offset=1024, required=false)
    public String getAgentAgencyId43();
    	
    /**
     * Set the value of agentAgencyId43.
	 * @param value the new value of agentAgencyId43.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId43
     */
    public void setAgentAgencyId43(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId44.
     * @return the value of agentAgencyId44.
	 * @see #setAgentAgencyId44
     */
    @MetaData (size=10, scale=0, offset=1034, required=false)
    public String getAgentAgencyId44();
    	
    /**
     * Set the value of agentAgencyId44.
	 * @param value the new value of agentAgencyId44.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId44
     */
    public void setAgentAgencyId44(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId45.
     * @return the value of agentAgencyId45.
	 * @see #setAgentAgencyId45
     */
    @MetaData (size=10, scale=0, offset=1044, required=false)
    public String getAgentAgencyId45();
    	
    /**
     * Set the value of agentAgencyId45.
	 * @param value the new value of agentAgencyId45.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId45
     */
    public void setAgentAgencyId45(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId46.
     * @return the value of agentAgencyId46.
	 * @see #setAgentAgencyId46
     */
    @MetaData (size=10, scale=0, offset=1054, required=false)
    public String getAgentAgencyId46();
    	
    /**
     * Set the value of agentAgencyId46.
	 * @param value the new value of agentAgencyId46.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId46
     */
    public void setAgentAgencyId46(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId47.
     * @return the value of agentAgencyId47.
	 * @see #setAgentAgencyId47
     */
    @MetaData (size=10, scale=0, offset=1064, required=false)
    public String getAgentAgencyId47();
    	
    /**
     * Set the value of agentAgencyId47.
	 * @param value the new value of agentAgencyId47.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId47
     */
    public void setAgentAgencyId47(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId48.
     * @return the value of agentAgencyId48.
	 * @see #setAgentAgencyId48
     */
    @MetaData (size=10, scale=0, offset=1074, required=false)
    public String getAgentAgencyId48();
    	
    /**
     * Set the value of agentAgencyId48.
	 * @param value the new value of agentAgencyId48.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId48
     */
    public void setAgentAgencyId48(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId49.
     * @return the value of agentAgencyId49.
	 * @see #setAgentAgencyId49
     */
    @MetaData (size=10, scale=0, offset=1084, required=false)
    public String getAgentAgencyId49();
    	
    /**
     * Set the value of agentAgencyId49.
	 * @param value the new value of agentAgencyId49.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId49
     */
    public void setAgentAgencyId49(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId50.
     * @return the value of agentAgencyId50.
	 * @see #setAgentAgencyId50
     */
    @MetaData (size=10, scale=0, offset=1094, required=false)
    public String getAgentAgencyId50();
    	
    /**
     * Set the value of agentAgencyId50.
	 * @param value the new value of agentAgencyId50.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId50
     */
    public void setAgentAgencyId50(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId51.
     * @return the value of agentAgencyId51.
	 * @see #setAgentAgencyId51
     */
    @MetaData (size=10, scale=0, offset=1104, required=false)
    public String getAgentAgencyId51();
    	
    /**
     * Set the value of agentAgencyId51.
	 * @param value the new value of agentAgencyId51.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId51
     */
    public void setAgentAgencyId51(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId52.
     * @return the value of agentAgencyId52.
	 * @see #setAgentAgencyId52
     */
    @MetaData (size=10, scale=0, offset=1114, required=false)
    public String getAgentAgencyId52();
    	
    /**
     * Set the value of agentAgencyId52.
	 * @param value the new value of agentAgencyId52.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId52
     */
    public void setAgentAgencyId52(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId53.
     * @return the value of agentAgencyId53.
	 * @see #setAgentAgencyId53
     */
    @MetaData (size=10, scale=0, offset=1124, required=false)
    public String getAgentAgencyId53();
    	
    /**
     * Set the value of agentAgencyId53.
	 * @param value the new value of agentAgencyId53.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId53
     */
    public void setAgentAgencyId53(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId54.
     * @return the value of agentAgencyId54.
	 * @see #setAgentAgencyId54
     */
    @MetaData (size=10, scale=0, offset=1134, required=false)
    public String getAgentAgencyId54();
    	
    /**
     * Set the value of agentAgencyId54.
	 * @param value the new value of agentAgencyId54.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId54
     */
    public void setAgentAgencyId54(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId55.
     * @return the value of agentAgencyId55.
	 * @see #setAgentAgencyId55
     */
    @MetaData (size=10, scale=0, offset=1144, required=false)
    public String getAgentAgencyId55();
    	
    /**
     * Set the value of agentAgencyId55.
	 * @param value the new value of agentAgencyId55.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId55
     */
    public void setAgentAgencyId55(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId56.
     * @return the value of agentAgencyId56.
	 * @see #setAgentAgencyId56
     */
    @MetaData (size=10, scale=0, offset=1154, required=false)
    public String getAgentAgencyId56();
    	
    /**
     * Set the value of agentAgencyId56.
	 * @param value the new value of agentAgencyId56.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId56
     */
    public void setAgentAgencyId56(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId57.
     * @return the value of agentAgencyId57.
	 * @see #setAgentAgencyId57
     */
    @MetaData (size=10, scale=0, offset=1164, required=false)
    public String getAgentAgencyId57();
    	
    /**
     * Set the value of agentAgencyId57.
	 * @param value the new value of agentAgencyId57.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId57
     */
    public void setAgentAgencyId57(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId58.
     * @return the value of agentAgencyId58.
	 * @see #setAgentAgencyId58
     */
    @MetaData (size=10, scale=0, offset=1174, required=false)
    public String getAgentAgencyId58();
    	
    /**
     * Set the value of agentAgencyId58.
	 * @param value the new value of agentAgencyId58.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId58
     */
    public void setAgentAgencyId58(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId59.
     * @return the value of agentAgencyId59.
	 * @see #setAgentAgencyId59
     */
    @MetaData (size=10, scale=0, offset=1184, required=false)
    public String getAgentAgencyId59();
    	
    /**
     * Set the value of agentAgencyId59.
	 * @param value the new value of agentAgencyId59.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId59
     */
    public void setAgentAgencyId59(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId60.
     * @return the value of agentAgencyId60.
	 * @see #setAgentAgencyId60
     */
    @MetaData (size=10, scale=0, offset=1194, required=false)
    public String getAgentAgencyId60();
    	
    /**
     * Set the value of agentAgencyId60.
	 * @param value the new value of agentAgencyId60.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId60
     */
    public void setAgentAgencyId60(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId61.
     * @return the value of agentAgencyId61.
	 * @see #setAgentAgencyId61
     */
    @MetaData (size=10, scale=0, offset=1204, required=false)
    public String getAgentAgencyId61();
    	
    /**
     * Set the value of agentAgencyId61.
	 * @param value the new value of agentAgencyId61.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId61
     */
    public void setAgentAgencyId61(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId62.
     * @return the value of agentAgencyId62.
	 * @see #setAgentAgencyId62
     */
    @MetaData (size=10, scale=0, offset=1214, required=false)
    public String getAgentAgencyId62();
    	
    /**
     * Set the value of agentAgencyId62.
	 * @param value the new value of agentAgencyId62.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId62
     */
    public void setAgentAgencyId62(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId63.
     * @return the value of agentAgencyId63.
	 * @see #setAgentAgencyId63
     */
    @MetaData (size=10, scale=0, offset=1224, required=false)
    public String getAgentAgencyId63();
    	
    /**
     * Set the value of agentAgencyId63.
	 * @param value the new value of agentAgencyId63.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId63
     */
    public void setAgentAgencyId63(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId64.
     * @return the value of agentAgencyId64.
	 * @see #setAgentAgencyId64
     */
    @MetaData (size=10, scale=0, offset=1234, required=false)
    public String getAgentAgencyId64();
    	
    /**
     * Set the value of agentAgencyId64.
	 * @param value the new value of agentAgencyId64.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId64
     */
    public void setAgentAgencyId64(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId65.
     * @return the value of agentAgencyId65.
	 * @see #setAgentAgencyId65
     */
    @MetaData (size=10, scale=0, offset=1244, required=false)
    public String getAgentAgencyId65();
    	
    /**
     * Set the value of agentAgencyId65.
	 * @param value the new value of agentAgencyId65.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId65
     */
    public void setAgentAgencyId65(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId66.
     * @return the value of agentAgencyId66.
	 * @see #setAgentAgencyId66
     */
    @MetaData (size=10, scale=0, offset=1254, required=false)
    public String getAgentAgencyId66();
    	
    /**
     * Set the value of agentAgencyId66.
	 * @param value the new value of agentAgencyId66.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId66
     */
    public void setAgentAgencyId66(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId67.
     * @return the value of agentAgencyId67.
	 * @see #setAgentAgencyId67
     */
    @MetaData (size=10, scale=0, offset=1264, required=false)
    public String getAgentAgencyId67();
    	
    /**
     * Set the value of agentAgencyId67.
	 * @param value the new value of agentAgencyId67.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId67
     */
    public void setAgentAgencyId67(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId68.
     * @return the value of agentAgencyId68.
	 * @see #setAgentAgencyId68
     */
    @MetaData (size=10, scale=0, offset=1274, required=false)
    public String getAgentAgencyId68();
    	
    /**
     * Set the value of agentAgencyId68.
	 * @param value the new value of agentAgencyId68.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId68
     */
    public void setAgentAgencyId68(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId69.
     * @return the value of agentAgencyId69.
	 * @see #setAgentAgencyId69
     */
    @MetaData (size=10, scale=0, offset=1284, required=false)
    public String getAgentAgencyId69();
    	
    /**
     * Set the value of agentAgencyId69.
	 * @param value the new value of agentAgencyId69.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId69
     */
    public void setAgentAgencyId69(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId70.
     * @return the value of agentAgencyId70.
	 * @see #setAgentAgencyId70
     */
    @MetaData (size=10, scale=0, offset=1294, required=false)
    public String getAgentAgencyId70();
    	
    /**
     * Set the value of agentAgencyId70.
	 * @param value the new value of agentAgencyId70.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId70
     */
    public void setAgentAgencyId70(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId71.
     * @return the value of agentAgencyId71.
	 * @see #setAgentAgencyId71
     */
    @MetaData (size=10, scale=0, offset=1304, required=false)
    public String getAgentAgencyId71();
    	
    /**
     * Set the value of agentAgencyId71.
	 * @param value the new value of agentAgencyId71.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId71
     */
    public void setAgentAgencyId71(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAgencyId72.
     * @return the value of agentAgencyId72.
	 * @see #setAgentAgencyId72
     */
    @MetaData (size=10, scale=0, offset=1314, required=false)
    public String getAgentAgencyId72();
    	
    /**
     * Set the value of agentAgencyId72.
	 * @param value the new value of agentAgencyId72.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAgencyId72
     */
    public void setAgentAgencyId72(String value) throws BusinessObjectException;
}
