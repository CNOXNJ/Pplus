package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentPageIndexModel;
import com.csc.fsg.life.avm.arch.bo.AvaepModel;
import com.csc.fsg.life.avm.arch.bo.AvpfldModel;
import com.csc.fsg.life.avm.arch.dao.AvaepDAO;
import com.csc.fsg.life.avm.arch.dao.AvpfldDAO;
import com.csc.fsg.life.biz.service.ServiceParam;


public class ApplicationEnvironmentPageMaintenanceServiceImpl
	extends AvmBusinessService
	implements ApplicationEnvironmentPageMaintenanceService
{
	private AvaepDAO avaepDAO;
    private AvpfldDAO avpfldDAO;

	/**
	 * Set value of avaepDAO.
	 * 
	 * @param avaepDAO
	 *            An instance of a DAO object, to be used for accessing the
	 *            database and performing the required actions.
	 */
	public void setAvaepDAO(AvaepDAO avaepDAO)
	{
		this.avaepDAO = avaepDAO;
	}

    /**
     * Set value of avpfldDAO.
     * 
     * @param avpfldDAO
     *            An instance of a DAO object, to be used for accessing the
     *            database and performing the required actions.
     */
    public void setAvpfldDAO(AvpfldDAO avpfldDAO)
    {
        this.avpfldDAO = avpfldDAO;
    }
    
	/**
	 * Fetch and return from the database all Application/Environment/Page rows,
	 * whose data matches the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Application/Environment/Pages to be fetched.
	 * 
	 * @return List A list of Application/Environment/Pages fetched according to
	 *         input criteria.
	 */
	public List getMatchingApplicationEnvironmentPageList(ServiceParam param, ApplicationEnvironmentPageIndexModel model)
	{
		List applicationEnvironmentPages = avaepDAO.selectPagesForApplicationEnvironment(model);
		return applicationEnvironmentPages;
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
	 * @return List A list of Application/Environments/Page fetched according to
	 *         input criteria.
	 */
	public List getAvailableApplicationEnvironmentPageList(ServiceParam param, ApplicationEnvironmentPageIndexModel model)
	{
		List availablePages = avaepDAO.selectAvailablePagesForApplicationEnvironment(model);
		return availablePages;
	}

    /**
     * Fetch and return from the database all Fields rows attached to a given
     * environment/page.
     * 
     * @param param
     *            Applicable run-time information.
     * 
     * @param model
     *            Data container with attribute values used to define the set of
     *            Application/Environments/Page to be fetched.
     * 
     * @return List A list of Fields attached to given environment/page
     */
    public List getAllFieldsForPage(ServiceParam param, AvpfldModel model)
    {
        return avpfldDAO.selectAllFieldsForPage(model);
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
	public void add(ServiceParam param, AvaepModel model)
	{
		buildLastChangedBy(param, model);
		avaepDAO.insert(model);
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
	public void delete(ServiceParam param, AvaepModel model)
	{
		avaepDAO.delete(model);
	}

    /**
     * Removes the attachment between a Page and a particular field.
     * 
     * @param param
     *            Applicable run-time information.
     * 
     * @param model
     *            Data container representing the Field to be
     *            detached from Page.
     */
    public void deleteFieldPageAttachment(ServiceParam param, AvpfldModel model)
    {
        avpfldDAO.deleteAVPFLD(model);
    }
    
	/**
	 * Build contents of the last-changed-by column, using data supplied in the
	 * user context.
	 */
	private void buildLastChangedBy(ServiceParam param, AvaepModel model)
	{
		String userId = param.getUserContext().getUserId8();
		model.setLstChangedBy(userId.toUpperCase());
	}
}