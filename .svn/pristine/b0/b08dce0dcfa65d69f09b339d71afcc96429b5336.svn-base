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

import com.csc.fsg.life.pplus.policy.bo.PlanInfoIndexPlanInformation;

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
 *  Copy Object class that represents copybook PLANTEST.
 */
public class PlanInfoIndexPlanInformationCopyObject
    extends CopyObject 
    implements PlanInfoIndexPlanInformation 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default PlanInfoIndexPlanInformationCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public PlanInfoIndexPlanInformationCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[99];
        setCompanyCode("");
        setPlanId("");
        setPlanFirstDepositDte(null);
        try {
        	setPlanTermDte(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
        } catch(Exception e) { 
            throw new CopyObjectException(e.getMessage()); 
        }
        setPlanEffDte(null);
        setPlanLastChangeDte(null);
        setPlanLastChangeOperator("");
        setTermReasonCode("");
        setPlanDurDef("");
        setCommissionOptionCode("");
        setBillingIndicator("");
        setAdvanceIndicator("");
        setSpecialCaseIndicator("");
        setPreferredProducer("");
        setPlanUsedByPcr("");
        setPlanTermNextInd("");
        setPlanDelPrevInd("");
        setGroupParticipantInd("");
        setTimeStamp("");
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
        setTermReasonCode(getDefaultString("termReasonCode", PlanInfoIndexPlanInformation.class));

        initialized = true;
    }

    /**
	 * Create a PlanInfoIndexPlanInformationCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public PlanInfoIndexPlanInformationCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 99)
            throw new CopyObjectException("Invalid length for PlanInfoIndexPlanInformation copybook, length must be less than 99 but length is " + copybookData.length);
               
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
		return "PLANTEST";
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
    public boolean isPlanInfoIndexPlanInformationPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getPlanId().trim().length() != 0)
            return true;
        if (getPlanFirstDepositDte() != null)
            return true;
        try {
            if (getPlanTermDte() == null || 
        		    !getPlanTermDte().equals(DateHelper.parseDate9s("99999999", "yyyyMMdd")))
        	    return true;
        } catch(Exception e) { 
            throw new CopyObjectException(e.getMessage()); 
        }
        if (getPlanEffDte() != null)
            return true;
        if (getPlanLastChangeDte() != null)
            return true;
        if (getPlanLastChangeOperator().trim().length() != 0)
            return true;
        if (getTermReasonCode().trim().length() != 0)
            return true;
        if (getPlanDurDef().trim().length() != 0)
            return true;
        if (getCommissionOptionCode().trim().length() != 0)
            return true;
        if (getBillingIndicator().trim().length() != 0)
            return true;
        if (getAdvanceIndicator().trim().length() != 0)
            return true;
        if (getSpecialCaseIndicator().trim().length() != 0)
            return true;
        if (getPreferredProducer().trim().length() != 0)
            return true;
        if (getPlanUsedByPcr().trim().length() != 0)
            return true;
        if (getPlanTermNextInd().trim().length() != 0)
            return true;
        if (getPlanDelPrevInd().trim().length() != 0)
            return true;
        if (getGroupParticipantInd().trim().length() != 0)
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
     * Get the value of planId.
	 * @return the value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanId
     */
    public String getPlanId()
    {
        return convertFromHost(Converter.ALPHANUM, 15, 0, getBytes(3, 18)).trim();
    }
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanId
     */
    public void setPlanId(String value)
        throws CopyObjectException
    {
        validateString("planId", 15, value);
        replaceBytes(3, 18, convertToHost(Converter.ALPHANUM, 15, 0, value));
    }
    
    /**
     * Get the value of planFirstDepositDte.
	 * @return the value of planFirstDepositDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanFirstDepositDte
     */
    public Date getPlanFirstDepositDte()
    {
        return getDate(18, 26);
    }
    	
    /**
     * Set the value of planFirstDepositDte.
	 * @param value the new value of planFirstDepositDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanFirstDepositDte
     */
    public void setPlanFirstDepositDte(Date value)
        throws CopyObjectException
    {
        setDate("planFirstDepositDte", 18, 26, value);
    }
    
    /**
     * Get the value of planTermDte.
	 * @return the value of planTermDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanTermDte
     */
    public Date getPlanTermDte()
    {
        return getDate(26, 34);
    }
    	
    /**
     * Set the value of planTermDte.
	 * @param value the new value of planTermDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanTermDte
     */
    public void setPlanTermDte(Date value)
        throws CopyObjectException
    {
        setDate("planTermDte", 26, 34, value);
    }
    
    /**
     * Get the value of planEffDte.
	 * @return the value of planEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanEffDte
     */
    public Date getPlanEffDte()
    {
        return getDate(34, 42);
    }
    	
    /**
     * Set the value of planEffDte.
	 * @param value the new value of planEffDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanEffDte
     */
    public void setPlanEffDte(Date value)
        throws CopyObjectException
    {
        setDate("planEffDte", 34, 42, value);
    }
    
    /**
     * Get the value of planLastChangeDte.
	 * @return the value of planLastChangeDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanLastChangeDte
     */
    public Date getPlanLastChangeDte()
    {
        return getDate(42, 50);
    }
    	
    /**
     * Set the value of planLastChangeDte.
	 * @param value the new value of planLastChangeDte.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanLastChangeDte
     */
    public void setPlanLastChangeDte(Date value)
        throws CopyObjectException
    {
        setDate("planLastChangeDte", 42, 50, value);
    }
    
    /**
     * Get the value of planLastChangeOperator.
	 * @return the value of planLastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanLastChangeOperator
     */
    public String getPlanLastChangeOperator()
    {
        return convertFromHost(Converter.ALPHANUM, 8, 0, getBytes(50, 58)).trim();
    }
    	
    /**
     * Set the value of planLastChangeOperator.
	 * @param value the new value of planLastChangeOperator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanLastChangeOperator
     */
    public void setPlanLastChangeOperator(String value)
        throws CopyObjectException
    {
        validateString("planLastChangeOperator", 8, value);
        replaceBytes(50, 58, convertToHost(Converter.ALPHANUM, 8, 0, value));
    }
    
    /**
     * Get the value of termReasonCode.
	 * @return the value of termReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTermReasonCode
     */
    public String getTermReasonCode()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(58, 60)).trim();
    }
    	
    /**
     * Set the value of termReasonCode.
	 * @param value the new value of termReasonCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTermReasonCode
     */
    public void setTermReasonCode(String value)
        throws CopyObjectException
    {
        validateString("termReasonCode", 2, value);
        replaceBytes(58, 60, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of planDurDef.
	 * @return the value of planDurDef.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanDurDef
     */
    public String getPlanDurDef()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(60, 61)).trim();
    }
    	
    /**
     * Set the value of planDurDef.
	 * @param value the new value of planDurDef.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanDurDef
     */
    public void setPlanDurDef(String value)
        throws CopyObjectException
    {
        validateString("planDurDef", 1, value);
        replaceBytes(60, 61, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of commissionOptionCode.
	 * @return the value of commissionOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setCommissionOptionCode
     */
    public String getCommissionOptionCode()
    {
        return convertFromHost(Converter.ALPHANUM, 4, 0, getBytes(61, 65)).trim();
    }
    	
    /**
     * Set the value of commissionOptionCode.
	 * @param value the new value of commissionOptionCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getCommissionOptionCode
     */
    public void setCommissionOptionCode(String value)
        throws CopyObjectException
    {
        validateString("commissionOptionCode", 4, value);
        replaceBytes(61, 65, convertToHost(Converter.ALPHANUM, 4, 0, value));
    }
    
    /**
     * Get the value of billingIndicator.
	 * @return the value of billingIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBillingIndicator
     */
    public String getBillingIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(65, 66)).trim();
    }
    	
    /**
     * Set the value of billingIndicator.
	 * @param value the new value of billingIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBillingIndicator
     */
    public void setBillingIndicator(String value)
        throws CopyObjectException
    {
        validateString("billingIndicator", 1, value);
        replaceBytes(65, 66, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of advanceIndicator.
	 * @return the value of advanceIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceIndicator
     */
    public String getAdvanceIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(66, 67)).trim();
    }
    	
    /**
     * Set the value of advanceIndicator.
	 * @param value the new value of advanceIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceIndicator
     */
    public void setAdvanceIndicator(String value)
        throws CopyObjectException
    {
        validateString("advanceIndicator", 1, value);
        replaceBytes(66, 67, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of specialCaseIndicator.
	 * @return the value of specialCaseIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSpecialCaseIndicator
     */
    public String getSpecialCaseIndicator()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(67, 68)).trim();
    }
    	
    /**
     * Set the value of specialCaseIndicator.
	 * @param value the new value of specialCaseIndicator.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSpecialCaseIndicator
     */
    public void setSpecialCaseIndicator(String value)
        throws CopyObjectException
    {
        validateString("specialCaseIndicator", 1, value);
        replaceBytes(67, 68, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of preferredProducer.
	 * @return the value of preferredProducer.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPreferredProducer
     */
    public String getPreferredProducer()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(68, 69)).trim();
    }
    	
    /**
     * Set the value of preferredProducer.
	 * @param value the new value of preferredProducer.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPreferredProducer
     */
    public void setPreferredProducer(String value)
        throws CopyObjectException
    {
        validateString("preferredProducer", 1, value);
        replaceBytes(68, 69, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of planUsedByPcr.
	 * @return the value of planUsedByPcr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanUsedByPcr
     */
    public String getPlanUsedByPcr()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(69, 70)).trim();
    }
    	
    /**
     * Set the value of planUsedByPcr.
	 * @param value the new value of planUsedByPcr.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanUsedByPcr
     */
    public void setPlanUsedByPcr(String value)
        throws CopyObjectException
    {
        validateString("planUsedByPcr", 1, value);
        replaceBytes(69, 70, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of planTermNextInd.
	 * @return the value of planTermNextInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanTermNextInd
     */
    public String getPlanTermNextInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(70, 71)).trim();
    }
    	
    /**
     * Set the value of planTermNextInd.
	 * @param value the new value of planTermNextInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanTermNextInd
     */
    public void setPlanTermNextInd(String value)
        throws CopyObjectException
    {
        validateString("planTermNextInd", 1, value);
        replaceBytes(70, 71, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of planDelPrevInd.
	 * @return the value of planDelPrevInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPlanDelPrevInd
     */
    public String getPlanDelPrevInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(71, 72)).trim();
    }
    	
    /**
     * Set the value of planDelPrevInd.
	 * @param value the new value of planDelPrevInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPlanDelPrevInd
     */
    public void setPlanDelPrevInd(String value)
        throws CopyObjectException
    {
        validateString("planDelPrevInd", 1, value);
        replaceBytes(71, 72, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of groupParticipantInd.
	 * @return the value of groupParticipantInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setGroupParticipantInd
     */
    public String getGroupParticipantInd()
    {
        return convertFromHost(Converter.ALPHANUM, 1, 0, getBytes(72, 73)).trim();
    }
    	
    /**
     * Set the value of groupParticipantInd.
	 * @param value the new value of groupParticipantInd.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getGroupParticipantInd
     */
    public void setGroupParticipantInd(String value)
        throws CopyObjectException
    {
        validateString("groupParticipantInd", 1, value);
        replaceBytes(72, 73, convertToHost(Converter.ALPHANUM, 1, 0, value));
    }
    
    /**
     * Get the value of timeStamp.
	 * @return the value of timeStamp.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTimeStamp
     */
    public String getTimeStamp()
    {
        return convertFromHost(Converter.ALPHANUM, 26, 0, getBytes(73, 99)).trim();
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
        replaceBytes(73, 99, convertToHost(Converter.ALPHANUM, 26, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

		validateField("termReasonCode", getTermReasonCode(), e);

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
        addDetail(prefix, "PlanId", detailList);
        addDetail(prefix, "PlanFirstDepositDte", detailList);
        addDetail(prefix, "PlanTermDte", detailList);
        addDetail(prefix, "PlanEffDte", detailList);
        addDetail(prefix, "PlanLastChangeDte", detailList);
        addDetail(prefix, "PlanLastChangeOperator", detailList);
        addDetail(prefix, "TermReasonCode", detailList);
        addDetail(prefix, "PlanDurDef", detailList);
        addDetail(prefix, "CommissionOptionCode", detailList);
        addDetail(prefix, "BillingIndicator", detailList);
        addDetail(prefix, "AdvanceIndicator", detailList);
        addDetail(prefix, "SpecialCaseIndicator", detailList);
        addDetail(prefix, "PreferredProducer", detailList);
        addDetail(prefix, "PlanUsedByPcr", detailList);
        addDetail(prefix, "PlanTermNextInd", detailList);
        addDetail(prefix, "PlanDelPrevInd", detailList);
        addDetail(prefix, "GroupParticipantInd", detailList);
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
        builder.append("PlanId", getPlanId());
        builder.append("PlanFirstDepositDte", getPlanFirstDepositDte());
        builder.append("PlanTermDte", getPlanTermDte());
        builder.append("PlanEffDte", getPlanEffDte());
        builder.append("PlanLastChangeDte", getPlanLastChangeDte());
        builder.append("PlanLastChangeOperator", getPlanLastChangeOperator());
        builder.append("TermReasonCode", getTermReasonCode());
        builder.append("PlanDurDef", getPlanDurDef());
        builder.append("CommissionOptionCode", getCommissionOptionCode());
        builder.append("BillingIndicator", getBillingIndicator());
        builder.append("AdvanceIndicator", getAdvanceIndicator());
        builder.append("SpecialCaseIndicator", getSpecialCaseIndicator());
        builder.append("PreferredProducer", getPreferredProducer());
        builder.append("PlanUsedByPcr", getPlanUsedByPcr());
        builder.append("PlanTermNextInd", getPlanTermNextInd());
        builder.append("PlanDelPrevInd", getPlanDelPrevInd());
        builder.append("GroupParticipantInd", getGroupParticipantInd());
        builder.append("TimeStamp", getTimeStamp());
        return builder.toString();
	}
}
