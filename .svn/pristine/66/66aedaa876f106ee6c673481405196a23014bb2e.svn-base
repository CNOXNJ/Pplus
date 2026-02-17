package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the ACR table.
**/
public class AcrModelImpl 
	extends BaseBusinessObject
	implements AcrModel
{

	private String companyCode;
	private String agentId;
	private String agentProfile;
	private Date terminationDte;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Date effectiveDte;
	private Integer hierarchyLevel;
	private String contractTypeCode;
	private String advancePlanCode;
	private Integer revertLevel;
	private String reversionCode;
	private String userArea1;
	private String userArea2;
	private String referralFeeInd;
	private String netCommissionInd;
	private Date netCommEligDte;
	private String terminationReason;
	private String serviceFeeInd;
	private String expenseAllowInd;
	private String regionNumber;
	private String waccIndicator;
	private Date dartEffectiveDte;
	private Date dartTerminDte;
	private String agentTerminStat;
	private String ficaInd;
	private String translNumber;
	private Timestamp timeStamp;
	private String templateInd;
	private String templateId;
	private String templateSupId;
	private String templateSupPro;
	private String brokerDealerNum;
	private String bdBranchNum;
	private String otherBdCode;
	private String osjInd;
	private String houseAccount;
	private String positionTypeInd;
	private String distTableId;
	private String revertAgentId;
	private String revertAgentPro;
	private Date serviceDate;

	/**
	   Creates a new AcrModelImpl object.
	**/
	public AcrModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new AcrModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AcrModelImpl(AcrModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		terminationDte = model.getTerminationDte();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		effectiveDte = model.getEffectiveDte();
		hierarchyLevel = model.getHierarchyLevel();
		contractTypeCode = model.getContractTypeCode();
		advancePlanCode = model.getAdvancePlanCode();
		revertLevel = model.getRevertLevel();
		reversionCode = model.getReversionCode();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		referralFeeInd = model.getReferralFeeInd();
		netCommissionInd = model.getNetCommissionInd();
		netCommEligDte = model.getNetCommEligDte();
		terminationReason = model.getTerminationReason();
		serviceFeeInd = model.getServiceFeeInd();
		expenseAllowInd = model.getExpenseAllowInd();
		regionNumber = model.getRegionNumber();
		waccIndicator = model.getWaccIndicator();
		dartEffectiveDte = model.getDartEffectiveDte();
		dartTerminDte = model.getDartTerminDte();
		agentTerminStat = model.getAgentTerminStat();
		ficaInd = model.getFicaInd();
		translNumber = model.getTranslNumber();
		timeStamp = model.getTimeStamp();
		templateInd = model.getTemplateInd();
		templateId = model.getTemplateId();
		templateSupId = model.getTemplateSupId();
		templateSupPro = model.getTemplateSupPro();
		brokerDealerNum = model.getBrokerDealerNum();
		bdBranchNum = model.getBdBranchNum();
		otherBdCode = model.getOtherBdCode();
		osjInd = model.getOsjInd();
		houseAccount = model.getHouseAccount();
		positionTypeInd = model.getPositionTypeInd();
		distTableId = model.getDistTableId();
		revertAgentId = model.getRevertAgentId();
		revertAgentPro = model.getRevertAgentPro();
		serviceDate = model.getServiceDate();
	}

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc(pcolumnName: COMPANY_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: companyCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
#renderdoc(pcolumnName: AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: agentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the agentProfile property.
	 *	@param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		this.agentProfile = value;
	}

	/**
	 *  Returns the current value of the agentProfile property.
#renderdoc(pcolumnName: AGENT_PROFILE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: agentProfile modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}	
	
	/**
	 *  Sets a new value to the terminationDte property.
	 *	@param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value)
	{
		this.terminationDte = value;
	}

	/**
	 *  Returns the current value of the terminationDte property.
#renderdoc(pcolumnName: TERMINATION_DTE columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: terminationDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return this.terminationDte;
	}	
	
	/**
	 *  Sets a new value to the lastChgOperator property.
	 *	@param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value)
	{
		this.lastChgOperator = value;
	}

	/**
	 *  Returns the current value of the lastChgOperator property.
#renderdoc(pcolumnName: LAST_CHG_OPERATOR columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lastChgOperator modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	public String getLastChgOperator()
	{
		return this.lastChgOperator;
	}	
	
	/**
	 *  Sets a new value to the lastChangeDte property.
	 *	@param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value)
	{
		this.lastChangeDte = value;
	}

	/**
	 *  Returns the current value of the lastChangeDte property.
#renderdoc(pcolumnName: LAST_CHANGE_DTE columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lastChangeDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
	}	
	
	/**
	 *  Sets a new value to the effectiveDte property.
	 *	@param value New value for effectiveDte property.
	 *  @see #getEffectiveDte
	 */
	public void setEffectiveDte(Date value)
	{
		this.effectiveDte = value;
	}

	/**
	 *  Returns the current value of the effectiveDte property.
#renderdoc(pcolumnName: EFFECTIVE_DTE columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: effectiveDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the effectiveDte property.
	 *  @see #setEffectiveDte
	 */
	public Date getEffectiveDte()
	{
		return this.effectiveDte;
	}	
	
	/**
	 *  Sets a new value to the hierarchyLevel property.
	 *	@param value New value for hierarchyLevel property.
	 *  @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(Integer value)
	{
		this.hierarchyLevel = value;
	}

	/**
	 *  Returns the current value of the hierarchyLevel property.
#renderdoc(pcolumnName: HIERARCHY_LEVEL columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: hierarchyLevel modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the hierarchyLevel property.
	 *  @see #setHierarchyLevel
	 */
	public Integer getHierarchyLevel()
	{
		return this.hierarchyLevel;
	}	
	
	/**
	 *  Sets a new value to the contractTypeCode property.
	 *	@param value New value for contractTypeCode property.
	 *  @see #getContractTypeCode
	 */
	public void setContractTypeCode(String value)
	{
		this.contractTypeCode = value;
	}

	/**
	 *  Returns the current value of the contractTypeCode property.
#renderdoc(pcolumnName: CONTRACT_TYPE_CODE columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: contractTypeCode modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the contractTypeCode property.
	 *  @see #setContractTypeCode
	 */
	public String getContractTypeCode()
	{
		return this.contractTypeCode;
	}	
	
	/**
	 *  Sets a new value to the advancePlanCode property.
	 *	@param value New value for advancePlanCode property.
	 *  @see #getAdvancePlanCode
	 */
	public void setAdvancePlanCode(String value)
	{
		this.advancePlanCode = value;
	}

	/**
	 *  Returns the current value of the advancePlanCode property.
#renderdoc(pcolumnName: ADVANCE_PLAN_CODE columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: advancePlanCode modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the advancePlanCode property.
	 *  @see #setAdvancePlanCode
	 */
	public String getAdvancePlanCode()
	{
		return this.advancePlanCode;
	}	
	
	/**
	 *  Sets a new value to the revertLevel property.
	 *	@param value New value for revertLevel property.
	 *  @see #getRevertLevel
	 */
	public void setRevertLevel(Integer value)
	{
		this.revertLevel = value;
	}

	/**
	 *  Returns the current value of the revertLevel property.
#renderdoc(pcolumnName: REVERT_LEVEL columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: revertLevel modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the revertLevel property.
	 *  @see #setRevertLevel
	 */
	public Integer getRevertLevel()
	{
		return this.revertLevel;
	}	
	
	/**
	 *  Sets a new value to the reversionCode property.
	 *	@param value New value for reversionCode property.
	 *  @see #getReversionCode
	 */
	public void setReversionCode(String value)
	{
		this.reversionCode = value;
	}

	/**
	 *  Returns the current value of the reversionCode property.
#renderdoc(pcolumnName: REVERSION_CODE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: reversionCode modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the reversionCode property.
	 *  @see #setReversionCode
	 */
	public String getReversionCode()
	{
		return this.reversionCode;
	}	
	
	/**
	 *  Sets a new value to the userArea1 property.
	 *	@param value New value for userArea1 property.
	 *  @see #getUserArea1
	 */
	public void setUserArea1(String value)
	{
		this.userArea1 = value;
	}

	/**
	 *  Returns the current value of the userArea1 property.
#renderdoc(pcolumnName: USER_AREA_1 columnType: CHAR precision: 60 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: userArea1 modelColumnType: String modelColumnSize: 60 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the userArea1 property.
	 *  @see #setUserArea1
	 */
	public String getUserArea1()
	{
		return this.userArea1;
	}	
	
	/**
	 *  Sets a new value to the userArea2 property.
	 *	@param value New value for userArea2 property.
	 *  @see #getUserArea2
	 */
	public void setUserArea2(String value)
	{
		this.userArea2 = value;
	}

	/**
	 *  Returns the current value of the userArea2 property.
#renderdoc(pcolumnName: USER_AREA_2 columnType: CHAR precision: 60 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: userArea2 modelColumnType: String modelColumnSize: 60 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the userArea2 property.
	 *  @see #setUserArea2
	 */
	public String getUserArea2()
	{
		return this.userArea2;
	}	
	
	/**
	 *  Sets a new value to the referralFeeInd property.
	 *	@param value New value for referralFeeInd property.
	 *  @see #getReferralFeeInd
	 */
	public void setReferralFeeInd(String value)
	{
		this.referralFeeInd = value;
	}

	/**
	 *  Returns the current value of the referralFeeInd property.
#renderdoc(pcolumnName: REFERRAL_FEE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: referralFeeInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the referralFeeInd property.
	 *  @see #setReferralFeeInd
	 */
	public String getReferralFeeInd()
	{
		return this.referralFeeInd;
	}	
	
	/**
	 *  Sets a new value to the netCommissionInd property.
	 *	@param value New value for netCommissionInd property.
	 *  @see #getNetCommissionInd
	 */
	public void setNetCommissionInd(String value)
	{
		this.netCommissionInd = value;
	}

	/**
	 *  Returns the current value of the netCommissionInd property.
#renderdoc(pcolumnName: NET_COMMISSION_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: netCommissionInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the netCommissionInd property.
	 *  @see #setNetCommissionInd
	 */
	public String getNetCommissionInd()
	{
		return this.netCommissionInd;
	}	
	
	/**
	 *  Sets a new value to the netCommEligDte property.
	 *	@param value New value for netCommEligDte property.
	 *  @see #getNetCommEligDte
	 */
	public void setNetCommEligDte(Date value)
	{
		this.netCommEligDte = value;
	}

	/**
	 *  Returns the current value of the netCommEligDte property.
#renderdoc(pcolumnName: NET_COMM_ELIG_DTE columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: netCommEligDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the netCommEligDte property.
	 *  @see #setNetCommEligDte
	 */
	public Date getNetCommEligDte()
	{
		return this.netCommEligDte;
	}	
	
	/**
	 *  Sets a new value to the terminationReason property.
	 *	@param value New value for terminationReason property.
	 *  @see #getTerminationReason
	 */
	public void setTerminationReason(String value)
	{
		this.terminationReason = value;
	}

	/**
	 *  Returns the current value of the terminationReason property.
#renderdoc(pcolumnName: TERMINATION_REASON columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: terminationReason modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the terminationReason property.
	 *  @see #setTerminationReason
	 */
	public String getTerminationReason()
	{
		return this.terminationReason;
	}	
	
	/**
	 *  Sets a new value to the serviceFeeInd property.
	 *	@param value New value for serviceFeeInd property.
	 *  @see #getServiceFeeInd
	 */
	public void setServiceFeeInd(String value)
	{
		this.serviceFeeInd = value;
	}

	/**
	 *  Returns the current value of the serviceFeeInd property.
#renderdoc(pcolumnName: SERVICE_FEE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: serviceFeeInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the serviceFeeInd property.
	 *  @see #setServiceFeeInd
	 */
	public String getServiceFeeInd()
	{
		return this.serviceFeeInd;
	}	
	
	/**
	 *  Sets a new value to the expenseAllowInd property.
	 *	@param value New value for expenseAllowInd property.
	 *  @see #getExpenseAllowInd
	 */
	public void setExpenseAllowInd(String value)
	{
		this.expenseAllowInd = value;
	}

	/**
	 *  Returns the current value of the expenseAllowInd property.
#renderdoc(pcolumnName: EXPENSE_ALLOW_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: expenseAllowInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the expenseAllowInd property.
	 *  @see #setExpenseAllowInd
	 */
	public String getExpenseAllowInd()
	{
		return this.expenseAllowInd;
	}	
	
	/**
	 *  Sets a new value to the regionNumber property.
	 *	@param value New value for regionNumber property.
	 *  @see #getRegionNumber
	 */
	public void setRegionNumber(String value)
	{
		this.regionNumber = value;
	}

	/**
	 *  Returns the current value of the regionNumber property.
#renderdoc(pcolumnName: REGION_NUMBER columnType: CHAR precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: regionNumber modelColumnType: String modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the regionNumber property.
	 *  @see #setRegionNumber
	 */
	public String getRegionNumber()
	{
		return this.regionNumber;
	}	
	
	/**
	 *  Sets a new value to the waccIndicator property.
	 *	@param value New value for waccIndicator property.
	 *  @see #getWaccIndicator
	 */
	public void setWaccIndicator(String value)
	{
		this.waccIndicator = value;
	}

	/**
	 *  Returns the current value of the waccIndicator property.
#renderdoc(pcolumnName: WACC_INDICATOR columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: waccIndicator modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the waccIndicator property.
	 *  @see #setWaccIndicator
	 */
	public String getWaccIndicator()
	{
		return this.waccIndicator;
	}	
	
	/**
	 *  Sets a new value to the dartEffectiveDte property.
	 *	@param value New value for dartEffectiveDte property.
	 *  @see #getDartEffectiveDte
	 */
	public void setDartEffectiveDte(Date value)
	{
		this.dartEffectiveDte = value;
	}

	/**
	 *  Returns the current value of the dartEffectiveDte property.
#renderdoc(pcolumnName: DART_EFFECTIVE_DTE columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: dartEffectiveDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the dartEffectiveDte property.
	 *  @see #setDartEffectiveDte
	 */
	public Date getDartEffectiveDte()
	{
		return this.dartEffectiveDte;
	}	
	
	/**
	 *  Sets a new value to the dartTerminDte property.
	 *	@param value New value for dartTerminDte property.
	 *  @see #getDartTerminDte
	 */
	public void setDartTerminDte(Date value)
	{
		this.dartTerminDte = value;
	}

	/**
	 *  Returns the current value of the dartTerminDte property.
#renderdoc(pcolumnName: DART_TERMIN_DTE columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: dartTerminDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the dartTerminDte property.
	 *  @see #setDartTerminDte
	 */
	public Date getDartTerminDte()
	{
		return this.dartTerminDte;
	}	
	
	/**
	 *  Sets a new value to the agentTerminStat property.
	 *	@param value New value for agentTerminStat property.
	 *  @see #getAgentTerminStat
	 */
	public void setAgentTerminStat(String value)
	{
		this.agentTerminStat = value;
	}

	/**
	 *  Returns the current value of the agentTerminStat property.
#renderdoc(pcolumnName: AGENT_TERMIN_STAT columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agentTerminStat modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentTerminStat property.
	 *  @see #setAgentTerminStat
	 */
	public String getAgentTerminStat()
	{
		return this.agentTerminStat;
	}	
	
	/**
	 *  Sets a new value to the ficaInd property.
	 *	@param value New value for ficaInd property.
	 *  @see #getFicaInd
	 */
	public void setFicaInd(String value)
	{
		this.ficaInd = value;
	}

	/**
	 *  Returns the current value of the ficaInd property.
#renderdoc(pcolumnName: FICA_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: ficaInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the ficaInd property.
	 *  @see #setFicaInd
	 */
	public String getFicaInd()
	{
		return this.ficaInd;
	}	
	
	/**
	 *  Sets a new value to the translNumber property.
	 *	@param value New value for translNumber property.
	 *  @see #getTranslNumber
	 */
	public void setTranslNumber(String value)
	{
		this.translNumber = value;
	}

	/**
	 *  Returns the current value of the translNumber property.
#renderdoc(pcolumnName: TRANSL_NUMBER columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: translNumber modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the translNumber property.
	 *  @see #setTranslNumber
	 */
	public String getTranslNumber()
	{
		return this.translNumber;
	}	
	
	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *  Returns the current value of the timeStamp property.
#renderdoc(pcolumnName: TIME_STAMP columnType: TIMESTAMP precision: 26 scale: 6 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: timeStamp modelColumnType: Timestamp modelColumnSize: 26 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	
	/**
	 *  Sets a new value to the templateInd property.
	 *	@param value New value for templateInd property.
	 *  @see #getTemplateInd
	 */
	public void setTemplateInd(String value)
	{
		this.templateInd = value;
	}

	/**
	 *  Returns the current value of the templateInd property.
#renderdoc(pcolumnName: TEMPLATE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: templateInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the templateInd property.
	 *  @see #setTemplateInd
	 */
	public String getTemplateInd()
	{
		return this.templateInd;
	}	
	
	/**
	 *  Sets a new value to the templateId property.
	 *	@param value New value for templateId property.
	 *  @see #getTemplateId
	 */
	public void setTemplateId(String value)
	{
		this.templateId = value;
	}

	/**
	 *  Returns the current value of the templateId property.
#renderdoc(pcolumnName: TEMPLATE_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: templateId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the templateId property.
	 *  @see #setTemplateId
	 */
	public String getTemplateId()
	{
		return this.templateId;
	}	
	
	/**
	 *  Sets a new value to the templateSupId property.
	 *	@param value New value for templateSupId property.
	 *  @see #getTemplateSupId
	 */
	public void setTemplateSupId(String value)
	{
		this.templateSupId = value;
	}

	/**
	 *  Returns the current value of the templateSupId property.
#renderdoc(pcolumnName: TEMPLATE_SUP_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: templateSupId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the templateSupId property.
	 *  @see #setTemplateSupId
	 */
	public String getTemplateSupId()
	{
		return this.templateSupId;
	}	
	
	/**
	 *  Sets a new value to the templateSupPro property.
	 *	@param value New value for templateSupPro property.
	 *  @see #getTemplateSupPro
	 */
	public void setTemplateSupPro(String value)
	{
		this.templateSupPro = value;
	}

	/**
	 *  Returns the current value of the templateSupPro property.
#renderdoc(pcolumnName: TEMPLATE_SUP_PRO columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: templateSupPro modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the templateSupPro property.
	 *  @see #setTemplateSupPro
	 */
	public String getTemplateSupPro()
	{
		return this.templateSupPro;
	}	
	
	/**
	 *  Sets a new value to the brokerDealerNum property.
	 *	@param value New value for brokerDealerNum property.
	 *  @see #getBrokerDealerNum
	 */
	public void setBrokerDealerNum(String value)
	{
		this.brokerDealerNum = value;
	}

	/**
	 *  Returns the current value of the brokerDealerNum property.
#renderdoc(pcolumnName: BROKER_DEALER_NUM columnType: CHAR precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: brokerDealerNum modelColumnType: String modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the brokerDealerNum property.
	 *  @see #setBrokerDealerNum
	 */
	public String getBrokerDealerNum()
	{
		return this.brokerDealerNum;
	}	
	
	/**
	 *  Sets a new value to the bdBranchNum property.
	 *	@param value New value for bdBranchNum property.
	 *  @see #getBdBranchNum
	 */
	public void setBdBranchNum(String value)
	{
		this.bdBranchNum = value;
	}

	/**
	 *  Returns the current value of the bdBranchNum property.
#renderdoc(pcolumnName: BD_BRANCH_NUM columnType: CHAR precision: 9 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: bdBranchNum modelColumnType: String modelColumnSize: 9 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the bdBranchNum property.
	 *  @see #setBdBranchNum
	 */
	public String getBdBranchNum()
	{
		return this.bdBranchNum;
	}	
	
	/**
	 *  Sets a new value to the otherBdCode property.
	 *	@param value New value for otherBdCode property.
	 *  @see #getOtherBdCode
	 */
	public void setOtherBdCode(String value)
	{
		this.otherBdCode = value;
	}

	/**
	 *  Returns the current value of the otherBdCode property.
#renderdoc(pcolumnName: OTHER_BD_CODE columnType: CHAR precision: 9 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: otherBdCode modelColumnType: String modelColumnSize: 9 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the otherBdCode property.
	 *  @see #setOtherBdCode
	 */
	public String getOtherBdCode()
	{
		return this.otherBdCode;
	}	
	
	/**
	 *  Sets a new value to the osjInd property.
	 *	@param value New value for osjInd property.
	 *  @see #getOsjInd
	 */
	public void setOsjInd(String value)
	{
		this.osjInd = value;
	}

	/**
	 *  Returns the current value of the osjInd property.
#renderdoc(pcolumnName: OSJ_IND columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: osjInd modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the osjInd property.
	 *  @see #setOsjInd
	 */
	public String getOsjInd()
	{
		return this.osjInd;
	}	
	
	/**
	 *  Sets a new value to the houseAccount property.
	 *	@param value New value for houseAccount property.
	 *  @see #getHouseAccount
	 */
	public void setHouseAccount(String value)
	{
		this.houseAccount = value;
	}

	/**
	 *  Returns the current value of the houseAccount property.
#renderdoc(pcolumnName: HOUSE_ACCOUNT columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: houseAccount modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the houseAccount property.
	 *  @see #setHouseAccount
	 */
	public String getHouseAccount()
	{
		return this.houseAccount;
	}	
	
	/**
	 *  Sets a new value to the positionTypeInd property.
	 *	@param value New value for positionTypeInd property.
	 *  @see #getPositionTypeInd
	 */
	public void setPositionTypeInd(String value)
	{
		this.positionTypeInd = value;
	}

	/**
	 *  Returns the current value of the positionTypeInd property.
#renderdoc(pcolumnName: POSITION_TYPE_IND columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: positionTypeInd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the positionTypeInd property.
	 *  @see #setPositionTypeInd
	 */
	public String getPositionTypeInd()
	{
		return this.positionTypeInd;
	}	
	
	/**
	 *  Sets a new value to the distTableId property.
	 *	@param value New value for distTableId property.
	 *  @see #getDistTableId
	 */
	public void setDistTableId(String value)
	{
		this.distTableId = value;
	}

	/**
	 *  Returns the current value of the distTableId property.
#renderdoc(pcolumnName: DIST_TABLE_ID columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: distTableId modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distTableId property.
	 *  @see #setDistTableId
	 */
	public String getDistTableId()
	{
		return this.distTableId;
	}	
	
	/**
	 *  Sets a new value to the revertAgentId property.
	 *	@param value New value for revertAgentId property.
	 *  @see #getRevertAgentId
	 */
	public void setRevertAgentId(String value)
	{
		this.revertAgentId = value;
	}

	/**
	 *  Returns the current value of the revertAgentId property.
#renderdoc(pcolumnName: REVERT_AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: revertAgentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the revertAgentId property.
	 *  @see #setRevertAgentId
	 */
	public String getRevertAgentId()
	{
		return this.revertAgentId;
	}	
	
	/**
	 *  Sets a new value to the revertAgentPro property.
	 *	@param value New value for revertAgentPro property.
	 *  @see #getRevertAgentPro
	 */
	public void setRevertAgentPro(String value)
	{
		this.revertAgentPro = value;
	}

	/**
	 *  Returns the current value of the revertAgentPro property.
#renderdoc(pcolumnName: REVERT_AGENT_PRO columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: revertAgentPro modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the revertAgentPro property.
	 *  @see #setRevertAgentPro
	 */
	public String getRevertAgentPro()
	{
		return this.revertAgentPro;
	}	
	
	/**
	 *  Sets a new value to the serviceDate property.
	 *	@param value New value for serviceDate property.
	 *  @see #getServiceDate
	 */
	public void setServiceDate(Date value)
	{
		this.serviceDate = value;
	}

	/**
	 *  Returns the current value of the serviceDate property.
#renderdoc(pcolumnName: SERVICE_DATE columnType: DATE precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: serviceDate modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the serviceDate property.
	 *  @see #setServiceDate
	 */
	public Date getServiceDate()
	{
		return this.serviceDate;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\neffectiveDte: ");
        buf.append(effectiveDte);
		buf.append("\nhierarchyLevel: ");
        buf.append(hierarchyLevel);
		buf.append("\ncontractTypeCode: ");
        buf.append(contractTypeCode);
		buf.append("\nadvancePlanCode: ");
        buf.append(advancePlanCode);
		buf.append("\nrevertLevel: ");
        buf.append(revertLevel);
		buf.append("\nreversionCode: ");
        buf.append(reversionCode);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nuserArea2: ");
        buf.append(userArea2);
		buf.append("\nreferralFeeInd: ");
        buf.append(referralFeeInd);
		buf.append("\nnetCommissionInd: ");
        buf.append(netCommissionInd);
		buf.append("\nnetCommEligDte: ");
        buf.append(netCommEligDte);
		buf.append("\nterminationReason: ");
        buf.append(terminationReason);
		buf.append("\nserviceFeeInd: ");
        buf.append(serviceFeeInd);
		buf.append("\nexpenseAllowInd: ");
        buf.append(expenseAllowInd);
		buf.append("\nregionNumber: ");
        buf.append(regionNumber);
		buf.append("\nwaccIndicator: ");
        buf.append(waccIndicator);
		buf.append("\ndartEffectiveDte: ");
        buf.append(dartEffectiveDte);
		buf.append("\ndartTerminDte: ");
        buf.append(dartTerminDte);
		buf.append("\nagentTerminStat: ");
        buf.append(agentTerminStat);
		buf.append("\nficaInd: ");
        buf.append(ficaInd);
		buf.append("\ntranslNumber: ");
        buf.append(translNumber);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\ntemplateInd: ");
        buf.append(templateInd);
		buf.append("\ntemplateId: ");
        buf.append(templateId);
		buf.append("\ntemplateSupId: ");
        buf.append(templateSupId);
		buf.append("\ntemplateSupPro: ");
        buf.append(templateSupPro);
		buf.append("\nbrokerDealerNum: ");
        buf.append(brokerDealerNum);
		buf.append("\nbdBranchNum: ");
        buf.append(bdBranchNum);
		buf.append("\notherBdCode: ");
        buf.append(otherBdCode);
		buf.append("\nosjInd: ");
        buf.append(osjInd);
		buf.append("\nhouseAccount: ");
        buf.append(houseAccount);
		buf.append("\npositionTypeInd: ");
        buf.append(positionTypeInd);
		buf.append("\ndistTableId: ");
        buf.append(distTableId);
		buf.append("\nrevertAgentId: ");
        buf.append(revertAgentId);
		buf.append("\nrevertAgentPro: ");
        buf.append(revertAgentPro);
		buf.append("\nserviceDate: ");
        buf.append(serviceDate);
        return buf.toString();
    }
}
