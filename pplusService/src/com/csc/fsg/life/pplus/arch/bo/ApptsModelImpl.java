package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the APPTS table.
**/
public class ApptsModelImpl 
	extends BaseBusinessObject
	implements ApptsModel
{

	private String companyCode;
	private String agentId;
	private String stateCode;
	private String statCompanyCode;
	private String apptType;
	private Integer entryNumber;
	private String lobCode;
	private Date lobEffectiveDate;
	private Date lobTermDate;
	private String lobApptStatus;
	private String lobPriorStatus;
	private String lobTermReason;

	/**
	   Creates a new ApptsModelImpl object.
	**/
	public ApptsModelImpl()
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
	   Creates a new ApptsModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public ApptsModelImpl(ApptsModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		stateCode = model.getStateCode();
		statCompanyCode = model.getStatCompanyCode();
		apptType = model.getApptType();
		entryNumber = model.getEntryNumber();
		lobCode = model.getLobCode();
		lobEffectiveDate = model.getLobEffectiveDate();
		lobTermDate = model.getLobTermDate();
		lobApptStatus = model.getLobApptStatus();
		lobPriorStatus = model.getLobPriorStatus();
		lobTermReason = model.getLobTermReason();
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
	 *  Sets a new value to the stateCode property.
	 *	@param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value)
	{
		this.stateCode = value;
	}

	/**
	 *  Returns the current value of the stateCode property.
#renderdoc(pcolumnName: STATE_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: stateCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	public String getStateCode()
	{
		return this.stateCode;
	}	
	
	/**
	 *  Sets a new value to the statCompanyCode property.
	 *	@param value New value for statCompanyCode property.
	 *  @see #getStatCompanyCode
	 */
	public void setStatCompanyCode(String value)
	{
		this.statCompanyCode = value;
	}

	/**
	 *  Returns the current value of the statCompanyCode property.
#renderdoc(pcolumnName: STAT_COMPANY_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: statCompanyCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the statCompanyCode property.
	 *  @see #setStatCompanyCode
	 */
	public String getStatCompanyCode()
	{
		return this.statCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the apptType property.
	 *	@param value New value for apptType property.
	 *  @see #getApptType
	 */
	public void setApptType(String value)
	{
		this.apptType = value;
	}

	/**
	 *  Returns the current value of the apptType property.
#renderdoc(pcolumnName: APPT_TYPE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: apptType modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the apptType property.
	 *  @see #setApptType
	 */
	public String getApptType()
	{
		return this.apptType;
	}	
	
	/**
	 *  Sets a new value to the entryNumber property.
	 *	@param value New value for entryNumber property.
	 *  @see #getEntryNumber
	 */
	public void setEntryNumber(Integer value)
	{
		this.entryNumber = value;
	}

	/**
	 *  Returns the current value of the entryNumber property.
#renderdoc(pcolumnName: ENTRY_NUMBER columnType: SMALLINT precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: entryNumber modelColumnType: Integer modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the entryNumber property.
	 *  @see #setEntryNumber
	 */
	public Integer getEntryNumber()
	{
		return this.entryNumber;
	}	
	
	/**
	 *  Sets a new value to the lobCode property.
	 *	@param value New value for lobCode property.
	 *  @see #getLobCode
	 */
	public void setLobCode(String value)
	{
		this.lobCode = value;
	}

	/**
	 *  Returns the current value of the lobCode property.
#renderdoc(pcolumnName: LOB_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lobCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lobCode property.
	 *  @see #setLobCode
	 */
	public String getLobCode()
	{
		return this.lobCode;
	}	
	
	/**
	 *  Sets a new value to the lobEffectiveDate property.
	 *	@param value New value for lobEffectiveDate property.
	 *  @see #getLobEffectiveDate
	 */
	public void setLobEffectiveDate(Date value)
	{
		this.lobEffectiveDate = value;
	}

	/**
	 *  Returns the current value of the lobEffectiveDate property.
#renderdoc(pcolumnName: LOB_EFFECTIVE_DATE columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lobEffectiveDate modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lobEffectiveDate property.
	 *  @see #setLobEffectiveDate
	 */
	public Date getLobEffectiveDate()
	{
		return this.lobEffectiveDate;
	}	
	
	/**
	 *  Sets a new value to the lobTermDate property.
	 *	@param value New value for lobTermDate property.
	 *  @see #getLobTermDate
	 */
	public void setLobTermDate(Date value)
	{
		this.lobTermDate = value;
	}

	/**
	 *  Returns the current value of the lobTermDate property.
#renderdoc(pcolumnName: LOB_TERM_DATE columnType: INTEGER precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lobTermDate modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lobTermDate property.
	 *  @see #setLobTermDate
	 */
	public Date getLobTermDate()
	{
		return this.lobTermDate;
	}	
	
	/**
	 *  Sets a new value to the lobApptStatus property.
	 *	@param value New value for lobApptStatus property.
	 *  @see #getLobApptStatus
	 */
	public void setLobApptStatus(String value)
	{
		this.lobApptStatus = value;
	}

	/**
	 *  Returns the current value of the lobApptStatus property.
#renderdoc(pcolumnName: LOB_APPT_STATUS columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lobApptStatus modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lobApptStatus property.
	 *  @see #setLobApptStatus
	 */
	public String getLobApptStatus()
	{
		return this.lobApptStatus;
	}	
	
	/**
	 *  Sets a new value to the lobPriorStatus property.
	 *	@param value New value for lobPriorStatus property.
	 *  @see #getLobPriorStatus
	 */
	public void setLobPriorStatus(String value)
	{
		this.lobPriorStatus = value;
	}

	/**
	 *  Returns the current value of the lobPriorStatus property.
#renderdoc(pcolumnName: LOB_PRIOR_STATUS columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lobPriorStatus modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lobPriorStatus property.
	 *  @see #setLobPriorStatus
	 */
	public String getLobPriorStatus()
	{
		return this.lobPriorStatus;
	}	
	
	/**
	 *  Sets a new value to the lobTermReason property.
	 *	@param value New value for lobTermReason property.
	 *  @see #getLobTermReason
	 */
	public void setLobTermReason(String value)
	{
		this.lobTermReason = value;
	}

	/**
	 *  Returns the current value of the lobTermReason property.
#renderdoc(pcolumnName: LOB_TERM_REASON columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lobTermReason modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lobTermReason property.
	 *  @see #setLobTermReason
	 */
	public String getLobTermReason()
	{
		return this.lobTermReason;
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
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\nstatCompanyCode: ");
        buf.append(statCompanyCode);
		buf.append("\napptType: ");
        buf.append(apptType);
		buf.append("\nentryNumber: ");
        buf.append(entryNumber);
		buf.append("\nlobCode: ");
        buf.append(lobCode);
		buf.append("\nlobEffectiveDate: ");
        buf.append(lobEffectiveDate);
		buf.append("\nlobTermDate: ");
        buf.append(lobTermDate);
		buf.append("\nlobApptStatus: ");
        buf.append(lobApptStatus);
		buf.append("\nlobPriorStatus: ");
        buf.append(lobPriorStatus);
		buf.append("\nlobTermReason: ");
        buf.append(lobTermReason);
        return buf.toString();
    }
}
