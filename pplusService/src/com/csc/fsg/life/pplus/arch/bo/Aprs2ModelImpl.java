package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the APRS2 table.
**/
public class Aprs2ModelImpl 
	extends BaseBusinessObject
	implements Aprs2Model
{

	private String companyCode;
	private String agentId;
	private Integer sequenceNumber;
	private String achievementCode;
	private Integer achievementYears;
	private Integer achievementDte;

	/**
	   Creates a new Aprs2ModelImpl object.
	**/
	public Aprs2ModelImpl()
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
	   Creates a new Aprs2ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Aprs2ModelImpl(Aprs2Model model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		sequenceNumber = model.getSequenceNumber();
		achievementCode = model.getAchievementCode();
		achievementYears = model.getAchievementYears();
		achievementDte = model.getAchievementDte();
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
	 *  Sets a new value to the sequenceNumber property.
	 *	@param value New value for sequenceNumber property.
	 *  @see #getSequenceNumber
	 */
	public void setSequenceNumber(Integer value)
	{
		this.sequenceNumber = value;
	}

	/**
	 *  Returns the current value of the sequenceNumber property.
#renderdoc(pcolumnName: SEQUENCE_NUMBER columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sequenceNumber modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the sequenceNumber property.
	 *  @see #setSequenceNumber
	 */
	public Integer getSequenceNumber()
	{
		return this.sequenceNumber;
	}	
	
	/**
	 *  Sets a new value to the achievementCode property.
	 *	@param value New value for achievementCode property.
	 *  @see #getAchievementCode
	 */
	public void setAchievementCode(String value)
	{
		this.achievementCode = value;
	}

	/**
	 *  Returns the current value of the achievementCode property.
#renderdoc(pcolumnName: ACHIEVEMENT_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: achievementCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the achievementCode property.
	 *  @see #setAchievementCode
	 */
	public String getAchievementCode()
	{
		return this.achievementCode;
	}	
	
	/**
	 *  Sets a new value to the achievementYears property.
	 *	@param value New value for achievementYears property.
	 *  @see #getAchievementYears
	 */
	public void setAchievementYears(Integer value)
	{
		this.achievementYears = value;
	}

	/**
	 *  Returns the current value of the achievementYears property.
#renderdoc(pcolumnName: ACHIEVEMENT_YEARS columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: achievementYears modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the achievementYears property.
	 *  @see #setAchievementYears
	 */
	public Integer getAchievementYears()
	{
		return this.achievementYears;
	}	
	
	/**
	 *  Sets a new value to the achievementDte property.
	 *	@param value New value for achievementDte property.
	 *  @see #getAchievementDte
	 */
	public void setAchievementDte(Integer value)
	{
		this.achievementDte = value;
	}

	/**
	 *  Returns the current value of the achievementDte property.
#renderdoc(pcolumnName: ACHIEVEMENT_DTE columnType: INTEGER precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: achievementDte modelColumnType: Integer modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the achievementDte property.
	 *  @see #setAchievementDte
	 */
	public Integer getAchievementDte()
	{
		return this.achievementDte;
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
		buf.append("\nsequenceNumber: ");
        buf.append(sequenceNumber);
		buf.append("\nachievementCode: ");
        buf.append(achievementCode);
		buf.append("\nachievementYears: ");
        buf.append(achievementYears);
		buf.append("\nachievementDte: ");
        buf.append(achievementDte);
        return buf.toString();
    }
}
