package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the ACR table.
**/
public class AgternModelImpl 
	extends BaseBusinessObject
	implements AgternModel
{

	private String agentId;
	private String companyCode;
	private String segmentId;
	private Double loan1;
	private Double loan2;
	private Double firstYearLevel01;
	private Double firstYearOverrides;
	private Double renewalsLevel01;
	private Double renewalsOverrides;
	private Double assetBasedLevel01;
	private Double assetBasedOverrides;
	private Double serviceLevel01;
	private Double serviceOverrides;

	/**
	   Creates a new AgternModelImpl object.
	**/
	public AgternModelImpl()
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
	   Creates a new AgternModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AgternModelImpl(AgternModel model)
	{
	 agentId = model.getAgentId();
	 companyCode = model.getCompanyCode();
	 segmentId = model.getSegmentId();
	 loan1 = model.getLoan1();
	 loan2 = model.getLoan2();
	 firstYearLevel01 = model.getFirstYearLevel01();
	 firstYearOverrides = model.getFirstYearOverrides();
	 renewalsLevel01 = model.getRenewalsLevel01();
	 renewalsOverrides = model.getRenewalsOverrides();
	 assetBasedLevel01 = model.getAssetBasedLevel01();
	 assetBasedOverrides = model.getAssetBasedOverrides();
	 serviceLevel01 = model.getServiceLevel01();
	 serviceOverrides = model.getServiceOverrides();

	}

	/**
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
     *
     *
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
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
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the segmentId property.
	 *	@param value New value for segmentId property.
	 *  @see #getSegmentId
	 */
	public void setSegmentId(String value)
	{
		this.segmentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
     *
     *  
     *
	 *	@return The value of the segmentId property.
	 *  @see #setsegmentId
	 */
	public String getSegmentId()
	{
		return this.segmentId;
	}	
	
	/**
	 *  Sets a new value to the loan1 property.
	 *	@param value New value for loan1 property.
	 *  @see #getloan1
	 */
	public void setLoan1(Double value)
	{
		this.loan1 = value;
	}

	/**
	 *  Returns the current value of the loan1 property.
     *
     *  
     *
	 *	@return The value of the loan1 property.
	 *  @see #setloan1
	 */
	public Double getLoan1()
	{
		return this.loan1;
	}	
	
	/**
	 *  Sets a new value to the loan2 property.
	 *	@param value New value for loan2 property.
	 *  @see #getloan2
	 */
	public void setLoan2(Double value)
	{
		this.loan2 = value;
	}

	/**
	 *  Returns the current value of the loan2 property.
     *  
     *
	 *	@return The value of the loan2 property.
	 *  @see #setloan2
	 */
	public Double getLoan2()
	{
		return this.loan2;
	}		
	
	/**
	 *  Sets a new value to the firstYearLevel01 property.
	 *	@param value New value for firstYearLevel01 property.
	 *  @see #getFirstYearLevel01
	 */
	public void setFirstYearLevel01(Double value)
	{
		this.firstYearLevel01 = value;
	}

	/**
	 *  Returns the current value of the firstYearLevel01 property.
     *     
     *
	 *	@return The value of the firstYearLevel01 property.
	 *  @see #setFirstYearLevel01
	 */
	public Double getFirstYearLevel01()
	{
		return this.firstYearLevel01;
	}	
	
	
	/**
	 *  Sets a new value to the firstYearOverrides property.
	 *	@param value New value for firstYearOverrides property.
	 *  @see #getFirstYearOverrides
	 */
	public void setFirstYearOverrides(Double value)
	{
		this.firstYearOverrides = value;
	}

	/**
	 *  Returns the current value of the firstYearOverrides property.
     *     
     *
	 *	@return The value of the firstYearOverrides property.
	 *  @see #setFirstYearOverrides
	 */
	public Double getFirstYearOverrides()
	{
		return this.firstYearOverrides;
	}


		/**
	 *  Sets a new value to the renewalsLevel01 property.
	 *	@param value New value for renewalsLevel01 property.
	 *  @see #getRenewalsLevel01
	 */
	public void setRenewalsLevel01(Double value)
	{
		this.renewalsLevel01 = value;
	}

	/**
	 *  Returns the current value of the renewalsLevel01 property.
     *     
     *
	 *	@return The value of the renewalsLevel01 property.
	 *  @see #setRenewalsLevel01
	 */
	public Double getRenewalsLevel01()
	{
		return this.renewalsLevel01;
	}	
	
	
	/**
	 *  Sets a new value to the renewalsOverrides property.
	 *	@param value New value for renewalsOverrides property.
	 *  @see #getRenewalsOverrides
	 */
	public void setRenewalsOverrides(Double value)
	{
		this.renewalsOverrides = value;
	}

	/**
	 *  Returns the current value of the renewalsOverrides property.
     *     
     *
	 *	@return The value of the renewalsOverrides property.
	 *  @see #setRenewalsOverrides
	 */
	public Double getRenewalsOverrides()
	{
		return this.renewalsOverrides;
	}


		/**
	 *  Sets a new value to the assetBasedLevel01 property.
	 *	@param value New value for assetBasedLevel01 property.
	 *  @see #getAssetBasedLevel01
	 */
	public void setAssetBasedLevel01(Double value)
	{
		this.assetBasedLevel01 = value;
	}

	/**
	 *  Returns the current value of the assetBasedLevel01 property.
     *     
     *
	 *	@return The value of the assetBasedLevel01 property.
	 *  @see #setAssetBasedLevel01
	 */
	public Double getAssetBasedLevel01()
	{
		return this.assetBasedLevel01;
	}	
	
	
	/**
	 *  Sets a new value to the assetBasedOverrides property.
	 *	@param value New value for assetBasedOverrides property.
	 *  @see #getAssetBasedOverrides
	 */
	public void setAssetBasedOverrides(Double value)
	{
		this.assetBasedOverrides = value;
	}

	/**
	 *  Returns the current value of the assetBasedOverrides property.
     *     
     *
	 *	@return The value of the assetBasedOverrides property.
	 *  @see #setAssetBasedOverrides
	 */
	public Double getAssetBasedOverrides()
	{
		return this.assetBasedOverrides;
	}


		/**
	 *  Sets a new value to the serviceLevel01 property.
	 *	@param value New value for serviceLevel01 property.
	 *  @see #getServiceLevel01
	 */
	public void setServiceLevel01(Double value)
	{
		this.serviceLevel01 = value;
	}

	/**
	 *  Returns the current value of the serviceLevel01 property.
     *     
     *
	 *	@return The value of the serviceLevel01 property.
	 *  @see #setServiceLevel01
	 */
	public Double getServiceLevel01()
	{
		return this.serviceLevel01;
	}	
	
	
	/**
	 *  Sets a new value to the serviceOverrides property.
	 *	@param value New value for serviceOverrides property.
	 *  @see #getServiceOverrides
	 */
	public void setServiceOverrides(Double value)
	{
		this.serviceOverrides = value;
	}

	/**
	 *  Returns the current value of the serviceOverrides property.
     *     
     *
	 *	@return The value of the serviceOverrides property.
	 *  @see #setServiceOverrides
	 */
	public Double getServiceOverrides()
	{
		return this.serviceOverrides;
	}
	
}
