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

import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustmentBrokerDealerInfo;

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
 *  Copy Object class that represents copybook CIUAOCJG.
 */
public class PreCalculatedAdjustmentBrokerDealerInfoCopyObject
    extends CopyObject 
    implements PreCalculatedAdjustmentBrokerDealerInfo 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PreCalculatedAdjustmentBrokerDealerInfoCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PreCalculatedAdjustmentBrokerDealerInfoCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[258];
        setTradePartnerIdNum("");
        setClearinghouseName("");
        setTradePartnerCtlNum("");
        setClearinghouseCtlNum("");
        setDistribCustAcctNum("");
        setDistribTrxIdNum("");
        setApplicationCtlNum("");
        setFillerFutureUse("");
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
	 * Create a PreCalculatedAdjustmentBrokerDealerInfoCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PreCalculatedAdjustmentBrokerDealerInfoCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 258)
            throw new CopyObjectException("Invalid length for PreCalculatedAdjustmentBrokerDealerInfo copybook, length must be less than 258 but length is " + copybookData.length);
               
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
		return "CIUAOCJG";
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
     * Get the value of tradePartnerIdNum.
	 * @return the value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartnerIdNum
     */
    public String getTradePartnerIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(0, 20)).trim();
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
        replaceBytes(0, 20, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of clearinghouseName.
	 * @return the value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseName
     */
    public String getClearinghouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(20, 50)).trim();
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
        replaceBytes(20, 50, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of tradePartnerCtlNum.
	 * @return the value of tradePartnerCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartnerCtlNum
     */
    public String getTradePartnerCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(50, 80)).trim();
    }
    	
    /**
     * Set the value of tradePartnerCtlNum.
	 * @param value the new value of tradePartnerCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePartnerCtlNum
     */
    public void setTradePartnerCtlNum(String value)
        throws CopyObjectException
    {
        validateString("tradePartnerCtlNum", 30, value);
        replaceBytes(50, 80, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of clearinghouseCtlNum.
	 * @return the value of clearinghouseCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseCtlNum
     */
    public String getClearinghouseCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(80, 110)).trim();
    }
    	
    /**
     * Set the value of clearinghouseCtlNum.
	 * @param value the new value of clearinghouseCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearinghouseCtlNum
     */
    public void setClearinghouseCtlNum(String value)
        throws CopyObjectException
    {
        validateString("clearinghouseCtlNum", 30, value);
        replaceBytes(80, 110, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distribCustAcctNum.
	 * @return the value of distribCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistribCustAcctNum
     */
    public String getDistribCustAcctNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(110, 140)).trim();
    }
    	
    /**
     * Set the value of distribCustAcctNum.
	 * @param value the new value of distribCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistribCustAcctNum
     */
    public void setDistribCustAcctNum(String value)
        throws CopyObjectException
    {
        validateString("distribCustAcctNum", 30, value);
        replaceBytes(110, 140, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distribTrxIdNum.
	 * @return the value of distribTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistribTrxIdNum
     */
    public String getDistribTrxIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(140, 170)).trim();
    }
    	
    /**
     * Set the value of distribTrxIdNum.
	 * @param value the new value of distribTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistribTrxIdNum
     */
    public void setDistribTrxIdNum(String value)
        throws CopyObjectException
    {
        validateString("distribTrxIdNum", 30, value);
        replaceBytes(140, 170, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of applicationCtlNum.
	 * @return the value of applicationCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplicationCtlNum
     */
    public String getApplicationCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(170, 190)).trim();
    }
    	
    /**
     * Set the value of applicationCtlNum.
	 * @param value the new value of applicationCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getApplicationCtlNum
     */
    public void setApplicationCtlNum(String value)
        throws CopyObjectException
    {
        validateString("applicationCtlNum", 20, value);
        replaceBytes(170, 190, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of fillerFutureUse.
	 * @return the value of fillerFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFillerFutureUse
     */
    public String getFillerFutureUse()
    {
        return convertFromHost(Converter.ALPHANUM, 68, 0, getBytes(190, 258)).trim();
    }
    	
    /**
     * Set the value of fillerFutureUse.
	 * @param value the new value of fillerFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFillerFutureUse
     */
    public void setFillerFutureUse(String value)
        throws CopyObjectException
    {
        validateString("fillerFutureUse", 68, value);
        replaceBytes(190, 258, convertToHost(Converter.ALPHANUM, 68, 0, value));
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
        addDetail(prefix, "TradePartnerIdNum", detailList);
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "TradePartnerCtlNum", detailList);
        addDetail(prefix, "ClearinghouseCtlNum", detailList);
        addDetail(prefix, "DistribCustAcctNum", detailList);
        addDetail(prefix, "DistribTrxIdNum", detailList);
        addDetail(prefix, "ApplicationCtlNum", detailList);
        addDetail(prefix, "FillerFutureUse", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("TradePartnerIdNum", getTradePartnerIdNum());
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("TradePartnerCtlNum", getTradePartnerCtlNum());
        builder.append("ClearinghouseCtlNum", getClearinghouseCtlNum());
        builder.append("DistribCustAcctNum", getDistribCustAcctNum());
        builder.append("DistribTrxIdNum", getDistribTrxIdNum());
        builder.append("ApplicationCtlNum", getApplicationCtlNum());
        builder.append("FillerFutureUse", getFillerFutureUse());
        return builder.toString();
	}
}
