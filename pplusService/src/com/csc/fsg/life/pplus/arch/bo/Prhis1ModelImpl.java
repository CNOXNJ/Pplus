package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the PRHIS1 table.
**/
public class Prhis1ModelImpl 
	extends BaseBusinessObject
	implements Prhis1Model
{

	private String companyCode;
	private String productOrGroup;
	private String planCode;
	private Integer groupPriority;
	private String prodGroup;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Timestamp timeStamp;

	/**
	   Creates a new Prhis1ModelImpl object.
	**/
	public Prhis1ModelImpl()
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
	   Creates a new Prhis1ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Prhis1ModelImpl(Prhis1Model model)
	{
		companyCode = model.getCompanyCode();
		productOrGroup = model.getProductOrGroup();
		planCode = model.getPlanCode();
		groupPriority = model.getGroupPriority();
		prodGroup = model.getProdGroup();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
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
	 *  Sets a new value to the productOrGroup property.
	 *	@param value New value for productOrGroup property.
	 *  @see #getProductOrGroup
	 */
	public void setProductOrGroup(String value)
	{
		this.productOrGroup = value;
	}

	/**
	 *  Returns the current value of the productOrGroup property.
     *
     *
	 *	@return The value of the productOrGroup property.
	 *  @see #setProductOrGroup
	 */
@MetaData (size=8)
	public String getProductOrGroup()
	{
		return this.productOrGroup;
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
     *
     *
	 *	@return The value of the planCode property.
	 *  @see #setPlanCode
	 */
@MetaData (size=6)
	public String getPlanCode()
	{
		return this.planCode;
	}	
	
	/**
	 *  Sets a new value to the groupPriority property.
	 *	@param value New value for groupPriority property.
	 *  @see #getGroupPriority
	 */
	public void setGroupPriority(Integer value)
	{
		this.groupPriority = value;
	}

	/**
	 *  Returns the current value of the groupPriority property.
     *
     *
	 *	@return The value of the groupPriority property.
	 *  @see #setGroupPriority
	 */
@MetaData (size=11)
	public Integer getGroupPriority()
	{
		return this.groupPriority;
	}	
	
	/**
	 *  Sets a new value to the prodGroup property.
	 *	@param value New value for prodGroup property.
	 *  @see #getProdGroup
	 */
	public void setProdGroup(String value)
	{
		this.prodGroup = value;
	}

	/**
	 *  Returns the current value of the prodGroup property.
     *
     *
	 *	@return The value of the prodGroup property.
	 *  @see #setProdGroup
	 */
@MetaData (size=8)
	public String getProdGroup()
	{
		return this.prodGroup;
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
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nproductOrGroup: ");
        buf.append(productOrGroup);
		buf.append("\nplanCode: ");
        buf.append(planCode);
		buf.append("\ngroupPriority: ");
        buf.append(groupPriority);
		buf.append("\nprodGroup: ");
        buf.append(prodGroup);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
