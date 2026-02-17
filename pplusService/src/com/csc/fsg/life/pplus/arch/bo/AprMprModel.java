package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**
   Data transfer interface that represents data in the APR and MPR table.
**/
public interface AprMprModel 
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
	 *  Sets a new value to the agentStatus property.  
	 *  @param value New value for agentStatus property.
	 *  @see #getAgentStatus
	 */
	public void setAgentStatus(String value);
	
	/**
	 *  Returns the current value of the agentStatus property.
	 *  @return The value of the agentStatus property.
	 *  @see #setAgentStatus
	 */
	@MetaData (size=1)	
	public String getAgentStatus();
	
	/**
	 *  Sets a new value to the taxNumber property.  
	 *  @param value New value for taxNumber property.
	 *  @see #getTaxNumber
	 */
	public void setTaxNumber(String value);
	
	/**
	 *  Returns the current value of the taxNumber property.
	 *  @return The value of the taxNumber property.
	 *  @see #setTaxNumber
	 */
	@MetaData (size=15)	
	public String getTaxNumber();
	
	/**
	 *  Sets a new value to the taxSuffix property.  
	 *  @param value New value for taxSuffix property.
	 *  @see #getTaxSuffix
	 */
	public void setTaxSuffix(String value);
	
	/**
	 *  Returns the current value of the taxSuffix property.
	 *  @return The value of the taxSuffix property.
	 *  @see #setTaxSuffix
	 */
	@MetaData (size=1)	
	public String getTaxSuffix();
	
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
	 *  Sets a new value to the sexCode property.  
	 *  @param value New value for sexCode property.
	 *  @see #getSexCode
	 */
	public void setSexCode(String value);
	
	/**
	 *  Returns the current value of the sexCode property.
	 *  @return The value of the sexCode property.
	 *  @see #setSexCode
	 */
	@MetaData (size=1)	
	public String getSexCode();
	
	/**
	 *  Sets a new value to the birthDte property.  
	 *  @param value New value for birthDte property.
	 *  @see #getBirthDte
	 */
	public void setBirthDte(String value);
	
	/**
	 *  Returns the current value of the birthDte property.
	 *  @return The value of the birthDte property.
	 *  @see #setBirthDte
	 */
	@MetaData (size=8)	
	public String getBirthDte();
	
	/**
	 *  Sets a new value to the corporateName property.  
	 *  @param value New value for corporateName property.
	 *  @see #getCorporateName
	 */
	public void setCorporateName(String value);
	
	/**
	 *  Returns the current value of the corporateName property.
	 *  @return The value of the corporateName property.
	 *  @see #setCorporateName
	 */
	@MetaData (size=80)	
	public String getCorporateName();
	
	/**
	 *  Sets a new value to the agencyNumber property.  
	 *  @param value New value for agencyNumber property.
	 *  @see #getAgencyNumber
	 */
	public void setAgencyNumber(String value);
	
	/**
	 *  Returns the current value of the agencyNumber property.
	 *  @return The value of the agencyNumber property.
	 *  @see #setAgencyNumber
	 */
	@MetaData (size=6)	
	public String getAgencyNumber();
	
	/**
	 *  Sets a new value to the corpTaxNumber property.  
	 *  @param value New value for corpTaxNumber property.
	 *  @see #getCorpTaxNumber
	 */
	public void setCorpTaxNumber(String value);
	
	/**
	 *  Returns the current value of the corpTaxNumber property.
	 *  @return The value of the corpTaxNumber property.
	 *  @see #setCorpTaxNumber
	 */
	@MetaData (size=15)	
	public String getCorpTaxNumber();
	
	/**
	 *  Sets a new value to the corpTaxSuffix property.  
	 *  @param value New value for corpTaxSuffix property.
	 *  @see #getCorpTaxSuffix
	 */
	public void setCorpTaxSuffix(String value);
	
	/**
	 *  Returns the current value of the corpTaxSuffix property.
	 *  @return The value of the corpTaxSuffix property.
	 *  @see #setCorpTaxSuffix
	 */
	@MetaData (size=1)	
	public String getCorpTaxSuffix();
	
	/**
	 *  Sets a new value to the agentType property.  
	 *  @param value New value for agentType property.
	 *  @see #getAgentType
	 */
	public void setAgentType(String value);
	
	/**
	 *  Returns the current value of the agentType property.
	 *  @return The value of the agentType property.
	 *  @see #setAgentType
	 */
	@MetaData (size=1)	
	public String getAgentType();
	
	/**
	 *  Sets a new value to the middleName property.  
	 *  @param value New value for middleName property.
	 *  @see #getMiddleName
	 */
	public void setMiddleName(String value);
	
	/**
	 *  Returns the current value of the middleName property.
	 *  @return The value of the middleName property.
	 *  @see #setMiddleName
	 */
	@MetaData (size=25)	
	public String getMiddleName();

	/**
	 *  Sets a new value to the nationalProdNo property.  
	 *  @param value New value for nationalProdNo property.
	 *  @see #getNationalProdNo
	 */
	public void setNationalProdNo(String value);
	
	/**
	 *  Returns the current value of the nationalProdNo property.
	 *  @return The value of the nationalProdNo property.
	 *  @see #setNationalProdNo
	 */
	@MetaData (size=10)	
	public String getNationalProdNo();
	
	@MetaData (size=10)
	public String getMstrAgentId();

	public void setMstrAgentId(String mstrAgentId);
	
	@MetaData (size=2)
	public String getTrxPendingInd();
	
	public void setTrxPendingInd(String trxPendingInd);
	
	/**
	 *  Sets a new value to the payNameCode property.  
	 *  @param value New value for payNameCode property.
	 *  @see #getPayNameCode
	 */
	public void setPayNameCode(String value);
	
	/**
	 *  Returns the current value of the payNameCode property.
	 *  @return The value of the payNameCode property.
	 *  @see #setPayNameCode
	 */
	@MetaData (size=1)	
	public String getPayNameCode();
// SHK
	/**
	 *  Sets a new value to the nationalProducerNumber property.
	 *  @param value New value for nationalProducerNumber property.
	 *  @see #getNationalProducerNumber
	 */
	public void setNationalProducerNumber(String value);

	/**
	 *  Returns the current value of the nationalProducerNumber property.
	 *  @return The value of the nationalProducerNumber property.
	 *  @see #setNationalProducerNumber
	 */
	@MetaData (size=15)
	public String getNationalProducerNumber();

	/**
	 *  Sets a new value to the entityId property.
	 *  @param value New value for entityId property.
	 *  @see #getEntityId
	 */
	public void setEntityId(String value);

	/**
	 *  Returns the current value of the entityId property.
	 *  @return The value of the entityId property.
	 *  @see #setEntityId
	 */
	@MetaData (size=15)
	public String getEntityId();
// SHK
}
