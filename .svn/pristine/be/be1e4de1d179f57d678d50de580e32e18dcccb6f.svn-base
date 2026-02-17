package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.FormatHelper;
import com.csc.fsg.life.pplus.biz.audit.PPlusBaseBusinessObject;
import com.csc.fsg.life.pplus.biz.dao.dbutils.Padder;


/**'
   Data transfer class that represents data in the PRODFA table.
**/
public class ProdfaModelImpl 
	extends PPlusBaseBusinessObject
	implements ProdfaModel
{

	private String companyCode;
	private String producerId;
	private String agtAcctId;
	private String templateInd;
	private String templateId;
	private String templateName;
	private String statusCd;
	private Double minAcctBal;
	private Double maxAcctBal;
	private String processFreqCode;
	private Date lastProcessDate;
	private Date nextProcessDate;
	private Double annualIntRate;
	private String intCalcFreq;
	private Date lastIntCalcDate;
	private Date nextIntCalcDate;
	private Double acctBalCurr;
	private Double acctBalPend;
	private Double acctBalPrev;
	private Date lastChangeDte;
	private String lastChgOperator;
	private Timestamp timeStamp;

	/**
	   Creates a new ProdfaModelImpl object.
	**/
	public ProdfaModelImpl()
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
	   Creates a new ProdfaModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public ProdfaModelImpl(ProdfaModel model)
	{
		companyCode = model.getCompanyCode();
		producerId = model.getProducerId();
		agtAcctId = model.getAgtAcctId();
		templateInd = model.getTemplateInd();
		templateId = model.getTemplateId();
		templateName = model.getTemplateName();
		statusCd = model.getStatusCd();
		minAcctBal = model.getMinAcctBal();
		maxAcctBal = model.getMaxAcctBal();
		processFreqCode = model.getProcessFreqCode();
		lastProcessDate = model.getLastProcessDate();
		nextProcessDate = model.getNextProcessDate();
		annualIntRate = model.getAnnualIntRate();
		intCalcFreq = model.getIntCalcFreq();
		lastIntCalcDate = model.getLastIntCalcDate();
		nextIntCalcDate = model.getNextIntCalcDate();
		acctBalCurr = model.getAcctBalCurr();
		acctBalPend = model.getAcctBalPend();
		acctBalPrev = model.getAcctBalPrev();
		lastChangeDte = model.getLastChangeDte();
		lastChgOperator = model.getLastChgOperator();
		timeStamp = model.getTimeStamp();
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
	 *  Sets a new value to the producerId property.
	 *	@param value New value for producerId property.
	 *  @see #getProducerId
	 */
	public void setProducerId(String value)
	{
		this.producerId = value;
	}

	/**
	 *  Returns the current value of the producerId property.
     *
     *
	 *	@return The value of the producerId property.
	 *  @see #setProducerId
	 */
@MetaData (size=10)
	public String getProducerId()
	{
		return this.producerId;
	}	
	
	/**
	 *  Sets a new value to the agtAcctId property.
	 *	@param value New value for agtAcctId property.
	 *  @see #getAgtAcctId
	 */
	public void setAgtAcctId(String value)
	{
		this.agtAcctId = value;
	}

	/**
	 *  Returns the current value of the agtAcctId property.
     *
     *
	 *	@return The value of the agtAcctId property.
	 *  @see #setAgtAcctId
	 */
@MetaData (size=6)
	public String getAgtAcctId()
	{
		return this.agtAcctId;
	}	
	
	/**
	 *  Sets a new value to the templateInd property.
	 *	@param value New value for templateInd property.
	 *  @see #getTemplateInd
	 */
	public void setTemplateInd(String value)
	{
		this.templateInd = value;
	}

	/**
	 *  Returns the current value of the templateInd property.
     *
     *
	 *	@return The value of the templateInd property.
	 *  @see #setTemplateInd
	 */
@MetaData (size=1)
	public String getTemplateInd()
	{
		return this.templateInd;
	}	
	
	/**
	 *  Sets a new value to the templateId property.
	 *	@param value New value for templateId property.
	 *  @see #getTemplateId
	 */
	public void setTemplateId(String value)
	{
		this.templateId = value;
	}

	/**
	 *  Returns the current value of the templateId property.
     *
     *
	 *	@return The value of the templateId property.
	 *  @see #setTemplateId
	 */
@MetaData (size=10)
	public String getTemplateId()
	{
		return this.templateId;
	}	
	
	/**
	 *  Sets a new value to the templateName property.
	 *	@param value New value for templateName property.
	 *  @see #getTemplateName
	 */
	public void setTemplateName(String value)
	{
		this.templateName = value;
	}

	/**
	 *  Returns the current value of the templateName property.
     *
     *
	 *	@return The value of the templateName property.
	 *  @see #setTemplateName
	 */
@MetaData (size=25)
	public String getTemplateName()
	{
		return this.templateName;
	}	
	
	/**
	 *  Sets a new value to the statusCd property.
	 *	@param value New value for statusCd property.
	 *  @see #getStatusCd
	 */
	public void setStatusCd(String value)
	{
		this.statusCd = value;
	}

	/**
	 *  Returns the current value of the statusCd property.
     *
     *
	 *	@return The value of the statusCd property.
	 *  @see #setStatusCd
	 */
@MetaData (size=1)
	public String getStatusCd()
	{
		return this.statusCd;
	}	
	
	/**
	 *  Sets a new value to the minAcctBal property.
	 *	@param value New value for minAcctBal property.
	 *  @see #getMinAcctBal
	 */
	public void setMinAcctBal(Double value)
	{
		this.minAcctBal = value;
	}

	/**
	 *  Returns the current value of the minAcctBal property.
     *
     *
	 *	@return The value of the minAcctBal property.
	 *  @see #setMinAcctBal
	 */
@MetaData (size=13, scale=2)
	public Double getMinAcctBal()
	{
		return this.minAcctBal;
	}	
	
	/**
	 *  Sets a new value to the maxAcctBal property.
	 *	@param value New value for maxAcctBal property.
	 *  @see #getMaxAcctBal
	 */
	public void setMaxAcctBal(Double value)
	{
		this.maxAcctBal = value;
	}

	/**
	 *  Returns the current value of the maxAcctBal property.
     *
     *
	 *	@return The value of the maxAcctBal property.
	 *  @see #setMaxAcctBal
	 */
@MetaData (size=13, scale=2)
	public Double getMaxAcctBal()
	{
		return this.maxAcctBal;
	}	
	
	/**
	 *  Sets a new value to the processFreqCode property.
	 *	@param value New value for processFreqCode property.
	 *  @see #getProcessFreqCode
	 */
	public void setProcessFreqCode(String value)
	{
		this.processFreqCode = value;
	}

	/**
	 *  Returns the current value of the processFreqCode property.
     *
     *
	 *	@return The value of the processFreqCode property.
	 *  @see #setProcessFreqCode
	 */
@MetaData (size=1)
	public String getProcessFreqCode()
	{
		return this.processFreqCode;
	}	
	
	/**
	 *  Sets a new value to the lastProcessDate property.
	 *	@param value New value for lastProcessDate property.
	 *  @see #getLastProcessDate
	 */
	public void setLastProcessDate(Date value)
	{
		this.lastProcessDate = value;
	}

	/**
	 *  Returns the current value of the lastProcessDate property.
	 *	@return The value of the lastProcessDate property.
	 *  @see #setLastProcessDate
	 */
	public Date getLastProcessDate()
	{
		return this.lastProcessDate;
	}	
	
	/**
	 *  Sets a new value to the nextProcessDate property.
	 *	@param value New value for nextProcessDate property.
	 *  @see #getNextProcessDate
	 */
	public void setNextProcessDate(Date value)
	{
		this.nextProcessDate = value;
	}

	/**
	 *  Returns the current value of the nextProcessDate property.
	 *	@return The value of the nextProcessDate property.
	 *  @see #setNextProcessDate
	 */
	public Date getNextProcessDate()
	{
		return this.nextProcessDate;
	}	
	
	/**
	 *  Sets a new value to the annualIntRate property.
	 *	@param value New value for annualIntRate property.
	 *  @see #getAnnualIntRate
	 */
	public void setAnnualIntRate(Double value)
	{
		this.annualIntRate = value;
	}

	/**
	 *  Returns the current value of the annualIntRate property.
     *
     *
	 *	@return The value of the annualIntRate property.
	 *  @see #setAnnualIntRate
	 */
@MetaData (size=7, scale=3)
	public Double getAnnualIntRate()
	{
		return this.annualIntRate;
	}	
	
	/**
	 *  Sets a new value to the intCalcFreq property.
	 *	@param value New value for intCalcFreq property.
	 *  @see #getIntCalcFreq
	 */
	public void setIntCalcFreq(String value)
	{
		this.intCalcFreq = value;
	}

	/**
	 *  Returns the current value of the intCalcFreq property.
     *
     *
	 *	@return The value of the intCalcFreq property.
	 *  @see #setIntCalcFreq
	 */
@MetaData (size=2)
	public String getIntCalcFreq()
	{
		return this.intCalcFreq;
	}	
	
	/**
	 *  Sets a new value to the lastIntCalcDate property.
	 *	@param value New value for lastIntCalcDate property.
	 *  @see #getLastIntCalcDate
	 */
	public void setLastIntCalcDate(Date value)
	{
		this.lastIntCalcDate = value;
	}

	/**
	 *  Returns the current value of the lastIntCalcDate property.
	 *	@return The value of the lastIntCalcDate property.
	 *  @see #setLastIntCalcDate
	 */
	public Date getLastIntCalcDate()
	{
		return this.lastIntCalcDate;
	}	
	
	/**
	 *  Sets a new value to the nextIntCalcDate property.
	 *	@param value New value for nextIntCalcDate property.
	 *  @see #getNextIntCalcDate
	 */
	public void setNextIntCalcDate(Date value)
	{
		this.nextIntCalcDate = value;
	}

	/**
	 *  Returns the current value of the nextIntCalcDate property.
	 *	@return The value of the nextIntCalcDate property.
	 *  @see #setNextIntCalcDate
	 */
	public Date getNextIntCalcDate()
	{
		return this.nextIntCalcDate;
	}	
	
	/**
	 *  Sets a new value to the acctBalCurr property.
	 *	@param value New value for acctBalCurr property.
	 *  @see #getAcctBalCurr
	 */
	public void setAcctBalCurr(Double value)
	{
		this.acctBalCurr = value;
	}

	/**
	 *  Returns the current value of the acctBalCurr property.
     *
     *
	 *	@return The value of the acctBalCurr property.
	 *  @see #setAcctBalCurr
	 */
@MetaData (size=13, scale=2)
	public Double getAcctBalCurr()
	{
		return this.acctBalCurr;
	}	
	
	/**
	 *  Sets a new value to the acctBalPend property.
	 *	@param value New value for acctBalPend property.
	 *  @see #getAcctBalPend
	 */
	public void setAcctBalPend(Double value)
	{
		this.acctBalPend = value;
	}

	/**
	 *  Returns the current value of the acctBalPend property.
     *
     *
	 *	@return The value of the acctBalPend property.
	 *  @see #setAcctBalPend
	 */
@MetaData (size=13, scale=2)
	public Double getAcctBalPend()
	{
		return this.acctBalPend;
	}	
	
	/**
	 *  Sets a new value to the acctBalPrev property.
	 *	@param value New value for acctBalPrev property.
	 *  @see #getAcctBalPrev
	 */
	public void setAcctBalPrev(Double value)
	{
		this.acctBalPrev = value;
	}

	/**
	 *  Returns the current value of the acctBalPrev property.
     *
     *
	 *	@return The value of the acctBalPrev property.
	 *  @see #setAcctBalPrev
	 */
@MetaData (size=13, scale=2)
	public Double getAcctBalPrev()
	{
		return this.acctBalPrev;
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
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nproducerId: ");
        buf.append(producerId);
		buf.append("\nagtAcctId: ");
        buf.append(agtAcctId);
		buf.append("\ntemplateInd: ");
        buf.append(templateInd);
		buf.append("\ntemplateId: ");
        buf.append(templateId);
		buf.append("\ntemplateName: ");
        buf.append(templateName);
		buf.append("\nstatusCd: ");
        buf.append(statusCd);
		buf.append("\nminAcctBal: ");
        buf.append(minAcctBal);
		buf.append("\nmaxAcctBal: ");
        buf.append(maxAcctBal);
		buf.append("\nprocessFreqCode: ");
        buf.append(processFreqCode);
		buf.append("\nlastProcessDate: ");
        buf.append(lastProcessDate);
		buf.append("\nnextProcessDate: ");
        buf.append(nextProcessDate);
		buf.append("\nannualIntRate: ");
        buf.append(annualIntRate);
		buf.append("\nintCalcFreq: ");
        buf.append(intCalcFreq);
		buf.append("\nlastIntCalcDate: ");
        buf.append(lastIntCalcDate);
		buf.append("\nnextIntCalcDate: ");
        buf.append(nextIntCalcDate);
		buf.append("\nacctBalCurr: ");
        buf.append(acctBalCurr);
		buf.append("\nacctBalPend: ");
        buf.append(acctBalPend);
		buf.append("\nacctBalPrev: ");
        buf.append(acctBalPrev);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
    
    public String getTableName(){ 
        return "PRODFA";
    }
    
    public String primaryKeysToString() { 
        StringBuffer sb = new StringBuffer();
        sb.append (Padder.pad( getCompanyCode(),3,' '));
        sb.append (Padder.pad( getProducerId(),10,' '));
        sb.append (Padder.pad( getAgtAcctId(),6,' '));
        return sb.toString();
    }
    
    public String requiredFieldsToString() { 
        StringBuffer sb = new StringBuffer();
        sb.append (Padder.pad( getCompanyCode(),3,' '));
        sb.append (Padder.pad( getProducerId(),10,' '));
        sb.append (Padder.pad( getAgtAcctId(),6,' '));
        sb.append (Padder.pad( getTemplateInd(),1,' '));
        sb.append (Padder.pad( getTemplateId(),10,' '));
        sb.append (Padder.pad( getTemplateName(),25,' '));
        sb.append (Padder.pad( getStatusCd(),1,' '));
        sb.append (Padder.pad( getProcessFreqCode(),1,' '));
        sb.append (Padder.pad( getIntCalcFreq(),2,' '));
        sb.append (Padder.pad( getLastChgOperator(),8,' '));
        return sb.toString();
    }
    
    public String recordAreaToString() { 
        StringBuffer sb = new StringBuffer();
        sb.append (Padder.pad( getCompanyCode(),3,' '));
        sb.append (Padder.pad( getProducerId(),10,' '));
        sb.append (Padder.pad( getAgtAcctId(),6,' '));
        sb.append (Padder.pad( getTemplateInd(),1,' '));
        sb.append (Padder.pad( getTemplateId(),10,' '));
        sb.append (Padder.pad( getTemplateName(),25,' '));
        sb.append (Padder.pad( getStatusCd(),1,' '));
        int i = getMinAcctBal().toString().length()- getMinAcctBal().toString().indexOf(".");
        if(getMinAcctBal().compareTo(new Double(0.0))>0)
        {
        	if(i==2)
        		sb.append ("+"+Padder.pad( getMinAcctBal()+"0",12,'0'));
        	else
        		sb.append ("+"+Padder.pad( getMinAcctBal(),12,'0'));
        }
        else
        {
        	if(i==2)
        		sb.append ("-"+Padder.pad( getMinAcctBal()+"0",12,'0'));
        	else
        		sb.append ("-"+Padder.pad( getMinAcctBal(),12,'0'));
        }
        i = getMaxAcctBal().toString().length()- getMaxAcctBal().toString().indexOf(".");
        if(getMaxAcctBal() >= 0.0)
        {
        	if(i==2)
        		sb.append ("+"+Padder.pad( getMaxAcctBal()+"0",12,'0'));
        	else
        		sb.append ("+"+Padder.pad( getMaxAcctBal(),12,'0'));
        }
        	
        else
        {
        	if(i==2)
        		sb.append ("-"+Padder.pad( getMaxAcctBal()+"0",12,'0'));
        	else
        		sb.append ("-"+Padder.pad( getMaxAcctBal(),12,'0'));
        }
        
        sb.append (Padder.pad( getProcessFreqCode(),1,' '));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getLastProcessDate()),0,' '));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getNextProcessDate()),0,' '));
        i = getAnnualIntRate().toString().length()- getAnnualIntRate().toString().indexOf(".");
        if(getAnnualIntRate() >= 0.0)
        {
        	if(i==2)
        		sb.append ("+"+Padder.pad( getAnnualIntRate()+"00",6,'0'));
        	else if(i==3)
        		sb.append ("+"+Padder.pad( getAnnualIntRate()+"0",6,'0'));
        	else
        		sb.append ("+"+Padder.pad( getAnnualIntRate(),6,'0'));
        }
        else
        {
        	if(i==2)
        		sb.append ("-"+Padder.pad( getAnnualIntRate()+"00",6,'0'));
        	else if(i==3)
        		sb.append ("-"+Padder.pad( getAnnualIntRate()+"0",6,'0'));
        	else
        		sb.append ("-"+Padder.pad( getAnnualIntRate(),6,'0'));
        }
        sb.append (Padder.pad( getIntCalcFreq(),2,' '));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getLastIntCalcDate()),0,' '));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getNextIntCalcDate()),0,' '));
        i = getAcctBalCurr().toString().length()- getAcctBalCurr().toString().indexOf(".");
        if(getAcctBalCurr() >= 0.0)
        {
        	if(i==2)
        		sb.append ("+"+Padder.pad( getAcctBalCurr()+"0",12,'0'));
        	else
        		sb.append ("+"+Padder.pad( getAcctBalCurr(),12,'0'));
        }
        else
        {
        	if(i==2)
        		sb.append ("-"+Padder.pad( getAcctBalCurr()+"0",12,'0'));
        	else
        		sb.append ("-"+Padder.pad( getAcctBalCurr(),12,'0'));
        }	
        i = getAcctBalPend().toString().length()- getAcctBalPend().toString().indexOf(".");
        if(getAcctBalPend() >= 0.0)
        {
        	if(i==2)
        		sb.append ("+"+Padder.pad( getAcctBalPend()+"0",12,'0'));
        	else
        		sb.append ("+"+Padder.pad( getAcctBalPend(),12,'0'));
        }
        else
        {
        	if(i==2)
        		sb.append ("-"+Padder.pad( getAcctBalPend()+"0",12,'0'));
        	else
        		sb.append ("-"+Padder.pad( getAcctBalPend(),12,'0'));
        }	
        i = getAcctBalPrev().toString().length()- getAcctBalPrev().toString().indexOf(".");	
        if(getAcctBalPrev() >= 0.0)
        {
        	if(i==2)
        		sb.append ("+"+Padder.pad( getAcctBalPrev()+"0",12,'0'));
        	else
        		sb.append ("+"+Padder.pad( getAcctBalPrev(),12,'0'));
        }
        else
        {
        	if(i==2)
        		sb.append ("-"+Padder.pad( getAcctBalPrev()+"0",12,'0'));
        	else
        		sb.append ("-"+Padder.pad( getAcctBalPrev(),12,'0'));
        }
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getLastChangeDte()),0,' '));
        sb.append (FormatHelper.padStringValue(getLastChgOperator(), 8));//Padder.pad( getLastChgOperator(),8,' '));
        sb.append (Padder.pad( getTimeStamp(),0,' '));
        return sb.toString();
    }
}
