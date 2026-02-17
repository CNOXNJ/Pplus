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

import com.csc.fsg.life.pplus.producer.bo.AgentPersonalBrokerDealerData;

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
 *  Copy Object class that represents copybook CXGUOAP1.
 */
public class AgentPersonalBrokerDealerDataCopyObject
    extends CopyObject 
    implements AgentPersonalBrokerDealerData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentPersonalBrokerDealerDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentPersonalBrokerDealerDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[66];
        setClearinghouseName("");
        setTradePartnerIdNum("");
        setStartDate(null);
        setEendDate(null);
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
        setClearinghouseName(getDefaultString("clearinghouseName", AgentPersonalBrokerDealerData.class));

        initialized = true;
    }

    /**
	 * Create a AgentPersonalBrokerDealerDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentPersonalBrokerDealerDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 66)
            throw new CopyObjectException("Invalid length for AgentPersonalBrokerDealerData copybook, length must be less than 66 but length is " + copybookData.length);
               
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
		return "CXGUOAP1";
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
    public boolean isAgentPersonalBrokerDealerDataPopulated()
        throws CopyObjectException
    {
        if (getClearinghouseName().trim().length() != 0)
            return true;
        if (getTradePartnerIdNum().trim().length() != 0)
            return true;
        if (getStartDate() != null)
            return true;
        if (getEendDate() != null)
            return true;
        return false;
    }
    
    /**
     * Get the value of clearinghouseName.
	 * @return the value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseName
     */
    public String getClearinghouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(0, 30)).trim();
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
        replaceBytes(0, 30, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of tradePartnerIdNum.
	 * @return the value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartnerIdNum
     */
    public String getTradePartnerIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(30, 50)).trim();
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
        replaceBytes(30, 50, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of startDate.
	 * @return the value of startDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStartDate
     */
    public Date getStartDate()
    {
        return getDate(50, 58);
    }
    	
    /**
     * Set the value of startDate.
	 * @param value the new value of startDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStartDate
     */
    public void setStartDate(Date value)
        throws CopyObjectException
    {
        setDate("startDate", 50, 58, value);
    }
    
    /**
     * Get the value of eendDate.
	 * @return the value of eendDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEendDate
     */
    public Date getEendDate()
    {
        return getDate(58, 66);
    }
    	
    /**
     * Set the value of eendDate.
	 * @param value the new value of eendDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEendDate
     */
    public void setEendDate(Date value)
        throws CopyObjectException
    {
        setDate("eendDate", 58, 66, value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("clearinghouseName", getClearinghouseName(), e);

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
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "TradePartnerIdNum", detailList);
        addDetail(prefix, "StartDate", detailList);
        addDetail(prefix, "EendDate", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("TradePartnerIdNum", getTradePartnerIdNum());
        builder.append("StartDate", getStartDate());
        builder.append("EendDate", getEendDate());
        return builder.toString();
	}
}
