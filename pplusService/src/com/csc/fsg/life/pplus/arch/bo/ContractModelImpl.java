package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the CONTRACT table.
**/
public class ContractModelImpl 
	extends BaseBusinessObject
	implements ContractModel
{

	private String companyCode;
	private String agentId;
	private String contractType;
	private Date terminationDte;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Date effectiveDte;
	private String statusCode;
	private String repContractType;
	private String commVestingCode;
	private Integer commVestingDur;
	private String abcQualifier;
	private Integer abcFactor;
	private String prevContrType;
	private String servFeeVestCde;
	private Integer servFeeVestDur;
	private String expAllowVestCde;
	private Integer expAllowVestDur;
	private String abcVestingCode;
	private Integer abcVestingDur;
	private Timestamp timeStamp;
	private String templateInd;
	private String templateId;
	private String vestingRule;
	private String durationCalcRule;
	private String replacementContractType;

	/**
	   Creates a new ContractModelImpl object.
	**/
	public ContractModelImpl()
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
	   Creates a new ContractModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public ContractModelImpl(ContractModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		contractType = model.getContractType();
		terminationDte = model.getTerminationDte();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		effectiveDte = model.getEffectiveDte();
		statusCode = model.getStatusCode();
		repContractType = model.getRepContractType();
		commVestingCode = model.getCommVestingCode();
		commVestingDur = model.getCommVestingDur();
		abcQualifier = model.getAbcQualifier();
		abcFactor = model.getAbcFactor();
		prevContrType = model.getPrevContrType();
		servFeeVestCde = model.getServFeeVestCde();
		servFeeVestDur = model.getServFeeVestDur();
		expAllowVestCde = model.getExpAllowVestCde();
		expAllowVestDur = model.getExpAllowVestDur();
		abcVestingCode = model.getAbcVestingCode();
		abcVestingDur = model.getAbcVestingDur();
		timeStamp = model.getTimeStamp();
		templateInd = model.getTemplateInd();
		templateId = model.getTemplateId();
		vestingRule = model.getVestingRule();
		durationCalcRule = model.getDurationCalcRule();
		replacementContractType = model.getReplacementContractType();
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
#renderdoc(pcolumnName: COMPANY_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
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
#renderdoc(pcolumnName: AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the contractType property.
	 *	@param value New value for contractType property.
	 *  @see #getContractType
	 */
	public void setContractType(String value)
	{
		this.contractType = value;
	}

	/**
	 *  Returns the current value of the contractType property.
#renderdoc(pcolumnName: CONTRACT_TYPE columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: contractType modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the contractType property.
	 *  @see #setContractType
	 */
	public String getContractType()
	{
		return this.contractType;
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
#renderdoc(pcolumnName: TERMINATION_DTE columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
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
	 *  Sets a new value to the statusCode property.
	 *	@param value New value for statusCode property.
	 *  @see #getStatusCode
	 */
	public void setStatusCode(String value)
	{
		this.statusCode = value;
	}

	/**
	 *  Returns the current value of the statusCode property.
#renderdoc(pcolumnName: STATUS_CODE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: statusCode modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the statusCode property.
	 *  @see #setStatusCode
	 */
	public String getStatusCode()
	{
		return this.statusCode;
	}	
	
	/**
	 *  Sets a new value to the repContractType property.
	 *	@param value New value for repContractType property.
	 *  @see #getRepContractType
	 */
	public void setRepContractType(String value)
	{
		this.repContractType = value;
	}

	/**
	 *  Returns the current value of the repContractType property.
#renderdoc(pcolumnName: REP_CONTRACT_TYPE columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: repContractType modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the repContractType property.
	 *  @see #setRepContractType
	 */
	public String getRepContractType()
	{
		return this.repContractType;
	}	
	
	/**
	 *  Sets a new value to the commVestingCode property.
	 *	@param value New value for commVestingCode property.
	 *  @see #getCommVestingCode
	 */
	public void setCommVestingCode(String value)
	{
		this.commVestingCode = value;
	}

	/**
	 *  Returns the current value of the commVestingCode property.
#renderdoc(pcolumnName: COMM_VESTING_CODE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commVestingCode modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commVestingCode property.
	 *  @see #setCommVestingCode
	 */
	public String getCommVestingCode()
	{
		return this.commVestingCode;
	}	
	
	/**
	 *  Sets a new value to the commVestingDur property.
	 *	@param value New value for commVestingDur property.
	 *  @see #getCommVestingDur
	 */
	public void setCommVestingDur(Integer value)
	{
		this.commVestingDur = value;
	}

	/**
	 *  Returns the current value of the commVestingDur property.
#renderdoc(pcolumnName: COMM_VESTING_DUR columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commVestingDur modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commVestingDur property.
	 *  @see #setCommVestingDur
	 */
	public Integer getCommVestingDur()
	{
		return this.commVestingDur;
	}	
	
	/**
	 *  Sets a new value to the abcQualifier property.
	 *	@param value New value for abcQualifier property.
	 *  @see #getAbcQualifier
	 */
	public void setAbcQualifier(String value)
	{
		this.abcQualifier = value;
	}

	/**
	 *  Returns the current value of the abcQualifier property.
#renderdoc(pcolumnName: ABC_QUALIFIER columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: abcQualifier modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the abcQualifier property.
	 *  @see #setAbcQualifier
	 */
	public String getAbcQualifier()
	{
		return this.abcQualifier;
	}	
	
	/**
	 *  Sets a new value to the abcFactor property.
	 *	@param value New value for abcFactor property.
	 *  @see #getAbcFactor
	 */
	public void setAbcFactor(Integer value)
	{
		this.abcFactor = value;
	}

	/**
	 *  Returns the current value of the abcFactor property.
#renderdoc(pcolumnName: ABC_FACTOR columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: abcFactor modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the abcFactor property.
	 *  @see #setAbcFactor
	 */
	public Integer getAbcFactor()
	{
		return this.abcFactor;
	}	
	
	/**
	 *  Sets a new value to the prevContrType property.
	 *	@param value New value for prevContrType property.
	 *  @see #getPrevContrType
	 */
	public void setPrevContrType(String value)
	{
		this.prevContrType = value;
	}

	/**
	 *  Returns the current value of the prevContrType property.
#renderdoc(pcolumnName: PREV_CONTR_TYPE columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: prevContrType modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the prevContrType property.
	 *  @see #setPrevContrType
	 */
	public String getPrevContrType()
	{
		return this.prevContrType;
	}	
	
	/**
	 *  Sets a new value to the servFeeVestCde property.
	 *	@param value New value for servFeeVestCde property.
	 *  @see #getServFeeVestCde
	 */
	public void setServFeeVestCde(String value)
	{
		this.servFeeVestCde = value;
	}

	/**
	 *  Returns the current value of the servFeeVestCde property.
#renderdoc(pcolumnName: SERV_FEE_VEST_CDE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: servFeeVestCde modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the servFeeVestCde property.
	 *  @see #setServFeeVestCde
	 */
	public String getServFeeVestCde()
	{
		return this.servFeeVestCde;
	}	
	
	/**
	 *  Sets a new value to the servFeeVestDur property.
	 *	@param value New value for servFeeVestDur property.
	 *  @see #getServFeeVestDur
	 */
	public void setServFeeVestDur(Integer value)
	{
		this.servFeeVestDur = value;
	}

	/**
	 *  Returns the current value of the servFeeVestDur property.
#renderdoc(pcolumnName: SERV_FEE_VEST_DUR columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: servFeeVestDur modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the servFeeVestDur property.
	 *  @see #setServFeeVestDur
	 */
	public Integer getServFeeVestDur()
	{
		return this.servFeeVestDur;
	}	
	
	/**
	 *  Sets a new value to the expAllowVestCde property.
	 *	@param value New value for expAllowVestCde property.
	 *  @see #getExpAllowVestCde
	 */
	public void setExpAllowVestCde(String value)
	{
		this.expAllowVestCde = value;
	}

	/**
	 *  Returns the current value of the expAllowVestCde property.
#renderdoc(pcolumnName: EXP_ALLOW_VEST_CDE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: expAllowVestCde modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the expAllowVestCde property.
	 *  @see #setExpAllowVestCde
	 */
	public String getExpAllowVestCde()
	{
		return this.expAllowVestCde;
	}	
	
	/**
	 *  Sets a new value to the expAllowVestDur property.
	 *	@param value New value for expAllowVestDur property.
	 *  @see #getExpAllowVestDur
	 */
	public void setExpAllowVestDur(Integer value)
	{
		this.expAllowVestDur = value;
	}

	/**
	 *  Returns the current value of the expAllowVestDur property.
#renderdoc(pcolumnName: EXP_ALLOW_VEST_DUR columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: expAllowVestDur modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the expAllowVestDur property.
	 *  @see #setExpAllowVestDur
	 */
	public Integer getExpAllowVestDur()
	{
		return this.expAllowVestDur;
	}	
	
	/**
	 *  Sets a new value to the abcVestingCode property.
	 *	@param value New value for abcVestingCode property.
	 *  @see #getAbcVestingCode
	 */
	public void setAbcVestingCode(String value)
	{
		this.abcVestingCode = value;
	}

	/**
	 *  Returns the current value of the abcVestingCode property.
#renderdoc(pcolumnName: ABC_VESTING_CODE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: abcVestingCode modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the abcVestingCode property.
	 *  @see #setAbcVestingCode
	 */
	public String getAbcVestingCode()
	{
		return this.abcVestingCode;
	}	
	
	/**
	 *  Sets a new value to the abcVestingDur property.
	 *	@param value New value for abcVestingDur property.
	 *  @see #getAbcVestingDur
	 */
	public void setAbcVestingDur(Integer value)
	{
		this.abcVestingDur = value;
	}

	/**
	 *  Returns the current value of the abcVestingDur property.
#renderdoc(pcolumnName: ABC_VESTING_DUR columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: abcVestingDur modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the abcVestingDur property.
	 *  @see #setAbcVestingDur
	 */
	public Integer getAbcVestingDur()
	{
		return this.abcVestingDur;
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
	 *  Sets a new value to the vestingRule property.
	 *	@param value New value for vestingRule property.
	 *  @see #getVestingRule
	 */
	public void setVestingRule(String value)
	{
		this.vestingRule = value;
	}

	/**
	 *  Returns the current value of the vestingRule property.
#renderdoc(pcolumnName: VESTING_RULE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: vestingRule modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the vestingRule property.
	 *  @see #setVestingRule
	 */
	public String getVestingRule()
	{
		return this.vestingRule;
	}	
	
	/**
	 *  Sets a new value to the durationCalcRule property.
	 *	@param value New value for durationCalcRule property.
	 *  @see #getDurationCalcRule
	 */
	public void setDurationCalcRule(String value)
	{
		this.durationCalcRule = value;
	}

	/**
	 *  Returns the current value of the durationCalcRule property.
#renderdoc(pcolumnName: DURATION_CALC_RULE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: durationCalcRule modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the durationCalcRule property.
	 *  @see #setDurationCalcRule
	 */
	public String getDurationCalcRule()
	{
		return this.durationCalcRule;
	}	
	
	public void setReplacementContractType(String value) 
	{
		this.replacementContractType = value;
		
	}


	public String getReplacementContractType() 
	{
		return this.replacementContractType;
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
		buf.append("\ncontractType: ");
        buf.append(contractType);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\neffectiveDte: ");
        buf.append(effectiveDte);
		buf.append("\nstatusCode: ");
        buf.append(statusCode);
		buf.append("\nrepContractType: ");
        buf.append(repContractType);
		buf.append("\ncommVestingCode: ");
        buf.append(commVestingCode);
		buf.append("\ncommVestingDur: ");
        buf.append(commVestingDur);
		buf.append("\nabcQualifier: ");
        buf.append(abcQualifier);
		buf.append("\nabcFactor: ");
        buf.append(abcFactor);
		buf.append("\nprevContrType: ");
        buf.append(prevContrType);
		buf.append("\nservFeeVestCde: ");
        buf.append(servFeeVestCde);
		buf.append("\nservFeeVestDur: ");
        buf.append(servFeeVestDur);
		buf.append("\nexpAllowVestCde: ");
        buf.append(expAllowVestCde);
		buf.append("\nexpAllowVestDur: ");
        buf.append(expAllowVestDur);
		buf.append("\nabcVestingCode: ");
        buf.append(abcVestingCode);
		buf.append("\nabcVestingDur: ");
        buf.append(abcVestingDur);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\ntemplateInd: ");
        buf.append(templateInd);
		buf.append("\ntemplateId: ");
        buf.append(templateId);
		buf.append("\nvestingRule: ");
        buf.append(vestingRule);
		buf.append("\ndurationCalcRule: ");
        buf.append(durationCalcRule);
        buf.append("\nreplacementContractType: ");
        buf.append(replacementContractType);
        return buf.toString();
    }
}
