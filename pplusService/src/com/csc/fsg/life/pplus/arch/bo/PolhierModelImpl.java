package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the POLHIER table.
**/
public class PolhierModelImpl 
	extends BaseBusinessObject
	implements PolhierModel
{

	private String companyCode;
	private String policyNumber;
	private String producerGrpCode;
	private String lvl1AgentRoleCd;
	private String level1AgentId;
	private String level1AgentPro;
	private Date terminationDte;
	private String hierarchyLevel;
	private String agentId;
	private String agentProfile;
	private Date policyEffectDte;
	private String lastChgOperator;
	private Date lastChangeDte;
	private Date hierEffectDte;
	private Double advanceBalance;
	private String contractTypeCode;
	private Double cat1Comm;
	private Double cat2Comm;
	private Double cat3Comm;
	private Double dumpInComm;
	private Double renewCat1Comm;
	private Double renewCat2Comm;
	private Double renewCat3Comm;
	private Double renewDumpinComm;
	private Double assetBasedComm;
	private Double coiCommissions;
	private Double surrenderedComm;
	private Date nextSchRecDte;
	private Double sfeeCat1Comm;
	private Double sfeeCat2Comm;
	private Double sfeeCat3Comm;
	private Double sfeeDumpInComm;
	private Double expenseAllowances;
	private Double surrExpAllowance;
	private Integer cpmCounter;
	private Double retainedCommBal;
	private Integer commRate;
	private String tblEntryOride;
	private String overrideIndicator;
	private String waccIndicator;
	private Timestamp timeStamp;
	private String positionTypeInd;
// SHK
	private Date applicationSignedStartDate;
	private Date applicationSignedEndDate;
	private Date effectiveStartDate;
	private Date effectiveEndDate;
	private String issueState;
	private String policyStatus;
// SHK

	/**
	   Creates a new PolhierModelImpl object.
	**/
	public PolhierModelImpl()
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
	   Creates a new PolhierModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PolhierModelImpl(PolhierModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		producerGrpCode = model.getProducerGrpCode();
		lvl1AgentRoleCd = model.getLvl1AgentRoleCd();
		level1AgentId = model.getLevel1AgentId();
		level1AgentPro = model.getLevel1AgentPro();
		terminationDte = model.getTerminationDte();
		hierarchyLevel = model.getHierarchyLevel();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		policyEffectDte = model.getPolicyEffectDte();
		lastChgOperator = model.getLastChgOperator();
		lastChangeDte = model.getLastChangeDte();
		hierEffectDte = model.getHierEffectDte();
		advanceBalance = model.getAdvanceBalance();
		contractTypeCode = model.getContractTypeCode();
		cat1Comm = model.getCat1Comm();
		cat2Comm = model.getCat2Comm();
		cat3Comm = model.getCat3Comm();
		dumpInComm = model.getDumpInComm();
		renewCat1Comm = model.getRenewCat1Comm();
		renewCat2Comm = model.getRenewCat2Comm();
		renewCat3Comm = model.getRenewCat3Comm();
		renewDumpinComm = model.getRenewDumpinComm();
		assetBasedComm = model.getAssetBasedComm();
		coiCommissions = model.getCoiCommissions();
		surrenderedComm = model.getSurrenderedComm();
		nextSchRecDte = model.getNextSchRecDte();
		sfeeCat1Comm = model.getSfeeCat1Comm();
		sfeeCat2Comm = model.getSfeeCat2Comm();
		sfeeCat3Comm = model.getSfeeCat3Comm();
		sfeeDumpInComm = model.getSfeeDumpInComm();
		expenseAllowances = model.getExpenseAllowances();
		surrExpAllowance = model.getSurrExpAllowance();
		cpmCounter = model.getCpmCounter();
		retainedCommBal = model.getRetainedCommBal();
		commRate = model.getCommRate();
		tblEntryOride = model.getTblEntryOride();
		overrideIndicator = model.getOverrideIndicator();
		waccIndicator = model.getWaccIndicator();
		timeStamp = model.getTimeStamp();
		positionTypeInd = model.getPositionTypeInd();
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
#renderdoc($columnData)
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
#renderdoc($columnData)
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
#renderdoc($columnData)
	 *	@return The value of the producerGrpCode property.
	 *  @see #setProducerGrpCode
	 */
	public String getProducerGrpCode()
	{
		return this.producerGrpCode;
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
#renderdoc($columnData)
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
#renderdoc($columnData)
	 *	@return The value of the level1AgentId property.
	 *  @see #setLevel1AgentId
	 */
	public String getLevel1AgentId()
	{
		return this.level1AgentId;
	}	
	
	/**
	 *  Sets a new value to the level1AgentPro property.
	 *	@param value New value for level1AgentPro property.
	 *  @see #getLevel1AgentPro
	 */
	public void setLevel1AgentPro(String value)
	{
		this.level1AgentPro = value;
	}

	/**
	 *  Returns the current value of the level1AgentPro property.
#renderdoc($columnData)
	 *	@return The value of the level1AgentPro property.
	 *  @see #setLevel1AgentPro
	 */
	public String getLevel1AgentPro()
	{
		return this.level1AgentPro;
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
#renderdoc($columnData)
	 *	@return The value of the terminationDte property.
	 *  @see #setTerminationDte
	 */
	public Date getTerminationDte()
	{
		return this.terminationDte;
	}	
	
	/**
	 *  Sets a new value to the hierarchyLevel property.
	 *	@param value New value for hierarchyLevel property.
	 *  @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(String value)
	{
		this.hierarchyLevel = value;
	}

	/**
	 *  Returns the current value of the hierarchyLevel property.
#renderdoc($columnData)
	 *	@return The value of the hierarchyLevel property.
	 *  @see #setHierarchyLevel
	 */
	public String getHierarchyLevel()
	{
		return this.hierarchyLevel;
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
#renderdoc($columnData)
	 *	@return The value of the agentId property.
	 *  @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}	
	
	/**
	 *  Sets a new value to the agentProfile property.
	 *	@param value New value for agentProfile property.
	 *  @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		this.agentProfile = value;
	}

	/**
	 *  Returns the current value of the agentProfile property.
#renderdoc($columnData)
	 *	@return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}	
	
	/**
	 *  Sets a new value to the policyEffectDte property.
	 *	@param value New value for policyEffectDte property.
	 *  @see #getPolicyEffectDte
	 */
	public void setPolicyEffectDte(Date value)
	{
		this.policyEffectDte = value;
	}

	/**
	 *  Returns the current value of the policyEffectDte property.
#renderdoc($columnData)
	 *	@return The value of the policyEffectDte property.
	 *  @see #setPolicyEffectDte
	 */
	public Date getPolicyEffectDte()
	{
		return this.policyEffectDte;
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
#renderdoc($columnData)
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
#renderdoc($columnData)
	 *	@return The value of the lastChangeDte property.
	 *  @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return this.lastChangeDte;
	}	
	
	/**
	 *  Sets a new value to the hierEffectDte property.
	 *	@param value New value for hierEffectDte property.
	 *  @see #getHierEffectDte
	 */
	public void setHierEffectDte(Date value)
	{
		this.hierEffectDte = value;
	}

	/**
	 *  Returns the current value of the hierEffectDte property.
#renderdoc($columnData)
	 *	@return The value of the hierEffectDte property.
	 *  @see #setHierEffectDte
	 */
	public Date getHierEffectDte()
	{
		return this.hierEffectDte;
	}	
	
	/**
	 *  Sets a new value to the advanceBalance property.
	 *	@param value New value for advanceBalance property.
	 *  @see #getAdvanceBalance
	 */
	public void setAdvanceBalance(Double value)
	{
		this.advanceBalance = value;
	}

	/**
	 *  Returns the current value of the advanceBalance property.
#renderdoc($columnData)
	 *	@return The value of the advanceBalance property.
	 *  @see #setAdvanceBalance
	 */
	public Double getAdvanceBalance()
	{
		return this.advanceBalance;
	}	
	
	/**
	 *  Sets a new value to the contractTypeCode property.
	 *	@param value New value for contractTypeCode property.
	 *  @see #getContractTypeCode
	 */
	public void setContractTypeCode(String value)
	{
		this.contractTypeCode = value;
	}

	/**
	 *  Returns the current value of the contractTypeCode property.
#renderdoc($columnData)
	 *	@return The value of the contractTypeCode property.
	 *  @see #setContractTypeCode
	 */
	public String getContractTypeCode()
	{
		return this.contractTypeCode;
	}	
	
	/**
	 *  Sets a new value to the cat1Comm property.
	 *	@param value New value for cat1Comm property.
	 *  @see #getCat1Comm
	 */
	public void setCat1Comm(Double value)
	{
		this.cat1Comm = value;
	}

	/**
	 *  Returns the current value of the cat1Comm property.
#renderdoc($columnData)
	 *	@return The value of the cat1Comm property.
	 *  @see #setCat1Comm
	 */
	public Double getCat1Comm()
	{
		return this.cat1Comm;
	}	
	
	/**
	 *  Sets a new value to the cat2Comm property.
	 *	@param value New value for cat2Comm property.
	 *  @see #getCat2Comm
	 */
	public void setCat2Comm(Double value)
	{
		this.cat2Comm = value;
	}

	/**
	 *  Returns the current value of the cat2Comm property.
#renderdoc($columnData)
	 *	@return The value of the cat2Comm property.
	 *  @see #setCat2Comm
	 */
	public Double getCat2Comm()
	{
		return this.cat2Comm;
	}	
	
	/**
	 *  Sets a new value to the cat3Comm property.
	 *	@param value New value for cat3Comm property.
	 *  @see #getCat3Comm
	 */
	public void setCat3Comm(Double value)
	{
		this.cat3Comm = value;
	}

	/**
	 *  Returns the current value of the cat3Comm property.
#renderdoc($columnData)
	 *	@return The value of the cat3Comm property.
	 *  @see #setCat3Comm
	 */
	public Double getCat3Comm()
	{
		return this.cat3Comm;
	}	
	
	/**
	 *  Sets a new value to the dumpInComm property.
	 *	@param value New value for dumpInComm property.
	 *  @see #getDumpInComm
	 */
	public void setDumpInComm(Double value)
	{
		this.dumpInComm = value;
	}

	/**
	 *  Returns the current value of the dumpInComm property.
#renderdoc($columnData)
	 *	@return The value of the dumpInComm property.
	 *  @see #setDumpInComm
	 */
	public Double getDumpInComm()
	{
		return this.dumpInComm;
	}	
	
	/**
	 *  Sets a new value to the renewCat1Comm property.
	 *	@param value New value for renewCat1Comm property.
	 *  @see #getRenewCat1Comm
	 */
	public void setRenewCat1Comm(Double value)
	{
		this.renewCat1Comm = value;
	}

	/**
	 *  Returns the current value of the renewCat1Comm property.
#renderdoc($columnData)
	 *	@return The value of the renewCat1Comm property.
	 *  @see #setRenewCat1Comm
	 */
	public Double getRenewCat1Comm()
	{
		return this.renewCat1Comm;
	}	
	
	/**
	 *  Sets a new value to the renewCat2Comm property.
	 *	@param value New value for renewCat2Comm property.
	 *  @see #getRenewCat2Comm
	 */
	public void setRenewCat2Comm(Double value)
	{
		this.renewCat2Comm = value;
	}

	/**
	 *  Returns the current value of the renewCat2Comm property.
#renderdoc($columnData)
	 *	@return The value of the renewCat2Comm property.
	 *  @see #setRenewCat2Comm
	 */
	public Double getRenewCat2Comm()
	{
		return this.renewCat2Comm;
	}	
	
	/**
	 *  Sets a new value to the renewCat3Comm property.
	 *	@param value New value for renewCat3Comm property.
	 *  @see #getRenewCat3Comm
	 */
	public void setRenewCat3Comm(Double value)
	{
		this.renewCat3Comm = value;
	}

	/**
	 *  Returns the current value of the renewCat3Comm property.
#renderdoc($columnData)
	 *	@return The value of the renewCat3Comm property.
	 *  @see #setRenewCat3Comm
	 */
	public Double getRenewCat3Comm()
	{
		return this.renewCat3Comm;
	}	
	
	/**
	 *  Sets a new value to the renewDumpinComm property.
	 *	@param value New value for renewDumpinComm property.
	 *  @see #getRenewDumpinComm
	 */
	public void setRenewDumpinComm(Double value)
	{
		this.renewDumpinComm = value;
	}

	/**
	 *  Returns the current value of the renewDumpinComm property.
#renderdoc($columnData)
	 *	@return The value of the renewDumpinComm property.
	 *  @see #setRenewDumpinComm
	 */
	public Double getRenewDumpinComm()
	{
		return this.renewDumpinComm;
	}	
	
	/**
	 *  Sets a new value to the assetBasedComm property.
	 *	@param value New value for assetBasedComm property.
	 *  @see #getAssetBasedComm
	 */
	public void setAssetBasedComm(Double value)
	{
		this.assetBasedComm = value;
	}

	/**
	 *  Returns the current value of the assetBasedComm property.
#renderdoc($columnData)
	 *	@return The value of the assetBasedComm property.
	 *  @see #setAssetBasedComm
	 */
	public Double getAssetBasedComm()
	{
		return this.assetBasedComm;
	}	
	
	/**
	 *  Sets a new value to the coiCommissions property.
	 *	@param value New value for coiCommissions property.
	 *  @see #getCoiCommissions
	 */
	public void setCoiCommissions(Double value)
	{
		this.coiCommissions = value;
	}

	/**
	 *  Returns the current value of the coiCommissions property.
#renderdoc($columnData)
	 *	@return The value of the coiCommissions property.
	 *  @see #setCoiCommissions
	 */
	public Double getCoiCommissions()
	{
		return this.coiCommissions;
	}	
	
	/**
	 *  Sets a new value to the surrenderedComm property.
	 *	@param value New value for surrenderedComm property.
	 *  @see #getSurrenderedComm
	 */
	public void setSurrenderedComm(Double value)
	{
		this.surrenderedComm = value;
	}

	/**
	 *  Returns the current value of the surrenderedComm property.
#renderdoc($columnData)
	 *	@return The value of the surrenderedComm property.
	 *  @see #setSurrenderedComm
	 */
	public Double getSurrenderedComm()
	{
		return this.surrenderedComm;
	}	
	
	/**
	 *  Sets a new value to the nextSchRecDte property.
	 *	@param value New value for nextSchRecDte property.
	 *  @see #getNextSchRecDte
	 */
	public void setNextSchRecDte(Date value)
	{
		this.nextSchRecDte = value;
	}

	/**
	 *  Returns the current value of the nextSchRecDte property.
#renderdoc($columnData)
	 *	@return The value of the nextSchRecDte property.
	 *  @see #setNextSchRecDte
	 */
	public Date getNextSchRecDte()
	{
		return this.nextSchRecDte;
	}	
	
	/**
	 *  Sets a new value to the sfeeCat1Comm property.
	 *	@param value New value for sfeeCat1Comm property.
	 *  @see #getSfeeCat1Comm
	 */
	public void setSfeeCat1Comm(Double value)
	{
		this.sfeeCat1Comm = value;
	}

	/**
	 *  Returns the current value of the sfeeCat1Comm property.
#renderdoc($columnData)
	 *	@return The value of the sfeeCat1Comm property.
	 *  @see #setSfeeCat1Comm
	 */
	public Double getSfeeCat1Comm()
	{
		return this.sfeeCat1Comm;
	}	
	
	/**
	 *  Sets a new value to the sfeeCat2Comm property.
	 *	@param value New value for sfeeCat2Comm property.
	 *  @see #getSfeeCat2Comm
	 */
	public void setSfeeCat2Comm(Double value)
	{
		this.sfeeCat2Comm = value;
	}

	/**
	 *  Returns the current value of the sfeeCat2Comm property.
#renderdoc($columnData)
	 *	@return The value of the sfeeCat2Comm property.
	 *  @see #setSfeeCat2Comm
	 */
	public Double getSfeeCat2Comm()
	{
		return this.sfeeCat2Comm;
	}	
	
	/**
	 *  Sets a new value to the sfeeCat3Comm property.
	 *	@param value New value for sfeeCat3Comm property.
	 *  @see #getSfeeCat3Comm
	 */
	public void setSfeeCat3Comm(Double value)
	{
		this.sfeeCat3Comm = value;
	}

	/**
	 *  Returns the current value of the sfeeCat3Comm property.
#renderdoc($columnData)
	 *	@return The value of the sfeeCat3Comm property.
	 *  @see #setSfeeCat3Comm
	 */
	public Double getSfeeCat3Comm()
	{
		return this.sfeeCat3Comm;
	}	
	
	/**
	 *  Sets a new value to the sfeeDumpInComm property.
	 *	@param value New value for sfeeDumpInComm property.
	 *  @see #getSfeeDumpInComm
	 */
	public void setSfeeDumpInComm(Double value)
	{
		this.sfeeDumpInComm = value;
	}

	/**
	 *  Returns the current value of the sfeeDumpInComm property.
#renderdoc($columnData)
	 *	@return The value of the sfeeDumpInComm property.
	 *  @see #setSfeeDumpInComm
	 */
	public Double getSfeeDumpInComm()
	{
		return this.sfeeDumpInComm;
	}	
	
	/**
	 *  Sets a new value to the expenseAllowances property.
	 *	@param value New value for expenseAllowances property.
	 *  @see #getExpenseAllowances
	 */
	public void setExpenseAllowances(Double value)
	{
		this.expenseAllowances = value;
	}

	/**
	 *  Returns the current value of the expenseAllowances property.
#renderdoc($columnData)
	 *	@return The value of the expenseAllowances property.
	 *  @see #setExpenseAllowances
	 */
	public Double getExpenseAllowances()
	{
		return this.expenseAllowances;
	}	
	
	/**
	 *  Sets a new value to the surrExpAllowance property.
	 *	@param value New value for surrExpAllowance property.
	 *  @see #getSurrExpAllowance
	 */
	public void setSurrExpAllowance(Double value)
	{
		this.surrExpAllowance = value;
	}

	/**
	 *  Returns the current value of the surrExpAllowance property.
#renderdoc($columnData)
	 *	@return The value of the surrExpAllowance property.
	 *  @see #setSurrExpAllowance
	 */
	public Double getSurrExpAllowance()
	{
		return this.surrExpAllowance;
	}	
	
	/**
	 *  Sets a new value to the cpmCounter property.
	 *	@param value New value for cpmCounter property.
	 *  @see #getCpmCounter
	 */
	public void setCpmCounter(Integer value)
	{
		this.cpmCounter = value;
	}

	/**
	 *  Returns the current value of the cpmCounter property.
#renderdoc($columnData)
	 *	@return The value of the cpmCounter property.
	 *  @see #setCpmCounter
	 */
	public Integer getCpmCounter()
	{
		return this.cpmCounter;
	}	
	
	/**
	 *  Sets a new value to the retainedCommBal property.
	 *	@param value New value for retainedCommBal property.
	 *  @see #getRetainedCommBal
	 */
	public void setRetainedCommBal(Double value)
	{
		this.retainedCommBal = value;
	}

	/**
	 *  Returns the current value of the retainedCommBal property.
#renderdoc($columnData)
	 *	@return The value of the retainedCommBal property.
	 *  @see #setRetainedCommBal
	 */
	public Double getRetainedCommBal()
	{
		return this.retainedCommBal;
	}	
	
	/**
	 *  Sets a new value to the commRate property.
	 *	@param value New value for commRate property.
	 *  @see #getCommRate
	 */
	public void setCommRate(Integer value)
	{
		this.commRate = value;
	}

	/**
	 *  Returns the current value of the commRate property.
#renderdoc($columnData)
	 *	@return The value of the commRate property.
	 *  @see #setCommRate
	 */
	public Integer getCommRate()
	{
		return this.commRate;
	}	
	
	/**
	 *  Sets a new value to the tblEntryOride property.
	 *	@param value New value for tblEntryOride property.
	 *  @see #getTblEntryOride
	 */
	public void setTblEntryOride(String value)
	{
		this.tblEntryOride = value;
	}

	/**
	 *  Returns the current value of the tblEntryOride property.
#renderdoc($columnData)
	 *	@return The value of the tblEntryOride property.
	 *  @see #setTblEntryOride
	 */
	public String getTblEntryOride()
	{
		return this.tblEntryOride;
	}	
	
	/**
	 *  Sets a new value to the overrideIndicator property.
	 *	@param value New value for overrideIndicator property.
	 *  @see #getOverrideIndicator
	 */
	public void setOverrideIndicator(String value)
	{
		this.overrideIndicator = value;
	}

	/**
	 *  Returns the current value of the overrideIndicator property.
#renderdoc($columnData)
	 *	@return The value of the overrideIndicator property.
	 *  @see #setOverrideIndicator
	 */
	public String getOverrideIndicator()
	{
		return this.overrideIndicator;
	}	
	
	/**
	 *  Sets a new value to the waccIndicator property.
	 *	@param value New value for waccIndicator property.
	 *  @see #getWaccIndicator
	 */
	public void setWaccIndicator(String value)
	{
		this.waccIndicator = value;
	}

	/**
	 *  Returns the current value of the waccIndicator property.
#renderdoc($columnData)
	 *	@return The value of the waccIndicator property.
	 *  @see #setWaccIndicator
	 */
	public String getWaccIndicator()
	{
		return this.waccIndicator;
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
#renderdoc($columnData)
	 *	@return The value of the timeStamp property.
	 *  @see #setTimeStamp
	 */
	public Timestamp getTimeStamp()
	{
		return this.timeStamp;
	}	
	
	/**
	 *  Sets a new value to the positionTypeInd property.
	 *	@param value New value for positionTypeInd property.
	 *  @see #getPositionTypeInd
	 */
	public void setPositionTypeInd(String value)
	{
		this.positionTypeInd = value;
	}

	/**
	 *  Returns the current value of the positionTypeInd property.
#renderdoc($columnData)
	 *	@return The value of the positionTypeInd property.
	 *  @see #setPositionTypeInd
	 */
	public String getPositionTypeInd()
	{
		return this.positionTypeInd;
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
		buf.append("\nlvl1AgentRoleCd: ");
        buf.append(lvl1AgentRoleCd);
		buf.append("\nlevel1AgentId: ");
        buf.append(level1AgentId);
		buf.append("\nlevel1AgentPro: ");
        buf.append(level1AgentPro);
		buf.append("\nterminationDte: ");
        buf.append(terminationDte);
		buf.append("\nhierarchyLevel: ");
        buf.append(hierarchyLevel);
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\npolicyEffectDte: ");
        buf.append(policyEffectDte);
		buf.append("\nlastChgOperator: ");
        buf.append(lastChgOperator);
		buf.append("\nlastChangeDte: ");
        buf.append(lastChangeDte);
		buf.append("\nhierEffectDte: ");
        buf.append(hierEffectDte);
		buf.append("\nadvanceBalance: ");
        buf.append(advanceBalance);
		buf.append("\ncontractTypeCode: ");
        buf.append(contractTypeCode);
		buf.append("\ncat1Comm: ");
        buf.append(cat1Comm);
		buf.append("\ncat2Comm: ");
        buf.append(cat2Comm);
		buf.append("\ncat3Comm: ");
        buf.append(cat3Comm);
		buf.append("\ndumpInComm: ");
        buf.append(dumpInComm);
		buf.append("\nrenewCat1Comm: ");
        buf.append(renewCat1Comm);
		buf.append("\nrenewCat2Comm: ");
        buf.append(renewCat2Comm);
		buf.append("\nrenewCat3Comm: ");
        buf.append(renewCat3Comm);
		buf.append("\nrenewDumpinComm: ");
        buf.append(renewDumpinComm);
		buf.append("\nassetBasedComm: ");
        buf.append(assetBasedComm);
		buf.append("\ncoiCommissions: ");
        buf.append(coiCommissions);
		buf.append("\nsurrenderedComm: ");
        buf.append(surrenderedComm);
		buf.append("\nnextSchRecDte: ");
        buf.append(nextSchRecDte);
		buf.append("\nsfeeCat1Comm: ");
        buf.append(sfeeCat1Comm);
		buf.append("\nsfeeCat2Comm: ");
        buf.append(sfeeCat2Comm);
		buf.append("\nsfeeCat3Comm: ");
        buf.append(sfeeCat3Comm);
		buf.append("\nsfeeDumpInComm: ");
        buf.append(sfeeDumpInComm);
		buf.append("\nexpenseAllowances: ");
        buf.append(expenseAllowances);
		buf.append("\nsurrExpAllowance: ");
        buf.append(surrExpAllowance);
		buf.append("\ncpmCounter: ");
        buf.append(cpmCounter);
		buf.append("\nretainedCommBal: ");
        buf.append(retainedCommBal);
		buf.append("\ncommRate: ");
        buf.append(commRate);
		buf.append("\ntblEntryOride: ");
        buf.append(tblEntryOride);
		buf.append("\noverrideIndicator: ");
        buf.append(overrideIndicator);
		buf.append("\nwaccIndicator: ");
        buf.append(waccIndicator);
		buf.append("\ntimeStamp: ");
        buf.append(timeStamp);
		buf.append("\npositionTypeInd: ");
        buf.append(positionTypeInd);
        return buf.toString();
    }

// SHK
	public Date getApplicationSignedStartDate() {
		return this.applicationSignedStartDate;
	}
	public Date getApplicationSignedEndDate() {
		return this.applicationSignedEndDate;
	}
	public Date getEffectiveStartDate() {
		return this.effectiveStartDate;
	}
	public Date getEffectiveEndDate() {
		return this.effectiveEndDate;
	}
	public String getIssueState() {
		return this.issueState;
	}
	public String getPolicyStatus() {
		return this.policyStatus;
	}
	public void setApplicationSignedStartDate(Date date) {
		this.applicationSignedStartDate = date;
	}
	public void setApplicationSignedEndDate(Date date) {
		this.applicationSignedEndDate = date;
	}
	public void setEffectiveStartDate(Date date) {
		this.effectiveStartDate = date;
	}
	public void setEffectiveEndDate(Date date) {
		this.effectiveEndDate = date;
	}
	public void setIssueState(String state) {
		this.issueState = state;
	}
	public void setPolicyStatus(String status) {
		this.policyStatus = status;
	}
// SHK
}
