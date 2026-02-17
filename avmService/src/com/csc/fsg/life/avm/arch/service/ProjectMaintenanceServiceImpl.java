package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvprojModel;
import com.csc.fsg.life.avm.arch.bo.ProjectIndexModel;
import com.csc.fsg.life.avm.arch.dao.AvprojDAO;
import com.csc.fsg.life.biz.service.ServiceParam;


public class ProjectMaintenanceServiceImpl
	extends AvmBusinessService
	implements ProjectMaintenanceService
{
	private AvprojDAO avprojDAO;

	/**
	 * Set value of avprojDAO.
	 * 
	 * @param avprojDAO
	 *            The instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvprojDAO(AvprojDAO avprojDAO)
	{
		this.avprojDAO = avprojDAO;
	}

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
	public List getMatchingProjectList(ServiceParam param, ProjectIndexModel model)
	{
    	// if "all pages" are requested, set app key to null so all pages will be
    	// returned
    	if (model.getApplKey() != null && 
    			model.getApplKey().equalsIgnoreCase(ALL_APPL_KEY))
    		model.setApplKey(null);
    	
		List matchingProjects = avprojDAO.selectListFromAvProjAppl(model);
		return matchingProjects;
	}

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
	public List getMatchingProjectList(ServiceParam param, AvprojModel model)
	{
		List matchingProjects = avprojDAO.selectListFromAVPROJ(model);
		return matchingProjects;
	}

	/**
	 * Save a new Project to the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing a Project to be saved.
	 */
	public void add(ServiceParam param, AvprojModel model)
	{
		buildLastChangedBy(param, model);
		avprojDAO.insertAVPROJ(model);
	}

	/**
	 * Update a Project in the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing a Project to be updated.
	 */
	public void update(ServiceParam param, AvprojModel model)
	{
		buildLastChangedBy(param, model);
		avprojDAO.updateAVPROJ(model);
	}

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
	public void delete(ServiceParam param, AvprojModel model)
	{
		avprojDAO.deleteAVPROJ(model);
	}

	/**
	 * Build contents of the last-changed-by column, using data supplied in the
	 * user context.
	 */
	private void buildLastChangedBy(ServiceParam param, AvprojModel model)
	{
		String userId = param.getUserContext().getUserId8();
		model.setLstChangedBy(userId.toUpperCase());
	}
}
