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

import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransactionOldProducerCtr;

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
public class WritingAgentChangeTransactionOldProducerCtrCopyObject
    extends CopyObject 
    implements WritingAgentChangeTransactionOldProducerCtr 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default WritingAgentChangeTransactionOldProducerCtrCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public WritingAgentChangeTransactionOldProducerCtrCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[28];
        try {
            setOldAgentRoleCode("");
            setOldAgentId("");
            setOldAgentProfile("");
            setOldAgent1stComm(new Double(0.0));
            setOldAgent1stProd(new Double(0.0));
            setOldAgentRnlComm(new Double(0.0));
            setOldAgentRnlProd(new Double(0.0));
            setRecoupmentInd("");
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
	 * Create a WritingAgentChangeTransactionOldProducerCtrCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public WritingAgentChangeTransactionOldProducerCtrCopyObject(UserContext userContext, byte[] copybookData) 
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
            throw new CopyObjectException("Invalid length for WritingAgentChangeTransactionOldProducerCtr copybook, length must be less than 28 but length is " + copybookData.length);
               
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
    public boolean isWritingAgentChangeTransactionOldProducerCtrPopulated()
        throws CopyObjectException
    {
        if (getOldAgentRoleCode().trim().length() != 0)
            return true;
        if (getOldAgentId().trim().length() != 0)
            return true;
        if (getOldAgentProfile().trim().length() != 0)
            return true;
        if (getOldAgent1stComm().doubleValue() != 0.0)
            return true;
        if (getOldAgent1stProd().doubleValue() != 0.0)
            return true;
        if (getOldAgentRnlComm().doubleValue() != 0.0)
            return true;
        if (getOldAgentRnlProd().doubleValue() != 0.0)
            return true;
        if (getRecoupmentInd().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of oldAgentRoleCode.
	 * @return the value of oldAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentRoleCode
     */
    public String getOldAgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(0, 2)).trim();
    }
    	
    /**
     * Set the value of oldAgentRoleCode.
	 * @param value the new value of oldAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentRoleCode
     */
    public void setOldAgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("oldAgentRoleCode", 2, value);
        replaceBytes(0, 2, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of oldAgentId.
	 * @return the value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentId
     */
    public String getOldAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(2, 12)).trim();
    }
    	
    /**
     * Set the value of oldAgentId.
	 * @param value the new value of oldAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentId
     */
    public void setOldAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("oldAgentId", 10, value);
        replaceBytes(2, 12, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldAgentProfile.
	 * @return the value of oldAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentProfile
     */
    public String getOldAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(12, 15)).trim();
    }
    	
    /**
     * Set the value of oldAgentProfile.
	 * @param value the new value of oldAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentProfile
     */
    public void setOldAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("oldAgentProfile", 3, value);
        replaceBytes(12, 15, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldAgent1stComm.
	 * @return the value of oldAgent1stComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgent1stComm
     */
    public Double getOldAgent1stComm()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(15, 18)));
    }
    	
    /**
     * Set the value of oldAgent1stComm.
	 * @param value the new value of oldAgent1stComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgent1stComm
     */
    public void setOldAgent1stComm(Double value)
        throws CopyObjectException
    {
        validateDouble("oldAgent1stComm", 3, 2, value);
        replaceBytes(15, 18, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of oldAgent1stCommR.
	 * @return the value of oldAgent1stCommR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgent1stCommR
     */
    public Double getOldAgent1stCommR()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(15, 18)));
    }
    	
    /**
     * Set the value of oldAgent1stCommR.
	 * @param value the new value of oldAgent1stCommR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgent1stCommR
     */
    public void setOldAgent1stCommR(Double value)
        throws CopyObjectException
    {
        validateDouble("oldAgent1stCommR", 3, 4, value);
        replaceBytes(15, 18, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of oldAgent1stProd.
	 * @return the value of oldAgent1stProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgent1stProd
     */
    public Double getOldAgent1stProd()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(18, 21)));
    }
    	
    /**
     * Set the value of oldAgent1stProd.
	 * @param value the new value of oldAgent1stProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgent1stProd
     */
    public void setOldAgent1stProd(Double value)
        throws CopyObjectException
    {
        validateDouble("oldAgent1stProd", 3, 2, value);
        replaceBytes(18, 21, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of oldAgent1stProdR.
	 * @return the value of oldAgent1stProdR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgent1stProdR
     */
    public Double getOldAgent1stProdR()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(18, 21)));
    }
    	
    /**
     * Set the value of oldAgent1stProdR.
	 * @param value the new value of oldAgent1stProdR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgent1stProdR
     */
    public void setOldAgent1stProdR(Double value)
        throws CopyObjectException
    {
        validateDouble("oldAgent1stProdR", 3, 4, value);
        replaceBytes(18, 21, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of oldAgentRnlComm.
	 * @return the value of oldAgentRnlComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentRnlComm
     */
    public Double getOldAgentRnlComm()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(21, 24)));
    }
    	
    /**
     * Set the value of oldAgentRnlComm.
	 * @param value the new value of oldAgentRnlComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentRnlComm
     */
    public void setOldAgentRnlComm(Double value)
        throws CopyObjectException
    {
        validateDouble("oldAgentRnlComm", 3, 2, value);
        replaceBytes(21, 24, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of oldAgentRnlCommR.
	 * @return the value of oldAgentRnlCommR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentRnlCommR
     */
    public Double getOldAgentRnlCommR()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(21, 24)));
    }
    	
    /**
     * Set the value of oldAgentRnlCommR.
	 * @param value the new value of oldAgentRnlCommR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentRnlCommR
     */
    public void setOldAgentRnlCommR(Double value)
        throws CopyObjectException
    {
        validateDouble("oldAgentRnlCommR", 3, 4, value);
        replaceBytes(21, 24, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of oldAgentRnlProd.
	 * @return the value of oldAgentRnlProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentRnlProd
     */
    public Double getOldAgentRnlProd()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 2, getBytes(24, 27)));
    }
    	
    /**
     * Set the value of oldAgentRnlProd.
	 * @param value the new value of oldAgentRnlProd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentRnlProd
     */
    public void setOldAgentRnlProd(Double value)
        throws CopyObjectException
    {
        validateDouble("oldAgentRnlProd", 3, 2, value);
        replaceBytes(24, 27, convertToHost(Converter.SPACKED, 3, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of oldAgentRnlProdR.
	 * @return the value of oldAgentRnlProdR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldAgentRnlProdR
     */
    public Double getOldAgentRnlProdR()
    {
        return new Double(convertFromHost(Converter.SPACKED, 3, 4, getBytes(24, 27)));
    }
    	
    /**
     * Set the value of oldAgentRnlProdR.
	 * @param value the new value of oldAgentRnlProdR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldAgentRnlProdR
     */
    public void setOldAgentRnlProdR(Double value)
        throws CopyObjectException
    {
        validateDouble("oldAgentRnlProdR", 3, 4, value);
        replaceBytes(24, 27, convertToHost(Converter.SPACKED, 3, 4, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of recoupmentInd.
	 * @return the value of recoupmentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecoupmentInd
     */
    public String getRecoupmentInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(27, 28)).trim();
    }
    	
    /**
     * Set the value of recoupmentInd.
	 * @param value the new value of recoupmentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecoupmentInd
     */
    public void setRecoupmentInd(String value)
        throws CopyObjectException
    {
        validateString("recoupmentInd", 1, value);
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
        addDetail(prefix, "OldAgentRoleCode", detailList);
        addDetail(prefix, "OldAgentId", detailList);
        addDetail(prefix, "OldAgentProfile", detailList);
        addDetail(prefix, "OldAgent1stComm", detailList);
        addDetail(prefix, "OldAgent1stProd", detailList);
        addDetail(prefix, "OldAgentRnlComm", detailList);
        addDetail(prefix, "OldAgentRnlProd", detailList);
        addDetail(prefix, "RecoupmentInd", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("OldAgentRoleCode", getOldAgentRoleCode());
        builder.append("OldAgentId", getOldAgentId());
        builder.append("OldAgentProfile", getOldAgentProfile());
        builder.append("OldAgent1stComm", getOldAgent1stComm());
        builder.append("OldAgent1stCommR", getOldAgent1stCommR());
        builder.append("OldAgent1stProd", getOldAgent1stProd());
        builder.append("OldAgent1stProdR", getOldAgent1stProdR());
        builder.append("OldAgentRnlComm", getOldAgentRnlComm());
        builder.append("OldAgentRnlCommR", getOldAgentRnlCommR());
        builder.append("OldAgentRnlProd", getOldAgentRnlProd());
        builder.append("OldAgentRnlProdR", getOldAgentRnlProdR());
        builder.append("RecoupmentInd", getRecoupmentInd());
        return builder.toString();
	}
}
