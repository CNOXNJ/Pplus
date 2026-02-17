package com.csc.fsg.life.webapp.avm.summarybar;

import com.csc.fsg.life.avm.arch.service.ApplicationMaintenanceService;
import com.csc.fsg.life.avm.arch.service.EnvironmentMaintenanceService;
import com.csc.fsg.life.webapp.avm.common.AvmBaseBackingBean;
import com.csc.fsg.life.webapp.avm.common.AvmSessionData;

public class AvmSummaryBarBackingBean extends AvmBaseBackingBean
{
    
    public String getEnvironmentId()
    {
        AvmSessionData sessionData = (AvmSessionData)getSessionData();
        AvmSummary summary = sessionData.getSummary();
        String environmentKey = summary.getEnvironmentKey();
        
        // fetch the environment id if needed
        String environmentId = summary.getEnvironmentId();
        if (environmentId == null) {
            environmentId = getEnvironmentMaintenanceService().getEnvironmentId(buildServiceParam(), environmentKey);
            summary.setEnvironmentId(environmentId);
        }
        
        return environmentId;
    }
    
    public String getApplicationId() 
    {
        AvmSessionData sessionData = (AvmSessionData)getSessionData();
        AvmSummary summary = sessionData.getSummary();
        String applicationKey = summary.getApplicationKey();
        
        // fetch the application id if needed
        String applicationId = summary.getApplicationId();
        if (applicationId == null) {
            applicationId = getApplicationMaintenanceService().getApplicationId(buildServiceParam(), applicationKey);
            summary.setApplicationId(applicationId);
        }
        
        return applicationId;
    }

    public boolean isSummaryRendered()
    {
        AvmSessionData sessionData = (AvmSessionData)getSessionData();
        return sessionData.getSummary() != null;
    }
    
    public ApplicationMaintenanceService getApplicationMaintenanceService()
    {
        return (ApplicationMaintenanceService)getService("applicationMaintenanceService");
    }

    public EnvironmentMaintenanceService getEnvironmentMaintenanceService()
    {
        return (EnvironmentMaintenanceService)getService("environmentMaintenanceService");
    }   
}