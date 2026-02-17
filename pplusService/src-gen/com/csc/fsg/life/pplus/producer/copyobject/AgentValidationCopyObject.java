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

import com.csc.fsg.life.pplus.producer.bo.AgentValidation;
import com.csc.fsg.life.pplus.producer.bo.AgentValidationLinkInputArea;
import com.csc.fsg.life.pplus.producer.bo.AgentValidationLinkOutputArea;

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
 *  Copy Object class that represents copybook CIUAXHBB.
 */
public class AgentValidationCopyObject
    extends CopyObject 
    implements AgentValidation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
    
    /** Object to support AgentValidationLinkInputArea external group. */
    private AgentValidationLinkInputAreaCopyObject agentValidationLinkInputAreaCopyObject;
    
    /** Object to support AgentValidationLinkOutputArea external group. */
    private AgentValidationLinkOutputAreaCopyObject agentValidationLinkOutputAreaCopyObject;

    /**
	 * Default AgentValidationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentValidationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1357];
        agentValidationLinkInputAreaCopyObject = new AgentValidationLinkInputAreaCopyObject();
        replaceBytes(0, 160, agentValidationLinkInputAreaCopyObject.toBytes());
        agentValidationLinkOutputAreaCopyObject = new AgentValidationLinkOutputAreaCopyObject();
        replaceBytes(160, 1357, agentValidationLinkOutputAreaCopyObject.toBytes());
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
        agentValidationLinkInputAreaCopyObject.init(userContext);
        replaceBytes(0, 160, agentValidationLinkInputAreaCopyObject.toBytes());
        agentValidationLinkOutputAreaCopyObject.init(userContext);
        replaceBytes(160, 1357, agentValidationLinkOutputAreaCopyObject.toBytes());

        initialized = true;
    }

    /**
	 * Create a AgentValidationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentValidationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1357)
            throw new CopyObjectException("Invalid length for AgentValidation copybook, length must be less than 1357 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentValidationLinkInputAreaCopyObject = new AgentValidationLinkInputAreaCopyObject(userContext, getBytes(0, 160));
        agentValidationLinkOutputAreaCopyObject = new AgentValidationLinkOutputAreaCopyObject(userContext, getBytes(160, 1357));
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CIUAXHBB";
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
        replaceBytes(0, 160, agentValidationLinkInputAreaCopyObject.toBytes());
        replaceBytes(160, 1357, agentValidationLinkOutputAreaCopyObject.toBytes());
        return bytes;
    }
    
    /**
     *  Get Object to support AgentValidationLinkInputArea external group.
	 *  @return the Object to support AgentValidationLinkInputArea external group.
	 *  @see #setAgentValidationLinkInputArea
     */
    public AgentValidationLinkInputArea getAgentValidationLinkInputArea() {
        return agentValidationLinkInputAreaCopyObject;
    }
    
    /**
     *  Set Object to support AgentValidationLinkInputArea external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentValidationLinkInputArea
     */
    public void setAgentValidationLinkInputArea(AgentValidationLinkInputArea value) {
        agentValidationLinkInputAreaCopyObject = (AgentValidationLinkInputAreaCopyObject)value;
    }
    
    /**
     *  Get Object to support AgentValidationLinkOutputArea external group.
	 *  @return the Object to support AgentValidationLinkOutputArea external group.
	 *  @see #setAgentValidationLinkOutputArea
     */
    public AgentValidationLinkOutputArea getAgentValidationLinkOutputArea() {
        return agentValidationLinkOutputAreaCopyObject;
    }
    
    /**
     *  Set Object to support AgentValidationLinkOutputArea external group.
	 *  @param value The new value for the support object.
	 *  @see #getAgentValidationLinkOutputArea
     */
    public void setAgentValidationLinkOutputArea(AgentValidationLinkOutputArea value) {
        agentValidationLinkOutputAreaCopyObject = (AgentValidationLinkOutputAreaCopyObject)value;
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate((CopyObject)getAgentValidationLinkInputArea(), e);
        validate((CopyObject)getAgentValidationLinkOutputArea(), e);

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
        if (getAgentValidationLinkInputArea() != null)
		    detailList.addAll(((CopyObject)getAgentValidationLinkInputArea()).toDetailList(prefix + "AgentValidationLinkInputArea."));
        if (getAgentValidationLinkOutputArea() != null)
		    detailList.addAll(((CopyObject)getAgentValidationLinkOutputArea()).toDetailList(prefix + "AgentValidationLinkOutputArea."));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AgentValidationLinkInputArea", getAgentValidationLinkInputArea());
        builder.append("AgentValidationLinkOutputArea", getAgentValidationLinkOutputArea());
        return builder.toString();
	}
}
