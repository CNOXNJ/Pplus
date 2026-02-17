package com.csc.fsg.life.webapp.avm.applicationenvironment;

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
 * Basic backing bean for the ApplicationEnvironmentPageMaintenance event.
 */
public class ApplicationEnvironmentPageMaintenanceBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** ApplicationEnvironmentPageIndexModel Business Object. */
	protected ApplicationEnvironmentPageIndexModel applicationEnvironmentPageIndexModel;
	
	/** List supporting table for object AvmAppEnvPageList. */
	protected List avmAppEnvPageList = new ArrayList();

	/** List supporting table for object AttachAppEnvPageList. */
	protected List attachAppEnvPageList = new ArrayList();

	/** List supporting table for object PageFields. */
	protected List pageFields = new ArrayList();

	/** Presentation only field for property searchText. */
	protected String searchText;
	
	/** Presentation only field for property searchOption. */
	protected String searchOption;
	
	/** Presentation only field for property attachSearchText. */
	protected String attachSearchText;
	
	/** Presentation only field for property attachSearchOption. */
	protected String attachSearchOption;
	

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
		
		applicationEnvironmentPageIndexModel = (ApplicationEnvironmentPageIndexModel)initObject(applicationEnvironmentPageIndexModel, ApplicationEnvironmentPageIndexModel.class);

		setInitialized(true);	
	}


	/**
	 * Returns the ApplicationEnvironmentPageIndexModel business object.
	 * @return the ApplicationEnvironmentPageIndexModel business object.
	 * @see #setApplicationEnvironmentPageIndexModel
	 */
	public ApplicationEnvironmentPageIndexModel getApplicationEnvironmentPageIndexModel()
	{
		return applicationEnvironmentPageIndexModel;
	}
	
	/**
	 * Sets the ApplicationEnvironmentPageIndexModel business object.
	 * @param applicationEnvironmentPageIndexModel the new value for the ApplicationEnvironmentPageIndexModel business object.
	 * @see #getApplicationEnvironmentPageIndexModel
	 */
	public void setApplicationEnvironmentPageIndexModel(ApplicationEnvironmentPageIndexModel applicationEnvironmentPageIndexModel)
	{
		this.applicationEnvironmentPageIndexModel = applicationEnvironmentPageIndexModel;
	}

	/**
	 * Returns the list of AvmAppEnvPageList objects. 
	 * @return the list of AvmAppEnvPageList objects. 
	 */
	public List getAvmAppEnvPageList()
	{
		return avmAppEnvPageList;
	}

	/**
	 * Returns the list of AttachAppEnvPageList objects. 
	 * @return the list of AttachAppEnvPageList objects. 
	 */
	public List getAttachAppEnvPageList()
	{
		return attachAppEnvPageList;
	}

	/**
	 * Returns the list of PageFields objects. 
	 * @return the list of PageFields objects. 
	 */
	public List getPageFields()
	{
		return pageFields;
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
	 * Returns the SearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchOption presentation only field.
	 * @see #setSearchOption
	 */
	public String getSearchOption()
	{
		return searchOption;
	}
		
	/**
	 * Sets the SearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchOption presentation only field.
	 * @see #getSearchOption
	 */
	public void setSearchOption(String value)
	{
		searchOption = value;
	}

	/**
	 * Returns the AttachSearchText presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AttachSearchText presentation only field.
	 * @see #setAttachSearchText
	 */
	public String getAttachSearchText()
	{
		return attachSearchText;
	}
		
	/**
	 * Sets the AttachSearchText presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AttachSearchText presentation only field.
	 * @see #getAttachSearchText
	 */
	public void setAttachSearchText(String value)
	{
		attachSearchText = value;
	}

	/**
	 * Returns the AttachSearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AttachSearchOption presentation only field.
	 * @see #setAttachSearchOption
	 */
	public String getAttachSearchOption()
	{
		return attachSearchOption;
	}
		
	/**
	 * Sets the AttachSearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AttachSearchOption presentation only field.
	 * @see #getAttachSearchOption
	 */
	public void setAttachSearchOption(String value)
	{
		attachSearchOption = value;
	}



	/**
	 * Selected rows for avmAppEnvPageList table.
	 */
	private String avmAppEnvPageListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AvmAppEnvPageList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAvmAppEnvPageListSelectedRows
	 */
	public String getAvmAppEnvPageListSelectedRows()
	{
		return avmAppEnvPageListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void avmAppEnvPageListClearSelectedRows(ActionEvent e)	
	{
		avmAppEnvPageListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AvmAppEnvPageList table. 
	 * @param value the new selected rows.
	 * @see #getAvmAppEnvPageListSelectedRows
	 */
	public void setAvmAppEnvPageListSelectedRows(String value)
	{
		avmAppEnvPageListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table avmAppEnvPageList.
	 * @return the selected object from table avmAppEnvPageList.
	 */
	protected ApplicationEnvironmentPageIndexModel getAvmAppEnvPageListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAvmAppEnvPageListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ApplicationEnvironmentPageIndexModel)avmAppEnvPageListTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable avmAppEnvPageListData;
    
    public HtmlDataTable getAvmAppEnvPageListData()
    {
        return avmAppEnvPageListData;
    }
    
    public void setAvmAppEnvPageListData(HtmlDataTable avmAppEnvPageListData)
    {
        this.avmAppEnvPageListData = avmAppEnvPageListData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void avmAppEnvPageListDataClearSelectedPage()
    {
    	if (avmAppEnvPageListData != null)
    		avmAppEnvPageListData.setFirst(0);
    }
    
    private transient HtmlDataScroller avmAppEnvPageListDataScroller;
    
    public HtmlDataScroller getAvmAppEnvPageListDataScroller()
    {
        return avmAppEnvPageListDataScroller;
    }
    
    public void setAvmAppEnvPageListDataScroller(HtmlDataScroller avmAppEnvPageListDataScroller)
    {
        this.avmAppEnvPageListDataScroller = avmAppEnvPageListDataScroller;
    }
    
    /**
     *	Set the AvmAppEnvPageListDataScroller to the last page.
     */
    public void setAvmAppEnvPageListDataScrollerToLastPage()
    {
		int rows = avmAppEnvPageListDataScroller.getRows();
		int pageCount = avmAppEnvPageListDataScroller.getPageCount();
		if (pageCount > 0)
			avmAppEnvPageListData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for avmAppEnvPageList table.
	 */
	protected SortHelper avmAppEnvPageListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AvmAppEnvPageList table.
	 * @return the SortHelper object for the AvmAppEnvPageList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAvmAppEnvPageListSorter()
	{
		return avmAppEnvPageListSorter;
	}
	
	/**
	 * Data model for avmAppEnvPageList table.
	 */
	protected List avmAppEnvPageListTableModel = null;

    /**
	 * Returns the data model for the avmAppEnvPageList table.
	 * @return the data model for the avmAppEnvPageList table.
	 */
	public List getAvmAppEnvPageListTableModel()
	{	
		List valuesBO = getAvmAppEnvPageList();

		// Build a new list so sorting doesn't affect business object.
		avmAppEnvPageListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			avmAppEnvPageListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		avmAppEnvPageListSorter.sort(avmAppEnvPageListTableModel);

		return avmAppEnvPageListTableModel;
	}
	


	/**
	 * Selected rows for attachAppEnvPageList table.
	 */
	private String attachAppEnvPageListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AttachAppEnvPageList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAttachAppEnvPageListSelectedRows
	 */
	public String getAttachAppEnvPageListSelectedRows()
	{
		return attachAppEnvPageListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void attachAppEnvPageListClearSelectedRows(ActionEvent e)	
	{
		attachAppEnvPageListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AttachAppEnvPageList table. 
	 * @param value the new selected rows.
	 * @see #getAttachAppEnvPageListSelectedRows
	 */
	public void setAttachAppEnvPageListSelectedRows(String value)
	{
		attachAppEnvPageListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table attachAppEnvPageList.
	 * @return the selected object from table attachAppEnvPageList.
	 */
	protected AvpageModel getAttachAppEnvPageListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAttachAppEnvPageListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AvpageModel)attachAppEnvPageListTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable attachAppEnvPageListData;
    
    public HtmlDataTable getAttachAppEnvPageListData()
    {
        return attachAppEnvPageListData;
    }
    
    public void setAttachAppEnvPageListData(HtmlDataTable attachAppEnvPageListData)
    {
        this.attachAppEnvPageListData = attachAppEnvPageListData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void attachAppEnvPageListDataClearSelectedPage()
    {
    	if (attachAppEnvPageListData != null)
    		attachAppEnvPageListData.setFirst(0);
    }
    
    private transient HtmlDataScroller attachAppEnvPageListDataScroller;
    
    public HtmlDataScroller getAttachAppEnvPageListDataScroller()
    {
        return attachAppEnvPageListDataScroller;
    }
    
    public void setAttachAppEnvPageListDataScroller(HtmlDataScroller attachAppEnvPageListDataScroller)
    {
        this.attachAppEnvPageListDataScroller = attachAppEnvPageListDataScroller;
    }
    
    /**
     *	Set the AttachAppEnvPageListDataScroller to the last page.
     */
    public void setAttachAppEnvPageListDataScrollerToLastPage()
    {
		int rows = attachAppEnvPageListDataScroller.getRows();
		int pageCount = attachAppEnvPageListDataScroller.getPageCount();
		if (pageCount > 0)
			attachAppEnvPageListData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for attachAppEnvPageList table.
	 */
	protected SortHelper attachAppEnvPageListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AttachAppEnvPageList table.
	 * @return the SortHelper object for the AttachAppEnvPageList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAttachAppEnvPageListSorter()
	{
		return attachAppEnvPageListSorter;
	}
	
	/**
	 * Data model for attachAppEnvPageList table.
	 */
	protected List attachAppEnvPageListTableModel = null;

    /**
	 * Returns the data model for the attachAppEnvPageList table.
	 * @return the data model for the attachAppEnvPageList table.
	 */
	public List getAttachAppEnvPageListTableModel()
	{	
		List valuesBO = getAttachAppEnvPageList();

		// Build a new list so sorting doesn't affect business object.
		attachAppEnvPageListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			attachAppEnvPageListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		attachAppEnvPageListSorter.sort(attachAppEnvPageListTableModel);

		return attachAppEnvPageListTableModel;
	}
	


	/**
	 * Selected rows for pageFields table.
	 */
	private String pageFieldsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PageFields table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPageFieldsSelectedRows
	 */
	public String getPageFieldsSelectedRows()
	{
		return pageFieldsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void pageFieldsClearSelectedRows(ActionEvent e)	
	{
		pageFieldsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PageFields table. 
	 * @param value the new selected rows.
	 * @see #getPageFieldsSelectedRows
	 */
	public void setPageFieldsSelectedRows(String value)
	{
		pageFieldsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table pageFields.
	 * @return the selected object from table pageFields.
	 */
	protected PageFieldIndexModel getPageFieldsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPageFieldsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PageFieldIndexModel)pageFieldsTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for pageFields table.
	 */
	protected SortHelper pageFieldsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PageFields table.
	 * @return the SortHelper object for the PageFields table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPageFieldsSorter()
	{
		return pageFieldsSorter;
	}
	
	/**
	 * Data model for pageFields table.
	 */
	protected List pageFieldsTableModel = null;

    /**
	 * Returns the data model for the pageFields table.
	 * @return the data model for the pageFields table.
	 */
	public List getPageFieldsTableModel()
	{	
		List valuesBO = getPageFields();

		// Build a new list so sorting doesn't affect business object.
		pageFieldsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			pageFieldsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		pageFieldsSorter.sort(pageFieldsTableModel);

		return pageFieldsTableModel;
	}
	

	/**
	 * Build list of choices for searchOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for attachSearchOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAttachSearchOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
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