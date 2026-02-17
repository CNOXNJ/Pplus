package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

/**
 * Data transfer class that represents data in the TOBVR table.
 */
public class TobvrModelImpl
	extends BusinessRuleModelImpl
	implements TobvrModel
{
 	private static final long serialVersionUID = -3847872394837237643L;

 	private String companyCode;
	private String statutoryCompany;
	private String variationCode1;
	private String variationCode2;
	private String lob;
	private String planCode;
	private String contractType;
	private String level;
	private String role;
	private String payType;
	private String termReason;
	private Integer durOfService;
	private Date effectiveDate;
	private String userArea;
	private String vestDurType;
	private Integer vestDur;
	private Double vestPct;
	private String reverDateRule;

	/**
	 * Creates a new TobvrModelImpl object.
	 */
	public TobvrModelImpl()
	{
		super();
	}

	/**
	 * Creates a new TobvrModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public TobvrModelImpl(TobvrModel model)
	{
		super();
		
		companyCode = model.getCompanyCode();
		statutoryCompany = model.getStatutoryCompany();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		lob = model.getLob();
		planCode = model.getPlanCode();
		contractType = model.getContractType();
		level = model.getLevel();
		role = model.getRole();
		payType = model.getPayType();
		termReason = model.getTermReason();
		durOfService = model.getDurOfService();
		effectiveDate = model.getEffectiveDate();
		userArea = model.getUserArea();
		vestDurType = model.getVestDurType();
		vestDur = model.getVestDur();
		vestPct = model.getVestPct();
		reverDateRule = model.getReverDateRule();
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
	 	buf.append(statutoryCompany);
		buf.append('\t');
	 	buf.append(variationCode1);
		buf.append('\t');
	 	buf.append(variationCode2);
		buf.append('\t');
	 	buf.append(lob);
		buf.append('\t');
	 	buf.append(planCode);
		buf.append('\t');
	 	buf.append(contractType);
		buf.append('\t');
	 	buf.append(level);
		buf.append('\t');
	 	buf.append(role);
		buf.append('\t');
	 	buf.append(payType);
		buf.append('\t');
	 	buf.append(termReason);
		buf.append('\t');
	 	buf.append(durOfService);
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
	 *            isPrimaryKey: true 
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
	 * Sets a new value to the statutoryCompany property.
	 * 
	 * @param value
	 *        New value for statutoryCompany property.
	 * @see #getStatutoryCompany
	 */
	public void setStatutoryCompany(String value)
	{
		this.statutoryCompany = value;
	}

	/**
	 * Returns the current value of the statutoryCompany property.
	 * #renderdoc(pcolumnName: STATUTORY_COMPANY 
	 *            columnType: CHAR 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: true 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: statutoryCompany 
	 *            modelColumnType: String
	 *            modelColumnSize: 3 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the statutoryCompany property.
	 * @see #setStatutoryCompany
	 */
	public String getStatutoryCompany()
	{
		return this.statutoryCompany;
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
	 *            isPrimaryKey: true 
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
	 *            isPrimaryKey: true 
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
	 * Sets a new value to the lob property.
	 * 
	 * @param value
	 *        New value for lob property.
	 * @see #getLob
	 */
	public void setLob(String value)
	{
		this.lob = value;
	}

	/**
	 * Returns the current value of the lob property. 
	 * #renderdoc(pcolumnName: LOB 
	 *            columnType: CHAR 
	 *            precision: 3 
	 *            scale: 0 
	 *            isPrimaryKey: true 
	 *            isNullable: false 
	 *            isAutoIncremented: false 
	 *            modelColumnName: lob 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the lob property.
	 * @see #setLob
	 */
	public String getLob()
	{
		return this.lob;
	}

	/**
	 * Sets a new value to the planCode property.
	 * 
	 * @param value
	 *        New value for planCode property.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value)
	{
		this.planCode = value;
	}

	/**
	 * Returns the current value of the planCode property.
	 * #renderdoc(pcolumnName: PLAN_CODE 
	 *            columnType: CHAR 
	 *            precision: 6 
	 *            scale: 0
	 *            isPrimaryKey: true 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: planCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 6
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the planCode property.
	 * @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return this.planCode;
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
	 *            isPrimaryKey: true 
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
	 * Sets a new value to the level property.
	 * 
	 * @param value
	 *        New value for level property.
	 * @see #getLevel
	 */
	public void setLevel(String value)
	{
		this.level = value;
	}

	/**
	 * Returns the current value of the level property. 
	 * #renderdoc(pcolumnName: LEVEL 
	 *            columnType: CHAR 
	 *            precision: 2 
	 *            scale: 0 
	 *            isPrimaryKey: true
	 *            isNullable: false 
	 *            isAutoIncremented: false 
	 *            modelColumnName: level
	 *            modelColumnType: String 
	 *            modelColumnSize: 2 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the level property.
	 * @see #setLevel
	 */
	public String getLevel()
	{
		return this.level;
	}

	/**
	 * Sets a new value to the role property.
	 * 
	 * @param value
	 *        New value for role property.
	 * @see #getRole
	 */
	public void setRole(String value)
	{
		this.role = value;
	}

	/**
	 * Returns the current value of the role property. 
	 * #renderdoc(pcolumnName: ROLE 
	 *            columnType: CHAR 
	 *            precision: 2 
	 *            scale: 0 
	 *            isPrimaryKey: true
	 *            isNullable: false 
	 *            isAutoIncremented: false 
	 *            modelColumnName: role
	 *            modelColumnType: String 
	 *            modelColumnSize: 2 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the role property.
	 * @see #setRole
	 */
	public String getRole()
	{
		return this.role;
	}

	/**
	 * Sets a new value to the payType property.
	 * 
	 * @param value
	 *        New value for payType property.
	 * @see #getPayType
	 */
	public void setPayType(String value)
	{
		this.payType = value;
	}

	/**
	 * Returns the current value of the payType property.
	 * #renderdoc(pcolumnName: PAY_TYPE 
	 *            columnType: CHAR 
	 *            precision: 4 
	 *            scale: 0
	 *            isPrimaryKey: true 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: payType 
	 *            modelColumnType: String 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the payType property.
	 * @see #setPayType
	 */
	public String getPayType()
	{
		return this.payType;
	}

	/**
	 * Sets a new value to the termReason property.
	 * 
	 * @param value
	 *        New value for termReason property.
	 * @see #getTermReason
	 */
	public void setTermReason(String value)
	{
		this.termReason = value;
	}

	/**
	 * Returns the current value of the termReason property.
	 * #renderdoc(pcolumnName: TERM_REASON 
	 *            columnType: CHAR 
	 *            precision: 2 scale: 0 
	 *            isPrimaryKey: true 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: termReason 
	 *            modelColumnType: String 
	 *            modelColumnSize: 2
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the termReason property.
	 * @see #setTermReason
	 */
	public String getTermReason()
	{
		return this.termReason;
	}

	/**
	 * Sets a new value to the durOfService property.
	 * 
	 * @param value
	 *        New value for durOfService property.
	 * @see #getDurOfService
	 */
	public void setDurOfService(Integer value)
	{
		this.durOfService = value;
	}

	/**
	 * Returns the current value of the durOfService property.
	 * #renderdoc(pcolumnName: DUR_OF_SERVICE 
	 *            columnType: INTEGER 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: true 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: durOfService 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the durOfService property.
	 * @see #setDurOfService
	 */
	public Integer getDurOfService()
	{
		return this.durOfService;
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
	 *            isPrimaryKey: true 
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
	 *            isPrimaryKey: true 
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
	 * Sets a new value to the vestDurType property.
	 * 
	 * @param value
	 *        New value for vestDurType property.
	 * @see #getVestDurType
	 */
	public void setVestDurType(String value)
	{
		this.vestDurType = value;
	}

	/**
	 * Returns the current value of the vestDurType property.
	 * #renderdoc(pcolumnName: VEST_DUR_TYPE 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: vestDurType 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the vestDurType property.
	 * @see #setVestDurType
	 */
	public String getVestDurType()
	{
		return this.vestDurType;
	}

	/**
	 * Sets a new value to the vestDur property.
	 * 
	 * @param value
	 *        New value for vestDur property.
	 * @see #getVestDur
	 */
	public void setVestDur(Integer value)
	{
		this.vestDur = value;
	}

	/**
	 * Returns the current value of the vestDur property.
	 * #renderdoc(pcolumnName: VEST_DUR 
	 *            columnType: INTEGER 
	 *            precision: 3 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: vestDur 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the vestDur property.
	 * @see #setVestDur
	 */
	public Integer getVestDur()
	{
		return this.vestDur;
	}

	/**
	 * Sets a new value to the vestPct property.
	 * 
	 * @param value
	 *        New value for vestPct property.
	 * @see #getVestPct
	 */
	public void setVestPct(Double value)
	{
		this.vestPct = value;
	}

	/**
	 * Returns the current value of the vestPct property.
	 * #renderdoc(pcolumnName: VEST_PCT 
	 *            columnType: DECIMAL 
	 *            precision: 11 
	 *            scale: 3 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: vestPct 
	 *            modelColumnType: Double 
	 *            modelColumnSize: 13
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the vestPct property.
	 * @see #setVestPct
	 */
	public Double getVestPct()
	{
		return this.vestPct;
	}

	/**
	 * Sets a new value to the reverDateRule property.
	 * 
	 * @param value
	 *        New value for reverDateRule property.
	 * @see #getReverDateRule
	 */
	public void setReverDateRule(String value)
	{
		this.reverDateRule = value;
	}

	/**
	 * Returns the current value of the reverDateRule property.
	 * #renderdoc(pcolumnName: REVER_DATE_RULE 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: reverDateRule 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the reverDateRule property.
	 * @see #setReverDateRule
	 */
	public String getReverDateRule()
	{
		return this.reverDateRule;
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
		buf.append("\nstatutoryCompany: ");
		buf.append(statutoryCompany);
		buf.append("\nvariationCode1: ");
		buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
		buf.append(variationCode2);
		buf.append("\nlob: ");
		buf.append(lob);
		buf.append("\nplanCode: ");
		buf.append(planCode);
		buf.append("\ncontractType: ");
		buf.append(contractType);
		buf.append("\nlevel: ");
		buf.append(level);
		buf.append("\nrole: ");
		buf.append(role);
		buf.append("\npayType: ");
		buf.append(payType);
		buf.append("\ntermReason: ");
		buf.append(termReason);
		buf.append("\ndurOfService: ");
		buf.append(durOfService);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\nuserArea: ");
		buf.append(userArea);
		buf.append("\nvestDurType: ");
		buf.append(vestDurType);
		buf.append("\nvestDur: ");
		buf.append(vestDur);
		buf.append("\nvestPct: ");
		buf.append(vestPct);
		buf.append("\nreverDateRule: ");
		buf.append(reverDateRule);
		return buf.toString();
	}
}
