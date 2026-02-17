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
 * Interface for PolicyContractChangeTransactionTransactionInformation object.
 */
public interface PolicyContractChangeTransactionTransactionInformation
	extends UserContextAware
{
    
    /**
     * Get the value of lineOfBusinessCode.
     * @return the value of lineOfBusinessCode.
	 * @see #setLineOfBusinessCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getLineOfBusinessCode();
    	
    /**
     * Set the value of lineOfBusinessCode.
	 * @param value the new value of lineOfBusinessCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLineOfBusinessCode
     */
    public void setLineOfBusinessCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of marketGroupCode.
     * @return the value of marketGroupCode.
	 * @see #setMarketGroupCode
     */
    @MetaData (size=4, scale=0, offset=3, required=false)
    public String getMarketGroupCode();
    	
    /**
     * Set the value of marketGroupCode.
	 * @param value the new value of marketGroupCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMarketGroupCode
     */
    public void setMarketGroupCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgencyCode.
     * @return the value of servicingAgencyCode.
	 * @see #setServicingAgencyCode
     */
    @MetaData (size=6, scale=0, offset=7, required=false)
    public String getServicingAgencyCode();
    	
    /**
     * Set the value of servicingAgencyCode.
	 * @param value the new value of servicingAgencyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgencyCode
     */
    public void setServicingAgencyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgent.
     * @return the value of servicingAgent.
	 * @see #setServicingAgent
     */
    @MetaData (size=10, scale=0, offset=13, required=false)
    public String getServicingAgent();
    	
    /**
     * Set the value of servicingAgent.
	 * @param value the new value of servicingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgent
     */
    public void setServicingAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgentProfile.
     * @return the value of servicingAgentProfile.
	 * @see #setServicingAgentProfile
     */
    @MetaData (size=3, scale=0, offset=23, required=false)
    public String getServicingAgentProfile();
    	
    /**
     * Set the value of servicingAgentProfile.
	 * @param value the new value of servicingAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgentProfile
     */
    public void setServicingAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueState.
     * @return the value of issueState.
	 * @see #setIssueState
     */
    @MetaData (size=3, scale=0, offset=26, required=false)
    public String getIssueState();
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueState
     */
    public void setIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of qualificationCode.
     * @return the value of qualificationCode.
	 * @see #setQualificationCode
     */
    @MetaData (size=1, scale=0, offset=29, required=false)
    public String getQualificationCode();
    	
    /**
     * Set the value of qualificationCode.
	 * @param value the new value of qualificationCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getQualificationCode
     */
    public void setQualificationCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of groupIndCode.
     * @return the value of groupIndCode.
	 * @see #setGroupIndCode
     */
    @MetaData (size=1, scale=0, offset=30, required=false)
    public String getGroupIndCode();
    	
    /**
     * Set the value of groupIndCode.
	 * @param value the new value of groupIndCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupIndCode
     */
    public void setGroupIndCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pensionCode.
     * @return the value of pensionCode.
	 * @see #setPensionCode
     */
    @MetaData (size=1, scale=0, offset=31, required=false)
    public String getPensionCode();
    	
    /**
     * Set the value of pensionCode.
	 * @param value the new value of pensionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPensionCode
     */
    public void setPensionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of participationCode.
     * @return the value of participationCode.
	 * @see #setParticipationCode
     */
    @MetaData (size=1, scale=0, offset=32, required=false)
    public String getParticipationCode();
    	
    /**
     * Set the value of participationCode.
	 * @param value the new value of participationCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getParticipationCode
     */
    public void setParticipationCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cpmCounter.
     * @return the value of cpmCounter.
	 * @see #setCpmCounter
     */
    @MetaData (size=3, scale=0, offset=33, required=false)
    public Long getCpmCounter();
    	
    /**
     * Set the value of cpmCounter.
	 * @param value the new value of cpmCounter.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCpmCounter
     */
    public void setCpmCounter(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of residentState.
     * @return the value of residentState.
	 * @see #setResidentState
     */
    @MetaData (size=3, scale=0, offset=35, required=false)
    public String getResidentState();
    	
    /**
     * Set the value of residentState.
	 * @param value the new value of residentState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getResidentState
     */
    public void setResidentState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueCounty.
     * @return the value of issueCounty.
	 * @see #setIssueCounty
     */
    @MetaData (size=6, scale=0, offset=38, required=false)
    public String getIssueCounty();
    	
    /**
     * Set the value of issueCounty.
	 * @param value the new value of issueCounty.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueCounty
     */
    public void setIssueCounty(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statutoryCompanyCode.
     * @return the value of statutoryCompanyCode.
	 * @see #setStatutoryCompanyCode
     */
    @MetaData (size=3, scale=0, offset=44, required=false)
    public String getStatutoryCompanyCode();
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfLives.
     * @return the value of numberOfLives.
	 * @see #setNumberOfLives
     */
    @MetaData (size=7, scale=0, offset=47, required=false)
    public Long getNumberOfLives();
    	
    /**
     * Set the value of numberOfLives.
	 * @param value the new value of numberOfLives.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfLives
     */
    public void setNumberOfLives(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredLastName.
     * @return the value of insuredLastName.
	 * @see #setInsuredLastName
     */
    @MetaData (size=35, scale=0, offset=51, required=false)
    public String getInsuredLastName();
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nameChangeSw.
     * @return the value of nameChangeSw.
	 * @see #setNameChangeSw
     */
    @MetaData (size=1, scale=0, offset=86, required=false)
    public String getNameChangeSw();
    	
    /**
     * Set the value of nameChangeSw.
	 * @param value the new value of nameChangeSw.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNameChangeSw
     */
    public void setNameChangeSw(String value) throws BusinessObjectException;
}
