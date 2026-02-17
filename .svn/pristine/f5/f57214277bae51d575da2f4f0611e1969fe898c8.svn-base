package com.csc.fsg.life.webapp.avm.promotion;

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
 * Basic backing bean for the ApplicationEnvironmentPromote event.
 */
public class ApplicationEnvironmentPromoteBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** ApplicationEnvironmentPromoteModel Business Object. */
	protected ApplicationEnvironmentPromoteModel applicationEnvironmentPromoteModel;
	
	/** List supporting table for object ApplicationEnvironmentIndexModel. */
	protected List applicationEnvironmentIndexModel = new ArrayList();

	/** Presentation only field for property promotionOption. */
	protected String promotionOption;
	
	/** Presentation only field for property promotionDesc. */
	protected String promotionDesc;
	
	/** Presentation only field for property promotionChgDate. */
	protected Date promotionChgDate;
	
	/** Presentation only field for property promotionProject. */
	protected String promotionProject;
	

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
		
		applicationEnvironmentPromoteModel = (ApplicationEnvironmentPromoteModel)initObject(applicationEnvironmentPromoteModel, ApplicationEnvironmentPromoteModel.class);

		
		// Presentation only default values
		promotionOption = SelectHelper.getDefaultValue(getUserContext(), "PromoteOption");
		setInitialized(true);	
	}

	/**
	 * Gets the ApplicationEnvironmentPromoteService business service.
	 * @return The service.
	 */
	public ApplicationEnvironmentPromoteService getApplicationEnvironmentPromoteService()
	{
		return (ApplicationEnvironmentPromoteService)getService("applicationEnvironmentPromoteService");
	}

	/**
	 * Returns the ApplicationEnvironmentPromoteModel business object.
	 * @return the ApplicationEnvironmentPromoteModel business object.
	 * @see #setApplicationEnvironmentPromoteModel
	 */
	public ApplicationEnvironmentPromoteModel getApplicationEnvironmentPromoteModel()
	{
		return applicationEnvironmentPromoteModel;
	}
	
	/**
	 * Sets the ApplicationEnvironmentPromoteModel business object.
	 * @param applicationEnvironmentPromoteModel the new value for the ApplicationEnvironmentPromoteModel business object.
	 * @see #getApplicationEnvironmentPromoteModel
	 */
	public void setApplicationEnvironmentPromoteModel(ApplicationEnvironmentPromoteModel applicationEnvironmentPromoteModel)
	{
		this.applicationEnvironmentPromoteModel = applicationEnvironmentPromoteModel;
	}

	/**
	 * Returns the list of ApplicationEnvironmentIndexModel objects. 
	 * @return the list of ApplicationEnvironmentIndexModel objects. 
	 */
	public List getApplicationEnvironmentIndexModel()
	{
		return applicationEnvironmentIndexModel;
	}

	/**
	 * Returns the PromotionOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PromotionOption presentation only field.
	 * @see #setPromotionOption
	 */
	public String getPromotionOption()
	{
		return promotionOption;
	}
		
	/**
	 * Sets the PromotionOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PromotionOption presentation only field.
	 * @see #getPromotionOption
	 */
	public void setPromotionOption(String value)
	{
		promotionOption = value;
	}

	/**
	 * Returns the PromotionDesc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PromotionDesc presentation only field.
	 * @see #setPromotionDesc
	 */
	public String getPromotionDesc()
	{
		return promotionDesc;
	}
		
	/**
	 * Sets the PromotionDesc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PromotionDesc presentation only field.
	 * @see #getPromotionDesc
	 */
	public void setPromotionDesc(String value)
	{
		promotionDesc = value;
	}

	/**
	 * Returns the PromotionChgDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PromotionChgDate presentation only field.
	 * @see #setPromotionChgDate
	 */
	public Date getPromotionChgDate()
	{
		return promotionChgDate;
	}
		
	/**
	 * Sets the PromotionChgDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PromotionChgDate presentation only field.
	 * @see #getPromotionChgDate
	 */
	public void setPromotionChgDate(Date value)
	{
		promotionChgDate = value;
	}

	/**
	 * Returns the PromotionProject presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PromotionProject presentation only field.
	 * @see #setPromotionProject
	 */
	public String getPromotionProject()
	{
		return promotionProject;
	}
		
	/**
	 * Sets the PromotionProject presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PromotionProject presentation only field.
	 * @see #getPromotionProject
	 */
	public void setPromotionProject(String value)
	{
		promotionProject = value;
	}



	/**
	 * Selected rows for applicationEnvironmentIndexModel table.
	 */
	private String applicationEnvironmentIndexModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ApplicationEnvironmentIndexModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setApplicationEnvironmentIndexModelSelectedRows
	 */
	public String getApplicationEnvironmentIndexModelSelectedRows()
	{
		return applicationEnvironmentIndexModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void applicationEnvironmentIndexModelClearSelectedRows(ActionEvent e)	
	{
		applicationEnvironmentIndexModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ApplicationEnvironmentIndexModel table. 
	 * @param value the new selected rows.
	 * @see #getApplicationEnvironmentIndexModelSelectedRows
	 */
	public void setApplicationEnvironmentIndexModelSelectedRows(String value)
	{
		applicationEnvironmentIndexModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table applicationEnvironmentIndexModel.
	 * @return the selected object from table applicationEnvironmentIndexModel.
	 */
	protected ApplicationEnvironmentIndexModel getApplicationEnvironmentIndexModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getApplicationEnvironmentIndexModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ApplicationEnvironmentIndexModel)applicationEnvironmentIndexModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable applicationEnvironmentIndexModelData;
    
    public HtmlDataTable getApplicationEnvironmentIndexModelData()
    {
        return applicationEnvironmentIndexModelData;
    }
    
    public void setApplicationEnvironmentIndexModelData(HtmlDataTable applicationEnvironmentIndexModelData)
    {
        this.applicationEnvironmentIndexModelData = applicationEnvironmentIndexModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void applicationEnvironmentIndexModelDataClearSelectedPage()
    {
    	if (applicationEnvironmentIndexModelData != null)
    		applicationEnvironmentIndexModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller applicationEnvironmentIndexModelDataScroller;
    
    public HtmlDataScroller getApplicationEnvironmentIndexModelDataScroller()
    {
        return applicationEnvironmentIndexModelDataScroller;
    }
    
    public void setApplicationEnvironmentIndexModelDataScroller(HtmlDataScroller applicationEnvironmentIndexModelDataScroller)
    {
        this.applicationEnvironmentIndexModelDataScroller = applicationEnvironmentIndexModelDataScroller;
    }
    
    /**
     *	Set the ApplicationEnvironmentIndexModelDataScroller to the last page.
     */
    public void setApplicationEnvironmentIndexModelDataScrollerToLastPage()
    {
		int rows = applicationEnvironmentIndexModelDataScroller.getRows();
		int pageCount = applicationEnvironmentIndexModelDataScroller.getPageCount();
		if (pageCount > 0)
			applicationEnvironmentIndexModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for applicationEnvironmentIndexModel table.
	 */
	protected SortHelper applicationEnvironmentIndexModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ApplicationEnvironmentIndexModel table.
	 * @return the SortHelper object for the ApplicationEnvironmentIndexModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getApplicationEnvironmentIndexModelSorter()
	{
		return applicationEnvironmentIndexModelSorter;
	}
	
	/**
	 * Data model for applicationEnvironmentIndexModel table.
	 */
	protected List applicationEnvironmentIndexModelTableModel = null;

    /**
	 * Returns the data model for the applicationEnvironmentIndexModel table.
	 * @return the data model for the applicationEnvironmentIndexModel table.
	 */
	public List getApplicationEnvironmentIndexModelTableModel()
	{	
		List valuesBO = getApplicationEnvironmentIndexModel();

		// Build a new list so sorting doesn't affect business object.
		applicationEnvironmentIndexModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			applicationEnvironmentIndexModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		applicationEnvironmentIndexModelSorter.sort(applicationEnvironmentIndexModelTableModel);

		return applicationEnvironmentIndexModelTableModel;
	}
	


    private transient HtmlDataTable promoteAvalfldModelListData;
    
    public HtmlDataTable getPromoteAvalfldModelListData()
    {
        return promoteAvalfldModelListData;
    }
    
    public void setPromoteAvalfldModelListData(HtmlDataTable promoteAvalfldModelListData)
    {
        this.promoteAvalfldModelListData = promoteAvalfldModelListData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void promoteAvalfldModelListDataClearSelectedPage()
    {
    	if (promoteAvalfldModelListData != null)
    		promoteAvalfldModelListData.setFirst(0);
    }
    
    private transient HtmlDataScroller promoteAvalfldModelListDataScroller;
    
    public HtmlDataScroller getPromoteAvalfldModelListDataScroller()
    {
        return promoteAvalfldModelListDataScroller;
    }
    
    public void setPromoteAvalfldModelListDataScroller(HtmlDataScroller promoteAvalfldModelListDataScroller)
    {
        this.promoteAvalfldModelListDataScroller = promoteAvalfldModelListDataScroller;
    }
    
    /**
     *	Set the PromoteAvalfldModelListDataScroller to the last page.
     */
    public void setPromoteAvalfldModelListDataScrollerToLastPage()
    {
		int rows = promoteAvalfldModelListDataScroller.getRows();
		int pageCount = promoteAvalfldModelListDataScroller.getPageCount();
		if (pageCount > 0)
			promoteAvalfldModelListData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for promoteAvalfldModelList table.
	 */
	protected SortHelper promoteAvalfldModelListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PromoteAvalfldModelList table.
	 * @return the SortHelper object for the PromoteAvalfldModelList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPromoteAvalfldModelListSorter()
	{
		return promoteAvalfldModelListSorter;
	}
	
	/**
	 * Data model for promoteAvalfldModelList table.
	 */
	protected List promoteAvalfldModelListTableModel = null;

    /**
	 * Returns the data model for the promoteAvalfldModelList table.
	 * @return the data model for the promoteAvalfldModelList table.
	 */
	public List getPromoteAvalfldModelListTableModel()
	{	
		List valuesBO = getApplicationEnvironmentPromoteModel().getPromoteAvalfldModelList();

		// Build a new list so sorting doesn't affect business object.
		promoteAvalfldModelListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			promoteAvalfldModelListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		promoteAvalfldModelListSorter.sort(promoteAvalfldModelListTableModel);

		return promoteAvalfldModelListTableModel;
	}
	

	/**
	 * Build list of choices for promotionOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPromotionOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PromoteOption");
	}
	

	/**
	 * Build list of choices for promotionProject.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPromotionProjectOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for applicationEnvironmentIndexModelFromPrmtOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getApplicationEnvironmentIndexModelFromPrmtOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), ApplicationEnvironmentIndexModel.class, "fromPrmtOption");
	}
	

	/**
	 * Build list of choices for applicationEnvironmentPromoteModelPromotionOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getApplicationEnvironmentPromoteModelPromotionOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getApplicationEnvironmentPromoteModel(), "promotionOption", getApplicationEnvironmentPromoteModel().getPromotionOption());
	}
	

    
	/**
	 * Respond to change in value of promotionOption
	 */
	public void processChangeOfPromotionOption(ValueChangeEvent event)
	{
		String value = (String) event.getNewValue();
		if (value == null)
			return;

		try
		{
			if ((value!= null &&  !(value.equals("D"))))
			{
				setPromotionChgDate(null);
			}
			if ((value!= null &&  !(value.equals("P"))))
			{
				setPromotionProject("");
			}
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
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