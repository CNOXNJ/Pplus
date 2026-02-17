package com.csc.fsg.life.webapp.csvimport.entitykey;

import java.util.*;

import com.csc.fsg.life.webapp.csvimport.engine.*;

public class CsvAgentCommissionKey
	extends CsvEntityKey
{
	private static final long serialVersionUID = 9049324854872347650L;

	private String companyCode = null;
	private String producerId = null;
	private String producerProfile = null;
	private Date termDate = null;

	/**
	 * Constructor.
	 */
	public CsvAgentCommissionKey(String companyCode, String producerId, String producerProfile, Date termDate)
	{
		this.companyCode = companyCode;
		this.producerId = producerId;
		this.producerProfile = producerProfile;
		this.termDate = termDate;
	}

	/**
	 * @return A flag indicating whether two instances of CsvAgentPersonalKey
	 *         are considered equal for the purposes of loading data from csv
	 *         files.
	 */
	@Override
	public boolean equals(Object object)
	{
		if (this == object)
			return true;

		if (object instanceof CsvAgentCommissionKey)
		{
			CsvAgentCommissionKey keyObject = (CsvAgentCommissionKey) object;
			return (isEqual(keyObject.getCompanyCode(), companyCode) 
			     && isEqual(keyObject.getProducerId(), producerId) 
			     && isEqual(keyObject.getProducerProfile(), producerProfile) 
			     && isEqual(keyObject.getTermDate(), termDate));
		}
		else
		{
			return false;
		}
	}

	/**
	 * Custom implementation of hashCode(), required because of custom
	 * implementation of equals().
	 * 
	 * @return Hash Code corresponding to this object.
	 */
	@Override
	public int hashCode()
	{
		StringBuffer buf = new StringBuffer();
		buf.append(companyCode);
		buf.append(producerId);
		buf.append(producerProfile);
		buf.append(termDate);
		return buf.toString().hashCode();
	}

	/**
	 * @return Current value of the attribute <em>companyCode</em>.
	 */
	private String getCompanyCode()
	{
		return companyCode;
	}

	/**
	 * @return Current value of the attribute <em>producerId</em>.
	 */
	private String getProducerId()
	{
		return producerId;
	}

	/**
	 * @return Current value of the attribute <em>producerProfile</em>.
	 */
	private String getProducerProfile()
	{
		return producerProfile;
	}

	/**
	 * @return Current value of the attribute <em>termDate</em>.
	 */
	private Date getTermDate()
	{
		return termDate;
	}
}
