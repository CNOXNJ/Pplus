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
 * Interface for PolicyAddTrxTransactionInformation object.
 */
public interface PolicyAddTrxTransactionInformation
	extends UserContextAware
{
    
    /**
     * Get the value of insuredLastName.
     * @return the value of insuredLastName.
	 * @see #setInsuredLastName
     */
    @MetaData (size=35, scale=0, offset=0, required=false)
    public String getInsuredLastName();
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of anticipatedAnnualPrem.
     * @return the value of anticipatedAnnualPrem.
	 * @see #setAnticipatedAnnualPrem
     */
    @MetaData (size=11, scale=2, offset=35, required=false)
    public Double getAnticipatedAnnualPrem();
    	
    /**
     * Set the value of anticipatedAnnualPrem.
	 * @param value the new value of anticipatedAnnualPrem.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAnticipatedAnnualPrem
     */
    public void setAnticipatedAnnualPrem(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of modalPremium.
     * @return the value of modalPremium.
	 * @see #setModalPremium
     */
    @MetaData (size=11, scale=2, offset=41, required=false)
    public Double getModalPremium();
    	
    /**
     * Set the value of modalPremium.
	 * @param value the new value of modalPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getModalPremium
     */
    public void setModalPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageFaceAmount.
     * @return the value of coverageFaceAmount.
	 * @see #setCoverageFaceAmount
     */
    @MetaData (size=11, scale=2, offset=47, required=false)
    public Double getCoverageFaceAmount();
    	
    /**
     * Set the value of coverageFaceAmount.
	 * @param value the new value of coverageFaceAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageFaceAmount
     */
    public void setCoverageFaceAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of issueState.
     * @return the value of issueState.
	 * @see #setIssueState
     */
    @MetaData (size=3, scale=0, offset=53, required=false)
    public String getIssueState();
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueState
     */
    public void setIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueDate.
     * @return the value of issueDate.
	 * @see #setIssueDate
     */
    @MetaData (size=8, scale=0, offset=56, required=false)
    public Date getIssueDate();
    	
    /**
     * Set the value of issueDate.
	 * @param value the new value of issueDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueDate
     */
    public void setIssueDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of policyStatus.
     * @return the value of policyStatus.
	 * @see #setPolicyStatus
     */
    @MetaData (size=1, scale=0, offset=64, required=false)
    public String getPolicyStatus();
    	
    /**
     * Set the value of policyStatus.
	 * @param value the new value of policyStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyStatus
     */
    public void setPolicyStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statutoryCompanyCode.
     * @return the value of statutoryCompanyCode.
	 * @see #setStatutoryCompanyCode
     */
    @MetaData (size=3, scale=0, offset=65, required=false)
    public String getStatutoryCompanyCode();
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productCode.
     * @return the value of productCode.
	 * @see #setProductCode
     */
    @MetaData (size=2, scale=0, offset=68, required=false)
    public String getProductCode();
    	
    /**
     * Set the value of productCode.
	 * @param value the new value of productCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductCode
     */
    public void setProductCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionIndicator.
     * @return the value of commissionIndicator.
	 * @see #setCommissionIndicator
     */
    @MetaData (size=1, scale=0, offset=70, required=false)
    public String getCommissionIndicator();
    	
    /**
     * Set the value of commissionIndicator.
	 * @param value the new value of commissionIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionIndicator
     */
    public void setCommissionIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceIndicator.
     * @return the value of advanceIndicator.
	 * @see #setAdvanceIndicator
     */
    @MetaData (size=1, scale=0, offset=71, required=false)
    public String getAdvanceIndicator();
    	
    /**
     * Set the value of advanceIndicator.
	 * @param value the new value of advanceIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceIndicator
     */
    public void setAdvanceIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billingClientNumber.
     * @return the value of billingClientNumber.
	 * @see #setBillingClientNumber
     */
    @MetaData (size=15, scale=0, offset=72, required=false)
    public String getBillingClientNumber();
    	
    /**
     * Set the value of billingClientNumber.
	 * @param value the new value of billingClientNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingClientNumber
     */
    public void setBillingClientNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billingFrequency.
     * @return the value of billingFrequency.
	 * @see #setBillingFrequency
     */
    @MetaData (size=2, scale=0, offset=87, required=false)
    public String getBillingFrequency();
    	
    /**
     * Set the value of billingFrequency.
	 * @param value the new value of billingFrequency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingFrequency
     */
    public void setBillingFrequency(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billOptionCode.
     * @return the value of billOptionCode.
	 * @see #setBillOptionCode
     */
    @MetaData (size=1, scale=0, offset=89, required=false)
    public String getBillOptionCode();
    	
    /**
     * Set the value of billOptionCode.
	 * @param value the new value of billOptionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillOptionCode
     */
    public void setBillOptionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyAddTrxTransactionInformationBillingSkipInformation.
	 * @return the value of PolicyAddTrxTransactionInformationBillingSkipInformation
     */
    @MetaData (size=10, occurrenceCount=2, offset=90)
    public List<PolicyAddTrxTransactionInformationBillingSkipInformation> getPolicyAddTrxTransactionInformationBillingSkipInformation();
    
    /**
     * Create an new instance of PolicyAddTrxTransactionInformationBillingSkipInformationCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyAddTrxTransactionInformationBillingSkipInformation createPolicyAddTrxTransactionInformationBillingSkipInformation() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyAddTrxTransactionInformationBillingSkipInformation list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyAddTrxTransactionInformationBillingSkipInformation(PolicyAddTrxTransactionInformationBillingSkipInformation value) throws BusinessObjectException;
    
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=110, required=false)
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
    @MetaData (size=60, scale=0, offset=170, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueAge.
     * @return the value of issueAge.
	 * @see #setIssueAge
     */
    @MetaData (size=3, scale=0, offset=230, required=false)
    public Long getIssueAge();
    	
    /**
     * Set the value of issueAge.
	 * @param value the new value of issueAge.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueAge
     */
    public void setIssueAge(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of coveragePlanCode.
     * @return the value of coveragePlanCode.
	 * @see #setCoveragePlanCode
     */
    @MetaData (size=6, scale=0, offset=232, required=false)
    public String getCoveragePlanCode();
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyAddTrxTransactionInformationProducerInfo.
	 * @return the value of PolicyAddTrxTransactionInformationProducerInfo
     */
    @MetaData (size=28, occurrenceCount=10, offset=238)
    public List<PolicyAddTrxTransactionInformationProducerInfo> getPolicyAddTrxTransactionInformationProducerInfo();
    
    /**
     * Create an new instance of PolicyAddTrxTransactionInformationProducerInfoCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyAddTrxTransactionInformationProducerInfo createPolicyAddTrxTransactionInformationProducerInfo() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyAddTrxTransactionInformationProducerInfo list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyAddTrxTransactionInformationProducerInfo(PolicyAddTrxTransactionInformationProducerInfo value) throws BusinessObjectException;
    
    
    /**
     * Get the value of lineOfBusinessCode.
     * @return the value of lineOfBusinessCode.
	 * @see #setLineOfBusinessCode
     */
    @MetaData (size=3, scale=0, offset=518, required=false)
    public String getLineOfBusinessCode();
    	
    /**
     * Set the value of lineOfBusinessCode.
	 * @param value the new value of lineOfBusinessCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLineOfBusinessCode
     */
    public void setLineOfBusinessCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgencyCode.
     * @return the value of servicingAgencyCode.
	 * @see #setServicingAgencyCode
     */
    @MetaData (size=6, scale=0, offset=521, required=false)
    public String getServicingAgencyCode();
    	
    /**
     * Set the value of servicingAgencyCode.
	 * @param value the new value of servicingAgencyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgencyCode
     */
    public void setServicingAgencyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgent.
     * @return the value of servicingAgent.
	 * @see #setServicingAgent
     */
    @MetaData (size=10, scale=0, offset=527, required=false)
    public String getServicingAgent();
    	
    /**
     * Set the value of servicingAgent.
	 * @param value the new value of servicingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgent
     */
    public void setServicingAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of servicingAgentProfile.
     * @return the value of servicingAgentProfile.
	 * @see #setServicingAgentProfile
     */
    @MetaData (size=3, scale=0, offset=537, required=false)
    public String getServicingAgentProfile();
    	
    /**
     * Set the value of servicingAgentProfile.
	 * @param value the new value of servicingAgentProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getServicingAgentProfile
     */
    public void setServicingAgentProfile(String value) throws BusinessObjectException;
    
    /**
     * Get the value of applicationSignedDate.
     * @return the value of applicationSignedDate.
	 * @see #setApplicationSignedDate
     */
    @MetaData (size=8, scale=0, offset=540, required=true)
    public Date getApplicationSignedDate();
    	
    /**
     * Set the value of applicationSignedDate.
	 * @param value the new value of applicationSignedDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApplicationSignedDate
     */
    public void setApplicationSignedDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of totalPolicyAdvances.
     * @return the value of totalPolicyAdvances.
	 * @see #setTotalPolicyAdvances
     */
    @MetaData (size=11, scale=2, offset=548, required=false)
    public Double getTotalPolicyAdvances();
    	
    /**
     * Set the value of totalPolicyAdvances.
	 * @param value the new value of totalPolicyAdvances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalPolicyAdvances
     */
    public void setTotalPolicyAdvances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of totalPolicyRecoupments.
     * @return the value of totalPolicyRecoupments.
	 * @see #setTotalPolicyRecoupments
     */
    @MetaData (size=11, scale=2, offset=554, required=false)
    public Double getTotalPolicyRecoupments();
    	
    /**
     * Set the value of totalPolicyRecoupments.
	 * @param value the new value of totalPolicyRecoupments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalPolicyRecoupments
     */
    public void setTotalPolicyRecoupments(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of marketGroupCode.
     * @return the value of marketGroupCode.
	 * @see #setMarketGroupCode
     */
    @MetaData (size=4, scale=0, offset=560, required=false)
    public String getMarketGroupCode();
    	
    /**
     * Set the value of marketGroupCode.
	 * @param value the new value of marketGroupCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMarketGroupCode
     */
    public void setMarketGroupCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionMethod.
     * @return the value of commissionMethod.
	 * @see #setCommissionMethod
     */
    @MetaData (size=1, scale=0, offset=564, required=false)
    public String getCommissionMethod();
    	
    /**
     * Set the value of commissionMethod.
	 * @param value the new value of commissionMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionMethod
     */
    public void setCommissionMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialCaseIndicator.
     * @return the value of specialCaseIndicator.
	 * @see #setSpecialCaseIndicator
     */
    @MetaData (size=1, scale=0, offset=565, required=false)
    public String getSpecialCaseIndicator();
    	
    /**
     * Set the value of specialCaseIndicator.
	 * @param value the new value of specialCaseIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialCaseIndicator
     */
    public void setSpecialCaseIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of participationCode.
     * @return the value of participationCode.
	 * @see #setParticipationCode
     */
    @MetaData (size=1, scale=0, offset=566, required=false)
    public String getParticipationCode();
    	
    /**
     * Set the value of participationCode.
	 * @param value the new value of participationCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getParticipationCode
     */
    public void setParticipationCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pensionCode.
     * @return the value of pensionCode.
	 * @see #setPensionCode
     */
    @MetaData (size=1, scale=0, offset=567, required=false)
    public String getPensionCode();
    	
    /**
     * Set the value of pensionCode.
	 * @param value the new value of pensionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPensionCode
     */
    public void setPensionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of qualificationCode.
     * @return the value of qualificationCode.
	 * @see #setQualificationCode
     */
    @MetaData (size=1, scale=0, offset=568, required=false)
    public String getQualificationCode();
    	
    /**
     * Set the value of qualificationCode.
	 * @param value the new value of qualificationCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getQualificationCode
     */
    public void setQualificationCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of groupIndividualCode.
     * @return the value of groupIndividualCode.
	 * @see #setGroupIndividualCode
     */
    @MetaData (size=1, scale=0, offset=569, required=false)
    public String getGroupIndividualCode();
    	
    /**
     * Set the value of groupIndividualCode.
	 * @param value the new value of groupIndividualCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupIndividualCode
     */
    public void setGroupIndividualCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of targetIndicator.
     * @return the value of targetIndicator.
	 * @see #setTargetIndicator
     */
    @MetaData (size=1, scale=0, offset=570, required=false)
    public String getTargetIndicator();
    	
    /**
     * Set the value of targetIndicator.
	 * @param value the new value of targetIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTargetIndicator
     */
    public void setTargetIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredSex.
     * @return the value of insuredSex.
	 * @see #setInsuredSex
     */
    @MetaData (size=1, scale=0, offset=571, required=false)
    public String getInsuredSex();
    	
    /**
     * Set the value of insuredSex.
	 * @param value the new value of insuredSex.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredSex
     */
    public void setInsuredSex(String value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfLives.
     * @return the value of numberOfLives.
	 * @see #setNumberOfLives
     */
    @MetaData (size=7, scale=0, offset=572, required=false)
    public Long getNumberOfLives();
    	
    /**
     * Set the value of numberOfLives.
	 * @param value the new value of numberOfLives.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfLives
     */
    public void setNumberOfLives(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of jointInd.
     * @return the value of jointInd.
	 * @see #setJointInd
     */
    @MetaData (size=1, scale=0, offset=583, required=false)
    public String getJointInd();
    	
    /**
     * Set the value of jointInd.
	 * @param value the new value of jointInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getJointInd
     */
    public void setJointInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumClassCode.
     * @return the value of premiumClassCode.
	 * @see #setPremiumClassCode
     */
    @MetaData (size=1, scale=0, offset=584, required=false)
    public String getPremiumClassCode();
    	
    /**
     * Set the value of premiumClassCode.
	 * @param value the new value of premiumClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumClassCode
     */
    public void setPremiumClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassCode.
     * @return the value of specialClassCode.
	 * @see #setSpecialClassCode
     */
    @MetaData (size=2, scale=0, offset=585, required=false)
    public String getSpecialClassCode();
    	
    /**
     * Set the value of specialClassCode.
	 * @param value the new value of specialClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialClassCode
     */
    public void setSpecialClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of replacementType.
     * @return the value of replacementType.
	 * @see #setReplacementType
     */
    @MetaData (size=1, scale=0, offset=587, required=false)
    public String getReplacementType();
    	
    /**
     * Set the value of replacementType.
	 * @param value the new value of replacementType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReplacementType
     */
    public void setReplacementType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageQualifier.
     * @return the value of coverageQualifier.
	 * @see #setCoverageQualifier
     */
    @MetaData (size=40, scale=0, offset=588, required=false)
    public String getCoverageQualifier();
    	
    /**
     * Set the value of coverageQualifier.
	 * @param value the new value of coverageQualifier.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageQualifier
     */
    public void setCoverageQualifier(String value) throws BusinessObjectException;
    
    /**
     * Get the value of cqFormatMethod.
     * @return the value of cqFormatMethod.
	 * @see #setCqFormatMethod
     */
    @MetaData (size=1, scale=0, offset=627, required=false)
    public String getCqFormatMethod();
    	
    /**
     * Set the value of cqFormatMethod.
	 * @param value the new value of cqFormatMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCqFormatMethod
     */
    public void setCqFormatMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nonStandardInd.
     * @return the value of nonStandardInd.
	 * @see #setNonStandardInd
     */
    @MetaData (size=1, scale=0, offset=628, required=false)
    public String getNonStandardInd();
    	
    /**
     * Set the value of nonStandardInd.
	 * @param value the new value of nonStandardInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNonStandardInd
     */
    public void setNonStandardInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nonStandardPremium.
     * @return the value of nonStandardPremium.
	 * @see #setNonStandardPremium
     */
    @MetaData (size=11, scale=2, offset=629, required=false)
    public Double getNonStandardPremium();
    	
    /**
     * Set the value of nonStandardPremium.
	 * @param value the new value of nonStandardPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNonStandardPremium
     */
    public void setNonStandardPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassCommissionCode.
     * @return the value of specialClassCommissionCode.
	 * @see #setSpecialClassCommissionCode
     */
    @MetaData (size=1, scale=0, offset=635, required=false)
    public String getSpecialClassCommissionCode();
    	
    /**
     * Set the value of specialClassCommissionCode.
	 * @param value the new value of specialClassCommissionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialClassCommissionCode
     */
    public void setSpecialClassCommissionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassPremium.
     * @return the value of specialClassPremium.
	 * @see #setSpecialClassPremium
     */
    @MetaData (size=11, scale=2, offset=636, required=false)
    public Double getSpecialClassPremium();
    	
    /**
     * Set the value of specialClassPremium.
	 * @param value the new value of specialClassPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialClassPremium
     */
    public void setSpecialClassPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of ratingFactorCommissionCode.
     * @return the value of ratingFactorCommissionCode.
	 * @see #setRatingFactorCommissionCode
     */
    @MetaData (size=1, scale=0, offset=642, required=false)
    public String getRatingFactorCommissionCode();
    	
    /**
     * Set the value of ratingFactorCommissionCode.
	 * @param value the new value of ratingFactorCommissionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRatingFactorCommissionCode
     */
    public void setRatingFactorCommissionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of ratingFactorPremium.
     * @return the value of ratingFactorPremium.
	 * @see #setRatingFactorPremium
     */
    @MetaData (size=11, scale=2, offset=643, required=false)
    public Double getRatingFactorPremium();
    	
    /**
     * Set the value of ratingFactorPremium.
	 * @param value the new value of ratingFactorPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRatingFactorPremium
     */
    public void setRatingFactorPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyAddTrxTransactionInformationFlatExtraCommissionCode.
	 * @return the value of PolicyAddTrxTransactionInformationFlatExtraCommissionCode
     */
    @MetaData (size=1, occurrenceCount=6, offset=649)
    public List<PolicyAddTrxTransactionInformationFlatExtraCommissionCode> getPolicyAddTrxTransactionInformationFlatExtraCommissionCode();
    
    /**
     * Create an new instance of PolicyAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyAddTrxTransactionInformationFlatExtraCommissionCode createPolicyAddTrxTransactionInformationFlatExtraCommissionCode() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyAddTrxTransactionInformationFlatExtraCommissionCode list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyAddTrxTransactionInformationFlatExtraCommissionCode(PolicyAddTrxTransactionInformationFlatExtraCommissionCode value) throws BusinessObjectException;
    
    
    /**
     * Get the value of flatExtraPremium.
     * @return the value of flatExtraPremium.
	 * @see #setFlatExtraPremium
     */
    @MetaData (size=11, scale=2, offset=655, required=false)
    public Double getFlatExtraPremium();
    	
    /**
     * Set the value of flatExtraPremium.
	 * @param value the new value of flatExtraPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFlatExtraPremium
     */
    public void setFlatExtraPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of paidToDate.
     * @return the value of paidToDate.
	 * @see #setPaidToDate
     */
    @MetaData (size=8, scale=0, offset=661, required=false)
    public Date getPaidToDate();
    	
    /**
     * Set the value of paidToDate.
	 * @param value the new value of paidToDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPaidToDate
     */
    public void setPaidToDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of underwritingStatusCode.
     * @return the value of underwritingStatusCode.
	 * @see #setUnderwritingStatusCode
     */
    @MetaData (size=2, scale=0, offset=669, required=false)
    public String getUnderwritingStatusCode();
    	
    /**
     * Set the value of underwritingStatusCode.
	 * @param value the new value of underwritingStatusCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUnderwritingStatusCode
     */
    public void setUnderwritingStatusCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of agentConflictOverrideInd.
     * @return the value of agentConflictOverrideInd.
	 * @see #setAgentConflictOverrideInd
     */
    @MetaData (size=1, scale=0, offset=671, required=false)
    public String getAgentConflictOverrideInd();
    	
    /**
     * Set the value of agentConflictOverrideInd.
	 * @param value the new value of agentConflictOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentConflictOverrideInd
     */
    public void setAgentConflictOverrideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of deleteOriginationCode.
     * @return the value of deleteOriginationCode.
	 * @see #setDeleteOriginationCode
     */
    @MetaData (size=1, scale=0, offset=672, required=false)
    public String getDeleteOriginationCode();
    	
    /**
     * Set the value of deleteOriginationCode.
	 * @param value the new value of deleteOriginationCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getDeleteOriginationCode
     */
    public void setDeleteOriginationCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of residentState.
     * @return the value of residentState.
	 * @see #setResidentState
     */
    @MetaData (size=3, scale=0, offset=673, required=false)
    public String getResidentState();
    	
    /**
     * Set the value of residentState.
	 * @param value the new value of residentState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getResidentState
     */
    public void setResidentState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueCounty.
     * @return the value of issueCounty.
	 * @see #setIssueCounty
     */
    @MetaData (size=6, scale=0, offset=676, required=false)
    public String getIssueCounty();
    	
    /**
     * Set the value of issueCounty.
	 * @param value the new value of issueCounty.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueCounty
     */
    public void setIssueCounty(String value) throws BusinessObjectException;
    
    /**
     * Get the value of adminPolicyNumber.
     * @return the value of adminPolicyNumber.
	 * @see #setAdminPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=682, required=false)
    public String getAdminPolicyNumber();
    	
    /**
     * Set the value of adminPolicyNumber.
	 * @param value the new value of adminPolicyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdminPolicyNumber
     */
    public void setAdminPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planEffectiveDate.
     * @return the value of planEffectiveDate.
	 * @see #setPlanEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=697, required=false)
    public Date getPlanEffectiveDate();
    	
    /**
     * Set the value of planEffectiveDate.
	 * @param value the new value of planEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanEffectiveDate
     */
    public void setPlanEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of underwritingAcceptDate.
     * @return the value of underwritingAcceptDate.
	 * @see #setUnderwritingAcceptDate
     */
    @MetaData (size=8, scale=0, offset=705, required=false)
    public Date getUnderwritingAcceptDate();
    	
    /**
     * Set the value of underwritingAcceptDate.
	 * @param value the new value of underwritingAcceptDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUnderwritingAcceptDate
     */
    public void setUnderwritingAcceptDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of planName.
     * @return the value of planName.
	 * @see #setPlanName
     */
    @MetaData (size=80, scale=0, offset=713, required=false)
    public String getPlanName();
    	
    /**
     * Set the value of planName.
	 * @param value the new value of planName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanName
     */
    public void setPlanName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of admnClassCode.
     * @return the value of admnClassCode.
	 * @see #setAdmnClassCode
     */
    @MetaData (size=2, scale=0, offset=793, required=false)
    public String getAdmnClassCode();
    	
    /**
     * Set the value of admnClassCode.
	 * @param value the new value of admnClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdmnClassCode
     */
    public void setAdmnClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredDob.
     * @return the value of insuredDob.
	 * @see #setInsuredDob
     */
    @MetaData (size=8, scale=0, offset=795, required=false)
    public Date getInsuredDob();
    	
    /**
     * Set the value of insuredDob.
	 * @param value the new value of insuredDob.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredDob
     */
    public void setInsuredDob(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of signingAgent.
     * @return the value of signingAgent.
	 * @see #setSigningAgent
     */
    @MetaData (size=10, scale=0, offset=803, required=false)
    public String getSigningAgent();
    	
    /**
     * Set the value of signingAgent.
	 * @param value the new value of signingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSigningAgent
     */
    public void setSigningAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planId.
     * @return the value of planId.
	 * @see #setPlanId
     */
    @MetaData (size=15, scale=0, offset=813, required=false)
    public String getPlanId();
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanId
     */
    public void setPlanId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of concurrencyCode.
     * @return the value of concurrencyCode.
	 * @see #setConcurrencyCode
     */
    @MetaData (size=2, scale=0, offset=828, required=false)
    public String getConcurrencyCode();
    	
    /**
     * Set the value of concurrencyCode.
	 * @param value the new value of concurrencyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getConcurrencyCode
     */
    public void setConcurrencyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of adminCompanyCode.
     * @return the value of adminCompanyCode.
	 * @see #setAdminCompanyCode
     */
    @MetaData (size=3, scale=0, offset=830, required=false)
    public String getAdminCompanyCode();
    	
    /**
     * Set the value of adminCompanyCode.
	 * @param value the new value of adminCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdminCompanyCode
     */
    public void setAdminCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commOptionCode.
     * @return the value of commOptionCode.
	 * @see #setCommOptionCode
     */
    @MetaData (size=4, scale=0, offset=833, required=false)
    public String getCommOptionCode();
    	
    /**
     * Set the value of commOptionCode.
	 * @param value the new value of commOptionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommOptionCode
     */
    public void setCommOptionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyAddTrxTransactionInformationOrigProducerInfo.
	 * @return the value of PolicyAddTrxTransactionInformationOrigProducerInfo
     */
    @MetaData (size=13, occurrenceCount=10, offset=837)
    public List<PolicyAddTrxTransactionInformationOrigProducerInfo> getPolicyAddTrxTransactionInformationOrigProducerInfo();
    
    /**
     * Create an new instance of PolicyAddTrxTransactionInformationOrigProducerInfoCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyAddTrxTransactionInformationOrigProducerInfo createPolicyAddTrxTransactionInformationOrigProducerInfo() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyAddTrxTransactionInformationOrigProducerInfo list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyAddTrxTransactionInformationOrigProducerInfo(PolicyAddTrxTransactionInformationOrigProducerInfo value) throws BusinessObjectException;
    
    
    /**
     * Get the value of originalBdc.
     * @return the value of originalBdc.
	 * @see #setOriginalBdc
     */
    @MetaData (size=10, scale=0, offset=967, required=false)
    public String getOriginalBdc();
    	
    /**
     * Set the value of originalBdc.
	 * @param value the new value of originalBdc.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginalBdc
     */
    public void setOriginalBdc(String value) throws BusinessObjectException;
    
    /**
     * Get the value of currentBdc.
     * @return the value of currentBdc.
	 * @see #setCurrentBdc
     */
    @MetaData (size=10, scale=0, offset=977, required=false)
    public String getCurrentBdc();
    	
    /**
     * Set the value of currentBdc.
	 * @param value the new value of currentBdc.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCurrentBdc
     */
    public void setCurrentBdc(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pcrHoRecvdDate.
     * @return the value of pcrHoRecvdDate.
	 * @see #setPcrHoRecvdDate
     */
    @MetaData (size=8, scale=0, offset=987, required=false)
    public Date getPcrHoRecvdDate();
    	
    /**
     * Set the value of pcrHoRecvdDate.
	 * @param value the new value of pcrHoRecvdDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPcrHoRecvdDate
     */
    public void setPcrHoRecvdDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pcrApplnState.
     * @return the value of pcrApplnState.
	 * @see #setPcrApplnState
     */
    @MetaData (size=3, scale=0, offset=995, required=false)
    public String getPcrApplnState();
    	
    /**
     * Set the value of pcrApplnState.
	 * @param value the new value of pcrApplnState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPcrApplnState
     */
    public void setPcrApplnState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pcrDeliveryState.
     * @return the value of pcrDeliveryState.
	 * @see #setPcrDeliveryState
     */
    @MetaData (size=3, scale=0, offset=998, required=false)
    public String getPcrDeliveryState();
    	
    /**
     * Set the value of pcrDeliveryState.
	 * @param value the new value of pcrDeliveryState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPcrDeliveryState
     */
    public void setPcrDeliveryState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of b4Code.
     * @return the value of b4Code.
	 * @see #setB4Code
     */
    @MetaData (size=4, scale=0, offset=1001, required=false)
    public String getB4Code();
    	
    /**
     * Set the value of b4Code.
	 * @param value the new value of b4Code.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getB4Code
     */
    public void setB4Code(String value) throws BusinessObjectException;
    
    /**
     * Get the value of fyCommFactor.
     * @return the value of fyCommFactor.
	 * @see #setFyCommFactor
     */
    @MetaData (size=5, scale=4, offset=1005, required=false)
    public Double getFyCommFactor();
    	
    /**
     * Set the value of fyCommFactor.
	 * @param value the new value of fyCommFactor.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFyCommFactor
     */
    public void setFyCommFactor(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of rnCommFactor.
     * @return the value of rnCommFactor.
	 * @see #setRnCommFactor
     */
    @MetaData (size=5, scale=4, offset=1008, required=false)
    public Double getRnCommFactor();
    	
    /**
     * Set the value of rnCommFactor.
	 * @param value the new value of rnCommFactor.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRnCommFactor
     */
    public void setRnCommFactor(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of thirdPartyAgent.
     * @return the value of thirdPartyAgent.
	 * @see #setThirdPartyAgent
     */
    @MetaData (size=10, scale=0, offset=1011, required=false)
    public String getThirdPartyAgent();
    	
    /**
     * Set the value of thirdPartyAgent.
	 * @param value the new value of thirdPartyAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getThirdPartyAgent
     */
    public void setThirdPartyAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of thirdPartyProfile.
     * @return the value of thirdPartyProfile.
	 * @see #setThirdPartyProfile
     */
    @MetaData (size=3, scale=0, offset=1021, required=false)
    public String getThirdPartyProfile();
    	
    /**
     * Set the value of thirdPartyProfile.
	 * @param value the new value of thirdPartyProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getThirdPartyProfile
     */
    public void setThirdPartyProfile(String value) throws BusinessObjectException;
}
