package com.csc.fsg.life.webapp.pplus.producer;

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
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAddService;

/**
 * Basic backing bean for the ProducerAdd event.
 */
public class ProducerAddBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** AgentPersonalAgentPlan Business Object. */
	protected AgentPersonalAgentPlan agentPersonalAgentPlan;
	
	/** Non-Business Object field for property hasContracts. */
	protected boolean hasContracts;

	/** Non-Business Object field for property masterInd. */
	protected String masterInd;

	/** Non-Business Object field for property templateId. */
	protected String templateId;

	/** Non-Business Object field for property templateName. */
	protected String templateName;

	/** Non-Business Object field for property ssnVerifyInd. */
	protected boolean ssnVerifyInd;

	/** Non-Business Object field for property payInfoFlag. */
	protected String payInfoFlag;

	/** Non-Business Object field for property payNameCodeErr. */
	protected String payNameCodeErr;

	/** Non-Business Object field for property savedTaxId. */
	protected String savedTaxId;

	/** Non-Business Object field for property savedTaxSuffix. */
	protected String savedTaxSuffix;

	/** Non-Business Object field for property doNotMail. */
	protected boolean doNotMail;

	/** Non-Business Object field for property maximumAdvanceBalance. */
	protected Double maximumAdvanceBalance;

	/** Non-Business Object field for property advanceInterestRateCode. */
	protected String advanceInterestRateCode;

	/** Non-Business Object field for property netCommissionInd. */
	protected boolean netCommissionInd;

	/** Non-Business Object field for property protectedCommissionLimit. */
	protected Double protectedCommissionLimit;

	/** Non-Business Object field for property holdCode. */
	protected String holdCode;

	/** Non-Business Object field for property employeeInd. */
	protected boolean employeeInd;

	/** Non-Business Object field for property statementIndicator. */
	protected String statementIndicator;

	/** Non-Business Object field for property originalCompany. */
	protected String originalCompany;

	/** Non-Business Object field for property nationalProducerNumber. */
	protected String nationalProducerNumber;

	/** Non-Business Object field for property entityId. */
	protected String entityId;

	/** Non-Business Object field for property paymentMethod. */
	protected String paymentMethod;

	/** Non-Business Object field for property statementMethod. */
	protected String statementMethod;

	/** Non-Business Object field for property frequencyCode. */
	protected String frequencyCode;

	/** Non-Business Object field for property accountType. */
	protected String accountType;

	/** Non-Business Object field for property payAddressCode. */
	protected String payAddressCode;

	/** Non-Business Object field for property commOptionOperation. */
	protected String commOptionOperation;

	/** Non-Business Object field for property commOptionsDisplayMode. */
	protected String commOptionsDisplayMode;

	/** Non-Business Object field for property planCode. */
	protected String planCode;

	/** Non-Business Object field for property commissionOptInd1. */
	protected boolean commissionOptInd1;

	/** Non-Business Object field for property commissionOptInd2. */
	protected boolean commissionOptInd2;

	/** Non-Business Object field for property commissionOptInd3. */
	protected boolean commissionOptInd3;

	/** Non-Business Object field for property commissionOptInd4. */
	protected boolean commissionOptInd4;

	/** Non-Business Object field for property commissionOptInd5. */
	protected boolean commissionOptInd5;

	/** Non-Business Object field for property commissionOptInd6. */
	protected boolean commissionOptInd6;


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
		
		agentPersonal = (AgentPersonal)initObject(agentPersonal, AgentPersonal.class);
		agentPersonalAgentPlan = (AgentPersonalAgentPlan)initObject(agentPersonalAgentPlan, AgentPersonalAgentPlan.class);

		
		// Presentation only default values
		advanceInterestRateCode = SelectHelper.getDefaultValue(getUserContext(), "InterestRateCode");
		holdCode = SelectHelper.getDefaultValue(getUserContext(), "HoldCode");
		statementIndicator = SelectHelper.getDefaultValue(getUserContext(), "StatementIndicator");
		originalCompany = SelectHelper.getDefaultValue(getUserContext(), "OriginalCompany");
		paymentMethod = SelectHelper.getDefaultValue(getUserContext(), "PaymentMethod");
		statementMethod = SelectHelper.getDefaultValue(getUserContext(), "StatementMethod");
		frequencyCode = SelectHelper.getDefaultValue(getUserContext(), "FrequencyCode");
		accountType = SelectHelper.getDefaultValue(getUserContext(), "AccountType");
		payAddressCode = SelectHelper.getDefaultValue(getUserContext(), "PayAddressCode");
		planCode = SelectHelper.getDefaultValue(getUserContext(), "PlanCode");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerAddService business service.
	 * @return The service.
	 */
	public ProducerAddService getProducerAddService()
	{
		return (ProducerAddService)getService("producerAddService");
	}

	/**
	 * Returns the AgentPersonal business object.
	 * @return the AgentPersonal business object.
	 * @see #setAgentPersonal
	 */
	public AgentPersonal getAgentPersonal()
	{
		return agentPersonal;
	}
	
	/**
	 * Sets the AgentPersonal business object.
	 * @param agentPersonal the new value for the AgentPersonal business object.
	 * @see #getAgentPersonal
	 */
	public void setAgentPersonal(AgentPersonal agentPersonal)
	{
		this.agentPersonal = agentPersonal;
	}

	/**
	 * Returns the AgentPersonalAgentPlan business object.
	 * @return the AgentPersonalAgentPlan business object.
	 * @see #setAgentPersonalAgentPlan
	 */
	public AgentPersonalAgentPlan getAgentPersonalAgentPlan()
	{
		return agentPersonalAgentPlan;
	}
	
	/**
	 * Sets the AgentPersonalAgentPlan business object.
	 * @param agentPersonalAgentPlan the new value for the AgentPersonalAgentPlan business object.
	 * @see #getAgentPersonalAgentPlan
	 */
	public void setAgentPersonalAgentPlan(AgentPersonalAgentPlan agentPersonalAgentPlan)
	{
		this.agentPersonalAgentPlan = agentPersonalAgentPlan;
	}

	/**
	 * Returns the HasContracts presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HasContracts presentation only field.
	 * @see #setHasContracts
	 */
	public boolean getHasContracts()
	{
		return hasContracts;
	}
		
	/**
	 * Sets the HasContracts presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HasContracts presentation only field.
	 * @see #getHasContracts
	 */
	public void setHasContracts(boolean value)
	{
		hasContracts = value;
	}

	/**
	 * Returns the MasterInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MasterInd presentation only field.
	 * @see #setMasterInd
	 */
	public String getMasterInd()
	{
		return masterInd;
	}
		
	/**
	 * Sets the MasterInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MasterInd presentation only field.
	 * @see #getMasterInd
	 */
	public void setMasterInd(String value)
	{
		masterInd = value;
	}

	/**
	 * Returns the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateId presentation only field.
	 * @see #setTemplateId
	 */
	public String getTemplateId()
	{
		return templateId;
	}
		
	/**
	 * Sets the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateId presentation only field.
	 * @see #getTemplateId
	 */
	public void setTemplateId(String value)
	{
		templateId = value;
	}

	/**
	 * Returns the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateName presentation only field.
	 * @see #setTemplateName
	 */
	public String getTemplateName()
	{
		return templateName;
	}
		
	/**
	 * Sets the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateName presentation only field.
	 * @see #getTemplateName
	 */
	public void setTemplateName(String value)
	{
		templateName = value;
	}

	/**
	 * Returns the SsnVerifyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SsnVerifyInd presentation only field.
	 * @see #setSsnVerifyInd
	 */
	public boolean getSsnVerifyInd()
	{
		return ssnVerifyInd;
	}
		
	/**
	 * Sets the SsnVerifyInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SsnVerifyInd presentation only field.
	 * @see #getSsnVerifyInd
	 */
	public void setSsnVerifyInd(boolean value)
	{
		ssnVerifyInd = value;
	}

	/**
	 * Returns the PayInfoFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayInfoFlag presentation only field.
	 * @see #setPayInfoFlag
	 */
	public String getPayInfoFlag()
	{
		return payInfoFlag;
	}
		
	/**
	 * Sets the PayInfoFlag presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayInfoFlag presentation only field.
	 * @see #getPayInfoFlag
	 */
	public void setPayInfoFlag(String value)
	{
		payInfoFlag = value;
	}

	/**
	 * Returns the PayNameCodeErr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayNameCodeErr presentation only field.
	 * @see #setPayNameCodeErr
	 */
	public String getPayNameCodeErr()
	{
		return payNameCodeErr;
	}
		
	/**
	 * Sets the PayNameCodeErr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayNameCodeErr presentation only field.
	 * @see #getPayNameCodeErr
	 */
	public void setPayNameCodeErr(String value)
	{
		payNameCodeErr = value;
	}

	/**
	 * Returns the SavedTaxId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavedTaxId presentation only field.
	 * @see #setSavedTaxId
	 */
	public String getSavedTaxId()
	{
		return savedTaxId;
	}
		
	/**
	 * Sets the SavedTaxId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavedTaxId presentation only field.
	 * @see #getSavedTaxId
	 */
	public void setSavedTaxId(String value)
	{
		savedTaxId = value;
	}

	/**
	 * Returns the SavedTaxSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavedTaxSuffix presentation only field.
	 * @see #setSavedTaxSuffix
	 */
	public String getSavedTaxSuffix()
	{
		return savedTaxSuffix;
	}
		
	/**
	 * Sets the SavedTaxSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavedTaxSuffix presentation only field.
	 * @see #getSavedTaxSuffix
	 */
	public void setSavedTaxSuffix(String value)
	{
		savedTaxSuffix = value;
	}

	/**
	 * Returns the DoNotMail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DoNotMail presentation only field.
	 * @see #setDoNotMail
	 */
	public boolean getDoNotMail()
	{
		return doNotMail;
	}
		
	/**
	 * Sets the DoNotMail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DoNotMail presentation only field.
	 * @see #getDoNotMail
	 */
	public void setDoNotMail(boolean value)
	{
		doNotMail = value;
	}

	/**
	 * Returns the MaximumAdvanceBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MaximumAdvanceBalance presentation only field.
	 * @see #setMaximumAdvanceBalance
	 */
	public Double getMaximumAdvanceBalance()
	{
		return maximumAdvanceBalance;
	}
		
	/**
	 * Sets the MaximumAdvanceBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MaximumAdvanceBalance presentation only field.
	 * @see #getMaximumAdvanceBalance
	 */
	public void setMaximumAdvanceBalance(Double value)
	{
		maximumAdvanceBalance = value;
	}

	/**
	 * Returns the AdvanceInterestRateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceInterestRateCode presentation only field.
	 * @see #setAdvanceInterestRateCode
	 */
	public String getAdvanceInterestRateCode()
	{
		return advanceInterestRateCode;
	}
		
	/**
	 * Sets the AdvanceInterestRateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceInterestRateCode presentation only field.
	 * @see #getAdvanceInterestRateCode
	 */
	public void setAdvanceInterestRateCode(String value)
	{
		advanceInterestRateCode = value;
	}

	/**
	 * Returns the NetCommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NetCommissionInd presentation only field.
	 * @see #setNetCommissionInd
	 */
	public boolean getNetCommissionInd()
	{
		return netCommissionInd;
	}
		
	/**
	 * Sets the NetCommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NetCommissionInd presentation only field.
	 * @see #getNetCommissionInd
	 */
	public void setNetCommissionInd(boolean value)
	{
		netCommissionInd = value;
	}

	/**
	 * Returns the ProtectedCommissionLimit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProtectedCommissionLimit presentation only field.
	 * @see #setProtectedCommissionLimit
	 */
	public Double getProtectedCommissionLimit()
	{
		return protectedCommissionLimit;
	}
		
	/**
	 * Sets the ProtectedCommissionLimit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProtectedCommissionLimit presentation only field.
	 * @see #getProtectedCommissionLimit
	 */
	public void setProtectedCommissionLimit(Double value)
	{
		protectedCommissionLimit = value;
	}

	/**
	 * Returns the HoldCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HoldCode presentation only field.
	 * @see #setHoldCode
	 */
	public String getHoldCode()
	{
		return holdCode;
	}
		
	/**
	 * Sets the HoldCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HoldCode presentation only field.
	 * @see #getHoldCode
	 */
	public void setHoldCode(String value)
	{
		holdCode = value;
	}

	/**
	 * Returns the EmployeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EmployeeInd presentation only field.
	 * @see #setEmployeeInd
	 */
	public boolean getEmployeeInd()
	{
		return employeeInd;
	}
		
	/**
	 * Sets the EmployeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EmployeeInd presentation only field.
	 * @see #getEmployeeInd
	 */
	public void setEmployeeInd(boolean value)
	{
		employeeInd = value;
	}

	/**
	 * Returns the StatementIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatementIndicator presentation only field.
	 * @see #setStatementIndicator
	 */
	public String getStatementIndicator()
	{
		return statementIndicator;
	}
		
	/**
	 * Sets the StatementIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatementIndicator presentation only field.
	 * @see #getStatementIndicator
	 */
	public void setStatementIndicator(String value)
	{
		statementIndicator = value;
	}

	/**
	 * Returns the OriginalCompany presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginalCompany presentation only field.
	 * @see #setOriginalCompany
	 */
	public String getOriginalCompany()
	{
		return originalCompany;
	}
		
	/**
	 * Sets the OriginalCompany presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginalCompany presentation only field.
	 * @see #getOriginalCompany
	 */
	public void setOriginalCompany(String value)
	{
		originalCompany = value;
	}

	/**
	 * Returns the NationalProducerNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NationalProducerNumber presentation only field.
	 * @see #setNationalProducerNumber
	 */
	public String getNationalProducerNumber()
	{
		return nationalProducerNumber;
	}
		
	/**
	 * Sets the NationalProducerNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NationalProducerNumber presentation only field.
	 * @see #getNationalProducerNumber
	 */
	public void setNationalProducerNumber(String value)
	{
		nationalProducerNumber = value;
	}

	/**
	 * Returns the EntityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EntityId presentation only field.
	 * @see #setEntityId
	 */
	public String getEntityId()
	{
		return entityId;
	}
		
	/**
	 * Sets the EntityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EntityId presentation only field.
	 * @see #getEntityId
	 */
	public void setEntityId(String value)
	{
		entityId = value;
	}

	/**
	 * Returns the PaymentMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaymentMethod presentation only field.
	 * @see #setPaymentMethod
	 */
	public String getPaymentMethod()
	{
		return paymentMethod;
	}
		
	/**
	 * Sets the PaymentMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaymentMethod presentation only field.
	 * @see #getPaymentMethod
	 */
	public void setPaymentMethod(String value)
	{
		paymentMethod = value;
	}

	/**
	 * Returns the StatementMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatementMethod presentation only field.
	 * @see #setStatementMethod
	 */
	public String getStatementMethod()
	{
		return statementMethod;
	}
		
	/**
	 * Sets the StatementMethod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatementMethod presentation only field.
	 * @see #getStatementMethod
	 */
	public void setStatementMethod(String value)
	{
		statementMethod = value;
	}

	/**
	 * Returns the FrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FrequencyCode presentation only field.
	 * @see #setFrequencyCode
	 */
	public String getFrequencyCode()
	{
		return frequencyCode;
	}
		
	/**
	 * Sets the FrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FrequencyCode presentation only field.
	 * @see #getFrequencyCode
	 */
	public void setFrequencyCode(String value)
	{
		frequencyCode = value;
	}

	/**
	 * Returns the AccountType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountType presentation only field.
	 * @see #setAccountType
	 */
	public String getAccountType()
	{
		return accountType;
	}
		
	/**
	 * Sets the AccountType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountType presentation only field.
	 * @see #getAccountType
	 */
	public void setAccountType(String value)
	{
		accountType = value;
	}

	/**
	 * Returns the PayAddressCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayAddressCode presentation only field.
	 * @see #setPayAddressCode
	 */
	public String getPayAddressCode()
	{
		return payAddressCode;
	}
		
	/**
	 * Sets the PayAddressCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayAddressCode presentation only field.
	 * @see #getPayAddressCode
	 */
	public void setPayAddressCode(String value)
	{
		payAddressCode = value;
	}

	/**
	 * Returns the CommOptionOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommOptionOperation presentation only field.
	 * @see #setCommOptionOperation
	 */
	public String getCommOptionOperation()
	{
		return commOptionOperation;
	}
		
	/**
	 * Sets the CommOptionOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommOptionOperation presentation only field.
	 * @see #getCommOptionOperation
	 */
	public void setCommOptionOperation(String value)
	{
		commOptionOperation = value;
	}

	/**
	 * Returns the CommOptionsDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommOptionsDisplayMode presentation only field.
	 * @see #setCommOptionsDisplayMode
	 */
	public String getCommOptionsDisplayMode()
	{
		return commOptionsDisplayMode;
	}
		
	/**
	 * Sets the CommOptionsDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommOptionsDisplayMode presentation only field.
	 * @see #getCommOptionsDisplayMode
	 */
	public void setCommOptionsDisplayMode(String value)
	{
		commOptionsDisplayMode = value;
	}

	/**
	 * Returns the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanCode presentation only field.
	 * @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return planCode;
	}
		
	/**
	 * Sets the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanCode presentation only field.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value)
	{
		planCode = value;
	}

	/**
	 * Returns the CommissionOptInd1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd1 presentation only field.
	 * @see #setCommissionOptInd1
	 */
	public boolean getCommissionOptInd1()
	{
		return commissionOptInd1;
	}
		
	/**
	 * Sets the CommissionOptInd1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd1 presentation only field.
	 * @see #getCommissionOptInd1
	 */
	public void setCommissionOptInd1(boolean value)
	{
		commissionOptInd1 = value;
	}

	/**
	 * Returns the CommissionOptInd2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd2 presentation only field.
	 * @see #setCommissionOptInd2
	 */
	public boolean getCommissionOptInd2()
	{
		return commissionOptInd2;
	}
		
	/**
	 * Sets the CommissionOptInd2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd2 presentation only field.
	 * @see #getCommissionOptInd2
	 */
	public void setCommissionOptInd2(boolean value)
	{
		commissionOptInd2 = value;
	}

	/**
	 * Returns the CommissionOptInd3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd3 presentation only field.
	 * @see #setCommissionOptInd3
	 */
	public boolean getCommissionOptInd3()
	{
		return commissionOptInd3;
	}
		
	/**
	 * Sets the CommissionOptInd3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd3 presentation only field.
	 * @see #getCommissionOptInd3
	 */
	public void setCommissionOptInd3(boolean value)
	{
		commissionOptInd3 = value;
	}

	/**
	 * Returns the CommissionOptInd4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd4 presentation only field.
	 * @see #setCommissionOptInd4
	 */
	public boolean getCommissionOptInd4()
	{
		return commissionOptInd4;
	}
		
	/**
	 * Sets the CommissionOptInd4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd4 presentation only field.
	 * @see #getCommissionOptInd4
	 */
	public void setCommissionOptInd4(boolean value)
	{
		commissionOptInd4 = value;
	}

	/**
	 * Returns the CommissionOptInd5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd5 presentation only field.
	 * @see #setCommissionOptInd5
	 */
	public boolean getCommissionOptInd5()
	{
		return commissionOptInd5;
	}
		
	/**
	 * Sets the CommissionOptInd5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd5 presentation only field.
	 * @see #getCommissionOptInd5
	 */
	public void setCommissionOptInd5(boolean value)
	{
		commissionOptInd5 = value;
	}

	/**
	 * Returns the CommissionOptInd6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptInd6 presentation only field.
	 * @see #setCommissionOptInd6
	 */
	public boolean getCommissionOptInd6()
	{
		return commissionOptInd6;
	}
		
	/**
	 * Sets the CommissionOptInd6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptInd6 presentation only field.
	 * @see #getCommissionOptInd6
	 */
	public void setCommissionOptInd6(boolean value)
	{
		commissionOptInd6 = value;
	}



	/**
	 * Selected rows for agentPersonalAgentPlan table.
	 */
	private String agentPersonalAgentPlanSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalAgentPlan table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalAgentPlanSelectedRows
	 */
	public String getAgentPersonalAgentPlanSelectedRows()
	{
		return agentPersonalAgentPlanSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalAgentPlanClearSelectedRows(ActionEvent e)	
	{
		agentPersonalAgentPlanSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalAgentPlan table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalAgentPlanSelectedRows
	 */
	public void setAgentPersonalAgentPlanSelectedRows(String value)
	{
		agentPersonalAgentPlanSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalAgentPlan.
	 * @return the selected object from table agentPersonalAgentPlan.
	 */
	protected AgentPersonalAgentPlan getAgentPersonalAgentPlanSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalAgentPlanSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalAgentPlan)agentPersonalAgentPlanTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for agentPersonalAgentPlan table.
	 */
	protected SortHelper agentPersonalAgentPlanSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalAgentPlan table.
	 * @return the SortHelper object for the AgentPersonalAgentPlan table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalAgentPlanSorter()
	{
		return agentPersonalAgentPlanSorter;
	}
	
	/**
	 * Data model for agentPersonalAgentPlan table.
	 */
	protected List agentPersonalAgentPlanTableModel = null;

    /**
	 * Returns the data model for the agentPersonalAgentPlan table.
	 * @return the data model for the agentPersonalAgentPlan table.
	 */
	public List getAgentPersonalAgentPlanTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalAgentPlan();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalAgentPlanTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalAgentPlanTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalAgentPlanSorter.sort(agentPersonalAgentPlanTableModel);

		return agentPersonalAgentPlanTableModel;
	}
	

	/**
	 * Build list of choices for agentPersonalSexCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalSexCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "sexCode", getAgentPersonal().getSexCode());
	}
	

	/**
	 * Build list of choices for agentPersonalMprPayNameCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalMprPayNameCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "mprPayNameCode", getAgentPersonal().getMprPayNameCode());
	}
	

	/**
	 * Build list of choices for agentPersonalAgentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "agentType", getAgentPersonal().getAgentType());
	}
	

	/**
	 * Build list of choices for agentPersonalRegionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalRegionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "regionCode", getAgentPersonal().getRegionCode());
	}
	

	/**
	 * Build list of choices for agentPersonalStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "stateCode", getAgentPersonal().getStateCode());
	}
	

	/**
	 * Build list of choices for agentPersonalCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonal(), "countryCode", getAgentPersonal().getCountryCode());
	}
	

	/**
	 * Build list of choices for agentPersonalAdvanceInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAdvanceInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "InterestRateCode");
	}
	

	/**
	 * Build list of choices for agentPersonalHoldCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalHoldCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "HoldCode");
	}
	

	/**
	 * Build list of choices for statementIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatementIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatementIndicator");
	}
	

	/**
	 * Build list of choices for originalCompany.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOriginalCompanyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "OriginalCompany");
	}
	

	/**
	 * Build list of choices for paymentMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PaymentMethod");
	}
	

	/**
	 * Build list of choices for statementMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatementMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatementMethod");
	}
	

	/**
	 * Build list of choices for frequencyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFrequencyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "FrequencyCode");
	}
	

	/**
	 * Build list of choices for accountType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAccountTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AccountType");
	}
	

	/**
	 * Build list of choices for payAddressCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayAddressCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PayAddressCode");
	}
	

	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd1");
	}
	

	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd2");
	}
	

	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd3.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd3Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd3");
	}
	

	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd4.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd4Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd4");
	}
	

	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd5.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd5Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd5");
	}
	

	/**
	 * Build list of choices for agentPersonalAgentPersonalAgentPlanCommissionOptInd6.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPersonalAgentPlanCommissionOptInd6Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AgentPersonalAgentPlan.class, "commissionOptInd6");
	}
	

	/**
	 * Build list of choices for agentPersonalAgentPlanPlanCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalAgentPlanPlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PlanCode");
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