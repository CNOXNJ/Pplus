package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.util.List;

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
 * Copyright (c) 1994 - 2005 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public interface Producer extends UserContextAware {

	/**
	   Gets the full name of the producer (prefix first last suffix) or (corporate name)
	**/
	public String getFullName();

	/**
	   Is this producer a corporation or an individual.
	**/
	public boolean isCorporation();
	
    /**
     *  Set the value of firstName
     */
	public void setFirstName(String value);

    /**
     *  Get the value of firstName
     *
	 */
	@MetaData(size=25,required=false)
	public String getFirstName();

    /**
     *  Set the value of middleName
     */
	public void setMiddleName(String value);

    /**
     *  Get the value of middleName
     *
	 */
	@MetaData(size=25,required=false)
	public String getMiddleName();
	
    /**
     *  Set the value of lastName
     */
	public void setLastName(String value);

    /**
     *  Get the value of lastName
     *
	 */
	@MetaData(size=35,required=false)
	public String getLastName();
	
    /**
     *  Set the value of suffix
     */
	public void setSuffix(String value);

    /**
     *  Get the value of suffix
     *
	 */
	@MetaData(size=10,required=false)
	public String getSuffix();
	
    /**
     *  Set the value of prefix
     */
	public void setPrefix(String value);

    /**
     *  Get the value of prefix
     *
	 */
	@MetaData(size=10,required=false)
	public String getPrefix();

    /**
     *  Set the value of legacyId
     */
	public void setLegacyId(String value);

    /**
     *  Get the value of legacyId
     *
	 */
	@MetaData(size=10,required=false)
	public String getLegacyId();
	
    /**
     *  Set the value of agencyNumber
     */
	public void setAgencyNumber(String value);

    /**
     *  Get the value of agencyNumber
     *
	 */
	@MetaData(size=80,required=false)
	public String getAgencyNumber();

	/**
	 * @return the agentStatus
	 */
	public String getAgentStatus();
	
	/**
	 * @param agentStatus the agentStatus to set
	 */
	public void setAgentStatus(String agentStatus);

	/**
     *  Set the value of corporateName
     */
	public void setCorporateName(String value);

    /**
     *  Get the value of corporateName
     *
	 */
	@MetaData(size=80,required=false)
	public String getCorporateName();

	/**
	   Get the producers birth date.
	**/
	public Date getBirthDate();

	/**
	   Set the producers birth date.
	**/
	public void setBirthDate(Date d);
	
    /**
     *  Set the value of sexCode
	 *
     */
	public void setSexCode(String value);

    /**
     *  Get the value of sexCode
     *
	 */
	@MetaData(size=1,required=true,avref="IndividualMFCorporate")
	public String getSexCode();
	
    /**
     *  Set the value of producerId
     */
	public void setProducerId(String value);

    /**
     *  Get the value of producerId
     *
	 */
	@MetaData(size=10,required=true)
	public String getProducerId();
	
    /**
     *  Set the value of companyCode
     */
	public void setCompanyCode(String value);

    /**
     *  Get the value of companyCode
     *
	 */
	@MetaData(size=3,required=true,avref="CompanyCode")
	public String getCompanyCode();
	

    /**
     *  Set the value of taxId
     */
	public void setTaxId(String value);
	
	/**
     *  Get the value of taxId
     *
     */
	@MetaData(size=15,required=true)
	public String getTaxId();

    /**
     *  Set the value of taxSuffix
     */
	public void setTaxSuffix(String value);
	
	/**
     *  Get the value of taxSuffix
     *
     */
	@MetaData(size=1,required=false)
	public String getTaxSuffix();

	/**
	 **/
	public List<Address> getAddress();

	/**
	   Get the primary address.
	**/
	public Address getPrimaryAddress();

	/**
	   Get list of all Communication Numbers (Email, phone, fax, etc.)
	**/
	public List<AgtccModel> getAgtccModel();

	/**
	   Get the primary email.
	**/
	public String getEmail();

	/**
	   Get the work phone.
	**/
	public String getWorkPhone();
	public String getHomePhone() ;

	public List getContracts();

	public List getAgreements();
	
	/**
	 * @return the agentType
	 */
	public String getAgentType();
	
	/**
	 * @param agentType the agentType to set
	 */
	public void setAgentType(String agentType);
	
	/**
	 * @return the nationalProdNo
	 */
	public String getNationalProdNo();
	
	/**
	 * @param nationalProdNo the nationalProdNo to set
	 */
	public void setNationalProdNo(String nationalProdNo);

	/**
	 * @return the mstrAgentId
	 */
	@MetaData (size=10)
	public String getMstrAgentId();

	/**
	 * @param mstrAgentId the mstrAgentId to set
	 */
	public void setMstrAgentId(String mstrAgentId);
	
	public String getTrxPendingInd();
	
	/**
	 * @param agentType the agentType to set
	 */
	public void setTrxPendingInd(String trxPendingInd);	
	/**
	 * @return the payNameCode
	 */
	public String getPayNameCode();
	
	/**
	 * @param payNameCode the payNameCode to set
	 */
	public void setPayNameCode(String payNameCode);


}
