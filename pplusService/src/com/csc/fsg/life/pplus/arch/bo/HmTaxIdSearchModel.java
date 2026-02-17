package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.context.UserContextAware;

/**
 * Data object representing outcome of Hierarchy Management Agent ID/Profile
 * Search.
 */
public interface HmTaxIdSearchModel
	extends UserContextAware
{
	/**
	 * @return Value of the property <em>effectiveDate</em>.
	 */
	public Date getEffectiveDate();

	/**
	 * @param effectiveDate
	 *        New value of the property <em>effectiveDate</em>.
	 */
	public void setEffectiveDate(Date effectiveDate);

	/**
	 * @return Value of the property <em>companyCode</em>.
	 */
	public String getCompanyCode();

	/**
	 * @param companyCode
	 *        New value of the property <em>companyCode</em>.
	 */
	public void setCompanyCode(String companyCode);

	/**
	 * @return Value of the property <em>mstrAgentId</em>.
	 */
	public String getMstrAgentId();

	/**
	 * @param mstrAgentId
	 *        New value of the property <em>mstrAgentId</em>.
	 */
	public void setMstrAgentId(String mstrAgentId);

	/**
	 * @return Value of the property <em>agentId</em>.
	 */
	public String getAgentId();

	/**
	 * @param mstrAgentId
	 *        New value of the property <em>mstrAgentId</em>.
	 */
	public void setAgentId(String agentId);

	/**
	 * @return Value of the property <em>agentProfile</em>.
	 */
	public String getAgentProfile();

	/**
	 * @param agentProfile
	 *        New value of the property <em>agentProfile</em>.
	 */
	public void setAgentProfile(String agentProfile);
}