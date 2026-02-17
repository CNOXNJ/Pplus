package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums;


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
public interface PolicySequenceCustom extends UserContextAware {
	
	/**
	 *  Set the value of policySequenceCustom
	 */
	public void setPolicySequenceCustom(List<PolicySequenceCustom> value);
	
	/**
	 *  Get the value of policySequenceCustom
	 */
	public List<PolicySequenceCustom> getPolicySequenceCustom();
	/**
	 *  Set the value of sequence
	 */
	public void setSequence(Long value);
	
	/**
	 *  Get the value of sequence
	 */
    @MetaData (size=5, required=false)
	public Long getSequence();
	/**
	 *  Set the value of sequenceCapAmount
	 */
	public void setSequenceCapAmount(Double value);
	
	/**
	 *  Get the value of sequenceCapAmount
	 */
    @MetaData (size=11, scale=2, required=false)
	public Double getSequenceCapAmount();
	/**
	 *  Set the value of sequenceEffectiveDate
	 */
	public void setSequenceEffectiveDate(Date value);
	
	/**
	 *  Get the value of sequenceEffectiveDate
	 */
    @MetaData (size=8, required=false)
	public Date getSequenceEffectiveDate();
	/**
	 *  Set the value of sequenceDuration
	 */
	public void setSequenceDuration(Long value);
	
	/**
	 *  Get the value of sequenceDuration
	 */
    @MetaData (size=3, required=false)
	public Long getSequenceDuration();
	/**
	 *  Set the value of producerGroupCode
	 */
	public void setProducerGroupCode(String value);
	
	/**
	 *  Get the value of producerGroupCode
	 */
    @MetaData (size=2, required=false)
	public String getProducerGroupCode();

    /**
     * Get the value of PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums.
     * @return the value of PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums.
	 * @see #setPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums
     */
    @MetaData (size=12, offset=16)
    public PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums();

    /**
	 * Sets the value of PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums.
	 * @param value the new value of PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums.
	 * @see #getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums
	 */
    public void setPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums(PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums value);
    
    /**
     * Get the value of PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums.
     * @return the value of PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums.
	 * @see #setPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums
     */
    @MetaData (size=12, offset=28)
    public PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums();

    /**
	 * Sets the value of PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums.
	 * @param value the new value of PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums.
	 * @see #getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums
	 */
    public void setPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums(PolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums value);
}