package com.csc.fsg.life.webapp.avm.environment;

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
 * Basic backing bean for the ApplicationEnvironmentMaintenance event.
 */
public class ApplicationEnvironmentMaintenanceBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** AvapenModel Business Object. */
	protected AvapenModel avapenModel;
	
	/** List supporting table for object avAppEnvList. */
	protected List avAppEnvList = new ArrayList();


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
		
		avapenModel = (AvapenModel)initObject(avapenModel, AvapenModel.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ApplicationEnvironmentMaintenanceService business service.
	 * @return The service.
	 */
	public ApplicationEnvironmentMaintenanceService getApplicationEnvironmentMaintenanceService()
	{
		return (ApplicationEnvironmentMaintenanceService)getService("applicationEnvironmentMaintenanceService");
	}

	/**
	 * Returns the AvapenModel business object.
	 * @return the AvapenModel business object.
	 * @see #setAvapenModel
	 */
	public AvapenModel getAvapenModel()
	{
		return avapenModel;
	}
	
	/**
	 * Sets the AvapenModel business object.
	 * @param avapenModel the new value for the AvapenModel business object.
	 * @see #getAvapenModel
	 */
	public void setAvapenModel(AvapenModel avapenModel)
	{
		this.avapenModel = avapenModel;
	}

	/**
	 * Returns the list of avAppEnvList objects. 
	 * @return the list of avAppEnvList objects. 
	 */
	public List getavAppEnvList()
	{
		return avAppEnvList;
	}



	/**
	 * Selected rows for avAppEnvList table.
	 */
	private String avAppEnvListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the avAppEnvList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setavAppEnvListSelectedRows
	 */
	public String getavAppEnvListSelectedRows()
	{
		return avAppEnvListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void avAppEnvListClearSelectedRows(ActionEvent e)	
	{
		avAppEnvListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the avAppEnvList table. 
	 * @param value the new selected rows.
	 * @see #getavAppEnvListSelectedRows
	 */
	public void setavAppEnvListSelectedRows(String value)
	{
		avAppEnvListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table avAppEnvList.
	 * @return the selected object from table avAppEnvList.
	 */
	protected ApplicationEnvironmentIndexModel getavAppEnvListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getavAppEnvListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ApplicationEnvironmentIndexModel)avAppEnvListTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable avAppEnvListData;
    
    public HtmlDataTable getavAppEnvListData()
    {
        return avAppEnvListData;
    }
    
    public void setavAppEnvListData(HtmlDataTable avAppEnvListData)
    {
        this.avAppEnvListData = avAppEnvListData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void avAppEnvListDataClearSelectedPage()
    {
    	if (avAppEnvListData != null)
    		avAppEnvListData.setFirst(0);
    }
    
    private transient HtmlDataScroller avAppEnvListDataScroller;
    
    public HtmlDataScroller getavAppEnvListDataScroller()
    {
        return avAppEnvListDataScroller;
    }
    
    public void setavAppEnvListDataScroller(HtmlDataScroller avAppEnvListDataScroller)
    {
        this.avAppEnvListDataScroller = avAppEnvListDataScroller;
    }
    
    /**
     *	Set the avAppEnvListDataScroller to the last page.
     */
    public void setavAppEnvListDataScrollerToLastPage()
    {
		int rows = avAppEnvListDataScroller.getRows();
		int pageCount = avAppEnvListDataScroller.getPageCount();
		if (pageCount > 0)
			avAppEnvListData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for avAppEnvList table.
	 */
	protected SortHelper avAppEnvListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the avAppEnvList table.
	 * @return the SortHelper object for the avAppEnvList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getavAppEnvListSorter()
	{
		return avAppEnvListSorter;
	}
	
	/**
	 * Data model for avAppEnvList table.
	 */
	protected List avAppEnvListTableModel = null;

    /**
	 * Returns the data model for the avAppEnvList table.
	 * @return the data model for the avAppEnvList table.
	 */
	public List getavAppEnvListTableModel()
	{	
		List valuesBO = getavAppEnvList();

		// Build a new list so sorting doesn't affect business object.
		avAppEnvListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			avAppEnvListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		avAppEnvListSorter.sort(avAppEnvListTableModel);

		return avAppEnvListTableModel;
	}
	

	/**
	 * Build list of choices for avapenModelApplKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvapenModelApplKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvapenModel(), "applKey", getAvapenModel().getApplKey());
	}
	

	/**
	 * Build list of choices for avapenModelEnvrnmntKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvapenModelEnvrnmntKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvapenModel(), "envrnmntKey", getAvapenModel().getEnvrnmntKey());
	}
	

	/**
	 * Build list of choices for avapenModelFromPrmtOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvapenModelFromPrmtOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvapenModel(), "fromPrmtOption", getAvapenModel().getFromPrmtOption());
	}
	

	/**
	 * Build list of choices for avapenModelToPrmtOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvapenModelToPrmtOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvapenModel(), "toPrmtOption", getAvapenModel().getToPrmtOption());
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