package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the PRHI table.
**/
public class PrhiModelImpl 
	extends BaseBusinessObject
	implements PrhiModel
{

	private String companyCode;
	private String productOrGroup;
	private String planCode;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String prodOrGrpDsc;
	private String detailGroupInd;
	private Timestamp timeStamp;

	/**
	   Creates a new PrhiModelImpl object.
	**/
	public PrhiModelImpl()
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
	   Creates a new PrhiModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PrhiModelImpl(PrhiModel model)
	{
		companyCode = model.getCompanyCode();
		productOrGroup = model.getProductOrGroup();
		planCode = model.getPlanCode();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		prodOrGrpDsc = model.getProdOrGrpDsc();
		detailGroupInd = model.getDetailGroupInd();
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
	 *  Sets a new value to the prodOrGrpDsc property.
	 *	@param value New value for prodOrGrpDsc property.
	 *  @see #getProdOrGrpDsc
	 */
	public void setProdOrGrpDsc(String value)
	{
		this.prodOrGrpDsc = value;
	}

	/**
	 *  Returns the current value of the prodOrGrpDsc property.
     *
     *
	 *	@return The value of the prodOrGrpDsc property.
	 *  @see #setProdOrGrpDsc
	 */
@MetaData (size=30)
	public String getProdOrGrpDsc()
	{
		return this.prodOrGrpDsc;
	}	
	
	/**
	 *  Sets a new value to the detailGroupInd property.
	 *	@param value New value for detailGroupInd property.
	 *  @see #getDetailGroupInd
	 */
	public void setDetailGroupInd(String value)
	{
		this.detailGroupInd = value;
	}

	/**
	 *  Returns the current value of the detailGroupInd property.
     *
     *
	 *	@return The value of the detailGroupInd property.
	 *  @see #setDetailGroupInd
	 */
@MetaData (size=1)
	public String getDetailGroupInd()
	{
		return this.detailGroupInd;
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
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nprodOrGrpDsc: ");
        buf.append(prodOrGrpDsc);
		buf.append("\ndetailGroupInd: ");
        buf.append(detailGroupInd);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
