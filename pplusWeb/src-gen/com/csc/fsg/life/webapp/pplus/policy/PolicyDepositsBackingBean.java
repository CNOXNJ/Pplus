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
import com.csc.fsg.life.pplus.policy.bo.PaymentTransaction;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyDepositsService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyDeposits event.
 */
public class PolicyDepositsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policydeposit";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PaymentTransaction Business Object. */
	protected PaymentTransaction paymentTransaction;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property requestedFromHistory. */
	protected String requestedFromHistory;

	/** Non-Business Object field for property eventType. */
	protected String eventType;

	/** Non-Business Object field for property limitOverride. */
	protected boolean limitOverride;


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
		
		paymentTransaction = (PaymentTransaction)initObject(paymentTransaction, PaymentTransaction.class);

		
		// Presentation only default values
		eventType = SelectHelper.getDefaultValue(getUserContext(), "AccountDepositEventType");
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
	 * Gets the PolicyDepositsService business service.
	 * @return The service.
	 */
	public PolicyDepositsService getPolicyDepositsService()
	{
		return (PolicyDepositsService)getService("policyDepositsService");
	}

	/**
	 * Returns the PaymentTransaction business object.
	 * @return the PaymentTransaction business object.
	 * @see #setPaymentTransaction
	 */
	public PaymentTransaction getPaymentTransaction()
	{
		return paymentTransaction;
	}
	
	/**
	 * Sets the PaymentTransaction business object.
	 * @param paymentTransaction the new value for the PaymentTransaction business object.
	 * @see #getPaymentTransaction
	 */
	public void setPaymentTransaction(PaymentTransaction paymentTransaction)
	{
		this.paymentTransaction = paymentTransaction;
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
	 * Returns the EventType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EventType presentation only field.
	 * @see #setEventType
	 */
	public String getEventType()
	{
		return eventType;
	}
		
	/**
	 * Sets the EventType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EventType presentation only field.
	 * @see #getEventType
	 */
	public void setEventType(String value)
	{
		eventType = value;
	}

	/**
	 * Returns the LimitOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LimitOverride presentation only field.
	 * @see #setLimitOverride
	 */
	public boolean getLimitOverride()
	{
		return limitOverride;
	}
		
	/**
	 * Sets the LimitOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LimitOverride presentation only field.
	 * @see #getLimitOverride
	 */
	public void setLimitOverride(boolean value)
	{
		limitOverride = value;
	}


	/**
	 * Build list of choices for paymentTransactionCoverageSequenceNo.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentTransactionCoverageSequenceNoOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPaymentTransaction(), "coverageSequenceNo", getPaymentTransaction().getCoverageSequenceNo());
	}
	

	/**
	 * Build list of choices for eventType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEventTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AccountDepositEventType");
	}
	

	/**
	 * Build list of choices for paymentTransactionPremiumCategory.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPaymentTransactionPremiumCategoryOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPaymentTransaction(), "premiumCategory", getPaymentTransaction().getPremiumCategory());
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