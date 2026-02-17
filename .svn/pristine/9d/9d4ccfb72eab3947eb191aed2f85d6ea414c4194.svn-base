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
 * Interface for License object.
 */
public interface License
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
     * Get the value of stateCode.
     * @return the value of stateCode.
	 * @see #setStateCode
     */
    @MetaData (size=3, scale=0, offset=13, required=true, avref="LicenseStateCode")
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
    @MetaData (size=1, scale=0, offset=16, required=true, avref="LicenseType")
    public String getLicenseType();
    	
    /**
     * Set the value of licenseType.
	 * @param value the new value of licenseType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseType
     */
    public void setLicenseType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statutoryCompanyCode.
     * @return the value of statutoryCompanyCode.
	 * @see #setStatutoryCompanyCode
     */
    @MetaData (size=3, scale=0, offset=17, required=false, avref="StatCompanyCode")
    public String getStatutoryCompanyCode();
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseNumber.
     * @return the value of licenseNumber.
	 * @see #setLicenseNumber
     */
    @MetaData (size=15, scale=0, offset=20, required=true)
    public String getLicenseNumber();
    	
    /**
     * Set the value of licenseNumber.
	 * @param value the new value of licenseNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseNumber
     */
    public void setLicenseNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseEffectiveDate.
     * @return the value of licenseEffectiveDate.
	 * @see #setLicenseEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=35, required=true)
    public Date getLicenseEffectiveDate();
    	
    /**
     * Set the value of licenseEffectiveDate.
	 * @param value the new value of licenseEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseEffectiveDate
     */
    public void setLicenseEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=43, required=false)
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
    @MetaData (size=8, scale=0, offset=51, required=false)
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
    @MetaData (size=8, scale=0, offset=59, required=false)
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
    @MetaData (size=8, scale=0, offset=67, required=false)
    public Date getLastStatusChangeDate();
    	
    /**
     * Set the value of lastStatusChangeDate.
	 * @param value the new value of lastStatusChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastStatusChangeDate
     */
    public void setLastStatusChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of licRenewalDate.
     * @return the value of licRenewalDate.
	 * @see #setLicRenewalDate
     */
    @MetaData (size=8, scale=0, offset=75, required=false)
    public Date getLicRenewalDate();
    	
    /**
     * Set the value of licRenewalDate.
	 * @param value the new value of licRenewalDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicRenewalDate
     */
    public void setLicRenewalDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of licRenewalDuration.
     * @return the value of licRenewalDuration.
	 * @see #setLicRenewalDuration
     */
    @MetaData (size=2, scale=0, offset=83, required=false)
    public Long getLicRenewalDuration();
    	
    /**
     * Set the value of licRenewalDuration.
	 * @param value the new value of licRenewalDuration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicRenewalDuration
     */
    public void setLicRenewalDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of licenseStatus.
     * @return the value of licenseStatus.
	 * @see #setLicenseStatus
     */
    @MetaData (size=1, scale=0, offset=85, required=true, avref="LicenseStatus")
    public String getLicenseStatus();
    	
    /**
     * Set the value of licenseStatus.
	 * @param value the new value of licenseStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLicenseStatus
     */
    public void setLicenseStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of priorStatus.
     * @return the value of priorStatus.
	 * @see #setPriorStatus
     */
    @MetaData (size=1, scale=0, offset=86, required=false)
    public String getPriorStatus();
    	
    /**
     * Set the value of priorStatus.
	 * @param value the new value of priorStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPriorStatus
     */
    public void setPriorStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corporateAgentId.
     * @return the value of corporateAgentId.
	 * @see #setCorporateAgentId
     */
    @MetaData (size=10, scale=0, offset=87, required=false)
    public String getCorporateAgentId();
    	
    /**
     * Set the value of corporateAgentId.
	 * @param value the new value of corporateAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorporateAgentId
     */
    public void setCorporateAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationReason.
     * @return the value of terminationReason.
	 * @see #setTerminationReason
     */
    @MetaData (size=2, scale=0, offset=97, required=false, avref="TerminationReason")
    public String getTerminationReason();
    	
    /**
     * Set the value of terminationReason.
	 * @param value the new value of terminationReason.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationReason
     */
    public void setTerminationReason(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countryCode.
     * @return the value of countryCode.
	 * @see #setCountryCode
     */
    @MetaData (size=2, scale=0, offset=99, required=true, avref="CountryCode")
    public String getCountryCode();
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of residentInd.
     * @return the value of residentInd.
	 * @see #setResidentInd
     */
    @MetaData (size=1, scale=0, offset=101, required=false)
    public String getResidentInd();
    	
    /**
     * Set the value of residentInd.
	 * @param value the new value of residentInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getResidentInd
     */
    public void setResidentInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of continuingEducationCode.
     * @return the value of continuingEducationCode.
	 * @see #setContinuingEducationCode
     */
    @MetaData (size=1, scale=0, offset=102, required=true, avref="ContinuingEducationCode")
    public String getContinuingEducationCode();
    	
    /**
     * Set the value of continuingEducationCode.
	 * @param value the new value of continuingEducationCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContinuingEducationCode
     */
    public void setContinuingEducationCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nasdSeriesCode.
     * @return the value of nasdSeriesCode.
	 * @see #setNasdSeriesCode
     */
    @MetaData (size=2, scale=0, offset=103, required=false)
    public Long getNasdSeriesCode();
    	
    /**
     * Set the value of nasdSeriesCode.
	 * @param value the new value of nasdSeriesCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNasdSeriesCode
     */
    public void setNasdSeriesCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of nasdSeriesCodeRedef.
     * @return the value of nasdSeriesCodeRedef.
	 * @see #setNasdSeriesCodeRedef
     */
    @MetaData (size=2, scale=0, offset=103, required=false, avref="FINRASeriesCode")
    public String getNasdSeriesCodeRedef();
    	
    /**
     * Set the value of nasdSeriesCodeRedef.
	 * @param value the new value of nasdSeriesCodeRedef.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNasdSeriesCodeRedef
     */
    public void setNasdSeriesCodeRedef(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=105, required=false)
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
    @MetaData (size=60, scale=0, offset=165, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of countyInd.
     * @return the value of countyInd.
	 * @see #setCountyInd
     */
    @MetaData (size=1, scale=0, offset=225, required=false)
    public String getCountyInd();
    	
    /**
     * Set the value of countyInd.
	 * @param value the new value of countyInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountyInd
     */
    public void setCountyInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of renewalCompanyCode.
     * @return the value of renewalCompanyCode.
	 * @see #setRenewalCompanyCode
     */
    @MetaData (size=3, scale=0, offset=226, required=false, avref="CompanyCode")
    public String getRenewalCompanyCode();
    	
    /**
     * Set the value of renewalCompanyCode.
	 * @param value the new value of renewalCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRenewalCompanyCode
     */
    public void setRenewalCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nlicenseEffectiveDate.
     * @return the value of nlicenseEffectiveDate.
	 * @see #setNlicenseEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=229, required=false)
    public Date getNlicenseEffectiveDate();
    	
    /**
     * Set the value of nlicenseEffectiveDate.
	 * @param value the new value of nlicenseEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNlicenseEffectiveDate
     */
    public void setNlicenseEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of nterminationDate.
     * @return the value of nterminationDate.
	 * @see #setNterminationDate
     */
    @MetaData (size=8, scale=0, offset=237, required=false)
    public Date getNterminationDate();
    	
    /**
     * Set the value of nterminationDate.
	 * @param value the new value of nterminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNterminationDate
     */
    public void setNterminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of nlicRenewalDate.
     * @return the value of nlicRenewalDate.
	 * @see #setNlicRenewalDate
     */
    @MetaData (size=8, scale=0, offset=245, required=false)
    public Date getNlicRenewalDate();
    	
    /**
     * Set the value of nlicRenewalDate.
	 * @param value the new value of nlicRenewalDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNlicRenewalDate
     */
    public void setNlicRenewalDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of nlicRenewalDuration.
     * @return the value of nlicRenewalDuration.
	 * @see #setNlicRenewalDuration
     */
    @MetaData (size=2, scale=0, offset=253, required=false)
    public Long getNlicRenewalDuration();
    	
    /**
     * Set the value of nlicRenewalDuration.
	 * @param value the new value of nlicRenewalDuration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNlicRenewalDuration
     */
    public void setNlicRenewalDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of nlicenseStatus.
     * @return the value of nlicenseStatus.
	 * @see #setNlicenseStatus
     */
    @MetaData (size=1, scale=0, offset=255, required=false)
    public String getNlicenseStatus();
    	
    /**
     * Set the value of nlicenseStatus.
	 * @param value the new value of nlicenseStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNlicenseStatus
     */
    public void setNlicenseStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of npriorStatus.
     * @return the value of npriorStatus.
	 * @see #setNpriorStatus
     */
    @MetaData (size=1, scale=0, offset=256, required=false)
    public String getNpriorStatus();
    	
    /**
     * Set the value of npriorStatus.
	 * @param value the new value of npriorStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNpriorStatus
     */
    public void setNpriorStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=257, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeSufix.
     * @return the value of payeeSufix.
	 * @see #setPayeeSufix
     */
    @MetaData (size=1, scale=0, offset=283, required=false)
    public String getPayeeSufix();
    	
    /**
     * Set the value of payeeSufix.
	 * @param value the new value of payeeSufix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeSufix
     */
    public void setPayeeSufix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of LicenseCtyStrmData.
	 * @return the value of LicenseCtyStrmData
     */
    @MetaData (size=52, occurrenceCount=99, offset=284)
    public List<LicenseCtyStrmData> getLicenseCtyStrmData();
    
    /**
     * Create an new instance of LicenseCtyStrmDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public LicenseCtyStrmData createLicenseCtyStrmData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the LicenseCtyStrmData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeLicenseCtyStrmData(LicenseCtyStrmData value) throws BusinessObjectException;
    
}
