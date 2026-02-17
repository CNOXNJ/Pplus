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

import com.csc.fsg.life.pplus.producer.bo.AgentTemplateAgentECommerceData;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateAgentECommerceDataBrokerDealerData;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplateAgentECommerceDataClientCentricData;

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
 *  Copy Object class that represents copybook CIUAOAP1.
 */
public class AgentTemplateAgentECommerceDataCopyObject
    extends CopyObject 
    implements AgentTemplateAgentECommerceData 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support AgentTemplateAgentECommerceDataBrokerDealerData occurs. */
    private List<AgentTemplateAgentECommerceDataBrokerDealerData> agentTemplateAgentECommerceDataBrokerDealerData;
  
    /** List to support AgentTemplateAgentECommerceDataClientCentricData occurs. */
    private List<AgentTemplateAgentECommerceDataClientCentricData> agentTemplateAgentECommerceDataClientCentricData;

    /**
	 * Default AgentTemplateAgentECommerceDataCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentTemplateAgentECommerceDataCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[3260];
        agentTemplateAgentECommerceDataBrokerDealerData = new FixedSizeArrayList<AgentTemplateAgentECommerceDataBrokerDealerData>(10);
        AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject agentTemplateAgentECommerceDataBrokerDealerDataCopyObject = new AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject();
        for (int i=0; i<10; i++) {
            int start = 0 + (i * 66);
            int end = start + 66;
            replaceBytes(start, end, agentTemplateAgentECommerceDataBrokerDealerDataCopyObject.toBytes());
        }
        agentTemplateAgentECommerceDataClientCentricData = new FixedSizeArrayList<AgentTemplateAgentECommerceDataClientCentricData>(50);
        AgentTemplateAgentECommerceDataClientCentricDataCopyObject agentTemplateAgentECommerceDataClientCentricDataCopyObject = new AgentTemplateAgentECommerceDataClientCentricDataCopyObject();
        for (int i=0; i<50; i++) {
            int start = 660 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, agentTemplateAgentECommerceDataClientCentricDataCopyObject.toBytes());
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
        //bypass occurs group agentTemplateAgentECommerceDataBrokerDealerData
        //bypass occurs group agentTemplateAgentECommerceDataClientCentricData

        initialized = true;
    }

    /**
	 * Create a AgentTemplateAgentECommerceDataCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentTemplateAgentECommerceDataCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 3260)
            throw new CopyObjectException("Invalid length for AgentTemplateAgentECommerceData copybook, length must be less than 3260 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        agentTemplateAgentECommerceDataBrokerDealerData = new FixedSizeArrayList<AgentTemplateAgentECommerceDataBrokerDealerData>(10);
        for (int i=0; i<10; i++) {
            int start = 0 + (i * 66);
            int end = start + 66;
            AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject agentTemplateAgentECommerceDataBrokerDealerDataCopyObject = new AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject(userContext, getBytes(start, end));
            if (agentTemplateAgentECommerceDataBrokerDealerDataCopyObject.isAgentTemplateAgentECommerceDataBrokerDealerDataPopulated())
                agentTemplateAgentECommerceDataBrokerDealerData.add(agentTemplateAgentECommerceDataBrokerDealerDataCopyObject);
            else
                break;
        }
        agentTemplateAgentECommerceDataClientCentricData = new FixedSizeArrayList<AgentTemplateAgentECommerceDataClientCentricData>(50);
        for (int i=0; i<50; i++) {
            int start = 660 + (i * 52);
            int end = start + 52;
            AgentTemplateAgentECommerceDataClientCentricDataCopyObject agentTemplateAgentECommerceDataClientCentricDataCopyObject = new AgentTemplateAgentECommerceDataClientCentricDataCopyObject(userContext, getBytes(start, end));
            if (agentTemplateAgentECommerceDataClientCentricDataCopyObject.isAgentTemplateAgentECommerceDataClientCentricDataPopulated())
                agentTemplateAgentECommerceDataClientCentricData.add(agentTemplateAgentECommerceDataClientCentricDataCopyObject);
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
		return "CIUAOAP1";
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
        for (int i=0; i<agentTemplateAgentECommerceDataBrokerDealerData.size(); i++) {
            int start = 0 + (i * 66);
            int end = start + 66;
            replaceBytes(start, end, ((AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject)agentTemplateAgentECommerceDataBrokerDealerData.get(i)).toBytes());
        }
        
        AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject agentTemplateAgentECommerceDataBrokerDealerDataCopyObject = new AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject();
        for (int i=agentTemplateAgentECommerceDataBrokerDealerData.size(); i<10; i++) {
            int start = 0 + (i * 66);
            int end = start + 66;
            replaceBytes(start, end, agentTemplateAgentECommerceDataBrokerDealerDataCopyObject.toBytes());
        }
        for (int i=0; i<agentTemplateAgentECommerceDataClientCentricData.size(); i++) {
            int start = 660 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, ((AgentTemplateAgentECommerceDataClientCentricDataCopyObject)agentTemplateAgentECommerceDataClientCentricData.get(i)).toBytes());
        }
        
        AgentTemplateAgentECommerceDataClientCentricDataCopyObject agentTemplateAgentECommerceDataClientCentricDataCopyObject = new AgentTemplateAgentECommerceDataClientCentricDataCopyObject();
        for (int i=agentTemplateAgentECommerceDataClientCentricData.size(); i<50; i++) {
            int start = 660 + (i * 52);
            int end = start + 52;
            replaceBytes(start, end, agentTemplateAgentECommerceDataClientCentricDataCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get List supporting agentTemplateAgentECommerceDataBrokerDealerData occurs.
	 * @return the list supporting agentTemplateAgentECommerceDataBrokerDealerData occurs.
	 */
    public List<AgentTemplateAgentECommerceDataBrokerDealerData> getAgentTemplateAgentECommerceDataBrokerDealerData() {
        return agentTemplateAgentECommerceDataBrokerDealerData;
    }
    
    /**
     * Create an new instance of AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentTemplateAgentECommerceDataBrokerDealerData createAgentTemplateAgentECommerceDataBrokerDealerData() 
        throws CopyObjectException
    {
        AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject obj = new AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentTemplateAgentECommerceDataBrokerDealerDataCopyObject from List supporting agentTemplateAgentECommerceDataBrokerDealerData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentTemplateAgentECommerceDataBrokerDealerData(AgentTemplateAgentECommerceDataBrokerDealerData value) {
        return agentTemplateAgentECommerceDataBrokerDealerData.remove(value);
    }
    
    /**
     * Get List supporting agentTemplateAgentECommerceDataClientCentricData occurs.
	 * @return the list supporting agentTemplateAgentECommerceDataClientCentricData occurs.
	 */
    public List<AgentTemplateAgentECommerceDataClientCentricData> getAgentTemplateAgentECommerceDataClientCentricData() {
        return agentTemplateAgentECommerceDataClientCentricData;
    }
    
    /**
     * Create an new instance of AgentTemplateAgentECommerceDataClientCentricDataCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public AgentTemplateAgentECommerceDataClientCentricData createAgentTemplateAgentECommerceDataClientCentricData() 
        throws CopyObjectException
    {
        AgentTemplateAgentECommerceDataClientCentricDataCopyObject obj = new AgentTemplateAgentECommerceDataClientCentricDataCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of AgentTemplateAgentECommerceDataClientCentricDataCopyObject from List supporting agentTemplateAgentECommerceDataClientCentricData occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeAgentTemplateAgentECommerceDataClientCentricData(AgentTemplateAgentECommerceDataClientCentricData value) {
        return agentTemplateAgentECommerceDataClientCentricData.remove(value);
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getAgentTemplateAgentECommerceDataBrokerDealerData(), e);
        validate(getAgentTemplateAgentECommerceDataClientCentricData(), e);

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
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentTemplateAgentECommerceDataBrokerDealerData", getAgentTemplateAgentECommerceDataBrokerDealerData()));
		detailList.addAll(HistoryDetailItem.buildList(prefix + "AgentTemplateAgentECommerceDataClientCentricData", getAgentTemplateAgentECommerceDataClientCentricData()));
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AgentTemplateAgentECommerceDataBrokerDealerData", getAgentTemplateAgentECommerceDataBrokerDealerData());
        builder.append("AgentTemplateAgentECommerceDataClientCentricData", getAgentTemplateAgentECommerceDataClientCentricData());
        return builder.toString();
	}
}
