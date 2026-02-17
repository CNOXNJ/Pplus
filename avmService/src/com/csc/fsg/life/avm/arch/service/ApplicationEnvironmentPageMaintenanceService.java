package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentPageIndexModel;
import com.csc.fsg.life.avm.arch.bo.AvaepModel;
import com.csc.fsg.life.avm.arch.bo.AvpfldModel;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;


/**
 * Interface implemented by a class providing storage services to the
 * Application/Environment/Page Maintenance pages.
 */
public interface ApplicationEnvironmentPageMaintenanceService extends Service
{
	/**
	 * Fetch and return from the database all Application/Environment/Page rows,
	 * whose data matches the given input.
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
	@ServiceMetaData (eventType="INQUIRY")
	public List getMatchingApplicationEnvironmentPageList(ServiceParam param, ApplicationEnvironmentPageIndexModel model);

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
	@ServiceMetaData (eventType="INQUIRY")
	public List getAvailableApplicationEnvironmentPageList(ServiceParam param, ApplicationEnvironmentPageIndexModel model);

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
	@ServiceMetaData (eventType="INQUIRY")
    public List getAllFieldsForPage(ServiceParam param, AvpfldModel model);
    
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
	@ServiceMetaData (eventType="UPDATE")
	public void add(ServiceParam param, AvaepModel model);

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
	@ServiceMetaData (eventType="UPDATE")
	public void delete(ServiceParam param, AvaepModel model);
    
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
	@ServiceMetaData (eventType="UPDATE")
    public void deleteFieldPageAttachment(ServiceParam param, AvpfldModel model);
}
