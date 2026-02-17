package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvenvModel;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;

public interface EnvironmentMaintenanceService extends Service
{
    
    /**
     * Fetch a list of Environments based on the given criteria.
     */
    public List fetchEnvironments(ServiceParam param, AvenvModel avenvModel);
    
    /**
     * Fetch and return from the database the id of the environment with the 
     * given key.
     * 
     * @param param Applicable run-time information.
     * @param environmentKey the key of the environment to get the id for.
     * 
     * @return The id of the environment with the given key.
     */
    @ServiceMetaData (eventType="INQUIRY")
    public String getEnvironmentId(ServiceParam param, String environmentKey);
    
    /**
     * Add an Environment to the database.
     */
    public void add(ServiceParam param, AvenvModel avenvModel);
    
    /**
     * Update the given Environment.
     */
    public void update(ServiceParam param, AvenvModel avenvModel);
    
    /**
     * Delete the given Environment.
     */
    public void delete(ServiceParam param, AvenvModel avenvModel);
}