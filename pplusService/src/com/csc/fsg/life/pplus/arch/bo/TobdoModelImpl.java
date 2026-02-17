package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the TOBDO table.
**/
public class TobdoModelImpl 
	extends BaseBusinessObject
	implements TobdoModel
{

	private String companyCode;
	private String stateCode;
	private String payNameCode;
	private Date effectiveDate;
	private String userArea;
	private String plmaInd;
	private String apptReqmtsInd;
	private Integer licWindowsDays;
	private String valSeverity;

	/**
	   Creates a new TobdoModelImpl object.
	**/
	public TobdoModelImpl()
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
	   Creates a new TobdoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobdoModelImpl(TobdoModel model)
	{
		companyCode = model.getCompanyCode();
		stateCode = model.getStateCode();
		payNameCode = model.getPayNameCode();
		effectiveDate = model.getEffectiveDate();
		userArea = model.getUserArea();
		plmaInd = model.getPlmaInd();
		apptReqmtsInd = model.getApptReqmtsInd();
		licWindowsDays = model.getLicWindowsDays();
		valSeverity = model.getValSeverity();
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
#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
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
	 *  Sets a new value to the payNameCode property.
	 *	@param value New value for payNameCode property.
	 *  @see #getPayNameCode
	 */
	public void setPayNameCode(String value)
	{
		this.payNameCode = value;
	}

	/**
	 *  Returns the current value of the payNameCode property.
#renderdoc($columnData)
	 *	@return The value of the payNameCode property.
	 *  @see #setPayNameCode
	 */
	public String getPayNameCode()
	{
		return this.payNameCode;
	}	
	
	/**
	 *  Sets a new value to the effectiveDate property.
	 *	@param value New value for effectiveDate property.
	 *  @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 *  Returns the current value of the effectiveDate property.
#renderdoc($columnData)
	 *	@return The value of the effectiveDate property.
	 *  @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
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
	 *  Sets a new value to the plmaInd property.
	 *	@param value New value for plmaInd property.
	 *  @see #getPlmaInd
	 */
	public void setPlmaInd(String value)
	{
		this.plmaInd = value;
	}

	/**
	 *  Returns the current value of the plmaInd property.
#renderdoc($columnData)
	 *	@return The value of the plmaInd property.
	 *  @see #setPlmaInd
	 */
	public String getPlmaInd()
	{
		return this.plmaInd;
	}	
	
	/**
	 *  Sets a new value to the apptReqmtsInd property.
	 *	@param value New value for apptReqmtsInd property.
	 *  @see #getApptReqmtsInd
	 */
	public void setApptReqmtsInd(String value)
	{
		this.apptReqmtsInd = value;
	}

	/**
	 *  Returns the current value of the apptReqmtsInd property.
#renderdoc($columnData)
	 *	@return The value of the apptReqmtsInd property.
	 *  @see #setApptReqmtsInd
	 */
	public String getApptReqmtsInd()
	{
		return this.apptReqmtsInd;
	}	
	
	/**
	 *  Sets a new value to the licWindowsDays property.
	 *	@param value New value for licWindowsDays property.
	 *  @see #getLicWindowsDays
	 */
	public void setLicWindowsDays(Integer value)
	{
		this.licWindowsDays = value;
	}

	/**
	 *  Returns the current value of the licWindowsDays property.
#renderdoc($columnData)
	 *	@return The value of the licWindowsDays property.
	 *  @see #setLicWindowsDays
	 */
	public Integer getLicWindowsDays()
	{
		return this.licWindowsDays;
	}	
	
	/**
	 *  Sets a new value to the valSeverity property.
	 *	@param value New value for valSeverity property.
	 *  @see #getValSeverity
	 */
	public void setValSeverity(String value)
	{
		this.valSeverity = value;
	}

	/**
	 *  Returns the current value of the valSeverity property.
#renderdoc($columnData)
	 *	@return The value of the valSeverity property.
	 *  @see #setValSeverity
	 */
	public String getValSeverity()
	{
		return this.valSeverity;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\npayNameCode: ");
        buf.append(payNameCode);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\nplmaInd: ");
        buf.append(plmaInd);
		buf.append("\napptReqmtsInd: ");
        buf.append(apptReqmtsInd);
		buf.append("\nlicWindowsDays: ");
        buf.append(licWindowsDays);
		buf.append("\nvalSeverity: ");
        buf.append(valSeverity);
        return buf.toString();
    }
}
