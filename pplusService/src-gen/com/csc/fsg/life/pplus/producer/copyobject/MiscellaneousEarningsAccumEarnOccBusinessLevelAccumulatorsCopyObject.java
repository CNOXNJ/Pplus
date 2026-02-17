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
public class MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject
    extends CopyObject 
    implements MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators 
{
	/** Standard apache commons logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	

    /**
	 * Default MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject constructor.  Creates this object and initializes all fields
	 * and sub-objects with default values.  
	 * @throws CopyObjectException If there is an initialization problem.
	 */
    public MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject()
        throws CopyObjectException 
    {
        bytes = new byte[104];
        try {
            setBusinessCode(new Long(0));
            setLevel1FirstYear(new Double(0.0));
            setOverwriteFirstYear(new Double(0.0));
            setLevel1Renewals(new Double(0.0));
            setOverwriteRenewals(new Double(0.0));
            setTotalAdvances(new Double(0.0));
            setAdvancesOffsetByEarnings(new Double(0.0));
            setAdvancesOffsetByRecoupment(new Double(0.0));
            setAdvanceBalance(new Double(0.0));
            setLevel1AssetBasedComm(new Double(0.0));
            setOverwriteAssetBasedComm(new Double(0.0));
            setRetainedCommBalance(new Double(0.0));
            setLevel1CostOfInsurance(new Double(0.0));
            setOverwriteCostOfInsurance(new Double(0.0));
            setLevel1ServiceFees(new Double(0.0));
            setOverwriteServiceFees(new Double(0.0));
            setLevel1ExpenseAllowances(new Double(0.0));
            setOverwriteExpenseAllowances(new Double(0.0));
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
	 * Create a MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject from the specified byte array.
	 * @param userContext The user context.
	 * @param copybookData The byte array to initialize to.
	 * @throws CopyObjectException If initialization fails.
	 */
    public MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsCopyObject(UserContext userContext, byte[] copybookData) 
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
        if (copybookData.length > 104)
            throw new CopyObjectException("Invalid length for MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators copybook, length must be less than 104 but length is " + copybookData.length);
               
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
        return bytes;
    }

    /**
	 * Returns true if this object is populated with data other than default values.
	 * @return true if this object is populated.
	 * @throws CopyObjectException if there is a data access problem.
	 */
    public boolean isMiscellaneousEarningsAccumEarnOccBusinessLevelAccumulatorsPopulated()
        throws CopyObjectException
    {
        if (getBusinessCode().longValue() != 0)
            return true;
        if (getLevel1FirstYear().doubleValue() != 0.0)
            return true;
        if (getOverwriteFirstYear().doubleValue() != 0.0)
            return true;
        if (getLevel1Renewals().doubleValue() != 0.0)
            return true;
        if (getOverwriteRenewals().doubleValue() != 0.0)
            return true;
        if (getTotalAdvances().doubleValue() != 0.0)
            return true;
        if (getAdvancesOffsetByEarnings().doubleValue() != 0.0)
            return true;
        if (getAdvancesOffsetByRecoupment().doubleValue() != 0.0)
            return true;
        if (getAdvanceBalance().doubleValue() != 0.0)
            return true;
        if (getLevel1AssetBasedComm().doubleValue() != 0.0)
            return true;
        if (getOverwriteAssetBasedComm().doubleValue() != 0.0)
            return true;
        if (getRetainedCommBalance().doubleValue() != 0.0)
            return true;
        if (getLevel1CostOfInsurance().doubleValue() != 0.0)
            return true;
        if (getOverwriteCostOfInsurance().doubleValue() != 0.0)
            return true;
        if (getLevel1ServiceFees().doubleValue() != 0.0)
            return true;
        if (getOverwriteServiceFees().doubleValue() != 0.0)
            return true;
        if (getLevel1ExpenseAllowances().doubleValue() != 0.0)
            return true;
        if (getOverwriteExpenseAllowances().doubleValue() != 0.0)
            return true;
        return false;
    }
    
    /**
     * Get the value of businessCode.
	 * @return the value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setBusinessCode
     */
    public Long getBusinessCode()
    {
        return new Long(convertFromHost(Converter.NUMERIC, 2, 0, getBytes(0, 2)));
    }
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(Long value)
        throws CopyObjectException
    {
        if (value == null)
            value = new Long(0);
        else
            validateLong("businessCode", 2, 0, value);
        replaceBytes(0, 2, convertToHost(Converter.NUMERIC, 2, 0, value.toString()));
    }
    
    /**
     * Get the value of level1FirstYear.
	 * @return the value of level1FirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1FirstYear
     */
    public Double getLevel1FirstYear()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(2, 8)));
    }
    	
    /**
     * Set the value of level1FirstYear.
	 * @param value the new value of level1FirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1FirstYear
     */
    public void setLevel1FirstYear(Double value)
        throws CopyObjectException
    {
        validateDouble("level1FirstYear", 6, 2, value);
        replaceBytes(2, 8, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of overwriteFirstYear.
	 * @return the value of overwriteFirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverwriteFirstYear
     */
    public Double getOverwriteFirstYear()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(8, 14)));
    }
    	
    /**
     * Set the value of overwriteFirstYear.
	 * @param value the new value of overwriteFirstYear.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverwriteFirstYear
     */
    public void setOverwriteFirstYear(Double value)
        throws CopyObjectException
    {
        validateDouble("overwriteFirstYear", 6, 2, value);
        replaceBytes(8, 14, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of level1Renewals.
	 * @return the value of level1Renewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1Renewals
     */
    public Double getLevel1Renewals()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(14, 20)));
    }
    	
    /**
     * Set the value of level1Renewals.
	 * @param value the new value of level1Renewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1Renewals
     */
    public void setLevel1Renewals(Double value)
        throws CopyObjectException
    {
        validateDouble("level1Renewals", 6, 2, value);
        replaceBytes(14, 20, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of overwriteRenewals.
	 * @return the value of overwriteRenewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverwriteRenewals
     */
    public Double getOverwriteRenewals()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(20, 26)));
    }
    	
    /**
     * Set the value of overwriteRenewals.
	 * @param value the new value of overwriteRenewals.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverwriteRenewals
     */
    public void setOverwriteRenewals(Double value)
        throws CopyObjectException
    {
        validateDouble("overwriteRenewals", 6, 2, value);
        replaceBytes(20, 26, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of totalAdvances.
	 * @return the value of totalAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setTotalAdvances
     */
    public Double getTotalAdvances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(26, 32)));
    }
    	
    /**
     * Set the value of totalAdvances.
	 * @param value the new value of totalAdvances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getTotalAdvances
     */
    public void setTotalAdvances(Double value)
        throws CopyObjectException
    {
        validateDouble("totalAdvances", 6, 2, value);
        replaceBytes(26, 32, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advancesOffsetByEarnings.
	 * @return the value of advancesOffsetByEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvancesOffsetByEarnings
     */
    public Double getAdvancesOffsetByEarnings()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(32, 38)));
    }
    	
    /**
     * Set the value of advancesOffsetByEarnings.
	 * @param value the new value of advancesOffsetByEarnings.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvancesOffsetByEarnings
     */
    public void setAdvancesOffsetByEarnings(Double value)
        throws CopyObjectException
    {
        validateDouble("advancesOffsetByEarnings", 6, 2, value);
        replaceBytes(32, 38, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advancesOffsetByRecoupment.
	 * @return the value of advancesOffsetByRecoupment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvancesOffsetByRecoupment
     */
    public Double getAdvancesOffsetByRecoupment()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(38, 44)));
    }
    	
    /**
     * Set the value of advancesOffsetByRecoupment.
	 * @param value the new value of advancesOffsetByRecoupment.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvancesOffsetByRecoupment
     */
    public void setAdvancesOffsetByRecoupment(Double value)
        throws CopyObjectException
    {
        validateDouble("advancesOffsetByRecoupment", 6, 2, value);
        replaceBytes(38, 44, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of advanceBalance.
	 * @return the value of advanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setAdvanceBalance
     */
    public Double getAdvanceBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(44, 50)));
    }
    	
    /**
     * Set the value of advanceBalance.
	 * @param value the new value of advanceBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getAdvanceBalance
     */
    public void setAdvanceBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("advanceBalance", 6, 2, value);
        replaceBytes(44, 50, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of level1AssetBasedComm.
	 * @return the value of level1AssetBasedComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1AssetBasedComm
     */
    public Double getLevel1AssetBasedComm()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(50, 56)));
    }
    	
    /**
     * Set the value of level1AssetBasedComm.
	 * @param value the new value of level1AssetBasedComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1AssetBasedComm
     */
    public void setLevel1AssetBasedComm(Double value)
        throws CopyObjectException
    {
        validateDouble("level1AssetBasedComm", 6, 2, value);
        replaceBytes(50, 56, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of overwriteAssetBasedComm.
	 * @return the value of overwriteAssetBasedComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverwriteAssetBasedComm
     */
    public Double getOverwriteAssetBasedComm()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(56, 62)));
    }
    	
    /**
     * Set the value of overwriteAssetBasedComm.
	 * @param value the new value of overwriteAssetBasedComm.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverwriteAssetBasedComm
     */
    public void setOverwriteAssetBasedComm(Double value)
        throws CopyObjectException
    {
        validateDouble("overwriteAssetBasedComm", 6, 2, value);
        replaceBytes(56, 62, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of retainedCommBalance.
	 * @return the value of retainedCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setRetainedCommBalance
     */
    public Double getRetainedCommBalance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(62, 68)));
    }
    	
    /**
     * Set the value of retainedCommBalance.
	 * @param value the new value of retainedCommBalance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getRetainedCommBalance
     */
    public void setRetainedCommBalance(Double value)
        throws CopyObjectException
    {
        validateDouble("retainedCommBalance", 6, 2, value);
        replaceBytes(62, 68, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of level1CostOfInsurance.
	 * @return the value of level1CostOfInsurance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1CostOfInsurance
     */
    public Double getLevel1CostOfInsurance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(68, 74)));
    }
    	
    /**
     * Set the value of level1CostOfInsurance.
	 * @param value the new value of level1CostOfInsurance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1CostOfInsurance
     */
    public void setLevel1CostOfInsurance(Double value)
        throws CopyObjectException
    {
        validateDouble("level1CostOfInsurance", 6, 2, value);
        replaceBytes(68, 74, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of overwriteCostOfInsurance.
	 * @return the value of overwriteCostOfInsurance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverwriteCostOfInsurance
     */
    public Double getOverwriteCostOfInsurance()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(74, 80)));
    }
    	
    /**
     * Set the value of overwriteCostOfInsurance.
	 * @param value the new value of overwriteCostOfInsurance.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverwriteCostOfInsurance
     */
    public void setOverwriteCostOfInsurance(Double value)
        throws CopyObjectException
    {
        validateDouble("overwriteCostOfInsurance", 6, 2, value);
        replaceBytes(74, 80, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of level1ServiceFees.
	 * @return the value of level1ServiceFees.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1ServiceFees
     */
    public Double getLevel1ServiceFees()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(80, 86)));
    }
    	
    /**
     * Set the value of level1ServiceFees.
	 * @param value the new value of level1ServiceFees.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1ServiceFees
     */
    public void setLevel1ServiceFees(Double value)
        throws CopyObjectException
    {
        validateDouble("level1ServiceFees", 6, 2, value);
        replaceBytes(80, 86, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of overwriteServiceFees.
	 * @return the value of overwriteServiceFees.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverwriteServiceFees
     */
    public Double getOverwriteServiceFees()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(86, 92)));
    }
    	
    /**
     * Set the value of overwriteServiceFees.
	 * @param value the new value of overwriteServiceFees.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverwriteServiceFees
     */
    public void setOverwriteServiceFees(Double value)
        throws CopyObjectException
    {
        validateDouble("overwriteServiceFees", 6, 2, value);
        replaceBytes(86, 92, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of level1ExpenseAllowances.
	 * @return the value of level1ExpenseAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setLevel1ExpenseAllowances
     */
    public Double getLevel1ExpenseAllowances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(92, 98)));
    }
    	
    /**
     * Set the value of level1ExpenseAllowances.
	 * @param value the new value of level1ExpenseAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getLevel1ExpenseAllowances
     */
    public void setLevel1ExpenseAllowances(Double value)
        throws CopyObjectException
    {
        validateDouble("level1ExpenseAllowances", 6, 2, value);
        replaceBytes(92, 98, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
    }
    
    /**
     * Get the value of overwriteExpenseAllowances.
	 * @return the value of overwriteExpenseAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #setOverwriteExpenseAllowances
     */
    public Double getOverwriteExpenseAllowances()
    {
        return new Double(convertFromHost(Converter.SPACKED, 6, 2, getBytes(98, 104)));
    }
    	
    /**
     * Set the value of overwriteExpenseAllowances.
	 * @param value the new value of overwriteExpenseAllowances.
	 * @throws CopyObjectException If conversion fails.
	 * @see #getOverwriteExpenseAllowances
     */
    public void setOverwriteExpenseAllowances(Double value)
        throws CopyObjectException
    {
        validateDouble("overwriteExpenseAllowances", 6, 2, value);
        replaceBytes(98, 104, convertToHost(Converter.SPACKED, 6, 2, NumberHelper.formatNumberString(value)));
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
        addDetail(prefix, "BusinessCode", detailList);
        addDetail(prefix, "Level1FirstYear", detailList);
        addDetail(prefix, "OverwriteFirstYear", detailList);
        addDetail(prefix, "Level1Renewals", detailList);
        addDetail(prefix, "OverwriteRenewals", detailList);
        addDetail(prefix, "TotalAdvances", detailList);
        addDetail(prefix, "AdvancesOffsetByEarnings", detailList);
        addDetail(prefix, "AdvancesOffsetByRecoupment", detailList);
        addDetail(prefix, "AdvanceBalance", detailList);
        addDetail(prefix, "Level1AssetBasedComm", detailList);
        addDetail(prefix, "OverwriteAssetBasedComm", detailList);
        addDetail(prefix, "RetainedCommBalance", detailList);
        addDetail(prefix, "Level1CostOfInsurance", detailList);
        addDetail(prefix, "OverwriteCostOfInsurance", detailList);
        addDetail(prefix, "Level1ServiceFees", detailList);
        addDetail(prefix, "OverwriteServiceFees", detailList);
        addDetail(prefix, "Level1ExpenseAllowances", detailList);
        addDetail(prefix, "OverwriteExpenseAllowances", detailList);
        return detailList;
	}
	
    /**
     * Return a string that contains the name and value of each property
     * contained on this CopyObject.
	 */
    public String toString()
    {
		ToStringBuilder builder = new ToStringBuilder(this);
        builder.append("BusinessCode", getBusinessCode());
        builder.append("Level1FirstYear", getLevel1FirstYear());
        builder.append("OverwriteFirstYear", getOverwriteFirstYear());
        builder.append("Level1Renewals", getLevel1Renewals());
        builder.append("OverwriteRenewals", getOverwriteRenewals());
        builder.append("TotalAdvances", getTotalAdvances());
        builder.append("AdvancesOffsetByEarnings", getAdvancesOffsetByEarnings());
        builder.append("AdvancesOffsetByRecoupment", getAdvancesOffsetByRecoupment());
        builder.append("AdvanceBalance", getAdvanceBalance());
        builder.append("Level1AssetBasedComm", getLevel1AssetBasedComm());
        builder.append("OverwriteAssetBasedComm", getOverwriteAssetBasedComm());
        builder.append("RetainedCommBalance", getRetainedCommBalance());
        builder.append("Level1CostOfInsurance", getLevel1CostOfInsurance());
        builder.append("OverwriteCostOfInsurance", getOverwriteCostOfInsurance());
        builder.append("Level1ServiceFees", getLevel1ServiceFees());
        builder.append("OverwriteServiceFees", getOverwriteServiceFees());
        builder.append("Level1ExpenseAllowances", getLevel1ExpenseAllowances());
        builder.append("OverwriteExpenseAllowances", getOverwriteExpenseAllowances());
        return builder.toString();
	}
}
