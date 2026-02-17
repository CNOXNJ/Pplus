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

import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustmentTrxCommonAreaKey;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustmentHeaderInfo;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustmentBrokerDealerInfo;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustmentTransactionData;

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
public class PreCalculatedAdjustmentCopyObject
    extends CopyObject 
    implements PreCalculatedAdjustment 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support PreCalculatedAdjustmentTrxCommonAreaKey external group. */
    private PreCalculatedAdjustmentTrxCommonAreaKeyCopyObject preCalculatedAdjustmentTrxCommonAreaKeyCopyObject;
    
    /** Object to support PreCalculatedAdjustmentHeaderInfo external group. */
    private PreCalculatedAdjustmentHeaderInfoCopyObject preCalculatedAdjustmentHeaderInfoCopyObject;
    
    /** Object to support PreCalculatedAdjustmentBrokerDealerInfo external group. */
    private PreCalculatedAdjustmentBrokerDealerInfoCopyObject preCalculatedAdjustmentBrokerDealerInfoCopyObject;
    
    /** Object to support PreCalculatedAdjustmentTransactionData external group. */
    private PreCalculatedAdjustmentTransactionDataCopyObject preCalculatedAdjustmentTransactionDataCopyObject;

    /**
	 * Default PreCalculatedAdjustmentCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PreCalculatedAdjustmentCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[896];
        try {
            setRdwLength(new Long(0));
            replaceBytes(2, 4, convertToHost(Converter.ALPHANUM, 2, 0, ""));
            preCalculatedAdjustmentTrxCommonAreaKeyCopyObject = new PreCalculatedAdjustmentTrxCommonAreaKeyCopyObject();
            replaceBytes(4, 66, preCalculatedAdjustmentTrxCommonAreaKeyCopyObject.toBytes());
            preCalculatedAdjustmentHeaderInfoCopyObject = new PreCalculatedAdjustmentHeaderInfoCopyObject();
            replaceBytes(66, 324, preCalculatedAdjustmentHeaderInfoCopyObject.toBytes());
            preCalculatedAdjustmentBrokerDealerInfoCopyObject = new PreCalculatedAdjustmentBrokerDealerInfoCopyObject();
            replaceBytes(324, 582, preCalculatedAdjustmentBrokerDealerInfoCopyObject.toBytes());
            preCalculatedAdjustmentTransactionDataCopyObject = new PreCalculatedAdjustmentTransactionDataCopyObject();
            replaceBytes(582, 896, preCalculatedAdjustmentTransactionDataCopyObject.toBytes());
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
            preCalculatedAdjustmentTrxCommonAreaKeyCopyObject.init(userContext);
            replaceBytes(4, 66, preCalculatedAdjustmentTrxCommonAreaKeyCopyObject.toBytes());
            preCalculatedAdjustmentHeaderInfoCopyObject.init(userContext);
            replaceBytes(66, 324, preCalculatedAdjustmentHeaderInfoCopyObject.toBytes());
            preCalculatedAdjustmentBrokerDealerInfoCopyObject.init(userContext);
            replaceBytes(324, 582, preCalculatedAdjustmentBrokerDealerInfoCopyObject.toBytes());
            preCalculatedAdjustmentTransactionDataCopyObject.init(userContext);
            replaceBytes(582, 896, preCalculatedAdjustmentTransactionDataCopyObject.toBytes());
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a PreCalculatedAdjustmentCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PreCalculatedAdjustmentCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 896)
            throw new CopyObjectException("Invalid length for PreCalculatedAdjustment copybook, length must be less than 896 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        preCalculatedAdjustmentTrxCommonAreaKeyCopyObject = new PreCalculatedAdjustmentTrxCommonAreaKeyCopyObject(userContext, getBytes(4, 66));
        preCalculatedAdjustmentHeaderInfoCopyObject = new PreCalculatedAdjustmentHeaderInfoCopyObject(userContext, getBytes(66, 324));
        preCalculatedAdjustmentBrokerDealerInfoCopyObject = new PreCalculatedAdjustmentBrokerDealerInfoCopyObject(userContext, getBytes(324, 582));
        preCalculatedAdjustmentTransactionDataCopyObject = new PreCalculatedAdjustmentTransactionDataCopyObject(userContext, getBytes(582, 896));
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
        replaceBytes(4, 66, preCalculatedAdjustmentTrxCommonAreaKeyCopyObject.toBytes());
        replaceBytes(66, 324, preCalculatedAdjustmentHeaderInfoCopyObject.toBytes());
        replaceBytes(324, 582, preCalculatedAdjustmentBrokerDealerInfoCopyObject.toBytes());
        replaceBytes(582, 896, preCalculatedAdjustmentTransactionDataCopyObject.toBytes());
        return bytes;
    }
    
    /**
     * Get the value of rdwLength.
	 * @return the value of rdwLength.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRdwLength
     */
    public Long getRdwLength()
    {
        return new Long(convertFromHost(Converter.SBINARY, 2, 0, getBytes(0, 2)));
    }
    	
    /**
     * Set the value of rdwLength.
	 * @param value the new value of rdwLength.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRdwLength
     */
    public void setRdwLength(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("rdwLength", 2, 0, value);
        replaceBytes(0, 2, convertToHost(Converter.SBINARY, 2, 0, value.toString()));
    }
    
    /**
     *  Get Object to support PreCalculatedAdjustmentTrxCommonAreaKey external group.
	 *  @return the Object to support PreCalculatedAdjustmentTrxCommonAreaKey external group.
	 *  @see #setPreCalculatedAdjustmentTrxCommonAreaKey
     */
    public PreCalculatedAdjustmentTrxCommonAreaKey getPreCalculatedAdjustmentTrxCommonAreaKey() {
        return preCalculatedAdjustmentTrxCommonAreaKeyCopyObject;
    }
    
    /**
     *  Set Object to support PreCalculatedAdjustmentTrxCommonAreaKey external group.
	 *  @param value The new value for the support object.
	 *  @see #getPreCalculatedAdjustmentTrxCommonAreaKey
     */
    public void setPreCalculatedAdjustmentTrxCommonAreaKey(PreCalculatedAdjustmentTrxCommonAreaKey value) {
        preCalculatedAdjustmentTrxCommonAreaKeyCopyObject = (PreCalculatedAdjustmentTrxCommonAreaKeyCopyObject)value;
    }
    
    /**
     *  Get Object to support PreCalculatedAdjustmentHeaderInfo external group.
	 *  @return the Object to support PreCalculatedAdjustmentHeaderInfo external group.
	 *  @see #setPreCalculatedAdjustmentHeaderInfo
     */
    public PreCalculatedAdjustmentHeaderInfo getPreCalculatedAdjustmentHeaderInfo() {
        return preCalculatedAdjustmentHeaderInfoCopyObject;
    }
    
    /**
     *  Set Object to support PreCalculatedAdjustmentHeaderInfo external group.
	 *  @param value The new value for the support object.
	 *  @see #getPreCalculatedAdjustmentHeaderInfo
     */
    public void setPreCalculatedAdjustmentHeaderInfo(PreCalculatedAdjustmentHeaderInfo value) {
        preCalculatedAdjustmentHeaderInfoCopyObject = (PreCalculatedAdjustmentHeaderInfoCopyObject)value;
    }
    
    /**
     *  Get Object to support PreCalculatedAdjustmentBrokerDealerInfo external group.
	 *  @return the Object to support PreCalculatedAdjustmentBrokerDealerInfo external group.
	 *  @see #setPreCalculatedAdjustmentBrokerDealerInfo
     */
    public PreCalculatedAdjustmentBrokerDealerInfo getPreCalculatedAdjustmentBrokerDealerInfo() {
        return preCalculatedAdjustmentBrokerDealerInfoCopyObject;
    }
    
    /**
     *  Set Object to support PreCalculatedAdjustmentBrokerDealerInfo external group.
	 *  @param value The new value for the support object.
	 *  @see #getPreCalculatedAdjustmentBrokerDealerInfo
     */
    public void setPreCalculatedAdjustmentBrokerDealerInfo(PreCalculatedAdjustmentBrokerDealerInfo value) {
        preCalculatedAdjustmentBrokerDealerInfoCopyObject = (PreCalculatedAdjustmentBrokerDealerInfoCopyObject)value;
    }
    
    /**
     *  Get Object to support PreCalculatedAdjustmentTransactionData external group.
	 *  @return the Object to support PreCalculatedAdjustmentTransactionData external group.
	 *  @see #setPreCalculatedAdjustmentTransactionData
     */
    public PreCalculatedAdjustmentTransactionData getPreCalculatedAdjustmentTransactionData() {
        return preCalculatedAdjustmentTransactionDataCopyObject;
    }
    
    /**
     *  Set Object to support PreCalculatedAdjustmentTransactionData external group.
	 *  @param value The new value for the support object.
	 *  @see #getPreCalculatedAdjustmentTransactionData
     */
    public void setPreCalculatedAdjustmentTransactionData(PreCalculatedAdjustmentTransactionData value) {
        preCalculatedAdjustmentTransactionDataCopyObject = (PreCalculatedAdjustmentTransactionDataCopyObject)value;
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate((CopyObject)getPreCalculatedAdjustmentTrxCommonAreaKey(), e);
        validate((CopyObject)getPreCalculatedAdjustmentHeaderInfo(), e);
        validate((CopyObject)getPreCalculatedAdjustmentBrokerDealerInfo(), e);
        validate((CopyObject)getPreCalculatedAdjustmentTransactionData(), e);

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
        addDetail(prefix, "RdwLength", detailList);
        if (getPreCalculatedAdjustmentTrxCommonAreaKey() != null)
		    detailList.addAll(((CopyObject)getPreCalculatedAdjustmentTrxCommonAreaKey()).toDetailList(prefix + "PreCalculatedAdjustmentTrxCommonAreaKey."));
        if (getPreCalculatedAdjustmentHeaderInfo() != null)
		    detailList.addAll(((CopyObject)getPreCalculatedAdjustmentHeaderInfo()).toDetailList(prefix + "PreCalculatedAdjustmentHeaderInfo."));
        if (getPreCalculatedAdjustmentBrokerDealerInfo() != null)
		    detailList.addAll(((CopyObject)getPreCalculatedAdjustmentBrokerDealerInfo()).toDetailList(prefix + "PreCalculatedAdjustmentBrokerDealerInfo."));
        if (getPreCalculatedAdjustmentTransactionData() != null)
		    detailList.addAll(((CopyObject)getPreCalculatedAdjustmentTransactionData()).toDetailList(prefix + "PreCalculatedAdjustmentTransactionData."));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("RdwLength", getRdwLength());
        builder.append("PreCalculatedAdjustmentTrxCommonAreaKey", getPreCalculatedAdjustmentTrxCommonAreaKey());
        builder.append("PreCalculatedAdjustmentHeaderInfo", getPreCalculatedAdjustmentHeaderInfo());
        builder.append("PreCalculatedAdjustmentBrokerDealerInfo", getPreCalculatedAdjustmentBrokerDealerInfo());
        builder.append("PreCalculatedAdjustmentTransactionData", getPreCalculatedAdjustmentTransactionData());
        return builder.toString();
	}
}
