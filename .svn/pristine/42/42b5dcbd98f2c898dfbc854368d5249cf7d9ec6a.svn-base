package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the PPR table.
**/
public class PprModelImpl 
	extends BaseBusinessObject
	implements PprModel
{

	private String companyCode;
	private String policyNumber;
	private String producerGrpCode;
	private Date terminationDte;
	private String lvl1AgentRoleCd;
	private String level1AgentId;
	private String level1AgtPro;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Date effectiveDte;
	private Integer commPctSplit1st;
	private Integer commPctSplitRnl;
	private Integer prodPctSplit1st;
	private Integer prodPctSplitRnl;
	private String hierOrideInd;
	private String regionNumber;

	/**
	   Creates a new PprModelImpl object.
	**/
	public PprModelImpl()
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
	   Creates a new PprModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PprModelImpl(PprModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		producerGrpCode = model.getProducerGrpCode();
		terminationDte = model.getTerminationDte();
		lvl1AgentRoleCd = model.getLvl1AgentRoleCd();
		level1AgentId = model.getLevel1AgentId();
		level1AgtPro = model.getLevel1AgtPro();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		effectiveDte = model.getEffectiveDte();
		commPctSplit1st = model.getCommPctSplit1st();
		commPctSplitRnl = model.getCommPctSplitRnl();
		prodPctSplit1st = model.getProdPctSplit1st();
		prodPctSplitRnl = model.getProdPctSplitRnl();
		hierOrideInd = model.getHierOrideInd();
		regionNumber = model.getRegionNumber();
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
#renderdoc(pcolumnName: TERMINATION_DTE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: terminationDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return this.terminationDte;
	}	
	
	/**
	 *  Sets a new value to the lvl1AgentRoleCd property.
	 *	@param value New value for lvl1AgentRoleCd property.
	 *  @see #getLvl1AgentRoleCd
	 */
	public void setLvl1AgentRoleCd(String value)
	{
		this.lvl1AgentRoleCd = value;
	}

	/**
	 *  Returns the current value of the lvl1AgentRoleCd property.
#renderdoc(pcolumnName: LVL1_AGENT_ROLE_CD columnType: CHAR precision: 2 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: lvl1AgentRoleCd modelColumnType: String modelColumnSize: 2 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the lvl1AgentRoleCd property.
	 *  @see #setLvl1AgentRoleCd
	 */
	public String getLvl1AgentRoleCd()
	{
		return this.lvl1AgentRoleCd;
	}	
	
	/**
	 *  Sets a new value to the level1AgentId property.
	 *	@param value New value for level1AgentId property.
	 *  @see #getLevel1AgentId
	 */
	public void setLevel1AgentId(String value)
	{
		this.level1AgentId = value;
	}

	/**
	 *  Returns the current value of the level1AgentId property.
#renderdoc(pcolumnName: LEVEL1_AGENT_ID columnType: CHAR precision: 10 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: level1AgentId modelColumnType: String modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the level1AgentId property.
	 *  @see #setLevel1AgentId
	 */
	public String getLevel1AgentId()
	{
		return this.level1AgentId;
	}	
	
	/**
	 *  Sets a new value to the level1AgtPro property.
	 *	@param value New value for level1AgtPro property.
	 *  @see #getLevel1AgtPro
	 */
	public void setLevel1AgtPro(String value)
	{
		this.level1AgtPro = value;
	}

	/**
	 *  Returns the current value of the level1AgtPro property.
#renderdoc(pcolumnName: LEVEL1_AGT_PRO columnType: CHAR precision: 3 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: level1AgtPro modelColumnType: String modelColumnSize: 3 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the level1AgtPro property.
	 *  @see #setLevel1AgtPro
	 */
	public String getLevel1AgtPro()
	{
		return this.level1AgtPro;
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
	 *  Sets a new value to the effectiveDte property.
	 *	@param value New value for effectiveDte property.
	 *  @see #getEffectiveDte
	 */
	public void setEffectiveDte(Date value)
	{
		this.effectiveDte = value;
	}

	/**
	 *  Returns the current value of the effectiveDte property.
#renderdoc(pcolumnName: EFFECTIVE_DTE columnType: DATE precision: 8 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: effectiveDte modelColumnType: Date modelColumnSize: 10 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the effectiveDte property.
	 *  @see #setEffectiveDte
	 */
	public Date getEffectiveDte()
	{
		return this.effectiveDte;
	}	
	
	/**
	 *  Sets a new value to the commPctSplit1st property.
	 *	@param value New value for commPctSplit1st property.
	 *  @see #getCommPctSplit1st
	 */
	public void setCommPctSplit1st(Integer value)
	{
		this.commPctSplit1st = value;
	}

	/**
	 *  Returns the current value of the commPctSplit1st property.
#renderdoc(pcolumnName: COMM_PCT_SPLIT_1ST columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commPctSplit1st modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commPctSplit1st property.
	 *  @see #setCommPctSplit1st
	 */
	public Integer getCommPctSplit1st()
	{
		return this.commPctSplit1st;
	}	
	
	/**
	 *  Sets a new value to the commPctSplitRnl property.
	 *	@param value New value for commPctSplitRnl property.
	 *  @see #getCommPctSplitRnl
	 */
	public void setCommPctSplitRnl(Integer value)
	{
		this.commPctSplitRnl = value;
	}

	/**
	 *  Returns the current value of the commPctSplitRnl property.
#renderdoc(pcolumnName: COMM_PCT_SPLIT_RNL columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: commPctSplitRnl modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the commPctSplitRnl property.
	 *  @see #setCommPctSplitRnl
	 */
	public Integer getCommPctSplitRnl()
	{
		return this.commPctSplitRnl;
	}	
	
	/**
	 *  Sets a new value to the prodPctSplit1st property.
	 *	@param value New value for prodPctSplit1st property.
	 *  @see #getProdPctSplit1st
	 */
	public void setProdPctSplit1st(Integer value)
	{
		this.prodPctSplit1st = value;
	}

	/**
	 *  Returns the current value of the prodPctSplit1st property.
#renderdoc(pcolumnName: PROD_PCT_SPLIT_1ST columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: prodPctSplit1st modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the prodPctSplit1st property.
	 *  @see #setProdPctSplit1st
	 */
	public Integer getProdPctSplit1st()
	{
		return this.prodPctSplit1st;
	}	
	
	/**
	 *  Sets a new value to the prodPctSplitRnl property.
	 *	@param value New value for prodPctSplitRnl property.
	 *  @see #getProdPctSplitRnl
	 */
	public void setProdPctSplitRnl(Integer value)
	{
		this.prodPctSplitRnl = value;
	}

	/**
	 *  Returns the current value of the prodPctSplitRnl property.
#renderdoc(pcolumnName: PROD_PCT_SPLIT_RNL columnType: INTEGER precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: prodPctSplitRnl modelColumnType: Integer modelColumnSize: 7 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the prodPctSplitRnl property.
	 *  @see #setProdPctSplitRnl
	 */
	public Integer getProdPctSplitRnl()
	{
		return this.prodPctSplitRnl;
	}	
	
	/**
	 *  Sets a new value to the hierOrideInd property.
	 *	@param value New value for hierOrideInd property.
	 *  @see #getHierOrideInd
	 */
	public void setHierOrideInd(String value)
	{
		this.hierOrideInd = value;
	}

	/**
	 *  Returns the current value of the hierOrideInd property.
#renderdoc(pcolumnName: HIER_ORIDE_IND columnType: CHAR precision: 1 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: hierOrideInd modelColumnType: String modelColumnSize: 1 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the hierOrideInd property.
	 *  @see #setHierOrideInd
	 */
	public String getHierOrideInd()
	{
		return this.hierOrideInd;
	}	
	
	/**
	 *  Sets a new value to the regionNumber property.
	 *	@param value New value for regionNumber property.
	 *  @see #getRegionNumber
	 */
	public void setRegionNumber(String value)
	{
		this.regionNumber = value;
	}

	/**
	 *  Returns the current value of the regionNumber property.
#renderdoc(pcolumnName: REGION_NUMBER columnType: CHAR precision: 5 scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
modelColumnName: regionNumber modelColumnType: String modelColumnSize: 5 sortIndex: -1 inputOutputType: 0)
	 *	@return The value of the regionNumber property.
	 *  @see #setRegionNumber
	 */
	public String getRegionNumber()
	{
		return this.regionNumber;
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
		buf.append("\nproducerGrpCode: ");
        buf.append(producerGrpCode);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nlvl1AgentRoleCd: ");
        buf.append(lvl1AgentRoleCd);
		buf.append("\nlevel1AgentId: ");
        buf.append(level1AgentId);
		buf.append("\nlevel1AgtPro: ");
        buf.append(level1AgtPro);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\neffectiveDte: ");
        buf.append(effectiveDte);
		buf.append("\ncommPctSplit1st: ");
        buf.append(commPctSplit1st);
		buf.append("\ncommPctSplitRnl: ");
        buf.append(commPctSplitRnl);
		buf.append("\nprodPctSplit1st: ");
        buf.append(prodPctSplit1st);
		buf.append("\nprodPctSplitRnl: ");
        buf.append(prodPctSplitRnl);
		buf.append("\nhierOrideInd: ");
        buf.append(hierOrideInd);
		buf.append("\nregionNumber: ");
        buf.append(regionNumber);
        return buf.toString();
    }
}
