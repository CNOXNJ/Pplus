package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the HINDEX table.
**/
public class HindexModelImpl 
	extends BaseBusinessObject
	implements HindexModel
{

	private String recordType;
	private String companyCode;
	private String agentId;
	private String agentProfile;
	private Date compEffectiveDte;
	private String superiorAgentId;
	private String superiorAgtPro;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Timestamp timeStamp;

	/**
	   Creates a new HindexModelImpl object.
	**/
	public HindexModelImpl()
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
	   Creates a new HindexModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public HindexModelImpl(HindexModel model)
	{
		recordType = model.getRecordType();
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		compEffectiveDte = model.getCompEffectiveDte();
		superiorAgentId = model.getSuperiorAgentId();
		superiorAgtPro = model.getSuperiorAgtPro();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the recordType property.
	 *	@param value New value for recordType property.
	 *  @see #getRecordType
	 */
	public void setRecordType(String value)
	{
		this.recordType = value;
	}

	/**
	 *  Returns the current value of the recordType property.
     *
     *
	 *	@return The value of the recordType property.
	 *  @see #setRecordType
	 */
@MetaData (size=2)
	public String getRecordType()
	{
		return this.recordType;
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
     *
     *
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
@MetaData (size=3)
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
     *
     *
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
@MetaData (size=10)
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
     *
     *
	 *	@return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
@MetaData (size=3)
	public String getAgentProfile()
	{
		return this.agentProfile;
	}	
	
	/**
	 *  Sets a new value to the compEffectiveDte property.
	 *	@param value New value for compEffectiveDte property.
	 *  @see #getCompEffectiveDte
	 */
	public void setCompEffectiveDte(Date value)
	{
		this.compEffectiveDte = value;
	}

	/**
	 *  Returns the current value of the compEffectiveDte property.
	 *	@return The value of the compEffectiveDte property.
	 *  @see #setCompEffectiveDte
	 */
	public Date getCompEffectiveDte()
	{
		return this.compEffectiveDte;
	}	
	
	/**
	 *  Sets a new value to the superiorAgentId property.
	 *	@param value New value for superiorAgentId property.
	 *  @see #getSuperiorAgentId
	 */
	public void setSuperiorAgentId(String value)
	{
		this.superiorAgentId = value;
	}

	/**
	 *  Returns the current value of the superiorAgentId property.
     *
     *
	 *	@return The value of the superiorAgentId property.
	 *  @see #setSuperiorAgentId
	 */
@MetaData (size=10)
	public String getSuperiorAgentId()
	{
		return this.superiorAgentId;
	}	
	
	/**
	 *  Sets a new value to the superiorAgtPro property.
	 *	@param value New value for superiorAgtPro property.
	 *  @see #getSuperiorAgtPro
	 */
	public void setSuperiorAgtPro(String value)
	{
		this.superiorAgtPro = value;
	}

	/**
	 *  Returns the current value of the superiorAgtPro property.
     *
     *
	 *	@return The value of the superiorAgtPro property.
	 *  @see #setSuperiorAgtPro
	 */
@MetaData (size=3)
	public String getSuperiorAgtPro()
	{
		return this.superiorAgtPro;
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
     *
     *
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
@MetaData (size=8)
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
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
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
     *
     *
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
@MetaData (size=26)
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
		buf.append("\nrecordType: ");
        buf.append(recordType);
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\ncompEffectiveDte: ");
        buf.append(compEffectiveDte);
		buf.append("\nsuperiorAgentId: ");
        buf.append(superiorAgentId);
		buf.append("\nsuperiorAgtPro: ");
        buf.append(superiorAgtPro);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
