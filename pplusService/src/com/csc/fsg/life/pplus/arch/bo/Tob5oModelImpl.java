package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

/**
 * Data transfer class that represents data in the TOB5O table.
 */
public class Tob5oModelImpl
	extends BusinessRuleModelImpl
	implements Tob5oModel
{
	private static final long serialVersionUID = -7823647245765084213L;
	
	private String companyCode;
	private String variationCode1;
	private String variationCode2;
	private String baseCovPlanCd;
	private String contractType;
	private Integer levelIndicator;
	private Date effectiveDate;
	private String chgbkEvent;
	private String trxCode;
	private Integer issueAge;
	private Integer duration;
	private String userArea;
	private Double chgbkPercent;

	/**
	 * Creates a new Tob5oModelImpl object.
	 */
	public Tob5oModelImpl()
	{
		super();
	}

	/**
	 * Creates a new Tob5oModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public Tob5oModelImpl(Tob5oModel model)
	{
		super();
		
		companyCode = model.getCompanyCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		baseCovPlanCd = model.getBaseCovPlanCd();
		contractType = model.getContractType();
		levelIndicator = model.getLevelIndicator();
		effectiveDate = model.getEffectiveDate();
		chgbkEvent = model.getChgbkEvent();
		trxCode = model.getTrxCode();
		issueAge = model.getIssueAge();
		duration = model.getDuration();
		userArea = model.getUserArea();
		chgbkPercent = model.getChgbkPercent();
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
		buf.append(variationCode1);
		buf.append('\t');
		buf.append(variationCode2);
		buf.append('\t');
		buf.append(baseCovPlanCd);
		buf.append('\t');
		buf.append(contractType);
		buf.append('\t');
		buf.append(levelIndicator);
		buf.append('\t');
		buf.append(chgbkEvent);
		buf.append('\t');
		buf.append(trxCode);
		buf.append('\t');
		buf.append(issueAge);
		buf.append('\t');
		buf.append(duration);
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
	 * Sets a new value to the baseCovPlanCd property.
	 * 
	 * @param value
	 *        New value for baseCovPlanCd property.
	 * @see #getBaseCovPlanCd
	 */
	public void setBaseCovPlanCd(String value)
	{
		this.baseCovPlanCd = value;
	}

	/**
	 * Returns the current value of the baseCovPlanCd property.
	 * #renderdoc(pcolumnName: BASE_COV_PLAN_CD 
	 *            columnType: CHAR 
	 *            precision: 6
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: baseCovPlanCd 
	 *            modelColumnType: String 
	 *            modelColumnSize: 6
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the baseCovPlanCd property.
	 * @see #setBaseCovPlanCd
	 */
	public String getBaseCovPlanCd()
	{
		return this.baseCovPlanCd;
	}

	/**
	 * Sets a new value to the contractType property.
	 * 
	 * @param value
	 *        New value for contractType property.
	 * @see #getContractType
	 */
	public void setContractType(String value)
	{
		this.contractType = value;
	}

	/**
	 * Returns the current value of the contractType property.
	 * #renderdoc(pcolumnName: CONTRACT_TYPE 
	 *            columnType: CHAR 
	 *            precision: 6
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: contractType 
	 *            modelColumnType: String 
	 *            modelColumnSize: 6
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the contractType property.
	 * @see #setContractType
	 */
	public String getContractType()
	{
		return this.contractType;
	}

	/**
	 * Sets a new value to the levelIndicator property.
	 * 
	 * @param value
	 *        New value for levelIndicator property.
	 * @see #getLevelIndicator
	 */
	public void setLevelIndicator(Integer value)
	{
		this.levelIndicator = value;
	}

	/**
	 * Returns the current value of the levelIndicator property.
	 * #renderdoc(pcolumnName: LEVEL_INDICATOR 
	 *            columnType: INTEGER 
	 *            precision: 2
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: levelIndicator 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 4 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the levelIndicator property.
	 * @see #setLevelIndicator
	 */
	public Integer getLevelIndicator()
	{
		return this.levelIndicator;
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
	 * Sets a new value to the chgbkEvent property.
	 * 
	 * @param value
	 *        New value for chgbkEvent property.
	 * @see #getChgbkEvent
	 */
	public void setChgbkEvent(String value)
	{
		this.chgbkEvent = value;
	}

	/**
	 * Returns the current value of the chgbkEvent property.
	 * #renderdoc(pcolumnName: CHGBK_EVENT 
	 *            columnType: CHAR 
	 *            precision: 4 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: chgbkEvent 
	 *            modelColumnType: String 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the chgbkEvent property.
	 * @see #setChgbkEvent
	 */
	public String getChgbkEvent()
	{
		return this.chgbkEvent;
	}

	/**
	 * Sets a new value to the trxCode property.
	 * 
	 * @param value
	 *        New value for trxCode property.
	 * @see #getTrxCode
	 */
	public void setTrxCode(String value)
	{
		this.trxCode = value;
	}

	/**
	 * Returns the current value of the trxCode property.
	 * #renderdoc(pcolumnName: TRX_CODE 
	 *            columnType: CHAR 
	 *            precision: 4 
	 *            scale: 0
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: trxCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the trxCode property.
	 * @see #setTrxCode
	 */
	public String getTrxCode()
	{
		return this.trxCode;
	}

	/**
	 * Sets a new value to the issueAge property.
	 * 
	 * @param value
	 *        New value for issueAge property.
	 * @see #getIssueAge
	 */
	public void setIssueAge(Integer value)
	{
		this.issueAge = value;
	}

	/**
	 * Returns the current value of the issueAge property.
	 * #renderdoc(pcolumnName: ISSUE_AGE 
	 *            columnType: INTEGER 
	 *            precision: 3 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: issueAge 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the issueAge property.
	 * @see #setIssueAge
	 */
	public Integer getIssueAge()
	{
		return this.issueAge;
	}

	/**
	 * Sets a new value to the duration property.
	 * 
	 * @param value
	 *        New value for duration property.
	 * @see #getDuration
	 */
	public void setDuration(Integer value)
	{
		this.duration = value;
	}

	/**
	 * Returns the current value of the duration property.
	 * #renderdoc(pcolumnName: DURATION 
	 *            columnType: INTEGER 
	 *            precision: 2 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: duration 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the duration property.
	 * @see #setDuration
	 */
	public Integer getDuration()
	{
		return this.duration;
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
	 * Sets a new value to the chgbkPercent property.
	 * 
	 * @param value
	 *        New value for chgbkPercent property.
	 * @see #getChgbkPercent
	 */
	public void setChgbkPercent(Double value)
	{
		this.chgbkPercent = value;
	}

	/**
	 * Returns the current value of the chgbkPercent property.
	 * #renderdoc(pcolumnName: CHGBK_PERCENT 
	 *            columnType: DECIMAL 
	 *            precision: 7
	 *            scale: 4 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: chgbkPercent 
	 *            modelColumnType: Double 
	 *            modelColumnSize: 9
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the chgbkPercent property.
	 * @see #setChgbkPercent
	 */
	public Double getChgbkPercent()
	{
		return this.chgbkPercent;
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
		buf.append("\nvariationCode1: ");
		buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
		buf.append(variationCode2);
		buf.append("\nbaseCovPlanCd: ");
		buf.append(baseCovPlanCd);
		buf.append("\ncontractType: ");
		buf.append(contractType);
		buf.append("\nlevelIndicator: ");
		buf.append(levelIndicator);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\nchgbkEvent: ");
		buf.append(chgbkEvent);
		buf.append("\ntrxCode: ");
		buf.append(trxCode);
		buf.append("\nissueAge: ");
		buf.append(issueAge);
		buf.append("\nduration: ");
		buf.append(duration);
		buf.append("\nuserArea: ");
		buf.append(userArea);
		buf.append("\nchgbkPercent: ");
		buf.append(chgbkPercent);
		return buf.toString();
	}
}
