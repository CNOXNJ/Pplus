package com.csc.fsg.life.webapp.avm.field;

import java.util.*;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.avm.arch.service.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.biz.service.*;
import com.csc.fsg.life.webapp.util.*;

/**
 * The custom bean supporting Application/Environment/Page Maintenance pages.
 */
public class FieldPageMaintenanceCustomBackingBean
	extends FieldPageMaintenanceBackingBean
{
	private final static String PAGE_MODE_INDEX = "I";
	private final static String PAGE_MODE_ATTACH = "A";
	private final static String PAGE_MODE_ATTACH_VIEW_RESULTS = "R";

	private FacesErrorUtil errorUtil = null;

	private String pageMode = null;

	private boolean isErrorReported = false;

	/** AvpfldModel Business Object. **/
	protected AvpfldModel avpfldModel;
	
	/**
	 * Constructor
	 */
	public FieldPageMaintenanceCustomBackingBean()
	{
		super();
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.field.FieldPageMaintenanceCustom");
	}

	/**
	 * @exception BusinessException
	 */
	public void init()
		throws BusinessException
	{
		if (pageMode == null  
		||  pageMode.equals(PAGE_MODE_INDEX)) {
			if (!isErrorReported) {
				inquire();
			}
		}
		else if (pageMode.equals(PAGE_MODE_ATTACH)) {
			if (!isErrorReported) {
				attachViewResults();
			}
		}

		isErrorReported = false;
		if (isInitialized())
			return;

		super.init();
	}

	/**
	 * Get value of fieldPageMaintenanceService.
	 * 
	 * @return    An instance of FieldPageMaintenanceService, to be used to
	 *            access Application-related functionality.
	 */
	public FieldPageMaintenanceService getFieldPageMaintenanceService()
	{
		return (FieldPageMaintenanceService)getService("fieldPageMaintenanceService");
	}

    /**
     *  Build list of field type options.
     */
    public List getAvFieldIndexModelFieldTypeOptions()
    {
        return SelectHelper.setUpSelectItem(getUserContext(), "FieldType", true);
    }
    
    /**
     *  Build list of field status options.
     */
    public List getAvFieldIndexModelFieldStatusOptions()
    {
        return SelectHelper.setUpSelectItem(getUserContext(), "FieldStatus", true);
    }
    
	/**
	 * Build list of attach search options
	 */
	public List getAttachSearchOptionOptions()
    {		
        return SelectHelper.setUpSelectItem(getUserContext(), "PageSearchBy", true);
	}

	/**
	 * Fetch a list of all Pages the field is attached to
	 * 
	 * @return String Used for navigation.
	 */
	private String inquire()
	{
		try {
			AvFieldIndexModel keyData = (AvFieldIndexModel) FacesUtils.getRequestAttribute("avFieldIndexModel");
			if (keyData != null)
				avFieldIndexModel = keyData; 
			
			attachFieldName = avFieldIndexModel.getFieldName();
			attachFieldDesc = avFieldIndexModel.getFieldDesc();
	    	FieldPageIndexModel fieldPageIndexModel = 
	    		(FieldPageIndexModel)getBean("fieldPageIndexModel");
	    	fieldPageIndexModel.setApplKey(getUserContext().getAvmApplicationKey());
	    	fieldPageIndexModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
	    	fieldPageIndexModel.setFieldName(attachFieldName);
			ServiceParam param = buildServiceParam();
			avmFieldPageList = getFieldPageMaintenanceService().getMatchingFieldPageList(param, fieldPageIndexModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		if (avmFieldPageList == null)
			avmFieldPageList = new ArrayList();

		pageMode = PAGE_MODE_INDEX;
		return "APPLICATION_ENVIRONMENT_PAGE_INDEX";
	}

	/**
	 * Respond to a click on the Attach To Page button.
	 * 
	 * @return String Used for navigation.
	 */
	public String attachToPage()
	{
		try {
	    	FieldPageIndexModel fieldPageIndexModel = 
	    		(FieldPageIndexModel)getBean("fieldPageIndexModel");
	    	fieldPageIndexModel.setApplKey(getUserContext().getAvmApplicationKey());
	    	fieldPageIndexModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
	    	fieldPageIndexModel.setFieldName(attachFieldName);
			ServiceParam param = buildServiceParam();
			attachFieldPageList = getFieldPageMaintenanceService().getAvailableFieldPageList(param, fieldPageIndexModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}

		if (attachFieldPageList == null)
			attachFieldPageList = new ArrayList();

		pageMode = PAGE_MODE_ATTACH;
		return "FIELD_PAGE_ATTACH";
	}

	/**
	 * Respond to click on the Back button.
	 * Returns user back to Field Maintenance Page
	 * 
	 * @return String Used for navigation.
	 */
	public String back()
	{
		FacesUtils.setRequestAttribute("VIEW_PAGES_RETURN", "True");
		return "BACK";
	}

    /**
	 * Respond to click on the View Results button from Field Page Index.
     * Perform a search to find all available pages with the entered criteria.
     */
    public String attachViewResults() 
    	throws BusinessException 
    {	
    	FieldPageIndexModel fieldPageIndexModel = 
    		(FieldPageIndexModel)getBean("fieldPageIndexModel");
    	fieldPageIndexModel.setApplKey(getUserContext().getAvmApplicationKey());
    	fieldPageIndexModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
    	fieldPageIndexModel.setFieldName(attachFieldName);
		
		if (attachSearchOption != null && attachSearchOption.equalsIgnoreCase("D")) {
			// "Page Description" search
			if (StringUtils.hasText(attachSearchText))
				fieldPageIndexModel.setPageDesc(attachSearchText.toUpperCase());
		} 
		else {
			// assume "Page Id" search
			if (StringUtils.hasText(attachSearchText))
				fieldPageIndexModel.setPageId(attachSearchText.toUpperCase());
		}
		
		try {
			attachFieldPageList = getFieldPageMaintenanceService().getAvailableFieldPageList(buildServiceParam(), fieldPageIndexModel);
		}
		catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(e.getMessage());
		}
		
		if (attachFieldPageList == null)
			attachFieldPageList = new ArrayList();

		attachFieldPageListDataClearSelectedPage();
		pageMode = PAGE_MODE_ATTACH_VIEW_RESULTS;
		return "FIELD_PAGE_ATTACH";
	}

	/**
	 * Respond to click on the Attach button from Attach Page.
	 * Attach a new the field to a new Page.
	 * 
	 * @return String Used for navigation.
	 */
    public String attach() 
		throws BusinessException 
	{
		try {
			ServiceParam param = buildServiceParam();
			AvpfldModel avpfldModel = (AvpfldModelImpl)getBean("avpfldModel");
			avpfldModel.setEnvrnmntKey(getUserContext().getAvmEnvironmentKey());
			avpfldModel.setFieldName(attachFieldName);
			
			AvpageModel avpageModel = getAttachFieldPageListSelectedObject();
			avpfldModel.setPageKey(avpageModel.getPageKey());
			getFieldPageMaintenanceService().add(param, avpfldModel);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			setAttachFieldPageListSelectedRows("");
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
		return "FIELD_PAGE_ATTACH";
	}

	/**
	 * Respond to click on the Cancel button from Attach Page.
	 * Returns user to Field Page Index
	 * 
	 * @return String Used for navigation.
	 */
	public String cancel()
	{
		pageMode = PAGE_MODE_INDEX;
		return "CANCEL";
	}
}
