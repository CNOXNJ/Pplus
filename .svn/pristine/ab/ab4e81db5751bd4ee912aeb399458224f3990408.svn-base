package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;


/**
 * Interface implemented by a class providing storage services to the
 * Application/Environment Maintenance pages.
 */
public interface ApplicationEnvironmentMaintenanceService extends Service
{
	/**
	 * Fetch and return from the database all Application/Environment rows,
	 * whose data matches the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Application/Environments to be fetched.
	 * 
	 * @return List A list of Application/Environments fetched according to
	 *         input criteria.
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public List getMatchingApplicationEnvironmentList(ServiceParam param, AvapenModel model);

	/**
	 * Save a new Application/Environment to the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing an Application/Environment to be
	 *            saved.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void add(ServiceParam param, AvapenModel model);

	/**
	 * Update an Application/Environment in the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing the Application/Environment to be
	 *            updated.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void update(ServiceParam param, AvapenModel model);

	/**
	 * Delete an Application/Environment from the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing the Application/Environment to be
	 *            updated.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void delete(ServiceParam param, AvapenModel model);
}
