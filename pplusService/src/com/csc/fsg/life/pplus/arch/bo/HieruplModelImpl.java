package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;
import java.sql.Timestamp;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;

/**
 * Data transfer class that represents data in the HIERUPL table.
 */
public class HieruplModelImpl
	extends BaseBusinessObject
	implements HieruplModel
{
	private Long taskKey;
	private String companyCode;
	private Integer hierarchyLevel;
	private String agentId;
	private String agentProfile;
	private String superiorAgentId;
	private String superiorAgtPro;
	private Date acrTermDte;
	private Integer hindexCmpEffDte;
	private String lastName;
	private String firstName;
	private String corporateName;
	private Timestamp acrTimeStamp;
	private Timestamp hindexTimeStamp;
	private String contractType;
	private String subordinateInd;

	/**
	 * Creates a new HieruplModelImpl object.
	 */
	public HieruplModelImpl()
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
	 * Creates a new HieruplModelImpl object as a clone of the specified model.
	 * 
	 * @param model
	 *        the model object to copy.
	 */
	public HieruplModelImpl(HieruplModel model)
	{
		taskKey = model.getTaskKey();
		companyCode = model.getCompanyCode();
		hierarchyLevel = model.getHierarchyLevel();
		agentId = model.getAgentId();
		agentProfile = model.getAgentProfile();
		superiorAgentId = model.getSuperiorAgentId();
		superiorAgtPro = model.getSuperiorAgtPro();
		acrTermDte = model.getAcrTermDte();
		hindexCmpEffDte = model.getHindexCmpEffDte();
		lastName = model.getLastName();
		firstName = model.getFirstName();
		corporateName = model.getCorporateName();
		acrTimeStamp = model.getAcrTimeStamp();
		hindexTimeStamp = model.getHindexTimeStamp();
		contractType = model.getContractType();
		subordinateInd = model.getSubordinateInd();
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
	 * Sets a new value to the hierarchyLevel property.
	 * 
	 * @param value
	 *        New value for hierarchyLevel property.
	 * @see #getHierarchyLevel
	 */
	public void setHierarchyLevel(Integer value)
	{
		this.hierarchyLevel = value;
	}

	/**
	 * Returns the current value of the hierarchyLevel property.
	 * #renderdoc(pcolumnName: HIERARCHY_LEVEL columnType: INTEGER precision: 2
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: hierarchyLevel modelColumnType: Integer modelColumnSize:
	 * 4 sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the hierarchyLevel property.
	 * @see #setHierarchyLevel
	 */
	public Integer getHierarchyLevel()
	{
		return this.hierarchyLevel;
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
	 * Sets a new value to the superiorAgentId property.
	 * 
	 * @param value
	 *        New value for superiorAgentId property.
	 * @see #getSuperiorAgentId
	 */
	public void setSuperiorAgentId(String value)
	{
		this.superiorAgentId = value;
	}

	/**
	 * Returns the current value of the superiorAgentId property.
	 * #renderdoc(pcolumnName: SUPERIOR_AGENT_ID columnType: CHAR precision: 10
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: superiorAgentId modelColumnType: String modelColumnSize:
	 * 10 sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the superiorAgentId property.
	 * @see #setSuperiorAgentId
	 */
	public String getSuperiorAgentId()
	{
		return this.superiorAgentId;
	}

	/**
	 * Sets a new value to the superiorAgtPro property.
	 * 
	 * @param value
	 *        New value for superiorAgtPro property.
	 * @see #getSuperiorAgtPro
	 */
	public void setSuperiorAgtPro(String value)
	{
		this.superiorAgtPro = value;
	}

	/**
	 * Returns the current value of the superiorAgtPro property.
	 * #renderdoc(pcolumnName: SUPERIOR_AGT_PRO columnType: CHAR precision: 3
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: superiorAgtPro modelColumnType: String modelColumnSize:
	 * 3 sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the superiorAgtPro property.
	 * @see #setSuperiorAgtPro
	 */
	public String getSuperiorAgtPro()
	{
		return this.superiorAgtPro;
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
	 * Sets a new value to the hindexCmpEffDte property.
	 * 
	 * @param value
	 *        New value for hindexCmpEffDte property.
	 * @see #getHindexCmpEffDte
	 */
	public void setHindexCmpEffDte(Integer value)
	{
		this.hindexCmpEffDte = value;
	}

	/**
	 * Returns the current value of the hindexCmpEffDte property.
	 * 
	 * @return The value of the hindexCmpEffDte property.
	 * @see #setHindexCmpEffDte
	 */
	public Integer getHindexCmpEffDte()
	{
		return this.hindexCmpEffDte;
	}

	/**
	 * Sets a new value to the lastName property.
	 * 
	 * @param value
	 *        New value for lastName property.
	 * @see #getLastName
	 */
	public void setLastName(String value)
	{
		this.lastName = value;
	}

	/**
	 * Returns the current value of the lastName property.
	 * #renderdoc(pcolumnName: LAST_NAME columnType: CHAR precision: 35 scale: 0
	 * isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: lastName modelColumnType: String modelColumnSize: 35
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the lastName property.
	 * @see #setLastName
	 */
	public String getLastName()
	{
		return this.lastName;
	}

	/**
	 * Sets a new value to the firstName property.
	 * 
	 * @param value
	 *        New value for firstName property.
	 * @see #getFirstName
	 */
	public void setFirstName(String value)
	{
		this.firstName = value;
	}

	/**
	 * Returns the current value of the firstName property.
	 * #renderdoc(pcolumnName: FIRST_NAME columnType: CHAR precision: 25 scale:
	 * 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: firstName modelColumnType: String modelColumnSize: 25
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the firstName property.
	 * @see #setFirstName
	 */
	public String getFirstName()
	{
		return this.firstName;
	}

	/**
	 * Sets a new value to the corporateName property.
	 * 
	 * @param value
	 *        New value for corporateName property.
	 * @see #getCorporateName
	 */
	public void setCorporateName(String value)
	{
		this.corporateName = value;
	}

	/**
	 * Returns the current value of the corporateName property.
	 * #renderdoc(pcolumnName: CORPORATE_NAME columnType: CHAR precision: 80
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: corporateName modelColumnType: String modelColumnSize:
	 * 80 sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the corporateName property.
	 * @see #setCorporateName
	 */
	public String getCorporateName()
	{
		return this.corporateName;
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
	 * Sets a new value to the contractType property.
	 * 
	 * @param value
	 *        New value for contractType property.
	 * @see #getContractType
	 */
	public void setContractType(String value)
	{
		this.contractType = value;
	}

	/**
	 * Returns the current value of the contractType property.
	 * #renderdoc(pcolumnName: CONTRACT_TYPE columnType: CHAR precision: 6
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: contractType modelColumnType: String modelColumnSize: 6
	 * sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the contractType property.
	 * @see #setContractType
	 */
	public String getContractType()
	{
		return this.contractType;
	}

	/**
	 * Sets a new value to the subordinateInd property.
	 * 
	 * @param value
	 *        New value for subordinateInd property.
	 * @see #getSubordinateInd
	 */
	public void setSubordinateInd(String value)
	{
		this.subordinateInd = value;
	}

	/**
	 * Returns the current value of the subordinateInd property.
	 * #renderdoc(pcolumnName: SUBORDINATE_IND columnType: CHAR precision: 1
	 * scale: 0 isPrimaryKey: false isNullable: false isAutoIncremented: false
	 * modelColumnName: subordinateInd modelColumnType: String modelColumnSize:
	 * 1 sortIndex: -1 inputOutputType: 0)
	 * 
	 * @return The value of the subordinateInd property.
	 * @see #setSubordinateInd
	 */
	public String getSubordinateInd()
	{
		return this.subordinateInd;
	}

	/**
	 * @return A shallow copy of this instance of HieruplModel.
	 */
	@Override
	public HieruplModel clone()
	{
		HieruplModel clonedInstance = null;

		try
		{
			clonedInstance = (HieruplModel) super.clone();
		}
		catch (CloneNotSupportedException e)
		{
			// CloneNotSupportedException will never occur, because this class
			// implements Cloneable.
		}

		return clonedInstance;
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
		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\nhierarchyLevel: ");
		buf.append(hierarchyLevel);
		buf.append("\nagentId: ");
		buf.append(agentId);
		buf.append("\nagentProfile: ");
		buf.append(agentProfile);
		buf.append("\nsuperiorAgentId: ");
		buf.append(superiorAgentId);
		buf.append("\nsuperiorAgtPro: ");
		buf.append(superiorAgtPro);
		buf.append("\nacrTermDte: ");
		buf.append(acrTermDte);
		buf.append("\nhindexCmpEffDte: ");
		buf.append(hindexCmpEffDte);
		buf.append("\nlastName: ");
		buf.append(lastName);
		buf.append("\nfirstName: ");
		buf.append(firstName);
		buf.append("\ncorporateName: ");
		buf.append(corporateName);
		buf.append("\nacrTimeStamp: ");
		buf.append(acrTimeStamp);
		buf.append("\nhindexTimeStamp: ");
		buf.append(hindexTimeStamp);
		buf.append("\ncontractType: ");
		buf.append(contractType);
		buf.append("\nsubordinateInd: ");
		buf.append(subordinateInd);
		return buf.toString();
	}
}
