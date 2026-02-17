package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the PIF table.
**/
public class PifModelImpl 
	extends BaseBusinessObject
	implements PifModel
{

	private String companyCode;
	private String planId;
	private Date terminationDte;
	private Date planEffDte;
	private Date lastChgDte;
	private String lastChgOper;
	private Date plan1stDeposDte;
	private String termReasonCode;
	private String planDurDef;
	private String commOptionCode;
	private String billingIndicator;
	private String advanceIndicator;
	private String specCaseInd;
	private String preferredProducer;
	private String planUsedByPcr;
	private String planTermNextInd;
	private String planDelPrevInd;
	private String groupPartInd;
	private Timestamp timeStamp;

	/**
	   Creates a new PifModelImpl object.
	**/
	public PifModelImpl()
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
	   Creates a new PifModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PifModelImpl(PifModel model)
	{
		companyCode = model.getCompanyCode();
		planId = model.getPlanId();
		terminationDte = model.getTerminationDte();
		planEffDte = model.getPlanEffDte();
		lastChgDte = model.getLastChgDte();
		lastChgOper = model.getLastChgOper();
		plan1stDeposDte = model.getPlan1stDeposDte();
		termReasonCode = model.getTermReasonCode();
		planDurDef = model.getPlanDurDef();
		commOptionCode = model.getCommOptionCode();
		billingIndicator = model.getBillingIndicator();
		advanceIndicator = model.getAdvanceIndicator();
		specCaseInd = model.getSpecCaseInd();
		preferredProducer = model.getPreferredProducer();
		planUsedByPcr = model.getPlanUsedByPcr();
		planTermNextInd = model.getPlanTermNextInd();
		planDelPrevInd = model.getPlanDelPrevInd();
		groupPartInd = model.getGroupPartInd();
		timeStamp = model.getTimeStamp();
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
	 *  Sets a new value to the planId property.
	 *	@param value New value for planId property.
	 *  @see #getPlanId
	 */
	public void setPlanId(String value)
	{
		this.planId = value;
	}

	/**
	 *  Returns the current value of the planId property.
#renderdoc(pcolumnName: PLAN_ID columnType: CHAR precision: 15 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: planId modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planId property.
	 *  @see #setPlanId
	 */
	public String getPlanId()
	{
		return this.planId;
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
#renderdoc(pcolumnName: TERMINATION_DTE columnType: Date precision: 8 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: terminationDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return this.terminationDte;
	}	
	
	/**
	 *  Sets a new value to the planEffDte property.
	 *	@param value New value for planEffDte property.
	 *  @see #getPlanEffDte
	 */
	public void setPlanEffDte(Date value)
	{
		this.planEffDte = value;
	}

	/**
	 *  Returns the current value of the planEffDte property.
#renderdoc(pcolumnName: PLAN_EFF_DTE columnType: Date precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planEffDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planEffDte property.
	 *  @see #setPlanEffDte
	 */
	public Date getPlanEffDte()
	{
		return this.planEffDte;
	}	
	
	/**
	 *  Sets a new value to the lastChgDte property.
	 *	@param value New value for lastChgDte property.
	 *  @see #getLastChgDte
	 */
	public void setLastChgDte(Date value)
	{
		this.lastChgDte = value;
	}

	/**
	 *  Returns the current value of the lastChgDte property.
#renderdoc(pcolumnName: LAST_CHG_DTE columnType: Date precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lastChgDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lastChgDte property.
	 *  @see #setLastChgDte
	 */
	public Date getLastChgDte()
	{
		return this.lastChgDte;
	}	
	
	/**
	 *  Sets a new value to the lastChgOper property.
	 *	@param value New value for lastChgOper property.
	 *  @see #getLastChgOper
	 */
	public void setLastChgOper(String value)
	{
		this.lastChgOper = value;
	}

	/**
	 *  Returns the current value of the lastChgOper property.
#renderdoc(pcolumnName: LAST_CHG_OPER columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lastChgOper modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lastChgOper property.
	 *  @see #setLastChgOper
	 */
	public String getLastChgOper()
	{
		return this.lastChgOper;
	}	
	
	/**
	 *  Sets a new value to the plan1stDeposDte property.
	 *	@param value New value for plan1stDeposDte property.
	 *  @see #getPlan1stDeposDte
	 */
	public void setPlan1stDeposDte(Date value)
	{
		this.plan1stDeposDte = value;
	}

	/**
	 *  Returns the current value of the plan1stDeposDte property.
#renderdoc(pcolumnName: PLAN_1ST_DEPOS_DTE columnType: Date precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: plan1stDeposDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the plan1stDeposDte property.
	 *  @see #setPlan1stDeposDte
	 */
	public Date getPlan1stDeposDte()
	{
		return this.plan1stDeposDte;
	}	
	
	/**
	 *  Sets a new value to the termReasonCode property.
	 *	@param value New value for termReasonCode property.
	 *  @see #getTermReasonCode
	 */
	public void setTermReasonCode(String value)
	{
		this.termReasonCode = value;
	}

	/**
	 *  Returns the current value of the termReasonCode property.
#renderdoc(pcolumnName: TERM_REASON_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: termReasonCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the termReasonCode property.
	 *  @see #setTermReasonCode
	 */
	public String getTermReasonCode()
	{
		return this.termReasonCode;
	}	
	
	/**
	 *  Sets a new value to the planDurDef property.
	 *	@param value New value for planDurDef property.
	 *  @see #getPlanDurDef
	 */
	public void setPlanDurDef(String value)
	{
		this.planDurDef = value;
	}

	/**
	 *  Returns the current value of the planDurDef property.
#renderdoc(pcolumnName: PLAN_DUR_DEF columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planDurDef modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planDurDef property.
	 *  @see #setPlanDurDef
	 */
	public String getPlanDurDef()
	{
		return this.planDurDef;
	}	
	
	/**
	 *  Sets a new value to the commOptionCode property.
	 *	@param value New value for commOptionCode property.
	 *  @see #getCommOptionCode
	 */
	public void setCommOptionCode(String value)
	{
		this.commOptionCode = value;
	}

	/**
	 *  Returns the current value of the commOptionCode property.
#renderdoc(pcolumnName: COMM_OPTION_CODE columnType: CHAR precision: 4 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commOptionCode modelColumnType: String modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commOptionCode property.
	 *  @see #setCommOptionCode
	 */
	public String getCommOptionCode()
	{
		return this.commOptionCode;
	}	
	
	/**
	 *  Sets a new value to the billingIndicator property.
	 *	@param value New value for billingIndicator property.
	 *  @see #getBillingIndicator
	 */
	public void setBillingIndicator(String value)
	{
		this.billingIndicator = value;
	}

	/**
	 *  Returns the current value of the billingIndicator property.
#renderdoc(pcolumnName: BILLING_INDICATOR columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: billingIndicator modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the billingIndicator property.
	 *  @see #setBillingIndicator
	 */
	public String getBillingIndicator()
	{
		return this.billingIndicator;
	}	
	
	/**
	 *  Sets a new value to the advanceIndicator property.
	 *	@param value New value for advanceIndicator property.
	 *  @see #getAdvanceIndicator
	 */
	public void setAdvanceIndicator(String value)
	{
		this.advanceIndicator = value;
	}

	/**
	 *  Returns the current value of the advanceIndicator property.
#renderdoc(pcolumnName: ADVANCE_INDICATOR columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: advanceIndicator modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the advanceIndicator property.
	 *  @see #setAdvanceIndicator
	 */
	public String getAdvanceIndicator()
	{
		return this.advanceIndicator;
	}	
	
	/**
	 *  Sets a new value to the specCaseInd property.
	 *	@param value New value for specCaseInd property.
	 *  @see #getSpecCaseInd
	 */
	public void setSpecCaseInd(String value)
	{
		this.specCaseInd = value;
	}

	/**
	 *  Returns the current value of the specCaseInd property.
#renderdoc(pcolumnName: SPEC_CASE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: specCaseInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the specCaseInd property.
	 *  @see #setSpecCaseInd
	 */
	public String getSpecCaseInd()
	{
		return this.specCaseInd;
	}	
	
	/**
	 *  Sets a new value to the preferredProducer property.
	 *	@param value New value for preferredProducer property.
	 *  @see #getPreferredProducer
	 */
	public void setPreferredProducer(String value)
	{
		this.preferredProducer = value;
	}

	/**
	 *  Returns the current value of the preferredProducer property.
#renderdoc(pcolumnName: PREFERRED_PRODUCER columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: preferredProducer modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the preferredProducer property.
	 *  @see #setPreferredProducer
	 */
	public String getPreferredProducer()
	{
		return this.preferredProducer;
	}	
	
	/**
	 *  Sets a new value to the planUsedByPcr property.
	 *	@param value New value for planUsedByPcr property.
	 *  @see #getPlanUsedByPcr
	 */
	public void setPlanUsedByPcr(String value)
	{
		this.planUsedByPcr = value;
	}

	/**
	 *  Returns the current value of the planUsedByPcr property.
#renderdoc(pcolumnName: PLAN_USED_BY_PCR columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planUsedByPcr modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planUsedByPcr property.
	 *  @see #setPlanUsedByPcr
	 */
	public String getPlanUsedByPcr()
	{
		return this.planUsedByPcr;
	}	
	
	/**
	 *  Sets a new value to the planTermNextInd property.
	 *	@param value New value for planTermNextInd property.
	 *  @see #getPlanTermNextInd
	 */
	public void setPlanTermNextInd(String value)
	{
		this.planTermNextInd = value;
	}

	/**
	 *  Returns the current value of the planTermNextInd property.
#renderdoc(pcolumnName: PLAN_TERM_NEXT_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planTermNextInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planTermNextInd property.
	 *  @see #setPlanTermNextInd
	 */
	public String getPlanTermNextInd()
	{
		return this.planTermNextInd;
	}	
	
	/**
	 *  Sets a new value to the planDelPrevInd property.
	 *	@param value New value for planDelPrevInd property.
	 *  @see #getPlanDelPrevInd
	 */
	public void setPlanDelPrevInd(String value)
	{
		this.planDelPrevInd = value;
	}

	/**
	 *  Returns the current value of the planDelPrevInd property.
#renderdoc(pcolumnName: PLAN_DEL_PREV_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: planDelPrevInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the planDelPrevInd property.
	 *  @see #setPlanDelPrevInd
	 */
	public String getPlanDelPrevInd()
	{
		return this.planDelPrevInd;
	}	
	
	/**
	 *  Sets a new value to the groupPartInd property.
	 *	@param value New value for groupPartInd property.
	 *  @see #getGroupPartInd
	 */
	public void setGroupPartInd(String value)
	{
		this.groupPartInd = value;
	}

	/**
	 *  Returns the current value of the groupPartInd property.
#renderdoc(pcolumnName: GROUP_PART_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: groupPartInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the groupPartInd property.
	 *  @see #setGroupPartInd
	 */
	public String getGroupPartInd()
	{
		return this.groupPartInd;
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
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nplanId: ");
        buf.append(planId);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nplanEffDte: ");
        buf.append(planEffDte);
		buf.append("\nlastChgDte: ");
        buf.append(lastChgDte);
		buf.append("\nlastChgOper: ");
        buf.append(lastChgOper);
		buf.append("\nplan1stDeposDte: ");
        buf.append(plan1stDeposDte);
		buf.append("\ntermReasonCode: ");
        buf.append(termReasonCode);
		buf.append("\nplanDurDef: ");
        buf.append(planDurDef);
		buf.append("\ncommOptionCode: ");
        buf.append(commOptionCode);
		buf.append("\nbillingIndicator: ");
        buf.append(billingIndicator);
		buf.append("\nadvanceIndicator: ");
        buf.append(advanceIndicator);
		buf.append("\nspecCaseInd: ");
        buf.append(specCaseInd);
		buf.append("\npreferredProducer: ");
        buf.append(preferredProducer);
		buf.append("\nplanUsedByPcr: ");
        buf.append(planUsedByPcr);
		buf.append("\nplanTermNextInd: ");
        buf.append(planTermNextInd);
		buf.append("\nplanDelPrevInd: ");
        buf.append(planDelPrevInd);
		buf.append("\ngroupPartInd: ");
        buf.append(groupPartInd);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
