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

import com.csc.fsg.life.pplus.producer.bo.ProducerLicenseLoaSegment;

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
 *  Copy Object class that represents copybook CXGUOLOA.
 */
public class ProducerLicenseLoaSegmentCopyObject
    extends CopyObject 
    implements ProducerLicenseLoaSegment 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerLicenseLoaSegmentCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerLicenseLoaSegmentCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[177];
        setRecordType("");
        setOldMstrCompanyCode("");
        setOldMstrAgentId("");
        setOldStateCode("");
        setOldLicenseType("");
        setOldLicenseLoa("");
        setOldLicLoaTermDate(null);
        setMstrCompanyCode("");
        setMstrAgentId("");
        setStateCode("");
        setLicenseType("");
        setLicenseLoa("");
        setLicLoaTermDate(null);
        setLicLoaEffDate(null);
        setLastChangeOperator("");
        setLastChangeDate(null);
        setLicenseLoaStatus("");
        setLoaTermReason("");
        setUserArea("");
        setTimeStamp("");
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
        setLicenseLoa(getDefaultString("licenseLoa", ProducerLicenseLoaSegment.class));
        setLicenseLoaStatus(getDefaultString("licenseLoaStatus", ProducerLicenseLoaSegment.class));
        setLoaTermReason(getDefaultString("loaTermReason", ProducerLicenseLoaSegment.class));

        initialized = true;
    }

    /**
	 * Create a ProducerLicenseLoaSegmentCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerLicenseLoaSegmentCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 177)
            throw new CopyObjectException("Invalid length for ProducerLicenseLoaSegment copybook, length must be less than 177 but length is " + copybookData.length);
               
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
		return "CXGUOLOA";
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
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public String getRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(0, 8)).trim();
    }
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordType
     */
    public void setRecordType(String value)
        throws CopyObjectException
    {
        validateString("recordType", 8, value);
        replaceBytes(0, 8, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of oldMstrCompanyCode.
	 * @return the value of oldMstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldMstrCompanyCode
     */
    public String getOldMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(8, 11)).trim();
    }
    	
    /**
     * Set the value of oldMstrCompanyCode.
	 * @param value the new value of oldMstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldMstrCompanyCode
     */
    public void setOldMstrCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("oldMstrCompanyCode", 3, value);
        replaceBytes(8, 11, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldMstrAgentId.
	 * @return the value of oldMstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldMstrAgentId
     */
    public String getOldMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(11, 21)).trim();
    }
    	
    /**
     * Set the value of oldMstrAgentId.
	 * @param value the new value of oldMstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldMstrAgentId
     */
    public void setOldMstrAgentId(String value)
        throws CopyObjectException
    {
        validateString("oldMstrAgentId", 10, value);
        replaceBytes(11, 21, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldStateCode.
	 * @return the value of oldStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldStateCode
     */
    public String getOldStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(21, 24)).trim();
    }
    	
    /**
     * Set the value of oldStateCode.
	 * @param value the new value of oldStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldStateCode
     */
    public void setOldStateCode(String value)
        throws CopyObjectException
    {
        validateString("oldStateCode", 3, value);
        replaceBytes(21, 24, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldLicenseType.
	 * @return the value of oldLicenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldLicenseType
     */
    public String getOldLicenseType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(24, 25)).trim();
    }
    	
    /**
     * Set the value of oldLicenseType.
	 * @param value the new value of oldLicenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldLicenseType
     */
    public void setOldLicenseType(String value)
        throws CopyObjectException
    {
        validateString("oldLicenseType", 1, value);
        replaceBytes(24, 25, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of oldLicenseLoa.
	 * @return the value of oldLicenseLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldLicenseLoa
     */
    public String getOldLicenseLoa()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(25, 28)).trim();
    }
    	
    /**
     * Set the value of oldLicenseLoa.
	 * @param value the new value of oldLicenseLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldLicenseLoa
     */
    public void setOldLicenseLoa(String value)
        throws CopyObjectException
    {
        validateString("oldLicenseLoa", 3, value);
        replaceBytes(25, 28, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldLicLoaTermDate.
	 * @return the value of oldLicLoaTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldLicLoaTermDate
     */
    public Date getOldLicLoaTermDate()
    {
        return getDate(28, 36);
    }
    	
    /**
     * Set the value of oldLicLoaTermDate.
	 * @param value the new value of oldLicLoaTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldLicLoaTermDate
     */
    public void setOldLicLoaTermDate(Date value)
        throws CopyObjectException
    {
        setDate("oldLicLoaTermDate", 28, 36, value);
    }
    
    /**
     * Get the value of mstrCompanyCode.
	 * @return the value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrCompanyCode
     */
    public String getMstrCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(36, 39)).trim();
    }
    	
    /**
     * Set the value of mstrCompanyCode.
	 * @param value the new value of mstrCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrCompanyCode
     */
    public void setMstrCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("mstrCompanyCode", 3, value);
        replaceBytes(36, 39, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of mstrAgentId.
	 * @return the value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(39, 49)).trim();
    }
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("mstrAgentId", 10, value);
        replaceBytes(39, 49, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(49, 52)).trim();
    }
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCode
     */
    public void setStateCode(String value)
        throws CopyObjectException
    {
        validateString("stateCode", 3, value);
        replaceBytes(49, 52, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of licenseType.
	 * @return the value of licenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseType
     */
    public String getLicenseType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(52, 53)).trim();
    }
    	
    /**
     * Set the value of licenseType.
	 * @param value the new value of licenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseType
     */
    public void setLicenseType(String value)
        throws CopyObjectException
    {
        validateString("licenseType", 1, value);
        replaceBytes(52, 53, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of licenseLoa.
	 * @return the value of licenseLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseLoa
     */
    public String getLicenseLoa()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(53, 56)).trim();
    }
    	
    /**
     * Set the value of licenseLoa.
	 * @param value the new value of licenseLoa.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseLoa
     */
    public void setLicenseLoa(String value)
        throws CopyObjectException
    {
        validateString("licenseLoa", 3, value);
        replaceBytes(53, 56, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of licLoaTermDate.
	 * @return the value of licLoaTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicLoaTermDate
     */
    public Date getLicLoaTermDate()
    {
        return getDate(56, 64);
    }
    	
    /**
     * Set the value of licLoaTermDate.
	 * @param value the new value of licLoaTermDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicLoaTermDate
     */
    public void setLicLoaTermDate(Date value)
        throws CopyObjectException
    {
        setDate("licLoaTermDate", 56, 64, value);
    }
    
    /**
     * Get the value of licLoaEffDate.
	 * @return the value of licLoaEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicLoaEffDate
     */
    public Date getLicLoaEffDate()
    {
        return getDate(64, 72);
    }
    	
    /**
     * Set the value of licLoaEffDate.
	 * @param value the new value of licLoaEffDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicLoaEffDate
     */
    public void setLicLoaEffDate(Date value)
        throws CopyObjectException
    {
        setDate("licLoaEffDate", 64, 72, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(72, 80)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(72, 80, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(80, 88);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 80, 88, value);
    }
    
    /**
     * Get the value of licenseLoaStatus.
	 * @return the value of licenseLoaStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLicenseLoaStatus
     */
    public String getLicenseLoaStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(88, 89)).trim();
    }
    	
    /**
     * Set the value of licenseLoaStatus.
	 * @param value the new value of licenseLoaStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLicenseLoaStatus
     */
    public void setLicenseLoaStatus(String value)
        throws CopyObjectException
    {
        validateString("licenseLoaStatus", 1, value);
        replaceBytes(88, 89, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of loaTermReason.
	 * @return the value of loaTermReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLoaTermReason
     */
    public String getLoaTermReason()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(89, 91)).trim();
    }
    	
    /**
     * Set the value of loaTermReason.
	 * @param value the new value of loaTermReason.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLoaTermReason
     */
    public void setLoaTermReason(String value)
        throws CopyObjectException
    {
        validateString("loaTermReason", 2, value);
        replaceBytes(89, 91, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of userArea.
	 * @return the value of userArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea
     */
    public String getUserArea()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(91, 151)).trim();
    }
    	
    /**
     * Set the value of userArea.
	 * @param value the new value of userArea.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea
     */
    public void setUserArea(String value)
        throws CopyObjectException
    {
        validateString("userArea", 60, value);
        replaceBytes(91, 151, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(151, 177)).trim();
    }
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("timeStamp", 26, value);
        replaceBytes(151, 177, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("licenseLoa", getLicenseLoa(), e);
		validateField("licenseLoaStatus", getLicenseLoaStatus(), e);
		validateField("loaTermReason", getLoaTermReason(), e);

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
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "OldMstrCompanyCode", detailList);
        addDetail(prefix, "OldMstrAgentId", detailList);
        addDetail(prefix, "OldStateCode", detailList);
        addDetail(prefix, "OldLicenseType", detailList);
        addDetail(prefix, "OldLicenseLoa", detailList);
        addDetail(prefix, "OldLicLoaTermDate", detailList);
        addDetail(prefix, "MstrCompanyCode", detailList);
        addDetail(prefix, "MstrAgentId", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "LicenseType", detailList);
        addDetail(prefix, "LicenseLoa", detailList);
        addDetail(prefix, "LicLoaTermDate", detailList);
        addDetail(prefix, "LicLoaEffDate", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "LicenseLoaStatus", detailList);
        addDetail(prefix, "LoaTermReason", detailList);
        addDetail(prefix, "UserArea", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("RecordType", getRecordType());
        builder.append("OldMstrCompanyCode", getOldMstrCompanyCode());
        builder.append("OldMstrAgentId", getOldMstrAgentId());
        builder.append("OldStateCode", getOldStateCode());
        builder.append("OldLicenseType", getOldLicenseType());
        builder.append("OldLicenseLoa", getOldLicenseLoa());
        builder.append("OldLicLoaTermDate", getOldLicLoaTermDate());
        builder.append("MstrCompanyCode", getMstrCompanyCode());
        builder.append("MstrAgentId", getMstrAgentId());
        builder.append("StateCode", getStateCode());
        builder.append("LicenseType", getLicenseType());
        builder.append("LicenseLoa", getLicenseLoa());
        builder.append("LicLoaTermDate", getLicLoaTermDate());
        builder.append("LicLoaEffDate", getLicLoaEffDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("LicenseLoaStatus", getLicenseLoaStatus());
        builder.append("LoaTermReason", getLoaTermReason());
        builder.append("UserArea", getUserArea());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
