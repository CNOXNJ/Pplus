package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;

public class PrcgxPrhiModelImpl 
	extends BaseBusinessObject
	implements PrcgxPrhiModel
{

	private String companyCode;
	private String productOrGroup;
	private String prodOrGrpDsc;	

	/**
	   Creates a new PrcgxPrhiModelImpl object.
	**/
	public PrcgxPrhiModelImpl()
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
	   Creates a new PrcgxPrhiModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PrcgxPrhiModelImpl(PrcgxPrhiModel model)
	{
		companyCode = model.getCompanyCode();
		productOrGroup = model.getProductOrGroup();
		prodOrGrpDsc = model.getProdOrGrpDsc();
		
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
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nproductOrGroup: ");
        buf.append(productOrGroup);
		buf.append("\nprodOrGrpDsc: ");
        buf.append(prodOrGrpDsc);
        return buf.toString();
    }
}
