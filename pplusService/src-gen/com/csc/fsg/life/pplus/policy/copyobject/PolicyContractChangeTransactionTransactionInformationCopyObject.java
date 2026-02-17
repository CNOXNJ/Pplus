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

import com.csc.fsg.life.pplus.policy.bo.PolicyContractChangeTransactionTransactionInformation;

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
 *  Copy Object class that represents copybook CIULOLC1.
 */
public class PolicyContractChangeTransactionTransactionInformationCopyObject
    extends CopyObject 
    implements PolicyContractChangeTransactionTransactionInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PolicyContractChangeTransactionTransactionInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PolicyContractChangeTransactionTransactionInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[117];
        try {
            setLineOfBusinessCode("");
            setMarketGroupCode("");
            setServicingAgencyCode("");
            setServicingAgent("");
            setServicingAgentProfile("");
            setIssueState("");
            setQualificationCode("");
            setGroupIndCode("");
            setPensionCode("");
            setParticipationCode("");
            setCpmCounter(new Long(0));
            setResidentState("");
            setIssueCounty("");
            setStatutoryCompanyCode("");
            setNumberOfLives(new Long(0));
            setInsuredLastName("");
            setNameChangeSw("");
            replaceBytes(87, 117, convertToHost(Converter.ALPHANUM, 30, 0, ""));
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
	 * Create a PolicyContractChangeTransactionTransactionInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PolicyContractChangeTransactionTransactionInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 117)
            throw new CopyObjectException("Invalid length for PolicyContractChangeTransactionTransactionInformation copybook, length must be less than 117 but length is " + copybookData.length);
               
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
		return "CIULOLC1";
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
     * Get the value of lineOfBusinessCode.
	 * @return the value of lineOfBusinessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLineOfBusinessCode
     */
    public String getLineOfBusinessCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(0, 3)).trim();
    }
    	
    /**
     * Set the value of lineOfBusinessCode.
	 * @param value the new value of lineOfBusinessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLineOfBusinessCode
     */
    public void setLineOfBusinessCode(String value)
        throws CopyObjectException
    {
        validateString("lineOfBusinessCode", 3, value);
        replaceBytes(0, 3, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of marketGroupCode.
	 * @return the value of marketGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMarketGroupCode
     */
    public String getMarketGroupCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(3, 7)).trim();
    }
    	
    /**
     * Set the value of marketGroupCode.
	 * @param value the new value of marketGroupCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMarketGroupCode
     */
    public void setMarketGroupCode(String value)
        throws CopyObjectException
    {
        validateString("marketGroupCode", 4, value);
        replaceBytes(3, 7, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of servicingAgencyCode.
	 * @return the value of servicingAgencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgencyCode
     */
    public String getServicingAgencyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(7, 13)).trim();
    }
    	
    /**
     * Set the value of servicingAgencyCode.
	 * @param value the new value of servicingAgencyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgencyCode
     */
    public void setServicingAgencyCode(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 6);
        validateString("servicingAgencyCode", 6, value);
        replaceBytes(7, 13, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of servicingAgent.
	 * @return the value of servicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgent
     */
    public String getServicingAgent()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(13, 23)).trim();
    }
    	
    /**
     * Set the value of servicingAgent.
	 * @param value the new value of servicingAgent.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgent
     */
    public void setServicingAgent(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 10);
        validateString("servicingAgent", 10, value);
        replaceBytes(13, 23, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of servicingAgentProfile.
	 * @return the value of servicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setServicingAgentProfile
     */
    public String getServicingAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(23, 26)).trim();
    }
    	
    /**
     * Set the value of servicingAgentProfile.
	 * @param value the new value of servicingAgentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getServicingAgentProfile
     */
    public void setServicingAgentProfile(String value)
        throws CopyObjectException
    {
        validateString("servicingAgentProfile", 3, value);
        replaceBytes(23, 26, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of issueState.
	 * @return the value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueState
     */
    public String getIssueState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(26, 29)).trim();
    }
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueState
     */
    public void setIssueState(String value)
        throws CopyObjectException
    {
        validateString("issueState", 3, value);
        replaceBytes(26, 29, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of qualificationCode.
	 * @return the value of qualificationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setQualificationCode
     */
    public String getQualificationCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(29, 30)).trim();
    }
    	
    /**
     * Set the value of qualificationCode.
	 * @param value the new value of qualificationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getQualificationCode
     */
    public void setQualificationCode(String value)
        throws CopyObjectException
    {
        validateString("qualificationCode", 1, value);
        replaceBytes(29, 30, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of groupIndCode.
	 * @return the value of groupIndCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupIndCode
     */
    public String getGroupIndCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(30, 31)).trim();
    }
    	
    /**
     * Set the value of groupIndCode.
	 * @param value the new value of groupIndCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGroupIndCode
     */
    public void setGroupIndCode(String value)
        throws CopyObjectException
    {
        validateString("groupIndCode", 1, value);
        replaceBytes(30, 31, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of pensionCode.
	 * @return the value of pensionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPensionCode
     */
    public String getPensionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(31, 32)).trim();
    }
    	
    /**
     * Set the value of pensionCode.
	 * @param value the new value of pensionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPensionCode
     */
    public void setPensionCode(String value)
        throws CopyObjectException
    {
        validateString("pensionCode", 1, value);
        replaceBytes(31, 32, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of participationCode.
	 * @return the value of participationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setParticipationCode
     */
    public String getParticipationCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(32, 33)).trim();
    }
    	
    /**
     * Set the value of participationCode.
	 * @param value the new value of participationCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getParticipationCode
     */
    public void setParticipationCode(String value)
        throws CopyObjectException
    {
        validateString("participationCode", 1, value);
        replaceBytes(32, 33, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of cpmCounter.
	 * @return the value of cpmCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCpmCounter
     */
    public Long getCpmCounter()
    {
        return new Long(convertFromHost(Converter.SPACKED, 2, 0, getBytes(33, 35)));
    }
    	
    /**
     * Set the value of cpmCounter.
	 * @param value the new value of cpmCounter.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCpmCounter
     */
    public void setCpmCounter(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("cpmCounter", 2, 0, value);
        replaceBytes(33, 35, convertToHost(Converter.SPACKED, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of residentState.
	 * @return the value of residentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setResidentState
     */
    public String getResidentState()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(35, 38)).trim();
    }
    	
    /**
     * Set the value of residentState.
	 * @param value the new value of residentState.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getResidentState
     */
    public void setResidentState(String value)
        throws CopyObjectException
    {
        validateString("residentState", 3, value);
        replaceBytes(35, 38, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of issueCounty.
	 * @return the value of issueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setIssueCounty
     */
    public String getIssueCounty()
    {
        return convertFromHost(Converter.ALPHANUM, 6, 0, getBytes(38, 44)).trim();
    }
    	
    /**
     * Set the value of issueCounty.
	 * @param value the new value of issueCounty.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getIssueCounty
     */
    public void setIssueCounty(String value)
        throws CopyObjectException
    {
        validateString("issueCounty", 6, value);
        replaceBytes(38, 44, convertToHost(Converter.ALPHANUM, 6, 0, value));
    }
    
    /**
     * Get the value of statutoryCompanyCode.
	 * @return the value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStatutoryCompanyCode
     */
    public String getStatutoryCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(44, 47)).trim();
    }
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value)
        throws CopyObjectException
    {
        validateString("statutoryCompanyCode", 3, value);
        replaceBytes(44, 47, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of numberOfLives.
	 * @return the value of numberOfLives.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNumberOfLives
     */
    public Long getNumberOfLives()
    {
        return new Long(convertFromHost(Converter.SPACKED, 4, 0, getBytes(47, 51)));
    }
    	
    /**
     * Set the value of numberOfLives.
	 * @param value the new value of numberOfLives.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNumberOfLives
     */
    public void setNumberOfLives(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("numberOfLives", 4, 0, value);
        replaceBytes(47, 51, convertToHost(Converter.SPACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of insuredLastName.
	 * @return the value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInsuredLastName
     */
    public String getInsuredLastName()
    {
        return convertFromHost(Converter.ALPHANUM, 35, 0, getBytes(51, 86)).trim();
    }
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value)
        throws CopyObjectException
    {
        validateString("insuredLastName", 35, value);
        replaceBytes(51, 86, convertToHost(Converter.ALPHANUM, 35, 0, value));
    }
    
    /**
     * Get the value of nameChangeSw.
	 * @return the value of nameChangeSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNameChangeSw
     */
    public String getNameChangeSw()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(86, 87)).trim();
    }
    	
    /**
     * Set the value of nameChangeSw.
	 * @param value the new value of nameChangeSw.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNameChangeSw
     */
    public void setNameChangeSw(String value)
        throws CopyObjectException
    {
        validateString("nameChangeSw", 1, value);
        replaceBytes(86, 87, convertToHost(Converter.ALPHANUM, 1, 0, value));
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
        addDetail(prefix, "LineOfBusinessCode", detailList);
        addDetail(prefix, "MarketGroupCode", detailList);
        addDetail(prefix, "ServicingAgencyCode", detailList);
        addDetail(prefix, "ServicingAgent", detailList);
        addDetail(prefix, "ServicingAgentProfile", detailList);
        addDetail(prefix, "IssueState", detailList);
        addDetail(prefix, "QualificationCode", detailList);
        addDetail(prefix, "GroupIndCode", detailList);
        addDetail(prefix, "PensionCode", detailList);
        addDetail(prefix, "ParticipationCode", detailList);
        addDetail(prefix, "CpmCounter", detailList);
        addDetail(prefix, "ResidentState", detailList);
        addDetail(prefix, "IssueCounty", detailList);
        addDetail(prefix, "StatutoryCompanyCode", detailList);
        addDetail(prefix, "NumberOfLives", detailList);
        addDetail(prefix, "InsuredLastName", detailList);
        addDetail(prefix, "NameChangeSw", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("LineOfBusinessCode", getLineOfBusinessCode());
        builder.append("MarketGroupCode", getMarketGroupCode());
        builder.append("ServicingAgencyCode", getServicingAgencyCode());
        builder.append("ServicingAgent", getServicingAgent());
        builder.append("ServicingAgentProfile", getServicingAgentProfile());
        builder.append("IssueState", getIssueState());
        builder.append("QualificationCode", getQualificationCode());
        builder.append("GroupIndCode", getGroupIndCode());
        builder.append("PensionCode", getPensionCode());
        builder.append("ParticipationCode", getParticipationCode());
        builder.append("CpmCounter", getCpmCounter());
        builder.append("ResidentState", getResidentState());
        builder.append("IssueCounty", getIssueCounty());
        builder.append("StatutoryCompanyCode", getStatutoryCompanyCode());
        builder.append("NumberOfLives", getNumberOfLives());
        builder.append("InsuredLastName", getInsuredLastName());
        builder.append("NameChangeSw", getNameChangeSw());
        return builder.toString();
	}
}
