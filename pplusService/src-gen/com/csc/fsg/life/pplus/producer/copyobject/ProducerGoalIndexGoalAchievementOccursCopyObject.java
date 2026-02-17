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

import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndexGoalAchievementOccurs;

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
 *  Copy Object class that represents copybook CXGDOGOX.
 */
public class ProducerGoalIndexGoalAchievementOccursCopyObject
    extends CopyObject 
    implements ProducerGoalIndexGoalAchievementOccurs 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default ProducerGoalIndexGoalAchievementOccursCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public ProducerGoalIndexGoalAchievementOccursCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[140];
        try {
            setCompanyCode("");
            setGoalType("");
            setGoalLevel("");
            setMstrAgentId("");
            setAgentId("");
            setAgentProfile("");
            setAgencyId("");
            setTargetDate(null);
            setBeginDate(null);
            setGoalAmount(new Double(0.0));
            setActualAmount(new Double(0.0));
            setStatusDate(null);
            setAchievementDate(null);
            setLastChangeOperator("");
            setLastChangeDate(null);
            setTimeStamp("");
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
            setGoalType(getDefaultString("goalType", ProducerGoalIndexGoalAchievementOccurs.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a ProducerGoalIndexGoalAchievementOccursCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public ProducerGoalIndexGoalAchievementOccursCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 140)
            throw new CopyObjectException("Invalid length for ProducerGoalIndexGoalAchievementOccurs copybook, length must be less than 140 but length is " + copybookData.length);
               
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
		return "CXGDOGOX";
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
    public boolean isProducerGoalIndexGoalAchievementOccursPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getGoalType().trim().length() != 0)
            return true;
        if (getGoalLevel().trim().length() != 0)
            return true;
        if (getMstrAgentId().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getAgentProfile().trim().length() != 0)
            return true;
        if (getAgencyId().trim().length() != 0)
            return true;
        if (getTargetDate() != null)
            return true;
        if (getBeginDate() != null)
            return true;
        if (getGoalAmount().doubleValue() != 0.0)
            return true;
        if (getActualAmount().doubleValue() != 0.0)
            return true;
        if (getStatusDate() != null)
            return true;
        if (getAchievementDate() != null)
            return true;
        if (getLastChangeOperator().trim().length() != 0)
            return true;
        if (getLastChangeDate() != null)
            return true;
        if (getTimeStamp().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("companyCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of goalType.
	 * @return the value of goalType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGoalType
     */
    public String getGoalType()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
    }
    	
    /**
     * Set the value of goalType.
	 * @param value the new value of goalType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGoalType
     */
    public void setGoalType(String value)
        throws CopyObjectException
    {
        validateString("goalType", 10, value);
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of goalLevel.
	 * @return the value of goalLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGoalLevel
     */
    public String getGoalLevel()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(13, 15)).trim();
    }
    	
    /**
     * Set the value of goalLevel.
	 * @param value the new value of goalLevel.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGoalLevel
     */
    public void setGoalLevel(String value)
        throws CopyObjectException
    {
        validateString("goalLevel", 2, value);
        replaceBytes(13, 15, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of mstrAgentId.
	 * @return the value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMstrAgentId
     */
    public String getMstrAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(15, 25)).trim();
    }
    	
    /**
     * Set the value of mstrAgentId.
	 * @param value the new value of mstrAgentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMstrAgentId
     */
    public void setMstrAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("mstrAgentId", 10, value);
        replaceBytes(15, 25, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(25, 35)).trim();
    }
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentId
     */
    public void setAgentId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("agentId", 10, value);
        replaceBytes(25, 35, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(35, 38)).trim();
    }
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("agentProfile", 3, value);
        replaceBytes(35, 38, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of agencyId.
	 * @return the value of agencyId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyId
     */
    public String getAgencyId()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(38, 44)).trim();
    }
    	
    /**
     * Set the value of agencyId.
	 * @param value the new value of agencyId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyId
     */
    public void setAgencyId(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("agencyId", 6, value);
        replaceBytes(38, 44, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of targetDate.
	 * @return the value of targetDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTargetDate
     */
    public Date getTargetDate()
    {
        return getDate(44, 52);
    }
    	
    /**
     * Set the value of targetDate.
	 * @param value the new value of targetDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTargetDate
     */
    public void setTargetDate(Date value)
        throws CopyObjectException
    {
        setDate("targetDate", 44, 52, value);
    }
    
    /**
     * Get the value of beginDate.
	 * @return the value of beginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBeginDate
     */
    public Date getBeginDate()
    {
        return getDate(52, 60);
    }
    	
    /**
     * Set the value of beginDate.
	 * @param value the new value of beginDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBeginDate
     */
    public void setBeginDate(Date value)
        throws CopyObjectException
    {
        setDate("beginDate", 52, 60, value);
    }
    
    /**
     * Get the value of goalAmount.
	 * @return the value of goalAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGoalAmount
     */
    public Double getGoalAmount()
    {
        return new Double(convertFromHost(Converter.SNUMERIC, 11, 2, getBytes(60, 71)));
    }
    	
    /**
     * Set the value of goalAmount.
	 * @param value the new value of goalAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGoalAmount
     */
    public void setGoalAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("goalAmount", 11, 2, value);
        replaceBytes(60, 71, convertToHost(Converter.SNUMERIC, 11, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of actualAmount.
	 * @return the value of actualAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setActualAmount
     */
    public Double getActualAmount()
    {
        return new Double(convertFromHost(Converter.SNUMERIC, 11, 2, getBytes(71, 82)));
    }
    	
    /**
     * Set the value of actualAmount.
	 * @param value the new value of actualAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getActualAmount
     */
    public void setActualAmount(Double value)
        throws CopyObjectException
    {
        validateDouble("actualAmount", 11, 2, value);
        replaceBytes(71, 82, convertToHost(Converter.SNUMERIC, 11, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of statusDate.
	 * @return the value of statusDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatusDate
     */
    public Date getStatusDate()
    {
        return getDate(82, 90);
    }
    	
    /**
     * Set the value of statusDate.
	 * @param value the new value of statusDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatusDate
     */
    public void setStatusDate(Date value)
        throws CopyObjectException
    {
        setDate("statusDate", 82, 90, value);
    }
    
    /**
     * Get the value of achievementDate.
	 * @return the value of achievementDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementDate
     */
    public Date getAchievementDate()
    {
        return getDate(90, 98);
    }
    	
    /**
     * Set the value of achievementDate.
	 * @param value the new value of achievementDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementDate
     */
    public void setAchievementDate(Date value)
        throws CopyObjectException
    {
        setDate("achievementDate", 90, 98, value);
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(98, 106)).trim();
    }
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("lastChangeOperator", 8, value);
        replaceBytes(98, 106, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(106, 114);
    }
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value)
        throws CopyObjectException
    {
        setDate("lastChangeDate", 106, 114, value);
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(114, 140)).trim();
    }
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value)
        throws CopyObjectException
    {
        validateString("timeStamp", 26, value);
        replaceBytes(114, 140, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("goalType", getGoalType(), e);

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
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "GoalType", detailList);
        addDetail(prefix, "GoalLevel", detailList);
        addDetail(prefix, "MstrAgentId", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "AgencyId", detailList);
        addDetail(prefix, "TargetDate", detailList);
        addDetail(prefix, "BeginDate", detailList);
        addDetail(prefix, "GoalAmount", detailList);
        addDetail(prefix, "ActualAmount", detailList);
        addDetail(prefix, "StatusDate", detailList);
        addDetail(prefix, "AchievementDate", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "TimeStamp", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("CompanyCode", getCompanyCode());
        builder.append("GoalType", getGoalType());
        builder.append("GoalLevel", getGoalLevel());
        builder.append("MstrAgentId", getMstrAgentId());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("AgencyId", getAgencyId());
        builder.append("TargetDate", getTargetDate());
        builder.append("BeginDate", getBeginDate());
        builder.append("GoalAmount", getGoalAmount());
        builder.append("ActualAmount", getActualAmount());
        builder.append("StatusDate", getStatusDate());
        builder.append("AchievementDate", getAchievementDate());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
