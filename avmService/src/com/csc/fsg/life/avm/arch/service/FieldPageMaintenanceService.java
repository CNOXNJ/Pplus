package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.AvpfldModel;
import com.csc.fsg.life.avm.arch.bo.FieldPageIndexModel;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;


/**
 * Interface implemented by a class providing storage services to the
 * Field/Page Maintenance pages.
 */
public interface FieldPageMaintenanceService extends Service
{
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
	public List getMatchingFieldPageList(ServiceParam param, FieldPageIndexModel model);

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
	public List getAvailableFieldPageList(ServiceParam param, FieldPageIndexModel model);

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
	public void add(ServiceParam param, AvpfldModel model);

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
	public void delete(ServiceParam param, AvpfldModel model);
}
