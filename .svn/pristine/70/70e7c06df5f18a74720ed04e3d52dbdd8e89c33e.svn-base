package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvapenModel;
import com.csc.fsg.life.avm.arch.dao.AvapenDAO;
import com.csc.fsg.life.biz.service.ServiceParam;


public class ApplicationEnvironmentMaintenanceServiceImpl
	extends AvmBusinessService
	implements ApplicationEnvironmentMaintenanceService
{
	private AvapenDAO avapenDAO;

	/**
	 * Set value of avapenDAO.
	 * 
	 * @param avapenDAO
	 *            An instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvapenDAO(AvapenDAO avapenDAO)
	{
		this.avapenDAO = avapenDAO;
	}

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
	public List getMatchingApplicationEnvironmentList(ServiceParam param, AvapenModel model)
	{
		List applicationEnvironments = avapenDAO.selectListFromAVAPEN(model);
		return applicationEnvironments;
	}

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
	public void add(ServiceParam param, AvapenModel model)
	{
		buildLastChangedBy(param, model);
		avapenDAO.insertAVAPEN(model);
	}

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
	public void update(ServiceParam param, AvapenModel model)
	{
		buildLastChangedBy(param, model);
		avapenDAO.updateAVAPEN(model);
	}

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
	public void delete(ServiceParam param, AvapenModel model)
	{
		avapenDAO.deleteAVAPEN(model);
	}

	/**
	 * Build contents of the last-changed-by column, using data supplied in the
	 * user context.
	 */
	private void buildLastChangedBy(ServiceParam param, AvapenModel model)
	{
		String userId = param.getUserContext().getUserId8();
		model.setLstChangedBy(userId.toUpperCase());
	}
}
