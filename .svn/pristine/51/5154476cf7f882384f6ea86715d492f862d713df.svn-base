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
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;



// business services
import com.csc.fsg.life.pplus.arch.service.AddressTemplateMaintenanceService;

/**
 * Basic backing bean for the AddressTemplateMaintenance event.
 */
public class AddressTemplateMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.template.addresstemplate";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AddressDetail Business Object. */
	protected AddressDetail addressDetail;
	
	/** Non-Business Object field for property stateCode. */
	protected String stateCode;

	/** Non-Business Object field for property countryCode. */
	protected String countryCode;

	/** Non-Business Object field for property statusMessage. */
	protected String statusMessage;

	/** Non-Business Object field for property zipSuffix. */
	protected String zipSuffix;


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
		
		addressDetail = (AddressDetail)initObject(addressDetail, AddressDetail.class);

		
		// Presentation only default values
		stateCode = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		countryCode = SelectHelper.getDefaultValue(getUserContext(), "CountryCode");
		setInitialized(true);	
	}

	/**
	 * Gets the AddressTemplateMaintenanceService business service.
	 * @return The service.
	 */
	public AddressTemplateMaintenanceService getAddressTemplateMaintenanceService()
	{
		return (AddressTemplateMaintenanceService)getService("addressTemplateMaintenanceService");
	}

	/**
	 * Returns the AddressDetail business object.
	 * @return the AddressDetail business object.
	 * @see #setAddressDetail
	 */
	public AddressDetail getAddressDetail()
	{
		return addressDetail;
	}
	
	/**
	 * Sets the AddressDetail business object.
	 * @param addressDetail the new value for the AddressDetail business object.
	 * @see #getAddressDetail
	 */
	public void setAddressDetail(AddressDetail addressDetail)
	{
		this.addressDetail = addressDetail;
	}

	/**
	 * Returns the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StateCode presentation only field.
	 * @see #setStateCode
	 */
	public String getStateCode()
	{
		return stateCode;
	}
		
	/**
	 * Sets the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StateCode presentation only field.
	 * @see #getStateCode
	 */
	public void setStateCode(String value)
	{
		stateCode = value;
	}

	/**
	 * Returns the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountryCode presentation only field.
	 * @see #setCountryCode
	 */
	public String getCountryCode()
	{
		return countryCode;
	}
		
	/**
	 * Sets the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountryCode presentation only field.
	 * @see #getCountryCode
	 */
	public void setCountryCode(String value)
	{
		countryCode = value;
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
	 * Returns the ZipSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZipSuffix presentation only field.
	 * @see #setZipSuffix
	 */
	public String getZipSuffix()
	{
		return zipSuffix;
	}
		
	/**
	 * Sets the ZipSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZipSuffix presentation only field.
	 * @see #getZipSuffix
	 */
	public void setZipSuffix(String value)
	{
		zipSuffix = value;
	}


	/**
	 * Build list of choices for addressDetailStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddressDetailStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	

	/**
	 * Build list of choices for addressDetailCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddressDetailCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CountryCode");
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
 			
			getAddressTemplateMaintenanceService().update(param, addressDetail);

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