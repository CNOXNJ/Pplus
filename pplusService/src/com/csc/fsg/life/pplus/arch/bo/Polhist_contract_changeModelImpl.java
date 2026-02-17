package com.csc.fsg.life.pplus.arch.bo;

import java.util.*;
import java.sql.Timestamp;
import java.sql.Time;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.context.UserContext;


/**'
   Data transfer class that represents data in the POLHIST_CONTRACT_CHANGE table.
**/
public class Polhist_contract_changeModelImpl 
	extends BaseBusinessObject
	implements Polhist_contract_changeModel
{

	private String companyCode;
	private String policyNumber;
	private Integer fileCode;
	private String lineOfBusinessCode;
	private String marketGroupCode;
	private String servicingAgencyCode;
	private String servicingAgent;
	private String servicingAgentProfile;
	private String issueState;
	private String qualificationCode;
	private String groupIndCode;
	private String pensionCode;
	private String participationCode;
	private Integer cpmCounter;
	private String residentState;
	private String issueCounty;
	private String statutoryCompanyCode;
	private Integer numberOfLives;
	private String insuredLastName;
	private String nameChangeSw;

	/**
	   Creates a new Polhist_contract_changeModelImpl object.
	**/
	public Polhist_contract_changeModelImpl()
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
	   Creates a new Polhist_contract_changeModelImpl object as a clone of the specified model.
	   @param model the model object to copy.
	**/
	public Polhist_contract_changeModelImpl(Polhist_contract_changeModel model)
	{
		companyCode = model.getCompanyCode();
		policyNumber = model.getPolicyNumber();
		fileCode = model.getFileCode();
		lineOfBusinessCode = model.getLineOfBusinessCode();
		marketGroupCode = model.getMarketGroupCode();
		servicingAgencyCode = model.getServicingAgencyCode();
		servicingAgent = model.getServicingAgent();
		servicingAgentProfile = model.getServicingAgentProfile();
		issueState = model.getIssueState();
		qualificationCode = model.getQualificationCode();
		groupIndCode = model.getGroupIndCode();
		pensionCode = model.getPensionCode();
		participationCode = model.getParticipationCode();
		cpmCounter = model.getCpmCounter();
		residentState = model.getResidentState();
		issueCounty = model.getIssueCounty();
		statutoryCompanyCode = model.getStatutoryCompanyCode();
		numberOfLives = model.getNumberOfLives();
		insuredLastName = model.getInsuredLastName();
		nameChangeSw = model.getNameChangeSw();
	}

	/**
	 *  Sets a new value to the companyCode property.
	 *	@param value New value for companyCode property.
	 *  @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		this.companyCode = value;
	}

	/**
	 *  Returns the current value of the companyCode property.
#renderdoc($columnData)
	 *	@return The value of the companyCode property.
	 *  @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return this.companyCode;
	}	
	
	/**
	 *  Sets a new value to the policyNumber property.
	 *	@param value New value for policyNumber property.
	 *  @see #getPolicyNumber
	 */
	public void setPolicyNumber(String value)
	{
		this.policyNumber = value;
	}

	/**
	 *  Returns the current value of the policyNumber property.
#renderdoc($columnData)
	 *	@return The value of the policyNumber property.
	 *  @see #setPolicyNumber
	 */
	public String getPolicyNumber()
	{
		return this.policyNumber;
	}	
	
	/**
	 *  Sets a new value to the fileCode property.
	 *	@param value New value for fileCode property.
	 *  @see #getFileCode
	 */
	public void setFileCode(Integer value)
	{
		this.fileCode = value;
	}

	/**
	 *  Returns the current value of the fileCode property.
#renderdoc($columnData)
	 *	@return The value of the fileCode property.
	 *  @see #setFileCode
	 */
	public Integer getFileCode()
	{
		return this.fileCode;
	}	
	
	/**
	 *  Sets a new value to the lineOfBusinessCode property.
	 *	@param value New value for lineOfBusinessCode property.
	 *  @see #getLineOfBusinessCode
	 */
	public void setLineOfBusinessCode(String value)
	{
		this.lineOfBusinessCode = value;
	}

	/**
	 *  Returns the current value of the lineOfBusinessCode property.
#renderdoc($columnData)
	 *	@return The value of the lineOfBusinessCode property.
	 *  @see #setLineOfBusinessCode
	 */
	public String getLineOfBusinessCode()
	{
		return this.lineOfBusinessCode;
	}	
	
	/**
	 *  Sets a new value to the marketGroupCode property.
	 *	@param value New value for marketGroupCode property.
	 *  @see #getMarketGroupCode
	 */
	public void setMarketGroupCode(String value)
	{
		this.marketGroupCode = value;
	}

	/**
	 *  Returns the current value of the marketGroupCode property.
#renderdoc($columnData)
	 *	@return The value of the marketGroupCode property.
	 *  @see #setMarketGroupCode
	 */
	public String getMarketGroupCode()
	{
		return this.marketGroupCode;
	}	
	
	/**
	 *  Sets a new value to the servicingAgencyCode property.
	 *	@param value New value for servicingAgencyCode property.
	 *  @see #getServicingAgencyCode
	 */
	public void setServicingAgencyCode(String value)
	{
		this.servicingAgencyCode = value;
	}

	/**
	 *  Returns the current value of the servicingAgencyCode property.
#renderdoc($columnData)
	 *	@return The value of the servicingAgencyCode property.
	 *  @see #setServicingAgencyCode
	 */
	public String getServicingAgencyCode()
	{
		return this.servicingAgencyCode;
	}	
	
	/**
	 *  Sets a new value to the servicingAgent property.
	 *	@param value New value for servicingAgent property.
	 *  @see #getServicingAgent
	 */
	public void setServicingAgent(String value)
	{
		this.servicingAgent = value;
	}

	/**
	 *  Returns the current value of the servicingAgent property.
#renderdoc($columnData)
	 *	@return The value of the servicingAgent property.
	 *  @see #setServicingAgent
	 */
	public String getServicingAgent()
	{
		return this.servicingAgent;
	}	
	
	/**
	 *  Sets a new value to the servicingAgentProfile property.
	 *	@param value New value for servicingAgentProfile property.
	 *  @see #getServicingAgentProfile
	 */
	public void setServicingAgentProfile(String value)
	{
		this.servicingAgentProfile = value;
	}

	/**
	 *  Returns the current value of the servicingAgentProfile property.
#renderdoc($columnData)
	 *	@return The value of the servicingAgentProfile property.
	 *  @see #setServicingAgentProfile
	 */
	public String getServicingAgentProfile()
	{
		return this.servicingAgentProfile;
	}	
	
	/**
	 *  Sets a new value to the issueState property.
	 *	@param value New value for issueState property.
	 *  @see #getIssueState
	 */
	public void setIssueState(String value)
	{
		this.issueState = value;
	}

	/**
	 *  Returns the current value of the issueState property.
#renderdoc($columnData)
	 *	@return The value of the issueState property.
	 *  @see #setIssueState
	 */
	public String getIssueState()
	{
		return this.issueState;
	}	
	
	/**
	 *  Sets a new value to the qualificationCode property.
	 *	@param value New value for qualificationCode property.
	 *  @see #getQualificationCode
	 */
	public void setQualificationCode(String value)
	{
		this.qualificationCode = value;
	}

	/**
	 *  Returns the current value of the qualificationCode property.
#renderdoc($columnData)
	 *	@return The value of the qualificationCode property.
	 *  @see #setQualificationCode
	 */
	public String getQualificationCode()
	{
		return this.qualificationCode;
	}	
	
	/**
	 *  Sets a new value to the groupIndCode property.
	 *	@param value New value for groupIndCode property.
	 *  @see #getGroupIndCode
	 */
	public void setGroupIndCode(String value)
	{
		this.groupIndCode = value;
	}

	/**
	 *  Returns the current value of the groupIndCode property.
#renderdoc($columnData)
	 *	@return The value of the groupIndCode property.
	 *  @see #setGroupIndCode
	 */
	public String getGroupIndCode()
	{
		return this.groupIndCode;
	}	
	
	/**
	 *  Sets a new value to the pensionCode property.
	 *	@param value New value for pensionCode property.
	 *  @see #getPensionCode
	 */
	public void setPensionCode(String value)
	{
		this.pensionCode = value;
	}

	/**
	 *  Returns the current value of the pensionCode property.
#renderdoc($columnData)
	 *	@return The value of the pensionCode property.
	 *  @see #setPensionCode
	 */
	public String getPensionCode()
	{
		return this.pensionCode;
	}	
	
	/**
	 *  Sets a new value to the participationCode property.
	 *	@param value New value for participationCode property.
	 *  @see #getParticipationCode
	 */
	public void setParticipationCode(String value)
	{
		this.participationCode = value;
	}

	/**
	 *  Returns the current value of the participationCode property.
#renderdoc($columnData)
	 *	@return The value of the participationCode property.
	 *  @see #setParticipationCode
	 */
	public String getParticipationCode()
	{
		return this.participationCode;
	}	
	
	/**
	 *  Sets a new value to the cpmCounter property.
	 *	@param value New value for cpmCounter property.
	 *  @see #getCpmCounter
	 */
	public void setCpmCounter(Integer value)
	{
		this.cpmCounter = value;
	}

	/**
	 *  Returns the current value of the cpmCounter property.
#renderdoc($columnData)
	 *	@return The value of the cpmCounter property.
	 *  @see #setCpmCounter
	 */
	public Integer getCpmCounter()
	{
		return this.cpmCounter;
	}	
	
	/**
	 *  Sets a new value to the residentState property.
	 *	@param value New value for residentState property.
	 *  @see #getResidentState
	 */
	public void setResidentState(String value)
	{
		this.residentState = value;
	}

	/**
	 *  Returns the current value of the residentState property.
#renderdoc($columnData)
	 *	@return The value of the residentState property.
	 *  @see #setResidentState
	 */
	public String getResidentState()
	{
		return this.residentState;
	}	
	
	/**
	 *  Sets a new value to the issueCounty property.
	 *	@param value New value for issueCounty property.
	 *  @see #getIssueCounty
	 */
	public void setIssueCounty(String value)
	{
		this.issueCounty = value;
	}

	/**
	 *  Returns the current value of the issueCounty property.
#renderdoc($columnData)
	 *	@return The value of the issueCounty property.
	 *  @see #setIssueCounty
	 */
	public String getIssueCounty()
	{
		return this.issueCounty;
	}	
	
	/**
	 *  Sets a new value to the statutoryCompanyCode property.
	 *	@param value New value for statutoryCompanyCode property.
	 *  @see #getStatutoryCompanyCode
	 */
	public void setStatutoryCompanyCode(String value)
	{
		this.statutoryCompanyCode = value;
	}

	/**
	 *  Returns the current value of the statutoryCompanyCode property.
#renderdoc($columnData)
	 *	@return The value of the statutoryCompanyCode property.
	 *  @see #setStatutoryCompanyCode
	 */
	public String getStatutoryCompanyCode()
	{
		return this.statutoryCompanyCode;
	}	
	
	/**
	 *  Sets a new value to the numberOfLives property.
	 *	@param value New value for numberOfLives property.
	 *  @see #getNumberOfLives
	 */
	public void setNumberOfLives(Integer value)
	{
		this.numberOfLives = value;
	}

	/**
	 *  Returns the current value of the numberOfLives property.
#renderdoc($columnData)
	 *	@return The value of the numberOfLives property.
	 *  @see #setNumberOfLives
	 */
	public Integer getNumberOfLives()
	{
		return this.numberOfLives;
	}	
	
	/**
	 *  Sets a new value to the insuredLastName property.
	 *	@param value New value for insuredLastName property.
	 *  @see #getInsuredLastName
	 */
	public void setInsuredLastName(String value)
	{
		this.insuredLastName = value;
	}

	/**
	 *  Returns the current value of the insuredLastName property.
#renderdoc($columnData)
	 *	@return The value of the insuredLastName property.
	 *  @see #setInsuredLastName
	 */
	public String getInsuredLastName()
	{
		return this.insuredLastName;
	}	
	
	/**
	 *  Sets a new value to the nameChangeSw property.
	 *	@param value New value for nameChangeSw property.
	 *  @see #getNameChangeSw
	 */
	public void setNameChangeSw(String value)
	{
		this.nameChangeSw = value;
	}

	/**
	 *  Returns the current value of the nameChangeSw property.
#renderdoc($columnData)
	 *	@return The value of the nameChangeSw property.
	 *  @see #setNameChangeSw
	 */
	public String getNameChangeSw()
	{
		return this.nameChangeSw;
	}	
	

	/**
	   Dumps model class to a string.
    **/
    public String toString()
    {
        StringBuffer buf = new StringBuffer();
		buf.append("\ncompanyCode: ");
        buf.append(companyCode);
		buf.append("\npolicyNumber: ");
        buf.append(policyNumber);
		buf.append("\nfileCode: ");
        buf.append(fileCode);
		buf.append("\nlineOfBusinessCode: ");
        buf.append(lineOfBusinessCode);
		buf.append("\nmarketGroupCode: ");
        buf.append(marketGroupCode);
		buf.append("\nservicingAgencyCode: ");
        buf.append(servicingAgencyCode);
		buf.append("\nservicingAgent: ");
        buf.append(servicingAgent);
		buf.append("\nservicingAgentProfile: ");
        buf.append(servicingAgentProfile);
		buf.append("\nissueState: ");
        buf.append(issueState);
		buf.append("\nqualificationCode: ");
        buf.append(qualificationCode);
		buf.append("\ngroupIndCode: ");
        buf.append(groupIndCode);
		buf.append("\npensionCode: ");
        buf.append(pensionCode);
		buf.append("\nparticipationCode: ");
        buf.append(participationCode);
		buf.append("\ncpmCounter: ");
        buf.append(cpmCounter);
		buf.append("\nresidentState: ");
        buf.append(residentState);
		buf.append("\nissueCounty: ");
        buf.append(issueCounty);
		buf.append("\nstatutoryCompanyCode: ");
        buf.append(statutoryCompanyCode);
		buf.append("\nnumberOfLives: ");
        buf.append(numberOfLives);
		buf.append("\ninsuredLastName: ");
        buf.append(insuredLastName);
		buf.append("\nnameChangeSw: ");
        buf.append(nameChangeSw);
        return buf.toString();
    }
}
