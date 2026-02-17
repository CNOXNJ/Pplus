package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the AGENCY table.
**/
public class AgencyModelImpl 
	extends BaseBusinessObject
	implements AgencyModel
{

	private String companyCode;
	private String agencyNumber;
	private Date effectiveDte;
	private Date terminationDte;
	private String lastChgOperator;
	private String agencyType;
	private String agencyState;
	private String managementAgent;
	private String advIntRateCode;
	private String secIntRateCode;
	private String agencyName;
	private String userArea1;
	private String userArea2;
	private Date lastChangeDte;
	private Integer aprCounter;
	private String dartTranslate;
	private Date dartEffectiveDte;
	private Date dartTerminDte;
	private Timestamp timeStamp;

	/**
	   Creates a new AgencyModelImpl object.
	**/
	public AgencyModelImpl()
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
	   Creates a new AgencyModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AgencyModelImpl(AgencyModel model)
	{
		companyCode = model.getCompanyCode();
		agencyNumber = model.getAgencyNumber();
		effectiveDte = model.getEffectiveDte();
		terminationDte = model.getTerminationDte();
		lastChgOperator = model.getLastChgOperator();
		agencyType = model.getAgencyType();
		agencyState = model.getAgencyState();
		managementAgent = model.getManagementAgent();
		advIntRateCode = model.getAdvIntRateCode();
		secIntRateCode = model.getSecIntRateCode();
		agencyName = model.getAgencyName();
		userArea1 = model.getUserArea1();
		userArea2 = model.getUserArea2();
		lastChangeDte = model.getLastChangeDte();
		aprCounter = model.getAprCounter();
		dartTranslate = model.getDartTranslate();
		dartEffectiveDte = model.getDartEffectiveDte();
		dartTerminDte = model.getDartTerminDte();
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
	 *  Sets a new value to the agencyNumber property.
	 *	@param value New value for agencyNumber property.
	 *  @see #getAgencyNumber
	 */
	public void setAgencyNumber(String value)
	{
		this.agencyNumber = value;
	}

	/**
	 *  Returns the current value of the agencyNumber property.
#renderdoc(pcolumnName: AGENCY_NUMBER columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agencyNumber modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agencyNumber property.
	 *  @see #setAgencyNumber
	 */
	public String getAgencyNumber()
	{
		return this.agencyNumber;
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
	 *  Sets a new value to the agencyType property.
	 *	@param value New value for agencyType property.
	 *  @see #getAgencyType
	 */
	public void setAgencyType(String value)
	{
		this.agencyType = value;
	}

	/**
	 *  Returns the current value of the agencyType property.
#renderdoc(pcolumnName: AGENCY_TYPE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agencyType modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agencyType property.
	 *  @see #setAgencyType
	 */
	public String getAgencyType()
	{
		return this.agencyType;
	}	
	
	/**
	 *  Sets a new value to the agencyState property.
	 *	@param value New value for agencyState property.
	 *  @see #getAgencyState
	 */
	public void setAgencyState(String value)
	{
		this.agencyState = value;
	}

	/**
	 *  Returns the current value of the agencyState property.
#renderdoc(pcolumnName: AGENCY_STATE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agencyState modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agencyState property.
	 *  @see #setAgencyState
	 */
	public String getAgencyState()
	{
		return this.agencyState;
	}	
	
	/**
	 *  Sets a new value to the managementAgent property.
	 *	@param value New value for managementAgent property.
	 *  @see #getManagementAgent
	 */
	public void setManagementAgent(String value)
	{
		this.managementAgent = value;
	}

	/**
	 *  Returns the current value of the managementAgent property.
#renderdoc(pcolumnName: MANAGEMENT_AGENT columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: managementAgent modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the managementAgent property.
	 *  @see #setManagementAgent
	 */
	public String getManagementAgent()
	{
		return this.managementAgent;
	}	
	
	/**
	 *  Sets a new value to the advIntRateCode property.
	 *	@param value New value for advIntRateCode property.
	 *  @see #getAdvIntRateCode
	 */
	public void setAdvIntRateCode(String value)
	{
		this.advIntRateCode = value;
	}

	/**
	 *  Returns the current value of the advIntRateCode property.
#renderdoc(pcolumnName: ADV_INT_RATE_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: advIntRateCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the advIntRateCode property.
	 *  @see #setAdvIntRateCode
	 */
	public String getAdvIntRateCode()
	{
		return this.advIntRateCode;
	}	
	
	/**
	 *  Sets a new value to the secIntRateCode property.
	 *	@param value New value for secIntRateCode property.
	 *  @see #getSecIntRateCode
	 */
	public void setSecIntRateCode(String value)
	{
		this.secIntRateCode = value;
	}

	/**
	 *  Returns the current value of the secIntRateCode property.
#renderdoc(pcolumnName: SEC_INT_RATE_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: secIntRateCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the secIntRateCode property.
	 *  @see #setSecIntRateCode
	 */
	public String getSecIntRateCode()
	{
		return this.secIntRateCode;
	}	
	
	/**
	 *  Sets a new value to the agencyName property.
	 *	@param value New value for agencyName property.
	 *  @see #getAgencyName
	 */
	public void setAgencyName(String value)
	{
		this.agencyName = value;
	}

	/**
	 *  Returns the current value of the agencyName property.
#renderdoc(pcolumnName: AGENCY_NAME columnType: CHAR precision: 80 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agencyName modelColumnType: String modelColumnSize: 80 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agencyName property.
	 *  @see #setAgencyName
	 */
	public String getAgencyName()
	{
		return this.agencyName;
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
	 *  Sets a new value to the aprCounter property.
	 *	@param value New value for aprCounter property.
	 *  @see #getAprCounter
	 */
	public void setAprCounter(Integer value)
	{
		this.aprCounter = value;
	}

	/**
	 *  Returns the current value of the aprCounter property.
#renderdoc(pcolumnName: APR_COUNTER columnType: INTEGER precision: 7 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: aprCounter modelColumnType: Integer modelColumnSize: 9 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the aprCounter property.
	 *  @see #setAprCounter
	 */
	public Integer getAprCounter()
	{
		return this.aprCounter;
	}	
	
	/**
	 *  Sets a new value to the dartTranslate property.
	 *	@param value New value for dartTranslate property.
	 *  @see #getDartTranslate
	 */
	public void setDartTranslate(String value)
	{
		this.dartTranslate = value;
	}

	/**
	 *  Returns the current value of the dartTranslate property.
#renderdoc(pcolumnName: DART_TRANSLATE columnType: CHAR precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: dartTranslate modelColumnType: String modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the dartTranslate property.
	 *  @see #setDartTranslate
	 */
	public String getDartTranslate()
	{
		return this.dartTranslate;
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
		buf.append("\nagencyNumber: ");
        buf.append(agencyNumber);
		buf.append("\neffectiveDte: ");
        buf.append(effectiveDte);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nagencyType: ");
        buf.append(agencyType);
		buf.append("\nagencyState: ");
        buf.append(agencyState);
		buf.append("\nmanagementAgent: ");
        buf.append(managementAgent);
		buf.append("\nadvIntRateCode: ");
        buf.append(advIntRateCode);
		buf.append("\nsecIntRateCode: ");
        buf.append(secIntRateCode);
		buf.append("\nagencyName: ");
        buf.append(agencyName);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\nuserArea2: ");
        buf.append(userArea2);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\naprCounter: ");
        buf.append(aprCounter);
		buf.append("\ndartTranslate: ");
        buf.append(dartTranslate);
		buf.append("\ndartEffectiveDte: ");
        buf.append(dartEffectiveDte);
		buf.append("\ndartTerminDte: ");
        buf.append(dartTerminDte);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
