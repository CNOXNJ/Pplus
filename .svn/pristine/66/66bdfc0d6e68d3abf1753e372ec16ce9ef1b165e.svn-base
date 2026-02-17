package com.csc.fsg.life.webapp.pplus.organization;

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
import com.csc.fsg.life.pplus.producer.bo.AgentMassChange;



// business services
import com.csc.fsg.life.pplus.arch.service.MassProducerOfficeChangeService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the MassProducerOfficeChange event.
 */
public class MassProducerOfficeChangeBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "masschanges.idchanges.producerofficechange";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentMassChange Business Object. */
	protected AgentMassChange agentMassChange;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property originator. */
	protected String originator;

	/** Non-Business Object field for property originationDate. */
	protected Date originationDate;

	/** Non-Business Object field for property typeOfChng. */
	protected String typeOfChng;

	/** Non-Business Object field for property oldAgentName. */
	protected String oldAgentName;

	/** Non-Business Object field for property newAgentName. */
	protected String newAgentName;

	/** Non-Business Object field for property replacementHierInd. */
	protected boolean replacementHierInd;

	/** Non-Business Object field for property oldServicingAgentName. */
	protected String oldServicingAgentName;

	/** Non-Business Object field for property newServicingAgentName. */
	protected String newServicingAgentName;

	/** Non-Business Object field for property oldServicingAgencyName. */
	protected String oldServicingAgencyName;

	/** Non-Business Object field for property newServicingAgencyName. */
	protected String newServicingAgencyName;

	/** Non-Business Object field for property agentName. */
	protected String agentName;

	/** Non-Business Object field for property servicingAgentName. */
	protected String servicingAgentName;

	/** Non-Business Object field for property servicingAgencyName. */
	protected String servicingAgencyName;

	/** Non-Business Object field for property reversalCode. */
	protected boolean reversalCode;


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
		
		agentMassChange = (AgentMassChange)initObject(agentMassChange, AgentMassChange.class);

		
		// Presentation only default values
		typeOfChng = SelectHelper.getDefaultValue(getUserContext(), "ChangeType");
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
	 * Gets the MassProducerOfficeChangeService business service.
	 * @return The service.
	 */
	public MassProducerOfficeChangeService getMassProducerOfficeChangeService()
	{
		return (MassProducerOfficeChangeService)getService("massProducerOfficeChangeService");
	}

	/**
	 * Returns the AgentMassChange business object.
	 * @return the AgentMassChange business object.
	 * @see #setAgentMassChange
	 */
	public AgentMassChange getAgentMassChange()
	{
		return agentMassChange;
	}
	
	/**
	 * Sets the AgentMassChange business object.
	 * @param agentMassChange the new value for the AgentMassChange business object.
	 * @see #getAgentMassChange
	 */
	public void setAgentMassChange(AgentMassChange agentMassChange)
	{
		this.agentMassChange = agentMassChange;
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
	 * Returns the Originator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Originator presentation only field.
	 * @see #setOriginator
	 */
	public String getOriginator()
	{
		return originator;
	}
		
	/**
	 * Sets the Originator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Originator presentation only field.
	 * @see #getOriginator
	 */
	public void setOriginator(String value)
	{
		originator = value;
	}

	/**
	 * Returns the OriginationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginationDate presentation only field.
	 * @see #setOriginationDate
	 */
	public Date getOriginationDate()
	{
		return originationDate;
	}
		
	/**
	 * Sets the OriginationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginationDate presentation only field.
	 * @see #getOriginationDate
	 */
	public void setOriginationDate(Date value)
	{
		originationDate = value;
	}

	/**
	 * Returns the TypeOfChng presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TypeOfChng presentation only field.
	 * @see #setTypeOfChng
	 */
	public String getTypeOfChng()
	{
		return typeOfChng;
	}
		
	/**
	 * Sets the TypeOfChng presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TypeOfChng presentation only field.
	 * @see #getTypeOfChng
	 */
	public void setTypeOfChng(String value)
	{
		typeOfChng = value;
	}

	/**
	 * Returns the OldAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldAgentName presentation only field.
	 * @see #setOldAgentName
	 */
	public String getOldAgentName()
	{
		return oldAgentName;
	}
		
	/**
	 * Sets the OldAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldAgentName presentation only field.
	 * @see #getOldAgentName
	 */
	public void setOldAgentName(String value)
	{
		oldAgentName = value;
	}

	/**
	 * Returns the NewAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewAgentName presentation only field.
	 * @see #setNewAgentName
	 */
	public String getNewAgentName()
	{
		return newAgentName;
	}
		
	/**
	 * Sets the NewAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewAgentName presentation only field.
	 * @see #getNewAgentName
	 */
	public void setNewAgentName(String value)
	{
		newAgentName = value;
	}

	/**
	 * Returns the ReplacementHierInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplacementHierInd presentation only field.
	 * @see #setReplacementHierInd
	 */
	public boolean getReplacementHierInd()
	{
		return replacementHierInd;
	}
		
	/**
	 * Sets the ReplacementHierInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplacementHierInd presentation only field.
	 * @see #getReplacementHierInd
	 */
	public void setReplacementHierInd(boolean value)
	{
		replacementHierInd = value;
	}

	/**
	 * Returns the OldServicingAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldServicingAgentName presentation only field.
	 * @see #setOldServicingAgentName
	 */
	public String getOldServicingAgentName()
	{
		return oldServicingAgentName;
	}
		
	/**
	 * Sets the OldServicingAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldServicingAgentName presentation only field.
	 * @see #getOldServicingAgentName
	 */
	public void setOldServicingAgentName(String value)
	{
		oldServicingAgentName = value;
	}

	/**
	 * Returns the NewServicingAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewServicingAgentName presentation only field.
	 * @see #setNewServicingAgentName
	 */
	public String getNewServicingAgentName()
	{
		return newServicingAgentName;
	}
		
	/**
	 * Sets the NewServicingAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewServicingAgentName presentation only field.
	 * @see #getNewServicingAgentName
	 */
	public void setNewServicingAgentName(String value)
	{
		newServicingAgentName = value;
	}

	/**
	 * Returns the OldServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldServicingAgencyName presentation only field.
	 * @see #setOldServicingAgencyName
	 */
	public String getOldServicingAgencyName()
	{
		return oldServicingAgencyName;
	}
		
	/**
	 * Sets the OldServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldServicingAgencyName presentation only field.
	 * @see #getOldServicingAgencyName
	 */
	public void setOldServicingAgencyName(String value)
	{
		oldServicingAgencyName = value;
	}

	/**
	 * Returns the NewServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewServicingAgencyName presentation only field.
	 * @see #setNewServicingAgencyName
	 */
	public String getNewServicingAgencyName()
	{
		return newServicingAgencyName;
	}
		
	/**
	 * Sets the NewServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewServicingAgencyName presentation only field.
	 * @see #getNewServicingAgencyName
	 */
	public void setNewServicingAgencyName(String value)
	{
		newServicingAgencyName = value;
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
	 * Returns the ServicingAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingAgentName presentation only field.
	 * @see #setServicingAgentName
	 */
	public String getServicingAgentName()
	{
		return servicingAgentName;
	}
		
	/**
	 * Sets the ServicingAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingAgentName presentation only field.
	 * @see #getServicingAgentName
	 */
	public void setServicingAgentName(String value)
	{
		servicingAgentName = value;
	}

	/**
	 * Returns the ServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingAgencyName presentation only field.
	 * @see #setServicingAgencyName
	 */
	public String getServicingAgencyName()
	{
		return servicingAgencyName;
	}
		
	/**
	 * Sets the ServicingAgencyName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingAgencyName presentation only field.
	 * @see #getServicingAgencyName
	 */
	public void setServicingAgencyName(String value)
	{
		servicingAgencyName = value;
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
	 * Build list of choices for typeOfChng.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTypeOfChngOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ChangeType");
	}
	

	/**
	 * Build list of choices for agentMassChangeAgentMassChangeTransactionInformationPolicyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentMassChangeAgentMassChangeTransactionInformationPolicyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentMassChange().getAgentMassChangeTransactionInformation(), "policyStatus", getAgentMassChange().getAgentMassChangeTransactionInformation().getPolicyStatus());
	}
	

	/**
	 * Build list of choices for agentMassChangeAgentMassChangeTransactionInformationAgentRoleCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentMassChangeAgentMassChangeTransactionInformationAgentRoleCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentMassChange().getAgentMassChangeTransactionInformation(), "agentRoleCode", getAgentMassChange().getAgentMassChangeTransactionInformation().getAgentRoleCode());
	}
	

	/**
	 * Build list of choices for agentMassChangeAgentMassChangeTransactionInformationProductCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentMassChangeAgentMassChangeTransactionInformationProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentMassChange().getAgentMassChangeTransactionInformation(), "productCode", getAgentMassChange().getAgentMassChangeTransactionInformation().getProductCode());
	}
	

	/**
	 * Build list of choices for agentMassChangeAgentMassChangeTransactionInformationIssueState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentMassChangeAgentMassChangeTransactionInformationIssueStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentMassChange().getAgentMassChangeTransactionInformation(), "issueState", getAgentMassChange().getAgentMassChangeTransactionInformation().getIssueState());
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
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getMassProducerOfficeChangeService().add(param, agentMassChange);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}

	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getMassProducerOfficeChangeService().update(param, agentMassChange);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
	}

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