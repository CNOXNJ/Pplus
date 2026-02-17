package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.common.util.ToStringBuilder;

/**
 * Data object representing outcome of Hierarchy Management Agent ID/Profile
 * Search.
 */
public class HmTaxIdSearchModelImpl
	extends BaseBusinessObject
	implements HmTaxIdSearchModel
{
	private static final long serialVersionUID = 8774832917466234774L;

	private Date effectiveDate;
	private String companyCode;
	private String mstrAgentId;
	private String agentId;
	private String agentProfile;

	/**
	 * Default constructor.
	 */
	public HmTaxIdSearchModelImpl()
	{
		super();
	}

	/**
	 * Copy constructor
	 */
	public HmTaxIdSearchModelImpl(HmTaxIdSearchModel aip)
	{
		super();

		effectiveDate = aip.getEffectiveDate();
		companyCode = aip.getCompanyCode();
		mstrAgentId = aip.getMstrAgentId();
		agentId = aip.getAgentId();
		agentProfile = aip.getAgentProfile();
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
	 * @return Value of the property <em>mstrAgentId</em>.
	 */
	public String getMstrAgentId()
	{
		return this.mstrAgentId;
	}

	/**
	 * @param mstrAgentId
	 *        New value of the property <em>mstrAgentId</em>.
	 */
	public void setMstrAgentId(String mstrAgentId)
	{
		this.mstrAgentId = mstrAgentId;
	}

	/**
	 * @return Value of the property <em>agentId</em>.
	 */
	public String getAgentId()
	{
		return this.agentId;
	}

	/**
	 * @param mstrAgentId
	 *        New value of the property <em>mstrAgentId</em>.
	 */
	public void setAgentId(String agentId)
	{
		this.agentId = agentId;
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
		builder.append("mstrAgentId", mstrAgentId);
		builder.append("agentId", agentId);
		builder.append("agentProfile", agentProfile);
		return builder.toString();
	}
}
