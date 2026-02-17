package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

/**
 * Data transfer class that represents data in the TOBEO table.
 */
public class TobeoModelImpl
	extends BusinessRuleModelImpl
	implements TobeoModel
{
 	private static final long serialVersionUID = 2438782347590043423L;
 	
	private String companyCode;
	private String statCoCode;
	private String variationCode1;
	private String variationCode2;
	private String covPlanCode;
	private Date effectiveDate;
	private String commOption;
	private String userArea;
	private Integer abcValFreq;
	private String abcValMethod;
	private Integer waitingPeriod;
	private Double minAssetValue;

	/**
	 * Creates a new TobeoModelImpl object.
	 */
	public TobeoModelImpl()
	{
		super();
	}

	/**
	 * Creates a new TobeoModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public TobeoModelImpl(TobeoModel model)
	{
		super();
		
		companyCode = model.getCompanyCode();
		statCoCode = model.getStatCoCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		covPlanCode = model.getCovPlanCode();
		effectiveDate = model.getEffectiveDate();
		commOption = model.getCommOption();
		userArea = model.getUserArea();
		abcValFreq = model.getAbcValFreq();
		abcValMethod = model.getAbcValMethod();
		waitingPeriod = model.getWaitingPeriod();
		minAssetValue = model.getMinAssetValue();
	}

	/**
	 * @return The string representation of all applicable key fields, except
	 *         the effective date.
	 */
	public String getKeyStringWithNoEffectiveDate()
	{
		StringBuffer buf = new StringBuffer();
		buf.append(companyCode);
		buf.append('\t');
		buf.append(statCoCode);
		buf.append('\t');
		buf.append(variationCode1);
		buf.append('\t');
		buf.append(variationCode2);
		buf.append('\t');
		buf.append(covPlanCode);
		buf.append('\t');
		buf.append(commOption);
		buf.append('\t');
		buf.append(userArea);
		return buf.toString();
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
	 * Sets a new value to the statCoCode property.
	 * 
	 * @param value
	 *        New value for statCoCode property.
	 * @see #getStatCoCode
	 */
	public void setStatCoCode(String value)
	{
		this.statCoCode = value;
	}

	/**
	 * Returns the current value of the statCoCode property.
	 * #renderdoc(pcolumnName: STAT_CO_CODE 
	 *            columnType: CHAR 
	 *            precision: 3 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: statCoCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the statCoCode property.
	 * @see #setStatCoCode
	 */
	public String getStatCoCode()
	{
		return this.statCoCode;
	}

	/**
	 * Sets a new value to the variationCode1 property.
	 * 
	 * @param value
	 *        New value for variationCode1 property.
	 * @see #getVariationCode1
	 */
	public void setVariationCode1(String value)
	{
		this.variationCode1 = value;
	}

	/**
	 * Returns the current value of the variationCode1 property.
	 * #renderdoc(pcolumnName: VARIATION_CODE_1 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: variationCode1 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the variationCode1 property.
	 * @see #setVariationCode1
	 */
	@Override
	public String getVariationCode1()
	{
		return this.variationCode1;
	}

	/**
	 * Sets a new value to the variationCode2 property.
	 * 
	 * @param value
	 *        New value for variationCode2 property.
	 * @see #getVariationCode2
	 */
	public void setVariationCode2(String value)
	{
		this.variationCode2 = value;
	}

	/**
	 * Returns the current value of the variationCode2 property.
	 * #renderdoc(pcolumnName: VARIATION_CODE_2 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: variationCode2 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the variationCode2 property.
	 * @see #setVariationCode2
	 */
	@Override
	public String getVariationCode2()
	{
		return this.variationCode2;
	}

	/**
	 * Sets a new value to the covPlanCode property.
	 * 
	 * @param value
	 *        New value for covPlanCode property.
	 * @see #getCovPlanCode
	 */
	public void setCovPlanCode(String value)
	{
		this.covPlanCode = value;
	}

	/**
	 * Returns the current value of the covPlanCode property.
	 * #renderdoc(pcolumnName: COV_PLAN_CODE 
	 *            columnType: CHAR 
	 *            precision: 6
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: covPlanCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 6
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the covPlanCode property.
	 * @see #setCovPlanCode
	 */
	public String getCovPlanCode()
	{
		return this.covPlanCode;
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
	 * Sets a new value to the commOption property.
	 * 
	 * @param value
	 *        New value for commOption property.
	 * @see #getCommOption
	 */
	public void setCommOption(String value)
	{
		this.commOption = value;
	}

	/**
	 * Returns the current value of the commOption property.
	 * #renderdoc(pcolumnName: COMM_OPTION 
	 *            columnType: CHAR 
	 *            precision: 4 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commOption 
	 *            modelColumnType: String 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commOption property.
	 * @see #setCommOption
	 */
	public String getCommOption()
	{
		return this.commOption;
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
	 * Sets a new value to the abcValFreq property.
	 * 
	 * @param value
	 *        New value for abcValFreq property.
	 * @see #getAbcValFreq
	 */
	public void setAbcValFreq(Integer value)
	{
		this.abcValFreq = value;
	}

	/**
	 * Returns the current value of the abcValFreq property.
	 * #renderdoc(pcolumnName: ABC_VAL_FREQ 
	 *            columnType: INTEGER 
	 *            precision: 2
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: abcValFreq 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the abcValFreq property.
	 * @see #setAbcValFreq
	 */
	public Integer getAbcValFreq()
	{
		return this.abcValFreq;
	}

	/**
	 * Sets a new value to the abcValMethod property.
	 * 
	 * @param value
	 *        New value for abcValMethod property.
	 * @see #getAbcValMethod
	 */
	public void setAbcValMethod(String value)
	{
		this.abcValMethod = value;
	}

	/**
	 * Returns the current value of the abcValMethod property.
	 * #renderdoc(pcolumnName: ABC_VAL_METHOD 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: abcValMethod 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the abcValMethod property.
	 * @see #setAbcValMethod
	 */
	public String getAbcValMethod()
	{
		return this.abcValMethod;
	}

	/**
	 * Sets a new value to the waitingPeriod property.
	 * 
	 * @param value
	 *        New value for waitingPeriod property.
	 * @see #getWaitingPeriod
	 */
	public void setWaitingPeriod(Integer value)
	{
		this.waitingPeriod = value;
	}

	/**
	 * Returns the current value of the waitingPeriod property.
	 * #renderdoc(pcolumnName: WAITING_PERIOD 
	 *            columnType: INTEGER 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: waitingPeriod 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the waitingPeriod property.
	 * @see #setWaitingPeriod
	 */
	public Integer getWaitingPeriod()
	{
		return this.waitingPeriod;
	}

	/**
	 * Sets a new value to the minAssetValue property.
	 * 
	 * @param value
	 *        New value for minAssetValue property.
	 * @see #getMinAssetValue
	 */
	public void setMinAssetValue(Double value)
	{
		this.minAssetValue = value;
	}

	/**
	 * Returns the current value of the minAssetValue property.
	 * #renderdoc(pcolumnName: MIN_ASSET_VALUE 
	 *            columnType: DECIMAL 
	 *            precision: 11
	 *            scale: 2 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: minAssetValue 
	 *            modelColumnType: Double 
	 *            modelColumnSize: 13 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the minAssetValue property.
	 * @see #setMinAssetValue
	 */
	public Double getMinAssetValue()
	{
		return this.minAssetValue;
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
		buf.append("\nstatCoCode: ");
		buf.append(statCoCode);
		buf.append("\nvariationCode1: ");
		buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
		buf.append(variationCode2);
		buf.append("\ncovPlanCode: ");
		buf.append(covPlanCode);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\ncommOption: ");
		buf.append(commOption);
		buf.append("\nuserArea: ");
		buf.append(userArea);
		buf.append("\nabcValFreq: ");
		buf.append(abcValFreq);
		buf.append("\nabcValMethod: ");
		buf.append(abcValMethod);
		buf.append("\nwaitingPeriod: ");
		buf.append(waitingPeriod);
		buf.append("\nminAssetValue: ");
		buf.append(minAssetValue);
		return buf.toString();
	}
}
