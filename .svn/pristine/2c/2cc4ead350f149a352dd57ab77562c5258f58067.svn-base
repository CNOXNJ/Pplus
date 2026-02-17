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
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public interface ContractCustom extends UserContextAware {
	
	/**
	 *  Set the value of contractCustom
	 */
	public void setContractCustom(List<ContractCustom> value);
	
	/**
	 *  Get the value of contractCustom
	 */
	public List<ContractCustom> getContractCustom();
	/**
	 *  Set the value of isSelected
	 */
	public void setIsSelected(boolean value);
	
	/**
	 *  Get the value of isSelected
	 */
    @MetaData (size=1, required=false)
	public boolean getIsSelected();
	/**
	 *  Set the value of contractType
	 */
	public void setContractType(String value);
	
	/**
	 *  Get the value of contractType
	 */
    @MetaData (size=25, required=false, avref="ContractTypeCode")
	public String getContractType();
	/**
	 *  Set the value of effectiveDate
	 */
	public void setEffectiveDate(Date value);
	
	/**
	 *  Get the value of effectiveDate
	 */
    @MetaData (size=8, required=false)
	public Date getEffectiveDate();
	/**
	 *  Set the value of statusCode
	 */
	public void setStatusCode(String value);
	
	/**
	 *  Get the value of statusCode
	 */
    @MetaData (size=10, required=false, avref="ContractStatusCode")
	public String getStatusCode();
}