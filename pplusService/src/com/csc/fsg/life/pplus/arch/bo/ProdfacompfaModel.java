package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the MPRFC table.
**/
public interface ProdfacompfaModel
	extends UserContextAware{

	/**
	 *  Sets a new value to the agentAccountId property.
	 *  @param value New value for agentAccountId property.
	 *  @see #getAgentAccountId
	 */
	public void setAgentAccountId(String value)
	;
	/**
	 *  Returns the current value of the agentAccountId property.
     *
     *
	 *  @return The value of the agentAccountId property.
	 *  @see #setAgentAccountId
	 */
	@MetaData (size=6)
	public String getAgentAccountId();
	
	/**
	 *  Sets a new value to the accountDescription property.
	 *  @param value New value for accountDescription property.
	 *  @see #getAccountDescription
	 */
	public void setAccountDescription(String value);
	
	/**
	 *  Returns the current value of the accountDescription property.
     *
     *
	 *  @return The value of the accountDescription property.
	 *  @see #setAccountDescription
	 */
	@MetaData (size=30)
	public String getAccountDescription();
	
	/**
	 *  Sets a new value to the accountAbbrDescription property.
	 *  @param value New value for accountAbbrDescription property.
	 *  @see #getAccountAbbrDescription
	 */
	public void setAccountAbbrDescription(String value);
	
	/**
	 *  Returns the current value of the accountAbbrDescription property.
     *
     *
	 *  @return The value of the accountAbbrDescription property.
	 *  @see #setAccountAbbrDescription
	 */
@MetaData (size=6)
	public String getAccountAbbrDescription();
	
	/**
	 *  Sets a new value to the statusCode property.
	 *  @param value New value for statusCode property.
	 *  @see #getStatusCode
	 */
	public void setStatusCode(String value);
	
	/**
	 *  Returns the current value of the statusCode property.
     *
     *
	 *  @return The value of the statusCode property.
	 *  @see #setStatusCode
	 */
@MetaData (size=1)
	public String getStatusCode();
	
	/**
	 *  Sets a new value to the companyCode property.
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
     *
     *
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
@MetaData (size=3)
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the ProducerID property.
	 *  @param value New value for ProducerID property.
	 *  @see #getProducerID
	 */
	public void setProducerID(String value);
	
	/**
	 *  Returns the current value of the ProducerID property.
     *
     *
	 *  @return The value of the ProducerID property.
	 *  @see #setProducerID
	 */
@MetaData (size=15)
	public String getProducerID()
	;
	
	/**
	 *  Sets a new value to the templateIndicator property.
	 *  @param value New value for templateIndicator property.
	 *  @see #getTemplateIndicator
	 */
	
	public void setTemplateIndicator(String value);
	
	/**
	 *  Returns the current value of the templateIndicator property.
     *
     *
	 *  @return The value of the templateIndicator property.
	 *  @see #setTemplateIndicator
	 */
	@MetaData (size=15)
	public String getTemplateIndicator()
	;
	
	/**
	 *  Returns the current value of the previousAccountBalance property.
     *
     *
	 *  @return The value of the previousAccountBalance property.
	 *  @see #getPreviousAccountBalance
	 */
	public void setpreviousAccountBalance(Double value)
	;
	
	/**
	 *  Returns the current value of the previousAccountBalance property.
     *
     *
	 *  @return The value of the previousAccountBalance property.
	 *  @see #setPreviousAccountBalance
	 */
	@MetaData (size=15)
	public Double getPreviousAccountBalance();

	
	/**
	 *  Returns the current value of the pendingAccountBalance property.
     *
     *
	 *  @return The value of the pendingAccountBalance property.
	 *  @see #getPendingAccountBalance
	 */
	public void setPendingAccountBalance(Double value);
	
	/**
	 *  Returns the current value of the pendingAccountBalance property.
     *
     *
	 *  @return The value of the pendingAccountBalance property.
	 *  @see #setPendingAccountBalance
	 */
@MetaData (size=15)
	public Double getPendingAccountBalance();
	
/**
 *  Returns the current value of the currentAccountBalance property.
 *
 *
 *  @return The value of the currentAccountBalance property.
 *  @see #getCurrentAccountBalance
 */
	public void setCurrentAccountBalance(Double value);
	
	/**
	 *  Returns the current value of the currentAccountBalance property.
     *
     *
	 *  @return The value of the currentAccountBalance property.
	 *  @see #setCurrentAccountBalance
	 */
@MetaData (size=15)
	public Double getCurrentAccountBalance();
	


}
