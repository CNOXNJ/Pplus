package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the APRS1 table.
**/
public class Aprs1ModelImpl 
	extends BaseBusinessObject
	implements Aprs1Model
{

	private String companyCode;
	private String agentId;
	private Integer sequenceNum;
	private String deductionType;
	private String deductDescript;
	private String frequencyCode;
	private Double deductionAmount;
	private Date beginDeductDte;
	private Date endDeductionDte;
	private Date nextDeductDte;

	/**
	   Creates a new Aprs1ModelImpl object.
	**/
	public Aprs1ModelImpl()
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
	   Creates a new Aprs1ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Aprs1ModelImpl(Aprs1Model model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		sequenceNum = model.getSequenceNum();
		deductionType = model.getDeductionType();
		deductDescript = model.getDeductDescript();
		frequencyCode = model.getFrequencyCode();
		deductionAmount = model.getDeductionAmount();
		beginDeductDte = model.getBeginDeductDte();
		endDeductionDte = model.getEndDeductionDte();
		nextDeductDte = model.getNextDeductDte();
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
	 *  Sets a new value to the sequenceNum property.
	 *	@param value New value for sequenceNum property.
	 *  @see #getSequenceNum
	 */
	public void setSequenceNum(Integer value)
	{
		this.sequenceNum = value;
	}

	/**
	 *  Returns the current value of the sequenceNum property.
#renderdoc(pcolumnName: SEQUENCE_NUM columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sequenceNum modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the sequenceNum property.
	 *  @see #setSequenceNum
	 */
	public Integer getSequenceNum()
	{
		return this.sequenceNum;
	}	
	
	/**
	 *  Sets a new value to the deductionType property.
	 *	@param value New value for deductionType property.
	 *  @see #getDeductionType
	 */
	public void setDeductionType(String value)
	{
		this.deductionType = value;
	}

	/**
	 *  Returns the current value of the deductionType property.
#renderdoc(pcolumnName: DEDUCTION_TYPE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: deductionType modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the deductionType property.
	 *  @see #setDeductionType
	 */
	public String getDeductionType()
	{
		return this.deductionType;
	}	
	
	/**
	 *  Sets a new value to the deductDescript property.
	 *	@param value New value for deductDescript property.
	 *  @see #getDeductDescript
	 */
	public void setDeductDescript(String value)
	{
		this.deductDescript = value;
	}

	/**
	 *  Returns the current value of the deductDescript property.
#renderdoc(pcolumnName: DEDUCT_DESCRIPT columnType: CHAR precision: 20 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: deductDescript modelColumnType: String modelColumnSize: 20 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the deductDescript property.
	 *  @see #setDeductDescript
	 */
	public String getDeductDescript()
	{
		return this.deductDescript;
	}	
	
	/**
	 *  Sets a new value to the frequencyCode property.
	 *	@param value New value for frequencyCode property.
	 *  @see #getFrequencyCode
	 */
	public void setFrequencyCode(String value)
	{
		this.frequencyCode = value;
	}

	/**
	 *  Returns the current value of the frequencyCode property.
#renderdoc(pcolumnName: FREQUENCY_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: frequencyCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the frequencyCode property.
	 *  @see #setFrequencyCode
	 */
	public String getFrequencyCode()
	{
		return this.frequencyCode;
	}	
	
	/**
	 *  Sets a new value to the deductionAmount property.
	 *	@param value New value for deductionAmount property.
	 *  @see #getDeductionAmount
	 */
	public void setDeductionAmount(Double value)
	{
		this.deductionAmount = value;
	}

	/**
	 *  Returns the current value of the deductionAmount property.
#renderdoc(pcolumnName: DEDUCTION_AMOUNT columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: deductionAmount modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the deductionAmount property.
	 *  @see #setDeductionAmount
	 */
	public Double getDeductionAmount()
	{
		return this.deductionAmount;
	}	
	
	/**
	 *  Sets a new value to the beginDeductDte property.
	 *	@param value New value for beginDeductDte property.
	 *  @see #getBeginDeductDte
	 */
	public void setBeginDeductDte(Date value)
	{
		this.beginDeductDte = value;
	}

	/**
	 *  Returns the current value of the beginDeductDte property.
#renderdoc(pcolumnName: BEGIN_DEDUCT_DTE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: beginDeductDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the beginDeductDte property.
	 *  @see #setBeginDeductDte
	 */
	public Date getBeginDeductDte()
	{
		return this.beginDeductDte;
	}	
	
	/**
	 *  Sets a new value to the endDeductionDte property.
	 *	@param value New value for endDeductionDte property.
	 *  @see #getEndDeductionDte
	 */
	public void setEndDeductionDte(Date value)
	{
		this.endDeductionDte = value;
	}

	/**
	 *  Returns the current value of the endDeductionDte property.
#renderdoc(pcolumnName: END_DEDUCTION_DTE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: endDeductionDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the endDeductionDte property.
	 *  @see #setEndDeductionDte
	 */
	public Date getEndDeductionDte()
	{
		return this.endDeductionDte;
	}	
	
	/**
	 *  Sets a new value to the nextDeductDte property.
	 *	@param value New value for nextDeductDte property.
	 *  @see #getNextDeductDte
	 */
	public void setNextDeductDte(Date value)
	{
		this.nextDeductDte = value;
	}

	/**
	 *  Returns the current value of the nextDeductDte property.
#renderdoc(pcolumnName: NEXT_DEDUCT_DTE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: nextDeductDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the nextDeductDte property.
	 *  @see #setNextDeductDte
	 */
	public Date getNextDeductDte()
	{
		return this.nextDeductDte;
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
		buf.append("\nsequenceNum: ");
        buf.append(sequenceNum);
		buf.append("\ndeductionType: ");
        buf.append(deductionType);
		buf.append("\ndeductDescript: ");
        buf.append(deductDescript);
		buf.append("\nfrequencyCode: ");
        buf.append(frequencyCode);
		buf.append("\ndeductionAmount: ");
        buf.append(deductionAmount);
		buf.append("\nbeginDeductDte: ");
        buf.append(beginDeductDte);
		buf.append("\nendDeductionDte: ");
        buf.append(endDeductionDte);
		buf.append("\nnextDeductDte: ");
        buf.append(nextDeductDte);
        return buf.toString();
    }
}
