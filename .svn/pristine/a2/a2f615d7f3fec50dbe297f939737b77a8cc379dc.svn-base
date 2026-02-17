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
import com.csc.fsg.life.pplus.arch.bo.ErrorEvent;
import com.csc.fsg.life.pplus.arch.bo.ErrorEventReverrIndexLine;



// business services
import com.csc.fsg.life.pplus.arch.service.ErrorEventsService;

/**
 * Basic backing bean for the ErrorEvents event.
 */
public class ErrorEventsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "reports.error.errorevents";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ErrorEvent Business Object. */
	protected ErrorEvent errorEvent;
	
	/** Non-Business Object field for property fieldChangeVal. */
	protected boolean fieldChangeVal;

	/** Non-Business Object field for property searchType. */
	protected String searchType;

	/** Non-Business Object field for property typeOfDate. */
	protected String typeOfDate;

	/** Non-Business Object field for property errorCd. */
	protected String errorCd;

	/** Non-Business Object field for property accountId. */
	protected String accountId;

	/** Non-Business Object field for property numberOfDays. */
	protected Long numberOfDays;

	/** Non-Business Object field for property originatorCode. */
	protected String originatorCode;

	/** Non-Business Object field for property startDate. */
	protected Date startDate;

	/** Non-Business Object field for property producerId. */
	protected String producerId;

	/** Non-Business Object field for property endDate. */
	protected Date endDate;

	/** Non-Business Object field for property eventType. */
	protected String eventType;

	/** Non-Business Object field for property chkBox. */
	protected boolean chkBox;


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
		
		errorEvent = (ErrorEvent)initObject(errorEvent, ErrorEvent.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "PendingEventsSearchOption");
		typeOfDate = SelectHelper.getDefaultValue(getUserContext(), "ErrorSearchDateType");
		eventType = SelectHelper.getDefaultValue(getUserContext(), "ErrorEventCode");
		setInitialized(true);	
	}

	/**
	 * Gets the ErrorEventsService business service.
	 * @return The service.
	 */
	public ErrorEventsService getErrorEventsService()
	{
		return (ErrorEventsService)getService("errorEventsService");
	}

	/**
	 * Returns the ErrorEvent business object.
	 * @return the ErrorEvent business object.
	 * @see #setErrorEvent
	 */
	public ErrorEvent getErrorEvent()
	{
		return errorEvent;
	}
	
	/**
	 * Sets the ErrorEvent business object.
	 * @param errorEvent the new value for the ErrorEvent business object.
	 * @see #getErrorEvent
	 */
	public void setErrorEvent(ErrorEvent errorEvent)
	{
		this.errorEvent = errorEvent;
	}

	/**
	 * Returns the FieldChangeVal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FieldChangeVal presentation only field.
	 * @see #setFieldChangeVal
	 */
	public boolean getFieldChangeVal()
	{
		return fieldChangeVal;
	}
		
	/**
	 * Sets the FieldChangeVal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FieldChangeVal presentation only field.
	 * @see #getFieldChangeVal
	 */
	public void setFieldChangeVal(boolean value)
	{
		fieldChangeVal = value;
	}

	/**
	 * Returns the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchType presentation only field.
	 * @see #setSearchType
	 */
	public String getSearchType()
	{
		return searchType;
	}
		
	/**
	 * Sets the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchType presentation only field.
	 * @see #getSearchType
	 */
	public void setSearchType(String value)
	{
		searchType = value;
	}

	/**
	 * Returns the TypeOfDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TypeOfDate presentation only field.
	 * @see #setTypeOfDate
	 */
	public String getTypeOfDate()
	{
		return typeOfDate;
	}
		
	/**
	 * Sets the TypeOfDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TypeOfDate presentation only field.
	 * @see #getTypeOfDate
	 */
	public void setTypeOfDate(String value)
	{
		typeOfDate = value;
	}

	/**
	 * Returns the ErrorCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ErrorCd presentation only field.
	 * @see #setErrorCd
	 */
	public String getErrorCd()
	{
		return errorCd;
	}
		
	/**
	 * Sets the ErrorCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ErrorCd presentation only field.
	 * @see #getErrorCd
	 */
	public void setErrorCd(String value)
	{
		errorCd = value;
	}

	/**
	 * Returns the AccountId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountId presentation only field.
	 * @see #setAccountId
	 */
	public String getAccountId()
	{
		return accountId;
	}
		
	/**
	 * Sets the AccountId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountId presentation only field.
	 * @see #getAccountId
	 */
	public void setAccountId(String value)
	{
		accountId = value;
	}

	/**
	 * Returns the NumberOfDays presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NumberOfDays presentation only field.
	 * @see #setNumberOfDays
	 */
	public Long getNumberOfDays()
	{
		return numberOfDays;
	}
		
	/**
	 * Sets the NumberOfDays presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NumberOfDays presentation only field.
	 * @see #getNumberOfDays
	 */
	public void setNumberOfDays(Long value)
	{
		numberOfDays = value;
	}

	/**
	 * Returns the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginatorCode presentation only field.
	 * @see #setOriginatorCode
	 */
	public String getOriginatorCode()
	{
		return originatorCode;
	}
		
	/**
	 * Sets the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginatorCode presentation only field.
	 * @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value)
	{
		originatorCode = value;
	}

	/**
	 * Returns the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartDate presentation only field.
	 * @see #setStartDate
	 */
	public Date getStartDate()
	{
		return startDate;
	}
		
	/**
	 * Sets the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartDate presentation only field.
	 * @see #getStartDate
	 */
	public void setStartDate(Date value)
	{
		startDate = value;
	}

	/**
	 * Returns the ProducerId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerId presentation only field.
	 * @see #setProducerId
	 */
	public String getProducerId()
	{
		return producerId;
	}
		
	/**
	 * Sets the ProducerId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerId presentation only field.
	 * @see #getProducerId
	 */
	public void setProducerId(String value)
	{
		producerId = value;
	}

	/**
	 * Returns the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EndDate presentation only field.
	 * @see #setEndDate
	 */
	public Date getEndDate()
	{
		return endDate;
	}
		
	/**
	 * Sets the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EndDate presentation only field.
	 * @see #getEndDate
	 */
	public void setEndDate(Date value)
	{
		endDate = value;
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
	 * Returns the ChkBox presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChkBox presentation only field.
	 * @see #setChkBox
	 */
	public boolean getChkBox()
	{
		return chkBox;
	}
		
	/**
	 * Sets the ChkBox presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChkBox presentation only field.
	 * @see #getChkBox
	 */
	public void setChkBox(boolean value)
	{
		chkBox = value;
	}



	/**
	 * Selected rows for errorEventReverrIndexLine table.
	 */
	private String errorEventReverrIndexLineSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ErrorEventReverrIndexLine table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setErrorEventReverrIndexLineSelectedRows
	 */
	public String getErrorEventReverrIndexLineSelectedRows()
	{
		return errorEventReverrIndexLineSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void errorEventReverrIndexLineClearSelectedRows(ActionEvent e)	
	{
		errorEventReverrIndexLineSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ErrorEventReverrIndexLine table. 
	 * @param value the new selected rows.
	 * @see #getErrorEventReverrIndexLineSelectedRows
	 */
	public void setErrorEventReverrIndexLineSelectedRows(String value)
	{
		errorEventReverrIndexLineSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table errorEventReverrIndexLine.
	 * @return the selected object from table errorEventReverrIndexLine.
	 */
	protected ErrorEventReverrIndexLine getErrorEventReverrIndexLineSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getErrorEventReverrIndexLineSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ErrorEventReverrIndexLine)errorEventReverrIndexLineTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable errorEventReverrIndexLineData;
    
    public HtmlDataTable getErrorEventReverrIndexLineData()
    {
        return errorEventReverrIndexLineData;
    }
    
    public void setErrorEventReverrIndexLineData(HtmlDataTable errorEventReverrIndexLineData)
    {
        this.errorEventReverrIndexLineData = errorEventReverrIndexLineData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void errorEventReverrIndexLineDataClearSelectedPage()
    {
    	if (errorEventReverrIndexLineData != null)
    	errorEventReverrIndexLineData.setFirst(0);
    }
    
    private transient HtmlDataScroller errorEventReverrIndexLineDataScroller;
    
    public HtmlDataScroller getErrorEventReverrIndexLineDataScroller()
    {
        return errorEventReverrIndexLineDataScroller;
    }
    
    public void setErrorEventReverrIndexLineDataScroller(HtmlDataScroller errorEventReverrIndexLineDataScroller)
    {
        this.errorEventReverrIndexLineDataScroller = errorEventReverrIndexLineDataScroller;
    }
    
    /**
     *	Set the ErrorEventReverrIndexLineDataScroller to the last page.
     */
    public void setErrorEventReverrIndexLineDataScrollerToLastPage()
    {
		int rows = errorEventReverrIndexLineDataScroller.getRows();
		int pageCount = errorEventReverrIndexLineDataScroller.getPageCount();
		errorEventReverrIndexLineData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for errorEventReverrIndexLine table.
	 */
	protected SortHelper errorEventReverrIndexLineSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ErrorEventReverrIndexLine table.
	 * @return the SortHelper object for the ErrorEventReverrIndexLine table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getErrorEventReverrIndexLineSorter()
	{
		return errorEventReverrIndexLineSorter;
	}
	
	/**
	 * Data model for errorEventReverrIndexLine table.
	 */
	protected List errorEventReverrIndexLineTableModel = null;

    /**
	 * Returns the data model for the errorEventReverrIndexLine table.
	 * @return the data model for the errorEventReverrIndexLine table.
	 */
	public List getErrorEventReverrIndexLineTableModel()
	{	
		List valuesBO = getErrorEvent().getErrorEventReverrIndexLine();

		// Build a new list so sorting doesn't affect business object.
		errorEventReverrIndexLineTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			errorEventReverrIndexLineTableModel.add(valuesBO.get(i));
		}

		// Sort list
		errorEventReverrIndexLineSorter.sort(errorEventReverrIndexLineTableModel);

		return errorEventReverrIndexLineTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingEventsSearchOption");
	}
	

	/**
	 * Build list of choices for typeOfDate.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTypeOfDateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ErrorSearchDateType");
	}
	

	/**
	 * Build list of choices for eventType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEventTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ErrorEventCode");
	}
	

	/**
	 * Build list of choices for errorEventErrorEventReverrIndexLineDeleteFlag.
	 * @return the list of choices.
	 */
	public List<SelectItem> getErrorEventErrorEventReverrIndexLineDeleteFlagOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), ErrorEventReverrIndexLine.class, "deleteFlag");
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