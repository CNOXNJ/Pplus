package com.csc.fsg.life.pplus.arch.bo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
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
 * Copyright (c) 1994 - 2006 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
public class ProducerImpl
	extends BaseBusinessObject
	implements Producer, Serializable
{
	// Key fields.
	protected String producerId = null;
	protected String companyCode = null;
	
	// Individual/Corporate Info
	protected String firstName = null;
	protected String middleName = null;
	protected String lastName = null;
	protected String suffix = null;
	protected String prefix = null;
	protected String corporateName = null;
	protected Date   birthDate = null;
	protected String sexCode = null;
	protected String taxId = null;
	protected String taxSuffix = null;
	protected String legacyId = null;
	protected String agencyNumber = null;
	protected String agentStatus = null;
	protected String agentType = null;
	protected String nationalProdNo = null;
	protected String mstrAgentId = null;
	protected String trxPendingInd = null;
	protected String payNameCode = null;

	// Addresses
	protected List<Address> address = new ArrayList<Address>();

	// Communication (Email, Phone, etc) Numbers
	protected List<AgtccModel> numbers = new ArrayList<AgtccModel>();

	// Contracts and agreements
	protected List contracts = new ArrayList();
	protected List agreements = new ArrayList();
	

	/**
	   Gets the full name of the producer (prefix first last suffix) or (corporate name)
	**/
	public String getFullName()
	{
		StringBuffer name = new StringBuffer();

		// If corp or payNameCode is N, just return it.
		if (isCorporation() || (getPayNameCode() != null && getPayNameCode().equalsIgnoreCase("N")))
			return corporateName;

		// Build full name for individual
		if (prefix != null)
		{
			name.append(prefix);
			name.append(" ");
		}
		if (firstName != null)
		{
			name.append(firstName);
			name.append(" ");
		}
		if (middleName != null)
		{
			name.append(middleName);
			name.append(" ");
		}
		if (lastName != null)
		{
			name.append(lastName);
			name.append(" ");
		}
		if (suffix != null)
			name.append(suffix);
		
		return name.toString();
	}

	/**
	   Is this producer a corporation or an individual.
	**/
	public boolean isCorporation()
	{
		return ((sexCode != null) && (sexCode.equalsIgnoreCase("E")));
	}

    /**
     *  Set the value of legacyId
     */
	public void setLegacyId(String value)
	{
		legacyId = value;
	}
	
	/**
     *  Get the value of legacyId
     */
	public String getLegacyId()
	{
		return legacyId;
	}

    /**
     *  Set the value of firstName
     */
	public void setFirstName(String value)
	{
		firstName = value;
	}
	
	/**
     *  Get the value of firstName
     */
	public String getFirstName()
	{
		return firstName;
	}

    /**
     *  Set the value of middleName
     */
	public void setMiddleName(String value)
	{
		middleName = value;
	}
	
	/**
     *  Get the value of middleName
     */
	public String getMiddleName()
	{
		return middleName;
	}
	
    /**
     *  Set the value of lastName
     */
	public void setLastName(String value)
	{
		lastName = value;
	}
	
	/**
     *  Get the value of lastName
     */
	public String getLastName()
	{
		return lastName;
	}
	
    /**
     *  Set the value of suffix
     */
	public void setSuffix(String value)
	{
		suffix = value;
	}
	
	/**
     *  Get the value of suffix
     */
	public String getSuffix()
	{
		return suffix;
	}
	
    /**
     *  Set the value of prefix
     */
	public void setPrefix(String value)
	{
		prefix = value;
	}
	
	/**
     *  Get the value of prefix
     */
	public String getPrefix()
	{
		return prefix;
	}
	
	/**
     *  Set the value of agencyNumber
     */	
	public void setAgencyNumber(String value)
	{
		agencyNumber=value;		
	}

	/**
     *  Get the value of agencyNumber
     */	
	public String getAgencyNumber() 
	{
		return agencyNumber;
	}
	
	/**
	 * @return the agentStatus
	 */
	public String getAgentStatus() {
		return agentStatus;
	}

	/**
	 * @param agentStatus the agentStatus to set
	 */
	public void setAgentStatus(String agentStatus) {
		this.agentStatus = agentStatus;
	}

	/**
     *  Set the value of corporateName
     */
	public void setCorporateName(String value)
	{
		corporateName = value;
	}
	
	/**
     *  Get the value of corporateName
     */
	public String getCorporateName()
	{
		return corporateName;
	}

	/**
	   Get the producers birth date.
	**/
	public Date getBirthDate()
	{
		return birthDate;
	}

	/**
	   Set the producers birth date.
	**/
	public void setBirthDate(Date d)
	{
		birthDate = d;
	}
	
    /**
     *  Set the value of sexCode
     */
	public void setSexCode(String value)
	{
		sexCode = value;
	}
	
	/**
     *  Get the value of sexCode
     */
	public String getSexCode()
	{
		return sexCode;
	}
	
    /**
     *  Set the value of producerId
     */
	public void setProducerId(String value)
	{
		producerId = value;
	}
	
	/**
     *  Get the value of producerId
     */
	public String getProducerId()
	{
		return producerId;
	}
	
    /**
     *  Set the value of companyCode
     */
	public void setCompanyCode(String value)
	{
		companyCode = value;
	}
	
	/**
     *  Get the value of companyCode
     */
	public String getCompanyCode()
	{
		return companyCode;
	}
	
    /**
     *  Set the value of taxId
     */
	public void setTaxId(String value)
	{
		taxId = value;
	}
	
	/**
     *  Get the value of taxId
     */
	public String getTaxId()
	{
		return taxId;
	}

    /**
     *  Set the value of taxSuffix
     */
	public void setTaxSuffix(String value)
	{
		taxSuffix = value;
	}
	
	/**
     *  Get the value of taxSuffix
     */
	public String getTaxSuffix()
	{
		return taxSuffix;
	}


	public List<Address> getAddress()
	{
		return address;
	}

	/**
	   Get the primary address.
	**/
	public Address getPrimaryAddress()
	{
		for(Iterator<Address> itt = address.iterator(); itt.hasNext();)
		{
			Address a = itt.next();
			if (a.getAddressType() == 1)
				return a;
		}
		return null;
	}

	/**
	   Get list of all Communication Numbers (Email, phone, fax, etc.)
	**/
	public List<AgtccModel> getAgtccModel()
	{
		return numbers;
	}

	/**
	   Get the primary email.
	**/
	public String getEmail() { return getAgtccModel("EM"); }

	/**
	   Get the work phone.
	**/
	public String getWorkPhone() { return getAgtccModel("WP"); }
	
	public String getHomePhone() { return getAgtccModel("HP"); }


	public String getAgtccModel(String typ)
	{
		for(Iterator<AgtccModel> itt = numbers.iterator(); itt.hasNext();)
		{
			AgtccModel n = itt.next();
			String nextTyp = n.getCommType();
			if ((nextTyp != null) && (nextTyp.equalsIgnoreCase(typ)))
				return n.getCommNum();
		}
		return "";
	}


	public List getContracts()
	{
		return contracts;
	}

	public List getAgreements()
	{
		return agreements;
	}

	/**
	 * @return the agentType
	 */
	public String getAgentType() {
		return agentType;
	}

	/**
	 * @param agentType the agentType to set
	 */
	public void setAgentType(String agentType) {
		this.agentType = agentType;
	}

	/**
	 * @return the nationalProdNo
	 */
	public String getNationalProdNo() {
		return nationalProdNo;
	}

	/**
	 * @param nationalProdNo the nationalProdNo to set
	 */
	public void setNationalProdNo(String nationalProdNo) {
		this.nationalProdNo = nationalProdNo;
	}

	/**
	 * @return the mstrAgentId
	 */
	public String getMstrAgentId() {
		return mstrAgentId;
	}

	/**
	 * @param mstrAgentId the mstrAgentId to set
	 */
	public void setMstrAgentId(String mstrAgentId) {
		this.mstrAgentId = mstrAgentId;
	}
	
	/**
	 * @return the trxPendingInd
	 */
	public String getTrxPendingInd() {
		return trxPendingInd;
	}

	/**
	 * @param mstrAgentId the mstrAgentId to set
	 */
	public void setTrxPendingInd(String trxPendingInd) {
		this.trxPendingInd = trxPendingInd;
	}
	/**
	 * @return the payNameCode
	 */
	public String getPayNameCode() {
		return payNameCode;
	}

	/**
	 * @param payNameCode the payNameCode to set
	 */
	public void setPayNameCode(String payNameCode) {
		this.payNameCode = payNameCode;
	}
}
