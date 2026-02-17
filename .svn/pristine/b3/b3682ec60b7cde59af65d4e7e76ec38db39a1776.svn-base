package com.csc.fsg.life.webapp.avm.page;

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
 * Basic backing bean for the PageMaintenance event.
 */
public class PageMaintenanceBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** AvailablePagesModel Business Object. */
	protected AvailablePagesModel availablePagesModel;
	
	/** List supporting table for object PageIndex. */
	protected List pageIndex = new ArrayList();

	/** Presentation only field for property applicationId. */
	protected String applicationId;
	
	/** Presentation only field for property searchText. */
	protected String searchText;
	
	/** Presentation only field for property pageSearchOption. */
	protected String pageSearchOption;
	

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
		
		availablePagesModel = (AvailablePagesModel)initObject(availablePagesModel, AvailablePagesModel.class);

		
		// Presentation only default values
		pageSearchOption = SelectHelper.getDefaultValue(getUserContext(), "PageSearchBy");
		setInitialized(true);	
	}

	/**
	 * Gets the PageMaintenanceService business service.
	 * @return The service.
	 */
	public PageMaintenanceService getPageMaintenanceService()
	{
		return (PageMaintenanceService)getService("pageMaintenanceService");
	}

	/**
	 * Returns the AvailablePagesModel business object.
	 * @return the AvailablePagesModel business object.
	 * @see #setAvailablePagesModel
	 */
	public AvailablePagesModel getAvailablePagesModel()
	{
		return availablePagesModel;
	}
	
	/**
	 * Sets the AvailablePagesModel business object.
	 * @param availablePagesModel the new value for the AvailablePagesModel business object.
	 * @see #getAvailablePagesModel
	 */
	public void setAvailablePagesModel(AvailablePagesModel availablePagesModel)
	{
		this.availablePagesModel = availablePagesModel;
	}

	/**
	 * Returns the list of PageIndex objects. 
	 * @return the list of PageIndex objects. 
	 */
	public List getPageIndex()
	{
		return pageIndex;
	}

	/**
	 * Returns the ApplicationId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ApplicationId presentation only field.
	 * @see #setApplicationId
	 */
	public String getApplicationId()
	{
		return applicationId;
	}
		
	/**
	 * Sets the ApplicationId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ApplicationId presentation only field.
	 * @see #getApplicationId
	 */
	public void setApplicationId(String value)
	{
		applicationId = value;
	}

	/**
	 * Returns the SearchText presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchText presentation only field.
	 * @see #setSearchText
	 */
	public String getSearchText()
	{
		return searchText;
	}
		
	/**
	 * Sets the SearchText presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchText presentation only field.
	 * @see #getSearchText
	 */
	public void setSearchText(String value)
	{
		searchText = value;
	}

	/**
	 * Returns the PageSearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PageSearchOption presentation only field.
	 * @see #setPageSearchOption
	 */
	public String getPageSearchOption()
	{
		return pageSearchOption;
	}
		
	/**
	 * Sets the PageSearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PageSearchOption presentation only field.
	 * @see #getPageSearchOption
	 */
	public void setPageSearchOption(String value)
	{
		pageSearchOption = value;
	}



	/**
	 * Selected rows for pageIndex table.
	 */
	private String pageIndexSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PageIndex table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPageIndexSelectedRows
	 */
	public String getPageIndexSelectedRows()
	{
		return pageIndexSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void pageIndexClearSelectedRows(ActionEvent e)	
	{
		pageIndexSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PageIndex table. 
	 * @param value the new selected rows.
	 * @see #getPageIndexSelectedRows
	 */
	public void setPageIndexSelectedRows(String value)
	{
		pageIndexSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table pageIndex.
	 * @return the selected object from table pageIndex.
	 */
	protected AvailablePagesModel getPageIndexSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPageIndexSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AvailablePagesModel)pageIndexTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable pageIndexData;
    
    public HtmlDataTable getPageIndexData()
    {
        return pageIndexData;
    }
    
    public void setPageIndexData(HtmlDataTable pageIndexData)
    {
        this.pageIndexData = pageIndexData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void pageIndexDataClearSelectedPage()
    {
    	if (pageIndexData != null)
    		pageIndexData.setFirst(0);
    }
    
    private transient HtmlDataScroller pageIndexDataScroller;
    
    public HtmlDataScroller getPageIndexDataScroller()
    {
        return pageIndexDataScroller;
    }
    
    public void setPageIndexDataScroller(HtmlDataScroller pageIndexDataScroller)
    {
        this.pageIndexDataScroller = pageIndexDataScroller;
    }
    
    /**
     *	Set the PageIndexDataScroller to the last page.
     */
    public void setPageIndexDataScrollerToLastPage()
    {
		int rows = pageIndexDataScroller.getRows();
		int pageCount = pageIndexDataScroller.getPageCount();
		if (pageCount > 0)
			pageIndexData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for pageIndex table.
	 */
	protected SortHelper pageIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PageIndex table.
	 * @return the SortHelper object for the PageIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPageIndexSorter()
	{
		return pageIndexSorter;
	}
	
	/**
	 * Data model for pageIndex table.
	 */
	protected List pageIndexTableModel = null;

    /**
	 * Returns the data model for the pageIndex table.
	 * @return the data model for the pageIndex table.
	 */
	public List getPageIndexTableModel()
	{	
		List valuesBO = getPageIndex();

		// Build a new list so sorting doesn't affect business object.
		pageIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			pageIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		pageIndexSorter.sort(pageIndexTableModel);

		return pageIndexTableModel;
	}
	

	/**
	 * Build list of choices for applicationId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getApplicationIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for pageSearchOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPageSearchOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PageSearchBy");
	}
	

	/**
	 * Build list of choices for availablePagesModelApplKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvailablePagesModelApplKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvailablePagesModel(), "applKey", getAvailablePagesModel().getApplKey());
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