package com.csc.fsg.life.pplus.producer.copyobject;

import java.util.*;
import com.csc.fsg.life.biz.copyobject.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.service.ServiceValidationException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.Converter;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.common.util.NumberHelper;
import com.csc.fsg.life.common.util.FixedSizeArrayList;
import com.csc.fsg.life.common.util.ToStringBuilder;

import com.csc.fsg.life.pplus.producer.bo.PayeeMainPayeeArea;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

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
 *  Copy Object class that represents copybook CXGDOPA1.
 */
public class PayeeMainPayeeAreaCopyObject
    extends CopyObject 
    implements PayeeMainPayeeArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PayeeMainPayeeAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PayeeMainPayeeAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[726];
        try {
            setCompanyCode("");
            setAgentId("");
            setSegmentId("");
            setTaxNumber("");
            setTaxSuffix("");
            replaceBytes(31, 45, convertToHost(Converter.ALPHANUM, 14, 0, ""));
            setEffectiveDate(null);
            setLastChangeOperator("");
            setLastChangeDate(null);
            setLastStatusChangeDate(null);
            setPayeeStatus("");
            setPayeePaymentMethod("");
            setPayeeTransitRouting("");
            setPayeeAccountNumber("");
            setLastName("");
            setFirstName("");
            setNamePrefix("");
            setNameSuffix("");
            setAddressLine1("");
            setAddressLine2("");
            setAddressLine3("");
            setAddressLine4("");
            setAddressLine5("");
            setZipPrefix("");
            setZipSuffix("");
            replaceBytes(372, 378, convertToHost(Converter.ALPHANUM, 6, 0, ""));
            setCountryCode("");
            setPayeeDefinitionCode("");
            setFirstYrRenewCode("");
            setPayeeAmount(new Double(0.0));
            setTaxableEarnings1(new Double(0.0));
            setNontaxableEarnings1(new Double(0.0));
            setTaxableEarnings2(new Double(0.0));
            setNontaxableEarnings2(new Double(0.0));
            setTaxableEarnings3(new Double(0.0));
            setNontaxableEarnings3(new Double(0.0));
            setTaxableEarnings4(new Double(0.0));
            setNontaxableEarnings4(new Double(0.0));
            setTaxableEarnings5(new Double(0.0));
            setNontaxableEarnings5(new Double(0.0));
            setTaxableEarnings6(new Double(0.0));
            setNontaxableEarnings6(new Double(0.0));
            setTaxableEarnings7(new Double(0.0));
            setNontaxableEarnings7(new Double(0.0));
            setTaxableInd("");
            setCorpName("");
            setPayCode("");
            setUserArea1("");
            setUserArea2("");
            setSsnVerifyInd("");
            setTimeStamp("");
            setAccountType("");
            setAssgPriorityNumber(new Long(0));
            setAssgHoldIndicator("");
            setAssgPaymentFrequency("");
            setAssgBalance(new Double(0.0));
            setAssgMinAmountOverride(new Double(0.0));
            setAssgNextPaymentDate(null);
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }
    }
    
    /**
	 * Creates this object and initializes all fields and sub-objects 
	 * with default values.   In addition, initializes the user context.
	 * @param userContext the user context.
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public void init(UserContext userContext) 
        throws CopyObjectException
    {
        if (initialized)
        	return;
        	
        setUserContext(userContext);
        try {
            setPayeeStatus(getDefaultString("payeeStatus", PayeeMainPayeeArea.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PayeeMainPayeeAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PayeeMainPayeeAreaCopyObject(UserContext userContext, byte[] copybookData) 
        throws CopyObjectException
    {
        this();
    	init(userContext, copybookData);
    }
    
    /**
	 * Initialization method for this copy object.  This initializes the copy object 
	 * using the data contained in the given byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public void init(UserContext userContext, byte[] copybookData)
    	throws CopyObjectException
    {
        if (copybookData.length > 726)
            throw new CopyObjectException("Invalid length for PayeeMainPayeeArea copybook, length must be less than 726 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CXGDOPA1";
	}

	/**
	 * Returns a byte array that represents the copybook.  This byte array is
	 * already converted to the appropriate format (ASCII, EBCIDIC, etc.) 
	 * as defined by the converter.
	 * @return a byte array that represents the copybook. 
	 * @throws CopyObjectException If conversion fails.
	 */
    public byte[] toBytes()
        throws CopyObjectException
    {
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isPayeeMainPayeeAreaPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getSegmentId().trim().length() != 0)
            return true;
        if (getTaxNumber().trim().length() != 0)
            return true;
        if (getTaxSuffix().trim().length() != 0)
            return true;
        if (getEffectiveDate() != null)
            return true;
        if (getLastChangeOperator().trim().length() != 0)
            return true;
        if (getLastChangeDate() != null)
            return true;
        if (getLastStatusChangeDate() != null)
            return true;
        if (getPayeeStatus().trim().length() != 0)
            return true;
        if (getPayeePaymentMethod().trim().length() != 0)
            return true;
        if (getPayeeTransitRouting().trim().length() != 0)
            return true;
        if (getPayeeAccountNumber().trim().length() != 0)
            return true;
        if (getLastName().trim().length() != 0)
            return true;
        if (getFirstName().trim().length() != 0)
            return true;
        if (getNamePrefix().trim().length() != 0)
            return true;
        if (getNameSuffix().trim().length() != 0)
            return true;
        if (getAddressLine1().trim().length() != 0)
            return true;
        if (getAddressLine2().trim().length() != 0)
            return true;
        if (getAddressLine3().trim().length() != 0)
            return true;
        if (getAddressLine4().trim().length() != 0)
            return true;
        if (getAddressLine5().trim().length() != 0)
            return true;
        if (getZipPrefix().trim().length() != 0)
            return true;
        if (getZipSuffix().trim().length() != 0)
            return true;
        if (getCountryCode().trim().length() != 0)
            return true;
        if (getPayeeDefinitionCode().trim().length() != 0)
            return true;
        if (getFirstYrRenewCode().trim().length() != 0)
            return true;
        if (getPayeeAmount().doubleValue() != 0.0)
            return true;
        if (getTaxableEarnings1().doubleValue() != 0.0)
            return true;
        if (getNontaxableEarnings1().doubleValue() != 0.0)
            return true;
        if (getTaxableEarnings2().doubleValue() != 0.0)
            return true;
        if (getNontaxableEarnings2().doubleValue() != 0.0)
            return true;
        if (getTaxableEarnings3().doubleValue() != 0.0)
            return true;
        if (getNontaxableEarnings3().doubleValue() != 0.0)
            return true;
        if (getTaxableEarnings4().doubleValue() != 0.0)
            return true;
        if (getNontaxableEarnings4().doubleValue() != 0.0)
            return true;
        if (getTaxableEarnings5().doubleValue() != 0.0)
            return true;
        if (getNontaxableEarnings5().doubleValue() != 0.0)
            return true;
        if (getTaxableEarnings6().doubleValue() != 0.0)
            return true;
        if (getNontaxableEarnings6().doubleValue() != 0.0)
            return true;
        if (getTaxableEarnings7().doubleValue() != 0.0)
            return true;
        if (getNontaxableEarnings7().doubleValue() != 0.0)
            return true;
        if (getTaxableInd().trim().length() != 0)
            return true;
        if (getCorpName().trim().length() != 0)
            return true;
        if (getPayCode().trim().length() != 0)
            return true;
        if (getUserArea1().trim().length() != 0)
            return true;
        if (getUserArea2().trim().length() != 0)
            return true;
        if (getSsnVerifyInd().trim().length() != 0)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        if (getAccountType().trim().length() != 0)
            return true;
        if (getAssgPriorityNumber().longValue() != 0)
            return true;
        if (getAssgHoldIndicator().trim().length() != 0)
            return true;
        if (getAssgPaymentFrequency().trim().length() != 0)
            return true;
        if (getAssgBalance().doubleValue() != 0.0)
            return true;
        if (getAssgMinAmountOverride().doubleValue() != 0.0)
            return true;
        if (getAssgNextPaymentDate() != null)
            return true;
        return false;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId
     */
    public void setAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("agentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of segmentId.
	 * @return the value of segmentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSegmentId
     */
    public String getSegmentId()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(13, 15)).trim();
    }
    	
    /**
     * Set the value of segmentId.
	 * @param value the new value of segmentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSegmentId
     */
    public void setSegmentId(String value)
        throws CopyObjectException
    {
        validateString("segmentId", 2, value);
        replaceBytes(13, 15, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of taxNumber.
	 * @return the value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxNumber
     */
    public String getTaxNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(15, 30)).trim();
    }
    	
    /**
     * Set the value of taxNumber.
	 * @param value the new value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxNumber
     */
    public void setTaxNumber(String value)
        throws CopyObjectException
    {
        validateString("taxNumber", 15, value);
        replaceBytes(15, 30, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of taxSuffix.
	 * @return the value of taxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxSuffix
     */
    public String getTaxSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(30, 31)).trim();
    }
    	
    /**
     * Set the value of taxSuffix.
	 * @param value the new value of taxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxSuffix
     */
    public void setTaxSuffix(String value)
        throws CopyObjectException
    {
        validateString("taxSuffix", 1, value);
        replaceBytes(30, 31, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(45, 53);
    }
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("effectiveDate", 45, 53, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(53, 61)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(53, 61, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(61, 69);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 61, 69, value);
    }
    
    /**
     * Get the value of lastStatusChangeDate.
	 * @return the value of lastStatusChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastStatusChangeDate
     */
    public Date getLastStatusChangeDate()
    {
        return getDate(69, 77);
    }
    	
    /**
     * Set the value of lastStatusChangeDate.
	 * @param value the new value of lastStatusChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastStatusChangeDate
     */
    public void setLastStatusChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastStatusChangeDate", 69, 77, value);
    }
    
    /**
     * Get the value of payeeStatus.
	 * @return the value of payeeStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeStatus
     */
    public String getPayeeStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(77, 78)).trim();
    }
    	
    /**
     * Set the value of payeeStatus.
	 * @param value the new value of payeeStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeStatus
     */
    public void setPayeeStatus(String value)
        throws CopyObjectException
    {
        validateString("payeeStatus", 1, value);
        replaceBytes(77, 78, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payeePaymentMethod.
	 * @return the value of payeePaymentMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeePaymentMethod
     */
    public String getPayeePaymentMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(78, 79)).trim();
    }
    	
    /**
     * Set the value of payeePaymentMethod.
	 * @param value the new value of payeePaymentMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeePaymentMethod
     */
    public void setPayeePaymentMethod(String value)
        throws CopyObjectException
    {
        validateString("payeePaymentMethod", 1, value);
        replaceBytes(78, 79, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payeeTransitRouting.
	 * @return the value of payeeTransitRouting.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeTransitRouting
     */
    public String getPayeeTransitRouting()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(79, 88)).trim();
    }
    	
    /**
     * Set the value of payeeTransitRouting.
	 * @param value the new value of payeeTransitRouting.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeTransitRouting
     */
    public void setPayeeTransitRouting(String value)
        throws CopyObjectException
    {
        validateString("payeeTransitRouting", 9, value);
        replaceBytes(79, 88, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of payeeAccountNumber.
	 * @return the value of payeeAccountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeAccountNumber
     */
    public String getPayeeAccountNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(88, 108)).trim();
    }
    	
    /**
     * Set the value of payeeAccountNumber.
	 * @param value the new value of payeeAccountNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeAccountNumber
     */
    public void setPayeeAccountNumber(String value)
        throws CopyObjectException
    {
        validateString("payeeAccountNumber", 20, value);
        replaceBytes(88, 108, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of lastName.
	 * @return the value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastName
     */
    public String getLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(108, 143)).trim();
    }
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastName
     */
    public void setLastName(String value)
        throws CopyObjectException
    {
        validateString("lastName", 35, value);
        replaceBytes(108, 143, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of firstName.
	 * @return the value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstName
     */
    public String getFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(143, 168)).trim();
    }
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstName
     */
    public void setFirstName(String value)
        throws CopyObjectException
    {
        validateString("firstName", 25, value);
        replaceBytes(143, 168, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of namePrefix.
	 * @return the value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNamePrefix
     */
    public String getNamePrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(168, 178)).trim();
    }
    	
    /**
     * Set the value of namePrefix.
	 * @param value the new value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNamePrefix
     */
    public void setNamePrefix(String value)
        throws CopyObjectException
    {
        validateString("namePrefix", 10, value);
        replaceBytes(168, 178, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of nameSuffix.
	 * @return the value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameSuffix
     */
    public String getNameSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(178, 188)).trim();
    }
    	
    /**
     * Set the value of nameSuffix.
	 * @param value the new value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNameSuffix
     */
    public void setNameSuffix(String value)
        throws CopyObjectException
    {
        validateString("nameSuffix", 10, value);
        replaceBytes(178, 188, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of addressLine1.
	 * @return the value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine1
     */
    public String getAddressLine1()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(188, 223)).trim();
    }
    	
    /**
     * Set the value of addressLine1.
	 * @param value the new value of addressLine1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine1
     */
    public void setAddressLine1(String value)
        throws CopyObjectException
    {
        validateString("addressLine1", 35, value);
        replaceBytes(188, 223, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine2.
	 * @return the value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine2
     */
    public String getAddressLine2()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(223, 258)).trim();
    }
    	
    /**
     * Set the value of addressLine2.
	 * @param value the new value of addressLine2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine2
     */
    public void setAddressLine2(String value)
        throws CopyObjectException
    {
        validateString("addressLine2", 35, value);
        replaceBytes(223, 258, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine3.
	 * @return the value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine3
     */
    public String getAddressLine3()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(258, 293)).trim();
    }
    	
    /**
     * Set the value of addressLine3.
	 * @param value the new value of addressLine3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine3
     */
    public void setAddressLine3(String value)
        throws CopyObjectException
    {
        validateString("addressLine3", 35, value);
        replaceBytes(258, 293, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine4.
	 * @return the value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine4
     */
    public String getAddressLine4()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(293, 328)).trim();
    }
    	
    /**
     * Set the value of addressLine4.
	 * @param value the new value of addressLine4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine4
     */
    public void setAddressLine4(String value)
        throws CopyObjectException
    {
        validateString("addressLine4", 35, value);
        replaceBytes(293, 328, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of addressLine5.
	 * @return the value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressLine5
     */
    public String getAddressLine5()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(328, 363)).trim();
    }
    	
    /**
     * Set the value of addressLine5.
	 * @param value the new value of addressLine5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressLine5
     */
    public void setAddressLine5(String value)
        throws CopyObjectException
    {
        validateString("addressLine5", 35, value);
        replaceBytes(328, 363, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of cityCode.
	 * @return the value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCityCode
     */
    public String getCityCode()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(328, 358)).trim();
    }
    	
    /**
     * Set the value of cityCode.
	 * @param value the new value of cityCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCityCode
     */
    public void setCityCode(String value)
        throws CopyObjectException
    {
        validateString("cityCode", 30, value);
        replaceBytes(328, 358, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(358, 361)).trim();
    }
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCode
     */
    public void setStateCode(String value)
        throws CopyObjectException
    {
        validateString("stateCode", 3, value);
        replaceBytes(358, 361, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of zipPrefix.
	 * @return the value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipPrefix
     */
    public String getZipPrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(363, 368)).trim();
    }
    	
    /**
     * Set the value of zipPrefix.
	 * @param value the new value of zipPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipPrefix
     */
    public void setZipPrefix(String value)
        throws CopyObjectException
    {
        validateString("zipPrefix", 5, value);
        replaceBytes(363, 368, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of zipSuffix.
	 * @return the value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setZipSuffix
     */
    public String getZipSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(368, 372)).trim();
    }
    	
    /**
     * Set the value of zipSuffix.
	 * @param value the new value of zipSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getZipSuffix
     */
    public void setZipSuffix(String value)
        throws CopyObjectException
    {
        validateString("zipSuffix", 4, value);
        replaceBytes(368, 372, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of countryCode.
	 * @return the value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCountryCode
     */
    public String getCountryCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(378, 380)).trim();
    }
    	
    /**
     * Set the value of countryCode.
	 * @param value the new value of countryCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCountryCode
     */
    public void setCountryCode(String value)
        throws CopyObjectException
    {
        validateString("countryCode", 2, value);
        replaceBytes(378, 380, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of payeeDefinitionCode.
	 * @return the value of payeeDefinitionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeDefinitionCode
     */
    public String getPayeeDefinitionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(380, 381)).trim();
    }
    	
    /**
     * Set the value of payeeDefinitionCode.
	 * @param value the new value of payeeDefinitionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeDefinitionCode
     */
    public void setPayeeDefinitionCode(String value)
        throws CopyObjectException
    {
        validateString("payeeDefinitionCode", 1, value);
        replaceBytes(380, 381, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of firstYrRenewCode.
	 * @return the value of firstYrRenewCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstYrRenewCode
     */
    public String getFirstYrRenewCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(381, 382)).trim();
    }
    	
    /**
     * Set the value of firstYrRenewCode.
	 * @param value the new value of firstYrRenewCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFirstYrRenewCode
     */
    public void setFirstYrRenewCode(String value)
        throws CopyObjectException
    {
        validateString("firstYrRenewCode", 1, value);
        replaceBytes(381, 382, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of payeeAmount.
	 * @return the value of payeeAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeeAmount
     */
    public Double getPayeeAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(382, 388)));
    }
    	
    /**
     * Set the value of payeeAmount.
	 * @param value the new value of payeeAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeeAmount
     */
    public void setPayeeAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("payeeAmount", 6, 2, value);
        replaceBytes(382, 388, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of payeePercent.
	 * @return the value of payeePercent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayeePercent
     */
    public Double getPayeePercent()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(382, 388)));
    }
    	
    /**
     * Set the value of payeePercent.
	 * @param value the new value of payeePercent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayeePercent
     */
    public void setPayeePercent(Double value)
        throws CopyObjectException
    {
        validateDouble("payeePercent", 6, 2, value);
        replaceBytes(382, 388, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of taxableEarnings1.
	 * @return the value of taxableEarnings1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxableEarnings1
     */
    public Double getTaxableEarnings1()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(388, 394)));
    }
    	
    /**
     * Set the value of taxableEarnings1.
	 * @param value the new value of taxableEarnings1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxableEarnings1
     */
    public void setTaxableEarnings1(Double value)
        throws CopyObjectException
    {
        validateDouble("taxableEarnings1", 6, 2, value);
        replaceBytes(388, 394, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nontaxableEarnings1.
	 * @return the value of nontaxableEarnings1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNontaxableEarnings1
     */
    public Double getNontaxableEarnings1()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(394, 400)));
    }
    	
    /**
     * Set the value of nontaxableEarnings1.
	 * @param value the new value of nontaxableEarnings1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNontaxableEarnings1
     */
    public void setNontaxableEarnings1(Double value)
        throws CopyObjectException
    {
        validateDouble("nontaxableEarnings1", 6, 2, value);
        replaceBytes(394, 400, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of taxableEarnings2.
	 * @return the value of taxableEarnings2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxableEarnings2
     */
    public Double getTaxableEarnings2()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(400, 406)));
    }
    	
    /**
     * Set the value of taxableEarnings2.
	 * @param value the new value of taxableEarnings2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxableEarnings2
     */
    public void setTaxableEarnings2(Double value)
        throws CopyObjectException
    {
        validateDouble("taxableEarnings2", 6, 2, value);
        replaceBytes(400, 406, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nontaxableEarnings2.
	 * @return the value of nontaxableEarnings2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNontaxableEarnings2
     */
    public Double getNontaxableEarnings2()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(406, 412)));
    }
    	
    /**
     * Set the value of nontaxableEarnings2.
	 * @param value the new value of nontaxableEarnings2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNontaxableEarnings2
     */
    public void setNontaxableEarnings2(Double value)
        throws CopyObjectException
    {
        validateDouble("nontaxableEarnings2", 6, 2, value);
        replaceBytes(406, 412, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of taxableEarnings3.
	 * @return the value of taxableEarnings3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxableEarnings3
     */
    public Double getTaxableEarnings3()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(412, 418)));
    }
    	
    /**
     * Set the value of taxableEarnings3.
	 * @param value the new value of taxableEarnings3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxableEarnings3
     */
    public void setTaxableEarnings3(Double value)
        throws CopyObjectException
    {
        validateDouble("taxableEarnings3", 6, 2, value);
        replaceBytes(412, 418, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nontaxableEarnings3.
	 * @return the value of nontaxableEarnings3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNontaxableEarnings3
     */
    public Double getNontaxableEarnings3()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(418, 424)));
    }
    	
    /**
     * Set the value of nontaxableEarnings3.
	 * @param value the new value of nontaxableEarnings3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNontaxableEarnings3
     */
    public void setNontaxableEarnings3(Double value)
        throws CopyObjectException
    {
        validateDouble("nontaxableEarnings3", 6, 2, value);
        replaceBytes(418, 424, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of taxableEarnings4.
	 * @return the value of taxableEarnings4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxableEarnings4
     */
    public Double getTaxableEarnings4()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(424, 430)));
    }
    	
    /**
     * Set the value of taxableEarnings4.
	 * @param value the new value of taxableEarnings4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxableEarnings4
     */
    public void setTaxableEarnings4(Double value)
        throws CopyObjectException
    {
        validateDouble("taxableEarnings4", 6, 2, value);
        replaceBytes(424, 430, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nontaxableEarnings4.
	 * @return the value of nontaxableEarnings4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNontaxableEarnings4
     */
    public Double getNontaxableEarnings4()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(430, 436)));
    }
    	
    /**
     * Set the value of nontaxableEarnings4.
	 * @param value the new value of nontaxableEarnings4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNontaxableEarnings4
     */
    public void setNontaxableEarnings4(Double value)
        throws CopyObjectException
    {
        validateDouble("nontaxableEarnings4", 6, 2, value);
        replaceBytes(430, 436, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of taxableEarnings5.
	 * @return the value of taxableEarnings5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxableEarnings5
     */
    public Double getTaxableEarnings5()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(436, 442)));
    }
    	
    /**
     * Set the value of taxableEarnings5.
	 * @param value the new value of taxableEarnings5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxableEarnings5
     */
    public void setTaxableEarnings5(Double value)
        throws CopyObjectException
    {
        validateDouble("taxableEarnings5", 6, 2, value);
        replaceBytes(436, 442, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nontaxableEarnings5.
	 * @return the value of nontaxableEarnings5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNontaxableEarnings5
     */
    public Double getNontaxableEarnings5()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(442, 448)));
    }
    	
    /**
     * Set the value of nontaxableEarnings5.
	 * @param value the new value of nontaxableEarnings5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNontaxableEarnings5
     */
    public void setNontaxableEarnings5(Double value)
        throws CopyObjectException
    {
        validateDouble("nontaxableEarnings5", 6, 2, value);
        replaceBytes(442, 448, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of taxableEarnings6.
	 * @return the value of taxableEarnings6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxableEarnings6
     */
    public Double getTaxableEarnings6()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(448, 454)));
    }
    	
    /**
     * Set the value of taxableEarnings6.
	 * @param value the new value of taxableEarnings6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxableEarnings6
     */
    public void setTaxableEarnings6(Double value)
        throws CopyObjectException
    {
        validateDouble("taxableEarnings6", 6, 2, value);
        replaceBytes(448, 454, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nontaxableEarnings6.
	 * @return the value of nontaxableEarnings6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNontaxableEarnings6
     */
    public Double getNontaxableEarnings6()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(454, 460)));
    }
    	
    /**
     * Set the value of nontaxableEarnings6.
	 * @param value the new value of nontaxableEarnings6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNontaxableEarnings6
     */
    public void setNontaxableEarnings6(Double value)
        throws CopyObjectException
    {
        validateDouble("nontaxableEarnings6", 6, 2, value);
        replaceBytes(454, 460, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of taxableEarnings7.
	 * @return the value of taxableEarnings7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxableEarnings7
     */
    public Double getTaxableEarnings7()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(460, 466)));
    }
    	
    /**
     * Set the value of taxableEarnings7.
	 * @param value the new value of taxableEarnings7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxableEarnings7
     */
    public void setTaxableEarnings7(Double value)
        throws CopyObjectException
    {
        validateDouble("taxableEarnings7", 6, 2, value);
        replaceBytes(460, 466, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nontaxableEarnings7.
	 * @return the value of nontaxableEarnings7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNontaxableEarnings7
     */
    public Double getNontaxableEarnings7()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(466, 472)));
    }
    	
    /**
     * Set the value of nontaxableEarnings7.
	 * @param value the new value of nontaxableEarnings7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNontaxableEarnings7
     */
    public void setNontaxableEarnings7(Double value)
        throws CopyObjectException
    {
        validateDouble("nontaxableEarnings7", 6, 2, value);
        replaceBytes(466, 472, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of taxableInd.
	 * @return the value of taxableInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxableInd
     */
    public String getTaxableInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(472, 473)).trim();
    }
    	
    /**
     * Set the value of taxableInd.
	 * @param value the new value of taxableInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxableInd
     */
    public void setTaxableInd(String value)
        throws CopyObjectException
    {
        validateString("taxableInd", 1, value);
        replaceBytes(472, 473, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of corpName.
	 * @return the value of corpName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorpName
     */
    public String getCorpName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(473, 553)).trim();
    }
    	
    /**
     * Set the value of corpName.
	 * @param value the new value of corpName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorpName
     */
    public void setCorpName(String value)
        throws CopyObjectException
    {
        validateString("corpName", 80, value);
        replaceBytes(473, 553, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of payCode.
	 * @return the value of payCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayCode
     */
    public String getPayCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(553, 554)).trim();
    }
    	
    /**
     * Set the value of payCode.
	 * @param value the new value of payCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayCode
     */
    public void setPayCode(String value)
        throws CopyObjectException
    {
        validateString("payCode", 1, value);
        replaceBytes(553, 554, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(554, 614)).trim();
    }
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value)
        throws CopyObjectException
    {
        validateString("userArea1", 60, value);
        replaceBytes(554, 614, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(614, 674)).trim();
    }
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value)
        throws CopyObjectException
    {
        validateString("userArea2", 60, value);
        replaceBytes(614, 674, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of ssnVerifyInd.
	 * @return the value of ssnVerifyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSsnVerifyInd
     */
    public String getSsnVerifyInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(674, 675)).trim();
    }
    	
    /**
     * Set the value of ssnVerifyInd.
	 * @param value the new value of ssnVerifyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSsnVerifyInd
     */
    public void setSsnVerifyInd(String value)
        throws CopyObjectException
    {
        validateString("ssnVerifyInd", 1, value);
        replaceBytes(674, 675, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(675, 701)).trim();
    }
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("timeStamp", 26, value);
        replaceBytes(675, 701, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of accountType.
	 * @return the value of accountType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAccountType
     */
    public String getAccountType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(701, 702)).trim();
    }
    	
    /**
     * Set the value of accountType.
	 * @param value the new value of accountType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAccountType
     */
    public void setAccountType(String value)
        throws CopyObjectException
    {
        validateString("accountType", 1, value);
        replaceBytes(701, 702, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of assgPriorityNumber.
	 * @return the value of assgPriorityNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssgPriorityNumber
     */
    public Long getAssgPriorityNumber()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(702, 704)));
    }
    	
    /**
     * Set the value of assgPriorityNumber.
	 * @param value the new value of assgPriorityNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAssgPriorityNumber
     */
    public void setAssgPriorityNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("assgPriorityNumber", 2, 0, value);
        replaceBytes(702, 704, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of assgHoldIndicator.
	 * @return the value of assgHoldIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssgHoldIndicator
     */
    public String getAssgHoldIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(704, 705)).trim();
    }
    	
    /**
     * Set the value of assgHoldIndicator.
	 * @param value the new value of assgHoldIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAssgHoldIndicator
     */
    public void setAssgHoldIndicator(String value)
        throws CopyObjectException
    {
        validateString("assgHoldIndicator", 1, value);
        replaceBytes(704, 705, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of assgPaymentFrequency.
	 * @return the value of assgPaymentFrequency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssgPaymentFrequency
     */
    public String getAssgPaymentFrequency()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(705, 706)).trim();
    }
    	
    /**
     * Set the value of assgPaymentFrequency.
	 * @param value the new value of assgPaymentFrequency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAssgPaymentFrequency
     */
    public void setAssgPaymentFrequency(String value)
        throws CopyObjectException
    {
        validateString("assgPaymentFrequency", 1, value);
        replaceBytes(705, 706, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of assgBalance.
	 * @return the value of assgBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssgBalance
     */
    public Double getAssgBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(706, 712)));
    }
    	
    /**
     * Set the value of assgBalance.
	 * @param value the new value of assgBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAssgBalance
     */
    public void setAssgBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("assgBalance", 6, 2, value);
        replaceBytes(706, 712, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of assgMinAmountOverride.
	 * @return the value of assgMinAmountOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssgMinAmountOverride
     */
    public Double getAssgMinAmountOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(712, 718)));
    }
    	
    /**
     * Set the value of assgMinAmountOverride.
	 * @param value the new value of assgMinAmountOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAssgMinAmountOverride
     */
    public void setAssgMinAmountOverride(Double value)
        throws CopyObjectException
    {
        validateDouble("assgMinAmountOverride", 6, 2, value);
        replaceBytes(712, 718, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of assgNextPaymentDate.
	 * @return the value of assgNextPaymentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAssgNextPaymentDate
     */
    public Date getAssgNextPaymentDate()
    {
        return getDate(718, 726);
    }
    	
    /**
     * Set the value of assgNextPaymentDate.
	 * @param value the new value of assgNextPaymentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAssgNextPaymentDate
     */
    public void setAssgNextPaymentDate(Date value)
        throws CopyObjectException
    {
        setDate("assgNextPaymentDate", 718, 726, value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("payeeStatus", getPayeeStatus(), e);

		// If there were any invalid allowable values throw exception.
		if (e.hasMessages())
			throw e;
    }

    /**
	 * Returns a list of detail objects.  Each object in the list represents one field 
	 * in the copybook.
	 * @param prefix A string to prefix field names with.
	 * @return a list of detail objects.
	 */
    public List<HistoryDetailItem> toDetailList(String prefix)
    {
	    List<HistoryDetailItem> detailList = new ArrayList<HistoryDetailItem>();
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "SegmentId", detailList);
        addDetail(prefix, "TaxNumber", detailList);
        addDetail(prefix, "TaxSuffix", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "LastStatusChangeDate", detailList);
        addDetail(prefix, "PayeeStatus", detailList);
        addDetail(prefix, "PayeePaymentMethod", detailList);
        addDetail(prefix, "PayeeTransitRouting", detailList);
        addDetail(prefix, "PayeeAccountNumber", detailList);
        addDetail(prefix, "LastName", detailList);
        addDetail(prefix, "FirstName", detailList);
        addDetail(prefix, "NamePrefix", detailList);
        addDetail(prefix, "NameSuffix", detailList);
        addDetail(prefix, "AddressLine1", detailList);
        addDetail(prefix, "AddressLine2", detailList);
        addDetail(prefix, "AddressLine3", detailList);
        addDetail(prefix, "AddressLine4", detailList);
        addDetail(prefix, "AddressLine5", detailList);
        addDetail(prefix, "ZipPrefix", detailList);
        addDetail(prefix, "ZipSuffix", detailList);
        addDetail(prefix, "CountryCode", detailList);
        addDetail(prefix, "PayeeDefinitionCode", detailList);
        addDetail(prefix, "FirstYrRenewCode", detailList);
        addDetail(prefix, "PayeeAmount", detailList);
        addDetail(prefix, "TaxableEarnings1", detailList);
        addDetail(prefix, "NontaxableEarnings1", detailList);
        addDetail(prefix, "TaxableEarnings2", detailList);
        addDetail(prefix, "NontaxableEarnings2", detailList);
        addDetail(prefix, "TaxableEarnings3", detailList);
        addDetail(prefix, "NontaxableEarnings3", detailList);
        addDetail(prefix, "TaxableEarnings4", detailList);
        addDetail(prefix, "NontaxableEarnings4", detailList);
        addDetail(prefix, "TaxableEarnings5", detailList);
        addDetail(prefix, "NontaxableEarnings5", detailList);
        addDetail(prefix, "TaxableEarnings6", detailList);
        addDetail(prefix, "NontaxableEarnings6", detailList);
        addDetail(prefix, "TaxableEarnings7", detailList);
        addDetail(prefix, "NontaxableEarnings7", detailList);
        addDetail(prefix, "TaxableInd", detailList);
        addDetail(prefix, "CorpName", detailList);
        addDetail(prefix, "PayCode", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "SsnVerifyInd", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "AccountType", detailList);
        addDetail(prefix, "AssgPriorityNumber", detailList);
        addDetail(prefix, "AssgHoldIndicator", detailList);
        addDetail(prefix, "AssgPaymentFrequency", detailList);
        addDetail(prefix, "AssgBalance", detailList);
        addDetail(prefix, "AssgMinAmountOverride", detailList);
        addDetail(prefix, "AssgNextPaymentDate", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AgentId", getAgentId());
        builder.append("SegmentId", getSegmentId());
        builder.append("TaxNumber", getTaxNumber());
        builder.append("TaxSuffix", getTaxSuffix());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("LastStatusChangeDate", getLastStatusChangeDate());
        builder.append("PayeeStatus", getPayeeStatus());
        builder.append("PayeePaymentMethod", getPayeePaymentMethod());
        builder.append("PayeeTransitRouting", getPayeeTransitRouting());
        builder.append("PayeeAccountNumber", getPayeeAccountNumber());
        builder.append("LastName", getLastName());
        builder.append("FirstName", getFirstName());
        builder.append("NamePrefix", getNamePrefix());
        builder.append("NameSuffix", getNameSuffix());
        builder.append("AddressLine1", getAddressLine1());
        builder.append("AddressLine2", getAddressLine2());
        builder.append("AddressLine3", getAddressLine3());
        builder.append("AddressLine4", getAddressLine4());
        builder.append("AddressLine5", getAddressLine5());
        builder.append("CityCode", getCityCode());
        builder.append("StateCode", getStateCode());
        builder.append("ZipPrefix", getZipPrefix());
        builder.append("ZipSuffix", getZipSuffix());
        builder.append("CountryCode", getCountryCode());
        builder.append("PayeeDefinitionCode", getPayeeDefinitionCode());
        builder.append("FirstYrRenewCode", getFirstYrRenewCode());
        builder.append("PayeeAmount", getPayeeAmount());
        builder.append("PayeePercent", getPayeePercent());
        builder.append("TaxableEarnings1", getTaxableEarnings1());
        builder.append("NontaxableEarnings1", getNontaxableEarnings1());
        builder.append("TaxableEarnings2", getTaxableEarnings2());
        builder.append("NontaxableEarnings2", getNontaxableEarnings2());
        builder.append("TaxableEarnings3", getTaxableEarnings3());
        builder.append("NontaxableEarnings3", getNontaxableEarnings3());
        builder.append("TaxableEarnings4", getTaxableEarnings4());
        builder.append("NontaxableEarnings4", getNontaxableEarnings4());
        builder.append("TaxableEarnings5", getTaxableEarnings5());
        builder.append("NontaxableEarnings5", getNontaxableEarnings5());
        builder.append("TaxableEarnings6", getTaxableEarnings6());
        builder.append("NontaxableEarnings6", getNontaxableEarnings6());
        builder.append("TaxableEarnings7", getTaxableEarnings7());
        builder.append("NontaxableEarnings7", getNontaxableEarnings7());
        builder.append("TaxableInd", getTaxableInd());
        builder.append("CorpName", getCorpName());
        builder.append("PayCode", getPayCode());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("SsnVerifyInd", getSsnVerifyInd());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("AccountType", getAccountType());
        builder.append("AssgPriorityNumber", getAssgPriorityNumber());
        builder.append("AssgHoldIndicator", getAssgHoldIndicator());
        builder.append("AssgPaymentFrequency", getAssgPaymentFrequency());
        builder.append("AssgBalance", getAssgBalance());
        builder.append("AssgMinAmountOverride", getAssgMinAmountOverride());
        builder.append("AssgNextPaymentDate", getAssgNextPaymentDate());
        return builder.toString();
	}
}
