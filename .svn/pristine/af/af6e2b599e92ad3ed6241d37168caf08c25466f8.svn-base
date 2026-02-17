package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.common.util.ToStringBuilder;

/**
 * Data object representing outcome of Hierarchy Management Name Search.
 */
public class HmNameSearchModelImpl
	extends BaseBusinessObject
	implements HmNameSearchModel
{
	private static final long serialVersionUID = -8409418299022628494L;

	private Date effectiveDate;
	private String companyCode;
	private String name;
	private String identifier;
	private String recordType;
	private String agentProfile;

	/**
	 * Default constructor.
	 */
	public HmNameSearchModelImpl()
	{
		super();
	}

	/**
	 * Copy constructor
	 */
	public HmNameSearchModelImpl(HmNameSearchModel ns)
	{
		super();

		effectiveDate = ns.getEffectiveDate();
		companyCode = ns.getCompanyCode();
		name = ns.getName();
		identifier = ns.getIdentifier();
		recordType = ns.getRecordType();
		agentProfile = ns.getAgentProfile();
	}

	/**
	 * @return Value of the property <em>effectiveDate</em>.
	 */
	public Date getEffectiveDate()
	{
		return this.effectiveDate;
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
	 * @return Value of the property <em>companyCode</em>.
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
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
	 * @return Value of the property <em>name</em>.
	 */
	public String getName()
	{
		return this.name;
	}

	/**
	 * @param name
	 *        New value of the property <em>name</em>.
	 */
	public void setName(String name)
	{
		this.name = name;
	}

	/**
	 * @return Value of the property <em>identifier</em>.
	 */
	public String getIdentifier()
	{
		return this.identifier;
	}

	/**
	 * @param identifier
	 *        New value of the property <em>identifier</em>.
	 */
	public void setIdentifier(String identifier)
	{
		this.identifier = identifier;
	}

	/**
	 * @return Value of the property <em>recordType</em>.
	 */
	public String getRecordType()
	{
		return this.recordType;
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
	 * @return Value of the property <em>agentProfile</em>.
	 */
	public String getAgentProfile()
	{
		return this.agentProfile;
	}

	/**
	 * @param agentProfile
	 *        New value of the property <em>agentProfile</em>.
	 */
	public void setAgentProfile(String agentProfile)
	{
		this.agentProfile = agentProfile;
	}

	@Override
	public String toString()
	{
		ToStringBuilder builder = new ToStringBuilder(this);
		builder.append("effectiveDate", effectiveDate);
		builder.append("companyCode", companyCode);
		builder.append("name", name);
		builder.append("identifier", identifier);
		builder.append("recordType", recordType);
		builder.append("agentProfile", agentProfile);
		return builder.toString();
	}
}