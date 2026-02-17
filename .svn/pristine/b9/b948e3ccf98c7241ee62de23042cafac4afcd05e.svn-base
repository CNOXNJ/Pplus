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
import com.csc.fsg.life.pplus.arch.bo.IdChange;



// business services
import com.csc.fsg.life.pplus.arch.service.IdChangeService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the IdChange event.
 */
public class IdChangeBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.id.change";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** IdChange Business Object. */
	protected IdChange idChange;
	
	/** Non-Business Object field for property changeType. */
	protected String changeType;

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property taxIdAgentId. */
	protected String taxIdAgentId;

	/** Non-Business Object field for property oldAgencyNumber. */
	protected String oldAgencyNumber;

	/** Non-Business Object field for property newAgencyNumber. */
	protected String newAgencyNumber;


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
		
		idChange = (IdChange)initObject(idChange, IdChange.class);

		
		// Presentation only default values
		taxIdAgentId = SelectHelper.getDefaultValue(getUserContext(), "RadioIdChange");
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
	 * Gets the IdChangeService business service.
	 * @return The service.
	 */
	public IdChangeService getIdChangeService()
	{
		return (IdChangeService)getService("idChangeService");
	}

	/**
	 * Returns the IdChange business object.
	 * @return the IdChange business object.
	 * @see #setIdChange
	 */
	public IdChange getIdChange()
	{
		return idChange;
	}
	
	/**
	 * Sets the IdChange business object.
	 * @param idChange the new value for the IdChange business object.
	 * @see #getIdChange
	 */
	public void setIdChange(IdChange idChange)
	{
		this.idChange = idChange;
	}

	/**
	 * Returns the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChangeType presentation only field.
	 * @see #setChangeType
	 */
	public String getChangeType()
	{
		return changeType;
	}
		
	/**
	 * Sets the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChangeType presentation only field.
	 * @see #getChangeType
	 */
	public void setChangeType(String value)
	{
		changeType = value;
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
	 * Returns the TaxIdAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxIdAgentId presentation only field.
	 * @see #setTaxIdAgentId
	 */
	public String getTaxIdAgentId()
	{
		return taxIdAgentId;
	}
		
	/**
	 * Sets the TaxIdAgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxIdAgentId presentation only field.
	 * @see #getTaxIdAgentId
	 */
	public void setTaxIdAgentId(String value)
	{
		taxIdAgentId = value;
	}

	/**
	 * Returns the OldAgencyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldAgencyNumber presentation only field.
	 * @see #setOldAgencyNumber
	 */
	public String getOldAgencyNumber()
	{
		return oldAgencyNumber;
	}
		
	/**
	 * Sets the OldAgencyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldAgencyNumber presentation only field.
	 * @see #getOldAgencyNumber
	 */
	public void setOldAgencyNumber(String value)
	{
		oldAgencyNumber = value;
	}

	/**
	 * Returns the NewAgencyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewAgencyNumber presentation only field.
	 * @see #setNewAgencyNumber
	 */
	public String getNewAgencyNumber()
	{
		return newAgencyNumber;
	}
		
	/**
	 * Sets the NewAgencyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewAgencyNumber presentation only field.
	 * @see #getNewAgencyNumber
	 */
	public void setNewAgencyNumber(String value)
	{
		newAgencyNumber = value;
	}


	/**
	 * Build list of choices for taxIdAgentId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTaxIdAgentIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RadioIdChange");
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
 			
			getIdChangeService().add(param, idChange);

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
 			
			getIdChangeService().update(param, idChange);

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
	 * Invoke the business service to perform the delete.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String delete() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getIdChangeService().delete(param, idChange);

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