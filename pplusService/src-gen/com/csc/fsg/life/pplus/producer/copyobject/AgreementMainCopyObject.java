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

import com.csc.fsg.life.pplus.producer.bo.AgreementMain;
import com.csc.fsg.life.pplus.producer.bo.AgreementMainPlanTableOverrideData;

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
 *  Copy Object class that represents copybook CIUAOAC1.
 */
public class AgreementMainCopyObject
    extends CopyObject 
    implements AgreementMain 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgreementMainPlanTableOverrideData occurs. */
    private List<AgreementMainPlanTableOverrideData> agreementMainPlanTableOverrideData;

    /**
	 * Default AgreementMainCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgreementMainCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[668];
        try {
            setCompanyCode("");
            setAgentId("");
            setAgentProfile("");
            try {
            	setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
            } catch(Exception e) { 
                throw new CopyObjectException(e.getMessage()); 
            }
            setTemplateId("");
            setLastChangeOperator("");
            setLastChangeDate(null);
            setEffectiveDate(null);
            setHierarchyLevel(new Long(0));
            setFiller1("");
            setContractTypeCode("");
            setAdvancePlanCode("");
            setRevertLevel(new Long(0));
            setReversionCode("");
            setUserArea1("");
            setUserArea2("");
            setReferralFeeInd("");
            setNetCommissionInd("");
            setNetCommEligibilityDate(null);
            setTerminationReason("");
            setServiceFeeInd("");
            setExpenseAllowanceInd("");
            setRegionNumber("");
            setWaccIndicator("");
            setDartEffectiveDate(null);
            setDartTerminDate(null);
            setAgentTermStatus("");
            setFicaInd("");
            setTranslNumber("");
            setTimeStamp("");
            setBrokerDealerNum("");
            setBdBranchNum("");
            setOsjInd("");
            setOtherBdCode("");
            setHouseAccount("");
            setTemplateInd("");
            setTemplateSupId("");
            setTemplateSupPro("");
            setPositionTypeInd("");
            setDistTableId("");
            setRevertAgentId("");
            setRevertAgentPro("");
            setServiceDate(null);
            setInitialCreateTimestamp("");
            setCafVestingCode("");
            agreementMainPlanTableOverrideData = new FixedSizeArrayList<AgreementMainPlanTableOverrideData>(20);
            AgreementMainPlanTableOverrideDataCopyObject agreementMainPlanTableOverrideDataCopyObject = new AgreementMainPlanTableOverrideDataCopyObject();
            for (int i=0; i<20; i++) {
                int start = 368 + (i * 15);
                int end = start + 15;
                replaceBytes(start, end, agreementMainPlanTableOverrideDataCopyObject.toBytes());
            }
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
            //bypass occurs group agreementMainPlanTableOverrideData
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgreementMainCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgreementMainCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 668)
            throw new CopyObjectException("Invalid length for AgreementMain copybook, length must be less than 668 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agreementMainPlanTableOverrideData = new FixedSizeArrayList<AgreementMainPlanTableOverrideData>(20);
        for (int i=0; i<20; i++) {
            int start = 368 + (i * 15);
            int end = start + 15;
            AgreementMainPlanTableOverrideDataCopyObject agreementMainPlanTableOverrideDataCopyObject = new AgreementMainPlanTableOverrideDataCopyObject(userContext, getBytes(start, end));
            if (agreementMainPlanTableOverrideDataCopyObject.isAgreementMainPlanTableOverrideDataPopulated())
                agreementMainPlanTableOverrideData.add(agreementMainPlanTableOverrideDataCopyObject);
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
		return "CIUAOAC1";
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
        for (int i=0; i<agreementMainPlanTableOverrideData.size(); i++) {
            int start = 368 + (i * 15);
            int end = start + 15;
            replaceBytes(start, end, ((AgreementMainPlanTableOverrideDataCopyObject)agreementMainPlanTableOverrideData.get(i)).toBytes());
        }
        
        AgreementMainPlanTableOverrideDataCopyObject agreementMainPlanTableOverrideDataCopyObject = new AgreementMainPlanTableOverrideDataCopyObject();
        for (int i=agreementMainPlanTableOverrideData.size(); i<20; i++) {
            int start = 368 + (i * 15);
            int end = start + 15;
            replaceBytes(start, end, agreementMainPlanTableOverrideDataCopyObject.toBytes());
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
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("agentProfile", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of terminationDate.
	 * @return the value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationDate
     */
    public Date getTerminationDate()
    {
        return getDate(16, 24);
    }
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("terminationDate", 16, 24, value);
    }
    
    /**
     * Get the value of templateId.
	 * @return the value of templateId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateId
     */
    public String getTemplateId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(24, 34)).trim();
    }
    	
    /**
     * Set the value of templateId.
	 * @param value the new value of templateId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateId
     */
    public void setTemplateId(String value)
        throws CopyObjectException
    {
        validateString("templateId", 10, value);
        replaceBytes(24, 34, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(34, 42)).trim();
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
        replaceBytes(34, 42, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(42, 50);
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
        setDate("lastChangeDate", 42, 50, value);
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(50, 58);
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
        setDate("effectiveDate", 50, 58, value);
    }
    
    /**
     * Get the value of hierarchyLevel.
	 * @return the value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyLevel
     */
    public Long getHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(58, 60)));
    }
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("hierarchyLevel", 2, 0, value);
        replaceBytes(58, 60, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of filler1.
	 * @return the value of filler1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFiller1
     */
    public String getFiller1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(60, 61)).trim();
    }
    	
    /**
     * Set the value of filler1.
	 * @param value the new value of filler1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFiller1
     */
    public void setFiller1(String value)
        throws CopyObjectException
    {
        validateString("filler1", 1, value);
        replaceBytes(60, 61, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of contractTypeCode.
	 * @return the value of contractTypeCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractTypeCode
     */
    public String getContractTypeCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(61, 67)).trim();
    }
    	
    /**
     * Set the value of contractTypeCode.
	 * @param value the new value of contractTypeCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContractTypeCode
     */
    public void setContractTypeCode(String value)
        throws CopyObjectException
    {
        validateString("contractTypeCode", 6, value);
        replaceBytes(61, 67, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of advancePlanCode.
	 * @return the value of advancePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvancePlanCode
     */
    public String getAdvancePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(67, 73)).trim();
    }
    	
    /**
     * Set the value of advancePlanCode.
	 * @param value the new value of advancePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvancePlanCode
     */
    public void setAdvancePlanCode(String value)
        throws CopyObjectException
    {
        validateString("advancePlanCode", 6, value);
        replaceBytes(67, 73, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of revertLevel.
	 * @return the value of revertLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertLevel
     */
    public Long getRevertLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(73, 75)));
    }
    	
    /**
     * Set the value of revertLevel.
	 * @param value the new value of revertLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertLevel
     */
    public void setRevertLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("revertLevel", 2, 0, value);
        replaceBytes(73, 75, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of reversionCode.
	 * @return the value of reversionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversionCode
     */
    public String getReversionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(75, 76)).trim();
    }
    	
    /**
     * Set the value of reversionCode.
	 * @param value the new value of reversionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversionCode
     */
    public void setReversionCode(String value)
        throws CopyObjectException
    {
        validateString("reversionCode", 1, value);
        replaceBytes(75, 76, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(76, 136)).trim();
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
        replaceBytes(76, 136, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(136, 196)).trim();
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
        replaceBytes(136, 196, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of referralFeeInd.
	 * @return the value of referralFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReferralFeeInd
     */
    public String getReferralFeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(196, 197)).trim();
    }
    	
    /**
     * Set the value of referralFeeInd.
	 * @param value the new value of referralFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReferralFeeInd
     */
    public void setReferralFeeInd(String value)
        throws CopyObjectException
    {
        validateString("referralFeeInd", 1, value);
        replaceBytes(196, 197, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommissionInd.
	 * @return the value of netCommissionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommissionInd
     */
    public String getNetCommissionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(197, 198)).trim();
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
        replaceBytes(197, 198, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of netCommEligibilityDate.
	 * @return the value of netCommEligibilityDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNetCommEligibilityDate
     */
    public Date getNetCommEligibilityDate()
    {
        return getDate(198, 206);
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
        setDate("netCommEligibilityDate", 198, 206, value);
    }
    
    /**
     * Get the value of terminationReason.
	 * @return the value of terminationReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTerminationReason
     */
    public String getTerminationReason()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(206, 208)).trim();
    }
    	
    /**
     * Set the value of terminationReason.
	 * @param value the new value of terminationReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTerminationReason
     */
    public void setTerminationReason(String value)
        throws CopyObjectException
    {
        validateString("terminationReason", 2, value);
        replaceBytes(206, 208, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of serviceFeeInd.
	 * @return the value of serviceFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServiceFeeInd
     */
    public String getServiceFeeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(208, 209)).trim();
    }
    	
    /**
     * Set the value of serviceFeeInd.
	 * @param value the new value of serviceFeeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServiceFeeInd
     */
    public void setServiceFeeInd(String value)
        throws CopyObjectException
    {
        validateString("serviceFeeInd", 1, value);
        replaceBytes(208, 209, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of expenseAllowanceInd.
	 * @return the value of expenseAllowanceInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpenseAllowanceInd
     */
    public String getExpenseAllowanceInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(209, 210)).trim();
    }
    	
    /**
     * Set the value of expenseAllowanceInd.
	 * @param value the new value of expenseAllowanceInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExpenseAllowanceInd
     */
    public void setExpenseAllowanceInd(String value)
        throws CopyObjectException
    {
        validateString("expenseAllowanceInd", 1, value);
        replaceBytes(209, 210, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of regionNumber.
	 * @return the value of regionNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionNumber
     */
    public String getRegionNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(210, 215)).trim();
    }
    	
    /**
     * Set the value of regionNumber.
	 * @param value the new value of regionNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegionNumber
     */
    public void setRegionNumber(String value)
        throws CopyObjectException
    {
        validateString("regionNumber", 5, value);
        replaceBytes(210, 215, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of waccIndicator.
	 * @return the value of waccIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWaccIndicator
     */
    public String getWaccIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(215, 216)).trim();
    }
    	
    /**
     * Set the value of waccIndicator.
	 * @param value the new value of waccIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getWaccIndicator
     */
    public void setWaccIndicator(String value)
        throws CopyObjectException
    {
        validateString("waccIndicator", 1, value);
        replaceBytes(215, 216, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of dartEffectiveDate.
	 * @return the value of dartEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartEffectiveDate
     */
    public Date getDartEffectiveDate()
    {
        return getDate(216, 224);
    }
    	
    /**
     * Set the value of dartEffectiveDate.
	 * @param value the new value of dartEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartEffectiveDate
     */
    public void setDartEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("dartEffectiveDate", 216, 224, value);
    }
    
    /**
     * Get the value of dartTerminDate.
	 * @return the value of dartTerminDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDartTerminDate
     */
    public Date getDartTerminDate()
    {
        return getDate(224, 232);
    }
    	
    /**
     * Set the value of dartTerminDate.
	 * @param value the new value of dartTerminDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDartTerminDate
     */
    public void setDartTerminDate(Date value)
        throws CopyObjectException
    {
        setDate("dartTerminDate", 224, 232, value);
    }
    
    /**
     * Get the value of agentTermStatus.
	 * @return the value of agentTermStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentTermStatus
     */
    public String getAgentTermStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(232, 233)).trim();
    }
    	
    /**
     * Set the value of agentTermStatus.
	 * @param value the new value of agentTermStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentTermStatus
     */
    public void setAgentTermStatus(String value)
        throws CopyObjectException
    {
        validateString("agentTermStatus", 1, value);
        replaceBytes(232, 233, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of ficaInd.
	 * @return the value of ficaInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFicaInd
     */
    public String getFicaInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(233, 234)).trim();
    }
    	
    /**
     * Set the value of ficaInd.
	 * @param value the new value of ficaInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFicaInd
     */
    public void setFicaInd(String value)
        throws CopyObjectException
    {
        validateString("ficaInd", 1, value);
        replaceBytes(233, 234, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of translNumber.
	 * @return the value of translNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTranslNumber
     */
    public String getTranslNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(234, 244)).trim();
    }
    	
    /**
     * Set the value of translNumber.
	 * @param value the new value of translNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTranslNumber
     */
    public void setTranslNumber(String value)
        throws CopyObjectException
    {
        validateString("translNumber", 10, value);
        replaceBytes(234, 244, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(244, 270)).trim();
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
        replaceBytes(244, 270, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of brokerDealerNum.
	 * @return the value of brokerDealerNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBrokerDealerNum
     */
    public String getBrokerDealerNum()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(270, 275)).trim();
    }
    	
    /**
     * Set the value of brokerDealerNum.
	 * @param value the new value of brokerDealerNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBrokerDealerNum
     */
    public void setBrokerDealerNum(String value)
        throws CopyObjectException
    {
        validateString("brokerDealerNum", 5, value);
        replaceBytes(270, 275, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of bdBranchNum.
	 * @return the value of bdBranchNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBdBranchNum
     */
    public String getBdBranchNum()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(275, 284)).trim();
    }
    	
    /**
     * Set the value of bdBranchNum.
	 * @param value the new value of bdBranchNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBdBranchNum
     */
    public void setBdBranchNum(String value)
        throws CopyObjectException
    {
        validateString("bdBranchNum", 9, value);
        replaceBytes(275, 284, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of osjInd.
	 * @return the value of osjInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOsjInd
     */
    public String getOsjInd()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(284, 290)).trim();
    }
    	
    /**
     * Set the value of osjInd.
	 * @param value the new value of osjInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOsjInd
     */
    public void setOsjInd(String value)
        throws CopyObjectException
    {
        validateString("osjInd", 6, value);
        replaceBytes(284, 290, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of otherBdCode.
	 * @return the value of otherBdCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOtherBdCode
     */
    public String getOtherBdCode()
    {
        return convertFromHost(Converter.ALPHANUM, 9, 0, getBytes(290, 299)).trim();
    }
    	
    /**
     * Set the value of otherBdCode.
	 * @param value the new value of otherBdCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOtherBdCode
     */
    public void setOtherBdCode(String value)
        throws CopyObjectException
    {
        validateString("otherBdCode", 9, value);
        replaceBytes(290, 299, convertToHost(Converter.ALPHANUM, 9, 0, value));
    }
    
    /**
     * Get the value of houseAccount.
	 * @return the value of houseAccount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHouseAccount
     */
    public String getHouseAccount()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(299, 300)).trim();
    }
    	
    /**
     * Set the value of houseAccount.
	 * @param value the new value of houseAccount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHouseAccount
     */
    public void setHouseAccount(String value)
        throws CopyObjectException
    {
        validateString("houseAccount", 1, value);
        replaceBytes(299, 300, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of templateInd.
	 * @return the value of templateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateInd
     */
    public String getTemplateInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(300, 301)).trim();
    }
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value)
        throws CopyObjectException
    {
        validateString("templateInd", 1, value);
        replaceBytes(300, 301, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of templateSupId.
	 * @return the value of templateSupId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateSupId
     */
    public String getTemplateSupId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(301, 311)).trim();
    }
    	
    /**
     * Set the value of templateSupId.
	 * @param value the new value of templateSupId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateSupId
     */
    public void setTemplateSupId(String value)
        throws CopyObjectException
    {
        validateString("templateSupId", 10, value);
        replaceBytes(301, 311, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of templateSupPro.
	 * @return the value of templateSupPro.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTemplateSupPro
     */
    public String getTemplateSupPro()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(311, 314)).trim();
    }
    	
    /**
     * Set the value of templateSupPro.
	 * @param value the new value of templateSupPro.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTemplateSupPro
     */
    public void setTemplateSupPro(String value)
        throws CopyObjectException
    {
        validateString("templateSupPro", 3, value);
        replaceBytes(311, 314, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of positionTypeInd.
	 * @return the value of positionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeInd
     */
    public String getPositionTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(314, 316)).trim();
    }
    	
    /**
     * Set the value of positionTypeInd.
	 * @param value the new value of positionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPositionTypeInd
     */
    public void setPositionTypeInd(String value)
        throws CopyObjectException
    {
        validateString("positionTypeInd", 2, value);
        replaceBytes(314, 316, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of positionTypeIndNum.
	 * @return the value of positionTypeIndNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeIndNum
     */
    public Long getPositionTypeIndNum()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(314, 316)));
    }
    	
    /**
     * Set the value of positionTypeIndNum.
	 * @param value the new value of positionTypeIndNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPositionTypeIndNum
     */
    public void setPositionTypeIndNum(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("positionTypeIndNum", 2, 0, value);
        replaceBytes(314, 316, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of distTableId.
	 * @return the value of distTableId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistTableId
     */
    public String getDistTableId()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(316, 319)).trim();
    }
    	
    /**
     * Set the value of distTableId.
	 * @param value the new value of distTableId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistTableId
     */
    public void setDistTableId(String value)
        throws CopyObjectException
    {
        validateString("distTableId", 3, value);
        replaceBytes(316, 319, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of revertAgentId.
	 * @return the value of revertAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertAgentId
     */
    public String getRevertAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(319, 329)).trim();
    }
    	
    /**
     * Set the value of revertAgentId.
	 * @param value the new value of revertAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertAgentId
     */
    public void setRevertAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("revertAgentId", 10, value);
        replaceBytes(319, 329, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of revertAgentPro.
	 * @return the value of revertAgentPro.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRevertAgentPro
     */
    public String getRevertAgentPro()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(329, 332)).trim();
    }
    	
    /**
     * Set the value of revertAgentPro.
	 * @param value the new value of revertAgentPro.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRevertAgentPro
     */
    public void setRevertAgentPro(String value)
        throws CopyObjectException
    {
        validateString("revertAgentPro", 3, value);
        replaceBytes(329, 332, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of serviceDate.
	 * @return the value of serviceDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServiceDate
     */
    public Date getServiceDate()
    {
        return getDate(332, 340);
    }
    	
    /**
     * Set the value of serviceDate.
	 * @param value the new value of serviceDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServiceDate
     */
    public void setServiceDate(Date value)
        throws CopyObjectException
    {
        setDate("serviceDate", 332, 340, value);
    }
    
    /**
     * Get the value of initialCreateTimestamp.
	 * @return the value of initialCreateTimestamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInitialCreateTimestamp
     */
    public String getInitialCreateTimestamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(340, 366)).trim();
    }
    	
    /**
     * Set the value of initialCreateTimestamp.
	 * @param value the new value of initialCreateTimestamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInitialCreateTimestamp
     */
    public void setInitialCreateTimestamp(String value)
        throws CopyObjectException
    {
        validateString("initialCreateTimestamp", 26, value);
        replaceBytes(340, 366, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    
    /**
     * Get the value of cafVestingCode.
	 * @return the value of cafVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCafVestingCode
     */
    public String getCafVestingCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(366, 368)).trim();
    }
    	
    /**
     * Set the value of cafVestingCode.
	 * @param value the new value of cafVestingCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCafVestingCode
     */
    public void setCafVestingCode(String value)
        throws CopyObjectException
    {
        validateString("cafVestingCode", 2, value);
        replaceBytes(366, 368, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get List supporting agreementMainPlanTableOverrideData occurs.
	 * @return the list supporting agreementMainPlanTableOverrideData occurs.
	 */
    public List<AgreementMainPlanTableOverrideData> getAgreementMainPlanTableOverrideData() {
        return agreementMainPlanTableOverrideData;
    }
    
    /**
     * Create an new instance of AgreementMainPlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgreementMainPlanTableOverrideData createAgreementMainPlanTableOverrideData() 
        throws CopyObjectException
    {
        AgreementMainPlanTableOverrideDataCopyObject obj = new AgreementMainPlanTableOverrideDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgreementMainPlanTableOverrideDataCopyObject from List supporting agreementMainPlanTableOverrideData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgreementMainPlanTableOverrideData(AgreementMainPlanTableOverrideData value) {
        return agreementMainPlanTableOverrideData.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgreementMainPlanTableOverrideData(), e);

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
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "TerminationDate", detailList);
        addDetail(prefix, "TemplateId", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "HierarchyLevel", detailList);
        addDetail(prefix, "Filler1", detailList);
        addDetail(prefix, "ContractTypeCode", detailList);
        addDetail(prefix, "AdvancePlanCode", detailList);
        addDetail(prefix, "RevertLevel", detailList);
        addDetail(prefix, "ReversionCode", detailList);
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
        addDetail(prefix, "ReferralFeeInd", detailList);
        addDetail(prefix, "NetCommissionInd", detailList);
        addDetail(prefix, "NetCommEligibilityDate", detailList);
        addDetail(prefix, "TerminationReason", detailList);
        addDetail(prefix, "ServiceFeeInd", detailList);
        addDetail(prefix, "ExpenseAllowanceInd", detailList);
        addDetail(prefix, "RegionNumber", detailList);
        addDetail(prefix, "WaccIndicator", detailList);
        addDetail(prefix, "DartEffectiveDate", detailList);
        addDetail(prefix, "DartTerminDate", detailList);
        addDetail(prefix, "AgentTermStatus", detailList);
        addDetail(prefix, "FicaInd", detailList);
        addDetail(prefix, "TranslNumber", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        addDetail(prefix, "BrokerDealerNum", detailList);
        addDetail(prefix, "BdBranchNum", detailList);
        addDetail(prefix, "OsjInd", detailList);
        addDetail(prefix, "OtherBdCode", detailList);
        addDetail(prefix, "HouseAccount", detailList);
        addDetail(prefix, "TemplateInd", detailList);
        addDetail(prefix, "TemplateSupId", detailList);
        addDetail(prefix, "TemplateSupPro", detailList);
        addDetail(prefix, "PositionTypeInd", detailList);
        addDetail(prefix, "DistTableId", detailList);
        addDetail(prefix, "RevertAgentId", detailList);
        addDetail(prefix, "RevertAgentPro", detailList);
        addDetail(prefix, "ServiceDate", detailList);
        addDetail(prefix, "InitialCreateTimestamp", detailList);
        addDetail(prefix, "CafVestingCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgreementMainPlanTableOverrideData", getAgreementMainPlanTableOverrideData()));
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
        builder.append("AgentProfile", getAgentProfile());
        builder.append("TerminationDate", getTerminationDate());
        builder.append("TemplateId", getTemplateId());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("HierarchyLevel", getHierarchyLevel());
        builder.append("Filler1", getFiller1());
        builder.append("ContractTypeCode", getContractTypeCode());
        builder.append("AdvancePlanCode", getAdvancePlanCode());
        builder.append("RevertLevel", getRevertLevel());
        builder.append("ReversionCode", getReversionCode());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        builder.append("ReferralFeeInd", getReferralFeeInd());
        builder.append("NetCommissionInd", getNetCommissionInd());
        builder.append("NetCommEligibilityDate", getNetCommEligibilityDate());
        builder.append("TerminationReason", getTerminationReason());
        builder.append("ServiceFeeInd", getServiceFeeInd());
        builder.append("ExpenseAllowanceInd", getExpenseAllowanceInd());
        builder.append("RegionNumber", getRegionNumber());
        builder.append("WaccIndicator", getWaccIndicator());
        builder.append("DartEffectiveDate", getDartEffectiveDate());
        builder.append("DartTerminDate", getDartTerminDate());
        builder.append("AgentTermStatus", getAgentTermStatus());
        builder.append("FicaInd", getFicaInd());
        builder.append("TranslNumber", getTranslNumber());
        builder.append("TimeStamp", getTimeStamp());
        builder.append("BrokerDealerNum", getBrokerDealerNum());
        builder.append("BdBranchNum", getBdBranchNum());
        builder.append("OsjInd", getOsjInd());
        builder.append("OtherBdCode", getOtherBdCode());
        builder.append("HouseAccount", getHouseAccount());
        builder.append("TemplateInd", getTemplateInd());
        builder.append("TemplateSupId", getTemplateSupId());
        builder.append("TemplateSupPro", getTemplateSupPro());
        builder.append("PositionTypeInd", getPositionTypeInd());
        builder.append("PositionTypeIndNum", getPositionTypeIndNum());
        builder.append("DistTableId", getDistTableId());
        builder.append("RevertAgentId", getRevertAgentId());
        builder.append("RevertAgentPro", getRevertAgentPro());
        builder.append("ServiceDate", getServiceDate());
        builder.append("InitialCreateTimestamp", getInitialCreateTimestamp());
        builder.append("CafVestingCode", getCafVestingCode());
        builder.append("AgreementMainPlanTableOverrideData", getAgreementMainPlanTableOverrideData());
        return builder.toString();
	}
}
