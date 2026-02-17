package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the PCRS1 table.
**/
public class Pcrs1ModelImpl 
	extends BaseBusinessObject
	implements Pcrs1Model
{

	private String companyCode;
	private String policyNumber;
	private Integer sequenceNumber;
	private Date seqEffectDate;
	private String producerGrpCode;
	private Double seqCapAmt;
	private Double firstYrPremPd;
	private Double renewPremPd;
	private Double prevFrYrPrPd;
	private Double preRenewPremPd;
	private Integer sequenceDuration;

	/**
	   Creates a new Pcrs1ModelImpl object.
	**/
	public Pcrs1ModelImpl()
	{
	}

	/**
	   Creates this object and initializes all fields
	   and sub-objects with default values.   In addition, initializes 
	   the user context.
	   @param userContext the user context.
	   @throws BusinessObjectException If there is an initialization problem.
	**/
    public void init(UserContext userContext) 
        throws BusinessObjectException
    {
        if (isInitialized())
        	return;
        	
        setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	   Creates a new Pcrs1ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Pcrs1ModelImpl(Pcrs1Model model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		sequenceNumber = model.getSequenceNumber();
		seqEffectDate = model.getSeqEffectDate();
		producerGrpCode = model.getProducerGrpCode();
		seqCapAmt = model.getSeqCapAmt();
		firstYrPremPd = model.getFirstYrPremPd();
		renewPremPd = model.getRenewPremPd();
		prevFrYrPrPd = model.getPrevFrYrPrPd();
		preRenewPremPd = model.getPreRenewPremPd();
		sequenceDuration = model.getSequenceDuration();
	}

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc(pcolumnName: COMPANY_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: companyCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the policyNumber property.
	 *	@param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value)
	{
		this.policyNumber = value;
	}

	/**
	 *  Returns the current value of the policyNumber property.
#renderdoc(pcolumnName: POLICY_NUMBER columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: policyNumber modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return this.policyNumber;
	}	
	
	/**
	 *  Sets a new value to the sequenceNumber property.
	 *	@param value New value for sequenceNumber property.
	 *  @see #getSequenceNumber
	 */
	public void setSequenceNumber(Integer value)
	{
		this.sequenceNumber = value;
	}

	/**
	 *  Returns the current value of the sequenceNumber property.
#renderdoc(pcolumnName: SEQUENCE_NUMBER columnType: INTEGER precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sequenceNumber modelColumnType: Integer modelColumnSize: 4 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the sequenceNumber property.
	 *  @see #setSequenceNumber
	 */
	public Integer getSequenceNumber()
	{
		return this.sequenceNumber;
	}	
	
	/**
	 *  Sets a new value to the seqEffectDate property.
	 *	@param value New value for seqEffectDate property.
	 *  @see #getSeqEffectDate
	 */
	public void setSeqEffectDate(Date value)
	{
		this.seqEffectDate = value;
	}

	/**
	 *  Returns the current value of the seqEffectDate property.
#renderdoc(pcolumnName: SEQ_EFFECT_DATE columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: seqEffectDate modelColumnType: Date modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the seqEffectDate property.
	 *  @see #setSeqEffectDate
	 */
	public Date getSeqEffectDate()
	{
		return this.seqEffectDate;
	}	
	
	/**
	 *  Sets a new value to the producerGrpCode property.
	 *	@param value New value for producerGrpCode property.
	 *  @see #getProducerGrpCode
	 */
	public void setProducerGrpCode(String value)
	{
		this.producerGrpCode = value;
	}

	/**
	 *  Returns the current value of the producerGrpCode property.
#renderdoc(pcolumnName: PRODUCER_GRP_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: producerGrpCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	public String getProducerGrpCode()
	{
		return this.producerGrpCode;
	}	
	
	/**
	 *  Sets a new value to the seqCapAmt property.
	 *	@param value New value for seqCapAmt property.
	 *  @see #getSeqCapAmt
	 */
	public void setSeqCapAmt(Double value)
	{
		this.seqCapAmt = value;
	}

	/**
	 *  Returns the current value of the seqCapAmt property.
#renderdoc(pcolumnName: SEQ_CAP_AMT columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: seqCapAmt modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the seqCapAmt property.
	 *  @see #setSeqCapAmt
	 */
	public Double getSeqCapAmt()
	{
		return this.seqCapAmt;
	}	
	
	/**
	 *  Sets a new value to the firstYrPremPd property.
	 *	@param value New value for firstYrPremPd property.
	 *  @see #getFirstYrPremPd
	 */
	public void setFirstYrPremPd(Double value)
	{
		this.firstYrPremPd = value;
	}

	/**
	 *  Returns the current value of the firstYrPremPd property.
#renderdoc(pcolumnName: FIRST_YR_PREM_PD columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: firstYrPremPd modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the firstYrPremPd property.
	 *  @see #setFirstYrPremPd
	 */
	public Double getFirstYrPremPd()
	{
		return this.firstYrPremPd;
	}	
	
	/**
	 *  Sets a new value to the renewPremPd property.
	 *	@param value New value for renewPremPd property.
	 *  @see #getRenewPremPd
	 */
	public void setRenewPremPd(Double value)
	{
		this.renewPremPd = value;
	}

	/**
	 *  Returns the current value of the renewPremPd property.
#renderdoc(pcolumnName: RENEW_PREM_PD columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: renewPremPd modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the renewPremPd property.
	 *  @see #setRenewPremPd
	 */
	public Double getRenewPremPd()
	{
		return this.renewPremPd;
	}	
	
	/**
	 *  Sets a new value to the prevFrYrPrPd property.
	 *	@param value New value for prevFrYrPrPd property.
	 *  @see #getPrevFrYrPrPd
	 */
	public void setPrevFrYrPrPd(Double value)
	{
		this.prevFrYrPrPd = value;
	}

	/**
	 *  Returns the current value of the prevFrYrPrPd property.
#renderdoc(pcolumnName: PREV_FR_YR_PR_PD columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: prevFrYrPrPd modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the prevFrYrPrPd property.
	 *  @see #setPrevFrYrPrPd
	 */
	public Double getPrevFrYrPrPd()
	{
		return this.prevFrYrPrPd;
	}	
	
	/**
	 *  Sets a new value to the preRenewPremPd property.
	 *	@param value New value for preRenewPremPd property.
	 *  @see #getPreRenewPremPd
	 */
	public void setPreRenewPremPd(Double value)
	{
		this.preRenewPremPd = value;
	}

	/**
	 *  Returns the current value of the preRenewPremPd property.
#renderdoc(pcolumnName: PRE_RENEW_PREM_PD columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: preRenewPremPd modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the preRenewPremPd property.
	 *  @see #setPreRenewPremPd
	 */
	public Double getPreRenewPremPd()
	{
		return this.preRenewPremPd;
	}	
	
	/**
	 *  Sets a new value to the sequenceDuration property.
	 *	@param value New value for sequenceDuration property.
	 *  @see #getSequenceDuration
	 */
	public void setSequenceDuration(Integer value)
	{
		this.sequenceDuration = value;
	}

	/**
	 *  Returns the current value of the sequenceDuration property.
#renderdoc(pcolumnName: SEQUENCE_DURATION columnType: INTEGER precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sequenceDuration modelColumnType: Integer modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the sequenceDuration property.
	 *  @see #setSequenceDuration
	 */
	public Integer getSequenceDuration()
	{
		return this.sequenceDuration;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\npolicyNumber: ");
        buf.append(policyNumber);
		buf.append("\nsequenceNumber: ");
        buf.append(sequenceNumber);
		buf.append("\nseqEffectDate: ");
        buf.append(seqEffectDate);
		buf.append("\nproducerGrpCode: ");
        buf.append(producerGrpCode);
		buf.append("\nseqCapAmt: ");
        buf.append(seqCapAmt);
		buf.append("\nfirstYrPremPd: ");
        buf.append(firstYrPremPd);
		buf.append("\nrenewPremPd: ");
        buf.append(renewPremPd);
		buf.append("\nprevFrYrPrPd: ");
        buf.append(prevFrYrPrPd);
		buf.append("\npreRenewPremPd: ");
        buf.append(preRenewPremPd);
		buf.append("\nsequenceDuration: ");
        buf.append(sequenceDuration);
        return buf.toString();
    }
}
