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

import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionBillingSkipInformation;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionFirstYearPremiums;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionRenewalPremiums;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoArea;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionOriginalLevel1Info;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionFlatExtraCommissionCode;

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
 *  Copy Object class that represents copybook CXGDOPCI.
 */
public class PolicyCommissionCopyObject
    extends CopyObject 
    implements PolicyCommission 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support PolicyCommissionBillingSkipInformation occurs. */
    private List<PolicyCommissionBillingSkipInformation> policyCommissionBillingSkipInformation;
    
    /** Object to support PolicyCommissionFirstYearPremiums external group. */
    private PolicyCommissionFirstYearPremiumsCopyObject policyCommissionFirstYearPremiumsCopyObject;
    
    /** Object to support PolicyCommissionRenewalPremiums external group. */
    private PolicyCommissionRenewalPremiumsCopyObject policyCommissionRenewalPremiumsCopyObject;
  
    /** List to support PolicyCommissionSequenceCapLimitsInfoArea occurs. */
    private List<PolicyCommissionSequenceCapLimitsInfoArea> policyCommissionSequenceCapLimitsInfoArea;
  
    /** List to support PolicyCommissionOriginalLevel1Info occurs. */
    private List<PolicyCommissionOriginalLevel1Info> policyCommissionOriginalLevel1Info;
  
    /** List to support PolicyCommissionFlatExtraCommissionCode occurs. */
    private List<PolicyCommissionFlatExtraCommissionCode> policyCommissionFlatExtraCommissionCode;

    /**
	 * Default PolicyCommissionCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyCommissionCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[3151];
        try {
            setCompanyCode("");
            setPolicyNumber("");
            setLastChangeOperator("");
            setLastChangeDate(null);
            setPolicyEffectiveDate(null);
            setPcrStatus("");
            setPcrStatusDate(null);
            setPolicyIssueDate(null);
            setInitialPremEffDate(null);
            setLastFinActivityDate(null);
            setLastNonFinActivityDate(null);
            setSystemSourceCode("");
            setStatutoryCompanyCode("");
            setProductPrefix("");
            setProductSuffix("");
            setPolicyDuration(new Long(0));
            setPolicyStatus("");
            setBillingClientNumber("");
            setBillOptionCode("");
            setBillingFrequency("");
            policyCommissionBillingSkipInformation = new FixedSizeArrayList<PolicyCommissionBillingSkipInformation>(2);
            PolicyCommissionBillingSkipInformationCopyObject policyCommissionBillingSkipInformationCopyObject = new PolicyCommissionBillingSkipInformationCopyObject();
            for (int i=0; i<2; i++) {
                int start = 111 + (i * 10);
                int end = start + 10;
                replaceBytes(start, end, policyCommissionBillingSkipInformationCopyObject.toBytes());
            }
            setCoveragePlanCode("");
            setAdvanceIndicator("");
            setRestrictionCode("");
            setAbcIndicator("");
            setIssueAge(new Long(0));
            setIssueState("");
            setInsuredLastName("");
            setMaximumAdvanceAmount(new Double(0.0));
            setAdvanceBalanceAmount(new Double(0.0));
            setProductType("");
            setNumberOfLives(new Long(0));
            setAcmicLicenseVerifySw("");
            setAdminCompanyCode("");
            setAnticipatedAnnualPrem(new Double(0.0));
            setModalPremium(new Double(0.0));
            policyCommissionFirstYearPremiumsCopyObject = new PolicyCommissionFirstYearPremiumsCopyObject();
            replaceBytes(223, 271, policyCommissionFirstYearPremiumsCopyObject.toBytes());
            policyCommissionRenewalPremiumsCopyObject = new PolicyCommissionRenewalPremiumsCopyObject();
            replaceBytes(271, 319, policyCommissionRenewalPremiumsCopyObject.toBytes());
            setCoiBasis(new Double(0.0));
            setCurrentYearAdvanceBalance(new Double(0.0));
            setMaxAdvanceBasisToDate(new Double(0.0));
            setUserArea1("");
            setUserArea2("");
            setMaximumSequenceNumber(new Long(0));
            policyCommissionSequenceCapLimitsInfoArea = new FixedSizeArrayList<PolicyCommissionSequenceCapLimitsInfoArea>(40);
            PolicyCommissionSequenceCapLimitsInfoAreaCopyObject policyCommissionSequenceCapLimitsInfoAreaCopyObject = new PolicyCommissionSequenceCapLimitsInfoAreaCopyObject();
            for (int i=0; i<40; i++) {
                int start = 459 + (i * 52);
                int end = start + 52;
                replaceBytes(start, end, policyCommissionSequenceCapLimitsInfoAreaCopyObject.toBytes());
            }
            setBusinessCode(new Long(0));
            setRestrictionEffectiveDate(null);
            setLineOfBusinessCode("");
            setServicingAgencyCode("");
            setServicingAgent("");
            setServicingAgentProfile("");
            setApplicationSignedDate(null);
            setAbcEffectiveDate(null);
            policyCommissionOriginalLevel1Info = new FixedSizeArrayList<PolicyCommissionOriginalLevel1Info>(10);
            PolicyCommissionOriginalLevel1InfoCopyObject policyCommissionOriginalLevel1InfoCopyObject = new PolicyCommissionOriginalLevel1InfoCopyObject();
            for (int i=0; i<10; i++) {
                int start = 2587 + (i * 13);
                int end = start + 13;
                replaceBytes(start, end, policyCommissionOriginalLevel1InfoCopyObject.toBytes());
            }
            setNetCommissionInd("");
            setNetCommEligibilityDate(null);
            setRetainedCommBalance(new Double(0.0));
            setMarketGroupCode("");
            setBillingIndicator("");
            setCommissionMethod("");
            setFileCode(new Long(0));
            setEarliestRecoupmentDate(null);
            setPolicyAnniversaryDate(null);
            setHistoryControlDate(null);
            setPremiumClassCode("");
            setInsuredSex("");
            setTargetIndicator("");
            setCoverageCounter(new Long(0));
            setJointInd("");
            replaceBytes(2771, 2772, convertToHost(Converter.ALPHANUM, 1, 0, ""));
            setFaceAmount(new Double(0.0));
            setPensionCode("");
            setParticipationCode("");
            setQualificationCode("");
            setGroupIndCode("");
            setSpecialCaseIndicator("");
            setPremiumIndicator("");
            setSpecialClassCode("");
            setReplacementType("");
            setCommissionEndDate(null);
            setNonStandardInd("");
            setNonStandardPremium(new Double(0.0));
            setSpecialClassCommissionCode("");
            setSpecialClassPremium(new Double(0.0));
            setRatingFactorCommissionCode("");
            setRatingFactorPremium(new Double(0.0));
            policyCommissionFlatExtraCommissionCode = new FixedSizeArrayList<PolicyCommissionFlatExtraCommissionCode>(6);
            PolicyCommissionFlatExtraCommissionCodeCopyObject policyCommissionFlatExtraCommissionCodeCopyObject = new PolicyCommissionFlatExtraCommissionCodeCopyObject();
            for (int i=0; i<6; i++) {
                int start = 2816 + (i * 1);
                int end = start + 1;
                replaceBytes(start, end, policyCommissionFlatExtraCommissionCodeCopyObject.toBytes());
            }
            setFlatExtraPremium(new Double(0.0));
            setPaidToDate(null);
            setUnderwritingStatusCode("");
            setAbcValuationMethod("");
            setLastAbcValuationDate(null);
            setNextAbcValuationDate(null);
            setResidentState("");
            setIssueCounty("");
            setArchiveDate(null);
            setGroupFirstPolNum("");
            setNextProducerGroupCtr(new Long(0));
            setTradePartnerIdNum("");
            setClearinghouseName("");
            setPlanEffectiveDate(null);
            setUnderwritingAcceptDate(null);
            setPlanName("");
            setCommissionOptionCode("");
            setAdmnClassCode("");
            //Start of redefined group, redefines are bypassed
            setInsuredDobYyyy("");
            setInsuredDobMm("");
            setInsuredDobDd("");
            setPlanId("");
            setHighWaterMark("");
            setOriginalSigningAgent("");
            setHighWaterPremAmount(new Double(0.0));
            setAnnualAccumPrem(new Double(0.0));
            setConcurrencyCode("");
            setTimeStamp("");
            setPcrHoRecvdDate(null);
            setPcrApplnState("");
            setPcrDeliveryState("");
            setOriginalBdc("");
            setCurrentBdc("");
            setTrxPendingInd("");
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
            setPcrStatus(getDefaultString("pcrStatus", PolicyCommission.class));
            setPolicyStatus(getDefaultString("policyStatus", PolicyCommission.class));
            setBillingFrequency(getDefaultString("billingFrequency", PolicyCommission.class));
            //bypass occurs group policyCommissionBillingSkipInformation
            setRestrictionCode(getDefaultString("restrictionCode", PolicyCommission.class));
            setIssueState(getDefaultString("issueState", PolicyCommission.class));
            setAdminCompanyCode(getDefaultString("adminCompanyCode", PolicyCommission.class));
            policyCommissionFirstYearPremiumsCopyObject.init(userContext);
            replaceBytes(223, 271, policyCommissionFirstYearPremiumsCopyObject.toBytes());
            policyCommissionRenewalPremiumsCopyObject.init(userContext);
            replaceBytes(271, 319, policyCommissionRenewalPremiumsCopyObject.toBytes());
            //bypass occurs group policyCommissionSequenceCapLimitsInfoArea
            setLineOfBusinessCode(getDefaultString("lineOfBusinessCode", PolicyCommission.class));
            //bypass occurs group policyCommissionOriginalLevel1Info
            setBillingIndicator(getDefaultString("billingIndicator", PolicyCommission.class));
            setCommissionMethod(getDefaultString("commissionMethod", PolicyCommission.class));
            setInsuredSex(getDefaultString("insuredSex", PolicyCommission.class));
            setPensionCode(getDefaultString("pensionCode", PolicyCommission.class));
            setParticipationCode(getDefaultString("participationCode", PolicyCommission.class));
            setQualificationCode(getDefaultString("qualificationCode", PolicyCommission.class));
            setGroupIndCode(getDefaultString("groupIndCode", PolicyCommission.class));
            setPremiumIndicator(getDefaultString("premiumIndicator", PolicyCommission.class));
            setNonStandardInd(getDefaultString("nonStandardInd", PolicyCommission.class));
            //bypass occurs group policyCommissionFlatExtraCommissionCode
            setUnderwritingStatusCode(getDefaultString("underwritingStatusCode", PolicyCommission.class));
            setResidentState(getDefaultString("residentState", PolicyCommission.class));
            setCommissionOptionCode(getDefaultString("commissionOptionCode", PolicyCommission.class));
            setPcrApplnState(getDefaultString("pcrApplnState", PolicyCommission.class));
            setPcrDeliveryState(getDefaultString("pcrDeliveryState", PolicyCommission.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PolicyCommissionCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyCommissionCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 3151)
            throw new CopyObjectException("Invalid length for PolicyCommission copybook, length must be less than 3151 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        policyCommissionBillingSkipInformation = new FixedSizeArrayList<PolicyCommissionBillingSkipInformation>(2);
        for (int i=0; i<2; i++) {
            int start = 111 + (i * 10);
            int end = start + 10;
            PolicyCommissionBillingSkipInformationCopyObject policyCommissionBillingSkipInformationCopyObject = new PolicyCommissionBillingSkipInformationCopyObject(userContext, getBytes(start, end));
            if (policyCommissionBillingSkipInformationCopyObject.isPolicyCommissionBillingSkipInformationPopulated())
                policyCommissionBillingSkipInformation.add(policyCommissionBillingSkipInformationCopyObject);
            else
                break;
        }
        policyCommissionFirstYearPremiumsCopyObject = new PolicyCommissionFirstYearPremiumsCopyObject(userContext, getBytes(223, 271));
        policyCommissionRenewalPremiumsCopyObject = new PolicyCommissionRenewalPremiumsCopyObject(userContext, getBytes(271, 319));
        policyCommissionSequenceCapLimitsInfoArea = new FixedSizeArrayList<PolicyCommissionSequenceCapLimitsInfoArea>(40);
        for (int i=0; i<40; i++) {
            int start = 459 + (i * 52);
            int end = start + 52;
            PolicyCommissionSequenceCapLimitsInfoAreaCopyObject policyCommissionSequenceCapLimitsInfoAreaCopyObject = new PolicyCommissionSequenceCapLimitsInfoAreaCopyObject(userContext, getBytes(start, end));
            if (policyCommissionSequenceCapLimitsInfoAreaCopyObject.isPolicyCommissionSequenceCapLimitsInfoAreaPopulated())
                policyCommissionSequenceCapLimitsInfoArea.add(policyCommissionSequenceCapLimitsInfoAreaCopyObject);
            else
                break;
        }
        policyCommissionOriginalLevel1Info = new FixedSizeArrayList<PolicyCommissionOriginalLevel1Info>(10);
        for (int i=0; i<10; i++) {
            int start = 2587 + (i * 13);
            int end = start + 13;
            PolicyCommissionOriginalLevel1InfoCopyObject policyCommissionOriginalLevel1InfoCopyObject = new PolicyCommissionOriginalLevel1InfoCopyObject(userContext, getBytes(start, end));
            if (policyCommissionOriginalLevel1InfoCopyObject.isPolicyCommissionOriginalLevel1InfoPopulated())
                policyCommissionOriginalLevel1Info.add(policyCommissionOriginalLevel1InfoCopyObject);
            else
                break;
        }
        policyCommissionFlatExtraCommissionCode = new FixedSizeArrayList<PolicyCommissionFlatExtraCommissionCode>(6);
        for (int i=0; i<6; i++) {
            int start = 2816 + (i * 1);
            int end = start + 1;
            PolicyCommissionFlatExtraCommissionCodeCopyObject policyCommissionFlatExtraCommissionCodeCopyObject = new PolicyCommissionFlatExtraCommissionCodeCopyObject(userContext, getBytes(start, end));
            if (policyCommissionFlatExtraCommissionCodeCopyObject.isPolicyCommissionFlatExtraCommissionCodePopulated())
                policyCommissionFlatExtraCommissionCode.add(policyCommissionFlatExtraCommissionCodeCopyObject);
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
		return "CXGDOPCI";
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
        for (int i=0; i<policyCommissionBillingSkipInformation.size(); i++) {
            int start = 111 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, ((PolicyCommissionBillingSkipInformationCopyObject)policyCommissionBillingSkipInformation.get(i)).toBytes());
        }
        
        PolicyCommissionBillingSkipInformationCopyObject policyCommissionBillingSkipInformationCopyObject = new PolicyCommissionBillingSkipInformationCopyObject();
        for (int i=policyCommissionBillingSkipInformation.size(); i<2; i++) {
            int start = 111 + (i * 10);
            int end = start + 10;
            replaceBytes(start, end, policyCommissionBillingSkipInformationCopyObject.toBytes());
        }
        replaceBytes(223, 271, policyCommissionFirstYearPremiumsCopyObject.toBytes());
        replaceBytes(271, 319, policyCommissionRenewalPremiumsCopyObject.toBytes());
        for (int i=0; i<policyCommissionSequenceCapLimitsInfoArea.size(); i++) {
            int start = 459 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, ((PolicyCommissionSequenceCapLimitsInfoAreaCopyObject)policyCommissionSequenceCapLimitsInfoArea.get(i)).toBytes());
        }
        
        PolicyCommissionSequenceCapLimitsInfoAreaCopyObject policyCommissionSequenceCapLimitsInfoAreaCopyObject = new PolicyCommissionSequenceCapLimitsInfoAreaCopyObject();
        for (int i=policyCommissionSequenceCapLimitsInfoArea.size(); i<40; i++) {
            int start = 459 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, policyCommissionSequenceCapLimitsInfoAreaCopyObject.toBytes());
        }
        for (int i=0; i<policyCommissionOriginalLevel1Info.size(); i++) {
            int start = 2587 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, ((PolicyCommissionOriginalLevel1InfoCopyObject)policyCommissionOriginalLevel1Info.get(i)).toBytes());
        }
        
        PolicyCommissionOriginalLevel1InfoCopyObject policyCommissionOriginalLevel1InfoCopyObject = new PolicyCommissionOriginalLevel1InfoCopyObject();
        for (int i=policyCommissionOriginalLevel1Info.size(); i<10; i++) {
            int start = 2587 + (i * 13);
            int end = start + 13;
            replaceBytes(start, end, policyCommissionOriginalLevel1InfoCopyObject.toBytes());
        }
        for (int i=0; i<policyCommissionFlatExtraCommissionCode.size(); i++) {
            int start = 2816 + (i * 1);
            int end = start + 1;
            replaceBytes(start, end, ((PolicyCommissionFlatExtraCommissionCodeCopyObject)policyCommissionFlatExtraCommissionCode.get(i)).toBytes());
        }
        
        PolicyCommissionFlatExtraCommissionCodeCopyObject policyCommissionFlatExtraCommissionCodeCopyObject = new PolicyCommissionFlatExtraCommissionCodeCopyObject();
        for (int i=policyCommissionFlatExtraCommissionCode.size(); i<6; i++) {
            int start = 2816 + (i * 1);
            int end = start + 1;
            replaceBytes(start, end, policyCommissionFlatExtraCommissionCodeCopyObject.toBytes());
        }
        return bytes;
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
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(18, 26)).trim();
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
        replaceBytes(18, 26, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(26, 34);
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
        setDate("lastChangeDate", 26, 34, value);
    }
    
    /**
     * Get the value of policyEffectiveDate.
	 * @return the value of policyEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyEffectiveDate
     */
    public Date getPolicyEffectiveDate()
    {
        return getDate(34, 42);
    }
    	
    /**
     * Set the value of policyEffectiveDate.
	 * @param value the new value of policyEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyEffectiveDate
     */
    public void setPolicyEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("policyEffectiveDate", 34, 42, value);
    }
    
    /**
     * Get the value of pcrStatus.
	 * @return the value of pcrStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrStatus
     */
    public String getPcrStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(42, 43)).trim();
    }
    	
    /**
     * Set the value of pcrStatus.
	 * @param value the new value of pcrStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPcrStatus
     */
    public void setPcrStatus(String value)
        throws CopyObjectException
    {
        validateString("pcrStatus", 1, value);
        replaceBytes(42, 43, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of pcrStatusDate.
	 * @return the value of pcrStatusDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrStatusDate
     */
    public Date getPcrStatusDate()
    {
        return getDate(43, 51);
    }
    	
    /**
     * Set the value of pcrStatusDate.
	 * @param value the new value of pcrStatusDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPcrStatusDate
     */
    public void setPcrStatusDate(Date value)
        throws CopyObjectException
    {
        setDate("pcrStatusDate", 43, 51, value);
    }
    
    /**
     * Get the value of policyIssueDate.
	 * @return the value of policyIssueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyIssueDate
     */
    public Date getPolicyIssueDate()
    {
        return getDate(51, 59);
    }
    	
    /**
     * Set the value of policyIssueDate.
	 * @param value the new value of policyIssueDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyIssueDate
     */
    public void setPolicyIssueDate(Date value)
        throws CopyObjectException
    {
        setDate("policyIssueDate", 51, 59, value);
    }
    
    /**
     * Get the value of initialPremEffDate.
	 * @return the value of initialPremEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInitialPremEffDate
     */
    public Date getInitialPremEffDate()
    {
        return getDate(59, 67);
    }
    	
    /**
     * Set the value of initialPremEffDate.
	 * @param value the new value of initialPremEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInitialPremEffDate
     */
    public void setInitialPremEffDate(Date value)
        throws CopyObjectException
    {
        setDate("initialPremEffDate", 59, 67, value);
    }
    
    /**
     * Get the value of lastFinActivityDate.
	 * @return the value of lastFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastFinActivityDate
     */
    public Date getLastFinActivityDate()
    {
        return getDate(67, 75);
    }
    	
    /**
     * Set the value of lastFinActivityDate.
	 * @param value the new value of lastFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastFinActivityDate
     */
    public void setLastFinActivityDate(Date value)
        throws CopyObjectException
    {
        setDate("lastFinActivityDate", 67, 75, value);
    }
    
    /**
     * Get the value of lastNonFinActivityDate.
	 * @return the value of lastNonFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastNonFinActivityDate
     */
    public Date getLastNonFinActivityDate()
    {
        return getDate(75, 83);
    }
    	
    /**
     * Set the value of lastNonFinActivityDate.
	 * @param value the new value of lastNonFinActivityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastNonFinActivityDate
     */
    public void setLastNonFinActivityDate(Date value)
        throws CopyObjectException
    {
        setDate("lastNonFinActivityDate", 75, 83, value);
    }
    
    /**
     * Get the value of systemSourceCode.
	 * @return the value of systemSourceCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemSourceCode
     */
    public String getSystemSourceCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(83, 85)).trim();
    }
    	
    /**
     * Set the value of systemSourceCode.
	 * @param value the new value of systemSourceCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSystemSourceCode
     */
    public void setSystemSourceCode(String value)
        throws CopyObjectException
    {
        validateString("systemSourceCode", 2, value);
        replaceBytes(83, 85, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of statutoryCompanyCode.
	 * @return the value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatutoryCompanyCode
     */
    public String getStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(85, 88)).trim();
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
        replaceBytes(85, 88, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of productPrefix.
	 * @return the value of productPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductPrefix
     */
    public String getProductPrefix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(88, 89)).trim();
    }
    	
    /**
     * Set the value of productPrefix.
	 * @param value the new value of productPrefix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductPrefix
     */
    public void setProductPrefix(String value)
        throws CopyObjectException
    {
        validateString("productPrefix", 1, value);
        replaceBytes(88, 89, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of productSuffix.
	 * @return the value of productSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductSuffix
     */
    public String getProductSuffix()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(89, 90)).trim();
    }
    	
    /**
     * Set the value of productSuffix.
	 * @param value the new value of productSuffix.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductSuffix
     */
    public void setProductSuffix(String value)
        throws CopyObjectException
    {
        validateString("productSuffix", 1, value);
        replaceBytes(89, 90, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of policyDuration.
	 * @return the value of policyDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyDuration
     */
    public Long getPolicyDuration()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(90, 92)));
    }
    	
    /**
     * Set the value of policyDuration.
	 * @param value the new value of policyDuration.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyDuration
     */
    public void setPolicyDuration(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("policyDuration", 2, 0, value);
        replaceBytes(90, 92, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of policyStatus.
	 * @return the value of policyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyStatus
     */
    public String getPolicyStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(92, 93)).trim();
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
        replaceBytes(92, 93, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of billingClientNumber.
	 * @return the value of billingClientNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingClientNumber
     */
    public String getBillingClientNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(93, 108)).trim();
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
        replaceBytes(93, 108, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of billOptionCode.
	 * @return the value of billOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillOptionCode
     */
    public String getBillOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(108, 109)).trim();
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
        replaceBytes(108, 109, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of billingFrequency.
	 * @return the value of billingFrequency.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingFrequency
     */
    public String getBillingFrequency()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(109, 111)).trim();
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
        replaceBytes(109, 111, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get List supporting policyCommissionBillingSkipInformation occurs.
	 * @return the list supporting policyCommissionBillingSkipInformation occurs.
	 */
    public List<PolicyCommissionBillingSkipInformation> getPolicyCommissionBillingSkipInformation() {
        return policyCommissionBillingSkipInformation;
    }
    
    /**
     * Create an new instance of PolicyCommissionBillingSkipInformationCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyCommissionBillingSkipInformation createPolicyCommissionBillingSkipInformation() 
        throws CopyObjectException
    {
        PolicyCommissionBillingSkipInformationCopyObject obj = new PolicyCommissionBillingSkipInformationCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyCommissionBillingSkipInformationCopyObject from List supporting policyCommissionBillingSkipInformation occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyCommissionBillingSkipInformation(PolicyCommissionBillingSkipInformation value) {
        return policyCommissionBillingSkipInformation.remove(value);
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(131, 137)).trim();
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
        replaceBytes(131, 137, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of aproductCode.
	 * @return the value of aproductCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAproductCode
     */
    public String getAproductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(131, 133)).trim();
    }
    	
    /**
     * Set the value of aproductCode.
	 * @param value the new value of aproductCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAproductCode
     */
    public void setAproductCode(String value)
        throws CopyObjectException
    {
        validateString("aproductCode", 2, value);
        replaceBytes(131, 133, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of aseriesCode.
	 * @return the value of aseriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAseriesCode
     */
    public String getAseriesCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(133, 135)).trim();
    }
    	
    /**
     * Set the value of aseriesCode.
	 * @param value the new value of aseriesCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAseriesCode
     */
    public void setAseriesCode(String value)
        throws CopyObjectException
    {
        validateString("aseriesCode", 2, value);
        replaceBytes(133, 135, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of aclassCode.
	 * @return the value of aclassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAclassCode
     */
    public String getAclassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(135, 137)).trim();
    }
    	
    /**
     * Set the value of aclassCode.
	 * @param value the new value of aclassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAclassCode
     */
    public void setAclassCode(String value)
        throws CopyObjectException
    {
        validateString("aclassCode", 2, value);
        replaceBytes(135, 137, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of advanceIndicator.
	 * @return the value of advanceIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceIndicator
     */
    public String getAdvanceIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(137, 138)).trim();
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
        replaceBytes(137, 138, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of restrictionCode.
	 * @return the value of restrictionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRestrictionCode
     */
    public String getRestrictionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(138, 139)).trim();
    }
    	
    /**
     * Set the value of restrictionCode.
	 * @param value the new value of restrictionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRestrictionCode
     */
    public void setRestrictionCode(String value)
        throws CopyObjectException
    {
        validateString("restrictionCode", 1, value);
        replaceBytes(138, 139, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of abcIndicator.
	 * @return the value of abcIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcIndicator
     */
    public String getAbcIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(139, 140)).trim();
    }
    	
    /**
     * Set the value of abcIndicator.
	 * @param value the new value of abcIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcIndicator
     */
    public void setAbcIndicator(String value)
        throws CopyObjectException
    {
        validateString("abcIndicator", 1, value);
        replaceBytes(139, 140, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of issueAge.
	 * @return the value of issueAge.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueAge
     */
    public Long getIssueAge()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(140, 143)));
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
        replaceBytes(140, 143, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of issueState.
	 * @return the value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueState
     */
    public String getIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(143, 146)).trim();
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
        replaceBytes(143, 146, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of insuredLastName.
	 * @return the value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredLastName
     */
    public String getInsuredLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(146, 181)).trim();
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
        replaceBytes(146, 181, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of maximumAdvanceAmount.
	 * @return the value of maximumAdvanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaximumAdvanceAmount
     */
    public Double getMaximumAdvanceAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(181, 187)));
    }
    	
    /**
     * Set the value of maximumAdvanceAmount.
	 * @param value the new value of maximumAdvanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaximumAdvanceAmount
     */
    public void setMaximumAdvanceAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("maximumAdvanceAmount", 6, 2, value);
        replaceBytes(181, 187, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advanceBalanceAmount.
	 * @return the value of advanceBalanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceBalanceAmount
     */
    public Double getAdvanceBalanceAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(187, 193)));
    }
    	
    /**
     * Set the value of advanceBalanceAmount.
	 * @param value the new value of advanceBalanceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceBalanceAmount
     */
    public void setAdvanceBalanceAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("advanceBalanceAmount", 6, 2, value);
        replaceBytes(187, 193, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productType.
	 * @return the value of productType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductType
     */
    public String getProductType()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(193, 203)).trim();
    }
    	
    /**
     * Set the value of productType.
	 * @param value the new value of productType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductType
     */
    public void setProductType(String value)
        throws CopyObjectException
    {
        validateString("productType", 10, value);
        replaceBytes(193, 203, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of numberOfLives.
	 * @return the value of numberOfLives.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfLives
     */
    public Long getNumberOfLives()
    {
        return new Long(convertFromHost(Converter.SPACKED, 4, 0, getBytes(203, 207)));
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
        replaceBytes(203, 207, convertToHost(Converter.SPACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of acmicLicenseVerifySw.
	 * @return the value of acmicLicenseVerifySw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAcmicLicenseVerifySw
     */
    public String getAcmicLicenseVerifySw()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(207, 208)).trim();
    }
    	
    /**
     * Set the value of acmicLicenseVerifySw.
	 * @param value the new value of acmicLicenseVerifySw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAcmicLicenseVerifySw
     */
    public void setAcmicLicenseVerifySw(String value)
        throws CopyObjectException
    {
        validateString("acmicLicenseVerifySw", 1, value);
        replaceBytes(207, 208, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of adminCompanyCode.
	 * @return the value of adminCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdminCompanyCode
     */
    public String getAdminCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(208, 211)).trim();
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
        replaceBytes(208, 211, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of anticipatedAnnualPrem.
	 * @return the value of anticipatedAnnualPrem.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAnticipatedAnnualPrem
     */
    public Double getAnticipatedAnnualPrem()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(211, 217)));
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
        replaceBytes(211, 217, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of modalPremium.
	 * @return the value of modalPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setModalPremium
     */
    public Double getModalPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(217, 223)));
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
        replaceBytes(217, 223, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     *  Get Object to support PolicyCommissionFirstYearPremiums external group.
	 *  @return the Object to support PolicyCommissionFirstYearPremiums external group.
	 *  @see #setPolicyCommissionFirstYearPremiums
     */
    public PolicyCommissionFirstYearPremiums getPolicyCommissionFirstYearPremiums() {
        return policyCommissionFirstYearPremiumsCopyObject;
    }
    
    /**
     *  Set Object to support PolicyCommissionFirstYearPremiums external group.
	 *  @param value The new value for the support object.
	 *  @see #getPolicyCommissionFirstYearPremiums
     */
    public void setPolicyCommissionFirstYearPremiums(PolicyCommissionFirstYearPremiums value) {
        policyCommissionFirstYearPremiumsCopyObject = (PolicyCommissionFirstYearPremiumsCopyObject)value;
    }
    
    /**
     *  Get Object to support PolicyCommissionRenewalPremiums external group.
	 *  @return the Object to support PolicyCommissionRenewalPremiums external group.
	 *  @see #setPolicyCommissionRenewalPremiums
     */
    public PolicyCommissionRenewalPremiums getPolicyCommissionRenewalPremiums() {
        return policyCommissionRenewalPremiumsCopyObject;
    }
    
    /**
     *  Set Object to support PolicyCommissionRenewalPremiums external group.
	 *  @param value The new value for the support object.
	 *  @see #getPolicyCommissionRenewalPremiums
     */
    public void setPolicyCommissionRenewalPremiums(PolicyCommissionRenewalPremiums value) {
        policyCommissionRenewalPremiumsCopyObject = (PolicyCommissionRenewalPremiumsCopyObject)value;
    }
    
    /**
     * Get the value of coiBasis.
	 * @return the value of coiBasis.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoiBasis
     */
    public Double getCoiBasis()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(319, 325)));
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
        replaceBytes(319, 325, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of currentYearAdvanceBalance.
	 * @return the value of currentYearAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCurrentYearAdvanceBalance
     */
    public Double getCurrentYearAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(325, 331)));
    }
    	
    /**
     * Set the value of currentYearAdvanceBalance.
	 * @param value the new value of currentYearAdvanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCurrentYearAdvanceBalance
     */
    public void setCurrentYearAdvanceBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("currentYearAdvanceBalance", 6, 2, value);
        replaceBytes(325, 331, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of maxAdvanceBasisToDate.
	 * @return the value of maxAdvanceBasisToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaxAdvanceBasisToDate
     */
    public Double getMaxAdvanceBasisToDate()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(331, 337)));
    }
    	
    /**
     * Set the value of maxAdvanceBasisToDate.
	 * @param value the new value of maxAdvanceBasisToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaxAdvanceBasisToDate
     */
    public void setMaxAdvanceBasisToDate(Double value)
        throws CopyObjectException
    {
        validateDouble("maxAdvanceBasisToDate", 6, 2, value);
        replaceBytes(331, 337, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(337, 397)).trim();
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
        replaceBytes(337, 397, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(397, 457)).trim();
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
        replaceBytes(397, 457, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of maximumSequenceNumber.
	 * @return the value of maximumSequenceNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMaximumSequenceNumber
     */
    public Long getMaximumSequenceNumber()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(457, 459)));
    }
    	
    /**
     * Set the value of maximumSequenceNumber.
	 * @param value the new value of maximumSequenceNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMaximumSequenceNumber
     */
    public void setMaximumSequenceNumber(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("maximumSequenceNumber", 2, 0, value);
        replaceBytes(457, 459, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get List supporting policyCommissionSequenceCapLimitsInfoArea occurs.
	 * @return the list supporting policyCommissionSequenceCapLimitsInfoArea occurs.
	 */
    public List<PolicyCommissionSequenceCapLimitsInfoArea> getPolicyCommissionSequenceCapLimitsInfoArea() {
        return policyCommissionSequenceCapLimitsInfoArea;
    }
    
    /**
     * Create an new instance of PolicyCommissionSequenceCapLimitsInfoAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyCommissionSequenceCapLimitsInfoArea createPolicyCommissionSequenceCapLimitsInfoArea() 
        throws CopyObjectException
    {
        PolicyCommissionSequenceCapLimitsInfoAreaCopyObject obj = new PolicyCommissionSequenceCapLimitsInfoAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyCommissionSequenceCapLimitsInfoAreaCopyObject from List supporting policyCommissionSequenceCapLimitsInfoArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyCommissionSequenceCapLimitsInfoArea(PolicyCommissionSequenceCapLimitsInfoArea value) {
        return policyCommissionSequenceCapLimitsInfoArea.remove(value);
    }
    
    /**
     * Get the value of businessCode.
	 * @return the value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessCode
     */
    public Long getBusinessCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(2539, 2541)));
    }
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("businessCode", 2, 0, value);
        replaceBytes(2539, 2541, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of restrictionEffectiveDate.
	 * @return the value of restrictionEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRestrictionEffectiveDate
     */
    public Date getRestrictionEffectiveDate()
    {
        return getDate(2541, 2549);
    }
    	
    /**
     * Set the value of restrictionEffectiveDate.
	 * @param value the new value of restrictionEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRestrictionEffectiveDate
     */
    public void setRestrictionEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("restrictionEffectiveDate", 2541, 2549, value);
    }
    
    /**
     * Get the value of lineOfBusinessCode.
	 * @return the value of lineOfBusinessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLineOfBusinessCode
     */
    public String getLineOfBusinessCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(2549, 2552)).trim();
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
        replaceBytes(2549, 2552, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of servicingAgencyCode.
	 * @return the value of servicingAgencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgencyCode
     */
    public String getServicingAgencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(2552, 2558)).trim();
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
        replaceBytes(2552, 2558, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of servicingAgent.
	 * @return the value of servicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgent
     */
    public String getServicingAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(2558, 2568)).trim();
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
        replaceBytes(2558, 2568, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of servicingAgentProfile.
	 * @return the value of servicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgentProfile
     */
    public String getServicingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(2568, 2571)).trim();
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
        replaceBytes(2568, 2571, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of applicationSignedDate.
	 * @return the value of applicationSignedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplicationSignedDate
     */
    public Date getApplicationSignedDate()
    {
        return getDate(2571, 2579);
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
        setDate("applicationSignedDate", 2571, 2579, value);
    }
    
    /**
     * Get the value of abcEffectiveDate.
	 * @return the value of abcEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcEffectiveDate
     */
    public Date getAbcEffectiveDate()
    {
        return getDate(2579, 2587);
    }
    	
    /**
     * Set the value of abcEffectiveDate.
	 * @param value the new value of abcEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcEffectiveDate
     */
    public void setAbcEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("abcEffectiveDate", 2579, 2587, value);
    }
    
    /**
     * Get List supporting policyCommissionOriginalLevel1Info occurs.
	 * @return the list supporting policyCommissionOriginalLevel1Info occurs.
	 */
    public List<PolicyCommissionOriginalLevel1Info> getPolicyCommissionOriginalLevel1Info() {
        return policyCommissionOriginalLevel1Info;
    }
    
    /**
     * Create an new instance of PolicyCommissionOriginalLevel1InfoCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyCommissionOriginalLevel1Info createPolicyCommissionOriginalLevel1Info() 
        throws CopyObjectException
    {
        PolicyCommissionOriginalLevel1InfoCopyObject obj = new PolicyCommissionOriginalLevel1InfoCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyCommissionOriginalLevel1InfoCopyObject from List supporting policyCommissionOriginalLevel1Info occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyCommissionOriginalLevel1Info(PolicyCommissionOriginalLevel1Info value) {
        return policyCommissionOriginalLevel1Info.remove(value);
    }
    
    /**
     * Get the value of netCommissionInd.
	 * @return the value of netCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommissionInd
     */
    public String getNetCommissionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2717, 2718)).trim();
    }
    	
    /**
     * Set the value of netCommissionInd.
	 * @param value the new value of netCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommissionInd
     */
    public void setNetCommissionInd(String value)
        throws CopyObjectException
    {
        validateString("netCommissionInd", 1, value);
        replaceBytes(2717, 2718, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommEligibilityDate.
	 * @return the value of netCommEligibilityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommEligibilityDate
     */
    public Date getNetCommEligibilityDate()
    {
        return getDate(2718, 2726);
    }
    	
    /**
     * Set the value of netCommEligibilityDate.
	 * @param value the new value of netCommEligibilityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNetCommEligibilityDate
     */
    public void setNetCommEligibilityDate(Date value)
        throws CopyObjectException
    {
        setDate("netCommEligibilityDate", 2718, 2726, value);
    }
    
    /**
     * Get the value of retainedCommBalance.
	 * @return the value of retainedCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRetainedCommBalance
     */
    public Double getRetainedCommBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(2726, 2732)));
    }
    	
    /**
     * Set the value of retainedCommBalance.
	 * @param value the new value of retainedCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRetainedCommBalance
     */
    public void setRetainedCommBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("retainedCommBalance", 6, 2, value);
        replaceBytes(2726, 2732, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of marketGroupCode.
	 * @return the value of marketGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMarketGroupCode
     */
    public String getMarketGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(2732, 2736)).trim();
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
        replaceBytes(2732, 2736, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of billingIndicator.
	 * @return the value of billingIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingIndicator
     */
    public String getBillingIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2736, 2737)).trim();
    }
    	
    /**
     * Set the value of billingIndicator.
	 * @param value the new value of billingIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBillingIndicator
     */
    public void setBillingIndicator(String value)
        throws CopyObjectException
    {
        validateString("billingIndicator", 1, value);
        replaceBytes(2736, 2737, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionMethod.
	 * @return the value of commissionMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionMethod
     */
    public String getCommissionMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2737, 2738)).trim();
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
        replaceBytes(2737, 2738, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of fileCode.
	 * @return the value of fileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFileCode
     */
    public Long getFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(2738, 2741)));
    }
    	
    /**
     * Set the value of fileCode.
	 * @param value the new value of fileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFileCode
     */
    public void setFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("fileCode", 3, 0, value);
        replaceBytes(2738, 2741, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of earliestRecoupmentDate.
	 * @return the value of earliestRecoupmentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEarliestRecoupmentDate
     */
    public Date getEarliestRecoupmentDate()
    {
        return getDate(2741, 2749);
    }
    	
    /**
     * Set the value of earliestRecoupmentDate.
	 * @param value the new value of earliestRecoupmentDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEarliestRecoupmentDate
     */
    public void setEarliestRecoupmentDate(Date value)
        throws CopyObjectException
    {
        setDate("earliestRecoupmentDate", 2741, 2749, value);
    }
    
    /**
     * Get the value of policyAnniversaryDate.
	 * @return the value of policyAnniversaryDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyAnniversaryDate
     */
    public Date getPolicyAnniversaryDate()
    {
        return getDate(2749, 2757);
    }
    	
    /**
     * Set the value of policyAnniversaryDate.
	 * @param value the new value of policyAnniversaryDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyAnniversaryDate
     */
    public void setPolicyAnniversaryDate(Date value)
        throws CopyObjectException
    {
        setDate("policyAnniversaryDate", 2749, 2757, value);
    }
    
    /**
     * Get the value of historyControlDate.
	 * @return the value of historyControlDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryControlDate
     */
    public Date getHistoryControlDate()
    {
        return getDate(2757, 2765);
    }
    	
    /**
     * Set the value of historyControlDate.
	 * @param value the new value of historyControlDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryControlDate
     */
    public void setHistoryControlDate(Date value)
        throws CopyObjectException
    {
        setDate("historyControlDate", 2757, 2765, value);
    }
    
    /**
     * Get the value of premiumClassCode.
	 * @return the value of premiumClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumClassCode
     */
    public String getPremiumClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2765, 2766)).trim();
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
        replaceBytes(2765, 2766, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of insuredSex.
	 * @return the value of insuredSex.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredSex
     */
    public String getInsuredSex()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2766, 2767)).trim();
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
        replaceBytes(2766, 2767, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of targetIndicator.
	 * @return the value of targetIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTargetIndicator
     */
    public String getTargetIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2767, 2768)).trim();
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
        replaceBytes(2767, 2768, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of coverageCounter.
	 * @return the value of coverageCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageCounter
     */
    public Long getCoverageCounter()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(2768, 2770)));
    }
    	
    /**
     * Set the value of coverageCounter.
	 * @param value the new value of coverageCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageCounter
     */
    public void setCoverageCounter(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("coverageCounter", 2, 0, value);
        replaceBytes(2768, 2770, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of jointInd.
	 * @return the value of jointInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setJointInd
     */
    public String getJointInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2770, 2771)).trim();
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
        replaceBytes(2770, 2771, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of faceAmount.
	 * @return the value of faceAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFaceAmount
     */
    public Double getFaceAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(2772, 2778)));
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
        replaceBytes(2772, 2778, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of pensionCode.
	 * @return the value of pensionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPensionCode
     */
    public String getPensionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2778, 2779)).trim();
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
        replaceBytes(2778, 2779, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of participationCode.
	 * @return the value of participationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setParticipationCode
     */
    public String getParticipationCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2779, 2780)).trim();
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
        replaceBytes(2779, 2780, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of qualificationCode.
	 * @return the value of qualificationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setQualificationCode
     */
    public String getQualificationCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2780, 2781)).trim();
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
        replaceBytes(2780, 2781, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of groupIndCode.
	 * @return the value of groupIndCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupIndCode
     */
    public String getGroupIndCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2781, 2782)).trim();
    }
    	
    /**
     * Set the value of groupIndCode.
	 * @param value the new value of groupIndCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGroupIndCode
     */
    public void setGroupIndCode(String value)
        throws CopyObjectException
    {
        validateString("groupIndCode", 1, value);
        replaceBytes(2781, 2782, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialCaseIndicator.
	 * @return the value of specialCaseIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialCaseIndicator
     */
    public String getSpecialCaseIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2782, 2783)).trim();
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
        replaceBytes(2782, 2783, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of premiumIndicator.
	 * @return the value of premiumIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPremiumIndicator
     */
    public String getPremiumIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2783, 2784)).trim();
    }
    	
    /**
     * Set the value of premiumIndicator.
	 * @param value the new value of premiumIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPremiumIndicator
     */
    public void setPremiumIndicator(String value)
        throws CopyObjectException
    {
        validateString("premiumIndicator", 1, value);
        replaceBytes(2783, 2784, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassCode.
	 * @return the value of specialClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCode
     */
    public String getSpecialClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(2784, 2786)).trim();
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
        replaceBytes(2784, 2786, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of replacementType.
	 * @return the value of replacementType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReplacementType
     */
    public String getReplacementType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2786, 2787)).trim();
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
        replaceBytes(2786, 2787, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionEndDate.
	 * @return the value of commissionEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionEndDate
     */
    public Date getCommissionEndDate()
    {
        return getDate(2787, 2795);
    }
    	
    /**
     * Set the value of commissionEndDate.
	 * @param value the new value of commissionEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionEndDate
     */
    public void setCommissionEndDate(Date value)
        throws CopyObjectException
    {
        setDate("commissionEndDate", 2787, 2795, value);
    }
    
    /**
     * Get the value of nonStandardInd.
	 * @return the value of nonStandardInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonStandardInd
     */
    public String getNonStandardInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2795, 2796)).trim();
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
        replaceBytes(2795, 2796, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nonStandardPremium.
	 * @return the value of nonStandardPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonStandardPremium
     */
    public Double getNonStandardPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(2796, 2802)));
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
        replaceBytes(2796, 2802, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of specialClassCommissionCode.
	 * @return the value of specialClassCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassCommissionCode
     */
    public String getSpecialClassCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2802, 2803)).trim();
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
        replaceBytes(2802, 2803, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialClassPremium.
	 * @return the value of specialClassPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialClassPremium
     */
    public Double getSpecialClassPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(2803, 2809)));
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
        replaceBytes(2803, 2809, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of ratingFactorCommissionCode.
	 * @return the value of ratingFactorCommissionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorCommissionCode
     */
    public String getRatingFactorCommissionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2809, 2810)).trim();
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
        replaceBytes(2809, 2810, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ratingFactorPremium.
	 * @return the value of ratingFactorPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRatingFactorPremium
     */
    public Double getRatingFactorPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(2810, 2816)));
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
        replaceBytes(2810, 2816, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get List supporting policyCommissionFlatExtraCommissionCode occurs.
	 * @return the list supporting policyCommissionFlatExtraCommissionCode occurs.
	 */
    public List<PolicyCommissionFlatExtraCommissionCode> getPolicyCommissionFlatExtraCommissionCode() {
        return policyCommissionFlatExtraCommissionCode;
    }
    
    /**
     * Create an new instance of PolicyCommissionFlatExtraCommissionCodeCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public PolicyCommissionFlatExtraCommissionCode createPolicyCommissionFlatExtraCommissionCode() 
        throws CopyObjectException
    {
        PolicyCommissionFlatExtraCommissionCodeCopyObject obj = new PolicyCommissionFlatExtraCommissionCodeCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of PolicyCommissionFlatExtraCommissionCodeCopyObject from List supporting policyCommissionFlatExtraCommissionCode occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removePolicyCommissionFlatExtraCommissionCode(PolicyCommissionFlatExtraCommissionCode value) {
        return policyCommissionFlatExtraCommissionCode.remove(value);
    }
    
    /**
     * Get the value of flatExtraPremium.
	 * @return the value of flatExtraPremium.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFlatExtraPremium
     */
    public Double getFlatExtraPremium()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(2822, 2828)));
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
        replaceBytes(2822, 2828, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of paidToDate.
	 * @return the value of paidToDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidToDate
     */
    public Date getPaidToDate()
    {
        return getDate(2828, 2836);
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
        setDate("paidToDate", 2828, 2836, value);
    }
    
    /**
     * Get the value of underwritingStatusCode.
	 * @return the value of underwritingStatusCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUnderwritingStatusCode
     */
    public String getUnderwritingStatusCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(2836, 2838)).trim();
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
        replaceBytes(2836, 2838, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of abcValuationMethod.
	 * @return the value of abcValuationMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAbcValuationMethod
     */
    public String getAbcValuationMethod()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(2838, 2839)).trim();
    }
    	
    /**
     * Set the value of abcValuationMethod.
	 * @param value the new value of abcValuationMethod.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAbcValuationMethod
     */
    public void setAbcValuationMethod(String value)
        throws CopyObjectException
    {
        validateString("abcValuationMethod", 1, value);
        replaceBytes(2838, 2839, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lastAbcValuationDate.
	 * @return the value of lastAbcValuationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastAbcValuationDate
     */
    public Date getLastAbcValuationDate()
    {
        return getDate(2839, 2847);
    }
    	
    /**
     * Set the value of lastAbcValuationDate.
	 * @param value the new value of lastAbcValuationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastAbcValuationDate
     */
    public void setLastAbcValuationDate(Date value)
        throws CopyObjectException
    {
        setDate("lastAbcValuationDate", 2839, 2847, value);
    }
    
    /**
     * Get the value of nextAbcValuationDate.
	 * @return the value of nextAbcValuationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextAbcValuationDate
     */
    public Date getNextAbcValuationDate()
    {
        return getDate(2847, 2855);
    }
    	
    /**
     * Set the value of nextAbcValuationDate.
	 * @param value the new value of nextAbcValuationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextAbcValuationDate
     */
    public void setNextAbcValuationDate(Date value)
        throws CopyObjectException
    {
        setDate("nextAbcValuationDate", 2847, 2855, value);
    }
    
    /**
     * Get the value of residentState.
	 * @return the value of residentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResidentState
     */
    public String getResidentState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(2855, 2858)).trim();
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
        replaceBytes(2855, 2858, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of issueCounty.
	 * @return the value of issueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueCounty
     */
    public String getIssueCounty()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(2858, 2864)).trim();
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
        replaceBytes(2858, 2864, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of archiveDate.
	 * @return the value of archiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setArchiveDate
     */
    public Date getArchiveDate()
    {
        return getDate(2864, 2872);
    }
    	
    /**
     * Set the value of archiveDate.
	 * @param value the new value of archiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getArchiveDate
     */
    public void setArchiveDate(Date value)
        throws CopyObjectException
    {
        setDate("archiveDate", 2864, 2872, value);
    }
    
    /**
     * Get the value of groupFirstPolNum.
	 * @return the value of groupFirstPolNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupFirstPolNum
     */
    public String getGroupFirstPolNum()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(2872, 2887)).trim();
    }
    	
    /**
     * Set the value of groupFirstPolNum.
	 * @param value the new value of groupFirstPolNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGroupFirstPolNum
     */
    public void setGroupFirstPolNum(String value)
        throws CopyObjectException
    {
        validateString("groupFirstPolNum", 15, value);
        replaceBytes(2872, 2887, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of nextProducerGroupCtr.
	 * @return the value of nextProducerGroupCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNextProducerGroupCtr
     */
    public Long getNextProducerGroupCtr()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(2887, 2890)));
    }
    	
    /**
     * Set the value of nextProducerGroupCtr.
	 * @param value the new value of nextProducerGroupCtr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNextProducerGroupCtr
     */
    public void setNextProducerGroupCtr(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("nextProducerGroupCtr", 3, 0, value);
        replaceBytes(2887, 2890, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of tradePartnerIdNum.
	 * @return the value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartnerIdNum
     */
    public String getTradePartnerIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(2890, 2910)).trim();
    }
    	
    /**
     * Set the value of tradePartnerIdNum.
	 * @param value the new value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePartnerIdNum
     */
    public void setTradePartnerIdNum(String value)
        throws CopyObjectException
    {
        validateString("tradePartnerIdNum", 20, value);
        replaceBytes(2890, 2910, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of clearinghouseName.
	 * @return the value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseName
     */
    public String getClearinghouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(2910, 2940)).trim();
    }
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value)
        throws CopyObjectException
    {
        validateString("clearinghouseName", 30, value);
        replaceBytes(2910, 2940, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of planEffectiveDate.
	 * @return the value of planEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanEffectiveDate
     */
    public Date getPlanEffectiveDate()
    {
        return getDate(2940, 2948);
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
        setDate("planEffectiveDate", 2940, 2948, value);
    }
    
    /**
     * Get the value of underwritingAcceptDate.
	 * @return the value of underwritingAcceptDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUnderwritingAcceptDate
     */
    public Date getUnderwritingAcceptDate()
    {
        return getDate(2948, 2956);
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
        setDate("underwritingAcceptDate", 2948, 2956, value);
    }
    
    /**
     * Get the value of planName.
	 * @return the value of planName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanName
     */
    public String getPlanName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(2956, 3036)).trim();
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
        replaceBytes(2956, 3036, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of commissionOptionCode.
	 * @return the value of commissionOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptionCode
     */
    public String getCommissionOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(3036, 3040)).trim();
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
        replaceBytes(3036, 3040, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of admnClassCode.
	 * @return the value of admnClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdmnClassCode
     */
    public String getAdmnClassCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(3040, 3042)).trim();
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
        replaceBytes(3040, 3042, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of insuredDob.
	 * @return the value of insuredDob.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDob
     */
    public String getInsuredDob()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(3042, 3050)).trim();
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
        replaceBytes(3042, 3050, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of insuredDobYyyy.
	 * @return the value of insuredDobYyyy.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDobYyyy
     */
    public String getInsuredDobYyyy()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(3042, 3046)).trim();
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
        replaceBytes(3042, 3046, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of insuredDobMm.
	 * @return the value of insuredDobMm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDobMm
     */
    public String getInsuredDobMm()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(3046, 3048)).trim();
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
        replaceBytes(3046, 3048, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of insuredDobDd.
	 * @return the value of insuredDobDd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDobDd
     */
    public String getInsuredDobDd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(3048, 3050)).trim();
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
        replaceBytes(3048, 3050, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of insuredDobR.
	 * @return the value of insuredDobR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredDobR
     */
    public Long getInsuredDobR()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 8, 0, getBytes(3042, 3050)));
    }
    	
    /**
     * Set the value of insuredDobR.
	 * @param value the new value of insuredDobR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredDobR
     */
    public void setInsuredDobR(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("insuredDobR", 8, 0, value);
        replaceBytes(3042, 3050, convertToHost(Converter.NUMERIC, 8, 0, value.toString()));
    }
    
    /**
     * Get the value of planId.
	 * @return the value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanId
     */
    public String getPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3050, 3065)).trim();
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
        replaceBytes(3050, 3065, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of highWaterMark.
	 * @return the value of highWaterMark.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHighWaterMark
     */
    public String getHighWaterMark()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3065, 3066)).trim();
    }
    	
    /**
     * Set the value of highWaterMark.
	 * @param value the new value of highWaterMark.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHighWaterMark
     */
    public void setHighWaterMark(String value)
        throws CopyObjectException
    {
        validateString("highWaterMark", 1, value);
        replaceBytes(3065, 3066, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of originalSigningAgent.
	 * @return the value of originalSigningAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalSigningAgent
     */
    public String getOriginalSigningAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3066, 3076)).trim();
    }
    	
    /**
     * Set the value of originalSigningAgent.
	 * @param value the new value of originalSigningAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalSigningAgent
     */
    public void setOriginalSigningAgent(String value)
        throws CopyObjectException
    {
        validateString("originalSigningAgent", 10, value);
        replaceBytes(3066, 3076, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of highWaterPremAmount.
	 * @return the value of highWaterPremAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHighWaterPremAmount
     */
    public Double getHighWaterPremAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(3076, 3082)));
    }
    	
    /**
     * Set the value of highWaterPremAmount.
	 * @param value the new value of highWaterPremAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHighWaterPremAmount
     */
    public void setHighWaterPremAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("highWaterPremAmount", 6, 2, value);
        replaceBytes(3076, 3082, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of annualAccumPrem.
	 * @return the value of annualAccumPrem.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAnnualAccumPrem
     */
    public Double getAnnualAccumPrem()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(3082, 3088)));
    }
    	
    /**
     * Set the value of annualAccumPrem.
	 * @param value the new value of annualAccumPrem.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAnnualAccumPrem
     */
    public void setAnnualAccumPrem(Double value)
        throws CopyObjectException
    {
        validateDouble("annualAccumPrem", 6, 2, value);
        replaceBytes(3082, 3088, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of concurrencyCode.
	 * @return the value of concurrencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setConcurrencyCode
     */
    public String getConcurrencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(3088, 3090)).trim();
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
        replaceBytes(3088, 3090, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(3090, 3116)).trim();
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
        replaceBytes(3090, 3116, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of pcrHoRecvdDate.
	 * @return the value of pcrHoRecvdDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrHoRecvdDate
     */
    public Date getPcrHoRecvdDate()
    {
        return getDate(3116, 3124);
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
        setDate("pcrHoRecvdDate", 3116, 3124, value);
    }
    
    /**
     * Get the value of pcrApplnState.
	 * @return the value of pcrApplnState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrApplnState
     */
    public String getPcrApplnState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(3124, 3127)).trim();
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
        replaceBytes(3124, 3127, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of pcrDeliveryState.
	 * @return the value of pcrDeliveryState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPcrDeliveryState
     */
    public String getPcrDeliveryState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(3127, 3130)).trim();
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
        replaceBytes(3127, 3130, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of originalBdc.
	 * @return the value of originalBdc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalBdc
     */
    public String getOriginalBdc()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3130, 3140)).trim();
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
        replaceBytes(3130, 3140, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of currentBdc.
	 * @return the value of currentBdc.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCurrentBdc
     */
    public String getCurrentBdc()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3140, 3150)).trim();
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
        replaceBytes(3140, 3150, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of trxPendingInd.
	 * @return the value of trxPendingInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxPendingInd
     */
    public String getTrxPendingInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(3150, 3151)).trim();
    }
    	
    /**
     * Set the value of trxPendingInd.
	 * @param value the new value of trxPendingInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxPendingInd
     */
    public void setTrxPendingInd(String value)
        throws CopyObjectException
    {
        validateString("trxPendingInd", 1, value);
        replaceBytes(3150, 3151, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("pcrStatus", getPcrStatus(), e);
		validateField("policyStatus", getPolicyStatus(), e);
		validateField("billingFrequency", getBillingFrequency(), e);
        validate(getPolicyCommissionBillingSkipInformation(), e);
		validateField("restrictionCode", getRestrictionCode(), e);
		validateField("issueState", getIssueState(), e);
		validateField("adminCompanyCode", getAdminCompanyCode(), e);
        validate((CopyObject)getPolicyCommissionFirstYearPremiums(), e);
        validate((CopyObject)getPolicyCommissionRenewalPremiums(), e);
        validate(getPolicyCommissionSequenceCapLimitsInfoArea(), e);
		validateField("lineOfBusinessCode", getLineOfBusinessCode(), e);
        validate(getPolicyCommissionOriginalLevel1Info(), e);
		validateField("billingIndicator", getBillingIndicator(), e);
		validateField("commissionMethod", getCommissionMethod(), e);
		validateField("insuredSex", getInsuredSex(), e);
		validateField("pensionCode", getPensionCode(), e);
		validateField("participationCode", getParticipationCode(), e);
		validateField("qualificationCode", getQualificationCode(), e);
		validateField("groupIndCode", getGroupIndCode(), e);
		validateField("premiumIndicator", getPremiumIndicator(), e);
		validateField("nonStandardInd", getNonStandardInd(), e);
        validate(getPolicyCommissionFlatExtraCommissionCode(), e);
		validateField("underwritingStatusCode", getUnderwritingStatusCode(), e);
		validateField("residentState", getResidentState(), e);
		validateField("commissionOptionCode", getCommissionOptionCode(), e);
		validateField("pcrHoRecvdDate", getPcrHoRecvdDate(), e);
		validateField("pcrApplnState", getPcrApplnState(), e);
		validateField("pcrDeliveryState", getPcrDeliveryState(), e);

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
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "PolicyEffectiveDate", detailList);
        addDetail(prefix, "PcrStatus", detailList);
        addDetail(prefix, "PcrStatusDate", detailList);
        addDetail(prefix, "PolicyIssueDate", detailList);
        addDetail(prefix, "InitialPremEffDate", detailList);
        addDetail(prefix, "LastFinActivityDate", detailList);
        addDetail(prefix, "LastNonFinActivityDate", detailList);
        addDetail(prefix, "SystemSourceCode", detailList);
        addDetail(prefix, "StatutoryCompanyCode", detailList);
        addDetail(prefix, "ProductPrefix", detailList);
        addDetail(prefix, "ProductSuffix", detailList);
        addDetail(prefix, "PolicyDuration", detailList);
        addDetail(prefix, "PolicyStatus", detailList);
        addDetail(prefix, "BillingClientNumber", detailList);
        addDetail(prefix, "BillOptionCode", detailList);
        addDetail(prefix, "BillingFrequency", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyCommissionBillingSkipInformation", getPolicyCommissionBillingSkipInformation()));
        addDetail(prefix, "CoveragePlanCode", detailList);
        addDetail(prefix, "AdvanceIndicator", detailList);
        addDetail(prefix, "RestrictionCode", detailList);
        addDetail(prefix, "AbcIndicator", detailList);
        addDetail(prefix, "IssueAge", detailList);
        addDetail(prefix, "IssueState", detailList);
        addDetail(prefix, "InsuredLastName", detailList);
        addDetail(prefix, "MaximumAdvanceAmount", detailList);
        addDetail(prefix, "AdvanceBalanceAmount", detailList);
        addDetail(prefix, "ProductType", detailList);
        addDetail(prefix, "NumberOfLives", detailList);
        addDetail(prefix, "AcmicLicenseVerifySw", detailList);
        addDetail(prefix, "AdminCompanyCode", detailList);
        addDetail(prefix, "AnticipatedAnnualPrem", detailList);
        addDetail(prefix, "ModalPremium", detailList);
        if (getPolicyCommissionFirstYearPremiums() != null)
		    detailList.addAll(((CopyObject)getPolicyCommissionFirstYearPremiums()).toDetailList(prefix + "PolicyCommissionFirstYearPremiums."));
        if (getPolicyCommissionRenewalPremiums() != null)
		    detailList.addAll(((CopyObject)getPolicyCommissionRenewalPremiums()).toDetailList(prefix + "PolicyCommissionRenewalPremiums."));
        addDetail(prefix, "CoiBasis", detailList);
        addDetail(prefix, "CurrentYearAdvanceBalance", detailList);
        addDetail(prefix, "MaxAdvanceBasisToDate", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "MaximumSequenceNumber", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyCommissionSequenceCapLimitsInfoArea", getPolicyCommissionSequenceCapLimitsInfoArea()));
        addDetail(prefix, "BusinessCode", detailList);
        addDetail(prefix, "RestrictionEffectiveDate", detailList);
        addDetail(prefix, "LineOfBusinessCode", detailList);
        addDetail(prefix, "ServicingAgencyCode", detailList);
        addDetail(prefix, "ServicingAgent", detailList);
        addDetail(prefix, "ServicingAgentProfile", detailList);
        addDetail(prefix, "ApplicationSignedDate", detailList);
        addDetail(prefix, "AbcEffectiveDate", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyCommissionOriginalLevel1Info", getPolicyCommissionOriginalLevel1Info()));
        addDetail(prefix, "NetCommissionInd", detailList);
        addDetail(prefix, "NetCommEligibilityDate", detailList);
        addDetail(prefix, "RetainedCommBalance", detailList);
        addDetail(prefix, "MarketGroupCode", detailList);
        addDetail(prefix, "BillingIndicator", detailList);
        addDetail(prefix, "CommissionMethod", detailList);
        addDetail(prefix, "FileCode", detailList);
        addDetail(prefix, "EarliestRecoupmentDate", detailList);
        addDetail(prefix, "PolicyAnniversaryDate", detailList);
        addDetail(prefix, "HistoryControlDate", detailList);
        addDetail(prefix, "PremiumClassCode", detailList);
        addDetail(prefix, "InsuredSex", detailList);
        addDetail(prefix, "TargetIndicator", detailList);
        addDetail(prefix, "CoverageCounter", detailList);
        addDetail(prefix, "JointInd", detailList);
        addDetail(prefix, "FaceAmount", detailList);
        addDetail(prefix, "PensionCode", detailList);
        addDetail(prefix, "ParticipationCode", detailList);
        addDetail(prefix, "QualificationCode", detailList);
        addDetail(prefix, "GroupIndCode", detailList);
        addDetail(prefix, "SpecialCaseIndicator", detailList);
        addDetail(prefix, "PremiumIndicator", detailList);
        addDetail(prefix, "SpecialClassCode", detailList);
        addDetail(prefix, "ReplacementType", detailList);
        addDetail(prefix, "CommissionEndDate", detailList);
        addDetail(prefix, "NonStandardInd", detailList);
        addDetail(prefix, "NonStandardPremium", detailList);
        addDetail(prefix, "SpecialClassCommissionCode", detailList);
        addDetail(prefix, "SpecialClassPremium", detailList);
        addDetail(prefix, "RatingFactorCommissionCode", detailList);
        addDetail(prefix, "RatingFactorPremium", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "PolicyCommissionFlatExtraCommissionCode", getPolicyCommissionFlatExtraCommissionCode()));
        addDetail(prefix, "FlatExtraPremium", detailList);
        addDetail(prefix, "PaidToDate", detailList);
        addDetail(prefix, "UnderwritingStatusCode", detailList);
        addDetail(prefix, "AbcValuationMethod", detailList);
        addDetail(prefix, "LastAbcValuationDate", detailList);
        addDetail(prefix, "NextAbcValuationDate", detailList);
        addDetail(prefix, "ResidentState", detailList);
        addDetail(prefix, "IssueCounty", detailList);
        addDetail(prefix, "ArchiveDate", detailList);
        addDetail(prefix, "GroupFirstPolNum", detailList);
        addDetail(prefix, "NextProducerGroupCtr", detailList);
        addDetail(prefix, "TradePartnerIdNum", detailList);
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "PlanEffectiveDate", detailList);
        addDetail(prefix, "UnderwritingAcceptDate", detailList);
        addDetail(prefix, "PlanName", detailList);
        addDetail(prefix, "CommissionOptionCode", detailList);
        addDetail(prefix, "AdmnClassCode", detailList);
        addDetail(prefix, "InsuredDobYyyy", detailList);
        addDetail(prefix, "InsuredDobMm", detailList);
        addDetail(prefix, "InsuredDobDd", detailList);
        addDetail(prefix, "PlanId", detailList);
        addDetail(prefix, "HighWaterMark", detailList);
        addDetail(prefix, "OriginalSigningAgent", detailList);
        addDetail(prefix, "HighWaterPremAmount", detailList);
        addDetail(prefix, "AnnualAccumPrem", detailList);
        addDetail(prefix, "ConcurrencyCode", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "PcrHoRecvdDate", detailList);
        addDetail(prefix, "PcrApplnState", detailList);
        addDetail(prefix, "PcrDeliveryState", detailList);
        addDetail(prefix, "OriginalBdc", detailList);
        addDetail(prefix, "CurrentBdc", detailList);
        addDetail(prefix, "TrxPendingInd", detailList);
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
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("PolicyEffectiveDate", getPolicyEffectiveDate());
        builder.append("PcrStatus", getPcrStatus());
        builder.append("PcrStatusDate", getPcrStatusDate());
        builder.append("PolicyIssueDate", getPolicyIssueDate());
        builder.append("InitialPremEffDate", getInitialPremEffDate());
        builder.append("LastFinActivityDate", getLastFinActivityDate());
        builder.append("LastNonFinActivityDate", getLastNonFinActivityDate());
        builder.append("SystemSourceCode", getSystemSourceCode());
        builder.append("StatutoryCompanyCode", getStatutoryCompanyCode());
        builder.append("ProductPrefix", getProductPrefix());
        builder.append("ProductSuffix", getProductSuffix());
        builder.append("PolicyDuration", getPolicyDuration());
        builder.append("PolicyStatus", getPolicyStatus());
        builder.append("BillingClientNumber", getBillingClientNumber());
        builder.append("BillOptionCode", getBillOptionCode());
        builder.append("BillingFrequency", getBillingFrequency());
        builder.append("PolicyCommissionBillingSkipInformation", getPolicyCommissionBillingSkipInformation());
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("AproductCode", getAproductCode());
        builder.append("AseriesCode", getAseriesCode());
        builder.append("AclassCode", getAclassCode());
        builder.append("AdvanceIndicator", getAdvanceIndicator());
        builder.append("RestrictionCode", getRestrictionCode());
        builder.append("AbcIndicator", getAbcIndicator());
        builder.append("IssueAge", getIssueAge());
        builder.append("IssueState", getIssueState());
        builder.append("InsuredLastName", getInsuredLastName());
        builder.append("MaximumAdvanceAmount", getMaximumAdvanceAmount());
        builder.append("AdvanceBalanceAmount", getAdvanceBalanceAmount());
        builder.append("ProductType", getProductType());
        builder.append("NumberOfLives", getNumberOfLives());
        builder.append("AcmicLicenseVerifySw", getAcmicLicenseVerifySw());
        builder.append("AdminCompanyCode", getAdminCompanyCode());
        builder.append("AnticipatedAnnualPrem", getAnticipatedAnnualPrem());
        builder.append("ModalPremium", getModalPremium());
        builder.append("PolicyCommissionFirstYearPremiums", getPolicyCommissionFirstYearPremiums());
        builder.append("PolicyCommissionRenewalPremiums", getPolicyCommissionRenewalPremiums());
        builder.append("CoiBasis", getCoiBasis());
        builder.append("CurrentYearAdvanceBalance", getCurrentYearAdvanceBalance());
        builder.append("MaxAdvanceBasisToDate", getMaxAdvanceBasisToDate());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("MaximumSequenceNumber", getMaximumSequenceNumber());
        builder.append("PolicyCommissionSequenceCapLimitsInfoArea", getPolicyCommissionSequenceCapLimitsInfoArea());
        builder.append("BusinessCode", getBusinessCode());
        builder.append("RestrictionEffectiveDate", getRestrictionEffectiveDate());
        builder.append("LineOfBusinessCode", getLineOfBusinessCode());
        builder.append("ServicingAgencyCode", getServicingAgencyCode());
        builder.append("ServicingAgent", getServicingAgent());
        builder.append("ServicingAgentProfile", getServicingAgentProfile());
        builder.append("ApplicationSignedDate", getApplicationSignedDate());
        builder.append("AbcEffectiveDate", getAbcEffectiveDate());
        builder.append("PolicyCommissionOriginalLevel1Info", getPolicyCommissionOriginalLevel1Info());
        builder.append("NetCommissionInd", getNetCommissionInd());
        builder.append("NetCommEligibilityDate", getNetCommEligibilityDate());
        builder.append("RetainedCommBalance", getRetainedCommBalance());
        builder.append("MarketGroupCode", getMarketGroupCode());
        builder.append("BillingIndicator", getBillingIndicator());
        builder.append("CommissionMethod", getCommissionMethod());
        builder.append("FileCode", getFileCode());
        builder.append("EarliestRecoupmentDate", getEarliestRecoupmentDate());
        builder.append("PolicyAnniversaryDate", getPolicyAnniversaryDate());
        builder.append("HistoryControlDate", getHistoryControlDate());
        builder.append("PremiumClassCode", getPremiumClassCode());
        builder.append("InsuredSex", getInsuredSex());
        builder.append("TargetIndicator", getTargetIndicator());
        builder.append("CoverageCounter", getCoverageCounter());
        builder.append("JointInd", getJointInd());
        builder.append("FaceAmount", getFaceAmount());
        builder.append("PensionCode", getPensionCode());
        builder.append("ParticipationCode", getParticipationCode());
        builder.append("QualificationCode", getQualificationCode());
        builder.append("GroupIndCode", getGroupIndCode());
        builder.append("SpecialCaseIndicator", getSpecialCaseIndicator());
        builder.append("PremiumIndicator", getPremiumIndicator());
        builder.append("SpecialClassCode", getSpecialClassCode());
        builder.append("ReplacementType", getReplacementType());
        builder.append("CommissionEndDate", getCommissionEndDate());
        builder.append("NonStandardInd", getNonStandardInd());
        builder.append("NonStandardPremium", getNonStandardPremium());
        builder.append("SpecialClassCommissionCode", getSpecialClassCommissionCode());
        builder.append("SpecialClassPremium", getSpecialClassPremium());
        builder.append("RatingFactorCommissionCode", getRatingFactorCommissionCode());
        builder.append("RatingFactorPremium", getRatingFactorPremium());
        builder.append("PolicyCommissionFlatExtraCommissionCode", getPolicyCommissionFlatExtraCommissionCode());
        builder.append("FlatExtraPremium", getFlatExtraPremium());
        builder.append("PaidToDate", getPaidToDate());
        builder.append("UnderwritingStatusCode", getUnderwritingStatusCode());
        builder.append("AbcValuationMethod", getAbcValuationMethod());
        builder.append("LastAbcValuationDate", getLastAbcValuationDate());
        builder.append("NextAbcValuationDate", getNextAbcValuationDate());
        builder.append("ResidentState", getResidentState());
        builder.append("IssueCounty", getIssueCounty());
        builder.append("ArchiveDate", getArchiveDate());
        builder.append("GroupFirstPolNum", getGroupFirstPolNum());
        builder.append("NextProducerGroupCtr", getNextProducerGroupCtr());
        builder.append("TradePartnerIdNum", getTradePartnerIdNum());
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("PlanEffectiveDate", getPlanEffectiveDate());
        builder.append("UnderwritingAcceptDate", getUnderwritingAcceptDate());
        builder.append("PlanName", getPlanName());
        builder.append("CommissionOptionCode", getCommissionOptionCode());
        builder.append("AdmnClassCode", getAdmnClassCode());
        builder.append("InsuredDob", getInsuredDob());
        builder.append("InsuredDobYyyy", getInsuredDobYyyy());
        builder.append("InsuredDobMm", getInsuredDobMm());
        builder.append("InsuredDobDd", getInsuredDobDd());
        builder.append("InsuredDobR", getInsuredDobR());
        builder.append("PlanId", getPlanId());
        builder.append("HighWaterMark", getHighWaterMark());
        builder.append("OriginalSigningAgent", getOriginalSigningAgent());
        builder.append("HighWaterPremAmount", getHighWaterPremAmount());
        builder.append("AnnualAccumPrem", getAnnualAccumPrem());
        builder.append("ConcurrencyCode", getConcurrencyCode());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("PcrHoRecvdDate", getPcrHoRecvdDate());
        builder.append("PcrApplnState", getPcrApplnState());
        builder.append("PcrDeliveryState", getPcrDeliveryState());
        builder.append("OriginalBdc", getOriginalBdc());
        builder.append("CurrentBdc", getCurrentBdc());
        builder.append("TrxPendingInd", getTrxPendingInd());
        return builder.toString();
	}
}
