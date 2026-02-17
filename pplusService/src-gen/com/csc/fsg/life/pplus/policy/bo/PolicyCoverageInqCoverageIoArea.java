package com.csc.fsg.life.pplus.policy.bo;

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
 * Interface for PolicyCoverageInqCoverageIoArea object.
 */
public interface PolicyCoverageInqCoverageIoArea
	extends UserContextAware
{
    
    /**
     * Get the value of companyCode.
     * @return the value of companyCode.
	 * @see #setCompanyCode
     */
    @MetaData (size=3, scale=0, offset=0, required=false)
    public String getCompanyCode();
    	
    /**
     * Set the value of companyCode.
	 * @param value the new value of companyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCompanyCode
     */
    public void setCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyNumber.
     * @return the value of policyNumber.
	 * @see #setPolicyNumber
     */
    @MetaData (size=15, scale=0, offset=3, required=false)
    public String getPolicyNumber();
    	
    /**
     * Set the value of policyNumber.
	 * @param value the new value of policyNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyNumber
     */
    public void setPolicyNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageQualifier.
     * @return the value of coverageQualifier.
	 * @see #setCoverageQualifier
     */
    @MetaData (size=40, scale=0, offset=18, required=false)
    public String getCoverageQualifier();
    	
    /**
     * Set the value of coverageQualifier.
	 * @param value the new value of coverageQualifier.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageQualifier
     */
    public void setCoverageQualifier(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageQualifierFormat.
     * @return the value of coverageQualifierFormat.
	 * @see #setCoverageQualifierFormat
     */
    @MetaData (size=1, scale=0, offset=57, required=false)
    public String getCoverageQualifierFormat();
    	
    /**
     * Set the value of coverageQualifierFormat.
	 * @param value the new value of coverageQualifierFormat.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageQualifierFormat
     */
    public void setCoverageQualifierFormat(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=58, required=false)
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
    @MetaData (size=8, scale=0, offset=66, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of coveragePhase.
     * @return the value of coveragePhase.
	 * @see #setCoveragePhase
     */
    @MetaData (size=2, scale=0, offset=74, required=false)
    public String getCoveragePhase();
    	
    /**
     * Set the value of coveragePhase.
	 * @param value the new value of coveragePhase.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePhase
     */
    public void setCoveragePhase(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageType.
     * @return the value of coverageType.
	 * @see #setCoverageType
     */
    @MetaData (size=2, scale=0, offset=76, required=false, avref="CoverageType")
    public String getCoverageType();
    	
    /**
     * Set the value of coverageType.
	 * @param value the new value of coverageType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageType
     */
    public void setCoverageType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statusCode.
     * @return the value of statusCode.
	 * @see #setStatusCode
     */
    @MetaData (size=1, scale=0, offset=78, required=false)
    public String getStatusCode();
    	
    /**
     * Set the value of statusCode.
	 * @param value the new value of statusCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatusCode
     */
    public void setStatusCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statusDate.
     * @return the value of statusDate.
	 * @see #setStatusDate
     */
    @MetaData (size=8, scale=0, offset=79, required=false)
    public Date getStatusDate();
    	
    /**
     * Set the value of statusDate.
	 * @param value the new value of statusDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatusDate
     */
    public void setStatusDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of applicationSignedDate.
     * @return the value of applicationSignedDate.
	 * @see #setApplicationSignedDate
     */
    @MetaData (size=8, scale=0, offset=87, required=false)
    public Date getApplicationSignedDate();
    	
    /**
     * Set the value of applicationSignedDate.
	 * @param value the new value of applicationSignedDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApplicationSignedDate
     */
    public void setApplicationSignedDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of effectiveDate.
     * @return the value of effectiveDate.
	 * @see #setEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=95, required=false)
    public Date getEffectiveDate();
    	
    /**
     * Set the value of effectiveDate.
	 * @param value the new value of effectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEffectiveDate
     */
    public void setEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of issueDate.
     * @return the value of issueDate.
	 * @see #setIssueDate
     */
    @MetaData (size=8, scale=0, offset=103, required=false)
    public Date getIssueDate();
    	
    /**
     * Set the value of issueDate.
	 * @param value the new value of issueDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueDate
     */
    public void setIssueDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of planCode.
     * @return the value of planCode.
	 * @see #setPlanCode
     */
    @MetaData (size=6, scale=0, offset=111, required=false)
    public String getPlanCode();
    	
    /**
     * Set the value of planCode.
	 * @param value the new value of planCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanCode
     */
    public void setPlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of producerGroupCode.
     * @return the value of producerGroupCode.
	 * @see #setProducerGroupCode
     */
    @MetaData (size=2, scale=0, offset=117, required=false)
    public String getProducerGroupCode();
    	
    /**
     * Set the value of producerGroupCode.
	 * @param value the new value of producerGroupCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProducerGroupCode
     */
    public void setProducerGroupCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassCode.
     * @return the value of specialClassCode.
	 * @see #setSpecialClassCode
     */
    @MetaData (size=2, scale=0, offset=119, required=false)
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
    @MetaData (size=1, scale=0, offset=121, required=false)
    public String getPremiumClassCode();
    	
    /**
     * Set the value of premiumClassCode.
	 * @param value the new value of premiumClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumClassCode
     */
    public void setPremiumClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueAge.
     * @return the value of issueAge.
	 * @see #setIssueAge
     */
    @MetaData (size=3, scale=0, offset=122, required=false)
    public Long getIssueAge();
    	
    /**
     * Set the value of issueAge.
	 * @param value the new value of issueAge.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueAge
     */
    public void setIssueAge(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of modalPremium.
     * @return the value of modalPremium.
	 * @see #setModalPremium
     */
    @MetaData (size=11, scale=2, offset=125, required=false)
    public Double getModalPremium();
    	
    /**
     * Set the value of modalPremium.
	 * @param value the new value of modalPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getModalPremium
     */
    public void setModalPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of faceAmount.
     * @return the value of faceAmount.
	 * @see #setFaceAmount
     */
    @MetaData (size=11, scale=2, offset=131, required=false)
    public Double getFaceAmount();
    	
    /**
     * Set the value of faceAmount.
	 * @param value the new value of faceAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFaceAmount
     */
    public void setFaceAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of fcategory1Premiums.
     * @return the value of fcategory1Premiums.
	 * @see #setFcategory1Premiums
     */
    @MetaData (size=11, scale=2, offset=137, required=false)
    public Double getFcategory1Premiums();
    	
    /**
     * Set the value of fcategory1Premiums.
	 * @param value the new value of fcategory1Premiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFcategory1Premiums
     */
    public void setFcategory1Premiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of fcategory2Premiums.
     * @return the value of fcategory2Premiums.
	 * @see #setFcategory2Premiums
     */
    @MetaData (size=11, scale=2, offset=143, required=false)
    public Double getFcategory2Premiums();
    	
    /**
     * Set the value of fcategory2Premiums.
	 * @param value the new value of fcategory2Premiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFcategory2Premiums
     */
    public void setFcategory2Premiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of fcategory3Premiums.
     * @return the value of fcategory3Premiums.
	 * @see #setFcategory3Premiums
     */
    @MetaData (size=11, scale=2, offset=149, required=false)
    public Double getFcategory3Premiums();
    	
    /**
     * Set the value of fcategory3Premiums.
	 * @param value the new value of fcategory3Premiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFcategory3Premiums
     */
    public void setFcategory3Premiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of fregularPremiums.
     * @return the value of fregularPremiums.
	 * @see #setFregularPremiums
     */
    @MetaData (size=11, scale=2, offset=155, required=false)
    public Double getFregularPremiums();
    	
    /**
     * Set the value of fregularPremiums.
	 * @param value the new value of fregularPremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFregularPremiums
     */
    public void setFregularPremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of fdumpInPremiums.
     * @return the value of fdumpInPremiums.
	 * @see #setFdumpInPremiums
     */
    @MetaData (size=11, scale=2, offset=161, required=false)
    public Double getFdumpInPremiums();
    	
    /**
     * Set the value of fdumpInPremiums.
	 * @param value the new value of fdumpInPremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFdumpInPremiums
     */
    public void setFdumpInPremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of fnonCommissionablePremiums.
     * @return the value of fnonCommissionablePremiums.
	 * @see #setFnonCommissionablePremiums
     */
    @MetaData (size=11, scale=2, offset=167, required=false)
    public Double getFnonCommissionablePremiums();
    	
    /**
     * Set the value of fnonCommissionablePremiums.
	 * @param value the new value of fnonCommissionablePremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFnonCommissionablePremiums
     */
    public void setFnonCommissionablePremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of rcategory1Premiums.
     * @return the value of rcategory1Premiums.
	 * @see #setRcategory1Premiums
     */
    @MetaData (size=11, scale=2, offset=173, required=false)
    public Double getRcategory1Premiums();
    	
    /**
     * Set the value of rcategory1Premiums.
	 * @param value the new value of rcategory1Premiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRcategory1Premiums
     */
    public void setRcategory1Premiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of rcategory2Premiums.
     * @return the value of rcategory2Premiums.
	 * @see #setRcategory2Premiums
     */
    @MetaData (size=11, scale=2, offset=179, required=false)
    public Double getRcategory2Premiums();
    	
    /**
     * Set the value of rcategory2Premiums.
	 * @param value the new value of rcategory2Premiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRcategory2Premiums
     */
    public void setRcategory2Premiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of rcategory3Premiums.
     * @return the value of rcategory3Premiums.
	 * @see #setRcategory3Premiums
     */
    @MetaData (size=11, scale=2, offset=185, required=false)
    public Double getRcategory3Premiums();
    	
    /**
     * Set the value of rcategory3Premiums.
	 * @param value the new value of rcategory3Premiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRcategory3Premiums
     */
    public void setRcategory3Premiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of rregularPremiums.
     * @return the value of rregularPremiums.
	 * @see #setRregularPremiums
     */
    @MetaData (size=11, scale=2, offset=191, required=false)
    public Double getRregularPremiums();
    	
    /**
     * Set the value of rregularPremiums.
	 * @param value the new value of rregularPremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRregularPremiums
     */
    public void setRregularPremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of rdumpInPremiums.
     * @return the value of rdumpInPremiums.
	 * @see #setRdumpInPremiums
     */
    @MetaData (size=11, scale=2, offset=197, required=false)
    public Double getRdumpInPremiums();
    	
    /**
     * Set the value of rdumpInPremiums.
	 * @param value the new value of rdumpInPremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRdumpInPremiums
     */
    public void setRdumpInPremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of rnonCommissionablePremiums.
     * @return the value of rnonCommissionablePremiums.
	 * @see #setRnonCommissionablePremiums
     */
    @MetaData (size=11, scale=2, offset=203, required=false)
    public Double getRnonCommissionablePremiums();
    	
    /**
     * Set the value of rnonCommissionablePremiums.
	 * @param value the new value of rnonCommissionablePremiums.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRnonCommissionablePremiums
     */
    public void setRnonCommissionablePremiums(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of coiBasis.
     * @return the value of coiBasis.
	 * @see #setCoiBasis
     */
    @MetaData (size=11, scale=2, offset=209, required=false)
    public Double getCoiBasis();
    	
    /**
     * Set the value of coiBasis.
	 * @param value the new value of coiBasis.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoiBasis
     */
    public void setCoiBasis(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=215, required=false)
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
    @MetaData (size=60, scale=0, offset=275, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nonStandardInd.
     * @return the value of nonStandardInd.
	 * @see #setNonStandardInd
     */
    @MetaData (size=1, scale=0, offset=335, required=false)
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
    @MetaData (size=11, scale=2, offset=336, required=false)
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
    @MetaData (size=1, scale=0, offset=342, required=false)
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
    @MetaData (size=11, scale=2, offset=343, required=false)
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
    @MetaData (size=1, scale=0, offset=349, required=false)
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
    @MetaData (size=11, scale=2, offset=350, required=false)
    public Double getRatingFactorPremium();
    	
    /**
     * Set the value of ratingFactorPremium.
	 * @param value the new value of ratingFactorPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRatingFactorPremium
     */
    public void setRatingFactorPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode.
	 * @return the value of PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode
     */
    @MetaData (size=1, occurrenceCount=6, offset=356)
    public List<PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode> getPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode();
    
    /**
     * Create an new instance of PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCodeCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode createPolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode(PolicyCoverageInqCoverageIoAreaFlatExtraCommissionCode value) throws BusinessObjectException;
    
    
    /**
     * Get the value of flatExtraPremium.
     * @return the value of flatExtraPremium.
	 * @see #setFlatExtraPremium
     */
    @MetaData (size=11, scale=2, offset=362, required=false)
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
    @MetaData (size=2, scale=0, offset=368, required=false)
    public String getUnderwritingStatusCode();
    	
    /**
     * Set the value of underwritingStatusCode.
	 * @param value the new value of underwritingStatusCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUnderwritingStatusCode
     */
    public void setUnderwritingStatusCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceIndicator.
     * @return the value of advanceIndicator.
	 * @see #setAdvanceIndicator
     */
    @MetaData (size=1, scale=0, offset=370, required=false)
    public String getAdvanceIndicator();
    	
    /**
     * Set the value of advanceIndicator.
	 * @param value the new value of advanceIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceIndicator
     */
    public void setAdvanceIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionOptionCode.
     * @return the value of commissionOptionCode.
	 * @see #setCommissionOptionCode
     */
    @MetaData (size=4, scale=0, offset=371, required=false)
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
    @MetaData (size=8, scale=0, offset=375, required=false)
    public String getInsuredDob();
    	
    /**
     * Set the value of insuredDob.
	 * @param value the new value of insuredDob.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredDob
     */
    public void setInsuredDob(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredDobYyyy.
     * @return the value of insuredDobYyyy.
	 * @see #setInsuredDobYyyy
     */
    @MetaData (size=4, scale=0, offset=375, required=false)
    public String getInsuredDobYyyy();
    	
    /**
     * Set the value of insuredDobYyyy.
	 * @param value the new value of insuredDobYyyy.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredDobYyyy
     */
    public void setInsuredDobYyyy(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredDobMm.
     * @return the value of insuredDobMm.
	 * @see #setInsuredDobMm
     */
    @MetaData (size=2, scale=0, offset=379, required=false)
    public String getInsuredDobMm();
    	
    /**
     * Set the value of insuredDobMm.
	 * @param value the new value of insuredDobMm.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredDobMm
     */
    public void setInsuredDobMm(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredDobDd.
     * @return the value of insuredDobDd.
	 * @see #setInsuredDobDd
     */
    @MetaData (size=2, scale=0, offset=381, required=false)
    public String getInsuredDobDd();
    	
    /**
     * Set the value of insuredDobDd.
	 * @param value the new value of insuredDobDd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredDobDd
     */
    public void setInsuredDobDd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredDobX.
     * @return the value of insuredDobX.
	 * @see #setInsuredDobX
     */
    @MetaData (size=8, scale=0, offset=375, required=false)
    public Long getInsuredDobX();
    	
    /**
     * Set the value of insuredDobX.
	 * @param value the new value of insuredDobX.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredDobX
     */
    public void setInsuredDobX(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of signingAgent.
     * @return the value of signingAgent.
	 * @see #setSigningAgent
     */
    @MetaData (size=10, scale=0, offset=383, required=false)
    public String getSigningAgent();
    	
    /**
     * Set the value of signingAgent.
	 * @param value the new value of signingAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSigningAgent
     */
    public void setSigningAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of covHoRecvdDate.
     * @return the value of covHoRecvdDate.
	 * @see #setCovHoRecvdDate
     */
    @MetaData (size=8, scale=0, offset=393, required=false)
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
    @MetaData (size=3, scale=0, offset=401, required=false)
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
    @MetaData (size=3, scale=0, offset=404, required=false)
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
    @MetaData (size=3, scale=0, offset=407, required=false)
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
    @MetaData (size=3, scale=0, offset=410, required=false)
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
    @MetaData (size=6, scale=0, offset=413, required=false)
    public String getCovIssueCounty();
    	
    /**
     * Set the value of covIssueCounty.
	 * @param value the new value of covIssueCounty.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCovIssueCounty
     */
    public void setCovIssueCounty(String value) throws BusinessObjectException;
    
    /**
     * Get the value of b4Code.
     * @return the value of b4Code.
	 * @see #setB4Code
     */
    @MetaData (size=4, scale=0, offset=419, required=false)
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
    @MetaData (size=5, scale=4, offset=423, required=false)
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
    @MetaData (size=5, scale=4, offset=426, required=false)
    public Double getRnCommFactor();
    	
    /**
     * Set the value of rnCommFactor.
	 * @param value the new value of rnCommFactor.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRnCommFactor
     */
    public void setRnCommFactor(Double value) throws BusinessObjectException;
}
