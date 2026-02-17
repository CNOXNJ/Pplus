package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvFieldIndexModel;
import com.csc.fsg.life.avm.arch.bo.AvalfldValidationModel;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;

public interface FieldMaintenanceService extends Service
{   
    /**
     * Fetch the list of Fields based on the given criteria.
     */
    public List fetchFields(ServiceParam param, AvFieldIndexModel avFieldIndexModel);
    
    /**
     * Fetch the list of Allowable Values for the given field key.
     */
    public List fetchAllowableValuesForField(ServiceParam param, String fieldKey);
    
    /**
     * Fetch the list of Allowable Ranges for the given field key.
     */
    public List fetchAllowableRangesForField(ServiceParam param, String fieldKey);
    
    /**
     * Fetch the list of fields used for validation of a field add or update.
     */
    public List fetchFieldValidationData(ServiceParam param, AvalfldValidationModel validationModel);
    
    /**
     * Add a Field to the database.
     */
    @ServiceMetaData(transaction=true)
    public void add(ServiceParam param, AvFieldIndexModel avFieldIndexModel); 
    
    /**
     * Update the given Field.
     */
    @ServiceMetaData(transaction=true)
    public void update(ServiceParam param, AvFieldIndexModel avFieldIndexModel);
    
    /**
     * Delete the given Field.
     */
    public void delete(ServiceParam param, AvFieldIndexModel avFieldIndexModel);
}