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

import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;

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
 *  Copy Object class that represents copybook CXGUOAP1.
 */
public class AgentPersonalAgentPlanCopyObject
    extends CopyObject 
    implements AgentPersonalAgentPlan 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default AgentPersonalAgentPlanCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public AgentPersonalAgentPlanCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[28];
        setPlanCode("");
        setLastChangeOperator("");
        setLastChangeDate(null);
        setCommissionOptInd1("");
        setCommissionOptInd2("");
        setCommissionOptInd3("");
        setCommissionOptInd4("");
        setCommissionOptInd5("");
        setCommissionOptInd6("");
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
        setPlanCode(getDefaultString("planCode", AgentPersonalAgentPlan.class));
        setCommissionOptInd1(getDefaultString("commissionOptInd1", AgentPersonalAgentPlan.class));
        setCommissionOptInd2(getDefaultString("commissionOptInd2", AgentPersonalAgentPlan.class));
        setCommissionOptInd3(getDefaultString("commissionOptInd3", AgentPersonalAgentPlan.class));
        setCommissionOptInd4(getDefaultString("commissionOptInd4", AgentPersonalAgentPlan.class));
        setCommissionOptInd5(getDefaultString("commissionOptInd5", AgentPersonalAgentPlan.class));
        setCommissionOptInd6(getDefaultString("commissionOptInd6", AgentPersonalAgentPlan.class));

        initialized = true;
    }

    /**
	 * Create a AgentPersonalAgentPlanCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public AgentPersonalAgentPlanCopyObject(UserContext userContext, byte[] copybookData) 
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
            throw new CopyObjectException("Invalid length for AgentPersonalAgentPlan copybook, length must be less than 28 but length is " + copybookData.length);
               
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
		return "CXGUOAP1";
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
    public boolean isAgentPersonalAgentPlanPopulated()
        throws CopyObjectException
    {
        if (getPlanCode().trim().length() != 0)
            return true;
        if (getLastChangeOperator().trim().length() != 0)
            return true;
        if (getLastChangeDate() != null)
            return true;
        if (getCommissionOptInd1().trim().length() != 0)
            return true;
        if (getCommissionOptInd2().trim().length() != 0)
            return true;
        if (getCommissionOptInd3().trim().length() != 0)
            return true;
        if (getCommissionOptInd4().trim().length() != 0)
            return true;
        if (getCommissionOptInd5().trim().length() != 0)
            return true;
        if (getCommissionOptInd6().trim().length() != 0)
            return true;
        return false;
    }
    
    /**
     * Get the value of planCode.
	 * @return the value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanCode
     */
    public String getPlanCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(0, 6)).trim();
    }
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value)
        throws CopyObjectException
    {
        validateString("planCode", 6, value);
        replaceBytes(0, 6, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of lastChangeOperator.
	 * @return the value of lastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeOperator
     */
    public String getLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(6, 14)).trim();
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
        replaceBytes(6, 14, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of lastChangeDate.
	 * @return the value of lastChangeDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLastChangeDate
     */
    public Date getLastChangeDate()
    {
        return getDate(14, 22);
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
        setDate("lastChangeDate", 14, 22, value);
    }
    
    /**
     * Get the value of commissionOptInd1.
	 * @return the value of commissionOptInd1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptInd1
     */
    public String getCommissionOptInd1()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(22, 23)).trim();
    }
    	
    /**
     * Set the value of commissionOptInd1.
	 * @param value the new value of commissionOptInd1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionOptInd1
     */
    public void setCommissionOptInd1(String value)
        throws CopyObjectException
    {
        validateString("commissionOptInd1", 1, value);
        replaceBytes(22, 23, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionOptInd2.
	 * @return the value of commissionOptInd2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptInd2
     */
    public String getCommissionOptInd2()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(23, 24)).trim();
    }
    	
    /**
     * Set the value of commissionOptInd2.
	 * @param value the new value of commissionOptInd2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionOptInd2
     */
    public void setCommissionOptInd2(String value)
        throws CopyObjectException
    {
        validateString("commissionOptInd2", 1, value);
        replaceBytes(23, 24, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionOptInd3.
	 * @return the value of commissionOptInd3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptInd3
     */
    public String getCommissionOptInd3()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(24, 25)).trim();
    }
    	
    /**
     * Set the value of commissionOptInd3.
	 * @param value the new value of commissionOptInd3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionOptInd3
     */
    public void setCommissionOptInd3(String value)
        throws CopyObjectException
    {
        validateString("commissionOptInd3", 1, value);
        replaceBytes(24, 25, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionOptInd4.
	 * @return the value of commissionOptInd4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptInd4
     */
    public String getCommissionOptInd4()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(25, 26)).trim();
    }
    	
    /**
     * Set the value of commissionOptInd4.
	 * @param value the new value of commissionOptInd4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionOptInd4
     */
    public void setCommissionOptInd4(String value)
        throws CopyObjectException
    {
        validateString("commissionOptInd4", 1, value);
        replaceBytes(25, 26, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionOptInd5.
	 * @return the value of commissionOptInd5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptInd5
     */
    public String getCommissionOptInd5()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(26, 27)).trim();
    }
    	
    /**
     * Set the value of commissionOptInd5.
	 * @param value the new value of commissionOptInd5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionOptInd5
     */
    public void setCommissionOptInd5(String value)
        throws CopyObjectException
    {
        validateString("commissionOptInd5", 1, value);
        replaceBytes(26, 27, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionOptInd6.
	 * @return the value of commissionOptInd6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptInd6
     */
    public String getCommissionOptInd6()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(27, 28)).trim();
    }
    	
    /**
     * Set the value of commissionOptInd6.
	 * @param value the new value of commissionOptInd6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionOptInd6
     */
    public void setCommissionOptInd6(String value)
        throws CopyObjectException
    {
        validateString("commissionOptInd6", 1, value);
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

		validateField("planCode", getPlanCode(), e);
		validateField("commissionOptInd1", getCommissionOptInd1(), e);
		validateField("commissionOptInd2", getCommissionOptInd2(), e);
		validateField("commissionOptInd3", getCommissionOptInd3(), e);
		validateField("commissionOptInd4", getCommissionOptInd4(), e);
		validateField("commissionOptInd5", getCommissionOptInd5(), e);
		validateField("commissionOptInd6", getCommissionOptInd6(), e);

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
        addDetail(prefix, "PlanCode", detailList);
        addDetail(prefix, "LastChangeOperator", detailList);
        addDetail(prefix, "LastChangeDate", detailList);
        addDetail(prefix, "CommissionOptInd1", detailList);
        addDetail(prefix, "CommissionOptInd2", detailList);
        addDetail(prefix, "CommissionOptInd3", detailList);
        addDetail(prefix, "CommissionOptInd4", detailList);
        addDetail(prefix, "CommissionOptInd5", detailList);
        addDetail(prefix, "CommissionOptInd6", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("PlanCode", getPlanCode());
        builder.append("LastChangeOperator", getLastChangeOperator());
        builder.append("LastChangeDate", getLastChangeDate());
        builder.append("CommissionOptInd1", getCommissionOptInd1());
        builder.append("CommissionOptInd2", getCommissionOptInd2());
        builder.append("CommissionOptInd3", getCommissionOptInd3());
        builder.append("CommissionOptInd4", getCommissionOptInd4());
        builder.append("CommissionOptInd5", getCommissionOptInd5());
        builder.append("CommissionOptInd6", getCommissionOptInd6());
        return builder.toString();
	}
}
