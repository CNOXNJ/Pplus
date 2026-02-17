package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.convert.FormatHelper;
import com.csc.fsg.life.pplus.biz.audit.PPlusBaseBusinessObject;
import com.csc.fsg.life.pplus.biz.dao.dbutils.Padder;


/**'
   Data transfer class that represents data in the DISTS1 table.
**/
public class Dists1ModelImpl 
	extends PPlusBaseBusinessObject
	implements Dists1Model
{

	private String companyCode;
	private String agentId;
	private String distTableId;
	private Integer serialKeyNo;
	private Integer serialKeyNoChld;
	private Date terminationDte;
	private String compElemntOrGrp;
	private String productOrGroup;
	private Date compStartDte;
	private Date compEndDte;
	private Integer percentSplit;
	private String credtPyeeAgtId;
	private String credtAgtAcctId;
	private String debitPyeeAgtId;
	private String debitAgtAcctId;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Timestamp timeStamp;
	private String templateInd;

	/**
	   Creates a new Dists1ModelImpl object.
	**/
	public Dists1ModelImpl()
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
	   Creates a new Dists1ModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Dists1ModelImpl(Dists1Model model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		distTableId = model.getDistTableId();
		serialKeyNo = model.getSerialKeyNo();
		serialKeyNoChld = model.getSerialKeyNoChld();
		terminationDte = model.getTerminationDte();
		compElemntOrGrp = model.getCompElemntOrGrp();
		productOrGroup = model.getProductOrGroup();
		compStartDte = model.getCompStartDte();
		compEndDte = model.getCompEndDte();
		percentSplit = model.getPercentSplit();
		credtPyeeAgtId = model.getCredtPyeeAgtId();
		credtAgtAcctId = model.getCredtAgtAcctId();
		debitPyeeAgtId = model.getDebitPyeeAgtId();
		debitAgtAcctId = model.getDebitAgtAcctId();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		timeStamp = model.getTimeStamp();
		templateInd = model.getTemplateInd();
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
#renderdoc(pcolumnName: COMPANY_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: companyCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the agentId property.
	 *	@param value New value for agentId property.
	 *  @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 *  Returns the current value of the agentId property.
#renderdoc(pcolumnName: AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: agentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the distTableId property.
	 *	@param value New value for distTableId property.
	 *  @see #getDistTableId
	 */
	public void setDistTableId(String value)
	{
		this.distTableId = value;
	}

	/**
	 *  Returns the current value of the distTableId property.
#renderdoc(pcolumnName: DIST_TABLE_ID columnType: CHAR precision: 3 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: distTableId modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the distTableId property.
	 *  @see #setDistTableId
	 */
	public String getDistTableId()
	{
		return this.distTableId;
	}	
	
	/**
	 *  Sets a new value to the serialKeyNo property.
	 *	@param value New value for serialKeyNo property.
	 *  @see #getSerialKeyNo
	 */
	public void setSerialKeyNo(Integer value)
	{
		this.serialKeyNo = value;
	}

	/**
	 *  Returns the current value of the serialKeyNo property.
#renderdoc(pcolumnName: SERIAL_KEY_NO columnType: INTEGER precision: 10 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: serialKeyNo modelColumnType: Integer modelColumnSize: 11 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the serialKeyNo property.
	 *  @see #setSerialKeyNo
	 */
	public Integer getSerialKeyNo()
	{
		return this.serialKeyNo;
	}	
	
	/**
	 *  Sets a new value to the serialKeyNoChld property.
	 *	@param value New value for serialKeyNoChld property.
	 *  @see #getSerialKeyNoChld
	 */
	public void setSerialKeyNoChld(Integer value)
	{
		this.serialKeyNoChld = value;
	}

	/**
	 *  Returns the current value of the serialKeyNoChld property.
#renderdoc(pcolumnName: SERIAL_KEY_NO_CHLD columnType: INTEGER precision: 10 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: serialKeyNoChld modelColumnType: Integer modelColumnSize: 11 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the serialKeyNoChld property.
	 *  @see #setSerialKeyNoChld
	 */
	public Integer getSerialKeyNoChld()
	{
		return this.serialKeyNoChld;
	}	
	
	/**
	 *  Sets a new value to the terminationDte property.
	 *	@param value New value for terminationDte property.
	 *  @see #getTerminationDte
	 */
	public void setTerminationDte(Date value)
	{
		this.terminationDte = value;
	}

	/**
	 *  Returns the current value of the terminationDte property.
#renderdoc(pcolumnName: TERMINATION_DTE columnType: DATE precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: terminationDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return this.terminationDte;
	}	
	
	/**
	 *  Sets a new value to the compElemntOrGrp property.
	 *	@param value New value for compElemntOrGrp property.
	 *  @see #getCompElemntOrGrp
	 */
	public void setCompElemntOrGrp(String value)
	{
		this.compElemntOrGrp = value;
	}

	/**
	 *  Returns the current value of the compElemntOrGrp property.
#renderdoc(pcolumnName: COMP_ELEMNT_OR_GRP columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: compElemntOrGrp modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the compElemntOrGrp property.
	 *  @see #setCompElemntOrGrp
	 */
	public String getCompElemntOrGrp()
	{
		return this.compElemntOrGrp;
	}	
	
	/**
	 *  Sets a new value to the productOrGroup property.
	 *	@param value New value for productOrGroup property.
	 *  @see #getProductOrGroup
	 */
	public void setProductOrGroup(String value)
	{
		this.productOrGroup = value;
	}

	/**
	 *  Returns the current value of the productOrGroup property.
#renderdoc(pcolumnName: PRODUCT_OR_GROUP columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: productOrGroup modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the productOrGroup property.
	 *  @see #setProductOrGroup
	 */
	public String getProductOrGroup()
	{
		return this.productOrGroup;
	}	
	
	/**
	 *  Sets a new value to the compStartDte property.
	 *	@param value New value for compStartDte property.
	 *  @see #getCompStartDte
	 */
	public void setCompStartDte(Date value)
	{
		this.compStartDte = value;
	}

	/**
	 *  Returns the current value of the compStartDte property.
#renderdoc(pcolumnName: COMP_START_DTE columnType: DATE precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: compStartDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the compStartDte property.
	 *  @see #setCompStartDte
	 */
	public Date getCompStartDte()
	{
		return this.compStartDte;
	}	
	
	/**
	 *  Sets a new value to the compEndDte property.
	 *	@param value New value for compEndDte property.
	 *  @see #getCompEndDte
	 */
	public void setCompEndDte(Date value)
	{
		this.compEndDte = value;
	}

	/**
	 *  Returns the current value of the compEndDte property.
#renderdoc(pcolumnName: COMP_END_DTE columnType: DATE precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: compEndDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the compEndDte property.
	 *  @see #setCompEndDte
	 */
	public Date getCompEndDte()
	{
		return this.compEndDte;
	}	
	
	/**
	 *  Sets a new value to the percentSplit property.
	 *	@param value New value for percentSplit property.
	 *  @see #getPercentSplit
	 */
	public void setPercentSplit(Integer value)
	{
		this.percentSplit = value;
	}

	/**
	 *  Returns the current value of the percentSplit property.
#renderdoc(pcolumnName: PERCENT_SPLIT columnType: INTEGER precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: percentSplit modelColumnType: Integer modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the percentSplit property.
	 *  @see #setPercentSplit
	 */
	public Integer getPercentSplit()
	{
		return this.percentSplit;
	}	
	
	/**
	 *  Sets a new value to the credtPyeeAgtId property.
	 *	@param value New value for credtPyeeAgtId property.
	 *  @see #getCredtPyeeAgtId
	 */
	public void setCredtPyeeAgtId(String value)
	{
		this.credtPyeeAgtId = value;
	}

	/**
	 *  Returns the current value of the credtPyeeAgtId property.
#renderdoc(pcolumnName: CREDT_PYEE_AGT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: credtPyeeAgtId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the credtPyeeAgtId property.
	 *  @see #setCredtPyeeAgtId
	 */
	public String getCredtPyeeAgtId()
	{
		return this.credtPyeeAgtId;
	}	
	
	/**
	 *  Sets a new value to the credtAgtAcctId property.
	 *	@param value New value for credtAgtAcctId property.
	 *  @see #getCredtAgtAcctId
	 */
	public void setCredtAgtAcctId(String value)
	{
		this.credtAgtAcctId = value;
	}

	/**
	 *  Returns the current value of the credtAgtAcctId property.
#renderdoc(pcolumnName: CREDT_AGT_ACCT_ID columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: credtAgtAcctId modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the credtAgtAcctId property.
	 *  @see #setCredtAgtAcctId
	 */
	public String getCredtAgtAcctId()
	{
		return this.credtAgtAcctId;
	}	
	
	/**
	 *  Sets a new value to the debitPyeeAgtId property.
	 *	@param value New value for debitPyeeAgtId property.
	 *  @see #getDebitPyeeAgtId
	 */
	public void setDebitPyeeAgtId(String value)
	{
		this.debitPyeeAgtId = value;
	}

	/**
	 *  Returns the current value of the debitPyeeAgtId property.
#renderdoc(pcolumnName: DEBIT_PYEE_AGT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: debitPyeeAgtId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the debitPyeeAgtId property.
	 *  @see #setDebitPyeeAgtId
	 */
	public String getDebitPyeeAgtId()
	{
		return this.debitPyeeAgtId;
	}	
	
	/**
	 *  Sets a new value to the debitAgtAcctId property.
	 *	@param value New value for debitAgtAcctId property.
	 *  @see #getDebitAgtAcctId
	 */
	public void setDebitAgtAcctId(String value)
	{
		this.debitAgtAcctId = value;
	}

	/**
	 *  Returns the current value of the debitAgtAcctId property.
#renderdoc(pcolumnName: DEBIT_AGT_ACCT_ID columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: debitAgtAcctId modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the debitAgtAcctId property.
	 *  @see #setDebitAgtAcctId
	 */
	public String getDebitAgtAcctId()
	{
		return this.debitAgtAcctId;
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
#renderdoc(pcolumnName: LAST_CHG_OPERATOR columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lastChgOperator modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lastChgOperator property.
	 *  @see #setLastChgOperator
	 */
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
#renderdoc(pcolumnName: LAST_CHANGE_DTE columnType: DATE precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lastChangeDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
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
#renderdoc(pcolumnName: TIME_STAMP columnType: TIMESTAMP precision: 26 scale: 6 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: timeStamp modelColumnType: Timestamp modelColumnSize: 26 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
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
#renderdoc(pcolumnName: TEMPLATE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: templateInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the templateInd property.
	 *  @see #setTemplateInd
	 */
	public String getTemplateInd()
	{
		return this.templateInd;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\ndistTableId: ");
        buf.append(distTableId);
		buf.append("\nserialKeyNo: ");
        buf.append(serialKeyNo);
		buf.append("\nserialKeyNoChld: ");
        buf.append(serialKeyNoChld);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\ncompElemntOrGrp: ");
        buf.append(compElemntOrGrp);
		buf.append("\nproductOrGroup: ");
        buf.append(productOrGroup);
		buf.append("\ncompStartDte: ");
        buf.append(compStartDte);
		buf.append("\ncompEndDte: ");
        buf.append(compEndDte);
		buf.append("\npercentSplit: ");
        buf.append(percentSplit);
		buf.append("\ncredtPyeeAgtId: ");
        buf.append(credtPyeeAgtId);
		buf.append("\ncredtAgtAcctId: ");
        buf.append(credtAgtAcctId);
		buf.append("\ndebitPyeeAgtId: ");
        buf.append(debitPyeeAgtId);
		buf.append("\ndebitAgtAcctId: ");
        buf.append(debitAgtAcctId);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\ntemplateInd: ");
        buf.append(templateInd);
        return buf.toString();
    }
    
    public String getTableName(){ 
        return "DISTS1";
    } 
    
    public String primaryKeysToString() { 
        StringBuffer sb = new StringBuffer();
        sb.append (Padder.pad( getCompanyCode(),3,' '));
        sb.append (Padder.pad( getAgentId(),10,' '));
        sb.append (Padder.pad( getDistTableId(),3,' '));
        sb.append (Padder.pad( getSerialKeyNo(),10,'0'));
        sb.append (Padder.pad( getSerialKeyNoChld(),10,'0'));
        return sb.toString();
    } 
    
    public String requiredFieldsToString() { 
        StringBuffer sb = new StringBuffer();
        sb.append (Padder.pad( getCompanyCode(),3,' '));
        sb.append (Padder.pad( getAgentId(),10,' '));
        sb.append (Padder.pad( getDistTableId(),3,' '));
        sb.append (Padder.pad( getCompElemntOrGrp(),6,' '));
        sb.append (Padder.pad( getProductOrGroup(),8,' '));
        sb.append (Padder.pad( getCredtPyeeAgtId(),10,' '));
        sb.append (Padder.pad( getCredtAgtAcctId(),6,' '));
        sb.append (Padder.pad( getDebitPyeeAgtId(),10,' '));
        sb.append (Padder.pad( getDebitAgtAcctId(),6,' '));
        sb.append (Padder.pad( getLastChgOperator(),8,' '));
        return sb.toString();
    } 
    
    public String recordAreaToString() { 
        StringBuffer sb = new StringBuffer();
        sb.append (Padder.pad( getCompanyCode(),3,' '));
        sb.append (Padder.pad( getAgentId(),10,' '));
        sb.append (Padder.pad( getDistTableId(),3,' '));
        sb.append (Padder.pad( getSerialKeyNo(),10,'0'));
        sb.append (Padder.pad( getSerialKeyNoChld(),10,'0'));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getTerminationDte()),0,' '));
        sb.append (Padder.pad( getCompElemntOrGrp(),6,' '));
        sb.append (Padder.pad( getProductOrGroup(),8,' '));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getCompStartDte()),0,' '));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getCompEndDte()),0,' '));
        sb.append (Padder.pad( getPercentSplit(),3,'0'));
        sb.append (Padder.pad( getCredtPyeeAgtId(),10,' '));
        sb.append (Padder.pad( getCredtAgtAcctId(),6,' '));
        sb.append (Padder.pad( getDebitPyeeAgtId(),10,' '));
        sb.append (Padder.pad( getDebitAgtAcctId(),6,' '));
        sb.append (FormatHelper.padStringValue(getLastChgOperator(), 8));//(Padder.pad( getLastChgOperator(),8,' '));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getLastChangeDte()),0,' '));
        sb.append (Padder.pad( getTimeStamp(),0,' '));
        sb.append (Padder.pad( getTemplateInd(),1,' '));
        return sb.toString();
    } 
}
