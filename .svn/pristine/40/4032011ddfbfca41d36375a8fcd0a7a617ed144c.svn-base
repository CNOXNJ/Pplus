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

import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;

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
 *  Copy Object class that represents copybook CXGDOPG1.
 */
public class ProducerGroupRecordsProducerGroupsCopyObject
    extends CopyObject 
    implements ProducerGroupRecordsProducerGroups 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support ProducerGroupRecordsProducerGroupsProducerRecord occurs. */
    private List<ProducerGroupRecordsProducerGroupsProducerRecord> producerGroupRecordsProducerGroupsProducerRecord;

    /**
	 * Default ProducerGroupRecordsProducerGroupsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerGroupRecordsProducerGroupsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[15320];
        setProdGroupCompanyCode("");
        setProdGroupPolicyNumber("");
        setProdGroupCode("");
        producerGroupRecordsProducerGroupsProducerRecord = new FixedSizeArrayList<ProducerGroupRecordsProducerGroupsProducerRecord>(100);
        ProducerGroupRecordsProducerGroupsProducerRecordCopyObject producerGroupRecordsProducerGroupsProducerRecordCopyObject = new ProducerGroupRecordsProducerGroupsProducerRecordCopyObject();
        for (int i=0; i<100; i++) {
            int start = 20 + (i * 153);
            int end = start + 153;
            replaceBytes(start, end, producerGroupRecordsProducerGroupsProducerRecordCopyObject.toBytes());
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
        //bypass occurs group producerGroupRecordsProducerGroupsProducerRecord

        initialized = true;
    }

    /**
	 * Create a ProducerGroupRecordsProducerGroupsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerGroupRecordsProducerGroupsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 15320)
            throw new CopyObjectException("Invalid length for ProducerGroupRecordsProducerGroups copybook, length must be less than 15320 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        producerGroupRecordsProducerGroupsProducerRecord = new FixedSizeArrayList<ProducerGroupRecordsProducerGroupsProducerRecord>(100);
        for (int i=0; i<100; i++) {
            int start = 20 + (i * 153);
            int end = start + 153;
            ProducerGroupRecordsProducerGroupsProducerRecordCopyObject producerGroupRecordsProducerGroupsProducerRecordCopyObject = new ProducerGroupRecordsProducerGroupsProducerRecordCopyObject(userContext, getBytes(start, end));
            if (producerGroupRecordsProducerGroupsProducerRecordCopyObject.isProducerGroupRecordsProducerGroupsProducerRecordPopulated())
                producerGroupRecordsProducerGroupsProducerRecord.add(producerGroupRecordsProducerGroupsProducerRecordCopyObject);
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
		return "CXGDOPG1";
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
        for (int i=0; i<producerGroupRecordsProducerGroupsProducerRecord.size(); i++) {
            int start = 20 + (i * 153);
            int end = start + 153;
            replaceBytes(start, end, ((ProducerGroupRecordsProducerGroupsProducerRecordCopyObject)producerGroupRecordsProducerGroupsProducerRecord.get(i)).toBytes());
        }
        
        ProducerGroupRecordsProducerGroupsProducerRecordCopyObject producerGroupRecordsProducerGroupsProducerRecordCopyObject = new ProducerGroupRecordsProducerGroupsProducerRecordCopyObject();
        for (int i=producerGroupRecordsProducerGroupsProducerRecord.size(); i<100; i++) {
            int start = 20 + (i * 153);
            int end = start + 153;
            replaceBytes(start, end, producerGroupRecordsProducerGroupsProducerRecordCopyObject.toBytes());
        }
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isProducerGroupRecordsProducerGroupsPopulated()
        throws CopyObjectException
    {
        if (getProdGroupCompanyCode().trim().length() != 0)
            return true;
        if (getProdGroupPolicyNumber().trim().length() != 0)
            return true;
        if (getProdGroupCode().trim().length() != 0)
            return true;
        for (int i=0; i<producerGroupRecordsProducerGroupsProducerRecord.size(); i++) {
            ProducerGroupRecordsProducerGroupsProducerRecordCopyObject producerGroupRecordsProducerGroupsProducerRecordCopyObject = (ProducerGroupRecordsProducerGroupsProducerRecordCopyObject)producerGroupRecordsProducerGroupsProducerRecord.get(i); 
            if (producerGroupRecordsProducerGroupsProducerRecordCopyObject.isProducerGroupRecordsProducerGroupsProducerRecordPopulated())
                return true;
        }
        return false;
    }
    
    /**
     * Get the value of prodGroupCompanyCode.
	 * @return the value of prodGroupCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdGroupCompanyCode
     */
    public String getProdGroupCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of prodGroupCompanyCode.
	 * @param value the new value of prodGroupCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdGroupCompanyCode
     */
    public void setProdGroupCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("prodGroupCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of prodGroupPolicyNumber.
	 * @return the value of prodGroupPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdGroupPolicyNumber
     */
    public String getProdGroupPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3, 18)).trim();
    }
    	
    /**
     * Set the value of prodGroupPolicyNumber.
	 * @param value the new value of prodGroupPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdGroupPolicyNumber
     */
    public void setProdGroupPolicyNumber(String value)
        throws CopyObjectException
    {
        validateString("prodGroupPolicyNumber", 15, value);
        replaceBytes(3, 18, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of prodGroupCode.
	 * @return the value of prodGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdGroupCode
     */
    public String getProdGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(18, 20)).trim();
    }
    	
    /**
     * Set the value of prodGroupCode.
	 * @param value the new value of prodGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdGroupCode
     */
    public void setProdGroupCode(String value)
        throws CopyObjectException
    {
        validateString("prodGroupCode", 2, value);
        replaceBytes(18, 20, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get List supporting producerGroupRecordsProducerGroupsProducerRecord occurs.
	 * @return the list supporting producerGroupRecordsProducerGroupsProducerRecord occurs.
	 */
    public List<ProducerGroupRecordsProducerGroupsProducerRecord> getProducerGroupRecordsProducerGroupsProducerRecord() {
        return producerGroupRecordsProducerGroupsProducerRecord;
    }
    
    /**
     * Create an new instance of ProducerGroupRecordsProducerGroupsProducerRecordCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public ProducerGroupRecordsProducerGroupsProducerRecord createProducerGroupRecordsProducerGroupsProducerRecord() 
        throws CopyObjectException
    {
        ProducerGroupRecordsProducerGroupsProducerRecordCopyObject obj = new ProducerGroupRecordsProducerGroupsProducerRecordCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of ProducerGroupRecordsProducerGroupsProducerRecordCopyObject from List supporting producerGroupRecordsProducerGroupsProducerRecord occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeProducerGroupRecordsProducerGroupsProducerRecord(ProducerGroupRecordsProducerGroupsProducerRecord value) {
        return producerGroupRecordsProducerGroupsProducerRecord.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getProducerGroupRecordsProducerGroupsProducerRecord(), e);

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
        addDetail(prefix, "ProdGroupCompanyCode", detailList);
        addDetail(prefix, "ProdGroupPolicyNumber", detailList);
        addDetail(prefix, "ProdGroupCode", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "ProducerGroupRecordsProducerGroupsProducerRecord", getProducerGroupRecordsProducerGroupsProducerRecord()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ProdGroupCompanyCode", getProdGroupCompanyCode());
        builder.append("ProdGroupPolicyNumber", getProdGroupPolicyNumber());
        builder.append("ProdGroupCode", getProdGroupCode());
        builder.append("ProducerGroupRecordsProducerGroupsProducerRecord", getProducerGroupRecordsProducerGroupsProducerRecord());
        return builder.toString();
	}
}
