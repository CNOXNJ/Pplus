package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the ADVANCE table.
**/
public interface AdvanceModel 
	extends UserContextAware{

	/**
	 *  Sets a new value to the companyCode property.  
	 *  @param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value);
	
	/**
	 *  Returns the current value of the companyCode property.
     *
     *  @@MetaData (size=3)
     *
	 *  @return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode();
	
	/**
	 *  Sets a new value to the policyNumber property.  
	 *  @param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Returns the current value of the policyNumber property.
     *
     *  @@MetaData (size=15)
     *
	 *  @return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber();
	
	/**
	 *  Sets a new value to the producerGrpCode property.  
	 *  @param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value);
	
	/**
	 *  Returns the current value of the producerGrpCode property.
     *
     *  @@MetaData (size=2)
     *
	 *  @return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	public String getProducerGrpCode();
	
	/**
	 *  Sets a new value to the lvl1AgentRoleCd property.  
	 *  @param value New value for lvl1AgentRoleCd property.
	 *  @see #getLvl1AgentRoleCd
	 */
	public void setLvl1AgentRoleCd(String value);
	
	/**
	 *  Returns the current value of the lvl1AgentRoleCd property.
     *
     *  @@MetaData (size=2)
     *
	 *  @return The value of the lvl1AgentRoleCd property.
	 *  @see #setLvl1AgentRoleCd
	 */
	public String getLvl1AgentRoleCd();
	
	/**
	 *  Sets a new value to the level1AgentId property.  
	 *  @param value New value for level1AgentId property.
	 *  @see #getLevel1AgentId
	 */
	public void setLevel1AgentId(String value);
	
	/**
	 *  Returns the current value of the level1AgentId property.
     *
     *  @@MetaData (size=10)
     *
	 *  @return The value of the level1AgentId property.
	 *  @see #setLevel1AgentId
	 */
	public String getLevel1AgentId();
	
	/**
	 *  Sets a new value to the level1AgentPro property.  
	 *  @param value New value for level1AgentPro property.
	 *  @see #getLevel1AgentPro
	 */
	public void setLevel1AgentPro(String value);
	
	/**
	 *  Returns the current value of the level1AgentPro property.
     *
     *  @@MetaData (size=3)
     *
	 *  @return The value of the level1AgentPro property.
	 *  @see #setLevel1AgentPro
	 */
	public String getLevel1AgentPro();
	
	/**
	 *  Sets a new value to the agentId property.  
	 *  @param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value);
	
	/**
	 *  Returns the current value of the agentId property.
     *
     *  @@MetaData (size=10)
     *
	 *  @return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId();
	
	/**
	 *  Sets a new value to the agentProfile property.  
	 *  @param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value);
	
	/**
	 *  Returns the current value of the agentProfile property.
     *
     *  @@MetaData (size=3)
     *
	 *  @return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile();
	
	/**
	 *  Sets a new value to the coverageSeqNo property.  
	 *  @param value New value for coverageSeqNo property.
	 *  @see #getCoverageSeqNo
	 */
	public void setCoverageSeqNo(String value);
	
	/**
	 *  Returns the current value of the coverageSeqNo property.
     *
     *  @@MetaData (size=2)
     *
	 *  @return The value of the coverageSeqNo property.
	 *  @see #setCoverageSeqNo
	 */
	public String getCoverageSeqNo();
	
	/**
	 *  Sets a new value to the advEffectiveDte property.  
	 *  @param value New value for advEffectiveDte property.
	 *  @see #getAdvEffectiveDte
	 */
	public void setAdvEffectiveDte(Date value);
	
	/**
	 *  Returns the current value of the advEffectiveDte property.
	 *  @return The value of the advEffectiveDte property.
	 *  @see #setAdvEffectiveDte
	 */
	public Date getAdvEffectiveDte();
	
	/**
	 *  Sets a new value to the initialAdvAmt property.  
	 *  @param value New value for initialAdvAmt property.
	 *  @see #getInitialAdvAmt
	 */
	public void setInitialAdvAmt(Double value);
	
	/**
	 *  Returns the current value of the initialAdvAmt property.
     *
     *  @@MetaData (size=13, scale=2)
     *
	 *  @return The value of the initialAdvAmt property.
	 *  @see #setInitialAdvAmt
	 */
	public Double getInitialAdvAmt();
	
	/**
	 *  Sets a new value to the offsetRecoupTot property.  
	 *  @param value New value for offsetRecoupTot property.
	 *  @see #getOffsetRecoupTot
	 */
	public void setOffsetRecoupTot(Double value);
	
	/**
	 *  Returns the current value of the offsetRecoupTot property.
     *
     *  @@MetaData (size=13, scale=2)
     *
	 *  @return The value of the offsetRecoupTot property.
	 *  @see #setOffsetRecoupTot
	 */
	public Double getOffsetRecoupTot();
	
	/**
	 *  Sets a new value to the schedRecoupDte property.  
	 *  @param value New value for schedRecoupDte property.
	 *  @see #getSchedRecoupDte
	 */
	public void setSchedRecoupDte(Date value);
	
	/**
	 *  Returns the current value of the schedRecoupDte property.
	 *  @return The value of the schedRecoupDte property.
	 *  @see #setSchedRecoupDte
	 */
	public Date getSchedRecoupDte();
	
	/**
	 *  Sets a new value to the advanceToDte property.  
	 *  @param value New value for advanceToDte property.
	 *  @see #getAdvanceToDte
	 */
	public void setAdvanceToDte(Date value);
	
	/**
	 *  Returns the current value of the advanceToDte property.
	 *  @return The value of the advanceToDte property.
	 *  @see #setAdvanceToDte
	 */
	public Date getAdvanceToDte();
	
	/**
	 *  Sets a new value to the userArea1 property.  
	 *  @param value New value for userArea1 property.
	 *  @see #getUserArea1
	 */
	public void setUserArea1(String value);
	
	/**
	 *  Returns the current value of the userArea1 property.
     *
     *  @@MetaData (size=60)
     *
	 *  @return The value of the userArea1 property.
	 *  @see #setUserArea1
	 */
	public String getUserArea1();
	

}
