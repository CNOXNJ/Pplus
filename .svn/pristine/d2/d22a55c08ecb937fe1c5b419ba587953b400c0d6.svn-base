package com.csc.fsg.life.pplus.arch.bo;

import java.io.Serializable;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;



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
 * Copyright (c) 1994 - 2006 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public class AddressImpl
	extends BaseBusinessObject
	implements Address, Serializable
{
	private int recordType;
	private int addressType;
	private String physicalRefer;
	private Date effectiveDate;
	private String addressLine1;
	private String addressLine2;
	private String addressLine3;
	private String addressLine4;
	private String city;
	private String state;
	private String zipPrefix;
	private String zipSuffix;
	private String countryCode;
	private String referCompCode;
	private String referAddressId;
	private int referRecordType;
	private int referAddressType;


	/**
	 *	@param int
	 */
	public void setRecordType(int value)
	{
		this.recordType = value;
	}

	/**
	 *	@return int
	 */
	public int getRecordType()
	{
		return this.recordType;
	}	
	
	/**
	 *	@param int
	 */
	public void setAddressType(int value)
	{
		this.addressType = value;
	}

	/**
	 *	@return int
	 */
	public int getAddressType()
	{
		return this.addressType;
	}	
	
	/**
	 *	@param String
	 */
	public void setPhysicalRefer(String value)
	{
		this.physicalRefer = value;
	}

	/**
	 *	@return String
	 */
	public String getPhysicalRefer()
	{
		return this.physicalRefer;
	}	
	
	/**
	 *	@param Date
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 *	@return Date
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
	}	
	
	/**
	 *	@param String
	 */
	public void setAddressLine1(String value)
	{
		this.addressLine1 = value;
	}

	/**
	 *	@return String
	 */
	public String getAddressLine1()
	{
		return this.addressLine1;
	}	
	
	/**
	 *	@param String
	 */
	public void setAddressLine2(String value)
	{
		this.addressLine2 = value;
	}

	/**
	 *	@return String
	 */
	public String getAddressLine2()
	{
		return this.addressLine2;
	}	
	
	/**
	 *	@param String
	 */
	public void setAddressLine3(String value)
	{
		this.addressLine3 = value;
	}

	/**
	 *	@return String
	 */
	public String getAddressLine3()
	{
		return this.addressLine3;
	}	
	
	/**
	 *	@param String
	 */
	public void setAddressLine4(String value)
	{
		this.addressLine4 = value;
	}

	/**
	 *	@return String
	 */
	public String getAddressLine4()
	{
		return this.addressLine4;
	}	
	
	/**
	 *	@param String
	 */
	public void setCity(String value)
	{
		this.city = value;
	}

	/**
	 *	@return String
	 */
	public String getCity()
	{
		return this.city;
	}
	
	/**
	 *	@param String
	 */
	public void setState(String value)
	{
		this.state = value;
	}

	/**
	 *	@return String
	 */
	public String getState()
	{
		return this.state;
	}	
	
	/**
	 *	@param String
	 */
	public void setZipPrefix(String value)
	{
		zipPrefix = value;
	}

	/**
	 *	@return String
	 */
	public String getZipPrefix()
	{
		return zipPrefix;
	}
	
	/**
	 *	@return String
	 */
	public String getZipSuffix()
	{
		return zipSuffix;
	}

	/**
	 *	@param String
	 */
	public void setZipSuffix(String value)
	{
		zipSuffix = value;
	}

	/**
	 **/
	public String getZipPostalCode()
	{
		if ((zipPrefix != null) || (zipSuffix != null))
		{
			if (zipPrefix == null) zipPrefix = "     ";
			if (zipSuffix == null) zipSuffix = "";
			return zipPrefix + zipSuffix;
		}
		return "";
	}
	
	/**
	 *	@param String
	 */
	public void setCountryCode(String value)
	{
		this.countryCode = value;
	}

	/**
	 *	@return String
	 */
	public String getCountryCode()
	{
		return this.countryCode;
	}	
	
	/**
	 *	@param String
	 */
	public void setReferCompCode(String value)
	{
		this.referCompCode = value;
	}

	/**
	 *	@return String
	 */
	public String getReferCompCode()
	{
		return this.referCompCode;
	}	
	
	/**
	 *	@param String
	 */
	public void setReferAddressId(String value)
	{
		this.referAddressId = value;
	}

	/**
	 *	@return String
	 */
	public String getReferAddressId()
	{
		return this.referAddressId;
	}	
	
	/**
	 *	@param int
	 */
	public void setReferRecordType(int value)
	{
		this.referRecordType = value;
	}

	/**
	 *	@return int
	 */
	public int getReferRecordType()
	{
		return this.referRecordType;
	}	
	
	/**
	 *	@param int
	 */
	public void setReferAddressType(int value)
	{
		this.referAddressType = value;
	}

	/**
	 *	@return int
	 */
	public int getReferAddressType()
	{
		return this.referAddressType;
	}	
	
	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nrecordType: ");
        buf.append(recordType);
		buf.append("\naddressType: ");
        buf.append(addressType);
		buf.append("\nphysicalRefer: ");
        buf.append(physicalRefer);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\naddressLine1: ");
        buf.append(addressLine1);
		buf.append("\naddressLine2: ");
        buf.append(addressLine2);
		buf.append("\naddressLine3: ");
        buf.append(addressLine3);
		buf.append("\naddressLine4: ");
        buf.append(addressLine4);
		buf.append("\ncity: ");
        buf.append(city);
		buf.append("\nstate: ");
        buf.append(state);
		buf.append("\nzipPostalCode: ");
        buf.append(getZipPostalCode());
		buf.append("\ncountryCode: ");
        buf.append(countryCode);
		buf.append("\nreferCompCode: ");
        buf.append(referCompCode);
		buf.append("\nreferAddressId: ");
        buf.append(referAddressId);
		buf.append("\nreferRecordType: ");
        buf.append(referRecordType);
		buf.append("\nreferAddressType: ");
        buf.append(referAddressType);
        return buf.toString();
    }
}
