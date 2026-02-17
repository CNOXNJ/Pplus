package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvpageModel;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;


public interface PageMaintenanceService extends Service
{
    /**
     * Fetch the list of rows representing joined AVPAGE and AVAPPL, 
     * based on the given criteria.
     */
    public List fetchPages(ServiceParam param, AvpageModel avpageModel);
    
    /**
	 * Fetch and return from the database all Page rows, whose data matches 
	 * the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Pages to be fetched.
	 * 
	 * @return List A list of Pages fetched according to input criteria.
     */
    @ServiceMetaData (eventType="INQUIRY")
    public List getMatchingPageList(ServiceParam param, AvpageModel avpageModel);

    /**
     * Add a Page to the database.
     */
    public void add(ServiceParam param, AvpageModel avpageModel)
    	throws BusinessException, ServiceManagerException;
    
    /**
     * Update the given Page.
     */
    public void update(ServiceParam param, AvpageModel avpageModel)
    	throws BusinessException, ServiceManagerException;
    
    /**
     * Delete the given Page.
     */
    public void delete(ServiceParam param, AvpageModel avpageModel)
    	throws BusinessException, ServiceManagerException;
}
