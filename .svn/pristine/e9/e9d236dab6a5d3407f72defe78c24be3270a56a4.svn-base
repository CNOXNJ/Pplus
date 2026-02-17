package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the APRPF table.
**/
public class AprpfModelImpl 
	extends BaseBusinessObject
	implements AprpfModel
{

	private String companyCode;
	private String agentId;
	private String productType;
	private String frequencyCode;
	private Date nextPayDate;
	private String paymentMethod;
	private String statementMethod;
	private Date lastPaymentDate;
	private Double primAcctBal;

	/**
	   Creates a new AprpfModelImpl object.
	**/
	public AprpfModelImpl()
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
	   Creates a new AprpfModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AprpfModelImpl(AprpfModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		productType = model.getProductType();
		frequencyCode = model.getFrequencyCode();
		nextPayDate = model.getNextPayDate();
		paymentMethod = model.getPaymentMethod();
		statementMethod = model.getStatementMethod();
		lastPaymentDate = model.getLastPaymentDate();
		primAcctBal = model.getPrimAcctBal();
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
	 *  Sets a new value to the productType property.
	 *	@param value New value for productType property.
	 *  @see #getProductType
	 */
	public void setProductType(String value)
	{
		this.productType = value;
	}

	/**
	 *  Returns the current value of the productType property.
#renderdoc(pcolumnName: PRODUCT_TYPE columnType: CHAR precision: 10 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: productType modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the productType property.
	 *  @see #setProductType
	 */
	public String getProductType()
	{
		return this.productType;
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
	 *  Sets a new value to the nextPayDate property.
	 *	@param value New value for nextPayDate property.
	 *  @see #getNextPayDate
	 */
	public void setNextPayDate(Date value)
	{
		this.nextPayDate = value;
	}

	/**
	 *  Returns the current value of the nextPayDate property.
#renderdoc(pcolumnName: NEXT_PAY_DATE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: nextPayDate modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the nextPayDate property.
	 *  @see #setNextPayDate
	 */
	public Date getNextPayDate()
	{
		return this.nextPayDate;
	}	
	
	/**
	 *  Sets a new value to the paymentMethod property.
	 *	@param value New value for paymentMethod property.
	 *  @see #getPaymentMethod
	 */
	public void setPaymentMethod(String value)
	{
		this.paymentMethod = value;
	}

	/**
	 *  Returns the current value of the paymentMethod property.
#renderdoc(pcolumnName: PAYMENT_METHOD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: paymentMethod modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the paymentMethod property.
	 *  @see #setPaymentMethod
	 */
	public String getPaymentMethod()
	{
		return this.paymentMethod;
	}	
	
	/**
	 *  Sets a new value to the statementMethod property.
	 *	@param value New value for statementMethod property.
	 *  @see #getStatementMethod
	 */
	public void setStatementMethod(String value)
	{
		this.statementMethod = value;
	}

	/**
	 *  Returns the current value of the statementMethod property.
#renderdoc(pcolumnName: STATEMENT_METHOD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: statementMethod modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the statementMethod property.
	 *  @see #setStatementMethod
	 */
	public String getStatementMethod()
	{
		return this.statementMethod;
	}	
	
	/**
	 *  Sets a new value to the lastPaymentDate property.
	 *	@param value New value for lastPaymentDate property.
	 *  @see #getLastPaymentDate
	 */
	public void setLastPaymentDate(Date value)
	{
		this.lastPaymentDate = value;
	}

	/**
	 *  Returns the current value of the lastPaymentDate property.
#renderdoc(pcolumnName: LAST_PAYMENT_DATE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lastPaymentDate modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lastPaymentDate property.
	 *  @see #setLastPaymentDate
	 */
	public Date getLastPaymentDate()
	{
		return this.lastPaymentDate;
	}	
	
	/**
	 *  Sets a new value to the primAcctBal property.
	 *	@param value New value for primAcctBal property.
	 *  @see #getPrimAcctBal
	 */
	public void setPrimAcctBal(Double value)
	{
		this.primAcctBal = value;
	}

	/**
	 *  Returns the current value of the primAcctBal property.
#renderdoc(pcolumnName: PRIM_ACCT_BAL columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: primAcctBal modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the primAcctBal property.
	 *  @see #setPrimAcctBal
	 */
	public Double getPrimAcctBal()
	{
		return this.primAcctBal;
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
		buf.append("\nproductType: ");
        buf.append(productType);
		buf.append("\nfrequencyCode: ");
        buf.append(frequencyCode);
		buf.append("\nnextPayDate: ");
        buf.append(nextPayDate);
		buf.append("\npaymentMethod: ");
        buf.append(paymentMethod);
		buf.append("\nstatementMethod: ");
        buf.append(statementMethod);
		buf.append("\nlastPaymentDate: ");
        buf.append(lastPaymentDate);
		buf.append("\nprimAcctBal: ");
        buf.append(primAcctBal);
        return buf.toString();
    }
}
