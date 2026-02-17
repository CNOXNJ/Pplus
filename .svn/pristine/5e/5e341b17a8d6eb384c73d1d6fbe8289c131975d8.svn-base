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

import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatePlanTableOverrideData;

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
 *  Copy Object class that represents copybook CXGDOACX.
 */
public class AgentCommissionTemplatePlanTableOverrideDataCopyObject
    extends CopyObject 
    implements AgentCommissionTemplatePlanTableOverrideData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentCommissionTemplatePlanTableOverrideDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentCommissionTemplatePlanTableOverrideDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[15];
        try {
            setCoveragePlanCode("");
            setProductCode("");
            setCommissionRateOverride(new Double(0.0));
            setTableEntryOverride("");
            setOverrideIndicator("");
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
            setProductCode(getDefaultString("productCode", AgentCommissionTemplatePlanTableOverrideData.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AgentCommissionTemplatePlanTableOverrideDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentCommissionTemplatePlanTableOverrideDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 15)
            throw new CopyObjectException("Invalid length for AgentCommissionTemplatePlanTableOverrideData copybook, length must be less than 15 but length is " + copybookData.length);
               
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
		return "CXGDOACX";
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
    public boolean isAgentCommissionTemplatePlanTableOverrideDataPopulated()
        throws CopyObjectException
    {
        if (getCoveragePlanCode().trim().length() != 0)
            return true;
        if (getProductCode().trim().length() != 0)
            return true;
        if (getCommissionRateOverride().doubleValue() != 0.0)
            return true;
        if (getTableEntryOverride().trim().length() != 0)
            return true;
        if (getOverrideIndicator().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of coveragePlanCode.
	 * @return the value of coveragePlanCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoveragePlanCode
     */
    public String getCoveragePlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(0, 6)).trim();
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
        replaceBytes(0, 6, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of productCode.
	 * @return the value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductCode
     */
    public String getProductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(6, 8)).trim();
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
        replaceBytes(6, 8, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of commissionRateOverride.
	 * @return the value of commissionRateOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionRateOverride
     */
    public Double getCommissionRateOverride()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(8, 11)));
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
        validateDouble("commissionRateOverride", 3, 2, value);
        replaceBytes(8, 11, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of tableEntryOverride.
	 * @return the value of tableEntryOverride.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTableEntryOverride
     */
    public String getTableEntryOverride()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(11, 14)).trim();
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
        replaceBytes(11, 14, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of overrideIndicator.
	 * @return the value of overrideIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverrideIndicator
     */
    public String getOverrideIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(14, 15)).trim();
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
        replaceBytes(14, 15, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("productCode", getProductCode(), e);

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
        addDetail(prefix, "CoveragePlanCode", detailList);
        addDetail(prefix, "ProductCode", detailList);
        addDetail(prefix, "CommissionRateOverride", detailList);
        addDetail(prefix, "TableEntryOverride", detailList);
        addDetail(prefix, "OverrideIndicator", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CoveragePlanCode", getCoveragePlanCode());
        builder.append("ProductCode", getProductCode());
        builder.append("CommissionRateOverride", getCommissionRateOverride());
        builder.append("TableEntryOverride", getTableEntryOverride());
        builder.append("OverrideIndicator", getOverrideIndicator());
        return builder.toString();
	}
}
