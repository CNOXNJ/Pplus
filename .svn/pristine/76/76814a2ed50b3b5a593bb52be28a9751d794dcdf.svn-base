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
 * Interface for Contracts object.
 */
public interface Contracts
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
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of segmentId.
     * @return the value of segmentId.
	 * @see #setSegmentId
     */
    @MetaData (size=2, scale=0, offset=13, required=false)
    public String getSegmentId();
    	
    /**
     * Set the value of segmentId.
	 * @param value the new value of segmentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSegmentId
     */
    public void setSegmentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contractType.
     * @return the value of contractType.
	 * @see #setContractType
     */
    @MetaData (size=6, scale=0, offset=15, required=true)
    public String getContractType();
    	
    /**
     * Set the value of contractType.
	 * @param value the new value of contractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractType
     */
    public void setContractType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=21, required=false)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of templateId.
     * @return the value of templateId.
	 * @see #setTemplateId
     */
    @MetaData (size=10, scale=0, offset=45, required=false)
    public String getTemplateId();
    	
    /**
     * Set the value of templateId.
	 * @param value the new value of templateId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateId
     */
    public void setTemplateId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=55, required=false)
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
    @MetaData (size=8, scale=0, offset=63, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=71, required=true)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of statusCode.
     * @return the value of statusCode.
	 * @see #setStatusCode
     */
    @MetaData (size=1, scale=0, offset=79, required=true, avref="ContractStatusCode")
    public String getStatusCode();
    	
    /**
     * Set the value of statusCode.
	 * @param value the new value of statusCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatusCode
     */
    public void setStatusCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of replacementContractType.
     * @return the value of replacementContractType.
	 * @see #setReplacementContractType
     */
    @MetaData (size=6, scale=0, offset=82, required=false)
    public String getReplacementContractType();
    	
    /**
     * Set the value of replacementContractType.
	 * @param value the new value of replacementContractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReplacementContractType
     */
    public void setReplacementContractType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionVestingCode.
     * @return the value of commissionVestingCode.
	 * @see #setCommissionVestingCode
     */
    @MetaData (size=1, scale=0, offset=88, required=false, avref="CommissionVestingCode")
    public String getCommissionVestingCode();
    	
    /**
     * Set the value of commissionVestingCode.
	 * @param value the new value of commissionVestingCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionVestingCode
     */
    public void setCommissionVestingCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionVestingDuration.
     * @return the value of commissionVestingDuration.
	 * @see #setCommissionVestingDuration
     */
    @MetaData (size=2, scale=0, offset=89, required=false)
    public Long getCommissionVestingDuration();
    	
    /**
     * Set the value of commissionVestingDuration.
	 * @param value the new value of commissionVestingDuration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionVestingDuration
     */
    public void setCommissionVestingDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of abcQualifier.
     * @return the value of abcQualifier.
	 * @see #setAbcQualifier
     */
    @MetaData (size=1, scale=0, offset=91, required=false, avref="AbcQualifier")
    public String getAbcQualifier();
    	
    /**
     * Set the value of abcQualifier.
	 * @param value the new value of abcQualifier.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAbcQualifier
     */
    public void setAbcQualifier(String value) throws BusinessObjectException;
    
    /**
     * Get the value of abcFactor.
     * @return the value of abcFactor.
	 * @see #setAbcFactor
     */
    @MetaData (size=2, scale=0, offset=92, required=false)
    public Long getAbcFactor();
    	
    /**
     * Set the value of abcFactor.
	 * @param value the new value of abcFactor.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAbcFactor
     */
    public void setAbcFactor(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of previousContractType.
     * @return the value of previousContractType.
	 * @see #setPreviousContractType
     */
    @MetaData (size=6, scale=0, offset=94, required=false)
    public String getPreviousContractType();
    	
    /**
     * Set the value of previousContractType.
	 * @param value the new value of previousContractType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPreviousContractType
     */
    public void setPreviousContractType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of serviceFeeVestingCode.
     * @return the value of serviceFeeVestingCode.
	 * @see #setServiceFeeVestingCode
     */
    @MetaData (size=1, scale=0, offset=100, required=false, avref="ServiceFeeVestingCode")
    public String getServiceFeeVestingCode();
    	
    /**
     * Set the value of serviceFeeVestingCode.
	 * @param value the new value of serviceFeeVestingCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServiceFeeVestingCode
     */
    public void setServiceFeeVestingCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of serviceFeeVestingDuration.
     * @return the value of serviceFeeVestingDuration.
	 * @see #setServiceFeeVestingDuration
     */
    @MetaData (size=2, scale=0, offset=101, required=false)
    public Long getServiceFeeVestingDuration();
    	
    /**
     * Set the value of serviceFeeVestingDuration.
	 * @param value the new value of serviceFeeVestingDuration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServiceFeeVestingDuration
     */
    public void setServiceFeeVestingDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of expAllowanceVestingCode.
     * @return the value of expAllowanceVestingCode.
	 * @see #setExpAllowanceVestingCode
     */
    @MetaData (size=1, scale=0, offset=103, required=false, avref="ExpAllowanceVestingCode")
    public String getExpAllowanceVestingCode();
    	
    /**
     * Set the value of expAllowanceVestingCode.
	 * @param value the new value of expAllowanceVestingCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExpAllowanceVestingCode
     */
    public void setExpAllowanceVestingCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of expAllowanceVestingDuration.
     * @return the value of expAllowanceVestingDuration.
	 * @see #setExpAllowanceVestingDuration
     */
    @MetaData (size=2, scale=0, offset=104, required=false)
    public Long getExpAllowanceVestingDuration();
    	
    /**
     * Set the value of expAllowanceVestingDuration.
	 * @param value the new value of expAllowanceVestingDuration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExpAllowanceVestingDuration
     */
    public void setExpAllowanceVestingDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of abcVestingCode.
     * @return the value of abcVestingCode.
	 * @see #setAbcVestingCode
     */
    @MetaData (size=1, scale=0, offset=106, required=false, avref="AbcVestingCode")
    public String getAbcVestingCode();
    	
    /**
     * Set the value of abcVestingCode.
	 * @param value the new value of abcVestingCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAbcVestingCode
     */
    public void setAbcVestingCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of abcVestingDuration.
     * @return the value of abcVestingDuration.
	 * @see #setAbcVestingDuration
     */
    @MetaData (size=2, scale=0, offset=107, required=false)
    public Long getAbcVestingDuration();
    	
    /**
     * Set the value of abcVestingDuration.
	 * @param value the new value of abcVestingDuration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAbcVestingDuration
     */
    public void setAbcVestingDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=109, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateInd.
     * @return the value of templateInd.
	 * @see #setTemplateInd
     */
    @MetaData (size=1, scale=0, offset=135, required=false)
    public String getTemplateInd();
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of vestingRule.
     * @return the value of vestingRule.
	 * @see #setVestingRule
     */
    @MetaData (size=1, scale=0, offset=136, required=true, avref="VestingRule")
    public String getVestingRule();
    	
    /**
     * Set the value of vestingRule.
	 * @param value the new value of vestingRule.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getVestingRule
     */
    public void setVestingRule(String value) throws BusinessObjectException;
    
    /**
     * Get the value of durationCalcRule.
     * @return the value of durationCalcRule.
	 * @see #setDurationCalcRule
     */
    @MetaData (size=1, scale=0, offset=137, required=false)
    public String getDurationCalcRule();
    	
    /**
     * Set the value of durationCalcRule.
	 * @param value the new value of durationCalcRule.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDurationCalcRule
     */
    public void setDurationCalcRule(String value) throws BusinessObjectException;
    
    /**
     * Get the value of newTermDate.
     * @return the value of newTermDate.
	 * @see #setNewTermDate
     */
    @MetaData (size=8, scale=0, offset=138, required=false)
    public Date getNewTermDate();
    	
    /**
     * Set the value of newTermDate.
	 * @param value the new value of newTermDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNewTermDate
     */
    public void setNewTermDate(Date value) throws BusinessObjectException;
}
