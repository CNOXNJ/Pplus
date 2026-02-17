package com.csc.fsg.life.pplus.producer.bo;

import java.util.*;

import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;

/* $#(c)
 * This software contains trade secrets and confidential information,
 * which are proprietary to Computer Sciences Corporation. The use,
 * reproduction, distribution, or disclosure of this software, in whole
 * or in part, without the express written permission of Computer
 * Sciences Corporation is prohibited. This software is also an
 * unpublished work protected under the copyright laws of the United
 * States of America and other countries. If this software becomes
 * published, the following notice shall apply:
 * 
 * Copyright (c) 1994 - 2008 Computer Sciences Corporation,
 * all rights reserved.
 * 
 * This software may be modified only in accordance with the terms of the
 * applicable license agreement.  Any modifications may result in the 
 * voiding of applicable warranties and support services.
 */
 
/**
 * Interface for AgentCommissionTemplatesAcrData object.
 */
public interface AgentCommissionTemplatesAcrData
	extends UserContextAware
{
    
    /**
     * Get the value of companyCde.
     * @return the value of companyCde.
	 * @see #setCompanyCde
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCde();
    	
    /**
     * Set the value of companyCde.
	 * @param value the new value of companyCde.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCde
     */
    public void setCompanyCde(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agntId.
     * @return the value of agntId.
	 * @see #setAgntId
     */
    @MetaData (size=10, scale=0, offset=3, required=false)
    public String getAgntId();
    	
    /**
     * Set the value of agntId.
	 * @param value the new value of agntId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgntId
     */
    public void setAgntId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agntProfile.
     * @return the value of agntProfile.
	 * @see #setAgntProfile
     */
    @MetaData (size=3, scale=0, offset=13, required=false)
    public String getAgntProfile();
    	
    /**
     * Set the value of agntProfile.
	 * @param value the new value of agntProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgntProfile
     */
    public void setAgntProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of compEffDate.
     * @return the value of compEffDate.
	 * @see #setCompEffDate
     */
    @MetaData (size=8, scale=0, offset=16, required=false)
    public Date getCompEffDate();
    	
    /**
     * Set the value of compEffDate.
	 * @param value the new value of compEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompEffDate
     */
    public void setCompEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of superiorAgentId.
     * @return the value of superiorAgentId.
	 * @see #setSuperiorAgentId
     */
    @MetaData (size=10, scale=0, offset=24, required=false)
    public String getSuperiorAgentId();
    	
    /**
     * Set the value of superiorAgentId.
	 * @param value the new value of superiorAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuperiorAgentId
     */
    public void setSuperiorAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of superiorAgentProfile.
     * @return the value of superiorAgentProfile.
	 * @see #setSuperiorAgentProfile
     */
    @MetaData (size=3, scale=0, offset=34, required=false)
    public String getSuperiorAgentProfile();
    	
    /**
     * Set the value of superiorAgentProfile.
	 * @param value the new value of superiorAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSuperiorAgentProfile
     */
    public void setSuperiorAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lstChngeOperator.
     * @return the value of lstChngeOperator.
	 * @see #setLstChngeOperator
     */
    @MetaData (size=8, scale=0, offset=37, required=false)
    public String getLstChngeOperator();
    	
    /**
     * Set the value of lstChngeOperator.
	 * @param value the new value of lstChngeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLstChngeOperator
     */
    public void setLstChngeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lstChngeDate.
     * @return the value of lstChngeDate.
	 * @see #setLstChngeDate
     */
    @MetaData (size=8, scale=0, offset=45, required=false)
    public Date getLstChngeDate();
    	
    /**
     * Set the value of lstChngeDate.
	 * @param value the new value of lstChngeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLstChngeDate
     */
    public void setLstChngeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=53, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentId.
     * @return the value of agentId.
	 * @see #setAgentId
     */
    @MetaData (size=10, scale=0, offset=56, required=false)
    public String getAgentId();
    	
    /**
     * Set the value of agentId.
	 * @param value the new value of agentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentId
     */
    public void setAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentProfile.
     * @return the value of agentProfile.
	 * @see #setAgentProfile
     */
    @MetaData (size=3, scale=0, offset=66, required=false, avref="AgentProfile")
    public String getAgentProfile();
    	
    /**
     * Set the value of agentProfile.
	 * @param value the new value of agentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentProfile
     */
    public void setAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationDate.
     * @return the value of terminationDate.
	 * @see #setTerminationDate
     */
    @MetaData (size=8, scale=0, offset=69, required=false)
    public Date getTerminationDate();
    	
    /**
     * Set the value of terminationDate.
	 * @param value the new value of terminationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationDate
     */
    public void setTerminationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of templateId.
     * @return the value of templateId.
	 * @see #setTemplateId
     */
    @MetaData (size=10, scale=0, offset=77, required=false)
    public String getTemplateId();
    	
    /**
     * Set the value of templateId.
	 * @param value the new value of templateId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateId
     */
    public void setTemplateId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=87, required=false)
    public String getLastChangeOperator();
    	
    /**
     * Set the value of lastChangeOperator.
	 * @param value the new value of lastChangeOperator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeOperator
     */
    public void setLastChangeOperator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeDate.
     * @return the value of lastChangeDate.
	 * @see #setLastChangeDate
     */
    @MetaData (size=8, scale=0, offset=95, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=103, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of hierarchyLevel.
     * @return the value of hierarchyLevel.
	 * @see #setHierarchyLevel
     */
    @MetaData (size=2, scale=0, offset=111, required=false)
    public Long getHierarchyLevel();
    	
    /**
     * Set the value of hierarchyLevel.
	 * @param value the new value of hierarchyLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHierarchyLevel
     */
    public void setHierarchyLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of filler1.
     * @return the value of filler1.
	 * @see #setFiller1
     */
    @MetaData (size=1, scale=0, offset=113, required=false)
    public String getFiller1();
    	
    /**
     * Set the value of filler1.
	 * @param value the new value of filler1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFiller1
     */
    public void setFiller1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of contractTypeCode.
     * @return the value of contractTypeCode.
	 * @see #setContractTypeCode
     */
    @MetaData (size=6, scale=0, offset=114, required=false, avref="ContractTypeCode")
    public String getContractTypeCode();
    	
    /**
     * Set the value of contractTypeCode.
	 * @param value the new value of contractTypeCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getContractTypeCode
     */
    public void setContractTypeCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advancePlanCode.
     * @return the value of advancePlanCode.
	 * @see #setAdvancePlanCode
     */
    @MetaData (size=6, scale=0, offset=120, required=false)
    public String getAdvancePlanCode();
    	
    /**
     * Set the value of advancePlanCode.
	 * @param value the new value of advancePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvancePlanCode
     */
    public void setAdvancePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertLevel.
     * @return the value of revertLevel.
	 * @see #setRevertLevel
     */
    @MetaData (size=2, scale=0, offset=126, required=false)
    public Long getRevertLevel();
    	
    /**
     * Set the value of revertLevel.
	 * @param value the new value of revertLevel.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertLevel
     */
    public void setRevertLevel(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of reversionCode.
     * @return the value of reversionCode.
	 * @see #setReversionCode
     */
    @MetaData (size=1, scale=0, offset=128, required=false)
    public String getReversionCode();
    	
    /**
     * Set the value of reversionCode.
	 * @param value the new value of reversionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReversionCode
     */
    public void setReversionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=129, required=false)
    public String getUserArea1();
    	
    /**
     * Set the value of userArea1.
	 * @param value the new value of userArea1.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea1
     */
    public void setUserArea1(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea2.
     * @return the value of userArea2.
	 * @see #setUserArea2
     */
    @MetaData (size=60, scale=0, offset=189, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of referralFeeInd.
     * @return the value of referralFeeInd.
	 * @see #setReferralFeeInd
     */
    @MetaData (size=1, scale=0, offset=249, required=false)
    public String getReferralFeeInd();
    	
    /**
     * Set the value of referralFeeInd.
	 * @param value the new value of referralFeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReferralFeeInd
     */
    public void setReferralFeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommissionInd.
     * @return the value of netCommissionInd.
	 * @see #setNetCommissionInd
     */
    @MetaData (size=1, scale=0, offset=250, required=false)
    public String getNetCommissionInd();
    	
    /**
     * Set the value of netCommissionInd.
	 * @param value the new value of netCommissionInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommissionInd
     */
    public void setNetCommissionInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of netCommEligibilityDate.
     * @return the value of netCommEligibilityDate.
	 * @see #setNetCommEligibilityDate
     */
    @MetaData (size=8, scale=0, offset=251, required=false)
    public Date getNetCommEligibilityDate();
    	
    /**
     * Set the value of netCommEligibilityDate.
	 * @param value the new value of netCommEligibilityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommEligibilityDate
     */
    public void setNetCommEligibilityDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of terminationReason.
     * @return the value of terminationReason.
	 * @see #setTerminationReason
     */
    @MetaData (size=2, scale=0, offset=259, required=false)
    public String getTerminationReason();
    	
    /**
     * Set the value of terminationReason.
	 * @param value the new value of terminationReason.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTerminationReason
     */
    public void setTerminationReason(String value) throws BusinessObjectException;
    
    /**
     * Get the value of serviceFeeInd.
     * @return the value of serviceFeeInd.
	 * @see #setServiceFeeInd
     */
    @MetaData (size=1, scale=0, offset=261, required=false)
    public String getServiceFeeInd();
    	
    /**
     * Set the value of serviceFeeInd.
	 * @param value the new value of serviceFeeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServiceFeeInd
     */
    public void setServiceFeeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of expenseAllowanceInd.
     * @return the value of expenseAllowanceInd.
	 * @see #setExpenseAllowanceInd
     */
    @MetaData (size=1, scale=0, offset=262, required=false)
    public String getExpenseAllowanceInd();
    	
    /**
     * Set the value of expenseAllowanceInd.
	 * @param value the new value of expenseAllowanceInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getExpenseAllowanceInd
     */
    public void setExpenseAllowanceInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of regionNumber.
     * @return the value of regionNumber.
	 * @see #setRegionNumber
     */
    @MetaData (size=5, scale=0, offset=263, required=false)
    public String getRegionNumber();
    	
    /**
     * Set the value of regionNumber.
	 * @param value the new value of regionNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRegionNumber
     */
    public void setRegionNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of waccIndicator.
     * @return the value of waccIndicator.
	 * @see #setWaccIndicator
     */
    @MetaData (size=1, scale=0, offset=268, required=false)
    public String getWaccIndicator();
    	
    /**
     * Set the value of waccIndicator.
	 * @param value the new value of waccIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getWaccIndicator
     */
    public void setWaccIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of dartEffectiveDate.
     * @return the value of dartEffectiveDate.
	 * @see #setDartEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=269, required=false)
    public Date getDartEffectiveDate();
    	
    /**
     * Set the value of dartEffectiveDate.
	 * @param value the new value of dartEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartEffectiveDate
     */
    public void setDartEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of dartTerminDate.
     * @return the value of dartTerminDate.
	 * @see #setDartTerminDate
     */
    @MetaData (size=8, scale=0, offset=277, required=false)
    public Date getDartTerminDate();
    	
    /**
     * Set the value of dartTerminDate.
	 * @param value the new value of dartTerminDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDartTerminDate
     */
    public void setDartTerminDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of agentTermStatus.
     * @return the value of agentTermStatus.
	 * @see #setAgentTermStatus
     */
    @MetaData (size=1, scale=0, offset=285, required=false)
    public String getAgentTermStatus();
    	
    /**
     * Set the value of agentTermStatus.
	 * @param value the new value of agentTermStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentTermStatus
     */
    public void setAgentTermStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ficaInd.
     * @return the value of ficaInd.
	 * @see #setFicaInd
     */
    @MetaData (size=1, scale=0, offset=286, required=false)
    public String getFicaInd();
    	
    /**
     * Set the value of ficaInd.
	 * @param value the new value of ficaInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFicaInd
     */
    public void setFicaInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of translNumber.
     * @return the value of translNumber.
	 * @see #setTranslNumber
     */
    @MetaData (size=10, scale=0, offset=287, required=false)
    public String getTranslNumber();
    	
    /**
     * Set the value of translNumber.
	 * @param value the new value of translNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTranslNumber
     */
    public void setTranslNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=297, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of brokerDealerNum.
     * @return the value of brokerDealerNum.
	 * @see #setBrokerDealerNum
     */
    @MetaData (size=5, scale=0, offset=323, required=false)
    public String getBrokerDealerNum();
    	
    /**
     * Set the value of brokerDealerNum.
	 * @param value the new value of brokerDealerNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBrokerDealerNum
     */
    public void setBrokerDealerNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of bdBranchNum.
     * @return the value of bdBranchNum.
	 * @see #setBdBranchNum
     */
    @MetaData (size=9, scale=0, offset=328, required=false)
    public String getBdBranchNum();
    	
    /**
     * Set the value of bdBranchNum.
	 * @param value the new value of bdBranchNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBdBranchNum
     */
    public void setBdBranchNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of osjInd.
     * @return the value of osjInd.
	 * @see #setOsjInd
     */
    @MetaData (size=6, scale=0, offset=337, required=false)
    public String getOsjInd();
    	
    /**
     * Set the value of osjInd.
	 * @param value the new value of osjInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOsjInd
     */
    public void setOsjInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of otherBdCode.
     * @return the value of otherBdCode.
	 * @see #setOtherBdCode
     */
    @MetaData (size=9, scale=0, offset=343, required=false)
    public String getOtherBdCode();
    	
    /**
     * Set the value of otherBdCode.
	 * @param value the new value of otherBdCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOtherBdCode
     */
    public void setOtherBdCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of houseAccount.
     * @return the value of houseAccount.
	 * @see #setHouseAccount
     */
    @MetaData (size=1, scale=0, offset=352, required=false)
    public String getHouseAccount();
    	
    /**
     * Set the value of houseAccount.
	 * @param value the new value of houseAccount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHouseAccount
     */
    public void setHouseAccount(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateInd.
     * @return the value of templateInd.
	 * @see #setTemplateInd
     */
    @MetaData (size=1, scale=0, offset=353, required=false)
    public String getTemplateInd();
    	
    /**
     * Set the value of templateInd.
	 * @param value the new value of templateInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateInd
     */
    public void setTemplateInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateSupId.
     * @return the value of templateSupId.
	 * @see #setTemplateSupId
     */
    @MetaData (size=10, scale=0, offset=354, required=false)
    public String getTemplateSupId();
    	
    /**
     * Set the value of templateSupId.
	 * @param value the new value of templateSupId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateSupId
     */
    public void setTemplateSupId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of templateSupPro.
     * @return the value of templateSupPro.
	 * @see #setTemplateSupPro
     */
    @MetaData (size=3, scale=0, offset=364, required=false, avref="AgentProfile")
    public String getTemplateSupPro();
    	
    /**
     * Set the value of templateSupPro.
	 * @param value the new value of templateSupPro.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTemplateSupPro
     */
    public void setTemplateSupPro(String value) throws BusinessObjectException;
    
    /**
     * Get the value of positionTypeInd.
     * @return the value of positionTypeInd.
	 * @see #setPositionTypeInd
     */
    @MetaData (size=2, scale=0, offset=367, required=false)
    public String getPositionTypeInd();
    	
    /**
     * Set the value of positionTypeInd.
	 * @param value the new value of positionTypeInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPositionTypeInd
     */
    public void setPositionTypeInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of positionTypeIndNum.
     * @return the value of positionTypeIndNum.
	 * @see #setPositionTypeIndNum
     */
    @MetaData (size=2, scale=0, offset=367, required=false)
    public Long getPositionTypeIndNum();
    	
    /**
     * Set the value of positionTypeIndNum.
	 * @param value the new value of positionTypeIndNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPositionTypeIndNum
     */
    public void setPositionTypeIndNum(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of distTableId.
     * @return the value of distTableId.
	 * @see #setDistTableId
     */
    @MetaData (size=3, scale=0, offset=369, required=false)
    public String getDistTableId();
    	
    /**
     * Set the value of distTableId.
	 * @param value the new value of distTableId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDistTableId
     */
    public void setDistTableId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertAgentId.
     * @return the value of revertAgentId.
	 * @see #setRevertAgentId
     */
    @MetaData (size=10, scale=0, offset=372, required=false)
    public String getRevertAgentId();
    	
    /**
     * Set the value of revertAgentId.
	 * @param value the new value of revertAgentId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertAgentId
     */
    public void setRevertAgentId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of revertAgentPro.
     * @return the value of revertAgentPro.
	 * @see #setRevertAgentPro
     */
    @MetaData (size=3, scale=0, offset=382, required=false)
    public String getRevertAgentPro();
    	
    /**
     * Set the value of revertAgentPro.
	 * @param value the new value of revertAgentPro.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRevertAgentPro
     */
    public void setRevertAgentPro(String value) throws BusinessObjectException;
    
    /**
     * Get the value of serviceDate.
     * @return the value of serviceDate.
	 * @see #setServiceDate
     */
    @MetaData (size=8, scale=0, offset=385, required=false)
    public Date getServiceDate();
    	
    /**
     * Set the value of serviceDate.
	 * @param value the new value of serviceDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServiceDate
     */
    public void setServiceDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of initialCreateTimestamp.
     * @return the value of initialCreateTimestamp.
	 * @see #setInitialCreateTimestamp
     */
    @MetaData (size=26, scale=0, offset=393, required=false)
    public String getInitialCreateTimestamp();
    	
    /**
     * Set the value of initialCreateTimestamp.
	 * @param value the new value of initialCreateTimestamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInitialCreateTimestamp
     */
    public void setInitialCreateTimestamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cafVestingCode.
     * @return the value of cafVestingCode.
	 * @see #setCafVestingCode
     */
    @MetaData (size=2, scale=0, offset=419, required=false)
    public String getCafVestingCode();
    	
    /**
     * Set the value of cafVestingCode.
	 * @param value the new value of cafVestingCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCafVestingCode
     */
    public void setCafVestingCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of AgentCommissionTemplatesAcrDataPlanTableOverrideData.
	 * @return the value of AgentCommissionTemplatesAcrDataPlanTableOverrideData
     */
    @MetaData (size=15, occurrenceCount=20, offset=421)
    public List<AgentCommissionTemplatesAcrDataPlanTableOverrideData> getAgentCommissionTemplatesAcrDataPlanTableOverrideData();
    
    /**
     * Create an new instance of AgentCommissionTemplatesAcrDataPlanTableOverrideDataCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public AgentCommissionTemplatesAcrDataPlanTableOverrideData createAgentCommissionTemplatesAcrDataPlanTableOverrideData() throws BusinessObjectException;
    
    /**
	 * Remove an object from the AgentCommissionTemplatesAcrDataPlanTableOverrideData list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeAgentCommissionTemplatesAcrDataPlanTableOverrideData(AgentCommissionTemplatesAcrDataPlanTableOverrideData value) throws BusinessObjectException;
    
}
