package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;


/**
 * Data transfer interface that represents data in the TOB3O table for Stat Company for High Values.
 * SHK 3/5/2012 127952
 */
public class Tob3oStatCompanyModelImpl
	extends BusinessRuleModelImpl
	implements Tob3oStatCompanyModel
{
	private String statCompCode;
	private Date effectiveDate;

	/**
	 * Creates a new Tob3oModelImpl object.
	 */
	public Tob3oStatCompanyModelImpl()
	{
		super();
	}

	/**
	 * Creates a new Tob3oModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public Tob3oStatCompanyModelImpl(Tob3oModel model)
	{
		super();

		statCompCode = model.getStatCompCode();
	}

	/**
	 * Sets a new value to the effectiveDate property.
	 * 
	 * @param value
	 *        New value for effectiveDate property.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 * Returns the current value of the effectiveDate property.
	 * #renderdoc(pcolumnName: EFFECTIVE_DATE 
	 *            columnType: CHAR 
	 *            precision: 8
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: effectiveDate 
	 *            modelColumnType: Date 
	 *            modelColumnSize: 8
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the effectiveDate property.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
	}

	/**
	 * @return The string representation of all applicable key fields, except
	 *         the effective date.
	 */
	public String getKeyStringWithNoEffectiveDate()
	{
		StringBuffer buf = new StringBuffer();
		buf.append(statCompCode);
		return buf.toString();
	}
	/**
	 * Sets a new value to the statCompCode property.
	 * 
	 * @param value
	 *        New value for statCompCode property.
	 * @see #getStatCompCode
	 */
	public void setStatCompCode(String value)
	{
		this.statCompCode = value;
	}

	/**
	 * Returns the current value of the statCompCode property.
	 * #renderdoc(pcolumnName: STAT_COMP_CODE 
	 *            columnType: CHAR 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: statCompCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the statCompCode property.
	 * @see #setStatCompCode
	 */
	public String getStatCompCode()
	{
		return this.statCompCode;
	}

	/**
	 * Dumps model class to a string.
	 */
	@Override
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("\nstatCompCode: ");
		buf.append(statCompCode);
		return buf.toString();
	}
}
