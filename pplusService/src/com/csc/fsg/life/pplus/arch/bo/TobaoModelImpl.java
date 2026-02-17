package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

/**
 * Data transfer class that represents data in the TOBAO table.
 */
public class TobaoModelImpl
	extends BusinessRuleModelImpl
	implements TobaoModel
{
 	private static final long serialVersionUID = 6788279341032136783L;

 	private String companyCode;
	private String variationCode1;
	private String variationCode2;
	private String basePlanCode;
	private Date effectiveDate;
	private String userArea;
	private String bandingDef;
	private String bandingMethod;
	private String commRateDurDef;
	private String coverageInd;
	private String premiumInd;
	private Integer minPremEndDur;
	private Integer coiBegDur;
	private Integer coiEndDur;
	private String tableSubset;
	private String chrbkInd;
	private Integer chrbkMaxDur;
	private String chrbkBasis;
	private String chrbkCntrl;
	private String chrbkDurDef;
	private String ageDef;
	private String highWaterInd;

	/**
	 * Creates a new TobaoModelImpl object.
	 */
	public TobaoModelImpl()
	{
		super();
	}

	/**
	 * Creates a new TobaoModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public TobaoModelImpl(TobaoModel model)
	{
		super();
		
		companyCode = model.getCompanyCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		basePlanCode = model.getBasePlanCode();
		effectiveDate = model.getEffectiveDate();
		userArea = model.getUserArea();
		bandingDef = model.getBandingDef();
		bandingMethod = model.getBandingMethod();
		commRateDurDef = model.getCommRateDurDef();
		coverageInd = model.getCoverageInd();
		premiumInd = model.getPremiumInd();
		minPremEndDur = model.getMinPremEndDur();
		coiBegDur = model.getCoiBegDur();
		coiEndDur = model.getCoiEndDur();
		tableSubset = model.getTableSubset();
		chrbkInd = model.getChrbkInd();
		chrbkMaxDur = model.getChrbkMaxDur();
		chrbkBasis = model.getChrbkBasis();
		chrbkCntrl = model.getChrbkCntrl();
		chrbkDurDef = model.getChrbkDurDef();
		ageDef = model.getAgeDef();
		highWaterInd = model.getHighWaterInd();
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
	 * Sets a new value to the basePlanCode property.
	 * 
	 * @param value
	 *        New value for basePlanCode property.
	 * @see #getBasePlanCode
	 */
	public void setBasePlanCode(String value)
	{
		this.basePlanCode = value;
	}

	/**
	 * Returns the current value of the basePlanCode property.
	 * #renderdoc(pcolumnName: BASE_PLAN_CODE 
	 *            columnType: CHAR 
	 *            precision: 6
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: basePlanCode 
	 *            modelColumnType: String 
	 *            modelColumnSize: 6
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the basePlanCode property.
	 * @see #setBasePlanCode
	 */
	public String getBasePlanCode()
	{
		return this.basePlanCode;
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
	 * Sets a new value to the bandingDef property.
	 * 
	 * @param value
	 *        New value for bandingDef property.
	 * @see #getBandingDef
	 */
	public void setBandingDef(String value)
	{
		this.bandingDef = value;
	}

	/**
	 * Returns the current value of the bandingDef property.
	 * #renderdoc(pcolumnName: BANDING_DEF 
	 *            columnType: CHAR 
	 *            precision: 1 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: bandingDef 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the bandingDef property.
	 * @see #setBandingDef
	 */
	public String getBandingDef()
	{
		return this.bandingDef;
	}

	/**
	 * Sets a new value to the bandingMethod property.
	 * 
	 * @param value
	 *        New value for bandingMethod property.
	 * @see #getBandingMethod
	 */
	public void setBandingMethod(String value)
	{
		this.bandingMethod = value;
	}

	/**
	 * Returns the current value of the bandingMethod property.
	 * #renderdoc(pcolumnName: BANDING_METHOD 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: bandingMethod 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the bandingMethod property.
	 * @see #setBandingMethod
	 */
	public String getBandingMethod()
	{
		return this.bandingMethod;
	}

	/**
	 * Sets a new value to the commRateDurDef property.
	 * 
	 * @param value
	 *        New value for commRateDurDef property.
	 * @see #getCommRateDurDef
	 */
	public void setCommRateDurDef(String value)
	{
		this.commRateDurDef = value;
	}

	/**
	 * Returns the current value of the commRateDurDef property.
	 * #renderdoc(pcolumnName: COMM_RATE_DUR_DEF 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRateDurDef 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRateDurDef property.
	 * @see #setCommRateDurDef
	 */
	public String getCommRateDurDef()
	{
		return this.commRateDurDef;
	}

	/**
	 * Sets a new value to the coverageInd property.
	 * 
	 * @param value
	 *        New value for coverageInd property.
	 * @see #getCoverageInd
	 */
	public void setCoverageInd(String value)
	{
		this.coverageInd = value;
	}

	/**
	 * Returns the current value of the coverageInd property.
	 * #renderdoc(pcolumnName: COVERAGE_IND 
	 *            columnType: CHAR 
	 *            precision: 1 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: coverageInd 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the coverageInd property.
	 * @see #setCoverageInd
	 */
	public String getCoverageInd()
	{
		return this.coverageInd;
	}

	/**
	 * Sets a new value to the premiumInd property.
	 * 
	 * @param value
	 *        New value for premiumInd property.
	 * @see #getPremiumInd
	 */
	public void setPremiumInd(String value)
	{
		this.premiumInd = value;
	}

	/**
	 * Returns the current value of the premiumInd property.
	 * #renderdoc(pcolumnName: PREMIUM_IND 
	 *            columnType: CHAR 
	 *            precision: 1 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: premiumInd 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the premiumInd property.
	 * @see #setPremiumInd
	 */
	public String getPremiumInd()
	{
		return this.premiumInd;
	}

	/**
	 * Sets a new value to the minPremEndDur property.
	 * 
	 * @param value
	 *        New value for minPremEndDur property.
	 * @see #getMinPremEndDur
	 */
	public void setMinPremEndDur(Integer value)
	{
		this.minPremEndDur = value;
	}

	/**
	 * Returns the current value of the minPremEndDur property.
	 * #renderdoc(pcolumnName: MIN_PREM_END_DUR 
	 *            columnType: INTEGER 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: minPremEndDur 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the minPremEndDur property.
	 * @see #setMinPremEndDur
	 */
	public Integer getMinPremEndDur()
	{
		return this.minPremEndDur;
	}

	/**
	 * Sets a new value to the coiBegDur property.
	 * 
	 * @param value
	 *        New value for coiBegDur property.
	 * @see #getCoiBegDur
	 */
	public void setCoiBegDur(Integer value)
	{
		this.coiBegDur = value;
	}

	/**
	 * Returns the current value of the coiBegDur property.
	 * #renderdoc(pcolumnName: COI_BEG_DUR 
	 *            columnType: INTEGER 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: coiBegDur 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the coiBegDur property.
	 * @see #setCoiBegDur
	 */
	public Integer getCoiBegDur()
	{
		return this.coiBegDur;
	}

	/**
	 * Sets a new value to the coiEndDur property.
	 * 
	 * @param value
	 *        New value for coiEndDur property.
	 * @see #getCoiEndDur
	 */
	public void setCoiEndDur(Integer value)
	{
		this.coiEndDur = value;
	}

	/**
	 * Returns the current value of the coiEndDur property.
	 * #renderdoc(pcolumnName: COI_END_DUR 
	 *            columnType: INTEGER 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: coiEndDur 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the coiEndDur property.
	 * @see #setCoiEndDur
	 */
	public Integer getCoiEndDur()
	{
		return this.coiEndDur;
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
	 * Sets a new value to the chrbkInd property.
	 * 
	 * @param value
	 *        New value for chrbkInd property.
	 * @see #getChrbkInd
	 */
	public void setChrbkInd(String value)
	{
		this.chrbkInd = value;
	}

	/**
	 * Returns the current value of the chrbkInd property.
	 * #renderdoc(pcolumnName: CHRBK_IND 
	 *            columnType: CHAR 
	 *            precision: 1 
	 *            scale: 0
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: chrbkInd 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the chrbkInd property.
	 * @see #setChrbkInd
	 */
	public String getChrbkInd()
	{
		return this.chrbkInd;
	}

	/**
	 * Sets a new value to the chrbkMaxDur property.
	 * 
	 * @param value
	 *        New value for chrbkMaxDur property.
	 * @see #getChrbkMaxDur
	 */
	public void setChrbkMaxDur(Integer value)
	{
		this.chrbkMaxDur = value;
	}

	/**
	 * Returns the current value of the chrbkMaxDur property.
	 * #renderdoc(pcolumnName: CHRBK_MAX_DUR 
	 *            columnType: INTEGER 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: chrbkMaxDur 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the chrbkMaxDur property.
	 * @see #setChrbkMaxDur
	 */
	public Integer getChrbkMaxDur()
	{
		return this.chrbkMaxDur;
	}

	/**
	 * Sets a new value to the chrbkBasis property.
	 * 
	 * @param value
	 *        New value for chrbkBasis property.
	 * @see #getChrbkBasis
	 */
	public void setChrbkBasis(String value)
	{
		this.chrbkBasis = value;
	}

	/**
	 * Returns the current value of the chrbkBasis property.
	 * #renderdoc(pcolumnName: CHRBK_BASIS 
	 *            columnType: CHAR 
	 *            precision: 4 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: chrbkBasis 
	 *            modelColumnType: String 
	 *            modelColumnSize: 4
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the chrbkBasis property.
	 * @see #setChrbkBasis
	 */
	public String getChrbkBasis()
	{
		return this.chrbkBasis;
	}

	/**
	 * Sets a new value to the chrbkCntrl property.
	 * 
	 * @param value
	 *        New value for chrbkCntrl property.
	 * @see #getChrbkCntrl
	 */
	public void setChrbkCntrl(String value)
	{
		this.chrbkCntrl = value;
	}

	/**
	 * Returns the current value of the chrbkCntrl property.
	 * #renderdoc(pcolumnName: CHRBK_CNTRL 
	 *            columnType: CHAR 
	 *            precision: 1 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: chrbkCntrl 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the chrbkCntrl property.
	 * @see #setChrbkCntrl
	 */
	public String getChrbkCntrl()
	{
		return this.chrbkCntrl;
	}

	/**
	 * Sets a new value to the chrbkDurDef property.
	 * 
	 * @param value
	 *        New value for chrbkDurDef property.
	 * @see #getChrbkDurDef
	 */
	public void setChrbkDurDef(String value)
	{
		this.chrbkDurDef = value;
	}

	/**
	 * Returns the current value of the chrbkDurDef property.
	 * #renderdoc(pcolumnName: CHRBK_DUR_DEF 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: chrbkDurDef 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the chrbkDurDef property.
	 * @see #setChrbkDurDef
	 */
	public String getChrbkDurDef()
	{
		return this.chrbkDurDef;
	}

	/**
	 * Sets a new value to the ageDef property.
	 * 
	 * @param value
	 *        New value for ageDef property.
	 * @see #getAgeDef
	 */
	public void setAgeDef(String value)
	{
		this.ageDef = value;
	}

	/**
	 * Returns the current value of the ageDef property. 
	 * #renderdoc(pcolumnName: AGE_DEF 
	 *            columnType: CHAR 
	 *            precision: 1 
	 *            scale: 0 
	 *            isPrimaryKey: false
	 *            isNullable: false 
	 *            isAutoIncremented: false 
	 *            modelColumnName: ageDef
	 *            modelColumnType: String 
	 *            modelColumnSize: 1 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the ageDef property.
	 * @see #setAgeDef
	 */
	public String getAgeDef()
	{
		return this.ageDef;
	}

	/**
	 * Sets a new value to the highWaterInd property.
	 * 
	 * @param value
	 *        New value for highWaterInd property.
	 * @see #getHighWaterInd
	 */
	public void setHighWaterInd(String value)
	{
		this.highWaterInd = value;
	}

	/**
	 * Returns the current value of the highWaterInd property.
	 * #renderdoc(pcolumnName: HIGH_WATER_IND 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: highWaterInd 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the highWaterInd property.
	 * @see #setHighWaterInd
	 */
	public String getHighWaterInd()
	{
		return this.highWaterInd;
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
		buf.append("\nbasePlanCode: ");
		buf.append(basePlanCode);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\nuserArea: ");
		buf.append(userArea);
		buf.append("\nbandingDef: ");
		buf.append(bandingDef);
		buf.append("\nbandingMethod: ");
		buf.append(bandingMethod);
		buf.append("\ncommRateDurDef: ");
		buf.append(commRateDurDef);
		buf.append("\ncoverageInd: ");
		buf.append(coverageInd);
		buf.append("\npremiumInd: ");
		buf.append(premiumInd);
		buf.append("\nminPremEndDur: ");
		buf.append(minPremEndDur);
		buf.append("\ncoiBegDur: ");
		buf.append(coiBegDur);
		buf.append("\ncoiEndDur: ");
		buf.append(coiEndDur);
		buf.append("\ntableSubset: ");
		buf.append(tableSubset);
		buf.append("\nchrbkInd: ");
		buf.append(chrbkInd);
		buf.append("\nchrbkMaxDur: ");
		buf.append(chrbkMaxDur);
		buf.append("\nchrbkBasis: ");
		buf.append(chrbkBasis);
		buf.append("\nchrbkCntrl: ");
		buf.append(chrbkCntrl);
		buf.append("\nchrbkDurDef: ");
		buf.append(chrbkDurDef);
		buf.append("\nageDef: ");
		buf.append(ageDef);
		buf.append("\nhighWaterInd: ");
		buf.append(highWaterInd);
		return buf.toString();
	}
}
