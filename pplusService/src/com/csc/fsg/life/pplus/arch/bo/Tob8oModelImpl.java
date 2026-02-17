package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the TOB8O table.
**/
public class Tob8oModelImpl 
	extends BaseBusinessObject
	implements Tob8oModel
{

	private String companyCode;
	private String stateCode;
	private String variationCode1;
	private String variationCode2;
	private String planCode;
	private Date effectiveDate;
	private String userArea;
	private String licenseLloa1Code;
	private String licenseLloa2Code;
	private String licenseLloa3Code;
	private String licenseLloa4Code;
	private String licenseLloa5Code;
	private Integer businessCode;

	/**
	   Creates a new Tob8oModelImpl object.
	**/
	public Tob8oModelImpl()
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
	   Creates a new Tob8oModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Tob8oModelImpl(Tob8oModel model)
	{
		companyCode = model.getCompanyCode();
		stateCode = model.getStateCode();
		variationCode1 = model.getVariationCode1();
		variationCode2 = model.getVariationCode2();
		planCode = model.getPlanCode();
		effectiveDate = model.getEffectiveDate();
		userArea = model.getUserArea();
		licenseLloa1Code = model.getLicenseLloa1Code();
		licenseLloa2Code = model.getLicenseLloa2Code();
		licenseLloa3Code = model.getLicenseLloa3Code();
		licenseLloa4Code = model.getLicenseLloa4Code();
		licenseLloa5Code = model.getLicenseLloa5Code();
		businessCode = model.getBusinessCode();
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
	 *  Sets a new value to the variationCode1 property.
	 *	@param value New value for variationCode1 property.
	 *  @see #getVariationCode1
	 */
	public void setVariationCode1(String value)
	{
		this.variationCode1 = value;
	}

	/**
	 *  Returns the current value of the variationCode1 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode1 property.
	 *  @see #setVariationCode1
	 */
	public String getVariationCode1()
	{
		return this.variationCode1;
	}	
	
	/**
	 *  Sets a new value to the variationCode2 property.
	 *	@param value New value for variationCode2 property.
	 *  @see #getVariationCode2
	 */
	public void setVariationCode2(String value)
	{
		this.variationCode2 = value;
	}

	/**
	 *  Returns the current value of the variationCode2 property.
#renderdoc($columnData)
	 *	@return The value of the variationCode2 property.
	 *  @see #setVariationCode2
	 */
	public String getVariationCode2()
	{
		return this.variationCode2;
	}	
	
	/**
	 *  Sets a new value to the planCode property.
	 *	@param value New value for planCode property.
	 *  @see #getPlanCode
	 */
	public void setPlanCode(String value)
	{
		this.planCode = value;
	}

	/**
	 *  Returns the current value of the planCode property.
#renderdoc($columnData)
	 *	@return The value of the planCode property.
	 *  @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return this.planCode;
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
	 *  Sets a new value to the licenseLloa1Code property.
	 *	@param value New value for licenseLloa1Code property.
	 *  @see #getLicenseLloa1Code
	 */
	public void setLicenseLloa1Code(String value)
	{
		this.licenseLloa1Code = value;
	}

	/**
	 *  Returns the current value of the licenseLloa1Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseLloa1Code property.
	 *  @see #setLicenseLloa1Code
	 */
	public String getLicenseLloa1Code()
	{
		return this.licenseLloa1Code;
	}	
	
	/**
	 *  Sets a new value to the licenseLloa2Code property.
	 *	@param value New value for licenseLloa2Code property.
	 *  @see #getLicenseLloa2Code
	 */
	public void setLicenseLloa2Code(String value)
	{
		this.licenseLloa2Code = value;
	}

	/**
	 *  Returns the current value of the licenseLloa2Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseLloa2Code property.
	 *  @see #setLicenseLloa2Code
	 */
	public String getLicenseLloa2Code()
	{
		return this.licenseLloa2Code;
	}	
	
	/**
	 *  Sets a new value to the licenseLloa3Code property.
	 *	@param value New value for licenseLloa3Code property.
	 *  @see #getLicenseLloa3Code
	 */
	public void setLicenseLloa3Code(String value)
	{
		this.licenseLloa3Code = value;
	}

	/**
	 *  Returns the current value of the licenseLloa3Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseLloa3Code property.
	 *  @see #setLicenseLloa3Code
	 */
	public String getLicenseLloa3Code()
	{
		return this.licenseLloa3Code;
	}	
	
	/**
	 *  Sets a new value to the licenseLloa4Code property.
	 *	@param value New value for licenseLloa4Code property.
	 *  @see #getLicenseLloa4Code
	 */
	public void setLicenseLloa4Code(String value)
	{
		this.licenseLloa4Code = value;
	}

	/**
	 *  Returns the current value of the licenseLloa4Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseLloa4Code property.
	 *  @see #setLicenseLloa4Code
	 */
	public String getLicenseLloa4Code()
	{
		return this.licenseLloa4Code;
	}	
	
	/**
	 *  Sets a new value to the licenseLloa5Code property.
	 *	@param value New value for licenseLloa5Code property.
	 *  @see #getLicenseLloa5Code
	 */
	public void setLicenseLloa5Code(String value)
	{
		this.licenseLloa5Code = value;
	}

	/**
	 *  Returns the current value of the licenseLloa5Code property.
#renderdoc($columnData)
	 *	@return The value of the licenseLloa5Code property.
	 *  @see #setLicenseLloa5Code
	 */
	public String getLicenseLloa5Code()
	{
		return this.licenseLloa5Code;
	}	
	
	/**
	 *  Sets a new value to the businessCode property.
	 *	@param value New value for businessCode property.
	 *  @see #getBusinessCode
	 */
	public void setBusinessCode(Integer value)
	{
		this.businessCode = value;
	}

	/**
	 *  Returns the current value of the businessCode property.
#renderdoc($columnData)
	 *	@return The value of the businessCode property.
	 *  @see #setBusinessCode
	 */
	public Integer getBusinessCode()
	{
		return this.businessCode;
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
		buf.append("\nvariationCode1: ");
        buf.append(variationCode1);
		buf.append("\nvariationCode2: ");
        buf.append(variationCode2);
		buf.append("\nplanCode: ");
        buf.append(planCode);
		buf.append("\neffectiveDate: ");
        buf.append(effectiveDate);
		buf.append("\nuserArea: ");
        buf.append(userArea);
		buf.append("\nlicenseLloa1Code: ");
        buf.append(licenseLloa1Code);
		buf.append("\nlicenseLloa2Code: ");
        buf.append(licenseLloa2Code);
		buf.append("\nlicenseLloa3Code: ");
        buf.append(licenseLloa3Code);
		buf.append("\nlicenseLloa4Code: ");
        buf.append(licenseLloa4Code);
		buf.append("\nlicenseLloa5Code: ");
        buf.append(licenseLloa5Code);
		buf.append("\nbusinessCode: ");
        buf.append(businessCode);
        return buf.toString();
    }
}
