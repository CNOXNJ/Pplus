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
import com.csc.fsg.life.pplus.arch.bo.AlphaSearch;
import com.csc.fsg.life.pplus.arch.bo.AlphaSearchSearchReturn;




/**
 * Basic backing bean for the AlphaSearch event.
 */
public class AlphaSearchBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "search.alpha.namesearch";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AlphaSearch Business Object. */
	protected AlphaSearch alphaSearch;
	
	/** Non-Business Object field for property page. */
	protected String page;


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
		
		alphaSearch = (AlphaSearch)initObject(alphaSearch, AlphaSearch.class);

		setInitialized(true);	
	}


	/**
	 * Returns the AlphaSearch business object.
	 * @return the AlphaSearch business object.
	 * @see #setAlphaSearch
	 */
	public AlphaSearch getAlphaSearch()
	{
		return alphaSearch;
	}
	
	/**
	 * Sets the AlphaSearch business object.
	 * @param alphaSearch the new value for the AlphaSearch business object.
	 * @see #getAlphaSearch
	 */
	public void setAlphaSearch(AlphaSearch alphaSearch)
	{
		this.alphaSearch = alphaSearch;
	}

	/**
	 * Returns the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Page presentation only field.
	 * @see #setPage
	 */
	public String getPage()
	{
		return page;
	}
		
	/**
	 * Sets the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Page presentation only field.
	 * @see #getPage
	 */
	public void setPage(String value)
	{
		page = value;
	}



	/**
	 * Selected rows for alphaSearchSearchReturn table.
	 */
	private String alphaSearchSearchReturnSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AlphaSearchSearchReturn table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAlphaSearchSearchReturnSelectedRows
	 */
	public String getAlphaSearchSearchReturnSelectedRows()
	{
		return alphaSearchSearchReturnSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void alphaSearchSearchReturnClearSelectedRows(ActionEvent e)	
	{
		alphaSearchSearchReturnSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AlphaSearchSearchReturn table. 
	 * @param value the new selected rows.
	 * @see #getAlphaSearchSearchReturnSelectedRows
	 */
	public void setAlphaSearchSearchReturnSelectedRows(String value)
	{
		alphaSearchSearchReturnSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table alphaSearchSearchReturn.
	 * @return the selected object from table alphaSearchSearchReturn.
	 */
	protected AlphaSearchSearchReturn getAlphaSearchSearchReturnSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAlphaSearchSearchReturnSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AlphaSearchSearchReturn)alphaSearchSearchReturnTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable alphaSearchSearchReturnData;
    
    public HtmlDataTable getAlphaSearchSearchReturnData()
    {
        return alphaSearchSearchReturnData;
    }
    
    public void setAlphaSearchSearchReturnData(HtmlDataTable alphaSearchSearchReturnData)
    {
        this.alphaSearchSearchReturnData = alphaSearchSearchReturnData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void alphaSearchSearchReturnDataClearSelectedPage()
    {
    	if (alphaSearchSearchReturnData != null)
    	alphaSearchSearchReturnData.setFirst(0);
    }
    
    private transient HtmlDataScroller alphaSearchSearchReturnDataScroller;
    
    public HtmlDataScroller getAlphaSearchSearchReturnDataScroller()
    {
        return alphaSearchSearchReturnDataScroller;
    }
    
    public void setAlphaSearchSearchReturnDataScroller(HtmlDataScroller alphaSearchSearchReturnDataScroller)
    {
        this.alphaSearchSearchReturnDataScroller = alphaSearchSearchReturnDataScroller;
    }
    
    /**
     *	Set the AlphaSearchSearchReturnDataScroller to the last page.
     */
    public void setAlphaSearchSearchReturnDataScrollerToLastPage()
    {
		int rows = alphaSearchSearchReturnDataScroller.getRows();
		int pageCount = alphaSearchSearchReturnDataScroller.getPageCount();
		alphaSearchSearchReturnData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for alphaSearchSearchReturn table.
	 */
	protected SortHelper alphaSearchSearchReturnSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AlphaSearchSearchReturn table.
	 * @return the SortHelper object for the AlphaSearchSearchReturn table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAlphaSearchSearchReturnSorter()
	{
		return alphaSearchSearchReturnSorter;
	}
	
	/**
	 * Data model for alphaSearchSearchReturn table.
	 */
	protected List alphaSearchSearchReturnTableModel = null;

    /**
	 * Returns the data model for the alphaSearchSearchReturn table.
	 * @return the data model for the alphaSearchSearchReturn table.
	 */
	public List getAlphaSearchSearchReturnTableModel()
	{	
		List valuesBO = getAlphaSearch().getAlphaSearchSearchReturn();

		// Build a new list so sorting doesn't affect business object.
		alphaSearchSearchReturnTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			alphaSearchSearchReturnTableModel.add(valuesBO.get(i));
		}

		// Sort list
		alphaSearchSearchReturnSorter.sort(alphaSearchSearchReturnTableModel);

		return alphaSearchSearchReturnTableModel;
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