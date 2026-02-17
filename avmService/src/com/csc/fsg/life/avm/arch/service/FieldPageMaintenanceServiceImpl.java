package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvpfldModel;
import com.csc.fsg.life.avm.arch.bo.FieldPageIndexModel;
import com.csc.fsg.life.avm.arch.dao.AvpfldDAO;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.ServiceParam;


public class FieldPageMaintenanceServiceImpl
	extends AvmBusinessService
	implements FieldPageMaintenanceService
{
	private AvpfldDAO avpfldDAO;

	/**
	 * Set value of avaepDAO.
	 * 
	 * @param avaepDAO
	 *            An instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvpfldDAO(AvpfldDAO avpfldDAO)
	{
		this.avpfldDAO = avpfldDAO;
	}

	/**
	 * Fetch and return from the database all Field/Page rows,
	 * whose data matches the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Fields/Page to be fetched.
	 * 
	 * @return List A list of Fields/Page fetched according to
	 *         input criteria.
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public List getMatchingFieldPageList(ServiceParam param, FieldPageIndexModel model)
	{
		List fieldPages = avpfldDAO.selectPagesForField(model);
		return fieldPages;
	}

	/**
	 * Fetch and return from the database all Application/Environment/Page rows,
	 * pages not attached to the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Application/Environments/Page to be fetched.
	 * 
	 * @return List A list of Pages fetched according to input criteria.
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public List getAvailableFieldPageList(ServiceParam param, FieldPageIndexModel model)
	{
		List availablePages = avpfldDAO.selectAvailablePagesForField(model);
		return availablePages;
	}

	/**
	 * Save a new Application/Environment/Page to the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing an Application/Environment/Page to be
	 *            saved.
	 */
	public void add(ServiceParam param, AvpfldModel model)
	{
		buildLastChangedBy(param, model);
		avpfldDAO.insertAVPFLD(model);
	}

	/**
	 * Delete an Application/Environment/Page from the database.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container representing the Application/Environment/Page to be
	 *            updated.
	 */
	public void delete(ServiceParam param, AvpfldModel model)
	{
		avpfldDAO.deleteAVPFLD(model);
	}

	/**
	 * Build contents of the last-changed-by column, using data supplied in the
	 * user context.
	 */
	private void buildLastChangedBy(ServiceParam param, AvpfldModel model)
	{
		String userId = param.getUserContext().getUserId8();
		model.setLstChangedBy(userId.toUpperCase());
	}
}
