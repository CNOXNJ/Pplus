package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

/**
 * Data transfer class that represents data in the TOB2O table.
 */
public class Tob2oModelImpl
	extends BusinessRuleModelImpl
	implements Tob2oModel
{
	private static final long serialVersionUID = 948045274563821098L;

	private String companyCode;
	private String variationCode1;
	private String variationCode2;
	private String baseCovPlanCd;
	private String contractType;
	private Integer levelIndicator;
	private String commOption;
	private String agentRoleCode;
	private String issueState;
	private Date effectiveDate;
	private String userArea;
	private String commRateTbl1;
	private String commRateTbl2;
	private String commRateTbl3;
	private String commCalcRule;
	private String referralFee;
	private Integer commMaxDuration;
	private String expAllowRule;
	private Integer expAllowDur;
	private String expAllowTbl;
	private Integer serFeeMaxDur;
	
	/**
	 * Creates a new Tob2oModelImpl object.
	 */
	public Tob2oModelImpl()
	{
		super();
	}

	/**
	 * Creates a new Tob2oModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public Tob2oModelImpl(Tob2oModel model)
	{
		super();
		
		companyCode = model.getCompanyCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		baseCovPlanCd = model.getBaseCovPlanCd();
		contractType = model.getContractType();
		levelIndicator = model.getLevelIndicator();
		commOption = model.getCommOption();
		agentRoleCode = model.getAgentRoleCode();
		issueState = model.getIssueState();
		effectiveDate = model.getEffectiveDate();
		userArea = model.getUserArea();
		commRateTbl1 = model.getCommRateTbl1();
		commRateTbl2 = model.getCommRateTbl2();
		commRateTbl3 = model.getCommRateTbl3();
		commCalcRule = model.getCommCalcRule();
		referralFee = model.getReferralFee();
		commMaxDuration = model.getCommMaxDuration();
		expAllowRule = model.getExpAllowRule();
		expAllowDur = model.getExpAllowDur();
		expAllowTbl = model.getExpAllowTbl();
		serFeeMaxDur = model.getSerFeeMaxDur();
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
	 * Sets a new value to the issueState property.
	 * 
	 * @param value
	 *        New value for issueState property.
	 * @see #getIssueState
	 */
	public void setIssueState(String value)
	{
		this.issueState = value;
	}

	/**
	 * Returns the current value of the issueState property.
	 * #renderdoc(pcolumnName: ISSUE_STATE 
	 *            columnType: CHAR 
	 *            precision: 3 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: issueState 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the issueState property.
	 * @see #setIssueState
	 */
	public String getIssueState()
	{
		return this.issueState;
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
	 * Sets a new value to the commRateTbl1 property.
	 * 
	 * @param value
	 *        New value for commRateTbl1 property.
	 * @see #getCommRateTbl1
	 */
	public void setCommRateTbl1(String value)
	{
		this.commRateTbl1 = value;
	}

	/**
	 * Returns the current value of the commRateTbl1 property.
	 * #renderdoc(pcolumnName: COMM_RATE_TBL1 
	 *            columnType: CHAR 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRateTbl1 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRateTbl1 property.
	 * @see #setCommRateTbl1
	 */
	public String getCommRateTbl1()
	{
		return this.commRateTbl1;
	}

	/**
	 * Sets a new value to the commRateTbl2 property.
	 * 
	 * @param value
	 *        New value for commRateTbl2 property.
	 * @see #getCommRateTbl2
	 */
	public void setCommRateTbl2(String value)
	{
		this.commRateTbl2 = value;
	}

	/**
	 * Returns the current value of the commRateTbl2 property.
	 * #renderdoc(pcolumnName: COMM_RATE_TBL2 
	 *            columnType: CHAR 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRateTbl2 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRateTbl2 property.
	 * @see #setCommRateTbl2
	 */
	public String getCommRateTbl2()
	{
		return this.commRateTbl2;
	}

	/**
	 * Sets a new value to the commRateTbl3 property.
	 * 
	 * @param value
	 *        New value for commRateTbl3 property.
	 * @see #getCommRateTbl3
	 */
	public void setCommRateTbl3(String value)
	{
		this.commRateTbl3 = value;
	}

	/**
	 * Returns the current value of the commRateTbl3 property.
	 * #renderdoc(pcolumnName: COMM_RATE_TBL3 
	 *            columnType: CHAR 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commRateTbl3 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commRateTbl3 property.
	 * @see #setCommRateTbl3
	 */
	public String getCommRateTbl3()
	{
		return this.commRateTbl3;
	}

	/**
	 * Sets a new value to the commCalcRule property.
	 * 
	 * @param value
	 *        New value for commCalcRule property.
	 * @see #getCommCalcRule
	 */
	public void setCommCalcRule(String value)
	{
		this.commCalcRule = value;
	}

	/**
	 * Returns the current value of the commCalcRule property.
	 * #renderdoc(pcolumnName: COMM_CALC_RULE 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commCalcRule 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commCalcRule property.
	 * @see #setCommCalcRule
	 */
	public String getCommCalcRule()
	{
		return this.commCalcRule;
	}

	/**
	 * Sets a new value to the referralFee property.
	 * 
	 * @param value
	 *        New value for referralFee property.
	 * @see #getReferralFee
	 */
	public void setReferralFee(String value)
	{
		this.referralFee = value;
	}

	/**
	 * Returns the current value of the referralFee property.
	 * #renderdoc(pcolumnName: REFERRAL_FEE 
	 *            columnType: CHAR 
	 *            precision: 1 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: referralFee 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the referralFee property.
	 * @see #setReferralFee
	 */
	public String getReferralFee()
	{
		return this.referralFee;
	}

	/**
	 * Sets a new value to the commMaxDuration property.
	 * 
	 * @param value
	 *        New value for commMaxDuration property.
	 * @see #getCommMaxDuration
	 */
	public void setCommMaxDuration(Integer value)
	{
		this.commMaxDuration = value;
	}

	/**
	 * Returns the current value of the commMaxDuration property.
	 * #renderdoc(pcolumnName: COMM_MAX_DURATION 
	 *            columnType: INTEGER 
	 *            precision: 3 
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: commMaxDuration 
	 *            modelColumnType: Integer
	 *            modelColumnSize: 5 
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the commMaxDuration property.
	 * @see #setCommMaxDuration
	 */
	public Integer getCommMaxDuration()
	{
		return this.commMaxDuration;
	}

	/**
	 * Sets a new value to the expAllowRule property.
	 * 
	 * @param value
	 *        New value for expAllowRule property.
	 * @see #getExpAllowRule
	 */
	public void setExpAllowRule(String value)
	{
		this.expAllowRule = value;
	}

	/**
	 * Returns the current value of the expAllowRule property.
	 * #renderdoc(pcolumnName: EXP_ALLOW_RULE 
	 *            columnType: CHAR 
	 *            precision: 1
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: expAllowRule 
	 *            modelColumnType: String 
	 *            modelColumnSize: 1
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the expAllowRule property.
	 * @see #setExpAllowRule
	 */
	public String getExpAllowRule()
	{
		return this.expAllowRule;
	}

	/**
	 * Sets a new value to the expAllowDur property.
	 * 
	 * @param value
	 *        New value for expAllowDur property.
	 * @see #getExpAllowDur
	 */
	public void setExpAllowDur(Integer value)
	{
		this.expAllowDur = value;
	}

	/**
	 * Returns the current value of the expAllowDur property.
	 * #renderdoc(pcolumnName: EXP_ALLOW_DUR 
	 *            columnType: INTEGER 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: expAllowDur 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the expAllowDur property.
	 * @see #setExpAllowDur
	 */
	public Integer getExpAllowDur()
	{
		return this.expAllowDur;
	}

	/**
	 * Sets a new value to the expAllowTbl property.
	 * 
	 * @param value
	 *        New value for expAllowTbl property.
	 * @see #getExpAllowTbl
	 */
	public void setExpAllowTbl(String value)
	{
		this.expAllowTbl = value;
	}

	/**
	 * Returns the current value of the expAllowTbl property.
	 * #renderdoc(pcolumnName: EXP_ALLOW_TBL 
	 *            columnType: CHAR 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: expAllowTbl 
	 *            modelColumnType: String 
	 *            modelColumnSize: 3
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the expAllowTbl property.
	 * @see #setExpAllowTbl
	 */
	public String getExpAllowTbl()
	{
		return this.expAllowTbl;
	}

	/**
	 * Sets a new value to the serFeeMaxDur property.
	 * 
	 * @param value
	 *        New value for serFeeMaxDur property.
	 * @see #getSerFeeMaxDur
	 */
	public void setSerFeeMaxDur(Integer value)
	{
		this.serFeeMaxDur = value;
	}

	/**
	 * Returns the current value of the serFeeMaxDur property.
	 * #renderdoc(pcolumnName: SER_FEE_MAX_DUR 
	 *            columnType: INTEGER 
	 *            precision: 3
	 *            scale: 0 
	 *            isPrimaryKey: false 
	 *            isNullable: false 
	 *            isAutoIncremented: false
	 *            modelColumnName: serFeeMaxDur 
	 *            modelColumnType: Integer 
	 *            modelColumnSize: 5
	 *            sortIndex: -1 
	 *            inputOutputType: 0)
	 * 
	 * @return The value of the serFeeMaxDur property.
	 * @see #setSerFeeMaxDur
	 */
	public Integer getSerFeeMaxDur()
	{
		return this.serFeeMaxDur;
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
		buf.append("\ncommOption: ");
		buf.append(commOption);
		buf.append("\nagentRoleCode: ");
		buf.append(agentRoleCode);
		buf.append("\nissueState: ");
		buf.append(issueState);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\nuserArea: ");
		buf.append(userArea);
		buf.append("\ncommRateTbl1: ");
		buf.append(commRateTbl1);
		buf.append("\ncommRateTbl2: ");
		buf.append(commRateTbl2);
		buf.append("\ncommRateTbl3: ");
		buf.append(commRateTbl3);
		buf.append("\ncommCalcRule: ");
		buf.append(commCalcRule);
		buf.append("\nreferralFee: ");
		buf.append(referralFee);
		buf.append("\ncommMaxDuration: ");
		buf.append(commMaxDuration);
		buf.append("\nexpAllowRule: ");
		buf.append(expAllowRule);
		buf.append("\nexpAllowDur: ");
		buf.append(expAllowDur);
		buf.append("\nexpAllowTbl: ");
		buf.append(expAllowTbl);
		buf.append("\nserFeeMaxDur: ");
		buf.append(serFeeMaxDur);
		return buf.toString();
	}
}
