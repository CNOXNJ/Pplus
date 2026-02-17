package com.csc.fsg.life.webapp.avm.field;

import java.util.*;
import java.text.DecimalFormat;
import javax.faces.component.*;
import javax.faces.component.html.*;
import javax.faces.event.ValueChangeEvent;
import javax.faces.event.ActionEvent;
import javax.faces.model.*;

import org.apache.myfaces.custom.datascroller.HtmlDataScroller;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.avm.common.*;

// business objects
import com.csc.fsg.life.avm.arch.bo.*;



// business services
import com.csc.fsg.life.avm.arch.service.*;

/**
 * Basic backing bean for the SelectionApplicationEnvironment event.
 */
public class SelectionApplicationEnvironmentBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** Presentation only field for property applicationKey. */
	protected String applicationKey;
	
	/** Presentation only field for property environmentKey. */
	protected String environmentKey;
	
	/** Presentation only field for property companyKey. */
	protected String companyKey;
	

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
		submitAuthority = checkSubmitAuthority();
		

		setInitialized(true);	
	}

	/**
	 * Gets the SelectionApplicationEnvironmentService business service.
	 * @return The service.
	 */
	public SelectionApplicationEnvironmentService getSelectionApplicationEnvironmentService()
	{
		return (SelectionApplicationEnvironmentService)getService("selectionApplicationEnvironmentService");
	}

	/**
	 * Returns the ApplicationKey presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ApplicationKey presentation only field.
	 * @see #setApplicationKey
	 */
	public String getApplicationKey()
	{
		return applicationKey;
	}
		
	/**
	 * Sets the ApplicationKey presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ApplicationKey presentation only field.
	 * @see #getApplicationKey
	 */
	public void setApplicationKey(String value)
	{
		applicationKey = value;
	}

	/**
	 * Returns the EnvironmentKey presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EnvironmentKey presentation only field.
	 * @see #setEnvironmentKey
	 */
	public String getEnvironmentKey()
	{
		return environmentKey;
	}
		
	/**
	 * Sets the EnvironmentKey presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EnvironmentKey presentation only field.
	 * @see #getEnvironmentKey
	 */
	public void setEnvironmentKey(String value)
	{
		environmentKey = value;
	}

	/**
	 * Returns the CompanyKey presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyKey presentation only field.
	 * @see #setCompanyKey
	 */
	public String getCompanyKey()
	{
		return companyKey;
	}
		
	/**
	 * Sets the CompanyKey presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyKey presentation only field.
	 * @see #getCompanyKey
	 */
	public void setCompanyKey(String value)
	{
		companyKey = value;
	}


	/**
	 * Build list of choices for applicationKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getApplicationKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for environmentKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEnvironmentKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for companyKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

    

    /**
	 * Returns the functional identifier used for security for this event.
	 * @return the functional identifier used for security for this event.
	 */
	@Override
	public String getFunctionalIdentifier()
	{
		return functionalIdentifier;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType()
	{
		return businessEventType;
	}
	
}