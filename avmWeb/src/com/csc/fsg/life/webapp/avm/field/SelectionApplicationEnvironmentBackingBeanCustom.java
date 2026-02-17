package com.csc.fsg.life.webapp.avm.field;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.avm.arch.bo.AvapenModelImpl;
import com.csc.fsg.life.avm.arch.bo.AvapplModel;
import com.csc.fsg.life.avm.arch.bo.AvenvModel;
import com.csc.fsg.life.avm.arch.bo.AvprojModel;
import com.csc.fsg.life.avm.arch.bo.AvprojModelImpl;
import com.csc.fsg.life.avm.arch.service.ApplicationMaintenanceService;
import com.csc.fsg.life.avm.context.AvmUserContext;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/**
 */
public class SelectionApplicationEnvironmentBackingBeanCustom 
    extends SelectionApplicationEnvironmentBackingBean 
{	
    // unique id of this page
    private String appEnvSelectionId = "APP_ENV_SELECTION";
    
	/**
	 */
	public SelectionApplicationEnvironmentBackingBeanCustom() {
	}

	/**
	 * @exception BusinessObjectException
	 */
	public void init() throws BusinessException {
		if (isInitialized())
			return;

		super.init();
        
        clearSummary();
        
        applicationKey = (String) FacesUtils.getRequestAttribute(APPLICATION_KEY);       
        environmentKey = (String) FacesUtils.getRequestAttribute(ENVIRONMENT_KEY);  
        companyKey = (String) FacesUtils.getRequestAttribute(COMPANY_KEY);
	}

	/**
	 * @return List
	 */
	public List getApplicationKeyOptions() {

		AvapplModel model = (AvapplModel)getBean("avapplModel");
		List resultList = new ArrayList();
		List applications = getApplicationMaintenanceService().getMatchingApplicationList(buildServiceParam(), model);

		if (applications == null)
			return resultList;
		
		resultList.add(new SelectItem(" ", " "));
		for (Iterator itt = applications.iterator(); itt.hasNext();) {
			AvapplModel avapplModel = (AvapplModel) itt.next();
			
			// create a select item for each value
			resultList.add(new SelectItem(avapplModel.getApplKey(), avapplModel.getApplId()));
		}

		return resultList;
	}

	public void applicationOnChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		getEnvironmentKeyOptions();

		FacesContext.getCurrentInstance().renderResponse();
	}

	public List getEnvironmentKeyOptions() {

		AvmUserContext context = (AvmUserContext) getUserContext();
		// model
		AvapenModel model = new AvapenModelImpl();
		List selectItemsList = new ArrayList();

		if (applicationKey != null && applicationKey.trim().length() > 0) {

			model.setApplKey(applicationKey);
			List environments = getSelectionApplicationEnvironmentService().getEnvironmentsForApplication(context, model);
						
			for (int i = 0; i < environments.size(); i++) {
				AvenvModel avenvModel = ((AvenvModel) environments.get(i));				
				
                if (i == 0 && environmentKey == null)
                    environmentKey = avenvModel.getEnvrnmntKey();
                
                selectItemsList.add(new SelectItem(avenvModel.getEnvrnmntKey(), avenvModel.getEnvrnmntId()));
			}

			return selectItemsList;
		}
                
		return SelectHelper.setUpSelectItem(new ArrayList());
	}

	public void environmentOnChange(ValueChangeEvent event) {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		getCompanyKeyOptions();

		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Build list of choices for companyKey
	 */
	public List getCompanyKeyOptions() {
		AvmUserContext context = (AvmUserContext) getUserContext();

        List options = new ArrayList();
        if (StringUtils.hasText(applicationKey)) {
            if (StringUtils.hasText(environmentKey)) {
    			context.setAvmApplicationKey(applicationKey);
    			context.setAvmEnvironmentKey(environmentKey);
    
    			options = SelectHelper.setUpSelectItem(getUserContext(), "AVMCompany");
            }
            
            if (options == null || options.size() == 0)
                options.add(new SelectItem(ALL_COMPANY_KEY, "All Companies"));
		}
        
		return options;
	}

    public boolean isApplicationKeySelected() {
        return !StringUtils.hasText(applicationKey);
    }
    
	public String maintainFields() {
        
        // build the summary object
        buildSummary(applicationKey, environmentKey);
        
		FacesUtils.setRequestAttribute(APPLICATION_KEY, applicationKey);
		FacesUtils.setRequestAttribute(ENVIRONMENT_KEY, environmentKey);
		FacesUtils.setRequestAttribute(COMPANY_KEY, companyKey);
		FacesUtils.setRequestAttribute(PREVIOUS_PAGE, appEnvSelectionId);
        
        FacesUtils.resetManagedBean("FieldMaintenanceBackingBean");
        
		return "MAINTAIN_FIELDS";
	}

	public ApplicationMaintenanceService getApplicationMaintenanceService() {
		return (ApplicationMaintenanceService)getService("applicationMaintenanceService");
	}
}
