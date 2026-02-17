package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvprojModel;
import com.csc.fsg.life.avm.arch.bo.ProjectIndexModel;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;


/**
 * Interface implemented by a class providing storage services to the Project
 * Maintenance pages.
 */
public interface ProjectMaintenanceService extends Service
{
	/**
	 * Fetch and return from the database all Projects, whose data matches the
	 * given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Projects to be fetched.
	 * 
	 * @return List A list of Projects fetched according to input criteria.
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public List getMatchingProjectList(ServiceParam param, ProjectIndexModel model);

	/**
	 * Fetch and return from the database all Projects, whose data matches the
	 * given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Projects to be fetched.
	 * 
	 * @return List A list of Projects fetched according to input criteria.
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public List getMatchingProjectList(ServiceParam param, AvprojModel model);

	/**
	 * Save a new Project to the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing a Project to be saved.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void add(ServiceParam param, AvprojModel model);

	/**
	 * Update a Project in the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing a Project to be updated.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void update(ServiceParam param, AvprojModel model);

	/**
	 * Delete a Project from the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container reflecting representing a Project to be
	 *            deleted.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void delete(ServiceParam param, AvprojModel model);
}
