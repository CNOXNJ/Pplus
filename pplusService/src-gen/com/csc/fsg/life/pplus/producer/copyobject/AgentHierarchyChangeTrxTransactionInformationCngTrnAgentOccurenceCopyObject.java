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

import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence;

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
 *  Copy Object class that represents copybook CIUAOAGE.
 */
public class AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject
    extends CopyObject 
    implements AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[33];
        try {
            setCngTrnAgentId("");
            setCngTrnAgentProfile("");
            setCngTrnAgentRoleCode("");
            setCngTrnHierarchyLevel(new Long(0));
            setCngTrnContractType("");
            setCngTrnLicenseStatus("");
            setCngTrnCommRateOvride(new Double(0.0));
            setCngTrnTableEntryOverride("");
            setCngTrnOverrideIndicator("");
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
	 * Create a AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurenceCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 33)
            throw new CopyObjectException("Invalid length for AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence copybook, length must be less than 33 but length is " + copybookData.length);
               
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
		return "CIUAOAGE";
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
    public boolean isAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurencePopulated()
        throws CopyObjectException
    {
        if (getCngTrnAgentId().trim().length() != 0)
            return true;
        if (getCngTrnAgentProfile().trim().length() != 0)
            return true;
        if (getCngTrnAgentRoleCode().trim().length() != 0)
            return true;
        if (getCngTrnHierarchyLevel().longValue() != 0)
            return true;
        if (getCngTrnContractType().trim().length() != 0)
            return true;
        if (getCngTrnLicenseStatus().trim().length() != 0)
            return true;
        if (getCngTrnCommRateOvride().doubleValue() != 0.0)
            return true;
        if (getCngTrnTableEntryOverride().trim().length() != 0)
            return true;
        if (getCngTrnOverrideIndicator().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of cngTrnAgentId.
	 * @return the value of cngTrnAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnAgentId
     */
    public String getCngTrnAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
    }
    	
    /**
     * Set the value of cngTrnAgentId.
	 * @param value the new value of cngTrnAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnAgentId
     */
    public void setCngTrnAgentId(String value)
        throws CopyObjectException
    {
        validateString("cngTrnAgentId", 10, value);
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of cngTrnAgentProfile.
	 * @return the value of cngTrnAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnAgentProfile
     */
    public String getCngTrnAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of cngTrnAgentProfile.
	 * @param value the new value of cngTrnAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnAgentProfile
     */
    public void setCngTrnAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("cngTrnAgentProfile", 3, value);
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of cngTrnAgentRoleCode.
	 * @return the value of cngTrnAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnAgentRoleCode
     */
    public String getCngTrnAgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(13, 15)).trim();
    }
    	
    /**
     * Set the value of cngTrnAgentRoleCode.
	 * @param value the new value of cngTrnAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnAgentRoleCode
     */
    public void setCngTrnAgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("cngTrnAgentRoleCode", 2, value);
        replaceBytes(13, 15, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of cngTrnHierarchyLevel.
	 * @return the value of cngTrnHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnHierarchyLevel
     */
    public Long getCngTrnHierarchyLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(15, 17)));
    }
    	
    /**
     * Set the value of cngTrnHierarchyLevel.
	 * @param value the new value of cngTrnHierarchyLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnHierarchyLevel
     */
    public void setCngTrnHierarchyLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("cngTrnHierarchyLevel", 2, 0, value);
        replaceBytes(15, 17, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of cngTrnContractType.
	 * @return the value of cngTrnContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnContractType
     */
    public String getCngTrnContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(17, 23)).trim();
    }
    	
    /**
     * Set the value of cngTrnContractType.
	 * @param value the new value of cngTrnContractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnContractType
     */
    public void setCngTrnContractType(String value)
        throws CopyObjectException
    {
        validateString("cngTrnContractType", 6, value);
        replaceBytes(17, 23, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of cngTrnLicenseStatus.
	 * @return the value of cngTrnLicenseStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnLicenseStatus
     */
    public String getCngTrnLicenseStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(23, 24)).trim();
    }
    	
    /**
     * Set the value of cngTrnLicenseStatus.
	 * @param value the new value of cngTrnLicenseStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnLicenseStatus
     */
    public void setCngTrnLicenseStatus(String value)
        throws CopyObjectException
    {
        validateString("cngTrnLicenseStatus", 1, value);
        replaceBytes(23, 24, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of cngTrnCommRateOvride.
	 * @return the value of cngTrnCommRateOvride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnCommRateOvride
     */
    public Double getCngTrnCommRateOvride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 5, 6, getBytes(24, 29)));
    }
    	
    /**
     * Set the value of cngTrnCommRateOvride.
	 * @param value the new value of cngTrnCommRateOvride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnCommRateOvride
     */
    public void setCngTrnCommRateOvride(Double value)
        throws CopyObjectException
    {
        validateDouble("cngTrnCommRateOvride", 5, 6, value);
        replaceBytes(24, 29, convertToHost(Converter.SPACKED, 5, 6, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of cngTrnCommRateOvrideX.
	 * @return the value of cngTrnCommRateOvrideX.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnCommRateOvrideX
     */
    public String getCngTrnCommRateOvrideX()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(24, 29)).trim();
    }
    	
    /**
     * Set the value of cngTrnCommRateOvrideX.
	 * @param value the new value of cngTrnCommRateOvrideX.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnCommRateOvrideX
     */
    public void setCngTrnCommRateOvrideX(String value)
        throws CopyObjectException
    {
        validateString("cngTrnCommRateOvrideX", 5, value);
        replaceBytes(24, 29, convertToHost(Converter.ALPHANUM, 5, 0, value));
    }
    
    /**
     * Get the value of cngTrnTableEntryOverride.
	 * @return the value of cngTrnTableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnTableEntryOverride
     */
    public String getCngTrnTableEntryOverride()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(29, 32)).trim();
    }
    	
    /**
     * Set the value of cngTrnTableEntryOverride.
	 * @param value the new value of cngTrnTableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnTableEntryOverride
     */
    public void setCngTrnTableEntryOverride(String value)
        throws CopyObjectException
    {
        validateString("cngTrnTableEntryOverride", 3, value);
        replaceBytes(29, 32, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of cngTrnOverrideIndicator.
	 * @return the value of cngTrnOverrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCngTrnOverrideIndicator
     */
    public String getCngTrnOverrideIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(32, 33)).trim();
    }
    	
    /**
     * Set the value of cngTrnOverrideIndicator.
	 * @param value the new value of cngTrnOverrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCngTrnOverrideIndicator
     */
    public void setCngTrnOverrideIndicator(String value)
        throws CopyObjectException
    {
        validateString("cngTrnOverrideIndicator", 1, value);
        replaceBytes(32, 33, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "CngTrnAgentId", detailList);
        addDetail(prefix, "CngTrnAgentProfile", detailList);
        addDetail(prefix, "CngTrnAgentRoleCode", detailList);
        addDetail(prefix, "CngTrnHierarchyLevel", detailList);
        addDetail(prefix, "CngTrnContractType", detailList);
        addDetail(prefix, "CngTrnLicenseStatus", detailList);
        addDetail(prefix, "CngTrnCommRateOvride", detailList);
        addDetail(prefix, "CngTrnTableEntryOverride", detailList);
        addDetail(prefix, "CngTrnOverrideIndicator", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CngTrnAgentId", getCngTrnAgentId());
        builder.append("CngTrnAgentProfile", getCngTrnAgentProfile());
        builder.append("CngTrnAgentRoleCode", getCngTrnAgentRoleCode());
        builder.append("CngTrnHierarchyLevel", getCngTrnHierarchyLevel());
        builder.append("CngTrnContractType", getCngTrnContractType());
        builder.append("CngTrnLicenseStatus", getCngTrnLicenseStatus());
        builder.append("CngTrnCommRateOvride", getCngTrnCommRateOvride());
        builder.append("CngTrnCommRateOvrideX", getCngTrnCommRateOvrideX());
        builder.append("CngTrnTableEntryOverride", getCngTrnTableEntryOverride());
        builder.append("CngTrnOverrideIndicator", getCngTrnOverrideIndicator());
        return builder.toString();
	}
}
