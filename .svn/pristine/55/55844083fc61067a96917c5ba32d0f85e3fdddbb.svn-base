package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the COMPFA table.
**/
public class CompfaModelImpl 
	extends BaseBusinessObject
	implements CompfaModel
{

	private String companyCode;
	private String agtAcctId;
	private String statusCd;
	private String acctDescrip;
	private String acctAbrevDescrip;
	private String acctTypeCode;
	private String debitCreditInd;
	private String processFreqCode;
	private Double minAcctBal;
	private Double maxAcctBal;
	private String reportableFlag;
	private String taxableFlag;
	private String debitAcctFlag;
	private Double annualIntRate;
	private String intCalcFreq;
	private Date lastChangeDte;
	private String lastChgOperator;
	private Timestamp timeStamp;

	/**
	   Creates a new CompfaModelImpl object.
	**/
	public CompfaModelImpl()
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
	   Creates a new CompfaModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public CompfaModelImpl(CompfaModel model)
	{
		companyCode = model.getCompanyCode();
		agtAcctId = model.getAgtAcctId();
		statusCd = model.getStatusCd();
		acctDescrip = model.getAcctDescrip();
		acctAbrevDescrip = model.getAcctAbrevDescrip();
		acctTypeCode = model.getAcctTypeCode();
		debitCreditInd = model.getDebitCreditInd();
		processFreqCode = model.getProcessFreqCode();
		minAcctBal = model.getMinAcctBal();
		maxAcctBal = model.getMaxAcctBal();
		reportableFlag = model.getReportableFlag();
		taxableFlag = model.getTaxableFlag();
		debitAcctFlag = model.getDebitAcctFlag();
		annualIntRate = model.getAnnualIntRate();
		intCalcFreq = model.getIntCalcFreq();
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
#renderdoc(pcolumnName: AGT_ACCT_ID columnType: CHAR precision: 6 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: agtAcctId modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agtAcctId property.
	 *  @see #setAgtAcctId
	 */
	public String getAgtAcctId()
	{
		return this.agtAcctId;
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
#renderdoc(pcolumnName: STATUS_CD columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: statusCd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the statusCd property.
	 *  @see #setStatusCd
	 */
	public String getStatusCd()
	{
		return this.statusCd;
	}	
	
	/**
	 *  Sets a new value to the acctDescrip property.
	 *	@param value New value for acctDescrip property.
	 *  @see #getAcctDescrip
	 */
	public void setAcctDescrip(String value)
	{
		this.acctDescrip = value;
	}

	/**
	 *  Returns the current value of the acctDescrip property.
#renderdoc(pcolumnName: ACCT_DESCRIP columnType: CHAR precision: 30 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: acctDescrip modelColumnType: String modelColumnSize: 30 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the acctDescrip property.
	 *  @see #setAcctDescrip
	 */
	public String getAcctDescrip()
	{
		return this.acctDescrip;
	}	
	
	/**
	 *  Sets a new value to the acctAbrevDescrip property.
	 *	@param value New value for acctAbrevDescrip property.
	 *  @see #getAcctAbrevDescrip
	 */
	public void setAcctAbrevDescrip(String value)
	{
		this.acctAbrevDescrip = value;
	}

	/**
	 *  Returns the current value of the acctAbrevDescrip property.
#renderdoc(pcolumnName: ACCT_ABREV_DESCRIP columnType: CHAR precision: 6 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: acctAbrevDescrip modelColumnType: String modelColumnSize: 6 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the acctAbrevDescrip property.
	 *  @see #setAcctAbrevDescrip
	 */
	public String getAcctAbrevDescrip()
	{
		return this.acctAbrevDescrip;
	}	
	
	/**
	 *  Sets a new value to the acctTypeCode property.
	 *	@param value New value for acctTypeCode property.
	 *  @see #getAcctTypeCode
	 */
	public void setAcctTypeCode(String value)
	{
		this.acctTypeCode = value;
	}

	/**
	 *  Returns the current value of the acctTypeCode property.
#renderdoc(pcolumnName: ACCT_TYPE_CODE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: acctTypeCode modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the acctTypeCode property.
	 *  @see #setAcctTypeCode
	 */
	public String getAcctTypeCode()
	{
		return this.acctTypeCode;
	}	
	
	/**
	 *  Sets a new value to the debitCreditInd property.
	 *	@param value New value for debitCreditInd property.
	 *  @see #getDebitCreditInd
	 */
	public void setDebitCreditInd(String value)
	{
		this.debitCreditInd = value;
	}

	/**
	 *  Returns the current value of the debitCreditInd property.
#renderdoc(pcolumnName: DEBIT_CREDIT_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: debitCreditInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the debitCreditInd property.
	 *  @see #setDebitCreditInd
	 */
	public String getDebitCreditInd()
	{
		return this.debitCreditInd;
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
#renderdoc(pcolumnName: PROCESS_FREQ_CODE columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: processFreqCode modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the processFreqCode property.
	 *  @see #setProcessFreqCode
	 */
	public String getProcessFreqCode()
	{
		return this.processFreqCode;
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
#renderdoc(pcolumnName: MIN_ACCT_BAL columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: minAcctBal modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the minAcctBal property.
	 *  @see #setMinAcctBal
	 */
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
#renderdoc(pcolumnName: MAX_ACCT_BAL columnType: DECIMAL precision: 11 scale: 2 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: maxAcctBal modelColumnType: Double modelColumnSize: 13 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the maxAcctBal property.
	 *  @see #setMaxAcctBal
	 */
	public Double getMaxAcctBal()
	{
		return this.maxAcctBal;
	}	
	
	/**
	 *  Sets a new value to the reportableFlag property.
	 *	@param value New value for reportableFlag property.
	 *  @see #getReportableFlag
	 */
	public void setReportableFlag(String value)
	{
		this.reportableFlag = value;
	}

	/**
	 *  Returns the current value of the reportableFlag property.
#renderdoc(pcolumnName: REPORTABLE_FLAG columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: reportableFlag modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the reportableFlag property.
	 *  @see #setReportableFlag
	 */
	public String getReportableFlag()
	{
		return this.reportableFlag;
	}	
	
	/**
	 *  Sets a new value to the taxableFlag property.
	 *	@param value New value for taxableFlag property.
	 *  @see #getTaxableFlag
	 */
	public void setTaxableFlag(String value)
	{
		this.taxableFlag = value;
	}

	/**
	 *  Returns the current value of the taxableFlag property.
#renderdoc(pcolumnName: TAXABLE_FLAG columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: taxableFlag modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the taxableFlag property.
	 *  @see #setTaxableFlag
	 */
	public String getTaxableFlag()
	{
		return this.taxableFlag;
	}	
	
	/**
	 *  Sets a new value to the debitAcctFlag property.
	 *	@param value New value for debitAcctFlag property.
	 *  @see #getDebitAcctFlag
	 */
	public void setDebitAcctFlag(String value)
	{
		this.debitAcctFlag = value;
	}

	/**
	 *  Returns the current value of the debitAcctFlag property.
#renderdoc(pcolumnName: DEBIT_ACCT_FLAG columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: debitAcctFlag modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the debitAcctFlag property.
	 *  @see #setDebitAcctFlag
	 */
	public String getDebitAcctFlag()
	{
		return this.debitAcctFlag;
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
#renderdoc(pcolumnName: ANNUAL_INT_RATE columnType: DECIMAL precision: 5 scale: 3 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: annualIntRate modelColumnType: Double modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the annualIntRate property.
	 *  @see #setAnnualIntRate
	 */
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
#renderdoc(pcolumnName: INT_CALC_FREQ columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: intCalcFreq modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the intCalcFreq property.
	 *  @see #setIntCalcFreq
	 */
	public String getIntCalcFreq()
	{
		return this.intCalcFreq;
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
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\nagtAcctId: ");
        buf.append(agtAcctId);
		buf.append("\nstatusCd: ");
        buf.append(statusCd);
		buf.append("\nacctDescrip: ");
        buf.append(acctDescrip);
		buf.append("\nacctAbrevDescrip: ");
        buf.append(acctAbrevDescrip);
		buf.append("\nacctTypeCode: ");
        buf.append(acctTypeCode);
		buf.append("\ndebitCreditInd: ");
        buf.append(debitCreditInd);
		buf.append("\nprocessFreqCode: ");
        buf.append(processFreqCode);
		buf.append("\nminAcctBal: ");
        buf.append(minAcctBal);
		buf.append("\nmaxAcctBal: ");
        buf.append(maxAcctBal);
		buf.append("\nreportableFlag: ");
        buf.append(reportableFlag);
		buf.append("\ntaxableFlag: ");
        buf.append(taxableFlag);
		buf.append("\ndebitAcctFlag: ");
        buf.append(debitAcctFlag);
		buf.append("\nannualIntRate: ");
        buf.append(annualIntRate);
		buf.append("\nintCalcFreq: ");
        buf.append(intCalcFreq);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
        return buf.toString();
    }
}
