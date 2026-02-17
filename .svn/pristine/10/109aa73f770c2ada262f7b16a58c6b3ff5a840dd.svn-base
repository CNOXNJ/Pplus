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

import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadArea;
import com.csc.fsg.life.pplus.producer.bo.NotepadMainNotepadAreaNotepadData;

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
 *  Copy Object class that represents copybook CXGDONPI.
 */
public class NotepadMainNotepadAreaCopyObject
    extends CopyObject 
    implements NotepadMainNotepadArea 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support NotepadMainNotepadAreaNotepadData occurs. */
    private List<NotepadMainNotepadAreaNotepadData> notepadMainNotepadAreaNotepadData;

    /**
	 * Default NotepadMainNotepadAreaCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public NotepadMainNotepadAreaCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[19140];
        try {
            setCompanyCode("");
            setAgencyNumber("");
            setAgentId("");
            setNoteType("");
            setOriginalOperid("");
            setOriginalDate(null);
            setChangedOperid("");
            setChangedDate(null);
            setNotepadLastPage(new Long(0));
            notepadMainNotepadAreaNotepadData = new FixedSizeArrayList<NotepadMainNotepadAreaNotepadData>(20);
            NotepadMainNotepadAreaNotepadDataCopyObject notepadMainNotepadAreaNotepadDataCopyObject = new NotepadMainNotepadAreaNotepadDataCopyObject();
            for (int i=0; i<20; i++) {
                int start = 57 + (i * 952);
                int end = start + 952;
                replaceBytes(start, end, notepadMainNotepadAreaNotepadDataCopyObject.toBytes());
            }
            setTimeStamp("");
            replaceBytes(19123, 19140, convertToHost(Converter.ALPHANUM, 17, 0, ""));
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
            setNoteType(getDefaultString("noteType", NotepadMainNotepadArea.class));
            //bypass occurs group notepadMainNotepadAreaNotepadData
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a NotepadMainNotepadAreaCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public NotepadMainNotepadAreaCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 19140)
            throw new CopyObjectException("Invalid length for NotepadMainNotepadArea copybook, length must be less than 19140 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        notepadMainNotepadAreaNotepadData = new FixedSizeArrayList<NotepadMainNotepadAreaNotepadData>(20);
        for (int i=0; i<20; i++) {
            int start = 57 + (i * 952);
            int end = start + 952;
            NotepadMainNotepadAreaNotepadDataCopyObject notepadMainNotepadAreaNotepadDataCopyObject = new NotepadMainNotepadAreaNotepadDataCopyObject(userContext, getBytes(start, end));
            if (notepadMainNotepadAreaNotepadDataCopyObject.isNotepadMainNotepadAreaNotepadDataPopulated())
                notepadMainNotepadAreaNotepadData.add(notepadMainNotepadAreaNotepadDataCopyObject);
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
		return "CXGDONPI";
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
        for (int i=0; i<notepadMainNotepadAreaNotepadData.size(); i++) {
            int start = 57 + (i * 952);
            int end = start + 952;
            replaceBytes(start, end, ((NotepadMainNotepadAreaNotepadDataCopyObject)notepadMainNotepadAreaNotepadData.get(i)).toBytes());
        }
        
        NotepadMainNotepadAreaNotepadDataCopyObject notepadMainNotepadAreaNotepadDataCopyObject = new NotepadMainNotepadAreaNotepadDataCopyObject();
        for (int i=notepadMainNotepadAreaNotepadData.size(); i<20; i++) {
            int start = 57 + (i * 952);
            int end = start + 952;
            replaceBytes(start, end, notepadMainNotepadAreaNotepadDataCopyObject.toBytes());
        }
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isNotepadMainNotepadAreaPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgencyNumber().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getNoteType().trim().length() != 0)
            return true;
        if (getOriginalOperid().trim().length() != 0)
            return true;
        if (getOriginalDate() != null)
            return true;
        if (getChangedOperid().trim().length() != 0)
            return true;
        if (getChangedDate() != null)
            return true;
        if (getNotepadLastPage().longValue() != 0)
            return true;
        for (int i=0; i<notepadMainNotepadAreaNotepadData.size(); i++) {
            NotepadMainNotepadAreaNotepadDataCopyObject notepadMainNotepadAreaNotepadDataCopyObject = (NotepadMainNotepadAreaNotepadDataCopyObject)notepadMainNotepadAreaNotepadData.get(i); 
            if (notepadMainNotepadAreaNotepadDataCopyObject.isNotepadMainNotepadAreaNotepadDataPopulated())
                return true;
        }
        if (getTimeStamp().trim().length() != 0)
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
     * Get the value of noteType.
	 * @return the value of noteType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNoteType
     */
    public String getNoteType()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(19, 23)).trim();
    }
    	
    /**
     * Set the value of noteType.
	 * @param value the new value of noteType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNoteType
     */
    public void setNoteType(String value)
        throws CopyObjectException
    {
        validateString("noteType", 4, value);
        replaceBytes(19, 23, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of originalOperid.
	 * @return the value of originalOperid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalOperid
     */
    public String getOriginalOperid()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(23, 31)).trim();
    }
    	
    /**
     * Set the value of originalOperid.
	 * @param value the new value of originalOperid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalOperid
     */
    public void setOriginalOperid(String value)
        throws CopyObjectException
    {
        validateString("originalOperid", 8, value);
        replaceBytes(23, 31, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of originalDate.
	 * @return the value of originalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginalDate
     */
    public Date getOriginalDate()
    {
        return getDate(31, 39);
    }
    	
    /**
     * Set the value of originalDate.
	 * @param value the new value of originalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginalDate
     */
    public void setOriginalDate(Date value)
        throws CopyObjectException
    {
        setDate("originalDate", 31, 39, value);
    }
    
    /**
     * Get the value of changedOperid.
	 * @return the value of changedOperid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChangedOperid
     */
    public String getChangedOperid()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(39, 47)).trim();
    }
    	
    /**
     * Set the value of changedOperid.
	 * @param value the new value of changedOperid.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChangedOperid
     */
    public void setChangedOperid(String value)
        throws CopyObjectException
    {
        validateString("changedOperid", 8, value);
        replaceBytes(39, 47, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of changedDate.
	 * @return the value of changedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setChangedDate
     */
    public Date getChangedDate()
    {
        return getDate(47, 55);
    }
    	
    /**
     * Set the value of changedDate.
	 * @param value the new value of changedDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getChangedDate
     */
    public void setChangedDate(Date value)
        throws CopyObjectException
    {
        setDate("changedDate", 47, 55, value);
    }
    
    /**
     * Get the value of notepadLastPage.
	 * @return the value of notepadLastPage.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNotepadLastPage
     */
    public Long getNotepadLastPage()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(55, 57)));
    }
    	
    /**
     * Set the value of notepadLastPage.
	 * @param value the new value of notepadLastPage.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNotepadLastPage
     */
    public void setNotepadLastPage(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("notepadLastPage", 2, 0, value);
        replaceBytes(55, 57, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get List supporting notepadMainNotepadAreaNotepadData occurs.
	 * @return the list supporting notepadMainNotepadAreaNotepadData occurs.
	 */
    public List<NotepadMainNotepadAreaNotepadData> getNotepadMainNotepadAreaNotepadData() {
        return notepadMainNotepadAreaNotepadData;
    }
    
    /**
     * Create an new instance of NotepadMainNotepadAreaNotepadDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public NotepadMainNotepadAreaNotepadData createNotepadMainNotepadAreaNotepadData() 
        throws CopyObjectException
    {
        NotepadMainNotepadAreaNotepadDataCopyObject obj = new NotepadMainNotepadAreaNotepadDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of NotepadMainNotepadAreaNotepadDataCopyObject from List supporting notepadMainNotepadAreaNotepadData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeNotepadMainNotepadAreaNotepadData(NotepadMainNotepadAreaNotepadData value) {
        return notepadMainNotepadAreaNotepadData.remove(value);
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(19097, 19123)).trim();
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
        replaceBytes(19097, 19123, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("noteType", getNoteType(), e);
        validate(getNotepadMainNotepadAreaNotepadData(), e);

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
        addDetail(prefix, "NoteType", detailList);
        addDetail(prefix, "OriginalOperid", detailList);
        addDetail(prefix, "OriginalDate", detailList);
        addDetail(prefix, "ChangedOperid", detailList);
        addDetail(prefix, "ChangedDate", detailList);
        addDetail(prefix, "NotepadLastPage", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "NotepadMainNotepadAreaNotepadData", getNotepadMainNotepadAreaNotepadData()));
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
        builder.append("CompanyCode", getCompanyCode());
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("AgentId", getAgentId());
        builder.append("NoteType", getNoteType());
        builder.append("OriginalOperid", getOriginalOperid());
        builder.append("OriginalDate", getOriginalDate());
        builder.append("ChangedOperid", getChangedOperid());
        builder.append("ChangedDate", getChangedDate());
        builder.append("NotepadLastPage", getNotepadLastPage());
        builder.append("NotepadMainNotepadAreaNotepadData", getNotepadMainNotepadAreaNotepadData());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
