package com.csc.fsg.life.pplus.policy.copyobject;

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

import com.csc.fsg.life.pplus.policy.bo.PolicyHistoryPolhistIndexLine;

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
 *  Copy Object class that represents copybook CXGDOAH1.
 */
public class PolicyHistoryPolhistIndexLineCopyObject
    extends CopyObject 
    implements PolicyHistoryPolhistIndexLine 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyHistoryPolhistIndexLineCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyHistoryPolhistIndexLineCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[131];
        try {
            setCompanyCode("");
            setPolicyNumber("");
            setProcessDate(null);
            setEffectiveDate(null);
            setTrxCode("");
            setReversalCode("");
            setCoverageSequenceNo("");
            setTrxAmount(new Double(0.0));
            setPolicyFileCode(new Long(0));
            setReversalFileCode(new Long(0));
            setAdmnPostNumber("");
            setBasisAmount(new Double(0.0));
            setPlanCode("");
            setTen35Ind("");
            setFundNumber("");
            setNumberOfLives(new Long(0));
            setIssueState("");
            setContraPremiumInd("");
            setInsuredLastName("");
            setCommRateVarCdA("");
            setCommRateVarCdB("");
            setCommRateVarCdC("");
            setPremiumCategory("");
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
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PolicyHistoryPolhistIndexLineCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyHistoryPolhistIndexLineCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 131)
            throw new CopyObjectException("Invalid length for PolicyHistoryPolhistIndexLine copybook, length must be less than 131 but length is " + copybookData.length);
               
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
		return "CXGDOAH1";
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
    public boolean isPolicyHistoryPolhistIndexLinePopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPolicyNumber().trim().length() != 0)
            return true;
        if (getProcessDate() != null)
            return true;
        if (getEffectiveDate() != null)
            return true;
        if (getTrxCode().trim().length() != 0)
            return true;
        if (getReversalCode().trim().length() != 0)
            return true;
        if (getCoverageSequenceNo().trim().length() != 0)
            return true;
        if (getTrxAmount().doubleValue() != 0.0)
            return true;
        if (getPolicyFileCode().longValue() != 0)
            return true;
        if (getReversalFileCode().longValue() != 0)
            return true;
        if (getAdmnPostNumber().trim().length() != 0)
            return true;
        if (getBasisAmount().doubleValue() != 0.0)
            return true;
        if (getPlanCode().trim().length() != 0)
            return true;
        if (getTen35Ind().trim().length() != 0)
            return true;
        if (getFundNumber().trim().length() != 0)
            return true;
        if (getNumberOfLives().longValue() != 0)
            return true;
        if (getIssueState().trim().length() != 0)
            return true;
        if (getContraPremiumInd().trim().length() != 0)
            return true;
        if (getInsuredLastName().trim().length() != 0)
            return true;
        if (getCommRateVarCdA().trim().length() != 0)
            return true;
        if (getCommRateVarCdB().trim().length() != 0)
            return true;
        if (getCommRateVarCdC().trim().length() != 0)
            return true;
        if (getPremiumCategory().trim().length() != 0)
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
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3, 18)).trim();
    }
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("policyNumber", 15, value);
        replaceBytes(3, 18, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(18, 26);
    }
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value)
        throws CopyObjectException
    {
        setDate("processDate", 18, 26, value);
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(26, 34);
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
        setDate("effectiveDate", 26, 34, value);
    }
    
    /**
     * Get the value of trxCode.
	 * @return the value of trxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxCode
     */
    public String getTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(34, 38)).trim();
    }
    	
    /**
     * Set the value of trxCode.
	 * @param value the new value of trxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxCode
     */
    public void setTrxCode(String value)
        throws CopyObjectException
    {
        validateString("trxCode", 4, value);
        replaceBytes(34, 38, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of reversalCode.
	 * @return the value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalCode
     */
    public String getReversalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(38, 39)).trim();
    }
    	
    /**
     * Set the value of reversalCode.
	 * @param value the new value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversalCode
     */
    public void setReversalCode(String value)
        throws CopyObjectException
    {
        validateString("reversalCode", 1, value);
        replaceBytes(38, 39, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of coverageSequenceNo.
	 * @return the value of coverageSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageSequenceNo
     */
    public String getCoverageSequenceNo()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(39, 41)).trim();
    }
    	
    /**
     * Set the value of coverageSequenceNo.
	 * @param value the new value of coverageSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageSequenceNo
     */
    public void setCoverageSequenceNo(String value)
        throws CopyObjectException
    {
        validateString("coverageSequenceNo", 2, value);
        replaceBytes(39, 41, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of trxAmount.
	 * @return the value of trxAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxAmount
     */
    public Double getTrxAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(41, 47)));
    }
    	
    /**
     * Set the value of trxAmount.
	 * @param value the new value of trxAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxAmount
     */
    public void setTrxAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("trxAmount", 6, 2, value);
        replaceBytes(41, 47, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of policyFileCode.
	 * @return the value of policyFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyFileCode
     */
    public Long getPolicyFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(47, 50)));
    }
    	
    /**
     * Set the value of policyFileCode.
	 * @param value the new value of policyFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyFileCode
     */
    public void setPolicyFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("policyFileCode", 3, 0, value);
        replaceBytes(47, 50, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of reversalFileCode.
	 * @return the value of reversalFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalFileCode
     */
    public Long getReversalFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(50, 53)));
    }
    	
    /**
     * Set the value of reversalFileCode.
	 * @param value the new value of reversalFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversalFileCode
     */
    public void setReversalFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("reversalFileCode", 3, 0, value);
        replaceBytes(50, 53, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of admnPostNumber.
	 * @return the value of admnPostNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdmnPostNumber
     */
    public String getAdmnPostNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(53, 65)).trim();
    }
    	
    /**
     * Set the value of admnPostNumber.
	 * @param value the new value of admnPostNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdmnPostNumber
     */
    public void setAdmnPostNumber(String value)
        throws CopyObjectException
    {
        validateString("admnPostNumber", 12, value);
        replaceBytes(53, 65, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of basisAmount.
	 * @return the value of basisAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBasisAmount
     */
    public Double getBasisAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(65, 71)));
    }
    	
    /**
     * Set the value of basisAmount.
	 * @param value the new value of basisAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBasisAmount
     */
    public void setBasisAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("basisAmount", 6, 2, value);
        replaceBytes(65, 71, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of planCode.
	 * @return the value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanCode
     */
    public String getPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(71, 77)).trim();
    }
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value)
        throws CopyObjectException
    {
        validateString("planCode", 6, value);
        replaceBytes(71, 77, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of ten35Ind.
	 * @return the value of ten35Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTen35Ind
     */
    public String getTen35Ind()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(77, 78)).trim();
    }
    	
    /**
     * Set the value of ten35Ind.
	 * @param value the new value of ten35Ind.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTen35Ind
     */
    public void setTen35Ind(String value)
        throws CopyObjectException
    {
        validateString("ten35Ind", 1, value);
        replaceBytes(77, 78, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of fundNumber.
	 * @return the value of fundNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFundNumber
     */
    public String getFundNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(78, 81)).trim();
    }
    	
    /**
     * Set the value of fundNumber.
	 * @param value the new value of fundNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFundNumber
     */
    public void setFundNumber(String value)
        throws CopyObjectException
    {
        validateString("fundNumber", 3, value);
        replaceBytes(78, 81, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of numberOfLives.
	 * @return the value of numberOfLives.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfLives
     */
    public Long getNumberOfLives()
    {
        return new Long(convertFromHost(Converter.SPACKED, 4, 0, getBytes(81, 85)));
    }
    	
    /**
     * Set the value of numberOfLives.
	 * @param value the new value of numberOfLives.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfLives
     */
    public void setNumberOfLives(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfLives", 4, 0, value);
        replaceBytes(81, 85, convertToHost(Converter.SPACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of issueState.
	 * @return the value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueState
     */
    public String getIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(85, 88)).trim();
    }
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueState
     */
    public void setIssueState(String value)
        throws CopyObjectException
    {
        validateString("issueState", 3, value);
        replaceBytes(85, 88, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of contraPremiumInd.
	 * @return the value of contraPremiumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContraPremiumInd
     */
    public String getContraPremiumInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(88, 89)).trim();
    }
    	
    /**
     * Set the value of contraPremiumInd.
	 * @param value the new value of contraPremiumInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContraPremiumInd
     */
    public void setContraPremiumInd(String value)
        throws CopyObjectException
    {
        validateString("contraPremiumInd", 1, value);
        replaceBytes(88, 89, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of insuredLastName.
	 * @return the value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredLastName
     */
    public String getInsuredLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(89, 124)).trim();
    }
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value)
        throws CopyObjectException
    {
        validateString("insuredLastName", 35, value);
        replaceBytes(89, 124, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of commRateVarCdA.
	 * @return the value of commRateVarCdA.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRateVarCdA
     */
    public String getCommRateVarCdA()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(124, 126)).trim();
    }
    	
    /**
     * Set the value of commRateVarCdA.
	 * @param value the new value of commRateVarCdA.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommRateVarCdA
     */
    public void setCommRateVarCdA(String value)
        throws CopyObjectException
    {
        validateString("commRateVarCdA", 2, value);
        replaceBytes(124, 126, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRateVarCdB.
	 * @return the value of commRateVarCdB.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRateVarCdB
     */
    public String getCommRateVarCdB()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(126, 128)).trim();
    }
    	
    /**
     * Set the value of commRateVarCdB.
	 * @param value the new value of commRateVarCdB.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommRateVarCdB
     */
    public void setCommRateVarCdB(String value)
        throws CopyObjectException
    {
        validateString("commRateVarCdB", 2, value);
        replaceBytes(126, 128, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commRateVarCdC.
	 * @return the value of commRateVarCdC.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommRateVarCdC
     */
    public String getCommRateVarCdC()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(128, 130)).trim();
    }
    	
    /**
     * Set the value of commRateVarCdC.
	 * @param value the new value of commRateVarCdC.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommRateVarCdC
     */
    public void setCommRateVarCdC(String value)
        throws CopyObjectException
    {
        validateString("commRateVarCdC", 2, value);
        replaceBytes(128, 130, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of premiumCategory.
	 * @return the value of premiumCategory.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumCategory
     */
    public String getPremiumCategory()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(130, 131)).trim();
    }
    	
    /**
     * Set the value of premiumCategory.
	 * @param value the new value of premiumCategory.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumCategory
     */
    public void setPremiumCategory(String value)
        throws CopyObjectException
    {
        validateString("premiumCategory", 1, value);
        replaceBytes(130, 131, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();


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
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "TrxCode", detailList);
        addDetail(prefix, "ReversalCode", detailList);
        addDetail(prefix, "CoverageSequenceNo", detailList);
        addDetail(prefix, "TrxAmount", detailList);
        addDetail(prefix, "PolicyFileCode", detailList);
        addDetail(prefix, "ReversalFileCode", detailList);
        addDetail(prefix, "AdmnPostNumber", detailList);
        addDetail(prefix, "BasisAmount", detailList);
        addDetail(prefix, "PlanCode", detailList);
        addDetail(prefix, "Ten35Ind", detailList);
        addDetail(prefix, "FundNumber", detailList);
        addDetail(prefix, "NumberOfLives", detailList);
        addDetail(prefix, "IssueState", detailList);
        addDetail(prefix, "ContraPremiumInd", detailList);
        addDetail(prefix, "InsuredLastName", detailList);
        addDetail(prefix, "CommRateVarCdA", detailList);
        addDetail(prefix, "CommRateVarCdB", detailList);
        addDetail(prefix, "CommRateVarCdC", detailList);
        addDetail(prefix, "PremiumCategory", detailList);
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
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("ProcessDate", getProcessDate());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("TrxCode", getTrxCode());
        builder.append("ReversalCode", getReversalCode());
        builder.append("CoverageSequenceNo", getCoverageSequenceNo());
        builder.append("TrxAmount", getTrxAmount());
        builder.append("PolicyFileCode", getPolicyFileCode());
        builder.append("ReversalFileCode", getReversalFileCode());
        builder.append("AdmnPostNumber", getAdmnPostNumber());
        builder.append("BasisAmount", getBasisAmount());
        builder.append("PlanCode", getPlanCode());
        builder.append("Ten35Ind", getTen35Ind());
        builder.append("FundNumber", getFundNumber());
        builder.append("NumberOfLives", getNumberOfLives());
        builder.append("IssueState", getIssueState());
        builder.append("ContraPremiumInd", getContraPremiumInd());
        builder.append("InsuredLastName", getInsuredLastName());
        builder.append("CommRateVarCdA", getCommRateVarCdA());
        builder.append("CommRateVarCdB", getCommRateVarCdB());
        builder.append("CommRateVarCdC", getCommRateVarCdC());
        builder.append("PremiumCategory", getPremiumCategory());
        return builder.toString();
	}
}
