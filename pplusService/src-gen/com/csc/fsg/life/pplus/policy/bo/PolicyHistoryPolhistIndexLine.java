package com.csc.fsg.life.pplus.policy.bo;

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
 * Interface for PolicyHistoryPolhistIndexLine object.
 */
public interface PolicyHistoryPolhistIndexLine
	extends UserContextAware
{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=3, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of processDate.
     * @return the value of processDate.
	 * @see #setProcessDate
     */
    @MetaData (size=8, scale=0, offset=18, required=false)
    public Date getProcessDate();
    	
    /**
     * Set the value of processDate.
	 * @param value the new value of processDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProcessDate
     */
    public void setProcessDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=26, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of trxCode.
     * @return the value of trxCode.
	 * @see #setTrxCode
     */
    @MetaData (size=4, scale=0, offset=34, required=false)
    public String getTrxCode();
    	
    /**
     * Set the value of trxCode.
	 * @param value the new value of trxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxCode
     */
    public void setTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalCode.
     * @return the value of reversalCode.
	 * @see #setReversalCode
     */
    @MetaData (size=1, scale=0, offset=38, required=false)
    public String getReversalCode();
    	
    /**
     * Set the value of reversalCode.
	 * @param value the new value of reversalCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalCode
     */
    public void setReversalCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageSequenceNo.
     * @return the value of coverageSequenceNo.
	 * @see #setCoverageSequenceNo
     */
    @MetaData (size=2, scale=0, offset=39, required=false)
    public String getCoverageSequenceNo();
    	
    /**
     * Set the value of coverageSequenceNo.
	 * @param value the new value of coverageSequenceNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageSequenceNo
     */
    public void setCoverageSequenceNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trxAmount.
     * @return the value of trxAmount.
	 * @see #setTrxAmount
     */
    @MetaData (size=11, scale=2, offset=41, required=false)
    public Double getTrxAmount();
    	
    /**
     * Set the value of trxAmount.
	 * @param value the new value of trxAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxAmount
     */
    public void setTrxAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of policyFileCode.
     * @return the value of policyFileCode.
	 * @see #setPolicyFileCode
     */
    @MetaData (size=5, scale=0, offset=47, required=false)
    public Long getPolicyFileCode();
    	
    /**
     * Set the value of policyFileCode.
	 * @param value the new value of policyFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyFileCode
     */
    public void setPolicyFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of reversalFileCode.
     * @return the value of reversalFileCode.
	 * @see #setReversalFileCode
     */
    @MetaData (size=5, scale=0, offset=50, required=false)
    public Long getReversalFileCode();
    	
    /**
     * Set the value of reversalFileCode.
	 * @param value the new value of reversalFileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversalFileCode
     */
    public void setReversalFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of admnPostNumber.
     * @return the value of admnPostNumber.
	 * @see #setAdmnPostNumber
     */
    @MetaData (size=12, scale=0, offset=53, required=false)
    public String getAdmnPostNumber();
    	
    /**
     * Set the value of admnPostNumber.
	 * @param value the new value of admnPostNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdmnPostNumber
     */
    public void setAdmnPostNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of basisAmount.
     * @return the value of basisAmount.
	 * @see #setBasisAmount
     */
    @MetaData (size=11, scale=2, offset=65, required=false)
    public Double getBasisAmount();
    	
    /**
     * Set the value of basisAmount.
	 * @param value the new value of basisAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBasisAmount
     */
    public void setBasisAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of planCode.
     * @return the value of planCode.
	 * @see #setPlanCode
     */
    @MetaData (size=6, scale=0, offset=71, required=false)
    public String getPlanCode();
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ten35Ind.
     * @return the value of ten35Ind.
	 * @see #setTen35Ind
     */
    @MetaData (size=1, scale=0, offset=77, required=false)
    public String getTen35Ind();
    	
    /**
     * Set the value of ten35Ind.
	 * @param value the new value of ten35Ind.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTen35Ind
     */
    public void setTen35Ind(String value) throws BusinessObjectException;
    
    /**
     * Get the value of fundNumber.
     * @return the value of fundNumber.
	 * @see #setFundNumber
     */
    @MetaData (size=3, scale=0, offset=78, required=false)
    public String getFundNumber();
    	
    /**
     * Set the value of fundNumber.
	 * @param value the new value of fundNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFundNumber
     */
    public void setFundNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfLives.
     * @return the value of numberOfLives.
	 * @see #setNumberOfLives
     */
    @MetaData (size=7, scale=0, offset=81, required=false)
    public Long getNumberOfLives();
    	
    /**
     * Set the value of numberOfLives.
	 * @param value the new value of numberOfLives.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfLives
     */
    public void setNumberOfLives(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of issueState.
     * @return the value of issueState.
	 * @see #setIssueState
     */
    @MetaData (size=3, scale=0, offset=85, required=false)
    public String getIssueState();
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueState
     */
    public void setIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contraPremiumInd.
     * @return the value of contraPremiumInd.
	 * @see #setContraPremiumInd
     */
    @MetaData (size=1, scale=0, offset=88, required=false)
    public String getContraPremiumInd();
    	
    /**
     * Set the value of contraPremiumInd.
	 * @param value the new value of contraPremiumInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContraPremiumInd
     */
    public void setContraPremiumInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredLastName.
     * @return the value of insuredLastName.
	 * @see #setInsuredLastName
     */
    @MetaData (size=35, scale=0, offset=89, required=false)
    public String getInsuredLastName();
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRateVarCdA.
     * @return the value of commRateVarCdA.
	 * @see #setCommRateVarCdA
     */
    @MetaData (size=2, scale=0, offset=124, required=false)
    public String getCommRateVarCdA();
    	
    /**
     * Set the value of commRateVarCdA.
	 * @param value the new value of commRateVarCdA.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRateVarCdA
     */
    public void setCommRateVarCdA(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRateVarCdB.
     * @return the value of commRateVarCdB.
	 * @see #setCommRateVarCdB
     */
    @MetaData (size=2, scale=0, offset=126, required=false)
    public String getCommRateVarCdB();
    	
    /**
     * Set the value of commRateVarCdB.
	 * @param value the new value of commRateVarCdB.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRateVarCdB
     */
    public void setCommRateVarCdB(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commRateVarCdC.
     * @return the value of commRateVarCdC.
	 * @see #setCommRateVarCdC
     */
    @MetaData (size=2, scale=0, offset=128, required=false)
    public String getCommRateVarCdC();
    	
    /**
     * Set the value of commRateVarCdC.
	 * @param value the new value of commRateVarCdC.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommRateVarCdC
     */
    public void setCommRateVarCdC(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumCategory.
     * @return the value of premiumCategory.
	 * @see #setPremiumCategory
     */
    @MetaData (size=1, scale=0, offset=130, required=false)
    public String getPremiumCategory();
    	
    /**
     * Set the value of premiumCategory.
	 * @param value the new value of premiumCategory.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumCategory
     */
    public void setPremiumCategory(String value) throws BusinessObjectException;
}
