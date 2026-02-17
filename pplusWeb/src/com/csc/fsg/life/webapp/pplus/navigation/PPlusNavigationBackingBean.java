package com.csc.fsg.life.webapp.pplus.navigation;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.event.PPlusEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionResult;
import com.csc.fsg.life.webapp.navigation.NavigationBackingBean;
import com.csc.fsg.life.webapp.navigation.NavigationHierarchy;
import com.csc.fsg.life.webapp.navigation.NavigationItem;
import com.csc.fsg.life.webapp.util.FacesUtils;


/**
 **/
public class PPlusNavigationBackingBean extends NavigationBackingBean
{

    private NavigationHierarchy mainNavigationHierarchy		 		= null;
    private NavigationHierarchy producerNavigationHierarchy 		= null;
    private NavigationHierarchy policyNavigationHierarchy 			= null;
    private NavigationHierarchy organizationNavigationHierarchy 	= null;
    private NavigationHierarchy templateNavigationHierarchy 		= null;
    private NavigationHierarchy taxNavigationHierarchy	 			= null;
    private NavigationHierarchy accountNavigationHierarchy			= null;
    private NavigationHierarchy preCalcHistoryNavigationHierarchy 	= null;
    private NavigationHierarchy miscNavigationHierarchy	 			= null;

    public NavigationHierarchy getMainNavigationHierarchy()
    {
    	if(mainNavigationHierarchy == null)
    		mainNavigationHierarchy = (NavigationHierarchy)getBean("mainNavigationHierarchy"); 
        return mainNavigationHierarchy;
    }
    
    public NavigationHierarchy getProducerNavigationHierarchy()
    {
    	if(producerNavigationHierarchy == null)
    		producerNavigationHierarchy = (NavigationHierarchy)getBean("producerNavigationHierarchy"); 
        return producerNavigationHierarchy;
    }

    public NavigationHierarchy getPolicyNavigationHierarchy()
    {
    	if(policyNavigationHierarchy == null)
    		policyNavigationHierarchy = (NavigationHierarchy)getBean("policyNavigationHierarchy"); 
        return policyNavigationHierarchy;
    }

    public NavigationHierarchy getOrganizationNavigationHierarchy()
    {
    	if(organizationNavigationHierarchy == null)
    		organizationNavigationHierarchy = (NavigationHierarchy)getBean("organizationNavigationHierarchy"); 
        return organizationNavigationHierarchy;
    }
    
    public NavigationHierarchy getTemplateNavigationHierarchy()
    {
    	if(templateNavigationHierarchy == null)
    		templateNavigationHierarchy = (NavigationHierarchy)getBean("templateNavigationHierarchy"); 
        return templateNavigationHierarchy;
    }
    
    public NavigationHierarchy getTaxNavigationHierarchy()
    {
    	if(taxNavigationHierarchy == null)
    		taxNavigationHierarchy = (NavigationHierarchy)getBean("taxNavigationHierarchy"); 
        return taxNavigationHierarchy;
    }
    
    public NavigationHierarchy getaccountNavigationHierarchy()
    {
    	if(accountNavigationHierarchy == null)
    		accountNavigationHierarchy = (NavigationHierarchy)getBean("accountNavigationHierarchy"); 
        return accountNavigationHierarchy;
    }
    
    public NavigationHierarchy getPreCalcHistoryNavigationHierarchy()
    {
    	if(preCalcHistoryNavigationHierarchy == null)
    		preCalcHistoryNavigationHierarchy = (NavigationHierarchy)getBean("preCalcHistoryNavigationHierarchy"); 
        return preCalcHistoryNavigationHierarchy;
    }
    
    public NavigationHierarchy getMiscNavigationHierarchy()
    {
    	if(miscNavigationHierarchy == null)
    		miscNavigationHierarchy = (NavigationHierarchy)getBean("miscNavigationHierarchy"); 
        return miscNavigationHierarchy;
    }

    /**
     * Determine the navigation hierarchy to display based on
     * the context of the user's session.
     */
    protected NavigationHierarchy determineHierarchy()
    {
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		if (userContext == null)
			return null;

		int mode = userContext.getMode();
		
		if (userContext.hasCurrentProducer() && mode == PPlusUserContext.MODE_PRODUCER){
			NavigationHierarchy producerNav = getProducerNavigationHierarchy(); 
			producerNav.setRefreshRequired(true);
			return producerNav;
		}
		if (userContext.hasCurrentPolicy() && mode == PPlusUserContext.MODE_POLICY){
			NavigationHierarchy policyNav = getPolicyNavigationHierarchy(); 
			policyNav.setRefreshRequired(true);
			return policyNav;
		}
		if (userContext.hasCurrentAgency() && mode == PPlusUserContext.MODE_OFFICE){
			NavigationHierarchy officeNav = getOrganizationNavigationHierarchy(); 
			officeNav.setRefreshRequired(true);
			return officeNav;
		}
		if (userContext.hasCurrentAgentTemplate() && mode == PPlusUserContext.MODE_TEMPLATE){
			NavigationHierarchy templateNav = getTemplateNavigationHierarchy(); 
			templateNav.setRefreshRequired(true);
			return templateNav;
		}
		if (userContext.hasCurrentProducer() && mode == PPlusUserContext.MODE_TAX){
			NavigationHierarchy taxNav = getTaxNavigationHierarchy(); 
			taxNav.setRefreshRequired(true);
			return taxNav;
		}
		if (mode == PPlusUserContext.MODE_MISC){
			NavigationHierarchy miscNav = getMiscNavigationHierarchy(); 
			miscNav.setRefreshRequired(true);
			return miscNav;
		}
		if(userContext.hasCurrentPolicy() && mode == PPlusUserContext.MODE_CASE){
			NavigationHierarchy caseNav = getaccountNavigationHierarchy(); 
			caseNav.setRefreshRequired(true);
			return caseNav;
		}
		if(userContext.hasCurrentPolicy() && mode == PPlusUserContext.MODE_PRECALC_HISTORY){
			NavigationHierarchy preCalcNav = getPreCalcHistoryNavigationHierarchy(); 
			preCalcNav.setRefreshRequired(true);
			return preCalcNav;
		}
		if (userContext.isLoggedIn()){
			NavigationHierarchy mainNav = getMainNavigationHierarchy(); 
			mainNav.setRefreshRequired(true);
			return mainNav;
		}
		else
			return null;
    }

    /**
     * determine if matching item found is null or not
     * @param matchingItem
     * @return
     */
    protected boolean isMatchingItemValid(NavigationItem matchingItem) {
		if(matchingItem!=null){
			FacesUtils.setSessionAttribute("selectedNavItemUrl", matchingItem.getUrl());
			return true;
		}
		return false;
	}
    
	public void customPermissions(NavigationItem item) {
		UserContext userContext = getUserContext();
		
		PPlusEventConditionHandler eventCondHandler = (PPlusEventConditionHandler) item.getEventConditionHandler();
		if (eventCondHandler != null) {
			PPlusEventConditionResult result = eventCondHandler.isEventVisible(userContext, getSessionData());
			item.setVisible(result.isVisible());
		}
	}
}
