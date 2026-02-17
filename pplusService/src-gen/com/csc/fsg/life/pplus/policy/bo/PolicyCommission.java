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
 * Interface for PolicyCommission object.
 */
public interface PolicyCommission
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
     * Get the value of lastChangeOperator.
     * @return the value of lastChangeOperator.
	 * @see #setLastChangeOperator
     */
    @MetaData (size=8, scale=0, offset=18, required=false)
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
    @MetaData (size=8, scale=0, offset=26, required=false)
    public Date getLastChangeDate();
    	
    /**
     * Set the value of lastChangeDate.
	 * @param value the new value of lastChangeDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastChangeDate
     */
    public void setLastChangeDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of policyEffectiveDate.
     * @return the value of policyEffectiveDate.
	 * @see #setPolicyEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=34, required=false)
    public Date getPolicyEffectiveDate();
    	
    /**
     * Set the value of policyEffectiveDate.
	 * @param value the new value of policyEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyEffectiveDate
     */
    public void setPolicyEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of pcrStatus.
     * @return the value of pcrStatus.
	 * @see #setPcrStatus
     */
    @MetaData (size=1, scale=0, offset=42, required=false, avref="PcrStatus")
    public String getPcrStatus();
    	
    /**
     * Set the value of pcrStatus.
	 * @param value the new value of pcrStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPcrStatus
     */
    public void setPcrStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pcrStatusDate.
     * @return the value of pcrStatusDate.
	 * @see #setPcrStatusDate
     */
    @MetaData (size=8, scale=0, offset=43, required=false)
    public Date getPcrStatusDate();
    	
    /**
     * Set the value of pcrStatusDate.
	 * @param value the new value of pcrStatusDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPcrStatusDate
     */
    public void setPcrStatusDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of policyIssueDate.
     * @return the value of policyIssueDate.
	 * @see #setPolicyIssueDate
     */
    @MetaData (size=8, scale=0, offset=51, required=false)
    public Date getPolicyIssueDate();
    	
    /**
     * Set the value of policyIssueDate.
	 * @param value the new value of policyIssueDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyIssueDate
     */
    public void setPolicyIssueDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of initialPremEffDate.
     * @return the value of initialPremEffDate.
	 * @see #setInitialPremEffDate
     */
    @MetaData (size=8, scale=0, offset=59, required=false)
    public Date getInitialPremEffDate();
    	
    /**
     * Set the value of initialPremEffDate.
	 * @param value the new value of initialPremEffDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInitialPremEffDate
     */
    public void setInitialPremEffDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastFinActivityDate.
     * @return the value of lastFinActivityDate.
	 * @see #setLastFinActivityDate
     */
    @MetaData (size=8, scale=0, offset=67, required=false)
    public Date getLastFinActivityDate();
    	
    /**
     * Set the value of lastFinActivityDate.
	 * @param value the new value of lastFinActivityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastFinActivityDate
     */
    public void setLastFinActivityDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lastNonFinActivityDate.
     * @return the value of lastNonFinActivityDate.
	 * @see #setLastNonFinActivityDate
     */
    @MetaData (size=8, scale=0, offset=75, required=false)
    public Date getLastNonFinActivityDate();
    	
    /**
     * Set the value of lastNonFinActivityDate.
	 * @param value the new value of lastNonFinActivityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastNonFinActivityDate
     */
    public void setLastNonFinActivityDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of systemSourceCode.
     * @return the value of systemSourceCode.
	 * @see #setSystemSourceCode
     */
    @MetaData (size=2, scale=0, offset=83, required=false)
    public String getSystemSourceCode();
    	
    /**
     * Set the value of systemSourceCode.
	 * @param value the new value of systemSourceCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSystemSourceCode
     */
    public void setSystemSourceCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of statutoryCompanyCode.
     * @return the value of statutoryCompanyCode.
	 * @see #setStatutoryCompanyCode
     */
    @MetaData (size=3, scale=0, offset=85, required=false)
    public String getStatutoryCompanyCode();
    	
    /**
     * Set the value of statutoryCompanyCode.
	 * @param value the new value of statutoryCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getStatutoryCompanyCode
     */
    public void setStatutoryCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productPrefix.
     * @return the value of productPrefix.
	 * @see #setProductPrefix
     */
    @MetaData (size=1, scale=0, offset=88, required=false)
    public String getProductPrefix();
    	
    /**
     * Set the value of productPrefix.
	 * @param value the new value of productPrefix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductPrefix
     */
    public void setProductPrefix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of productSuffix.
     * @return the value of productSuffix.
	 * @see #setProductSuffix
     */
    @MetaData (size=1, scale=0, offset=89, required=false)
    public String getProductSuffix();
    	
    /**
     * Set the value of productSuffix.
	 * @param value the new value of productSuffix.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductSuffix
     */
    public void setProductSuffix(String value) throws BusinessObjectException;
    
    /**
     * Get the value of policyDuration.
     * @return the value of policyDuration.
	 * @see #setPolicyDuration
     */
    @MetaData (size=2, scale=0, offset=90, required=false)
    public Long getPolicyDuration();
    	
    /**
     * Set the value of policyDuration.
	 * @param value the new value of policyDuration.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyDuration
     */
    public void setPolicyDuration(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of policyStatus.
     * @return the value of policyStatus.
	 * @see #setPolicyStatus
     */
    @MetaData (size=1, scale=0, offset=92, required=false, avref="PolicyStatus")
    public String getPolicyStatus();
    	
    /**
     * Set the value of policyStatus.
	 * @param value the new value of policyStatus.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyStatus
     */
    public void setPolicyStatus(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billingClientNumber.
     * @return the value of billingClientNumber.
	 * @see #setBillingClientNumber
     */
    @MetaData (size=15, scale=0, offset=93, required=false)
    public String getBillingClientNumber();
    	
    /**
     * Set the value of billingClientNumber.
	 * @param value the new value of billingClientNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingClientNumber
     */
    public void setBillingClientNumber(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billOptionCode.
     * @return the value of billOptionCode.
	 * @see #setBillOptionCode
     */
    @MetaData (size=1, scale=0, offset=108, required=false)
    public String getBillOptionCode();
    	
    /**
     * Set the value of billOptionCode.
	 * @param value the new value of billOptionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillOptionCode
     */
    public void setBillOptionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billingFrequency.
     * @return the value of billingFrequency.
	 * @see #setBillingFrequency
     */
    @MetaData (size=2, scale=0, offset=109, required=false, avref="BillingFrequency")
    public String getBillingFrequency();
    	
    /**
     * Set the value of billingFrequency.
	 * @param value the new value of billingFrequency.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingFrequency
     */
    public void setBillingFrequency(String value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyCommissionBillingSkipInformation.
	 * @return the value of PolicyCommissionBillingSkipInformation
     */
    @MetaData (size=10, occurrenceCount=2, offset=111)
    public List<PolicyCommissionBillingSkipInformation> getPolicyCommissionBillingSkipInformation();
    
    /**
     * Create an new instance of PolicyCommissionBillingSkipInformationCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyCommissionBillingSkipInformation createPolicyCommissionBillingSkipInformation() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyCommissionBillingSkipInformation list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyCommissionBillingSkipInformation(PolicyCommissionBillingSkipInformation value) throws BusinessObjectException;
    
    
    /**
     * Get the value of coveragePlanCode.
     * @return the value of coveragePlanCode.
	 * @see #setCoveragePlanCode
     */
    @MetaData (size=6, scale=0, offset=131, required=false)
    public String getCoveragePlanCode();
    	
    /**
     * Set the value of coveragePlanCode.
	 * @param value the new value of coveragePlanCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoveragePlanCode
     */
    public void setCoveragePlanCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of aproductCode.
     * @return the value of aproductCode.
	 * @see #setAproductCode
     */
    @MetaData (size=2, scale=0, offset=131, required=false)
    public String getAproductCode();
    	
    /**
     * Set the value of aproductCode.
	 * @param value the new value of aproductCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAproductCode
     */
    public void setAproductCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of aseriesCode.
     * @return the value of aseriesCode.
	 * @see #setAseriesCode
     */
    @MetaData (size=2, scale=0, offset=133, required=false)
    public String getAseriesCode();
    	
    /**
     * Set the value of aseriesCode.
	 * @param value the new value of aseriesCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAseriesCode
     */
    public void setAseriesCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of aclassCode.
     * @return the value of aclassCode.
	 * @see #setAclassCode
     */
    @MetaData (size=2, scale=0, offset=135, required=false)
    public String getAclassCode();
    	
    /**
     * Set the value of aclassCode.
	 * @param value the new value of aclassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAclassCode
     */
    public void setAclassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceIndicator.
     * @return the value of advanceIndicator.
	 * @see #setAdvanceIndicator
     */
    @MetaData (size=1, scale=0, offset=137, required=false)
    public String getAdvanceIndicator();
    	
    /**
     * Set the value of advanceIndicator.
	 * @param value the new value of advanceIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceIndicator
     */
    public void setAdvanceIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of restrictionCode.
     * @return the value of restrictionCode.
	 * @see #setRestrictionCode
     */
    @MetaData (size=1, scale=0, offset=138, required=false, avref="RestrictionCode")
    public String getRestrictionCode();
    	
    /**
     * Set the value of restrictionCode.
	 * @param value the new value of restrictionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRestrictionCode
     */
    public void setRestrictionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of abcIndicator.
     * @return the value of abcIndicator.
	 * @see #setAbcIndicator
     */
    @MetaData (size=1, scale=0, offset=139, required=false)
    public String getAbcIndicator();
    	
    /**
     * Set the value of abcIndicator.
	 * @param value the new value of abcIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAbcIndicator
     */
    public void setAbcIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of issueAge.
     * @return the value of issueAge.
	 * @see #setIssueAge
     */
    @MetaData (size=3, scale=0, offset=140, required=false)
    public Long getIssueAge();
    	
    /**
     * Set the value of issueAge.
	 * @param value the new value of issueAge.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueAge
     */
    public void setIssueAge(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of issueState.
     * @return the value of issueState.
	 * @see #setIssueState
     */
    @MetaData (size=3, scale=0, offset=143, required=false, avref="StateCode")
    public String getIssueState();
    	
    /**
     * Set the value of issueState.
	 * @param value the new value of issueState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueState
     */
    public void setIssueState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredLastName.
     * @return the value of insuredLastName.
	 * @see #setInsuredLastName
     */
    @MetaData (size=35, scale=0, offset=146, required=false)
    public String getInsuredLastName();
    	
    /**
     * Set the value of insuredLastName.
	 * @param value the new value of insuredLastName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredLastName
     */
    public void setInsuredLastName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of maximumAdvanceAmount.
     * @return the value of maximumAdvanceAmount.
	 * @see #setMaximumAdvanceAmount
     */
    @MetaData (size=11, scale=2, offset=181, required=false)
    public Double getMaximumAdvanceAmount();
    	
    /**
     * Set the value of maximumAdvanceAmount.
	 * @param value the new value of maximumAdvanceAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaximumAdvanceAmount
     */
    public void setMaximumAdvanceAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of advanceBalanceAmount.
     * @return the value of advanceBalanceAmount.
	 * @see #setAdvanceBalanceAmount
     */
    @MetaData (size=11, scale=2, offset=187, required=false)
    public Double getAdvanceBalanceAmount();
    	
    /**
     * Set the value of advanceBalanceAmount.
	 * @param value the new value of advanceBalanceAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdvanceBalanceAmount
     */
    public void setAdvanceBalanceAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of productType.
     * @return the value of productType.
	 * @see #setProductType
     */
    @MetaData (size=10, scale=0, offset=193, required=false)
    public String getProductType();
    	
    /**
     * Set the value of productType.
	 * @param value the new value of productType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getProductType
     */
    public void setProductType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of numberOfLives.
     * @return the value of numberOfLives.
	 * @see #setNumberOfLives
     */
    @MetaData (size=7, scale=0, offset=203, required=false)
    public Long getNumberOfLives();
    	
    /**
     * Set the value of numberOfLives.
	 * @param value the new value of numberOfLives.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNumberOfLives
     */
    public void setNumberOfLives(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of acmicLicenseVerifySw.
     * @return the value of acmicLicenseVerifySw.
	 * @see #setAcmicLicenseVerifySw
     */
    @MetaData (size=1, scale=0, offset=207, required=false)
    public String getAcmicLicenseVerifySw();
    	
    /**
     * Set the value of acmicLicenseVerifySw.
	 * @param value the new value of acmicLicenseVerifySw.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAcmicLicenseVerifySw
     */
    public void setAcmicLicenseVerifySw(String value) throws BusinessObjectException;
    
    /**
     * Get the value of adminCompanyCode.
     * @return the value of adminCompanyCode.
	 * @see #setAdminCompanyCode
     */
    @MetaData (size=3, scale=0, offset=208, required=false, avref="AdminCompanyCode")
    public String getAdminCompanyCode();
    	
    /**
     * Set the value of adminCompanyCode.
	 * @param value the new value of adminCompanyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAdminCompanyCode
     */
    public void setAdminCompanyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of anticipatedAnnualPrem.
     * @return the value of anticipatedAnnualPrem.
	 * @see #setAnticipatedAnnualPrem
     */
    @MetaData (size=11, scale=2, offset=211, required=false)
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
    @MetaData (size=11, scale=2, offset=217, required=false)
    public Double getModalPremium();
    	
    /**
     * Set the value of modalPremium.
	 * @param value the new value of modalPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getModalPremium
     */
    public void setModalPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyCommissionFirstYearPremiums.
     * @return the value of PolicyCommissionFirstYearPremiums.
	 * @see #setPolicyCommissionFirstYearPremiums
     */
    @MetaData (size=48, offset=223)
    public PolicyCommissionFirstYearPremiums getPolicyCommissionFirstYearPremiums();

    /**
	 * Sets the value of PolicyCommissionFirstYearPremiums.
	 * @param value the new value of PolicyCommissionFirstYearPremiums.
	 * @see #getPolicyCommissionFirstYearPremiums
	 */
    public void setPolicyCommissionFirstYearPremiums(PolicyCommissionFirstYearPremiums value);
    
    /**
     * Get the value of PolicyCommissionRenewalPremiums.
     * @return the value of PolicyCommissionRenewalPremiums.
	 * @see #setPolicyCommissionRenewalPremiums
     */
    @MetaData (size=48, offset=271)
    public PolicyCommissionRenewalPremiums getPolicyCommissionRenewalPremiums();

    /**
	 * Sets the value of PolicyCommissionRenewalPremiums.
	 * @param value the new value of PolicyCommissionRenewalPremiums.
	 * @see #getPolicyCommissionRenewalPremiums
	 */
    public void setPolicyCommissionRenewalPremiums(PolicyCommissionRenewalPremiums value);
    
    /**
     * Get the value of coiBasis.
     * @return the value of coiBasis.
	 * @see #setCoiBasis
     */
    @MetaData (size=11, scale=2, offset=319, required=false)
    public Double getCoiBasis();
    	
    /**
     * Set the value of coiBasis.
	 * @param value the new value of coiBasis.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoiBasis
     */
    public void setCoiBasis(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of currentYearAdvanceBalance.
     * @return the value of currentYearAdvanceBalance.
	 * @see #setCurrentYearAdvanceBalance
     */
    @MetaData (size=11, scale=2, offset=325, required=false)
    public Double getCurrentYearAdvanceBalance();
    	
    /**
     * Set the value of currentYearAdvanceBalance.
	 * @param value the new value of currentYearAdvanceBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCurrentYearAdvanceBalance
     */
    public void setCurrentYearAdvanceBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of maxAdvanceBasisToDate.
     * @return the value of maxAdvanceBasisToDate.
	 * @see #setMaxAdvanceBasisToDate
     */
    @MetaData (size=11, scale=2, offset=331, required=false)
    public Double getMaxAdvanceBasisToDate();
    	
    /**
     * Set the value of maxAdvanceBasisToDate.
	 * @param value the new value of maxAdvanceBasisToDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaxAdvanceBasisToDate
     */
    public void setMaxAdvanceBasisToDate(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of userArea1.
     * @return the value of userArea1.
	 * @see #setUserArea1
     */
    @MetaData (size=60, scale=0, offset=337, required=false)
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
    @MetaData (size=60, scale=0, offset=397, required=false)
    public String getUserArea2();
    	
    /**
     * Set the value of userArea2.
	 * @param value the new value of userArea2.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUserArea2
     */
    public void setUserArea2(String value) throws BusinessObjectException;
    
    /**
     * Get the value of maximumSequenceNumber.
     * @return the value of maximumSequenceNumber.
	 * @see #setMaximumSequenceNumber
     */
    @MetaData (size=3, scale=0, offset=457, required=false)
    public Long getMaximumSequenceNumber();
    	
    /**
     * Set the value of maximumSequenceNumber.
	 * @param value the new value of maximumSequenceNumber.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMaximumSequenceNumber
     */
    public void setMaximumSequenceNumber(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyCommissionSequenceCapLimitsInfoArea.
	 * @return the value of PolicyCommissionSequenceCapLimitsInfoArea
     */
    @MetaData (size=52, occurrenceCount=40, offset=459)
    public List<PolicyCommissionSequenceCapLimitsInfoArea> getPolicyCommissionSequenceCapLimitsInfoArea();
    
    /**
     * Create an new instance of PolicyCommissionSequenceCapLimitsInfoAreaCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyCommissionSequenceCapLimitsInfoArea createPolicyCommissionSequenceCapLimitsInfoArea() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyCommissionSequenceCapLimitsInfoArea list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyCommissionSequenceCapLimitsInfoArea(PolicyCommissionSequenceCapLimitsInfoArea value) throws BusinessObjectException;
    
    
    /**
     * Get the value of businessCode.
     * @return the value of businessCode.
	 * @see #setBusinessCode
     */
    @MetaData (size=2, scale=0, offset=2539, required=false)
    public Long getBusinessCode();
    	
    /**
     * Set the value of businessCode.
	 * @param value the new value of businessCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBusinessCode
     */
    public void setBusinessCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of restrictionEffectiveDate.
     * @return the value of restrictionEffectiveDate.
	 * @see #setRestrictionEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=2541, required=false)
    public Date getRestrictionEffectiveDate();
    	
    /**
     * Set the value of restrictionEffectiveDate.
	 * @param value the new value of restrictionEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRestrictionEffectiveDate
     */
    public void setRestrictionEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of lineOfBusinessCode.
     * @return the value of lineOfBusinessCode.
	 * @see #setLineOfBusinessCode
     */
    @MetaData (size=3, scale=0, offset=2549, required=false, avref="Lineofbusiness")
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
    @MetaData (size=6, scale=0, offset=2552, required=false)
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
    @MetaData (size=10, scale=0, offset=2558, required=false)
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
    @MetaData (size=3, scale=0, offset=2568, required=false)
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
    @MetaData (size=8, scale=0, offset=2571, required=false)
    public Date getApplicationSignedDate();
    	
    /**
     * Set the value of applicationSignedDate.
	 * @param value the new value of applicationSignedDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getApplicationSignedDate
     */
    public void setApplicationSignedDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of abcEffectiveDate.
     * @return the value of abcEffectiveDate.
	 * @see #setAbcEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=2579, required=false)
    public Date getAbcEffectiveDate();
    	
    /**
     * Set the value of abcEffectiveDate.
	 * @param value the new value of abcEffectiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAbcEffectiveDate
     */
    public void setAbcEffectiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyCommissionOriginalLevel1Info.
	 * @return the value of PolicyCommissionOriginalLevel1Info
     */
    @MetaData (size=13, occurrenceCount=10, offset=2587)
    public List<PolicyCommissionOriginalLevel1Info> getPolicyCommissionOriginalLevel1Info();
    
    /**
     * Create an new instance of PolicyCommissionOriginalLevel1InfoCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyCommissionOriginalLevel1Info createPolicyCommissionOriginalLevel1Info() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyCommissionOriginalLevel1Info list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyCommissionOriginalLevel1Info(PolicyCommissionOriginalLevel1Info value) throws BusinessObjectException;
    
    
    /**
     * Get the value of netCommissionInd.
     * @return the value of netCommissionInd.
	 * @see #setNetCommissionInd
     */
    @MetaData (size=1, scale=0, offset=2717, required=false)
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
    @MetaData (size=8, scale=0, offset=2718, required=false)
    public Date getNetCommEligibilityDate();
    	
    /**
     * Set the value of netCommEligibilityDate.
	 * @param value the new value of netCommEligibilityDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNetCommEligibilityDate
     */
    public void setNetCommEligibilityDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of retainedCommBalance.
     * @return the value of retainedCommBalance.
	 * @see #setRetainedCommBalance
     */
    @MetaData (size=11, scale=2, offset=2726, required=false)
    public Double getRetainedCommBalance();
    	
    /**
     * Set the value of retainedCommBalance.
	 * @param value the new value of retainedCommBalance.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRetainedCommBalance
     */
    public void setRetainedCommBalance(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of marketGroupCode.
     * @return the value of marketGroupCode.
	 * @see #setMarketGroupCode
     */
    @MetaData (size=4, scale=0, offset=2732, required=false)
    public String getMarketGroupCode();
    	
    /**
     * Set the value of marketGroupCode.
	 * @param value the new value of marketGroupCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getMarketGroupCode
     */
    public void setMarketGroupCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of billingIndicator.
     * @return the value of billingIndicator.
	 * @see #setBillingIndicator
     */
    @MetaData (size=1, scale=0, offset=2736, required=false, avref="BillingIndicator")
    public String getBillingIndicator();
    	
    /**
     * Set the value of billingIndicator.
	 * @param value the new value of billingIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getBillingIndicator
     */
    public void setBillingIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionMethod.
     * @return the value of commissionMethod.
	 * @see #setCommissionMethod
     */
    @MetaData (size=1, scale=0, offset=2737, required=false, avref="CommissionMethod")
    public String getCommissionMethod();
    	
    /**
     * Set the value of commissionMethod.
	 * @param value the new value of commissionMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionMethod
     */
    public void setCommissionMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of fileCode.
     * @return the value of fileCode.
	 * @see #setFileCode
     */
    @MetaData (size=5, scale=0, offset=2738, required=false)
    public Long getFileCode();
    	
    /**
     * Set the value of fileCode.
	 * @param value the new value of fileCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFileCode
     */
    public void setFileCode(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of earliestRecoupmentDate.
     * @return the value of earliestRecoupmentDate.
	 * @see #setEarliestRecoupmentDate
     */
    @MetaData (size=8, scale=0, offset=2741, required=false)
    public Date getEarliestRecoupmentDate();
    	
    /**
     * Set the value of earliestRecoupmentDate.
	 * @param value the new value of earliestRecoupmentDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getEarliestRecoupmentDate
     */
    public void setEarliestRecoupmentDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of policyAnniversaryDate.
     * @return the value of policyAnniversaryDate.
	 * @see #setPolicyAnniversaryDate
     */
    @MetaData (size=8, scale=0, offset=2749, required=false)
    public Date getPolicyAnniversaryDate();
    	
    /**
     * Set the value of policyAnniversaryDate.
	 * @param value the new value of policyAnniversaryDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPolicyAnniversaryDate
     */
    public void setPolicyAnniversaryDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of historyControlDate.
     * @return the value of historyControlDate.
	 * @see #setHistoryControlDate
     */
    @MetaData (size=8, scale=0, offset=2757, required=false)
    public Date getHistoryControlDate();
    	
    /**
     * Set the value of historyControlDate.
	 * @param value the new value of historyControlDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHistoryControlDate
     */
    public void setHistoryControlDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumClassCode.
     * @return the value of premiumClassCode.
	 * @see #setPremiumClassCode
     */
    @MetaData (size=1, scale=0, offset=2765, required=false)
    public String getPremiumClassCode();
    	
    /**
     * Set the value of premiumClassCode.
	 * @param value the new value of premiumClassCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumClassCode
     */
    public void setPremiumClassCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredSex.
     * @return the value of insuredSex.
	 * @see #setInsuredSex
     */
    @MetaData (size=1, scale=0, offset=2766, required=false, avref="SexCode")
    public String getInsuredSex();
    	
    /**
     * Set the value of insuredSex.
	 * @param value the new value of insuredSex.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredSex
     */
    public void setInsuredSex(String value) throws BusinessObjectException;
    
    /**
     * Get the value of targetIndicator.
     * @return the value of targetIndicator.
	 * @see #setTargetIndicator
     */
    @MetaData (size=1, scale=0, offset=2767, required=false)
    public String getTargetIndicator();
    	
    /**
     * Set the value of targetIndicator.
	 * @param value the new value of targetIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTargetIndicator
     */
    public void setTargetIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of coverageCounter.
     * @return the value of coverageCounter.
	 * @see #setCoverageCounter
     */
    @MetaData (size=3, scale=0, offset=2768, required=false)
    public Long getCoverageCounter();
    	
    /**
     * Set the value of coverageCounter.
	 * @param value the new value of coverageCounter.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCoverageCounter
     */
    public void setCoverageCounter(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of jointInd.
     * @return the value of jointInd.
	 * @see #setJointInd
     */
    @MetaData (size=1, scale=0, offset=2770, required=false)
    public String getJointInd();
    	
    /**
     * Set the value of jointInd.
	 * @param value the new value of jointInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getJointInd
     */
    public void setJointInd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of faceAmount.
     * @return the value of faceAmount.
	 * @see #setFaceAmount
     */
    @MetaData (size=11, scale=2, offset=2772, required=false)
    public Double getFaceAmount();
    	
    /**
     * Set the value of faceAmount.
	 * @param value the new value of faceAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getFaceAmount
     */
    public void setFaceAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of pensionCode.
     * @return the value of pensionCode.
	 * @see #setPensionCode
     */
    @MetaData (size=1, scale=0, offset=2778, required=false, avref="PensionCode")
    public String getPensionCode();
    	
    /**
     * Set the value of pensionCode.
	 * @param value the new value of pensionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPensionCode
     */
    public void setPensionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of participationCode.
     * @return the value of participationCode.
	 * @see #setParticipationCode
     */
    @MetaData (size=1, scale=0, offset=2779, required=false, avref="ParticipationCode")
    public String getParticipationCode();
    	
    /**
     * Set the value of participationCode.
	 * @param value the new value of participationCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getParticipationCode
     */
    public void setParticipationCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of qualificationCode.
     * @return the value of qualificationCode.
	 * @see #setQualificationCode
     */
    @MetaData (size=1, scale=0, offset=2780, required=false, avref="QualificationCode")
    public String getQualificationCode();
    	
    /**
     * Set the value of qualificationCode.
	 * @param value the new value of qualificationCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getQualificationCode
     */
    public void setQualificationCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of groupIndCode.
     * @return the value of groupIndCode.
	 * @see #setGroupIndCode
     */
    @MetaData (size=1, scale=0, offset=2781, required=false, avref="GroupIndividualCode")
    public String getGroupIndCode();
    	
    /**
     * Set the value of groupIndCode.
	 * @param value the new value of groupIndCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupIndCode
     */
    public void setGroupIndCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialCaseIndicator.
     * @return the value of specialCaseIndicator.
	 * @see #setSpecialCaseIndicator
     */
    @MetaData (size=1, scale=0, offset=2782, required=false)
    public String getSpecialCaseIndicator();
    	
    /**
     * Set the value of specialCaseIndicator.
	 * @param value the new value of specialCaseIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getSpecialCaseIndicator
     */
    public void setSpecialCaseIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of premiumIndicator.
     * @return the value of premiumIndicator.
	 * @see #setPremiumIndicator
     */
    @MetaData (size=1, scale=0, offset=2783, required=false, avref="PremiumIndicator")
    public String getPremiumIndicator();
    	
    /**
     * Set the value of premiumIndicator.
	 * @param value the new value of premiumIndicator.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPremiumIndicator
     */
    public void setPremiumIndicator(String value) throws BusinessObjectException;
    
    /**
     * Get the value of specialClassCode.
     * @return the value of specialClassCode.
	 * @see #setSpecialClassCode
     */
    @MetaData (size=2, scale=0, offset=2784, required=false)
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
    @MetaData (size=1, scale=0, offset=2786, required=false)
    public String getReplacementType();
    	
    /**
     * Set the value of replacementType.
	 * @param value the new value of replacementType.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getReplacementType
     */
    public void setReplacementType(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionEndDate.
     * @return the value of commissionEndDate.
	 * @see #setCommissionEndDate
     */
    @MetaData (size=8, scale=0, offset=2787, required=false)
    public Date getCommissionEndDate();
    	
    /**
     * Set the value of commissionEndDate.
	 * @param value the new value of commissionEndDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionEndDate
     */
    public void setCommissionEndDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of nonStandardInd.
     * @return the value of nonStandardInd.
	 * @see #setNonStandardInd
     */
    @MetaData (size=1, scale=0, offset=2795, required=false, avref="NonStandardIndicator")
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
    @MetaData (size=11, scale=2, offset=2796, required=false)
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
    @MetaData (size=1, scale=0, offset=2802, required=false)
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
    @MetaData (size=11, scale=2, offset=2803, required=false)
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
    @MetaData (size=1, scale=0, offset=2809, required=false)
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
    @MetaData (size=11, scale=2, offset=2810, required=false)
    public Double getRatingFactorPremium();
    	
    /**
     * Set the value of ratingFactorPremium.
	 * @param value the new value of ratingFactorPremium.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getRatingFactorPremium
     */
    public void setRatingFactorPremium(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of PolicyCommissionFlatExtraCommissionCode.
	 * @return the value of PolicyCommissionFlatExtraCommissionCode
     */
    @MetaData (size=1, occurrenceCount=6, offset=2816)
    public List<PolicyCommissionFlatExtraCommissionCode> getPolicyCommissionFlatExtraCommissionCode();
    
    /**
     * Create an new instance of PolicyCommissionFlatExtraCommissionCodeCopyObject.
	 * @return the new instance.
	 * @throws BusinessObjectException if unable to create an initialize the new object.
     */
    public PolicyCommissionFlatExtraCommissionCode createPolicyCommissionFlatExtraCommissionCode() throws BusinessObjectException;
    
    /**
	 * Remove an object from the PolicyCommissionFlatExtraCommissionCode list.
	 * @param value The object to remove from the list.
	 * @return true if the object was found in the list and removed.
	 * @throws BusinessObjectException if unable to remove the object from the collection.
     */
    public boolean removePolicyCommissionFlatExtraCommissionCode(PolicyCommissionFlatExtraCommissionCode value) throws BusinessObjectException;
    
    
    /**
     * Get the value of flatExtraPremium.
     * @return the value of flatExtraPremium.
	 * @see #setFlatExtraPremium
     */
    @MetaData (size=11, scale=2, offset=2822, required=false)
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
    @MetaData (size=8, scale=0, offset=2828, required=false)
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
    @MetaData (size=2, scale=0, offset=2836, required=false, avref="UnderwritingStatusCode")
    public String getUnderwritingStatusCode();
    	
    /**
     * Set the value of underwritingStatusCode.
	 * @param value the new value of underwritingStatusCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getUnderwritingStatusCode
     */
    public void setUnderwritingStatusCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of abcValuationMethod.
     * @return the value of abcValuationMethod.
	 * @see #setAbcValuationMethod
     */
    @MetaData (size=1, scale=0, offset=2838, required=false)
    public String getAbcValuationMethod();
    	
    /**
     * Set the value of abcValuationMethod.
	 * @param value the new value of abcValuationMethod.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAbcValuationMethod
     */
    public void setAbcValuationMethod(String value) throws BusinessObjectException;
    
    /**
     * Get the value of lastAbcValuationDate.
     * @return the value of lastAbcValuationDate.
	 * @see #setLastAbcValuationDate
     */
    @MetaData (size=8, scale=0, offset=2839, required=false)
    public Date getLastAbcValuationDate();
    	
    /**
     * Set the value of lastAbcValuationDate.
	 * @param value the new value of lastAbcValuationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getLastAbcValuationDate
     */
    public void setLastAbcValuationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of nextAbcValuationDate.
     * @return the value of nextAbcValuationDate.
	 * @see #setNextAbcValuationDate
     */
    @MetaData (size=8, scale=0, offset=2847, required=false)
    public Date getNextAbcValuationDate();
    	
    /**
     * Set the value of nextAbcValuationDate.
	 * @param value the new value of nextAbcValuationDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextAbcValuationDate
     */
    public void setNextAbcValuationDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of residentState.
     * @return the value of residentState.
	 * @see #setResidentState
     */
    @MetaData (size=3, scale=0, offset=2855, required=false, avref="StateCode")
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
    @MetaData (size=6, scale=0, offset=2858, required=false)
    public String getIssueCounty();
    	
    /**
     * Set the value of issueCounty.
	 * @param value the new value of issueCounty.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getIssueCounty
     */
    public void setIssueCounty(String value) throws BusinessObjectException;
    
    /**
     * Get the value of archiveDate.
     * @return the value of archiveDate.
	 * @see #setArchiveDate
     */
    @MetaData (size=8, scale=0, offset=2864, required=false)
    public Date getArchiveDate();
    	
    /**
     * Set the value of archiveDate.
	 * @param value the new value of archiveDate.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getArchiveDate
     */
    public void setArchiveDate(Date value) throws BusinessObjectException;
    
    /**
     * Get the value of groupFirstPolNum.
     * @return the value of groupFirstPolNum.
	 * @see #setGroupFirstPolNum
     */
    @MetaData (size=15, scale=0, offset=2872, required=false)
    public String getGroupFirstPolNum();
    	
    /**
     * Set the value of groupFirstPolNum.
	 * @param value the new value of groupFirstPolNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getGroupFirstPolNum
     */
    public void setGroupFirstPolNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of nextProducerGroupCtr.
     * @return the value of nextProducerGroupCtr.
	 * @see #setNextProducerGroupCtr
     */
    @MetaData (size=3, scale=0, offset=2887, required=false)
    public Long getNextProducerGroupCtr();
    	
    /**
     * Set the value of nextProducerGroupCtr.
	 * @param value the new value of nextProducerGroupCtr.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getNextProducerGroupCtr
     */
    public void setNextProducerGroupCtr(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of tradePartnerIdNum.
     * @return the value of tradePartnerIdNum.
	 * @see #setTradePartnerIdNum
     */
    @MetaData (size=20, scale=0, offset=2890, required=false)
    public String getTradePartnerIdNum();
    	
    /**
     * Set the value of tradePartnerIdNum.
	 * @param value the new value of tradePartnerIdNum.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTradePartnerIdNum
     */
    public void setTradePartnerIdNum(String value) throws BusinessObjectException;
    
    /**
     * Get the value of clearinghouseName.
     * @return the value of clearinghouseName.
	 * @see #setClearinghouseName
     */
    @MetaData (size=30, scale=0, offset=2910, required=false)
    public String getClearinghouseName();
    	
    /**
     * Set the value of clearinghouseName.
	 * @param value the new value of clearinghouseName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getClearinghouseName
     */
    public void setClearinghouseName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of planEffectiveDate.
     * @return the value of planEffectiveDate.
	 * @see #setPlanEffectiveDate
     */
    @MetaData (size=8, scale=0, offset=2940, required=false)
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
    @MetaData (size=8, scale=0, offset=2948, required=false)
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
    @MetaData (size=80, scale=0, offset=2956, required=false)
    public String getPlanName();
    	
    /**
     * Set the value of planName.
	 * @param value the new value of planName.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanName
     */
    public void setPlanName(String value) throws BusinessObjectException;
    
    /**
     * Get the value of commissionOptionCode.
     * @return the value of commissionOptionCode.
	 * @see #setCommissionOptionCode
     */
    @MetaData (size=4, scale=0, offset=3036, required=false, avref="CommOptionCode")
    public String getCommissionOptionCode();
    	
    /**
     * Set the value of commissionOptionCode.
	 * @param value the new value of commissionOptionCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCommissionOptionCode
     */
    public void setCommissionOptionCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of admnClassCode.
     * @return the value of admnClassCode.
	 * @see #setAdmnClassCode
     */
    @MetaData (size=2, scale=0, offset=3040, required=false)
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
    @MetaData (size=8, scale=0, offset=3042, required=false)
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
    @MetaData (size=4, scale=0, offset=3042, required=false)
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
    @MetaData (size=2, scale=0, offset=3046, required=false)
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
    @MetaData (size=2, scale=0, offset=3048, required=false)
    public String getInsuredDobDd();
    	
    /**
     * Set the value of insuredDobDd.
	 * @param value the new value of insuredDobDd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredDobDd
     */
    public void setInsuredDobDd(String value) throws BusinessObjectException;
    
    /**
     * Get the value of insuredDobR.
     * @return the value of insuredDobR.
	 * @see #setInsuredDobR
     */
    @MetaData (size=8, scale=0, offset=3042, required=false)
    public Long getInsuredDobR();
    	
    /**
     * Set the value of insuredDobR.
	 * @param value the new value of insuredDobR.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getInsuredDobR
     */
    public void setInsuredDobR(Long value) throws BusinessObjectException;
    
    /**
     * Get the value of planId.
     * @return the value of planId.
	 * @see #setPlanId
     */
    @MetaData (size=15, scale=0, offset=3050, required=false)
    public String getPlanId();
    	
    /**
     * Set the value of planId.
	 * @param value the new value of planId.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPlanId
     */
    public void setPlanId(String value) throws BusinessObjectException;
    
    /**
     * Get the value of highWaterMark.
     * @return the value of highWaterMark.
	 * @see #setHighWaterMark
     */
    @MetaData (size=1, scale=0, offset=3065, required=false)
    public String getHighWaterMark();
    	
    /**
     * Set the value of highWaterMark.
	 * @param value the new value of highWaterMark.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHighWaterMark
     */
    public void setHighWaterMark(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originalSigningAgent.
     * @return the value of originalSigningAgent.
	 * @see #setOriginalSigningAgent
     */
    @MetaData (size=10, scale=0, offset=3066, required=false)
    public String getOriginalSigningAgent();
    	
    /**
     * Set the value of originalSigningAgent.
	 * @param value the new value of originalSigningAgent.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getOriginalSigningAgent
     */
    public void setOriginalSigningAgent(String value) throws BusinessObjectException;
    
    /**
     * Get the value of highWaterPremAmount.
     * @return the value of highWaterPremAmount.
	 * @see #setHighWaterPremAmount
     */
    @MetaData (size=11, scale=2, offset=3076, required=false)
    public Double getHighWaterPremAmount();
    	
    /**
     * Set the value of highWaterPremAmount.
	 * @param value the new value of highWaterPremAmount.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getHighWaterPremAmount
     */
    public void setHighWaterPremAmount(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of annualAccumPrem.
     * @return the value of annualAccumPrem.
	 * @see #setAnnualAccumPrem
     */
    @MetaData (size=11, scale=2, offset=3082, required=false)
    public Double getAnnualAccumPrem();
    	
    /**
     * Set the value of annualAccumPrem.
	 * @param value the new value of annualAccumPrem.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getAnnualAccumPrem
     */
    public void setAnnualAccumPrem(Double value) throws BusinessObjectException;
    
    /**
     * Get the value of concurrencyCode.
     * @return the value of concurrencyCode.
	 * @see #setConcurrencyCode
     */
    @MetaData (size=2, scale=0, offset=3088, required=false)
    public String getConcurrencyCode();
    	
    /**
     * Set the value of concurrencyCode.
	 * @param value the new value of concurrencyCode.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getConcurrencyCode
     */
    public void setConcurrencyCode(String value) throws BusinessObjectException;
    
    /**
     * Get the value of timeStamp.
     * @return the value of timeStamp.
	 * @see #setTimeStamp
     */
    @MetaData (size=26, scale=0, offset=3090, required=false)
    public String getTimeStamp();
    	
    /**
     * Set the value of timeStamp.
	 * @param value the new value of timeStamp.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTimeStamp
     */
    public void setTimeStamp(String value) throws BusinessObjectException;
    
    /**
     * Get the value of pcrHoRecvdDate.
     * @return the value of pcrHoRecvdDate.
	 * @see #setPcrHoRecvdDate
     */
    @MetaData (size=8, scale=0, offset=3116, required=false, avref="StateCode")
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
    @MetaData (size=3, scale=0, offset=3124, required=false, avref="StateCode")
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
    @MetaData (size=3, scale=0, offset=3127, required=false, avref="StateCode")
    public String getPcrDeliveryState();
    	
    /**
     * Set the value of pcrDeliveryState.
	 * @param value the new value of pcrDeliveryState.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getPcrDeliveryState
     */
    public void setPcrDeliveryState(String value) throws BusinessObjectException;
    
    /**
     * Get the value of originalBdc.
     * @return the value of originalBdc.
	 * @see #setOriginalBdc
     */
    @MetaData (size=10, scale=0, offset=3130, required=false)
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
    @MetaData (size=10, scale=0, offset=3140, required=false)
    public String getCurrentBdc();
    	
    /**
     * Set the value of currentBdc.
	 * @param value the new value of currentBdc.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getCurrentBdc
     */
    public void setCurrentBdc(String value) throws BusinessObjectException;
    
    /**
     * Get the value of trxPendingInd.
     * @return the value of trxPendingInd.
	 * @see #setTrxPendingInd
     */
    @MetaData (size=1, scale=0, offset=3150, required=false)
    public String getTrxPendingInd();
    	
    /**
     * Set the value of trxPendingInd.
	 * @param value the new value of trxPendingInd.
	 * @throws BusinessObjectException If there is a problem setting the value.
	 * @see #getTrxPendingInd
     */
    public void setTrxPendingInd(String value) throws BusinessObjectException;
}
