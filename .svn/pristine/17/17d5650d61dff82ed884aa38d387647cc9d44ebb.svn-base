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

import com.csc.fsg.life.pplus.policy.bo.PolicyHistoryProducerInqProdhistIndexLine;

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
 *  Copy Object class that represents copybook CXGDOPHI.
 */
public class PolicyHistoryProducerInqProdhistIndexLineCopyObject
    extends CopyObject 
    implements PolicyHistoryProducerInqProdhistIndexLine 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyHistoryProducerInqProdhistIndexLineCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyHistoryProducerInqProdhistIndexLineCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[34];
        try {
            setAgentId("");
            setAgentFileCode(new Long(0));
            setPaidAgentProfile("");
            setPaidAgentLevel(new Long(0));
            setPaidAgtRoleCode("");
            setTransId("");
            setAmountPaid(new Double(0.0));
            setPositionTypeInd("");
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
	 * Create a PolicyHistoryProducerInqProdhistIndexLineCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyHistoryProducerInqProdhistIndexLineCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 34)
            throw new CopyObjectException("Invalid length for PolicyHistoryProducerInqProdhistIndexLine copybook, length must be less than 34 but length is " + copybookData.length);
               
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
		return "CXGDOPHI";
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
    public boolean isPolicyHistoryProducerInqProdhistIndexLinePopulated()
        throws CopyObjectException
    {
        if (getAgentId().trim().length() != 0)
            return true;
        if (getAgentFileCode().longValue() != 0)
            return true;
        if (getPaidAgentProfile().trim().length() != 0)
            return true;
        if (getPaidAgentLevel().longValue() != 0)
            return true;
        if (getPaidAgtRoleCode().trim().length() != 0)
            return true;
        if (getTransId().trim().length() != 0)
            return true;
        if (getAmountPaid().doubleValue() != 0.0)
            return true;
        if (getPositionTypeInd().trim().length() != 0)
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
     * Get the value of agentFileCode.
	 * @return the value of agentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentFileCode
     */
    public Long getAgentFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 5, 0, getBytes(10, 15)));
    }
    	
    /**
     * Set the value of agentFileCode.
	 * @param value the new value of agentFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentFileCode
     */
    public void setAgentFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("agentFileCode", 5, 0, value);
        replaceBytes(10, 15, convertToHost(Converter.SPACKED, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of paidAgentProfile.
	 * @return the value of paidAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgentProfile
     */
    public String getPaidAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(15, 18)).trim();
    }
    	
    /**
     * Set the value of paidAgentProfile.
	 * @param value the new value of paidAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgentProfile
     */
    public void setPaidAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("paidAgentProfile", 3, value);
        replaceBytes(15, 18, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of paidAgentLevel.
	 * @return the value of paidAgentLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgentLevel
     */
    public Long getPaidAgentLevel()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(18, 20)));
    }
    	
    /**
     * Set the value of paidAgentLevel.
	 * @param value the new value of paidAgentLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgentLevel
     */
    public void setPaidAgentLevel(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("paidAgentLevel", 2, 0, value);
        replaceBytes(18, 20, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of paidAgtRoleCode.
	 * @return the value of paidAgtRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPaidAgtRoleCode
     */
    public String getPaidAgtRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(20, 22)).trim();
    }
    	
    /**
     * Set the value of paidAgtRoleCode.
	 * @param value the new value of paidAgtRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPaidAgtRoleCode
     */
    public void setPaidAgtRoleCode(String value)
        throws CopyObjectException
    {
        validateString("paidAgtRoleCode", 2, value);
        replaceBytes(20, 22, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of transId.
	 * @return the value of transId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTransId
     */
    public String getTransId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(22, 26)).trim();
    }
    	
    /**
     * Set the value of transId.
	 * @param value the new value of transId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTransId
     */
    public void setTransId(String value)
        throws CopyObjectException
    {
        validateString("transId", 4, value);
        replaceBytes(22, 26, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of amountPaid.
	 * @return the value of amountPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAmountPaid
     */
    public Double getAmountPaid()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(26, 32)));
    }
    	
    /**
     * Set the value of amountPaid.
	 * @param value the new value of amountPaid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAmountPaid
     */
    public void setAmountPaid(Double value)
        throws CopyObjectException
    {
        validateDouble("amountPaid", 6, 2, value);
        replaceBytes(26, 32, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of positionTypeInd.
	 * @return the value of positionTypeInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPositionTypeInd
     */
    public String getPositionTypeInd()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(32, 34)).trim();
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
        replaceBytes(32, 34, convertToHost(Converter.ALPHANUM, 2, 0, value));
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
        addDetail(prefix, "AgentFileCode", detailList);
        addDetail(prefix, "PaidAgentProfile", detailList);
        addDetail(prefix, "PaidAgentLevel", detailList);
        addDetail(prefix, "PaidAgtRoleCode", detailList);
        addDetail(prefix, "TransId", detailList);
        addDetail(prefix, "AmountPaid", detailList);
        addDetail(prefix, "PositionTypeInd", detailList);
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
        builder.append("AgentFileCode", getAgentFileCode());
        builder.append("PaidAgentProfile", getPaidAgentProfile());
        builder.append("PaidAgentLevel", getPaidAgentLevel());
        builder.append("PaidAgtRoleCode", getPaidAgtRoleCode());
        builder.append("TransId", getTransId());
        builder.append("AmountPaid", getAmountPaid());
        builder.append("PositionTypeInd", getPositionTypeInd());
        return builder.toString();
	}
}
