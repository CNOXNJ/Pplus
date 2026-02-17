package com.csc.fsg.life.pplus.arch.bo;

import java.sql.Timestamp;
import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/**
 * Data object representing outcome of Hierarchy Management Downline Search.
 */
public class HmDownlineSearchModelImpl
	extends BaseBusinessObject
	implements HmDownlineSearchModel
{
	private static final long serialVersionUID = -2846402847754302784L;

	private String recordType;
	private String companyCode;
	private String superiorAgentId;
	private String superiorAgtPro;
	private Integer compEffectiveDate;
	private Date terminationDate;
	private Date effectiveDate;
	private String agentId;
	private String agentProfile;
	private Timestamp hindexTimeStamp;
	private String lastName;
	private String firstName;
	private String corporateName;
	private Timestamp acrTimeStamp;
	private Integer hierarchyLevel;
	private Date acrTermDate;
	private String contractTypeCode;

	/**
	 * @return Current value of the property <em>recordType</em>.
	 */
	public String getRecordType()
	{
		return recordType;
	}

	/**
	 * @param recordType
	 *        New value of the property <em>recordType</em>.
	 */
	public void setRecordType(String recordType)
	{
		this.recordType = recordType;
	}

	/**
	 * @return Current value of the property <em>companyCode</em>.
	 */
	public String getCompanyCode()
	{
		return companyCode;
	}

	/**
	 * @param companyCode
	 *        New value of the property <em>companyCode</em>.
	 */
	public void setCompanyCode(String companyCode)
	{
		this.companyCode = companyCode;
	}

	/**
	 * @return Current value of the property <em>superiorAgentId</em>.
	 */
	public String getSuperiorAgentId()
	{
		return superiorAgentId;
	}

	/**
	 * @param superiorAgentId
	 *        New value of the property <em>superiorAgentId</em>.
	 */
	public void setSuperiorAgentId(String superiorAgentId)
	{
		this.superiorAgentId = superiorAgentId;
	}

	/**
	 * @return Current value of the property <em>superiorAgtPro</em>.
	 */
	public String getSuperiorAgtPro()
	{
		return superiorAgtPro;
	}

	/**
	 * @param superiorAgtPro
	 *        New value of the property <em>superiorAgtPro</em>.
	 */
	public void setSuperiorAgtPro(String superiorAgtPro)
	{
		this.superiorAgtPro = superiorAgtPro;
	}

	/**
	 * @return Current value of the property <em>compEffectiveDate</em>.
	 */
	public Integer getCompEffectiveDate()
	{
		return compEffectiveDate;
	}

	/**
	 * @param compEffectiveDate
	 *        New value of the property <em>compEffectiveDate</em>.
	 */
	public void setCompEffectiveDate(Integer compEffectiveDate)
	{
		this.compEffectiveDate = compEffectiveDate;
	}

	/**
	 * @return Current value of the property <em>terminationDate</em>.
	 */
	public Date getTerminationDate()
	{
		return terminationDate;
	}

	/**
	 * @param terminationDate
	 *        New value of the property <em>terminationDate</em>.
	 */
	public void setTerminationDate(Date terminationDate)
	{
		this.terminationDate = terminationDate;
	}

	/**
	 * @return Current value of the property <em>effectiveDate</em>.
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}

	/**
	 * @param effectiveDate
	 *        New value of the property <em>effectiveDate</em>.
	 */
	public void setEffectiveDate(Date effectiveDate)
	{
		this.effectiveDate = effectiveDate;
	}

	/**
	 * @return Current value of the property <em>agentId</em>.
	 */
	public String getAgentId()
	{
		return agentId;
	}

	/**
	 * @param agentId
	 *        New value of the property <em>agentId</em>.
	 */
	public void setAgentId(String agentId)
	{
		this.agentId = agentId;
	}

	/**
	 * @return Current value of the property <em>agentProfile</em>.
	 */
	public String getAgentProfile()
	{
		return agentProfile;
	}

	/**
	 * @param agentProfile
	 *        New value of the property <em>agentProfile</em>.
	 */
	public void setAgentProfile(String agentProfile)
	{
		this.agentProfile = agentProfile;
	}

	/**
	 * @return Current value of the property <em>hindexTimeStamp</em>.
	 */
	public Timestamp getHindexTimeStamp()
	{
		return hindexTimeStamp;
	}

	/**
	 * @param hindexTimeStamp
	 *        New value of the property <em>hindexTimeStamp</em>.
	 */
	public void setHindexTimeStamp(Timestamp hindexTimeStamp)
	{
		this.hindexTimeStamp = hindexTimeStamp;
	}

	/**
	 * @return Current value of the property <em>lastName</em>.
	 */
	public String getLastName()
	{
		return lastName;
	}

	/**
	 * @param lastName
	 *        New value of the property <em>lastName</em>.
	 */
	public void setLastName(String lastName)
	{
		this.lastName = lastName;
	}

	/**
	 * @return Current value of the property <em>firstName</em>.
	 */
	public String getFirstName()
	{
		return firstName;
	}

	/**
	 * @param firstName
	 *        New value of the property <em>firstName</em>.
	 */
	public void setFirstName(String firstName)
	{
		this.firstName = firstName;
	}

	/**
	 * @return Current value of the property <em>corporateName</em>.
	 */
	public String getCorporateName()
	{
		return corporateName;
	}

	/**
	 * @param corporateName
	 *        New value of the property <em>corporateName</em>.
	 */
	public void setCorporateName(String corporateName)
	{
		this.corporateName = corporateName;
	}

	/**
	 * @return Current value of the property <em>acrTimeStamp</em>.
	 */
	public Timestamp getAcrTimeStamp()
	{
		return acrTimeStamp;
	}

	/**
	 * @param acrTimeStamp
	 *        New value of the property <em>acrTimeStamp</em>.
	 */
	public void setAcrTimeStamp(Timestamp acrTimeStamp)
	{
		this.acrTimeStamp = acrTimeStamp;
	}

	/**
	 * @return Current value of the property <em>hierarchyLevel</em>.
	 */
	public Integer getHierarchyLevel()
	{
		return hierarchyLevel;
	}

	/**
	 * @param hierarchyLevel
	 *        New value of the property <em>hierarchyLevel</em>.
	 */
	public void setHierarchyLevel(Integer hierarchyLevel)
	{
		this.hierarchyLevel = hierarchyLevel;
	}

	/**
	 * @return Current value of the property <em>acrTermDate</em>.
	 */
	public Date getAcrTermDate()
	{
		return acrTermDate;
	}

	/**
	 * @param acrTermDate
	 *        New value of the property <em>acrTermDate</em>.
	 */
	public void setAcrTermDate(Date acrTermDate)
	{
		this.acrTermDate = acrTermDate;
	}

	/**
	 * @return Current value of the property <em>contractTypeCode</em>.
	 */
	public String getContractTypeCode()
	{
		return contractTypeCode;
	}

	/**
	 * @param contractTypeCode
	 *        New value of the property <em>contractTypeCode</em>.
	 */
	public void setContractTypeCode(String contractTypeCode)
	{
		this.contractTypeCode = contractTypeCode;
	}
}
