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

import com.csc.fsg.life.pplus.producer.bo.HierValidation;
import com.csc.fsg.life.pplus.producer.bo.HierValidationChErrorMsgArea;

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
 *  Copy Object class that represents copybook CXGDOHVX.
 */
public class HierValidationCopyObject
    extends CopyObject 
    implements HierValidation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support HierValidationChErrorMsgArea occurs. */
    private List<HierValidationChErrorMsgArea> hierValidationChErrorMsgArea;

    /**
	 * Default HierValidationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public HierValidationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[3775];
        setChCompCode("");
        setChAgentId("");
        setChErrorInd("");
        setChInpProfile("");
        setChInpEffectiveDate(null);
        hierValidationChErrorMsgArea = new FixedSizeArrayList<HierValidationChErrorMsgArea>(50);
        HierValidationChErrorMsgAreaCopyObject hierValidationChErrorMsgAreaCopyObject = new HierValidationChErrorMsgAreaCopyObject();
        for (int i=0; i<50; i++) {
            int start = 25 + (i * 75);
            int end = start + 75;
            replaceBytes(start, end, hierValidationChErrorMsgAreaCopyObject.toBytes());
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
        //bypass occurs group hierValidationChErrorMsgArea

        initialized = true;
    }

    /**
	 * Create a HierValidationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public HierValidationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 3775)
            throw new CopyObjectException("Invalid length for HierValidation copybook, length must be less than 3775 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        hierValidationChErrorMsgArea = new FixedSizeArrayList<HierValidationChErrorMsgArea>(50);
        for (int i=0; i<50; i++) {
            int start = 25 + (i * 75);
            int end = start + 75;
            HierValidationChErrorMsgAreaCopyObject hierValidationChErrorMsgAreaCopyObject = new HierValidationChErrorMsgAreaCopyObject(userContext, getBytes(start, end));
            if (hierValidationChErrorMsgAreaCopyObject.isHierValidationChErrorMsgAreaPopulated())
                hierValidationChErrorMsgArea.add(hierValidationChErrorMsgAreaCopyObject);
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
		return "CXGDOHVX";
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
        for (int i=0; i<hierValidationChErrorMsgArea.size(); i++) {
            int start = 25 + (i * 75);
            int end = start + 75;
            replaceBytes(start, end, ((HierValidationChErrorMsgAreaCopyObject)hierValidationChErrorMsgArea.get(i)).toBytes());
        }
        
        HierValidationChErrorMsgAreaCopyObject hierValidationChErrorMsgAreaCopyObject = new HierValidationChErrorMsgAreaCopyObject();
        for (int i=hierValidationChErrorMsgArea.size(); i<50; i++) {
            int start = 25 + (i * 75);
            int end = start + 75;
            replaceBytes(start, end, hierValidationChErrorMsgAreaCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of chCompCode.
	 * @return the value of chCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChCompCode
     */
    public String getChCompCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of chCompCode.
	 * @param value the new value of chCompCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChCompCode
     */
    public void setChCompCode(String value)
        throws CopyObjectException
    {
        validateString("chCompCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of chAgentId.
	 * @return the value of chAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChAgentId
     */
    public String getChAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of chAgentId.
	 * @param value the new value of chAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChAgentId
     */
    public void setChAgentId(String value)
        throws CopyObjectException
    {
        validateString("chAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of chErrorInd.
	 * @return the value of chErrorInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChErrorInd
     */
    public String getChErrorInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(13, 14)).trim();
    }
    	
    /**
     * Set the value of chErrorInd.
	 * @param value the new value of chErrorInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChErrorInd
     */
    public void setChErrorInd(String value)
        throws CopyObjectException
    {
        validateString("chErrorInd", 1, value);
        replaceBytes(13, 14, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of chInpProfile.
	 * @return the value of chInpProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChInpProfile
     */
    public String getChInpProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(14, 17)).trim();
    }
    	
    /**
     * Set the value of chInpProfile.
	 * @param value the new value of chInpProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChInpProfile
     */
    public void setChInpProfile(String value)
        throws CopyObjectException
    {
        validateString("chInpProfile", 3, value);
        replaceBytes(14, 17, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of chInpEffectiveDate.
	 * @return the value of chInpEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChInpEffectiveDate
     */
    public Date getChInpEffectiveDate()
    {
        return getDate(17, 25);
    }
    	
    /**
     * Set the value of chInpEffectiveDate.
	 * @param value the new value of chInpEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChInpEffectiveDate
     */
    public void setChInpEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("chInpEffectiveDate", 17, 25, value);
    }
    
    /**
     * Get List supporting hierValidationChErrorMsgArea occurs.
	 * @return the list supporting hierValidationChErrorMsgArea occurs.
	 */
    public List<HierValidationChErrorMsgArea> getHierValidationChErrorMsgArea() {
        return hierValidationChErrorMsgArea;
    }
    
    /**
     * Create an new instance of HierValidationChErrorMsgAreaCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public HierValidationChErrorMsgArea createHierValidationChErrorMsgArea() 
        throws CopyObjectException
    {
        HierValidationChErrorMsgAreaCopyObject obj = new HierValidationChErrorMsgAreaCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of HierValidationChErrorMsgAreaCopyObject from List supporting hierValidationChErrorMsgArea occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeHierValidationChErrorMsgArea(HierValidationChErrorMsgArea value) {
        return hierValidationChErrorMsgArea.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getHierValidationChErrorMsgArea(), e);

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
        addDetail(prefix, "ChCompCode", detailList);
        addDetail(prefix, "ChAgentId", detailList);
        addDetail(prefix, "ChErrorInd", detailList);
        addDetail(prefix, "ChInpProfile", detailList);
        addDetail(prefix, "ChInpEffectiveDate", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "HierValidationChErrorMsgArea", getHierValidationChErrorMsgArea()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ChCompCode", getChCompCode());
        builder.append("ChAgentId", getChAgentId());
        builder.append("ChErrorInd", getChErrorInd());
        builder.append("ChInpProfile", getChInpProfile());
        builder.append("ChInpEffectiveDate", getChInpEffectiveDate());
        builder.append("HierValidationChErrorMsgArea", getHierValidationChErrorMsgArea());
        return builder.toString();
	}
}
