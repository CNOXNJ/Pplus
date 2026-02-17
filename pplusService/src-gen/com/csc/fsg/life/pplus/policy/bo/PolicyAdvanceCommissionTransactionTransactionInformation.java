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
 * Interface for PolicyAdvanceCommissionTransactionTransactionInformation object.
 */
public interface PolicyAdvanceCommissionTransactionTransactionInformation
	extends UserContextAware
{
    
    /**
     * Get the value of generatingTrxCode.
     * @return the value of generatingTrxCode.
	 * @see #setGeneratingTrxCode
     */
    @MetaData (size=4, scale=0, offset=0, required=false)
    public String getGeneratingTrxCode();
    	
    /**
     * Set the value of generatingTrxCode.
	 * @param value the new value of generatingTrxCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGeneratingTrxCode
     */
    public void setGeneratingTrxCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billOptionCode.
     * @return the value of billOptionCode.
	 * @see #setBillOptionCode
     */
    @MetaData (size=1, scale=0, offset=4, required=false)
    public String getBillOptionCode();
    	
    /**
     * Set the value of billOptionCode.
	 * @param value the new value of billOptionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillOptionCode
     */
    public void setBillOptionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumBasisForAdvance.
     * @return the value of premiumBasisForAdvance.
	 * @see #setPremiumBasisForAdvance
     */
    @MetaData (size=11, scale=2, offset=5, required=false)
    public Double getPremiumBasisForAdvance();
    	
    /**
     * Set the value of premiumBasisForAdvance.
	 * @param value the new value of premiumBasisForAdvance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumBasisForAdvance
     */
    public void setPremiumBasisForAdvance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of totalPolicyAdvances.
     * @return the value of totalPolicyAdvances.
	 * @see #setTotalPolicyAdvances
     */
    @MetaData (size=11, scale=2, offset=11, required=false)
    public Double getTotalPolicyAdvances();
    	
    /**
     * Set the value of totalPolicyAdvances.
	 * @param value the new value of totalPolicyAdvances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalPolicyAdvances
     */
    public void setTotalPolicyAdvances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of totalPolicyRecoupments.
     * @return the value of totalPolicyRecoupments.
	 * @see #setTotalPolicyRecoupments
     */
    @MetaData (size=11, scale=2, offset=17, required=false)
    public Double getTotalPolicyRecoupments();
    	
    /**
     * Set the value of totalPolicyRecoupments.
	 * @param value the new value of totalPolicyRecoupments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalPolicyRecoupments
     */
    public void setTotalPolicyRecoupments(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageQualifier.
     * @return the value of coverageQualifier.
	 * @see #setCoverageQualifier
     */
    @MetaData (size=40, scale=0, offset=23, required=false)
    public String getCoverageQualifier();
    	
    /**
     * Set the value of coverageQualifier.
	 * @param value the new value of coverageQualifier.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageQualifier
     */
    public void setCoverageQualifier(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cqFormatMethod.
     * @return the value of cqFormatMethod.
	 * @see #setCqFormatMethod
     */
    @MetaData (size=1, scale=0, offset=62, required=false)
    public String getCqFormatMethod();
    	
    /**
     * Set the value of cqFormatMethod.
	 * @param value the new value of cqFormatMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCqFormatMethod
     */
    public void setCqFormatMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of targetBasisForAdvance.
     * @return the value of targetBasisForAdvance.
	 * @see #setTargetBasisForAdvance
     */
    @MetaData (size=11, scale=2, offset=63, required=false)
    public Double getTargetBasisForAdvance();
    	
    /**
     * Set the value of targetBasisForAdvance.
	 * @param value the new value of targetBasisForAdvance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTargetBasisForAdvance
     */
    public void setTargetBasisForAdvance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of mipBasisForAdvance.
     * @return the value of mipBasisForAdvance.
	 * @see #setMipBasisForAdvance
     */
    @MetaData (size=11, scale=2, offset=69, required=false)
    public Double getMipBasisForAdvance();
    	
    /**
     * Set the value of mipBasisForAdvance.
	 * @param value the new value of mipBasisForAdvance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMipBasisForAdvance
     */
    public void setMipBasisForAdvance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceBasis.
     * @return the value of advanceBasis.
	 * @see #setAdvanceBasis
     */
    @MetaData (size=11, scale=2, offset=75, required=false)
    public Double getAdvanceBasis();
    	
    /**
     * Set the value of advanceBasis.
	 * @param value the new value of advanceBasis.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceBasis
     */
    public void setAdvanceBasis(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgType.
     * @return the value of cvgType.
	 * @see #setCvgType
     */
    @MetaData (size=2, scale=0, offset=81, required=false)
    public String getCvgType();
    	
    /**
     * Set the value of cvgType.
	 * @param value the new value of cvgType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgType
     */
    public void setCvgType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgEffDte.
     * @return the value of cvgEffDte.
	 * @see #setCvgEffDte
     */
    @MetaData (size=8, scale=0, offset=83, required=false)
    public Date getCvgEffDte();
    	
    /**
     * Set the value of cvgEffDte.
	 * @param value the new value of cvgEffDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgEffDte
     */
    public void setCvgEffDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgAppSignDte.
     * @return the value of cvgAppSignDte.
	 * @see #setCvgAppSignDte
     */
    @MetaData (size=8, scale=0, offset=91, required=false)
    public Date getCvgAppSignDte();
    	
    /**
     * Set the value of cvgAppSignDte.
	 * @param value the new value of cvgAppSignDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgAppSignDte
     */
    public void setCvgAppSignDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgPlanCode.
     * @return the value of cvgPlanCode.
	 * @see #setCvgPlanCode
     */
    @MetaData (size=6, scale=0, offset=99, required=false)
    public String getCvgPlanCode();
    	
    /**
     * Set the value of cvgPlanCode.
	 * @param value the new value of cvgPlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgPlanCode
     */
    public void setCvgPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cvgPiece.
     * @return the value of cvgPiece.
	 * @see #setCvgPiece
     */
    @MetaData (size=1, scale=0, offset=105, required=false)
    public String getCvgPiece();
    	
    /**
     * Set the value of cvgPiece.
	 * @param value the new value of cvgPiece.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCvgPiece
     */
    public void setCvgPiece(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastFinActivityDate.
     * @return the value of lastFinActivityDate.
	 * @see #setLastFinActivityDate
     */
    @MetaData (size=8, scale=0, offset=106, required=false)
    public Date getLastFinActivityDate();
    	
    /**
     * Set the value of lastFinActivityDate.
	 * @param value the new value of lastFinActivityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastFinActivityDate
     */
    public void setLastFinActivityDate(Date value) throws BusinessObjectException;
}
