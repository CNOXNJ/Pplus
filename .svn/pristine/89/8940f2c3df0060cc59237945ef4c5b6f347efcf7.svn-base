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
 * Interface for NotepadMainNotepadAreaNotepadData object.
 */
public interface NotepadMainNotepadAreaNotepadData
	extends UserContextAware
{
    
    /**
     * Get the value of pageNumber.
     * @return the value of pageNumber.
	 * @see #setPageNumber
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
    public Long getPageNumber();
    	
    /**
     * Set the value of pageNumber.
	 * @param value the new value of pageNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPageNumber
     */
    public void setPageNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of textArea.
     * @return the value of textArea.
	 * @see #setTextArea
     */
    @MetaData (size=950, scale=0, offset=2, required=false)
    public String getTextArea();
    	
    /**
     * Set the value of textArea.
	 * @param value the new value of textArea.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTextArea
     */
    public void setTextArea(String value) throws BusinessObjectException;
}
