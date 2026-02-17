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

import com.csc.fsg.life.pplus.producer.bo.MailingLabelRequestAdd;
import com.csc.fsg.life.pplus.producer.bo.MailingLabelRequestAddErrorCode;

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
 *  Copy Object class that represents copybook CIUAOML1.
 */
public class MailingLabelRequestAddCopyObject
    extends CopyObject 
    implements MailingLabelRequestAdd 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support MailingLabelRequestAddErrorCode occurs. */
    private List<MailingLabelRequestAddErrorCode> mailingLabelRequestAddErrorCode;

    /**
	 * Default MailingLabelRequestAddCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MailingLabelRequestAddCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[1599];
        try {
            setRdwLength(new Long(0));
            replaceBytes(2, 4, convertToHost(Converter.ALPHANUM, 2, 0, ""));
            setCompanyCode("");
            setPolicyNumber("");
            setAgentId("");
            setAgentProfile("");
            setTrxCode("");
            setEffectiveDate(null);
            setDateProcessed(new Long(0));
            setTimeProcessed(new Long(0));
            setGroupProcessIndicator("");
            replaceBytes(56, 66, convertToHost(Converter.ALPHANUM, 10, 0, ""));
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
            setProductCode("");
            replaceBytes(138, 143, convertToHost(Converter.ALPHANUM, 5, 0, ""));
            setSystemYear(new Long(0));
            setSystemMonth(new Long(0));
            setSystemDay(new Long(0));
            setHourAndMinute(new Long(0));
            setInternExternInd("");
            setBatchCode("");
            setSequenceNo(new Long(0));
            setClientIdNumber("");
            setAdmnPostNumber("");
            setOrigEffectiveDate(null);
            setRecordType("");
            setActionInd("");
            setHistoryProcessDate(null);
            setPplusFutureUse("");
            mailingLabelRequestAddErrorCode = new FixedSizeArrayList<MailingLabelRequestAddErrorCode>(10);
            MailingLabelRequestAddErrorCodeCopyObject mailingLabelRequestAddErrorCodeCopyObject = new MailingLabelRequestAddErrorCodeCopyObject();
            for (int i=0; i<10; i++) {
                int start = 243 + (i * 4);
                int end = start + 4;
                replaceBytes(start, end, mailingLabelRequestAddErrorCodeCopyObject.toBytes());
            }
            setFundNumber("");
            replaceBytes(286, 324, convertToHost(Converter.ALPHANUM, 38, 0, ""));
            setTradePartnerIdNum("");
            setClearinghouseName("");
            setTradePartnerCtlNum("");
            setClearinghouseCtlNum("");
            setDistribCustAcctNum("");
            setDistribTrxIdNum("");
            setApplicationCtlNum("");
            setFillerFutureUse("");
            setOriginatorId("");
            setStateCode("");
            setDistributionOption("");
            setAgentInd("");
            setAgencyInd("");
            setOrderOption("");
            setNbrOfLabelsR("");
            setAchievementCode("");
            setSetPrintOption("");
            setAgentAgencyStatus("");
            setAddressOption("");
            setAgentAgencyId1("");
            setAgentAgencyId2("");
            setAgentAgencyId3("");
            setAgentAgencyId4("");
            setAgentAgencyId5("");
            setAgentAgencyId6("");
            setAgentAgencyId7("");
            setAgentAgencyId8("");
            setAgentAgencyId9("");
            setAgentAgencyId10("");
            setAgentAgencyId11("");
            setAgentAgencyId12("");
            setAgentAgencyId13("");
            setAgentAgencyId14("");
            setAgentAgencyId15("");
            setAgentAgencyId16("");
            setAgentAgencyId17("");
            setAgentAgencyId18("");
            setAgentAgencyId19("");
            setAgentAgencyId20("");
            setAgentAgencyId21("");
            setAgentAgencyId22("");
            setAgentAgencyId23("");
            setAgentAgencyId24("");
            setAgentAgencyId25("");
            setAgentAgencyId26("");
            setAgentAgencyId27("");
            setAgentAgencyId28("");
            setAgentAgencyId29("");
            setAgentAgencyId30("");
            setAgentAgencyId31("");
            setAgentAgencyId32("");
            setAgentAgencyId33("");
            setAgentAgencyId34("");
            setAgentAgencyId35("");
            setAgentAgencyId36("");
            setAgentAgencyId37("");
            setAgentAgencyId38("");
            setAgentAgencyId39("");
            setAgentAgencyId40("");
            setAgentAgencyId41("");
            setAgentAgencyId42("");
            setAgentAgencyId43("");
            setAgentAgencyId44("");
            setAgentAgencyId45("");
            setAgentAgencyId46("");
            setAgentAgencyId47("");
            setAgentAgencyId48("");
            setAgentAgencyId49("");
            setAgentAgencyId50("");
            setAgentAgencyId51("");
            setAgentAgencyId52("");
            setAgentAgencyId53("");
            setAgentAgencyId54("");
            setAgentAgencyId55("");
            setAgentAgencyId56("");
            setAgentAgencyId57("");
            setAgentAgencyId58("");
            setAgentAgencyId59("");
            setAgentAgencyId60("");
            setAgentAgencyId61("");
            setAgentAgencyId62("");
            setAgentAgencyId63("");
            setAgentAgencyId64("");
            setAgentAgencyId65("");
            setAgentAgencyId66("");
            setAgentAgencyId67("");
            setAgentAgencyId68("");
            setAgentAgencyId69("");
            setAgentAgencyId70("");
            setAgentAgencyId71("");
            setAgentAgencyId72("");
            replaceBytes(1324, 1599, convertToHost(Converter.ALPHANUM, 275, 0, ""));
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
            //bypass occurs group mailingLabelRequestAddErrorCode
            setStateCode(getDefaultString("stateCode", MailingLabelRequestAdd.class));
            setOrderOption(getDefaultString("orderOption", MailingLabelRequestAdd.class));
            setNbrOfLabelsR(getDefaultString("nbrOfLabelsR", MailingLabelRequestAdd.class));
            setAchievementCode(getDefaultString("achievementCode", MailingLabelRequestAdd.class));
            setAgentAgencyStatus(getDefaultString("agentAgencyStatus", MailingLabelRequestAdd.class));
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a MailingLabelRequestAddCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MailingLabelRequestAddCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 1599)
            throw new CopyObjectException("Invalid length for MailingLabelRequestAdd copybook, length must be less than 1599 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        mailingLabelRequestAddErrorCode = new FixedSizeArrayList<MailingLabelRequestAddErrorCode>(10);
        for (int i=0; i<10; i++) {
            int start = 243 + (i * 4);
            int end = start + 4;
            MailingLabelRequestAddErrorCodeCopyObject mailingLabelRequestAddErrorCodeCopyObject = new MailingLabelRequestAddErrorCodeCopyObject(userContext, getBytes(start, end));
            if (mailingLabelRequestAddErrorCodeCopyObject.isMailingLabelRequestAddErrorCodePopulated())
                mailingLabelRequestAddErrorCode.add(mailingLabelRequestAddErrorCodeCopyObject);
            else
                break;
        }
    }

	/**
	 * Returns the copybook name.
	 * @return the copybook name.
	 */
	public String getCopybookName()
	{
		return "CIUAOML1";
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
        for (int i=0; i<mailingLabelRequestAddErrorCode.size(); i++) {
            int start = 243 + (i * 4);
            int end = start + 4;
            replaceBytes(start, end, ((MailingLabelRequestAddErrorCodeCopyObject)mailingLabelRequestAddErrorCode.get(i)).toBytes());
        }
        
        MailingLabelRequestAddErrorCodeCopyObject mailingLabelRequestAddErrorCodeCopyObject = new MailingLabelRequestAddErrorCodeCopyObject();
        for (int i=mailingLabelRequestAddErrorCode.size(); i<10; i++) {
            int start = 243 + (i * 4);
            int end = start + 4;
            replaceBytes(start, end, mailingLabelRequestAddErrorCodeCopyObject.toBytes());
        }
        return bytes;
    }
    
    /**
     * Get the value of rdwLength.
	 * @return the value of rdwLength.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRdwLength
     */
    public Long getRdwLength()
    {
        return new Long(convertFromHost(Converter.SBINARY, 2, 0, getBytes(0, 2)));
    }
    	
    /**
     * Set the value of rdwLength.
	 * @param value the new value of rdwLength.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRdwLength
     */
    public void setRdwLength(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("rdwLength", 2, 0, value);
        replaceBytes(0, 2, convertToHost(Converter.SBINARY, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of companyCode.
	 * @return the value of companyCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCompanyCode
     */
    public String getCompanyCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(4, 7)).trim();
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
        replaceBytes(4, 7, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of policyNumber.
	 * @return the value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPolicyNumber
     */
    public String getPolicyNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(7, 22)).trim();
    }
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("policyNumber", 15, value);
        replaceBytes(7, 22, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(22, 32)).trim();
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
        replaceBytes(22, 32, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentProfile.
	 * @return the value of agentProfile.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentProfile
     */
    public String getAgentProfile()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(32, 35)).trim();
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
        replaceBytes(32, 35, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of trxCode.
	 * @return the value of trxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxCode
     */
    public String getTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(35, 39)).trim();
    }
    	
    /**
     * Set the value of trxCode.
	 * @param value the new value of trxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTrxCode
     */
    public void setTrxCode(String value)
        throws CopyObjectException
    {
        validateString("trxCode", 4, value);
        replaceBytes(35, 39, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of effectiveDate.
	 * @return the value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setEffectiveDate
     */
    public Date getEffectiveDate()
    {
        return getDate(39, 47);
    }
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("effectiveDate", 39, 47, value);
    }
    
    /**
     * Get the value of dateProcessed.
	 * @return the value of dateProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDateProcessed
     */
    public Long getDateProcessed()
    {
        return new Long(convertFromHost(Converter.PACKED, 4, 0, getBytes(47, 51)));
    }
    	
    /**
     * Set the value of dateProcessed.
	 * @param value the new value of dateProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDateProcessed
     */
    public void setDateProcessed(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("dateProcessed", 4, 0, value);
        replaceBytes(47, 51, convertToHost(Converter.PACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of timeProcessed.
	 * @return the value of timeProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeProcessed
     */
    public Long getTimeProcessed()
    {
        return new Long(convertFromHost(Converter.PACKED, 4, 0, getBytes(51, 55)));
    }
    	
    /**
     * Set the value of timeProcessed.
	 * @param value the new value of timeProcessed.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTimeProcessed
     */
    public void setTimeProcessed(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("timeProcessed", 4, 0, value);
        replaceBytes(51, 55, convertToHost(Converter.PACKED, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of groupProcessIndicator.
	 * @return the value of groupProcessIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupProcessIndicator
     */
    public String getGroupProcessIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(55, 56)).trim();
    }
    	
    /**
     * Set the value of groupProcessIndicator.
	 * @param value the new value of groupProcessIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGroupProcessIndicator
     */
    public void setGroupProcessIndicator(String value)
        throws CopyObjectException
    {
        validateString("groupProcessIndicator", 1, value);
        replaceBytes(55, 56, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of operId.
	 * @return the value of operId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOperId
     */
    public String getOperId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(66, 70)).trim();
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
        replaceBytes(66, 70, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of termId.
	 * @return the value of termId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermId
     */
    public String getTermId()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(70, 74)).trim();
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
        replaceBytes(70, 74, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of originatorCode.
	 * @return the value of originatorCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginatorCode
     */
    public String getOriginatorCode()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(74, 82)).trim();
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
        replaceBytes(74, 82, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of onlineDeletedRevisedInd.
	 * @return the value of onlineDeletedRevisedInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOnlineDeletedRevisedInd
     */
    public String getOnlineDeletedRevisedInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(82, 83)).trim();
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
        replaceBytes(82, 83, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of sortClassCode.
	 * @return the value of sortClassCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSortClassCode
     */
    public Long getSortClassCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 1, 0, getBytes(83, 84)));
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
        replaceBytes(83, 84, convertToHost(Converter.NUMERIC, 1, 0, value.toString()));
    }
    
    /**
     * Get the value of sortSequence.
	 * @return the value of sortSequence.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSortSequence
     */
    public Long getSortSequence()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 3, 0, getBytes(84, 87)));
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
        replaceBytes(84, 87, convertToHost(Converter.NUMERIC, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of sortDate.
	 * @return the value of sortDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSortDate
     */
    public Date getSortDate()
    {
        return getDate(87, 95);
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
        setDate("sortDate", 87, 95, value);
    }
    
    /**
     * Get the value of fileCode.
	 * @return the value of fileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFileCode
     */
    public Long getFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(95, 98)));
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
        replaceBytes(95, 98, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of processDate.
	 * @return the value of processDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProcessDate
     */
    public Date getProcessDate()
    {
        return getDate(98, 106);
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
        setDate("processDate", 98, 106, value);
    }
    
    /**
     * Get the value of systemSourceCode.
	 * @return the value of systemSourceCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemSourceCode
     */
    public String getSystemSourceCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(106, 108)).trim();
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
        replaceBytes(106, 108, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of reversalCode.
	 * @return the value of reversalCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalCode
     */
    public String getReversalCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(108, 109)).trim();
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
        replaceBytes(108, 109, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of reversalDate.
	 * @return the value of reversalDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalDate
     */
    public Date getReversalDate()
    {
        return getDate(109, 117);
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
        setDate("reversalDate", 109, 117, value);
    }
    
    /**
     * Get the value of reversalFileCode.
	 * @return the value of reversalFileCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setReversalFileCode
     */
    public Long getReversalFileCode()
    {
        return new Long(convertFromHost(Converter.SPACKED, 3, 0, getBytes(117, 120)));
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
        replaceBytes(117, 120, convertToHost(Converter.SPACKED, 3, 0, value.toString()));
    }
    
    /**
     * Get the value of sourceOfTrxCode.
	 * @return the value of sourceOfTrxCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSourceOfTrxCode
     */
    public String getSourceOfTrxCode()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(120, 121)).trim();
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
        replaceBytes(120, 121, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of trxAmount.
	 * @return the value of trxAmount.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTrxAmount
     */
    public Double getTrxAmount()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(121, 127)));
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
        replaceBytes(121, 127, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of adminSequenceNo.
	 * @return the value of adminSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdminSequenceNo
     */
    public Long getAdminSequenceNo()
    {
        return new Long(convertFromHost(Converter.SPACKED, 6, 0, getBytes(127, 133)));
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
        replaceBytes(127, 133, convertToHost(Converter.SPACKED, 6, 0, value.toString()));
    }
    
    /**
     * Get the value of coverageSequenceNo.
	 * @return the value of coverageSequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCoverageSequenceNo
     */
    public String getCoverageSequenceNo()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(133, 135)).trim();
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
        replaceBytes(133, 135, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of explodeIndicator.
	 * @return the value of explodeIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExplodeIndicator
     */
    public String getExplodeIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(135, 136)).trim();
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
        replaceBytes(135, 136, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of productCode.
	 * @return the value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setProductCode
     */
    public String getProductCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(136, 138)).trim();
    }
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getProductCode
     */
    public void setProductCode(String value)
        throws CopyObjectException
    {
        validateString("productCode", 2, value);
        replaceBytes(136, 138, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of systemYear.
	 * @return the value of systemYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemYear
     */
    public Long getSystemYear()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(143, 145)));
    }
    	
    /**
     * Set the value of systemYear.
	 * @param value the new value of systemYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSystemYear
     */
    public void setSystemYear(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("systemYear", 2, 0, value);
        replaceBytes(143, 145, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of systemMonth.
	 * @return the value of systemMonth.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemMonth
     */
    public Long getSystemMonth()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(145, 147)));
    }
    	
    /**
     * Set the value of systemMonth.
	 * @param value the new value of systemMonth.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSystemMonth
     */
    public void setSystemMonth(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("systemMonth", 2, 0, value);
        replaceBytes(145, 147, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of systemDay.
	 * @return the value of systemDay.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSystemDay
     */
    public Long getSystemDay()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(147, 149)));
    }
    	
    /**
     * Set the value of systemDay.
	 * @param value the new value of systemDay.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSystemDay
     */
    public void setSystemDay(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("systemDay", 2, 0, value);
        replaceBytes(147, 149, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of hourAndMinute.
	 * @return the value of hourAndMinute.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHourAndMinute
     */
    public Long getHourAndMinute()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 4, 0, getBytes(149, 153)));
    }
    	
    /**
     * Set the value of hourAndMinute.
	 * @param value the new value of hourAndMinute.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHourAndMinute
     */
    public void setHourAndMinute(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("hourAndMinute", 4, 0, value);
        replaceBytes(149, 153, convertToHost(Converter.NUMERIC, 4, 0, value.toString()));
    }
    
    /**
     * Get the value of internExternInd.
	 * @return the value of internExternInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInternExternInd
     */
    public String getInternExternInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(153, 154)).trim();
    }
    	
    /**
     * Set the value of internExternInd.
	 * @param value the new value of internExternInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInternExternInd
     */
    public void setInternExternInd(String value)
        throws CopyObjectException
    {
        validateString("internExternInd", 1, value);
        replaceBytes(153, 154, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of batchCode.
	 * @return the value of batchCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBatchCode
     */
    public String getBatchCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(154, 156)).trim();
    }
    	
    /**
     * Set the value of batchCode.
	 * @param value the new value of batchCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBatchCode
     */
    public void setBatchCode(String value)
        throws CopyObjectException
    {
        validateString("batchCode", 2, value);
        replaceBytes(154, 156, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of sequenceNo.
	 * @return the value of sequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSequenceNo
     */
    public Long getSequenceNo()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 5, 0, getBytes(156, 161)));
    }
    	
    /**
     * Set the value of sequenceNo.
	 * @param value the new value of sequenceNo.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSequenceNo
     */
    public void setSequenceNo(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("sequenceNo", 5, 0, value);
        replaceBytes(156, 161, convertToHost(Converter.NUMERIC, 5, 0, value.toString()));
    }
    
    /**
     * Get the value of clientIdNumber.
	 * @return the value of clientIdNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClientIdNumber
     */
    public String getClientIdNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(161, 176)).trim();
    }
    	
    /**
     * Set the value of clientIdNumber.
	 * @param value the new value of clientIdNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClientIdNumber
     */
    public void setClientIdNumber(String value)
        throws CopyObjectException
    {
		value = rightJustify(value, 15);
        validateString("clientIdNumber", 15, value);
        replaceBytes(161, 176, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of admnPostNumber.
	 * @return the value of admnPostNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdmnPostNumber
     */
    public String getAdmnPostNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 12, 0, getBytes(176, 188)).trim();
    }
    	
    /**
     * Set the value of admnPostNumber.
	 * @param value the new value of admnPostNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdmnPostNumber
     */
    public void setAdmnPostNumber(String value)
        throws CopyObjectException
    {
        validateString("admnPostNumber", 12, value);
        replaceBytes(176, 188, convertToHost(Converter.ALPHANUM, 12, 0, value));
    }
    
    /**
     * Get the value of origEffectiveDate.
	 * @return the value of origEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrigEffectiveDate
     */
    public Date getOrigEffectiveDate()
    {
        return getDate(188, 196);
    }
    	
    /**
     * Set the value of origEffectiveDate.
	 * @param value the new value of origEffectiveDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrigEffectiveDate
     */
    public void setOrigEffectiveDate(Date value)
        throws CopyObjectException
    {
        setDate("origEffectiveDate", 188, 196, value);
    }
    
    /**
     * Get the value of recordType.
	 * @return the value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRecordType
     */
    public String getRecordType()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(196, 197)).trim();
    }
    	
    /**
     * Set the value of recordType.
	 * @param value the new value of recordType.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRecordType
     */
    public void setRecordType(String value)
        throws CopyObjectException
    {
        validateString("recordType", 1, value);
        replaceBytes(196, 197, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of actionInd.
	 * @return the value of actionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setActionInd
     */
    public String getActionInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(197, 198)).trim();
    }
    	
    /**
     * Set the value of actionInd.
	 * @param value the new value of actionInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getActionInd
     */
    public void setActionInd(String value)
        throws CopyObjectException
    {
        validateString("actionInd", 1, value);
        replaceBytes(197, 198, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of historyProcessDate.
	 * @return the value of historyProcessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setHistoryProcessDate
     */
    public Date getHistoryProcessDate()
    {
        return getDate(198, 206);
    }
    	
    /**
     * Set the value of historyProcessDate.
	 * @param value the new value of historyProcessDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getHistoryProcessDate
     */
    public void setHistoryProcessDate(Date value)
        throws CopyObjectException
    {
        setDate("historyProcessDate", 198, 206, value);
    }
    
    /**
     * Get the value of pplusFutureUse.
	 * @return the value of pplusFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPplusFutureUse
     */
    public String getPplusFutureUse()
    {
        return convertFromHost(Converter.ALPHANUM, 37, 0, getBytes(206, 243)).trim();
    }
    	
    /**
     * Set the value of pplusFutureUse.
	 * @param value the new value of pplusFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPplusFutureUse
     */
    public void setPplusFutureUse(String value)
        throws CopyObjectException
    {
        validateString("pplusFutureUse", 37, value);
        replaceBytes(206, 243, convertToHost(Converter.ALPHANUM, 37, 0, value));
    }
    
    /**
     * Get List supporting mailingLabelRequestAddErrorCode occurs.
	 * @return the list supporting mailingLabelRequestAddErrorCode occurs.
	 */
    public List<MailingLabelRequestAddErrorCode> getMailingLabelRequestAddErrorCode() {
        return mailingLabelRequestAddErrorCode;
    }
    
    /**
     * Create an new instance of MailingLabelRequestAddErrorCodeCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public MailingLabelRequestAddErrorCode createMailingLabelRequestAddErrorCode() 
        throws CopyObjectException
    {
        MailingLabelRequestAddErrorCodeCopyObject obj = new MailingLabelRequestAddErrorCodeCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of MailingLabelRequestAddErrorCodeCopyObject from List supporting mailingLabelRequestAddErrorCode occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeMailingLabelRequestAddErrorCode(MailingLabelRequestAddErrorCode value) {
        return mailingLabelRequestAddErrorCode.remove(value);
    }
    
    /**
     * Get the value of fundNumber.
	 * @return the value of fundNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFundNumber
     */
    public String getFundNumber()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(283, 286)).trim();
    }
    	
    /**
     * Set the value of fundNumber.
	 * @param value the new value of fundNumber.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFundNumber
     */
    public void setFundNumber(String value)
        throws CopyObjectException
    {
        validateString("fundNumber", 3, value);
        replaceBytes(283, 286, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of tradePartnerIdNum.
	 * @return the value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartnerIdNum
     */
    public String getTradePartnerIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(324, 344)).trim();
    }
    	
    /**
     * Set the value of tradePartnerIdNum.
	 * @param value the new value of tradePartnerIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePartnerIdNum
     */
    public void setTradePartnerIdNum(String value)
        throws CopyObjectException
    {
        validateString("tradePartnerIdNum", 20, value);
        replaceBytes(324, 344, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of clearinghouseName.
	 * @return the value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseName
     */
    public String getClearinghouseName()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(344, 374)).trim();
    }
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value)
        throws CopyObjectException
    {
        validateString("clearinghouseName", 30, value);
        replaceBytes(344, 374, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of tradePartnerCtlNum.
	 * @return the value of tradePartnerCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTradePartnerCtlNum
     */
    public String getTradePartnerCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(374, 404)).trim();
    }
    	
    /**
     * Set the value of tradePartnerCtlNum.
	 * @param value the new value of tradePartnerCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTradePartnerCtlNum
     */
    public void setTradePartnerCtlNum(String value)
        throws CopyObjectException
    {
        validateString("tradePartnerCtlNum", 30, value);
        replaceBytes(374, 404, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of clearinghouseCtlNum.
	 * @return the value of clearinghouseCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setClearinghouseCtlNum
     */
    public String getClearinghouseCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(404, 434)).trim();
    }
    	
    /**
     * Set the value of clearinghouseCtlNum.
	 * @param value the new value of clearinghouseCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getClearinghouseCtlNum
     */
    public void setClearinghouseCtlNum(String value)
        throws CopyObjectException
    {
        validateString("clearinghouseCtlNum", 30, value);
        replaceBytes(404, 434, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distribCustAcctNum.
	 * @return the value of distribCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistribCustAcctNum
     */
    public String getDistribCustAcctNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(434, 464)).trim();
    }
    	
    /**
     * Set the value of distribCustAcctNum.
	 * @param value the new value of distribCustAcctNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistribCustAcctNum
     */
    public void setDistribCustAcctNum(String value)
        throws CopyObjectException
    {
        validateString("distribCustAcctNum", 30, value);
        replaceBytes(434, 464, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of distribTrxIdNum.
	 * @return the value of distribTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistribTrxIdNum
     */
    public String getDistribTrxIdNum()
    {
        return convertFromHost(Converter.ALPHANUM, 30, 0, getBytes(464, 494)).trim();
    }
    	
    /**
     * Set the value of distribTrxIdNum.
	 * @param value the new value of distribTrxIdNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistribTrxIdNum
     */
    public void setDistribTrxIdNum(String value)
        throws CopyObjectException
    {
        validateString("distribTrxIdNum", 30, value);
        replaceBytes(464, 494, convertToHost(Converter.ALPHANUM, 30, 0, value));
    }
    
    /**
     * Get the value of applicationCtlNum.
	 * @return the value of applicationCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setApplicationCtlNum
     */
    public String getApplicationCtlNum()
    {
        return convertFromHost(Converter.ALPHANUM, 20, 0, getBytes(494, 514)).trim();
    }
    	
    /**
     * Set the value of applicationCtlNum.
	 * @param value the new value of applicationCtlNum.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getApplicationCtlNum
     */
    public void setApplicationCtlNum(String value)
        throws CopyObjectException
    {
        validateString("applicationCtlNum", 20, value);
        replaceBytes(494, 514, convertToHost(Converter.ALPHANUM, 20, 0, value));
    }
    
    /**
     * Get the value of fillerFutureUse.
	 * @return the value of fillerFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setFillerFutureUse
     */
    public String getFillerFutureUse()
    {
        return convertFromHost(Converter.ALPHANUM, 68, 0, getBytes(514, 582)).trim();
    }
    	
    /**
     * Set the value of fillerFutureUse.
	 * @param value the new value of fillerFutureUse.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getFillerFutureUse
     */
    public void setFillerFutureUse(String value)
        throws CopyObjectException
    {
        validateString("fillerFutureUse", 68, value);
        replaceBytes(514, 582, convertToHost(Converter.ALPHANUM, 68, 0, value));
    }
    
    /**
     * Get the value of originatorId.
	 * @return the value of originatorId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOriginatorId
     */
    public String getOriginatorId()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(582, 590)).trim();
    }
    	
    /**
     * Set the value of originatorId.
	 * @param value the new value of originatorId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOriginatorId
     */
    public void setOriginatorId(String value)
        throws CopyObjectException
    {
        validateString("originatorId", 8, value);
        replaceBytes(582, 590, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of stateCode.
	 * @return the value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setStateCode
     */
    public String getStateCode()
    {
        return convertFromHost(Converter.ALPHANUM, 3, 0, getBytes(590, 593)).trim();
    }
    	
    /**
     * Set the value of stateCode.
	 * @param value the new value of stateCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getStateCode
     */
    public void setStateCode(String value)
        throws CopyObjectException
    {
        validateString("stateCode", 3, value);
        replaceBytes(590, 593, convertToHost(Converter.ALPHANUM, 3, 0, value));
    }
    
    /**
     * Get the value of distributionOption.
	 * @return the value of distributionOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setDistributionOption
     */
    public String getDistributionOption()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(593, 594)).trim();
    }
    	
    /**
     * Set the value of distributionOption.
	 * @param value the new value of distributionOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getDistributionOption
     */
    public void setDistributionOption(String value)
        throws CopyObjectException
    {
        validateString("distributionOption", 1, value);
        replaceBytes(593, 594, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentInd.
	 * @return the value of agentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentInd
     */
    public String getAgentInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(594, 595)).trim();
    }
    	
    /**
     * Set the value of agentInd.
	 * @param value the new value of agentInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentInd
     */
    public void setAgentInd(String value)
        throws CopyObjectException
    {
        validateString("agentInd", 1, value);
        replaceBytes(594, 595, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agencyInd.
	 * @return the value of agencyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgencyInd
     */
    public String getAgencyInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(595, 596)).trim();
    }
    	
    /**
     * Set the value of agencyInd.
	 * @param value the new value of agencyInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgencyInd
     */
    public void setAgencyInd(String value)
        throws CopyObjectException
    {
        validateString("agencyInd", 1, value);
        replaceBytes(595, 596, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of orderOption.
	 * @return the value of orderOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOrderOption
     */
    public String getOrderOption()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(596, 597)).trim();
    }
    	
    /**
     * Set the value of orderOption.
	 * @param value the new value of orderOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOrderOption
     */
    public void setOrderOption(String value)
        throws CopyObjectException
    {
        validateString("orderOption", 1, value);
        replaceBytes(596, 597, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of nbrOfLabelsR.
	 * @return the value of nbrOfLabelsR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNbrOfLabelsR
     */
    public String getNbrOfLabelsR()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(597, 599)).trim();
    }
    	
    /**
     * Set the value of nbrOfLabelsR.
	 * @param value the new value of nbrOfLabelsR.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNbrOfLabelsR
     */
    public void setNbrOfLabelsR(String value)
        throws CopyObjectException
    {
        validateString("nbrOfLabelsR", 2, value);
        replaceBytes(597, 599, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of nbrOfLabels.
	 * @return the value of nbrOfLabels.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNbrOfLabels
     */
    public Long getNbrOfLabels()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(597, 599)));
    }
    	
    /**
     * Set the value of nbrOfLabels.
	 * @param value the new value of nbrOfLabels.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNbrOfLabels
     */
    public void setNbrOfLabels(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("nbrOfLabels", 2, 0, value);
        replaceBytes(597, 599, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of achievementCode.
	 * @return the value of achievementCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAchievementCode
     */
    public String getAchievementCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(599, 601)).trim();
    }
    	
    /**
     * Set the value of achievementCode.
	 * @param value the new value of achievementCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAchievementCode
     */
    public void setAchievementCode(String value)
        throws CopyObjectException
    {
        validateString("achievementCode", 2, value);
        replaceBytes(599, 601, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of setPrintOption.
	 * @return the value of setPrintOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSetPrintOption
     */
    public String getSetPrintOption()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(601, 602)).trim();
    }
    	
    /**
     * Set the value of setPrintOption.
	 * @param value the new value of setPrintOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSetPrintOption
     */
    public void setSetPrintOption(String value)
        throws CopyObjectException
    {
        validateString("setPrintOption", 1, value);
        replaceBytes(601, 602, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentAgencyStatus.
	 * @return the value of agentAgencyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyStatus
     */
    public String getAgentAgencyStatus()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(602, 603)).trim();
    }
    	
    /**
     * Set the value of agentAgencyStatus.
	 * @param value the new value of agentAgencyStatus.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyStatus
     */
    public void setAgentAgencyStatus(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyStatus", 1, value);
        replaceBytes(602, 603, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of addressOption.
	 * @return the value of addressOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAddressOption
     */
    public String getAddressOption()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(603, 604)).trim();
    }
    	
    /**
     * Set the value of addressOption.
	 * @param value the new value of addressOption.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAddressOption
     */
    public void setAddressOption(String value)
        throws CopyObjectException
    {
        validateString("addressOption", 1, value);
        replaceBytes(603, 604, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId1.
	 * @return the value of agentAgencyId1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId1
     */
    public String getAgentAgencyId1()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(604, 614)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId1.
	 * @param value the new value of agentAgencyId1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId1
     */
    public void setAgentAgencyId1(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId1", 10, value);
        replaceBytes(604, 614, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId2.
	 * @return the value of agentAgencyId2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId2
     */
    public String getAgentAgencyId2()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(614, 624)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId2.
	 * @param value the new value of agentAgencyId2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId2
     */
    public void setAgentAgencyId2(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId2", 10, value);
        replaceBytes(614, 624, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId3.
	 * @return the value of agentAgencyId3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId3
     */
    public String getAgentAgencyId3()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(624, 634)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId3.
	 * @param value the new value of agentAgencyId3.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId3
     */
    public void setAgentAgencyId3(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId3", 10, value);
        replaceBytes(624, 634, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId4.
	 * @return the value of agentAgencyId4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId4
     */
    public String getAgentAgencyId4()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(634, 644)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId4.
	 * @param value the new value of agentAgencyId4.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId4
     */
    public void setAgentAgencyId4(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId4", 10, value);
        replaceBytes(634, 644, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId5.
	 * @return the value of agentAgencyId5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId5
     */
    public String getAgentAgencyId5()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(644, 654)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId5.
	 * @param value the new value of agentAgencyId5.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId5
     */
    public void setAgentAgencyId5(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId5", 10, value);
        replaceBytes(644, 654, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId6.
	 * @return the value of agentAgencyId6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId6
     */
    public String getAgentAgencyId6()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(654, 664)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId6.
	 * @param value the new value of agentAgencyId6.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId6
     */
    public void setAgentAgencyId6(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId6", 10, value);
        replaceBytes(654, 664, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId7.
	 * @return the value of agentAgencyId7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId7
     */
    public String getAgentAgencyId7()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(664, 674)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId7.
	 * @param value the new value of agentAgencyId7.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId7
     */
    public void setAgentAgencyId7(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId7", 10, value);
        replaceBytes(664, 674, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId8.
	 * @return the value of agentAgencyId8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId8
     */
    public String getAgentAgencyId8()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(674, 684)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId8.
	 * @param value the new value of agentAgencyId8.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId8
     */
    public void setAgentAgencyId8(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId8", 10, value);
        replaceBytes(674, 684, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId9.
	 * @return the value of agentAgencyId9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId9
     */
    public String getAgentAgencyId9()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(684, 694)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId9.
	 * @param value the new value of agentAgencyId9.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId9
     */
    public void setAgentAgencyId9(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId9", 10, value);
        replaceBytes(684, 694, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId10.
	 * @return the value of agentAgencyId10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId10
     */
    public String getAgentAgencyId10()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(694, 704)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId10.
	 * @param value the new value of agentAgencyId10.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId10
     */
    public void setAgentAgencyId10(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId10", 10, value);
        replaceBytes(694, 704, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId11.
	 * @return the value of agentAgencyId11.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId11
     */
    public String getAgentAgencyId11()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(704, 714)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId11.
	 * @param value the new value of agentAgencyId11.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId11
     */
    public void setAgentAgencyId11(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId11", 10, value);
        replaceBytes(704, 714, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId12.
	 * @return the value of agentAgencyId12.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId12
     */
    public String getAgentAgencyId12()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(714, 724)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId12.
	 * @param value the new value of agentAgencyId12.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId12
     */
    public void setAgentAgencyId12(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId12", 10, value);
        replaceBytes(714, 724, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId13.
	 * @return the value of agentAgencyId13.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId13
     */
    public String getAgentAgencyId13()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(724, 734)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId13.
	 * @param value the new value of agentAgencyId13.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId13
     */
    public void setAgentAgencyId13(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId13", 10, value);
        replaceBytes(724, 734, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId14.
	 * @return the value of agentAgencyId14.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId14
     */
    public String getAgentAgencyId14()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(734, 744)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId14.
	 * @param value the new value of agentAgencyId14.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId14
     */
    public void setAgentAgencyId14(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId14", 10, value);
        replaceBytes(734, 744, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId15.
	 * @return the value of agentAgencyId15.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId15
     */
    public String getAgentAgencyId15()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(744, 754)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId15.
	 * @param value the new value of agentAgencyId15.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId15
     */
    public void setAgentAgencyId15(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId15", 10, value);
        replaceBytes(744, 754, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId16.
	 * @return the value of agentAgencyId16.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId16
     */
    public String getAgentAgencyId16()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(754, 764)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId16.
	 * @param value the new value of agentAgencyId16.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId16
     */
    public void setAgentAgencyId16(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId16", 10, value);
        replaceBytes(754, 764, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId17.
	 * @return the value of agentAgencyId17.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId17
     */
    public String getAgentAgencyId17()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(764, 774)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId17.
	 * @param value the new value of agentAgencyId17.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId17
     */
    public void setAgentAgencyId17(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId17", 10, value);
        replaceBytes(764, 774, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId18.
	 * @return the value of agentAgencyId18.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId18
     */
    public String getAgentAgencyId18()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(774, 784)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId18.
	 * @param value the new value of agentAgencyId18.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId18
     */
    public void setAgentAgencyId18(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId18", 10, value);
        replaceBytes(774, 784, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId19.
	 * @return the value of agentAgencyId19.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId19
     */
    public String getAgentAgencyId19()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(784, 794)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId19.
	 * @param value the new value of agentAgencyId19.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId19
     */
    public void setAgentAgencyId19(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId19", 10, value);
        replaceBytes(784, 794, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId20.
	 * @return the value of agentAgencyId20.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId20
     */
    public String getAgentAgencyId20()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(794, 804)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId20.
	 * @param value the new value of agentAgencyId20.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId20
     */
    public void setAgentAgencyId20(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId20", 10, value);
        replaceBytes(794, 804, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId21.
	 * @return the value of agentAgencyId21.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId21
     */
    public String getAgentAgencyId21()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(804, 814)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId21.
	 * @param value the new value of agentAgencyId21.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId21
     */
    public void setAgentAgencyId21(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId21", 10, value);
        replaceBytes(804, 814, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId22.
	 * @return the value of agentAgencyId22.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId22
     */
    public String getAgentAgencyId22()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(814, 824)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId22.
	 * @param value the new value of agentAgencyId22.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId22
     */
    public void setAgentAgencyId22(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId22", 10, value);
        replaceBytes(814, 824, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId23.
	 * @return the value of agentAgencyId23.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId23
     */
    public String getAgentAgencyId23()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(824, 834)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId23.
	 * @param value the new value of agentAgencyId23.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId23
     */
    public void setAgentAgencyId23(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId23", 10, value);
        replaceBytes(824, 834, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId24.
	 * @return the value of agentAgencyId24.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId24
     */
    public String getAgentAgencyId24()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(834, 844)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId24.
	 * @param value the new value of agentAgencyId24.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId24
     */
    public void setAgentAgencyId24(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId24", 10, value);
        replaceBytes(834, 844, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId25.
	 * @return the value of agentAgencyId25.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId25
     */
    public String getAgentAgencyId25()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(844, 854)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId25.
	 * @param value the new value of agentAgencyId25.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId25
     */
    public void setAgentAgencyId25(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId25", 10, value);
        replaceBytes(844, 854, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId26.
	 * @return the value of agentAgencyId26.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId26
     */
    public String getAgentAgencyId26()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(854, 864)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId26.
	 * @param value the new value of agentAgencyId26.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId26
     */
    public void setAgentAgencyId26(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId26", 10, value);
        replaceBytes(854, 864, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId27.
	 * @return the value of agentAgencyId27.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId27
     */
    public String getAgentAgencyId27()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(864, 874)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId27.
	 * @param value the new value of agentAgencyId27.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId27
     */
    public void setAgentAgencyId27(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId27", 10, value);
        replaceBytes(864, 874, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId28.
	 * @return the value of agentAgencyId28.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId28
     */
    public String getAgentAgencyId28()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(874, 884)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId28.
	 * @param value the new value of agentAgencyId28.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId28
     */
    public void setAgentAgencyId28(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId28", 10, value);
        replaceBytes(874, 884, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId29.
	 * @return the value of agentAgencyId29.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId29
     */
    public String getAgentAgencyId29()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(884, 894)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId29.
	 * @param value the new value of agentAgencyId29.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId29
     */
    public void setAgentAgencyId29(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId29", 10, value);
        replaceBytes(884, 894, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId30.
	 * @return the value of agentAgencyId30.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId30
     */
    public String getAgentAgencyId30()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(894, 904)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId30.
	 * @param value the new value of agentAgencyId30.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId30
     */
    public void setAgentAgencyId30(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId30", 10, value);
        replaceBytes(894, 904, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId31.
	 * @return the value of agentAgencyId31.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId31
     */
    public String getAgentAgencyId31()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(904, 914)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId31.
	 * @param value the new value of agentAgencyId31.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId31
     */
    public void setAgentAgencyId31(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId31", 10, value);
        replaceBytes(904, 914, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId32.
	 * @return the value of agentAgencyId32.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId32
     */
    public String getAgentAgencyId32()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(914, 924)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId32.
	 * @param value the new value of agentAgencyId32.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId32
     */
    public void setAgentAgencyId32(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId32", 10, value);
        replaceBytes(914, 924, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId33.
	 * @return the value of agentAgencyId33.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId33
     */
    public String getAgentAgencyId33()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(924, 934)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId33.
	 * @param value the new value of agentAgencyId33.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId33
     */
    public void setAgentAgencyId33(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId33", 10, value);
        replaceBytes(924, 934, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId34.
	 * @return the value of agentAgencyId34.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId34
     */
    public String getAgentAgencyId34()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(934, 944)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId34.
	 * @param value the new value of agentAgencyId34.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId34
     */
    public void setAgentAgencyId34(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId34", 10, value);
        replaceBytes(934, 944, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId35.
	 * @return the value of agentAgencyId35.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId35
     */
    public String getAgentAgencyId35()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(944, 954)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId35.
	 * @param value the new value of agentAgencyId35.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId35
     */
    public void setAgentAgencyId35(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId35", 10, value);
        replaceBytes(944, 954, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId36.
	 * @return the value of agentAgencyId36.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId36
     */
    public String getAgentAgencyId36()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(954, 964)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId36.
	 * @param value the new value of agentAgencyId36.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId36
     */
    public void setAgentAgencyId36(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId36", 10, value);
        replaceBytes(954, 964, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId37.
	 * @return the value of agentAgencyId37.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId37
     */
    public String getAgentAgencyId37()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(964, 974)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId37.
	 * @param value the new value of agentAgencyId37.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId37
     */
    public void setAgentAgencyId37(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId37", 10, value);
        replaceBytes(964, 974, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId38.
	 * @return the value of agentAgencyId38.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId38
     */
    public String getAgentAgencyId38()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(974, 984)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId38.
	 * @param value the new value of agentAgencyId38.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId38
     */
    public void setAgentAgencyId38(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId38", 10, value);
        replaceBytes(974, 984, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId39.
	 * @return the value of agentAgencyId39.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId39
     */
    public String getAgentAgencyId39()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(984, 994)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId39.
	 * @param value the new value of agentAgencyId39.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId39
     */
    public void setAgentAgencyId39(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId39", 10, value);
        replaceBytes(984, 994, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId40.
	 * @return the value of agentAgencyId40.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId40
     */
    public String getAgentAgencyId40()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(994, 1004)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId40.
	 * @param value the new value of agentAgencyId40.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId40
     */
    public void setAgentAgencyId40(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId40", 10, value);
        replaceBytes(994, 1004, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId41.
	 * @return the value of agentAgencyId41.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId41
     */
    public String getAgentAgencyId41()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1004, 1014)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId41.
	 * @param value the new value of agentAgencyId41.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId41
     */
    public void setAgentAgencyId41(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId41", 10, value);
        replaceBytes(1004, 1014, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId42.
	 * @return the value of agentAgencyId42.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId42
     */
    public String getAgentAgencyId42()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1014, 1024)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId42.
	 * @param value the new value of agentAgencyId42.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId42
     */
    public void setAgentAgencyId42(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId42", 10, value);
        replaceBytes(1014, 1024, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId43.
	 * @return the value of agentAgencyId43.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId43
     */
    public String getAgentAgencyId43()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1024, 1034)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId43.
	 * @param value the new value of agentAgencyId43.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId43
     */
    public void setAgentAgencyId43(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId43", 10, value);
        replaceBytes(1024, 1034, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId44.
	 * @return the value of agentAgencyId44.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId44
     */
    public String getAgentAgencyId44()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1034, 1044)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId44.
	 * @param value the new value of agentAgencyId44.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId44
     */
    public void setAgentAgencyId44(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId44", 10, value);
        replaceBytes(1034, 1044, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId45.
	 * @return the value of agentAgencyId45.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId45
     */
    public String getAgentAgencyId45()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1044, 1054)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId45.
	 * @param value the new value of agentAgencyId45.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId45
     */
    public void setAgentAgencyId45(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId45", 10, value);
        replaceBytes(1044, 1054, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId46.
	 * @return the value of agentAgencyId46.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId46
     */
    public String getAgentAgencyId46()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1054, 1064)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId46.
	 * @param value the new value of agentAgencyId46.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId46
     */
    public void setAgentAgencyId46(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId46", 10, value);
        replaceBytes(1054, 1064, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId47.
	 * @return the value of agentAgencyId47.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId47
     */
    public String getAgentAgencyId47()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1064, 1074)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId47.
	 * @param value the new value of agentAgencyId47.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId47
     */
    public void setAgentAgencyId47(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId47", 10, value);
        replaceBytes(1064, 1074, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId48.
	 * @return the value of agentAgencyId48.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId48
     */
    public String getAgentAgencyId48()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1074, 1084)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId48.
	 * @param value the new value of agentAgencyId48.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId48
     */
    public void setAgentAgencyId48(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId48", 10, value);
        replaceBytes(1074, 1084, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId49.
	 * @return the value of agentAgencyId49.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId49
     */
    public String getAgentAgencyId49()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1084, 1094)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId49.
	 * @param value the new value of agentAgencyId49.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId49
     */
    public void setAgentAgencyId49(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId49", 10, value);
        replaceBytes(1084, 1094, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId50.
	 * @return the value of agentAgencyId50.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId50
     */
    public String getAgentAgencyId50()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1094, 1104)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId50.
	 * @param value the new value of agentAgencyId50.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId50
     */
    public void setAgentAgencyId50(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId50", 10, value);
        replaceBytes(1094, 1104, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId51.
	 * @return the value of agentAgencyId51.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId51
     */
    public String getAgentAgencyId51()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1104, 1114)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId51.
	 * @param value the new value of agentAgencyId51.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId51
     */
    public void setAgentAgencyId51(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId51", 10, value);
        replaceBytes(1104, 1114, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId52.
	 * @return the value of agentAgencyId52.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId52
     */
    public String getAgentAgencyId52()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1114, 1124)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId52.
	 * @param value the new value of agentAgencyId52.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId52
     */
    public void setAgentAgencyId52(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId52", 10, value);
        replaceBytes(1114, 1124, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId53.
	 * @return the value of agentAgencyId53.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId53
     */
    public String getAgentAgencyId53()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1124, 1134)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId53.
	 * @param value the new value of agentAgencyId53.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId53
     */
    public void setAgentAgencyId53(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId53", 10, value);
        replaceBytes(1124, 1134, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId54.
	 * @return the value of agentAgencyId54.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId54
     */
    public String getAgentAgencyId54()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1134, 1144)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId54.
	 * @param value the new value of agentAgencyId54.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId54
     */
    public void setAgentAgencyId54(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId54", 10, value);
        replaceBytes(1134, 1144, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId55.
	 * @return the value of agentAgencyId55.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId55
     */
    public String getAgentAgencyId55()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1144, 1154)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId55.
	 * @param value the new value of agentAgencyId55.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId55
     */
    public void setAgentAgencyId55(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId55", 10, value);
        replaceBytes(1144, 1154, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId56.
	 * @return the value of agentAgencyId56.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId56
     */
    public String getAgentAgencyId56()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1154, 1164)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId56.
	 * @param value the new value of agentAgencyId56.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId56
     */
    public void setAgentAgencyId56(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId56", 10, value);
        replaceBytes(1154, 1164, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId57.
	 * @return the value of agentAgencyId57.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId57
     */
    public String getAgentAgencyId57()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1164, 1174)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId57.
	 * @param value the new value of agentAgencyId57.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId57
     */
    public void setAgentAgencyId57(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId57", 10, value);
        replaceBytes(1164, 1174, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId58.
	 * @return the value of agentAgencyId58.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId58
     */
    public String getAgentAgencyId58()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1174, 1184)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId58.
	 * @param value the new value of agentAgencyId58.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId58
     */
    public void setAgentAgencyId58(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId58", 10, value);
        replaceBytes(1174, 1184, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId59.
	 * @return the value of agentAgencyId59.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId59
     */
    public String getAgentAgencyId59()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1184, 1194)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId59.
	 * @param value the new value of agentAgencyId59.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId59
     */
    public void setAgentAgencyId59(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId59", 10, value);
        replaceBytes(1184, 1194, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId60.
	 * @return the value of agentAgencyId60.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId60
     */
    public String getAgentAgencyId60()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1194, 1204)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId60.
	 * @param value the new value of agentAgencyId60.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId60
     */
    public void setAgentAgencyId60(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId60", 10, value);
        replaceBytes(1194, 1204, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId61.
	 * @return the value of agentAgencyId61.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId61
     */
    public String getAgentAgencyId61()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1204, 1214)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId61.
	 * @param value the new value of agentAgencyId61.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId61
     */
    public void setAgentAgencyId61(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId61", 10, value);
        replaceBytes(1204, 1214, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId62.
	 * @return the value of agentAgencyId62.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId62
     */
    public String getAgentAgencyId62()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1214, 1224)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId62.
	 * @param value the new value of agentAgencyId62.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId62
     */
    public void setAgentAgencyId62(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId62", 10, value);
        replaceBytes(1214, 1224, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId63.
	 * @return the value of agentAgencyId63.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId63
     */
    public String getAgentAgencyId63()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1224, 1234)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId63.
	 * @param value the new value of agentAgencyId63.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId63
     */
    public void setAgentAgencyId63(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId63", 10, value);
        replaceBytes(1224, 1234, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId64.
	 * @return the value of agentAgencyId64.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId64
     */
    public String getAgentAgencyId64()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1234, 1244)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId64.
	 * @param value the new value of agentAgencyId64.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId64
     */
    public void setAgentAgencyId64(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId64", 10, value);
        replaceBytes(1234, 1244, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId65.
	 * @return the value of agentAgencyId65.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId65
     */
    public String getAgentAgencyId65()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1244, 1254)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId65.
	 * @param value the new value of agentAgencyId65.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId65
     */
    public void setAgentAgencyId65(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId65", 10, value);
        replaceBytes(1244, 1254, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId66.
	 * @return the value of agentAgencyId66.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId66
     */
    public String getAgentAgencyId66()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1254, 1264)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId66.
	 * @param value the new value of agentAgencyId66.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId66
     */
    public void setAgentAgencyId66(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId66", 10, value);
        replaceBytes(1254, 1264, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId67.
	 * @return the value of agentAgencyId67.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId67
     */
    public String getAgentAgencyId67()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1264, 1274)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId67.
	 * @param value the new value of agentAgencyId67.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId67
     */
    public void setAgentAgencyId67(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId67", 10, value);
        replaceBytes(1264, 1274, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId68.
	 * @return the value of agentAgencyId68.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId68
     */
    public String getAgentAgencyId68()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1274, 1284)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId68.
	 * @param value the new value of agentAgencyId68.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId68
     */
    public void setAgentAgencyId68(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId68", 10, value);
        replaceBytes(1274, 1284, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId69.
	 * @return the value of agentAgencyId69.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId69
     */
    public String getAgentAgencyId69()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1284, 1294)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId69.
	 * @param value the new value of agentAgencyId69.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId69
     */
    public void setAgentAgencyId69(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId69", 10, value);
        replaceBytes(1284, 1294, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId70.
	 * @return the value of agentAgencyId70.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId70
     */
    public String getAgentAgencyId70()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1294, 1304)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId70.
	 * @param value the new value of agentAgencyId70.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId70
     */
    public void setAgentAgencyId70(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId70", 10, value);
        replaceBytes(1294, 1304, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId71.
	 * @return the value of agentAgencyId71.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId71
     */
    public String getAgentAgencyId71()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1304, 1314)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId71.
	 * @param value the new value of agentAgencyId71.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId71
     */
    public void setAgentAgencyId71(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId71", 10, value);
        replaceBytes(1304, 1314, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of agentAgencyId72.
	 * @return the value of agentAgencyId72.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentAgencyId72
     */
    public String getAgentAgencyId72()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(1314, 1324)).trim();
    }
    	
    /**
     * Set the value of agentAgencyId72.
	 * @param value the new value of agentAgencyId72.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAgentAgencyId72
     */
    public void setAgentAgencyId72(String value)
        throws CopyObjectException
    {
        validateString("agentAgencyId72", 10, value);
        replaceBytes(1314, 1324, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getMailingLabelRequestAddErrorCode(), e);
		validateField("stateCode", getStateCode(), e);
		validateField("orderOption", getOrderOption(), e);
		validateField("nbrOfLabelsR", getNbrOfLabelsR(), e);
		validateField("achievementCode", getAchievementCode(), e);
		validateField("agentAgencyStatus", getAgentAgencyStatus(), e);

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
        addDetail(prefix, "RdwLength", detailList);
        addDetail(prefix, "CompanyCode", detailList);
        addDetail(prefix, "PolicyNumber", detailList);
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "AgentProfile", detailList);
        addDetail(prefix, "TrxCode", detailList);
        addDetail(prefix, "EffectiveDate", detailList);
        addDetail(prefix, "DateProcessed", detailList);
        addDetail(prefix, "TimeProcessed", detailList);
        addDetail(prefix, "GroupProcessIndicator", detailList);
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
        addDetail(prefix, "ProductCode", detailList);
        addDetail(prefix, "SystemYear", detailList);
        addDetail(prefix, "SystemMonth", detailList);
        addDetail(prefix, "SystemDay", detailList);
        addDetail(prefix, "HourAndMinute", detailList);
        addDetail(prefix, "InternExternInd", detailList);
        addDetail(prefix, "BatchCode", detailList);
        addDetail(prefix, "SequenceNo", detailList);
        addDetail(prefix, "ClientIdNumber", detailList);
        addDetail(prefix, "AdmnPostNumber", detailList);
        addDetail(prefix, "OrigEffectiveDate", detailList);
        addDetail(prefix, "RecordType", detailList);
        addDetail(prefix, "ActionInd", detailList);
        addDetail(prefix, "HistoryProcessDate", detailList);
        addDetail(prefix, "PplusFutureUse", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "MailingLabelRequestAddErrorCode", getMailingLabelRequestAddErrorCode()));
        addDetail(prefix, "FundNumber", detailList);
        addDetail(prefix, "TradePartnerIdNum", detailList);
        addDetail(prefix, "ClearinghouseName", detailList);
        addDetail(prefix, "TradePartnerCtlNum", detailList);
        addDetail(prefix, "ClearinghouseCtlNum", detailList);
        addDetail(prefix, "DistribCustAcctNum", detailList);
        addDetail(prefix, "DistribTrxIdNum", detailList);
        addDetail(prefix, "ApplicationCtlNum", detailList);
        addDetail(prefix, "FillerFutureUse", detailList);
        addDetail(prefix, "OriginatorId", detailList);
        addDetail(prefix, "StateCode", detailList);
        addDetail(prefix, "DistributionOption", detailList);
        addDetail(prefix, "AgentInd", detailList);
        addDetail(prefix, "AgencyInd", detailList);
        addDetail(prefix, "OrderOption", detailList);
        addDetail(prefix, "NbrOfLabelsR", detailList);
        addDetail(prefix, "AchievementCode", detailList);
        addDetail(prefix, "SetPrintOption", detailList);
        addDetail(prefix, "AgentAgencyStatus", detailList);
        addDetail(prefix, "AddressOption", detailList);
        addDetail(prefix, "AgentAgencyId1", detailList);
        addDetail(prefix, "AgentAgencyId2", detailList);
        addDetail(prefix, "AgentAgencyId3", detailList);
        addDetail(prefix, "AgentAgencyId4", detailList);
        addDetail(prefix, "AgentAgencyId5", detailList);
        addDetail(prefix, "AgentAgencyId6", detailList);
        addDetail(prefix, "AgentAgencyId7", detailList);
        addDetail(prefix, "AgentAgencyId8", detailList);
        addDetail(prefix, "AgentAgencyId9", detailList);
        addDetail(prefix, "AgentAgencyId10", detailList);
        addDetail(prefix, "AgentAgencyId11", detailList);
        addDetail(prefix, "AgentAgencyId12", detailList);
        addDetail(prefix, "AgentAgencyId13", detailList);
        addDetail(prefix, "AgentAgencyId14", detailList);
        addDetail(prefix, "AgentAgencyId15", detailList);
        addDetail(prefix, "AgentAgencyId16", detailList);
        addDetail(prefix, "AgentAgencyId17", detailList);
        addDetail(prefix, "AgentAgencyId18", detailList);
        addDetail(prefix, "AgentAgencyId19", detailList);
        addDetail(prefix, "AgentAgencyId20", detailList);
        addDetail(prefix, "AgentAgencyId21", detailList);
        addDetail(prefix, "AgentAgencyId22", detailList);
        addDetail(prefix, "AgentAgencyId23", detailList);
        addDetail(prefix, "AgentAgencyId24", detailList);
        addDetail(prefix, "AgentAgencyId25", detailList);
        addDetail(prefix, "AgentAgencyId26", detailList);
        addDetail(prefix, "AgentAgencyId27", detailList);
        addDetail(prefix, "AgentAgencyId28", detailList);
        addDetail(prefix, "AgentAgencyId29", detailList);
        addDetail(prefix, "AgentAgencyId30", detailList);
        addDetail(prefix, "AgentAgencyId31", detailList);
        addDetail(prefix, "AgentAgencyId32", detailList);
        addDetail(prefix, "AgentAgencyId33", detailList);
        addDetail(prefix, "AgentAgencyId34", detailList);
        addDetail(prefix, "AgentAgencyId35", detailList);
        addDetail(prefix, "AgentAgencyId36", detailList);
        addDetail(prefix, "AgentAgencyId37", detailList);
        addDetail(prefix, "AgentAgencyId38", detailList);
        addDetail(prefix, "AgentAgencyId39", detailList);
        addDetail(prefix, "AgentAgencyId40", detailList);
        addDetail(prefix, "AgentAgencyId41", detailList);
        addDetail(prefix, "AgentAgencyId42", detailList);
        addDetail(prefix, "AgentAgencyId43", detailList);
        addDetail(prefix, "AgentAgencyId44", detailList);
        addDetail(prefix, "AgentAgencyId45", detailList);
        addDetail(prefix, "AgentAgencyId46", detailList);
        addDetail(prefix, "AgentAgencyId47", detailList);
        addDetail(prefix, "AgentAgencyId48", detailList);
        addDetail(prefix, "AgentAgencyId49", detailList);
        addDetail(prefix, "AgentAgencyId50", detailList);
        addDetail(prefix, "AgentAgencyId51", detailList);
        addDetail(prefix, "AgentAgencyId52", detailList);
        addDetail(prefix, "AgentAgencyId53", detailList);
        addDetail(prefix, "AgentAgencyId54", detailList);
        addDetail(prefix, "AgentAgencyId55", detailList);
        addDetail(prefix, "AgentAgencyId56", detailList);
        addDetail(prefix, "AgentAgencyId57", detailList);
        addDetail(prefix, "AgentAgencyId58", detailList);
        addDetail(prefix, "AgentAgencyId59", detailList);
        addDetail(prefix, "AgentAgencyId60", detailList);
        addDetail(prefix, "AgentAgencyId61", detailList);
        addDetail(prefix, "AgentAgencyId62", detailList);
        addDetail(prefix, "AgentAgencyId63", detailList);
        addDetail(prefix, "AgentAgencyId64", detailList);
        addDetail(prefix, "AgentAgencyId65", detailList);
        addDetail(prefix, "AgentAgencyId66", detailList);
        addDetail(prefix, "AgentAgencyId67", detailList);
        addDetail(prefix, "AgentAgencyId68", detailList);
        addDetail(prefix, "AgentAgencyId69", detailList);
        addDetail(prefix, "AgentAgencyId70", detailList);
        addDetail(prefix, "AgentAgencyId71", detailList);
        addDetail(prefix, "AgentAgencyId72", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("RdwLength", getRdwLength());
        builder.append("CompanyCode", getCompanyCode());
        builder.append("PolicyNumber", getPolicyNumber());
        builder.append("AgentId", getAgentId());
        builder.append("AgentProfile", getAgentProfile());
        builder.append("TrxCode", getTrxCode());
        builder.append("EffectiveDate", getEffectiveDate());
        builder.append("DateProcessed", getDateProcessed());
        builder.append("TimeProcessed", getTimeProcessed());
        builder.append("GroupProcessIndicator", getGroupProcessIndicator());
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
        builder.append("ProductCode", getProductCode());
        builder.append("SystemYear", getSystemYear());
        builder.append("SystemMonth", getSystemMonth());
        builder.append("SystemDay", getSystemDay());
        builder.append("HourAndMinute", getHourAndMinute());
        builder.append("InternExternInd", getInternExternInd());
        builder.append("BatchCode", getBatchCode());
        builder.append("SequenceNo", getSequenceNo());
        builder.append("ClientIdNumber", getClientIdNumber());
        builder.append("AdmnPostNumber", getAdmnPostNumber());
        builder.append("OrigEffectiveDate", getOrigEffectiveDate());
        builder.append("RecordType", getRecordType());
        builder.append("ActionInd", getActionInd());
        builder.append("HistoryProcessDate", getHistoryProcessDate());
        builder.append("PplusFutureUse", getPplusFutureUse());
        builder.append("MailingLabelRequestAddErrorCode", getMailingLabelRequestAddErrorCode());
        builder.append("FundNumber", getFundNumber());
        builder.append("TradePartnerIdNum", getTradePartnerIdNum());
        builder.append("ClearinghouseName", getClearinghouseName());
        builder.append("TradePartnerCtlNum", getTradePartnerCtlNum());
        builder.append("ClearinghouseCtlNum", getClearinghouseCtlNum());
        builder.append("DistribCustAcctNum", getDistribCustAcctNum());
        builder.append("DistribTrxIdNum", getDistribTrxIdNum());
        builder.append("ApplicationCtlNum", getApplicationCtlNum());
        builder.append("FillerFutureUse", getFillerFutureUse());
        builder.append("OriginatorId", getOriginatorId());
        builder.append("StateCode", getStateCode());
        builder.append("DistributionOption", getDistributionOption());
        builder.append("AgentInd", getAgentInd());
        builder.append("AgencyInd", getAgencyInd());
        builder.append("OrderOption", getOrderOption());
        builder.append("NbrOfLabelsR", getNbrOfLabelsR());
        builder.append("NbrOfLabels", getNbrOfLabels());
        builder.append("AchievementCode", getAchievementCode());
        builder.append("SetPrintOption", getSetPrintOption());
        builder.append("AgentAgencyStatus", getAgentAgencyStatus());
        builder.append("AddressOption", getAddressOption());
        builder.append("AgentAgencyId1", getAgentAgencyId1());
        builder.append("AgentAgencyId2", getAgentAgencyId2());
        builder.append("AgentAgencyId3", getAgentAgencyId3());
        builder.append("AgentAgencyId4", getAgentAgencyId4());
        builder.append("AgentAgencyId5", getAgentAgencyId5());
        builder.append("AgentAgencyId6", getAgentAgencyId6());
        builder.append("AgentAgencyId7", getAgentAgencyId7());
        builder.append("AgentAgencyId8", getAgentAgencyId8());
        builder.append("AgentAgencyId9", getAgentAgencyId9());
        builder.append("AgentAgencyId10", getAgentAgencyId10());
        builder.append("AgentAgencyId11", getAgentAgencyId11());
        builder.append("AgentAgencyId12", getAgentAgencyId12());
        builder.append("AgentAgencyId13", getAgentAgencyId13());
        builder.append("AgentAgencyId14", getAgentAgencyId14());
        builder.append("AgentAgencyId15", getAgentAgencyId15());
        builder.append("AgentAgencyId16", getAgentAgencyId16());
        builder.append("AgentAgencyId17", getAgentAgencyId17());
        builder.append("AgentAgencyId18", getAgentAgencyId18());
        builder.append("AgentAgencyId19", getAgentAgencyId19());
        builder.append("AgentAgencyId20", getAgentAgencyId20());
        builder.append("AgentAgencyId21", getAgentAgencyId21());
        builder.append("AgentAgencyId22", getAgentAgencyId22());
        builder.append("AgentAgencyId23", getAgentAgencyId23());
        builder.append("AgentAgencyId24", getAgentAgencyId24());
        builder.append("AgentAgencyId25", getAgentAgencyId25());
        builder.append("AgentAgencyId26", getAgentAgencyId26());
        builder.append("AgentAgencyId27", getAgentAgencyId27());
        builder.append("AgentAgencyId28", getAgentAgencyId28());
        builder.append("AgentAgencyId29", getAgentAgencyId29());
        builder.append("AgentAgencyId30", getAgentAgencyId30());
        builder.append("AgentAgencyId31", getAgentAgencyId31());
        builder.append("AgentAgencyId32", getAgentAgencyId32());
        builder.append("AgentAgencyId33", getAgentAgencyId33());
        builder.append("AgentAgencyId34", getAgentAgencyId34());
        builder.append("AgentAgencyId35", getAgentAgencyId35());
        builder.append("AgentAgencyId36", getAgentAgencyId36());
        builder.append("AgentAgencyId37", getAgentAgencyId37());
        builder.append("AgentAgencyId38", getAgentAgencyId38());
        builder.append("AgentAgencyId39", getAgentAgencyId39());
        builder.append("AgentAgencyId40", getAgentAgencyId40());
        builder.append("AgentAgencyId41", getAgentAgencyId41());
        builder.append("AgentAgencyId42", getAgentAgencyId42());
        builder.append("AgentAgencyId43", getAgentAgencyId43());
        builder.append("AgentAgencyId44", getAgentAgencyId44());
        builder.append("AgentAgencyId45", getAgentAgencyId45());
        builder.append("AgentAgencyId46", getAgentAgencyId46());
        builder.append("AgentAgencyId47", getAgentAgencyId47());
        builder.append("AgentAgencyId48", getAgentAgencyId48());
        builder.append("AgentAgencyId49", getAgentAgencyId49());
        builder.append("AgentAgencyId50", getAgentAgencyId50());
        builder.append("AgentAgencyId51", getAgentAgencyId51());
        builder.append("AgentAgencyId52", getAgentAgencyId52());
        builder.append("AgentAgencyId53", getAgentAgencyId53());
        builder.append("AgentAgencyId54", getAgentAgencyId54());
        builder.append("AgentAgencyId55", getAgentAgencyId55());
        builder.append("AgentAgencyId56", getAgentAgencyId56());
        builder.append("AgentAgencyId57", getAgentAgencyId57());
        builder.append("AgentAgencyId58", getAgentAgencyId58());
        builder.append("AgentAgencyId59", getAgentAgencyId59());
        builder.append("AgentAgencyId60", getAgentAgencyId60());
        builder.append("AgentAgencyId61", getAgentAgencyId61());
        builder.append("AgentAgencyId62", getAgentAgencyId62());
        builder.append("AgentAgencyId63", getAgentAgencyId63());
        builder.append("AgentAgencyId64", getAgentAgencyId64());
        builder.append("AgentAgencyId65", getAgentAgencyId65());
        builder.append("AgentAgencyId66", getAgentAgencyId66());
        builder.append("AgentAgencyId67", getAgentAgencyId67());
        builder.append("AgentAgencyId68", getAgentAgencyId68());
        builder.append("AgentAgencyId69", getAgentAgencyId69());
        builder.append("AgentAgencyId70", getAgentAgencyId70());
        builder.append("AgentAgencyId71", getAgentAgencyId71());
        builder.append("AgentAgencyId72", getAgentAgencyId72());
        return builder.toString();
	}
}
