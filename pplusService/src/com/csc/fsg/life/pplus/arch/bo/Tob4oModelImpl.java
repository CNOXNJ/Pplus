package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

/**
 * Data transfer class that represents data in the TOB4O table.
 */
public class Tob4oModelImpl
	extends BusinessRuleModelImpl
	implements Tob4oModel
{
 	private static final long serialVersionUID = -5673187984389274650L;
	
	private String companyCode;
	private String variationCode1;
	private String variationCode2;
	private String advPlanCode;
	private Date effectiveDate;
	private String covPlanCode;
	private String trxType;
	private Integer duration;
	private Integer levelCode;
	private String agentRoleCode;
	private String userArea;
	private String advanceBasis;
	private String billOptCd1;
	private String billOptCd2;
	private String billOptCd3;
	private String billOptCd4;
	private String billOptCd5;
	private String billOptCd6;
	private String pctMonUseCode;
	private Double advancePct;
	private Integer advanceMon;

	/**
	 * Creates a new Tob4oModelImpl object.
	 */
	public Tob4oModelImpl()
	{
		super();
	}

	/**
	 * Creates a new Tob4oModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public Tob4oModelImpl(Tob4oModel model)
	{
		super();
		
		companyCode = model.getCompanyCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		advPlanCode = model.getAdvPlanCode();
		effectiveDate = model.getEffectiveDate();
		covPlanCode = model.getCovPlanCode();
		trxType = model.getTrxType();
		duration = model.getDuration();
		levelCode = model.getLevelCode();
		agentRoleCode = model.getAgentRoleCode();
		userArea = model.getUserArea();
		advanceBasis = model.getAdvanceBasis();
		billOptCd1 = model.getBillOptCd1();
		billOptCd2 = model.getBillOptCd2();
		billOptCd3 = model.getBillOptCd3();
		billOptCd4 = model.getBillOptCd4();
		billOptCd5 = model.getBillOptCd5();
		billOptCd6 = model.getBillOptCd6();
		pctMonUseCode = model.getPctMonUseCode();
		advancePct = model.getAdvancePct();
		advanceMon = model.getAdvanceMon();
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
		buf.append(advPlanCode);
		buf.append('\t');
		buf.append(covPlanCode);
		buf.append('\t');
		buf.append(trxType);
		buf.append('\t');
		buf.append(duration);
		buf.append('\t');
		buf.append(levelCode);
		buf.append('\t');
		buf.append(agentRoleCode);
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
	 * Sets a new value to the advPlanCode property.
	 * 
	 * @param value
	 *        New value for advPlanCode property.
	 * @see #getAdvPlanCode
	 */
	public void setAdvPlanCode(String value)
	{
		this.advPlanCode = value;
	}

	/**
	 * Returns the current value of the advPlanCode property.
	 * #renderdoc(pcolumnName: ADV_PLAN_CODE 
	 *            columnType: CHAR 
	 *            precision: 6
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: advPlanCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 6
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the advPlanCode property.
	 * @see #setAdvPlanCode
	 */
	public String getAdvPlanCode()
	{
		return this.advPlanCode;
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
	 * Sets a new value to the trxType property.
	 * 
	 * @param value
	 *        New value for trxType property.
	 * @see #getTrxType
	 */
	public void setTrxType(String value)
	{
		this.trxType = value;
	}

	/**
	 * Returns the current value of the trxType property.
	 * #renderdoc(pcolumnName: TRX_TYPE 
	 *            columnType: CHAR 
	 *            precision: 4 
	 *            scale: 0
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: trxType 
	 *            modelColumnType: String 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the trxType property.
	 * @see #setTrxType
	 */
	public String getTrxType()
	{
		return this.trxType;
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
	 * Sets a new value to the levelCode property.
	 * 
	 * @param value
	 *        New value for levelCode property.
	 * @see #getLevelCode
	 */
	public void setLevelCode(Integer value)
	{
		this.levelCode = value;
	}

	/**
	 * Returns the current value of the levelCode property.
	 * #renderdoc(pcolumnName: LEVEL_CODE 
	 *            columnType: INTEGER 
	 *            precision: 2
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: levelCode 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the levelCode property.
	 * @see #setLevelCode
	 */
	public Integer getLevelCode()
	{
		return this.levelCode;
	}

	/**
	 * Sets a new value to the agentRoleCode property.
	 * 
	 * @param value
	 *        New value for agentRoleCode property.
	 * @see #getAgentRoleCode
	 */
	public void setAgentRoleCode(String value)
	{
		this.agentRoleCode = value;
	}

	/**
	 * Returns the current value of the agentRoleCode property.
	 * #renderdoc(pcolumnName: AGENT_ROLE_CODE 
	 *            columnType: CHAR 
	 *            precision: 2
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: agentRoleCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 2
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the agentRoleCode property.
	 * @see #setAgentRoleCode
	 */
	public String getAgentRoleCode()
	{
		return this.agentRoleCode;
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
	 * Sets a new value to the advanceBasis property.
	 * 
	 * @param value
	 *        New value for advanceBasis property.
	 * @see #getAdvanceBasis
	 */
	public void setAdvanceBasis(String value)
	{
		this.advanceBasis = value;
	}

	/**
	 * Returns the current value of the advanceBasis property.
	 * #renderdoc(pcolumnName: ADVANCE_BASIS 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: advanceBasis 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the advanceBasis property.
	 * @see #setAdvanceBasis
	 */
	public String getAdvanceBasis()
	{
		return this.advanceBasis;
	}

	/**
	 * Sets a new value to the billOptCd1 property.
	 * 
	 * @param value
	 *        New value for billOptCd1 property.
	 * @see #getBillOptCd1
	 */
	public void setBillOptCd1(String value)
	{
		this.billOptCd1 = value;
	}

	/**
	 * Returns the current value of the billOptCd1 property.
	 * #renderdoc(pcolumnName: BILL_OPT_CD_1 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: billOptCd1 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the billOptCd1 property.
	 * @see #setBillOptCd1
	 */
	public String getBillOptCd1()
	{
		return this.billOptCd1;
	}

	/**
	 * Sets a new value to the billOptCd2 property.
	 * 
	 * @param value
	 *        New value for billOptCd2 property.
	 * @see #getBillOptCd2
	 */
	public void setBillOptCd2(String value)
	{
		this.billOptCd2 = value;
	}

	/**
	 * Returns the current value of the billOptCd2 property.
	 * #renderdoc(pcolumnName: BILL_OPT_CD_2 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: billOptCd2 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the billOptCd2 property.
	 * @see #setBillOptCd2
	 */
	public String getBillOptCd2()
	{
		return this.billOptCd2;
	}

	/**
	 * Sets a new value to the billOptCd3 property.
	 * 
	 * @param value
	 *        New value for billOptCd3 property.
	 * @see #getBillOptCd3
	 */
	public void setBillOptCd3(String value)
	{
		this.billOptCd3 = value;
	}

	/**
	 * Returns the current value of the billOptCd3 property.
	 * #renderdoc(pcolumnName: BILL_OPT_CD_3 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: billOptCd3 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the billOptCd3 property.
	 * @see #setBillOptCd3
	 */
	public String getBillOptCd3()
	{
		return this.billOptCd3;
	}

	/**
	 * Sets a new value to the billOptCd4 property.
	 * 
	 * @param value
	 *        New value for billOptCd4 property.
	 * @see #getBillOptCd4
	 */
	public void setBillOptCd4(String value)
	{
		this.billOptCd4 = value;
	}

	/**
	 * Returns the current value of the billOptCd4 property.
	 * #renderdoc(pcolumnName: BILL_OPT_CD_4 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: billOptCd4 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the billOptCd4 property.
	 * @see #setBillOptCd4
	 */
	public String getBillOptCd4()
	{
		return this.billOptCd4;
	}

	/**
	 * Sets a new value to the billOptCd5 property.
	 * 
	 * @param value
	 *        New value for billOptCd5 property.
	 * @see #getBillOptCd5
	 */
	public void setBillOptCd5(String value)
	{
		this.billOptCd5 = value;
	}

	/**
	 * Returns the current value of the billOptCd5 property.
	 * #renderdoc(pcolumnName: BILL_OPT_CD_5 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: billOptCd5 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the billOptCd5 property.
	 * @see #setBillOptCd5
	 */
	public String getBillOptCd5()
	{
		return this.billOptCd5;
	}

	/**
	 * Sets a new value to the billOptCd6 property.
	 * 
	 * @param value
	 *        New value for billOptCd6 property.
	 * @see #getBillOptCd6
	 */
	public void setBillOptCd6(String value)
	{
		this.billOptCd6 = value;
	}

	/**
	 * Returns the current value of the billOptCd6 property.
	 * #renderdoc(pcolumnName: BILL_OPT_CD_6 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: billOptCd6 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the billOptCd6 property.
	 * @see #setBillOptCd6
	 */
	public String getBillOptCd6()
	{
		return this.billOptCd6;
	}

	/**
	 * Sets a new value to the pctMonUseCode property.
	 * 
	 * @param value
	 *        New value for pctMonUseCode property.
	 * @see #getPctMonUseCode
	 */
	public void setPctMonUseCode(String value)
	{
		this.pctMonUseCode = value;
	}

	/**
	 * Returns the current value of the pctMonUseCode property.
	 * #renderdoc(pcolumnName: PCT_MON_USE_CODE 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: pctMonUseCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the pctMonUseCode property.
	 * @see #setPctMonUseCode
	 */
	public String getPctMonUseCode()
	{
		return this.pctMonUseCode;
	}

	/**
	 * Sets a new value to the advancePct property.
	 * 
	 * @param value
	 *        New value for advancePct property.
	 * @see #getAdvancePct
	 */
	public void setAdvancePct(Double value)
	{
		this.advancePct = value;
	}

	/**
	 * Returns the current value of the advancePct property.
	 * #renderdoc(pcolumnName: ADVANCE_PCT 
	 *            columnType: DECIMAL 
	 *            precision: 5
	 *            scale: 2 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: advancePct 
	 *            modelColumnType: Double 
	 *            modelColumnSize: 7
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the advancePct property.
	 * @see #setAdvancePct
	 */
	public Double getAdvancePct()
	{
		return this.advancePct;
	}

	/**
	 * Sets a new value to the advanceMon property.
	 * 
	 * @param value
	 *        New value for advanceMon property.
	 * @see #getAdvanceMon
	 */
	public void setAdvanceMon(Integer value)
	{
		this.advanceMon = value;
	}

	/**
	 * Returns the current value of the advanceMon property.
	 * #renderdoc(pcolumnName: ADVANCE_MON 
	 *            columnType: INTEGER 
	 *            precision: 2
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: advanceMon 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the advanceMon property.
	 * @see #setAdvanceMon
	 */
	public Integer getAdvanceMon()
	{
		return this.advanceMon;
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
		buf.append("\nadvPlanCode: ");
		buf.append(advPlanCode);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\ncovPlanCode: ");
		buf.append(covPlanCode);
		buf.append("\ntrxType: ");
		buf.append(trxType);
		buf.append("\nduration: ");
		buf.append(duration);
		buf.append("\nlevelCode: ");
		buf.append(levelCode);
		buf.append("\nagentRoleCode: ");
		buf.append(agentRoleCode);
		buf.append("\nuserArea: ");
		buf.append(userArea);
		buf.append("\nadvanceBasis: ");
		buf.append(advanceBasis);
		buf.append("\nbillOptCd1: ");
		buf.append(billOptCd1);
		buf.append("\nbillOptCd2: ");
		buf.append(billOptCd2);
		buf.append("\nbillOptCd3: ");
		buf.append(billOptCd3);
		buf.append("\nbillOptCd4: ");
		buf.append(billOptCd4);
		buf.append("\nbillOptCd5: ");
		buf.append(billOptCd5);
		buf.append("\nbillOptCd6: ");
		buf.append(billOptCd6);
		buf.append("\npctMonUseCode: ");
		buf.append(pctMonUseCode);
		buf.append("\nadvancePct: ");
		buf.append(advancePct);
		buf.append("\nadvanceMon: ");
		buf.append(advanceMon);
		return buf.toString();
	}
}
