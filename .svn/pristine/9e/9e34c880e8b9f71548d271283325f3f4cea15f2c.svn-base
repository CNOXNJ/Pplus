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
 * Interface for MasterRecordChange object.
 */
public interface MasterRecordChange
	extends UserContextAware
{
    
    /**
     * Get the value of masterAgentId.
     * @return the value of masterAgentId.
	 * @see #setMasterAgentId
     */
    @MetaData (size=10, scale=0, offset=0, required=false)
    public String getMasterAgentId();
    	
    /**
     * Set the value of masterAgentId.
	 * @param value the new value of masterAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterAgentId
     */
    public void setMasterAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of masterCompanyCode.
     * @return the value of masterCompanyCode.
	 * @see #setMasterCompanyCode
     */
    @MetaData (size=3, scale=0, offset=10, required=false)
    public String getMasterCompanyCode();
    	
    /**
     * Set the value of masterCompanyCode.
	 * @param value the new value of masterCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMasterCompanyCode
     */
    public void setMasterCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxNumber.
     * @return the value of taxNumber.
	 * @see #setTaxNumber
     */
    @MetaData (size=15, scale=0, offset=13, required=false)
    public String getTaxNumber();
    	
    /**
     * Set the value of taxNumber.
	 * @param value the new value of taxNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxNumber
     */
    public void setTaxNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of taxSuffix.
     * @return the value of taxSuffix.
	 * @see #setTaxSuffix
     */
    @MetaData (size=1, scale=0, offset=28, required=false)
    public String getTaxSuffix();
    	
    /**
     * Set the value of taxSuffix.
	 * @param value the new value of taxSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTaxSuffix
     */
    public void setTaxSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastName.
     * @return the value of lastName.
	 * @see #setLastName
     */
    @MetaData (size=35, scale=0, offset=29, required=false)
    public String getLastName();
    	
    /**
     * Set the value of lastName.
	 * @param value the new value of lastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastName
     */
    public void setLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of firstName.
     * @return the value of firstName.
	 * @see #setFirstName
     */
    @MetaData (size=25, scale=0, offset=64, required=false)
    public String getFirstName();
    	
    /**
     * Set the value of firstName.
	 * @param value the new value of firstName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFirstName
     */
    public void setFirstName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of namePrefix.
     * @return the value of namePrefix.
	 * @see #setNamePrefix
     */
    @MetaData (size=10, scale=0, offset=89, required=false)
    public String getNamePrefix();
    	
    /**
     * Set the value of namePrefix.
	 * @param value the new value of namePrefix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNamePrefix
     */
    public void setNamePrefix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nameSuffix.
     * @return the value of nameSuffix.
	 * @see #setNameSuffix
     */
    @MetaData (size=10, scale=0, offset=99, required=false)
    public String getNameSuffix();
    	
    /**
     * Set the value of nameSuffix.
	 * @param value the new value of nameSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNameSuffix
     */
    public void setNameSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of middleName.
     * @return the value of middleName.
	 * @see #setMiddleName
     */
    @MetaData (size=25, scale=0, offset=109, required=false)
    public String getMiddleName();
    	
    /**
     * Set the value of middleName.
	 * @param value the new value of middleName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMiddleName
     */
    public void setMiddleName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of sexCode.
     * @return the value of sexCode.
	 * @see #setSexCode
     */
    @MetaData (size=1, scale=0, offset=134, required=true, avref="IndividualMFCorporate")
    public String getSexCode();
    	
    /**
     * Set the value of sexCode.
	 * @param value the new value of sexCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSexCode
     */
    public void setSexCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of birthDate.
     * @return the value of birthDate.
	 * @see #setBirthDate
     */
    @MetaData (size=8, scale=0, offset=135, required=false)
    public Date getBirthDate();
    	
    /**
     * Set the value of birthDate.
	 * @param value the new value of birthDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBirthDate
     */
    public void setBirthDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of corporateName.
     * @return the value of corporateName.
	 * @see #setCorporateName
     */
    @MetaData (size=80, scale=0, offset=143, required=false)
    public String getCorporateName();
    	
    /**
     * Set the value of corporateName.
	 * @param value the new value of corporateName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorporateName
     */
    public void setCorporateName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=223, required=false)
    public String getUserArea1();
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corptaxnum.
     * @return the value of corptaxnum.
	 * @see #setCorptaxnum
     */
    @MetaData (size=15, scale=0, offset=283, required=false)
    public String getCorptaxnum();
    	
    /**
     * Set the value of corptaxnum.
	 * @param value the new value of corptaxnum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorptaxnum
     */
    public void setCorptaxnum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of corpTaxSuf.
     * @return the value of corpTaxSuf.
	 * @see #setCorpTaxSuf
     */
    @MetaData (size=1, scale=0, offset=298, required=false)
    public String getCorpTaxSuf();
    	
    /**
     * Set the value of corpTaxSuf.
	 * @param value the new value of corpTaxSuf.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCorpTaxSuf
     */
    public void setCorpTaxSuf(String value) throws BusinessObjectException;
    
    /**
     * Get the value of termAlert.
     * @return the value of termAlert.
	 * @see #setTermAlert
     */
    @MetaData (size=1, scale=0, offset=299, required=false)
    public String getTermAlert();
    	
    /**
     * Set the value of termAlert.
	 * @param value the new value of termAlert.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTermAlert
     */
    public void setTermAlert(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentAprCount.
     * @return the value of agentAprCount.
	 * @see #setAgentAprCount
     */
    @MetaData (size=2, scale=0, offset=300, required=false)
    public Long getAgentAprCount();
    	
    /**
     * Set the value of agentAprCount.
	 * @param value the new value of agentAprCount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentAprCount
     */
    public void setAgentAprCount(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChgOperator.
     * @return the value of lastChgOperator.
	 * @see #setLastChgOperator
     */
    @MetaData (size=8, scale=0, offset=302, required=false)
    public String getLastChgOperator();
    	
    /**
     * Set the value of lastChgOperator.
	 * @param value the new value of lastChgOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChgOperator
     */
    public void setLastChgOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=310, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of overCtrNumber.
     * @return the value of overCtrNumber.
	 * @see #setOverCtrNumber
     */
    @MetaData (size=10, scale=0, offset=318, required=false)
    public String getOverCtrNumber();
    	
    /**
     * Set the value of overCtrNumber.
	 * @param value the new value of overCtrNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOverCtrNumber
     */
    public void setOverCtrNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=328, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nationalProdNo.
     * @return the value of nationalProdNo.
	 * @see #setNationalProdNo
     */
    @MetaData (size=10, scale=0, offset=354, required=false)
    public String getNationalProdNo();
    	
    /**
     * Set the value of nationalProdNo.
	 * @param value the new value of nationalProdNo.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNationalProdNo
     */
    public void setNationalProdNo(String value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=364, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of payNameCode.
     * @return the value of payNameCode.
	 * @see #setPayNameCode
     */
    @MetaData (size=1, scale=0, offset=367, required=false, avref="PayNameCodeField")
    public String getPayNameCode();
    	
    /**
     * Set the value of payNameCode.
	 * @param value the new value of payNameCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPayNameCode
     */
    public void setPayNameCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nationalProducerNumber.
     * @return the value of nationalProducerNumber.
	 * @see #setNationalProducerNumber
     */
    @MetaData (size=15, scale=0, offset=368, required=false)
    public String getNationalProducerNumber();
    	
    /**
     * Set the value of nationalProducerNumber.
	 * @param value the new value of nationalProducerNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNationalProducerNumber
     */
    public void setNationalProducerNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of entityId.
     * @return the value of entityId.
	 * @see #setEntityId
     */
    @MetaData (size=15, scale=0, offset=383, required=false)
    public String getEntityId();
    	
    /**
     * Set the value of entityId.
	 * @param value the new value of entityId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEntityId
     */
    public void setEntityId(String value) throws BusinessObjectException;
}
