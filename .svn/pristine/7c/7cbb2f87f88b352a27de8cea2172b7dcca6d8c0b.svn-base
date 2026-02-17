package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the MPRFC table.
**/
public class PcrxrefModelImpl
	extends BaseBusinessObject
	implements PcrxrefModel
{
	private String agentID ;
	private String polNumber;
	private Date polEffDate;
	private Date appSignedDate;
	private String insuredLastName;
	private String issueState;
	private String residentState;
// SHK 08/31/2011
	private String companyCode;
// SHK 08/31/2011


	/**
	   Creates a new PcrxrefModelImpl object.
	**/
	public PcrxrefModelImpl()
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
	   Creates a new PcrxrefModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public PcrxrefModelImpl(PcrxrefModel model)
	{
	 agentID = model.getAgentID();
	 polNumber = model.getPolNumber();
	 polEffDate = model.getPolEffDate();
	 appSignedDate = model.getAppSignedDate();
	 insuredLastName = model.getInsuredLastName();
	 issueState = model.getIssueState();
	 residentState = model.getResidentState();
	}
	
	/**
	 *  Sets a new value to the polNumber property.
	 *  @param value New value for polNumber property.
	 *  @see #getAgentID
	 */
	public void setAgentID(String value)
	{
		this.agentID = value ;
	}

	/**
	 *  Returns the current value of the AgentID property.
     *
     *
	 *  @return The value of the AgentID property.
	 *  @see #setAgentID
	 */
@MetaData (size=10)
	public String getAgentID()
	{
		return this.agentID ;
	}

	/**
	 *  Sets a new value to the polNumber property.
	 *  @param value New value for polNumber property.
	 *  @see #getPolNumber
	 */
	public void setPolNumber(String value)
	{
		this.polNumber = value ;
	}

	/**
	 *  Returns the current value of the polNumber property.
     *
     *
	 *  @return The value of the polNumber property.
	 *  @see #setPolNumber
	 */
@MetaData (size=10)
	public String getPolNumber()
	{
		return this.polNumber ;
	}

	/**
	 *  Sets a new value to the polEffDate property.
	 *  @param value New value for polEffDate property.
	 *  @see #getPolEffDate
	 */
	public void setPolEffDate(Date value)
	{
		this.polEffDate = value ;
	}

	/**
	 *  Returns the current value of the polEffDate property.
     *
     *
	 *  @return The value of the polEffDate property.
	 *  @see #setPolEffDate
	 */
@MetaData (size=8)
	public Date getPolEffDate()
	{
		return this.polEffDate;
	}

	/**
	 *  Sets a new value to the appSignedDate property.
	 *  @param value New value for appSignedDate property.
	 *  @see #getAppSignedDate
	 */
	public void setAppSignedDate(Date value)
	{
		this.appSignedDate = value ;
	}

	/**
	 *  Returns the current value of the appSignedDate property.
     *
     *
	 *  @return The value of the appSignedDate property.
	 *  @see #setAppSignedDate
	 */
@MetaData (size=8)
	public Date getAppSignedDate()
	{
		return this.appSignedDate;
	}

	/**
	 *  Sets a new value to the insuredLastName property.
	 *  @param value New value for insuredLastName property.
	 *  @see #getinsuredLastName
	 */
	public void setInsuredLastName(String value)
	{
		this.insuredLastName = value ;
	}

	/**
	 *  Returns the current value of the insuredLastName property.
     *
     *
	 *  @return The value of the insuredLastName property.
	 *  @see #setInsuredLastName
	 */
@MetaData (size=15)
	public String getInsuredLastName()
	{
		return this.insuredLastName;
	}

	/**
	 *  Sets a new value to the issueState property.
	 *  @param value New value for issueState property.
	 *  @see #getIssueState
	 */
	public void setIssueState(String value)
	{
		this.issueState = value ;
	}

	/**
	 *  Returns the current value of the issueState property.
     *
     *
	 *  @return The value of the issueState property.
	 *  @see #setIssueState
	 */
@MetaData (size=15)
	public String getIssueState()
	{
		return this.issueState;
	}
		/**
	 *  Sets a new value to the residentState property.
	 *  @param value New value for residentState property.
	 *  @see #getResidentState
	 */
	public void setResidentState(String value)
	{
		this.residentState = value;
	}

	/**
	 *  Returns the current value of the residentState property.
     *
     *
	 *  @return The value of the residentState property.
	 *  @see #setResidentState
	 */
@MetaData (size=15)
	public String getResidentState()
	{
		return this.residentState;
	}

	/**
	   Dumps model class to a string.
    **/
    //public String toString()
    //{
       /* StringBuffer buf = new StringBuffer();
		buf.append("\polNumber: ");
        buf.append(polNumber);
		buf.append("\polEffDate: ");
        buf.append(polEffDate);
		buf.append("\appSignedDate: ");
        buf.append(appSignedDate);
		buf.append("\insuredLastName: ");
        buf.append(insuredLastName);
        buf.append("\issueState: ");
        buf.append(issueState);
		buf.append("\residentState: ");
        buf.append(residentState);
        return buf.toString();*/
    //}
    /**
	 *  Sets a new value to the sexCode property.
	 *	@param value New value for sexCode property.
	 *  @see #getSexCode
	 */
//SHK 08/31/2011
	public void setCompanyCode(String value) {
		this.companyCode = value;
	}
	public String getCompanyCode() {
		return this.companyCode;
	}
//SHK 08/31/2011
}

