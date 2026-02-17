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

import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;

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
 *  Copy Object class that represents copybook CXGDOPG1.
 */
public class ProducerGroupRecordsProducerGroupsProducerRecordCopyObject
    extends CopyObject 
    implements ProducerGroupRecordsProducerGroupsProducerRecord 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerGroupRecordsProducerGroupsProducerRecordCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerGroupRecordsProducerGroupsProducerRecordCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[153];
        try {
            setProdRecCompanyCode("");
            setProdRecPolicyNumber("");
            setProdRecProdGroupCode("");
            setProdRecTerminationDate(null);
            setProdRecAgentRoleCode("");
            setProdRecAgentId("");
            setProdRecAgentProfile("");
            setProdRecAgentName("");
            setProdRecLastChgOper("");
            setProdRecLastChgDate(null);
            setProdRecEffectiveDate(null);
            setProdRecCommSplit1st(new Double(0.0));
            setProdRecCommSplitRen(new Double(0.0));
            setProdRecProdSplit1st(new Double(0.0));
            setProdRecProdSplitRen(new Double(0.0));
            setProdRecHierarchyOrInd("");
            setProdRecRegionNumber("");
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
	 * Create a ProducerGroupRecordsProducerGroupsProducerRecordCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerGroupRecordsProducerGroupsProducerRecordCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 153)
            throw new CopyObjectException("Invalid length for ProducerGroupRecordsProducerGroupsProducerRecord copybook, length must be less than 153 but length is " + copybookData.length);
               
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
		return "CXGDOPG1";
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
    public boolean isProducerGroupRecordsProducerGroupsProducerRecordPopulated()
        throws CopyObjectException
    {
        if (getProdRecCompanyCode().trim().length() != 0)
            return true;
        if (getProdRecPolicyNumber().trim().length() != 0)
            return true;
        if (getProdRecProdGroupCode().trim().length() != 0)
            return true;
        if (getProdRecTerminationDate() != null)
            return true;
        if (getProdRecAgentRoleCode().trim().length() != 0)
            return true;
        if (getProdRecAgentId().trim().length() != 0)
            return true;
        if (getProdRecAgentProfile().trim().length() != 0)
            return true;
        if (getProdRecAgentName().trim().length() != 0)
            return true;
        if (getProdRecLastChgOper().trim().length() != 0)
            return true;
        if (getProdRecLastChgDate() != null)
            return true;
        if (getProdRecEffectiveDate() != null)
            return true;
        if (getProdRecCommSplit1st().doubleValue() != 0.0)
            return true;
        if (getProdRecCommSplitRen().doubleValue() != 0.0)
            return true;
        if (getProdRecProdSplit1st().doubleValue() != 0.0)
            return true;
        if (getProdRecProdSplitRen().doubleValue() != 0.0)
            return true;
        if (getProdRecHierarchyOrInd().trim().length() != 0)
            return true;
        if (getProdRecRegionNumber().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of prodRecCompanyCode.
	 * @return the value of prodRecCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecCompanyCode
     */
    public String getProdRecCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of prodRecCompanyCode.
	 * @param value the new value of prodRecCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecCompanyCode
     */
    public void setProdRecCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("prodRecCompanyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of prodRecPolicyNumber.
	 * @return the value of prodRecPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecPolicyNumber
     */
    public String getProdRecPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3, 18)).trim();
    }
    	
    /**
     * Set the value of prodRecPolicyNumber.
	 * @param value the new value of prodRecPolicyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecPolicyNumber
     */
    public void setProdRecPolicyNumber(String value)
        throws CopyObjectException
    {
        validateString("prodRecPolicyNumber", 15, value);
        replaceBytes(3, 18, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of prodRecProdGroupCode.
	 * @return the value of prodRecProdGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecProdGroupCode
     */
    public String getProdRecProdGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(18, 20)).trim();
    }
    	
    /**
     * Set the value of prodRecProdGroupCode.
	 * @param value the new value of prodRecProdGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecProdGroupCode
     */
    public void setProdRecProdGroupCode(String value)
        throws CopyObjectException
    {
        validateString("prodRecProdGroupCode", 2, value);
        replaceBytes(18, 20, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of prodRecTerminationDate.
	 * @return the value of prodRecTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecTerminationDate
     */
    public Date getProdRecTerminationDate()
    {
        return getDate(20, 28);
    }
    	
    /**
     * Set the value of prodRecTerminationDate.
	 * @param value the new value of prodRecTerminationDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecTerminationDate
     */
    public void setProdRecTerminationDate(Date value)
        throws CopyObjectException
    {
        setDate("prodRecTerminationDate", 20, 28, value);
    }
    
    /**
     * Get the value of prodRecAgentRoleCode.
	 * @return the value of prodRecAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecAgentRoleCode
     */
    public String getProdRecAgentRoleCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(28, 30)).trim();
    }
    	
    /**
     * Set the value of prodRecAgentRoleCode.
	 * @param value the new value of prodRecAgentRoleCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecAgentRoleCode
     */
    public void setProdRecAgentRoleCode(String value)
        throws CopyObjectException
    {
        validateString("prodRecAgentRoleCode", 2, value);
        replaceBytes(28, 30, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of prodRecAgentId.
	 * @return the value of prodRecAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecAgentId
     */
    public String getProdRecAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(30, 40)).trim();
    }
    	
    /**
     * Set the value of prodRecAgentId.
	 * @param value the new value of prodRecAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecAgentId
     */
    public void setProdRecAgentId(String value)
        throws CopyObjectException
    {
        validateString("prodRecAgentId", 10, value);
        replaceBytes(30, 40, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of prodRecAgentProfile.
	 * @return the value of prodRecAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecAgentProfile
     */
    public String getProdRecAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(40, 43)).trim();
    }
    	
    /**
     * Set the value of prodRecAgentProfile.
	 * @param value the new value of prodRecAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecAgentProfile
     */
    public void setProdRecAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("prodRecAgentProfile", 3, value);
        replaceBytes(40, 43, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of prodRecAgentName.
	 * @return the value of prodRecAgentName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecAgentName
     */
    public String getProdRecAgentName()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(43, 103)).trim();
    }
    	
    /**
     * Set the value of prodRecAgentName.
	 * @param value the new value of prodRecAgentName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecAgentName
     */
    public void setProdRecAgentName(String value)
        throws CopyObjectException
    {
        validateString("prodRecAgentName", 60, value);
        replaceBytes(43, 103, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of prodRecLastChgOper.
	 * @return the value of prodRecLastChgOper.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecLastChgOper
     */
    public String getProdRecLastChgOper()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(103, 111)).trim();
    }
    	
    /**
     * Set the value of prodRecLastChgOper.
	 * @param value the new value of prodRecLastChgOper.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecLastChgOper
     */
    public void setProdRecLastChgOper(String value)
        throws CopyObjectException
    {
        validateString("prodRecLastChgOper", 8, value);
        replaceBytes(103, 111, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of prodRecLastChgDate.
	 * @return the value of prodRecLastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecLastChgDate
     */
    public Date getProdRecLastChgDate()
    {
        return getDate(111, 119);
    }
    	
    /**
     * Set the value of prodRecLastChgDate.
	 * @param value the new value of prodRecLastChgDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecLastChgDate
     */
    public void setProdRecLastChgDate(Date value)
        throws CopyObjectException
    {
        setDate("prodRecLastChgDate", 111, 119, value);
    }
    
    /**
     * Get the value of prodRecEffectiveDate.
	 * @return the value of prodRecEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecEffectiveDate
     */
    public Date getProdRecEffectiveDate()
    {
        return getDate(119, 127);
    }
    	
    /**
     * Set the value of prodRecEffectiveDate.
	 * @param value the new value of prodRecEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecEffectiveDate
     */
    public void setProdRecEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("prodRecEffectiveDate", 119, 127, value);
    }
    
    /**
     * Get the value of prodRecCommSplit1st.
	 * @return the value of prodRecCommSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecCommSplit1st
     */
    public Double getProdRecCommSplit1st()
    {
        return new Double(convertFromHost(Converter.SNUMERIC, 5, 2, getBytes(127, 132)));
    }
    	
    /**
     * Set the value of prodRecCommSplit1st.
	 * @param value the new value of prodRecCommSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecCommSplit1st
     */
    public void setProdRecCommSplit1st(Double value)
        throws CopyObjectException
    {
        validateDouble("prodRecCommSplit1st", 5, 2, value);
        replaceBytes(127, 132, convertToHost(Converter.SNUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of prodRecCommSplitRen.
	 * @return the value of prodRecCommSplitRen.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecCommSplitRen
     */
    public Double getProdRecCommSplitRen()
    {
        return new Double(convertFromHost(Converter.SNUMERIC, 5, 2, getBytes(132, 137)));
    }
    	
    /**
     * Set the value of prodRecCommSplitRen.
	 * @param value the new value of prodRecCommSplitRen.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecCommSplitRen
     */
    public void setProdRecCommSplitRen(Double value)
        throws CopyObjectException
    {
        validateDouble("prodRecCommSplitRen", 5, 2, value);
        replaceBytes(132, 137, convertToHost(Converter.SNUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of prodRecProdSplit1st.
	 * @return the value of prodRecProdSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecProdSplit1st
     */
    public Double getProdRecProdSplit1st()
    {
        return new Double(convertFromHost(Converter.SNUMERIC, 5, 2, getBytes(137, 142)));
    }
    	
    /**
     * Set the value of prodRecProdSplit1st.
	 * @param value the new value of prodRecProdSplit1st.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecProdSplit1st
     */
    public void setProdRecProdSplit1st(Double value)
        throws CopyObjectException
    {
        validateDouble("prodRecProdSplit1st", 5, 2, value);
        replaceBytes(137, 142, convertToHost(Converter.SNUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of prodRecProdSplitRen.
	 * @return the value of prodRecProdSplitRen.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecProdSplitRen
     */
    public Double getProdRecProdSplitRen()
    {
        return new Double(convertFromHost(Converter.SNUMERIC, 5, 2, getBytes(142, 147)));
    }
    	
    /**
     * Set the value of prodRecProdSplitRen.
	 * @param value the new value of prodRecProdSplitRen.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecProdSplitRen
     */
    public void setProdRecProdSplitRen(Double value)
        throws CopyObjectException
    {
        validateDouble("prodRecProdSplitRen", 5, 2, value);
        replaceBytes(142, 147, convertToHost(Converter.SNUMERIC, 5, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of prodRecHierarchyOrInd.
	 * @return the value of prodRecHierarchyOrInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecHierarchyOrInd
     */
    public String getProdRecHierarchyOrInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(147, 148)).trim();
    }
    	
    /**
     * Set the value of prodRecHierarchyOrInd.
	 * @param value the new value of prodRecHierarchyOrInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecHierarchyOrInd
     */
    public void setProdRecHierarchyOrInd(String value)
        throws CopyObjectException
    {
        validateString("prodRecHierarchyOrInd", 1, value);
        replaceBytes(147, 148, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of prodRecRegionNumber.
	 * @return the value of prodRecRegionNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProdRecRegionNumber
     */
    public String getProdRecRegionNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 5, 0, getBytes(148, 153)).trim();
    }
    	
    /**
     * Set the value of prodRecRegionNumber.
	 * @param value the new value of prodRecRegionNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProdRecRegionNumber
     */
    public void setProdRecRegionNumber(String value)
        throws CopyObjectException
    {
        validateString("prodRecRegionNumber", 5, value);
        replaceBytes(148, 153, convertToHost(Converter.ALPHANUM, 5, 0, value));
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
        addDetail(prefix, "ProdRecCompanyCode", detailList);
        addDetail(prefix, "ProdRecPolicyNumber", detailList);
        addDetail(prefix, "ProdRecProdGroupCode", detailList);
        addDetail(prefix, "ProdRecTerminationDate", detailList);
        addDetail(prefix, "ProdRecAgentRoleCode", detailList);
        addDetail(prefix, "ProdRecAgentId", detailList);
        addDetail(prefix, "ProdRecAgentProfile", detailList);
        addDetail(prefix, "ProdRecAgentName", detailList);
        addDetail(prefix, "ProdRecLastChgOper", detailList);
        addDetail(prefix, "ProdRecLastChgDate", detailList);
        addDetail(prefix, "ProdRecEffectiveDate", detailList);
        addDetail(prefix, "ProdRecCommSplit1st", detailList);
        addDetail(prefix, "ProdRecCommSplitRen", detailList);
        addDetail(prefix, "ProdRecProdSplit1st", detailList);
        addDetail(prefix, "ProdRecProdSplitRen", detailList);
        addDetail(prefix, "ProdRecHierarchyOrInd", detailList);
        addDetail(prefix, "ProdRecRegionNumber", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("ProdRecCompanyCode", getProdRecCompanyCode());
        builder.append("ProdRecPolicyNumber", getProdRecPolicyNumber());
        builder.append("ProdRecProdGroupCode", getProdRecProdGroupCode());
        builder.append("ProdRecTerminationDate", getProdRecTerminationDate());
        builder.append("ProdRecAgentRoleCode", getProdRecAgentRoleCode());
        builder.append("ProdRecAgentId", getProdRecAgentId());
        builder.append("ProdRecAgentProfile", getProdRecAgentProfile());
        builder.append("ProdRecAgentName", getProdRecAgentName());
        builder.append("ProdRecLastChgOper", getProdRecLastChgOper());
        builder.append("ProdRecLastChgDate", getProdRecLastChgDate());
        builder.append("ProdRecEffectiveDate", getProdRecEffectiveDate());
        builder.append("ProdRecCommSplit1st", getProdRecCommSplit1st());
        builder.append("ProdRecCommSplitRen", getProdRecCommSplitRen());
        builder.append("ProdRecProdSplit1st", getProdRecProdSplit1st());
        builder.append("ProdRecProdSplitRen", getProdRecProdSplitRen());
        builder.append("ProdRecHierarchyOrInd", getProdRecHierarchyOrInd());
        builder.append("ProdRecRegionNumber", getProdRecRegionNumber());
        return builder.toString();
	}
}
