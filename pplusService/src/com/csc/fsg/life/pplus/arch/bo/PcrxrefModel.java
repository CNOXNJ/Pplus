package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContextAware;


/**'
   Data transfer interface that represents data in the MPRFC table.
**/
public interface PcrxrefModel
	extends UserContextAware{
	
	/**
	 *  Sets a new value to the AgentID property.
	 *  @param value New value for AgentID property.
	 *  @see #getAgentID
	 */
	public void setAgentID(String value);

	/**
	 *  Returns the current value of the AgentID property.
     *
     *
	 *  @return The value of the AgentID property.
	 *  @see #setAgentID
	 */
	@MetaData (size=10)
	public String getAgentID();

	/**
	 *  Sets a new value to the polNumber property.
	 *  @param value New value for polNumber property.
	 *  @see #getPolNumber
	 */
	public void setPolNumber(String value);

	/**
	 *  Returns the current value of the polNumber property.
     *
     *
	 *  @return The value of the polNumber property.
	 *  @see #setPolNumber
	 */
	@MetaData (size=10)
	public String getPolNumber();

	/**
	 *  Sets a new value to the polEffDate property.
	 *  @param value New value for polEffDate property.
	 *  @see #getPolEffDate
	 */
	public void setPolEffDate(Date value);

	/**
	 *  Returns the current value of the polEffDate property.
     *
     *
	 *  @return The value of the polEffDate property.
	 *  @see #setPolEffDate
	 */
	@MetaData (size=8)
	public Date getPolEffDate();

	/**
	 *  Sets a new value to the appSignedDate property.
	 *  @param value New value for appSignedDate property.
	 *  @see #getAppSignedDate
	 */
	public void setAppSignedDate(Date value);

	/**
	 *  Returns the current value of the appSignedDate property.
     *
     *
	 *  @return The value of the appSignedDate property.
	 *  @see #setAppSignedDate
	 */
	@MetaData (size=8)
	public Date getAppSignedDate();

	/**
	 *  Sets a new value to the insuredLastName property.
	 *  @param value New value for insuredLastName property.
	 *  @see #getinsuredLastName
	 */
	public void setInsuredLastName(String value);

	/**
	 *  Returns the current value of the insuredLastName property.
     *
     *
	 *  @return The value of the insuredLastName property.
	 *  @see #setInsuredLastName
	 */
	@MetaData (size=15)
	public String getInsuredLastName();

	/**
	 *  Sets a new value to the issueState property.
	 *  @param value New value for issueState property.
	 *  @see #getIssueState
	 */
	public void setIssueState(String value);

	/**
	 *  Returns the current value of the issueState property.
     *
     *
	 *  @return The value of the issueState property.
	 *  @see #setIssueState
	 */
	@MetaData (size=15, avref="StateCode", required=false)
	public String getIssueState();

		/**
	 *  Sets a new value to the residentState property.
	 *  @param value New value for residentState property.
	 *  @see #getResidentState
	 */
	public void setResidentState(String value);

	/**
	 *  Returns the current value of the residentState property.
     *
     *
	 *  @return The value of the residentState property.
	 *  @see #setResidentState
	 */
	@MetaData (size=15, avref="StateCode", required=false)
	public String getResidentState();
// SHK 08/31/2011
	public void setCompanyCode(String value);
	public String getCompanyCode();
// SHK 08/31/2011
}
