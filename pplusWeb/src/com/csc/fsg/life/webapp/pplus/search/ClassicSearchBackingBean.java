package com.csc.fsg.life.webapp.pplus.search;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.ClassicSearchRequest;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.webapp.pplus.common.PPlusBaseBackingBean;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SelectHelper;

/**
 * Basic backing bean for the ClassicSearch event.
 */
public class ClassicSearchBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** ClassicSearchRequest Business Object. */
	protected ClassicSearchRequest classicSearchRequest;
	
	/** Non-Business Object field for property producerTypeOfSearch. */
	protected String producerTypeOfSearch;

	/** Non-Business Object field for property searchType. **/
	protected String searchType;

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;
		
		classicSearchRequest = (ClassicSearchRequest)initObject(classicSearchRequest, ClassicSearchRequest.class);

		
		// Presentation only default values
		producerTypeOfSearch = SelectHelper.getDefaultValue(getUserContext(), "ProducerTypeOfSearch");
		setInitialized(true);	
	}

	/**
	 * Gets the ClassicSearchService business service.
	 * @return The service.
	 */
	public ClassicSearchService getClassicSearchService()
	{
		return (ClassicSearchService)getService("classicSearchService");
	}

	/**
	 * Returns the ClassicSearchRequest business object.
	 * @return the ClassicSearchRequest business object.
	 * @see #setClassicSearchRequest
	 */
	public ClassicSearchRequest getClassicSearchRequest()
	{
		return classicSearchRequest;
	}
	
	/**
	 * Sets the ClassicSearchRequest business object.
	 * @param classicSearchRequest the new value for the ClassicSearchRequest business object.
	 * @see #getClassicSearchRequest
	 */
	public void setClassicSearchRequest(ClassicSearchRequest classicSearchRequest)
	{
		this.classicSearchRequest = classicSearchRequest;
	}

	/**
	   Returns the searchType hidden field.  This field
	   is not directly associated with a business object.
	   @return the Type presentation only field.
	   @see #setSearchType
	**/
	public String getSearchType()
	{
		return searchType;
	}
	
	/**
	   Sets the searchType hidden  field.  This field
	   is not directly associated with a business object.
	   @param value the new value for the Type presentation only field.
	   @see #getSearchType
	**/
	public void setSearchType(String value)
	{
		searchType = value;
	}

	/**
	 * Returns the ProducerTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerTypeOfSearch presentation only field.
	 * @see #setProducerTypeOfSearch
	 */
	public String getProducerTypeOfSearch()
	{
		return producerTypeOfSearch;
	}
		
	/**
	 * Sets the ProducerTypeOfSearch presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerTypeOfSearch presentation only field.
	 * @see #getProducerTypeOfSearch
	 */
	public void setProducerTypeOfSearch(String value)
	{
		producerTypeOfSearch = value;
	}


	/**
	 * Build list of choices for classicSearchRequestCompanyCode.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "companyCode", getClassicSearchRequest().getCompanyCode());
	}
	

	/**
	 * Build list of choices for classicSearchRequestType.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "type", getClassicSearchRequest().getType());
	}
	

	/**
	 * Build list of choices for classicSearchRequestProducerTypeOfSearch.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestProducerTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "producerTypeOfSearch", getClassicSearchRequest().getProducerTypeOfSearch());
	}
	

	/**
	 * Build list of choices for classicSearchRequestProducerType.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestProducerTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "producerType", getClassicSearchRequest().getProducerType());
	}
	

	/**
	 * Build list of choices for classicSearchRequestProducerCompanyCode.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestProducerCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "producerCompanyCode", getClassicSearchRequest().getProducerCompanyCode());
	}
	

	/**
	 * Build list of choices for producerTypeOfSearch.
	 * @return the list of choices.
	 */
	public List getProducerTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerTypeOfSearch");
	}
	

	/**
	 * Build list of choices for classicSearchRequestProducerState.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestProducerStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "producerState", getClassicSearchRequest().getProducerState());
	}
	

	/**
	 * Build list of choices for classicSearchRequestTaxType.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestTaxTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "taxType", getClassicSearchRequest().getTaxType());
	}
	

	/**
	 * Build list of choices for classicSearchRequestTaxTypeOfSearch.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestTaxTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "taxTypeOfSearch", getClassicSearchRequest().getTaxTypeOfSearch());
	}
	

	/**
	 * Build list of choices for classicSearchRequestTaxState.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestTaxStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "taxState", getClassicSearchRequest().getTaxState());
	}
	

	/**
	 * Build list of choices for classicSearchRequestAccountTypeOfSearch.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestAccountTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "accountTypeOfSearch", getClassicSearchRequest().getAccountTypeOfSearch());
	}
	

	/**
	 * Build list of choices for classicSearchRequestAccountCompanyCode.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestAccountCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "accountCompanyCode", getClassicSearchRequest().getAccountCompanyCode());
	}
	

	/**
	 * Build list of choices for classicSearchRequestOfficeTypeOfSearch.
	 * @return the list of choices.
	 */
	public List getClassicSearchRequestOfficeTypeOfSearchOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getClassicSearchRequest(), "officeTypeOfSearch", getClassicSearchRequest().getOfficeTypeOfSearch());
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