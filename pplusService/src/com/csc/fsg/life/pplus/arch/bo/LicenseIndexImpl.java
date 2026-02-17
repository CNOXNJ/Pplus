package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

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
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public class LicenseIndexImpl extends BaseBusinessObject implements LicenseIndex {

	protected List<LicenseIndex> licenseIndex = new ArrayList<LicenseIndex>();
	protected String stateCode;
	protected String licenseType;
	protected String LOA;
	protected String licenseStatus;
	protected Date licenseEffectiveDate;
	protected Date terminationDate;
	protected Date licRenewalDate;
	protected String LicenseNumber;
	protected String ResidentInd;
	protected String CountryCode;
	protected String CorporateAgentId;
	protected Date LicLoaTermDate;
	protected String LoaTermReason;
	protected String licUserArea;
	protected String loaUserArea;
	protected Date licLastChangeDate;
	protected Date loaLastChangeDate;
	protected String licLastChangeOperator;
	protected String loaLastChangeOperatorte;
	protected Timestamp timestampLic;
	protected Timestamp timestampLoa;

    /**
     *  Set the value of licenseIndex
     */
	public void setLicenseIndex(List<LicenseIndex> value)
	{
		licenseIndex = value;
	}
	
	/**
     *  Get the value of licenseIndex
     */
	public List<LicenseIndex> getLicenseIndex()
	{
		return licenseIndex;
	}
    /**
     *  Set the value of stateCode
     */
	public void setStateCode(String value)
	{
		stateCode = value;
	}
	
	/**
	 *  Get the value of stateCode
 	 */
	public String getStateCode()
	{
		return stateCode;
	}
    /**
     *  Set the value of licenseType
     */
	public void setLicenseType(String value)
	{
		licenseType = value;
	}
	
	/**
	 *  Get the value of licenseType
 	 */
	public String getLicenseType()
	{
		return licenseType;
	}
    /**
     *  Set the value of LOA
     */
	public void setLOA(String value)
	{
		LOA = value;
	}
	
	/**
	 *  Get the value of LOA
 	 */
	public String getLOA()
	{
		return LOA;
	}
    /**
     *  Set the value of licenseStatus
     */
	public void setLicenseStatus(String value)
	{
		licenseStatus = value;
	}
	
	/**
	 *  Get the value of licenseStatus
 	 */
	public String getLicenseStatus()
	{
		return licenseStatus;
	}
    /**
     *  Set the value of licenseEffectiveDate
     */
	public void setLicenseEffectiveDate(Date value)
	{
		licenseEffectiveDate = value;
	}
	
	/**
	 *  Get the value of licenseEffectiveDate
 	 */
	public Date getLicenseEffectiveDate()
	{
		return licenseEffectiveDate;
	}
    /**
     *  Set the value of terminationDate
     */
	public void setTerminationDate(Date value)
	{
		terminationDate = value;
	}
	
	/**
	 *  Get the value of terminationDate
 	 */
	public Date getTerminationDate()
	{
		return terminationDate;
	}
    /**
     *  Set the value of licRenewalDate
     */
	public void setLicRenewalDate(Date value)
	{
		licRenewalDate = value;
	}
	
	/**
	 *  Get the value of licRenewalDate
 	 */
	public Date getLicRenewalDate()
	{
		return licRenewalDate;
	}
    /**
     *  Set the value of LicenseNumber
     */
	public void setLicenseNumber(String value)
	{
		LicenseNumber = value;
	}
	
	/**
	 *  Get the value of LicenseNumber
 	 */
	public String getLicenseNumber()
	{
		return LicenseNumber;
	}
    /**
     *  Set the value of ResidentInd
     */
	public void setResidentInd(String value)
	{
		ResidentInd = value;
	}
	
	/**
	 *  Get the value of ResidentInd
 	 */
	public String getResidentInd()
	{
		return ResidentInd;
	}
    /**
     *  Set the value of CountryCode
     */
	public void setCountryCode(String value)
	{
		CountryCode = value;
	}
	
	/**
	 *  Get the value of CountryCode
 	 */
	public String getCountryCode()
	{
		return CountryCode;
	}
    /**
     *  Set the value of CorporateAgentId
     */
	public void setCorporateAgentId(String value)
	{
		CorporateAgentId = value;
	}
	
	/**
	 *  Get the value of CorporateAgentId
 	 */
	public String getCorporateAgentId()
	{
		return CorporateAgentId;
	}
    /**
     *  Set the value of LicLoaTermDate
     */
	public void setLicLoaTermDate(Date value)
	{
		LicLoaTermDate = value;
	}
	
	/**
	 *  Get the value of LicLoaTermDate
 	 */
	public Date getLicLoaTermDate()
	{
		return LicLoaTermDate;
	}
    /**
     *  Set the value of LoaTermReason
     */
	public void setLoaTermReason(String value)
	{
		LoaTermReason = value;
	}
	
	/**
	 *  Get the value of LoaTermReason
 	 */
	public String getLoaTermReason()
	{
		return LoaTermReason;
	}
    /**
     *  Set the value of licUserArea
     */
	public void setLicUserArea(String value)
	{
		licUserArea = value;
	}
	
	/**
	 *  Get the value of licUserArea
 	 */
	public String getLicUserArea()
	{
		return licUserArea;
	}
    /**
     *  Set the value of loaUserArea
     */
	public void setLoaUserArea(String value)
	{
		loaUserArea = value;
	}
	
	/**
	 *  Get the value of loaUserArea
 	 */
	public String getLoaUserArea()
	{
		return loaUserArea;
	}
    /**
     *  Set the value of licLastChangeDate
     */
	public void setLicLastChangeDate(Date value)
	{
		licLastChangeDate = value;
	}
	
	/**
	 *  Get the value of licLastChangeDate
 	 */
	public Date getLicLastChangeDate()
	{
		return licLastChangeDate;
	}
    /**
     *  Set the value of loaLastChangeDate
     */
	public void setLoaLastChangeDate(Date value)
	{
		loaLastChangeDate = value;
	}
	
	/**
	 *  Get the value of loaLastChangeDate
 	 */
	public Date getLoaLastChangeDate()
	{
		return loaLastChangeDate;
	}
    /**
     *  Set the value of licLastChangeOperator
     */
	public void setLicLastChangeOperator(String value)
	{
		licLastChangeOperator = value;
	}
	
	/**
	 *  Get the value of licLastChangeOperator
 	 */
	public String getLicLastChangeOperator()
	{
		return licLastChangeOperator;
	}
    /**
     *  Set the value of loaLastChangeOperatorte
     */
	public void setLoaLastChangeOperatorte(String value)
	{
		loaLastChangeOperatorte = value;
	}
	
	/**
	 *  Get the value of loaLastChangeOperatorte
 	 */
	public String getLoaLastChangeOperatorte()
	{
		return loaLastChangeOperatorte;
	}
    /**
     *  Set the value of timestampLic
     */
	public void setTimestampLic(Timestamp value)
	{
		timestampLic = value;
	}
	
	/**
	 *  Get the value of timestampLic
 	 */
	public Timestamp getTimestampLic()
	{
		return timestampLic;
	}
    /**
     *  Set the value of timestampLoa
     */
	public void setTimestampLoa(Timestamp value)
	{
		timestampLoa = value;
	}
	
	/**
	 *  Get the value of timestampLoa
 	 */
	public Timestamp getTimestampLoa()
	{
		return timestampLoa;
	}

}