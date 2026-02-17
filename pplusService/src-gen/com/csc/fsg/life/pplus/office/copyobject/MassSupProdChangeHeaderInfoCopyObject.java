package com.csc.fsg.life.pplus.office.copyobject;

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

import com.csc.fsg.life.pplus.office.bo.MassSupProdChangeHeaderInfo;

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
 *  Copy Object class that represents copybook CIUAOSME.
 */
public class MassSupProdChangeHeaderInfoCopyObject
    extends CopyObject 
    implements MassSupProdChangeHeaderInfo 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default MassSupProdChangeHeaderInfoCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MassSupProdChangeHeaderInfoCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[77];
        try {
            setOperId("");
            setTermId("");
            setOriginatorCode("");
            setOnlineDeletedRevisedInd("");
            setSortClassCode(new Long(0));
            setSortSequence(new Long(0));
            setSortDate(null);
            setFileCode(new Long(0));
            setProcessDate(null);
            setSystemSourceCode("");
            setReversalCode("");
            setReversalDate(null);
            setReversalFileCode(new Long(0));
            setSourceOfTrxCode("");
            setTrxAmount(new Double(0.0));
            setAdminSequenceNo(new Long(0));
            setCoverageSequenceNo("");
            setExplodeIndicator("");
            replaceBytes(70, 77, convertToHost(Converter.ALPHANUM, 7, 0, ""));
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
	 * Create a MassSupProdChangeHeaderInfoCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MassSupProdChangeHeaderInfoCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 77)
            throw new CopyObjectException("Invalid length for MassSupProdChangeHeaderInfo copybook, length must be less than 77 but length is " + copybookData.length);
               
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
		return "CIUAOSME";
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
     * Get the value of operId.
	 * @return the value of operId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOperId
     */
    public String getOperId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(0, 4)).trim();
    }
    	
    /**
     * Set the value of operId.
	 * @param value the new value of operId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOperId
     */
    public void setOperId(String value)
        throws CopyObjectException
    {
        validateString("operId", 4, value);
        replaceBytes(0, 4, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of termId.
	 * @return the value of termId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermId
     */
    public String getTermId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(4, 8)).trim();
    }
    	
    /**
     * Set the value of termId.
	 * @param value the new value of termId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermId
     */
    public void setTermId(String value)
        throws CopyObjectException
    {
        validateString("termId", 4, value);
        replaceBytes(4, 8, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of originatorCode.
	 * @return the value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginatorCode
     */
    public String getOriginatorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(8, 16)).trim();
    }
    	
    /**
     * Set the value of originatorCode.
	 * @param value the new value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginatorCode
     */
    public void setOriginatorCode(String value)
        throws CopyObjectException
    {
        validateString("originatorCode", 8, value);
        replaceBytes(8, 16, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of onlineDeletedRevisedInd.
	 * @return the value of onlineDeletedRevisedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOnlineDeletedRevisedInd
     */
    public String getOnlineDeletedRevisedInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(16, 17)).trim();
    }
    	
    /**
     * Set the value of onlineDeletedRevisedInd.
	 * @param value the new value of onlineDeletedRevisedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOnlineDeletedRevisedInd
     */
    public void setOnlineDeletedRevisedInd(String value)
        throws CopyObjectException
    {
        validateString("onlineDeletedRevisedInd", 1, value);
        replaceBytes(16, 17, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of sortClassCode.
	 * @return the value of sortClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSortClassCode
     */
    public Long getSortClassCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 1, 0, getBytes(17, 18)));
    }
    	
    /**
     * Set the value of sortClassCode.
	 * @param value the new value of sortClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSortClassCode
     */
    public void setSortClassCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("sortClassCode", 1, 0, value);
        replaceBytes(17, 18, convertToHost(Converter.NUMERIC, 1, 0, value.toString()));
    }
    
    /**
     * Get the value of sortSequence.
	 * @return the value of sortSequence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSortSequence
     */
    public Long getSortSequence()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(18, 21)));
    }
    	
    /**
     * Set the value of sortSequence.
	 * @param value the new value of sortSequence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSortSequence
     */
    public void setSortSequence(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("sortSequence", 3, 0, value);
        replaceBytes(18, 21, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of sortDate.
	 * @return the value of sortDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSortDate
     */
    public Date getSortDate()
    {
        return getDate(21, 29);
    }
    	
    /**
     * Set the value of sortDate.
	 * @param value the new value of sortDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSortDate
     */
    public void setSortDate(Date value)
        throws CopyObjectException
    {
        setDate("sortDate", 21, 29, value);
    }
    
    /**
     * Get the value of fileCode.
	 * @return the value of fileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFileCode
     */
    public Long getFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(29, 32)));
    }
    	
    /**
     * Set the value of fileCode.
	 * @param value the new value of fileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFileCode
     */
    public void setFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("fileCode", 3, 0, value);
        replaceBytes(29, 32, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(32, 40);
    }
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value)
        throws CopyObjectException
    {
        setDate("processDate", 32, 40, value);
    }
    
    /**
     * Get the value of systemSourceCode.
	 * @return the value of systemSourceCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemSourceCode
     */
    public String getSystemSourceCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(40, 42)).trim();
    }
    	
    /**
     * Set the value of systemSourceCode.
	 * @param value the new value of systemSourceCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSystemSourceCode
     */
    public void setSystemSourceCode(String value)
        throws CopyObjectException
    {
        validateString("systemSourceCode", 2, value);
        replaceBytes(40, 42, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of reversalCode.
	 * @return the value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalCode
     */
    public String getReversalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(42, 43)).trim();
    }
    	
    /**
     * Set the value of reversalCode.
	 * @param value the new value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversalCode
     */
    public void setReversalCode(String value)
        throws CopyObjectException
    {
        validateString("reversalCode", 1, value);
        replaceBytes(42, 43, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reversalDate.
	 * @return the value of reversalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalDate
     */
    public Date getReversalDate()
    {
        return getDate(43, 51);
    }
    	
    /**
     * Set the value of reversalDate.
	 * @param value the new value of reversalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversalDate
     */
    public void setReversalDate(Date value)
        throws CopyObjectException
    {
        setDate("reversalDate", 43, 51, value);
    }
    
    /**
     * Get the value of reversalFileCode.
	 * @return the value of reversalFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalFileCode
     */
    public Long getReversalFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(51, 54)));
    }
    	
    /**
     * Set the value of reversalFileCode.
	 * @param value the new value of reversalFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReversalFileCode
     */
    public void setReversalFileCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("reversalFileCode", 3, 0, value);
        replaceBytes(51, 54, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of sourceOfTrxCode.
	 * @return the value of sourceOfTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSourceOfTrxCode
     */
    public String getSourceOfTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(54, 55)).trim();
    }
    	
    /**
     * Set the value of sourceOfTrxCode.
	 * @param value the new value of sourceOfTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSourceOfTrxCode
     */
    public void setSourceOfTrxCode(String value)
        throws CopyObjectException
    {
        validateString("sourceOfTrxCode", 1, value);
        replaceBytes(54, 55, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of trxAmount.
	 * @return the value of trxAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxAmount
     */
    public Double getTrxAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(55, 61)));
    }
    	
    /**
     * Set the value of trxAmount.
	 * @param value the new value of trxAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxAmount
     */
    public void setTrxAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("trxAmount", 6, 2, value);
        replaceBytes(55, 61, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of adminSequenceNo.
	 * @return the value of adminSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdminSequenceNo
     */
    public Long getAdminSequenceNo()
    {
        return new Long(convertFromHost(Converter.SPACKED, 6, 0, getBytes(61, 67)));
    }
    	
    /**
     * Set the value of adminSequenceNo.
	 * @param value the new value of adminSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdminSequenceNo
     */
    public void setAdminSequenceNo(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("adminSequenceNo", 6, 0, value);
        replaceBytes(61, 67, convertToHost(Converter.SPACKED, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of coverageSequenceNo.
	 * @return the value of coverageSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageSequenceNo
     */
    public String getCoverageSequenceNo()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(67, 69)).trim();
    }
    	
    /**
     * Set the value of coverageSequenceNo.
	 * @param value the new value of coverageSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCoverageSequenceNo
     */
    public void setCoverageSequenceNo(String value)
        throws CopyObjectException
    {
        validateString("coverageSequenceNo", 2, value);
        replaceBytes(67, 69, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of explodeIndicator.
	 * @return the value of explodeIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExplodeIndicator
     */
    public String getExplodeIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(69, 70)).trim();
    }
    	
    /**
     * Set the value of explodeIndicator.
	 * @param value the new value of explodeIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExplodeIndicator
     */
    public void setExplodeIndicator(String value)
        throws CopyObjectException
    {
        validateString("explodeIndicator", 1, value);
        replaceBytes(69, 70, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "OperId", detailList);
        addDetail(prefix, "TermId", detailList);
        addDetail(prefix, "OriginatorCode", detailList);
        addDetail(prefix, "OnlineDeletedRevisedInd", detailList);
        addDetail(prefix, "SortClassCode", detailList);
        addDetail(prefix, "SortSequence", detailList);
        addDetail(prefix, "SortDate", detailList);
        addDetail(prefix, "FileCode", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "SystemSourceCode", detailList);
        addDetail(prefix, "ReversalCode", detailList);
        addDetail(prefix, "ReversalDate", detailList);
        addDetail(prefix, "ReversalFileCode", detailList);
        addDetail(prefix, "SourceOfTrxCode", detailList);
        addDetail(prefix, "TrxAmount", detailList);
        addDetail(prefix, "AdminSequenceNo", detailList);
        addDetail(prefix, "CoverageSequenceNo", detailList);
        addDetail(prefix, "ExplodeIndicator", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("OperId", getOperId());
        builder.append("TermId", getTermId());
        builder.append("OriginatorCode", getOriginatorCode());
        builder.append("OnlineDeletedRevisedInd", getOnlineDeletedRevisedInd());
        builder.append("SortClassCode", getSortClassCode());
        builder.append("SortSequence", getSortSequence());
        builder.append("SortDate", getSortDate());
        builder.append("FileCode", getFileCode());
        builder.append("ProcessDate", getProcessDate());
        builder.append("SystemSourceCode", getSystemSourceCode());
        builder.append("ReversalCode", getReversalCode());
        builder.append("ReversalDate", getReversalDate());
        builder.append("ReversalFileCode", getReversalFileCode());
        builder.append("SourceOfTrxCode", getSourceOfTrxCode());
        builder.append("TrxAmount", getTrxAmount());
        builder.append("AdminSequenceNo", getAdminSequenceNo());
        builder.append("CoverageSequenceNo", getCoverageSequenceNo());
        builder.append("ExplodeIndicator", getExplodeIndicator());
        return builder.toString();
	}
}
