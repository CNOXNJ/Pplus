package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

/**
 * Data object representing outcome of Hierarchy Management Entire Hierarchy
 * report.
 */
public class HmReportModelImpl
	extends BaseBusinessObject
	implements HmReportModel
{
	private static final long serialVersionUID = -7746345304947723109L;

	private Long taskKey;
	private Long superiorSeq;
	private String agentId;
	private String agentProfile;
	private String superiorAgentId;
	private String superiorAgtPro;
	private Integer superiorHierLev;
	private Integer hierarchyLevel;
	private String lastName;
	private String firstName;
	private String corporateName;
	private String supLastName;
	private String supFirstName;
	private String supCorporateName;
	private String contractType;
	private String subordAgentId;
	private String subordAgentPro;
	private Integer subHierLvl;
	private String subLastName;
	private String subFirstName;
	private String subCorpName;
	private String subordinateInd;
	private String subContractType;

	/**
	 * @return Current value of the property <em>taskKey</em>.
	 */
	public Long getTaskKey()
	{
		return taskKey;
	}

	/**
	 * @param taskKey
	 *        New value of the property <em>taskKey</em>.
	 */
	public void setTaskKey(Long taskKey)
	{
		this.taskKey = taskKey;
	}

	/**
	 * @return Current value of the property <em>superiorSeq</em>.
	 */
	public Long getSuperiorSeq()
	{
		return superiorSeq;
	}

	/**
	 * @param superiorSeq
	 *        New value of the property <em>superiorSeq</em>.
	 */
	public void setSuperiorSeq(Long superiorSeq)
	{
		this.superiorSeq = superiorSeq;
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
	 * @return Current value of the property <em>superiorHierLev</em>.
	 */
	public Integer getSuperiorHierLev()
	{
		return superiorHierLev;
	}

	/**
	 * @param superiorHierLev
	 *        New value of the property <em>superiorHierLev</em>.
	 */
	public void setSuperiorHierLev(Integer superiorHierLev)
	{
		this.superiorHierLev = superiorHierLev;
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
	 * @return Current value of the property <em>supLastName</em>.
	 */
	public String getSupLastName()
	{
		return supLastName;
	}

	/**
	 * @param supLastName
	 *        New value of the property <em>supLastName</em>.
	 */
	public void setSupLastName(String supLastName)
	{
		this.supLastName = supLastName;
	}

	/**
	 * @return Current value of the property <em>supFirstName</em>.
	 */
	public String getSupFirstName()
	{
		return supFirstName;
	}

	/**
	 * @param supFirstName
	 *        New value of the property <em>supFirstName</em>.
	 */
	public void setSupFirstName(String supFirstName)
	{
		this.supFirstName = supFirstName;
	}

	/**
	 * @return Current value of the property <em>supCorporateName</em>.
	 */
	public String getSupCorporateName()
	{
		return supCorporateName;
	}

	/**
	 * @param supCorporateName
	 *        New value of the property <em>supCorporateName</em>.
	 */
	public void setSupCorporateName(String supCorporateName)
	{
		this.supCorporateName = supCorporateName;
	}

	/**
	 * @return Current value of the property <em>contractType</em>.
	 */
	public String getContractType()
	{
		return contractType;
	}

	/**
	 * @param contractType
	 *        New value of the property <em>contractType</em>.
	 */
	public void setContractType(String contractType)
	{
		this.contractType = contractType;
	}

	/**
	 * @return Current value of the property <em>subordAgentId</em>.
	 */
	public String getSubordAgentId()
	{
		return subordAgentId;
	}

	/**
	 * @param subordAgentId
	 *        New value of the property <em>subordAgentId</em>.
	 */
	public void setSubordAgentId(String subordAgentId)
	{
		this.subordAgentId = subordAgentId;
	}

	/**
	 * @return Current value of the property <em>subordAgentPro</em>.
	 */
	public String getSubordAgentPro()
	{
		return subordAgentPro;
	}

	/**
	 * @param subordAgentPro
	 *        New value of the property <em>subordAgentPro</em>.
	 */
	public void setSubordAgentPro(String subordAgentPro)
	{
		this.subordAgentPro = subordAgentPro;
	}

	/**
	 * @return Current value of the property <em>subHierLvl</em>.
	 */
	public Integer getSubHierLvl()
	{
		return subHierLvl;
	}

	/**
	 * @param subHierLvl
	 *        New value of the property <em>subHierLvl</em>.
	 */
	public void setSubHierLvl(Integer subHierLvl)
	{
		this.subHierLvl = subHierLvl;
	}

	/**
	 * @return Current value of the property <em>subLastName</em>.
	 */
	public String getSubLastName()
	{
		return subLastName;
	}

	/**
	 * @param subLastName
	 *        New value of the property <em>subLastName</em>.
	 */
	public void setSubLastName(String subLastName)
	{
		this.subLastName = subLastName;
	}

	/**
	 * @return Current value of the property <em>subFirstName</em>.
	 */
	public String getSubFirstName()
	{
		return subFirstName;
	}

	/**
	 * @param subFirstName
	 *        New value of the property <em>subFirstName</em>.
	 */
	public void setSubFirstName(String subFirstName)
	{
		this.subFirstName = subFirstName;
	}

	/**
	 * @return Current value of the property <em>subCorpName</em>.
	 */
	public String getSubCorpName()
	{
		return subCorpName;
	}

	/**
	 * @param subCorpName
	 *        New value of the property <em>subCorpName</em>.
	 */
	public void setSubCorpName(String subCorpName)
	{
		this.subCorpName = subCorpName;
	}

	/**
	 * @return Current value of the property <em>subordinateInd</em>.
	 */
	public String getSubordinateInd()
	{
		return subordinateInd;
	}

	/**
	 * @param subordinateInd
	 *        New value of the property <em>subordinateInd</em>.
	 */
	public void setSubordinateInd(String subordinateInd)
	{
		this.subordinateInd = subordinateInd;
	}

	/**
	 * @return Current value of the property <em>subContractType</em>.
	 */
	public String getSubContractType()
	{
		return subContractType;
	}

	/**
	 * @param subContractType
	 *        New value of the property <em>subContractType</em>.
	 */
	public void setSubContractType(String subContractType)
	{
		this.subContractType = subContractType;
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
		buf.append("\nsuperiorSeq: ");
		buf.append(superiorSeq);
		buf.append("\nagentId: ");
		buf.append(agentId);
		buf.append("\nagentProfile: ");
		buf.append(agentProfile);
		buf.append("\nsuperiorAgentId: ");
		buf.append(superiorAgentId);
		buf.append("\nsuperiorAgtPro: ");
		buf.append(superiorAgtPro);
		buf.append("\nsuperiorHierLev: ");
		buf.append(superiorHierLev);
		buf.append("\nhierarchyLevel: ");
		buf.append(hierarchyLevel);
		buf.append("\nlastName: ");
		buf.append(lastName);
		buf.append("\nfirstName: ");
		buf.append(firstName);
		buf.append("\ncorporateName: ");
		buf.append(corporateName);
		buf.append("\nsupLastName: ");
		buf.append(supLastName);
		buf.append("\nsupFirstName: ");
		buf.append(supFirstName);
		buf.append("\nsupCorporateName: ");
		buf.append(supCorporateName);
		buf.append("\ncontractType: ");
		buf.append(contractType);
		buf.append("\nsubordAgentId: ");
		buf.append(subordAgentId);
		buf.append("\nsubordAgentPro: ");
		buf.append(subordAgentPro);
		buf.append("\nsubHierLvl: ");
		buf.append(subHierLvl);
		buf.append("\nsubLastName: ");
		buf.append(subLastName);
		buf.append("\nsubFirstName: ");
		buf.append(subFirstName);
		buf.append("\nsubCorpName: ");
		buf.append(subCorpName);
		buf.append("\nsubordinateInd: ");
		buf.append(subordinateInd);
		buf.append("\nsubContractType: ");
		buf.append(subContractType);
		return buf.toString();
	}
}
