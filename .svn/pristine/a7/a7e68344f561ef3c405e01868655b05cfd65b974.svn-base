package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.sql.Timestamp;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the MPR table.
**/
public class MprModelImpl 
	extends BaseBusinessObject
	implements MprModel
{

	private String mstrAgentId;
	private String mstrCompanyCode;
	private String taxNumber;
	private String taxSuffix;
	private String lastName;
	private String firstName;
	private String namePrefix;
	private String nameSuffix;
	private String sexCode;
	private Date birthDte;
	private String corporateName;
	private String userArea1;
	private String corpTaxNumber;
	private String corpTaxSuffix;
	private String termAlert;
	private Integer agentAprCount;
	private String lastChgOperator;
	private Date lastChangeDte;
	private String overCtrNumber;
	private Timestamp timeStamp;
	private String middleName;
	private String nationalProdNo;
// SHK
	private String nationalPrdcrNum;
	private String entityId;
// SHK
	/**
	   Creates a new MprModelImpl object.
	**/
	public MprModelImpl()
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
	   Creates a new MprModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public MprModelImpl(MprModel model)
	{
		mstrAgentId = model.getMstrAgentId();
		mstrCompanyCode = model.getMstrCompanyCode();
		taxNumber = model.getTaxNumber();
		taxSuffix = model.getTaxSuffix();
		lastName = model.getLastName();
		firstName = model.getFirstName();
		namePrefix = model.getNamePrefix();
		nameSuffix = model.getNameSuffix();
		sexCode = model.getSexCode();
		birthDte = model.getBirthDte();
		corporateName = model.getCorporateName();
		userArea1 = model.getUserArea1();
		corpTaxNumber = model.getCorpTaxNumber();
		corpTaxSuffix = model.getCorpTaxSuffix();
		termAlert = model.getTermAlert();
		agentAprCount = model.getAgentAprCount();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		overCtrNumber = model.getOverCtrNumber();
		timeStamp = model.getTimeStamp();
		middleName = model.getMiddleName();
		nationalProdNo = model.getNationalProdNo();
// SHK
		nationalPrdcrNum = model.getNationalPrdcrNum();
		entityId = model.getEntityId();
// SHK
	}

	/**
	 *  Sets a new value to the mstrAgentId property.
	 *	@param value New value for mstrAgentId property.
	 *  @see #getMstrAgentId
	 */
	public void setMstrAgentId(String value)
	{
		this.mstrAgentId = value;
	}

	/**
	 *  Returns the current value of the mstrAgentId property.
#renderdoc(pcolumnName: MSTR_AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: mstrAgentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the mstrAgentId property.
	 *  @see #setMstrAgentId
	 */
	public String getMstrAgentId()
	{
		return this.mstrAgentId;
	}	
	
	/**
	 *  Sets a new value to the mstrCompanyCode property.
	 *	@param value New value for mstrCompanyCode property.
	 *  @see #getMstrCompanyCode
	 */
	public void setMstrCompanyCode(String value)
	{
		this.mstrCompanyCode = value;
	}

	/**
	 *  Returns the current value of the mstrCompanyCode property.
#renderdoc(pcolumnName: MSTR_COMPANY_CODE columnType: CHAR precision: 3 scale: 0 isPrimaryKey: true isNullable: false isAutoIncremented: false
modelColumnName: mstrCompanyCode modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the mstrCompanyCode property.
	 *  @see #setMstrCompanyCode
	 */
	public String getMstrCompanyCode()
	{
		return this.mstrCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the taxNumber property.
	 *	@param value New value for taxNumber property.
	 *  @see #getTaxNumber
	 */
	public void setTaxNumber(String value)
	{
		this.taxNumber = value;
	}

	/**
	 *  Returns the current value of the taxNumber property.
#renderdoc(pcolumnName: TAX_NUMBER columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: taxNumber modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the taxNumber property.
	 *  @see #setTaxNumber
	 */
	public String getTaxNumber()
	{
		return this.taxNumber;
	}	
	
	/**
	 *  Sets a new value to the taxSuffix property.
	 *	@param value New value for taxSuffix property.
	 *  @see #getTaxSuffix
	 */
	public void setTaxSuffix(String value)
	{
		this.taxSuffix = value;
	}

	/**
	 *  Returns the current value of the taxSuffix property.
#renderdoc(pcolumnName: TAX_SUFFIX columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: taxSuffix modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the taxSuffix property.
	 *  @see #setTaxSuffix
	 */
	public String getTaxSuffix()
	{
		return this.taxSuffix;
	}	
	
	/**
	 *  Sets a new value to the lastName property.
	 *	@param value New value for lastName property.
	 *  @see #getLastName
	 */
	public void setLastName(String value)
	{
		this.lastName = value;
	}

	/**
	 *  Returns the current value of the lastName property.
#renderdoc(pcolumnName: LAST_NAME columnType: CHAR precision: 35 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lastName modelColumnType: String modelColumnSize: 35 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lastName property.
	 *  @see #setLastName
	 */
	public String getLastName()
	{
		return this.lastName;
	}	
	
	/**
	 *  Sets a new value to the firstName property.
	 *	@param value New value for firstName property.
	 *  @see #getFirstName
	 */
	public void setFirstName(String value)
	{
		this.firstName = value;
	}

	/**
	 *  Returns the current value of the firstName property.
#renderdoc(pcolumnName: FIRST_NAME columnType: CHAR precision: 25 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: firstName modelColumnType: String modelColumnSize: 25 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the firstName property.
	 *  @see #setFirstName
	 */
	public String getFirstName()
	{
		return this.firstName;
	}	
	
	/**
	 *  Sets a new value to the namePrefix property.
	 *	@param value New value for namePrefix property.
	 *  @see #getNamePrefix
	 */
	public void setNamePrefix(String value)
	{
		this.namePrefix = value;
	}

	/**
	 *  Returns the current value of the namePrefix property.
#renderdoc(pcolumnName: NAME_PREFIX columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: namePrefix modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the namePrefix property.
	 *  @see #setNamePrefix
	 */
	public String getNamePrefix()
	{
		return this.namePrefix;
	}	
	
	/**
	 *  Sets a new value to the nameSuffix property.
	 *	@param value New value for nameSuffix property.
	 *  @see #getNameSuffix
	 */
	public void setNameSuffix(String value)
	{
		this.nameSuffix = value;
	}

	/**
	 *  Returns the current value of the nameSuffix property.
#renderdoc(pcolumnName: NAME_SUFFIX columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: nameSuffix modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the nameSuffix property.
	 *  @see #setNameSuffix
	 */
	public String getNameSuffix()
	{
		return this.nameSuffix;
	}	
	
	/**
	 *  Sets a new value to the sexCode property.
	 *	@param value New value for sexCode property.
	 *  @see #getSexCode
	 */
	public void setSexCode(String value)
	{
		this.sexCode = value;
	}

	/**
	 *  Returns the current value of the sexCode property.
#renderdoc(pcolumnName: SEX_CODE columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: sexCode modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the sexCode property.
	 *  @see #setSexCode
	 */
	public String getSexCode()
	{
		return this.sexCode;
	}	
	
	/**
	 *  Sets a new value to the birthDte property.
	 *	@param value New value for birthDte property.
	 *  @see #getBirthDte
	 */
	public void setBirthDte(Date value)
	{
		this.birthDte = value;
	}

	/**
	 *  Returns the current value of the birthDte property.
#renderdoc(pcolumnName: BIRTH_DTE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: birthDte modelColumnType: Date modelColumnSize: 8 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the birthDte property.
	 *  @see #setBirthDte
	 */
	public Date getBirthDte()
	{
		return this.birthDte;
	}	
	
	/**
	 *  Sets a new value to the corporateName property.
	 *	@param value New value for corporateName property.
	 *  @see #getCorporateName
	 */
	public void setCorporateName(String value)
	{
		this.corporateName = value;
	}

	/**
	 *  Returns the current value of the corporateName property.
#renderdoc(pcolumnName: CORPORATE_NAME columnType: CHAR precision: 80 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: corporateName modelColumnType: String modelColumnSize: 80 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the corporateName property.
	 *  @see #setCorporateName
	 */
	public String getCorporateName()
	{
		return this.corporateName;
	}	
	
	/**
	 *  Sets a new value to the userArea1 property.
	 *	@param value New value for userArea1 property.
	 *  @see #getUserArea1
	 */
	public void setUserArea1(String value)
	{
		this.userArea1 = value;
	}

	/**
	 *  Returns the current value of the userArea1 property.
#renderdoc(pcolumnName: USER_AREA_1 columnType: CHAR precision: 60 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: userArea1 modelColumnType: String modelColumnSize: 60 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the userArea1 property.
	 *  @see #setUserArea1
	 */
	public String getUserArea1()
	{
		return this.userArea1;
	}	
	
	/**
	 *  Sets a new value to the corpTaxNumber property.
	 *	@param value New value for corpTaxNumber property.
	 *  @see #getCorpTaxNumber
	 */
	public void setCorpTaxNumber(String value)
	{
		this.corpTaxNumber = value;
	}

	/**
	 *  Returns the current value of the corpTaxNumber property.
#renderdoc(pcolumnName: CORP_TAX_NUMBER columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: corpTaxNumber modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the corpTaxNumber property.
	 *  @see #setCorpTaxNumber
	 */
	public String getCorpTaxNumber()
	{
		return this.corpTaxNumber;
	}	
	
	/**
	 *  Sets a new value to the corpTaxSuffix property.
	 *	@param value New value for corpTaxSuffix property.
	 *  @see #getCorpTaxSuffix
	 */
	public void setCorpTaxSuffix(String value)
	{
		this.corpTaxSuffix = value;
	}

	/**
	 *  Returns the current value of the corpTaxSuffix property.
#renderdoc(pcolumnName: CORP_TAX_SUFFIX columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: corpTaxSuffix modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the corpTaxSuffix property.
	 *  @see #setCorpTaxSuffix
	 */
	public String getCorpTaxSuffix()
	{
		return this.corpTaxSuffix;
	}	
	
	/**
	 *  Sets a new value to the termAlert property.
	 *	@param value New value for termAlert property.
	 *  @see #getTermAlert
	 */
	public void setTermAlert(String value)
	{
		this.termAlert = value;
	}

	/**
	 *  Returns the current value of the termAlert property.
#renderdoc(pcolumnName: TERM_ALERT columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: termAlert modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the termAlert property.
	 *  @see #setTermAlert
	 */
	public String getTermAlert()
	{
		return this.termAlert;
	}	
	
	/**
	 *  Sets a new value to the agentAprCount property.
	 *	@param value New value for agentAprCount property.
	 *  @see #getAgentAprCount
	 */
	public void setAgentAprCount(Integer value)
	{
		this.agentAprCount = value;
	}

	/**
	 *  Returns the current value of the agentAprCount property.
#renderdoc(pcolumnName: AGENT_APR_COUNT columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: agentAprCount modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the agentAprCount property.
	 *  @see #setAgentAprCount
	 */
	public Integer getAgentAprCount()
	{
		return this.agentAprCount;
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
#renderdoc(pcolumnName: LAST_CHANGE_DTE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lastChangeDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
	}	
	
	/**
	 *  Sets a new value to the overCtrNumber property.
	 *	@param value New value for overCtrNumber property.
	 *  @see #getOverCtrNumber
	 */
	public void setOverCtrNumber(String value)
	{
		this.overCtrNumber = value;
	}

	/**
	 *  Returns the current value of the overCtrNumber property.
#renderdoc(pcolumnName: OVER_CTR_NUMBER columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: overCtrNumber modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the overCtrNumber property.
	 *  @see #setOverCtrNumber
	 */
	public String getOverCtrNumber()
	{
		return this.overCtrNumber;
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
	 *  Sets a new value to the middleName property.
	 *	@param value New value for middleName property.
	 *  @see #getMiddleName
	 */
	public void setMiddleName(String value)
	{
		this.middleName = value;
	}

	/**
	 *  Returns the current value of the middleName property.
#renderdoc(pcolumnName: MIDDLE_NAME columnType: CHAR precision: 25 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: middleName modelColumnType: String modelColumnSize: 25 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the middleName property.
	 *  @see #setMiddleName
	 */
	public String getMiddleName()
	{
		return this.middleName;
	}	
	
	/**
	 *  Sets a new value to the nationalProdNo property.
	 *	@param value New value for nationalProdNo property.
	 *  @see #getNationalProdNo
	 */
	public void setNationalProdNo(String value)
	{
		this.nationalProdNo = value;
	}

	/**
	 *  Returns the current value of the nationalProdNo property.
#renderdoc(pcolumnName: NATIONAL_PROD_NO columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: nationalProdNo modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the nationalProdNo property.
	 *  @see #setNationalProdNo
	 */
	public String getNationalProdNo()
	{
		return this.nationalProdNo;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\nmstrAgentId: ");
        buf.append(mstrAgentId);
		buf.append("\nmstrCompanyCode: ");
        buf.append(mstrCompanyCode);
		buf.append("\ntaxNumber: ");
        buf.append(taxNumber);
		buf.append("\ntaxSuffix: ");
        buf.append(taxSuffix);
		buf.append("\nlastName: ");
        buf.append(lastName);
		buf.append("\nfirstName: ");
        buf.append(firstName);
		buf.append("\nnamePrefix: ");
        buf.append(namePrefix);
		buf.append("\nnameSuffix: ");
        buf.append(nameSuffix);
		buf.append("\nsexCode: ");
        buf.append(sexCode);
		buf.append("\nbirthDte: ");
        buf.append(birthDte);
		buf.append("\ncorporateName: ");
        buf.append(corporateName);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
		buf.append("\ncorpTaxNumber: ");
        buf.append(corpTaxNumber);
		buf.append("\ncorpTaxSuffix: ");
        buf.append(corpTaxSuffix);
		buf.append("\ntermAlert: ");
        buf.append(termAlert);
		buf.append("\nagentAprCount: ");
        buf.append(agentAprCount);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\noverCtrNumber: ");
        buf.append(overCtrNumber);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\nmiddleName: ");
        buf.append(middleName);
		buf.append("\nnationalProdNo: ");
        buf.append(nationalProdNo);
// SHK
		buf.append("\nnationalPrdcrNum: ");
        buf.append(nationalPrdcrNum);
		buf.append("\nentityId: ");
        buf.append(entityId);
// SHK
        return buf.toString();
    }
 // SHK
	/**
	 *  Sets a new value to the nationalPrdcrNum property.
	 *  @param value New value for nationalPrdcrNum property.
	 *  @see #getNationalPrdcrNum
	 */
	public void setNationalPrdcrNum(String value) {
		this.nationalPrdcrNum = value;
	}

	/**
	 *  Returns the current value of the nationalPrdcrNum property.
#renderdoc(pcolumnName: NATIONAL_PRDCR_NUM columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: nationalPrdcrNum modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *  @return The value of the nationalPrdcrNum property.
	 *  @see #setNationalPrdcrNum
	 */
	public String getNationalPrdcrNum() {
		return this.nationalPrdcrNum;
	}

	/**
	 *  Sets a new value to the entityId property.
	 *  @param value New value for entityId property.
	 *  @see #getEntityId
	 */
	public void setEntityId(String value) {
		this.entityId = value;
	}

	/**
	 *  Returns the current value of the entityId property.
#renderdoc(pcolumnName: ENTITY_ID columnType: CHAR precision: 15 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: entityId modelColumnType: String modelColumnSize: 15 sortIndex: -1 inputOutputType: 0)
	 *  @return The value of the entityId property.
	 *  @see #setEntityId
	 */
	public String getEntityId() {
		return this.entityId;
	}
// SHK
}
