package com.csc.fsg.life.avm.arch.service;

import java.util.List;

import com.csc.fsg.life.avm.arch.bo.ApplicationEnvironmentPromoteModel;
import com.csc.fsg.life.avm.arch.bo.AvalfldModel;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;


/**
 * Interface implemented by a class providing storage services to the
 * Application/Environment Promote/Export pages.
 */
public interface ApplicationEnvironmentPromoteService extends Service
{
	/**
	 * Fetch and return from the database all Available Fields, whose data
	 * matches the given input.
	 * 
	 * @param param
	 *            Applicable run-time information.
	 * 
	 * @param model
	 *            Data container with attribute values used to define the set of
	 *            Applications to be fetched.
	 * 
	 * @return List A list of Available Fields fetched according to input
	 *         criteria.
	 */
	@ServiceMetaData (eventType="INQUIRY")
	public List getPromotionFieldsList(ServiceParam param, AvalfldModel model);

	/**
	 * Promote an Application/Environment data, as indicated in promoteModel.
	 * 
	 * @param param
	 *            The run-time information
	 * 
	 * @param promoteModel
	 *            The container with information selected for promotion.
	 * 
	 * @exception BusinessObjectException
	 *                Thrown if an error occurs in the course of the promotion
	 *                process.
	 */
	@ServiceMetaData (eventType="UPDATE", transaction=true)
	public void promoteData(ServiceParam param, ApplicationEnvironmentPromoteModel promoteModel)
		throws BusinessObjectException;
}
