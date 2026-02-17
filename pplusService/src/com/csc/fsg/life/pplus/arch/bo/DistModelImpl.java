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
   Data transfer class that represents data in the DIST table.
**/
public class DistModelImpl 
	extends PPlusBaseBusinessObject
	implements DistModel
{

	private String companyCode;
	private String agentId;
	private String distTableId;
	private Integer serialKeyNo;
	private Date terminationDte;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Date createDte;
	private Date validationDte;
	private String authorInd;
	private String authorOperator;
	private Timestamp timeStamp;
	private String templateInd;
	private String templateId;
	private String templateName;

	/**
	   Creates a new DistModelImpl object.
	**/
	public DistModelImpl()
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
	   Creates a new DistModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public DistModelImpl(DistModel model)
	{
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		distTableId = model.getDistTableId();
		serialKeyNo = model.getSerialKeyNo();
		terminationDte = model.getTerminationDte();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		createDte = model.getCreateDte();
		validationDte = model.getValidationDte();
		authorInd = model.getAuthorInd();
		authorOperator = model.getAuthorOperator();
		timeStamp = model.getTimeStamp();
		templateInd = model.getTemplateInd();
		templateId = model.getTemplateId();
		templateName = model.getTemplateName();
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
	 *  Sets a new value to the createDte property.
	 *	@param value New value for createDte property.
	 *  @see #getCreateDte
	 */
	public void setCreateDte(Date value)
	{
		this.createDte = value;
	}

	/**
	 *  Returns the current value of the createDte property.
#renderdoc(pcolumnName: CREATE_DTE columnType: DATE precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: createDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the createDte property.
	 *  @see #setCreateDte
	 */
	public Date getCreateDte()
	{
		return this.createDte;
	}	
	
	/**
	 *  Sets a new value to the validationDte property.
	 *	@param value New value for validationDte property.
	 *  @see #getValidationDte
	 */
	public void setValidationDte(Date value)
	{
		this.validationDte = value;
	}

	/**
	 *  Returns the current value of the validationDte property.
#renderdoc(pcolumnName: VALIDATION_DTE columnType: DATE precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: validationDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the validationDte property.
	 *  @see #setValidationDte
	 */
	public Date getValidationDte()
	{
		return this.validationDte;
	}	
	
	/**
	 *  Sets a new value to the authorInd property.
	 *	@param value New value for authorInd property.
	 *  @see #getAuthorInd
	 */
	public void setAuthorInd(String value)
	{
		this.authorInd = value;
	}

	/**
	 *  Returns the current value of the authorInd property.
#renderdoc(pcolumnName: AUTHOR_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: authorInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the authorInd property.
	 *  @see #setAuthorInd
	 */
	public String getAuthorInd()
	{
		return this.authorInd;
	}	
	
	/**
	 *  Sets a new value to the authorOperator property.
	 *	@param value New value for authorOperator property.
	 *  @see #getAuthorOperator
	 */
	public void setAuthorOperator(String value)
	{
		this.authorOperator = value;
	}

	/**
	 *  Returns the current value of the authorOperator property.
#renderdoc(pcolumnName: AUTHOR_OPERATOR columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: authorOperator modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the authorOperator property.
	 *  @see #setAuthorOperator
	 */
	public String getAuthorOperator()
	{
		return this.authorOperator;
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
#renderdoc(pcolumnName: TEMPLATE_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: templateId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the templateId property.
	 *  @see #setTemplateId
	 */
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
#renderdoc(pcolumnName: TEMPLATE_NAME columnType: CHAR precision: 25 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: templateName modelColumnType: String modelColumnSize: 25 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the templateName property.
	 *  @see #setTemplateName
	 */
	public String getTemplateName()
	{
		return this.templateName;
	}	
	
	public String getTableName(){ 
        return "DIST";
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
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\ncreateDte: ");
        buf.append(createDte);
		buf.append("\nvalidationDte: ");
        buf.append(validationDte);
		buf.append("\nauthorInd: ");
        buf.append(authorInd);
		buf.append("\nauthorOperator: ");
        buf.append(authorOperator);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\ntemplateInd: ");
        buf.append(templateInd);
		buf.append("\ntemplateId: ");
        buf.append(templateId);
		buf.append("\ntemplateName: ");
        buf.append(templateName);
        return buf.toString();
    }
    
    public String primaryKeysToString() { 
        StringBuffer sb = new StringBuffer();
        sb.append (Padder.pad( getCompanyCode(),3,' '));
        sb.append (Padder.pad( getAgentId(),10,' '));
        sb.append (Padder.pad( getDistTableId(),3,' '));
        sb.append (Padder.pad( getSerialKeyNo(),10,'0'));
        return sb.toString();
    } 
    
    public String requiredFieldsToString() { 
        StringBuffer sb = new StringBuffer();
        sb.append (Padder.pad( getCompanyCode(),3,' '));
        sb.append (Padder.pad( getAgentId(),10,' '));
        sb.append (Padder.pad( getDistTableId(),3,' '));
        sb.append (Padder.pad( getLastChgOperator(),8,' '));
        sb.append (Padder.pad( getAuthorInd(),1,' '));
        sb.append (Padder.pad( getAuthorOperator(),8,' '));
        return sb.toString();
    }
    
    public String recordAreaToString() { 
        StringBuffer sb = new StringBuffer();
        sb.append (Padder.pad( getCompanyCode(),3,' '));
        sb.append (Padder.pad( getAgentId(),10,' '));
        sb.append (Padder.pad( getDistTableId(),3,' '));
        sb.append (Padder.pad( getSerialKeyNo(),10,'0'));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getTerminationDte()),0,' '));
        sb.append (FormatHelper.padStringValue(getLastChgOperator(), 8));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getLastChangeDte()),0,' '));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getCreateDte()),0,' '));
        sb.append (Padder.pad( DateHelper.toFormattedISOShortString(getValidationDte()),0,' '));
        sb.append (Padder.pad( getAuthorInd(),1,' '));
        sb.append (Padder.pad( getAuthorOperator(),8,' '));
        sb.append (Padder.pad( getTimeStamp(),0,' '));
        sb.append (Padder.pad( getTemplateInd(),1,' '));
        sb.append (Padder.pad( getTemplateId(),10,' '));
        sb.append (Padder.pad( getTemplateName(),25,' '));
        return sb.toString();
    }
}
