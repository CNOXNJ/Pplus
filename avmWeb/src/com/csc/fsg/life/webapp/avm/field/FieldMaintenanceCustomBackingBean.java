package com.csc.fsg.life.webapp.avm.field;

import java.util.*;

import javax.faces.component.*;
import javax.faces.context.*;
import javax.faces.event.*;
import javax.faces.model.*;

import org.springframework.util.*;

import com.csc.fsg.life.avm.arch.bo.*;
import com.csc.fsg.life.avm.arch.service.*;
import com.csc.fsg.life.biz.bo.*;
import com.csc.fsg.life.biz.exception.*;
import com.csc.fsg.life.webapp.avm.common.*;
import com.csc.fsg.life.webapp.avm.summarybar.*;
import com.csc.fsg.life.webapp.util.*;

/* Modifications: CCCV-D814, CCCV-E678 */

public class FieldMaintenanceCustomBackingBean 
	extends FieldMaintenanceBackingBean 
{
    private FacesErrorUtil errorUtil = null;
    
    // the mode to use - ADD or UPDATE
    private String mode = null;
    private static String MODE_ADD = "add";
    private static String MODE_UPDATE = "update";
    
	// key fields
	private String applicationKey;
	private String environmentKey;
    private String previousPage;

    // should the results table be refreshed?
    private boolean refreshResults = true;
    
	public FieldMaintenanceCustomBackingBean() 
    {
        errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.field.FieldMaintenanceCustom");
        
        applicationKey = (String) FacesUtils.getRequestAttribute(APPLICATION_KEY);       
        environmentKey = (String) FacesUtils.getRequestAttribute(ENVIRONMENT_KEY);
        companyKey = (String) FacesUtils.getRequestAttribute(COMPANY_KEY);
        previousPage = (String) FacesUtils.getRequestAttribute(PREVIOUS_PAGE);
        searchText = (String) FacesUtils.getRequestAttribute(FIELD_NAME);
        
        searchOption = "N";
	}

	/**
	 * @exception BusinessObjectException
	 */
	public void init() throws BusinessException 
    {
		if (refreshResults)
            viewResults();
        
		if (isInitialized())
			return;

		super.init();
	}

    public void fieldTypeChanged(ValueChangeEvent event)
    {
        UIComponent component = event.getComponent();
        if (component instanceof UIInput) {
            UIInput input = (UIInput)component;
            input.updateModel(FacesContext.getCurrentInstance());
        }

        FacesContext.getCurrentInstance().renderResponse();
    }
    
    /**
     * Return a flag indicating if the page is in Update mode.
     * 
     * @return boolean
     */
    public boolean isUpdateMode()
    {
        if (!isBaseChangeAllowed())
            return false;
        
        return mode.equalsIgnoreCase(MODE_UPDATE);
    }
    
    /**
     * Return a flag indicating if changes to the BASE environment are allowed.
     * 
     * @return boolean
     */
    public boolean isBaseChangeAllowed()
    {
        String environment = avFieldIndexModel.getEnvrnmntid();
        AvmSessionData sessionData = (AvmSessionData)getSessionData();
        
        return environment.equalsIgnoreCase("BASE") && !sessionData.getAllowBaseChg();
    }
    
    public boolean isAllowableRangesRendered()
    {
        return avFieldIndexModel.getFieldType() != null && 
            avFieldIndexModel.getFieldType().equals("R");
    }
    
    public boolean isAllowableValuesRendered()
    {
        return avFieldIndexModel.getFieldType() == null || 
            avFieldIndexModel.getFieldType().equals("L");
    }
    
	/**
	 * Build list of choices for companyKey
	 */
	public List getCompanyKeyOptions()
    {
		List options = SelectHelper.setUpSelectItem(getUserContext(), "AVMCompany");
		
		if (options == null || options.size() == 0)
			options.add(new SelectItem(ALL_COMPANY_KEY, "All Companies"));
		
		return options;
	}
    
    public List getAvFieldIndexModelCompanyKeyOptions()
    {
        return getCompanyKeyOptions();
    }

	/**
	 * Build list of projects based on selected application key.
	 */
	public List getProjectIdOptions() 
    {
		ProjectIndexModel model = (ProjectIndexModel)getBean("projectIndexModel");

		List selectItemsList = new ArrayList();
		selectItemsList.add(new SelectItem(" ", " "));
		
		if (applicationKey != null && applicationKey.trim().length() > 0) {
			model.setApplKey(applicationKey);
			List projects = 
				getProjectMaintenanceService().getMatchingProjectList(buildServiceParam(), model);

			for (int i = 0; i < projects.size(); i++) {
				ProjectIndexModel projectIndexModel = (ProjectIndexModel) projects.get(i);				
				selectItemsList.add(new SelectItem(projectIndexModel.getProjectId(), projectIndexModel.getProjectId()));
			}
		}
        
		return selectItemsList;
	}

    public List getAvFieldIndexModelProjectIdOptions()
    {
        return getProjectIdOptions();
    }
    
	/**
	 * Build list of choices for product
	 */
	public List getProductOptions()
    {	
		List options = SelectHelper.setUpSelectItem(getUserContext(), "AVMProduct");
		
		if (options == null || options.size() == 0)
			options.add(new SelectItem(ALL_PRODUCT_KEY, "All Products"));
		
        if (product == null)
            product = ALL_PRODUCT_KEY;
        
		return options;
	}

    public List getAvFieldIndexModelFieldTypeOptions()
    {
        return SelectHelper.setUpSelectItem(getUserContext(), "FieldType", true);
    }
    
    public List getAvFieldIndexModelProductKeyOptions()
    {
    	String productKey = avFieldIndexModel.getProductKey();
    	if (productKey == null)
    		avFieldIndexModel.setProductKey(ALL_PRODUCT_KEY);
    	
        return getProductOptions();
    }
    
	/**
	 * Build list of choices for avFieldIndexModelTrxCodeKey
	 */
	public List getTrxCodeOptions() 
    {	
		List options = SelectHelper.setUpSelectItem(getUserContext(), "AVMTrxCode");
		
		if (options == null || options.size() == 0)
			options.add(new SelectItem(ALL_TRX_CODE_KEY, "All Transactions"));
		
		return options;
	}

    public List getAvFieldIndexModelTrxCodeKeyOptions()
    {
        return getTrxCodeOptions();
    }
    
    public List getAvFieldIndexModelPageKeyOptions()
    {
        AvpageModel model = (AvpageModel)getBean("avpageModel");

        List selectItemsList = new ArrayList();
        selectItemsList.add(new SelectItem(ALL_PAGE_KEY, "All Pages"));
        
        if (applicationKey != null && applicationKey.trim().length() > 0) {
            model.setApplKey(applicationKey);
            List pages = getPageMaintenanceService().fetchPages(buildServiceParam(), model);

            for (int i = 0; i < pages.size(); i++) {
                AvailablePagesModelImpl pageModel = (AvailablePagesModelImpl) pages.get(i);              
                selectItemsList.add(new SelectItem(pageModel.getPageKey(), pageModel.getPageId()));
            }
        }

        return selectItemsList;
    }
       
    /**
     *  Build list of status options.
     */
    public List getAvFieldIndexModelFieldStatusOptions()
    {
        return SelectHelper.setUpSelectItem(getUserContext(), "FieldStatus", true);
    }
    
    public List getAvFieldIndexModelAllowableValuesAllvalStatusOptions()
    {        
        return getAvFieldIndexModelFieldStatusOptions();
    }
    
    public List getAvFieldIndexModelAllowableRangesAllrngStatusOptions()
    {
        return getAvFieldIndexModelFieldStatusOptions();
    }
    
	/**
	 * Build list of search options
	 */
	public List getSearchOptionOptions()
    {		
        return SelectHelper.setUpSelectItem(getUserContext(), "FieldSearchBy", true);
	}

	/**
	 * Build list of field types.
	 */
	public List getAddFieldTypeOptions()
	{		
        return SelectHelper.setUpSelectItem(getUserContext(), "FieldType", true);
	}
    
    /**
     * Display the page in "UPDATE" mode.
     */
	public String update() {
        
		avFieldIndexModel = getFieldIndexSelectedObject();
		if (avFieldIndexModel.getFieldType().equals(AvFieldIndexModel.TYPE_LIST)) {
            List allowableValues = avFieldIndexModel.getAllowableValues();
            allowableValues.clear();
            
            // fetch allowable values for the selected field
    		List vals = 
    			getFieldMaintenanceService().fetchAllowableValuesForField(buildServiceParam(), avFieldIndexModel.getFieldKey());
            
            String listDefault = avFieldIndexModel.getListDefault();
    		
            // create a wrapper object to hold the default indicator
            for (Iterator itt = vals.iterator(); itt.hasNext();) {
                AvvalModel model = (AvvalModel)itt.next();
                AvvalPresentationModel presModel = (AvvalPresentationModelImpl)getBean("avvalPresentationModel");
                presModel.setAvvalModel(model);
                
                if (listDefault != null && listDefault.equals(model.getCoreValue()))
                    presModel.setDefaultInd(true);
                
                allowableValues.add(presModel);
            }
        } else {
            List allowableRanges = avFieldIndexModel.getAllowableRanges();
            allowableRanges.clear();
            
            // fetch allowable ranges for the selected field
            allowableRanges = 
            	getFieldMaintenanceService().fetchAllowableRangesForField(buildServiceParam(), avFieldIndexModel.getFieldKey());
            avFieldIndexModel.setAllowableRanges(allowableRanges);
        }
        
        mode = MODE_UPDATE;
        allowableValuesDataClearSelectedPage();
		return "UPDATE";
	}
	
    /**
     * Display the page in "ADD" mode.
     */
	public String add() 
    {
        AvmSummary summary = getSummary();
        
        // get a new instance and prepopulate fields
        avFieldIndexModel = (AvFieldIndexModel)getBean("avFieldIndexModel");
        avFieldIndexModel.setFieldType("L");
        avFieldIndexModel.setApplKey(summary.getApplicationKey());
        avFieldIndexModel.setApplid(summary.getApplicationId());
        avFieldIndexModel.setEnvrnmntKey(summary.getEnvironmentKey());
        avFieldIndexModel.setEnvrnmntid(summary.getEnvironmentId());
        
        mode = MODE_ADD;
        allowableValuesDataClearSelectedPage();
		return "ADD";
	}
    
    /**
     * Clone the selected field and forward to field detail in "ADD" mode.
     */
    public String cloneField()
    {
        // fetch the models from the database based on the selected field
        avFieldIndexModel = getFieldIndexSelectedObject();
        
        // create clone
        AvFieldIndexModel avFieldIndexClone = createAvFieldIndexClone();
        
        if (avFieldIndexClone.getFieldType().equals(AvFieldIndexModel.TYPE_LIST)) {
            List allowableValues = avFieldIndexClone.getAllowableValues();
            allowableValues.clear();
            
            // fetch allowable values for the selected field
            List vals = 
            	getFieldMaintenanceService().fetchAllowableValuesForField(buildServiceParam(), avFieldIndexModel.getFieldKey());
            
            String listDefault = avFieldIndexModel.getListDefault();
            
            // create a wrapper object to hold the default indicator
            for (Iterator itt = vals.iterator(); itt.hasNext();) {
                AvvalModel model = (AvvalModel)itt.next();
                model.setAllvalKey(null);
                model.setFieldKey(null);
                AvvalPresentationModel presModel = (AvvalPresentationModelImpl)getBean("avvalPresentationModel");
                presModel.setAvvalModel(model);
                
                if (listDefault != null && listDefault.equals(model.getCoreValue()))
                    presModel.setDefaultInd(true);
                
                allowableValues.add(presModel);
            }
        } else {
            List allowableRanges = avFieldIndexClone.getAllowableRanges();
            allowableRanges.clear();
            
            // fetch allowable ranges for the selected field
            allowableRanges = 
            	getFieldMaintenanceService().fetchAllowableRangesForField(buildServiceParam(), avFieldIndexModel.getFieldKey());
            
            for (int i = 0; i < allowableRanges.size(); i++) {
                AvrngModel model = (AvrngModel)allowableRanges.get(i);
                model.setAllrngKey(null);
                model.setFieldKey(null);
            }
            
            avFieldIndexClone.setAllowableRanges(allowableRanges);
        }
        
        avFieldIndexModel = avFieldIndexClone;
        mode = MODE_ADD;
        allowableValuesDataClearSelectedPage();
        return "ADD";
    }

    /**
     * Clone the selected av field index model
     * @return AvFieldIndexModel
     */
    private AvFieldIndexModel createAvFieldIndexClone()
    {
    	AvmSummary summary = getSummary();
        AvFieldIndexModel avFieldIndexClone = (AvFieldIndexModel)getBean("avFieldIndexModel");
        avFieldIndexClone.setApplid(avFieldIndexModel.getApplid());
        avFieldIndexClone.setApplKey(avFieldIndexModel.getApplKey());
        avFieldIndexClone.setCompanyKey(avFieldIndexModel.getCompanyKey());
        avFieldIndexClone.setEnvrnmntKey(summary.getEnvironmentKey());
        avFieldIndexClone.setEnvrnmntid(summary.getEnvironmentId());
        avFieldIndexClone.setFieldName(avFieldIndexModel.getFieldName());
        avFieldIndexClone.setFieldDesc(avFieldIndexModel.getFieldDesc());
        avFieldIndexClone.setFieldType(avFieldIndexModel.getFieldType());
        avFieldIndexClone.setListDefault(avFieldIndexModel.getListDefault());
        avFieldIndexClone.setPageId(avFieldIndexModel.getPageId());
        avFieldIndexClone.setPageKey(avFieldIndexModel.getPageKey());
        avFieldIndexClone.setProductKey(avFieldIndexModel.getProductKey());
        avFieldIndexClone.setProjectId(avFieldIndexModel.getProjectId());
        avFieldIndexClone.setRangeDefault(avFieldIndexModel.getRangeDefault());
        avFieldIndexClone.setTrxCodeKey(avFieldIndexModel.getTrxCodeKey());
        
        return avFieldIndexClone;
    }
    
    /**
     * Process the event by either performing an "Add" or "Update"
     */
    public String process()
    {
    	avFieldIndexModel.setProjectId(projectId);
    	// SHK
    	if ((projectId == null) || (projectId.trim().equals(""))) {
    		FacesUtils.addErrorMessage("Project Id required");
    		return "FAILURE";
    	}
    	// SHK
    	try	{
    		validateSubmittedData();
    	}
    	catch (BusinessException e) {
    		FacesUtils.addErrorMessages(e);
    		return "FAILURE";
    	}
    	
        if (mode == MODE_ADD)
            addField();
        else
            updateField();
        
        return null;        
    }
	
    /**
     * Perform applicable edits to determine whether the submitted data 
     * meets the necessary consistency requirements.
     */
    private void validateSubmittedData()
    	throws BusinessException
    {
    	AvalfldValidationModel validationModel = (AvalfldValidationModel) getBean("avalfldValidationModel");
    	validationModel.setApplKey(applicationKey);
    	validationModel.setEnvrnmntKey(environmentKey);
    	validationModel.setFieldName(avFieldIndexModel.getFieldName());

    	List validationList = getFieldMaintenanceService().fetchFieldValidationData(buildServiceParam(), validationModel);
        if (validationList == null || validationList.size() == 0)
            return;
            
        boolean isCloneOfAllAppl = false;
        boolean isCloneOfBaseEnv = false;
        boolean isPageParamRequired = false;
        boolean isCompanyParamRequired = false;
        boolean isProductParamRequired = false;
        boolean isTrxcodeParamRequired = false;
            
        for (int i = 0, n = validationList.size(); i < n; i++) {
            validationModel = (AvalfldValidationModel) validationList.get(i);
            
            // If key combination already exists on update regardless of environment, let update occur.
            if (mode.equals(MODE_UPDATE)
             && validationModel.getFieldKey().equals(avFieldIndexModel.getFieldKey())
             && validationModel.getPageKey().equals(avFieldIndexModel.getPageKey())
             && validationModel.getCompanyKey().equals(avFieldIndexModel.getCompanyKey())
             && validationModel.getProduct().equals(avFieldIndexModel.getProductKey())
             && validationModel.getTrxCode().equals(avFieldIndexModel.getTrxCodeKey()))
            	return;
            
            // If update on current field key, ignore this record.
            if (mode.equals(MODE_UPDATE)
             && validationModel.getFieldKey().equals(avFieldIndexModel.getFieldKey()))
                continue;
            
             // If insert, and keys match ALL Application definition, let override occur in new environment.
            else if (mode.equals(MODE_ADD)
                 && !avFieldIndexModel.getApplKey().equals(ALL_APPL_KEY)
                 &&  validationModel.getApplKey().equals(ALL_APPL_KEY)
                 &&  validationModel.getEnvrnmntKey().equals(BASE_ENV_KEY)
                 &&  validationModel.getPageKey().equals(avFieldIndexModel.getPageKey())
                 &&  validationModel.getCompanyKey().equals(avFieldIndexModel.getCompanyKey())
                 &&  validationModel.getProduct().equals(avFieldIndexModel.getProductKey())
                 &&  validationModel.getTrxCode().equals(avFieldIndexModel.getTrxCodeKey())) 
            {
                     isCloneOfAllAppl = true;
                     continue;
            }
            
            // If insert or update, and keys match Base Environments definition, let override occur in new environment.
            else if (!avFieldIndexModel.getEnvrnmntKey().equals(BASE_ENV_KEY)
                   && validationModel.getEnvrnmntKey().equals(BASE_ENV_KEY)
                   && validationModel.getPageKey().equals(avFieldIndexModel.getPageKey())
                   && validationModel.getCompanyKey().equals(avFieldIndexModel.getCompanyKey())
                   && validationModel.getProduct().equals(avFieldIndexModel.getProductKey())
                   && validationModel.getTrxCode().equals(avFieldIndexModel.getTrxCodeKey())) 
            {
                     isCloneOfBaseEnv = true;
                     continue;
            }
            
            // If keys already exist, cast keys already exist exception.
            else if (validationModel.getPageKey().equals(avFieldIndexModel.getPageKey())
                 &&  validationModel.getCompanyKey().equals(avFieldIndexModel.getCompanyKey())
                 &&  validationModel.getProduct().equals(avFieldIndexModel.getProductKey())
                 &&  validationModel.getTrxCode().equals(avFieldIndexModel.getTrxCodeKey()))
            	throw new BusinessObjectException(errorUtil.getMessage("page_company_trx_combination_already_exists"));
            
            // Is page key utilized?
            if (!isPageParamRequired
             &&  avFieldIndexModel.getPageKey().equals(ALL_PAGE_KEY)
             && !validationModel.getPageKey().equals(ALL_PAGE_KEY))
                isPageParamRequired = true;
            
            // Is company key utilized?
            if (!isCompanyParamRequired
             &&  avFieldIndexModel.getCompanyKey().equals(ALL_COMPANY_KEY)
             && !validationModel.getCompanyKey().equals(ALL_COMPANY_KEY))
                isCompanyParamRequired = true;
            
            //Is product utilized?
            if (!isProductParamRequired
             &&  avFieldIndexModel.getProductKey().equals(ALL_PRODUCT_KEY)
             && !validationModel.getProduct().equals(ALL_PRODUCT_KEY))
                isProductParamRequired = true;
            
            // Is trx code utilized?
            if (!isTrxcodeParamRequired
             &&  avFieldIndexModel.getTrxCodeKey().equals(ALL_TRX_CODE_KEY)
             && !validationModel.getTrxCode().equals(ALL_TRX_CODE_KEY))
                isTrxcodeParamRequired = true;
        }
        
        // If clone of All Application or Base Environment, allow insert.
        if (isCloneOfAllAppl || isCloneOfBaseEnv)
            return;
        
        // If insert or update, and all keys are wild card, let override occur.
        if (avFieldIndexModel.getPageKey().equals(ALL_PAGE_KEY)
         && avFieldIndexModel.getCompanyKey().equals(ALL_COMPANY_KEY)
         && avFieldIndexModel.getProductKey().equals(ALL_PRODUCT_KEY)
         && avFieldIndexModel.getTrxCodeKey().equals(ALL_TRX_CODE_KEY)) 
            return;
        
        // Build keys not supported exception.
        String requiredParameters = null;
        if (isPageParamRequired)
            requiredParameters = errorUtil.getMessage("the_page_literal");
        
        if (isCompanyParamRequired)
            if (requiredParameters == null)
                requiredParameters = errorUtil.getMessage("the_company_literal");
            else
                requiredParameters += errorUtil.getMessage("company_literal");
        
        if (isProductParamRequired)
            if (requiredParameters == null)
                requiredParameters = errorUtil.getMessage("the_product_literal");
            else
                requiredParameters += errorUtil.getMessage("product_literal");
                
        if (isTrxcodeParamRequired)
            if (requiredParameters == null)
                requiredParameters = errorUtil.getMessage("the_trx_code_literal");
            else
                requiredParameters += errorUtil.getMessage("trx_code_literal");
                
        if (requiredParameters != null)
			throw new BusinessObjectException(requiredParameters + errorUtil.getMessage("all_value_not_allowed"));
	}
    
    /**
     * Invoke the field maintenance service in order to perform
     * the database update for the given field.
     */
	private void updateField()
    {
        try {
            if (avFieldIndexModel.getFieldType().equals(AvFieldIndexModel.TYPE_LIST)) {
                // update the list default
                List allowableValues = avFieldIndexModel.getAllowableValues();
                boolean defaultFound = false;
                for (Iterator itt = allowableValues.iterator(); itt.hasNext();) {
                    AvvalPresentationModel pm = (AvvalPresentationModel)itt.next();
                    
                    // remove any rows that have no data
                    if ((pm.getCoreValue() == null || pm.getCoreValue().length() == 0) &&
                            (pm.getDisplayValue() == null || pm.getDisplayValue().length() == 0)) {
                        
                        // if an empty row was marked as the default, issue error
                        if (pm.isDefaultInd()) {
                            FacesUtils.addErrorMessage(errorUtil.getMessage("default_error"));
                            return;
                        }
                        
                        itt.remove();
                        continue;
                    } else if (pm.isDefaultInd()) {
                        avFieldIndexModel.setListDefault(pm.getCoreValue());
                        defaultFound = true;
                    }
                }
                if (!defaultFound)
                    avFieldIndexModel.setListDefault(null);    
            } else {
                // remove any rows that have no data
                List allowableRanges = avFieldIndexModel.getAllowableRanges();
                for (Iterator itt = allowableRanges.iterator(); itt.hasNext();) {
                    AvrngModel model = (AvrngModel)itt.next();
                    
                    if ((model.getMinValue() == null || model.getMinValue().doubleValue() == 0.0) && 
                            (model.getMaxValue() == null || model.getMaxValue().doubleValue() == 0.0))
                        itt.remove();
                }
            }

            getFieldMaintenanceService().update(buildServiceParam(), avFieldIndexModel);
            
            // transaction processed successfully
            setSuccessful(true);
            setFieldChangeInd(false);
            FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
        } catch (BusinessException e) {
            FacesUtils.addErrorMessages(e);
        } catch (Exception e)   {
            e.printStackTrace();

            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
        }  
    }
    
    /**
     * Invoke the field maintenance service in order to perform
     * the database insert for the given field.
     */
    private void addField()
    {
        try {
            if (avFieldIndexModel.getFieldType().equals(AvFieldIndexModel.TYPE_LIST)) {
                // update the list default
                List allowableValues = avFieldIndexModel.getAllowableValues();
                for (Iterator itt = allowableValues.iterator(); itt.hasNext();) {
                    AvvalPresentationModel pm = (AvvalPresentationModel)itt.next();
                    
                    // remove any rows that have no data
                    if ((pm.getCoreValue() == null || pm.getCoreValue().length() == 0) &&
                            (pm.getDisplayValue() == null || pm.getDisplayValue().length() == 0)) {
                        
                        // if an empty row was marked as the default, issue error
                        if (pm.isDefaultInd()) {
                            FacesUtils.addErrorMessage(errorUtil.getMessage("default_error"));
                            return;
                        }
                        
                        itt.remove();
                        continue;
                    } else if (pm.isDefaultInd())
                        avFieldIndexModel.setListDefault(pm.getCoreValue());
                } 
            } else {
                // remove any rows that have no data
                List allowableRanges = avFieldIndexModel.getAllowableRanges();
                for (Iterator itt = allowableRanges.iterator(); itt.hasNext();) {
                    AvrngModel model = (AvrngModel)itt.next();
                    
                    if ((model.getMinValue() == null || model.getMinValue().doubleValue() == 0.0) && 
                            (model.getMaxValue() == null || model.getMaxValue().doubleValue() == 0.0))
                        itt.remove();
                }
            }
            
            getFieldMaintenanceService().add(buildServiceParam(), avFieldIndexModel);

            // transaction processed successfully
            setSuccessful(true);
            setFieldChangeInd(false);
            mode = MODE_UPDATE;
            searchText = avFieldIndexModel.getFieldName();
            FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
        } catch (BusinessException e) {
            FacesUtils.addErrorMessages(e);
        } catch (Exception e)   {
            e.printStackTrace();

            FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
        } 
    }

    /**
     * Navigate back to the previous page.
     */
    public String back()
    {
        FacesUtils.setRequestAttribute(APPLICATION_KEY, applicationKey);
        FacesUtils.setRequestAttribute(ENVIRONMENT_KEY, environmentKey);
        FacesUtils.setRequestAttribute(COMPANY_KEY, companyKey);
        
        return previousPage;
    }
    
    /**
     * Perform a search to find all fields with the given criteria.
     */
    public String viewResults() throws BusinessException 
    {	
		AvFieldIndexModel avFieldIndexModel = (AvFieldIndexModel)getBean("avFieldIndexModel");
		
        if (StringUtils.hasText(applicationKey))
            avFieldIndexModel.setApplKey(applicationKey);
        if (StringUtils.hasText(environmentKey))
            avFieldIndexModel.setEnvrnmntKey(environmentKey);
        
        avFieldIndexModel.setCompanyKey(companyKey);
		avFieldIndexModel.setProductKey(product);
		avFieldIndexModel.setTrxCodeKey(trxCode);
        
		if (searchOption != null && searchOption.equalsIgnoreCase("D")) {
			// "Field Description" search
			if (StringUtils.hasText(searchText))
				avFieldIndexModel.setFieldDesc(searchText.toUpperCase());
		} else {
			// assume "Field Name" search
			if (StringUtils.hasText(searchText))
				avFieldIndexModel.setFieldName(searchText.toUpperCase());
		}
		
		fieldIndex = getFieldMaintenanceService().fetchFields(buildServiceParam(), avFieldIndexModel);
		fieldIndexDataClearSelectedPage();
        refreshResults = false;
        
		return "SEARCH";
	}
    
    public String cancel()
    {
        refreshResults = true;
        
        return "INDEX";
    }
    
    public String viewPages()
    {
    	FacesUtils.setRequestAttribute("avFieldIndexModel", avFieldIndexModel);
        return "VIEW_PAGES";
    }
    
    public ProjectMaintenanceService getProjectMaintenanceService() 
    {
        return (ProjectMaintenanceService)getService("projectMaintenanceService");
    }
    
    public PageMaintenanceService getPageMaintenanceService() 
    {
        return (PageMaintenanceService)getService("pageMaintenanceService");
    }
}