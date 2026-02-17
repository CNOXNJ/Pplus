package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the Prodfa and Compfa table.
**/
public class ProdfacompfaModelImpl
	extends BaseBusinessObject
	implements ProdfacompfaModel
{
	private String agentAccountId ;
	private String accountDescription;
	private String accountAbbrDescription;
	private String statusCode;
	private String companyCode;
	private String producerID;
	private String templateIndicator;
	private Double previousAccountBalance;
	private Double pendingAccountBalance;
	private Double currentAccountBalance;
	

	/**
	   Creates a new ProdfacompfaModelImpl object.
	**/
	public ProdfacompfaModelImpl()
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
	   Creates a new ProdfacompfaModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public ProdfacompfaModelImpl(ProdfacompfaModel model)
	{
		 agentAccountId = model.getAgentAccountId();
		 accountDescription = model.getAccountDescription();
		 accountAbbrDescription = model.getAccountAbbrDescription();
		 statusCode = model.getStatusCode();
		 companyCode= model.getCompanyCode();
		 producerID = model.getProducerID();
		 templateIndicator = model.getTemplateIndicator();
		 previousAccountBalance = model.getPreviousAccountBalance();
		 pendingAccountBalance = model.getPendingAccountBalance();
		 currentAccountBalance = model.getCurrentAccountBalance();
	}
	
	/**
	 *  Sets a new value to the agentAccountId property.
	 *  @param value New value for agentAccountId property.
	 *  @see #getAgentAccountId
	 */
	public void setAgentAccountId(String value)
	{
		this.agentAccountId = value ;
	}
	/**
	 *  Returns the current value of the agentAccountId property.
     *
     *
	 *  @return The value of the agentAccountId property.
	 *  @see #setAgentAccountId
	 */
	@MetaData (size=6)
	public String getAgentAccountId()
	{
		return this.agentAccountId ;
	}
	/**
	 *  Sets a new value to the accountDescription property.
	 *  @param value New value for accountDescription property.
	 *  @see #getAccountDescription
	 */
	public void setAccountDescription(String value)
	{
		this.accountDescription = value ;
	}
	/**
	 *  Returns the current value of the accountDescription property.
     *
     *
	 *  @return The value of the accountDescription property.
	 *  @see #setAccountDescription
	 */
	@MetaData (size=30)
	public String getAccountDescription()
	{
		return this.accountDescription ;
	}
	/**
	 *  Sets a new value to the accountAbbrDescription property.
	 *  @param value New value for accountAbbrDescription property.
	 *  @see #getAccountAbbrDescription
	 */
	public void setAccountAbbrDescription(String value)
	{
		this.accountAbbrDescription = value ;
	}
	/**
	 *  Returns the current value of the accountAbbrDescription property.
     *
     *
	 *  @return The value of the accountAbbrDescription property.
	 *  @see #setAccountAbbrDescription
	 */
@MetaData (size=6)
	public String getAccountAbbrDescription()
	{
		return this.accountAbbrDescription ;
	}
	/**
	 *  Sets a new value to the statusCode property.
	 *  @param value New value for statusCode property.
	 *  @see #getStatusCode
	 */
	public void setStatusCode(String value)
	{
		this.statusCode = value ;
	}
	/**
	 *  Returns the current value of the statusCode property.
     *
     *
	 *  @return The value of the statusCode property.
	 *  @see #setStatusCode
	 */
@MetaData (size=1)
	public String getStatusCode()
	{
		return this.statusCode ;
	}
	/**
	 *  Sets a new value to the companyCode property.
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value ;
	}
	/**
	 *  Returns the current value of the companyCode property.
     *
     *
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
@MetaData (size=3)
	public String getCompanyCode()
	{
		return this.companyCode ;
	}
	/**
	 *  Sets a new value to the ProducerID property.
	 *  @param value New value for ProducerID property.
	 *  @see #getProducerID
	 */
	public void setProducerID(String value)
	{
		this.producerID = value ;
	}
	/**
	 *  Returns the current value of the ProducerID property.
     *
     *
	 *  @return The value of the ProducerID property.
	 *  @see #setProducerID
	 */
@MetaData (size=15)
	public String getProducerID()
	{
		return this.producerID ;
	}
	
	/**
	 *  Sets a new value to the templateIndicator property.
	 *  @param value New value for templateIndicator property.
	 *  @see #getTemplateIndicator
	 */
	
	public void setTemplateIndicator(String value)
	{
		this.templateIndicator = value ;
	}
	/**
	 *  Returns the current value of the templateIndicator property.
     *
     *
	 *  @return The value of the templateIndicator property.
	 *  @see #setTemplateIndicator
	 */
	@MetaData (size=15)
	public String getTemplateIndicator()
	
	{
		return this.templateIndicator ;
	}
	/**
	 *  Returns the current value of the previousAccountBalance property.
     *
     *
	 *  @return The value of the previousAccountBalance property.
	 *  @see #getPreviousAccountBalance
	 */
	public void setpreviousAccountBalance(Double value)
	
	{
		this.previousAccountBalance = value ;
	}
	/**
	 *  Returns the current value of the previousAccountBalance property.
     *
     *
	 *  @return The value of the previousAccountBalance property.
	 *  @see #setPreviousAccountBalance
	 */
	@MetaData (size=15)
	public Double getPreviousAccountBalance()

	{
		return this.previousAccountBalance ;
	}
	/**
	 *  Returns the current value of the pendingAccountBalance property.
     *
     *
	 *  @return The value of the pendingAccountBalance property.
	 *  @see #getPendingAccountBalance
	 */
	public void setPendingAccountBalance(Double value)
	{
		this.pendingAccountBalance = value ;
	}
	/**
	 *  Returns the current value of the pendingAccountBalance property.
     *
     *
	 *  @return The value of the pendingAccountBalance property.
	 *  @see #setPendingAccountBalance
	 */
@MetaData (size=15)
	public Double getPendingAccountBalance()
	{
		return this.pendingAccountBalance ;
	}
/**
 *  Returns the current value of the currentAccountBalance property.
 *
 *
 *  @return The value of the currentAccountBalance property.
 *  @see #getCurrentAccountBalance
 */
	public void setCurrentAccountBalance(Double value)
	{
		this.currentAccountBalance =  value;
	}
	/**
	 *  Returns the current value of the currentAccountBalance property.
     *
     *
	 *  @return The value of the currentAccountBalance property.
	 *  @see #setCurrentAccountBalance
	 */
@MetaData (size=15)
	public Double getCurrentAccountBalance()
	{
		return this.currentAccountBalance ;
	}
}

