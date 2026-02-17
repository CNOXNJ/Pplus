package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the POLHIST_ASSET_BASED_COMM table.
**/
public class Polhist_asset_based_commModelImpl 
	extends BaseBusinessObject
	implements Polhist_asset_based_commModel
{

	private String companyCode;
	private String policyNumber;
	private Integer fileCode;
	private Double priorAccountValue;
	private Double currentAccountValue;
	private Double totalPolicyCommissions;
	private String statutoryCompanyCode;
	private String planCode;
	private String lineOfBusinessCode;
	private Date lastFinActivityDate;
	private String abcValuationMethod;
	private Integer abcValuationFrequency;
	private Date lastValuationDate;
	private Date nextValuationDate;
	private Integer waitingPeriod;
	private Double minimumAssetValue;
	private String commissionIndicator;

	/**
	   Creates a new Polhist_asset_based_commModelImpl object.
	**/
	public Polhist_asset_based_commModelImpl()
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
	   Creates a new Polhist_asset_based_commModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Polhist_asset_based_commModelImpl(Polhist_asset_based_commModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		fileCode = model.getFileCode();
		priorAccountValue = model.getPriorAccountValue();
		currentAccountValue = model.getCurrentAccountValue();
		totalPolicyCommissions = model.getTotalPolicyCommissions();
		statutoryCompanyCode = model.getStatutoryCompanyCode();
		planCode = model.getPlanCode();
		lineOfBusinessCode = model.getLineOfBusinessCode();
		lastFinActivityDate = model.getLastFinActivityDate();
		abcValuationMethod = model.getAbcValuationMethod();
		abcValuationFrequency = model.getAbcValuationFrequency();
		lastValuationDate = model.getLastValuationDate();
		nextValuationDate = model.getNextValuationDate();
		waitingPeriod = model.getWaitingPeriod();
		minimumAssetValue = model.getMinimumAssetValue();
		commissionIndicator = model.getCommissionIndicator();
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
	 *  Sets a new value to the policyNumber property.
	 *	@param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value)
	{
		this.policyNumber = value;
	}

	/**
	 *  Returns the current value of the policyNumber property.
#renderdoc($columnData)
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return this.policyNumber;
	}	
	
	/**
	 *  Sets a new value to the fileCode property.
	 *	@param value New value for fileCode property.
	 *  @see #getFileCode
	 */
	public void setFileCode(Integer value)
	{
		this.fileCode = value;
	}

	/**
	 *  Returns the current value of the fileCode property.
#renderdoc($columnData)
	 *	@return The value of the fileCode property.
	 *  @see #setFileCode
	 */
	public Integer getFileCode()
	{
		return this.fileCode;
	}	
	
	/**
	 *  Sets a new value to the priorAccountValue property.
	 *	@param value New value for priorAccountValue property.
	 *  @see #getPriorAccountValue
	 */
	public void setPriorAccountValue(Double value)
	{
		this.priorAccountValue = value;
	}

	/**
	 *  Returns the current value of the priorAccountValue property.
#renderdoc($columnData)
	 *	@return The value of the priorAccountValue property.
	 *  @see #setPriorAccountValue
	 */
	public Double getPriorAccountValue()
	{
		return this.priorAccountValue;
	}	
	
	/**
	 *  Sets a new value to the currentAccountValue property.
	 *	@param value New value for currentAccountValue property.
	 *  @see #getCurrentAccountValue
	 */
	public void setCurrentAccountValue(Double value)
	{
		this.currentAccountValue = value;
	}

	/**
	 *  Returns the current value of the currentAccountValue property.
#renderdoc($columnData)
	 *	@return The value of the currentAccountValue property.
	 *  @see #setCurrentAccountValue
	 */
	public Double getCurrentAccountValue()
	{
		return this.currentAccountValue;
	}	
	
	/**
	 *  Sets a new value to the totalPolicyCommissions property.
	 *	@param value New value for totalPolicyCommissions property.
	 *  @see #getTotalPolicyCommissions
	 */
	public void setTotalPolicyCommissions(Double value)
	{
		this.totalPolicyCommissions = value;
	}

	/**
	 *  Returns the current value of the totalPolicyCommissions property.
#renderdoc($columnData)
	 *	@return The value of the totalPolicyCommissions property.
	 *  @see #setTotalPolicyCommissions
	 */
	public Double getTotalPolicyCommissions()
	{
		return this.totalPolicyCommissions;
	}	
	
	/**
	 *  Sets a new value to the statutoryCompanyCode property.
	 *	@param value New value for statutoryCompanyCode property.
	 *  @see #getStatutoryCompanyCode
	 */
	public void setStatutoryCompanyCode(String value)
	{
		this.statutoryCompanyCode = value;
	}

	/**
	 *  Returns the current value of the statutoryCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the statutoryCompanyCode property.
	 *  @see #setStatutoryCompanyCode
	 */
	public String getStatutoryCompanyCode()
	{
		return this.statutoryCompanyCode;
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
	 *  Sets a new value to the lineOfBusinessCode property.
	 *	@param value New value for lineOfBusinessCode property.
	 *  @see #getLineOfBusinessCode
	 */
	public void setLineOfBusinessCode(String value)
	{
		this.lineOfBusinessCode = value;
	}

	/**
	 *  Returns the current value of the lineOfBusinessCode property.
#renderdoc($columnData)
	 *	@return The value of the lineOfBusinessCode property.
	 *  @see #setLineOfBusinessCode
	 */
	public String getLineOfBusinessCode()
	{
		return this.lineOfBusinessCode;
	}	
	
	/**
	 *  Sets a new value to the lastFinActivityDate property.
	 *	@param value New value for lastFinActivityDate property.
	 *  @see #getLastFinActivityDate
	 */
	public void setLastFinActivityDate(Date value)
	{
		this.lastFinActivityDate = value;
	}

	/**
	 *  Returns the current value of the lastFinActivityDate property.
#renderdoc($columnData)
	 *	@return The value of the lastFinActivityDate property.
	 *  @see #setLastFinActivityDate
	 */
	public Date getLastFinActivityDate()
	{
		return this.lastFinActivityDate;
	}	
	
	/**
	 *  Sets a new value to the abcValuationMethod property.
	 *	@param value New value for abcValuationMethod property.
	 *  @see #getAbcValuationMethod
	 */
	public void setAbcValuationMethod(String value)
	{
		this.abcValuationMethod = value;
	}

	/**
	 *  Returns the current value of the abcValuationMethod property.
#renderdoc($columnData)
	 *	@return The value of the abcValuationMethod property.
	 *  @see #setAbcValuationMethod
	 */
	public String getAbcValuationMethod()
	{
		return this.abcValuationMethod;
	}	
	
	/**
	 *  Sets a new value to the abcValuationFrequency property.
	 *	@param value New value for abcValuationFrequency property.
	 *  @see #getAbcValuationFrequency
	 */
	public void setAbcValuationFrequency(Integer value)
	{
		this.abcValuationFrequency = value;
	}

	/**
	 *  Returns the current value of the abcValuationFrequency property.
#renderdoc($columnData)
	 *	@return The value of the abcValuationFrequency property.
	 *  @see #setAbcValuationFrequency
	 */
	public Integer getAbcValuationFrequency()
	{
		return this.abcValuationFrequency;
	}	
	
	/**
	 *  Sets a new value to the lastValuationDate property.
	 *	@param value New value for lastValuationDate property.
	 *  @see #getLastValuationDate
	 */
	public void setLastValuationDate(Date value)
	{
		this.lastValuationDate = value;
	}

	/**
	 *  Returns the current value of the lastValuationDate property.
#renderdoc($columnData)
	 *	@return The value of the lastValuationDate property.
	 *  @see #setLastValuationDate
	 */
	public Date getLastValuationDate()
	{
		return this.lastValuationDate;
	}	
	
	/**
	 *  Sets a new value to the nextValuationDate property.
	 *	@param value New value for nextValuationDate property.
	 *  @see #getNextValuationDate
	 */
	public void setNextValuationDate(Date value)
	{
		this.nextValuationDate = value;
	}

	/**
	 *  Returns the current value of the nextValuationDate property.
#renderdoc($columnData)
	 *	@return The value of the nextValuationDate property.
	 *  @see #setNextValuationDate
	 */
	public Date getNextValuationDate()
	{
		return this.nextValuationDate;
	}	
	
	/**
	 *  Sets a new value to the waitingPeriod property.
	 *	@param value New value for waitingPeriod property.
	 *  @see #getWaitingPeriod
	 */
	public void setWaitingPeriod(Integer value)
	{
		this.waitingPeriod = value;
	}

	/**
	 *  Returns the current value of the waitingPeriod property.
#renderdoc($columnData)
	 *	@return The value of the waitingPeriod property.
	 *  @see #setWaitingPeriod
	 */
	public Integer getWaitingPeriod()
	{
		return this.waitingPeriod;
	}	
	
	/**
	 *  Sets a new value to the minimumAssetValue property.
	 *	@param value New value for minimumAssetValue property.
	 *  @see #getMinimumAssetValue
	 */
	public void setMinimumAssetValue(Double value)
	{
		this.minimumAssetValue = value;
	}

	/**
	 *  Returns the current value of the minimumAssetValue property.
#renderdoc($columnData)
	 *	@return The value of the minimumAssetValue property.
	 *  @see #setMinimumAssetValue
	 */
	public Double getMinimumAssetValue()
	{
		return this.minimumAssetValue;
	}	
	
	/**
	 *  Sets a new value to the commissionIndicator property.
	 *	@param value New value for commissionIndicator property.
	 *  @see #getCommissionIndicator
	 */
	public void setCommissionIndicator(String value)
	{
		this.commissionIndicator = value;
	}

	/**
	 *  Returns the current value of the commissionIndicator property.
#renderdoc($columnData)
	 *	@return The value of the commissionIndicator property.
	 *  @see #setCommissionIndicator
	 */
	public String getCommissionIndicator()
	{
		return this.commissionIndicator;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\npolicyNumber: ");
        buf.append(policyNumber);
		buf.append("\nfileCode: ");
        buf.append(fileCode);
		buf.append("\npriorAccountValue: ");
        buf.append(priorAccountValue);
		buf.append("\ncurrentAccountValue: ");
        buf.append(currentAccountValue);
		buf.append("\ntotalPolicyCommissions: ");
        buf.append(totalPolicyCommissions);
		buf.append("\nstatutoryCompanyCode: ");
        buf.append(statutoryCompanyCode);
		buf.append("\nplanCode: ");
        buf.append(planCode);
		buf.append("\nlineOfBusinessCode: ");
        buf.append(lineOfBusinessCode);
		buf.append("\nlastFinActivityDate: ");
        buf.append(lastFinActivityDate);
		buf.append("\nabcValuationMethod: ");
        buf.append(abcValuationMethod);
		buf.append("\nabcValuationFrequency: ");
        buf.append(abcValuationFrequency);
		buf.append("\nlastValuationDate: ");
        buf.append(lastValuationDate);
		buf.append("\nnextValuationDate: ");
        buf.append(nextValuationDate);
		buf.append("\nwaitingPeriod: ");
        buf.append(waitingPeriod);
		buf.append("\nminimumAssetValue: ");
        buf.append(minimumAssetValue);
		buf.append("\ncommissionIndicator: ");
        buf.append(commissionIndicator);
        return buf.toString();
    }
}
