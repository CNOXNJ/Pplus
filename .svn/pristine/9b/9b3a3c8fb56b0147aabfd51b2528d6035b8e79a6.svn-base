package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the CGRP table.
**/
public class CgrpModelImpl 
	extends BaseBusinessObject
	implements CgrpModel
{

	private String companyCode;
	private String compElement;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String compElementDesc;
	private String compEleShrtDesc;
	private String detailGroupInd;
	private String distributableInd;
	private String careerPensionInd;
	private String taxableInd;
	private String reportableInd;
	private String debitEntryInd;
	private Timestamp timeStamp;
	private String nonDistAcctId;

	/**
	   Creates a new CgrpModelImpl object.
	**/
	public CgrpModelImpl()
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
	   Creates a new CgrpModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public CgrpModelImpl(CgrpModel model)
	{
		companyCode = model.getCompanyCode();
		compElement = model.getCompElement();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		compElementDesc = model.getCompElementDesc();
		compEleShrtDesc = model.getCompEleShrtDesc();
		detailGroupInd = model.getDetailGroupInd();
		distributableInd = model.getDistributableInd();
		careerPensionInd = model.getCareerPensionInd();
		taxableInd = model.getTaxableInd();
		reportableInd = model.getReportableInd();
		debitEntryInd = model.getDebitEntryInd();
		timeStamp = model.getTimeStamp();
		nonDistAcctId = model.getNonDistAcctId();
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
     *
     *
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
@MetaData (size=3)
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the compElement property.
	 *	@param value New value for compElement property.
	 *  @see #getCompElement
	 */
	public void setCompElement(String value)
	{
		this.compElement = value;
	}

	/**
	 *  Returns the current value of the compElement property.
     *
     *
	 *	@return The value of the compElement property.
	 *  @see #setCompElement
	 */
@MetaData (size=6)
	public String getCompElement()
	{
		return this.compElement;
	}	
	
	/**
	 *  Sets a new value to the lastChgOperator property.
	 *	@param value New value for lastChgOperator property.
	 *  @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value)
	{
		this.lastChgOperator = value;
	}

	/**
	 *  Returns the current value of the lastChgOperator property.
     *
     *
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
@MetaData (size=8)
	public String getLastChgOperator()
	{
		return this.lastChgOperator;
	}	
	
	/**
	 *  Sets a new value to the lastChangeDte property.
	 *	@param value New value for lastChangeDte property.
	 *  @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value)
	{
		this.lastChangeDte = value;
	}

	/**
	 *  Returns the current value of the lastChangeDte property.
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
	}	
	
	/**
	 *  Sets a new value to the compElementDesc property.
	 *	@param value New value for compElementDesc property.
	 *  @see #getCompElementDesc
	 */
	public void setCompElementDesc(String value)
	{
		this.compElementDesc = value;
	}

	/**
	 *  Returns the current value of the compElementDesc property.
     *
     *
	 *	@return The value of the compElementDesc property.
	 *  @see #setCompElementDesc
	 */
@MetaData (size=30)
	public String getCompElementDesc()
	{
		return this.compElementDesc;
	}	
	
	/**
	 *  Sets a new value to the compEleShrtDesc property.
	 *	@param value New value for compEleShrtDesc property.
	 *  @see #getCompEleShrtDesc
	 */
	public void setCompEleShrtDesc(String value)
	{
		this.compEleShrtDesc = value;
	}

	/**
	 *  Returns the current value of the compEleShrtDesc property.
     *
     *
	 *	@return The value of the compEleShrtDesc property.
	 *  @see #setCompEleShrtDesc
	 */
@MetaData (size=6)
	public String getCompEleShrtDesc()
	{
		return this.compEleShrtDesc;
	}	
	
	/**
	 *  Sets a new value to the detailGroupInd property.
	 *	@param value New value for detailGroupInd property.
	 *  @see #getDetailGroupInd
	 */
	public void setDetailGroupInd(String value)
	{
		this.detailGroupInd = value;
	}

	/**
	 *  Returns the current value of the detailGroupInd property.
     *
     *
	 *	@return The value of the detailGroupInd property.
	 *  @see #setDetailGroupInd
	 */
@MetaData (size=1)
	public String getDetailGroupInd()
	{
		return this.detailGroupInd;
	}	
	
	/**
	 *  Sets a new value to the distributableInd property.
	 *	@param value New value for distributableInd property.
	 *  @see #getDistributableInd
	 */
	public void setDistributableInd(String value)
	{
		this.distributableInd = value;
	}

	/**
	 *  Returns the current value of the distributableInd property.
     *
     *
	 *	@return The value of the distributableInd property.
	 *  @see #setDistributableInd
	 */
@MetaData (size=1)
	public String getDistributableInd()
	{
		return this.distributableInd;
	}	
	
	/**
	 *  Sets a new value to the careerPensionInd property.
	 *	@param value New value for careerPensionInd property.
	 *  @see #getCareerPensionInd
	 */
	public void setCareerPensionInd(String value)
	{
		this.careerPensionInd = value;
	}

	/**
	 *  Returns the current value of the careerPensionInd property.
     *
     *
	 *	@return The value of the careerPensionInd property.
	 *  @see #setCareerPensionInd
	 */
@MetaData (size=1)
	public String getCareerPensionInd()
	{
		return this.careerPensionInd;
	}	
	
	/**
	 *  Sets a new value to the taxableInd property.
	 *	@param value New value for taxableInd property.
	 *  @see #getTaxableInd
	 */
	public void setTaxableInd(String value)
	{
		this.taxableInd = value;
	}

	/**
	 *  Returns the current value of the taxableInd property.
     *
     *
	 *	@return The value of the taxableInd property.
	 *  @see #setTaxableInd
	 */
@MetaData (size=1)
	public String getTaxableInd()
	{
		return this.taxableInd;
	}	
	
	/**
	 *  Sets a new value to the reportableInd property.
	 *	@param value New value for reportableInd property.
	 *  @see #getReportableInd
	 */
	public void setReportableInd(String value)
	{
		this.reportableInd = value;
	}

	/**
	 *  Returns the current value of the reportableInd property.
     *
     *
	 *	@return The value of the reportableInd property.
	 *  @see #setReportableInd
	 */
@MetaData (size=1)
	public String getReportableInd()
	{
		return this.reportableInd;
	}	
	
	/**
	 *  Sets a new value to the debitEntryInd property.
	 *	@param value New value for debitEntryInd property.
	 *  @see #getDebitEntryInd
	 */
	public void setDebitEntryInd(String value)
	{
		this.debitEntryInd = value;
	}

	/**
	 *  Returns the current value of the debitEntryInd property.
     *
     *
	 *	@return The value of the debitEntryInd property.
	 *  @see #setDebitEntryInd
	 */
@MetaData (size=1)
	public String getDebitEntryInd()
	{
		return this.debitEntryInd;
	}	
	
	/**
	 *  Sets a new value to the timeStamp property.
	 *	@param value New value for timeStamp property.
	 *  @see #getTimeStamp
	 */
	public void setTimeStamp(Timestamp value)
	{
		this.timeStamp = value;
	}

	/**
	 *  Returns the current value of the timeStamp property.
     *
     *
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
@MetaData (size=26)
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	
	/**
	 *  Sets a new value to the nonDistAcctId property.
	 *	@param value New value for nonDistAcctId property.
	 *  @see #getNonDistAcctId
	 */
	public void setNonDistAcctId(String value)
	{
		this.nonDistAcctId = value;
	}

	/**
	 *  Returns the current value of the nonDistAcctId property.
     *
     *
	 *	@return The value of the nonDistAcctId property.
	 *  @see #setNonDistAcctId
	 */
@MetaData (size=6)
	public String getNonDistAcctId()
	{
		return this.nonDistAcctId;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\ncompElement: ");
        buf.append(compElement);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\ncompElementDesc: ");
        buf.append(compElementDesc);
		buf.append("\ncompEleShrtDesc: ");
        buf.append(compEleShrtDesc);
		buf.append("\ndetailGroupInd: ");
        buf.append(detailGroupInd);
		buf.append("\ndistributableInd: ");
        buf.append(distributableInd);
		buf.append("\ncareerPensionInd: ");
        buf.append(careerPensionInd);
		buf.append("\ntaxableInd: ");
        buf.append(taxableInd);
		buf.append("\nreportableInd: ");
        buf.append(reportableInd);
		buf.append("\ndebitEntryInd: ");
        buf.append(debitEntryInd);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\nnonDistAcctId: ");
        buf.append(nonDistAcctId);
        return buf.toString();
    }
}
