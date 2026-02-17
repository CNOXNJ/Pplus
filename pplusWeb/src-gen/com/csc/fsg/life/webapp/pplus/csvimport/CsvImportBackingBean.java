package com.csc.fsg.life.webapp.pplus.csvimport;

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
import org.richfaces.model.UploadItem;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects



// business services
import com.csc.fsg.life.pplus.arch.service.CsvImportService;

/**
 * Basic backing bean for the CsvImport event.
 */
public class CsvImportBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "reports.import.csvimport";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object OutputSummary. */
	protected List outputSummary = new ArrayList();

	/** Non-Business Object field for property uploadFiles. */
	protected ArrayList<UploadItem> uploadFiles = new ArrayList<UploadItem>();

	/** Non-Business Object field for property importPercentageComplete. */
	protected Double importPercentageComplete;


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
	 * Gets the CsvImportService business service.
	 * @return The service.
	 */
	public CsvImportService getCsvImportService()
	{
		return (CsvImportService)getService("csvImportService");
	}

	/**
	 * Returns the list of OutputSummary objects. 
	 * @return the list of OutputSummary objects. 
	 */
	public List getOutputSummary()
	{
		return outputSummary;
	}

	/**
	 * Returns the UploadFiles presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UploadFiles presentation only field.
	 * @see #setUploadFiles
	 */
	public ArrayList<UploadItem> getUploadFiles()
	{
		return uploadFiles;
	}
		
	/**
	 * Sets the UploadFiles presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UploadFiles presentation only field.
	 * @see #getUploadFiles
	 */
	public void setUploadFiles(ArrayList<UploadItem> value)
	{
		uploadFiles = value;
	}

	/**
	 * Returns the ImportPercentageComplete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ImportPercentageComplete presentation only field.
	 * @see #setImportPercentageComplete
	 */
	public Double getImportPercentageComplete()
	{
		return importPercentageComplete;
	}
		
	/**
	 * Sets the ImportPercentageComplete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ImportPercentageComplete presentation only field.
	 * @see #getImportPercentageComplete
	 */
	public void setImportPercentageComplete(Double value)
	{
		importPercentageComplete = value;
	}



	/**
	 * Selected rows for outputSummary table.
	 */
	private String outputSummarySelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the OutputSummary table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setOutputSummarySelectedRows
	 */
	public String getOutputSummarySelectedRows()
	{
		return outputSummarySelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void outputSummaryClearSelectedRows(ActionEvent e)	
	{
		outputSummarySelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the OutputSummary table. 
	 * @param value the new selected rows.
	 * @see #getOutputSummarySelectedRows
	 */
	public void setOutputSummarySelectedRows(String value)
	{
		outputSummarySelectedRows = value;
	}
	
	/**
	 * Get the selected object from table outputSummary.
	 * @return the selected object from table outputSummary.
	 */
	protected CsvImportReportPresentation getOutputSummarySelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getOutputSummarySelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CsvImportReportPresentation)outputSummaryTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable outputSummaryData;
    
    public HtmlDataTable getOutputSummaryData()
    {
        return outputSummaryData;
    }
    
    public void setOutputSummaryData(HtmlDataTable outputSummaryData)
    {
        this.outputSummaryData = outputSummaryData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void outputSummaryDataClearSelectedPage()
    {
    	if (outputSummaryData != null)
    	outputSummaryData.setFirst(0);
    }
    
    private transient HtmlDataScroller outputSummaryDataScroller;
    
    public HtmlDataScroller getOutputSummaryDataScroller()
    {
        return outputSummaryDataScroller;
    }
    
    public void setOutputSummaryDataScroller(HtmlDataScroller outputSummaryDataScroller)
    {
        this.outputSummaryDataScroller = outputSummaryDataScroller;
    }
    
    /**
     *	Set the OutputSummaryDataScroller to the last page.
     */
    public void setOutputSummaryDataScrollerToLastPage()
    {
		int rows = outputSummaryDataScroller.getRows();
		int pageCount = outputSummaryDataScroller.getPageCount();
		outputSummaryData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for outputSummary table.
	 */
	protected SortHelper outputSummarySorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the OutputSummary table.
	 * @return the SortHelper object for the OutputSummary table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOutputSummarySorter()
	{
		return outputSummarySorter;
	}
	
	/**
	 * Data model for outputSummary table.
	 */
	protected List outputSummaryTableModel = null;

    /**
	 * Returns the data model for the outputSummary table.
	 * @return the data model for the outputSummary table.
	 */
	public List getOutputSummaryTableModel()
	{	
		List valuesBO = getOutputSummary();

		// Build a new list so sorting doesn't affect business object.
		outputSummaryTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			outputSummaryTableModel.add(valuesBO.get(i));
		}

		// Sort list
		outputSummarySorter.sort(outputSummaryTableModel);

		return outputSummaryTableModel;
	}
	

	/**
	 * Build list of choices for outputSummaryEntityTypeText.
	 * @return the list of choices.
	 */
	public List<SelectItem> getOutputSummaryEntityTypeTextOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), CsvImportReportPresentation.class, "entityTypeText");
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