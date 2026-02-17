package com.csc.fsg.life.webapp.csvimport.entitykey;

import com.csc.fsg.life.webapp.csvimport.engine.*;

public class CsvAgentPersonalKey
	extends CsvEntityKey
{
	private static final long serialVersionUID = 930381548756993214L;

	private String companyCode = null;
	private String producerId = null;

	/**
	 * Constructor.
	 */
	public CsvAgentPersonalKey(String companyCode, String producerId)
	{
		this.companyCode = companyCode;
		this.producerId = producerId;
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

		if (object instanceof CsvAgentPersonalKey)
		{
			CsvAgentPersonalKey keyObject = (CsvAgentPersonalKey) object;
			return (isEqual(keyObject.getCompanyCode(), companyCode) 
			     && isEqual(keyObject.getProducerId(), producerId));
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
}
