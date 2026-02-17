package com.csc.fsg.life.avm.arch.bo;

import com.csc.fsg.life.biz.meta.*;
import java.sql.*;
import java.util.Date;

import com.csc.fsg.life.biz.bo.*;


/**
 * Data transfer class that represents data in the AVALFLD table.
 */
public class AvalfldModelImpl
	extends BaseBusinessObject
	implements AvalfldModel
{
	private String applKey;
	private String envrnmntKey;
	private String fieldKey;
	private String pageKey;
	private String companyKey;
	private String product;
	private String trxCode;
	private String fieldStatus;
	private String fieldProject;
	private String lstChangedBy;
	private Date lstChangeDate;
	private Timestamp timeStamp;
	private Integer cacheind;

	/**
	 * Constructor
	 */
	public AvalfldModelImpl()
	{
	}

	/**
	 * Sets a new value to the applKey property.
	 * 
	 * @param value
	 *            New value for applKey property.
	 * @see #getApplKey
	 */
	public void setApplKey(String value)
	{
		this.applKey = value;
	}

	/**
	 * Returns the current value of the applKey property.
	 * 
	 * 
	 * @return The value of the applKey property.
	 * @see #setApplKey
	 */
@MetaData (size=25)
	public String getApplKey()
	{
		return this.applKey;
	}

	/**
	 * Sets a new value to the envrnmntKey property.
	 * 
	 * @param value
	 *            New value for envrnmntKey property.
	 * @see #getEnvrnmntKey
	 */
	public void setEnvrnmntKey(String value)
	{
		this.envrnmntKey = value;
	}

	/**
	 * Returns the current value of the envrnmntKey property.
	 * 
	 * 
	 * @return The value of the envrnmntKey property.
	 * @see #setEnvrnmntKey
	 */
@MetaData (size=25)
	public String getEnvrnmntKey()
	{
		return this.envrnmntKey;
	}

	/**
	 * Sets a new value to the fieldKey property.
	 * 
	 * @param value
	 *            New value for fieldKey property.
	 * @see #getFieldKey
	 */
	public void setFieldKey(String value)
	{
		this.fieldKey = value;
	}

	/**
	 * Returns the current value of the fieldKey property.
	 * 
	 * 
	 * @return The value of the fieldKey property.
	 * @see #setFieldKey
	 */
@MetaData (size=25)
	public String getFieldKey()
	{
		return this.fieldKey;
	}

	/**
	 * Sets a new value to the pageKey property.
	 * 
	 * @param value
	 *            New value for pageKey property.
	 * @see #getPageKey
	 */
	public void setPageKey(String value)
	{
		this.pageKey = value;
	}

	/**
	 * Returns the current value of the pageKey property.
	 * 
	 * 
	 * @return The value of the pageKey property.
	 * @see #setPageKey
	 */
@MetaData (size=25)
	public String getPageKey()
	{
		return this.pageKey;
	}

	/**
	 * Sets a new value to the companyKey property.
	 * 
	 * @param value
	 *            New value for companyKey property.
	 * @see #getCompanyKey
	 */
	public void setCompanyKey(String value)
	{
		this.companyKey = value;
	}

	/**
	 * Returns the current value of the companyKey property.
	 * 
	 * 
	 * @return The value of the companyKey property.
	 * @see #setCompanyKey
	 */
@MetaData (size=25)
	public String getCompanyKey()
	{
		return this.companyKey;
	}

	/**
	 * Sets a new value to the product property.
	 * 
	 * @param value
	 *            New value for product property.
	 * @see #getProduct
	 */
	public void setProduct(String value)
	{
		this.product = value;
	}

	/**
	 * Returns the current value of the product property.
	 * 
	 * 
	 * @return The value of the product property.
	 * @see #setProduct
	 */
@MetaData (size=25)
	public String getProduct()
	{
		return this.product;
	}

	/**
	 * Sets a new value to the trxCode property.
	 * 
	 * @param value
	 *            New value for trxCode property.
	 * @see #getTrxCode
	 */
	public void setTrxCode(String value)
	{
		this.trxCode = value;
	}

	/**
	 * Returns the current value of the trxCode property.
	 * 
	 * 
	 * @return The value of the trxCode property.
	 * @see #setTrxCode
	 */
@MetaData (size=25)
	public String getTrxCode()
	{
		return this.trxCode;
	}

	/**
	 * Sets a new value to the fieldStatus property.
	 * 
	 * @param value
	 *            New value for fieldStatus property.
	 * @see #getFieldStatus
	 */
	public void setFieldStatus(String value)
	{
		this.fieldStatus = value;
	}

	/**
	 * Returns the current value of the fieldStatus property.
	 * 
	 * 
	 * @return The value of the fieldStatus property.
	 * @see #setFieldStatus
	 */
@MetaData (size=1)
	public String getFieldStatus()
	{
		return this.fieldStatus;
	}

	/**
	 * Sets a new value to the fieldProject property.
	 * 
	 * @param value
	 *            New value for fieldProject property.
	 * @see #getFieldProject
	 */
	public void setFieldProject(String value)
	{
		this.fieldProject = value;
	}

	/**
	 * Returns the current value of the fieldProject property.
	 * 
	 * 
	 * @return The value of the fieldProject property.
	 * @see #setFieldProject
	 */
@MetaData (size=15)
	public String getFieldProject()
	{
		return this.fieldProject;
	}

	/**
	 * Sets a new value to the lstChangedBy property.
	 * 
	 * @param value
	 *            New value for lstChangedBy property.
	 * @see #getLstChangedBy
	 */
	public void setLstChangedBy(String value)
	{
		this.lstChangedBy = value;
	}

	/**
	 * Returns the current value of the lstChangedBy property.
	 * 
	 * 
	 * @return The value of the lstChangedBy property.
	 * @see #setLstChangedBy
	 */
@MetaData (size=10)
	public String getLstChangedBy()
	{
		return this.lstChangedBy;
	}

	/**
	 * Sets a new value to the lstChangeDate property.
	 * 
	 * @param value
	 *            New value for lstChangeDate property.
	 * @see #getLstChangeDate
	 */
	public void setLstChangeDate(Date value)
	{
		this.lstChangeDate = value;
	}

	/**
	 * Returns the current value of the lstChangeDate property.
	 * 
	 * @return The value of the lstChangeDate property.
	 * @see #setLstChangeDate
	 */
	public Date getLstChangeDate()
	{
		return this.lstChangeDate;
	}

	/**
	 * Sets a new value to the timeStamp property.
	 * 
	 * @param value
	 *            New value for timeStamp property.
	 * @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 * Returns the current value of the timeStamp property.
	 * 
	 * 
	 * @return The value of the timeStamp property.
	 * @see #setTimeStamp
	 */
@MetaData (size=26)
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}

	/**
	 * Sets a new value to the cacheind property.
	 * 
	 * @param value
	 *            New value for cacheind property.
	 * @see #getCacheind
	 */
	public void setCacheind(Integer value)
	{
		this.cacheind = value;
	}

	/**
	 * Returns the current value of the cacheind property.
	 * 
	 * 
	 * @return The value of the cacheind property.
	 * @see #setCacheind
	 */
@MetaData (size=20)
	public Integer getCacheind()
	{
		return this.cacheind;
	}

	/**
	 * Dumps model class to a string.
	 */
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("\napplKey: ");
		buf.append(applKey);
		buf.append("\nenvrnmntKey: ");
		buf.append(envrnmntKey);
		buf.append("\nfieldKey: ");
		buf.append(fieldKey);
		buf.append("\npageKey: ");
		buf.append(pageKey);
		buf.append("\ncompanyKey: ");
		buf.append(companyKey);
		buf.append("\nproduct: ");
		buf.append(product);
		buf.append("\ntrxCode: ");
		buf.append(trxCode);
		buf.append("\nfieldStatus: ");
		buf.append(fieldStatus);
		buf.append("\nfieldProject: ");
		buf.append(fieldProject);
		buf.append("\nlstChangedBy: ");
		buf.append(lstChangedBy);
		buf.append("\nlstChangeDate: ");
		buf.append(lstChangeDate);
		buf.append("\ntimeStamp: ");
		buf.append(timeStamp);
		buf.append("\ncacheind: ");
		buf.append(cacheind);
		return buf.toString();
	}
}
