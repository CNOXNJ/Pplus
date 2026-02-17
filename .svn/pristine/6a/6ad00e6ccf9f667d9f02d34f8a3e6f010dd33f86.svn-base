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

import com.csc.fsg.life.pplus.producer.bo.LicenseNum;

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
 *  Copy Object class that represents copybook CXGDOLN1.
 */
public class LicenseNumCopyObject
    extends CopyObject 
    implements LicenseNum 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default LicenseNumCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public LicenseNumCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[82];
        try {
            setLkCompanyCode("");
            setLkAgentId("");
            setLkStateCode("");
            setLkLicenseType("");
            setLkStatCompanyCode("");
            setLkCurrentLicenseNumber("");
            setLkNewLicenseNumber("");
            setLkUserId("");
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
	 * Create a LicenseNumCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public LicenseNumCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 82)
            throw new CopyObjectException("Invalid length for LicenseNum copybook, length must be less than 82 but length is " + copybookData.length);
               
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
		return "CXGDOLN1";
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
     * Get the value of lkCompanyCode.
	 * @return the value of lkCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLkCompanyCode
     */
    public String getLkCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of lkCompanyCode.
	 * @param value the new value of lkCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLkCompanyCode
     */
    public void setLkCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("lkCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of lkAgentId.
	 * @return the value of lkAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLkAgentId
     */
    public String getLkAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of lkAgentId.
	 * @param value the new value of lkAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLkAgentId
     */
    public void setLkAgentId(String value)
        throws CopyObjectException
    {
        validateString("lkAgentId", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of lkStateCode.
	 * @return the value of lkStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLkStateCode
     */
    public String getLkStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(13, 16)).trim();
    }
    	
    /**
     * Set the value of lkStateCode.
	 * @param value the new value of lkStateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLkStateCode
     */
    public void setLkStateCode(String value)
        throws CopyObjectException
    {
        validateString("lkStateCode", 3, value);
        replaceBytes(13, 16, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of lkLicenseType.
	 * @return the value of lkLicenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLkLicenseType
     */
    public String getLkLicenseType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(16, 17)).trim();
    }
    	
    /**
     * Set the value of lkLicenseType.
	 * @param value the new value of lkLicenseType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLkLicenseType
     */
    public void setLkLicenseType(String value)
        throws CopyObjectException
    {
        validateString("lkLicenseType", 1, value);
        replaceBytes(16, 17, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of lkStatCompanyCode.
	 * @return the value of lkStatCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLkStatCompanyCode
     */
    public String getLkStatCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(17, 20)).trim();
    }
    	
    /**
     * Set the value of lkStatCompanyCode.
	 * @param value the new value of lkStatCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLkStatCompanyCode
     */
    public void setLkStatCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("lkStatCompanyCode", 3, value);
        replaceBytes(17, 20, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of lkCurrentLicenseNumber.
	 * @return the value of lkCurrentLicenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLkCurrentLicenseNumber
     */
    public String getLkCurrentLicenseNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(20, 35)).trim();
    }
    	
    /**
     * Set the value of lkCurrentLicenseNumber.
	 * @param value the new value of lkCurrentLicenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLkCurrentLicenseNumber
     */
    public void setLkCurrentLicenseNumber(String value)
        throws CopyObjectException
    {
        validateString("lkCurrentLicenseNumber", 15, value);
        replaceBytes(20, 35, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of lkNewLicenseNumber.
	 * @return the value of lkNewLicenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLkNewLicenseNumber
     */
    public String getLkNewLicenseNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(35, 50)).trim();
    }
    	
    /**
     * Set the value of lkNewLicenseNumber.
	 * @param value the new value of lkNewLicenseNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLkNewLicenseNumber
     */
    public void setLkNewLicenseNumber(String value)
        throws CopyObjectException
    {
        validateString("lkNewLicenseNumber", 15, value);
        replaceBytes(35, 50, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of lkUserId.
	 * @return the value of lkUserId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLkUserId
     */
    public String getLkUserId()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(50, 58)).trim();
    }
    	
    /**
     * Set the value of lkUserId.
	 * @param value the new value of lkUserId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLkUserId
     */
    public void setLkUserId(String value)
        throws CopyObjectException
    {
        validateString("lkUserId", 8, value);
        replaceBytes(50, 58, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of errorCount.
	 * @return the value of errorCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setErrorCount
     */
    public Long getErrorCount()
    {
        return new Long(convertFromHost(Converter.SBINARY, 4, 0, getBytes(58, 62)));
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
        replaceBytes(58, 62, convertToHost(Converter.SBINARY, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of successCount.
	 * @return the value of successCount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSuccessCount
     */
    public Long getSuccessCount()
    {
        return new Long(convertFromHost(Converter.SBINARY, 4, 0, getBytes(62, 66)));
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
        replaceBytes(62, 66, convertToHost(Converter.SBINARY, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of returnStatus.
	 * @return the value of returnStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnStatus
     */
    public String getReturnStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(66, 74)).trim();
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
        validateString("returnStatus", 8, value);
        replaceBytes(66, 74, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of returnSqlcode.
	 * @return the value of returnSqlcode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnSqlcode
     */
    public Long getReturnSqlcode()
    {
        return new Long(convertFromHost(Converter.SBINARY, 4, 0, getBytes(74, 78)));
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
        replaceBytes(74, 78, convertToHost(Converter.SBINARY, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of returnErrorCode.
	 * @return the value of returnErrorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReturnErrorCode
     */
    public String getReturnErrorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(78, 82)).trim();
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
        replaceBytes(78, 82, convertToHost(Converter.ALPHANUM, 4, 0, value));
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
        addDetail(prefix, "LkCompanyCode", detailList);
        addDetail(prefix, "LkAgentId", detailList);
        addDetail(prefix, "LkStateCode", detailList);
        addDetail(prefix, "LkLicenseType", detailList);
        addDetail(prefix, "LkStatCompanyCode", detailList);
        addDetail(prefix, "LkCurrentLicenseNumber", detailList);
        addDetail(prefix, "LkNewLicenseNumber", detailList);
        addDetail(prefix, "LkUserId", detailList);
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
        builder.append("LkCompanyCode", getLkCompanyCode());
        builder.append("LkAgentId", getLkAgentId());
        builder.append("LkStateCode", getLkStateCode());
        builder.append("LkLicenseType", getLkLicenseType());
        builder.append("LkStatCompanyCode", getLkStatCompanyCode());
        builder.append("LkCurrentLicenseNumber", getLkCurrentLicenseNumber());
        builder.append("LkNewLicenseNumber", getLkNewLicenseNumber());
        builder.append("LkUserId", getLkUserId());
        builder.append("ErrorCount", getErrorCount());
        builder.append("SuccessCount", getSuccessCount());
        builder.append("ReturnStatus", getReturnStatus());
        builder.append("ReturnSqlcode", getReturnSqlcode());
        builder.append("ReturnErrorCode", getReturnErrorCode());
        return builder.toString();
	}
}
