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
 * Interface for PlanInfo object.
 */
public interface PlanInfo
	extends UserContextAware
{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=true, avref="CompanyCode")
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planId.
     * @return the value of planId.
	 * @see #setPlanId
     */
    @MetaData (size=15, scale=0, offset=3, required=true)
    public String getPlanId();
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanId
     */
    public void setPlanId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planFirstDepositDte.
     * @return the value of planFirstDepositDte.
	 * @see #setPlanFirstDepositDte
     */
    @MetaData (size=8, scale=0, offset=18, required=false)
    public Date getPlanFirstDepositDte();
    	
    /**
     * Set the value of planFirstDepositDte.
	 * @param value the new value of planFirstDepositDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanFirstDepositDte
     */
    public void setPlanFirstDepositDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of planTermDte.
     * @return the value of planTermDte.
	 * @see #setPlanTermDte
     */
    @MetaData (size=8, scale=0, offset=26, required=false)
    public Date getPlanTermDte();
    	
    /**
     * Set the value of planTermDte.
	 * @param value the new value of planTermDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanTermDte
     */
    public void setPlanTermDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of planEffDte.
     * @return the value of planEffDte.
	 * @see #setPlanEffDte
     */
    @MetaData (size=8, scale=0, offset=34, required=true)
    public Date getPlanEffDte();
    	
    /**
     * Set the value of planEffDte.
	 * @param value the new value of planEffDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanEffDte
     */
    public void setPlanEffDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of planLastChangeDte.
     * @return the value of planLastChangeDte.
	 * @see #setPlanLastChangeDte
     */
    @MetaData (size=8, scale=0, offset=42, required=false)
    public Date getPlanLastChangeDte();
    	
    /**
     * Set the value of planLastChangeDte.
	 * @param value the new value of planLastChangeDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanLastChangeDte
     */
    public void setPlanLastChangeDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of planLastChangeOperator.
     * @return the value of planLastChangeOperator.
	 * @see #setPlanLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=50, required=false)
    public String getPlanLastChangeOperator();
    	
    /**
     * Set the value of planLastChangeOperator.
	 * @param value the new value of planLastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanLastChangeOperator
     */
    public void setPlanLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termReasonCode.
     * @return the value of termReasonCode.
	 * @see #setTermReasonCode
     */
    @MetaData (size=2, scale=0, offset=58, required=false, avref="TerminationReason")
    public String getTermReasonCode();
    	
    /**
     * Set the value of termReasonCode.
	 * @param value the new value of termReasonCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermReasonCode
     */
    public void setTermReasonCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planDurDef.
     * @return the value of planDurDef.
	 * @see #setPlanDurDef
     */
    @MetaData (size=1, scale=0, offset=60, required=false, avref="DurationDefinition")
    public String getPlanDurDef();
    	
    /**
     * Set the value of planDurDef.
	 * @param value the new value of planDurDef.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanDurDef
     */
    public void setPlanDurDef(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionOptionCode.
     * @return the value of commissionOptionCode.
	 * @see #setCommissionOptionCode
     */
    @MetaData (size=4, scale=0, offset=61, required=true, avref="CommOptionCode")
    public String getCommissionOptionCode();
    	
    /**
     * Set the value of commissionOptionCode.
	 * @param value the new value of commissionOptionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionOptionCode
     */
    public void setCommissionOptionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billingIndicator.
     * @return the value of billingIndicator.
	 * @see #setBillingIndicator
     */
    @MetaData (size=1, scale=0, offset=65, required=false)
    public String getBillingIndicator();
    	
    /**
     * Set the value of billingIndicator.
	 * @param value the new value of billingIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingIndicator
     */
    public void setBillingIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceIndicator.
     * @return the value of advanceIndicator.
	 * @see #setAdvanceIndicator
     */
    @MetaData (size=1, scale=0, offset=66, required=false)
    public String getAdvanceIndicator();
    	
    /**
     * Set the value of advanceIndicator.
	 * @param value the new value of advanceIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceIndicator
     */
    public void setAdvanceIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialCaseIndicator.
     * @return the value of specialCaseIndicator.
	 * @see #setSpecialCaseIndicator
     */
    @MetaData (size=1, scale=0, offset=67, required=false)
    public String getSpecialCaseIndicator();
    	
    /**
     * Set the value of specialCaseIndicator.
	 * @param value the new value of specialCaseIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialCaseIndicator
     */
    public void setSpecialCaseIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of preferredProducer.
     * @return the value of preferredProducer.
	 * @see #setPreferredProducer
     */
    @MetaData (size=1, scale=0, offset=68, required=false)
    public String getPreferredProducer();
    	
    /**
     * Set the value of preferredProducer.
	 * @param value the new value of preferredProducer.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPreferredProducer
     */
    public void setPreferredProducer(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planUsedByPcr.
     * @return the value of planUsedByPcr.
	 * @see #setPlanUsedByPcr
     */
    @MetaData (size=1, scale=0, offset=69, required=false)
    public String getPlanUsedByPcr();
    	
    /**
     * Set the value of planUsedByPcr.
	 * @param value the new value of planUsedByPcr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanUsedByPcr
     */
    public void setPlanUsedByPcr(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planTermNextInd.
     * @return the value of planTermNextInd.
	 * @see #setPlanTermNextInd
     */
    @MetaData (size=1, scale=0, offset=70, required=false)
    public String getPlanTermNextInd();
    	
    /**
     * Set the value of planTermNextInd.
	 * @param value the new value of planTermNextInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanTermNextInd
     */
    public void setPlanTermNextInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planDelPrevInd.
     * @return the value of planDelPrevInd.
	 * @see #setPlanDelPrevInd
     */
    @MetaData (size=1, scale=0, offset=71, required=false)
    public String getPlanDelPrevInd();
    	
    /**
     * Set the value of planDelPrevInd.
	 * @param value the new value of planDelPrevInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanDelPrevInd
     */
    public void setPlanDelPrevInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of groupParticipantInd.
     * @return the value of groupParticipantInd.
	 * @see #setGroupParticipantInd
     */
    @MetaData (size=1, scale=0, offset=72, required=false, avref="GroupParticipant")
    public String getGroupParticipantInd();
    	
    /**
     * Set the value of groupParticipantInd.
	 * @param value the new value of groupParticipantInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupParticipantInd
     */
    public void setGroupParticipantInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of actionCode.
     * @return the value of actionCode.
	 * @see #setActionCode
     */
    @MetaData (size=1, scale=0, offset=73, required=false)
    public String getActionCode();
    	
    /**
     * Set the value of actionCode.
	 * @param value the new value of actionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getActionCode
     */
    public void setActionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=74, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
}
