package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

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
 * Interface for MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators object.
 */
public interface MiscellaneousEarningsAccumEarnOccBusinessLevelAccumulators
	extends UserContextAware
{
    
    /**
     * Get the value of businessCode.
     * @return the value of businessCode.
	 * @see #setBusinessCode
     */
    @MetaData (size=2, scale=0, offset=0, required=false)
    public Long getBusinessCode();
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of level1FirstYear.
     * @return the value of level1FirstYear.
	 * @see #setLevel1FirstYear
     */
    @MetaData (size=11, scale=2, offset=2, required=false)
    public Double getLevel1FirstYear();
    	
    /**
     * Set the value of level1FirstYear.
	 * @param value the new value of level1FirstYear.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1FirstYear
     */
    public void setLevel1FirstYear(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of overwriteFirstYear.
     * @return the value of overwriteFirstYear.
	 * @see #setOverwriteFirstYear
     */
    @MetaData (size=11, scale=2, offset=8, required=false)
    public Double getOverwriteFirstYear();
    	
    /**
     * Set the value of overwriteFirstYear.
	 * @param value the new value of overwriteFirstYear.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverwriteFirstYear
     */
    public void setOverwriteFirstYear(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of level1Renewals.
     * @return the value of level1Renewals.
	 * @see #setLevel1Renewals
     */
    @MetaData (size=11, scale=2, offset=14, required=false)
    public Double getLevel1Renewals();
    	
    /**
     * Set the value of level1Renewals.
	 * @param value the new value of level1Renewals.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1Renewals
     */
    public void setLevel1Renewals(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of overwriteRenewals.
     * @return the value of overwriteRenewals.
	 * @see #setOverwriteRenewals
     */
    @MetaData (size=11, scale=2, offset=20, required=false)
    public Double getOverwriteRenewals();
    	
    /**
     * Set the value of overwriteRenewals.
	 * @param value the new value of overwriteRenewals.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverwriteRenewals
     */
    public void setOverwriteRenewals(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of totalAdvances.
     * @return the value of totalAdvances.
	 * @see #setTotalAdvances
     */
    @MetaData (size=11, scale=2, offset=26, required=false)
    public Double getTotalAdvances();
    	
    /**
     * Set the value of totalAdvances.
	 * @param value the new value of totalAdvances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalAdvances
     */
    public void setTotalAdvances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advancesOffsetByEarnings.
     * @return the value of advancesOffsetByEarnings.
	 * @see #setAdvancesOffsetByEarnings
     */
    @MetaData (size=11, scale=2, offset=32, required=false)
    public Double getAdvancesOffsetByEarnings();
    	
    /**
     * Set the value of advancesOffsetByEarnings.
	 * @param value the new value of advancesOffsetByEarnings.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvancesOffsetByEarnings
     */
    public void setAdvancesOffsetByEarnings(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advancesOffsetByRecoupment.
     * @return the value of advancesOffsetByRecoupment.
	 * @see #setAdvancesOffsetByRecoupment
     */
    @MetaData (size=11, scale=2, offset=38, required=false)
    public Double getAdvancesOffsetByRecoupment();
    	
    /**
     * Set the value of advancesOffsetByRecoupment.
	 * @param value the new value of advancesOffsetByRecoupment.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvancesOffsetByRecoupment
     */
    public void setAdvancesOffsetByRecoupment(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceBalance.
     * @return the value of advanceBalance.
	 * @see #setAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=44, required=false)
    public Double getAdvanceBalance();
    	
    /**
     * Set the value of advanceBalance.
	 * @param value the new value of advanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceBalance
     */
    public void setAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of level1AssetBasedComm.
     * @return the value of level1AssetBasedComm.
	 * @see #setLevel1AssetBasedComm
     */
    @MetaData (size=11, scale=2, offset=50, required=false)
    public Double getLevel1AssetBasedComm();
    	
    /**
     * Set the value of level1AssetBasedComm.
	 * @param value the new value of level1AssetBasedComm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1AssetBasedComm
     */
    public void setLevel1AssetBasedComm(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of overwriteAssetBasedComm.
     * @return the value of overwriteAssetBasedComm.
	 * @see #setOverwriteAssetBasedComm
     */
    @MetaData (size=11, scale=2, offset=56, required=false)
    public Double getOverwriteAssetBasedComm();
    	
    /**
     * Set the value of overwriteAssetBasedComm.
	 * @param value the new value of overwriteAssetBasedComm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverwriteAssetBasedComm
     */
    public void setOverwriteAssetBasedComm(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of retainedCommBalance.
     * @return the value of retainedCommBalance.
	 * @see #setRetainedCommBalance
     */
    @MetaData (size=11, scale=2, offset=62, required=false)
    public Double getRetainedCommBalance();
    	
    /**
     * Set the value of retainedCommBalance.
	 * @param value the new value of retainedCommBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRetainedCommBalance
     */
    public void setRetainedCommBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of level1CostOfInsurance.
     * @return the value of level1CostOfInsurance.
	 * @see #setLevel1CostOfInsurance
     */
    @MetaData (size=11, scale=2, offset=68, required=false)
    public Double getLevel1CostOfInsurance();
    	
    /**
     * Set the value of level1CostOfInsurance.
	 * @param value the new value of level1CostOfInsurance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1CostOfInsurance
     */
    public void setLevel1CostOfInsurance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of overwriteCostOfInsurance.
     * @return the value of overwriteCostOfInsurance.
	 * @see #setOverwriteCostOfInsurance
     */
    @MetaData (size=11, scale=2, offset=74, required=false)
    public Double getOverwriteCostOfInsurance();
    	
    /**
     * Set the value of overwriteCostOfInsurance.
	 * @param value the new value of overwriteCostOfInsurance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverwriteCostOfInsurance
     */
    public void setOverwriteCostOfInsurance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of level1ServiceFees.
     * @return the value of level1ServiceFees.
	 * @see #setLevel1ServiceFees
     */
    @MetaData (size=11, scale=2, offset=80, required=false)
    public Double getLevel1ServiceFees();
    	
    /**
     * Set the value of level1ServiceFees.
	 * @param value the new value of level1ServiceFees.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1ServiceFees
     */
    public void setLevel1ServiceFees(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of overwriteServiceFees.
     * @return the value of overwriteServiceFees.
	 * @see #setOverwriteServiceFees
     */
    @MetaData (size=11, scale=2, offset=86, required=false)
    public Double getOverwriteServiceFees();
    	
    /**
     * Set the value of overwriteServiceFees.
	 * @param value the new value of overwriteServiceFees.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverwriteServiceFees
     */
    public void setOverwriteServiceFees(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of level1ExpenseAllowances.
     * @return the value of level1ExpenseAllowances.
	 * @see #setLevel1ExpenseAllowances
     */
    @MetaData (size=11, scale=2, offset=92, required=false)
    public Double getLevel1ExpenseAllowances();
    	
    /**
     * Set the value of level1ExpenseAllowances.
	 * @param value the new value of level1ExpenseAllowances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLevel1ExpenseAllowances
     */
    public void setLevel1ExpenseAllowances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of overwriteExpenseAllowances.
     * @return the value of overwriteExpenseAllowances.
	 * @see #setOverwriteExpenseAllowances
     */
    @MetaData (size=11, scale=2, offset=98, required=false)
    public Double getOverwriteExpenseAllowances();
    	
    /**
     * Set the value of overwriteExpenseAllowances.
	 * @param value the new value of overwriteExpenseAllowances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverwriteExpenseAllowances
     */
    public void setOverwriteExpenseAllowances(Double value) throws BusinessObjectException;
}
