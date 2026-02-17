package com.csc.fsg.life.webapp.avm.application;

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
 * Basic backing bean for the ApplicationMaintenance event.
 */
public class ApplicationMaintenanceBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** AvapplModel Business Object. */
	protected AvapplModel avapplModel;
	
	/** List supporting table for object avApplList. */
	protected List avApplList = new ArrayList();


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
		
		avapplModel = (AvapplModel)initObject(avapplModel, AvapplModel.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ApplicationMaintenanceService business service.
	 * @return The service.
	 */
	public ApplicationMaintenanceService getApplicationMaintenanceService()
	{
		return (ApplicationMaintenanceService)getService("applicationMaintenanceService");
	}

	/**
	 * Returns the AvapplModel business object.
	 * @return the AvapplModel business object.
	 * @see #setAvapplModel
	 */
	public AvapplModel getAvapplModel()
	{
		return avapplModel;
	}
	
	/**
	 * Sets the AvapplModel business object.
	 * @param avapplModel the new value for the AvapplModel business object.
	 * @see #getAvapplModel
	 */
	public void setAvapplModel(AvapplModel avapplModel)
	{
		this.avapplModel = avapplModel;
	}

	/**
	 * Returns the list of avApplList objects. 
	 * @return the list of avApplList objects. 
	 */
	public List getavApplList()
	{
		return avApplList;
	}



	/**
	 * Selected rows for avApplList table.
	 */
	private String avApplListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the avApplList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setavApplListSelectedRows
	 */
	public String getavApplListSelectedRows()
	{
		return avApplListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void avApplListClearSelectedRows(ActionEvent e)	
	{
		avApplListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the avApplList table. 
	 * @param value the new selected rows.
	 * @see #getavApplListSelectedRows
	 */
	public void setavApplListSelectedRows(String value)
	{
		avApplListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table avApplList.
	 * @return the selected object from table avApplList.
	 */
	protected AvapplModel getavApplListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getavApplListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AvapplModel)avApplListTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable avApplListData;
    
    public HtmlDataTable getavApplListData()
    {
        return avApplListData;
    }
    
    public void setavApplListData(HtmlDataTable avApplListData)
    {
        this.avApplListData = avApplListData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void avApplListDataClearSelectedPage()
    {
    	if (avApplListData != null)
    		avApplListData.setFirst(0);
    }
    
    private transient HtmlDataScroller avApplListDataScroller;
    
    public HtmlDataScroller getavApplListDataScroller()
    {
        return avApplListDataScroller;
    }
    
    public void setavApplListDataScroller(HtmlDataScroller avApplListDataScroller)
    {
        this.avApplListDataScroller = avApplListDataScroller;
    }
    
    /**
     *	Set the avApplListDataScroller to the last page.
     */
    public void setavApplListDataScrollerToLastPage()
    {
		int rows = avApplListDataScroller.getRows();
		int pageCount = avApplListDataScroller.getPageCount();
		if (pageCount > 0)
			avApplListData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for avApplList table.
	 */
	protected SortHelper avApplListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the avApplList table.
	 * @return the SortHelper object for the avApplList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getavApplListSorter()
	{
		return avApplListSorter;
	}
	
	/**
	 * Data model for avApplList table.
	 */
	protected List avApplListTableModel = null;

    /**
	 * Returns the data model for the avApplList table.
	 * @return the data model for the avApplList table.
	 */
	public List getavApplListTableModel()
	{	
		List valuesBO = getavApplList();

		// Build a new list so sorting doesn't affect business object.
		avApplListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			avApplListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		avApplListSorter.sort(avApplListTableModel);

		return avApplListTableModel;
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