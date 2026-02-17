package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the ADVANCE table.
**/
public class AdvanceModelImpl 
	extends BaseBusinessObject
	implements AdvanceModel
{

	private String companyCode;
	private String policyNumber;
	private String producerGrpCode;
	private String lvl1AgentRoleCd;
	private String level1AgentId;
	private String level1AgentPro;
	private String agentId;
	private String agentProfile;
	private String coverageSeqNo;
	private Date advEffectiveDte;
	private Double initialAdvAmt;
	private Double offsetRecoupTot;
	private Date schedRecoupDte;
	private Date advanceToDte;
	private String userArea1;

	/**
	   Creates a new AdvanceModelImpl object.
	**/
	public AdvanceModelImpl()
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
	   Creates a new AdvanceModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public AdvanceModelImpl(AdvanceModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		producerGrpCode = model.getProducerGrpCode();
		lvl1AgentRoleCd = model.getLvl1AgentRoleCd();
		level1AgentId = model.getLevel1AgentId();
		level1AgentPro = model.getLevel1AgentPro();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		coverageSeqNo = model.getCoverageSeqNo();
		advEffectiveDte = model.getAdvEffectiveDte();
		initialAdvAmt = model.getInitialAdvAmt();
		offsetRecoupTot = model.getOffsetRecoupTot();
		schedRecoupDte = model.getSchedRecoupDte();
		advanceToDte = model.getAdvanceToDte();
		userArea1 = model.getUserArea1();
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
     *  @@MetaData (size=3)
     *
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
     *
     *  @@MetaData (size=15)
     *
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
     *
     *  @@MetaData (size=2)
     *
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
     *
     *  @@MetaData (size=2)
     *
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
     *
     *  @@MetaData (size=10)
     *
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
     *
     *  @@MetaData (size=3)
     *
	 *	@return The value of the level1AgentPro property.
	 *  @see #setLevel1AgentPro
	 */
	public String getLevel1AgentPro()
	{
		return this.level1AgentPro;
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
     *
     *  @@MetaData (size=10)
     *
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
     *
     *  @@MetaData (size=3)
     *
	 *	@return The value of the agentProfile property.
	 *  @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}	
	
	/**
	 *  Sets a new value to the coverageSeqNo property.
	 *	@param value New value for coverageSeqNo property.
	 *  @see #getCoverageSeqNo
	 */
	public void setCoverageSeqNo(String value)
	{
		this.coverageSeqNo = value;
	}

	/**
	 *  Returns the current value of the coverageSeqNo property.
     *
     *  @@MetaData (size=2)
     *
	 *	@return The value of the coverageSeqNo property.
	 *  @see #setCoverageSeqNo
	 */
	public String getCoverageSeqNo()
	{
		return this.coverageSeqNo;
	}	
	
	/**
	 *  Sets a new value to the advEffectiveDte property.
	 *	@param value New value for advEffectiveDte property.
	 *  @see #getAdvEffectiveDte
	 */
	public void setAdvEffectiveDte(Date value)
	{
		this.advEffectiveDte = value;
	}

	/**
	 *  Returns the current value of the advEffectiveDte property.
	 *	@return The value of the advEffectiveDte property.
	 *  @see #setAdvEffectiveDte
	 */
	public Date getAdvEffectiveDte()
	{
		return this.advEffectiveDte;
	}	
	
	/**
	 *  Sets a new value to the initialAdvAmt property.
	 *	@param value New value for initialAdvAmt property.
	 *  @see #getInitialAdvAmt
	 */
	public void setInitialAdvAmt(Double value)
	{
		this.initialAdvAmt = value;
	}

	/**
	 *  Returns the current value of the initialAdvAmt property.
     *
     *  @@MetaData (size=13, scale=2)
     *
	 *	@return The value of the initialAdvAmt property.
	 *  @see #setInitialAdvAmt
	 */
	public Double getInitialAdvAmt()
	{
		return this.initialAdvAmt;
	}	
	
	/**
	 *  Sets a new value to the offsetRecoupTot property.
	 *	@param value New value for offsetRecoupTot property.
	 *  @see #getOffsetRecoupTot
	 */
	public void setOffsetRecoupTot(Double value)
	{
		this.offsetRecoupTot = value;
	}

	/**
	 *  Returns the current value of the offsetRecoupTot property.
     *
     *  @@MetaData (size=13, scale=2)
     *
	 *	@return The value of the offsetRecoupTot property.
	 *  @see #setOffsetRecoupTot
	 */
	public Double getOffsetRecoupTot()
	{
		return this.offsetRecoupTot;
	}	
	
	/**
	 *  Sets a new value to the schedRecoupDte property.
	 *	@param value New value for schedRecoupDte property.
	 *  @see #getSchedRecoupDte
	 */
	public void setSchedRecoupDte(Date value)
	{
		this.schedRecoupDte = value;
	}

	/**
	 *  Returns the current value of the schedRecoupDte property.
	 *	@return The value of the schedRecoupDte property.
	 *  @see #setSchedRecoupDte
	 */
	public Date getSchedRecoupDte()
	{
		return this.schedRecoupDte;
	}	
	
	/**
	 *  Sets a new value to the advanceToDte property.
	 *	@param value New value for advanceToDte property.
	 *  @see #getAdvanceToDte
	 */
	public void setAdvanceToDte(Date value)
	{
		this.advanceToDte = value;
	}

	/**
	 *  Returns the current value of the advanceToDte property.
	 *	@return The value of the advanceToDte property.
	 *  @see #setAdvanceToDte
	 */
	public Date getAdvanceToDte()
	{
		return this.advanceToDte;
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
     *
     *  @@MetaData (size=60)
     *
	 *	@return The value of the userArea1 property.
	 *  @see #setUserArea1
	 */
	public String getUserArea1()
	{
		return this.userArea1;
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
		buf.append("\nagentId: ");
        buf.append(agentId);
		buf.append("\nagentProfile: ");
        buf.append(agentProfile);
		buf.append("\ncoverageSeqNo: ");
        buf.append(coverageSeqNo);
		buf.append("\nadvEffectiveDte: ");
        buf.append(advEffectiveDte);
		buf.append("\ninitialAdvAmt: ");
        buf.append(initialAdvAmt);
		buf.append("\noffsetRecoupTot: ");
        buf.append(offsetRecoupTot);
		buf.append("\nschedRecoupDte: ");
        buf.append(schedRecoupDte);
		buf.append("\nadvanceToDte: ");
        buf.append(advanceToDte);
		buf.append("\nuserArea1: ");
        buf.append(userArea1);
        return buf.toString();
    }
}
