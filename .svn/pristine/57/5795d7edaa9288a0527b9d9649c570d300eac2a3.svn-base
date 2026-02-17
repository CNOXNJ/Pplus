package com.csc.fsg.life.webapp.pplus.search;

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
import com.csc.fsg.life.pplus.arch.bo.SearchRequest;



// business services
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;

/**
 * Basic backing bean for the DetailedSearch event.
 */
public class DetailedSearchBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "mainSearch.search.DetailedSearch";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** SearchRequest Business Object. */
	protected SearchRequest searchRequest;
	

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
		
		searchRequest = (SearchRequest)initObject(searchRequest, SearchRequest.class);

		setInitialized(true);	
	}

	/**
	 * Gets the DetailedSearchService business service.
	 * @return The service.
	 */
	public DetailedSearchService getDetailedSearchService()
	{
		return (DetailedSearchService)getService("detailedSearchService");
	}

	/**
	 * Returns the SearchRequest business object.
	 * @return the SearchRequest business object.
	 * @see #setSearchRequest
	 */
	public SearchRequest getSearchRequest()
	{
		return searchRequest;
	}
	
	/**
	 * Sets the SearchRequest business object.
	 * @param searchRequest the new value for the SearchRequest business object.
	 * @see #getSearchRequest
	 */
	public void setSearchRequest(SearchRequest searchRequest)
	{
		this.searchRequest = searchRequest;
	}


	/**
	 * Build list of choices for searchRequestCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchRequestCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getSearchRequest(), "companyCode", getSearchRequest().getCompanyCode());
	}
	

	/**
	 * Build list of choices for searchRequestNameType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchRequestNameTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getSearchRequest(), "nameType", getSearchRequest().getNameType());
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