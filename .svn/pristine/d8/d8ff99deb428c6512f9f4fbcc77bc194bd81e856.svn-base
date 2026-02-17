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
 * Interface for Payee object.
 */
public interface Payee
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
     * Get the value of taxNumber.
     * @return the value of taxNumber.
	 * @see #setTaxNumber
     */
    @MetaData (size=15, scale=0, offset=15, required=true)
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
    @MetaData (size=1, scale=0, offset=30, required=false)
    public String getTaxSuffix();
    	
    /**
     * Set the value of taxSuffix.
	 * @param value the new value of taxSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxSuffix
     */
    public void setTaxSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=45, required=true)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=53, required=false)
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
    @MetaData (size=8, scale=0, offset=61, required=false)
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
    @MetaData (size=8, scale=0, offset=69, required=false)
    public Date getLastStatusChangeDate();
    	
    /**
     * Set the value of lastStatusChangeDate.
	 * @param value the new value of lastStatusChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastStatusChangeDate
     */
    public void setLastStatusChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeStatus.
     * @return the value of payeeStatus.
	 * @see #setPayeeStatus
     */
    @MetaData (size=1, scale=0, offset=77, required=true, avref="PayeeStatus")
    public String getPayeeStatus();
    	
    /**
     * Set the value of payeeStatus.
	 * @param value the new value of payeeStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeStatus
     */
    public void setPayeeStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeePaymentMethod.
     * @return the value of payeePaymentMethod.
	 * @see #setPayeePaymentMethod
     */
    @MetaData (size=1, scale=0, offset=78, required=false, avref="PaymentMethod")
    public String getPayeePaymentMethod();
    	
    /**
     * Set the value of payeePaymentMethod.
	 * @param value the new value of payeePaymentMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeePaymentMethod
     */
    public void setPayeePaymentMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeTransitRouting.
     * @return the value of payeeTransitRouting.
	 * @see #setPayeeTransitRouting
     */
    @MetaData (size=9, scale=0, offset=79, required=false)
    public String getPayeeTransitRouting();
    	
    /**
     * Set the value of payeeTransitRouting.
	 * @param value the new value of payeeTransitRouting.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeTransitRouting
     */
    public void setPayeeTransitRouting(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeAccountNumber.
     * @return the value of payeeAccountNumber.
	 * @see #setPayeeAccountNumber
     */
    @MetaData (size=20, scale=0, offset=88, required=false)
    public String getPayeeAccountNumber();
    	
    /**
     * Set the value of payeeAccountNumber.
	 * @param value the new value of payeeAccountNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeAccountNumber
     */
    public void setPayeeAccountNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastName.
     * @return the value of lastName.
	 * @see #setLastName
     */
    @MetaData (size=35, scale=0, offset=108, required=false)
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
    @MetaData (size=25, scale=0, offset=143, required=false)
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
    @MetaData (size=10, scale=0, offset=168, required=false)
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
    @MetaData (size=10, scale=0, offset=178, required=false)
    public String getNameSuffix();
    	
    /**
     * Set the value of nameSuffix.
	 * @param value the new value of nameSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNameSuffix
     */
    public void setNameSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of addressLine1.
     * @return the value of addressLine1.
	 * @see #setAddressLine1
     */
    @MetaData (size=35, scale=0, offset=188, required=true)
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
    @MetaData (size=35, scale=0, offset=223, required=false)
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
    @MetaData (size=35, scale=0, offset=258, required=false)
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
    @MetaData (size=35, scale=0, offset=293, required=false)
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
    @MetaData (size=35, scale=0, offset=328, required=false)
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
    @MetaData (size=30, scale=0, offset=328, required=true)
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
    @MetaData (size=3, scale=0, offset=358, required=true, avref="StateCode")
    public String getStateCode();
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStateCode
     */
    public void setStateCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of zipPrefix.
     * @return the value of zipPrefix.
	 * @see #setZipPrefix
     */
    @MetaData (size=5, scale=0, offset=363, required=true)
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
    @MetaData (size=4, scale=0, offset=368, required=false)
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
    @MetaData (size=2, scale=0, offset=378, required=false, avref="CountryCode")
    public String getCountryCode();
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeDefinitionCode.
     * @return the value of payeeDefinitionCode.
	 * @see #setPayeeDefinitionCode
     */
    @MetaData (size=1, scale=0, offset=380, required=true, avref="PayeeDefinitionCode")
    public String getPayeeDefinitionCode();
    	
    /**
     * Set the value of payeeDefinitionCode.
	 * @param value the new value of payeeDefinitionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeDefinitionCode
     */
    public void setPayeeDefinitionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firstYrRenewCode.
     * @return the value of firstYrRenewCode.
	 * @see #setFirstYrRenewCode
     */
    @MetaData (size=1, scale=0, offset=381, required=true, avref="FirstYearRenewCode")
    public String getFirstYrRenewCode();
    	
    /**
     * Set the value of firstYrRenewCode.
	 * @param value the new value of firstYrRenewCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirstYrRenewCode
     */
    public void setFirstYrRenewCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payeeAmount.
     * @return the value of payeeAmount.
	 * @see #setPayeeAmount
     */
    @MetaData (size=11, scale=2, offset=382, required=true)
    public Double getPayeeAmount();
    	
    /**
     * Set the value of payeeAmount.
	 * @param value the new value of payeeAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeeAmount
     */
    public void setPayeeAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of payeePercent.
     * @return the value of payeePercent.
	 * @see #setPayeePercent
     */
    @MetaData (size=11, scale=2, offset=382, required=false)
    public Double getPayeePercent();
    	
    /**
     * Set the value of payeePercent.
	 * @param value the new value of payeePercent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayeePercent
     */
    public void setPayeePercent(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of taxableEarnings1.
     * @return the value of taxableEarnings1.
	 * @see #setTaxableEarnings1
     */
    @MetaData (size=11, scale=2, offset=388, required=false)
    public Double getTaxableEarnings1();
    	
    /**
     * Set the value of taxableEarnings1.
	 * @param value the new value of taxableEarnings1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxableEarnings1
     */
    public void setTaxableEarnings1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nontaxableEarnings1.
     * @return the value of nontaxableEarnings1.
	 * @see #setNontaxableEarnings1
     */
    @MetaData (size=11, scale=2, offset=394, required=false)
    public Double getNontaxableEarnings1();
    	
    /**
     * Set the value of nontaxableEarnings1.
	 * @param value the new value of nontaxableEarnings1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNontaxableEarnings1
     */
    public void setNontaxableEarnings1(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of taxableEarnings2.
     * @return the value of taxableEarnings2.
	 * @see #setTaxableEarnings2
     */
    @MetaData (size=11, scale=2, offset=400, required=false)
    public Double getTaxableEarnings2();
    	
    /**
     * Set the value of taxableEarnings2.
	 * @param value the new value of taxableEarnings2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxableEarnings2
     */
    public void setTaxableEarnings2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nontaxableEarnings2.
     * @return the value of nontaxableEarnings2.
	 * @see #setNontaxableEarnings2
     */
    @MetaData (size=11, scale=2, offset=406, required=false)
    public Double getNontaxableEarnings2();
    	
    /**
     * Set the value of nontaxableEarnings2.
	 * @param value the new value of nontaxableEarnings2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNontaxableEarnings2
     */
    public void setNontaxableEarnings2(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of taxableEarnings3.
     * @return the value of taxableEarnings3.
	 * @see #setTaxableEarnings3
     */
    @MetaData (size=11, scale=2, offset=412, required=false)
    public Double getTaxableEarnings3();
    	
    /**
     * Set the value of taxableEarnings3.
	 * @param value the new value of taxableEarnings3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxableEarnings3
     */
    public void setTaxableEarnings3(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nontaxableEarnings3.
     * @return the value of nontaxableEarnings3.
	 * @see #setNontaxableEarnings3
     */
    @MetaData (size=11, scale=2, offset=418, required=false)
    public Double getNontaxableEarnings3();
    	
    /**
     * Set the value of nontaxableEarnings3.
	 * @param value the new value of nontaxableEarnings3.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNontaxableEarnings3
     */
    public void setNontaxableEarnings3(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of taxableEarnings4.
     * @return the value of taxableEarnings4.
	 * @see #setTaxableEarnings4
     */
    @MetaData (size=11, scale=2, offset=424, required=false)
    public Double getTaxableEarnings4();
    	
    /**
     * Set the value of taxableEarnings4.
	 * @param value the new value of taxableEarnings4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxableEarnings4
     */
    public void setTaxableEarnings4(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nontaxableEarnings4.
     * @return the value of nontaxableEarnings4.
	 * @see #setNontaxableEarnings4
     */
    @MetaData (size=11, scale=2, offset=430, required=false)
    public Double getNontaxableEarnings4();
    	
    /**
     * Set the value of nontaxableEarnings4.
	 * @param value the new value of nontaxableEarnings4.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNontaxableEarnings4
     */
    public void setNontaxableEarnings4(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of taxableEarnings5.
     * @return the value of taxableEarnings5.
	 * @see #setTaxableEarnings5
     */
    @MetaData (size=11, scale=2, offset=436, required=false)
    public Double getTaxableEarnings5();
    	
    /**
     * Set the value of taxableEarnings5.
	 * @param value the new value of taxableEarnings5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxableEarnings5
     */
    public void setTaxableEarnings5(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nontaxableEarnings5.
     * @return the value of nontaxableEarnings5.
	 * @see #setNontaxableEarnings5
     */
    @MetaData (size=11, scale=2, offset=442, required=false)
    public Double getNontaxableEarnings5();
    	
    /**
     * Set the value of nontaxableEarnings5.
	 * @param value the new value of nontaxableEarnings5.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNontaxableEarnings5
     */
    public void setNontaxableEarnings5(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of taxableEarnings6.
     * @return the value of taxableEarnings6.
	 * @see #setTaxableEarnings6
     */
    @MetaData (size=11, scale=2, offset=448, required=false)
    public Double getTaxableEarnings6();
    	
    /**
     * Set the value of taxableEarnings6.
	 * @param value the new value of taxableEarnings6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxableEarnings6
     */
    public void setTaxableEarnings6(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nontaxableEarnings6.
     * @return the value of nontaxableEarnings6.
	 * @see #setNontaxableEarnings6
     */
    @MetaData (size=11, scale=2, offset=454, required=false)
    public Double getNontaxableEarnings6();
    	
    /**
     * Set the value of nontaxableEarnings6.
	 * @param value the new value of nontaxableEarnings6.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNontaxableEarnings6
     */
    public void setNontaxableEarnings6(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of taxableEarnings7.
     * @return the value of taxableEarnings7.
	 * @see #setTaxableEarnings7
     */
    @MetaData (size=11, scale=2, offset=460, required=false)
    public Double getTaxableEarnings7();
    	
    /**
     * Set the value of taxableEarnings7.
	 * @param value the new value of taxableEarnings7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxableEarnings7
     */
    public void setTaxableEarnings7(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nontaxableEarnings7.
     * @return the value of nontaxableEarnings7.
	 * @see #setNontaxableEarnings7
     */
    @MetaData (size=11, scale=2, offset=466, required=false)
    public Double getNontaxableEarnings7();
    	
    /**
     * Set the value of nontaxableEarnings7.
	 * @param value the new value of nontaxableEarnings7.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNontaxableEarnings7
     */
    public void setNontaxableEarnings7(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of taxableInd.
     * @return the value of taxableInd.
	 * @see #setTaxableInd
     */
    @MetaData (size=1, scale=0, offset=472, required=false)
    public String getTaxableInd();
    	
    /**
     * Set the value of taxableInd.
	 * @param value the new value of taxableInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxableInd
     */
    public void setTaxableInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corpName.
     * @return the value of corpName.
	 * @see #setCorpName
     */
    @MetaData (size=80, scale=0, offset=473, required=false)
    public String getCorpName();
    	
    /**
     * Set the value of corpName.
	 * @param value the new value of corpName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorpName
     */
    public void setCorpName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payCode.
     * @return the value of payCode.
	 * @see #setPayCode
     */
    @MetaData (size=1, scale=0, offset=553, required=true, avref="PayNameCodeField")
    public String getPayCode();
    	
    /**
     * Set the value of payCode.
	 * @param value the new value of payCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayCode
     */
    public void setPayCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=554, required=false)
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
    @MetaData (size=60, scale=0, offset=614, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ssnVerifyInd.
     * @return the value of ssnVerifyInd.
	 * @see #setSsnVerifyInd
     */
    @MetaData (size=1, scale=0, offset=674, required=false)
    public String getSsnVerifyInd();
    	
    /**
     * Set the value of ssnVerifyInd.
	 * @param value the new value of ssnVerifyInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSsnVerifyInd
     */
    public void setSsnVerifyInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=675, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of accountType.
     * @return the value of accountType.
	 * @see #setAccountType
     */
    @MetaData (size=1, scale=0, offset=701, required=false)
    public String getAccountType();
    	
    /**
     * Set the value of accountType.
	 * @param value the new value of accountType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAccountType
     */
    public void setAccountType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of assgPriorityNumber.
     * @return the value of assgPriorityNumber.
	 * @see #setAssgPriorityNumber
     */
    @MetaData (size=2, scale=0, offset=702, required=true)
    public Long getAssgPriorityNumber();
    	
    /**
     * Set the value of assgPriorityNumber.
	 * @param value the new value of assgPriorityNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssgPriorityNumber
     */
    public void setAssgPriorityNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of assgHoldIndicator.
     * @return the value of assgHoldIndicator.
	 * @see #setAssgHoldIndicator
     */
    @MetaData (size=1, scale=0, offset=704, required=false)
    public String getAssgHoldIndicator();
    	
    /**
     * Set the value of assgHoldIndicator.
	 * @param value the new value of assgHoldIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssgHoldIndicator
     */
    public void setAssgHoldIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of assgPaymentFrequency.
     * @return the value of assgPaymentFrequency.
	 * @see #setAssgPaymentFrequency
     */
    @MetaData (size=1, scale=0, offset=705, required=true, avref="AssigneeFrequencyCode")
    public String getAssgPaymentFrequency();
    	
    /**
     * Set the value of assgPaymentFrequency.
	 * @param value the new value of assgPaymentFrequency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssgPaymentFrequency
     */
    public void setAssgPaymentFrequency(String value) throws BusinessObjectException;
    
    /**
     * Get the value of assgBalance.
     * @return the value of assgBalance.
	 * @see #setAssgBalance
     */
    @MetaData (size=11, scale=2, offset=706, required=false)
    public Double getAssgBalance();
    	
    /**
     * Set the value of assgBalance.
	 * @param value the new value of assgBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssgBalance
     */
    public void setAssgBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of assgMinAmountOverride.
     * @return the value of assgMinAmountOverride.
	 * @see #setAssgMinAmountOverride
     */
    @MetaData (size=11, scale=2, offset=712, required=false)
    public Double getAssgMinAmountOverride();
    	
    /**
     * Set the value of assgMinAmountOverride.
	 * @param value the new value of assgMinAmountOverride.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssgMinAmountOverride
     */
    public void setAssgMinAmountOverride(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of assgNextPaymentDate.
     * @return the value of assgNextPaymentDate.
	 * @see #setAssgNextPaymentDate
     */
    @MetaData (size=8, scale=0, offset=718, required=false)
    public Date getAssgNextPaymentDate();
    	
    /**
     * Set the value of assgNextPaymentDate.
	 * @param value the new value of assgNextPaymentDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAssgNextPaymentDate
     */
    public void setAssgNextPaymentDate(Date value) throws BusinessObjectException;
}
