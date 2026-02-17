package com.csc.fsg.life.webapp.pplus.rules;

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
import com.csc.fsg.life.pplus.office.bo.CompanyRules;



// business services
import com.csc.fsg.life.pplus.arch.service.CompanyRulesMaintenanceService;

/**
 * Basic backing bean for the CompanyRulesMaintenance event.
 */
public class CompanyRulesMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "rules.company.companyrules";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** CompanyRules Business Object. */
	protected CompanyRules companyRules;
	
	/** Non-Business Object field for property statusMessage. */
	protected String statusMessage;

	/** Non-Business Object field for property timeStamp. */
	protected String timeStamp;

	/** Non-Business Object field for property historyDesiredInd. */
	protected boolean historyDesiredInd;

	/** Non-Business Object field for property retainedJournalIndicator. */
	protected boolean retainedJournalIndicator;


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
		
		companyRules = (CompanyRules)initObject(companyRules, CompanyRules.class);

		setInitialized(true);	
	}

	/**
	 * Gets the CompanyRulesMaintenanceService business service.
	 * @return The service.
	 */
	public CompanyRulesMaintenanceService getCompanyRulesMaintenanceService()
	{
		return (CompanyRulesMaintenanceService)getService("companyRulesMaintenanceService");
	}

	/**
	 * Returns the CompanyRules business object.
	 * @return the CompanyRules business object.
	 * @see #setCompanyRules
	 */
	public CompanyRules getCompanyRules()
	{
		return companyRules;
	}
	
	/**
	 * Sets the CompanyRules business object.
	 * @param companyRules the new value for the CompanyRules business object.
	 * @see #getCompanyRules
	 */
	public void setCompanyRules(CompanyRules companyRules)
	{
		this.companyRules = companyRules;
	}

	/**
	 * Returns the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusMessage presentation only field.
	 * @see #setStatusMessage
	 */
	public String getStatusMessage()
	{
		return statusMessage;
	}
		
	/**
	 * Sets the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusMessage presentation only field.
	 * @see #getStatusMessage
	 */
	public void setStatusMessage(String value)
	{
		statusMessage = value;
	}

	/**
	 * Returns the TimeStamp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TimeStamp presentation only field.
	 * @see #setTimeStamp
	 */
	public String getTimeStamp()
	{
		return timeStamp;
	}
		
	/**
	 * Sets the TimeStamp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TimeStamp presentation only field.
	 * @see #getTimeStamp
	 */
	public void setTimeStamp(String value)
	{
		timeStamp = value;
	}

	/**
	 * Returns the HistoryDesiredInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HistoryDesiredInd presentation only field.
	 * @see #setHistoryDesiredInd
	 */
	public boolean getHistoryDesiredInd()
	{
		return historyDesiredInd;
	}
		
	/**
	 * Sets the HistoryDesiredInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HistoryDesiredInd presentation only field.
	 * @see #getHistoryDesiredInd
	 */
	public void setHistoryDesiredInd(boolean value)
	{
		historyDesiredInd = value;
	}

	/**
	 * Returns the RetainedJournalIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RetainedJournalIndicator presentation only field.
	 * @see #setRetainedJournalIndicator
	 */
	public boolean getRetainedJournalIndicator()
	{
		return retainedJournalIndicator;
	}
		
	/**
	 * Sets the RetainedJournalIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RetainedJournalIndicator presentation only field.
	 * @see #getRetainedJournalIndicator
	 */
	public void setRetainedJournalIndicator(boolean value)
	{
		retainedJournalIndicator = value;
	}


	/**
	 * Build list of choices for companyRulesStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "stateCode", getCompanyRules().getStateCode());
	}
	

	/**
	 * Build list of choices for companyRulesCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "countryCode", getCompanyRules().getCountryCode());
	}
	

	/**
	 * Build list of choices for companyRulesAdvanceTaxableInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesAdvanceTaxableIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "advanceTaxableInd", getCompanyRules().getAdvanceTaxableInd());
	}
	

	/**
	 * Build list of choices for companyRulesEarningsDirectionInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesEarningsDirectionIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "earningsDirectionInd", getCompanyRules().getEarningsDirectionInd());
	}
	

	/**
	 * Build list of choices for companyRulesAgentDistribDateUsageCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesAgentDistribDateUsageCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "agentDistribDateUsageCode", getCompanyRules().getAgentDistribDateUsageCode());
	}
	

	/**
	 * Build list of choices for companyRulesAgentVerifyDateUsageCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesAgentVerifyDateUsageCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "agentVerifyDateUsageCode", getCompanyRules().getAgentVerifyDateUsageCode());
	}
	

	/**
	 * Build list of choices for companyRulesRecoupmentDateCalcIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyRulesRecoupmentDateCalcIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getCompanyRules(), "recoupmentDateCalcIndicator", getCompanyRules().getRecoupmentDateCalcIndicator());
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
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String update() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getCompanyRulesMaintenanceService().update(param, companyRules);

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