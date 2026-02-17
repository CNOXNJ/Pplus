package com.csc.fsg.life.pplus.policy.bo;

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
 * Interface for PolicyHierarchyRecord object.
 */
public interface PolicyHierarchyRecord
	extends UserContextAware
{
    
    /**
     * Get the value of PolicyHierarchyRecordAlternatePhrKey.
     * @return the value of PolicyHierarchyRecordAlternatePhrKey.
	 * @see #setPolicyHierarchyRecordAlternatePhrKey
     */
    @MetaData (size=56, offset=0)
    public PolicyHierarchyRecordAlternatePhrKey getPolicyHierarchyRecordAlternatePhrKey();

    /**
	 * Sets the value of PolicyHierarchyRecordAlternatePhrKey.
	 * @param value the new value of PolicyHierarchyRecordAlternatePhrKey.
	 * @see #getPolicyHierarchyRecordAlternatePhrKey
	 */
    public void setPolicyHierarchyRecordAlternatePhrKey(PolicyHierarchyRecordAlternatePhrKey value);
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=56, required=false)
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
    @MetaData (size=15, scale=0, offset=59, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGroupCode.
     * @return the value of producerGroupCode.
	 * @see #setProducerGroupCode
     */
    @MetaData (size=2, scale=0, offset=74, required=false)
    public String getProducerGroupCode();
    	
    /**
     * Set the value of producerGroupCode.
	 * @param value the new value of producerGroupCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGroupCode
     */
    public void setProducerGroupCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentRoleCode.
     * @return the value of level1AgentRoleCode.
	 * @see #setLevel1AgentRoleCode
     */
    @MetaData (size=2, scale=0, offset=76, required=false)
    public String getLevel1AgentRoleCode();
    	
    /**
     * Set the value of level1AgentRoleCode.
	 * @param value the new value of level1AgentRoleCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentRoleCode
     */
    public void setLevel1AgentRoleCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentId.
     * @return the value of level1AgentId.
	 * @see #setLevel1AgentId
     */
    @MetaData (size=10, scale=0, offset=78, required=false)
    public String getLevel1AgentId();
    	
    /**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentId
     */
    public void setLevel1AgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AgentProfile.
     * @return the value of level1AgentProfile.
	 * @see #setLevel1AgentProfile
     */
    @MetaData (size=3, scale=0, offset=88, required=false)
    public String getLevel1AgentProfile();
    	
    /**
     * Set the value of level1AgentProfile.
	 * @param value the new value of level1AgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AgentProfile
     */
    public void setLevel1AgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=91, required=false)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevel.
     * @return the value of hierarchyLevel.
	 * @see #setHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=99, required=false)
    public String getHierarchyLevel();
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=101, required=false)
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
    @MetaData (size=3, scale=0, offset=111, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=114, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=122, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyEffectiveDate.
     * @return the value of hierarchyEffectiveDate.
	 * @see #setHierarchyEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=130, required=false)
    public Date getHierarchyEffectiveDate();
    	
    /**
     * Set the value of hierarchyEffectiveDate.
	 * @param value the new value of hierarchyEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyEffectiveDate
     */
    public void setHierarchyEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceBalance.
     * @return the value of advanceBalance.
	 * @see #setAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=138, required=false)
    public Double getAdvanceBalance();
    	
    /**
     * Set the value of advanceBalance.
	 * @param value the new value of advanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceBalance
     */
    public void setAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of contractTypeCode.
     * @return the value of contractTypeCode.
	 * @see #setContractTypeCode
     */
    @MetaData (size=6, scale=0, offset=144, required=false)
    public String getContractTypeCode();
    	
    /**
     * Set the value of contractTypeCode.
	 * @param value the new value of contractTypeCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractTypeCode
     */
    public void setContractTypeCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyHierarchyRecordFirstYearCommissions.
     * @return the value of PolicyHierarchyRecordFirstYearCommissions.
	 * @see #setPolicyHierarchyRecordFirstYearCommissions
     */
    @MetaData (size=24, offset=150)
    public PolicyHierarchyRecordFirstYearCommissions getPolicyHierarchyRecordFirstYearCommissions();

    /**
	 * Sets the value of PolicyHierarchyRecordFirstYearCommissions.
	 * @param value the new value of PolicyHierarchyRecordFirstYearCommissions.
	 * @see #getPolicyHierarchyRecordFirstYearCommissions
	 */
    public void setPolicyHierarchyRecordFirstYearCommissions(PolicyHierarchyRecordFirstYearCommissions value);
    
    /**
     * Get the value of PolicyHierarchyRecordRenewalCommissions.
     * @return the value of PolicyHierarchyRecordRenewalCommissions.
	 * @see #setPolicyHierarchyRecordRenewalCommissions
     */
    @MetaData (size=24, offset=174)
    public PolicyHierarchyRecordRenewalCommissions getPolicyHierarchyRecordRenewalCommissions();

    /**
	 * Sets the value of PolicyHierarchyRecordRenewalCommissions.
	 * @param value the new value of PolicyHierarchyRecordRenewalCommissions.
	 * @see #getPolicyHierarchyRecordRenewalCommissions
	 */
    public void setPolicyHierarchyRecordRenewalCommissions(PolicyHierarchyRecordRenewalCommissions value);
    
    /**
     * Get the value of assetBasedCommissions.
     * @return the value of assetBasedCommissions.
	 * @see #setAssetBasedCommissions
     */
    @MetaData (size=11, scale=2, offset=198, required=false)
    public Double getAssetBasedCommissions();
    	
    /**
     * Set the value of assetBasedCommissions.
	 * @param value the new value of assetBasedCommissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssetBasedCommissions
     */
    public void setAssetBasedCommissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of coiCommissions.
     * @return the value of coiCommissions.
	 * @see #setCoiCommissions
     */
    @MetaData (size=11, scale=2, offset=204, required=false)
    public Double getCoiCommissions();
    	
    /**
     * Set the value of coiCommissions.
	 * @param value the new value of coiCommissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoiCommissions
     */
    public void setCoiCommissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of surrenderedCommissions.
     * @return the value of surrenderedCommissions.
	 * @see #setSurrenderedCommissions
     */
    @MetaData (size=11, scale=2, offset=210, required=false)
    public Double getSurrenderedCommissions();
    	
    /**
     * Set the value of surrenderedCommissions.
	 * @param value the new value of surrenderedCommissions.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSurrenderedCommissions
     */
    public void setSurrenderedCommissions(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nextScheduledRecoupmentDate.
     * @return the value of nextScheduledRecoupmentDate.
	 * @see #setNextScheduledRecoupmentDate
     */
    @MetaData (size=8, scale=0, offset=216, required=false)
    public Date getNextScheduledRecoupmentDate();
    	
    /**
     * Set the value of nextScheduledRecoupmentDate.
	 * @param value the new value of nextScheduledRecoupmentDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextScheduledRecoupmentDate
     */
    public void setNextScheduledRecoupmentDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyHierarchyRecordServiceFees.
     * @return the value of PolicyHierarchyRecordServiceFees.
	 * @see #setPolicyHierarchyRecordServiceFees
     */
    @MetaData (size=24, offset=224)
    public PolicyHierarchyRecordServiceFees getPolicyHierarchyRecordServiceFees();

    /**
	 * Sets the value of PolicyHierarchyRecordServiceFees.
	 * @param value the new value of PolicyHierarchyRecordServiceFees.
	 * @see #getPolicyHierarchyRecordServiceFees
	 */
    public void setPolicyHierarchyRecordServiceFees(PolicyHierarchyRecordServiceFees value);
    
    /**
     * Get the value of expenseAllowances.
     * @return the value of expenseAllowances.
	 * @see #setExpenseAllowances
     */
    @MetaData (size=11, scale=2, offset=248, required=false)
    public Double getExpenseAllowances();
    	
    /**
     * Set the value of expenseAllowances.
	 * @param value the new value of expenseAllowances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExpenseAllowances
     */
    public void setExpenseAllowances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of surrenderedExpAllowances.
     * @return the value of surrenderedExpAllowances.
	 * @see #setSurrenderedExpAllowances
     */
    @MetaData (size=11, scale=2, offset=254, required=false)
    public Double getSurrenderedExpAllowances();
    	
    /**
     * Set the value of surrenderedExpAllowances.
	 * @param value the new value of surrenderedExpAllowances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSurrenderedExpAllowances
     */
    public void setSurrenderedExpAllowances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of cpmCounter.
     * @return the value of cpmCounter.
	 * @see #setCpmCounter
     */
    @MetaData (size=3, scale=0, offset=260, required=false)
    public Long getCpmCounter();
    	
    /**
     * Set the value of cpmCounter.
	 * @param value the new value of cpmCounter.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCpmCounter
     */
    public void setCpmCounter(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of waccIndicator.
     * @return the value of waccIndicator.
	 * @see #setWaccIndicator
     */
    @MetaData (size=1, scale=0, offset=262, required=false)
    public String getWaccIndicator();
    	
    /**
     * Set the value of waccIndicator.
	 * @param value the new value of waccIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWaccIndicator
     */
    public void setWaccIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseErrorCode.
     * @return the value of licenseErrorCode.
	 * @see #setLicenseErrorCode
     */
    @MetaData (size=4, scale=0, offset=263, required=false)
    public String getLicenseErrorCode();
    	
    /**
     * Set the value of licenseErrorCode.
	 * @param value the new value of licenseErrorCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseErrorCode
     */
    public void setLicenseErrorCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cafOtoCode.
     * @return the value of cafOtoCode.
	 * @see #setCafOtoCode
     */
    @MetaData (size=6, scale=0, offset=267, required=false)
    public String getCafOtoCode();
    	
    /**
     * Set the value of cafOtoCode.
	 * @param value the new value of cafOtoCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCafOtoCode
     */
    public void setCafOtoCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of retainedCommBalance.
     * @return the value of retainedCommBalance.
	 * @see #setRetainedCommBalance
     */
    @MetaData (size=11, scale=2, offset=317, required=false)
    public Double getRetainedCommBalance();
    	
    /**
     * Set the value of retainedCommBalance.
	 * @param value the new value of retainedCommBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRetainedCommBalance
     */
    public void setRetainedCommBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionRateOverride.
     * @return the value of commissionRateOverride.
	 * @see #setCommissionRateOverride
     */
    @MetaData (size=9, scale=6, offset=323, required=false)
    public Double getCommissionRateOverride();
    	
    /**
     * Set the value of commissionRateOverride.
	 * @param value the new value of commissionRateOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionRateOverride
     */
    public void setCommissionRateOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionRatePercent.
     * @return the value of commissionRatePercent.
	 * @see #setCommissionRatePercent
     */
    @MetaData (size=9, scale=8, offset=323, required=false)
    public Double getCommissionRatePercent();
    	
    /**
     * Set the value of commissionRatePercent.
	 * @param value the new value of commissionRatePercent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionRatePercent
     */
    public void setCommissionRatePercent(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionRatePct.
     * @return the value of commissionRatePct.
	 * @see #setCommissionRatePct
     */
    @MetaData (size=9, scale=0, offset=323, required=false)
    public Long getCommissionRatePct();
    	
    /**
     * Set the value of commissionRatePct.
	 * @param value the new value of commissionRatePct.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionRatePct
     */
    public void setCommissionRatePct(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of tableEntryOverride.
     * @return the value of tableEntryOverride.
	 * @see #setTableEntryOverride
     */
    @MetaData (size=3, scale=0, offset=328, required=false)
    public String getTableEntryOverride();
    	
    /**
     * Set the value of tableEntryOverride.
	 * @param value the new value of tableEntryOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTableEntryOverride
     */
    public void setTableEntryOverride(String value) throws BusinessObjectException;
    
    /**
     * Get the value of overrideIndicator.
     * @return the value of overrideIndicator.
	 * @see #setOverrideIndicator
     */
    @MetaData (size=1, scale=0, offset=331, required=false)
    public String getOverrideIndicator();
    	
    /**
     * Set the value of overrideIndicator.
	 * @param value the new value of overrideIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverrideIndicator
     */
    public void setOverrideIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyHierarchyRecordCoveragePhaseEntries.
	 * @return the value of PolicyHierarchyRecordCoveragePhaseEntries
     */
    @MetaData (size=3, occurrenceCount=99, offset=332)
    public List<PolicyHierarchyRecordCoveragePhaseEntries> getPolicyHierarchyRecordCoveragePhaseEntries();
    
    /**
     * Create an new instance of PolicyHierarchyRecordCoveragePhaseEntriesCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyHierarchyRecordCoveragePhaseEntries createPolicyHierarchyRecordCoveragePhaseEntries() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyHierarchyRecordCoveragePhaseEntries list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyHierarchyRecordCoveragePhaseEntries(PolicyHierarchyRecordCoveragePhaseEntries value) throws BusinessObjectException;
    
    
    /**
     * Get the value of PolicyHierarchyRecordSequenceNoEntries.
	 * @return the value of PolicyHierarchyRecordSequenceNoEntries
     */
    @MetaData (size=3, occurrenceCount=40, offset=629)
    public List<PolicyHierarchyRecordSequenceNoEntries> getPolicyHierarchyRecordSequenceNoEntries();
    
    /**
     * Create an new instance of PolicyHierarchyRecordSequenceNoEntriesCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyHierarchyRecordSequenceNoEntries createPolicyHierarchyRecordSequenceNoEntries() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyHierarchyRecordSequenceNoEntries list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyHierarchyRecordSequenceNoEntries(PolicyHierarchyRecordSequenceNoEntries value) throws BusinessObjectException;
    
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=749, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of positionTypeInd.
     * @return the value of positionTypeInd.
	 * @see #setPositionTypeInd
     */
    @MetaData (size=2, scale=0, offset=775, required=false)
    public String getPositionTypeInd();
    	
    /**
     * Set the value of positionTypeInd.
	 * @param value the new value of positionTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPositionTypeInd
     */
    public void setPositionTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of positionTypeIndNum.
     * @return the value of positionTypeIndNum.
	 * @see #setPositionTypeIndNum
     */
    @MetaData (size=2, scale=0, offset=775, required=false)
    public Long getPositionTypeIndNum();
    	
    /**
     * Set the value of positionTypeIndNum.
	 * @param value the new value of positionTypeIndNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPositionTypeIndNum
     */
    public void setPositionTypeIndNum(Long value) throws BusinessObjectException;
}
