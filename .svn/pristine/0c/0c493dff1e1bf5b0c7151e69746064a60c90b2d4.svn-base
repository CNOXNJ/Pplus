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

import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformationProducerInfo;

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
public class PolicyAddTrxTransactionInformationProducerInfoCopyObject
    extends CopyObject 
    implements PolicyAddTrxTransactionInformationProducerInfo 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyAddTrxTransactionInformationProducerInfoCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyAddTrxTransactionInformationProducerInfoCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[28];
        try {
            setLevel1AgentId("");
            setLevel1AgentProfile("");
            setCommissionPercent1st(new Double(0.0));
            setCommissionPercentRnl(new Double(0.0));
            setProductionPercent1st(new Double(0.0));
            setProductionPercentRnl(new Double(0.0));
            setSalesGroup("");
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
	 * Create a PolicyAddTrxTransactionInformationProducerInfoCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyAddTrxTransactionInformationProducerInfoCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 28)
            throw new CopyObjectException("Invalid length for PolicyAddTrxTransactionInformationProducerInfo copybook, length must be less than 28 but length is " + copybookData.length);
               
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
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isPolicyAddTrxTransactionInformationProducerInfoPopulated()
        throws CopyObjectException
    {
        if (getLevel1AgentId().trim().length() != 0)
            return true;
        if (getLevel1AgentProfile().trim().length() != 0)
            return true;
        if (getCommissionPercent1st().doubleValue() != 0.0)
            return true;
        if (getCommissionPercentRnl().doubleValue() != 0.0)
            return true;
        if (getProductionPercent1st().doubleValue() != 0.0)
            return true;
        if (getProductionPercentRnl().doubleValue() != 0.0)
            return true;
        if (getSalesGroup().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of level1AgentId.
	 * @return the value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentId
     */
    public String getLevel1AgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(0, 10)).trim();
    }
    	
    /**
     * Set the value of level1AgentId.
	 * @param value the new value of level1AgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentId
     */
    public void setLevel1AgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("level1AgentId", 10, value);
        replaceBytes(0, 10, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of level1AgentProfile.
	 * @return the value of level1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AgentProfile
     */
    public String getLevel1AgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(10, 13)).trim();
    }
    	
    /**
     * Set the value of level1AgentProfile.
	 * @param value the new value of level1AgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AgentProfile
     */
    public void setLevel1AgentProfile(String value)
        throws CopyObjectException
    {
        validateString("level1AgentProfile", 3, value);
        replaceBytes(10, 13, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of commissionPercent1st.
	 * @return the value of commissionPercent1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercent1st
     */
    public Double getCommissionPercent1st()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(13, 16)));
    }
    	
    /**
     * Set the value of commissionPercent1st.
	 * @param value the new value of commissionPercent1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercent1st
     */
    public void setCommissionPercent1st(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercent1st", 3, 2, value);
        replaceBytes(13, 16, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of commissionPercentRnl.
	 * @return the value of commissionPercentRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionPercentRnl
     */
    public Double getCommissionPercentRnl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(16, 19)));
    }
    	
    /**
     * Set the value of commissionPercentRnl.
	 * @param value the new value of commissionPercentRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionPercentRnl
     */
    public void setCommissionPercentRnl(Double value)
        throws CopyObjectException
    {
        validateDouble("commissionPercentRnl", 3, 2, value);
        replaceBytes(16, 19, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercent1st.
	 * @return the value of productionPercent1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercent1st
     */
    public Double getProductionPercent1st()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(19, 22)));
    }
    	
    /**
     * Set the value of productionPercent1st.
	 * @param value the new value of productionPercent1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercent1st
     */
    public void setProductionPercent1st(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercent1st", 3, 2, value);
        replaceBytes(19, 22, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of productionPercentRnl.
	 * @return the value of productionPercentRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductionPercentRnl
     */
    public Double getProductionPercentRnl()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(22, 25)));
    }
    	
    /**
     * Set the value of productionPercentRnl.
	 * @param value the new value of productionPercentRnl.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductionPercentRnl
     */
    public void setProductionPercentRnl(Double value)
        throws CopyObjectException
    {
        validateDouble("productionPercentRnl", 3, 2, value);
        replaceBytes(22, 25, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of salesGroup.
	 * @return the value of salesGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSalesGroup
     */
    public String getSalesGroup()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(25, 28)).trim();
    }
    	
    /**
     * Set the value of salesGroup.
	 * @param value the new value of salesGroup.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSalesGroup
     */
    public void setSalesGroup(String value)
        throws CopyObjectException
    {
        validateString("salesGroup", 3, value);
        replaceBytes(25, 28, convertToHost(Converter.ALPHANUM, 3, 0, value));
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
        addDetail(prefix, "Level1AgentId", detailList);
        addDetail(prefix, "Level1AgentProfile", detailList);
        addDetail(prefix, "CommissionPercent1st", detailList);
        addDetail(prefix, "CommissionPercentRnl", detailList);
        addDetail(prefix, "ProductionPercent1st", detailList);
        addDetail(prefix, "ProductionPercentRnl", detailList);
        addDetail(prefix, "SalesGroup", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("Level1AgentId", getLevel1AgentId());
        builder.append("Level1AgentProfile", getLevel1AgentProfile());
        builder.append("CommissionPercent1st", getCommissionPercent1st());
        builder.append("CommissionPercentRnl", getCommissionPercentRnl());
        builder.append("ProductionPercent1st", getProductionPercent1st());
        builder.append("ProductionPercentRnl", getProductionPercentRnl());
        builder.append("SalesGroup", getSalesGroup());
        return builder.toString();
	}
}
