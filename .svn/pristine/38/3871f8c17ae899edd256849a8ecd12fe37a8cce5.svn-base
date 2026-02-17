package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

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
 * Interface for NotepadMainNotepadArea object.
 */
public interface NotepadMainNotepadArea
	extends UserContextAware
{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agencyNumber.
     * @return the value of agencyNumber.
	 * @see #setAgencyNumber
     */
    @MetaData (size=6, scale=0, offset=3, required=false)
    public String getAgencyNumber();
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=9, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of noteType.
     * @return the value of noteType.
	 * @see #setNoteType
     */
    @MetaData (size=4, scale=0, offset=19, required=false, avref="Notetype")
    public String getNoteType();
    	
    /**
     * Set the value of noteType.
	 * @param value the new value of noteType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNoteType
     */
    public void setNoteType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originalOperid.
     * @return the value of originalOperid.
	 * @see #setOriginalOperid
     */
    @MetaData (size=8, scale=0, offset=23, required=false)
    public String getOriginalOperid();
    	
    /**
     * Set the value of originalOperid.
	 * @param value the new value of originalOperid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginalOperid
     */
    public void setOriginalOperid(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originalDate.
     * @return the value of originalDate.
	 * @see #setOriginalDate
     */
    @MetaData (size=8, scale=0, offset=31, required=false)
    public Date getOriginalDate();
    	
    /**
     * Set the value of originalDate.
	 * @param value the new value of originalDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginalDate
     */
    public void setOriginalDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of changedOperid.
     * @return the value of changedOperid.
	 * @see #setChangedOperid
     */
    @MetaData (size=8, scale=0, offset=39, required=false)
    public String getChangedOperid();
    	
    /**
     * Set the value of changedOperid.
	 * @param value the new value of changedOperid.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChangedOperid
     */
    public void setChangedOperid(String value) throws BusinessObjectException;
    
    /**
     * Get the value of changedDate.
     * @return the value of changedDate.
	 * @see #setChangedDate
     */
    @MetaData (size=8, scale=0, offset=47, required=false)
    public Date getChangedDate();
    	
    /**
     * Set the value of changedDate.
	 * @param value the new value of changedDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getChangedDate
     */
    public void setChangedDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of notepadLastPage.
     * @return the value of notepadLastPage.
	 * @see #setNotepadLastPage
     */
    @MetaData (size=2, scale=0, offset=55, required=false)
    public Long getNotepadLastPage();
    	
    /**
     * Set the value of notepadLastPage.
	 * @param value the new value of notepadLastPage.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNotepadLastPage
     */
    public void setNotepadLastPage(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of NotepadMainNotepadAreaNotepadData.
	 * @return the value of NotepadMainNotepadAreaNotepadData
     */
    @MetaData (size=952, occurrenceCount=20, offset=57)
    public List<NotepadMainNotepadAreaNotepadData> getNotepadMainNotepadAreaNotepadData();
    
    /**
     * Create an new instance of NotepadMainNotepadAreaNotepadDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public NotepadMainNotepadAreaNotepadData createNotepadMainNotepadAreaNotepadData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the NotepadMainNotepadAreaNotepadData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeNotepadMainNotepadAreaNotepadData(NotepadMainNotepadAreaNotepadData value) throws BusinessObjectException;
    
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=19097, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
}
