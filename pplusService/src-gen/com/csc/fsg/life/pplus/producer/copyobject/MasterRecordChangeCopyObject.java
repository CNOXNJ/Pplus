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

import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;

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
 *  Copy Object class that represents copybook CXGDOAP1.
 */
public class MasterRecordChangeCopyObject
    extends CopyObject 
    implements MasterRecordChange 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default MasterRecordChangeCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MasterRecordChangeCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[398];
        try {
            setMasterAgentId("");
            setMasterCompanyCode("");
            setTaxNumber("");
            setTaxSuffix("");
            setLastName("");
            setFirstName("");
            setNamePrefix("");
            setNameSuffix("");
            setMiddleName("");
            setSexCode("");
            setBirthDate(null);
            setCorporateName("");
            setUserArea1("");
            setCorptaxnum("");
            setCorpTaxSuf("");
            setTermAlert("");
            setAgentAprCount(new Long(0));
            setLastChgOperator("");
            setLastChangeDate(null);
            setOverCtrNumber("");
            setTimeStamp("");
            setNationalProdNo("");
            setCompanyCode("");
            setPayNameCode("");
            setNationalProducerNumber("");
            setEntityId("");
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
            setSexCode(getDefaultString("sexCode", MasterRecordChange.class));
            setPayNameCode(getDefaultString("payNameCode", MasterRecordChange.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a MasterRecordChangeCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MasterRecordChangeCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 398)
            throw new CopyObjectException("Invalid length for MasterRecordChange copybook, length must be less than 398 but length is " + copybookData.length);
               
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
		return "CXGDOAP1";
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
     * Get the value of masterAgentId.
	 * @return the value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterAgentId
     */
    public String getMasterAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
    }
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value)
        throws CopyObjectException
    {
        validateString("masterAgentId", 10, value);
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of masterCompanyCode.
	 * @return the value of masterCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMasterCompanyCode
     */
    public String getMasterCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of masterCompanyCode.
	 * @param value the new value of masterCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMasterCompanyCode
     */
    public void setMasterCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("masterCompanyCode", 3, value);
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of taxNumber.
	 * @return the value of taxNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxNumber
     */
    public String getTaxNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(13, 28)).trim();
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
        replaceBytes(13, 28, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of taxSuffix.
	 * @return the value of taxSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxSuffix
     */
    public String getTaxSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(28, 29)).trim();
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
        replaceBytes(28, 29, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lastName.
	 * @return the value of lastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastName
     */
    public String getLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(29, 64)).trim();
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
        replaceBytes(29, 64, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of firstName.
	 * @return the value of firstName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFirstName
     */
    public String getFirstName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(64, 89)).trim();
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
        replaceBytes(64, 89, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of namePrefix.
	 * @return the value of namePrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNamePrefix
     */
    public String getNamePrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(89, 99)).trim();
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
        replaceBytes(89, 99, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of nameSuffix.
	 * @return the value of nameSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameSuffix
     */
    public String getNameSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(99, 109)).trim();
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
        replaceBytes(99, 109, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of middleName.
	 * @return the value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiddleName
     */
    public String getMiddleName()
    {
        return convertFromHost(Converter.ALPHANUM, 25, 0, getBytes(109, 134)).trim();
    }
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value)
        throws CopyObjectException
    {
        validateString("middleName", 25, value);
        replaceBytes(109, 134, convertToHost(Converter.ALPHANUM, 25, 0, value));
    }
    
    /**
     * Get the value of sexCode.
	 * @return the value of sexCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSexCode
     */
    public String getSexCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(134, 135)).trim();
    }
    	
    /**
     * Set the value of sexCode.
	 * @param value the new value of sexCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSexCode
     */
    public void setSexCode(String value)
        throws CopyObjectException
    {
        validateString("sexCode", 1, value);
        replaceBytes(134, 135, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of birthDate.
	 * @return the value of birthDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBirthDate
     */
    public Date getBirthDate()
    {
        return getDate(135, 143);
    }
    	
    /**
     * Set the value of birthDate.
	 * @param value the new value of birthDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBirthDate
     */
    public void setBirthDate(Date value)
        throws CopyObjectException
    {
        setDate("birthDate", 135, 143, value);
    }
    
    /**
     * Get the value of corporateName.
	 * @return the value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorporateName
     */
    public String getCorporateName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(143, 223)).trim();
    }
    	
    /**
     * Set the value of corporateName.
	 * @param value the new value of corporateName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorporateName
     */
    public void setCorporateName(String value)
        throws CopyObjectException
    {
        validateString("corporateName", 80, value);
        replaceBytes(143, 223, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(223, 283)).trim();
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
        replaceBytes(223, 283, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of corptaxnum.
	 * @return the value of corptaxnum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorptaxnum
     */
    public String getCorptaxnum()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(283, 298)).trim();
    }
    	
    /**
     * Set the value of corptaxnum.
	 * @param value the new value of corptaxnum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorptaxnum
     */
    public void setCorptaxnum(String value)
        throws CopyObjectException
    {
        validateString("corptaxnum", 15, value);
        replaceBytes(283, 298, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of corpTaxSuf.
	 * @return the value of corpTaxSuf.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCorpTaxSuf
     */
    public String getCorpTaxSuf()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(298, 299)).trim();
    }
    	
    /**
     * Set the value of corpTaxSuf.
	 * @param value the new value of corpTaxSuf.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCorpTaxSuf
     */
    public void setCorpTaxSuf(String value)
        throws CopyObjectException
    {
        validateString("corpTaxSuf", 1, value);
        replaceBytes(298, 299, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of termAlert.
	 * @return the value of termAlert.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermAlert
     */
    public String getTermAlert()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(299, 300)).trim();
    }
    	
    /**
     * Set the value of termAlert.
	 * @param value the new value of termAlert.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermAlert
     */
    public void setTermAlert(String value)
        throws CopyObjectException
    {
        validateString("termAlert", 1, value);
        replaceBytes(299, 300, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentAprCount.
	 * @return the value of agentAprCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAprCount
     */
    public Long getAgentAprCount()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(300, 302)));
    }
    	
    /**
     * Set the value of agentAprCount.
	 * @param value the new value of agentAprCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAprCount
     */
    public void setAgentAprCount(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("agentAprCount", 2, 0, value);
        replaceBytes(300, 302, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of lastChgOperator.
	 * @return the value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChgOperator
     */
    public String getLastChgOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(302, 310)).trim();
    }
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChgOperator", 8, value);
        replaceBytes(302, 310, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(310, 318);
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
        setDate("lastChangeDate", 310, 318, value);
    }
    
    /**
     * Get the value of overCtrNumber.
	 * @return the value of overCtrNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverCtrNumber
     */
    public String getOverCtrNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(318, 328)).trim();
    }
    	
    /**
     * Set the value of overCtrNumber.
	 * @param value the new value of overCtrNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverCtrNumber
     */
    public void setOverCtrNumber(String value)
        throws CopyObjectException
    {
        validateString("overCtrNumber", 10, value);
        replaceBytes(318, 328, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(328, 354)).trim();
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
        replaceBytes(328, 354, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of nationalProdNo.
	 * @return the value of nationalProdNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNationalProdNo
     */
    public String getNationalProdNo()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(354, 364)).trim();
    }
    	
    /**
     * Set the value of nationalProdNo.
	 * @param value the new value of nationalProdNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNationalProdNo
     */
    public void setNationalProdNo(String value)
        throws CopyObjectException
    {
        validateString("nationalProdNo", 10, value);
        replaceBytes(354, 364, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(364, 367)).trim();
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
        replaceBytes(364, 367, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of payNameCode.
	 * @return the value of payNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPayNameCode
     */
    public String getPayNameCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(367, 368)).trim();
    }
    	
    /**
     * Set the value of payNameCode.
	 * @param value the new value of payNameCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPayNameCode
     */
    public void setPayNameCode(String value)
        throws CopyObjectException
    {
        validateString("payNameCode", 1, value);
        replaceBytes(367, 368, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nationalProducerNumber.
	 * @return the value of nationalProducerNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNationalProducerNumber
     */
    public String getNationalProducerNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(368, 383)).trim();
    }
    	
    /**
     * Set the value of nationalProducerNumber.
	 * @param value the new value of nationalProducerNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNationalProducerNumber
     */
    public void setNationalProducerNumber(String value)
        throws CopyObjectException
    {
        validateString("nationalProducerNumber", 15, value);
        replaceBytes(368, 383, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of entityId.
	 * @return the value of entityId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEntityId
     */
    public String getEntityId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(383, 398)).trim();
    }
    	
    /**
     * Set the value of entityId.
	 * @param value the new value of entityId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEntityId
     */
    public void setEntityId(String value)
        throws CopyObjectException
    {
        validateString("entityId", 15, value);
        replaceBytes(383, 398, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("sexCode", getSexCode(), e);
		validateField("payNameCode", getPayNameCode(), e);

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
        addDetail(prefix, "MasterAgentId", detailList);
        addDetail(prefix, "MasterCompanyCode", detailList);
        addDetail(prefix, "TaxNumber", detailList);
        addDetail(prefix, "TaxSuffix", detailList);
        addDetail(prefix, "LastName", detailList);
        addDetail(prefix, "FirstName", detailList);
        addDetail(prefix, "NamePrefix", detailList);
        addDetail(prefix, "NameSuffix", detailList);
        addDetail(prefix, "MiddleName", detailList);
        addDetail(prefix, "SexCode", detailList);
        addDetail(prefix, "BirthDate", detailList);
        addDetail(prefix, "CorporateName", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "Corptaxnum", detailList);
        addDetail(prefix, "CorpTaxSuf", detailList);
        addDetail(prefix, "TermAlert", detailList);
        addDetail(prefix, "AgentAprCount", detailList);
        addDetail(prefix, "LastChgOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "OverCtrNumber", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "NationalProdNo", detailList);
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "PayNameCode", detailList);
        addDetail(prefix, "NationalProducerNumber", detailList);
        addDetail(prefix, "EntityId", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("MasterAgentId", getMasterAgentId());
        builder.append("MasterCompanyCode", getMasterCompanyCode());
        builder.append("TaxNumber", getTaxNumber());
        builder.append("TaxSuffix", getTaxSuffix());
        builder.append("LastName", getLastName());
        builder.append("FirstName", getFirstName());
        builder.append("NamePrefix", getNamePrefix());
        builder.append("NameSuffix", getNameSuffix());
        builder.append("MiddleName", getMiddleName());
        builder.append("SexCode", getSexCode());
        builder.append("BirthDate", getBirthDate());
        builder.append("CorporateName", getCorporateName());
        builder.append("UserArea1", getUserArea1());
        builder.append("Corptaxnum", getCorptaxnum());
        builder.append("CorpTaxSuf", getCorpTaxSuf());
        builder.append("TermAlert", getTermAlert());
        builder.append("AgentAprCount", getAgentAprCount());
        builder.append("LastChgOperator", getLastChgOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("OverCtrNumber", getOverCtrNumber());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("NationalProdNo", getNationalProdNo());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("PayNameCode", getPayNameCode());
        builder.append("NationalProducerNumber", getNationalProducerNumber());
        builder.append("EntityId", getEntityId());
        return builder.toString();
	}
}
