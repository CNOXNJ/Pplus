package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;

//TODO: Uncomment and complete all metadata specifications.

//@ServiceMetaData(functionalId = "???")
public interface CompensationRuleLookupService
	extends Service
{
	/**
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for Plan Codes inquiry.
	 * 
	 * @return A list of plan codes matching key data supplied in
	 *         <em>model,</em> and retrieved from <em>TOB2O</em>.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<String> getPlanCodes(ServiceParam param, Tob2oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOB2O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<Tob2oModel> lookupOb2Rules(ServiceParam param, Tob2oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOB3O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<Tob3oModel> lookupOb3Rules(ServiceParam param, Tob3oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOB4O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<Tob4oModel> lookupOb4Rules(ServiceParam param, Tob4oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOB5O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<Tob5oModel> lookupOb5Rules(ServiceParam param, Tob5oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBAO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<TobaoModel> lookupObaRules(ServiceParam param, TobaoModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBCO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<TobcoModel> lookupObcRules(ServiceParam param, TobcoModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBEO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<TobeoModel> lookupObeRules(ServiceParam param, TobeoModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBVR business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<TobvrModel> lookupObvRules(ServiceParam param, TobvrModel model)
		throws BusinessException;

	/**
	 * Retrieve from table ACRS1 Commission Rate Overrides matching the key data
	 * in <em>model</em>.<br>
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the rate overrides lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<Acrs1Model> lookupCommissionRateOverrides(ServiceParam param, Acrs1Model model)
		throws BusinessException;
}
