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
import com.csc.fsg.life.pplus.arch.bo.IdChange;



// business services
import com.csc.fsg.life.pplus.arch.service.OfficeService;

/**
 * Basic backing bean for the Office event.
 */
public class OfficeBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "office.maintenance.officemaintenance";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgencyCB Business Object. */
	protected AgencyCB agencyCB;
	
	/** IdChange Business Object. */
	protected IdChange idChange;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property savedCompanyCodeForOffice. */
	protected String savedCompanyCodeForOffice;

	/** Non-Business Object field for property managerName. */
	protected String managerName;

	/** Non-Business Object field for property stateCode. */
	protected String stateCode;

	/** Non-Business Object field for property countryCode. */
	protected String countryCode;

	/** Non-Business Object field for property idChangeDisplay. */
	protected boolean idChangeDisplay;

	/** Non-Business Object field for property changeType. */
	protected String changeType;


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
		idChange = (IdChange)initObject(idChange, IdChange.class);

		
		// Presentation only default values
		stateCode = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		countryCode = SelectHelper.getDefaultValue(getUserContext(), "CountryCode");
		setInitialized(true);	
	}

	/**
	 * Gets the OfficeService business service.
	 * @return The service.
	 */
	public OfficeService getOfficeService()
	{
		return (OfficeService)getService("officeService");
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
	 * Returns the SavedCompanyCodeForOffice presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavedCompanyCodeForOffice presentation only field.
	 * @see #setSavedCompanyCodeForOffice
	 */
	public String getSavedCompanyCodeForOffice()
	{
		return savedCompanyCodeForOffice;
	}
		
	/**
	 * Sets the SavedCompanyCodeForOffice presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavedCompanyCodeForOffice presentation only field.
	 * @see #getSavedCompanyCodeForOffice
	 */
	public void setSavedCompanyCodeForOffice(String value)
	{
		savedCompanyCodeForOffice = value;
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
	 * Returns the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IdChangeDisplay presentation only field.
	 * @see #setIdChangeDisplay
	 */
	public boolean getIdChangeDisplay()
	{
		return idChangeDisplay;
	}
		
	/**
	 * Sets the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IdChangeDisplay presentation only field.
	 * @see #getIdChangeDisplay
	 */
	public void setIdChangeDisplay(boolean value)
	{
		idChangeDisplay = value;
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
	 * Build list of choices for stateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	

	/**
	 * Build list of choices for countryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCountryCodeOptions()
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