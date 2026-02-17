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
 * Interface for AgentValidationLinkOutputAreaAgentHierarchy object.
 */
public interface AgentValidationLinkOutputAreaAgentHierarchy
	extends UserContextAware
{
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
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
    @MetaData (size=3, scale=0, offset=10, required=false)
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevel.
     * @return the value of hierarchyLevel.
	 * @see #setHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=13, required=false)
    public String getHierarchyLevel();
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contractTypeCode.
     * @return the value of contractTypeCode.
	 * @see #setContractTypeCode
     */
    @MetaData (size=6, scale=0, offset=15, required=false)
    public String getContractTypeCode();
    	
    /**
     * Set the value of contractTypeCode.
	 * @param value the new value of contractTypeCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractTypeCode
     */
    public void setContractTypeCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseStatus.
     * @return the value of licenseStatus.
	 * @see #setLicenseStatus
     */
    @MetaData (size=1, scale=0, offset=21, required=false)
    public String getLicenseStatus();
    	
    /**
     * Set the value of licenseStatus.
	 * @param value the new value of licenseStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseStatus
     */
    public void setLicenseStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionRateOverride.
     * @return the value of commissionRateOverride.
	 * @see #setCommissionRateOverride
     */
    @MetaData (size=9, scale=6, offset=22, required=false)
    public Double getCommissionRateOverride();
    	
    /**
     * Set the value of commissionRateOverride.
	 * @param value the new value of commissionRateOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionRateOverride
     */
    public void setCommissionRateOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of tableEntryOverride.
     * @return the value of tableEntryOverride.
	 * @see #setTableEntryOverride
     */
    @MetaData (size=3, scale=0, offset=27, required=false)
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
    @MetaData (size=1, scale=0, offset=30, required=false)
    public String getOverrideIndicator();
    	
    /**
     * Set the value of overrideIndicator.
	 * @param value the new value of overrideIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverrideIndicator
     */
    public void setOverrideIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of waccIndicator.
     * @return the value of waccIndicator.
	 * @see #setWaccIndicator
     */
    @MetaData (size=1, scale=0, offset=31, required=false)
    public String getWaccIndicator();
    	
    /**
     * Set the value of waccIndicator.
	 * @param value the new value of waccIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWaccIndicator
     */
    public void setWaccIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of brokerDealerNum.
     * @return the value of brokerDealerNum.
	 * @see #setBrokerDealerNum
     */
    @MetaData (size=5, scale=0, offset=32, required=false)
    public String getBrokerDealerNum();
    	
    /**
     * Set the value of brokerDealerNum.
	 * @param value the new value of brokerDealerNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBrokerDealerNum
     */
    public void setBrokerDealerNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of positionTypeInd.
     * @return the value of positionTypeInd.
	 * @see #setPositionTypeInd
     */
    @MetaData (size=2, scale=0, offset=37, required=false)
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
    @MetaData (size=2, scale=0, offset=37, required=false)
    public Long getPositionTypeIndNum();
    	
    /**
     * Set the value of positionTypeIndNum.
	 * @param value the new value of positionTypeIndNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPositionTypeIndNum
     */
    public void setPositionTypeIndNum(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of validationIndicatorCvg.
     * @return the value of validationIndicatorCvg.
	 * @see #setValidationIndicatorCvg
     */
    @MetaData (size=1, scale=0, offset=39, required=false)
    public String getValidationIndicatorCvg();
    	
    /**
     * Set the value of validationIndicatorCvg.
	 * @param value the new value of validationIndicatorCvg.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getValidationIndicatorCvg
     */
    public void setValidationIndicatorCvg(String value) throws BusinessObjectException;
    
    /**
     * Get the value of validationIndicatorSeq.
     * @return the value of validationIndicatorSeq.
	 * @see #setValidationIndicatorSeq
     */
    @MetaData (size=1, scale=0, offset=40, required=false)
    public String getValidationIndicatorSeq();
    	
    /**
     * Set the value of validationIndicatorSeq.
	 * @param value the new value of validationIndicatorSeq.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getValidationIndicatorSeq
     */
    public void setValidationIndicatorSeq(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseErrorCode.
     * @return the value of licenseErrorCode.
	 * @see #setLicenseErrorCode
     */
    @MetaData (size=4, scale=0, offset=41, required=false)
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
    @MetaData (size=6, scale=0, offset=45, required=false)
    public String getCafOtoCode();
    	
    /**
     * Set the value of cafOtoCode.
	 * @param value the new value of cafOtoCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCafOtoCode
     */
    public void setCafOtoCode(String value) throws BusinessObjectException;
}
