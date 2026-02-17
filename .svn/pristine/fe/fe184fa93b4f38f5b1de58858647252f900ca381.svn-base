package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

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
public interface Address extends UserContextAware {

	
	/**
	 *	@param int
	 */
	public void setRecordType(int value);

	/**
	 *	@return int
     *
	 *
	 */
	@MetaData(size=2,required=true,avref="AddressRecordType")
	public int getRecordType();
	
	/**
	 *	@param int
	 */
	public void setAddressType(int value);

	/**
	 *	@return int
	 *
	 */
	@MetaData(size=2,required=true,avref="AddressType")
	public int getAddressType();
	
	/**
	 *	@param String
	 */
	public void setPhysicalRefer(String value);

	/**
	 *	@return String
	 *
	 */
	@MetaData(size=1,required=true,avref="PhysicalReferential")
	public String getPhysicalRefer();
	
	/**
	 *	@param Date
	 */
	public void setEffectiveDate(Date value);

	/**
	 *	@return Date
	 */
	public Date getEffectiveDate();
	
	/**
	 *	@param String
	 */
	public void setAddressLine1(String value);

	/**
	 *	@return String
	 */
	public String getAddressLine1();
	
	/**
	 *	@param String
	 */
	public void setAddressLine2(String value);

	/**
	 *	@return String
	 */
	public String getAddressLine2();
	
	/**
	 *	@param String
	 */
	public void setAddressLine3(String value);

	/**
	 *	@return String
	 */
	public String getAddressLine3();
	
	/**
	 *	@param String
	 */
	public void setAddressLine4(String value);

	/**
	 *	@return String
	 */
	public String getAddressLine4();
	
	/**
	 *	@param String
	 */
	public void setCity(String value);

	/**
	 *	@return String
	 */
	public String getCity();
	
	/**
	 *	@param String
	 */
	public void setState(String value);

	/**
	 *	@return String
	 *
	 */
	@MetaData(size=2,required=false,avref="StateCode")
	public String getState();
	
	/**
	 *	@param String
	 */
	public void setZipPrefix(String value);

	/**
	 *	@return String
	 */
	public String getZipPrefix();
	
	/**
	 *	@return String
	 */
	public String getZipSuffix();

	/**
	 *	@param String
	 */
	public void setZipSuffix(String value);

	/**
	 **/
	public String getZipPostalCode();
	
	/**
	 *	@param String
	 */
	public void setCountryCode(String value);

	/**
	 *	@return String
	 *
	 */
	@MetaData(size=2,required=false,avref="CountryCode")
	public String getCountryCode();
	
	/**
	 *	@param String
	 */
	public void setReferCompCode(String value);

	/**
	 *	@return String
	 */
	public String getReferCompCode();
	
	/**
	 *	@param String
	 */
	public void setReferAddressId(String value);

	/**
	 *	@return String
	 */
	public String getReferAddressId();
	
	/**
	 *	@param int
	 */
	public void setReferRecordType(int value);

	/**
	 *	@return int
     *
	 */
	@MetaData(size=2,required=true,avref="AddressRecordType")
	public int getReferRecordType();
	
	/**
	 *	@param int
	 */
	public void setReferAddressType(int value);

	/**
	 *	@return int
	 */
	public int getReferAddressType();
}
