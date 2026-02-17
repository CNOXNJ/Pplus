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

import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrxTransactionInformation;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrxTransactionInformationProducerInfo;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrxTransactionInformationFlatExtraCommissionCode;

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
 *  Copy Object class that represents copybook CIUAOGS1.
 */
public class CoverageAddTrxTransactionInformationCopyObject
    extends CopyObject 
    implements CoverageAddTrxTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support CoverageAddTrxTransactionInformationProducerInfo occurs. */
    private List<CoverageAddTrxTransactionInformationProducerInfo> coverageAddTrxTransactionInformationProducerInfo;
  
    /** List to support CoverageAddTrxTransactionInformationFlatExtraCommissionCode occurs. */
    private List<CoverageAddTrxTransactionInformationFlatExtraCommissionCode> coverageAddTrxTransactionInformationFlatExtraCommissionCode;

    /**
	 * Default CoverageAddTrxTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public CoverageAddTrxTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[725];
        try {
            setInsuredLastName("");
            setPolicyStatus("");
            setCoverageQualifier("");
            setOldCoverageQualifier("");
            setOldCvgType("");
            setOldCvgEffDte(null);
            setOldCvgAppSignDte(null);
            setOldCvgPlanCode("");
            replaceBytes(140, 176, convertToHost(Converter.ALPHANUM, 36, 0, ""));
            setCoverageType("");
            setModalPremium(new Double(0.0));
            setCoverageFace(new Double(0.0));
            setIssueAge(new Long(0));
            setAdvanceIndicator("");
            setSpecialCaseIndicator("");
            setIssueDate(null);
            setCoveragePlanCode("");
            setSpecialClassCode("");
            setPremiumClassCode("");
            setProducerGroupCode("");
            coverageAddTrxTransactionInformationProducerInfo = new FixedSizeArrayList<CoverageAddTrxTransactionInformationProducerInfo>(10);
            CoverageAddTrxTransactionInformationProducerInfoCopyObject coverageAddTrxTransactionInformationProducerInfoCopyObject = new CoverageAddTrxTransactionInformationProducerInfoCopyObject();
            for (int i=0; i<10; i++) {
                int start = 213 + (i * 25);
                int end = start + 25;
                replaceBytes(start, end, coverageAddTrxTransactionInformationProducerInfoCopyObject.toBytes());
            }
            setApplicationSignedDate(null);
            setTotalAdvances(new Double(0.0));
            setTotalRecoupments(new Double(0.0));
            setNonStandardInd("");
            setNonStandardPremium(new Double(0.0));
            setSpecialClassCommissionCode("");
            setSpecialClassPremium(new Double(0.0));
            setRatingFactorCommissionCode("");
            setRatingFactorPremium(new Double(0.0));
            coverageAddTrxTransactionInformationFlatExtraCommissionCode = new FixedSizeArrayList<CoverageAddTrxTransactionInformationFlatExtraCommissionCode>(6);
            CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject coverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject = new CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject();
            for (int i=0; i<6; i++) {
                int start = 504 + (i * 1);
                int end = start + 1;
                replaceBytes(start, end, coverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.toBytes());
            }
            setFlatExtraPremium(new Double(0.0));
            setUnderwritingStatusCode("");
            setAgentConflictOverrideInd("");
            setCommissionOptionCode("");
            setInsuredDob(null);
            setSigningAgent("");
            setPlanId("");
            setCovHoRecvdDate(null);
            setCovIssueState("");
            setCovResidentState("");
            setCovApplnState("");
            setCovDeliveryState("");
            setCovIssueCounty("");
            setUserArea1("");
            setUserArea2("");
            setB4Code("");
            setFyCommFactor(new Double(0.0));
            setRnCommFactor(new Double(0.0));
            setThirdPartyAgent("");
            setThirdPartyProfile("");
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
            //bypass occurs group coverageAddTrxTransactionInformationProducerInfo
            //bypass occurs group coverageAddTrxTransactionInformationFlatExtraCommissionCode
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a CoverageAddTrxTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public CoverageAddTrxTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 725)
            throw new CopyObjectException("Invalid length for CoverageAddTrxTransactionInformation copybook, length must be less than 725 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        coverageAddTrxTransactionInformationProducerInfo = new FixedSizeArrayList<CoverageAddTrxTransactionInformationProducerInfo>(10);
        for (int i=0; i<10; i++) {
            int start = 213 + (i * 25);
            int end = start + 25;
            CoverageAddTrxTransactionInformationProducerInfoCopyObject coverageAddTrxTransactionInformationProducerInfoCopyObject = new CoverageAddTrxTransactionInformationProducerInfoCopyObject(userContext, getBytes(start, end));
            if (coverageAddTrxTransactionInformationProducerInfoCopyObject.isCoverageAddTrxTransactionInformationProducerInfoPopulated())
                coverageAddTrxTransactionInformationProducerInfo.add(coverageAddTrxTransactionInformationProducerInfoCopyObject);
            else
                break;
        }
        coverageAddTrxTransactionInformationFlatExtraCommissionCode = new FixedSizeArrayList<CoverageAddTrxTransactionInformationFlatExtraCommissionCode>(6);
        for (int i=0; i<6; i++) {
            int start = 504 + (i * 1);
            int end = start + 1;
            CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject coverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject = new CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject(userContext, getBytes(start, end));
            if (coverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.isCoverageAddTrxTransactionInformationFlatExtraCommissionCodePopulated())
                coverageAddTrxTransactionInformationFlatExtraCommissionCode.add(coverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject);
            else
                break;
        }
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CIUAOGS1";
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
        for (int i=0; i<coverageAddTrxTransactionInformationProducerInfo.size(); i++) {
            int start = 213 + (i * 25);
            int end = start + 25;
            replaceBytes(start, end, ((CoverageAddTrxTransactionInformationProducerInfoCopyObject)coverageAddTrxTransactionInformationProducerInfo.get(i)).toBytes());
        }
        
        CoverageAddTrxTransactionInformationProducerInfoCopyObject coverageAddTrxTransactionInformationProducerInfoCopyObject = new CoverageAddTrxTransactionInformationProducerInfoCopyObject();
        for (int i=coverageAddTrxTransactionInformationProducerInfo.size(); i<10; i++) {
            int start = 213 + (i * 25);
            int end = start + 25;
            replaceBytes(start, end, coverageAddTrxTransactionInformationProducerInfoCopyObject.toBytes());
        }
        for (int i=0; i<coverageAddTrxTransactionInformationFlatExtraCommissionCode.size(); i++) {
            int start = 504 + (i * 1);
            int end = start + 1;
            replaceBytes(start, end, ((CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject)coverageAddTrxTransactionInformationFlatExtraCommissionCode.get(i)).toBytes());
        }
        
        CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject coverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject = new CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject();
        for (int i=coverageAddTrxTransactionInformationFlatExtraCommissionCode.size(); i<6; i++) {
            int start = 504 + (i * 1);
            int end = start + 1;
            replaceBytes(start, end, coverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of insuredLastName.
	 * @return the value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredLastName
     */
    public String getInsuredLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(0, 35)).trim();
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
        replaceBytes(0, 35, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of policyStatus.
	 * @return the value of policyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyStatus
     */
    public String getPolicyStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(35, 36)).trim();
    }
    	
    /**
     * Set the value of policyStatus.
	 * @param value the new value of policyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyStatus
     */
    public void setPolicyStatus(String value)
        throws CopyObjectException
    {
        validateString("policyStatus", 1, value);
        replaceBytes(35, 36, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of coverageQualifier.
	 * @return the value of coverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageQualifier
     */
    public String getCoverageQualifier()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(36, 76)).trim();
    }
    	
    /**
     * Set the value of coverageQualifier.
	 * @param value the new value of coverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageQualifier
     */
    public void setCoverageQualifier(String value)
        throws CopyObjectException
    {
        validateString("coverageQualifier", 40, value);
        replaceBytes(36, 76, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of cqFormatMethod.
	 * @return the value of cqFormatMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCqFormatMethod
     */
    public String getCqFormatMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(75, 76)).trim();
    }
    	
    /**
     * Set the value of cqFormatMethod.
	 * @param value the new value of cqFormatMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCqFormatMethod
     */
    public void setCqFormatMethod(String value)
        throws CopyObjectException
    {
        validateString("cqFormatMethod", 1, value);
        replaceBytes(75, 76, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of oldCoverageQualifier.
	 * @return the value of oldCoverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCoverageQualifier
     */
    public String getOldCoverageQualifier()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(76, 116)).trim();
    }
    	
    /**
     * Set the value of oldCoverageQualifier.
	 * @param value the new value of oldCoverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCoverageQualifier
     */
    public void setOldCoverageQualifier(String value)
        throws CopyObjectException
    {
        validateString("oldCoverageQualifier", 40, value);
        replaceBytes(76, 116, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of oldCqFormtMethod.
	 * @return the value of oldCqFormtMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCqFormtMethod
     */
    public String getOldCqFormtMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(115, 116)).trim();
    }
    	
    /**
     * Set the value of oldCqFormtMethod.
	 * @param value the new value of oldCqFormtMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCqFormtMethod
     */
    public void setOldCqFormtMethod(String value)
        throws CopyObjectException
    {
        validateString("oldCqFormtMethod", 1, value);
        replaceBytes(115, 116, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of oldCvgType.
	 * @return the value of oldCvgType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCvgType
     */
    public String getOldCvgType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(116, 118)).trim();
    }
    	
    /**
     * Set the value of oldCvgType.
	 * @param value the new value of oldCvgType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCvgType
     */
    public void setOldCvgType(String value)
        throws CopyObjectException
    {
        validateString("oldCvgType", 2, value);
        replaceBytes(116, 118, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of oldCvgEffDte.
	 * @return the value of oldCvgEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCvgEffDte
     */
    public Date getOldCvgEffDte()
    {
        return getDate(118, 126);
    }
    	
    /**
     * Set the value of oldCvgEffDte.
	 * @param value the new value of oldCvgEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCvgEffDte
     */
    public void setOldCvgEffDte(Date value)
        throws CopyObjectException
    {
        setDate("oldCvgEffDte", 118, 126, value);
    }
    
    /**
     * Get the value of oldCvgAppSignDte.
	 * @return the value of oldCvgAppSignDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCvgAppSignDte
     */
    public Date getOldCvgAppSignDte()
    {
        return getDate(126, 134);
    }
    	
    /**
     * Set the value of oldCvgAppSignDte.
	 * @param value the new value of oldCvgAppSignDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCvgAppSignDte
     */
    public void setOldCvgAppSignDte(Date value)
        throws CopyObjectException
    {
        setDate("oldCvgAppSignDte", 126, 134, value);
    }
    
    /**
     * Get the value of oldCvgPlanCode.
	 * @return the value of oldCvgPlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldCvgPlanCode
     */
    public String getOldCvgPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(134, 140)).trim();
    }
    	
    /**
     * Set the value of oldCvgPlanCode.
	 * @param value the new value of oldCvgPlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldCvgPlanCode
     */
    public void setOldCvgPlanCode(String value)
        throws CopyObjectException
    {
        validateString("oldCvgPlanCode", 6, value);
        replaceBytes(134, 140, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of coverageType.
	 * @return the value of coverageType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageType
     */
    public String getCoverageType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(176, 178)).trim();
    }
    	
    /**
     * Set the value of coverageType.
	 * @param value the new value of coverageType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageType
     */
    public void setCoverageType(String value)
        throws CopyObjectException
    {
        validateString("coverageType", 2, value);
        replaceBytes(176, 178, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of modalPremium.
	 * @return the value of modalPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setModalPremium
     */
    public Double getModalPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(178, 184)));
    }
    	
    /**
     * Set the value of modalPremium.
	 * @param value the new value of modalPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getModalPremium
     */
    public void setModalPremium(Double value)
        throws CopyObjectException
    {
        validateDouble("modalPremium", 6, 2, value);
        replaceBytes(178, 184, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of coverageFace.
	 * @return the value of coverageFace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageFace
     */
    public Double getCoverageFace()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(184, 190)));
    }
    	
    /**
     * Set the value of coverageFace.
	 * @param value the new value of coverageFace.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageFace
     */
    public void setCoverageFace(Double value)
        throws CopyObjectException
    {
        validateDouble("coverageFace", 6, 2, value);
        replaceBytes(184, 190, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of issueAge.
	 * @return the value of issueAge.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueAge
     */
    public Long getIssueAge()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(190, 192)));
    }
    	
    /**
     * Set the value of issueAge.
	 * @param value the new value of issueAge.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueAge
     */
    public void setIssueAge(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("issueAge", 2, 0, value);
        replaceBytes(190, 192, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of advanceIndicator.
	 * @return the value of advanceIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceIndicator
     */
    public String getAdvanceIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(192, 193)).trim();
    }
    	
    /**
     * Set the value of advanceIndicator.
	 * @param value the new value of advanceIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceIndicator
     */
    public void setAdvanceIndicator(String value)
        throws CopyObjectException
    {
        validateString("advanceIndicator", 1, value);
        replaceBytes(192, 193, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialCaseIndicator.
	 * @return the value of specialCaseIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialCaseIndicator
     */
    public String getSpecialCaseIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(193, 194)).trim();
    }
    	
    /**
     * Set the value of specialCaseIndicator.
	 * @param value the new value of specialCaseIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpecialCaseIndicator
     */
    public void setSpecialCaseIndicator(String value)
        throws CopyObjectException
    {
        validateString("specialCaseIndicator", 1, value);
        replaceBytes(193, 194, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of issueDate.
	 * @return the value of issueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueDate
     */
    public Date getIssueDate()
    {
        return getDate(194, 202);
    }
    	
    /**
     * Set the value of issueDate.
	 * @param value the new value of issueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueDate
     */
    public void setIssueDate(Date value)
        throws CopyObjectException
    {
        setDate("issueDate", 194, 202, value);
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(202, 208)).trim();
    }
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value)
        throws CopyObjectException
    {
        validateString("coveragePlanCode", 6, value);
        replaceBytes(202, 208, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of specialClassCode.
	 * @return the value of specialClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCode
     */
    public String getSpecialClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(208, 210)).trim();
    }
    	
    /**
     * Set the value of specialClassCode.
	 * @param value the new value of specialClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpecialClassCode
     */
    public void setSpecialClassCode(String value)
        throws CopyObjectException
    {
        validateString("specialClassCode", 2, value);
        replaceBytes(208, 210, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of premiumClassCode.
	 * @return the value of premiumClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumClassCode
     */
    public String getPremiumClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(210, 211)).trim();
    }
    	
    /**
     * Set the value of premiumClassCode.
	 * @param value the new value of premiumClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumClassCode
     */
    public void setPremiumClassCode(String value)
        throws CopyObjectException
    {
        validateString("premiumClassCode", 1, value);
        replaceBytes(210, 211, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of producerGroupCode.
	 * @return the value of producerGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGroupCode
     */
    public String getProducerGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(211, 213)).trim();
    }
    	
    /**
     * Set the value of producerGroupCode.
	 * @param value the new value of producerGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProducerGroupCode
     */
    public void setProducerGroupCode(String value)
        throws CopyObjectException
    {
        validateString("producerGroupCode", 2, value);
        replaceBytes(211, 213, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get List supporting coverageAddTrxTransactionInformationProducerInfo occurs.
	 * @return the list supporting coverageAddTrxTransactionInformationProducerInfo occurs.
	 */
    public List<CoverageAddTrxTransactionInformationProducerInfo> getCoverageAddTrxTransactionInformationProducerInfo() {
        return coverageAddTrxTransactionInformationProducerInfo;
    }
    
    /**
     * Create an new instance of CoverageAddTrxTransactionInformationProducerInfoCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public CoverageAddTrxTransactionInformationProducerInfo createCoverageAddTrxTransactionInformationProducerInfo() 
        throws CopyObjectException
    {
        CoverageAddTrxTransactionInformationProducerInfoCopyObject obj = new CoverageAddTrxTransactionInformationProducerInfoCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of CoverageAddTrxTransactionInformationProducerInfoCopyObject from List supporting coverageAddTrxTransactionInformationProducerInfo occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeCoverageAddTrxTransactionInformationProducerInfo(CoverageAddTrxTransactionInformationProducerInfo value) {
        return coverageAddTrxTransactionInformationProducerInfo.remove(value);
    }
    
    /**
     * Get the value of applicationSignedDate.
	 * @return the value of applicationSignedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplicationSignedDate
     */
    public Date getApplicationSignedDate()
    {
        return getDate(463, 471);
    }
    	
    /**
     * Set the value of applicationSignedDate.
	 * @param value the new value of applicationSignedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getApplicationSignedDate
     */
    public void setApplicationSignedDate(Date value)
        throws CopyObjectException
    {
        setDate("applicationSignedDate", 463, 471, value);
    }
    
    /**
     * Get the value of totalAdvances.
	 * @return the value of totalAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalAdvances
     */
    public Double getTotalAdvances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(471, 477)));
    }
    	
    /**
     * Set the value of totalAdvances.
	 * @param value the new value of totalAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalAdvances
     */
    public void setTotalAdvances(Double value)
        throws CopyObjectException
    {
        validateDouble("totalAdvances", 6, 2, value);
        replaceBytes(471, 477, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of totalRecoupments.
	 * @return the value of totalRecoupments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalRecoupments
     */
    public Double getTotalRecoupments()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(477, 483)));
    }
    	
    /**
     * Set the value of totalRecoupments.
	 * @param value the new value of totalRecoupments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalRecoupments
     */
    public void setTotalRecoupments(Double value)
        throws CopyObjectException
    {
        validateDouble("totalRecoupments", 6, 2, value);
        replaceBytes(477, 483, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nonStandardInd.
	 * @return the value of nonStandardInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonStandardInd
     */
    public String getNonStandardInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(483, 484)).trim();
    }
    	
    /**
     * Set the value of nonStandardInd.
	 * @param value the new value of nonStandardInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNonStandardInd
     */
    public void setNonStandardInd(String value)
        throws CopyObjectException
    {
        validateString("nonStandardInd", 1, value);
        replaceBytes(483, 484, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nonStandardPremium.
	 * @return the value of nonStandardPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonStandardPremium
     */
    public Double getNonStandardPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(484, 490)));
    }
    	
    /**
     * Set the value of nonStandardPremium.
	 * @param value the new value of nonStandardPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNonStandardPremium
     */
    public void setNonStandardPremium(Double value)
        throws CopyObjectException
    {
        validateDouble("nonStandardPremium", 6, 2, value);
        replaceBytes(484, 490, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of specialClassCommissionCode.
	 * @return the value of specialClassCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCommissionCode
     */
    public String getSpecialClassCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(490, 491)).trim();
    }
    	
    /**
     * Set the value of specialClassCommissionCode.
	 * @param value the new value of specialClassCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpecialClassCommissionCode
     */
    public void setSpecialClassCommissionCode(String value)
        throws CopyObjectException
    {
        validateString("specialClassCommissionCode", 1, value);
        replaceBytes(490, 491, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassPremium.
	 * @return the value of specialClassPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassPremium
     */
    public Double getSpecialClassPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(491, 497)));
    }
    	
    /**
     * Set the value of specialClassPremium.
	 * @param value the new value of specialClassPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpecialClassPremium
     */
    public void setSpecialClassPremium(Double value)
        throws CopyObjectException
    {
        validateDouble("specialClassPremium", 6, 2, value);
        replaceBytes(491, 497, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of ratingFactorCommissionCode.
	 * @return the value of ratingFactorCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorCommissionCode
     */
    public String getRatingFactorCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(497, 498)).trim();
    }
    	
    /**
     * Set the value of ratingFactorCommissionCode.
	 * @param value the new value of ratingFactorCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRatingFactorCommissionCode
     */
    public void setRatingFactorCommissionCode(String value)
        throws CopyObjectException
    {
        validateString("ratingFactorCommissionCode", 1, value);
        replaceBytes(497, 498, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ratingFactorPremium.
	 * @return the value of ratingFactorPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorPremium
     */
    public Double getRatingFactorPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(498, 504)));
    }
    	
    /**
     * Set the value of ratingFactorPremium.
	 * @param value the new value of ratingFactorPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRatingFactorPremium
     */
    public void setRatingFactorPremium(Double value)
        throws CopyObjectException
    {
        validateDouble("ratingFactorPremium", 6, 2, value);
        replaceBytes(498, 504, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get List supporting coverageAddTrxTransactionInformationFlatExtraCommissionCode occurs.
	 * @return the list supporting coverageAddTrxTransactionInformationFlatExtraCommissionCode occurs.
	 */
    public List<CoverageAddTrxTransactionInformationFlatExtraCommissionCode> getCoverageAddTrxTransactionInformationFlatExtraCommissionCode() {
        return coverageAddTrxTransactionInformationFlatExtraCommissionCode;
    }
    
    /**
     * Create an new instance of CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public CoverageAddTrxTransactionInformationFlatExtraCommissionCode createCoverageAddTrxTransactionInformationFlatExtraCommissionCode() 
        throws CopyObjectException
    {
        CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject obj = new CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject from List supporting coverageAddTrxTransactionInformationFlatExtraCommissionCode occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeCoverageAddTrxTransactionInformationFlatExtraCommissionCode(CoverageAddTrxTransactionInformationFlatExtraCommissionCode value) {
        return coverageAddTrxTransactionInformationFlatExtraCommissionCode.remove(value);
    }
    
    /**
     * Get the value of flatExtraPremium.
	 * @return the value of flatExtraPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFlatExtraPremium
     */
    public Double getFlatExtraPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(510, 516)));
    }
    	
    /**
     * Set the value of flatExtraPremium.
	 * @param value the new value of flatExtraPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFlatExtraPremium
     */
    public void setFlatExtraPremium(Double value)
        throws CopyObjectException
    {
        validateDouble("flatExtraPremium", 6, 2, value);
        replaceBytes(510, 516, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of underwritingStatusCode.
	 * @return the value of underwritingStatusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUnderwritingStatusCode
     */
    public String getUnderwritingStatusCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(516, 518)).trim();
    }
    	
    /**
     * Set the value of underwritingStatusCode.
	 * @param value the new value of underwritingStatusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUnderwritingStatusCode
     */
    public void setUnderwritingStatusCode(String value)
        throws CopyObjectException
    {
        validateString("underwritingStatusCode", 2, value);
        replaceBytes(516, 518, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of agentConflictOverrideInd.
	 * @return the value of agentConflictOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentConflictOverrideInd
     */
    public String getAgentConflictOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(518, 519)).trim();
    }
    	
    /**
     * Set the value of agentConflictOverrideInd.
	 * @param value the new value of agentConflictOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentConflictOverrideInd
     */
    public void setAgentConflictOverrideInd(String value)
        throws CopyObjectException
    {
        validateString("agentConflictOverrideInd", 1, value);
        replaceBytes(518, 519, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionOptionCode.
	 * @return the value of commissionOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptionCode
     */
    public String getCommissionOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(519, 523)).trim();
    }
    	
    /**
     * Set the value of commissionOptionCode.
	 * @param value the new value of commissionOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionOptionCode
     */
    public void setCommissionOptionCode(String value)
        throws CopyObjectException
    {
        validateString("commissionOptionCode", 4, value);
        replaceBytes(519, 523, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of insuredDob.
	 * @return the value of insuredDob.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDob
     */
    public Date getInsuredDob()
    {
        return getDate(523, 531);
    }
    	
    /**
     * Set the value of insuredDob.
	 * @param value the new value of insuredDob.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredDob
     */
    public void setInsuredDob(Date value)
        throws CopyObjectException
    {
        setDate("insuredDob", 523, 531, value);
    }
    
    /**
     * Get the value of signingAgent.
	 * @return the value of signingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSigningAgent
     */
    public String getSigningAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(531, 541)).trim();
    }
    	
    /**
     * Set the value of signingAgent.
	 * @param value the new value of signingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSigningAgent
     */
    public void setSigningAgent(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("signingAgent", 10, value);
        replaceBytes(531, 541, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of planId.
	 * @return the value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanId
     */
    public String getPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(541, 556)).trim();
    }
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanId
     */
    public void setPlanId(String value)
        throws CopyObjectException
    {
        validateString("planId", 15, value);
        replaceBytes(541, 556, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of covHoRecvdDate.
	 * @return the value of covHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovHoRecvdDate
     */
    public Date getCovHoRecvdDate()
    {
        return getDate(556, 564);
    }
    	
    /**
     * Set the value of covHoRecvdDate.
	 * @param value the new value of covHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovHoRecvdDate
     */
    public void setCovHoRecvdDate(Date value)
        throws CopyObjectException
    {
        setDate("covHoRecvdDate", 556, 564, value);
    }
    
    /**
     * Get the value of covIssueState.
	 * @return the value of covIssueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovIssueState
     */
    public String getCovIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(564, 567)).trim();
    }
    	
    /**
     * Set the value of covIssueState.
	 * @param value the new value of covIssueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovIssueState
     */
    public void setCovIssueState(String value)
        throws CopyObjectException
    {
        validateString("covIssueState", 3, value);
        replaceBytes(564, 567, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covResidentState.
	 * @return the value of covResidentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovResidentState
     */
    public String getCovResidentState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(567, 570)).trim();
    }
    	
    /**
     * Set the value of covResidentState.
	 * @param value the new value of covResidentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovResidentState
     */
    public void setCovResidentState(String value)
        throws CopyObjectException
    {
        validateString("covResidentState", 3, value);
        replaceBytes(567, 570, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covApplnState.
	 * @return the value of covApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovApplnState
     */
    public String getCovApplnState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(570, 573)).trim();
    }
    	
    /**
     * Set the value of covApplnState.
	 * @param value the new value of covApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovApplnState
     */
    public void setCovApplnState(String value)
        throws CopyObjectException
    {
        validateString("covApplnState", 3, value);
        replaceBytes(570, 573, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covDeliveryState.
	 * @return the value of covDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovDeliveryState
     */
    public String getCovDeliveryState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(573, 576)).trim();
    }
    	
    /**
     * Set the value of covDeliveryState.
	 * @param value the new value of covDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovDeliveryState
     */
    public void setCovDeliveryState(String value)
        throws CopyObjectException
    {
        validateString("covDeliveryState", 3, value);
        replaceBytes(573, 576, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covIssueCounty.
	 * @return the value of covIssueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovIssueCounty
     */
    public String getCovIssueCounty()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(576, 582)).trim();
    }
    	
    /**
     * Set the value of covIssueCounty.
	 * @param value the new value of covIssueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCovIssueCounty
     */
    public void setCovIssueCounty(String value)
        throws CopyObjectException
    {
        validateString("covIssueCounty", 6, value);
        replaceBytes(576, 582, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(582, 642)).trim();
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
        replaceBytes(582, 642, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(642, 702)).trim();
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
        replaceBytes(642, 702, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of b4Code.
	 * @return the value of b4Code.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setB4Code
     */
    public String getB4Code()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(702, 706)).trim();
    }
    	
    /**
     * Set the value of b4Code.
	 * @param value the new value of b4Code.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getB4Code
     */
    public void setB4Code(String value)
        throws CopyObjectException
    {
        validateString("b4Code", 4, value);
        replaceBytes(702, 706, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of fyCommFactor.
	 * @return the value of fyCommFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFyCommFactor
     */
    public Double getFyCommFactor()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(706, 709)));
    }
    	
    /**
     * Set the value of fyCommFactor.
	 * @param value the new value of fyCommFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFyCommFactor
     */
    public void setFyCommFactor(Double value)
        throws CopyObjectException
    {
        validateDouble("fyCommFactor", 3, 4, value);
        replaceBytes(706, 709, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of rnCommFactor.
	 * @return the value of rnCommFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRnCommFactor
     */
    public Double getRnCommFactor()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(709, 712)));
    }
    	
    /**
     * Set the value of rnCommFactor.
	 * @param value the new value of rnCommFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRnCommFactor
     */
    public void setRnCommFactor(Double value)
        throws CopyObjectException
    {
        validateDouble("rnCommFactor", 3, 4, value);
        replaceBytes(709, 712, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of thirdPartyAgent.
	 * @return the value of thirdPartyAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setThirdPartyAgent
     */
    public String getThirdPartyAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(712, 722)).trim();
    }
    	
    /**
     * Set the value of thirdPartyAgent.
	 * @param value the new value of thirdPartyAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getThirdPartyAgent
     */
    public void setThirdPartyAgent(String value)
        throws CopyObjectException
    {
        validateString("thirdPartyAgent", 10, value);
        replaceBytes(712, 722, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of thirdPartyProfile.
	 * @return the value of thirdPartyProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setThirdPartyProfile
     */
    public String getThirdPartyProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(722, 725)).trim();
    }
    	
    /**
     * Set the value of thirdPartyProfile.
	 * @param value the new value of thirdPartyProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getThirdPartyProfile
     */
    public void setThirdPartyProfile(String value)
        throws CopyObjectException
    {
        validateString("thirdPartyProfile", 3, value);
        replaceBytes(722, 725, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getCoverageAddTrxTransactionInformationProducerInfo(), e);
        validate(getCoverageAddTrxTransactionInformationFlatExtraCommissionCode(), e);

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
        addDetail(prefix, "InsuredLastName", detailList);
        addDetail(prefix, "PolicyStatus", detailList);
        addDetail(prefix, "CoverageQualifier", detailList);
        addDetail(prefix, "OldCoverageQualifier", detailList);
        addDetail(prefix, "OldCvgType", detailList);
        addDetail(prefix, "OldCvgEffDte", detailList);
        addDetail(prefix, "OldCvgAppSignDte", detailList);
        addDetail(prefix, "OldCvgPlanCode", detailList);
        addDetail(prefix, "CoverageType", detailList);
        addDetail(prefix, "ModalPremium", detailList);
        addDetail(prefix, "CoverageFace", detailList);
        addDetail(prefix, "IssueAge", detailList);
        addDetail(prefix, "AdvanceIndicator", detailList);
        addDetail(prefix, "SpecialCaseIndicator", detailList);
        addDetail(prefix, "IssueDate", detailList);
        addDetail(prefix, "CoveragePlanCode", detailList);
        addDetail(prefix, "SpecialClassCode", detailList);
        addDetail(prefix, "PremiumClassCode", detailList);
        addDetail(prefix, "ProducerGroupCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "CoverageAddTrxTransactionInformationProducerInfo", getCoverageAddTrxTransactionInformationProducerInfo()));
        addDetail(prefix, "ApplicationSignedDate", detailList);
        addDetail(prefix, "TotalAdvances", detailList);
        addDetail(prefix, "TotalRecoupments", detailList);
        addDetail(prefix, "NonStandardInd", detailList);
        addDetail(prefix, "NonStandardPremium", detailList);
        addDetail(prefix, "SpecialClassCommissionCode", detailList);
        addDetail(prefix, "SpecialClassPremium", detailList);
        addDetail(prefix, "RatingFactorCommissionCode", detailList);
        addDetail(prefix, "RatingFactorPremium", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "CoverageAddTrxTransactionInformationFlatExtraCommissionCode", getCoverageAddTrxTransactionInformationFlatExtraCommissionCode()));
        addDetail(prefix, "FlatExtraPremium", detailList);
        addDetail(prefix, "UnderwritingStatusCode", detailList);
        addDetail(prefix, "AgentConflictOverrideInd", detailList);
        addDetail(prefix, "CommissionOptionCode", detailList);
        addDetail(prefix, "InsuredDob", detailList);
        addDetail(prefix, "SigningAgent", detailList);
        addDetail(prefix, "PlanId", detailList);
        addDetail(prefix, "CovHoRecvdDate", detailList);
        addDetail(prefix, "CovIssueState", detailList);
        addDetail(prefix, "CovResidentState", detailList);
        addDetail(prefix, "CovApplnState", detailList);
        addDetail(prefix, "CovDeliveryState", detailList);
        addDetail(prefix, "CovIssueCounty", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "B4Code", detailList);
        addDetail(prefix, "FyCommFactor", detailList);
        addDetail(prefix, "RnCommFactor", detailList);
        addDetail(prefix, "ThirdPartyAgent", detailList);
        addDetail(prefix, "ThirdPartyProfile", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("InsuredLastName", getInsuredLastName());
        builder.append("PolicyStatus", getPolicyStatus());
        builder.append("CoverageQualifier", getCoverageQualifier());
        builder.append("CqFormatMethod", getCqFormatMethod());
        builder.append("OldCoverageQualifier", getOldCoverageQualifier());
        builder.append("OldCqFormtMethod", getOldCqFormtMethod());
        builder.append("OldCvgType", getOldCvgType());
        builder.append("OldCvgEffDte", getOldCvgEffDte());
        builder.append("OldCvgAppSignDte", getOldCvgAppSignDte());
        builder.append("OldCvgPlanCode", getOldCvgPlanCode());
        builder.append("CoverageType", getCoverageType());
        builder.append("ModalPremium", getModalPremium());
        builder.append("CoverageFace", getCoverageFace());
        builder.append("IssueAge", getIssueAge());
        builder.append("AdvanceIndicator", getAdvanceIndicator());
        builder.append("SpecialCaseIndicator", getSpecialCaseIndicator());
        builder.append("IssueDate", getIssueDate());
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("SpecialClassCode", getSpecialClassCode());
        builder.append("PremiumClassCode", getPremiumClassCode());
        builder.append("ProducerGroupCode", getProducerGroupCode());
        builder.append("CoverageAddTrxTransactionInformationProducerInfo", getCoverageAddTrxTransactionInformationProducerInfo());
        builder.append("ApplicationSignedDate", getApplicationSignedDate());
        builder.append("TotalAdvances", getTotalAdvances());
        builder.append("TotalRecoupments", getTotalRecoupments());
        builder.append("NonStandardInd", getNonStandardInd());
        builder.append("NonStandardPremium", getNonStandardPremium());
        builder.append("SpecialClassCommissionCode", getSpecialClassCommissionCode());
        builder.append("SpecialClassPremium", getSpecialClassPremium());
        builder.append("RatingFactorCommissionCode", getRatingFactorCommissionCode());
        builder.append("RatingFactorPremium", getRatingFactorPremium());
        builder.append("CoverageAddTrxTransactionInformationFlatExtraCommissionCode", getCoverageAddTrxTransactionInformationFlatExtraCommissionCode());
        builder.append("FlatExtraPremium", getFlatExtraPremium());
        builder.append("UnderwritingStatusCode", getUnderwritingStatusCode());
        builder.append("AgentConflictOverrideInd", getAgentConflictOverrideInd());
        builder.append("CommissionOptionCode", getCommissionOptionCode());
        builder.append("InsuredDob", getInsuredDob());
        builder.append("SigningAgent", getSigningAgent());
        builder.append("PlanId", getPlanId());
        builder.append("CovHoRecvdDate", getCovHoRecvdDate());
        builder.append("CovIssueState", getCovIssueState());
        builder.append("CovResidentState", getCovResidentState());
        builder.append("CovApplnState", getCovApplnState());
        builder.append("CovDeliveryState", getCovDeliveryState());
        builder.append("CovIssueCounty", getCovIssueCounty());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("B4Code", getB4Code());
        builder.append("FyCommFactor", getFyCommFactor());
        builder.append("RnCommFactor", getRnCommFactor());
        builder.append("ThirdPartyAgent", getThirdPartyAgent());
        builder.append("ThirdPartyProfile", getThirdPartyProfile());
        return builder.toString();
	}
}
