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
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;




/**
 * Basic backing bean for the PolicyHistoryQT event.
 */
public class PolicyHistoryQTBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object PolHistPremiumModel. */
	protected List polHistPremiumModel = new ArrayList();

	/** Non-Business Object field for property showReversals. */
	protected boolean showReversals;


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
	 * This method is used to indicate that the page is displayed 
	 * in a quick view tab.
	 * 
	 * @return A flag indicating that the page supported by this  
	 *         backing bean is rendered in a quick view tab.
	 */
	@Override
	protected boolean isQuickView()
	{
		return true;
	}


	/**
	 * Returns the list of PolHistPremiumModel objects. 
	 * @return the list of PolHistPremiumModel objects. 
	 */
	public List getPolHistPremiumModel()
	{
		return polHistPremiumModel;
	}

	/**
	 * Returns the ShowReversals presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ShowReversals presentation only field.
	 * @see #setShowReversals
	 */
	public boolean getShowReversals()
	{
		return showReversals;
	}
		
	/**
	 * Sets the ShowReversals presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ShowReversals presentation only field.
	 * @see #getShowReversals
	 */
	public void setShowReversals(boolean value)
	{
		showReversals = value;
	}



	/**
	 * Selected rows for polHistPremiumModel table.
	 */
	private String polHistPremiumModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolHistPremiumModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolHistPremiumModelSelectedRows
	 */
	public String getPolHistPremiumModelSelectedRows()
	{
		return polHistPremiumModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void polHistPremiumModelClearSelectedRows(ActionEvent e)	
	{
		polHistPremiumModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolHistPremiumModel table. 
	 * @param value the new selected rows.
	 * @see #getPolHistPremiumModelSelectedRows
	 */
	public void setPolHistPremiumModelSelectedRows(String value)
	{
		polHistPremiumModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table polHistPremiumModel.
	 * @return the selected object from table polHistPremiumModel.
	 */
	protected PolHistPremiumModel getPolHistPremiumModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolHistPremiumModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolHistPremiumModel)polHistPremiumModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable polHistPremiumModelData;
    
    public HtmlDataTable getPolHistPremiumModelData()
    {
        return polHistPremiumModelData;
    }
    
    public void setPolHistPremiumModelData(HtmlDataTable polHistPremiumModelData)
    {
        this.polHistPremiumModelData = polHistPremiumModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void polHistPremiumModelDataClearSelectedPage()
    {
    	if (polHistPremiumModelData != null)
    	polHistPremiumModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller polHistPremiumModelDataScroller;
    
    public HtmlDataScroller getPolHistPremiumModelDataScroller()
    {
        return polHistPremiumModelDataScroller;
    }
    
    public void setPolHistPremiumModelDataScroller(HtmlDataScroller polHistPremiumModelDataScroller)
    {
        this.polHistPremiumModelDataScroller = polHistPremiumModelDataScroller;
    }
    
    /**
     *	Set the PolHistPremiumModelDataScroller to the last page.
     */
    public void setPolHistPremiumModelDataScrollerToLastPage()
    {
		int rows = polHistPremiumModelDataScroller.getRows();
		int pageCount = polHistPremiumModelDataScroller.getPageCount();
		polHistPremiumModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for polHistPremiumModel table.
	 */
	protected SortHelper polHistPremiumModelSorter = new SortHelper("processDate", false);

    /**
	 * Returns the SortHelper object for the PolHistPremiumModel table.
	 * @return the SortHelper object for the PolHistPremiumModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolHistPremiumModelSorter()
	{
		return polHistPremiumModelSorter;
	}
	
	/**
	 * Data model for polHistPremiumModel table.
	 */
	protected List polHistPremiumModelTableModel = null;

    /**
	 * Returns the data model for the polHistPremiumModel table.
	 * @return the data model for the polHistPremiumModel table.
	 */
	public List getPolHistPremiumModelTableModel()
	{	
		List valuesBO = getPolHistPremiumModel();

		// Build a new list so sorting doesn't affect business object.
		polHistPremiumModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			polHistPremiumModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		polHistPremiumModelSorter.sort(polHistPremiumModelTableModel);

		return polHistPremiumModelTableModel;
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