package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the APRPF table.
**/
public interface AprpfModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	@MetaData (size=3)	
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	@MetaData (size=10)	
	public String getAgentId();
	
	/**
	 *  Sets a new value to the productType property.  
	 *  @param value New value for productType property.
	 *  @see #getProductType
	 */
	public void setProductType(String value);
	
	/**
	 *  Returns the current value of the productType property.
	 *  @return The value of the productType property.
	 *  @see #setProductType
	 */
	@MetaData (size=10)	
	public String getProductType();
	
	/**
	 *  Sets a new value to the frequencyCode property.  
	 *  @param value New value for frequencyCode property.
	 *  @see #getFrequencyCode
	 */
	public void setFrequencyCode(String value);
	
	/**
	 *  Returns the current value of the frequencyCode property.
	 *  @return The value of the frequencyCode property.
	 *  @see #setFrequencyCode
	 */
	@MetaData (size=2)	
	public String getFrequencyCode();
	
	/**
	 *  Sets a new value to the nextPayDate property.  
	 *  @param value New value for nextPayDate property.
	 *  @see #getNextPayDate
	 */
	public void setNextPayDate(Date value);
	
	/**
	 *  Returns the current value of the nextPayDate property.
	 *  @return The value of the nextPayDate property.
	 *  @see #setNextPayDate
	 */
	@MetaData (size=10)	
	public Date getNextPayDate();
	
	/**
	 *  Sets a new value to the paymentMethod property.  
	 *  @param value New value for paymentMethod property.
	 *  @see #getPaymentMethod
	 */
	public void setPaymentMethod(String value);
	
	/**
	 *  Returns the current value of the paymentMethod property.
	 *  @return The value of the paymentMethod property.
	 *  @see #setPaymentMethod
	 */
	@MetaData (size=1)	
	public String getPaymentMethod();
	
	/**
	 *  Sets a new value to the statementMethod property.  
	 *  @param value New value for statementMethod property.
	 *  @see #getStatementMethod
	 */
	public void setStatementMethod(String value);
	
	/**
	 *  Returns the current value of the statementMethod property.
	 *  @return The value of the statementMethod property.
	 *  @see #setStatementMethod
	 */
	@MetaData (size=1)	
	public String getStatementMethod();
	
	/**
	 *  Sets a new value to the lastPaymentDate property.  
	 *  @param value New value for lastPaymentDate property.
	 *  @see #getLastPaymentDate
	 */
	public void setLastPaymentDate(Date value);
	
	/**
	 *  Returns the current value of the lastPaymentDate property.
	 *  @return The value of the lastPaymentDate property.
	 *  @see #setLastPaymentDate
	 */
	@MetaData (size=10)	
	public Date getLastPaymentDate();
	
	/**
	 *  Sets a new value to the primAcctBal property.  
	 *  @param value New value for primAcctBal property.
	 *  @see #getPrimAcctBal
	 */
	public void setPrimAcctBal(Double value);
	
	/**
	 *  Returns the current value of the primAcctBal property.
	 *  @return The value of the primAcctBal property.
	 *  @see #setPrimAcctBal
	 */
	@MetaData (size=13, scale=2)
	public Double getPrimAcctBal();
	

}
