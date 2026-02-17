package com.csc.fsg.life.webapp.avm.applicationenvironment;

import java.util.*;

import javax.faces.model.*;

import org.springframework.beans.support.*;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.avm.arch.service.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.webapp.util.*;

/* Modifications: CCCV-D920 */

/**
 * The custom bean supporting Application/Environment/Page Maintenance pages.
 */
public class ApplicationEnvironmentPageMaintenanceCustomBackingBean
	extends ApplicationEnvironmentPageMaintenanceBackingBean
{
    // unique id of this page
    private String appEnvPageMaintenanceId = "APP_ENV_PAGE_MAINT";
    
	private final static String PAGE_MODE_INDEX = "I";
	private final static String PAGE_MODE_VIEW_RESULTS = "V";
	private final static String PAGE_MODE_ATTACH = "A";
	private final static String PAGE_MODE_ATTACH_VIEW_RESULTS = "R";

	private FacesErrorUtil errorUtil = null;

	private String pageMode = null;

	private boolean isErrorReported = false;

	/** AvaepModel Business Object. **/
	protected AvaepModel avaepModel;
	
	/**
	 * Constructor
	 */
	public ApplicationEnvironmentPageMaintenanceCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.applicationenvironment.ApplicationEnvironmentPageMaintenanceCustom");
	}

	/**
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		if (pageMode == null  
		||  pageMode.equals(PAGE_MODE_INDEX)) {
			if (!isErrorReported)
				inquire();
		}
		else if (pageMode.equals(PAGE_MODE_ATTACH)) {
			if (!isErrorReported)
				attachViewResults();
		}

		isErrorReported = false;
		if (isInitialized())
			return;

		super.init();
	}

	/**
	 * Get value of applicationEnvironmentPageMaintenanceService.
	 * 
	 * @return    An instance of ApplicationEnvironmentPageMaintenanceService, to be used to
	 *            access Application-related functionality.
	 */
	public ApplicationEnvironmentPageMaintenanceService getApplicationEnvironmentPageMaintenanceService()
	{
		return (ApplicationEnvironmentPageMaintenanceService)getService("applicationEnvironmentPageMaintenanceService");
	}

	/**
	   Returns the AvaepModel business object.
	   @return the AvaepModel business object.
	   @see #setAvaepModel
	**/
	public AvaepModel getAvaepModel()
	{
		return avaepModel;
	}
	
	/**
	   Sets the AvaepModel business object.
	   @param avaepModel the new value for the AvapenModel business object.
	   @see #getAvaepModel
	**/
	public void setAvaepModel(AvaepModel avaepModel)
	{
		this.avaepModel = avaepModel;
	}

	/**
	 * Build list of search options
	 */
	public List getSearchOptionOptions()
    {		
        return SelectHelper.setUpSelectItem(getUserContext(), "PageSearchBy", true);
	}

	/**
	 * Build list of attach search options
	 */
	public List getAttachSearchOptionOptions()
    {		
        return SelectHelper.setUpSelectItem(getUserContext(), "PageSearchBy", true);
	}

	/**
	 * Fetch a list of Application/Environment/Pages
	 * 
	 * @return String Used for navigation.
	 */
	private String inquire()
	{
		try {
	    	ApplicationEnvironmentPageIndexModel applicationEnvironmentPageIndexModel = 
	    		(ApplicationEnvironmentPageIndexModel)getBean("applicationEnvironmentPageIndexModel");
	    	applicationEnvironmentPageIndexModel.setApplKey(getUserContext().getAvmApplicationKey());
	    	applicationEnvironmentPageIndexModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
			ServiceParam param = buildServiceParam();
			avmAppEnvPageList = getApplicationEnvironmentPageMaintenanceService().getMatchingApplicationEnvironmentPageList(param, applicationEnvironmentPageIndexModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		if (avmAppEnvPageList == null)
			avmAppEnvPageList = new ArrayList();

		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_ENVIRONMENT_PAGE_INDEX";
	}

    /**
     * Perform a search to find all pages with the entered criteria.
     */
    public String viewResults() 
    	throws BusinessException 
    {	
    	ApplicationEnvironmentPageIndexModel applicationEnvironmentPageIndexModel = 
    		(ApplicationEnvironmentPageIndexModel)getBean("applicationEnvironmentPageIndexModel");
    	applicationEnvironmentPageIndexModel.setApplKey(getUserContext().getAvmApplicationKey());
    	applicationEnvironmentPageIndexModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
		
		if (searchOption != null && searchOption.equalsIgnoreCase("D")) {
			// "Page Description" search
			if (StringUtils.hasText(searchText))
				applicationEnvironmentPageIndexModel.setPageDesc(searchText.toUpperCase());
		} 
		else {
			// assume "Page Id" search
			if (StringUtils.hasText(searchText))
				applicationEnvironmentPageIndexModel.setPageId(searchText.toUpperCase());
		}
		
		try {
			avmAppEnvPageList = getApplicationEnvironmentPageMaintenanceService().getMatchingApplicationEnvironmentPageList(buildServiceParam(), applicationEnvironmentPageIndexModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		
		if (avmAppEnvPageList == null)
			avmAppEnvPageList = new ArrayList();

		avmAppEnvPageListDataClearSelectedPage();
		pageMode = PAGE_MODE_VIEW_RESULTS;
		return "APPLICATION_ENVIRONMENT_PAGE_INDEX";
	}

    /**
     * Respond to click of the Add Field button.
     * 
     * @return String Used for navigation.
     */
    public String addField()
    {
        FacesUtils.setRequestAttribute(APPLICATION_KEY, applicationEnvironmentPageIndexModel.getApplKey());
        FacesUtils.setRequestAttribute(ENVIRONMENT_KEY, applicationEnvironmentPageIndexModel.getEnvrnmntKey());
        FacesUtils.setRequestAttribute(PREVIOUS_PAGE, appEnvPageMaintenanceId);
        
        setPageFieldsSelectedRows("");
        
        FacesUtils.resetManagedBean("FieldMaintenanceBackingBean");
        
        return "FIELD_INDEX";
    }
    
    /**
     * Respond to click of the Maintain Field button.
     * 
     * @return String Used for navigation.
     */
    public String maintainField()
    {
        PageFieldIndexModel selectedField = (PageFieldIndexModel)getPageFieldsSelectedObject();
        FacesUtils.setRequestAttribute(APPLICATION_KEY, applicationEnvironmentPageIndexModel.getApplKey());
        FacesUtils.setRequestAttribute(ENVIRONMENT_KEY, selectedField.getEnvrnmntKey());
        FacesUtils.setRequestAttribute(FIELD_NAME, selectedField.getFieldName());
        FacesUtils.setRequestAttribute(PREVIOUS_PAGE, appEnvPageMaintenanceId);
        
        FacesUtils.resetManagedBean("FieldMaintenanceBackingBean");
        
        return "FIELD_INDEX";
    }
    
	/**
	 * Respond to click of the View Fields button.
	 * 
	 * @return String Used for navigation.
	 */
	public String viewFields()
	{        
        applicationEnvironmentPageIndexModel = getAvmAppEnvPageListSelectedObject();
        
        viewFieldResults();
        
		return "VIEW_FIELDS";
	}

    private void viewFieldResults()
    {
        // get new instance of AvpfldModel and populate with data from selected row
        AvpfldModel avpfldModel = (AvpfldModel)getBean("avpfldModel");
        avpfldModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
        avpfldModel.setPageKey(applicationEnvironmentPageIndexModel.getPageKey());
        
        // fetch all fields attached to page
        pageFields = getApplicationEnvironmentPageMaintenanceService().getAllFieldsForPage(buildServiceParam(), avpfldModel);
    }
    
    public String deleteField()
    {
        try {
            ServiceParam param = buildServiceParam();
            PageFieldIndexModel pageField = (PageFieldIndexModel)getPageFieldsSelectedObject();
            
            if (!pageField.getEnvrnmntKey().trim().equals(getUserContext().getAvmEnvironmentKey())) {
                FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_delete_field"));
            	return "FAILURE";
            }
            
            AvpfldModel avpfldModel = (AvpfldModel)getBean("avpfldModel");
            avpfldModel.setEnvrnmntKey(pageField.getEnvrnmntKey().trim());
            avpfldModel.setPageKey(pageField.getPageKey().trim());
            avpfldModel.setFieldName(pageField.getFieldName().trim());
            getApplicationEnvironmentPageMaintenanceService().deleteFieldPageAttachment(param, avpfldModel);
            
            // transaction processed successfully
            setSuccessful(true);
            setFieldChangeInd(false);
            FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
        }
        catch (BusinessException e) {
            FacesUtils.addErrorMessages(e);
            return "FAILURE";
        }
        catch (Exception e) {
            e.printStackTrace();
            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            return "FAILURE";
        }

        // refresh field results
        viewFieldResults();
        
        return null;
    }
    
	/**
	 * Respond to a click on the Attach button.
	 * 
	 * @return String Used for navigation.
	 */
	public String attachPage()
	{
		try {
	    	ApplicationEnvironmentPageIndexModel applicationEnvironmentPageIndexModel = 
	    		(ApplicationEnvironmentPageIndexModel)getBean("applicationEnvironmentPageIndexModel");
	    	applicationEnvironmentPageIndexModel.setApplKey(getUserContext().getAvmApplicationKey());
	    	applicationEnvironmentPageIndexModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
			ServiceParam param = buildServiceParam();
			attachAppEnvPageList = getApplicationEnvironmentPageMaintenanceService().getAvailableApplicationEnvironmentPageList(param, applicationEnvironmentPageIndexModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		if (attachAppEnvPageList == null)
			attachAppEnvPageList = new ArrayList();

		pageMode = PAGE_MODE_ATTACH;
		return "APPLICATION_ENVIRONMENT_PAGE_ATTACH";
	}

	/**
	 * Respond to click on the Cancel button.
	 * 
	 * @return String Used for navigation.
	 */
	public String back()
	{
		return "BACK";
	}

	/**
	 * Respond to click on the Detach Page button.
	 * 
	 * @return String Used for navigation.
	 */
	public String detachPage()
	{
		try {
			ServiceParam param = buildServiceParam();
			AvaepModel avaepModel = (AvaepModelImpl)getBean("avaepModel");
			avaepModel.setApplKey(getUserContext().getAvmApplicationKey());
			
			ApplicationEnvironmentPageIndexModel applicationEnvironmentPageIndexModel = getAvmAppEnvPageListSelectedObject();
			if (!applicationEnvironmentPageIndexModel.getEnvrnmntKey().trim().equals(getUserContext().getAvmEnvironmentKey())) {
                FacesUtils.addErrorMessage(errorUtil.getMessage("cannot_detach_page"));
            	return "FAILURE";
            }
			
			avaepModel.setEnvrnmntKey(applicationEnvironmentPageIndexModel.getEnvrnmntKey().trim());
			avaepModel.setPageKey(applicationEnvironmentPageIndexModel.getPageKey().trim());
			getApplicationEnvironmentPageMaintenanceService().delete(param, avaepModel);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
            
            setAvmAppEnvPageListSelectedRows("");
		}
		catch (BusinessException e) {
			isErrorReported = true;
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e) {
			e.printStackTrace();

			isErrorReported = true;
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_ENVIRONMENT_PAGE_INDEX";
	}

    /**
     * Perform a search to find all pages with the entered criteria.
     */
    public String attachViewResults() 
    	throws BusinessException 
    {	
    	ApplicationEnvironmentPageIndexModel applicationEnvironmentPageIndexModel = 
    		(ApplicationEnvironmentPageIndexModel)getBean("applicationEnvironmentPageIndexModel");
    	applicationEnvironmentPageIndexModel.setApplKey(getUserContext().getAvmApplicationKey());
    	applicationEnvironmentPageIndexModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
		
		if (attachSearchOption != null && attachSearchOption.equalsIgnoreCase("D")) {
			// "Page Description" search
			if (StringUtils.hasText(attachSearchText))
				applicationEnvironmentPageIndexModel.setPageDesc(attachSearchText.toUpperCase());
		} 
		else {
			// assume "Page Id" search
			if (StringUtils.hasText(attachSearchText))
				applicationEnvironmentPageIndexModel.setPageId(attachSearchText.toUpperCase());
		}
		
		try {
			attachAppEnvPageList = getApplicationEnvironmentPageMaintenanceService().getAvailableApplicationEnvironmentPageList(buildServiceParam(), applicationEnvironmentPageIndexModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		
		if (attachAppEnvPageList == null)
			attachAppEnvPageList = new ArrayList();

		attachAppEnvPageListDataClearSelectedPage();
		pageMode = PAGE_MODE_ATTACH_VIEW_RESULTS;
		return "APPLICATION_ENVIRONMENT_PAGE_ATTACH";
	}

	/**
	 * Attach a new Application/Environment/Page.
	 * 
	 * @return String Used for navigation.
	 */
    public String attach() 
		throws BusinessException 
	{
		try {
			ServiceParam param = buildServiceParam();
			AvaepModel avaepModel = (AvaepModelImpl)getBean("avaepModel");
			avaepModel.setApplKey(getUserContext().getAvmApplicationKey());
			avaepModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
			
			AvpageModel avpageModel = getAttachAppEnvPageListSelectedObject();
			avaepModel.setPageKey(avpageModel.getPageKey());
			getApplicationEnvironmentPageMaintenanceService().add(param, avaepModel);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (BusinessException e) {
			isErrorReported = true;
			FacesUtils.addErrorMessages(e);
			return "FAILURE";
		}
		catch (Exception e) {
			e.printStackTrace();

			isErrorReported = true;
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "FAILURE";
		}

		pageMode = PAGE_MODE_ATTACH;
		return "APPLICATION_ENVIRONMENT_PAGE_ATTACH";
	}

	/**
	 * Respond to click on the Cancel button from Attach Page.
	 * 
	 * @return String Used for navigation.
	 */
	public String cancel()
	{
		pageMode = PAGE_MODE_INDEX;
		return "CANCEL";
	}
}
