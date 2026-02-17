package com.csc.fsg.life.webapp.pplus.policy;

import java.util.*;
import java.text.DecimalFormat;
import javax.faces.component.*;
import javax.faces.component.html.*;
import javax.faces.event.ValueChangeEvent;
import javax.faces.event.ActionEvent;
import javax.faces.model.*;

import org.apache.myfaces.custom.datascroller.HtmlDataScroller;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects
import com.csc.fsg.life.pplus.policy.bo.RoleInfo;
import com.csc.fsg.life.pplus.policy.bo.RoleTest;
import com.csc.fsg.life.pplus.policy.bo.RoleTestRoleInfo;
import com.csc.fsg.life.pplus.arch.bo.ActiveSgnAgents;



// business services
import com.csc.fsg.life.pplus.arch.service.SigningAgentsService;

/**
 * Basic backing bean for the SigningAgents event.
 */
public class SigningAgentsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.signing.agents";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ActiveSgnAgents Business Object. */
	protected ActiveSgnAgents activeSgnAgents;
	
	/** RoleTest Business Object. */
	protected RoleTest roleTest;
	
	/** RoleInfo Business Object. */
	protected RoleInfo roleInfo;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property zeroField. */
	protected String zeroField;

	/** Non-Business Object field for property recordsType. */
	protected String recordsType;

	/** Non-Business Object field for property sgnAgents. */
	protected String sgnAgents;

	/** Non-Business Object field for property accessDate. */
	protected Date accessDate;

	/** Non-Business Object field for property planLevelAgent. */
	protected boolean planLevelAgent;

	/** Non-Business Object field for property segment. */
	protected String segment;

	/** Non-Business Object field for property changeEffDate. */
	protected Date changeEffDate;

	/** Non-Business Object field for property replaceHierarchy1. */
	protected boolean replaceHierarchy1;

	/** Non-Business Object field for property agentName1. */
	protected String agentName1;

	/** Non-Business Object field for property replaceHierarchy2. */
	protected boolean replaceHierarchy2;

	/** Non-Business Object field for property agentName2. */
	protected String agentName2;

	/** Non-Business Object field for property replaceHierarchy3. */
	protected boolean replaceHierarchy3;

	/** Non-Business Object field for property agentName3. */
	protected String agentName3;

	/** Non-Business Object field for property replaceHierarchy4. */
	protected boolean replaceHierarchy4;

	/** Non-Business Object field for property agentName4. */
	protected String agentName4;

	/** Non-Business Object field for property replaceHierarchy5. */
	protected boolean replaceHierarchy5;

	/** Non-Business Object field for property agentName5. */
	protected String agentName5;

	/** Non-Business Object field for property replaceHierarchy6. */
	protected boolean replaceHierarchy6;

	/** Non-Business Object field for property agentName6. */
	protected String agentName6;

	/** Non-Business Object field for property replaceHierarchy7. */
	protected boolean replaceHierarchy7;

	/** Non-Business Object field for property agentName7. */
	protected String agentName7;

	/** Non-Business Object field for property replaceHierarchy8. */
	protected boolean replaceHierarchy8;

	/** Non-Business Object field for property agentName8. */
	protected String agentName8;

	/** Non-Business Object field for property replaceHierarchy9. */
	protected boolean replaceHierarchy9;

	/** Non-Business Object field for property agentName9. */
	protected String agentName9;

	/** Non-Business Object field for property replaceHierarchy10. */
	protected boolean replaceHierarchy10;

	/** Non-Business Object field for property agentName10. */
	protected String agentName10;

	/** Non-Business Object field for property commission1stTot. */
	protected Double commission1stTot;

	/** Non-Business Object field for property commissionRnlTot. */
	protected Double commissionRnlTot;

	/** Non-Business Object field for property production1stTot. */
	protected Double production1stTot;

	/** Non-Business Object field for property productionRnlTot. */
	protected Double productionRnlTot;


	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		
		activeSgnAgents = (ActiveSgnAgents)initObject(activeSgnAgents, ActiveSgnAgents.class);
		roleTest = (RoleTest)initObject(roleTest, RoleTest.class);
		roleInfo = (RoleInfo)initObject(roleInfo, RoleInfo.class);

		
		// Presentation only default values
		recordsType = SelectHelper.getDefaultValue(getUserContext(), "SigningAgentOptions");
		segment = SelectHelper.getDefaultValue(getUserContext(), "ReplacementInd");
		setInitialized(true);	
	}

	/**
	 * Gets the SigningAgentsService business service.
	 * @return The service.
	 */
	public SigningAgentsService getSigningAgentsService()
	{
		return (SigningAgentsService)getService("signingAgentsService");
	}

	/**
	 * Returns the ActiveSgnAgents business object.
	 * @return the ActiveSgnAgents business object.
	 * @see #setActiveSgnAgents
	 */
	public ActiveSgnAgents getActiveSgnAgents()
	{
		return activeSgnAgents;
	}
	
	/**
	 * Sets the ActiveSgnAgents business object.
	 * @param activeSgnAgents the new value for the ActiveSgnAgents business object.
	 * @see #getActiveSgnAgents
	 */
	public void setActiveSgnAgents(ActiveSgnAgents activeSgnAgents)
	{
		this.activeSgnAgents = activeSgnAgents;
	}

	/**
	 * Returns the RoleTest business object.
	 * @return the RoleTest business object.
	 * @see #setRoleTest
	 */
	public RoleTest getRoleTest()
	{
		return roleTest;
	}
	
	/**
	 * Sets the RoleTest business object.
	 * @param roleTest the new value for the RoleTest business object.
	 * @see #getRoleTest
	 */
	public void setRoleTest(RoleTest roleTest)
	{
		this.roleTest = roleTest;
	}

	/**
	 * Returns the RoleInfo business object.
	 * @return the RoleInfo business object.
	 * @see #setRoleInfo
	 */
	public RoleInfo getRoleInfo()
	{
		return roleInfo;
	}
	
	/**
	 * Sets the RoleInfo business object.
	 * @param roleInfo the new value for the RoleInfo business object.
	 * @see #getRoleInfo
	 */
	public void setRoleInfo(RoleInfo roleInfo)
	{
		this.roleInfo = roleInfo;
	}

	/**
	 * Returns the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Operation presentation only field.
	 * @see #setOperation
	 */
	public String getOperation()
	{
		return operation;
	}
		
	/**
	 * Sets the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Operation presentation only field.
	 * @see #getOperation
	 */
	public void setOperation(String value)
	{
		operation = value;
	}

	/**
	 * Returns the ZeroField presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZeroField presentation only field.
	 * @see #setZeroField
	 */
	public String getZeroField()
	{
		return zeroField;
	}
		
	/**
	 * Sets the ZeroField presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZeroField presentation only field.
	 * @see #getZeroField
	 */
	public void setZeroField(String value)
	{
		zeroField = value;
	}

	/**
	 * Returns the RecordsType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RecordsType presentation only field.
	 * @see #setRecordsType
	 */
	public String getRecordsType()
	{
		return recordsType;
	}
		
	/**
	 * Sets the RecordsType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RecordsType presentation only field.
	 * @see #getRecordsType
	 */
	public void setRecordsType(String value)
	{
		recordsType = value;
	}

	/**
	 * Returns the SgnAgents presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SgnAgents presentation only field.
	 * @see #setSgnAgents
	 */
	public String getSgnAgents()
	{
		return sgnAgents;
	}
		
	/**
	 * Sets the SgnAgents presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SgnAgents presentation only field.
	 * @see #getSgnAgents
	 */
	public void setSgnAgents(String value)
	{
		sgnAgents = value;
	}

	/**
	 * Returns the AccessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccessDate presentation only field.
	 * @see #setAccessDate
	 */
	public Date getAccessDate()
	{
		return accessDate;
	}
		
	/**
	 * Sets the AccessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccessDate presentation only field.
	 * @see #getAccessDate
	 */
	public void setAccessDate(Date value)
	{
		accessDate = value;
	}

	/**
	 * Returns the PlanLevelAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanLevelAgent presentation only field.
	 * @see #setPlanLevelAgent
	 */
	public boolean getPlanLevelAgent()
	{
		return planLevelAgent;
	}
		
	/**
	 * Sets the PlanLevelAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanLevelAgent presentation only field.
	 * @see #getPlanLevelAgent
	 */
	public void setPlanLevelAgent(boolean value)
	{
		planLevelAgent = value;
	}

	/**
	 * Returns the Segment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Segment presentation only field.
	 * @see #setSegment
	 */
	public String getSegment()
	{
		return segment;
	}
		
	/**
	 * Sets the Segment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Segment presentation only field.
	 * @see #getSegment
	 */
	public void setSegment(String value)
	{
		segment = value;
	}

	/**
	 * Returns the ChangeEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChangeEffDate presentation only field.
	 * @see #setChangeEffDate
	 */
	public Date getChangeEffDate()
	{
		return changeEffDate;
	}
		
	/**
	 * Sets the ChangeEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChangeEffDate presentation only field.
	 * @see #getChangeEffDate
	 */
	public void setChangeEffDate(Date value)
	{
		changeEffDate = value;
	}

	/**
	 * Returns the ReplaceHierarchy1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy1 presentation only field.
	 * @see #setReplaceHierarchy1
	 */
	public boolean getReplaceHierarchy1()
	{
		return replaceHierarchy1;
	}
		
	/**
	 * Sets the ReplaceHierarchy1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy1 presentation only field.
	 * @see #getReplaceHierarchy1
	 */
	public void setReplaceHierarchy1(boolean value)
	{
		replaceHierarchy1 = value;
	}

	/**
	 * Returns the AgentName1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName1 presentation only field.
	 * @see #setAgentName1
	 */
	public String getAgentName1()
	{
		return agentName1;
	}
		
	/**
	 * Sets the AgentName1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName1 presentation only field.
	 * @see #getAgentName1
	 */
	public void setAgentName1(String value)
	{
		agentName1 = value;
	}

	/**
	 * Returns the ReplaceHierarchy2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy2 presentation only field.
	 * @see #setReplaceHierarchy2
	 */
	public boolean getReplaceHierarchy2()
	{
		return replaceHierarchy2;
	}
		
	/**
	 * Sets the ReplaceHierarchy2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy2 presentation only field.
	 * @see #getReplaceHierarchy2
	 */
	public void setReplaceHierarchy2(boolean value)
	{
		replaceHierarchy2 = value;
	}

	/**
	 * Returns the AgentName2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName2 presentation only field.
	 * @see #setAgentName2
	 */
	public String getAgentName2()
	{
		return agentName2;
	}
		
	/**
	 * Sets the AgentName2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName2 presentation only field.
	 * @see #getAgentName2
	 */
	public void setAgentName2(String value)
	{
		agentName2 = value;
	}

	/**
	 * Returns the ReplaceHierarchy3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy3 presentation only field.
	 * @see #setReplaceHierarchy3
	 */
	public boolean getReplaceHierarchy3()
	{
		return replaceHierarchy3;
	}
		
	/**
	 * Sets the ReplaceHierarchy3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy3 presentation only field.
	 * @see #getReplaceHierarchy3
	 */
	public void setReplaceHierarchy3(boolean value)
	{
		replaceHierarchy3 = value;
	}

	/**
	 * Returns the AgentName3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName3 presentation only field.
	 * @see #setAgentName3
	 */
	public String getAgentName3()
	{
		return agentName3;
	}
		
	/**
	 * Sets the AgentName3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName3 presentation only field.
	 * @see #getAgentName3
	 */
	public void setAgentName3(String value)
	{
		agentName3 = value;
	}

	/**
	 * Returns the ReplaceHierarchy4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy4 presentation only field.
	 * @see #setReplaceHierarchy4
	 */
	public boolean getReplaceHierarchy4()
	{
		return replaceHierarchy4;
	}
		
	/**
	 * Sets the ReplaceHierarchy4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy4 presentation only field.
	 * @see #getReplaceHierarchy4
	 */
	public void setReplaceHierarchy4(boolean value)
	{
		replaceHierarchy4 = value;
	}

	/**
	 * Returns the AgentName4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName4 presentation only field.
	 * @see #setAgentName4
	 */
	public String getAgentName4()
	{
		return agentName4;
	}
		
	/**
	 * Sets the AgentName4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName4 presentation only field.
	 * @see #getAgentName4
	 */
	public void setAgentName4(String value)
	{
		agentName4 = value;
	}

	/**
	 * Returns the ReplaceHierarchy5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy5 presentation only field.
	 * @see #setReplaceHierarchy5
	 */
	public boolean getReplaceHierarchy5()
	{
		return replaceHierarchy5;
	}
		
	/**
	 * Sets the ReplaceHierarchy5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy5 presentation only field.
	 * @see #getReplaceHierarchy5
	 */
	public void setReplaceHierarchy5(boolean value)
	{
		replaceHierarchy5 = value;
	}

	/**
	 * Returns the AgentName5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName5 presentation only field.
	 * @see #setAgentName5
	 */
	public String getAgentName5()
	{
		return agentName5;
	}
		
	/**
	 * Sets the AgentName5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName5 presentation only field.
	 * @see #getAgentName5
	 */
	public void setAgentName5(String value)
	{
		agentName5 = value;
	}

	/**
	 * Returns the ReplaceHierarchy6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy6 presentation only field.
	 * @see #setReplaceHierarchy6
	 */
	public boolean getReplaceHierarchy6()
	{
		return replaceHierarchy6;
	}
		
	/**
	 * Sets the ReplaceHierarchy6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy6 presentation only field.
	 * @see #getReplaceHierarchy6
	 */
	public void setReplaceHierarchy6(boolean value)
	{
		replaceHierarchy6 = value;
	}

	/**
	 * Returns the AgentName6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName6 presentation only field.
	 * @see #setAgentName6
	 */
	public String getAgentName6()
	{
		return agentName6;
	}
		
	/**
	 * Sets the AgentName6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName6 presentation only field.
	 * @see #getAgentName6
	 */
	public void setAgentName6(String value)
	{
		agentName6 = value;
	}

	/**
	 * Returns the ReplaceHierarchy7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy7 presentation only field.
	 * @see #setReplaceHierarchy7
	 */
	public boolean getReplaceHierarchy7()
	{
		return replaceHierarchy7;
	}
		
	/**
	 * Sets the ReplaceHierarchy7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy7 presentation only field.
	 * @see #getReplaceHierarchy7
	 */
	public void setReplaceHierarchy7(boolean value)
	{
		replaceHierarchy7 = value;
	}

	/**
	 * Returns the AgentName7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName7 presentation only field.
	 * @see #setAgentName7
	 */
	public String getAgentName7()
	{
		return agentName7;
	}
		
	/**
	 * Sets the AgentName7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName7 presentation only field.
	 * @see #getAgentName7
	 */
	public void setAgentName7(String value)
	{
		agentName7 = value;
	}

	/**
	 * Returns the ReplaceHierarchy8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy8 presentation only field.
	 * @see #setReplaceHierarchy8
	 */
	public boolean getReplaceHierarchy8()
	{
		return replaceHierarchy8;
	}
		
	/**
	 * Sets the ReplaceHierarchy8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy8 presentation only field.
	 * @see #getReplaceHierarchy8
	 */
	public void setReplaceHierarchy8(boolean value)
	{
		replaceHierarchy8 = value;
	}

	/**
	 * Returns the AgentName8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName8 presentation only field.
	 * @see #setAgentName8
	 */
	public String getAgentName8()
	{
		return agentName8;
	}
		
	/**
	 * Sets the AgentName8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName8 presentation only field.
	 * @see #getAgentName8
	 */
	public void setAgentName8(String value)
	{
		agentName8 = value;
	}

	/**
	 * Returns the ReplaceHierarchy9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy9 presentation only field.
	 * @see #setReplaceHierarchy9
	 */
	public boolean getReplaceHierarchy9()
	{
		return replaceHierarchy9;
	}
		
	/**
	 * Sets the ReplaceHierarchy9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy9 presentation only field.
	 * @see #getReplaceHierarchy9
	 */
	public void setReplaceHierarchy9(boolean value)
	{
		replaceHierarchy9 = value;
	}

	/**
	 * Returns the AgentName9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName9 presentation only field.
	 * @see #setAgentName9
	 */
	public String getAgentName9()
	{
		return agentName9;
	}
		
	/**
	 * Sets the AgentName9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName9 presentation only field.
	 * @see #getAgentName9
	 */
	public void setAgentName9(String value)
	{
		agentName9 = value;
	}

	/**
	 * Returns the ReplaceHierarchy10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy10 presentation only field.
	 * @see #setReplaceHierarchy10
	 */
	public boolean getReplaceHierarchy10()
	{
		return replaceHierarchy10;
	}
		
	/**
	 * Sets the ReplaceHierarchy10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy10 presentation only field.
	 * @see #getReplaceHierarchy10
	 */
	public void setReplaceHierarchy10(boolean value)
	{
		replaceHierarchy10 = value;
	}

	/**
	 * Returns the AgentName10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName10 presentation only field.
	 * @see #setAgentName10
	 */
	public String getAgentName10()
	{
		return agentName10;
	}
		
	/**
	 * Sets the AgentName10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName10 presentation only field.
	 * @see #getAgentName10
	 */
	public void setAgentName10(String value)
	{
		agentName10 = value;
	}

	/**
	 * Returns the Commission1stTot presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Commission1stTot presentation only field.
	 * @see #setCommission1stTot
	 */
	public Double getCommission1stTot()
	{
		return commission1stTot;
	}
		
	/**
	 * Sets the Commission1stTot presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Commission1stTot presentation only field.
	 * @see #getCommission1stTot
	 */
	public void setCommission1stTot(Double value)
	{
		commission1stTot = value;
	}

	/**
	 * Returns the CommissionRnlTot presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionRnlTot presentation only field.
	 * @see #setCommissionRnlTot
	 */
	public Double getCommissionRnlTot()
	{
		return commissionRnlTot;
	}
		
	/**
	 * Sets the CommissionRnlTot presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionRnlTot presentation only field.
	 * @see #getCommissionRnlTot
	 */
	public void setCommissionRnlTot(Double value)
	{
		commissionRnlTot = value;
	}

	/**
	 * Returns the Production1stTot presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Production1stTot presentation only field.
	 * @see #setProduction1stTot
	 */
	public Double getProduction1stTot()
	{
		return production1stTot;
	}
		
	/**
	 * Sets the Production1stTot presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Production1stTot presentation only field.
	 * @see #getProduction1stTot
	 */
	public void setProduction1stTot(Double value)
	{
		production1stTot = value;
	}

	/**
	 * Returns the ProductionRnlTot presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductionRnlTot presentation only field.
	 * @see #setProductionRnlTot
	 */
	public Double getProductionRnlTot()
	{
		return productionRnlTot;
	}
		
	/**
	 * Sets the ProductionRnlTot presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductionRnlTot presentation only field.
	 * @see #getProductionRnlTot
	 */
	public void setProductionRnlTot(Double value)
	{
		productionRnlTot = value;
	}



	/**
	 * Selected rows for activeSgnAgents table.
	 */
	private String activeSgnAgentsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ActiveSgnAgents table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setActiveSgnAgentsSelectedRows
	 */
	public String getActiveSgnAgentsSelectedRows()
	{
		return activeSgnAgentsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void activeSgnAgentsClearSelectedRows(ActionEvent e)	
	{
		activeSgnAgentsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ActiveSgnAgents table. 
	 * @param value the new selected rows.
	 * @see #getActiveSgnAgentsSelectedRows
	 */
	public void setActiveSgnAgentsSelectedRows(String value)
	{
		activeSgnAgentsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table activeSgnAgents.
	 * @return the selected object from table activeSgnAgents.
	 */
	protected ActiveSgnAgents getActiveSgnAgentsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getActiveSgnAgentsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ActiveSgnAgents)activeSgnAgentsTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for activeSgnAgents table.
	 */
	protected SortHelper activeSgnAgentsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ActiveSgnAgents table.
	 * @return the SortHelper object for the ActiveSgnAgents table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getActiveSgnAgentsSorter()
	{
		return activeSgnAgentsSorter;
	}
	
	/**
	 * Data model for activeSgnAgents table.
	 */
	protected List activeSgnAgentsTableModel = null;

    /**
	 * Returns the data model for the activeSgnAgents table.
	 * @return the data model for the activeSgnAgents table.
	 */
	public List getActiveSgnAgentsTableModel()
	{	
		List valuesBO = getActiveSgnAgents().getActiveSgnAgents();

		// Build a new list so sorting doesn't affect business object.
		activeSgnAgentsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			activeSgnAgentsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		activeSgnAgentsSorter.sort(activeSgnAgentsTableModel);

		return activeSgnAgentsTableModel;
	}
	


	/**
	 * Selected rows for roleTestRoleInfo table.
	 */
	private String roleTestRoleInfoSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the RoleTestRoleInfo table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setRoleTestRoleInfoSelectedRows
	 */
	public String getRoleTestRoleInfoSelectedRows()
	{
		return roleTestRoleInfoSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void roleTestRoleInfoClearSelectedRows(ActionEvent e)	
	{
		roleTestRoleInfoSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the RoleTestRoleInfo table. 
	 * @param value the new selected rows.
	 * @see #getRoleTestRoleInfoSelectedRows
	 */
	public void setRoleTestRoleInfoSelectedRows(String value)
	{
		roleTestRoleInfoSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table roleTestRoleInfo.
	 * @return the selected object from table roleTestRoleInfo.
	 */
	protected RoleTestRoleInfo getRoleTestRoleInfoSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getRoleTestRoleInfoSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (RoleTestRoleInfo)roleTestRoleInfoTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for roleTestRoleInfo table.
	 */
	protected SortHelper roleTestRoleInfoSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the RoleTestRoleInfo table.
	 * @return the SortHelper object for the RoleTestRoleInfo table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getRoleTestRoleInfoSorter()
	{
		return roleTestRoleInfoSorter;
	}
	
	/**
	 * Data model for roleTestRoleInfo table.
	 */
	protected List roleTestRoleInfoTableModel = null;

    /**
	 * Returns the data model for the roleTestRoleInfo table.
	 * @return the data model for the roleTestRoleInfo table.
	 */
	public List getRoleTestRoleInfoTableModel()
	{	
		List valuesBO = getRoleTest().getRoleTestRoleInfo();

		// Build a new list so sorting doesn't affect business object.
		roleTestRoleInfoTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			roleTestRoleInfoTableModel.add(valuesBO.get(i));
		}

		// Sort list
		roleTestRoleInfoSorter.sort(roleTestRoleInfoTableModel);

		return roleTestRoleInfoTableModel;
	}
	

	/**
	 * Build list of choices for recordsType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRecordsTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SigningAgentOptions");
	}
	

	/**
	 * Build list of choices for sgnAgents.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSgnAgentsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for roleInfoRoleCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRoleInfoRoleCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRoleInfo(), "roleCode", getRoleInfo().getRoleCode());
	}
	

	/**
	 * Build list of choices for segment.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSegmentOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ReplacementInd");
	}
	

	/**
	 * Build list of choices for roleInfoTermReasonCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRoleInfoTermReasonCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getRoleInfo(), "termReasonCode", getRoleInfo().getTermReasonCode());
	}
	


	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	
    

    /**
	 * Returns the functional identifier used for security for this event.
	 * @return the functional identifier used for security for this event.
	 */
	public String getFunctionalIdentifier()
	{
		return functionalIdentifier;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	public String getBusinessEventType()
	{
		return businessEventType;
	}
	
}