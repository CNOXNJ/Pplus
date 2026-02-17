package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.sql.Timestamp;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/**
 * Data transfer class that represents data in the HIERMNG table.
 */
public class HiermngModelImpl
	extends BaseBusinessObject
	implements HiermngModel
{
	private Long taskKey;
	private Integer taskOrder;
	private String companyCode;
	private String agentId;
	private String agentProfile;
	private Date acrTermDte;
	private Integer cmpEffectiveDte;
	private String fromSupAgentId;
	private String fromSupAgntProf;
	private String toSupAgentId;
	private String toSupAgentProf;
	private Date effectiveDate;
	private Timestamp acrTimeStamp;
	private Timestamp hindexTimeStamp;
	private String statusCode;
	private String userId;
	private String messageArea;

	/**
	 * Creates a new HiermngModelImpl object.
	 */
	public HiermngModelImpl()
	{
	}

	/**
	 * Creates this object and initializes all fields and sub-objects with
	 * default values. In addition, initializes the user context.
	 * 
	 * @param userContext
	 *        the user context.
	 * @throws BusinessObjectException
	 *         If there is an initialization problem.
	 */
	@Override
	public void init(UserContext userContext)
		throws BusinessObjectException
	{
		if (isInitialized())
			return;

		setUserContext(userContext);

		// Initialize all fields to their default values from AVM.
	}

	/**
	 * Creates a new HiermngModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public HiermngModelImpl(HiermngModel model)
	{
		taskKey = model.getTaskKey();
		taskOrder = model.getTaskOrder();
		companyCode = model.getCompanyCode();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		acrTermDte = model.getAcrTermDte();
		cmpEffectiveDte = model.getCmpEffectiveDte();
		fromSupAgentId = model.getFromSupAgentId();
		fromSupAgntProf = model.getFromSupAgntProf();
		toSupAgentId = model.getToSupAgentId();
		toSupAgentProf = model.getToSupAgentProf();
		effectiveDate = model.getEffectiveDate();
		acrTimeStamp = model.getAcrTimeStamp();
		hindexTimeStamp = model.getHindexTimeStamp();
		statusCode = model.getStatusCode();
		userId = model.getUserId();
		messageArea = model.getMessageArea();
	}

	/**
	 * Sets a new value to the taskKey property.
	 * 
	 * @param value
	 *        New value for taskKey property.
	 * @see #getTaskKey
	 */
	public void setTaskKey(Long value)
	{
		this.taskKey = value;
	}

	/**
	 * Returns the current value of the taskKey property.
	 * #renderdoc(pcolumnName: TASK_KEY columnType: LONG precision: 11 scale: 0
	 * isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: taskKey modelColumnType: Long modelColumnSize: 13
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the taskKey property.
	 * @see #setTaskKey
	 */
	public Long getTaskKey()
	{
		return this.taskKey;
	}

	/**
	 * Sets a new value to the taskOrder property.
	 * 
	 * @param value
	 *        New value for taskOrder property.
	 * @see #getTaskOrder
	 */
	public void setTaskOrder(Integer value)
	{
		this.taskOrder = value;
	}

	/**
	 * Returns the current value of the taskOrder property.
	 * #renderdoc(pcolumnName: TASK_ORDER columnType: INTEGER precision: 9
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: taskOrder modelColumnType: Integer modelColumnSize: 11
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the taskOrder property.
	 * @see #setTaskOrder
	 */
	public Integer getTaskOrder()
	{
		return this.taskOrder;
	}

	/**
	 * Sets a new value to the companyCode property.
	 * 
	 * @param value
	 *        New value for companyCode property.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 * Returns the current value of the companyCode property.
	 * #renderdoc(pcolumnName: COMPANY_CODE columnType: CHAR precision: 3 scale:
	 * 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: companyCode modelColumnType: String modelColumnSize: 3
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the companyCode property.
	 * @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}

	/**
	 * Sets a new value to the agentId property.
	 * 
	 * @param value
	 *        New value for agentId property.
	 * @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		this.agentId = value;
	}

	/**
	 * Returns the current value of the agentId property.
	 * #renderdoc(pcolumnName: AGENT_ID columnType: CHAR precision: 10 scale: 0
	 * isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: agentId modelColumnType: String modelColumnSize: 10
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the agentId property.
	 * @see #setAgentId
	 */
	public String getAgentId()
	{
		return this.agentId;
	}

	/**
	 * Sets a new value to the agentProfile property.
	 * 
	 * @param value
	 *        New value for agentProfile property.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		this.agentProfile = value;
	}

	/**
	 * Returns the current value of the agentProfile property.
	 * #renderdoc(pcolumnName: AGENT_PROFILE columnType: CHAR precision: 3
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: agentProfile modelColumnType: String modelColumnSize: 3
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the agentProfile property.
	 * @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}

	/**
	 * Sets a new value to the acrTermDte property.
	 * 
	 * @param value
	 *        New value for acrTermDte property.
	 * @see #getAcrTermDte
	 */
	public void setAcrTermDte(Date value)
	{
		this.acrTermDte = value;
	}

	/**
	 * Returns the current value of the acrTermDte property.
	 * 
	 * @return The value of the acrTermDte property.
	 * @see #setAcrTermDte
	 */
	public Date getAcrTermDte()
	{
		return this.acrTermDte;
	}

	/**
	 * Sets a new value to the cmpEffectiveDte property.
	 * 
	 * @param value
	 *        New value for cmpEffectiveDte property.
	 * @see #getCmpEffectiveDte
	 */
	public void setCmpEffectiveDte(Integer value)
	{
		this.cmpEffectiveDte = value;
	}

	/**
	 * Returns the current value of the cmpEffectiveDte property.
	 * 
	 * @return The value of the cmpEffectiveDte property.
	 * @see #setCmpEffectiveDte
	 */
	public Integer getCmpEffectiveDte()
	{
		return this.cmpEffectiveDte;
	}

	/**
	 * Sets a new value to the fromSupAgentId property.
	 * 
	 * @param value
	 *        New value for fromSupAgentId property.
	 * @see #getFromSupAgentId
	 */
	public void setFromSupAgentId(String value)
	{
		this.fromSupAgentId = value;
	}

	/**
	 * Returns the current value of the fromSupAgentId property.
	 * #renderdoc(pcolumnName: FROM_SUP_AGENT_ID columnType: CHAR precision: 10
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: fromSupAgentId modelColumnType: String modelColumnSize:
	 * 10 sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the fromSupAgentId property.
	 * @see #setFromSupAgentId
	 */
	public String getFromSupAgentId()
	{
		return this.fromSupAgentId;
	}

	/**
	 * Sets a new value to the fromSupAgntProf property.
	 * 
	 * @param value
	 *        New value for fromSupAgntProf property.
	 * @see #getFromSupAgntProf
	 */
	public void setFromSupAgntProf(String value)
	{
		this.fromSupAgntProf = value;
	}

	/**
	 * Returns the current value of the fromSupAgntProf property.
	 * #renderdoc(pcolumnName: FROM_SUP_AGNT_PROF columnType: CHAR precision: 3
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: fromSupAgntProf modelColumnType: String modelColumnSize:
	 * 3 sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the fromSupAgntProf property.
	 * @see #setFromSupAgntProf
	 */
	public String getFromSupAgntProf()
	{
		return this.fromSupAgntProf;
	}

	/**
	 * Sets a new value to the toSupAgentId property.
	 * 
	 * @param value
	 *        New value for toSupAgentId property.
	 * @see #getToSupAgentId
	 */
	public void setToSupAgentId(String value)
	{
		this.toSupAgentId = value;
	}

	/**
	 * Returns the current value of the toSupAgentId property.
	 * #renderdoc(pcolumnName: TO_SUP_AGENT_ID columnType: CHAR precision: 10
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: toSupAgentId modelColumnType: String modelColumnSize: 10
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the toSupAgentId property.
	 * @see #setToSupAgentId
	 */
	public String getToSupAgentId()
	{
		return this.toSupAgentId;
	}

	/**
	 * Sets a new value to the toSupAgentProf property.
	 * 
	 * @param value
	 *        New value for toSupAgentProf property.
	 * @see #getToSupAgentProf
	 */
	public void setToSupAgentProf(String value)
	{
		this.toSupAgentProf = value;
	}

	/**
	 * Returns the current value of the toSupAgentProf property.
	 * #renderdoc(pcolumnName: TO_SUP_AGENT_PROF columnType: CHAR precision: 3
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: toSupAgentProf modelColumnType: String modelColumnSize:
	 * 3 sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the toSupAgentProf property.
	 * @see #setToSupAgentProf
	 */
	public String getToSupAgentProf()
	{
		return this.toSupAgentProf;
	}

	/**
	 * Sets a new value to the effectiveDate property.
	 * 
	 * @param value
	 *        New value for effectiveDate property.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		this.effectiveDate = value;
	}

	/**
	 * Returns the current value of the effectiveDate property.
	 * 
	 * @return The value of the effectiveDate property.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
	}

	/**
	 * Sets a new value to the acrTimeStamp property.
	 * 
	 * @param value
	 *        New value for acrTimeStamp property.
	 * @see #getAcrTimeStamp
	 */
	public void setAcrTimeStamp(Timestamp value)
	{
		this.acrTimeStamp = value;
	}

	/**
	 * Returns the current value of the acrTimeStamp property.
	 * #renderdoc(pcolumnName: ACR_TIME_STAMP columnType: TIMESTAMP precision:
	 * 26 scale: 6 isPrimaryKey: false isNullable: false isAutoIncremented:
	 * false modelColumnName: acrTimeStamp modelColumnType: Timestamp
	 * modelColumnSize: 26 sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the acrTimeStamp property.
	 * @see #setAcrTimeStamp
	 */
	public Timestamp getAcrTimeStamp()
	{
		return this.acrTimeStamp;
	}

	/**
	 * Sets a new value to the hindexTimeStamp property.
	 * 
	 * @param value
	 *        New value for hindexTimeStamp property.
	 * @see #getHindexTimeStamp
	 */
	public void setHindexTimeStamp(Timestamp value)
	{
		this.hindexTimeStamp = value;
	}

	/**
	 * Returns the current value of the hindexTimeStamp property.
	 * #renderdoc(pcolumnName: HINDEX_TIME_STAMP columnType: TIMESTAMP
	 * precision: 26 scale: 6 isPrimaryKey: false isNullable: false
	 * isAutoIncremented: false modelColumnName: hindexTimeStamp
	 * modelColumnType: Timestamp modelColumnSize: 26 sortIndex: -1
	 * inputOutputType: 0)
	 * 
	 * @return The value of the hindexTimeStamp property.
	 * @see #setHindexTimeStamp
	 */
	public Timestamp getHindexTimeStamp()
	{
		return this.hindexTimeStamp;
	}

	/**
	 * Sets a new value to the statusCode property.
	 * 
	 * @param value
	 *        New value for statusCode property.
	 * @see #getStatusCode
	 */
	public void setStatusCode(String value)
	{
		this.statusCode = value;
	}

	/**
	 * Returns the current value of the statusCode property.
	 * #renderdoc(pcolumnName: STATUS_CODE columnType: CHAR precision: 1 scale:
	 * 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: statusCode modelColumnType: String modelColumnSize: 1
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the statusCode property.
	 * @see #setStatusCode
	 */
	public String getStatusCode()
	{
		return this.statusCode;
	}

	/**
	 * Sets a new value to the userId property.
	 * 
	 * @param value
	 *        New value for userId property.
	 * @see #getUserId
	 */
	public void setUserId(String value)
	{
		this.userId = value;
	}

	/**
	 * Returns the current value of the userId property. #renderdoc(pcolumnName:
	 * USER_ID columnType: CHAR precision: 8 scale: 0 isPrimaryKey: false
	 * isNullable: false isAutoIncremented: false modelColumnName: userId
	 * modelColumnType: String modelColumnSize: 8 sortIndex: -1 inputOutputType:
	 * 0)
	 * 
	 * @return The value of the userId property.
	 * @see #setUserId
	 */
	public String getUserId()
	{
		return this.userId;
	}

	/**
	 * Sets a new value to the messageArea property.
	 * 
	 * @param value
	 *        New value for messageArea property.
	 * @see #getMessageArea
	 */
	public void setMessageArea(String value)
	{
		this.messageArea = value;
	}

	/**
	 * Returns the current value of the messageArea property.
	 * #renderdoc(pcolumnName: MESSAGE_AREA columnType: CHAR precision: 60
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: messageArea modelColumnType: String modelColumnSize: 60
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the messageArea property.
	 * @see #setMessageArea
	 */
	public String getMessageArea()
	{
		return this.messageArea;
	}

	/**
	 * Dumps model class to a string.
	 */
	@Override
	public String toString()
	{
		StringBuffer buf = new StringBuffer();
		buf.append("\ntaskKey: ");
		buf.append(taskKey);
		buf.append("\ntaskOrder: ");
		buf.append(taskOrder);
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\nagentId: ");
		buf.append(agentId);
		buf.append("\nagentProfile: ");
		buf.append(agentProfile);
		buf.append("\nacrTermDte: ");
		buf.append(acrTermDte);
		buf.append("\ncmpEffectiveDte: ");
		buf.append(cmpEffectiveDte);
		buf.append("\nfromSupAgentId: ");
		buf.append(fromSupAgentId);
		buf.append("\nfromSupAgntProf: ");
		buf.append(fromSupAgntProf);
		buf.append("\ntoSupAgentId: ");
		buf.append(toSupAgentId);
		buf.append("\ntoSupAgentProf: ");
		buf.append(toSupAgentProf);
		buf.append("\neffectiveDate: ");
		buf.append(effectiveDate);
		buf.append("\nacrTimeStamp: ");
		buf.append(acrTimeStamp);
		buf.append("\nhindexTimeStamp: ");
		buf.append(hindexTimeStamp);
		buf.append("\nstatusCode: ");
		buf.append(statusCode);
		buf.append("\nuserId: ");
		buf.append(userId);
		buf.append("\nmessageArea: ");
		buf.append(messageArea);
		return buf.toString();
	}
}
