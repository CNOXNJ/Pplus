package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the ACR table.
**/
public interface AcrModel 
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
	 *  Sets a new value to the agentProfile property.  
	 *  @param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value);
	
	/**
	 *  Returns the current value of the agentProfile property.
	 *  @return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	@MetaData (size=3)	
	public String getAgentProfile();
	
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
	 *  Sets a new value to the hierarchyLevel property.  
	 *  @param value New value for hierarchyLevel property.
	 *  @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(Integer value);
	
	/**
	 *  Returns the current value of the hierarchyLevel property.
	 *  @return The value of the hierarchyLevel property.
	 *  @see #setHierarchyLevel
	 */
	@MetaData (size=4)	
	public Integer getHierarchyLevel();
	
	/**
	 *  Sets a new value to the contractTypeCode property.  
	 *  @param value New value for contractTypeCode property.
	 *  @see #getContractTypeCode
	 */
	public void setContractTypeCode(String value);
	
	/**
	 *  Returns the current value of the contractTypeCode property.
	 *  @return The value of the contractTypeCode property.
	 *  @see #setContractTypeCode
	 */
	@MetaData (size=6)	
	public String getContractTypeCode();
	
	/**
	 *  Sets a new value to the advancePlanCode property.  
	 *  @param value New value for advancePlanCode property.
	 *  @see #getAdvancePlanCode
	 */
	public void setAdvancePlanCode(String value);
	
	/**
	 *  Returns the current value of the advancePlanCode property.
	 *  @return The value of the advancePlanCode property.
	 *  @see #setAdvancePlanCode
	 */
	@MetaData (size=6)	
	public String getAdvancePlanCode();
	
	/**
	 *  Sets a new value to the revertLevel property.  
	 *  @param value New value for revertLevel property.
	 *  @see #getRevertLevel
	 */
	public void setRevertLevel(Integer value);
	
	/**
	 *  Returns the current value of the revertLevel property.
	 *  @return The value of the revertLevel property.
	 *  @see #setRevertLevel
	 */
	@MetaData (size=4)	
	public Integer getRevertLevel();
	
	/**
	 *  Sets a new value to the reversionCode property.  
	 *  @param value New value for reversionCode property.
	 *  @see #getReversionCode
	 */
	public void setReversionCode(String value);
	
	/**
	 *  Returns the current value of the reversionCode property.
	 *  @return The value of the reversionCode property.
	 *  @see #setReversionCode
	 */
	@MetaData (size=1)	
	public String getReversionCode();
	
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
	 *  Sets a new value to the referralFeeInd property.  
	 *  @param value New value for referralFeeInd property.
	 *  @see #getReferralFeeInd
	 */
	public void setReferralFeeInd(String value);
	
	/**
	 *  Returns the current value of the referralFeeInd property.
	 *  @return The value of the referralFeeInd property.
	 *  @see #setReferralFeeInd
	 */
	@MetaData (size=1)	
	public String getReferralFeeInd();
	
	/**
	 *  Sets a new value to the netCommissionInd property.  
	 *  @param value New value for netCommissionInd property.
	 *  @see #getNetCommissionInd
	 */
	public void setNetCommissionInd(String value);
	
	/**
	 *  Returns the current value of the netCommissionInd property.
	 *  @return The value of the netCommissionInd property.
	 *  @see #setNetCommissionInd
	 */
	@MetaData (size=1)	
	public String getNetCommissionInd();
	
	/**
	 *  Sets a new value to the netCommEligDte property.  
	 *  @param value New value for netCommEligDte property.
	 *  @see #getNetCommEligDte
	 */
	public void setNetCommEligDte(Date value);
	
	/**
	 *  Returns the current value of the netCommEligDte property.
	 *  @return The value of the netCommEligDte property.
	 *  @see #setNetCommEligDte
	 */
	public Date getNetCommEligDte();
	
	/**
	 *  Sets a new value to the terminationReason property.  
	 *  @param value New value for terminationReason property.
	 *  @see #getTerminationReason
	 */
	public void setTerminationReason(String value);
	
	/**
	 *  Returns the current value of the terminationReason property.
	 *  @return The value of the terminationReason property.
	 *  @see #setTerminationReason
	 */
	@MetaData (size=2)	
	public String getTerminationReason();
	
	/**
	 *  Sets a new value to the serviceFeeInd property.  
	 *  @param value New value for serviceFeeInd property.
	 *  @see #getServiceFeeInd
	 */
	public void setServiceFeeInd(String value);
	
	/**
	 *  Returns the current value of the serviceFeeInd property.
	 *  @return The value of the serviceFeeInd property.
	 *  @see #setServiceFeeInd
	 */
	@MetaData (size=1)	
	public String getServiceFeeInd();
	
	/**
	 *  Sets a new value to the expenseAllowInd property.  
	 *  @param value New value for expenseAllowInd property.
	 *  @see #getExpenseAllowInd
	 */
	public void setExpenseAllowInd(String value);
	
	/**
	 *  Returns the current value of the expenseAllowInd property.
	 *  @return The value of the expenseAllowInd property.
	 *  @see #setExpenseAllowInd
	 */
	@MetaData (size=1)	
	public String getExpenseAllowInd();
	
	/**
	 *  Sets a new value to the regionNumber property.  
	 *  @param value New value for regionNumber property.
	 *  @see #getRegionNumber
	 */
	public void setRegionNumber(String value);
	
	/**
	 *  Returns the current value of the regionNumber property.
	 *  @return The value of the regionNumber property.
	 *  @see #setRegionNumber
	 */
	@MetaData (size=5)	
	public String getRegionNumber();
	
	/**
	 *  Sets a new value to the waccIndicator property.  
	 *  @param value New value for waccIndicator property.
	 *  @see #getWaccIndicator
	 */
	public void setWaccIndicator(String value);
	
	/**
	 *  Returns the current value of the waccIndicator property.
	 *  @return The value of the waccIndicator property.
	 *  @see #setWaccIndicator
	 */
	@MetaData (size=1)	
	public String getWaccIndicator();
	
	/**
	 *  Sets a new value to the dartEffectiveDte property.  
	 *  @param value New value for dartEffectiveDte property.
	 *  @see #getDartEffectiveDte
	 */
	public void setDartEffectiveDte(Date value);
	
	/**
	 *  Returns the current value of the dartEffectiveDte property.
	 *  @return The value of the dartEffectiveDte property.
	 *  @see #setDartEffectiveDte
	 */
	public Date getDartEffectiveDte();
	
	/**
	 *  Sets a new value to the dartTerminDte property.  
	 *  @param value New value for dartTerminDte property.
	 *  @see #getDartTerminDte
	 */
	public void setDartTerminDte(Date value);
	
	/**
	 *  Returns the current value of the dartTerminDte property.
	 *  @return The value of the dartTerminDte property.
	 *  @see #setDartTerminDte
	 */
	public Date getDartTerminDte();
	
	/**
	 *  Sets a new value to the agentTerminStat property.  
	 *  @param value New value for agentTerminStat property.
	 *  @see #getAgentTerminStat
	 */
	public void setAgentTerminStat(String value);
	
	/**
	 *  Returns the current value of the agentTerminStat property.
	 *  @return The value of the agentTerminStat property.
	 *  @see #setAgentTerminStat
	 */
	@MetaData (size=1)	
	public String getAgentTerminStat();
	
	/**
	 *  Sets a new value to the ficaInd property.  
	 *  @param value New value for ficaInd property.
	 *  @see #getFicaInd
	 */
	public void setFicaInd(String value);
	
	/**
	 *  Returns the current value of the ficaInd property.
	 *  @return The value of the ficaInd property.
	 *  @see #setFicaInd
	 */
	@MetaData (size=1)	
	public String getFicaInd();
	
	/**
	 *  Sets a new value to the translNumber property.  
	 *  @param value New value for translNumber property.
	 *  @see #getTranslNumber
	 */
	public void setTranslNumber(String value);
	
	/**
	 *  Returns the current value of the translNumber property.
	 *  @return The value of the translNumber property.
	 *  @see #setTranslNumber
	 */
	@MetaData (size=10)	
	public String getTranslNumber();
	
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
	 *  Sets a new value to the templateSupId property.  
	 *  @param value New value for templateSupId property.
	 *  @see #getTemplateSupId
	 */
	public void setTemplateSupId(String value);
	
	/**
	 *  Returns the current value of the templateSupId property.
	 *  @return The value of the templateSupId property.
	 *  @see #setTemplateSupId
	 */
	@MetaData (size=10)	
	public String getTemplateSupId();
	
	/**
	 *  Sets a new value to the templateSupPro property.  
	 *  @param value New value for templateSupPro property.
	 *  @see #getTemplateSupPro
	 */
	public void setTemplateSupPro(String value);
	
	/**
	 *  Returns the current value of the templateSupPro property.
	 *  @return The value of the templateSupPro property.
	 *  @see #setTemplateSupPro
	 */
	@MetaData (size=3)	
	public String getTemplateSupPro();
	
	/**
	 *  Sets a new value to the brokerDealerNum property.  
	 *  @param value New value for brokerDealerNum property.
	 *  @see #getBrokerDealerNum
	 */
	public void setBrokerDealerNum(String value);
	
	/**
	 *  Returns the current value of the brokerDealerNum property.
	 *  @return The value of the brokerDealerNum property.
	 *  @see #setBrokerDealerNum
	 */
	@MetaData (size=5)	
	public String getBrokerDealerNum();
	
	/**
	 *  Sets a new value to the bdBranchNum property.  
	 *  @param value New value for bdBranchNum property.
	 *  @see #getBdBranchNum
	 */
	public void setBdBranchNum(String value);
	
	/**
	 *  Returns the current value of the bdBranchNum property.
	 *  @return The value of the bdBranchNum property.
	 *  @see #setBdBranchNum
	 */
	@MetaData (size=9)	
	public String getBdBranchNum();
	
	/**
	 *  Sets a new value to the otherBdCode property.  
	 *  @param value New value for otherBdCode property.
	 *  @see #getOtherBdCode
	 */
	public void setOtherBdCode(String value);
	
	/**
	 *  Returns the current value of the otherBdCode property.
	 *  @return The value of the otherBdCode property.
	 *  @see #setOtherBdCode
	 */
	@MetaData (size=9)	
	public String getOtherBdCode();
	
	/**
	 *  Sets a new value to the osjInd property.  
	 *  @param value New value for osjInd property.
	 *  @see #getOsjInd
	 */
	public void setOsjInd(String value);
	
	/**
	 *  Returns the current value of the osjInd property.
	 *  @return The value of the osjInd property.
	 *  @see #setOsjInd
	 */
	@MetaData (size=6)	
	public String getOsjInd();
	
	/**
	 *  Sets a new value to the houseAccount property.  
	 *  @param value New value for houseAccount property.
	 *  @see #getHouseAccount
	 */
	public void setHouseAccount(String value);
	
	/**
	 *  Returns the current value of the houseAccount property.
	 *  @return The value of the houseAccount property.
	 *  @see #setHouseAccount
	 */
	@MetaData (size=1)	
	public String getHouseAccount();
	
	/**
	 *  Sets a new value to the positionTypeInd property.  
	 *  @param value New value for positionTypeInd property.
	 *  @see #getPositionTypeInd
	 */
	public void setPositionTypeInd(String value);
	
	/**
	 *  Returns the current value of the positionTypeInd property.
	 *  @return The value of the positionTypeInd property.
	 *  @see #setPositionTypeInd
	 */
	@MetaData (size=2)	
	public String getPositionTypeInd();
	
	/**
	 *  Sets a new value to the distTableId property.  
	 *  @param value New value for distTableId property.
	 *  @see #getDistTableId
	 */
	public void setDistTableId(String value);
	
	/**
	 *  Returns the current value of the distTableId property.
	 *  @return The value of the distTableId property.
	 *  @see #setDistTableId
	 */
	@MetaData (size=3)	
	public String getDistTableId();
	
	/**
	 *  Sets a new value to the revertAgentId property.  
	 *  @param value New value for revertAgentId property.
	 *  @see #getRevertAgentId
	 */
	public void setRevertAgentId(String value);
	
	/**
	 *  Returns the current value of the revertAgentId property.
	 *  @return The value of the revertAgentId property.
	 *  @see #setRevertAgentId
	 */
	@MetaData (size=10)	
	public String getRevertAgentId();
	
	/**
	 *  Sets a new value to the revertAgentPro property.  
	 *  @param value New value for revertAgentPro property.
	 *  @see #getRevertAgentPro
	 */
	public void setRevertAgentPro(String value);
	
	/**
	 *  Returns the current value of the revertAgentPro property.
	 *  @return The value of the revertAgentPro property.
	 *  @see #setRevertAgentPro
	 */
	@MetaData (size=3)	
	public String getRevertAgentPro();
	
	/**
	 *  Sets a new value to the serviceDate property.  
	 *  @param value New value for serviceDate property.
	 *  @see #getServiceDate
	 */
	public void setServiceDate(Date value);
	
	/**
	 *  Returns the current value of the serviceDate property.
	 *  @return The value of the serviceDate property.
	 *  @see #setServiceDate
	 */
	public Date getServiceDate();
	

}
