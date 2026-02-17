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

import com.csc.fsg.life.pplus.producer.bo.ProducerListAgtList;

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
 *  Copy Object class that represents copybook CXGDOLST.
 */
public class ProducerListAgtListCopyObject
    extends CopyObject 
    implements ProducerListAgtList 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerListAgtListCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerListAgtListCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[275];
        setCompanyCode("");
        setAgencyNumber("");
        setAgentId("");
        setName("");
        setAgentStatus("");
        setAgencyName("");
        setAgentUserArea1("");
        setAgentNpn("");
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

        initialized = true;
    }

    /**
	 * Create a ProducerListAgtListCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerListAgtListCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 275)
            throw new CopyObjectException("Invalid length for ProducerListAgtList copybook, length must be less than 275 but length is " + copybookData.length);
               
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
		return "CXGDOLST";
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
    public boolean isProducerListAgtListPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgencyNumber().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getName().trim().length() != 0)
            return true;
        if (getAgentStatus().trim().length() != 0)
            return true;
        if (getAgencyName().trim().length() != 0)
            return true;
        if (getAgentUserArea1().trim().length() != 0)
            return true;
        if (getAgentNpn().trim().length() != 0)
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
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(3, 9)).trim();
    }
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyNumber", 6, value);
        replaceBytes(3, 9, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(9, 19)).trim();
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
        replaceBytes(9, 19, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of name.
	 * @return the value of name.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setName
     */
    public String getName()
    {
        return convertFromHost(Converter.ALPHANUM, 105, 0, getBytes(19, 124)).trim();
    }
    	
    /**
     * Set the value of name.
	 * @param value the new value of name.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getName
     */
    public void setName(String value)
        throws CopyObjectException
    {
        validateString("name", 105, value);
        replaceBytes(19, 124, convertToHost(Converter.ALPHANUM, 105, 0, value));
    }
    
    /**
     * Get the value of agentStatus.
	 * @return the value of agentStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentStatus
     */
    public String getAgentStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(124, 125)).trim();
    }
    	
    /**
     * Set the value of agentStatus.
	 * @param value the new value of agentStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentStatus
     */
    public void setAgentStatus(String value)
        throws CopyObjectException
    {
        validateString("agentStatus", 1, value);
        replaceBytes(124, 125, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agencyName.
	 * @return the value of agencyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyName
     */
    public String getAgencyName()
    {
        return convertFromHost(Converter.ALPHANUM, 80, 0, getBytes(125, 205)).trim();
    }
    	
    /**
     * Set the value of agencyName.
	 * @param value the new value of agencyName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyName
     */
    public void setAgencyName(String value)
        throws CopyObjectException
    {
        validateString("agencyName", 80, value);
        replaceBytes(125, 205, convertToHost(Converter.ALPHANUM, 80, 0, value));
    }
    
    /**
     * Get the value of agentUserArea1.
	 * @return the value of agentUserArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentUserArea1
     */
    public String getAgentUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(205, 265)).trim();
    }
    	
    /**
     * Set the value of agentUserArea1.
	 * @param value the new value of agentUserArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentUserArea1
     */
    public void setAgentUserArea1(String value)
        throws CopyObjectException
    {
        validateString("agentUserArea1", 60, value);
        replaceBytes(205, 265, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of agentNpn.
	 * @return the value of agentNpn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentNpn
     */
    public String getAgentNpn()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(265, 275)).trim();
    }
    	
    /**
     * Set the value of agentNpn.
	 * @param value the new value of agentNpn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentNpn
     */
    public void setAgentNpn(String value)
        throws CopyObjectException
    {
        validateString("agentNpn", 10, value);
        replaceBytes(265, 275, convertToHost(Converter.ALPHANUM, 10, 0, value));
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
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "AgencyNumber", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "Name", detailList);
        addDetail(prefix, "AgentStatus", detailList);
        addDetail(prefix, "AgencyName", detailList);
        addDetail(prefix, "AgentUserArea1", detailList);
        addDetail(prefix, "AgentNpn", detailList);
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
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("AgentId", getAgentId());
        builder.append("Name", getName());
        builder.append("AgentStatus", getAgentStatus());
        builder.append("AgencyName", getAgencyName());
        builder.append("AgentUserArea1", getAgentUserArea1());
        builder.append("AgentNpn", getAgentNpn());
        return builder.toString();
	}
}
