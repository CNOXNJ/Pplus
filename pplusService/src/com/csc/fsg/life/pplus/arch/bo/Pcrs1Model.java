package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the PCRS1 table.
**/
public interface Pcrs1Model 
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
	 *  Sets a new value to the policyNumber property.  
	 *  @param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value);
	
	/**
	 *  Returns the current value of the policyNumber property.
	 *  @return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	@MetaData (size=15)	
	public String getPolicyNumber();
	
	/**
	 *  Sets a new value to the sequenceNumber property.  
	 *  @param value New value for sequenceNumber property.
	 *  @see #getSequenceNumber
	 */
	public void setSequenceNumber(Integer value);
	
	/**
	 *  Returns the current value of the sequenceNumber property.
	 *  @return The value of the sequenceNumber property.
	 *  @see #setSequenceNumber
	 */
	@MetaData (size=4)	
	public Integer getSequenceNumber();
	
	/**
	 *  Sets a new value to the seqEffectDate property.  
	 *  @param value New value for seqEffectDate property.
	 *  @see #getSeqEffectDate
	 */
	public void setSeqEffectDate(Date value);
	
	/**
	 *  Returns the current value of the seqEffectDate property.
	 *  @return The value of the seqEffectDate property.
	 *  @see #setSeqEffectDate
	 */
	public Date getSeqEffectDate();
	
	/**
	 *  Sets a new value to the producerGrpCode property.  
	 *  @param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value);
	
	/**
	 *  Returns the current value of the producerGrpCode property.
	 *  @return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	@MetaData (size=2)	
	public String getProducerGrpCode();
	
	/**
	 *  Sets a new value to the seqCapAmt property.  
	 *  @param value New value for seqCapAmt property.
	 *  @see #getSeqCapAmt
	 */
	public void setSeqCapAmt(Double value);
	
	/**
	 *  Returns the current value of the seqCapAmt property.
	 *  @return The value of the seqCapAmt property.
	 *  @see #setSeqCapAmt
	 */
	@MetaData (size=13, scale=2)
	public Double getSeqCapAmt();
	
	/**
	 *  Sets a new value to the firstYrPremPd property.  
	 *  @param value New value for firstYrPremPd property.
	 *  @see #getFirstYrPremPd
	 */
	public void setFirstYrPremPd(Double value);
	
	/**
	 *  Returns the current value of the firstYrPremPd property.
	 *  @return The value of the firstYrPremPd property.
	 *  @see #setFirstYrPremPd
	 */
	@MetaData (size=13, scale=2)
	public Double getFirstYrPremPd();
	
	/**
	 *  Sets a new value to the renewPremPd property.  
	 *  @param value New value for renewPremPd property.
	 *  @see #getRenewPremPd
	 */
	public void setRenewPremPd(Double value);
	
	/**
	 *  Returns the current value of the renewPremPd property.
	 *  @return The value of the renewPremPd property.
	 *  @see #setRenewPremPd
	 */
	@MetaData (size=13, scale=2)
	public Double getRenewPremPd();
	
	/**
	 *  Sets a new value to the prevFrYrPrPd property.  
	 *  @param value New value for prevFrYrPrPd property.
	 *  @see #getPrevFrYrPrPd
	 */
	public void setPrevFrYrPrPd(Double value);
	
	/**
	 *  Returns the current value of the prevFrYrPrPd property.
	 *  @return The value of the prevFrYrPrPd property.
	 *  @see #setPrevFrYrPrPd
	 */
	@MetaData (size=13, scale=2)
	public Double getPrevFrYrPrPd();
	
	/**
	 *  Sets a new value to the preRenewPremPd property.  
	 *  @param value New value for preRenewPremPd property.
	 *  @see #getPreRenewPremPd
	 */
	public void setPreRenewPremPd(Double value);
	
	/**
	 *  Returns the current value of the preRenewPremPd property.
	 *  @return The value of the preRenewPremPd property.
	 *  @see #setPreRenewPremPd
	 */
	@MetaData (size=13, scale=2)
	public Double getPreRenewPremPd();
	
	/**
	 *  Sets a new value to the sequenceDuration property.  
	 *  @param value New value for sequenceDuration property.
	 *  @see #getSequenceDuration
	 */
	public void setSequenceDuration(Integer value);
	
	/**
	 *  Returns the current value of the sequenceDuration property.
	 *  @return The value of the sequenceDuration property.
	 *  @see #setSequenceDuration
	 */
	@MetaData (size=5)	
	public Integer getSequenceDuration();
	

}
