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
 * Interface for CoverageAddTrxTransactionInformation object.
 */
public interface CoverageAddTrxTransactionInformation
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
     * Get the value of policyStatus.
     * @return the value of policyStatus.
	 * @see #setPolicyStatus
     */
    @MetaData (size=1, scale=0, offset=35, required=false)
    public String getPolicyStatus();
    	
    /**
     * Set the value of policyStatus.
	 * @param value the new value of policyStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyStatus
     */
    public void setPolicyStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageQualifier.
     * @return the value of coverageQualifier.
	 * @see #setCoverageQualifier
     */
    @MetaData (size=40, scale=0, offset=36, required=false)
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
    @MetaData (size=1, scale=0, offset=75, required=false)
    public String getCqFormatMethod();
    	
    /**
     * Set the value of cqFormatMethod.
	 * @param value the new value of cqFormatMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCqFormatMethod
     */
    public void setCqFormatMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCoverageQualifier.
     * @return the value of oldCoverageQualifier.
	 * @see #setOldCoverageQualifier
     */
    @MetaData (size=40, scale=0, offset=76, required=false)
    public String getOldCoverageQualifier();
    	
    /**
     * Set the value of oldCoverageQualifier.
	 * @param value the new value of oldCoverageQualifier.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCoverageQualifier
     */
    public void setOldCoverageQualifier(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCqFormtMethod.
     * @return the value of oldCqFormtMethod.
	 * @see #setOldCqFormtMethod
     */
    @MetaData (size=1, scale=0, offset=115, required=false)
    public String getOldCqFormtMethod();
    	
    /**
     * Set the value of oldCqFormtMethod.
	 * @param value the new value of oldCqFormtMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCqFormtMethod
     */
    public void setOldCqFormtMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCvgType.
     * @return the value of oldCvgType.
	 * @see #setOldCvgType
     */
    @MetaData (size=2, scale=0, offset=116, required=false)
    public String getOldCvgType();
    	
    /**
     * Set the value of oldCvgType.
	 * @param value the new value of oldCvgType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCvgType
     */
    public void setOldCvgType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCvgEffDte.
     * @return the value of oldCvgEffDte.
	 * @see #setOldCvgEffDte
     */
    @MetaData (size=8, scale=0, offset=118, required=false)
    public Date getOldCvgEffDte();
    	
    /**
     * Set the value of oldCvgEffDte.
	 * @param value the new value of oldCvgEffDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCvgEffDte
     */
    public void setOldCvgEffDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCvgAppSignDte.
     * @return the value of oldCvgAppSignDte.
	 * @see #setOldCvgAppSignDte
     */
    @MetaData (size=8, scale=0, offset=126, required=false)
    public Date getOldCvgAppSignDte();
    	
    /**
     * Set the value of oldCvgAppSignDte.
	 * @param value the new value of oldCvgAppSignDte.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCvgAppSignDte
     */
    public void setOldCvgAppSignDte(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of oldCvgPlanCode.
     * @return the value of oldCvgPlanCode.
	 * @see #setOldCvgPlanCode
     */
    @MetaData (size=6, scale=0, offset=134, required=false)
    public String getOldCvgPlanCode();
    	
    /**
     * Set the value of oldCvgPlanCode.
	 * @param value the new value of oldCvgPlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOldCvgPlanCode
     */
    public void setOldCvgPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageType.
     * @return the value of coverageType.
	 * @see #setCoverageType
     */
    @MetaData (size=2, scale=0, offset=176, required=false)
    public String getCoverageType();
    	
    /**
     * Set the value of coverageType.
	 * @param value the new value of coverageType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageType
     */
    public void setCoverageType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of modalPremium.
     * @return the value of modalPremium.
	 * @see #setModalPremium
     */
    @MetaData (size=11, scale=2, offset=178, required=false)
    public Double getModalPremium();
    	
    /**
     * Set the value of modalPremium.
	 * @param value the new value of modalPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getModalPremium
     */
    public void setModalPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageFace.
     * @return the value of coverageFace.
	 * @see #setCoverageFace
     */
    @MetaData (size=11, scale=2, offset=184, required=false)
    public Double getCoverageFace();
    	
    /**
     * Set the value of coverageFace.
	 * @param value the new value of coverageFace.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageFace
     */
    public void setCoverageFace(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of issueAge.
     * @return the value of issueAge.
	 * @see #setIssueAge
     */
    @MetaData (size=3, scale=0, offset=190, required=false)
    public Long getIssueAge();
    	
    /**
     * Set the value of issueAge.
	 * @param value the new value of issueAge.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueAge
     */
    public void setIssueAge(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceIndicator.
     * @return the value of advanceIndicator.
	 * @see #setAdvanceIndicator
     */
    @MetaData (size=1, scale=0, offset=192, required=false)
    public String getAdvanceIndicator();
    	
    /**
     * Set the value of advanceIndicator.
	 * @param value the new value of advanceIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceIndicator
     */
    public void setAdvanceIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialCaseIndicator.
     * @return the value of specialCaseIndicator.
	 * @see #setSpecialCaseIndicator
     */
    @MetaData (size=1, scale=0, offset=193, required=false)
    public String getSpecialCaseIndicator();
    	
    /**
     * Set the value of specialCaseIndicator.
	 * @param value the new value of specialCaseIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialCaseIndicator
     */
    public void setSpecialCaseIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueDate.
     * @return the value of issueDate.
	 * @see #setIssueDate
     */
    @MetaData (size=8, scale=0, offset=194, required=false)
    public Date getIssueDate();
    	
    /**
     * Set the value of issueDate.
	 * @param value the new value of issueDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueDate
     */
    public void setIssueDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of coveragePlanCode.
     * @return the value of coveragePlanCode.
	 * @see #setCoveragePlanCode
     */
    @MetaData (size=6, scale=0, offset=202, required=false)
    public String getCoveragePlanCode();
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassCode.
     * @return the value of specialClassCode.
	 * @see #setSpecialClassCode
     */
    @MetaData (size=2, scale=0, offset=208, required=false)
    public String getSpecialClassCode();
    	
    /**
     * Set the value of specialClassCode.
	 * @param value the new value of specialClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialClassCode
     */
    public void setSpecialClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumClassCode.
     * @return the value of premiumClassCode.
	 * @see #setPremiumClassCode
     */
    @MetaData (size=1, scale=0, offset=210, required=false)
    public String getPremiumClassCode();
    	
    /**
     * Set the value of premiumClassCode.
	 * @param value the new value of premiumClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumClassCode
     */
    public void setPremiumClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGroupCode.
     * @return the value of producerGroupCode.
	 * @see #setProducerGroupCode
     */
    @MetaData (size=2, scale=0, offset=211, required=false)
    public String getProducerGroupCode();
    	
    /**
     * Set the value of producerGroupCode.
	 * @param value the new value of producerGroupCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGroupCode
     */
    public void setProducerGroupCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of CoverageAddTrxTransactionInformationProducerInfo.
	 * @return the value of CoverageAddTrxTransactionInformationProducerInfo
     */
    @MetaData (size=25, occurrenceCount=10, offset=213)
    public List<CoverageAddTrxTransactionInformationProducerInfo> getCoverageAddTrxTransactionInformationProducerInfo();
    
    /**
     * Create an new instance of CoverageAddTrxTransactionInformationProducerInfoCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public CoverageAddTrxTransactionInformationProducerInfo createCoverageAddTrxTransactionInformationProducerInfo() throws BusinessObjectException;
    
    /**
	 * Remove an object from the CoverageAddTrxTransactionInformationProducerInfo list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeCoverageAddTrxTransactionInformationProducerInfo(CoverageAddTrxTransactionInformationProducerInfo value) throws BusinessObjectException;
    
    
    /**
     * Get the value of applicationSignedDate.
     * @return the value of applicationSignedDate.
	 * @see #setApplicationSignedDate
     */
    @MetaData (size=8, scale=0, offset=463, required=false)
    public Date getApplicationSignedDate();
    	
    /**
     * Set the value of applicationSignedDate.
	 * @param value the new value of applicationSignedDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApplicationSignedDate
     */
    public void setApplicationSignedDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of totalAdvances.
     * @return the value of totalAdvances.
	 * @see #setTotalAdvances
     */
    @MetaData (size=11, scale=2, offset=471, required=false)
    public Double getTotalAdvances();
    	
    /**
     * Set the value of totalAdvances.
	 * @param value the new value of totalAdvances.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalAdvances
     */
    public void setTotalAdvances(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of totalRecoupments.
     * @return the value of totalRecoupments.
	 * @see #setTotalRecoupments
     */
    @MetaData (size=11, scale=2, offset=477, required=false)
    public Double getTotalRecoupments();
    	
    /**
     * Set the value of totalRecoupments.
	 * @param value the new value of totalRecoupments.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTotalRecoupments
     */
    public void setTotalRecoupments(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of nonStandardInd.
     * @return the value of nonStandardInd.
	 * @see #setNonStandardInd
     */
    @MetaData (size=1, scale=0, offset=483, required=false)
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
    @MetaData (size=11, scale=2, offset=484, required=false)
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
    @MetaData (size=1, scale=0, offset=490, required=false)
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
    @MetaData (size=11, scale=2, offset=491, required=false)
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
    @MetaData (size=1, scale=0, offset=497, required=false)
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
    @MetaData (size=11, scale=2, offset=498, required=false)
    public Double getRatingFactorPremium();
    	
    /**
     * Set the value of ratingFactorPremium.
	 * @param value the new value of ratingFactorPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRatingFactorPremium
     */
    public void setRatingFactorPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of CoverageAddTrxTransactionInformationFlatExtraCommissionCode.
	 * @return the value of CoverageAddTrxTransactionInformationFlatExtraCommissionCode
     */
    @MetaData (size=1, occurrenceCount=6, offset=504)
    public List<CoverageAddTrxTransactionInformationFlatExtraCommissionCode> getCoverageAddTrxTransactionInformationFlatExtraCommissionCode();
    
    /**
     * Create an new instance of CoverageAddTrxTransactionInformationFlatExtraCommissionCodeCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public CoverageAddTrxTransactionInformationFlatExtraCommissionCode createCoverageAddTrxTransactionInformationFlatExtraCommissionCode() throws BusinessObjectException;
    
    /**
	 * Remove an object from the CoverageAddTrxTransactionInformationFlatExtraCommissionCode list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removeCoverageAddTrxTransactionInformationFlatExtraCommissionCode(CoverageAddTrxTransactionInformationFlatExtraCommissionCode value) throws BusinessObjectException;
    
    
    /**
     * Get the value of flatExtraPremium.
     * @return the value of flatExtraPremium.
	 * @see #setFlatExtraPremium
     */
    @MetaData (size=11, scale=2, offset=510, required=false)
    public Double getFlatExtraPremium();
    	
    /**
     * Set the value of flatExtraPremium.
	 * @param value the new value of flatExtraPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFlatExtraPremium
     */
    public void setFlatExtraPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of underwritingStatusCode.
     * @return the value of underwritingStatusCode.
	 * @see #setUnderwritingStatusCode
     */
    @MetaData (size=2, scale=0, offset=516, required=false)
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
    @MetaData (size=1, scale=0, offset=518, required=false)
    public String getAgentConflictOverrideInd();
    	
    /**
     * Set the value of agentConflictOverrideInd.
	 * @param value the new value of agentConflictOverrideInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAgentConflictOverrideInd
     */
    public void setAgentConflictOverrideInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionOptionCode.
     * @return the value of commissionOptionCode.
	 * @see #setCommissionOptionCode
     */
    @MetaData (size=4, scale=0, offset=519, required=false)
    public String getCommissionOptionCode();
    	
    /**
     * Set the value of commissionOptionCode.
	 * @param value the new value of commissionOptionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionOptionCode
     */
    public void setCommissionOptionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredDob.
     * @return the value of insuredDob.
	 * @see #setInsuredDob
     */
    @MetaData (size=8, scale=0, offset=523, required=false)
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
    @MetaData (size=10, scale=0, offset=531, required=false)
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
    @MetaData (size=15, scale=0, offset=541, required=false)
    public String getPlanId();
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanId
     */
    public void setPlanId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covHoRecvdDate.
     * @return the value of covHoRecvdDate.
	 * @see #setCovHoRecvdDate
     */
    @MetaData (size=8, scale=0, offset=556, required=false)
    public Date getCovHoRecvdDate();
    	
    /**
     * Set the value of covHoRecvdDate.
	 * @param value the new value of covHoRecvdDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovHoRecvdDate
     */
    public void setCovHoRecvdDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of covIssueState.
     * @return the value of covIssueState.
	 * @see #setCovIssueState
     */
    @MetaData (size=3, scale=0, offset=564, required=false)
    public String getCovIssueState();
    	
    /**
     * Set the value of covIssueState.
	 * @param value the new value of covIssueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovIssueState
     */
    public void setCovIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covResidentState.
     * @return the value of covResidentState.
	 * @see #setCovResidentState
     */
    @MetaData (size=3, scale=0, offset=567, required=false)
    public String getCovResidentState();
    	
    /**
     * Set the value of covResidentState.
	 * @param value the new value of covResidentState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovResidentState
     */
    public void setCovResidentState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covApplnState.
     * @return the value of covApplnState.
	 * @see #setCovApplnState
     */
    @MetaData (size=3, scale=0, offset=570, required=false)
    public String getCovApplnState();
    	
    /**
     * Set the value of covApplnState.
	 * @param value the new value of covApplnState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovApplnState
     */
    public void setCovApplnState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covDeliveryState.
     * @return the value of covDeliveryState.
	 * @see #setCovDeliveryState
     */
    @MetaData (size=3, scale=0, offset=573, required=false)
    public String getCovDeliveryState();
    	
    /**
     * Set the value of covDeliveryState.
	 * @param value the new value of covDeliveryState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovDeliveryState
     */
    public void setCovDeliveryState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covIssueCounty.
     * @return the value of covIssueCounty.
	 * @see #setCovIssueCounty
     */
    @MetaData (size=6, scale=0, offset=576, required=false)
    public String getCovIssueCounty();
    	
    /**
     * Set the value of covIssueCounty.
	 * @param value the new value of covIssueCounty.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovIssueCounty
     */
    public void setCovIssueCounty(String value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=582, required=false)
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
    @MetaData (size=60, scale=0, offset=642, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of b4Code.
     * @return the value of b4Code.
	 * @see #setB4Code
     */
    @MetaData (size=4, scale=0, offset=702, required=false)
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
    @MetaData (size=5, scale=4, offset=706, required=false)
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
    @MetaData (size=5, scale=4, offset=709, required=false)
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
    @MetaData (size=10, scale=0, offset=712, required=false)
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
    @MetaData (size=3, scale=0, offset=722, required=false)
    public String getThirdPartyProfile();
    	
    /**
     * Set the value of thirdPartyProfile.
	 * @param value the new value of thirdPartyProfile.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getThirdPartyProfile
     */
    public void setThirdPartyProfile(String value) throws BusinessObjectException;
}
