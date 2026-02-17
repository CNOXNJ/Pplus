package com.csc.fsg.life.webapp.pplus.batchevent;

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



// business services
import com.csc.fsg.life.pplus.arch.service.BatchEventsIndexService;

/**
 * Basic backing bean for the BatchEventsIndex event.
 */
public class BatchEventsIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "reports.import.index";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object BatchEventsIndexPresentation. */
	protected List batchEventsIndexPresentation = new ArrayList();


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
		

		setInitialized(true);	
	}

	/**
	 * Gets the BatchEventsIndexService business service.
	 * @return The service.
	 */
	public BatchEventsIndexService getBatchEventsIndexService()
	{
		return (BatchEventsIndexService)getService("batchEventsIndexService");
	}

	/**
	 * Returns the list of BatchEventsIndexPresentation objects. 
	 * @return the list of BatchEventsIndexPresentation objects. 
	 */
	public List getBatchEventsIndexPresentation()
	{
		return batchEventsIndexPresentation;
	}



	/**
	 * Selected rows for batchEventsIndexPresentation table.
	 */
	private String batchEventsIndexPresentationSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the BatchEventsIndexPresentation table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setBatchEventsIndexPresentationSelectedRows
	 */
	public String getBatchEventsIndexPresentationSelectedRows()
	{
		return batchEventsIndexPresentationSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void batchEventsIndexPresentationClearSelectedRows(ActionEvent e)	
	{
		batchEventsIndexPresentationSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the BatchEventsIndexPresentation table. 
	 * @param value the new selected rows.
	 * @see #getBatchEventsIndexPresentationSelectedRows
	 */
	public void setBatchEventsIndexPresentationSelectedRows(String value)
	{
		batchEventsIndexPresentationSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table batchEventsIndexPresentation.
	 * @return the selected object from table batchEventsIndexPresentation.
	 */
	protected BatchEventsIndexPresentation getBatchEventsIndexPresentationSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getBatchEventsIndexPresentationSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (BatchEventsIndexPresentation)batchEventsIndexPresentationTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable batchEventsIndexPresentationData;
    
    public HtmlDataTable getBatchEventsIndexPresentationData()
    {
        return batchEventsIndexPresentationData;
    }
    
    public void setBatchEventsIndexPresentationData(HtmlDataTable batchEventsIndexPresentationData)
    {
        this.batchEventsIndexPresentationData = batchEventsIndexPresentationData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void batchEventsIndexPresentationDataClearSelectedPage()
    {
    	if (batchEventsIndexPresentationData != null)
    	batchEventsIndexPresentationData.setFirst(0);
    }
    
    private transient HtmlDataScroller batchEventsIndexPresentationDataScroller;
    
    public HtmlDataScroller getBatchEventsIndexPresentationDataScroller()
    {
        return batchEventsIndexPresentationDataScroller;
    }
    
    public void setBatchEventsIndexPresentationDataScroller(HtmlDataScroller batchEventsIndexPresentationDataScroller)
    {
        this.batchEventsIndexPresentationDataScroller = batchEventsIndexPresentationDataScroller;
    }
    
    /**
     *	Set the BatchEventsIndexPresentationDataScroller to the last page.
     */
    public void setBatchEventsIndexPresentationDataScrollerToLastPage()
    {
		int rows = batchEventsIndexPresentationDataScroller.getRows();
		int pageCount = batchEventsIndexPresentationDataScroller.getPageCount();
		batchEventsIndexPresentationData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for batchEventsIndexPresentation table.
	 */
	protected SortHelper batchEventsIndexPresentationSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the BatchEventsIndexPresentation table.
	 * @return the SortHelper object for the BatchEventsIndexPresentation table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getBatchEventsIndexPresentationSorter()
	{
		return batchEventsIndexPresentationSorter;
	}
	
	/**
	 * Data model for batchEventsIndexPresentation table.
	 */
	protected List batchEventsIndexPresentationTableModel = null;

    /**
	 * Returns the data model for the batchEventsIndexPresentation table.
	 * @return the data model for the batchEventsIndexPresentation table.
	 */
	public List getBatchEventsIndexPresentationTableModel()
	{	
		List valuesBO = getBatchEventsIndexPresentation();

		// Build a new list so sorting doesn't affect business object.
		batchEventsIndexPresentationTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			batchEventsIndexPresentationTableModel.add(valuesBO.get(i));
		}

		// Sort list
		batchEventsIndexPresentationSorter.sort(batchEventsIndexPresentationTableModel);

		return batchEventsIndexPresentationTableModel;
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