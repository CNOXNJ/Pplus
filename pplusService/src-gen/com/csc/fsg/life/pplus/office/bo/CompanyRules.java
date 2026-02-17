package com.csc.fsg.life.pplus.office.bo;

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
 * Interface for CompanyRules object.
 */
public interface CompanyRules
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
     * Get the value of companyName.
     * @return the value of companyName.
	 * @see #setCompanyName
     */
    @MetaData (size=80, scale=0, offset=3, required=false)
    public String getCompanyName();
    	
    /**
     * Set the value of companyName.
	 * @param value the new value of companyName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyName
     */
    public void setCompanyName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of address1.
     * @return the value of address1.
	 * @see #setAddress1
     */
    @MetaData (size=35, scale=0, offset=83, required=false)
    public String getAddress1();
    	
    /**
     * Set the value of address1.
	 * @param value the new value of address1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddress1
     */
    public void setAddress1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of address2.
     * @return the value of address2.
	 * @see #setAddress2
     */
    @MetaData (size=35, scale=0, offset=118, required=false)
    public String getAddress2();
    	
    /**
     * Set the value of address2.
	 * @param value the new value of address2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddress2
     */
    public void setAddress2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of address3.
     * @return the value of address3.
	 * @see #setAddress3
     */
    @MetaData (size=35, scale=0, offset=153, required=false)
    public String getAddress3();
    	
    /**
     * Set the value of address3.
	 * @param value the new value of address3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddress3
     */
    public void setAddress3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of address4.
     * @return the value of address4.
	 * @see #setAddress4
     */
    @MetaData (size=35, scale=0, offset=188, required=false)
    public String getAddress4();
    	
    /**
     * Set the value of address4.
	 * @param value the new value of address4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddress4
     */
    public void setAddress4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of address5.
     * @return the value of address5.
	 * @see #setAddress5
     */
    @MetaData (size=35, scale=0, offset=223, required=false)
    public String getAddress5();
    	
    /**
     * Set the value of address5.
	 * @param value the new value of address5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddress5
     */
    public void setAddress5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cityCode.
     * @return the value of cityCode.
	 * @see #setCityCode
     */
    @MetaData (size=30, scale=0, offset=223, required=false)
    public String getCityCode();
    	
    /**
     * Set the value of cityCode.
	 * @param value the new value of cityCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCityCode
     */
    public void setCityCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=253, required=false, avref="StateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipCodePref.
     * @return the value of zipCodePref.
	 * @see #setZipCodePref
     */
    @MetaData (size=5, scale=0, offset=258, required=false)
    public String getZipCodePref();
    	
    /**
     * Set the value of zipCodePref.
	 * @param value the new value of zipCodePref.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipCodePref
     */
    public void setZipCodePref(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipCodeSuff.
     * @return the value of zipCodeSuff.
	 * @see #setZipCodeSuff
     */
    @MetaData (size=4, scale=0, offset=263, required=false)
    public String getZipCodeSuff();
    	
    /**
     * Set the value of zipCodeSuff.
	 * @param value the new value of zipCodeSuff.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipCodeSuff
     */
    public void setZipCodeSuff(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countryCode.
     * @return the value of countryCode.
	 * @see #setCountryCode
     */
    @MetaData (size=2, scale=0, offset=273, required=false, avref="CountryCode")
    public String getCountryCode();
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of companyTaxId.
     * @return the value of companyTaxId.
	 * @see #setCompanyTaxId
     */
    @MetaData (size=15, scale=0, offset=275, required=false)
    public String getCompanyTaxId();
    	
    /**
     * Set the value of companyTaxId.
	 * @param value the new value of companyTaxId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyTaxId
     */
    public void setCompanyTaxId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of companyTaxInd.
     * @return the value of companyTaxInd.
	 * @see #setCompanyTaxInd
     */
    @MetaData (size=1, scale=0, offset=290, required=false)
    public String getCompanyTaxInd();
    	
    /**
     * Set the value of companyTaxInd.
	 * @param value the new value of companyTaxInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyTaxInd
     */
    public void setCompanyTaxInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of homeOfficeAgentId.
     * @return the value of homeOfficeAgentId.
	 * @see #setHomeOfficeAgentId
     */
    @MetaData (size=10, scale=0, offset=291, required=false)
    public String getHomeOfficeAgentId();
    	
    /**
     * Set the value of homeOfficeAgentId.
	 * @param value the new value of homeOfficeAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHomeOfficeAgentId
     */
    public void setHomeOfficeAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of homeOfficeAgentProfile.
     * @return the value of homeOfficeAgentProfile.
	 * @see #setHomeOfficeAgentProfile
     */
    @MetaData (size=3, scale=0, offset=301, required=false, avref="AgentProfile")
    public String getHomeOfficeAgentProfile();
    	
    /**
     * Set the value of homeOfficeAgentProfile.
	 * @param value the new value of homeOfficeAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHomeOfficeAgentProfile
     */
    public void setHomeOfficeAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of homeOfficeRevrAgent.
     * @return the value of homeOfficeRevrAgent.
	 * @see #setHomeOfficeRevrAgent
     */
    @MetaData (size=10, scale=0, offset=304, required=false)
    public String getHomeOfficeRevrAgent();
    	
    /**
     * Set the value of homeOfficeRevrAgent.
	 * @param value the new value of homeOfficeRevrAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHomeOfficeRevrAgent
     */
    public void setHomeOfficeRevrAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of homeOfficeRevrProfile.
     * @return the value of homeOfficeRevrProfile.
	 * @see #setHomeOfficeRevrProfile
     */
    @MetaData (size=3, scale=0, offset=314, required=false)
    public String getHomeOfficeRevrProfile();
    	
    /**
     * Set the value of homeOfficeRevrProfile.
	 * @param value the new value of homeOfficeRevrProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHomeOfficeRevrProfile
     */
    public void setHomeOfficeRevrProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of homeOfficeRevrLevel.
     * @return the value of homeOfficeRevrLevel.
	 * @see #setHomeOfficeRevrLevel
     */
    @MetaData (size=2, scale=0, offset=317, required=false, avref="HierarchyLevel")
    public Long getHomeOfficeRevrLevel();
    	
    /**
     * Set the value of homeOfficeRevrLevel.
	 * @param value the new value of homeOfficeRevrLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHomeOfficeRevrLevel
     */
    public void setHomeOfficeRevrLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of minimumCheckAmount.
     * @return the value of minimumCheckAmount.
	 * @see #setMinimumCheckAmount
     */
    @MetaData (size=11, scale=2, offset=319, required=false)
    public Double getMinimumCheckAmount();
    	
    /**
     * Set the value of minimumCheckAmount.
	 * @param value the new value of minimumCheckAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinimumCheckAmount
     */
    public void setMinimumCheckAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of maximumAdvanceAmount.
     * @return the value of maximumAdvanceAmount.
	 * @see #setMaximumAdvanceAmount
     */
    @MetaData (size=11, scale=2, offset=325, required=false)
    public Double getMaximumAdvanceAmount();
    	
    /**
     * Set the value of maximumAdvanceAmount.
	 * @param value the new value of maximumAdvanceAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaximumAdvanceAmount
     */
    public void setMaximumAdvanceAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of submitRecoupmentDaysAnnuity.
     * @return the value of submitRecoupmentDaysAnnuity.
	 * @see #setSubmitRecoupmentDaysAnnuity
     */
    @MetaData (size=3, scale=0, offset=331, required=false)
    public Long getSubmitRecoupmentDaysAnnuity();
    	
    /**
     * Set the value of submitRecoupmentDaysAnnuity.
	 * @param value the new value of submitRecoupmentDaysAnnuity.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubmitRecoupmentDaysAnnuity
     */
    public void setSubmitRecoupmentDaysAnnuity(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of submitRecoupmentDaysLife.
     * @return the value of submitRecoupmentDaysLife.
	 * @see #setSubmitRecoupmentDaysLife
     */
    @MetaData (size=3, scale=0, offset=333, required=false)
    public Long getSubmitRecoupmentDaysLife();
    	
    /**
     * Set the value of submitRecoupmentDaysLife.
	 * @param value the new value of submitRecoupmentDaysLife.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSubmitRecoupmentDaysLife
     */
    public void setSubmitRecoupmentDaysLife(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of issueRecoupmentDaysAnnuity.
     * @return the value of issueRecoupmentDaysAnnuity.
	 * @see #setIssueRecoupmentDaysAnnuity
     */
    @MetaData (size=3, scale=0, offset=335, required=false)
    public Long getIssueRecoupmentDaysAnnuity();
    	
    /**
     * Set the value of issueRecoupmentDaysAnnuity.
	 * @param value the new value of issueRecoupmentDaysAnnuity.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueRecoupmentDaysAnnuity
     */
    public void setIssueRecoupmentDaysAnnuity(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of issueRecoupmentDaysLife.
     * @return the value of issueRecoupmentDaysLife.
	 * @see #setIssueRecoupmentDaysLife
     */
    @MetaData (size=3, scale=0, offset=337, required=false)
    public Long getIssueRecoupmentDaysLife();
    	
    /**
     * Set the value of issueRecoupmentDaysLife.
	 * @param value the new value of issueRecoupmentDaysLife.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueRecoupmentDaysLife
     */
    public void setIssueRecoupmentDaysLife(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of increaseRecoupmentDays.
     * @return the value of increaseRecoupmentDays.
	 * @see #setIncreaseRecoupmentDays
     */
    @MetaData (size=3, scale=0, offset=339, required=false)
    public Long getIncreaseRecoupmentDays();
    	
    /**
     * Set the value of increaseRecoupmentDays.
	 * @param value the new value of increaseRecoupmentDays.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIncreaseRecoupmentDays
     */
    public void setIncreaseRecoupmentDays(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of recoupmentDateCalcIndicator.
     * @return the value of recoupmentDateCalcIndicator.
	 * @see #setRecoupmentDateCalcIndicator
     */
    @MetaData (size=1, scale=0, offset=341, required=false, avref="RecoupmentDateCalcInd")
    public String getRecoupmentDateCalcIndicator();
    	
    /**
     * Set the value of recoupmentDateCalcIndicator.
	 * @param value the new value of recoupmentDateCalcIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRecoupmentDateCalcIndicator
     */
    public void setRecoupmentDateCalcIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentVerifyDateUsageCode.
     * @return the value of agentVerifyDateUsageCode.
	 * @see #setAgentVerifyDateUsageCode
     */
    @MetaData (size=1, scale=0, offset=342, required=false, avref="AgentVerifyDateUsageCode")
    public String getAgentVerifyDateUsageCode();
    	
    /**
     * Set the value of agentVerifyDateUsageCode.
	 * @param value the new value of agentVerifyDateUsageCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentVerifyDateUsageCode
     */
    public void setAgentVerifyDateUsageCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of historyDesiredInd.
     * @return the value of historyDesiredInd.
	 * @see #setHistoryDesiredInd
     */
    @MetaData (size=1, scale=0, offset=343, required=false)
    public String getHistoryDesiredInd();
    	
    /**
     * Set the value of historyDesiredInd.
	 * @param value the new value of historyDesiredInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryDesiredInd
     */
    public void setHistoryDesiredInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of retainedJournalIndicator.
     * @return the value of retainedJournalIndicator.
	 * @see #setRetainedJournalIndicator
     */
    @MetaData (size=1, scale=0, offset=344, required=false)
    public String getRetainedJournalIndicator();
    	
    /**
     * Set the value of retainedJournalIndicator.
	 * @param value the new value of retainedJournalIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRetainedJournalIndicator
     */
    public void setRetainedJournalIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=345, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=353, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premLicValidateInd.
     * @return the value of premLicValidateInd.
	 * @see #setPremLicValidateInd
     */
    @MetaData (size=1, scale=0, offset=361, required=false)
    public String getPremLicValidateInd();
    	
    /**
     * Set the value of premLicValidateInd.
	 * @param value the new value of premLicValidateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremLicValidateInd
     */
    public void setPremLicValidateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=362, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of expPayProcInd.
     * @return the value of expPayProcInd.
	 * @see #setExpPayProcInd
     */
    @MetaData (size=1, scale=0, offset=388, required=false)
    public String getExpPayProcInd();
    	
    /**
     * Set the value of expPayProcInd.
	 * @param value the new value of expPayProcInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExpPayProcInd
     */
    public void setExpPayProcInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentDistribDateUsageCode.
     * @return the value of agentDistribDateUsageCode.
	 * @see #setAgentDistribDateUsageCode
     */
    @MetaData (size=1, scale=0, offset=389, required=false, avref="FinancialAccountsInd")
    public String getAgentDistribDateUsageCode();
    	
    /**
     * Set the value of agentDistribDateUsageCode.
	 * @param value the new value of agentDistribDateUsageCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentDistribDateUsageCode
     */
    public void setAgentDistribDateUsageCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of homeOfficeAccountId.
     * @return the value of homeOfficeAccountId.
	 * @see #setHomeOfficeAccountId
     */
    @MetaData (size=6, scale=0, offset=390, required=false)
    public String getHomeOfficeAccountId();
    	
    /**
     * Set the value of homeOfficeAccountId.
	 * @param value the new value of homeOfficeAccountId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHomeOfficeAccountId
     */
    public void setHomeOfficeAccountId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of earningsDirectionInd.
     * @return the value of earningsDirectionInd.
	 * @see #setEarningsDirectionInd
     */
    @MetaData (size=1, scale=0, offset=396, required=false, avref="EarningsImpactedInd")
    public String getEarningsDirectionInd();
    	
    /**
     * Set the value of earningsDirectionInd.
	 * @param value the new value of earningsDirectionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEarningsDirectionInd
     */
    public void setEarningsDirectionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of minimumAssgChkAmount.
     * @return the value of minimumAssgChkAmount.
	 * @see #setMinimumAssgChkAmount
     */
    @MetaData (size=11, scale=2, offset=397, required=false)
    public Double getMinimumAssgChkAmount();
    	
    /**
     * Set the value of minimumAssgChkAmount.
	 * @param value the new value of minimumAssgChkAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinimumAssgChkAmount
     */
    public void setMinimumAssgChkAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of minimumAssgEftAmount.
     * @return the value of minimumAssgEftAmount.
	 * @see #setMinimumAssgEftAmount
     */
    @MetaData (size=11, scale=2, offset=403, required=false)
    public Double getMinimumAssgEftAmount();
    	
    /**
     * Set the value of minimumAssgEftAmount.
	 * @param value the new value of minimumAssgEftAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinimumAssgEftAmount
     */
    public void setMinimumAssgEftAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of datamartInd.
     * @return the value of datamartInd.
	 * @see #setDatamartInd
     */
    @MetaData (size=1, scale=0, offset=409, required=false)
    public String getDatamartInd();
    	
    /**
     * Set the value of datamartInd.
	 * @param value the new value of datamartInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDatamartInd
     */
    public void setDatamartInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deleteAfterDays.
     * @return the value of deleteAfterDays.
	 * @see #setDeleteAfterDays
     */
    @MetaData (size=3, scale=0, offset=410, required=false)
    public Long getDeleteAfterDays();
    	
    /**
     * Set the value of deleteAfterDays.
	 * @param value the new value of deleteAfterDays.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeleteAfterDays
     */
    public void setDeleteAfterDays(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of minimumEftAmount.
     * @return the value of minimumEftAmount.
	 * @see #setMinimumEftAmount
     */
    @MetaData (size=11, scale=2, offset=412, required=false)
    public Double getMinimumEftAmount();
    	
    /**
     * Set the value of minimumEftAmount.
	 * @param value the new value of minimumEftAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinimumEftAmount
     */
    public void setMinimumEftAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceTaxableInd.
     * @return the value of advanceTaxableInd.
	 * @see #setAdvanceTaxableInd
     */
    @MetaData (size=1, scale=0, offset=418, required=false, avref="AdvanceTaxableInd")
    public String getAdvanceTaxableInd();
    	
    /**
     * Set the value of advanceTaxableInd.
	 * @param value the new value of advanceTaxableInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceTaxableInd
     */
    public void setAdvanceTaxableInd(String value) throws BusinessObjectException;
}
