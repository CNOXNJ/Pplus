package com.csc.fsg.life.webapp.avm.common;

import java.io.Serializable;
import java.util.Iterator;

import javax.faces.component.UIComponent;

import com.csc.fsg.life.avm.arch.common.*;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.webapp.avm.summarybar.AvmSummary;
import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public abstract class AvmBaseBackingBean 
    extends BaseBackingBean implements Serializable, AvmConstants 
{
	// utility for retrieving error messages
	protected FacesErrorUtil baseErrorUtil = null;
	public static final String APPLICATION_KEY = "applicationKey";
	public static final String ENVIRONMENT_KEY = "environmentKey";
	public static final String COMPANY_KEY = "companyKey";
	public static final String PROJECTID_KEY = "projectIdKey";
    public static final String FIELD_NAME = "fieldNameKey";
    
    // constant used as key to store the previous page
    public static final String PREVIOUS_PAGE = "previousPage";
	
	public AvmBaseBackingBean() {
		baseErrorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.common.AvmBase");
	}

	/**
	 * Builds the parameter object required for invoking business services.
	 * 
	 * @return ServiceParam
	 */
	protected ServiceParam buildServiceParam() {
		ServiceParam param = super.buildServiceParam();
		return param;
	}

	public void pageClear() {
		if (getSessionData() != null) {
			
			// Reset the navigation tabs
			resetNavigationState();
		}
	}

	public void resetNavigationState() {
		FacesUtils.resetManagedBean("NavigationBackingBean");
	}

    /**
     * Build the summary object that will be used to build the summary bar.
     */
    public void buildSummary(String avmApplicationKey, String avmEnvironmentKey) {
        AvmSummary summary = new AvmSummary();
        summary.setApplicationKey(avmApplicationKey);
        summary.setEnvironmentKey(avmEnvironmentKey);
        
        AvmSessionData sessionData = (AvmSessionData)getSessionData();
        sessionData.setSummary(summary);
    }
    
    /**
     * Clear the summary object.
     */
    public void clearSummary() {
        AvmSessionData sessionData = (AvmSessionData)getSessionData();
        sessionData.setSummary(null);
    }
    
    public AvmSummary getSummary() {
        AvmSessionData sessionData = (AvmSessionData)getSessionData();
        return sessionData.getSummary();
    }
    
	/**
	 * @param root
	 * @param id
	 * @return UIComponent
	 */
	protected UIComponent findJSFComponent(UIComponent root, String id) {
		if (root.getId() != null && root.getId().equals(id))
			return root;

		if (root.getChildCount() == 0)
			return null;

		for (Iterator i = root.getChildren().iterator(); i.hasNext();) {
			UIComponent comp = findJSFComponent((UIComponent) i.next(), id);
			if (comp != null)
				return comp;
		}

		return null;
	}

}