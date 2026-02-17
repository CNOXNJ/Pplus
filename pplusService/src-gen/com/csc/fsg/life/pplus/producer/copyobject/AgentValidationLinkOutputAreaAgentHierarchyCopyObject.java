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

import com.csc.fsg.life.pplus.producer.bo.AgentValidationLinkOutputAreaAgentHierarchy;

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
 *  Copy Object class that represents copybook CIUAXHBB.
 */
public class AgentValidationLinkOutputAreaAgentHierarchyCopyObject
    extends CopyObject 
    implements AgentValidationLinkOutputAreaAgentHierarchy 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentValidationLinkOutputAreaAgentHierarchyCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentValidationLinkOutputAreaAgentHierarchyCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[57];
        try {
            setAgentId("");
            setAgentProfile("");
            setHierarchyLevel("");
            setContractTypeCode("");
            setLicenseStatus("");
            setCommissionRateOverride(new Double(0.0));
            setTableEntryOverride("");
            setOverrideIndicator("");
            setWaccIndicator("");
            setBrokerDealerNum("");
            setPositionTypeInd("");
            setValidationIndicatorCvg("");
            setValidationIndicatorSeq("");
            setLicenseErrorCode("");
            setCafOtoCode("");
            replaceBytes(51, 57, convertToHost(Converter.ALPHANUM, 6, 0, ""));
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
	 * Create a AgentValidationLinkOutputAreaAgentHierarchyCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentValidationLinkOutputAreaAgentHierarchyCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 57)
            throw new CopyObjectException("Invalid length for AgentValidationLinkOutputAreaAgentHierarchy copybook, length must be less than 57 but length is " + copybookData.length);
               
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
		return "CIUAXHBB";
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
    public boolean isAgentValidationLinkOutputAreaAgentHierarchyPopulated()
        throws CopyObjectException
    {
        if (getAgentId().trim().length() != 0)
            return true;
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getHierarchyLevel().trim().length() != 0)
            return true;
        if (getContractTypeCode().trim().length() != 0)
            return true;
        if (getLicenseStatus().trim().length() != 0)
            return true;
        if (getCommissionRateOverride().doubleValue() != 0.0)
            return true;
        if (getTableEntryOverride().trim().length() != 0)
            return true;
        if (getOverrideIndicator().trim().length() != 0)
            return true;
        if (getWaccIndicator().trim().length() != 0)
            return true;
        if (getBrokerDealerNum().trim().length() != 0)
            return true;
        if (getPositionTypeInd().trim().length() != 0)
            return true;
        if (getValidationIndicatorCvg().trim().length() != 0)
            return true;
        if (getValidationIndicatorSeq().trim().length() != 0)
            return true;
        if (getLicenseErrorCode().trim().length() != 0)
            return true;
        if (getCafOtoCode().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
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
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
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
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of hierarchyLevel.
	 * @return the value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyLevel
     */
    public String getHierarchyLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(13, 15)).trim();
    }
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(String value)
        throws CopyObjectException
    {
        validateString("hierarchyLevel", 2, value);
        replaceBytes(13, 15, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of contractTypeCode.
	 * @return the value of contractTypeCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractTypeCode
     */
    public String getContractTypeCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(15, 21)).trim();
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
        replaceBytes(15, 21, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of licenseStatus.
	 * @return the value of licenseStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseStatus
     */
    public String getLicenseStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(21, 22)).trim();
    }
    	
    /**
     * Set the value of licenseStatus.
	 * @param value the new value of licenseStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseStatus
     */
    public void setLicenseStatus(String value)
        throws CopyObjectException
    {
        validateString("licenseStatus", 1, value);
        replaceBytes(21, 22, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionRateOverride.
	 * @return the value of commissionRateOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionRateOverride
     */
    public Double getCommissionRateOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 5, 6, getBytes(22, 27)));
    }
    	
    /**
     * Set the value of commissionRateOverride.
	 * @param value the new value of commissionRateOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionRateOverride
     */
    public void setCommissionRateOverride(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionRateOverride", 5, 6, value);
        replaceBytes(22, 27, convertToHost(Converter.SPACKED, 5, 6, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of tableEntryOverride.
	 * @return the value of tableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTableEntryOverride
     */
    public String getTableEntryOverride()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(27, 30)).trim();
    }
    	
    /**
     * Set the value of tableEntryOverride.
	 * @param value the new value of tableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTableEntryOverride
     */
    public void setTableEntryOverride(String value)
        throws CopyObjectException
    {
        validateString("tableEntryOverride", 3, value);
        replaceBytes(27, 30, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of overrideIndicator.
	 * @return the value of overrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverrideIndicator
     */
    public String getOverrideIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(30, 31)).trim();
    }
    	
    /**
     * Set the value of overrideIndicator.
	 * @param value the new value of overrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverrideIndicator
     */
    public void setOverrideIndicator(String value)
        throws CopyObjectException
    {
        validateString("overrideIndicator", 1, value);
        replaceBytes(30, 31, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of waccIndicator.
	 * @return the value of waccIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setWaccIndicator
     */
    public String getWaccIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(31, 32)).trim();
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
        replaceBytes(31, 32, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of brokerDealerNum.
	 * @return the value of brokerDealerNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBrokerDealerNum
     */
    public String getBrokerDealerNum()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(32, 37)).trim();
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
        replaceBytes(32, 37, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of positionTypeInd.
	 * @return the value of positionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeInd
     */
    public String getPositionTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(37, 39)).trim();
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
        replaceBytes(37, 39, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of positionTypeIndNum.
	 * @return the value of positionTypeIndNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeIndNum
     */
    public Long getPositionTypeIndNum()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(37, 39)));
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
        replaceBytes(37, 39, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of validationIndicatorCvg.
	 * @return the value of validationIndicatorCvg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setValidationIndicatorCvg
     */
    public String getValidationIndicatorCvg()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(39, 40)).trim();
    }
    	
    /**
     * Set the value of validationIndicatorCvg.
	 * @param value the new value of validationIndicatorCvg.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getValidationIndicatorCvg
     */
    public void setValidationIndicatorCvg(String value)
        throws CopyObjectException
    {
        validateString("validationIndicatorCvg", 1, value);
        replaceBytes(39, 40, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of validationIndicatorSeq.
	 * @return the value of validationIndicatorSeq.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setValidationIndicatorSeq
     */
    public String getValidationIndicatorSeq()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(40, 41)).trim();
    }
    	
    /**
     * Set the value of validationIndicatorSeq.
	 * @param value the new value of validationIndicatorSeq.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getValidationIndicatorSeq
     */
    public void setValidationIndicatorSeq(String value)
        throws CopyObjectException
    {
        validateString("validationIndicatorSeq", 1, value);
        replaceBytes(40, 41, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licenseErrorCode.
	 * @return the value of licenseErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseErrorCode
     */
    public String getLicenseErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(41, 45)).trim();
    }
    	
    /**
     * Set the value of licenseErrorCode.
	 * @param value the new value of licenseErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseErrorCode
     */
    public void setLicenseErrorCode(String value)
        throws CopyObjectException
    {
        validateString("licenseErrorCode", 4, value);
        replaceBytes(41, 45, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of cafOtoCode.
	 * @return the value of cafOtoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCafOtoCode
     */
    public String getCafOtoCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(45, 51)).trim();
    }
    	
    /**
     * Set the value of cafOtoCode.
	 * @param value the new value of cafOtoCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCafOtoCode
     */
    public void setCafOtoCode(String value)
        throws CopyObjectException
    {
        validateString("cafOtoCode", 6, value);
        replaceBytes(45, 51, convertToHost(Converter.ALPHANUM, 6, 0, value));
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
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "HierarchyLevel", detailList);
        addDetail(prefix, "ContractTypeCode", detailList);
        addDetail(prefix, "LicenseStatus", detailList);
        addDetail(prefix, "CommissionRateOverride", detailList);
        addDetail(prefix, "TableEntryOverride", detailList);
        addDetail(prefix, "OverrideIndicator", detailList);
        addDetail(prefix, "WaccIndicator", detailList);
        addDetail(prefix, "BrokerDealerNum", detailList);
        addDetail(prefix, "PositionTypeInd", detailList);
        addDetail(prefix, "ValidationIndicatorCvg", detailList);
        addDetail(prefix, "ValidationIndicatorSeq", detailList);
        addDetail(prefix, "LicenseErrorCode", detailList);
        addDetail(prefix, "CafOtoCode", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("HierarchyLevel", getHierarchyLevel());
        builder.append("ContractTypeCode", getContractTypeCode());
        builder.append("LicenseStatus", getLicenseStatus());
        builder.append("CommissionRateOverride", getCommissionRateOverride());
        builder.append("TableEntryOverride", getTableEntryOverride());
        builder.append("OverrideIndicator", getOverrideIndicator());
        builder.append("WaccIndicator", getWaccIndicator());
        builder.append("BrokerDealerNum", getBrokerDealerNum());
        builder.append("PositionTypeInd", getPositionTypeInd());
        builder.append("PositionTypeIndNum", getPositionTypeIndNum());
        builder.append("ValidationIndicatorCvg", getValidationIndicatorCvg());
        builder.append("ValidationIndicatorSeq", getValidationIndicatorSeq());
        builder.append("LicenseErrorCode", getLicenseErrorCode());
        builder.append("CafOtoCode", getCafOtoCode());
        return builder.toString();
	}
}
