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

import com.csc.fsg.life.pplus.office.bo.MassSupProdChangeTransactionInformation;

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
public class MassSupProdChangeTransactionInformationCopyObject
    extends CopyObject 
    implements MassSupProdChangeTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default MassSupProdChangeTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MassSupProdChangeTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[165];
        setAgencyNumber("");
        setRegionCode("");
        setContractType("");
        setProfileSelect("");
        setOldSuperiorId("");
        setOldSuperiorProfile("");
        setNewSuperiorId("");
        setNewSuperiorProfile("");
        setReplacementInd("");
        setProcessDate(null);
        setComment("");
        setSubordinateId("");
        setSubordinateProfile("");
        replaceBytes(115, 165, convertToHost(Converter.ALPHANUM, 50, 0, ""));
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
        setRegionCode(getDefaultString("regionCode", MassSupProdChangeTransactionInformation.class));
        setContractType(getDefaultString("contractType", MassSupProdChangeTransactionInformation.class));
        setReplacementInd(getDefaultString("replacementInd", MassSupProdChangeTransactionInformation.class));

        initialized = true;
    }

    /**
	 * Create a MassSupProdChangeTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MassSupProdChangeTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 165)
            throw new CopyObjectException("Invalid length for MassSupProdChangeTransactionInformation copybook, length must be less than 165 but length is " + copybookData.length);
               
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
     * Get the value of agencyNumber.
	 * @return the value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyNumber
     */
    public String getAgencyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(0, 6)).trim();
    }
    	
    /**
     * Set the value of agencyNumber.
	 * @param value the new value of agencyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyNumber
     */
    public void setAgencyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyNumber", 6, value);
        replaceBytes(0, 6, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of regionCode.
	 * @return the value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRegionCode
     */
    public String getRegionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(6, 8)).trim();
    }
    	
    /**
     * Set the value of regionCode.
	 * @param value the new value of regionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRegionCode
     */
    public void setRegionCode(String value)
        throws CopyObjectException
    {
        validateString("regionCode", 2, value);
        replaceBytes(6, 8, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of contractType.
	 * @return the value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setContractType
     */
    public String getContractType()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(8, 14)).trim();
    }
    	
    /**
     * Set the value of contractType.
	 * @param value the new value of contractType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getContractType
     */
    public void setContractType(String value)
        throws CopyObjectException
    {
        validateString("contractType", 6, value);
        replaceBytes(8, 14, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of profileSelect.
	 * @return the value of profileSelect.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProfileSelect
     */
    public String getProfileSelect()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(14, 17)).trim();
    }
    	
    /**
     * Set the value of profileSelect.
	 * @param value the new value of profileSelect.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProfileSelect
     */
    public void setProfileSelect(String value)
        throws CopyObjectException
    {
        validateString("profileSelect", 3, value);
        replaceBytes(14, 17, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of oldSuperiorId.
	 * @return the value of oldSuperiorId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldSuperiorId
     */
    public String getOldSuperiorId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(17, 27)).trim();
    }
    	
    /**
     * Set the value of oldSuperiorId.
	 * @param value the new value of oldSuperiorId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldSuperiorId
     */
    public void setOldSuperiorId(String value)
        throws CopyObjectException
    {
        validateString("oldSuperiorId", 10, value);
        replaceBytes(17, 27, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of oldSuperiorProfile.
	 * @return the value of oldSuperiorProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOldSuperiorProfile
     */
    public String getOldSuperiorProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(27, 30)).trim();
    }
    	
    /**
     * Set the value of oldSuperiorProfile.
	 * @param value the new value of oldSuperiorProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOldSuperiorProfile
     */
    public void setOldSuperiorProfile(String value)
        throws CopyObjectException
    {
        validateString("oldSuperiorProfile", 3, value);
        replaceBytes(27, 30, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of newSuperiorId.
	 * @return the value of newSuperiorId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewSuperiorId
     */
    public String getNewSuperiorId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(30, 40)).trim();
    }
    	
    /**
     * Set the value of newSuperiorId.
	 * @param value the new value of newSuperiorId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewSuperiorId
     */
    public void setNewSuperiorId(String value)
        throws CopyObjectException
    {
        validateString("newSuperiorId", 10, value);
        replaceBytes(30, 40, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of newSuperiorProfile.
	 * @return the value of newSuperiorProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNewSuperiorProfile
     */
    public String getNewSuperiorProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(40, 43)).trim();
    }
    	
    /**
     * Set the value of newSuperiorProfile.
	 * @param value the new value of newSuperiorProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNewSuperiorProfile
     */
    public void setNewSuperiorProfile(String value)
        throws CopyObjectException
    {
        validateString("newSuperiorProfile", 3, value);
        replaceBytes(40, 43, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of replacementInd.
	 * @return the value of replacementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReplacementInd
     */
    public String getReplacementInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(43, 44)).trim();
    }
    	
    /**
     * Set the value of replacementInd.
	 * @param value the new value of replacementInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getReplacementInd
     */
    public void setReplacementInd(String value)
        throws CopyObjectException
    {
        validateString("replacementInd", 1, value);
        replaceBytes(43, 44, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(44, 52);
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
        setDate("processDate", 44, 52, value);
    }
    
    /**
     * Get the value of comment.
	 * @return the value of comment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setComment
     */
    public String getComment()
    {
        return convertFromHost(Converter.ALPHANUM, 50, 0, getBytes(52, 102)).trim();
    }
    	
    /**
     * Set the value of comment.
	 * @param value the new value of comment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getComment
     */
    public void setComment(String value)
        throws CopyObjectException
    {
        validateString("comment", 50, value);
        replaceBytes(52, 102, convertToHost(Converter.ALPHANUM, 50, 0, value));
    }
    
    /**
     * Get the value of subordinateId.
	 * @return the value of subordinateId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubordinateId
     */
    public String getSubordinateId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(102, 112)).trim();
    }
    	
    /**
     * Set the value of subordinateId.
	 * @param value the new value of subordinateId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubordinateId
     */
    public void setSubordinateId(String value)
        throws CopyObjectException
    {
        validateString("subordinateId", 10, value);
        replaceBytes(102, 112, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of subordinateProfile.
	 * @return the value of subordinateProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSubordinateProfile
     */
    public String getSubordinateProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(112, 115)).trim();
    }
    	
    /**
     * Set the value of subordinateProfile.
	 * @param value the new value of subordinateProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSubordinateProfile
     */
    public void setSubordinateProfile(String value)
        throws CopyObjectException
    {
        validateString("subordinateProfile", 3, value);
        replaceBytes(112, 115, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("regionCode", getRegionCode(), e);
		validateField("contractType", getContractType(), e);
		validateField("replacementInd", getReplacementInd(), e);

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
        addDetail(prefix, "AgencyNumber", detailList);
        addDetail(prefix, "RegionCode", detailList);
        addDetail(prefix, "ContractType", detailList);
        addDetail(prefix, "ProfileSelect", detailList);
        addDetail(prefix, "OldSuperiorId", detailList);
        addDetail(prefix, "OldSuperiorProfile", detailList);
        addDetail(prefix, "NewSuperiorId", detailList);
        addDetail(prefix, "NewSuperiorProfile", detailList);
        addDetail(prefix, "ReplacementInd", detailList);
        addDetail(prefix, "ProcessDate", detailList);
        addDetail(prefix, "Comment", detailList);
        addDetail(prefix, "SubordinateId", detailList);
        addDetail(prefix, "SubordinateProfile", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("AgencyNumber", getAgencyNumber());
        builder.append("RegionCode", getRegionCode());
        builder.append("ContractType", getContractType());
        builder.append("ProfileSelect", getProfileSelect());
        builder.append("OldSuperiorId", getOldSuperiorId());
        builder.append("OldSuperiorProfile", getOldSuperiorProfile());
        builder.append("NewSuperiorId", getNewSuperiorId());
        builder.append("NewSuperiorProfile", getNewSuperiorProfile());
        builder.append("ReplacementInd", getReplacementInd());
        builder.append("ProcessDate", getProcessDate());
        builder.append("Comment", getComment());
        builder.append("SubordinateId", getSubordinateId());
        builder.append("SubordinateProfile", getSubordinateProfile());
        return builder.toString();
	}
}
