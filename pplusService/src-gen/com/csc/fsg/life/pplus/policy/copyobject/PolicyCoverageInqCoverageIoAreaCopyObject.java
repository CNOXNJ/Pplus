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

import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInqCoverageIoArea;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode;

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
 *  Copy Object class that represents copybook CXGDOCC1.
 */
public class PolicyCoverageInqCoverageIoAreaCopyObject
    extends CopyObject 
    implements PolicyCoverageInqCoverageIoArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode occurs. */
    private List<PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode> policyCoverageInqCoverageIoAreaFlatExtraCommissionCode;

    /**
	 * Default PolicyCoverageInqCoverageIoAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyCoverageInqCoverageIoAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[429];
        try {
            setCompanyCode("");
            setPolicyNumber("");
            setCoverageQualifier("");
            setLastChangeOperator("");
            setLastChangeDate(null);
            setCoveragePhase("");
            setCoverageType("");
            setStatusCode("");
            setStatusDate(null);
            setApplicationSignedDate(null);
            setEffectiveDate(null);
            setIssueDate(null);
            setPlanCode("");
            setProducerGroupCode("");
            setSpecialClassCode("");
            setPremiumClassCode("");
            setIssueAge(new Long(0));
            setModalPremium(new Double(0.0));
            setFaceAmount(new Double(0.0));
            setFcategory1Premiums(new Double(0.0));
            setFcategory2Premiums(new Double(0.0));
            setFcategory3Premiums(new Double(0.0));
            setFregularPremiums(new Double(0.0));
            setFdumpInPremiums(new Double(0.0));
            setFnonCommissionablePremiums(new Double(0.0));
            setRcategory1Premiums(new Double(0.0));
            setRcategory2Premiums(new Double(0.0));
            setRcategory3Premiums(new Double(0.0));
            setRregularPremiums(new Double(0.0));
            setRdumpInPremiums(new Double(0.0));
            setRnonCommissionablePremiums(new Double(0.0));
            setCoiBasis(new Double(0.0));
            setUserArea1("");
            setUserArea2("");
            setNonStandardInd("");
            setNonStandardPremium(new Double(0.0));
            setSpecialClassCommissionCode("");
            setSpecialClassPremium(new Double(0.0));
            setRatingFactorCommissionCode("");
            setRatingFactorPremium(new Double(0.0));
            policyCoverageInqCoverageIoAreaFlatExtraCommissionCode = new FixedSizeArrayList<PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode>(6);
            PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject policyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject = new PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject();
            for (int i=0; i<6; i++) {
                int start = 356 + (i * 1);
                int end = start + 1;
                replaceBytes(start, end, policyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject.toBytes());
            }
            setFlatExtraPremium(new Double(0.0));
            setUnderwritingStatusCode("");
            setAdvanceIndicator("");
            setCommissionOptionCode("");
            //Start of redefined group, redefines are bypassed
            setInsuredDobYyyy("");
            setInsuredDobMm("");
            setInsuredDobDd("");
            setSigningAgent("");
            setCovHoRecvdDate(null);
            setCovIssueState("");
            setCovResidentState("");
            setCovApplnState("");
            setCovDeliveryState("");
            setCovIssueCounty("");
            setB4Code("");
            setFyCommFactor(new Double(0.0));
            setRnCommFactor(new Double(0.0));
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
            setCoverageType(getDefaultString("coverageType", PolicyCoverageInqCoverageIoArea.class));
            //bypass occurs group policyCoverageInqCoverageIoAreaFlatExtraCommissionCode
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PolicyCoverageInqCoverageIoAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyCoverageInqCoverageIoAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 429)
            throw new CopyObjectException("Invalid length for PolicyCoverageInqCoverageIoArea copybook, length must be less than 429 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        policyCoverageInqCoverageIoAreaFlatExtraCommissionCode = new FixedSizeArrayList<PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode>(6);
        for (int i=0; i<6; i++) {
            int start = 356 + (i * 1);
            int end = start + 1;
            PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject policyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject = new PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject(userContext, getBytes(start, end));
            if (policyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject.isPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodePopulated())
                policyCoverageInqCoverageIoAreaFlatExtraCommissionCode.add(policyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject);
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
		return "CXGDOCC1";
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
        for (int i=0; i<policyCoverageInqCoverageIoAreaFlatExtraCommissionCode.size(); i++) {
            int start = 356 + (i * 1);
            int end = start + 1;
            replaceBytes(start, end, ((PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject)policyCoverageInqCoverageIoAreaFlatExtraCommissionCode.get(i)).toBytes());
        }
        
        PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject policyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject = new PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject();
        for (int i=policyCoverageInqCoverageIoAreaFlatExtraCommissionCode.size(); i<6; i++) {
            int start = 356 + (i * 1);
            int end = start + 1;
            replaceBytes(start, end, policyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject.toBytes());
        }
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isPolicyCoverageInqCoverageIoAreaPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPolicyNumber().trim().length() != 0)
            return true;
        if (getCoverageQualifier().trim().length() != 0)
            return true;
        if (getLastChangeOperator().trim().length() != 0)
            return true;
        if (getLastChangeDate() != null)
            return true;
        if (getCoveragePhase().trim().length() != 0)
            return true;
        if (getCoverageType().trim().length() != 0)
            return true;
        if (getStatusCode().trim().length() != 0)
            return true;
        if (getStatusDate() != null)
            return true;
        if (getApplicationSignedDate() != null)
            return true;
        if (getEffectiveDate() != null)
            return true;
        if (getIssueDate() != null)
            return true;
        if (getPlanCode().trim().length() != 0)
            return true;
        if (getProducerGroupCode().trim().length() != 0)
            return true;
        if (getSpecialClassCode().trim().length() != 0)
            return true;
        if (getPremiumClassCode().trim().length() != 0)
            return true;
        if (getIssueAge().longValue() != 0)
            return true;
        if (getModalPremium().doubleValue() != 0.0)
            return true;
        if (getFaceAmount().doubleValue() != 0.0)
            return true;
        if (getFcategory1Premiums().doubleValue() != 0.0)
            return true;
        if (getFcategory2Premiums().doubleValue() != 0.0)
            return true;
        if (getFcategory3Premiums().doubleValue() != 0.0)
            return true;
        if (getFregularPremiums().doubleValue() != 0.0)
            return true;
        if (getFdumpInPremiums().doubleValue() != 0.0)
            return true;
        if (getFnonCommissionablePremiums().doubleValue() != 0.0)
            return true;
        if (getRcategory1Premiums().doubleValue() != 0.0)
            return true;
        if (getRcategory2Premiums().doubleValue() != 0.0)
            return true;
        if (getRcategory3Premiums().doubleValue() != 0.0)
            return true;
        if (getRregularPremiums().doubleValue() != 0.0)
            return true;
        if (getRdumpInPremiums().doubleValue() != 0.0)
            return true;
        if (getRnonCommissionablePremiums().doubleValue() != 0.0)
            return true;
        if (getCoiBasis().doubleValue() != 0.0)
            return true;
        if (getUserArea1().trim().length() != 0)
            return true;
        if (getUserArea2().trim().length() != 0)
            return true;
        if (getNonStandardInd().trim().length() != 0)
            return true;
        if (getNonStandardPremium().doubleValue() != 0.0)
            return true;
        if (getSpecialClassCommissionCode().trim().length() != 0)
            return true;
        if (getSpecialClassPremium().doubleValue() != 0.0)
            return true;
        if (getRatingFactorCommissionCode().trim().length() != 0)
            return true;
        if (getRatingFactorPremium().doubleValue() != 0.0)
            return true;
        for (int i=0; i<policyCoverageInqCoverageIoAreaFlatExtraCommissionCode.size(); i++) {
            PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject policyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject = (PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject)policyCoverageInqCoverageIoAreaFlatExtraCommissionCode.get(i); 
            if (policyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject.isPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodePopulated())
                return true;
        }
        if (getFlatExtraPremium().doubleValue() != 0.0)
            return true;
        if (getUnderwritingStatusCode().trim().length() != 0)
            return true;
        if (getAdvanceIndicator().trim().length() != 0)
            return true;
        if (getCommissionOptionCode().trim().length() != 0)
            return true;
        if (getInsuredDob().trim().length() != 0)
            return true;
        if (getInsuredDobYyyy().trim().length() != 0)
            return true;
        if (getInsuredDobMm().trim().length() != 0)
            return true;
        if (getInsuredDobDd().trim().length() != 0)
            return true;
        if (getSigningAgent().trim().length() != 0)
            return true;
        if (getCovHoRecvdDate() != null)
            return true;
        if (getCovIssueState().trim().length() != 0)
            return true;
        if (getCovResidentState().trim().length() != 0)
            return true;
        if (getCovApplnState().trim().length() != 0)
            return true;
        if (getCovDeliveryState().trim().length() != 0)
            return true;
        if (getCovIssueCounty().trim().length() != 0)
            return true;
        if (getB4Code().trim().length() != 0)
            return true;
        if (getFyCommFactor().doubleValue() != 0.0)
            return true;
        if (getRnCommFactor().doubleValue() != 0.0)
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
     * Get the value of coverageQualifier.
	 * @return the value of coverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageQualifier
     */
    public String getCoverageQualifier()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(18, 58)).trim();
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
        replaceBytes(18, 58, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of coverageQualifierFormat.
	 * @return the value of coverageQualifierFormat.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageQualifierFormat
     */
    public String getCoverageQualifierFormat()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(57, 58)).trim();
    }
    	
    /**
     * Set the value of coverageQualifierFormat.
	 * @param value the new value of coverageQualifierFormat.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageQualifierFormat
     */
    public void setCoverageQualifierFormat(String value)
        throws CopyObjectException
    {
        validateString("coverageQualifierFormat", 1, value);
        replaceBytes(57, 58, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(58, 66)).trim();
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
        replaceBytes(58, 66, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(66, 74);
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
        setDate("lastChangeDate", 66, 74, value);
    }
    
    /**
     * Get the value of coveragePhase.
	 * @return the value of coveragePhase.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePhase
     */
    public String getCoveragePhase()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(74, 76)).trim();
    }
    	
    /**
     * Set the value of coveragePhase.
	 * @param value the new value of coveragePhase.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoveragePhase
     */
    public void setCoveragePhase(String value)
        throws CopyObjectException
    {
        validateString("coveragePhase", 2, value);
        replaceBytes(74, 76, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of coverageType.
	 * @return the value of coverageType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageType
     */
    public String getCoverageType()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(76, 78)).trim();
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
        replaceBytes(76, 78, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of statusCode.
	 * @return the value of statusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatusCode
     */
    public String getStatusCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(78, 79)).trim();
    }
    	
    /**
     * Set the value of statusCode.
	 * @param value the new value of statusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatusCode
     */
    public void setStatusCode(String value)
        throws CopyObjectException
    {
        validateString("statusCode", 1, value);
        replaceBytes(78, 79, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of statusDate.
	 * @return the value of statusDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatusDate
     */
    public Date getStatusDate()
    {
        return getDate(79, 87);
    }
    	
    /**
     * Set the value of statusDate.
	 * @param value the new value of statusDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatusDate
     */
    public void setStatusDate(Date value)
        throws CopyObjectException
    {
        setDate("statusDate", 79, 87, value);
    }
    
    /**
     * Get the value of applicationSignedDate.
	 * @return the value of applicationSignedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplicationSignedDate
     */
    public Date getApplicationSignedDate()
    {
        return getDate(87, 95);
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
        setDate("applicationSignedDate", 87, 95, value);
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(95, 103);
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
        setDate("effectiveDate", 95, 103, value);
    }
    
    /**
     * Get the value of issueDate.
	 * @return the value of issueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueDate
     */
    public Date getIssueDate()
    {
        return getDate(103, 111);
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
        setDate("issueDate", 103, 111, value);
    }
    
    /**
     * Get the value of planCode.
	 * @return the value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanCode
     */
    public String getPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(111, 117)).trim();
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
        replaceBytes(111, 117, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of producerGroupCode.
	 * @return the value of producerGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProducerGroupCode
     */
    public String getProducerGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(117, 119)).trim();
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
        replaceBytes(117, 119, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of specialClassCode.
	 * @return the value of specialClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCode
     */
    public String getSpecialClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(119, 121)).trim();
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
        replaceBytes(119, 121, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of premiumClassCode.
	 * @return the value of premiumClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumClassCode
     */
    public String getPremiumClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(121, 122)).trim();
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
        replaceBytes(121, 122, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of issueAge.
	 * @return the value of issueAge.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueAge
     */
    public Long getIssueAge()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(122, 125)));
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
            validateLong("issueAge", 3, 0, value);
        replaceBytes(122, 125, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of modalPremium.
	 * @return the value of modalPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setModalPremium
     */
    public Double getModalPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(125, 131)));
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
        replaceBytes(125, 131, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of faceAmount.
	 * @return the value of faceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFaceAmount
     */
    public Double getFaceAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(131, 137)));
    }
    	
    /**
     * Set the value of faceAmount.
	 * @param value the new value of faceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFaceAmount
     */
    public void setFaceAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("faceAmount", 6, 2, value);
        replaceBytes(131, 137, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of fcategory1Premiums.
	 * @return the value of fcategory1Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFcategory1Premiums
     */
    public Double getFcategory1Premiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(137, 143)));
    }
    	
    /**
     * Set the value of fcategory1Premiums.
	 * @param value the new value of fcategory1Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFcategory1Premiums
     */
    public void setFcategory1Premiums(Double value)
        throws CopyObjectException
    {
        validateDouble("fcategory1Premiums", 6, 2, value);
        replaceBytes(137, 143, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of fcategory2Premiums.
	 * @return the value of fcategory2Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFcategory2Premiums
     */
    public Double getFcategory2Premiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(143, 149)));
    }
    	
    /**
     * Set the value of fcategory2Premiums.
	 * @param value the new value of fcategory2Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFcategory2Premiums
     */
    public void setFcategory2Premiums(Double value)
        throws CopyObjectException
    {
        validateDouble("fcategory2Premiums", 6, 2, value);
        replaceBytes(143, 149, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of fcategory3Premiums.
	 * @return the value of fcategory3Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFcategory3Premiums
     */
    public Double getFcategory3Premiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(149, 155)));
    }
    	
    /**
     * Set the value of fcategory3Premiums.
	 * @param value the new value of fcategory3Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFcategory3Premiums
     */
    public void setFcategory3Premiums(Double value)
        throws CopyObjectException
    {
        validateDouble("fcategory3Premiums", 6, 2, value);
        replaceBytes(149, 155, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of fregularPremiums.
	 * @return the value of fregularPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFregularPremiums
     */
    public Double getFregularPremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(155, 161)));
    }
    	
    /**
     * Set the value of fregularPremiums.
	 * @param value the new value of fregularPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFregularPremiums
     */
    public void setFregularPremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("fregularPremiums", 6, 2, value);
        replaceBytes(155, 161, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of fdumpInPremiums.
	 * @return the value of fdumpInPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFdumpInPremiums
     */
    public Double getFdumpInPremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(161, 167)));
    }
    	
    /**
     * Set the value of fdumpInPremiums.
	 * @param value the new value of fdumpInPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFdumpInPremiums
     */
    public void setFdumpInPremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("fdumpInPremiums", 6, 2, value);
        replaceBytes(161, 167, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of fnonCommissionablePremiums.
	 * @return the value of fnonCommissionablePremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFnonCommissionablePremiums
     */
    public Double getFnonCommissionablePremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(167, 173)));
    }
    	
    /**
     * Set the value of fnonCommissionablePremiums.
	 * @param value the new value of fnonCommissionablePremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFnonCommissionablePremiums
     */
    public void setFnonCommissionablePremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("fnonCommissionablePremiums", 6, 2, value);
        replaceBytes(167, 173, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of rcategory1Premiums.
	 * @return the value of rcategory1Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRcategory1Premiums
     */
    public Double getRcategory1Premiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(173, 179)));
    }
    	
    /**
     * Set the value of rcategory1Premiums.
	 * @param value the new value of rcategory1Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRcategory1Premiums
     */
    public void setRcategory1Premiums(Double value)
        throws CopyObjectException
    {
        validateDouble("rcategory1Premiums", 6, 2, value);
        replaceBytes(173, 179, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of rcategory2Premiums.
	 * @return the value of rcategory2Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRcategory2Premiums
     */
    public Double getRcategory2Premiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(179, 185)));
    }
    	
    /**
     * Set the value of rcategory2Premiums.
	 * @param value the new value of rcategory2Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRcategory2Premiums
     */
    public void setRcategory2Premiums(Double value)
        throws CopyObjectException
    {
        validateDouble("rcategory2Premiums", 6, 2, value);
        replaceBytes(179, 185, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of rcategory3Premiums.
	 * @return the value of rcategory3Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRcategory3Premiums
     */
    public Double getRcategory3Premiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(185, 191)));
    }
    	
    /**
     * Set the value of rcategory3Premiums.
	 * @param value the new value of rcategory3Premiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRcategory3Premiums
     */
    public void setRcategory3Premiums(Double value)
        throws CopyObjectException
    {
        validateDouble("rcategory3Premiums", 6, 2, value);
        replaceBytes(185, 191, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of rregularPremiums.
	 * @return the value of rregularPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRregularPremiums
     */
    public Double getRregularPremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(191, 197)));
    }
    	
    /**
     * Set the value of rregularPremiums.
	 * @param value the new value of rregularPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRregularPremiums
     */
    public void setRregularPremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("rregularPremiums", 6, 2, value);
        replaceBytes(191, 197, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of rdumpInPremiums.
	 * @return the value of rdumpInPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRdumpInPremiums
     */
    public Double getRdumpInPremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(197, 203)));
    }
    	
    /**
     * Set the value of rdumpInPremiums.
	 * @param value the new value of rdumpInPremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRdumpInPremiums
     */
    public void setRdumpInPremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("rdumpInPremiums", 6, 2, value);
        replaceBytes(197, 203, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of rnonCommissionablePremiums.
	 * @return the value of rnonCommissionablePremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRnonCommissionablePremiums
     */
    public Double getRnonCommissionablePremiums()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(203, 209)));
    }
    	
    /**
     * Set the value of rnonCommissionablePremiums.
	 * @param value the new value of rnonCommissionablePremiums.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRnonCommissionablePremiums
     */
    public void setRnonCommissionablePremiums(Double value)
        throws CopyObjectException
    {
        validateDouble("rnonCommissionablePremiums", 6, 2, value);
        replaceBytes(203, 209, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of coiBasis.
	 * @return the value of coiBasis.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoiBasis
     */
    public Double getCoiBasis()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(209, 215)));
    }
    	
    /**
     * Set the value of coiBasis.
	 * @param value the new value of coiBasis.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoiBasis
     */
    public void setCoiBasis(Double value)
        throws CopyObjectException
    {
        validateDouble("coiBasis", 6, 2, value);
        replaceBytes(209, 215, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(215, 275)).trim();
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
        replaceBytes(215, 275, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(275, 335)).trim();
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
        replaceBytes(275, 335, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of nonStandardInd.
	 * @return the value of nonStandardInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonStandardInd
     */
    public String getNonStandardInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(335, 336)).trim();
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
        replaceBytes(335, 336, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nonStandardPremium.
	 * @return the value of nonStandardPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonStandardPremium
     */
    public Double getNonStandardPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(336, 342)));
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
        replaceBytes(336, 342, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of specialClassCommissionCode.
	 * @return the value of specialClassCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCommissionCode
     */
    public String getSpecialClassCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(342, 343)).trim();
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
        replaceBytes(342, 343, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassPremium.
	 * @return the value of specialClassPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassPremium
     */
    public Double getSpecialClassPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(343, 349)));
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
        replaceBytes(343, 349, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of ratingFactorCommissionCode.
	 * @return the value of ratingFactorCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorCommissionCode
     */
    public String getRatingFactorCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(349, 350)).trim();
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
        replaceBytes(349, 350, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ratingFactorPremium.
	 * @return the value of ratingFactorPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorPremium
     */
    public Double getRatingFactorPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(350, 356)));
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
        replaceBytes(350, 356, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get List supporting policyCoverageInqCoverageIoAreaFlatExtraCommissionCode occurs.
	 * @return the list supporting policyCoverageInqCoverageIoAreaFlatExtraCommissionCode occurs.
	 */
    public List<PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode> getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode() {
        return policyCoverageInqCoverageIoAreaFlatExtraCommissionCode;
    }
    
    /**
     * Create an new instance of PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode createPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode() 
        throws CopyObjectException
    {
        PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject obj = new PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject from List supporting policyCoverageInqCoverageIoAreaFlatExtraCommissionCode occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode(PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode value) {
        return policyCoverageInqCoverageIoAreaFlatExtraCommissionCode.remove(value);
    }
    
    /**
     * Get the value of flatExtraPremium.
	 * @return the value of flatExtraPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFlatExtraPremium
     */
    public Double getFlatExtraPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(362, 368)));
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
        replaceBytes(362, 368, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of underwritingStatusCode.
	 * @return the value of underwritingStatusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUnderwritingStatusCode
     */
    public String getUnderwritingStatusCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(368, 370)).trim();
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
        replaceBytes(368, 370, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of advanceIndicator.
	 * @return the value of advanceIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceIndicator
     */
    public String getAdvanceIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(370, 371)).trim();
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
        replaceBytes(370, 371, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionOptionCode.
	 * @return the value of commissionOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptionCode
     */
    public String getCommissionOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(371, 375)).trim();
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
        replaceBytes(371, 375, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of insuredDob.
	 * @return the value of insuredDob.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDob
     */
    public String getInsuredDob()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(375, 383)).trim();
    }
    	
    /**
     * Set the value of insuredDob.
	 * @param value the new value of insuredDob.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredDob
     */
    public void setInsuredDob(String value)
        throws CopyObjectException
    {
        validateString("insuredDob", 8, value);
        replaceBytes(375, 383, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of insuredDobYyyy.
	 * @return the value of insuredDobYyyy.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDobYyyy
     */
    public String getInsuredDobYyyy()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(375, 379)).trim();
    }
    	
    /**
     * Set the value of insuredDobYyyy.
	 * @param value the new value of insuredDobYyyy.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredDobYyyy
     */
    public void setInsuredDobYyyy(String value)
        throws CopyObjectException
    {
        validateString("insuredDobYyyy", 4, value);
        replaceBytes(375, 379, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of insuredDobMm.
	 * @return the value of insuredDobMm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDobMm
     */
    public String getInsuredDobMm()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(379, 381)).trim();
    }
    	
    /**
     * Set the value of insuredDobMm.
	 * @param value the new value of insuredDobMm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredDobMm
     */
    public void setInsuredDobMm(String value)
        throws CopyObjectException
    {
        validateString("insuredDobMm", 2, value);
        replaceBytes(379, 381, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of insuredDobDd.
	 * @return the value of insuredDobDd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDobDd
     */
    public String getInsuredDobDd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(381, 383)).trim();
    }
    	
    /**
     * Set the value of insuredDobDd.
	 * @param value the new value of insuredDobDd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredDobDd
     */
    public void setInsuredDobDd(String value)
        throws CopyObjectException
    {
        validateString("insuredDobDd", 2, value);
        replaceBytes(381, 383, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of insuredDobX.
	 * @return the value of insuredDobX.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDobX
     */
    public Long getInsuredDobX()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 8, 0, getBytes(375, 383)));
    }
    	
    /**
     * Set the value of insuredDobX.
	 * @param value the new value of insuredDobX.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredDobX
     */
    public void setInsuredDobX(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("insuredDobX", 8, 0, value);
        replaceBytes(375, 383, convertToHost(Converter.NUMERIC, 8, 0, value.toString()));
    }
    
    /**
     * Get the value of signingAgent.
	 * @return the value of signingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSigningAgent
     */
    public String getSigningAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(383, 393)).trim();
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
        replaceBytes(383, 393, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of covHoRecvdDate.
	 * @return the value of covHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovHoRecvdDate
     */
    public Date getCovHoRecvdDate()
    {
        return getDate(393, 401);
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
        setDate("covHoRecvdDate", 393, 401, value);
    }
    
    /**
     * Get the value of covIssueState.
	 * @return the value of covIssueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovIssueState
     */
    public String getCovIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(401, 404)).trim();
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
        replaceBytes(401, 404, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covResidentState.
	 * @return the value of covResidentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovResidentState
     */
    public String getCovResidentState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(404, 407)).trim();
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
        replaceBytes(404, 407, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covApplnState.
	 * @return the value of covApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovApplnState
     */
    public String getCovApplnState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(407, 410)).trim();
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
        replaceBytes(407, 410, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covDeliveryState.
	 * @return the value of covDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovDeliveryState
     */
    public String getCovDeliveryState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(410, 413)).trim();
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
        replaceBytes(410, 413, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of covIssueCounty.
	 * @return the value of covIssueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCovIssueCounty
     */
    public String getCovIssueCounty()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(413, 419)).trim();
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
        replaceBytes(413, 419, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of b4Code.
	 * @return the value of b4Code.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setB4Code
     */
    public String getB4Code()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(419, 423)).trim();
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
        replaceBytes(419, 423, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of fyCommFactor.
	 * @return the value of fyCommFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFyCommFactor
     */
    public Double getFyCommFactor()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(423, 426)));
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
        replaceBytes(423, 426, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of rnCommFactor.
	 * @return the value of rnCommFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRnCommFactor
     */
    public Double getRnCommFactor()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(426, 429)));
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
        replaceBytes(426, 429, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("coverageType", getCoverageType(), e);
        validate(getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode(), e);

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
        addDetail(prefix, "CoverageQualifier", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "CoveragePhase", detailList);
        addDetail(prefix, "CoverageType", detailList);
        addDetail(prefix, "StatusCode", detailList);
        addDetail(prefix, "StatusDate", detailList);
        addDetail(prefix, "ApplicationSignedDate", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "IssueDate", detailList);
        addDetail(prefix, "PlanCode", detailList);
        addDetail(prefix, "ProducerGroupCode", detailList);
        addDetail(prefix, "SpecialClassCode", detailList);
        addDetail(prefix, "PremiumClassCode", detailList);
        addDetail(prefix, "IssueAge", detailList);
        addDetail(prefix, "ModalPremium", detailList);
        addDetail(prefix, "FaceAmount", detailList);
        addDetail(prefix, "Fcategory1Premiums", detailList);
        addDetail(prefix, "Fcategory2Premiums", detailList);
        addDetail(prefix, "Fcategory3Premiums", detailList);
        addDetail(prefix, "FregularPremiums", detailList);
        addDetail(prefix, "FdumpInPremiums", detailList);
        addDetail(prefix, "FnonCommissionablePremiums", detailList);
        addDetail(prefix, "Rcategory1Premiums", detailList);
        addDetail(prefix, "Rcategory2Premiums", detailList);
        addDetail(prefix, "Rcategory3Premiums", detailList);
        addDetail(prefix, "RregularPremiums", detailList);
        addDetail(prefix, "RdumpInPremiums", detailList);
        addDetail(prefix, "RnonCommissionablePremiums", detailList);
        addDetail(prefix, "CoiBasis", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "NonStandardInd", detailList);
        addDetail(prefix, "NonStandardPremium", detailList);
        addDetail(prefix, "SpecialClassCommissionCode", detailList);
        addDetail(prefix, "SpecialClassPremium", detailList);
        addDetail(prefix, "RatingFactorCommissionCode", detailList);
        addDetail(prefix, "RatingFactorPremium", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode", getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode()));
        addDetail(prefix, "FlatExtraPremium", detailList);
        addDetail(prefix, "UnderwritingStatusCode", detailList);
        addDetail(prefix, "AdvanceIndicator", detailList);
        addDetail(prefix, "CommissionOptionCode", detailList);
        addDetail(prefix, "InsuredDobYyyy", detailList);
        addDetail(prefix, "InsuredDobMm", detailList);
        addDetail(prefix, "InsuredDobDd", detailList);
        addDetail(prefix, "SigningAgent", detailList);
        addDetail(prefix, "CovHoRecvdDate", detailList);
        addDetail(prefix, "CovIssueState", detailList);
        addDetail(prefix, "CovResidentState", detailList);
        addDetail(prefix, "CovApplnState", detailList);
        addDetail(prefix, "CovDeliveryState", detailList);
        addDetail(prefix, "CovIssueCounty", detailList);
        addDetail(prefix, "B4Code", detailList);
        addDetail(prefix, "FyCommFactor", detailList);
        addDetail(prefix, "RnCommFactor", detailList);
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
        builder.append("CoverageQualifier", getCoverageQualifier());
        builder.append("CoverageQualifierFormat", getCoverageQualifierFormat());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("CoveragePhase", getCoveragePhase());
        builder.append("CoverageType", getCoverageType());
        builder.append("StatusCode", getStatusCode());
        builder.append("StatusDate", getStatusDate());
        builder.append("ApplicationSignedDate", getApplicationSignedDate());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("IssueDate", getIssueDate());
        builder.append("PlanCode", getPlanCode());
        builder.append("ProducerGroupCode", getProducerGroupCode());
        builder.append("SpecialClassCode", getSpecialClassCode());
        builder.append("PremiumClassCode", getPremiumClassCode());
        builder.append("IssueAge", getIssueAge());
        builder.append("ModalPremium", getModalPremium());
        builder.append("FaceAmount", getFaceAmount());
        builder.append("Fcategory1Premiums", getFcategory1Premiums());
        builder.append("Fcategory2Premiums", getFcategory2Premiums());
        builder.append("Fcategory3Premiums", getFcategory3Premiums());
        builder.append("FregularPremiums", getFregularPremiums());
        builder.append("FdumpInPremiums", getFdumpInPremiums());
        builder.append("FnonCommissionablePremiums", getFnonCommissionablePremiums());
        builder.append("Rcategory1Premiums", getRcategory1Premiums());
        builder.append("Rcategory2Premiums", getRcategory2Premiums());
        builder.append("Rcategory3Premiums", getRcategory3Premiums());
        builder.append("RregularPremiums", getRregularPremiums());
        builder.append("RdumpInPremiums", getRdumpInPremiums());
        builder.append("RnonCommissionablePremiums", getRnonCommissionablePremiums());
        builder.append("CoiBasis", getCoiBasis());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("NonStandardInd", getNonStandardInd());
        builder.append("NonStandardPremium", getNonStandardPremium());
        builder.append("SpecialClassCommissionCode", getSpecialClassCommissionCode());
        builder.append("SpecialClassPremium", getSpecialClassPremium());
        builder.append("RatingFactorCommissionCode", getRatingFactorCommissionCode());
        builder.append("RatingFactorPremium", getRatingFactorPremium());
        builder.append("PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode", getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode());
        builder.append("FlatExtraPremium", getFlatExtraPremium());
        builder.append("UnderwritingStatusCode", getUnderwritingStatusCode());
        builder.append("AdvanceIndicator", getAdvanceIndicator());
        builder.append("CommissionOptionCode", getCommissionOptionCode());
        builder.append("InsuredDob", getInsuredDob());
        builder.append("InsuredDobYyyy", getInsuredDobYyyy());
        builder.append("InsuredDobMm", getInsuredDobMm());
        builder.append("InsuredDobDd", getInsuredDobDd());
        builder.append("InsuredDobX", getInsuredDobX());
        builder.append("SigningAgent", getSigningAgent());
        builder.append("CovHoRecvdDate", getCovHoRecvdDate());
        builder.append("CovIssueState", getCovIssueState());
        builder.append("CovResidentState", getCovResidentState());
        builder.append("CovApplnState", getCovApplnState());
        builder.append("CovDeliveryState", getCovDeliveryState());
        builder.append("CovIssueCounty", getCovIssueCounty());
        builder.append("B4Code", getB4Code());
        builder.append("FyCommFactor", getFyCommFactor());
        builder.append("RnCommFactor", getRnCommFactor());
        return builder.toString();
	}
}
