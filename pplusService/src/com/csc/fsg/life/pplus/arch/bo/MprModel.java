package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.sql.Timestamp;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the MPR table.
**/
public interface MprModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the mstrAgentId property.  
	 *  @param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value);
	
	/**
	 *  Returns the current value of the mstrAgentId property.
	 *  @return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	@MetaData (size=10)	
	public String getMstrAgentId();
	
	/**
	 *  Sets a new value to the mstrCompanyCode property.  
	 *  @param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value);
	
	/**
	 *  Returns the current value of the mstrCompanyCode property.
	 *  @return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	@MetaData (size=3)	
	public String getMstrCompanyCode();
	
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
	public void setBirthDte(Date value);
	
	/**
	 *  Returns the current value of the birthDte property.
	 *  @return The value of the birthDte property.
	 *  @see #setBirthDte
	 */
	@MetaData (size=8)	
	public Date getBirthDte();
	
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
	 *  Sets a new value to the termAlert property.  
	 *  @param value New value for termAlert property.
	 *  @see #getTermAlert
	 */
	public void setTermAlert(String value);
	
	/**
	 *  Returns the current value of the termAlert property.
	 *  @return The value of the termAlert property.
	 *  @see #setTermAlert
	 */
	@MetaData (size=1)	
	public String getTermAlert();
	
	/**
	 *  Sets a new value to the agentAprCount property.  
	 *  @param value New value for agentAprCount property.
	 *  @see #getAgentAprCount
	 */
	public void setAgentAprCount(Integer value);
	
	/**
	 *  Returns the current value of the agentAprCount property.
	 *  @return The value of the agentAprCount property.
	 *  @see #setAgentAprCount
	 */
	@MetaData (size=7)	
	public Integer getAgentAprCount();
	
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
	@MetaData (size=10)	
	public Date getLastChangeDte();
	
	/**
	 *  Sets a new value to the overCtrNumber property.  
	 *  @param value New value for overCtrNumber property.
	 *  @see #getOverCtrNumber
	 */
	public void setOverCtrNumber(String value);
	
	/**
	 *  Returns the current value of the overCtrNumber property.
	 *  @return The value of the overCtrNumber property.
	 *  @see #setOverCtrNumber
	 */
	@MetaData (size=10)	
	public String getOverCtrNumber();
	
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
	
// SHK
	/**
	 *  Sets a new value to the nationalPrdcrNum property.
	 *  @param value New value for nationalPrdcrNum property.
	 *  @see #getNationalPrdcrNum
	 */
	public void setNationalPrdcrNum(String value);

	/**
	 *  Returns the current value of the nationalPrdcrNum property.
	 *  @return The value of the nationalPrdcrNum property.
	 *  @see #setNationalPrdcrNum
	 */
	@MetaData (size=15)
	public String getNationalPrdcrNum();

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
