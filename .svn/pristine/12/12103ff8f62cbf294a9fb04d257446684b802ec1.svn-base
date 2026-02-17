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

import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarningsAccumEarnOcc;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators;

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
 *  Copy Object class that represents copybook CXGDOAEX.
 */
public class MiscellaneousEarningsAccumEarnOccCopyObject
    extends CopyObject 
    implements MiscellaneousEarningsAccumEarnOcc 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
  
    /** List to support MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators occurs. */
    private List<MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators> miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators;

    /**
	 * Default MiscellaneousEarningsAccumEarnOccCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MiscellaneousEarningsAccumEarnOccCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[2334];
        try {
            setCompanyCode("");
            setAgentId("");
            setSegmentId("");
            setPeriodEndDate(null);
            replaceBytes(23, 45, convertToHost(Converter.ALPHANUM, 22, 0, ""));
            setNonCommissionEarnings(new Double(0.0));
            setSalaryEarnings(new Double(0.0));
            setExpenseReimbursements(new Double(0.0));
            setAdvanceInterestCharges(new Double(0.0));
            setSecondary1InterestCharges(new Double(0.0));
            setSecondary2InterestCharges(new Double(0.0));
            setInterestEarnings(new Double(0.0));
            setUnrecognizedInterest(new Double(0.0));
            setMiscNonTaxableEarnings(new Double(0.0));
            setTotalMiscDeductions(new Double(0.0));
            setTaxablePayeePaidEarnings(new Double(0.0));
            setNontaxablePayeePaidEarnings(new Double(0.0));
            miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators = new FixedSizeArrayList<MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators>(20);
            MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject miscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject = new MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject();
            for (int i=0; i<20; i++) {
                int start = 117 + (i * 104);
                int end = start + 104;
                replaceBytes(start, end, miscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject.toBytes());
            }
            setUserArea1("");
            setUserArea2("");
            replaceBytes(2317, 2334, convertToHost(Converter.ALPHANUM, 17, 0, ""));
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
            //bypass occurs group miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators
        }
        catch (NumberFormatException nfE) {
            throw new CopyObjectException(nfE.getMessage());
        }

        initialized = true;
    }

    /**
	 * Create a MiscellaneousEarningsAccumEarnOccCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MiscellaneousEarningsAccumEarnOccCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 2334)
            throw new CopyObjectException("Invalid length for MiscellaneousEarningsAccumEarnOcc copybook, length must be less than 2334 but length is " + copybookData.length);
               
        // initialize byte array
        init(userContext);
        
        // copy the given copybook data into byte array
        System.arraycopy(copybookData, 0, bytes, 0, copybookData.length);
        
        miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators = new FixedSizeArrayList<MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators>(20);
        for (int i=0; i<20; i++) {
            int start = 117 + (i * 104);
            int end = start + 104;
            MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject miscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject = new MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject(userContext, getBytes(start, end));
            if (miscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject.isMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsPopulated())
                miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators.add(miscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject);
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
		return "CXGDOAEX";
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
        for (int i=0; i<miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators.size(); i++) {
            int start = 117 + (i * 104);
            int end = start + 104;
            replaceBytes(start, end, ((MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject)miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators.get(i)).toBytes());
        }
        
        MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject miscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject = new MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject();
        for (int i=miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators.size(); i<20; i++) {
            int start = 117 + (i * 104);
            int end = start + 104;
            replaceBytes(start, end, miscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject.toBytes());
        }
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isMiscellaneousEarningsAccumEarnOccPopulated()
        throws CopyObjectException
    {
        if (getCompanyCode().trim().length() != 0)
            return true;
        if (getAgentId().trim().length() != 0)
            return true;
        if (getSegmentId().trim().length() != 0)
            return true;
        if (getPeriodEndDate() != null)
            return true;
        if (getNonCommissionEarnings().doubleValue() != 0.0)
            return true;
        if (getSalaryEarnings().doubleValue() != 0.0)
            return true;
        if (getExpenseReimbursements().doubleValue() != 0.0)
            return true;
        if (getAdvanceInterestCharges().doubleValue() != 0.0)
            return true;
        if (getSecondary1InterestCharges().doubleValue() != 0.0)
            return true;
        if (getSecondary2InterestCharges().doubleValue() != 0.0)
            return true;
        if (getInterestEarnings().doubleValue() != 0.0)
            return true;
        if (getUnrecognizedInterest().doubleValue() != 0.0)
            return true;
        if (getMiscNonTaxableEarnings().doubleValue() != 0.0)
            return true;
        if (getTotalMiscDeductions().doubleValue() != 0.0)
            return true;
        if (getTaxablePayeePaidEarnings().doubleValue() != 0.0)
            return true;
        if (getNontaxablePayeePaidEarnings().doubleValue() != 0.0)
            return true;
        for (int i=0; i<miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators.size(); i++) {
            MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject miscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject = (MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject)miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators.get(i); 
            if (miscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject.isMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsPopulated())
                return true;
        }
        if (getUserArea1().trim().length() != 0)
            return true;
        if (getUserArea2().trim().length() != 0)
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
     * Get the value of agentId.
	 * @return the value of agentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAgentId
     */
    public String getAgentId()
    {
        return convertFromHost(Converter.ALPHANUM, 10, 0, getBytes(3, 13)).trim();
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
        replaceBytes(3, 13, convertToHost(Converter.ALPHANUM, 10, 0, value));
    }
    
    /**
     * Get the value of segmentId.
	 * @return the value of segmentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSegmentId
     */
    public String getSegmentId()
    {
        return convertFromHost(Converter.ALPHANUM, 2, 0, getBytes(13, 15)).trim();
    }
    	
    /**
     * Set the value of segmentId.
	 * @param value the new value of segmentId.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSegmentId
     */
    public void setSegmentId(String value)
        throws CopyObjectException
    {
        validateString("segmentId", 2, value);
        replaceBytes(13, 15, convertToHost(Converter.ALPHANUM, 2, 0, value));
    }
    
    /**
     * Get the value of periodEndDate.
	 * @return the value of periodEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setPeriodEndDate
     */
    public Date getPeriodEndDate()
    {
        return getDate(15, 23);
    }
    	
    /**
     * Set the value of periodEndDate.
	 * @param value the new value of periodEndDate.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getPeriodEndDate
     */
    public void setPeriodEndDate(Date value)
        throws CopyObjectException
    {
        setDate("periodEndDate", 15, 23, value);
    }
    
    /**
     * Get the value of nonCommissionEarnings.
	 * @return the value of nonCommissionEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNonCommissionEarnings
     */
    public Double getNonCommissionEarnings()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(45, 51)));
    }
    	
    /**
     * Set the value of nonCommissionEarnings.
	 * @param value the new value of nonCommissionEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNonCommissionEarnings
     */
    public void setNonCommissionEarnings(Double value)
        throws CopyObjectException
    {
        validateDouble("nonCommissionEarnings", 6, 2, value);
        replaceBytes(45, 51, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of salaryEarnings.
	 * @return the value of salaryEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSalaryEarnings
     */
    public Double getSalaryEarnings()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(51, 57)));
    }
    	
    /**
     * Set the value of salaryEarnings.
	 * @param value the new value of salaryEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSalaryEarnings
     */
    public void setSalaryEarnings(Double value)
        throws CopyObjectException
    {
        validateDouble("salaryEarnings", 6, 2, value);
        replaceBytes(51, 57, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of expenseReimbursements.
	 * @return the value of expenseReimbursements.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setExpenseReimbursements
     */
    public Double getExpenseReimbursements()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(57, 63)));
    }
    	
    /**
     * Set the value of expenseReimbursements.
	 * @param value the new value of expenseReimbursements.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getExpenseReimbursements
     */
    public void setExpenseReimbursements(Double value)
        throws CopyObjectException
    {
        validateDouble("expenseReimbursements", 6, 2, value);
        replaceBytes(57, 63, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advanceInterestCharges.
	 * @return the value of advanceInterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceInterestCharges
     */
    public Double getAdvanceInterestCharges()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(63, 69)));
    }
    	
    /**
     * Set the value of advanceInterestCharges.
	 * @param value the new value of advanceInterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceInterestCharges
     */
    public void setAdvanceInterestCharges(Double value)
        throws CopyObjectException
    {
        validateDouble("advanceInterestCharges", 6, 2, value);
        replaceBytes(63, 69, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of secondary1InterestCharges.
	 * @return the value of secondary1InterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecondary1InterestCharges
     */
    public Double getSecondary1InterestCharges()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(69, 75)));
    }
    	
    /**
     * Set the value of secondary1InterestCharges.
	 * @param value the new value of secondary1InterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecondary1InterestCharges
     */
    public void setSecondary1InterestCharges(Double value)
        throws CopyObjectException
    {
        validateDouble("secondary1InterestCharges", 6, 2, value);
        replaceBytes(69, 75, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of secondary2InterestCharges.
	 * @return the value of secondary2InterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setSecondary2InterestCharges
     */
    public Double getSecondary2InterestCharges()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(75, 81)));
    }
    	
    /**
     * Set the value of secondary2InterestCharges.
	 * @param value the new value of secondary2InterestCharges.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getSecondary2InterestCharges
     */
    public void setSecondary2InterestCharges(Double value)
        throws CopyObjectException
    {
        validateDouble("secondary2InterestCharges", 6, 2, value);
        replaceBytes(75, 81, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of interestEarnings.
	 * @return the value of interestEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setInterestEarnings
     */
    public Double getInterestEarnings()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(81, 87)));
    }
    	
    /**
     * Set the value of interestEarnings.
	 * @param value the new value of interestEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getInterestEarnings
     */
    public void setInterestEarnings(Double value)
        throws CopyObjectException
    {
        validateDouble("interestEarnings", 6, 2, value);
        replaceBytes(81, 87, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of unrecognizedInterest.
	 * @return the value of unrecognizedInterest.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUnrecognizedInterest
     */
    public Double getUnrecognizedInterest()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(87, 93)));
    }
    	
    /**
     * Set the value of unrecognizedInterest.
	 * @param value the new value of unrecognizedInterest.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUnrecognizedInterest
     */
    public void setUnrecognizedInterest(Double value)
        throws CopyObjectException
    {
        validateDouble("unrecognizedInterest", 6, 2, value);
        replaceBytes(87, 93, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of miscNonTaxableEarnings.
	 * @return the value of miscNonTaxableEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setMiscNonTaxableEarnings
     */
    public Double getMiscNonTaxableEarnings()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(93, 99)));
    }
    	
    /**
     * Set the value of miscNonTaxableEarnings.
	 * @param value the new value of miscNonTaxableEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getMiscNonTaxableEarnings
     */
    public void setMiscNonTaxableEarnings(Double value)
        throws CopyObjectException
    {
        validateDouble("miscNonTaxableEarnings", 6, 2, value);
        replaceBytes(93, 99, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of totalMiscDeductions.
	 * @return the value of totalMiscDeductions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalMiscDeductions
     */
    public Double getTotalMiscDeductions()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(99, 105)));
    }
    	
    /**
     * Set the value of totalMiscDeductions.
	 * @param value the new value of totalMiscDeductions.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalMiscDeductions
     */
    public void setTotalMiscDeductions(Double value)
        throws CopyObjectException
    {
        validateDouble("totalMiscDeductions", 6, 2, value);
        replaceBytes(99, 105, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of taxablePayeePaidEarnings.
	 * @return the value of taxablePayeePaidEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTaxablePayeePaidEarnings
     */
    public Double getTaxablePayeePaidEarnings()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(105, 111)));
    }
    	
    /**
     * Set the value of taxablePayeePaidEarnings.
	 * @param value the new value of taxablePayeePaidEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTaxablePayeePaidEarnings
     */
    public void setTaxablePayeePaidEarnings(Double value)
        throws CopyObjectException
    {
        validateDouble("taxablePayeePaidEarnings", 6, 2, value);
        replaceBytes(105, 111, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of nontaxablePayeePaidEarnings.
	 * @return the value of nontaxablePayeePaidEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setNontaxablePayeePaidEarnings
     */
    public Double getNontaxablePayeePaidEarnings()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(111, 117)));
    }
    	
    /**
     * Set the value of nontaxablePayeePaidEarnings.
	 * @param value the new value of nontaxablePayeePaidEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getNontaxablePayeePaidEarnings
     */
    public void setNontaxablePayeePaidEarnings(Double value)
        throws CopyObjectException
    {
        validateDouble("nontaxablePayeePaidEarnings", 6, 2, value);
        replaceBytes(111, 117, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get List supporting miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators occurs.
	 * @return the list supporting miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators occurs.
	 */
    public List<MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators> getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators() {
        return miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators;
    }
    
    /**
     * Create an new instance of MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject.
	 * @return the new instance.
	 * @throws CopyObjectException If conversion fails.
	 */
    public MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators createMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators() 
        throws CopyObjectException
    {
        MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject obj = new MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject();
        obj.init(getUserContext());
        return obj;
    }
    
    /**
     *  Remove an instance of MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject from List supporting miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators occurs.
	 *  @param value The object to remove.
	 *  @return true if the object was removed.
     */
    public boolean removeMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators(MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators value) {
        return miscellaneousEarningsAccumEarnOccBusinessLevelAccumulators.remove(value);
    }
    
    /**
     * Get the value of userArea1.
	 * @return the value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea1
     */
    public String getUserArea1()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(2197, 2257)).trim();
    }
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value)
        throws CopyObjectException
    {
        validateString("userArea1", 60, value);
        replaceBytes(2197, 2257, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    
    /**
     * Get the value of userArea2.
	 * @return the value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setUserArea2
     */
    public String getUserArea2()
    {
        return convertFromHost(Converter.ALPHANUM, 60, 0, getBytes(2257, 2317)).trim();
    }
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value)
        throws CopyObjectException
    {
        validateString("userArea2", 60, value);
        replaceBytes(2257, 2317, convertToHost(Converter.ALPHANUM, 60, 0, value));
    }
    /**
	 * Validate this copy object.
	 * @throws ServiceValidationException If there is invalid data.
	 */
    public void validate()
		throws ServiceValidationException
    {
		ServiceValidationException e = new ServiceValidationException();

        validate(getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators(), e);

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
        addDetail(prefix, "AgentId", detailList);
        addDetail(prefix, "SegmentId", detailList);
        addDetail(prefix, "PeriodEndDate", detailList);
        addDetail(prefix, "NonCommissionEarnings", detailList);
        addDetail(prefix, "SalaryEarnings", detailList);
        addDetail(prefix, "ExpenseReimbursements", detailList);
        addDetail(prefix, "AdvanceInterestCharges", detailList);
        addDetail(prefix, "Secondary1InterestCharges", detailList);
        addDetail(prefix, "Secondary2InterestCharges", detailList);
        addDetail(prefix, "InterestEarnings", detailList);
        addDetail(prefix, "UnrecognizedInterest", detailList);
        addDetail(prefix, "MiscNonTaxableEarnings", detailList);
        addDetail(prefix, "TotalMiscDeductions", detailList);
        addDetail(prefix, "TaxablePayeePaidEarnings", detailList);
        addDetail(prefix, "NontaxablePayeePaidEarnings", detailList);
		detailList.addAll(HistoryDetailItem.buildList(prefix + "MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators", getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators()));
        addDetail(prefix, "UserArea1", detailList);
        addDetail(prefix, "UserArea2", detailList);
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
        builder.append("AgentId", getAgentId());
        builder.append("SegmentId", getSegmentId());
        builder.append("PeriodEndDate", getPeriodEndDate());
        builder.append("NonCommissionEarnings", getNonCommissionEarnings());
        builder.append("SalaryEarnings", getSalaryEarnings());
        builder.append("ExpenseReimbursements", getExpenseReimbursements());
        builder.append("AdvanceInterestCharges", getAdvanceInterestCharges());
        builder.append("Secondary1InterestCharges", getSecondary1InterestCharges());
        builder.append("Secondary2InterestCharges", getSecondary2InterestCharges());
        builder.append("InterestEarnings", getInterestEarnings());
        builder.append("UnrecognizedInterest", getUnrecognizedInterest());
        builder.append("MiscNonTaxableEarnings", getMiscNonTaxableEarnings());
        builder.append("TotalMiscDeductions", getTotalMiscDeductions());
        builder.append("TaxablePayeePaidEarnings", getTaxablePayeePaidEarnings());
        builder.append("NontaxablePayeePaidEarnings", getNontaxablePayeePaidEarnings());
        builder.append("MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators", getMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators());
        builder.append("UserArea1", getUserArea1());
        builder.append("UserArea2", getUserArea2());
        return builder.toString();
	}
}
