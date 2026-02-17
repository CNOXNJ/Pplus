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
 * Basic backing bean for the ApplicationEnvironmentImport event.
 */
public class ApplicationEnvironmentImportBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** ApplicationEnvironmentImportModel Business Object. */
	protected ApplicationEnvironmentImportModel applicationEnvironmentImportModel;
	
	/** Presentation only field for property importFileName. */
	protected String importFileName;
	
	/** Presentation only field for property isTargetBaseEnvironment. */
	protected String isTargetBaseEnvironment;
	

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
		
		applicationEnvironmentImportModel = (ApplicationEnvironmentImportModel)initObject(applicationEnvironmentImportModel, ApplicationEnvironmentImportModel.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ApplicationEnvironmentImportService business service.
	 * @return The service.
	 */
	public ApplicationEnvironmentImportService getApplicationEnvironmentImportService()
	{
		return (ApplicationEnvironmentImportService)getService("applicationEnvironmentImportService");
	}

	/**
	 * Returns the ApplicationEnvironmentImportModel business object.
	 * @return the ApplicationEnvironmentImportModel business object.
	 * @see #setApplicationEnvironmentImportModel
	 */
	public ApplicationEnvironmentImportModel getApplicationEnvironmentImportModel()
	{
		return applicationEnvironmentImportModel;
	}
	
	/**
	 * Sets the ApplicationEnvironmentImportModel business object.
	 * @param applicationEnvironmentImportModel the new value for the ApplicationEnvironmentImportModel business object.
	 * @see #getApplicationEnvironmentImportModel
	 */
	public void setApplicationEnvironmentImportModel(ApplicationEnvironmentImportModel applicationEnvironmentImportModel)
	{
		this.applicationEnvironmentImportModel = applicationEnvironmentImportModel;
	}

	/**
	 * Returns the ImportFileName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ImportFileName presentation only field.
	 * @see #setImportFileName
	 */
	public String getImportFileName()
	{
		return importFileName;
	}
		
	/**
	 * Sets the ImportFileName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ImportFileName presentation only field.
	 * @see #getImportFileName
	 */
	public void setImportFileName(String value)
	{
		importFileName = value;
	}

	/**
	 * Returns the IsTargetBaseEnvironment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsTargetBaseEnvironment presentation only field.
	 * @see #setIsTargetBaseEnvironment
	 */
	public String getIsTargetBaseEnvironment()
	{
		return isTargetBaseEnvironment;
	}
		
	/**
	 * Sets the IsTargetBaseEnvironment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsTargetBaseEnvironment presentation only field.
	 * @see #getIsTargetBaseEnvironment
	 */
	public void setIsTargetBaseEnvironment(String value)
	{
		isTargetBaseEnvironment = value;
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
		List valuesBO = getApplicationEnvironmentImportModel().getPromoteAvalfldModelList();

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
	 * Build list of choices for importFileName.
	 * @return the list of choices.
	 */
	public List<SelectItem> getImportFileNameOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for applicationEnvironmentImportModelExportOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getApplicationEnvironmentImportModelExportOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getApplicationEnvironmentImportModel(), "exportOption", getApplicationEnvironmentImportModel().getExportOption());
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