package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;

import com.csc.fsg.life.context.UserContextAware;
import com.csc.fsg.life.biz.meta.MetaData;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.pplus.arch.bo.*;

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
public interface SearchRequest extends UserContextAware {
	
	/**
	 *  Set the value of companyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Get the value of companyCode
	 */
    @MetaData (size=3, required=true, avref="CompanyCode")
	public String getCompanyCode();
	/**
	 *  Set the value of producerId
	 */
	public void setProducerId(String value);
	
	/**
	 *  Get the value of producerId
	 */
    @MetaData (size=10, required=false)
	public String getProducerId();
	/**
	 *  Set the value of accountId
	 */
	public void setAccountId(String value);
	
	/**
	 *  Get the value of accountId
	 */
    @MetaData (size=15, required=false)
	public String getAccountId();
	/**
	 *  Set the value of socialSecurityNumber
	 */
	public void setSocialSecurityNumber(String value);
	
	/**
	 *  Get the value of socialSecurityNumber
	 */
    @MetaData (size=10, required=false)
	public String getSocialSecurityNumber();
	/**
	 *  Set the value of officeId
	 */
	public void setOfficeId(String value);
	
	/**
	 *  Get the value of officeId
	 */
    @MetaData (size=6, required=false)
	public String getOfficeId();
	/**
	 *  Set the value of caseId
	 */
	public void setCaseId(String value);
	
	/**
	 *  Get the value of caseId
	 */
    @MetaData (size=15, required=false)
	public String getCaseId();
	/**
	 *  Set the value of nameType
	 */
	public void setNameType(String value);
	
	/**
	 *  Get the value of nameType
	 */
    @MetaData (size=1, required=false, avref="AlphaRecordType")
	public String getNameType();
	/**
	 *  Set the value of name
	 */
	public void setName(String value);
	
	/**
	 *  Get the value of name
	 */
    @MetaData (size=80, required=false)
	public String getName();
	/**
	 *  Set the value of firstName
	 */
	public void setFirstName(String value);
	
	/**
	 *  Get the value of firstName
	 */
    @MetaData (size=25, required=false)
	public String getFirstName();
}