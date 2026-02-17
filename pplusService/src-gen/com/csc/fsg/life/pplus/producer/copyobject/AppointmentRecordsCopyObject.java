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

import com.csc.fsg.life.pplus.producer.bo.AppointmentRecords;
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecordsPplusApptRec;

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
 *  Copy Object class that represents copybook CXGDOAT1.
 */
public class AppointmentRecordsCopyObject
    extends CopyObject 
    implements AppointmentRecords 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AppointmentRecordsPplusApptRec occurs. */
    private List<AppointmentRecordsPplusApptRec> appointmentRecordsPplusApptRec;

    /**
	 * Default AppointmentRecordsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AppointmentRecordsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[16140];
        try {
            setNumberOfOccurrences(new Long(0));
            appointmentRecordsPplusApptRec = new FixedSizeArrayList<AppointmentRecordsPplusApptRec>(99);
            AppointmentRecordsPplusApptRecCopyObject appointmentRecordsPplusApptRecCopyObject = new AppointmentRecordsPplusApptRecCopyObject();
            for (int i=0; i<99; i++) {
                int start = 3 + (i * 163);
                int end = start + 163;
                replaceBytes(start, end, appointmentRecordsPplusApptRecCopyObject.toBytes());
            }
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
            //bypass occurs group appointmentRecordsPplusApptRec
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a AppointmentRecordsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AppointmentRecordsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 16140)
            throw new CopyObjectException("Invalid length for AppointmentRecords copybook, length must be less than 16140 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        appointmentRecordsPplusApptRec = new FixedSizeArrayList<AppointmentRecordsPplusApptRec>(99);
        for (int i=0; i<99; i++) {
            int start = 3 + (i * 163);
            int end = start + 163;
            AppointmentRecordsPplusApptRecCopyObject appointmentRecordsPplusApptRecCopyObject = new AppointmentRecordsPplusApptRecCopyObject(userContext, getBytes(start, end));
            if (appointmentRecordsPplusApptRecCopyObject.isAppointmentRecordsPplusApptRecPopulated())
                appointmentRecordsPplusApptRec.add(appointmentRecordsPplusApptRecCopyObject);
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
		return "CXGDOAT1";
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
        for (int i=0; i<appointmentRecordsPplusApptRec.size(); i++) {
            int start = 3 + (i * 163);
            int end = start + 163;
            replaceBytes(start, end, ((AppointmentRecordsPplusApptRecCopyObject)appointmentRecordsPplusApptRec.get(i)).toBytes());
        }
        
        AppointmentRecordsPplusApptRecCopyObject appointmentRecordsPplusApptRecCopyObject = new AppointmentRecordsPplusApptRecCopyObject();
        for (int i=appointmentRecordsPplusApptRec.size(); i<99; i++) {
            int start = 3 + (i * 163);
            int end = start + 163;
            replaceBytes(start, end, appointmentRecordsPplusApptRecCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of numberOfOccurrences.
	 * @return the value of numberOfOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfOccurrences
     */
    public Long getNumberOfOccurrences()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(0, 3)));
    }
    	
    /**
     * Set the value of numberOfOccurrences.
	 * @param value the new value of numberOfOccurrences.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfOccurrences
     */
    public void setNumberOfOccurrences(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfOccurrences", 3, 0, value);
        replaceBytes(0, 3, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get List supporting appointmentRecordsPplusApptRec occurs.
	 * @return the list supporting appointmentRecordsPplusApptRec occurs.
	 */
    public List<AppointmentRecordsPplusApptRec> getAppointmentRecordsPplusApptRec() {
        return appointmentRecordsPplusApptRec;
    }
    
    /**
     * Create an new instance of AppointmentRecordsPplusApptRecCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AppointmentRecordsPplusApptRec createAppointmentRecordsPplusApptRec() 
        throws CopyObjectException
    {
        AppointmentRecordsPplusApptRecCopyObject obj = new AppointmentRecordsPplusApptRecCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AppointmentRecordsPplusApptRecCopyObject from List supporting appointmentRecordsPplusApptRec occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAppointmentRecordsPplusApptRec(AppointmentRecordsPplusApptRec value) {
        return appointmentRecordsPplusApptRec.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAppointmentRecordsPplusApptRec(), e);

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
        addDetail(prefix, "NumberOfOccurrences", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AppointmentRecordsPplusApptRec", getAppointmentRecordsPplusApptRec()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("NumberOfOccurrences", getNumberOfOccurrences());
        builder.append("AppointmentRecordsPplusApptRec", getAppointmentRecordsPplusApptRec());
        return builder.toString();
	}
}
