package com.csc.fsg.life.pplus.arch.bo;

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
 * Interface for InquiryRequest object.
 */
public interface InquiryRequest
	extends UserContextAware
{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of masterId.
     * @return the value of masterId.
	 * @see #setMasterId
     */
    @MetaData (size=15, scale=0, offset=3, required=false)
    public String getMasterId();
    	
    /**
     * Set the value of masterId.
	 * @param value the new value of masterId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterId
     */
    public void setMasterId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyId.
     * @return the value of agencyId.
	 * @see #setAgencyId
     */
    @MetaData (size=6, scale=0, offset=18, required=false)
    public String getAgencyId();
    	
    /**
     * Set the value of agencyId.
	 * @param value the new value of agencyId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyId
     */
    public void setAgencyId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=24, required=false)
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
    @MetaData (size=3, scale=0, offset=34, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statCompCode.
     * @return the value of statCompCode.
	 * @see #setStatCompCode
     */
    @MetaData (size=3, scale=0, offset=37, required=false)
    public String getStatCompCode();
    	
    /**
     * Set the value of statCompCode.
	 * @param value the new value of statCompCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatCompCode
     */
    public void setStatCompCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pplusDateKey.
     * @return the value of pplusDateKey.
	 * @see #setPplusDateKey
     */
    @MetaData (size=8, scale=0, offset=40, required=false)
    public Date getPplusDateKey();
    	
    /**
     * Set the value of pplusDateKey.
	 * @param value the new value of pplusDateKey.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPplusDateKey
     */
    public void setPplusDateKey(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pplusPolNum.
     * @return the value of pplusPolNum.
	 * @see #setPplusPolNum
     */
    @MetaData (size=15, scale=0, offset=48, required=false)
    public String getPplusPolNum();
    	
    /**
     * Set the value of pplusPolNum.
	 * @param value the new value of pplusPolNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPplusPolNum
     */
    public void setPplusPolNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGrp.
     * @return the value of producerGrp.
	 * @see #setProducerGrp
     */
    @MetaData (size=2, scale=0, offset=63, required=false)
    public String getProducerGrp();
    	
    /**
     * Set the value of producerGrp.
	 * @param value the new value of producerGrp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGrp
     */
    public void setProducerGrp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeTaxId.
     * @return the value of payeeTaxId.
	 * @see #setPayeeTaxId
     */
    @MetaData (size=15, scale=0, offset=65, required=false)
    public String getPayeeTaxId();
    	
    /**
     * Set the value of payeeTaxId.
	 * @param value the new value of payeeTaxId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeTaxId
     */
    public void setPayeeTaxId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeSufix.
     * @return the value of payeeSufix.
	 * @see #setPayeeSufix
     */
    @MetaData (size=1, scale=0, offset=80, required=false)
    public String getPayeeSufix();
    	
    /**
     * Set the value of payeeSufix.
	 * @param value the new value of payeeSufix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeSufix
     */
    public void setPayeeSufix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contractType.
     * @return the value of contractType.
	 * @see #setContractType
     */
    @MetaData (size=6, scale=0, offset=81, required=false)
    public String getContractType();
    	
    /**
     * Set the value of contractType.
	 * @param value the new value of contractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractType
     */
    public void setContractType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=87, required=false)
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseType.
     * @return the value of licenseType.
	 * @see #setLicenseType
     */
    @MetaData (size=1, scale=0, offset=90, required=false)
    public String getLicenseType();
    	
    /**
     * Set the value of licenseType.
	 * @param value the new value of licenseType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseType
     */
    public void setLicenseType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseNumber.
     * @return the value of licenseNumber.
	 * @see #setLicenseNumber
     */
    @MetaData (size=15, scale=0, offset=91, required=false)
    public String getLicenseNumber();
    	
    /**
     * Set the value of licenseNumber.
	 * @param value the new value of licenseNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseNumber
     */
    public void setLicenseNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pplusPayFrequency.
     * @return the value of pplusPayFrequency.
	 * @see #setPplusPayFrequency
     */
    @MetaData (size=2, scale=0, offset=106, required=false)
    public String getPplusPayFrequency();
    	
    /**
     * Set the value of pplusPayFrequency.
	 * @param value the new value of pplusPayFrequency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPplusPayFrequency
     */
    public void setPplusPayFrequency(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pplusDcWritingAgent.
     * @return the value of pplusDcWritingAgent.
	 * @see #setPplusDcWritingAgent
     */
    @MetaData (size=10, scale=0, offset=108, required=false)
    public String getPplusDcWritingAgent();
    	
    /**
     * Set the value of pplusDcWritingAgent.
	 * @param value the new value of pplusDcWritingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPplusDcWritingAgent
     */
    public void setPplusDcWritingAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of writingAgentProfile.
     * @return the value of writingAgentProfile.
	 * @see #setWritingAgentProfile
     */
    @MetaData (size=3, scale=0, offset=118, required=false)
    public String getWritingAgentProfile();
    	
    /**
     * Set the value of writingAgentProfile.
	 * @param value the new value of writingAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWritingAgentProfile
     */
    public void setWritingAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of translNumber.
     * @return the value of translNumber.
	 * @see #setTranslNumber
     */
    @MetaData (size=10, scale=0, offset=121, required=false)
    public String getTranslNumber();
    	
    /**
     * Set the value of translNumber.
	 * @param value the new value of translNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTranslNumber
     */
    public void setTranslNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pplusTermDate.
     * @return the value of pplusTermDate.
	 * @see #setPplusTermDate
     */
    @MetaData (size=8, scale=0, offset=131, required=false)
    public Date getPplusTermDate();
    	
    /**
     * Set the value of pplusTermDate.
	 * @param value the new value of pplusTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPplusTermDate
     */
    public void setPplusTermDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of addressId.
     * @return the value of addressId.
	 * @see #setAddressId
     */
    @MetaData (size=10, scale=0, offset=139, required=false)
    public String getAddressId();
    	
    /**
     * Set the value of addressId.
	 * @param value the new value of addressId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressId
     */
    public void setAddressId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressRecordType.
     * @return the value of addressRecordType.
	 * @see #setAddressRecordType
     */
    @MetaData (size=2, scale=0, offset=149, required=false)
    public Long getAddressRecordType();
    	
    /**
     * Set the value of addressRecordType.
	 * @param value the new value of addressRecordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressRecordType
     */
    public void setAddressRecordType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of addressType.
     * @return the value of addressType.
	 * @see #setAddressType
     */
    @MetaData (size=2, scale=0, offset=151, required=false)
    public Long getAddressType();
    	
    /**
     * Set the value of addressType.
	 * @param value the new value of addressType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressType
     */
    public void setAddressType(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of masterAgentId.
     * @return the value of masterAgentId.
	 * @see #setMasterAgentId
     */
    @MetaData (size=10, scale=0, offset=153, required=false)
    public String getMasterAgentId();
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planCode.
     * @return the value of planCode.
	 * @see #setPlanCode
     */
    @MetaData (size=6, scale=0, offset=163, required=false)
    public String getPlanCode();
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyCompanyCode.
     * @return the value of historyCompanyCode.
	 * @see #setHistoryCompanyCode
     */
    @MetaData (size=3, scale=0, offset=169, required=false)
    public String getHistoryCompanyCode();
    	
    /**
     * Set the value of historyCompanyCode.
	 * @param value the new value of historyCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryCompanyCode
     */
    public void setHistoryCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyPolicyNumber.
     * @return the value of historyPolicyNumber.
	 * @see #setHistoryPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=172, required=false)
    public String getHistoryPolicyNumber();
    	
    /**
     * Set the value of historyPolicyNumber.
	 * @param value the new value of historyPolicyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryPolicyNumber
     */
    public void setHistoryPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyAgentId.
     * @return the value of historyAgentId.
	 * @see #setHistoryAgentId
     */
    @MetaData (size=10, scale=0, offset=187, required=false)
    public String getHistoryAgentId();
    	
    /**
     * Set the value of historyAgentId.
	 * @param value the new value of historyAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryAgentId
     */
    public void setHistoryAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyFileCode.
     * @return the value of policyFileCode.
	 * @see #setPolicyFileCode
     */
    @MetaData (size=5, scale=0, offset=197, required=false)
    public Long getPolicyFileCode();
    	
    /**
     * Set the value of policyFileCode.
	 * @param value the new value of policyFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyFileCode
     */
    public void setPolicyFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=202, required=false)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of functionType.
     * @return the value of functionType.
	 * @see #setFunctionType
     */
    @MetaData (size=1, scale=0, offset=210, required=false)
    public String getFunctionType();
    	
    /**
     * Set the value of functionType.
	 * @param value the new value of functionType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFunctionType
     */
    public void setFunctionType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageSequenceNo.
     * @return the value of coverageSequenceNo.
	 * @see #setCoverageSequenceNo
     */
    @MetaData (size=2, scale=0, offset=211, required=false)
    public String getCoverageSequenceNo();
    	
    /**
     * Set the value of coverageSequenceNo.
	 * @param value the new value of coverageSequenceNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageSequenceNo
     */
    public void setCoverageSequenceNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dcTrx.
     * @return the value of dcTrx.
	 * @see #setDcTrx
     */
    @MetaData (size=4, scale=0, offset=213, required=false)
    public String getDcTrx();
    	
    /**
     * Set the value of dcTrx.
	 * @param value the new value of dcTrx.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDcTrx
     */
    public void setDcTrx(String value) throws BusinessObjectException;
    
    /**
     * Get the value of startDate.
     * @return the value of startDate.
	 * @see #setStartDate
     */
    @MetaData (size=8, scale=0, offset=217, required=false)
    public Date getStartDate();
    	
    /**
     * Set the value of startDate.
	 * @param value the new value of startDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStartDate
     */
    public void setStartDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of endDate.
     * @return the value of endDate.
	 * @see #setEndDate
     */
    @MetaData (size=8, scale=0, offset=225, required=false)
    public Date getEndDate();
    	
    /**
     * Set the value of endDate.
	 * @param value the new value of endDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEndDate
     */
    public void setEndDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of db2TimeStamp.
     * @return the value of db2TimeStamp.
	 * @see #setDb2TimeStamp
     */
    @MetaData (size=26, scale=0, offset=233, required=false)
    public String getDb2TimeStamp();
    	
    /**
     * Set the value of db2TimeStamp.
	 * @param value the new value of db2TimeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDb2TimeStamp
     */
    public void setDb2TimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pplusApptType.
     * @return the value of pplusApptType.
	 * @see #setPplusApptType
     */
    @MetaData (size=1, scale=0, offset=259, required=false)
    public String getPplusApptType();
    	
    /**
     * Set the value of pplusApptType.
	 * @param value the new value of pplusApptType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPplusApptType
     */
    public void setPplusApptType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentFileCode.
     * @return the value of agentFileCode.
	 * @see #setAgentFileCode
     */
    @MetaData (size=9, scale=0, offset=260, required=false)
    public Long getAgentFileCode();
    	
    /**
     * Set the value of agentFileCode.
	 * @param value the new value of agentFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentFileCode
     */
    public void setAgentFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of transId.
     * @return the value of transId.
	 * @see #setTransId
     */
    @MetaData (size=4, scale=0, offset=269, required=false)
    public String getTransId();
    	
    /**
     * Set the value of transId.
	 * @param value the new value of transId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTransId
     */
    public void setTransId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevel.
     * @return the value of hierarchyLevel.
	 * @see #setHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=273, required=false)
    public Long getHierarchyLevel();
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of noteType.
     * @return the value of noteType.
	 * @see #setNoteType
     */
    @MetaData (size=4, scale=0, offset=275, required=false)
    public String getNoteType();
    	
    /**
     * Set the value of noteType.
	 * @param value the new value of noteType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoteType
     */
    public void setNoteType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planId.
     * @return the value of planId.
	 * @see #setPlanId
     */
    @MetaData (size=15, scale=0, offset=279, required=false)
    public String getPlanId();
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanId
     */
    public void setPlanId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentType.
     * @return the value of agentType.
	 * @see #setAgentType
     */
    @MetaData (size=1, scale=0, offset=294, required=false)
    public String getAgentType();
    	
    /**
     * Set the value of agentType.
	 * @param value the new value of agentType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentType
     */
    public void setAgentType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of fetchDate.
     * @return the value of fetchDate.
	 * @see #setFetchDate
     */
    @MetaData (size=7, scale=0, offset=295, required=false)
    public Long getFetchDate();
    	
    /**
     * Set the value of fetchDate.
	 * @param value the new value of fetchDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFetchDate
     */
    public void setFetchDate(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of fetchTime.
     * @return the value of fetchTime.
	 * @see #setFetchTime
     */
    @MetaData (size=7, scale=0, offset=302, required=false)
    public Long getFetchTime();
    	
    /**
     * Set the value of fetchTime.
	 * @param value the new value of fetchTime.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFetchTime
     */
    public void setFetchTime(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of groupProcessInd.
     * @return the value of groupProcessInd.
	 * @see #setGroupProcessInd
     */
    @MetaData (size=1, scale=0, offset=309, required=false)
    public String getGroupProcessInd();
    	
    /**
     * Set the value of groupProcessInd.
	 * @param value the new value of groupProcessInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupProcessInd
     */
    public void setGroupProcessInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of recordType.
     * @return the value of recordType.
	 * @see #setRecordType
     */
    @MetaData (size=1, scale=0, offset=310, required=false)
    public String getRecordType();
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecordType
     */
    public void setRecordType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of origEffectiveDate.
     * @return the value of origEffectiveDate.
	 * @see #setOrigEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=311, required=false)
    public Date getOrigEffectiveDate();
    	
    /**
     * Set the value of origEffectiveDate.
	 * @param value the new value of origEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOrigEffectiveDate
     */
    public void setOrigEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of historyProcessDate.
     * @return the value of historyProcessDate.
	 * @see #setHistoryProcessDate
     */
    @MetaData (size=8, scale=0, offset=319, required=false)
    public Date getHistoryProcessDate();
    	
    /**
     * Set the value of historyProcessDate.
	 * @param value the new value of historyProcessDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryProcessDate
     */
    public void setHistoryProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of roleCode.
     * @return the value of roleCode.
	 * @see #setRoleCode
     */
    @MetaData (size=2, scale=0, offset=327, required=false)
    public String getRoleCode();
    	
    /**
     * Set the value of roleCode.
	 * @param value the new value of roleCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRoleCode
     */
    public void setRoleCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of signingAgent.
     * @return the value of signingAgent.
	 * @see #setSigningAgent
     */
    @MetaData (size=10, scale=0, offset=329, required=false)
    public String getSigningAgent();
    	
    /**
     * Set the value of signingAgent.
	 * @param value the new value of signingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSigningAgent
     */
    public void setSigningAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=339, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of enteredName.
     * @return the value of enteredName.
	 * @see #setEnteredName
     */
    @MetaData (size=80, scale=0, offset=347, required=false)
    public String getEnteredName();
    	
    /**
     * Set the value of enteredName.
	 * @param value the new value of enteredName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEnteredName
     */
    public void setEnteredName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of enteredFirstName.
     * @return the value of enteredFirstName.
	 * @see #setEnteredFirstName
     */
    @MetaData (size=25, scale=0, offset=427, required=false)
    public String getEnteredFirstName();
    	
    /**
     * Set the value of enteredFirstName.
	 * @param value the new value of enteredFirstName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEnteredFirstName
     */
    public void setEnteredFirstName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of enteredRecordType.
     * @return the value of enteredRecordType.
	 * @see #setEnteredRecordType
     */
    @MetaData (size=1, scale=0, offset=452, required=false)
    public String getEnteredRecordType();
    	
    /**
     * Set the value of enteredRecordType.
	 * @param value the new value of enteredRecordType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEnteredRecordType
     */
    public void setEnteredRecordType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of alfaNameKey.
     * @return the value of alfaNameKey.
	 * @see #setAlfaNameKey
     */
    @MetaData (size=80, scale=0, offset=453, required=false)
    public String getAlfaNameKey();
    	
    /**
     * Set the value of alfaNameKey.
	 * @param value the new value of alfaNameKey.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAlfaNameKey
     */
    public void setAlfaNameKey(String value) throws BusinessObjectException;
    
    /**
     * Get the value of errorCode.
     * @return the value of errorCode.
	 * @see #setErrorCode
     */
    @MetaData (size=4, scale=0, offset=533, required=false)
    public String getErrorCode();
    	
    /**
     * Set the value of errorCode.
	 * @param value the new value of errorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getErrorCode
     */
    public void setErrorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of groupProcInd.
     * @return the value of groupProcInd.
	 * @see #setGroupProcInd
     */
    @MetaData (size=1, scale=0, offset=537, required=false)
    public String getGroupProcInd();
    	
    /**
     * Set the value of groupProcInd.
	 * @param value the new value of groupProcInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupProcInd
     */
    public void setGroupProcInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dateProcessed.
     * @return the value of dateProcessed.
	 * @see #setDateProcessed
     */
    @MetaData (size=7, scale=0, offset=538, required=false)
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
    @MetaData (size=7, scale=0, offset=542, required=false)
    public Long getTimeProcessed();
    	
    /**
     * Set the value of timeProcessed.
	 * @param value the new value of timeProcessed.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeProcessed
     */
    public void setTimeProcessed(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of originatorCode.
     * @return the value of originatorCode.
	 * @see #setOriginatorCode
     */
    @MetaData (size=8, scale=0, offset=546, required=false)
    public String getOriginatorCode();
    	
    /**
     * Set the value of originatorCode.
	 * @param value the new value of originatorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginatorCode
     */
    public void setOriginatorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deletedRevisedInd.
     * @return the value of deletedRevisedInd.
	 * @see #setDeletedRevisedInd
     */
    @MetaData (size=1, scale=0, offset=554, required=false)
    public String getDeletedRevisedInd();
    	
    /**
     * Set the value of deletedRevisedInd.
	 * @param value the new value of deletedRevisedInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeletedRevisedInd
     */
    public void setDeletedRevisedInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of moreIndicator.
     * @return the value of moreIndicator.
	 * @see #setMoreIndicator
     */
    @MetaData (size=1, scale=0, offset=555, required=false)
    public String getMoreIndicator();
    	
    /**
     * Set the value of moreIndicator.
	 * @param value the new value of moreIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMoreIndicator
     */
    public void setMoreIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of previousIndicator.
     * @return the value of previousIndicator.
	 * @see #setPreviousIndicator
     */
    @MetaData (size=1, scale=0, offset=556, required=false)
    public String getPreviousIndicator();
    	
    /**
     * Set the value of previousIndicator.
	 * @param value the new value of previousIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPreviousIndicator
     */
    public void setPreviousIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextInquiryRetrievalKey.
     * @return the value of nextInquiryRetrievalKey.
	 * @see #setNextInquiryRetrievalKey
     */
    @MetaData (size=100, scale=0, offset=557, required=false)
    public byte[] getNextInquiryRetrievalKey();
    	
    /**
     * Set the value of nextInquiryRetrievalKey.
	 * @param value the new value of nextInquiryRetrievalKey.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextInquiryRetrievalKey
     */
    public void setNextInquiryRetrievalKey(byte[] value) throws BusinessObjectException;
    
    /**
     * Get the value of payHoldIndicator.
     * @return the value of payHoldIndicator.
	 * @see #setPayHoldIndicator
     */
    @MetaData (size=1, scale=0, offset=657, required=false)
    public String getPayHoldIndicator();
    	
    /**
     * Set the value of payHoldIndicator.
	 * @param value the new value of payHoldIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayHoldIndicator
     */
    public void setPayHoldIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of goalLevel.
     * @return the value of goalLevel.
	 * @see #setGoalLevel
     */
    @MetaData (size=2, scale=0, offset=658, required=false)
    public String getGoalLevel();
    	
    /**
     * Set the value of goalLevel.
	 * @param value the new value of goalLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGoalLevel
     */
    public void setGoalLevel(String value) throws BusinessObjectException;
}
