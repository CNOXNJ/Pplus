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
import com.csc.fsg.life.pplus.office.bo.AgencyCB;



// business services
import com.csc.fsg.life.pplus.arch.service.OfficeAddService;

/**
 * Basic backing bean for the OfficeAdd event.
 */
public class OfficeAddBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgencyCB Business Object. */
	protected AgencyCB agencyCB;
	
	/** Non-Business Object field for property savedCompanyCodeForOfficeAdd. */
	protected String savedCompanyCodeForOfficeAdd;

	/** Non-Business Object field for property managerName. */
	protected String managerName;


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
		
		agencyCB = (AgencyCB)initObject(agencyCB, AgencyCB.class);

		setInitialized(true);	
	}

	/**
	 * Gets the OfficeAddService business service.
	 * @return The service.
	 */
	public OfficeAddService getOfficeAddService()
	{
		return (OfficeAddService)getService("officeAddService");
	}

	/**
	 * Returns the AgencyCB business object.
	 * @return the AgencyCB business object.
	 * @see #setAgencyCB
	 */
	public AgencyCB getAgencyCB()
	{
		return agencyCB;
	}
	
	/**
	 * Sets the AgencyCB business object.
	 * @param agencyCB the new value for the AgencyCB business object.
	 * @see #getAgencyCB
	 */
	public void setAgencyCB(AgencyCB agencyCB)
	{
		this.agencyCB = agencyCB;
	}

	/**
	 * Returns the SavedCompanyCodeForOfficeAdd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavedCompanyCodeForOfficeAdd presentation only field.
	 * @see #setSavedCompanyCodeForOfficeAdd
	 */
	public String getSavedCompanyCodeForOfficeAdd()
	{
		return savedCompanyCodeForOfficeAdd;
	}
		
	/**
	 * Sets the SavedCompanyCodeForOfficeAdd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavedCompanyCodeForOfficeAdd presentation only field.
	 * @see #getSavedCompanyCodeForOfficeAdd
	 */
	public void setSavedCompanyCodeForOfficeAdd(String value)
	{
		savedCompanyCodeForOfficeAdd = value;
	}

	/**
	 * Returns the ManagerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ManagerName presentation only field.
	 * @see #setManagerName
	 */
	public String getManagerName()
	{
		return managerName;
	}
		
	/**
	 * Sets the ManagerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ManagerName presentation only field.
	 * @see #getManagerName
	 */
	public void setManagerName(String value)
	{
		managerName = value;
	}


	/**
	 * Build list of choices for agencyCBAgencyType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBAgencyTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "agencyType", getAgencyCB().getAgencyType());
	}
	

	/**
	 * Build list of choices for agencyCBEnrollmentPlatform.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBEnrollmentPlatformOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "enrollmentPlatform", getAgencyCB().getEnrollmentPlatform());
	}
	

	/**
	 * Build list of choices for agencyCBAdvanceInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBAdvanceInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "advanceInterestRateCode", getAgencyCB().getAdvanceInterestRateCode());
	}
	

	/**
	 * Build list of choices for agencyCBSecondaryInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBSecondaryInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "secondaryInterestRateCode", getAgencyCB().getSecondaryInterestRateCode());
	}
	

	/**
	 * Build list of choices for agencyCBStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "stateCode", getAgencyCB().getStateCode());
	}
	

	/**
	 * Build list of choices for agencyCBCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgencyCBCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgencyCB(), "countryCode", getAgencyCB().getCountryCode());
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