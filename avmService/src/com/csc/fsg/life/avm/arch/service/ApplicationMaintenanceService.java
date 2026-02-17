package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvapplModel;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;


/**
 * Interface implemented by a class providing storage services to the
 * Application Maintenance pages.
 */
public interface ApplicationMaintenanceService extends Service
{
	/**
	 * Fetch and return from the database all Applications, whose data matches
	 * the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Applications to be fetched.
	 * 
	 * @return List A list of Applications fetched according to input criteria.
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public List getMatchingApplicationList(ServiceParam param, AvapplModel model);

    /**
     * Fetch and return from the database the id of the application with the 
     * given key.
     * 
     * @param param Applicable run-time information.
     * @param applicationKey the key of the application to get the id for.
     * 
     * @return The id of the application with the given key.
     */
	@ServiceMetaData (eventType="INQUIRY")
	public String getApplicationId(ServiceParam param, String applicationKey);
     
	/**
	 * Save a new Application to the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing a Application to be saved.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void add(ServiceParam param, AvapplModel model);

	/**
	 * Update an Application in the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing a Application to be updated.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void update(ServiceParam param, AvapplModel model);
}
