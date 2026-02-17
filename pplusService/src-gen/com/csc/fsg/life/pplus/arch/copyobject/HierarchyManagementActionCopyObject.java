package com.csc.fsg.life.pplus.arch.copyobject;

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

import com.csc.fsg.life.pplus.arch.bo.HierarchyManagementAction;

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
 *  Copy Object class that represents copybook CXGDOHM1.
 */
public class HierarchyManagementActionCopyObject
    extends CopyObject 
    implements HierarchyManagementAction 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default HierarchyManagementActionCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public HierarchyManagementActionCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[28];
        try {
            setActionCode("");
            setTaskKeyIn(new Long(0));
            setDebugInd("");
            setErrorCount(new Long(0));
            setSuccessCount(new Long(0));
            setReturnStatus("");
            setReturnSqlcode(new Long(0));
            setReturnErrorCode("");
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
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a HierarchyManagementActionCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public HierarchyManagementActionCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 28)
            throw new CopyObjectException("Invalid length for HierarchyManagementAction copybook, length must be less than 28 but length is " + copybookData.length);
               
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
		return "CXGDOHM1";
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
     * Get the value of actionCode.
	 * @return the value of actionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setActionCode
     */
    public String getActionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(0, 1)).trim();
    }
    	
    /**
     * Set the value of actionCode.
	 * @param value the new value of actionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getActionCode
     */
    public void setActionCode(String value)
        throws CopyObjectException
    {
        validateString("actionCode", 1, value);
        replaceBytes(0, 1, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of taskKeyIn.
	 * @return the value of taskKeyIn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaskKeyIn
     */
    public Long getTaskKeyIn()
    {
        return new Long(convertFromHost(Converter.SPACKED, 6, 0, getBytes(1, 7)));
    }
    	
    /**
     * Set the value of taskKeyIn.
	 * @param value the new value of taskKeyIn.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaskKeyIn
     */
    public void setTaskKeyIn(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("taskKeyIn", 6, 0, value);
        replaceBytes(1, 7, convertToHost(Converter.SPACKED, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of debugInd.
	 * @return the value of debugInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDebugInd
     */
    public String getDebugInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(7, 8)).trim();
    }
    	
    /**
     * Set the value of debugInd.
	 * @param value the new value of debugInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDebugInd
     */
    public void setDebugInd(String value)
        throws CopyObjectException
    {
        validateString("debugInd", 1, value);
        replaceBytes(7, 8, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of errorCount.
	 * @return the value of errorCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorCount
     */
    public Long getErrorCount()
    {
        return new Long(convertFromHost(Converter.SBINARY, 4, 0, getBytes(8, 12)));
    }
    	
    /**
     * Set the value of errorCount.
	 * @param value the new value of errorCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getErrorCount
     */
    public void setErrorCount(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("errorCount", 4, 0, value);
        replaceBytes(8, 12, convertToHost(Converter.SBINARY, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of successCount.
	 * @return the value of successCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSuccessCount
     */
    public Long getSuccessCount()
    {
        return new Long(convertFromHost(Converter.SBINARY, 4, 0, getBytes(12, 16)));
    }
    	
    /**
     * Set the value of successCount.
	 * @param value the new value of successCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSuccessCount
     */
    public void setSuccessCount(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("successCount", 4, 0, value);
        replaceBytes(12, 16, convertToHost(Converter.SBINARY, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of returnStatus.
	 * @return the value of returnStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnStatus
     */
    public String getReturnStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(16, 20)).trim();
    }
    	
    /**
     * Set the value of returnStatus.
	 * @param value the new value of returnStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReturnStatus
     */
    public void setReturnStatus(String value)
        throws CopyObjectException
    {
        validateString("returnStatus", 4, value);
        replaceBytes(16, 20, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of returnSqlcode.
	 * @return the value of returnSqlcode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnSqlcode
     */
    public Long getReturnSqlcode()
    {
        return new Long(convertFromHost(Converter.SBINARY, 4, 0, getBytes(20, 24)));
    }
    	
    /**
     * Set the value of returnSqlcode.
	 * @param value the new value of returnSqlcode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReturnSqlcode
     */
    public void setReturnSqlcode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("returnSqlcode", 4, 0, value);
        replaceBytes(20, 24, convertToHost(Converter.SBINARY, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of returnErrorCode.
	 * @return the value of returnErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnErrorCode
     */
    public String getReturnErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(24, 28)).trim();
    }
    	
    /**
     * Set the value of returnErrorCode.
	 * @param value the new value of returnErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReturnErrorCode
     */
    public void setReturnErrorCode(String value)
        throws CopyObjectException
    {
        validateString("returnErrorCode", 4, value);
        replaceBytes(24, 28, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();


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
        addDetail(prefix, "ActionCode", detailList);
        addDetail(prefix, "TaskKeyIn", detailList);
        addDetail(prefix, "DebugInd", detailList);
        addDetail(prefix, "ErrorCount", detailList);
        addDetail(prefix, "SuccessCount", detailList);
        addDetail(prefix, "ReturnStatus", detailList);
        addDetail(prefix, "ReturnSqlcode", detailList);
        addDetail(prefix, "ReturnErrorCode", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ActionCode", getActionCode());
        builder.append("TaskKeyIn", getTaskKeyIn());
        builder.append("DebugInd", getDebugInd());
        builder.append("ErrorCount", getErrorCount());
        builder.append("SuccessCount", getSuccessCount());
        builder.append("ReturnStatus", getReturnStatus());
        builder.append("ReturnSqlcode", getReturnSqlcode());
        builder.append("ReturnErrorCode", getReturnErrorCode());
        return builder.toString();
	}
}
