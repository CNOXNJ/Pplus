package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the AGTCC table.
**/
public class AgtccModelImpl 
	extends BaseBusinessObject
	implements AgtccModel
{

	private String companyCode;
	private String agentId;
	private String commType;
	private String commNum;

	/**
	   Creates a new AgtccModelImpl object.
	**/
	public AgtccModelImpl()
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
	   Creates a new AgtccModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AgtccModelImpl(AgtccModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		commType = model.getCommType();
		commNum = model.getCommNum();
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
	 *  Sets a new value to the commType property.
	 *	@param value New value for commType property.
	 *  @see #getCommType
	 */
	public void setCommType(String value)
	{
		this.commType = value;
	}

	/**
	 *  Returns the current value of the commType property.
#renderdoc(pcolumnName: COMM_TYPE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: commType modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commType property.
	 *  @see #setCommType
	 */
	public String getCommType()
	{
		return this.commType;
	}	
	
	/**
	 *  Sets a new value to the commNum property.
	 *	@param value New value for commNum property.
	 *  @see #getCommNum
	 */
	public void setCommNum(String value)
	{
		this.commNum = value;
	}

	/**
	 *  Returns the current value of the commNum property.
#renderdoc(pcolumnName: COMM_NUM columnType: CHAR precision: 50 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commNum modelColumnType: String modelColumnSize: 50 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commNum property.
	 *  @see #setCommNum
	 */
	public String getCommNum()
	{
		return this.commNum;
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
		buf.append("\ncommType: ");
        buf.append(commType);
		buf.append("\ncommNum: ");
        buf.append(commNum);
        return buf.toString();
    }
}
