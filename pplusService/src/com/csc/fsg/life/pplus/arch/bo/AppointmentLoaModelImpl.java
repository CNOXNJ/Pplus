package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

public class AppointmentLoaModelImpl extends BaseBusinessObject
implements AppointmentLoaModel{

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String statCompanyCode;
	private String stateCode;
	private String apptType;
	private String corporateAgentId;
	

	private String lastChgOperator;
	private Date lastChangeDte;
	private String userArea;
	private Timestamp timeStamp;
	
	private String loaCode;
	private Date apptLoaTermDate;
	private Date apptLoaEffDate;
	private String apptLoaStatus;
	private String loaTermReason;
	private String lastChangeOper;
	private Date loaLastChangeDte;
	private String loaUserArea;
	private Timestamp loaTimeStamp;
// SHK
	private Date loaRenewalDt;
// SHK

	/**
	   Creates a new LicenseModelImpl object.
	**/
	public AppointmentLoaModelImpl()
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
	   Creates a new LicenseModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AppointmentLoaModelImpl(AppointmentLoaModel model)
	{
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		stateCode = model.getStateCode();
		apptType = model.getApptType();
		statCompanyCode=model.getStatCompanyCode();
		corporateAgentId = model.getCorporateAgentId();
		
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		userArea = model.getUserArea();
		timeStamp = model.getTimeStamp();
		
		apptLoaEffDate = model.getApptLoaEffDate();
		loaCode = model.getLoaCode();
		apptLoaTermDate = model.getApptLoaTermDate();
		lastChangeOper = model.getLastChangeOper();
		lastChangeDte = model.getLoaLastChangeDte();
		apptLoaStatus = model.getApptLoaStatus();
		loaTermReason = model.getLoaTermReason();
		userArea = model.getLoaUserArea();
		timeStamp = model.getLoaTimeStamp();
	}
	
	
	/**
	 *  Returns the current value of the mstrCompanyCode property.
		#renderdoc($columnData)
	 *	@return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	public String getMstrCompanyCode() {
		return mstrCompanyCode;
	}
	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String mstrCompanyCode) {
		this.mstrCompanyCode = mstrCompanyCode;
	}
	
	/**
	 *  Returns the current value of the mstrAgentId property.
		#renderdoc($columnData)
	 *	@return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	public String getMstrAgentId() {
		return mstrAgentId;
	}
	
	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrAgentId(String mstrAgentId) {
		this.mstrAgentId = mstrAgentId;
	}

	
	/**
	 *  Returns the current value of the statCompanyCode property.
		#renderdoc($columnData)
	 *	@return The value of the statCompanyCode property.
	 *  @see #setStatCompanyCode
	 */
	public String getStatCompanyCode() {
		return statCompanyCode;
	}

	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setStatCompanyCode(String statCompanyCode) {
		this.statCompanyCode = statCompanyCode;
	}

	/**
	 *  Returns the current value of the stateCode property.
		#renderdoc($columnData)
	 *	@return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	public String getStateCode() {
		return stateCode;
	}

	/**
	 *  Sets a new value to the stateCode property.
	 *	@param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	/**
	 *  Returns the current value of the apptType property.
		#renderdoc($columnData)
	 *	@return The value of the apptType property.
	 *  @see #setApptType
	 */
	public String getApptType() {
		return apptType;
	}

	/**
	 *  Sets a new value to the apptType property.
	 *	@param value New value for apptType property.
	 *  @see #getApptType
	 */
	public void setApptType(String apptType) {
		this.apptType = apptType;
	}

	/**
	 *  Returns the current value of the corporateAgentId property.
		#renderdoc($columnData)
	 *	@return The value of the corporateAgentId property.
	 *  @see #setCorporateAgentId
	 */
	public String getCorporateAgentId() {
		return corporateAgentId;
	}

	/**
	 *  Sets a new value to the corporateAgentId property.
	 *	@param value New value for corporateAgentId property.
	 *  @see #getCorporateAgentId
	 */
	public void setCorporateAgentId(String corporateAgentId) {
		this.corporateAgentId = corporateAgentId;
	}

	/**
	 *  Returns the current value of the lastChgOperator property.
		#renderdoc($columnData)
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	public String getLastChgOperator() {
		return lastChgOperator;
	}

	/**
	 *  Sets a new value to the lastChgOperator property.
	 *	@param value New value for lastChgOperator property.
	 *  @see #lastChgOperator
	 */
	public void setLastChgOperator(String lastChgOperator) {
		this.lastChgOperator = lastChgOperator;
	}

	/**
	 *  Returns the current value of the lastChangeDte property.
		#renderdoc($columnData)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte() {
		return lastChangeDte;
	}

	/**
	 *  Sets a new value to the lastChangeDte property.
	 *	@param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date lastChangeDte) {
		this.lastChangeDte = lastChangeDte;
	}

	/**
	 *  Returns the current value of the userArea property.
		#renderdoc($columnData)
	 *	@return The value of the userArea property.
	 *  @see #setUserArea
	 */
	public String getUserArea() {
		return userArea;
	}

	/**
	 *  Sets a new value to the userArea property.
	 *	@param value New value for userArea property.
	 *  @see #getUserArea
	 */
	public void setUserArea(String userArea) {
		this.userArea = userArea;
	}

	/**
	 *  Returns the current value of the timeStamp property.
		#renderdoc($columnData)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp() {
		return timeStamp;
	}

	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp timeStamp) {
		this.timeStamp = timeStamp;
	}

	/**
	 *  Returns the current value of the loaCode property.
		#renderdoc($columnData)
	 *	@return The value of the loaCode property.
	 *  @see #setlLoaCode
	 */
	public String getLoaCode() {
		return loaCode;
	}

	/**
	 *  Sets a new value to the loaCode property.
	 *	@param value New value for loaCode property.
	 *  @see #getLoaCode
	 */
	public void setLoaCode(String loaCode) {
		this.loaCode = loaCode;
	}

	/**
	 *  Returns the current value of the apptLoaTermDate property.
		#renderdoc($columnData)
	 *	@return The value of the apptLoaTermDate property.
	 *  @see #setApptLoaTermDate
	 */
	public Date getApptLoaTermDate() {
		return apptLoaTermDate;
	}

	/**
	 *  Sets a new value to the apptLoaTermDate property.
	 *	@param value New value for apptLoaTermDate property.
	 *  @see #getApptLoaTermDate
	 */
	public void setApptLoaTermDate(Date apptLoaTermDate) {
		this.apptLoaTermDate = apptLoaTermDate;
	}

	/**
	 *  Returns the current value of the apptLoaEffDate property.
		#renderdoc($columnData)
	 *	@return The value of the apptLoaEffDate property.
	 *  @see #setApptLoaEffDate
	 */
	public Date getApptLoaEffDate() {
		return apptLoaEffDate;
	}

	/**
	 *  Sets a new value to the apptLoaEffDate property.
	 *	@param value New value for apptLoaEffDate property.
	 *  @see #getApptLoaEffDate
	 */
	public void setApptLoaEffDate(Date apptLoaEffDate) {
		this.apptLoaEffDate = apptLoaEffDate;
	}

	/**
	 *  Returns the current value of the apptLoaStatus property.
		#renderdoc($columnData)
	 *	@return The value of the apptLoaStatus property.
	 *  @see #setApptLoaStatus
	 */
	public String getApptLoaStatus() {
		return apptLoaStatus;
	}

	/**
	 *  Sets a new value to the apptLoaStatus property.
	 *	@param value New value for apptLoaStatus property.
	 *  @see #getApptLoaStatus
	 */
	public void setApptLoaStatus(String apptLoaStatus) {
		this.apptLoaStatus = apptLoaStatus;
	}

	/**
	 *  Returns the current value of the loaTermReason property.
		#renderdoc($columnData)
	 *	@return The value of the loaTermReason property.
	 *  @see #setLoaTermReason
	 */
	public String getLoaTermReason() {
		return loaTermReason;
	}

	/**
	 *  Sets a new value to the loaTermReason property.
	 *	@param value New value for loaTermReason property.
	 *  @see #getLoaTermReason
	 */
	public void setLoaTermReason(String loaTermReason) {
		this.loaTermReason = loaTermReason;
	}

	/**
	 *  Returns the current value of the lastChangeOper property.
		#renderdoc($columnData)
	 *	@return The value of the lastChangeOper property.
	 *  @see #setLastChangeOper
	 */
	public String getLastChangeOper() {
		return lastChangeOper;
	}

	/**
	 *  Sets a new value to the lastChangeOper property.
	 *	@param value New value for lastChangeOper property.
	 *  @see #getLastChangeOper
	 */
	public void setLastChangeOper(String lastChangeOper) {
		this.lastChangeOper = lastChangeOper;
	}

	/**
	 *  Returns the current value of the loaLastChangeDte property.
		#renderdoc($columnData)
	 *	@return The value of the loaLastChangeDte property.
	 *  @see #setLoaLastChangeDte
	 */
	public Date getLoaLastChangeDte() {
		return loaLastChangeDte;
	}

	/**
	 *  Sets a new value to the loaLastChangeDte property.
	 *	@param value New value for loaLastChangeDte property.
	 *  @see #getLoaLastChangeDte
	 */
	public void setLoaLastChangeDte(Date loaLastChangeDte) {
		this.loaLastChangeDte = loaLastChangeDte;
	}

	/**
	 *  Returns the current value of the loaUserArea property.
		#renderdoc($columnData)
	 *	@return The value of the loaUserArea property.
	 *  @see #setLoaUserArea
	 */
	public String getLoaUserArea() {
		return loaUserArea;
	}

	/**
	 *  Sets a new value to the loaUserArea property.
	 *	@param value New value for loaUserArea property.
	 *  @see #getLoaUserArea
	 */
	public void setLoaUserArea(String loaUserArea) {
		this.loaUserArea = loaUserArea;
	}

	/**
	 *  Returns the current value of the loaTimeStamp property.
		#renderdoc($columnData)
	 *	@return The value of the loaTimeStamp property.
	 *  @see #setLoaTimeStamp
	 */
	public Timestamp getLoaTimeStamp() {
		return loaTimeStamp;
	}

	/**
	 *  Sets a new value to the loaTimeStamp property.
	 *	@param value New value for loaTimeStamp property.
	 *  @see #getLoaTimeStamp
	 */
	public void setLoaTimeStamp(Timestamp loaTimeStamp) {
		this.loaTimeStamp = loaTimeStamp;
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
