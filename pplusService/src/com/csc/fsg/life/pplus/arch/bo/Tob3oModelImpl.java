package com.csc.fsg.life.pplus.arch.bo;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Data transfer class that represents data in the TOB3O table.
 */
public class Tob3oModelImpl
	extends BusinessRuleModelImpl
	implements Tob3oModel
{
	private static final long serialVersionUID = 5637456837689910435L;
	
	private List<String> tableSubsetList = new ArrayList<String>();
	
	private String companyCode;
	private String tableSubset;
	private String statCompCode;
	private Integer numberOfLives;
	private Date effectiveDate;
	private Integer issueAge;
	private Integer duration;
	private String businessType;
	private String insuredSex;
	private String trxType;
	private String premiumClassCode;
	private String specialClassCode;
	private String fundNumber;
	private String commRteVarCdes;
	private Double ccpaAmount;
	private String userArea;
	private String legendCode;
	private String entryDef;
	private Long commRateAmount;
	private String commRateCode;
	private String commRteVarCdeA;
	private String commRteVarCdeB;
	private String commRteVarCdeC;

	/**
	 * Creates a new Tob3oModelImpl object.
	 */
	public Tob3oModelImpl()
	{
		super();
	}

	/**
	 * Creates a new Tob3oModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public Tob3oModelImpl(Tob3oModel model)
	{
		super();
		
		tableSubsetList.clear();
		tableSubsetList.addAll(model.getTableSubsetList());
		
		companyCode = model.getCompanyCode();
		tableSubset = model.getTableSubset();
		statCompCode = model.getStatCompCode();
		numberOfLives = model.getNumberOfLives();
		effectiveDate = model.getEffectiveDate();
		issueAge = model.getIssueAge();
		duration = model.getDuration();
		businessType = model.getBusinessType();
		insuredSex = model.getInsuredSex();
		trxType = model.getTrxType();
		premiumClassCode = model.getPremiumClassCode();
		specialClassCode = model.getSpecialClassCode();
		fundNumber = model.getFundNumber();
		commRteVarCdes = model.getCommRteVarCdes();
		ccpaAmount = model.getCcpaAmount();
		userArea = model.getUserArea();
		legendCode = model.getLegendCode();
		entryDef = model.getEntryDef();
		commRateAmount = model.getCommRateAmount();
		commRateCode = model.getCommRateCode();
		commRteVarCdeA = model.getCommRteVarCdeA();
		commRteVarCdeB = model.getCommRteVarCdeB();
		commRteVarCdeC = model.getCommRteVarCdeC();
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
		buf.append(tableSubset);
		buf.append('\t');
		buf.append(statCompCode);
		buf.append('\t');
		buf.append(numberOfLives);
		buf.append('\t');
		buf.append(issueAge);
		buf.append('\t');
		buf.append(duration);
		buf.append('\t');
		buf.append(businessType);
		buf.append('\t');
		buf.append(insuredSex);
		buf.append('\t');
		buf.append(trxType);
		buf.append('\t');
		buf.append(premiumClassCode);
		buf.append('\t');
		buf.append(specialClassCode);
		buf.append('\t');
		buf.append(fundNumber);
		buf.append('\t');
		buf.append(commRteVarCdes);
		buf.append('\t');
		buf.append(ccpaAmount);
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
	 * Sets a new value to the tableSubset property.
	 * 
	 * @param value
	 *        New value for tableSubset property.
	 * @see #getTableSubset
	 */
	public void setTableSubset(String value)
	{
		this.tableSubset = value;
	}

	/**
	 * Returns the current value of the tableSubset property.
	 * #renderdoc(pcolumnName: TABLE_SUBSET 
	 *            columnType: CHAR 
	 *            precision: 3 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: tableSubset 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the tableSubset property.
	 * @see #setTableSubset
	 */
	public String getTableSubset()
	{
		return this.tableSubset;
	}

	/**
	 * @return Current value of property <em>tableSubsetList</em>.
	 */
	public List<String> getTableSubsetList()
	{
		return tableSubsetList;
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
	 * Sets a new value to the numberOfLives property.
	 * 
	 * @param value
	 *        New value for numberOfLives property.
	 * @see #getNumberOfLives
	 */
	public void setNumberOfLives(Integer value)
	{
		this.numberOfLives = value;
	}

	/**
	 * Returns the current value of the numberOfLives property.
	 * #renderdoc(pcolumnName: NUMBER_OF_LIVES 
	 *            columnType: INTEGER 
	 *            precision: 7
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: numberOfLives 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 9 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the numberOfLives property.
	 * @see #setNumberOfLives
	 */
	public Integer getNumberOfLives()
	{
		return this.numberOfLives;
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
	 * Sets a new value to the businessType property.
	 * 
	 * @param value
	 *        New value for businessType property.
	 * @see #getBusinessType
	 */
	public void setBusinessType(String value)
	{
		this.businessType = value;
	}

	/**
	 * Returns the current value of the businessType property.
	 * #renderdoc(pcolumnName: BUSINESS_TYPE 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: businessType 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the businessType property.
	 * @see #setBusinessType
	 */
	public String getBusinessType()
	{
		return this.businessType;
	}

	/**
	 * Sets a new value to the insuredSex property.
	 * 
	 * @param value
	 *        New value for insuredSex property.
	 * @see #getInsuredSex
	 */
	public void setInsuredSex(String value)
	{
		this.insuredSex = value;
	}

	/**
	 * Returns the current value of the insuredSex property.
	 * #renderdoc(pcolumnName: INSURED_SEX 
	 *            columnType: CHAR 
	 *            precision: 1 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: insuredSex 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the insuredSex property.
	 * @see #setInsuredSex
	 */
	public String getInsuredSex()
	{
		return this.insuredSex;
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
	 * Sets a new value to the premiumClassCode property.
	 * 
	 * @param value
	 *        New value for premiumClassCode property.
	 * @see #getPremiumClassCode
	 */
	public void setPremiumClassCode(String value)
	{
		this.premiumClassCode = value;
	}

	/**
	 * Returns the current value of the premiumClassCode property.
	 * #renderdoc(pcolumnName: PREMIUM_CLASS_CODE 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: premiumClassCode 
	 *            modelColumnType: String
	 *            modelColumnSize: 1 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the premiumClassCode property.
	 * @see #setPremiumClassCode
	 */
	public String getPremiumClassCode()
	{
		return this.premiumClassCode;
	}

	/**
	 * Sets a new value to the specialClassCode property.
	 * 
	 * @param value
	 *        New value for specialClassCode property.
	 * @see #getSpecialClassCode
	 */
	public void setSpecialClassCode(String value)
	{
		this.specialClassCode = value;
	}

	/**
	 * Returns the current value of the specialClassCode property.
	 * #renderdoc(pcolumnName: SPECIAL_CLASS_CODE 
	 *            columnType: CHAR 
	 *            precision: 2
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: specialClassCode 
	 *            modelColumnType: String
	 *            modelColumnSize: 2 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the specialClassCode property.
	 * @see #setSpecialClassCode
	 */
	public String getSpecialClassCode()
	{
		return this.specialClassCode;
	}

	/**
	 * Sets a new value to the fundNumber property.
	 * 
	 * @param value
	 *        New value for fundNumber property.
	 * @see #getFundNumber
	 */
	public void setFundNumber(String value)
	{
		this.fundNumber = value;
	}

	/**
	 * Returns the current value of the fundNumber property.
	 * #renderdoc(pcolumnName: FUND_NUMBER 
	 *            columnType: CHAR 
	 *            precision: 3 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: fundNumber 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the fundNumber property.
	 * @see #setFundNumber
	 */
	public String getFundNumber()
	{
		return this.fundNumber;
	}

	/**
	 * Sets a new value to the commRteVarCdes property.
	 * 
	 * @param value
	 *        New value for commRteVarCdes property.
	 * @see #getCommRteVarCdes
	 */
	public void setCommRteVarCdes(String value)
	{
		this.commRteVarCdes = value;
	}

	/**
	 * Returns the current value of the commRteVarCdes property.
	 * #renderdoc(pcolumnName: COMM_RTE_VAR_CDES 
	 *            columnType: CHAR 
	 *            precision: 7
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRteVarCdes 
	 *            modelColumnType: String 
	 *            modelColumnSize: 7 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRteVarCdes property.
	 * @see #setCommRteVarCdes
	 */
	public String getCommRteVarCdes()
	{
		return this.commRteVarCdes;
	}

	/**
	 * Sets a new value to the ccpaAmount property.
	 * 
	 * @param value
	 *        New value for ccpaAmount property.
	 * @see #getCcpaAmount
	 */
	public void setCcpaAmount(Double value)
	{
		this.ccpaAmount = value;
	}

	/**
	 * Returns the current value of the ccpaAmount property.
	 * #renderdoc(pcolumnName: CCPA_AMOUNT 
	 *            columnType: DECIMAL 
	 *            precision: 11
	 *            scale: 2 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: ccpaAmount 
	 *            modelColumnType: Double 
	 *            modelColumnSize: 13
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the ccpaAmount property.
	 * @see #setCcpaAmount
	 */
	public Double getCcpaAmount()
	{
		return this.ccpaAmount;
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
	 * Sets a new value to the legendCode property.
	 * 
	 * @param value
	 *        New value for legendCode property.
	 * @see #getLegendCode
	 */
	public void setLegendCode(String value)
	{
		this.legendCode = value;
	}

	/**
	 * Returns the current value of the legendCode property.
	 * #renderdoc(pcolumnName: LEGEND_CODE 
	 *            columnType: CHAR 
	 *            precision: 2 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: legendCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 2
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the legendCode property.
	 * @see #setLegendCode
	 */
	public String getLegendCode()
	{
		return this.legendCode;
	}

	/**
	 * Sets a new value to the entryDef property.
	 * 
	 * @param value
	 *        New value for entryDef property.
	 * @see #getEntryDef
	 */
	public void setEntryDef(String value)
	{
		this.entryDef = value;
	}

	/**
	 * Returns the current value of the entryDef property.
	 * #renderdoc(pcolumnName: ENTRY_DEF 
	 *            columnType: CHAR 
	 *            precision: 1 
	 *            scale: 0
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: entryDef 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the entryDef property.
	 * @see #setEntryDef
	 */
	public String getEntryDef()
	{
		return this.entryDef;
	}

	/**
	 * Sets a new value to the commRateAmount property.
	 * 
	 * @param value
	 *        New value for commRateAmount property.
	 * @see #getCommRateAmount
	 */
	public void setCommRateAmount(Long value)
	{
		this.commRateAmount = value;
	}

	/**
	 * Returns the current value of the commRateAmount property.
	 * #renderdoc(pcolumnName: COMM_RATE_AMOUNT 
	 *            columnType: LONG 
	 *            precision: 11
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRateAmount 
	 *            modelColumnType: Long 
	 *            modelColumnSize: 13
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRateAmount property.
	 * @see #setCommRateAmount
	 */
	public Long getCommRateAmount()
	{
		return this.commRateAmount;
	}

	/**
	 * Sets a new value to the commRateCode property.
	 * 
	 * @param value
	 *        New value for commRateCode property.
	 * @see #getCommRateCode
	 */
	public void setCommRateCode(String value)
	{
		this.commRateCode = value;
	}

	/**
	 * Returns the current value of the commRateCode property.
	 * #renderdoc(pcolumnName: COMM_RATE_CODE 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRateCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRateCode property.
	 * @see #setCommRateCode
	 */
	public String getCommRateCode()
	{
		return this.commRateCode;
	}

	/**
	 * Sets a new value to the commRteVarCdeA property.
	 * 
	 * @param value
	 *        New value for commRteVarCdeA property.
	 * @see #getCommRteVarCdeA
	 */
	public void setCommRteVarCdeA(String value)
	{
		this.commRteVarCdeA = value;
	}

	/**
	 * Returns the current value of the commRteVarCdeA property.
	 * #renderdoc(pcolumnName: COMM_RTE_VAR_CDE_A 
	 *            columnType: CHAR 
	 *            precision: 2
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRteVarCdeA 
	 *            modelColumnType: String 
	 *            modelColumnSize: 2 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRteVarCdeA property.
	 * @see #setCommRteVarCdeA
	 */
	public String getCommRteVarCdeA()
	{
		return this.commRteVarCdeA;
	}

	/**
	 * Sets a new value to the commRteVarCdeB property.
	 * 
	 * @param value
	 *        New value for commRteVarCdeB property.
	 * @see #getCommRteVarCdeB
	 */
	public void setCommRteVarCdeB(String value)
	{
		this.commRteVarCdeB = value;
	}

	/**
	 * Returns the current value of the commRteVarCdeB property.
	 * #renderdoc(pcolumnName: COMM_RTE_VAR_CDE_B 
	 *            columnType: CHAR 
	 *            precision: 2
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRteVarCdeB 
	 *            modelColumnType: String 
	 *            modelColumnSize: 2 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRteVarCdeB property.
	 * @see #setCommRteVarCdeB
	 */
	public String getCommRteVarCdeB()
	{
		return this.commRteVarCdeB;
	}

	/**
	 * Sets a new value to the commRteVarCdeC property.
	 * 
	 * @param value
	 *        New value for commRteVarCdeC property.
	 * @see #getCommRteVarCdeC
	 */
	public void setCommRteVarCdeC(String value)
	{
		this.commRteVarCdeC = value;
	}

	/**
	 * Returns the current value of the commRteVarCdeC property.
	 * #renderdoc(pcolumnName: COMM_RTE_VAR_CDE_C 
	 *            columnType: CHAR 
	 *            precision: 2
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRteVarCdeC 
	 *            modelColumnType: String 
	 *            modelColumnSize: 2 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRteVarCdeC property.
	 * @see #setCommRteVarCdeC
	 */
	public String getCommRteVarCdeC()
	{
		return this.commRteVarCdeC;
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
		buf.append("\ntableSubset: ");
		buf.append(tableSubset);
		buf.append("\nstatCompCode: ");
		buf.append(statCompCode);
		buf.append("\nnumberOfLives: ");
		buf.append(numberOfLives);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\nissueAge: ");
		buf.append(issueAge);
		buf.append("\nduration: ");
		buf.append(duration);
		buf.append("\nbusinessType: ");
		buf.append(businessType);
		buf.append("\ninsuredSex: ");
		buf.append(insuredSex);
		buf.append("\ntrxType: ");
		buf.append(trxType);
		buf.append("\npremiumClassCode: ");
		buf.append(premiumClassCode);
		buf.append("\nspecialClassCode: ");
		buf.append(specialClassCode);
		buf.append("\nfundNumber: ");
		buf.append(fundNumber);
		buf.append("\ncommRteVarCdes: ");
		buf.append(commRteVarCdes);
		buf.append("\nccpaAmount: ");
		buf.append(ccpaAmount);
		buf.append("\nuserArea: ");
		buf.append(userArea);
		buf.append("\nlegendCode: ");
		buf.append(legendCode);
		buf.append("\nentryDef: ");
		buf.append(entryDef);
		buf.append("\ncommRateAmount: ");
		buf.append(commRateAmount);
		buf.append("\ncommRateCode: ");
		buf.append(commRateCode);
		buf.append("\ncommRteVarCdeA: ");
		buf.append(commRteVarCdeA);
		buf.append("\ncommRteVarCdeB: ");
		buf.append(commRteVarCdeB);
		buf.append("\ncommRteVarCdeC: ");
		buf.append(commRteVarCdeC);
		return buf.toString();
	}
}
