package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the CONTRACT table.
**/
public interface ContractModel 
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
	 *  Sets a new value to the contractType property.  
	 *  @param value New value for contractType property.
	 *  @see #getContractType
	 */
	public void setContractType(String value);
	
	/**
	 *  Returns the current value of the contractType property.
	 *  @return The value of the contractType property.
	 *  @see #setContractType
	 */
	@MetaData (size=6)	
	public String getContractType();
	
	/**
	 *  Sets a new value to the terminationDte property.  
	 *  @param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value);
	
	/**
	 *  Returns the current value of the terminationDte property.
	 *  @return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte();
	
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
	 *  Sets a new value to the statusCode property.  
	 *  @param value New value for statusCode property.
	 *  @see #getStatusCode
	 */
	public void setStatusCode(String value);
	
	/**
	 *  Returns the current value of the statusCode property.
	 *  @return The value of the statusCode property.
	 *  @see #setStatusCode
	 */
	@MetaData (size=10, required=true, avref="ContractStatusCode")
	public String getStatusCode();
	
	/**
	 *  Sets a new value to the repContractType property.  
	 *  @param value New value for repContractType property.
	 *  @see #getRepContractType
	 */
	public void setRepContractType(String value);
	
	/**
	 *  Returns the current value of the repContractType property.
	 *  @return The value of the repContractType property.
	 *  @see #setRepContractType
	 */
	@MetaData (size=6)	
	public String getRepContractType();
	
	/**
	 *  Sets a new value to the commVestingCode property.  
	 *  @param value New value for commVestingCode property.
	 *  @see #getCommVestingCode
	 */
	public void setCommVestingCode(String value);
	
	/**
	 *  Returns the current value of the commVestingCode property.
	 *  @return The value of the commVestingCode property.
	 *  @see #setCommVestingCode
	 */
	@MetaData (size=1)	
	public String getCommVestingCode();
	
	/**
	 *  Sets a new value to the commVestingDur property.  
	 *  @param value New value for commVestingDur property.
	 *  @see #getCommVestingDur
	 */
	public void setCommVestingDur(Integer value);
	
	/**
	 *  Returns the current value of the commVestingDur property.
	 *  @return The value of the commVestingDur property.
	 *  @see #setCommVestingDur
	 */
	@MetaData (size=4)	
	public Integer getCommVestingDur();
	
	/**
	 *  Sets a new value to the abcQualifier property.  
	 *  @param value New value for abcQualifier property.
	 *  @see #getAbcQualifier
	 */
	public void setAbcQualifier(String value);
	
	/**
	 *  Returns the current value of the abcQualifier property.
	 *  @return The value of the abcQualifier property.
	 *  @see #setAbcQualifier
	 */
	@MetaData (size=1)	
	public String getAbcQualifier();
	
	/**
	 *  Sets a new value to the abcFactor property.  
	 *  @param value New value for abcFactor property.
	 *  @see #getAbcFactor
	 */
	public void setAbcFactor(Integer value);
	
	/**
	 *  Returns the current value of the abcFactor property.
	 *  @return The value of the abcFactor property.
	 *  @see #setAbcFactor
	 */
	@MetaData (size=4)	
	public Integer getAbcFactor();
	
	/**
	 *  Sets a new value to the prevContrType property.  
	 *  @param value New value for prevContrType property.
	 *  @see #getPrevContrType
	 */
	public void setPrevContrType(String value);
	
	/**
	 *  Returns the current value of the prevContrType property.
	 *  @return The value of the prevContrType property.
	 *  @see #setPrevContrType
	 */
	@MetaData (size=6)	
	public String getPrevContrType();
	
	/**
	 *  Sets a new value to the servFeeVestCde property.  
	 *  @param value New value for servFeeVestCde property.
	 *  @see #getServFeeVestCde
	 */
	public void setServFeeVestCde(String value);
	
	/**
	 *  Returns the current value of the servFeeVestCde property.
	 *  @return The value of the servFeeVestCde property.
	 *  @see #setServFeeVestCde
	 */
	@MetaData (size=1)	
	public String getServFeeVestCde();
	
	/**
	 *  Sets a new value to the servFeeVestDur property.  
	 *  @param value New value for servFeeVestDur property.
	 *  @see #getServFeeVestDur
	 */
	public void setServFeeVestDur(Integer value);
	
	/**
	 *  Returns the current value of the servFeeVestDur property.
	 *  @return The value of the servFeeVestDur property.
	 *  @see #setServFeeVestDur
	 */
	@MetaData (size=4)	
	public Integer getServFeeVestDur();
	
	/**
	 *  Sets a new value to the expAllowVestCde property.  
	 *  @param value New value for expAllowVestCde property.
	 *  @see #getExpAllowVestCde
	 */
	public void setExpAllowVestCde(String value);
	
	/**
	 *  Returns the current value of the expAllowVestCde property.
	 *  @return The value of the expAllowVestCde property.
	 *  @see #setExpAllowVestCde
	 */
	@MetaData (size=1)	
	public String getExpAllowVestCde();
	
	/**
	 *  Sets a new value to the expAllowVestDur property.  
	 *  @param value New value for expAllowVestDur property.
	 *  @see #getExpAllowVestDur
	 */
	public void setExpAllowVestDur(Integer value);
	
	/**
	 *  Returns the current value of the expAllowVestDur property.
	 *  @return The value of the expAllowVestDur property.
	 *  @see #setExpAllowVestDur
	 */
	@MetaData (size=4)	
	public Integer getExpAllowVestDur();
	
	/**
	 *  Sets a new value to the abcVestingCode property.  
	 *  @param value New value for abcVestingCode property.
	 *  @see #getAbcVestingCode
	 */
	public void setAbcVestingCode(String value);
	
	/**
	 *  Returns the current value of the abcVestingCode property.
	 *  @return The value of the abcVestingCode property.
	 *  @see #setAbcVestingCode
	 */
	@MetaData (size=1)	
	public String getAbcVestingCode();
	
	/**
	 *  Sets a new value to the abcVestingDur property.  
	 *  @param value New value for abcVestingDur property.
	 *  @see #getAbcVestingDur
	 */
	public void setAbcVestingDur(Integer value);
	
	/**
	 *  Returns the current value of the abcVestingDur property.
	 *  @return The value of the abcVestingDur property.
	 *  @see #setAbcVestingDur
	 */
	@MetaData (size=4)	
	public Integer getAbcVestingDur();
	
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
	 *  Sets a new value to the templateInd property.  
	 *  @param value New value for templateInd property.
	 *  @see #getTemplateInd
	 */
	public void setTemplateInd(String value);
	
	/**
	 *  Returns the current value of the templateInd property.
	 *  @return The value of the templateInd property.
	 *  @see #setTemplateInd
	 */
	@MetaData (size=1)	
	public String getTemplateInd();
	
	/**
	 *  Sets a new value to the templateId property.  
	 *  @param value New value for templateId property.
	 *  @see #getTemplateId
	 */
	public void setTemplateId(String value);
	
	/**
	 *  Returns the current value of the templateId property.
	 *  @return The value of the templateId property.
	 *  @see #setTemplateId
	 */
	@MetaData (size=10)	
	public String getTemplateId();
	
	/**
	 *  Sets a new value to the vestingRule property.  
	 *  @param value New value for vestingRule property.
	 *  @see #getVestingRule
	 */
	public void setVestingRule(String value);
	
	/**
	 *  Returns the current value of the vestingRule property.
	 *  @return The value of the vestingRule property.
	 *  @see #setVestingRule
	 */
	@MetaData (size=1)	
	public String getVestingRule();
	
	/**
	 *  Sets a new value to the durationCalcRule property.  
	 *  @param value New value for durationCalcRule property.
	 *  @see #getDurationCalcRule
	 */
	public void setDurationCalcRule(String value);
	
	/**
	 *  Returns the current value of the durationCalcRule property.
	 *  @return The value of the durationCalcRule property.
	 *  @see #setDurationCalcRule
	 */
	@MetaData (size=1)	
	public String getDurationCalcRule();
	
	/**
	 *  Sets a new value to the replacementContractType property.  
	 *  @param value New value for replacementContractType property.
	 *  @see #getReplacementContractType
	 */
	public void setReplacementContractType(String value);
	
	/**
	 *  Returns the current value of the replacementContractType property.
	 *  @return The value of the replacementContractType property.
	 *  @see #setReplacementContractType
	 */
	@MetaData (size=6)	
	public String getReplacementContractType();
	

}
