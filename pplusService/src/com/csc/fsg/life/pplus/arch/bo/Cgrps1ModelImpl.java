package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the CGRPS1 table.
**/
public class Cgrps1ModelImpl 
	extends BaseBusinessObject
	implements Cgrps1Model
{

	private String companyCode;
	private String compElement;
	private Integer groupPriority;
	private String distGroup;
	private Date lastChangeDte;
	private String lastChgOperator;
	private Timestamp timeStamp;

	/**
	   Creates a new Cgrps1ModelImpl object.
	**/
	public Cgrps1ModelImpl()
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
	   Creates a new Cgrps1ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Cgrps1ModelImpl(Cgrps1Model model)
	{
		companyCode = model.getCompanyCode();
		compElement = model.getCompElement();
		groupPriority = model.getGroupPriority();
		distGroup = model.getDistGroup();
		lastChangeDte = model.getLastChangeDte();
		lastChgOperator = model.getLastChgOperator();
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
	 *  Sets a new value to the compElement property.
	 *	@param value New value for compElement property.
	 *  @see #getCompElement
	 */
	public void setCompElement(String value)
	{
		this.compElement = value;
	}

	/**
	 *  Returns the current value of the compElement property.
     *
     *
	 *	@return The value of the compElement property.
	 *  @see #setCompElement
	 */
@MetaData (size=6)
	public String getCompElement()
	{
		return this.compElement;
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
	 *  Sets a new value to the distGroup property.
	 *	@param value New value for distGroup property.
	 *  @see #getDistGroup
	 */
	public void setDistGroup(String value)
	{
		this.distGroup = value;
	}

	/**
	 *  Returns the current value of the distGroup property.
     *
     *
	 *	@return The value of the distGroup property.
	 *  @see #setDistGroup
	 */
@MetaData (size=6)
	public String getDistGroup()
	{
		return this.distGroup;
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
		buf.append("\ncompElement: ");
        buf.append(compElement);
		buf.append("\ngroupPriority: ");
        buf.append(groupPriority);
		buf.append("\ndistGroup: ");
        buf.append(distGroup);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
