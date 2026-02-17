package com.csc.fsg.life.webapp.pplus.template;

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
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;




/**
 * Basic backing bean for the ProducerTemplateMaintenance event.
 */
public class ProducerTemplateMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.template.producertemplate";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentTemplate Business Object. */
	protected AgentTemplate agentTemplate;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property paymentMethod. */
	protected String paymentMethod;

	/** Non-Business Object field for property statementMethod. */
	protected String statementMethod;

	/** Non-Business Object field for property frequencyCode. */
	protected String frequencyCode;

	/** Non-Business Object field for property netCommissionInd. */
	protected boolean netCommissionInd;

	/** Non-Business Object field for property employeeInd. */
	protected boolean employeeInd;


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
		
		agentTemplate = (AgentTemplate)initObject(agentTemplate, AgentTemplate.class);

		
		// Presentation only default values
		paymentMethod = SelectHelper.getDefaultValue(getUserContext(), "PaymentMethod");
		statementMethod = SelectHelper.getDefaultValue(getUserContext(), "StatementMethod");
		frequencyCode = SelectHelper.getDefaultValue(getUserContext(), "FrequencyCode");
		setInitialized(true);	
	}


	/**
	 * Returns the AgentTemplate business object.
	 * @return the AgentTemplate business object.
	 * @see #setAgentTemplate
	 */
	public AgentTemplate getAgentTemplate()
	{
		return agentTemplate;
	}
	
	/**
	 * Sets the AgentTemplate business object.
	 * @param agentTemplate the new value for the AgentTemplate business object.
	 * @see #getAgentTemplate
	 */
	public void setAgentTemplate(AgentTemplate agentTemplate)
	{
		this.agentTemplate = agentTemplate;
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
	 * Build list of choices for agentTemplateAgentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateAgentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "agentType", getAgentTemplate().getAgentType());
	}
	

	/**
	 * Build list of choices for agentTemplateRegionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateRegionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "regionCode", getAgentTemplate().getRegionCode());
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
	 * Build list of choices for agentTemplateAdvanceInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateAdvanceInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "advanceInterestRateCode", getAgentTemplate().getAdvanceInterestRateCode());
	}
	

	/**
	 * Build list of choices for agentTemplateHoldCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateHoldCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "holdCode", getAgentTemplate().getHoldCode());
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