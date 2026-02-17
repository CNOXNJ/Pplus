package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.meta.*;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the PAYEE table.
**/
public interface PayeeModel 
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
	 *  Sets a new value to the payeeTaxId property.  
	 *  @param value New value for payeeTaxId property.
	 *  @see #getPayeeTaxId
	 */
	public void setPayeeTaxId(String value);
	
	/**
	 *  Returns the current value of the payeeTaxId property.
	 *  @return The value of the payeeTaxId property.
	 *  @see #setPayeeTaxId
	 */
	@MetaData (size=15)	
	public String getPayeeTaxId();
	
	/**
	 *  Sets a new value to the effectiveDte property.  
	 *  @param value New value for effectiveDte property.
	 *  @see #getEffectiveDte
	 */
	public void setEffectiveDte(Date value);
	
	/**
	 *  Returns the current value of the effectiveDte property.
	 *  @return The value of the effectiveDte property.
	 *  @see #setEffectiveDte
	 */
	public Date getEffectiveDte();
	
	/**
	 *  Sets a new value to the lastChgOperator property.  
	 *  @param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value);
	
	/**
	 *  Returns the current value of the lastChgOperator property.
	 *  @return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
	@MetaData (size=8)	
	public String getLastChgOperator();
	
	/**
	 *  Sets a new value to the lastChangeDte property.  
	 *  @param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value);
	
	/**
	 *  Returns the current value of the lastChangeDte property.
	 *  @return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte();
	
	/**
	 *  Sets a new value to the lastStatChgDte property.  
	 *  @param value New value for lastStatChgDte property.
	 *  @see #getLastStatChgDte
	 */
	public void setLastStatChgDte(Date value);
	
	/**
	 *  Returns the current value of the lastStatChgDte property.
	 *  @return The value of the lastStatChgDte property.
	 *  @see #setLastStatChgDte
	 */
	public Date getLastStatChgDte();
	
	/**
	 *  Sets a new value to the payeeStatus property.  
	 *  @param value New value for payeeStatus property.
	 *  @see #getPayeeStatus
	 */
	public void setPayeeStatus(String value);
	
	/**
	 *  Returns the current value of the payeeStatus property.
	 *  @return The value of the payeeStatus property.
	 *  @see #setPayeeStatus
	 */
	@MetaData (size=1)	
	public String getPayeeStatus();
	
	/**
	 *  Sets a new value to the payeePayMethod property.  
	 *  @param value New value for payeePayMethod property.
	 *  @see #getPayeePayMethod
	 */
	public void setPayeePayMethod(String value);
	
	/**
	 *  Returns the current value of the payeePayMethod property.
	 *  @return The value of the payeePayMethod property.
	 *  @see #setPayeePayMethod
	 */
	@MetaData (size=1)	
	public String getPayeePayMethod();
	
	/**
	 *  Sets a new value to the payeeTransRoute property.  
	 *  @param value New value for payeeTransRoute property.
	 *  @see #getPayeeTransRoute
	 */
	public void setPayeeTransRoute(Integer value);
	
	/**
	 *  Returns the current value of the payeeTransRoute property.
	 *  @return The value of the payeeTransRoute property.
	 *  @see #setPayeeTransRoute
	 */
	@MetaData (size=11)	
	public Integer getPayeeTransRoute();
	
	/**
	 *  Sets a new value to the payeeAcctNumber property.  
	 *  @param value New value for payeeAcctNumber property.
	 *  @see #getPayeeAcctNumber
	 */
	public void setPayeeAcctNumber(String value);
	
	/**
	 *  Returns the current value of the payeeAcctNumber property.
	 *  @return The value of the payeeAcctNumber property.
	 *  @see #setPayeeAcctNumber
	 */
	@MetaData (size=16)	
	public String getPayeeAcctNumber();
	
	/**
	 *  Sets a new value to the lastName property.  
	 *  @param value New value for lastName property.
	 *  @see #getLastName
	 */
	public void setLastName(String value);
	
	/**
	 *  Returns the current value of the lastName property.
	 *  @return The value of the lastName property.
	 *  @see #setLastName
	 */
	@MetaData (size=35)	
	public String getLastName();
	
	/**
	 *  Sets a new value to the firstName property.  
	 *  @param value New value for firstName property.
	 *  @see #getFirstName
	 */
	public void setFirstName(String value);
	
	/**
	 *  Returns the current value of the firstName property.
	 *  @return The value of the firstName property.
	 *  @see #setFirstName
	 */
	@MetaData (size=25)	
	public String getFirstName();
	
	/**
	 *  Sets a new value to the namePrefix property.  
	 *  @param value New value for namePrefix property.
	 *  @see #getNamePrefix
	 */
	public void setNamePrefix(String value);
	
	/**
	 *  Returns the current value of the namePrefix property.
	 *  @return The value of the namePrefix property.
	 *  @see #setNamePrefix
	 */
	@MetaData (size=10)	
	public String getNamePrefix();
	
	/**
	 *  Sets a new value to the nameSuffix property.  
	 *  @param value New value for nameSuffix property.
	 *  @see #getNameSuffix
	 */
	public void setNameSuffix(String value);
	
	/**
	 *  Returns the current value of the nameSuffix property.
	 *  @return The value of the nameSuffix property.
	 *  @see #setNameSuffix
	 */
	@MetaData (size=10)	
	public String getNameSuffix();
	
	/**
	 *  Sets a new value to the addressLine1 property.  
	 *  @param value New value for addressLine1 property.
	 *  @see #getAddressLine1
	 */
	public void setAddressLine1(String value);
	
	/**
	 *  Returns the current value of the addressLine1 property.
	 *  @return The value of the addressLine1 property.
	 *  @see #setAddressLine1
	 */
	@MetaData (size=35)	
	public String getAddressLine1();
	
	/**
	 *  Sets a new value to the addressLine2 property.  
	 *  @param value New value for addressLine2 property.
	 *  @see #getAddressLine2
	 */
	public void setAddressLine2(String value);
	
	/**
	 *  Returns the current value of the addressLine2 property.
	 *  @return The value of the addressLine2 property.
	 *  @see #setAddressLine2
	 */
	@MetaData (size=35)	
	public String getAddressLine2();
	
	/**
	 *  Sets a new value to the addressLine3 property.  
	 *  @param value New value for addressLine3 property.
	 *  @see #getAddressLine3
	 */
	public void setAddressLine3(String value);
	
	/**
	 *  Returns the current value of the addressLine3 property.
	 *  @return The value of the addressLine3 property.
	 *  @see #setAddressLine3
	 */
	@MetaData (size=35)	
	public String getAddressLine3();
	
	/**
	 *  Sets a new value to the addressLine4 property.  
	 *  @param value New value for addressLine4 property.
	 *  @see #getAddressLine4
	 */
	public void setAddressLine4(String value);
	
	/**
	 *  Returns the current value of the addressLine4 property.
	 *  @return The value of the addressLine4 property.
	 *  @see #setAddressLine4
	 */
	@MetaData (size=35)	
	public String getAddressLine4();
	
	/**
	 *  Sets a new value to the cityCode property.  
	 *  @param value New value for cityCode property.
	 *  @see #getCityCode
	 */
	public void setCityCode(String value);
	
	/**
	 *  Returns the current value of the cityCode property.
	 *  @return The value of the cityCode property.
	 *  @see #setCityCode
	 */
	@MetaData (size=30)	
	public String getCityCode();
	
	/**
	 *  Sets a new value to the stateCode property.  
	 *  @param value New value for stateCode property.
	 *  @see #getStateCode
	 */
	public void setStateCode(String value);
	
	/**
	 *  Returns the current value of the stateCode property.
	 *  @return The value of the stateCode property.
	 *  @see #setStateCode
	 */
	@MetaData (size=3)	
	public String getStateCode();
	
	/**
	 *  Sets a new value to the zipPostalCode property.  
	 *  @param value New value for zipPostalCode property.
	 *  @see #getZipPostalCode
	 */
	public void setZipPostalCode(String value);
	
	/**
	 *  Returns the current value of the zipPostalCode property.
	 *  @return The value of the zipPostalCode property.
	 *  @see #setZipPostalCode
	 */
	@MetaData (size=15)	
	public String getZipPostalCode();
	
	/**
	 *  Sets a new value to the countryCode property.  
	 *  @param value New value for countryCode property.
	 *  @see #getCountryCode
	 */
	public void setCountryCode(String value);
	
	/**
	 *  Returns the current value of the countryCode property.
	 *  @return The value of the countryCode property.
	 *  @see #setCountryCode
	 */
	@MetaData (size=2)	
	public String getCountryCode();
	
	/**
	 *  Sets a new value to the payeeDefCode property.  
	 *  @param value New value for payeeDefCode property.
	 *  @see #getPayeeDefCode
	 */
	public void setPayeeDefCode(String value);
	
	/**
	 *  Returns the current value of the payeeDefCode property.
	 *  @return The value of the payeeDefCode property.
	 *  @see #setPayeeDefCode
	 */
	@MetaData (size=1)	
	public String getPayeeDefCode();
	
	/**
	 *  Sets a new value to the firstYrRenCode property.  
	 *  @param value New value for firstYrRenCode property.
	 *  @see #getFirstYrRenCode
	 */
	public void setFirstYrRenCode(String value);
	
	/**
	 *  Returns the current value of the firstYrRenCode property.
	 *  @return The value of the firstYrRenCode property.
	 *  @see #setFirstYrRenCode
	 */
	@MetaData (size=1)	
	public String getFirstYrRenCode();
	
	/**
	 *  Sets a new value to the payeeAmount property.  
	 *  @param value New value for payeeAmount property.
	 *  @see #getPayeeAmount
	 */
	public void setPayeeAmount(Double value);
	
	/**
	 *  Returns the current value of the payeeAmount property.
	 *  @return The value of the payeeAmount property.
	 *  @see #setPayeeAmount
	 */
	@MetaData (size=13, scale=2)
	public Double getPayeeAmount();
	
	/**
	 *  Sets a new value to the taxableInd property.  
	 *  @param value New value for taxableInd property.
	 *  @see #getTaxableInd
	 */
	public void setTaxableInd(String value);
	
	/**
	 *  Returns the current value of the taxableInd property.
	 *  @return The value of the taxableInd property.
	 *  @see #setTaxableInd
	 */
	@MetaData (size=1)	
	public String getTaxableInd();
	
	/**
	 *  Sets a new value to the corpName property.  
	 *  @param value New value for corpName property.
	 *  @see #getCorpName
	 */
	public void setCorpName(String value);
	
	/**
	 *  Returns the current value of the corpName property.
	 *  @return The value of the corpName property.
	 *  @see #setCorpName
	 */
	@MetaData (size=80)	
	public String getCorpName();
	
	/**
	 *  Sets a new value to the payCode property.  
	 *  @param value New value for payCode property.
	 *  @see #getPayCode
	 */
	public void setPayCode(String value);
	
	/**
	 *  Returns the current value of the payCode property.
	 *  @return The value of the payCode property.
	 *  @see #setPayCode
	 */
	@MetaData (size=1)	
	public String getPayCode();
	
	/**
	 *  Sets a new value to the userArea1 property.  
	 *  @param value New value for userArea1 property.
	 *  @see #getUserArea1
	 */
	public void setUserArea1(String value);
	
	/**
	 *  Returns the current value of the userArea1 property.
	 *  @return The value of the userArea1 property.
	 *  @see #setUserArea1
	 */
	@MetaData (size=60)	
	public String getUserArea1();
	
	/**
	 *  Sets a new value to the userArea2 property.  
	 *  @param value New value for userArea2 property.
	 *  @see #getUserArea2
	 */
	public void setUserArea2(String value);
	
	/**
	 *  Returns the current value of the userArea2 property.
	 *  @return The value of the userArea2 property.
	 *  @see #setUserArea2
	 */
	@MetaData (size=60)	
	public String getUserArea2();
	
	/**
	 *  Sets a new value to the timeStamp property.  
	 *  @param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value);
	
	/**
	 *  Returns the current value of the timeStamp property.
	 *  @return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	@MetaData (size=26)	
	public Timestamp getTimeStamp();
	
	/**
	 *  Sets a new value to the ssnVerifyInd property.  
	 *  @param value New value for ssnVerifyInd property.
	 *  @see #getSsnVerifyInd
	 */
	public void setSsnVerifyInd(String value);
	
	/**
	 *  Returns the current value of the ssnVerifyInd property.
	 *  @return The value of the ssnVerifyInd property.
	 *  @see #setSsnVerifyInd
	 */
	@MetaData (size=1)	
	public String getSsnVerifyInd();
	
	/**
	 *  Sets a new value to the assgPriorityNum property.  
	 *  @param value New value for assgPriorityNum property.
	 *  @see #getAssgPriorityNum
	 */
	public void setAssgPriorityNum(Integer value);
	
	/**
	 *  Returns the current value of the assgPriorityNum property.
	 *  @return The value of the assgPriorityNum property.
	 *  @see #setAssgPriorityNum
	 */
	@MetaData (size=4)	
	public Integer getAssgPriorityNum();
	
	/**
	 *  Sets a new value to the assgHoldInd property.  
	 *  @param value New value for assgHoldInd property.
	 *  @see #getAssgHoldInd
	 */
	public void setAssgHoldInd(String value);
	
	/**
	 *  Returns the current value of the assgHoldInd property.
	 *  @return The value of the assgHoldInd property.
	 *  @see #setAssgHoldInd
	 */
	@MetaData (size=1)	
	public String getAssgHoldInd();
	
	/**
	 *  Sets a new value to the assgPayFrequency property.  
	 *  @param value New value for assgPayFrequency property.
	 *  @see #getAssgPayFrequency
	 */
	public void setAssgPayFrequency(String value);
	
	/**
	 *  Returns the current value of the assgPayFrequency property.
	 *  @return The value of the assgPayFrequency property.
	 *  @see #setAssgPayFrequency
	 */
	@MetaData (size=1)	
	public String getAssgPayFrequency();
	
	/**
	 *  Sets a new value to the assgBalance property.  
	 *  @param value New value for assgBalance property.
	 *  @see #getAssgBalance
	 */
	public void setAssgBalance(Double value);
	
	/**
	 *  Returns the current value of the assgBalance property.
	 *  @return The value of the assgBalance property.
	 *  @see #setAssgBalance
	 */
	@MetaData (size=13, scale=2)
	public Double getAssgBalance();
	
	/**
	 *  Sets a new value to the assgMinAmtOvr property.  
	 *  @param value New value for assgMinAmtOvr property.
	 *  @see #getAssgMinAmtOvr
	 */
	public void setAssgMinAmtOvr(Double value);
	
	/**
	 *  Returns the current value of the assgMinAmtOvr property.
	 *  @return The value of the assgMinAmtOvr property.
	 *  @see #setAssgMinAmtOvr
	 */
	@MetaData (size=13, scale=2)
	public Double getAssgMinAmtOvr();
	
	/**
	 *  Sets a new value to the assgNextPayDte property.  
	 *  @param value New value for assgNextPayDte property.
	 *  @see #getAssgNextPayDte
	 */
	public void setAssgNextPayDte(Date value);
	
	/**
	 *  Returns the current value of the assgNextPayDte property.
	 *  @return The value of the assgNextPayDte property.
	 *  @see #setAssgNextPayDte
	 */
	public Date getAssgNextPayDte();
	

}
