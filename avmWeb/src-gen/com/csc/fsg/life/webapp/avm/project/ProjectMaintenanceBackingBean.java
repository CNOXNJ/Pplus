package com.csc.fsg.life.webapp.avm.project;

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
 * Basic backing bean for the ProjectMaintenance event.
 */
public class ProjectMaintenanceBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** ProjectIndexModel Business Object. */
	protected ProjectIndexModel projectIndexModel;
	
	/** List supporting table for object avProjectList. */
	protected List avProjectList = new ArrayList();

	/** Presentation only field for property applicationId. */
	protected String applicationId;
	
	/** Presentation only field for property viewDisabledProjects. */
	protected boolean viewDisabledProjects;
	
	/** Presentation only field for property searchText. */
	protected String searchText;
	
	/** Presentation only field for property projectSearchOption. */
	protected String projectSearchOption;
	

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
		
		projectIndexModel = (ProjectIndexModel)initObject(projectIndexModel, ProjectIndexModel.class);

		
		// Presentation only default values
		projectSearchOption = SelectHelper.getDefaultValue(getUserContext(), "ProjectSearchBy");
		setInitialized(true);	
	}

	/**
	 * Gets the ProjectMaintenanceService business service.
	 * @return The service.
	 */
	public ProjectMaintenanceService getProjectMaintenanceService()
	{
		return (ProjectMaintenanceService)getService("projectMaintenanceService");
	}

	/**
	 * Returns the ProjectIndexModel business object.
	 * @return the ProjectIndexModel business object.
	 * @see #setProjectIndexModel
	 */
	public ProjectIndexModel getProjectIndexModel()
	{
		return projectIndexModel;
	}
	
	/**
	 * Sets the ProjectIndexModel business object.
	 * @param projectIndexModel the new value for the ProjectIndexModel business object.
	 * @see #getProjectIndexModel
	 */
	public void setProjectIndexModel(ProjectIndexModel projectIndexModel)
	{
		this.projectIndexModel = projectIndexModel;
	}

	/**
	 * Returns the list of avProjectList objects. 
	 * @return the list of avProjectList objects. 
	 */
	public List getavProjectList()
	{
		return avProjectList;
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
	 * Returns the ViewDisabledProjects presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ViewDisabledProjects presentation only field.
	 * @see #setViewDisabledProjects
	 */
	public boolean getViewDisabledProjects()
	{
		return viewDisabledProjects;
	}
		
	/**
	 * Sets the ViewDisabledProjects presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ViewDisabledProjects presentation only field.
	 * @see #getViewDisabledProjects
	 */
	public void setViewDisabledProjects(boolean value)
	{
		viewDisabledProjects = value;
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
	 * Returns the ProjectSearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProjectSearchOption presentation only field.
	 * @see #setProjectSearchOption
	 */
	public String getProjectSearchOption()
	{
		return projectSearchOption;
	}
		
	/**
	 * Sets the ProjectSearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProjectSearchOption presentation only field.
	 * @see #getProjectSearchOption
	 */
	public void setProjectSearchOption(String value)
	{
		projectSearchOption = value;
	}



	/**
	 * Selected rows for avProjectList table.
	 */
	private String avProjectListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the avProjectList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setavProjectListSelectedRows
	 */
	public String getavProjectListSelectedRows()
	{
		return avProjectListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void avProjectListClearSelectedRows(ActionEvent e)	
	{
		avProjectListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the avProjectList table. 
	 * @param value the new selected rows.
	 * @see #getavProjectListSelectedRows
	 */
	public void setavProjectListSelectedRows(String value)
	{
		avProjectListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table avProjectList.
	 * @return the selected object from table avProjectList.
	 */
	protected ProjectIndexModel getavProjectListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getavProjectListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProjectIndexModel)avProjectListTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable avProjectListData;
    
    public HtmlDataTable getavProjectListData()
    {
        return avProjectListData;
    }
    
    public void setavProjectListData(HtmlDataTable avProjectListData)
    {
        this.avProjectListData = avProjectListData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void avProjectListDataClearSelectedPage()
    {
    	if (avProjectListData != null)
    		avProjectListData.setFirst(0);
    }
    
    private transient HtmlDataScroller avProjectListDataScroller;
    
    public HtmlDataScroller getavProjectListDataScroller()
    {
        return avProjectListDataScroller;
    }
    
    public void setavProjectListDataScroller(HtmlDataScroller avProjectListDataScroller)
    {
        this.avProjectListDataScroller = avProjectListDataScroller;
    }
    
    /**
     *	Set the avProjectListDataScroller to the last page.
     */
    public void setavProjectListDataScrollerToLastPage()
    {
		int rows = avProjectListDataScroller.getRows();
		int pageCount = avProjectListDataScroller.getPageCount();
		if (pageCount > 0)
			avProjectListData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for avProjectList table.
	 */
	protected SortHelper avProjectListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the avProjectList table.
	 * @return the SortHelper object for the avProjectList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getavProjectListSorter()
	{
		return avProjectListSorter;
	}
	
	/**
	 * Data model for avProjectList table.
	 */
	protected List avProjectListTableModel = null;

    /**
	 * Returns the data model for the avProjectList table.
	 * @return the data model for the avProjectList table.
	 */
	public List getavProjectListTableModel()
	{	
		List valuesBO = getavProjectList();

		// Build a new list so sorting doesn't affect business object.
		avProjectListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			avProjectListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		avProjectListSorter.sort(avProjectListTableModel);

		return avProjectListTableModel;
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
	 * Build list of choices for projectSearchOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProjectSearchOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProjectSearchBy");
	}
	

	/**
	 * Build list of choices for projectIndexModelApplKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProjectIndexModelApplKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProjectIndexModel(), "applKey", getProjectIndexModel().getApplKey());
	}
	

	/**
	 * Build list of choices for projectIndexModelStatusInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProjectIndexModelStatusIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProjectIndexModel(), "statusInd", getProjectIndexModel().getStatusInd());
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