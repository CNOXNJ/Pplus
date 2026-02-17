package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/**
 * Data transfer class that represents data in the TOB1O table.
 */
public class Tob1oModelImpl
	extends BaseBusinessObject
	implements Tob1oModel
{
	private static final long serialVersionUID = 7562389539834958200L;

	private String companyCode;
	private String userArea;
	private byte[] userAreaBytes;
	private String companyName;
	private String companyNameAbbrv;

	/**
	 * Creates a new Tob1oModelImpl object.
	 */
	public Tob1oModelImpl()
	{
		super();
	}

	/**
	 * Creates a new Tob1oModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public Tob1oModelImpl(Tob1oModel model)
	{
		super();
		
		companyCode = model.getCompanyCode();
		userArea = model.getUserArea();
		companyName = model.getCompanyName();
		companyNameAbbrv = model.getCompanyNameAbbrv();
	}

	/**
	 * Sets a new value to the companyCode property.
	 * 
	 * @param value
	 *        New value for companyCode property.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 * Returns the current value of the companyCode property.
	 * #renderdoc(pcolumnName: COMPANY_CODE 
	 *            columnType: CHAR 
	 *            precision: 3 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: companyCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the companyCode property.
	 * @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}

	/**
	 * Sets a new value to the userArea property.
	 * 
	 * @param value
	 *        New value for userArea property.
	 * @see #getUserArea
	 */
	public void setUserArea(String value)
	{
		this.userArea = value;
	}

	/**
	 * Returns the current value of the userArea property.
	 * #renderdoc(pcolumnName: USER_AREA 
	 *            columnType: CHAR 
	 *            precision: 8 
	 *            scale: 0
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: userArea 
	 *            modelColumnType: String 
	 *            modelColumnSize: 8
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the userArea property.
	 * @see #setUserArea
	 */
	public String getUserArea()
	{
		return this.userArea;
	}
	/**
	 * Sets a new value to the userArea property, in byte array format.<br>
	 * Dealing directly with bytes is required for the process of high-value
	 * discovery.
	 * 
	 * @param value
	 *        New value for userArea property.
	 * @see #getUserArea
	 */
	public void setUserAreaBytes(byte[] value)
	{
		userAreaBytes = value;
	}

	/**
	 * Returns the current value of the userArea property.<br>
	 * Dealing directly with bytes is required for the process of high-value
	 * discovery.
	 * 
	 * @return The value of the userArea property.
	 * @see #setUserArea
	 */
	public byte[] getUserAreaBytes()
	{
		return userAreaBytes;
	}

	/**
	 * Sets a new value to the companyName property.
	 * 
	 * @param value
	 *        New value for companyName property.
	 * @see #getCompanyName
	 */
	public void setCompanyName(String value)
	{
		this.companyName = value;
	}

	/**
	 * Returns the current value of the companyName property.
	 * #renderdoc(pcolumnName: COMPANY_NAME 
	 *            columnType: CHAR 
	 *            precision: 50
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: companyName 
	 *            modelColumnType: String 
	 *            modelColumnSize: 50
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the companyName property.
	 * @see #setCompanyName
	 */
	public String getCompanyName()
	{
		return this.companyName;
	}

	/**
	 * Sets a new value to the companyNameAbbrv property.
	 * 
	 * @param value
	 *        New value for companyNameAbbrv property.
	 * @see #getCompanyNameAbbrv
	 */
	public void setCompanyNameAbbrv(String value)
	{
		this.companyNameAbbrv = value;
	}

	/**
	 * Returns the current value of the companyNameAbbrv property.
	 * #renderdoc(pcolumnName: COMPANY_NAME_ABBRV 
	 *            columnType: CHAR 
	 *            precision: 20
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: companyNameAbbrv 
	 *            modelColumnType: String
	 *            modelColumnSize: 20 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the companyNameAbbrv property.
	 * @see #setCompanyNameAbbrv
	 */
	public String getCompanyNameAbbrv()
	{
		return this.companyNameAbbrv;
	}

	/**
	 * Dumps model class to a string.
	 */
	@Override
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\nuserArea: ");
		buf.append(userArea);
		buf.append("\nuserAreaBytes: ");
		buf.append(userAreaBytes == null ? userAreaBytes : new String(userAreaBytes));
		buf.append("\ncompanyName: ");
		buf.append(companyName);
		buf.append("\ncompanyNameAbbrv: ");
		buf.append(companyNameAbbrv);
		return buf.toString();
	}
}
