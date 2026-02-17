package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the APPTLOA table.
**/
public class ApptloaModelImpl 
	extends BaseBusinessObject
	implements ApptloaModel
{

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String stateCode;
	private String statCompanyCode;
	private String apptType;
	private String loaCode;
	private Date apptLoaTermDt;
	private Date apptLoaEffDt;
	private String apptLoaStatus;
	private String loaTermReason;
	private String lastChangeOper;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;
// SHK
	private Date loaRenewalDt;
// SHK
	
	/**
	   Creates a new ApptloaModelImpl object.
	**/
	public ApptloaModelImpl()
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
	   Creates a new ApptloaModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public ApptloaModelImpl(ApptloaModel model)
	{
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		stateCode = model.getStateCode();
		statCompanyCode = model.getStatCompanyCode();
		apptType = model.getApptType();
		loaCode = model.getLoaCode();
		apptLoaTermDt = model.getApptLoaTermDt();
		apptLoaEffDt = model.getApptLoaEffDt();
		apptLoaStatus = model.getApptLoaStatus();
		loaTermReason = model.getLoaTermReason();
		lastChangeOper = model.getLastChangeOper();
		lastChangeDte = model.getLastChangeDte();
		userArea = model.getUserArea();
		timeStamp = model.getTimeStamp();
	}

	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value)
	{
		this.mstrCompanyCode = value;
	}

	/**
	 *  Returns the current value of the mstrCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	public String getMstrCompanyCode()
	{
		return this.mstrCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the mstrAgentId property.
	 *	@param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value)
	{
		this.mstrAgentId = value;
	}

	/**
	 *  Returns the current value of the mstrAgentId property.
#renderdoc($columnData)
	 *	@return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	public String getMstrAgentId()
	{
		return this.mstrAgentId;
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
#renderdoc($columnData)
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
#renderdoc($columnData)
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
#renderdoc($columnData)
	 *	@return The value of the apptType property.
	 *  @see #setApptType
	 */
	public String getApptType()
	{
		return this.apptType;
	}	
	
	/**
	 *  Sets a new value to the loaCode property.
	 *	@param value New value for loaCode property.
	 *  @see #getLoaCode
	 */
	public void setLoaCode(String value)
	{
		this.loaCode = value;
	}

	/**
	 *  Returns the current value of the loaCode property.
#renderdoc($columnData)
	 *	@return The value of the loaCode property.
	 *  @see #setLoaCode
	 */
	public String getLoaCode()
	{
		return this.loaCode;
	}	
	
	/**
	 *  Sets a new value to the apptLoaTermDt property.
	 *	@param value New value for apptLoaTermDt property.
	 *  @see #getApptLoaTermDt
	 */
	public void setApptLoaTermDt(Date value)
	{
		this.apptLoaTermDt = value;
	}

	/**
	 *  Returns the current value of the apptLoaTermDt property.
#renderdoc($columnData)
	 *	@return The value of the apptLoaTermDt property.
	 *  @see #setApptLoaTermDt
	 */
	public Date getApptLoaTermDt()
	{
		return this.apptLoaTermDt;
	}	
	
	/**
	 *  Sets a new value to the apptLoaEffDt property.
	 *	@param value New value for apptLoaEffDt property.
	 *  @see #getApptLoaEffDt
	 */
	public void setApptLoaEffDt(Date value)
	{
		this.apptLoaEffDt = value;
	}

	/**
	 *  Returns the current value of the apptLoaEffDt property.
#renderdoc($columnData)
	 *	@return The value of the apptLoaEffDt property.
	 *  @see #setApptLoaEffDt
	 */
	public Date getApptLoaEffDt()
	{
		return this.apptLoaEffDt;
	}	
	
	/**
	 *  Sets a new value to the apptLoaStatus property.
	 *	@param value New value for apptLoaStatus property.
	 *  @see #getApptLoaStatus
	 */
	public void setApptLoaStatus(String value)
	{
		this.apptLoaStatus = value;
	}

	/**
	 *  Returns the current value of the apptLoaStatus property.
#renderdoc($columnData)
	 *	@return The value of the apptLoaStatus property.
	 *  @see #setApptLoaStatus
	 */
	public String getApptLoaStatus()
	{
		return this.apptLoaStatus;
	}	
	
	/**
	 *  Sets a new value to the loaTermReason property.
	 *	@param value New value for loaTermReason property.
	 *  @see #getLoaTermReason
	 */
	public void setLoaTermReason(String value)
	{
		this.loaTermReason = value;
	}

	/**
	 *  Returns the current value of the loaTermReason property.
#renderdoc($columnData)
	 *	@return The value of the loaTermReason property.
	 *  @see #setLoaTermReason
	 */
	public String getLoaTermReason()
	{
		return this.loaTermReason;
	}	
	
	/**
	 *  Sets a new value to the lastChangeOper property.
	 *	@param value New value for lastChangeOper property.
	 *  @see #getLastChangeOper
	 */
	public void setLastChangeOper(String value)
	{
		this.lastChangeOper = value;
	}

	/**
	 *  Returns the current value of the lastChangeOper property.
#renderdoc($columnData)
	 *	@return The value of the lastChangeOper property.
	 *  @see #setLastChangeOper
	 */
	public String getLastChangeOper()
	{
		return this.lastChangeOper;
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
#renderdoc($columnData)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
	}	
	
	/**
	 *  Sets a new value to the userArea property.
	 *	@param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String value)
	{
		this.userArea = value;
	}

	/**
	 *  Returns the current value of the userArea property.
#renderdoc($columnData)
	 *	@return The value of the userArea property.
	 *  @see #setUserArea
	 */
	public String getUserArea()
	{
		return this.userArea;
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
#renderdoc($columnData)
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
		buf.append("\nmstrCompanyCode: ");
        buf.append(mstrCompanyCode);
		buf.append("\nmstrAgentId: ");
        buf.append(mstrAgentId);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\nstatCompanyCode: ");
        buf.append(statCompanyCode);
		buf.append("\napptType: ");
        buf.append(apptType);
		buf.append("\nloaCode: ");
        buf.append(loaCode);
		buf.append("\napptLoaTermDt: ");
        buf.append(apptLoaTermDt);
		buf.append("\napptLoaEffDt: ");
        buf.append(apptLoaEffDt);
		buf.append("\napptLoaStatus: ");
        buf.append(apptLoaStatus);
		buf.append("\nloaTermReason: ");
        buf.append(loaTermReason);
		buf.append("\nlastChangeOper: ");
        buf.append(lastChangeOper);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
// SHK
		buf.append("\nloaRenewalDt: ");
        buf.append(loaRenewalDt);
// SHK
        return buf.toString();
    }
 // SHK
	public Date getLoaRenewalDt() {
		return this.loaRenewalDt;
	}
	public void setLoaRenewalDt(Date value) {
		this.loaRenewalDt = value;
	}
// SHK
}
