package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the TOBFO table.
**/
public class TobfoModelImpl 
	extends BaseBusinessObject
	implements TobfoModel
{

	private String companyCode;
	private String stateCode;
	private String tableSubset;
	private Date effectiveDate;
	private String licenseLoa;

	/**
	   Creates a new TobfoModelImpl object.
	**/
	public TobfoModelImpl()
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
	   Creates a new TobfoModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public TobfoModelImpl(TobfoModel model)
	{
		companyCode = model.getCompanyCode();
		stateCode = model.getStateCode();
		tableSubset = model.getTableSubset();
		effectiveDate = model.getEffectiveDate();
		licenseLoa = model.getLicenseLoa();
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
	 *  Sets a new value to the tableSubset property.
	 *	@param value New value for tableSubset property.
	 *  @see #getTableSubset
	 */
	public void setTableSubset(String value)
	{
		this.tableSubset = value;
	}

	/**
	 *  Returns the current value of the tableSubset property.
#renderdoc($columnData)
	 *	@return The value of the tableSubset property.
	 *  @see #setTableSubset
	 */
	public String getTableSubset()
	{
		return this.tableSubset;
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
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nstateCode: ");
        buf.append(stateCode);
		buf.append("\ntableSubset: ");
        buf.append(tableSubset);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nlicenseLoa: ");
        buf.append(licenseLoa);
        return buf.toString();
    }
}
