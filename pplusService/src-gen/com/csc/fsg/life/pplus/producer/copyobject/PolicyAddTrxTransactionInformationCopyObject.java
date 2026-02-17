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

import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformation;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformationBillingSkipInformation;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformationProducerInfo;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformationFlatExtraCommissionCode;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformationOrigProducerInfo;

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
 *  Copy Object class that represents copybook CIUAOEA1.
 */
public class PolicyAddTrxTransactionInformationCopyObject
    extends CopyObject 
    implements PolicyAddTrxTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PolicyAddTrxTransactionInformationBillingSkipInformation occurs. */
    private List<PolicyAddTrxTransactionInformationBillingSkipInformation> policyAddTrxTransactionInformationBillingSkipInformation;
  
    /** List to support PolicyAddTrxTransactionInformationProducerInfo occurs. */
    private List<PolicyAddTrxTransactionInformationProducerInfo> policyAddTrxTransactionInformationProducerInfo;
  
    /** List to support PolicyAddTrxTransactionInformationFlatExtraCommissionCode occurs. */
    private List<PolicyAddTrxTransactionInformationFlatExtraCommissionCode> policyAddTrxTransactionInformationFlatExtraCommissionCode;
  
    /** List to support PolicyAddTrxTransactionInformationOrigProducerInfo occurs. */
    private List<PolicyAddTrxTransactionInformationOrigProducerInfo> policyAddTrxTransactionInformationOrigProducerInfo;

    /**
	 * Default PolicyAddTrxTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyAddTrxTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1024];
        try {
            setInsuredLastName("");
            setAnticipatedAnnualPrem(new Double(0.0));
            setModalPremium(new Double(0.0));
            setCoverageFaceAmount(new Double(0.0));
            setIssueState("");
            setIssueDate(null);
            setPolicyStatus("");
            setStatutoryCompanyCode("");
            setProductCode("");
            setCommissionIndicator("");
            setAdvanceIndicator("");
            setBillingClientNumber("");
            setBillingFrequency("");
            setBillOptionCode("");
            policyAddTrxTransactionInformationBillingSkipInformation = new FixedSizeArrayList<PolicyAddTrxTransactionInformationBillingSkipInformation>(2);
            PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject policyAddTrxTransactionInformationBillingSkipInformationCopyObject = new PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject();
            for (int i=0; i<2; i++) {
                int start = 90 + (i * 10);
                int end = start + 10;
                replaceBytes(start, end, policyAddTrxTransactionInformationBillingSkipInformationCopyObject.toBytes());
            }
            setUserArea1("");
            setUserArea2("");
            setIssueAge(new Long(0));
            setCoveragePlanCode("");
            policyAddTrxTransactionInformationProducerInfo = new FixedSizeArrayList<PolicyAddTrxTransactionInformationProducerInfo>(10);
            PolicyAddTrxTransactionInformationProducerInfoCopyObject policyAddTrxTransactionInformationProducerInfoCopyObject = new PolicyAddTrxTransactionInformationProducerInfoCopyObject();
            for (int i=0; i<10; i++) {
                int start = 238 + (i * 28);
                int end = start + 28;
                replaceBytes(start, end, policyAddTrxTransactionInformationProducerInfoCopyObject.toBytes());
            }
            setLineOfBusinessCode("");
            setServicingAgencyCode("");
            setServicingAgent("");
            setServicingAgentProfile("");
            setApplicationSignedDate(null);
            setTotalPolicyAdvances(new Double(0.0));
            setTotalPolicyRecoupments(new Double(0.0));
            setMarketGroupCode("");
            setCommissionMethod("");
            setSpecialCaseIndicator("");
            setParticipationCode("");
            setPensionCode("");
            setQualificationCode("");
            setGroupIndividualCode("");
            setTargetIndicator("");
            setInsuredSex("");
            setNumberOfLives(new Long(0));
            replaceBytes(576, 583, convertToHost(Converter.ALPHANUM, 7, 0, ""));
            setJointInd("");
            setPremiumClassCode("");
            setSpecialClassCode("");
            setReplacementType("");
            setCoverageQualifier("");
            setNonStandardInd("");
            setNonStandardPremium(new Double(0.0));
            setSpecialClassCommissionCode("");
            setSpecialClassPremium(new Double(0.0));
            setRatingFactorCommissionCode("");
            setRatingFactorPremium(new Double(0.0));
            policyAddTrxTransactionInformationFlatExtraCommissionCode = new FixedSizeArrayList<PolicyAddTrxTransactionInformationFlatExtraCommissionCode>(6);
            PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject policyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject = new PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject();
            for (int i=0; i<6; i++) {
                int start = 649 + (i * 1);
                int end = start + 1;
                replaceBytes(start, end, policyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.toBytes());
            }
            setFlatExtraPremium(new Double(0.0));
            setPaidToDate(null);
            setUnderwritingStatusCode("");
            setAgentConflictOverrideInd("");
            setDeleteOriginationCode("");
            setResidentState("");
            setIssueCounty("");
            setAdminPolicyNumber("");
            setPlanEffectiveDate(null);
            setUnderwritingAcceptDate(null);
            setPlanName("");
            setAdmnClassCode("");
            setInsuredDob(null);
            setSigningAgent("");
            setPlanId("");
            setConcurrencyCode("");
            setAdminCompanyCode("");
            setCommOptionCode("");
            policyAddTrxTransactionInformationOrigProducerInfo = new FixedSizeArrayList<PolicyAddTrxTransactionInformationOrigProducerInfo>(10);
            PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject policyAddTrxTransactionInformationOrigProducerInfoCopyObject = new PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject();
            for (int i=0; i<10; i++) {
                int start = 837 + (i * 13);
                int end = start + 13;
                replaceBytes(start, end, policyAddTrxTransactionInformationOrigProducerInfoCopyObject.toBytes());
            }
            setOriginalBdc("");
            setCurrentBdc("");
            setPcrHoRecvdDate(null);
            setPcrApplnState("");
            setPcrDeliveryState("");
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
            //bypass occurs group policyAddTrxTransactionInformationBillingSkipInformation
            //bypass occurs group policyAddTrxTransactionInformationProducerInfo
            //bypass occurs group policyAddTrxTransactionInformationFlatExtraCommissionCode
            //bypass occurs group policyAddTrxTransactionInformationOrigProducerInfo
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PolicyAddTrxTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyAddTrxTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1024)
            throw new CopyObjectException("Invalid length for PolicyAddTrxTransactionInformation copybook, length must be less than 1024 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        policyAddTrxTransactionInformationBillingSkipInformation = new FixedSizeArrayList<PolicyAddTrxTransactionInformationBillingSkipInformation>(2);
        for (int i=0; i<2; i++) {
            int start = 90 + (i * 10);
            int end = start + 10;
            PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject policyAddTrxTransactionInformationBillingSkipInformationCopyObject = new PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject(userContext, getBytes(start, end));
            if (policyAddTrxTransactionInformationBillingSkipInformationCopyObject.isPolicyAddTrxTransactionInformationBillingSkipInformationPopulated())
                policyAddTrxTransactionInformationBillingSkipInformation.add(policyAddTrxTransactionInformationBillingSkipInformationCopyObject);
            else
                break;
        }
        policyAddTrxTransactionInformationProducerInfo = new FixedSizeArrayList<PolicyAddTrxTransactionInformationProducerInfo>(10);
        for (int i=0; i<10; i++) {
            int start = 238 + (i * 28);
            int end = start + 28;
            PolicyAddTrxTransactionInformationProducerInfoCopyObject policyAddTrxTransactionInformationProducerInfoCopyObject = new PolicyAddTrxTransactionInformationProducerInfoCopyObject(userContext, getBytes(start, end));
            if (policyAddTrxTransactionInformationProducerInfoCopyObject.isPolicyAddTrxTransactionInformationProducerInfoPopulated())
                policyAddTrxTransactionInformationProducerInfo.add(policyAddTrxTransactionInformationProducerInfoCopyObject);
            else
                break;
        }
        policyAddTrxTransactionInformationFlatExtraCommissionCode = new FixedSizeArrayList<PolicyAddTrxTransactionInformationFlatExtraCommissionCode>(6);
        for (int i=0; i<6; i++) {
            int start = 649 + (i * 1);
            int end = start + 1;
            PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject policyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject = new PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject(userContext, getBytes(start, end));
            if (policyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.isPolicyAddTrxTransactionInformationFlatExtraCommissionCodePopulated())
                policyAddTrxTransactionInformationFlatExtraCommissionCode.add(policyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject);
            else
                break;
        }
        policyAddTrxTransactionInformationOrigProducerInfo = new FixedSizeArrayList<PolicyAddTrxTransactionInformationOrigProducerInfo>(10);
        for (int i=0; i<10; i++) {
            int start = 837 + (i * 13);
            int end = start + 13;
            PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject policyAddTrxTransactionInformationOrigProducerInfoCopyObject = new PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject(userContext, getBytes(start, end));
            if (policyAddTrxTransactionInformationOrigProducerInfoCopyObject.isPolicyAddTrxTransactionInformationOrigProducerInfoPopulated())
                policyAddTrxTransactionInformationOrigProducerInfo.add(policyAddTrxTransactionInformationOrigProducerInfoCopyObject);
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
		return "CIUAOEA1";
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
        for (int i=0; i<policyAddTrxTransactionInformationBillingSkipInformation.size(); i++) {
            int start = 90 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, ((PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject)policyAddTrxTransactionInformationBillingSkipInformation.get(i)).toBytes());
        }
        
        PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject policyAddTrxTransactionInformationBillingSkipInformationCopyObject = new PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject();
        for (int i=policyAddTrxTransactionInformationBillingSkipInformation.size(); i<2; i++) {
            int start = 90 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, policyAddTrxTransactionInformationBillingSkipInformationCopyObject.toBytes());
        }
        for (int i=0; i<policyAddTrxTransactionInformationProducerInfo.size(); i++) {
            int start = 238 + (i * 28);
            int end = start + 28;
            replaceBytes(start, end, ((PolicyAddTrxTransactionInformationProducerInfoCopyObject)policyAddTrxTransactionInformationProducerInfo.get(i)).toBytes());
        }
        
        PolicyAddTrxTransactionInformationProducerInfoCopyObject policyAddTrxTransactionInformationProducerInfoCopyObject = new PolicyAddTrxTransactionInformationProducerInfoCopyObject();
        for (int i=policyAddTrxTransactionInformationProducerInfo.size(); i<10; i++) {
            int start = 238 + (i * 28);
            int end = start + 28;
            replaceBytes(start, end, policyAddTrxTransactionInformationProducerInfoCopyObject.toBytes());
        }
        for (int i=0; i<policyAddTrxTransactionInformationFlatExtraCommissionCode.size(); i++) {
            int start = 649 + (i * 1);
            int end = start + 1;
            replaceBytes(start, end, ((PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject)policyAddTrxTransactionInformationFlatExtraCommissionCode.get(i)).toBytes());
        }
        
        PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject policyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject = new PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject();
        for (int i=policyAddTrxTransactionInformationFlatExtraCommissionCode.size(); i<6; i++) {
            int start = 649 + (i * 1);
            int end = start + 1;
            replaceBytes(start, end, policyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.toBytes());
        }
        for (int i=0; i<policyAddTrxTransactionInformationOrigProducerInfo.size(); i++) {
            int start = 837 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, ((PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject)policyAddTrxTransactionInformationOrigProducerInfo.get(i)).toBytes());
        }
        
        PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject policyAddTrxTransactionInformationOrigProducerInfoCopyObject = new PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject();
        for (int i=policyAddTrxTransactionInformationOrigProducerInfo.size(); i<10; i++) {
            int start = 837 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, policyAddTrxTransactionInformationOrigProducerInfoCopyObject.toBytes());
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
     * Get the value of anticipatedAnnualPrem.
	 * @return the value of anticipatedAnnualPrem.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAnticipatedAnnualPrem
     */
    public Double getAnticipatedAnnualPrem()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(35, 41)));
    }
    	
    /**
     * Set the value of anticipatedAnnualPrem.
	 * @param value the new value of anticipatedAnnualPrem.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAnticipatedAnnualPrem
     */
    public void setAnticipatedAnnualPrem(Double value)
        throws CopyObjectException
    {
        validateDouble("anticipatedAnnualPrem", 6, 2, value);
        replaceBytes(35, 41, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of modalPremium.
	 * @return the value of modalPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setModalPremium
     */
    public Double getModalPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(41, 47)));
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
        replaceBytes(41, 47, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of coverageFaceAmount.
	 * @return the value of coverageFaceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageFaceAmount
     */
    public Double getCoverageFaceAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(47, 53)));
    }
    	
    /**
     * Set the value of coverageFaceAmount.
	 * @param value the new value of coverageFaceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageFaceAmount
     */
    public void setCoverageFaceAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("coverageFaceAmount", 6, 2, value);
        replaceBytes(47, 53, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of issueState.
	 * @return the value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueState
     */
    public String getIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(53, 56)).trim();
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
        replaceBytes(53, 56, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of issueDate.
	 * @return the value of issueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueDate
     */
    public Date getIssueDate()
    {
        return getDate(56, 64);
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
        setDate("issueDate", 56, 64, value);
    }
    
    /**
     * Get the value of policyStatus.
	 * @return the value of policyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyStatus
     */
    public String getPolicyStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(64, 65)).trim();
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
        replaceBytes(64, 65, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of statutoryCompanyCode.
	 * @return the value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatutoryCompanyCode
     */
    public String getStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(65, 68)).trim();
    }
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("statutoryCompanyCode", 3, value);
        replaceBytes(65, 68, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of productCode.
	 * @return the value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductCode
     */
    public String getProductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(68, 70)).trim();
    }
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductCode
     */
    public void setProductCode(String value)
        throws CopyObjectException
    {
        validateString("productCode", 2, value);
        replaceBytes(68, 70, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commissionIndicator.
	 * @return the value of commissionIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionIndicator
     */
    public String getCommissionIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(70, 71)).trim();
    }
    	
    /**
     * Set the value of commissionIndicator.
	 * @param value the new value of commissionIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionIndicator
     */
    public void setCommissionIndicator(String value)
        throws CopyObjectException
    {
        validateString("commissionIndicator", 1, value);
        replaceBytes(70, 71, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of advanceIndicator.
	 * @return the value of advanceIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceIndicator
     */
    public String getAdvanceIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(71, 72)).trim();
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
        replaceBytes(71, 72, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of billingClientNumber.
	 * @return the value of billingClientNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingClientNumber
     */
    public String getBillingClientNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(72, 87)).trim();
    }
    	
    /**
     * Set the value of billingClientNumber.
	 * @param value the new value of billingClientNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBillingClientNumber
     */
    public void setBillingClientNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("billingClientNumber", 15, value);
        replaceBytes(72, 87, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of billingFrequency.
	 * @return the value of billingFrequency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingFrequency
     */
    public String getBillingFrequency()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(87, 89)).trim();
    }
    	
    /**
     * Set the value of billingFrequency.
	 * @param value the new value of billingFrequency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBillingFrequency
     */
    public void setBillingFrequency(String value)
        throws CopyObjectException
    {
        validateString("billingFrequency", 2, value);
        replaceBytes(87, 89, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of billOptionCode.
	 * @return the value of billOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillOptionCode
     */
    public String getBillOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(89, 90)).trim();
    }
    	
    /**
     * Set the value of billOptionCode.
	 * @param value the new value of billOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBillOptionCode
     */
    public void setBillOptionCode(String value)
        throws CopyObjectException
    {
        validateString("billOptionCode", 1, value);
        replaceBytes(89, 90, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get List supporting policyAddTrxTransactionInformationBillingSkipInformation occurs.
	 * @return the list supporting policyAddTrxTransactionInformationBillingSkipInformation occurs.
	 */
    public List<PolicyAddTrxTransactionInformationBillingSkipInformation> getPolicyAddTrxTransactionInformationBillingSkipInformation() {
        return policyAddTrxTransactionInformationBillingSkipInformation;
    }
    
    /**
     * Create an new instance of PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyAddTrxTransactionInformationBillingSkipInformation createPolicyAddTrxTransactionInformationBillingSkipInformation() 
        throws CopyObjectException
    {
        PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject obj = new PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject from List supporting policyAddTrxTransactionInformationBillingSkipInformation occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyAddTrxTransactionInformationBillingSkipInformation(PolicyAddTrxTransactionInformationBillingSkipInformation value) {
        return policyAddTrxTransactionInformationBillingSkipInformation.remove(value);
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(110, 170)).trim();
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
        replaceBytes(110, 170, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(170, 230)).trim();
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
        replaceBytes(170, 230, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of issueAge.
	 * @return the value of issueAge.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueAge
     */
    public Long getIssueAge()
    {
        return new Long(convertFromHost(Converter.PACKED, 2, 0, getBytes(230, 232)));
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
        replaceBytes(230, 232, convertToHost(Converter.PACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(232, 238)).trim();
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
        replaceBytes(232, 238, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get List supporting policyAddTrxTransactionInformationProducerInfo occurs.
	 * @return the list supporting policyAddTrxTransactionInformationProducerInfo occurs.
	 */
    public List<PolicyAddTrxTransactionInformationProducerInfo> getPolicyAddTrxTransactionInformationProducerInfo() {
        return policyAddTrxTransactionInformationProducerInfo;
    }
    
    /**
     * Create an new instance of PolicyAddTrxTransactionInformationProducerInfoCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyAddTrxTransactionInformationProducerInfo createPolicyAddTrxTransactionInformationProducerInfo() 
        throws CopyObjectException
    {
        PolicyAddTrxTransactionInformationProducerInfoCopyObject obj = new PolicyAddTrxTransactionInformationProducerInfoCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyAddTrxTransactionInformationProducerInfoCopyObject from List supporting policyAddTrxTransactionInformationProducerInfo occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyAddTrxTransactionInformationProducerInfo(PolicyAddTrxTransactionInformationProducerInfo value) {
        return policyAddTrxTransactionInformationProducerInfo.remove(value);
    }
    
    /**
     * Get the value of lineOfBusinessCode.
	 * @return the value of lineOfBusinessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLineOfBusinessCode
     */
    public String getLineOfBusinessCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(518, 521)).trim();
    }
    	
    /**
     * Set the value of lineOfBusinessCode.
	 * @param value the new value of lineOfBusinessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLineOfBusinessCode
     */
    public void setLineOfBusinessCode(String value)
        throws CopyObjectException
    {
        validateString("lineOfBusinessCode", 3, value);
        replaceBytes(518, 521, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of servicingAgencyCode.
	 * @return the value of servicingAgencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgencyCode
     */
    public String getServicingAgencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(521, 527)).trim();
    }
    	
    /**
     * Set the value of servicingAgencyCode.
	 * @param value the new value of servicingAgencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgencyCode
     */
    public void setServicingAgencyCode(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("servicingAgencyCode", 6, value);
        replaceBytes(521, 527, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of servicingAgent.
	 * @return the value of servicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgent
     */
    public String getServicingAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(527, 537)).trim();
    }
    	
    /**
     * Set the value of servicingAgent.
	 * @param value the new value of servicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgent
     */
    public void setServicingAgent(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("servicingAgent", 10, value);
        replaceBytes(527, 537, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of servicingAgentProfile.
	 * @return the value of servicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgentProfile
     */
    public String getServicingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(537, 540)).trim();
    }
    	
    /**
     * Set the value of servicingAgentProfile.
	 * @param value the new value of servicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgentProfile
     */
    public void setServicingAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("servicingAgentProfile", 3, value);
        replaceBytes(537, 540, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of applicationSignedDate.
	 * @return the value of applicationSignedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplicationSignedDate
     */
    public Date getApplicationSignedDate()
    {
        return getDate(540, 548);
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
        setDate("applicationSignedDate", 540, 548, value);
    }
    
    /**
     * Get the value of totalPolicyAdvances.
	 * @return the value of totalPolicyAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalPolicyAdvances
     */
    public Double getTotalPolicyAdvances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(548, 554)));
    }
    	
    /**
     * Set the value of totalPolicyAdvances.
	 * @param value the new value of totalPolicyAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalPolicyAdvances
     */
    public void setTotalPolicyAdvances(Double value)
        throws CopyObjectException
    {
        validateDouble("totalPolicyAdvances", 6, 2, value);
        replaceBytes(548, 554, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of totalPolicyRecoupments.
	 * @return the value of totalPolicyRecoupments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalPolicyRecoupments
     */
    public Double getTotalPolicyRecoupments()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(554, 560)));
    }
    	
    /**
     * Set the value of totalPolicyRecoupments.
	 * @param value the new value of totalPolicyRecoupments.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalPolicyRecoupments
     */
    public void setTotalPolicyRecoupments(Double value)
        throws CopyObjectException
    {
        validateDouble("totalPolicyRecoupments", 6, 2, value);
        replaceBytes(554, 560, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of marketGroupCode.
	 * @return the value of marketGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMarketGroupCode
     */
    public String getMarketGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(560, 564)).trim();
    }
    	
    /**
     * Set the value of marketGroupCode.
	 * @param value the new value of marketGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMarketGroupCode
     */
    public void setMarketGroupCode(String value)
        throws CopyObjectException
    {
        validateString("marketGroupCode", 4, value);
        replaceBytes(560, 564, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of commissionMethod.
	 * @return the value of commissionMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionMethod
     */
    public String getCommissionMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(564, 565)).trim();
    }
    	
    /**
     * Set the value of commissionMethod.
	 * @param value the new value of commissionMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionMethod
     */
    public void setCommissionMethod(String value)
        throws CopyObjectException
    {
        validateString("commissionMethod", 1, value);
        replaceBytes(564, 565, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialCaseIndicator.
	 * @return the value of specialCaseIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialCaseIndicator
     */
    public String getSpecialCaseIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(565, 566)).trim();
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
        replaceBytes(565, 566, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of participationCode.
	 * @return the value of participationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setParticipationCode
     */
    public String getParticipationCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(566, 567)).trim();
    }
    	
    /**
     * Set the value of participationCode.
	 * @param value the new value of participationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getParticipationCode
     */
    public void setParticipationCode(String value)
        throws CopyObjectException
    {
        validateString("participationCode", 1, value);
        replaceBytes(566, 567, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of pensionCode.
	 * @return the value of pensionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPensionCode
     */
    public String getPensionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(567, 568)).trim();
    }
    	
    /**
     * Set the value of pensionCode.
	 * @param value the new value of pensionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPensionCode
     */
    public void setPensionCode(String value)
        throws CopyObjectException
    {
        validateString("pensionCode", 1, value);
        replaceBytes(567, 568, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of qualificationCode.
	 * @return the value of qualificationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setQualificationCode
     */
    public String getQualificationCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(568, 569)).trim();
    }
    	
    /**
     * Set the value of qualificationCode.
	 * @param value the new value of qualificationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getQualificationCode
     */
    public void setQualificationCode(String value)
        throws CopyObjectException
    {
        validateString("qualificationCode", 1, value);
        replaceBytes(568, 569, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of groupIndividualCode.
	 * @return the value of groupIndividualCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupIndividualCode
     */
    public String getGroupIndividualCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(569, 570)).trim();
    }
    	
    /**
     * Set the value of groupIndividualCode.
	 * @param value the new value of groupIndividualCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGroupIndividualCode
     */
    public void setGroupIndividualCode(String value)
        throws CopyObjectException
    {
        validateString("groupIndividualCode", 1, value);
        replaceBytes(569, 570, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of targetIndicator.
	 * @return the value of targetIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTargetIndicator
     */
    public String getTargetIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(570, 571)).trim();
    }
    	
    /**
     * Set the value of targetIndicator.
	 * @param value the new value of targetIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTargetIndicator
     */
    public void setTargetIndicator(String value)
        throws CopyObjectException
    {
        validateString("targetIndicator", 1, value);
        replaceBytes(570, 571, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of insuredSex.
	 * @return the value of insuredSex.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredSex
     */
    public String getInsuredSex()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(571, 572)).trim();
    }
    	
    /**
     * Set the value of insuredSex.
	 * @param value the new value of insuredSex.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredSex
     */
    public void setInsuredSex(String value)
        throws CopyObjectException
    {
        validateString("insuredSex", 1, value);
        replaceBytes(571, 572, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of numberOfLives.
	 * @return the value of numberOfLives.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfLives
     */
    public Long getNumberOfLives()
    {
        return new Long(convertFromHost(Converter.SPACKED, 4, 0, getBytes(572, 576)));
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
        replaceBytes(572, 576, convertToHost(Converter.SPACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of jointInd.
	 * @return the value of jointInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setJointInd
     */
    public String getJointInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(583, 584)).trim();
    }
    	
    /**
     * Set the value of jointInd.
	 * @param value the new value of jointInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getJointInd
     */
    public void setJointInd(String value)
        throws CopyObjectException
    {
        validateString("jointInd", 1, value);
        replaceBytes(583, 584, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of premiumClassCode.
	 * @return the value of premiumClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumClassCode
     */
    public String getPremiumClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(584, 585)).trim();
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
        replaceBytes(584, 585, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassCode.
	 * @return the value of specialClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCode
     */
    public String getSpecialClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(585, 587)).trim();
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
        replaceBytes(585, 587, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of replacementType.
	 * @return the value of replacementType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReplacementType
     */
    public String getReplacementType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(587, 588)).trim();
    }
    	
    /**
     * Set the value of replacementType.
	 * @param value the new value of replacementType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReplacementType
     */
    public void setReplacementType(String value)
        throws CopyObjectException
    {
        validateString("replacementType", 1, value);
        replaceBytes(587, 588, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of coverageQualifier.
	 * @return the value of coverageQualifier.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageQualifier
     */
    public String getCoverageQualifier()
    {
        return convertFromHost(Converter.ALPHANUM, 40, 0, getBytes(588, 628)).trim();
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
        replaceBytes(588, 628, convertToHost(Converter.ALPHANUM, 40, 0, value));
    }
    
    /**
     * Get the value of cqFormatMethod.
	 * @return the value of cqFormatMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCqFormatMethod
     */
    public String getCqFormatMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(627, 628)).trim();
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
        replaceBytes(627, 628, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nonStandardInd.
	 * @return the value of nonStandardInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonStandardInd
     */
    public String getNonStandardInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(628, 629)).trim();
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
        replaceBytes(628, 629, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nonStandardPremium.
	 * @return the value of nonStandardPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonStandardPremium
     */
    public Double getNonStandardPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(629, 635)));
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
        replaceBytes(629, 635, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of specialClassCommissionCode.
	 * @return the value of specialClassCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCommissionCode
     */
    public String getSpecialClassCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(635, 636)).trim();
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
        replaceBytes(635, 636, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassPremium.
	 * @return the value of specialClassPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassPremium
     */
    public Double getSpecialClassPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(636, 642)));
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
        replaceBytes(636, 642, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of ratingFactorCommissionCode.
	 * @return the value of ratingFactorCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorCommissionCode
     */
    public String getRatingFactorCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(642, 643)).trim();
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
        replaceBytes(642, 643, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ratingFactorPremium.
	 * @return the value of ratingFactorPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorPremium
     */
    public Double getRatingFactorPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(643, 649)));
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
        replaceBytes(643, 649, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get List supporting policyAddTrxTransactionInformationFlatExtraCommissionCode occurs.
	 * @return the list supporting policyAddTrxTransactionInformationFlatExtraCommissionCode occurs.
	 */
    public List<PolicyAddTrxTransactionInformationFlatExtraCommissionCode> getPolicyAddTrxTransactionInformationFlatExtraCommissionCode() {
        return policyAddTrxTransactionInformationFlatExtraCommissionCode;
    }
    
    /**
     * Create an new instance of PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyAddTrxTransactionInformationFlatExtraCommissionCode createPolicyAddTrxTransactionInformationFlatExtraCommissionCode() 
        throws CopyObjectException
    {
        PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject obj = new PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject from List supporting policyAddTrxTransactionInformationFlatExtraCommissionCode occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyAddTrxTransactionInformationFlatExtraCommissionCode(PolicyAddTrxTransactionInformationFlatExtraCommissionCode value) {
        return policyAddTrxTransactionInformationFlatExtraCommissionCode.remove(value);
    }
    
    /**
     * Get the value of flatExtraPremium.
	 * @return the value of flatExtraPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFlatExtraPremium
     */
    public Double getFlatExtraPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(655, 661)));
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
        replaceBytes(655, 661, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of paidToDate.
	 * @return the value of paidToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidToDate
     */
    public Date getPaidToDate()
    {
        return getDate(661, 669);
    }
    	
    /**
     * Set the value of paidToDate.
	 * @param value the new value of paidToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidToDate
     */
    public void setPaidToDate(Date value)
        throws CopyObjectException
    {
        setDate("paidToDate", 661, 669, value);
    }
    
    /**
     * Get the value of underwritingStatusCode.
	 * @return the value of underwritingStatusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUnderwritingStatusCode
     */
    public String getUnderwritingStatusCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(669, 671)).trim();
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
        replaceBytes(669, 671, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of agentConflictOverrideInd.
	 * @return the value of agentConflictOverrideInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentConflictOverrideInd
     */
    public String getAgentConflictOverrideInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(671, 672)).trim();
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
        replaceBytes(671, 672, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of deleteOriginationCode.
	 * @return the value of deleteOriginationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDeleteOriginationCode
     */
    public String getDeleteOriginationCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(672, 673)).trim();
    }
    	
    /**
     * Set the value of deleteOriginationCode.
	 * @param value the new value of deleteOriginationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDeleteOriginationCode
     */
    public void setDeleteOriginationCode(String value)
        throws CopyObjectException
    {
        validateString("deleteOriginationCode", 1, value);
        replaceBytes(672, 673, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of residentState.
	 * @return the value of residentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResidentState
     */
    public String getResidentState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(673, 676)).trim();
    }
    	
    /**
     * Set the value of residentState.
	 * @param value the new value of residentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getResidentState
     */
    public void setResidentState(String value)
        throws CopyObjectException
    {
        validateString("residentState", 3, value);
        replaceBytes(673, 676, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of issueCounty.
	 * @return the value of issueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueCounty
     */
    public String getIssueCounty()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(676, 682)).trim();
    }
    	
    /**
     * Set the value of issueCounty.
	 * @param value the new value of issueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueCounty
     */
    public void setIssueCounty(String value)
        throws CopyObjectException
    {
        validateString("issueCounty", 6, value);
        replaceBytes(676, 682, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of adminPolicyNumber.
	 * @return the value of adminPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdminPolicyNumber
     */
    public String getAdminPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(682, 697)).trim();
    }
    	
    /**
     * Set the value of adminPolicyNumber.
	 * @param value the new value of adminPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdminPolicyNumber
     */
    public void setAdminPolicyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("adminPolicyNumber", 15, value);
        replaceBytes(682, 697, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of planEffectiveDate.
	 * @return the value of planEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanEffectiveDate
     */
    public Date getPlanEffectiveDate()
    {
        return getDate(697, 705);
    }
    	
    /**
     * Set the value of planEffectiveDate.
	 * @param value the new value of planEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanEffectiveDate
     */
    public void setPlanEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("planEffectiveDate", 697, 705, value);
    }
    
    /**
     * Get the value of underwritingAcceptDate.
	 * @return the value of underwritingAcceptDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUnderwritingAcceptDate
     */
    public Date getUnderwritingAcceptDate()
    {
        return getDate(705, 713);
    }
    	
    /**
     * Set the value of underwritingAcceptDate.
	 * @param value the new value of underwritingAcceptDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUnderwritingAcceptDate
     */
    public void setUnderwritingAcceptDate(Date value)
        throws CopyObjectException
    {
        setDate("underwritingAcceptDate", 705, 713, value);
    }
    
    /**
     * Get the value of planName.
	 * @return the value of planName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanName
     */
    public String getPlanName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(713, 793)).trim();
    }
    	
    /**
     * Set the value of planName.
	 * @param value the new value of planName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanName
     */
    public void setPlanName(String value)
        throws CopyObjectException
    {
        validateString("planName", 80, value);
        replaceBytes(713, 793, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of admnClassCode.
	 * @return the value of admnClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdmnClassCode
     */
    public String getAdmnClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(793, 795)).trim();
    }
    	
    /**
     * Set the value of admnClassCode.
	 * @param value the new value of admnClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdmnClassCode
     */
    public void setAdmnClassCode(String value)
        throws CopyObjectException
    {
        validateString("admnClassCode", 2, value);
        replaceBytes(793, 795, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of insuredDob.
	 * @return the value of insuredDob.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDob
     */
    public Date getInsuredDob()
    {
        return getDate(795, 803);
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
        setDate("insuredDob", 795, 803, value);
    }
    
    /**
     * Get the value of signingAgent.
	 * @return the value of signingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSigningAgent
     */
    public String getSigningAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(803, 813)).trim();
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
        replaceBytes(803, 813, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of planId.
	 * @return the value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanId
     */
    public String getPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(813, 828)).trim();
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
        replaceBytes(813, 828, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of concurrencyCode.
	 * @return the value of concurrencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setConcurrencyCode
     */
    public String getConcurrencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(828, 830)).trim();
    }
    	
    /**
     * Set the value of concurrencyCode.
	 * @param value the new value of concurrencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getConcurrencyCode
     */
    public void setConcurrencyCode(String value)
        throws CopyObjectException
    {
        validateString("concurrencyCode", 2, value);
        replaceBytes(828, 830, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of adminCompanyCode.
	 * @return the value of adminCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdminCompanyCode
     */
    public String getAdminCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(830, 833)).trim();
    }
    	
    /**
     * Set the value of adminCompanyCode.
	 * @param value the new value of adminCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdminCompanyCode
     */
    public void setAdminCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("adminCompanyCode", 3, value);
        replaceBytes(830, 833, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of commOptionCode.
	 * @return the value of commOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommOptionCode
     */
    public String getCommOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(833, 837)).trim();
    }
    	
    /**
     * Set the value of commOptionCode.
	 * @param value the new value of commOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommOptionCode
     */
    public void setCommOptionCode(String value)
        throws CopyObjectException
    {
        validateString("commOptionCode", 4, value);
        replaceBytes(833, 837, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get List supporting policyAddTrxTransactionInformationOrigProducerInfo occurs.
	 * @return the list supporting policyAddTrxTransactionInformationOrigProducerInfo occurs.
	 */
    public List<PolicyAddTrxTransactionInformationOrigProducerInfo> getPolicyAddTrxTransactionInformationOrigProducerInfo() {
        return policyAddTrxTransactionInformationOrigProducerInfo;
    }
    
    /**
     * Create an new instance of PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyAddTrxTransactionInformationOrigProducerInfo createPolicyAddTrxTransactionInformationOrigProducerInfo() 
        throws CopyObjectException
    {
        PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject obj = new PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject from List supporting policyAddTrxTransactionInformationOrigProducerInfo occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyAddTrxTransactionInformationOrigProducerInfo(PolicyAddTrxTransactionInformationOrigProducerInfo value) {
        return policyAddTrxTransactionInformationOrigProducerInfo.remove(value);
    }
    
    /**
     * Get the value of originalBdc.
	 * @return the value of originalBdc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalBdc
     */
    public String getOriginalBdc()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(967, 977)).trim();
    }
    	
    /**
     * Set the value of originalBdc.
	 * @param value the new value of originalBdc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalBdc
     */
    public void setOriginalBdc(String value)
        throws CopyObjectException
    {
        validateString("originalBdc", 10, value);
        replaceBytes(967, 977, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of currentBdc.
	 * @return the value of currentBdc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCurrentBdc
     */
    public String getCurrentBdc()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(977, 987)).trim();
    }
    	
    /**
     * Set the value of currentBdc.
	 * @param value the new value of currentBdc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCurrentBdc
     */
    public void setCurrentBdc(String value)
        throws CopyObjectException
    {
        validateString("currentBdc", 10, value);
        replaceBytes(977, 987, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of pcrHoRecvdDate.
	 * @return the value of pcrHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrHoRecvdDate
     */
    public Date getPcrHoRecvdDate()
    {
        return getDate(987, 995);
    }
    	
    /**
     * Set the value of pcrHoRecvdDate.
	 * @param value the new value of pcrHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPcrHoRecvdDate
     */
    public void setPcrHoRecvdDate(Date value)
        throws CopyObjectException
    {
        setDate("pcrHoRecvdDate", 987, 995, value);
    }
    
    /**
     * Get the value of pcrApplnState.
	 * @return the value of pcrApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrApplnState
     */
    public String getPcrApplnState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(995, 998)).trim();
    }
    	
    /**
     * Set the value of pcrApplnState.
	 * @param value the new value of pcrApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPcrApplnState
     */
    public void setPcrApplnState(String value)
        throws CopyObjectException
    {
        validateString("pcrApplnState", 3, value);
        replaceBytes(995, 998, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of pcrDeliveryState.
	 * @return the value of pcrDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrDeliveryState
     */
    public String getPcrDeliveryState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(998, 1001)).trim();
    }
    	
    /**
     * Set the value of pcrDeliveryState.
	 * @param value the new value of pcrDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPcrDeliveryState
     */
    public void setPcrDeliveryState(String value)
        throws CopyObjectException
    {
        validateString("pcrDeliveryState", 3, value);
        replaceBytes(998, 1001, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of b4Code.
	 * @return the value of b4Code.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setB4Code
     */
    public String getB4Code()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(1001, 1005)).trim();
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
        replaceBytes(1001, 1005, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of fyCommFactor.
	 * @return the value of fyCommFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFyCommFactor
     */
    public Double getFyCommFactor()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(1005, 1008)));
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
        replaceBytes(1005, 1008, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of rnCommFactor.
	 * @return the value of rnCommFactor.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRnCommFactor
     */
    public Double getRnCommFactor()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(1008, 1011)));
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
        replaceBytes(1008, 1011, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of thirdPartyAgent.
	 * @return the value of thirdPartyAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setThirdPartyAgent
     */
    public String getThirdPartyAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1011, 1021)).trim();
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
        replaceBytes(1011, 1021, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of thirdPartyProfile.
	 * @return the value of thirdPartyProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setThirdPartyProfile
     */
    public String getThirdPartyProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(1021, 1024)).trim();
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
        replaceBytes(1021, 1024, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getPolicyAddTrxTransactionInformationBillingSkipInformation(), e);
        validate(getPolicyAddTrxTransactionInformationProducerInfo(), e);
        validate(getPolicyAddTrxTransactionInformationFlatExtraCommissionCode(), e);
        validate(getPolicyAddTrxTransactionInformationOrigProducerInfo(), e);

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
        addDetail(prefix, "AnticipatedAnnualPrem", detailList);
        addDetail(prefix, "ModalPremium", detailList);
        addDetail(prefix, "CoverageFaceAmount", detailList);
        addDetail(prefix, "IssueState", detailList);
        addDetail(prefix, "IssueDate", detailList);
        addDetail(prefix, "PolicyStatus", detailList);
        addDetail(prefix, "StatutoryCompanyCode", detailList);
        addDetail(prefix, "ProductCode", detailList);
        addDetail(prefix, "CommissionIndicator", detailList);
        addDetail(prefix, "AdvanceIndicator", detailList);
        addDetail(prefix, "BillingClientNumber", detailList);
        addDetail(prefix, "BillingFrequency", detailList);
        addDetail(prefix, "BillOptionCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyAddTrxTransactionInformationBillingSkipInformation", getPolicyAddTrxTransactionInformationBillingSkipInformation()));
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "IssueAge", detailList);
        addDetail(prefix, "CoveragePlanCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyAddTrxTransactionInformationProducerInfo", getPolicyAddTrxTransactionInformationProducerInfo()));
        addDetail(prefix, "LineOfBusinessCode", detailList);
        addDetail(prefix, "ServicingAgencyCode", detailList);
        addDetail(prefix, "ServicingAgent", detailList);
        addDetail(prefix, "ServicingAgentProfile", detailList);
        addDetail(prefix, "ApplicationSignedDate", detailList);
        addDetail(prefix, "TotalPolicyAdvances", detailList);
        addDetail(prefix, "TotalPolicyRecoupments", detailList);
        addDetail(prefix, "MarketGroupCode", detailList);
        addDetail(prefix, "CommissionMethod", detailList);
        addDetail(prefix, "SpecialCaseIndicator", detailList);
        addDetail(prefix, "ParticipationCode", detailList);
        addDetail(prefix, "PensionCode", detailList);
        addDetail(prefix, "QualificationCode", detailList);
        addDetail(prefix, "GroupIndividualCode", detailList);
        addDetail(prefix, "TargetIndicator", detailList);
        addDetail(prefix, "InsuredSex", detailList);
        addDetail(prefix, "NumberOfLives", detailList);
        addDetail(prefix, "JointInd", detailList);
        addDetail(prefix, "PremiumClassCode", detailList);
        addDetail(prefix, "SpecialClassCode", detailList);
        addDetail(prefix, "ReplacementType", detailList);
        addDetail(prefix, "CoverageQualifier", detailList);
        addDetail(prefix, "NonStandardInd", detailList);
        addDetail(prefix, "NonStandardPremium", detailList);
        addDetail(prefix, "SpecialClassCommissionCode", detailList);
        addDetail(prefix, "SpecialClassPremium", detailList);
        addDetail(prefix, "RatingFactorCommissionCode", detailList);
        addDetail(prefix, "RatingFactorPremium", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyAddTrxTransactionInformationFlatExtraCommissionCode", getPolicyAddTrxTransactionInformationFlatExtraCommissionCode()));
        addDetail(prefix, "FlatExtraPremium", detailList);
        addDetail(prefix, "PaidToDate", detailList);
        addDetail(prefix, "UnderwritingStatusCode", detailList);
        addDetail(prefix, "AgentConflictOverrideInd", detailList);
        addDetail(prefix, "DeleteOriginationCode", detailList);
        addDetail(prefix, "ResidentState", detailList);
        addDetail(prefix, "IssueCounty", detailList);
        addDetail(prefix, "AdminPolicyNumber", detailList);
        addDetail(prefix, "PlanEffectiveDate", detailList);
        addDetail(prefix, "UnderwritingAcceptDate", detailList);
        addDetail(prefix, "PlanName", detailList);
        addDetail(prefix, "AdmnClassCode", detailList);
        addDetail(prefix, "InsuredDob", detailList);
        addDetail(prefix, "SigningAgent", detailList);
        addDetail(prefix, "PlanId", detailList);
        addDetail(prefix, "ConcurrencyCode", detailList);
        addDetail(prefix, "AdminCompanyCode", detailList);
        addDetail(prefix, "CommOptionCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyAddTrxTransactionInformationOrigProducerInfo", getPolicyAddTrxTransactionInformationOrigProducerInfo()));
        addDetail(prefix, "OriginalBdc", detailList);
        addDetail(prefix, "CurrentBdc", detailList);
        addDetail(prefix, "PcrHoRecvdDate", detailList);
        addDetail(prefix, "PcrApplnState", detailList);
        addDetail(prefix, "PcrDeliveryState", detailList);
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
        builder.append("AnticipatedAnnualPrem", getAnticipatedAnnualPrem());
        builder.append("ModalPremium", getModalPremium());
        builder.append("CoverageFaceAmount", getCoverageFaceAmount());
        builder.append("IssueState", getIssueState());
        builder.append("IssueDate", getIssueDate());
        builder.append("PolicyStatus", getPolicyStatus());
        builder.append("StatutoryCompanyCode", getStatutoryCompanyCode());
        builder.append("ProductCode", getProductCode());
        builder.append("CommissionIndicator", getCommissionIndicator());
        builder.append("AdvanceIndicator", getAdvanceIndicator());
        builder.append("BillingClientNumber", getBillingClientNumber());
        builder.append("BillingFrequency", getBillingFrequency());
        builder.append("BillOptionCode", getBillOptionCode());
        builder.append("PolicyAddTrxTransactionInformationBillingSkipInformation", getPolicyAddTrxTransactionInformationBillingSkipInformation());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("IssueAge", getIssueAge());
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("PolicyAddTrxTransactionInformationProducerInfo", getPolicyAddTrxTransactionInformationProducerInfo());
        builder.append("LineOfBusinessCode", getLineOfBusinessCode());
        builder.append("ServicingAgencyCode", getServicingAgencyCode());
        builder.append("ServicingAgent", getServicingAgent());
        builder.append("ServicingAgentProfile", getServicingAgentProfile());
        builder.append("ApplicationSignedDate", getApplicationSignedDate());
        builder.append("TotalPolicyAdvances", getTotalPolicyAdvances());
        builder.append("TotalPolicyRecoupments", getTotalPolicyRecoupments());
        builder.append("MarketGroupCode", getMarketGroupCode());
        builder.append("CommissionMethod", getCommissionMethod());
        builder.append("SpecialCaseIndicator", getSpecialCaseIndicator());
        builder.append("ParticipationCode", getParticipationCode());
        builder.append("PensionCode", getPensionCode());
        builder.append("QualificationCode", getQualificationCode());
        builder.append("GroupIndividualCode", getGroupIndividualCode());
        builder.append("TargetIndicator", getTargetIndicator());
        builder.append("InsuredSex", getInsuredSex());
        builder.append("NumberOfLives", getNumberOfLives());
        builder.append("JointInd", getJointInd());
        builder.append("PremiumClassCode", getPremiumClassCode());
        builder.append("SpecialClassCode", getSpecialClassCode());
        builder.append("ReplacementType", getReplacementType());
        builder.append("CoverageQualifier", getCoverageQualifier());
        builder.append("CqFormatMethod", getCqFormatMethod());
        builder.append("NonStandardInd", getNonStandardInd());
        builder.append("NonStandardPremium", getNonStandardPremium());
        builder.append("SpecialClassCommissionCode", getSpecialClassCommissionCode());
        builder.append("SpecialClassPremium", getSpecialClassPremium());
        builder.append("RatingFactorCommissionCode", getRatingFactorCommissionCode());
        builder.append("RatingFactorPremium", getRatingFactorPremium());
        builder.append("PolicyAddTrxTransactionInformationFlatExtraCommissionCode", getPolicyAddTrxTransactionInformationFlatExtraCommissionCode());
        builder.append("FlatExtraPremium", getFlatExtraPremium());
        builder.append("PaidToDate", getPaidToDate());
        builder.append("UnderwritingStatusCode", getUnderwritingStatusCode());
        builder.append("AgentConflictOverrideInd", getAgentConflictOverrideInd());
        builder.append("DeleteOriginationCode", getDeleteOriginationCode());
        builder.append("ResidentState", getResidentState());
        builder.append("IssueCounty", getIssueCounty());
        builder.append("AdminPolicyNumber", getAdminPolicyNumber());
        builder.append("PlanEffectiveDate", getPlanEffectiveDate());
        builder.append("UnderwritingAcceptDate", getUnderwritingAcceptDate());
        builder.append("PlanName", getPlanName());
        builder.append("AdmnClassCode", getAdmnClassCode());
        builder.append("InsuredDob", getInsuredDob());
        builder.append("SigningAgent", getSigningAgent());
        builder.append("PlanId", getPlanId());
        builder.append("ConcurrencyCode", getConcurrencyCode());
        builder.append("AdminCompanyCode", getAdminCompanyCode());
        builder.append("CommOptionCode", getCommOptionCode());
        builder.append("PolicyAddTrxTransactionInformationOrigProducerInfo", getPolicyAddTrxTransactionInformationOrigProducerInfo());
        builder.append("OriginalBdc", getOriginalBdc());
        builder.append("CurrentBdc", getCurrentBdc());
        builder.append("PcrHoRecvdDate", getPcrHoRecvdDate());
        builder.append("PcrApplnState", getPcrApplnState());
        builder.append("PcrDeliveryState", getPcrDeliveryState());
        builder.append("B4Code", getB4Code());
        builder.append("FyCommFactor", getFyCommFactor());
        builder.append("RnCommFactor", getRnCommFactor());
        builder.append("ThirdPartyAgent", getThirdPartyAgent());
        builder.append("ThirdPartyProfile", getThirdPartyProfile());
        return builder.toString();
	}
}
