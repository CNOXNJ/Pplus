package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the LICLOA table.
**/
public class LicloaModelImpl 
	extends BaseBusinessObject
	implements LicloaModel
{

	private String mstrCompanyCode;
	private String mstrAgentId;
	private String stateCode;
	private String licenseType;
	private Date licLoaEffDt;
	private String licenseLoa;
	private Date licLoaTermDt;
	private String lastChangeOper;
	private Date lastChangeDte;
	private String licenseLoaStatus;
	private String termLoaReason;
	private String userArea;
	private Timestamp timeStamp;

	/**
	   Creates a new LicloaModelImpl object.
	**/
	public LicloaModelImpl()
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
	   Creates a new LicloaModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public LicloaModelImpl(LicloaModel model)
	{
		mstrCompanyCode = model.getMstrCompanyCode();
		mstrAgentId = model.getMstrAgentId();
		stateCode = model.getStateCode();
		licenseType = model.getLicenseType();
		licLoaEffDt = model.getLicLoaEffDt();
		licenseLoa = model.getLicenseLoa();
		licLoaTermDt = model.getLicLoaTermDt();
		lastChangeOper = model.getLastChangeOper();
		lastChangeDte = model.getLastChangeDte();
		licenseLoaStatus = model.getLicenseLoaStatus();
		termLoaReason = model.getTermLoaReason();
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
	 *  Sets a new value to the licenseType property.
	 *	@param value New value for licenseType property.
	 *  @see #getLicenseType
	 */
	public void setLicenseType(String value)
	{
		this.licenseType = value;
	}

	/**
	 *  Returns the current value of the licenseType property.
#renderdoc($columnData)
	 *	@return The value of the licenseType property.
	 *  @see #setLicenseType
	 */
	public String getLicenseType()
	{
		return this.licenseType;
	}	
	
	/**
	 *  Sets a new value to the licLoaEffDt property.
	 *	@param value New value for licLoaEffDt property.
	 *  @see #getLicLoaEffDt
	 */
	public void setLicLoaEffDt(Date value)
	{
		this.licLoaEffDt = value;
	}

	/**
	 *  Returns the current value of the licLoaEffDt property.
#renderdoc($columnData)
	 *	@return The value of the licLoaEffDt property.
	 *  @see #setLicLoaEffDt
	 */
	public Date getLicLoaEffDt()
	{
		return this.licLoaEffDt;
	}	
	
	/**
	 *  Sets a new value to the licenseLoa property.
	 *	@param value New value for licenseLoa property.
	 *  @see #getLicenseLoa
	 */
	public void setLicenseLoa(String value)
	{
		this.licenseLoa = value;
	}

	/**
	 *  Returns the current value of the licenseLoa property.
#renderdoc($columnData)
	 *	@return The value of the licenseLoa property.
	 *  @see #setLicenseLoa
	 */
	public String getLicenseLoa()
	{
		return this.licenseLoa;
	}	
	
	/**
	 *  Sets a new value to the licLoaTermDt property.
	 *	@param value New value for licLoaTermDt property.
	 *  @see #getLicLoaTermDt
	 */
	public void setLicLoaTermDt(Date value)
	{
		this.licLoaTermDt = value;
	}

	/**
	 *  Returns the current value of the licLoaTermDt property.
#renderdoc($columnData)
	 *	@return The value of the licLoaTermDt property.
	 *  @see #setLicLoaTermDt
	 */
	public Date getLicLoaTermDt()
	{
		return this.licLoaTermDt;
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
	 *  Sets a new value to the licenseLoaStatus property.
	 *	@param value New value for licenseLoaStatus property.
	 *  @see #getLicenseLoaStatus
	 */
	public void setLicenseLoaStatus(String value)
	{
		this.licenseLoaStatus = value;
	}

	/**
	 *  Returns the current value of the licenseLoaStatus property.
#renderdoc($columnData)
	 *	@return The value of the licenseLoaStatus property.
	 *  @see #setLicenseLoaStatus
	 */
	public String getLicenseLoaStatus()
	{
		return this.licenseLoaStatus;
	}	
	
	/**
	 *  Sets a new value to the termLoaReason property.
	 *	@param value New value for termLoaReason property.
	 *  @see #getTermLoaReason
	 */
	public void setTermLoaReason(String value)
	{
		this.termLoaReason = value;
	}

	/**
	 *  Returns the current value of the termLoaReason property.
#renderdoc($columnData)
	 *	@return The value of the termLoaReason property.
	 *  @see #setTermLoaReason
	 */
	public String getTermLoaReason()
	{
		return this.termLoaReason;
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
		buf.append("\nlicenseType: ");
        buf.append(licenseType);
		buf.append("\nlicLoaEffDt: ");
        buf.append(licLoaEffDt);
		buf.append("\nlicenseLoa: ");
        buf.append(licenseLoa);
		buf.append("\nlicLoaTermDt: ");
        buf.append(licLoaTermDt);
		buf.append("\nlastChangeOper: ");
        buf.append(lastChangeOper);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nlicenseLoaStatus: ");
        buf.append(licenseLoaStatus);
		buf.append("\ntermLoaReason: ");
        buf.append(termLoaReason);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
