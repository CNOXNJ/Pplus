package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.pplus.arch.bo.PPlusTransaction;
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
 * Interface for AgentPersonal object.
 */
public interface AgentPersonal
	extends UserContextAware, PPlusTransaction 
{
    
    /**
     * Get the value of masterAgentId.
     * @return the value of masterAgentId.
	 * @see #setMasterAgentId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
    public String getMasterAgentId();
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of masterCompanyCode.
     * @return the value of masterCompanyCode.
	 * @see #setMasterCompanyCode
     */
    @MetaData (size=3, scale=0, offset=10, required=false)
    public String getMasterCompanyCode();
    	
    /**
     * Set the value of masterCompanyCode.
	 * @param value the new value of masterCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterCompanyCode
     */
    public void setMasterCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of personalCompanyCode.
     * @return the value of personalCompanyCode.
	 * @see #setPersonalCompanyCode
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getPersonalCompanyCode();
    	
    /**
     * Set the value of personalCompanyCode.
	 * @param value the new value of personalCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPersonalCompanyCode
     */
    public void setPersonalCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of personalAgentId.
     * @return the value of personalAgentId.
	 * @see #setPersonalAgentId
     */
    @MetaData (size=10, scale=0, offset=16, required=false)
    public String getPersonalAgentId();
    	
    /**
     * Set the value of personalAgentId.
	 * @param value the new value of personalAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPersonalAgentId
     */
    public void setPersonalAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=26, required=false)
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
    @MetaData (size=10, scale=0, offset=29, required=true)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateId.
     * @return the value of templateId.
	 * @see #setTemplateId
     */
    @MetaData (size=10, scale=0, offset=39, required=false)
    public String getTemplateId();
    	
    /**
     * Set the value of templateId.
	 * @param value the new value of templateId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateId
     */
    public void setTemplateId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=49, required=true)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=57, required=false)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=65, required=false)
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
    @MetaData (size=8, scale=0, offset=73, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastStatusChangeDate.
     * @return the value of lastStatusChangeDate.
	 * @see #setLastStatusChangeDate
     */
    @MetaData (size=8, scale=0, offset=81, required=false)
    public Date getLastStatusChangeDate();
    	
    /**
     * Set the value of lastStatusChangeDate.
	 * @param value the new value of lastStatusChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastStatusChangeDate
     */
    public void setLastStatusChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of inactiveBeginDate.
     * @return the value of inactiveBeginDate.
	 * @see #setInactiveBeginDate
     */
    @MetaData (size=8, scale=0, offset=89, required=false)
    public Date getInactiveBeginDate();
    	
    /**
     * Set the value of inactiveBeginDate.
	 * @param value the new value of inactiveBeginDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInactiveBeginDate
     */
    public void setInactiveBeginDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of inactiveEndDate.
     * @return the value of inactiveEndDate.
	 * @see #setInactiveEndDate
     */
    @MetaData (size=8, scale=0, offset=97, required=false)
    public Date getInactiveEndDate();
    	
    /**
     * Set the value of inactiveEndDate.
	 * @param value the new value of inactiveEndDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInactiveEndDate
     */
    public void setInactiveEndDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of agentStatus.
     * @return the value of agentStatus.
	 * @see #setAgentStatus
     */
    @MetaData (size=1, scale=0, offset=105, required=true, avref="StatusCode")
    public String getAgentStatus();
    	
    /**
     * Set the value of agentStatus.
	 * @param value the new value of agentStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentStatus
     */
    public void setAgentStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxNumber.
     * @return the value of taxNumber.
	 * @see #setTaxNumber
     */
    @MetaData (size=15, scale=0, offset=106, required=false)
    public String getTaxNumber();
    	
    /**
     * Set the value of taxNumber.
	 * @param value the new value of taxNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxNumber
     */
    public void setTaxNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxSuffix.
     * @return the value of taxSuffix.
	 * @see #setTaxSuffix
     */
    @MetaData (size=1, scale=0, offset=121, required=false)
    public String getTaxSuffix();
    	
    /**
     * Set the value of taxSuffix.
	 * @param value the new value of taxSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxSuffix
     */
    public void setTaxSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeInd.
     * @return the value of payeeInd.
	 * @see #setPayeeInd
     */
    @MetaData (size=1, scale=0, offset=122, required=false)
    public String getPayeeInd();
    	
    /**
     * Set the value of payeeInd.
	 * @param value the new value of payeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeInd
     */
    public void setPayeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of inactiveReasonCode.
     * @return the value of inactiveReasonCode.
	 * @see #setInactiveReasonCode
     */
    @MetaData (size=2, scale=0, offset=123, required=false, avref="InactiveReasonCode")
    public String getInactiveReasonCode();
    	
    /**
     * Set the value of inactiveReasonCode.
	 * @param value the new value of inactiveReasonCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInactiveReasonCode
     */
    public void setInactiveReasonCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationReasonCode.
     * @return the value of terminationReasonCode.
	 * @see #setTerminationReasonCode
     */
    @MetaData (size=2, scale=0, offset=125, required=false, avref="TerminationReason")
    public String getTerminationReasonCode();
    	
    /**
     * Set the value of terminationReasonCode.
	 * @param value the new value of terminationReasonCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationReasonCode
     */
    public void setTerminationReasonCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of holdCode.
     * @return the value of holdCode.
	 * @see #setHoldCode
     */
    @MetaData (size=1, scale=0, offset=127, required=false, avref="HoldCode")
    public String getHoldCode();
    	
    /**
     * Set the value of holdCode.
	 * @param value the new value of holdCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHoldCode
     */
    public void setHoldCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of holdEffectiveDate.
     * @return the value of holdEffectiveDate.
	 * @see #setHoldEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=128, required=false)
    public Date getHoldEffectiveDate();
    	
    /**
     * Set the value of holdEffectiveDate.
	 * @param value the new value of holdEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHoldEffectiveDate
     */
    public void setHoldEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastName.
     * @return the value of lastName.
	 * @see #setLastName
     */
    @MetaData (size=35, scale=0, offset=136, required=false)
    public String getLastName();
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastName
     */
    public void setLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firstName.
     * @return the value of firstName.
	 * @see #setFirstName
     */
    @MetaData (size=25, scale=0, offset=171, required=false)
    public String getFirstName();
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirstName
     */
    public void setFirstName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of namePrefix.
     * @return the value of namePrefix.
	 * @see #setNamePrefix
     */
    @MetaData (size=10, scale=0, offset=196, required=false)
    public String getNamePrefix();
    	
    /**
     * Set the value of namePrefix.
	 * @param value the new value of namePrefix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNamePrefix
     */
    public void setNamePrefix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nameSuffix.
     * @return the value of nameSuffix.
	 * @see #setNameSuffix
     */
    @MetaData (size=10, scale=0, offset=206, required=false)
    public String getNameSuffix();
    	
    /**
     * Set the value of nameSuffix.
	 * @param value the new value of nameSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNameSuffix
     */
    public void setNameSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of middleName.
     * @return the value of middleName.
	 * @see #setMiddleName
     */
    @MetaData (size=25, scale=0, offset=216, required=false)
    public String getMiddleName();
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine1.
     * @return the value of addressLine1.
	 * @see #setAddressLine1
     */
    @MetaData (size=35, scale=0, offset=241, required=true)
    public String getAddressLine1();
    	
    /**
     * Set the value of addressLine1.
	 * @param value the new value of addressLine1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine1
     */
    public void setAddressLine1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine2.
     * @return the value of addressLine2.
	 * @see #setAddressLine2
     */
    @MetaData (size=35, scale=0, offset=276, required=false)
    public String getAddressLine2();
    	
    /**
     * Set the value of addressLine2.
	 * @param value the new value of addressLine2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine2
     */
    public void setAddressLine2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine3.
     * @return the value of addressLine3.
	 * @see #setAddressLine3
     */
    @MetaData (size=35, scale=0, offset=311, required=false)
    public String getAddressLine3();
    	
    /**
     * Set the value of addressLine3.
	 * @param value the new value of addressLine3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine3
     */
    public void setAddressLine3(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine4.
     * @return the value of addressLine4.
	 * @see #setAddressLine4
     */
    @MetaData (size=35, scale=0, offset=346, required=false)
    public String getAddressLine4();
    	
    /**
     * Set the value of addressLine4.
	 * @param value the new value of addressLine4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine4
     */
    public void setAddressLine4(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine5.
     * @return the value of addressLine5.
	 * @see #setAddressLine5
     */
    @MetaData (size=35, scale=0, offset=381, required=false)
    public String getAddressLine5();
    	
    /**
     * Set the value of addressLine5.
	 * @param value the new value of addressLine5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAddressLine5
     */
    public void setAddressLine5(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cityCode.
     * @return the value of cityCode.
	 * @see #setCityCode
     */
    @MetaData (size=30, scale=0, offset=381, required=true)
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
    @MetaData (size=3, scale=0, offset=411, required=true, avref="StateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPostalCode.
     * @return the value of zipPostalCode.
	 * @see #setZipPostalCode
     */
    @MetaData (size=15, scale=0, offset=416, required=false)
    public String getZipPostalCode();
    	
    /**
     * Set the value of zipPostalCode.
	 * @param value the new value of zipPostalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipPostalCode
     */
    public void setZipPostalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPrefix.
     * @return the value of zipPrefix.
	 * @see #setZipPrefix
     */
    @MetaData (size=5, scale=0, offset=416, required=true)
    public String getZipPrefix();
    	
    /**
     * Set the value of zipPrefix.
	 * @param value the new value of zipPrefix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipPrefix
     */
    public void setZipPrefix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipSuffix.
     * @return the value of zipSuffix.
	 * @see #setZipSuffix
     */
    @MetaData (size=4, scale=0, offset=421, required=false)
    public String getZipSuffix();
    	
    /**
     * Set the value of zipSuffix.
	 * @param value the new value of zipSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getZipSuffix
     */
    public void setZipSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countryCode.
     * @return the value of countryCode.
	 * @see #setCountryCode
     */
    @MetaData (size=2, scale=0, offset=431, required=true, avref="CountryCode")
    public String getCountryCode();
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sexCode.
     * @return the value of sexCode.
	 * @see #setSexCode
     */
    @MetaData (size=1, scale=0, offset=433, required=true, avref="SexCode")
    public String getSexCode();
    	
    /**
     * Set the value of sexCode.
	 * @param value the new value of sexCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSexCode
     */
    public void setSexCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of birthDate.
     * @return the value of birthDate.
	 * @see #setBirthDate
     */
    @MetaData (size=8, scale=0, offset=434, required=false)
    public Date getBirthDate();
    	
    /**
     * Set the value of birthDate.
	 * @param value the new value of birthDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBirthDate
     */
    public void setBirthDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of mprPayNameCode.
     * @return the value of mprPayNameCode.
	 * @see #setMprPayNameCode
     */
    @MetaData (size=1, scale=0, offset=442, required=true, avref="PayNameCodeField")
    public String getMprPayNameCode();
    	
    /**
     * Set the value of mprPayNameCode.
	 * @param value the new value of mprPayNameCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMprPayNameCode
     */
    public void setMprPayNameCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of paidThisPeriodInd.
     * @return the value of paidThisPeriodInd.
	 * @see #setPaidThisPeriodInd
     */
    @MetaData (size=1, scale=0, offset=443, required=false)
    public String getPaidThisPeriodInd();
    	
    /**
     * Set the value of paidThisPeriodInd.
	 * @param value the new value of paidThisPeriodInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidThisPeriodInd
     */
    public void setPaidThisPeriodInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corporateName.
     * @return the value of corporateName.
	 * @see #setCorporateName
     */
    @MetaData (size=80, scale=0, offset=472, required=false)
    public String getCorporateName();
    	
    /**
     * Set the value of corporateName.
	 * @param value the new value of corporateName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorporateName
     */
    public void setCorporateName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of employeeInd.
     * @return the value of employeeInd.
	 * @see #setEmployeeInd
     */
    @MetaData (size=1, scale=0, offset=552, required=false)
    public String getEmployeeInd();
    	
    /**
     * Set the value of employeeInd.
	 * @param value the new value of employeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEmployeeInd
     */
    public void setEmployeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=553, required=true)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of primDebitBalEffectDate.
     * @return the value of primDebitBalEffectDate.
	 * @see #setPrimDebitBalEffectDate
     */
    @MetaData (size=8, scale=0, offset=559, required=false)
    public Date getPrimDebitBalEffectDate();
    	
    /**
     * Set the value of primDebitBalEffectDate.
	 * @param value the new value of primDebitBalEffectDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrimDebitBalEffectDate
     */
    public void setPrimDebitBalEffectDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceBalance.
     * @return the value of advanceBalance.
	 * @see #setAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=567, required=false)
    public Double getAdvanceBalance();
    	
    /**
     * Set the value of advanceBalance.
	 * @param value the new value of advanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceBalance
     */
    public void setAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceInterestRateCode.
     * @return the value of advanceInterestRateCode.
	 * @see #setAdvanceInterestRateCode
     */
    @MetaData (size=2, scale=0, offset=573, required=false, avref="InterestRateCode")
    public String getAdvanceInterestRateCode();
    	
    /**
     * Set the value of advanceInterestRateCode.
	 * @param value the new value of advanceInterestRateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceInterestRateCode
     */
    public void setAdvanceInterestRateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceInterestCalcDate.
     * @return the value of advanceInterestCalcDate.
	 * @see #setAdvanceInterestCalcDate
     */
    @MetaData (size=8, scale=0, offset=575, required=false)
    public Date getAdvanceInterestCalcDate();
    	
    /**
     * Set the value of advanceInterestCalcDate.
	 * @param value the new value of advanceInterestCalcDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceInterestCalcDate
     */
    public void setAdvanceInterestCalcDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pendingAdvanceBalance.
     * @return the value of pendingAdvanceBalance.
	 * @see #setPendingAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=583, required=false)
    public Double getPendingAdvanceBalance();
    	
    /**
     * Set the value of pendingAdvanceBalance.
	 * @param value the new value of pendingAdvanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPendingAdvanceBalance
     */
    public void setPendingAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of pendingAdvanceCredits.
     * @return the value of pendingAdvanceCredits.
	 * @see #setPendingAdvanceCredits
     */
    @MetaData (size=11, scale=2, offset=589, required=false)
    public Double getPendingAdvanceCredits();
    	
    /**
     * Set the value of pendingAdvanceCredits.
	 * @param value the new value of pendingAdvanceCredits.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPendingAdvanceCredits
     */
    public void setPendingAdvanceCredits(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of maximumAdvanceBalance.
     * @return the value of maximumAdvanceBalance.
	 * @see #setMaximumAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=595, required=false)
    public Double getMaximumAdvanceBalance();
    	
    /**
     * Set the value of maximumAdvanceBalance.
	 * @param value the new value of maximumAdvanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaximumAdvanceBalance
     */
    public void setMaximumAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of protectedCommissionLimit.
     * @return the value of protectedCommissionLimit.
	 * @see #setProtectedCommissionLimit
     */
    @MetaData (size=11, scale=2, offset=601, required=false)
    public Double getProtectedCommissionLimit();
    	
    /**
     * Set the value of protectedCommissionLimit.
	 * @param value the new value of protectedCommissionLimit.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProtectedCommissionLimit
     */
    public void setProtectedCommissionLimit(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of accountBalance1.
     * @return the value of accountBalance1.
	 * @see #setAccountBalance1
     */
    @MetaData (size=11, scale=2, offset=607, required=false)
    public Double getAccountBalance1();
    	
    /**
     * Set the value of accountBalance1.
	 * @param value the new value of accountBalance1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountBalance1
     */
    public void setAccountBalance1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of secDebitBalEffectDate1.
     * @return the value of secDebitBalEffectDate1.
	 * @see #setSecDebitBalEffectDate1
     */
    @MetaData (size=8, scale=0, offset=613, required=false)
    public Date getSecDebitBalEffectDate1();
    	
    /**
     * Set the value of secDebitBalEffectDate1.
	 * @param value the new value of secDebitBalEffectDate1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecDebitBalEffectDate1
     */
    public void setSecDebitBalEffectDate1(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffType1.
     * @return the value of payoffType1.
	 * @see #setPayoffType1
     */
    @MetaData (size=1, scale=0, offset=621, required=false)
    public String getPayoffType1();
    	
    /**
     * Set the value of payoffType1.
	 * @param value the new value of payoffType1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffType1
     */
    public void setPayoffType1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffRule1.
     * @return the value of payoffRule1.
	 * @see #setPayoffRule1
     */
    @MetaData (size=1, scale=0, offset=622, required=false)
    public String getPayoffRule1();
    	
    /**
     * Set the value of payoffRule1.
	 * @param value the new value of payoffRule1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffRule1
     */
    public void setPayoffRule1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffDefinition1.
     * @return the value of payoffDefinition1.
	 * @see #setPayoffDefinition1
     */
    @MetaData (size=1, scale=0, offset=623, required=false)
    public String getPayoffDefinition1();
    	
    /**
     * Set the value of payoffDefinition1.
	 * @param value the new value of payoffDefinition1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffDefinition1
     */
    public void setPayoffDefinition1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffAmtPct1.
     * @return the value of payoffAmtPct1.
	 * @see #setPayoffAmtPct1
     */
    @MetaData (size=7, scale=2, offset=624, required=false)
    public Double getPayoffAmtPct1();
    	
    /**
     * Set the value of payoffAmtPct1.
	 * @param value the new value of payoffAmtPct1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffAmtPct1
     */
    public void setPayoffAmtPct1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyCode1.
     * @return the value of frequencyCode1.
	 * @see #setFrequencyCode1
     */
    @MetaData (size=2, scale=0, offset=628, required=false)
    public String getFrequencyCode1();
    	
    /**
     * Set the value of frequencyCode1.
	 * @param value the new value of frequencyCode1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCode1
     */
    public void setFrequencyCode1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextPayoffDate1.
     * @return the value of nextPayoffDate1.
	 * @see #setNextPayoffDate1
     */
    @MetaData (size=8, scale=0, offset=630, required=false)
    public Date getNextPayoffDate1();
    	
    /**
     * Set the value of nextPayoffDate1.
	 * @param value the new value of nextPayoffDate1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextPayoffDate1
     */
    public void setNextPayoffDate1(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastInterestCalcDate1.
     * @return the value of lastInterestCalcDate1.
	 * @see #setLastInterestCalcDate1
     */
    @MetaData (size=8, scale=0, offset=638, required=false)
    public Date getLastInterestCalcDate1();
    	
    /**
     * Set the value of lastInterestCalcDate1.
	 * @param value the new value of lastInterestCalcDate1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastInterestCalcDate1
     */
    public void setLastInterestCalcDate1(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of interestRateCode1.
     * @return the value of interestRateCode1.
	 * @see #setInterestRateCode1
     */
    @MetaData (size=2, scale=0, offset=646, required=false)
    public String getInterestRateCode1();
    	
    /**
     * Set the value of interestRateCode1.
	 * @param value the new value of interestRateCode1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInterestRateCode1
     */
    public void setInterestRateCode1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountBalance2.
     * @return the value of accountBalance2.
	 * @see #setAccountBalance2
     */
    @MetaData (size=11, scale=2, offset=648, required=false)
    public Double getAccountBalance2();
    	
    /**
     * Set the value of accountBalance2.
	 * @param value the new value of accountBalance2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountBalance2
     */
    public void setAccountBalance2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of secDebitBalEffectDate2.
     * @return the value of secDebitBalEffectDate2.
	 * @see #setSecDebitBalEffectDate2
     */
    @MetaData (size=8, scale=0, offset=654, required=false)
    public Date getSecDebitBalEffectDate2();
    	
    /**
     * Set the value of secDebitBalEffectDate2.
	 * @param value the new value of secDebitBalEffectDate2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecDebitBalEffectDate2
     */
    public void setSecDebitBalEffectDate2(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffType2.
     * @return the value of payoffType2.
	 * @see #setPayoffType2
     */
    @MetaData (size=1, scale=0, offset=662, required=false)
    public String getPayoffType2();
    	
    /**
     * Set the value of payoffType2.
	 * @param value the new value of payoffType2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffType2
     */
    public void setPayoffType2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffRule2.
     * @return the value of payoffRule2.
	 * @see #setPayoffRule2
     */
    @MetaData (size=1, scale=0, offset=663, required=false)
    public String getPayoffRule2();
    	
    /**
     * Set the value of payoffRule2.
	 * @param value the new value of payoffRule2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffRule2
     */
    public void setPayoffRule2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffDefinition2.
     * @return the value of payoffDefinition2.
	 * @see #setPayoffDefinition2
     */
    @MetaData (size=1, scale=0, offset=664, required=false)
    public String getPayoffDefinition2();
    	
    /**
     * Set the value of payoffDefinition2.
	 * @param value the new value of payoffDefinition2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffDefinition2
     */
    public void setPayoffDefinition2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payoffAmtPct2.
     * @return the value of payoffAmtPct2.
	 * @see #setPayoffAmtPct2
     */
    @MetaData (size=7, scale=2, offset=665, required=false)
    public Double getPayoffAmtPct2();
    	
    /**
     * Set the value of payoffAmtPct2.
	 * @param value the new value of payoffAmtPct2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayoffAmtPct2
     */
    public void setPayoffAmtPct2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of frequencyCode2.
     * @return the value of frequencyCode2.
	 * @see #setFrequencyCode2
     */
    @MetaData (size=2, scale=0, offset=669, required=false)
    public String getFrequencyCode2();
    	
    /**
     * Set the value of frequencyCode2.
	 * @param value the new value of frequencyCode2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFrequencyCode2
     */
    public void setFrequencyCode2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextPayoffDate2.
     * @return the value of nextPayoffDate2.
	 * @see #setNextPayoffDate2
     */
    @MetaData (size=8, scale=0, offset=671, required=false)
    public Date getNextPayoffDate2();
    	
    /**
     * Set the value of nextPayoffDate2.
	 * @param value the new value of nextPayoffDate2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextPayoffDate2
     */
    public void setNextPayoffDate2(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastInterestCalcDate2.
     * @return the value of lastInterestCalcDate2.
	 * @see #setLastInterestCalcDate2
     */
    @MetaData (size=8, scale=0, offset=679, required=false)
    public Date getLastInterestCalcDate2();
    	
    /**
     * Set the value of lastInterestCalcDate2.
	 * @param value the new value of lastInterestCalcDate2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastInterestCalcDate2
     */
    public void setLastInterestCalcDate2(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of interestRateCode2.
     * @return the value of interestRateCode2.
	 * @see #setInterestRateCode2
     */
    @MetaData (size=2, scale=0, offset=687, required=false)
    public String getInterestRateCode2();
    	
    /**
     * Set the value of interestRateCode2.
	 * @param value the new value of interestRateCode2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInterestRateCode2
     */
    public void setInterestRateCode2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalDeferredCommissionArea.
     * @return the value of AgentPersonalDeferredCommissionArea.
	 * @see #setAgentPersonalDeferredCommissionArea
     */
    @MetaData (size=32, offset=689)
    public AgentPersonalDeferredCommissionArea getAgentPersonalDeferredCommissionArea();

    /**
	 * Sets the value of AgentPersonalDeferredCommissionArea.
	 * @param value the new value of AgentPersonalDeferredCommissionArea.
	 * @see #getAgentPersonalDeferredCommissionArea
	 */
    public void setAgentPersonalDeferredCommissionArea(AgentPersonalDeferredCommissionArea value);
    
    /**
     * Get the value of AgentPersonalSalaryAllowanceArea.
     * @return the value of AgentPersonalSalaryAllowanceArea.
	 * @see #setAgentPersonalSalaryAllowanceArea
     */
    @MetaData (size=34, offset=721)
    public AgentPersonalSalaryAllowanceArea getAgentPersonalSalaryAllowanceArea();

    /**
	 * Sets the value of AgentPersonalSalaryAllowanceArea.
	 * @param value the new value of AgentPersonalSalaryAllowanceArea.
	 * @see #getAgentPersonalSalaryAllowanceArea
	 */
    public void setAgentPersonalSalaryAllowanceArea(AgentPersonalSalaryAllowanceArea value);
    
    /**
     * Get the value of AgentPersonalMiscellaneousDeductions.
	 * @return the value of AgentPersonalMiscellaneousDeductions
     */
    @MetaData (size=54, occurrenceCount=10, offset=755)
    public List<AgentPersonalMiscellaneousDeductions> getAgentPersonalMiscellaneousDeductions();
    
    /**
     * Create an new instance of AgentPersonalMiscellaneousDeductionsCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalMiscellaneousDeductions createAgentPersonalMiscellaneousDeductions() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalMiscellaneousDeductions list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalMiscellaneousDeductions(AgentPersonalMiscellaneousDeductions value) throws BusinessObjectException;
    
    
    /**
     * Get the value of lastActivityDate.
     * @return the value of lastActivityDate.
	 * @see #setLastActivityDate
     */
    @MetaData (size=8, scale=0, offset=1295, required=false)
    public Date getLastActivityDate();
    	
    /**
     * Set the value of lastActivityDate.
	 * @param value the new value of lastActivityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastActivityDate
     */
    public void setLastActivityDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalPayInformation.
	 * @return the value of AgentPersonalPayInformation
     */
    @MetaData (size=36, occurrenceCount=5, offset=1303)
    public List<AgentPersonalPayInformation> getAgentPersonalPayInformation();
    
    /**
     * Create an new instance of AgentPersonalPayInformationCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalPayInformation createAgentPersonalPayInformation() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalPayInformation list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalPayInformation(AgentPersonalPayInformation value) throws BusinessObjectException;
    
    
    /**
     * Get the value of transitRoutingNumber.
     * @return the value of transitRoutingNumber.
	 * @see #setTransitRoutingNumber
     */
    @MetaData (size=9, scale=0, offset=1483, required=false)
    public String getTransitRoutingNumber();
    	
    /**
     * Set the value of transitRoutingNumber.
	 * @param value the new value of transitRoutingNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTransitRoutingNumber
     */
    public void setTransitRoutingNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountNumber.
     * @return the value of accountNumber.
	 * @see #setAccountNumber
     */
    @MetaData (size=20, scale=0, offset=1492, required=false)
    public String getAccountNumber();
    	
    /**
     * Set the value of accountNumber.
	 * @param value the new value of accountNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountNumber
     */
    public void setAccountNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payNameCode.
     * @return the value of payNameCode.
	 * @see #setPayNameCode
     */
    @MetaData (size=1, scale=0, offset=1512, required=false)
    public String getPayNameCode();
    	
    /**
     * Set the value of payNameCode.
	 * @param value the new value of payNameCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayNameCode
     */
    public void setPayNameCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payAddrCode.
     * @return the value of payAddrCode.
	 * @see #setPayAddrCode
     */
    @MetaData (size=1, scale=0, offset=1513, required=false)
    public String getPayAddrCode();
    	
    /**
     * Set the value of payAddrCode.
	 * @param value the new value of payAddrCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayAddrCode
     */
    public void setPayAddrCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalAchievementArea.
	 * @return the value of AgentPersonalAchievementArea
     */
    @MetaData (size=10, occurrenceCount=15, offset=1514)
    public List<AgentPersonalAchievementArea> getAgentPersonalAchievementArea();
    
    /**
     * Create an new instance of AgentPersonalAchievementAreaCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalAchievementArea createAgentPersonalAchievementArea() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalAchievementArea list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalAchievementArea(AgentPersonalAchievementArea value) throws BusinessObjectException;
    
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=1664, required=false)
    public String getUserArea1();
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea2.
     * @return the value of userArea2.
	 * @see #setUserArea2
     */
    @MetaData (size=60, scale=0, offset=1724, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corpTaxNumber.
     * @return the value of corpTaxNumber.
	 * @see #setCorpTaxNumber
     */
    @MetaData (size=15, scale=0, offset=1784, required=false)
    public String getCorpTaxNumber();
    	
    /**
     * Set the value of corpTaxNumber.
	 * @param value the new value of corpTaxNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorpTaxNumber
     */
    public void setCorpTaxNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corpTaxSuffix.
     * @return the value of corpTaxSuffix.
	 * @see #setCorpTaxSuffix
     */
    @MetaData (size=1, scale=0, offset=1799, required=false)
    public String getCorpTaxSuffix();
    	
    /**
     * Set the value of corpTaxSuffix.
	 * @param value the new value of corpTaxSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorpTaxSuffix
     */
    public void setCorpTaxSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pendPrimAcctAdjustments.
     * @return the value of pendPrimAcctAdjustments.
	 * @see #setPendPrimAcctAdjustments
     */
    @MetaData (size=11, scale=2, offset=1800, required=false)
    public Double getPendPrimAcctAdjustments();
    	
    /**
     * Set the value of pendPrimAcctAdjustments.
	 * @param value the new value of pendPrimAcctAdjustments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPendPrimAcctAdjustments
     */
    public void setPendPrimAcctAdjustments(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommissionInd.
     * @return the value of netCommissionInd.
	 * @see #setNetCommissionInd
     */
    @MetaData (size=1, scale=0, offset=1806, required=false)
    public String getNetCommissionInd();
    	
    /**
     * Set the value of netCommissionInd.
	 * @param value the new value of netCommissionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommissionInd
     */
    public void setNetCommissionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommEligibilityDate.
     * @return the value of netCommEligibilityDate.
	 * @see #setNetCommEligibilityDate
     */
    @MetaData (size=8, scale=0, offset=1807, required=false)
    public Date getNetCommEligibilityDate();
    	
    /**
     * Set the value of netCommEligibilityDate.
	 * @param value the new value of netCommEligibilityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommEligibilityDate
     */
    public void setNetCommEligibilityDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of retainedCommBalance.
     * @return the value of retainedCommBalance.
	 * @see #setRetainedCommBalance
     */
    @MetaData (size=11, scale=2, offset=1815, required=false)
    public Double getRetainedCommBalance();
    	
    /**
     * Set the value of retainedCommBalance.
	 * @param value the new value of retainedCommBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRetainedCommBalance
     */
    public void setRetainedCommBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of minCheckOverride.
     * @return the value of minCheckOverride.
	 * @see #setMinCheckOverride
     */
    @MetaData (size=11, scale=2, offset=1821, required=false)
    public Double getMinCheckOverride();
    	
    /**
     * Set the value of minCheckOverride.
	 * @param value the new value of minCheckOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinCheckOverride
     */
    public void setMinCheckOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of minCheckOverrideInd.
     * @return the value of minCheckOverrideInd.
	 * @see #setMinCheckOverrideInd
     */
    @MetaData (size=1, scale=0, offset=1827, required=false)
    public String getMinCheckOverrideInd();
    	
    /**
     * Set the value of minCheckOverrideInd.
	 * @param value the new value of minCheckOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMinCheckOverrideInd
     */
    public void setMinCheckOverrideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextFileCode.
     * @return the value of nextFileCode.
	 * @see #setNextFileCode
     */
    @MetaData (size=9, scale=0, offset=1828, required=false)
    public Long getNextFileCode();
    	
    /**
     * Set the value of nextFileCode.
	 * @param value the new value of nextFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextFileCode
     */
    public void setNextFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of regionCode.
     * @return the value of regionCode.
	 * @see #setRegionCode
     */
    @MetaData (size=2, scale=0, offset=1833, required=true, avref="RegionCode")
    public String getRegionCode();
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ssnVerifyInd.
     * @return the value of ssnVerifyInd.
	 * @see #setSsnVerifyInd
     */
    @MetaData (size=1, scale=0, offset=1835, required=false)
    public String getSsnVerifyInd();
    	
    /**
     * Set the value of ssnVerifyInd.
	 * @param value the new value of ssnVerifyInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSsnVerifyInd
     */
    public void setSsnVerifyInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termAlert.
     * @return the value of termAlert.
	 * @see #setTermAlert
     */
    @MetaData (size=1, scale=0, offset=1836, required=false)
    public String getTermAlert();
    	
    /**
     * Set the value of termAlert.
	 * @param value the new value of termAlert.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermAlert
     */
    public void setTermAlert(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAprCount.
     * @return the value of agentAprCount.
	 * @see #setAgentAprCount
     */
    @MetaData (size=5, scale=0, offset=1837, required=false)
    public Long getAgentAprCount();
    	
    /**
     * Set the value of agentAprCount.
	 * @param value the new value of agentAprCount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAprCount
     */
    public void setAgentAprCount(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of agentType.
     * @return the value of agentType.
	 * @see #setAgentType
     */
    @MetaData (size=1, scale=0, offset=1840, required=true, avref="AgentType")
    public String getAgentType();
    	
    /**
     * Set the value of agentType.
	 * @param value the new value of agentType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentType
     */
    public void setAgentType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of overCtrNumber.
     * @return the value of overCtrNumber.
	 * @see #setOverCtrNumber
     */
    @MetaData (size=10, scale=0, offset=1841, required=false)
    public String getOverCtrNumber();
    	
    /**
     * Set the value of overCtrNumber.
	 * @param value the new value of overCtrNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverCtrNumber
     */
    public void setOverCtrNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalBrokerDealerData.
	 * @return the value of AgentPersonalBrokerDealerData
     */
    @MetaData (size=66, occurrenceCount=10, offset=1851)
    public List<AgentPersonalBrokerDealerData> getAgentPersonalBrokerDealerData();
    
    /**
     * Create an new instance of AgentPersonalBrokerDealerDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalBrokerDealerData createAgentPersonalBrokerDealerData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalBrokerDealerData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalBrokerDealerData(AgentPersonalBrokerDealerData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of AgentPersonalClientCentricData.
	 * @return the value of AgentPersonalClientCentricData
     */
    @MetaData (size=52, occurrenceCount=50, offset=2511)
    public List<AgentPersonalClientCentricData> getAgentPersonalClientCentricData();
    
    /**
     * Create an new instance of AgentPersonalClientCentricDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalClientCentricData createAgentPersonalClientCentricData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalClientCentricData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalClientCentricData(AgentPersonalClientCentricData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of prefProdEffDate.
     * @return the value of prefProdEffDate.
	 * @see #setPrefProdEffDate
     */
    @MetaData (size=8, scale=0, offset=5111, required=false)
    public Date getPrefProdEffDate();
    	
    /**
     * Set the value of prefProdEffDate.
	 * @param value the new value of prefProdEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrefProdEffDate
     */
    public void setPrefProdEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of prefProdInd.
     * @return the value of prefProdInd.
	 * @see #setPrefProdInd
     */
    @MetaData (size=1, scale=0, offset=5119, required=false)
    public String getPrefProdInd();
    	
    /**
     * Set the value of prefProdInd.
	 * @param value the new value of prefProdInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPrefProdInd
     */
    public void setPrefProdInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=5120, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of crdNumber.
     * @return the value of crdNumber.
	 * @see #setCrdNumber
     */
    @MetaData (size=9, scale=0, offset=5146, required=false)
    public String getCrdNumber();
    	
    /**
     * Set the value of crdNumber.
	 * @param value the new value of crdNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCrdNumber
     */
    public void setCrdNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nasdLastVerDate.
     * @return the value of nasdLastVerDate.
	 * @see #setNasdLastVerDate
     */
    @MetaData (size=8, scale=0, offset=5155, required=false)
    public Date getNasdLastVerDate();
    	
    /**
     * Set the value of nasdLastVerDate.
	 * @param value the new value of nasdLastVerDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNasdLastVerDate
     */
    public void setNasdLastVerDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of fieldLocation.
     * @return the value of fieldLocation.
	 * @see #setFieldLocation
     */
    @MetaData (size=5, scale=0, offset=5163, required=false)
    public String getFieldLocation();
    	
    /**
     * Set the value of fieldLocation.
	 * @param value the new value of fieldLocation.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFieldLocation
     */
    public void setFieldLocation(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateInd.
     * @return the value of templateInd.
	 * @see #setTemplateInd
     */
    @MetaData (size=1, scale=0, offset=5168, required=false)
    public String getTemplateInd();
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountType.
     * @return the value of accountType.
	 * @see #setAccountType
     */
    @MetaData (size=1, scale=0, offset=5169, required=false)
    public String getAccountType();
    	
    /**
     * Set the value of accountType.
	 * @param value the new value of accountType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountType
     */
    public void setAccountType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statementInd.
     * @return the value of statementInd.
	 * @see #setStatementInd
     */
    @MetaData (size=1, scale=0, offset=5170, required=false)
    public String getStatementInd();
    	
    /**
     * Set the value of statementInd.
	 * @param value the new value of statementInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatementInd
     */
    public void setStatementInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originalCompCode.
     * @return the value of originalCompCode.
	 * @see #setOriginalCompCode
     */
    @MetaData (size=3, scale=0, offset=5171, required=false)
    public String getOriginalCompCode();
    	
    /**
     * Set the value of originalCompCode.
	 * @param value the new value of originalCompCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginalCompCode
     */
    public void setOriginalCompCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of maxPolAdvAmt.
     * @return the value of maxPolAdvAmt.
	 * @see #setMaxPolAdvAmt
     */
    @MetaData (size=11, scale=2, offset=5174, required=false)
    public Double getMaxPolAdvAmt();
    	
    /**
     * Set the value of maxPolAdvAmt.
	 * @param value the new value of maxPolAdvAmt.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaxPolAdvAmt
     */
    public void setMaxPolAdvAmt(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of distributionTblTermInd.
     * @return the value of distributionTblTermInd.
	 * @see #setDistributionTblTermInd
     */
    @MetaData (size=1, scale=0, offset=5180, required=false)
    public String getDistributionTblTermInd();
    	
    /**
     * Set the value of distributionTblTermInd.
	 * @param value the new value of distributionTblTermInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistributionTblTermInd
     */
    public void setDistributionTblTermInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of serviceDate.
     * @return the value of serviceDate.
	 * @see #setServiceDate
     */
    @MetaData (size=8, scale=0, offset=5181, required=false)
    public Date getServiceDate();
    	
    /**
     * Set the value of serviceDate.
	 * @param value the new value of serviceDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServiceDate
     */
    public void setServiceDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of eoPolicyNumber.
     * @return the value of eoPolicyNumber.
	 * @see #setEoPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=5189, required=false)
    public String getEoPolicyNumber();
    	
    /**
     * Set the value of eoPolicyNumber.
	 * @param value the new value of eoPolicyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEoPolicyNumber
     */
    public void setEoPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of eoEffectiveDate.
     * @return the value of eoEffectiveDate.
	 * @see #setEoEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=5204, required=false)
    public Date getEoEffectiveDate();
    	
    /**
     * Set the value of eoEffectiveDate.
	 * @param value the new value of eoEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEoEffectiveDate
     */
    public void setEoEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of eoEndDate.
     * @return the value of eoEndDate.
	 * @see #setEoEndDate
     */
    @MetaData (size=8, scale=0, offset=5212, required=false)
    public Date getEoEndDate();
    	
    /**
     * Set the value of eoEndDate.
	 * @param value the new value of eoEndDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEoEndDate
     */
    public void setEoEndDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of nationalProdNo.
     * @return the value of nationalProdNo.
	 * @see #setNationalProdNo
     */
    @MetaData (size=10, scale=0, offset=5220, required=false)
    public String getNationalProdNo();
    	
    /**
     * Set the value of nationalProdNo.
	 * @param value the new value of nationalProdNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNationalProdNo
     */
    public void setNationalProdNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of doNotMail.
     * @return the value of doNotMail.
	 * @see #setDoNotMail
     */
    @MetaData (size=1, scale=0, offset=5230, required=false)
    public String getDoNotMail();
    	
    /**
     * Set the value of doNotMail.
	 * @param value the new value of doNotMail.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDoNotMail
     */
    public void setDoNotMail(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nationalProducerNumber.
     * @return the value of nationalProducerNumber.
	 * @see #setNationalProducerNumber
     */
    @MetaData (size=15, scale=0, offset=5231, required=false)
    public String getNationalProducerNumber();
    	
    /**
     * Set the value of nationalProducerNumber.
	 * @param value the new value of nationalProducerNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNationalProducerNumber
     */
    public void setNationalProducerNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of entityId.
     * @return the value of entityId.
	 * @see #setEntityId
     */
    @MetaData (size=15, scale=0, offset=5246, required=false)
    public String getEntityId();
    	
    /**
     * Set the value of entityId.
	 * @param value the new value of entityId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEntityId
     */
    public void setEntityId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertBalanceTo.
     * @return the value of revertBalanceTo.
	 * @see #setRevertBalanceTo
     */
    @MetaData (size=10, scale=0, offset=5261, required=false)
    public String getRevertBalanceTo();
    	
    /**
     * Set the value of revertBalanceTo.
	 * @param value the new value of revertBalanceTo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertBalanceTo
     */
    public void setRevertBalanceTo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of salesForceId.
     * @return the value of salesForceId.
	 * @see #setSalesForceId
     */
    @MetaData (size=18, scale=0, offset=5271, required=false)
    public String getSalesForceId();
    	
    /**
     * Set the value of salesForceId.
	 * @param value the new value of salesForceId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSalesForceId
     */
    public void setSalesForceId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentPersonalAgentPlan.
	 * @return the value of AgentPersonalAgentPlan
     */
    @MetaData (size=28, occurrenceCount=100, offset=5289)
    public List<AgentPersonalAgentPlan> getAgentPersonalAgentPlan();
    
    /**
     * Create an new instance of AgentPersonalAgentPlanCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentPersonalAgentPlan createAgentPersonalAgentPlan() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentPersonalAgentPlan list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentPersonalAgentPlan(AgentPersonalAgentPlan value) throws BusinessObjectException;
    
    
    /**
     * Get the value of trxPendingInd.
     * @return the value of trxPendingInd.
	 * @see #setTrxPendingInd
     */
    @MetaData (size=1, scale=0, offset=8089, required=false)
    public String getTrxPendingInd();
    	
    /**
     * Set the value of trxPendingInd.
	 * @param value the new value of trxPendingInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxPendingInd
     */
    public void setTrxPendingInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deductionCtr.
     * @return the value of deductionCtr.
	 * @see #setDeductionCtr
     */
    @MetaData (size=2, scale=0, offset=8090, required=false)
    public Long getDeductionCtr();
    	
    /**
     * Set the value of deductionCtr.
	 * @param value the new value of deductionCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeductionCtr
     */
    public void setDeductionCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of achievementCtr.
     * @return the value of achievementCtr.
	 * @see #setAchievementCtr
     */
    @MetaData (size=2, scale=0, offset=8092, required=false)
    public Long getAchievementCtr();
    	
    /**
     * Set the value of achievementCtr.
	 * @param value the new value of achievementCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAchievementCtr
     */
    public void setAchievementCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of secAcctCtr.
     * @return the value of secAcctCtr.
	 * @see #setSecAcctCtr
     */
    @MetaData (size=2, scale=0, offset=8094, required=false)
    public Long getSecAcctCtr();
    	
    /**
     * Set the value of secAcctCtr.
	 * @param value the new value of secAcctCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSecAcctCtr
     */
    public void setSecAcctCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of cltCentCtr.
     * @return the value of cltCentCtr.
	 * @see #setCltCentCtr
     */
    @MetaData (size=2, scale=0, offset=8096, required=false)
    public Long getCltCentCtr();
    	
    /**
     * Set the value of cltCentCtr.
	 * @param value the new value of cltCentCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCltCentCtr
     */
    public void setCltCentCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of ecommerceCtr.
     * @return the value of ecommerceCtr.
	 * @see #setEcommerceCtr
     */
    @MetaData (size=2, scale=0, offset=8098, required=false)
    public Long getEcommerceCtr();
    	
    /**
     * Set the value of ecommerceCtr.
	 * @param value the new value of ecommerceCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEcommerceCtr
     */
    public void setEcommerceCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of payInfoCtr.
     * @return the value of payInfoCtr.
	 * @see #setPayInfoCtr
     */
    @MetaData (size=3, scale=0, offset=8100, required=false)
    public Long getPayInfoCtr();
    	
    /**
     * Set the value of payInfoCtr.
	 * @param value the new value of payInfoCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayInfoCtr
     */
    public void setPayInfoCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of agentPlanRecCtr.
     * @return the value of agentPlanRecCtr.
	 * @see #setAgentPlanRecCtr
     */
    @MetaData (size=2, scale=0, offset=8103, required=false)
    public Long getAgentPlanRecCtr();
    	
    /**
     * Set the value of agentPlanRecCtr.
	 * @param value the new value of agentPlanRecCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentPlanRecCtr
     */
    public void setAgentPlanRecCtr(Long value) throws BusinessObjectException;
}
