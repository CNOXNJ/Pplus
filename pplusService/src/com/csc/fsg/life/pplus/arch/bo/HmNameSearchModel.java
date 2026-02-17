package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.context.UserContextAware;

/**
 * Data object representing outcome of Hierarchy Management Name Search.
 */
public interface HmNameSearchModel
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
	 * @return Value of the property <em>name</em>.
	 */
	public String getName();

	/**
	 * @param name
	 *        New value of the property <em>name</em>.
	 */
	public void setName(String name);

	/**
	 * @return Value of the property <em>identifier</em>.
	 */
	public String getIdentifier();

	/**
	 * @param identifier
	 *        New value of the property <em>identifier</em>.
	 */
	public void setIdentifier(String identifier);

	/**
	 * @return Value of the property <em>recordType</em>.
	 */
	public String getRecordType();

	/**
	 * @param recordType
	 *        New value of the property <em>recordType</em>.
	 */
	public void setRecordType(String recordType);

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