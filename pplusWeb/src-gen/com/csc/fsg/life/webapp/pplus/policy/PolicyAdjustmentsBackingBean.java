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
import com.csc.fsg.life.pplus.policy.bo.AgentPolicyCommissionAdjustment;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyAdjustmentsService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyAdjustments event.
 */
public class PolicyAdjustmentsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policyadjustment";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentPolicyCommissionAdjustment Business Object. */
	protected AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment;
	
	/** PolicyHierarchyRecord Business Object. */
	protected PolicyHierarchyRecord policyHierarchyRecord;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property requestedFromHistory. */
	protected String requestedFromHistory;

	/** Non-Business Object field for property producerGroup. */
	protected String producerGroup;

	/** Non-Business Object field for property writingAgentRoleCode. */
	protected String writingAgentRoleCode;

	/** Non-Business Object field for property reversalCode. */
	protected boolean reversalCode;

	/** Non-Business Object field for property agentName. */
	protected String agentName;

	/** Non-Business Object field for property adjustedProducerName. */
	protected String adjustedProducerName;

	/** Non-Business Object field for property commCategoryInd. */
	protected String commCategoryInd;

	/** Non-Business Object field for property journalizationInd. */
	protected boolean journalizationInd;

	/** Non-Business Object field for property reportToStatementInd. */
	protected boolean reportToStatementInd;

	/** Non-Business Object field for property adjEarningsInd. */
	protected boolean adjEarningsInd;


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
		
		agentPolicyCommissionAdjustment = (AgentPolicyCommissionAdjustment)initObject(agentPolicyCommissionAdjustment, AgentPolicyCommissionAdjustment.class);
		policyHierarchyRecord = (PolicyHierarchyRecord)initObject(policyHierarchyRecord, PolicyHierarchyRecord.class);

		
		// Presentation only default values
		commCategoryInd = SelectHelper.getDefaultValue(getUserContext(), "CommissionCategoryOptionCode");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Pending Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Pending Events page. 
	 */
	@Override
	protected boolean isNavigationToPendingEventsSupported()
	{
		return true;
	}
	
	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Error Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Error Events page. 
	 */
	@Override
	protected boolean isNavigationToErrorEventsSupported()
	{
		return true;
	}
	
	/**
	 * Gets the PolicyAdjustmentsService business service.
	 * @return The service.
	 */
	public PolicyAdjustmentsService getPolicyAdjustmentsService()
	{
		return (PolicyAdjustmentsService)getService("policyAdjustmentsService");
	}

	/**
	 * Returns the AgentPolicyCommissionAdjustment business object.
	 * @return the AgentPolicyCommissionAdjustment business object.
	 * @see #setAgentPolicyCommissionAdjustment
	 */
	public AgentPolicyCommissionAdjustment getAgentPolicyCommissionAdjustment()
	{
		return agentPolicyCommissionAdjustment;
	}
	
	/**
	 * Sets the AgentPolicyCommissionAdjustment business object.
	 * @param agentPolicyCommissionAdjustment the new value for the AgentPolicyCommissionAdjustment business object.
	 * @see #getAgentPolicyCommissionAdjustment
	 */
	public void setAgentPolicyCommissionAdjustment(AgentPolicyCommissionAdjustment agentPolicyCommissionAdjustment)
	{
		this.agentPolicyCommissionAdjustment = agentPolicyCommissionAdjustment;
	}

	/**
	 * Returns the PolicyHierarchyRecord business object.
	 * @return the PolicyHierarchyRecord business object.
	 * @see #setPolicyHierarchyRecord
	 */
	public PolicyHierarchyRecord getPolicyHierarchyRecord()
	{
		return policyHierarchyRecord;
	}
	
	/**
	 * Sets the PolicyHierarchyRecord business object.
	 * @param policyHierarchyRecord the new value for the PolicyHierarchyRecord business object.
	 * @see #getPolicyHierarchyRecord
	 */
	public void setPolicyHierarchyRecord(PolicyHierarchyRecord policyHierarchyRecord)
	{
		this.policyHierarchyRecord = policyHierarchyRecord;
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
	 * Returns the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RequestedFromHistory presentation only field.
	 * @see #setRequestedFromHistory
	 */
	public String getRequestedFromHistory()
	{
		return requestedFromHistory;
	}
		
	/**
	 * Sets the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RequestedFromHistory presentation only field.
	 * @see #getRequestedFromHistory
	 */
	public void setRequestedFromHistory(String value)
	{
		requestedFromHistory = value;
	}

	/**
	 * Returns the ProducerGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerGroup presentation only field.
	 * @see #setProducerGroup
	 */
	public String getProducerGroup()
	{
		return producerGroup;
	}
		
	/**
	 * Sets the ProducerGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerGroup presentation only field.
	 * @see #getProducerGroup
	 */
	public void setProducerGroup(String value)
	{
		producerGroup = value;
	}

	/**
	 * Returns the WritingAgentRoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WritingAgentRoleCode presentation only field.
	 * @see #setWritingAgentRoleCode
	 */
	public String getWritingAgentRoleCode()
	{
		return writingAgentRoleCode;
	}
		
	/**
	 * Sets the WritingAgentRoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WritingAgentRoleCode presentation only field.
	 * @see #getWritingAgentRoleCode
	 */
	public void setWritingAgentRoleCode(String value)
	{
		writingAgentRoleCode = value;
	}

	/**
	 * Returns the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalCode presentation only field.
	 * @see #setReversalCode
	 */
	public boolean getReversalCode()
	{
		return reversalCode;
	}
		
	/**
	 * Sets the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalCode presentation only field.
	 * @see #getReversalCode
	 */
	public void setReversalCode(boolean value)
	{
		reversalCode = value;
	}

	/**
	 * Returns the AgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName presentation only field.
	 * @see #setAgentName
	 */
	public String getAgentName()
	{
		return agentName;
	}
		
	/**
	 * Sets the AgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName presentation only field.
	 * @see #getAgentName
	 */
	public void setAgentName(String value)
	{
		agentName = value;
	}

	/**
	 * Returns the AdjustedProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdjustedProducerName presentation only field.
	 * @see #setAdjustedProducerName
	 */
	public String getAdjustedProducerName()
	{
		return adjustedProducerName;
	}
		
	/**
	 * Sets the AdjustedProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdjustedProducerName presentation only field.
	 * @see #getAdjustedProducerName
	 */
	public void setAdjustedProducerName(String value)
	{
		adjustedProducerName = value;
	}

	/**
	 * Returns the CommCategoryInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommCategoryInd presentation only field.
	 * @see #setCommCategoryInd
	 */
	public String getCommCategoryInd()
	{
		return commCategoryInd;
	}
		
	/**
	 * Sets the CommCategoryInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommCategoryInd presentation only field.
	 * @see #getCommCategoryInd
	 */
	public void setCommCategoryInd(String value)
	{
		commCategoryInd = value;
	}

	/**
	 * Returns the JournalizationInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the JournalizationInd presentation only field.
	 * @see #setJournalizationInd
	 */
	public boolean getJournalizationInd()
	{
		return journalizationInd;
	}
		
	/**
	 * Sets the JournalizationInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the JournalizationInd presentation only field.
	 * @see #getJournalizationInd
	 */
	public void setJournalizationInd(boolean value)
	{
		journalizationInd = value;
	}

	/**
	 * Returns the ReportToStatementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReportToStatementInd presentation only field.
	 * @see #setReportToStatementInd
	 */
	public boolean getReportToStatementInd()
	{
		return reportToStatementInd;
	}
		
	/**
	 * Sets the ReportToStatementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReportToStatementInd presentation only field.
	 * @see #getReportToStatementInd
	 */
	public void setReportToStatementInd(boolean value)
	{
		reportToStatementInd = value;
	}

	/**
	 * Returns the AdjEarningsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdjEarningsInd presentation only field.
	 * @see #setAdjEarningsInd
	 */
	public boolean getAdjEarningsInd()
	{
		return adjEarningsInd;
	}
		
	/**
	 * Sets the AdjEarningsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdjEarningsInd presentation only field.
	 * @see #getAdjEarningsInd
	 */
	public void setAdjEarningsInd(boolean value)
	{
		adjEarningsInd = value;
	}


	/**
	 * Build list of choices for producerGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerGroupOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for writingAgentRoleCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getWritingAgentRoleCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for commCategoryInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCommCategoryIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CommissionCategoryOptionCode");
	}
	

	/**
	 * Build list of choices for agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataDbCrInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataDbCrIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData(), "dbCrInd", getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData().getDbCrInd());
	}
	

	/**
	 * Build list of choices for agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataReasonCodeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataReasonCodeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData(), "reasonCodeInd", getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData().getReasonCodeInd());
	}
	

	/**
	 * Build list of choices for agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataSourceCodeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataSourceCodeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData(), "sourceCodeInd", getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData().getSourceCodeInd());
	}
	

	/**
	 * Build list of choices for agentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataMemoCodeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPolicyCommissionAdjustmentAgentPolicyCommissionAdjustmentTransactionDataMemoCodeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData(), "memoCodeInd", getAgentPolicyCommissionAdjustment().getAgentPolicyCommissionAdjustmentTransactionData().getMemoCodeInd());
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
     * Callback that can be overridden to perform special
     * processing after a successful event.
     *
     * @exception BusinessException Thrown if a failure occurs 
     *            during processing. 
     */
    @Override
    protected void onSuccessfulEvent() 
        throws BusinessException
    {
        super.onSuccessfulEvent();

        PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
        PPlusNavigationHistory navigationHistory = sessionData.getNavigationHistory();

        if (navigationHistory.isReturnToPendingEventsApplicable())
		{
			PendingEventsCustomBackingBean pendingEventsBean = (PendingEventsCustomBackingBean) FacesUtils.getManagedBean("PendingEventsBackingBean");
			if (pendingEventsBean != null)
				pendingEventsBean.scheduleEventListRefresh();
		}

        if (navigationHistory.isReturnToErrorEventsApplicable())
		{
			ErrorEventsCustomBackingBean errorEventsBean = (ErrorEventsCustomBackingBean) FacesUtils.getManagedBean("ErrorEventsBackingBean");
			if (errorEventsBean != null)
				errorEventsBean.scheduleEventListRefresh();
		}
    }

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