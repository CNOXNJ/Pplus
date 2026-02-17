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

import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransactionNewProducerCtr;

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
 *  Copy Object class that represents copybook CIUAOPW1.
 */
public class WritingAgentChangeTransactionNewProducerCtrCopyObject
    extends CopyObject 
    implements WritingAgentChangeTransactionNewProducerCtr 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default WritingAgentChangeTransactionNewProducerCtrCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public WritingAgentChangeTransactionNewProducerCtrCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[28];
        try {
            setNewAgentRoleCode("");
            setNewAgentId("");
            setNewAgentProfile("");
            setNewAgent1stComm(new Double(0.0));
            setNewAgent1stProd(new Double(0.0));
            setNewAgentRnlComm(new Double(0.0));
            setNewAgentRnlProd(new Double(0.0));
            setHierarchyIndicator("");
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
	 * Create a WritingAgentChangeTransactionNewProducerCtrCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public WritingAgentChangeTransactionNewProducerCtrCopyObject(UserContext userContext, byte[] copybookData) 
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
            throw new CopyObjectException("Invalid length for WritingAgentChangeTransactionNewProducerCtr copybook, length must be less than 28 but length is " + copybookData.length);
               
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
		return "CIUAOPW1";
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
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isWritingAgentChangeTransactionNewProducerCtrPopulated()
        throws CopyObjectException
    {
        if (getNewAgentRoleCode().trim().length() != 0)
            return true;
        if (getNewAgentId().trim().length() != 0)
            return true;
        if (getNewAgentProfile().trim().length() != 0)
            return true;
        if (getNewAgent1stComm().doubleValue() != 0.0)
            return true;
        if (getNewAgent1stProd().doubleValue() != 0.0)
            return true;
        if (getNewAgentRnlComm().doubleValue() != 0.0)
            return true;
        if (getNewAgentRnlProd().doubleValue() != 0.0)
            return true;
        if (getHierarchyIndicator().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of newAgentRoleCode.
	 * @return the value of newAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentRoleCode
     */
    public String getNewAgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of newAgentRoleCode.
	 * @param value the new value of newAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentRoleCode
     */
    public void setNewAgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("newAgentRoleCode", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of newAgentId.
	 * @return the value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentId
     */
    public String getNewAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(2, 12)).trim();
    }
    	
    /**
     * Set the value of newAgentId.
	 * @param value the new value of newAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentId
     */
    public void setNewAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("newAgentId", 10, value);
        replaceBytes(2, 12, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newAgentProfile.
	 * @return the value of newAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentProfile
     */
    public String getNewAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(12, 15)).trim();
    }
    	
    /**
     * Set the value of newAgentProfile.
	 * @param value the new value of newAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentProfile
     */
    public void setNewAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("newAgentProfile", 3, value);
        replaceBytes(12, 15, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of newAgent1stComm.
	 * @return the value of newAgent1stComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgent1stComm
     */
    public Double getNewAgent1stComm()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(15, 18)));
    }
    	
    /**
     * Set the value of newAgent1stComm.
	 * @param value the new value of newAgent1stComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgent1stComm
     */
    public void setNewAgent1stComm(Double value)
        throws CopyObjectException
    {
        validateDouble("newAgent1stComm", 3, 2, value);
        replaceBytes(15, 18, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of newAgent1stCommR.
	 * @return the value of newAgent1stCommR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgent1stCommR
     */
    public Double getNewAgent1stCommR()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(15, 18)));
    }
    	
    /**
     * Set the value of newAgent1stCommR.
	 * @param value the new value of newAgent1stCommR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgent1stCommR
     */
    public void setNewAgent1stCommR(Double value)
        throws CopyObjectException
    {
        validateDouble("newAgent1stCommR", 3, 4, value);
        replaceBytes(15, 18, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of newAgent1stProd.
	 * @return the value of newAgent1stProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgent1stProd
     */
    public Double getNewAgent1stProd()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(18, 21)));
    }
    	
    /**
     * Set the value of newAgent1stProd.
	 * @param value the new value of newAgent1stProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgent1stProd
     */
    public void setNewAgent1stProd(Double value)
        throws CopyObjectException
    {
        validateDouble("newAgent1stProd", 3, 2, value);
        replaceBytes(18, 21, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of newAgent1stProdR.
	 * @return the value of newAgent1stProdR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgent1stProdR
     */
    public Double getNewAgent1stProdR()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(18, 21)));
    }
    	
    /**
     * Set the value of newAgent1stProdR.
	 * @param value the new value of newAgent1stProdR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgent1stProdR
     */
    public void setNewAgent1stProdR(Double value)
        throws CopyObjectException
    {
        validateDouble("newAgent1stProdR", 3, 4, value);
        replaceBytes(18, 21, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of newAgentRnlComm.
	 * @return the value of newAgentRnlComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentRnlComm
     */
    public Double getNewAgentRnlComm()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(21, 24)));
    }
    	
    /**
     * Set the value of newAgentRnlComm.
	 * @param value the new value of newAgentRnlComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentRnlComm
     */
    public void setNewAgentRnlComm(Double value)
        throws CopyObjectException
    {
        validateDouble("newAgentRnlComm", 3, 2, value);
        replaceBytes(21, 24, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of newAgentRnlCommR.
	 * @return the value of newAgentRnlCommR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentRnlCommR
     */
    public Double getNewAgentRnlCommR()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(21, 24)));
    }
    	
    /**
     * Set the value of newAgentRnlCommR.
	 * @param value the new value of newAgentRnlCommR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentRnlCommR
     */
    public void setNewAgentRnlCommR(Double value)
        throws CopyObjectException
    {
        validateDouble("newAgentRnlCommR", 3, 4, value);
        replaceBytes(21, 24, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of newAgentRnlProd.
	 * @return the value of newAgentRnlProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentRnlProd
     */
    public Double getNewAgentRnlProd()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(24, 27)));
    }
    	
    /**
     * Set the value of newAgentRnlProd.
	 * @param value the new value of newAgentRnlProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentRnlProd
     */
    public void setNewAgentRnlProd(Double value)
        throws CopyObjectException
    {
        validateDouble("newAgentRnlProd", 3, 2, value);
        replaceBytes(24, 27, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of newAgentRnlProdR.
	 * @return the value of newAgentRnlProdR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewAgentRnlProdR
     */
    public Double getNewAgentRnlProdR()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(24, 27)));
    }
    	
    /**
     * Set the value of newAgentRnlProdR.
	 * @param value the new value of newAgentRnlProdR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewAgentRnlProdR
     */
    public void setNewAgentRnlProdR(Double value)
        throws CopyObjectException
    {
        validateDouble("newAgentRnlProdR", 3, 4, value);
        replaceBytes(24, 27, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of hierarchyIndicator.
	 * @return the value of hierarchyIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHierarchyIndicator
     */
    public String getHierarchyIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(27, 28)).trim();
    }
    	
    /**
     * Set the value of hierarchyIndicator.
	 * @param value the new value of hierarchyIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHierarchyIndicator
     */
    public void setHierarchyIndicator(String value)
        throws CopyObjectException
    {
        validateString("hierarchyIndicator", 1, value);
        replaceBytes(27, 28, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "NewAgentRoleCode", detailList);
        addDetail(prefix, "NewAgentId", detailList);
        addDetail(prefix, "NewAgentProfile", detailList);
        addDetail(prefix, "NewAgent1stComm", detailList);
        addDetail(prefix, "NewAgent1stProd", detailList);
        addDetail(prefix, "NewAgentRnlComm", detailList);
        addDetail(prefix, "NewAgentRnlProd", detailList);
        addDetail(prefix, "HierarchyIndicator", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("NewAgentRoleCode", getNewAgentRoleCode());
        builder.append("NewAgentId", getNewAgentId());
        builder.append("NewAgentProfile", getNewAgentProfile());
        builder.append("NewAgent1stComm", getNewAgent1stComm());
        builder.append("NewAgent1stCommR", getNewAgent1stCommR());
        builder.append("NewAgent1stProd", getNewAgent1stProd());
        builder.append("NewAgent1stProdR", getNewAgent1stProdR());
        builder.append("NewAgentRnlComm", getNewAgentRnlComm());
        builder.append("NewAgentRnlCommR", getNewAgentRnlCommR());
        builder.append("NewAgentRnlProd", getNewAgentRnlProd());
        builder.append("NewAgentRnlProdR", getNewAgentRnlProdR());
        builder.append("HierarchyIndicator", getHierarchyIndicator());
        return builder.toString();
	}
}
