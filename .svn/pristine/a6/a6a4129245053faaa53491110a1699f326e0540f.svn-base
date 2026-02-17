package com.csc.fsg.life.webapp.pplus.policy;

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
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;




/**
 * Basic backing bean for the PreCalcCompensationHistory event.
 */
public class PreCalcCompensationHistoryBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.cajxhistory";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object AgthistModel. */
	protected List agthistModel = new ArrayList();

	/** Non-Business Object field for property scrollInstruction. */
	protected String scrollInstruction;

	/** Non-Business Object field for property searchTypeOption. */
	protected String searchTypeOption;

	/** Non-Business Object field for property dateSearchType. */
	protected String dateSearchType;

	/** Non-Business Object field for property startDate. */
	protected Date startDate;

	/** Non-Business Object field for property endDate. */
	protected Date endDate;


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
		

		
		// Presentation only default values
		searchTypeOption = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchOptions");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "PendingPaySearchDateOptions");
		setInitialized(true);	
	}


	/**
	 * Returns the list of AgthistModel objects. 
	 * @return the list of AgthistModel objects. 
	 */
	public List getAgthistModel()
	{
		return agthistModel;
	}

	/**
	 * Returns the ScrollInstruction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ScrollInstruction presentation only field.
	 * @see #setScrollInstruction
	 */
	public String getScrollInstruction()
	{
		return scrollInstruction;
	}
		
	/**
	 * Sets the ScrollInstruction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ScrollInstruction presentation only field.
	 * @see #getScrollInstruction
	 */
	public void setScrollInstruction(String value)
	{
		scrollInstruction = value;
	}

	/**
	 * Returns the SearchTypeOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchTypeOption presentation only field.
	 * @see #setSearchTypeOption
	 */
	public String getSearchTypeOption()
	{
		return searchTypeOption;
	}
		
	/**
	 * Sets the SearchTypeOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchTypeOption presentation only field.
	 * @see #getSearchTypeOption
	 */
	public void setSearchTypeOption(String value)
	{
		searchTypeOption = value;
	}

	/**
	 * Returns the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DateSearchType presentation only field.
	 * @see #setDateSearchType
	 */
	public String getDateSearchType()
	{
		return dateSearchType;
	}
		
	/**
	 * Sets the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DateSearchType presentation only field.
	 * @see #getDateSearchType
	 */
	public void setDateSearchType(String value)
	{
		dateSearchType = value;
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
	 * Selected rows for agthistModel table.
	 */
	private String agthistModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgthistModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgthistModelSelectedRows
	 */
	public String getAgthistModelSelectedRows()
	{
		return agthistModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agthistModelClearSelectedRows(ActionEvent e)	
	{
		agthistModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgthistModel table. 
	 * @param value the new selected rows.
	 * @see #getAgthistModelSelectedRows
	 */
	public void setAgthistModelSelectedRows(String value)
	{
		agthistModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agthistModel.
	 * @return the selected object from table agthistModel.
	 */
	protected AgthistModel getAgthistModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgthistModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgthistModel)agthistModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable agthistModelData;
    
    public HtmlDataTable getAgthistModelData()
    {
        return agthistModelData;
    }
    
    public void setAgthistModelData(HtmlDataTable agthistModelData)
    {
        this.agthistModelData = agthistModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agthistModelDataClearSelectedPage()
    {
    	if (agthistModelData != null)
    	agthistModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller agthistModelDataScroller;
    
    public HtmlDataScroller getAgthistModelDataScroller()
    {
        return agthistModelDataScroller;
    }
    
    public void setAgthistModelDataScroller(HtmlDataScroller agthistModelDataScroller)
    {
        this.agthistModelDataScroller = agthistModelDataScroller;
    }
    
    /**
     *	Set the AgthistModelDataScroller to the last page.
     */
    public void setAgthistModelDataScrollerToLastPage()
    {
		int rows = agthistModelDataScroller.getRows();
		int pageCount = agthistModelDataScroller.getPageCount();
		agthistModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for agthistModel table.
	 */
	protected SortHelper agthistModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgthistModel table.
	 * @return the SortHelper object for the AgthistModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgthistModelSorter()
	{
		return agthistModelSorter;
	}
	
	/**
	 * Data model for agthistModel table.
	 */
	protected List agthistModelTableModel = null;

    /**
	 * Returns the data model for the agthistModel table.
	 * @return the data model for the agthistModel table.
	 */
	public List getAgthistModelTableModel()
	{	
		List valuesBO = getAgthistModel();

		// Build a new list so sorting doesn't affect business object.
		agthistModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agthistModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agthistModelSorter.sort(agthistModelTableModel);

		return agthistModelTableModel;
	}
	

	/**
	 * Build list of choices for searchTypeOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySearchOptions");
	}
	

	/**
	 * Build list of choices for dateSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingPaySearchDateOptions");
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