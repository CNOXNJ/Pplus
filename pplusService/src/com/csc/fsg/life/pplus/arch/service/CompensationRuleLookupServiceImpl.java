package com.csc.fsg.life.pplus.arch.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.BusinessService;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.BusinessRuleModelKeyView;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob2oPlanCodeModel;
import com.csc.fsg.life.pplus.arch.bo.Tob2oPlanCodeModelImpl;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;
import com.csc.fsg.life.pplus.arch.dao.Acrs1DAO;
import com.csc.fsg.life.pplus.arch.dao.Acrs1DAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob2oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob2oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob2oPlanCodeDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob2oPlanCodeDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob3oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob3oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob4oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob4oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.Tob5oDAO;
import com.csc.fsg.life.pplus.arch.dao.Tob5oDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobaoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobaoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobcoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobcoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobeoDAO;
import com.csc.fsg.life.pplus.arch.dao.TobeoDAOImpl;
import com.csc.fsg.life.pplus.arch.dao.TobvrDAO;
import com.csc.fsg.life.pplus.arch.dao.TobvrDAOImpl;

@Service("compensationRuleLookupService")
public class CompensationRuleLookupServiceImpl
	extends BusinessService
	implements CompensationRuleLookupService
{
	private static final long serialVersionUID = -7484646576231245950L;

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
	public List<String> getPlanCodes(ServiceParam param, Tob2oModel model)
		throws BusinessException
	{
// SHK 01/13/2011 123460
		Tob2oPlanCodeDAO dao = new Tob2oPlanCodeDAOImpl(param.getUserContext());
// SHK 01/13/2011 123460
		Set<String> planCodes = new HashSet<String>();

		try
		{
// SHK 01/13/2011 123460
			Tob2oPlanCodeModel model2 = new Tob2oPlanCodeModelImpl(model);
			List<Tob2oPlanCodeModel> results = dao.selectPlanCodeListFromTOB2O(model2);
			for (Tob2oPlanCodeModel result : results)
				planCodes.add(result.getBaseCovPlanCd());
// SHK 01/13/2011 123460
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return new ArrayList<String>(planCodes);
	}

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
	public List<Tob2oModel> lookupOb2Rules(ServiceParam param, Tob2oModel model)
		throws BusinessException
	{
		
		Tob2oDAO dao = new Tob2oDAOImpl(param.getUserContext());
		List<Tob2oModel> rules = new ArrayList<Tob2oModel>();

		try
		{
			Tob2oModel rule = dao.selectWildcardFromTOB2O(model);
			if (rule != null)
				rules.add(rule);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		// There is no need to remove obsolete rules here, because the SQL query
		// used to produce the result returns at most one database row.
		return rules;
	}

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
	public List<Tob3oModel> lookupOb3Rules(ServiceParam param, Tob3oModel model)
		throws BusinessException
	{
		
		Tob3oDAO dao = new Tob3oDAOImpl(param.getUserContext());
		List<Tob3oModel> rules = null;

		try
		{
			rules = dao.selectListByTableSubsetFromTOB3O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<Tob3oModel>();
		}
		else
		{
			removeObsoleteRules(rules);
			return rules;
		}
	}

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
	public List<Tob4oModel> lookupOb4Rules(ServiceParam param, Tob4oModel model)
		throws BusinessException
	{
		
		Tob4oDAO dao = new Tob4oDAOImpl(param.getUserContext());
		List<Tob4oModel> rules = null;

		try
		{
			rules = dao.selectWildcardListFromTOB4O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<Tob4oModel>();
		}
		else
		{
			removeObsoleteRules(rules);
			return rules;
		}
	}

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
	public List<Tob5oModel> lookupOb5Rules(ServiceParam param, Tob5oModel model)
		throws BusinessException
	{
		
		Tob5oDAO dao = new Tob5oDAOImpl(param.getUserContext());
		List<Tob5oModel> rules = null;

		try
		{
			rules = dao.selectWildcardListFromTOB5O(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<Tob5oModel>();
		}
		else
		{
			removeObsoleteRules(rules);
			return rules;
		}
	}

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
	public List<TobaoModel> lookupObaRules(ServiceParam param, TobaoModel model)
		throws BusinessException
	{
		
		TobaoDAO dao = new TobaoDAOImpl(param.getUserContext());
		List<TobaoModel> rules = new ArrayList<TobaoModel>();

		try
		{
			TobaoModel rule = dao.selectWildcardFromTOBAO(model);
			if (rule != null)
				rules.add(rule);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		// There is no need to remove obsolete rules here, because the SQL query
		// used to produce the result returns at most one database row.
		return rules;
	}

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
	public List<TobcoModel> lookupObcRules(ServiceParam param, TobcoModel model)
		throws BusinessException
	{
		
		TobcoDAO dao = new TobcoDAOImpl(param.getUserContext());
		List<TobcoModel> rules = new ArrayList<TobcoModel>();

		try
		{
			TobcoModel rule = dao.selectWildcardFromTOBCO(model);
			if (rule != null)
				rules.add(rule);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		// There is no need to remove obsolete rules here, because the SQL query
		// used to produce the result returns at most one database row.
		return rules;
	}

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
	public List<TobeoModel> lookupObeRules(ServiceParam param, TobeoModel model)
		throws BusinessException
	{
		
		TobeoDAO dao = new TobeoDAOImpl(param.getUserContext());
		List<TobeoModel> rules = null;

		try
		{
			rules = dao.selectWildcardListFromTOBEO(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobeoModel>();
		}
		else
		{
			removeObsoleteRules(rules);
			return rules;
		}
	}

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
	public List<TobvrModel> lookupObvRules(ServiceParam param, TobvrModel model)
		throws BusinessException
	{
		
		TobvrDAO dao = new TobvrDAOImpl(param.getUserContext());
		List<TobvrModel> rules = null;

		try
		{
			rules = dao.selectWildcardListFromTOBVR(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (rules == null)
		{
			return new ArrayList<TobvrModel>();
		}
		else
		{
			removeObsoleteRules(rules);
			return rules;
		}
	}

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
	public List<Acrs1Model> lookupCommissionRateOverrides(ServiceParam param, Acrs1Model model)
		throws BusinessException
	{
		
		Acrs1DAO dao = new Acrs1DAOImpl(param.getUserContext());
		List<Acrs1Model> overrides = null;

		try
		{
			overrides = dao.selectWildcardListFromACRS1(model);
		}
		catch (DataAccessException e)
		{
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		if (overrides == null)
			return new ArrayList<Acrs1Model>();
		else
			return overrides;
	}

	/**
	 * Iterate through all elements in <em>rules</em>, and identify those, that
	 * have been made obsolete by other elements with identical key data, except
	 * for more recent effective date. Remove all obsolete elements from
	 * <em>rules</em>.
	 */
	private void removeObsoleteRules(List<? extends BusinessRuleModelKeyView> rules)
	{
		// Identify and eliminate obsolete versions of all elements in rules.
		Map<String, BusinessRuleModelKeyView> latestRulesMap = new HashMap<String, BusinessRuleModelKeyView>();
		for (BusinessRuleModelKeyView rule : rules)
		{
			String partialKey = rule.getKeyStringWithNoEffectiveDate();
			BusinessRuleModelKeyView previousRule = latestRulesMap.get(partialKey);
			if (previousRule == null || previousRule.getEffectiveDate().before(rule.getEffectiveDate()))
				latestRulesMap.put(partialKey, rule);
		}

		// Build a collection of latest versions of all elements in rules.
		Set<Map.Entry<String, BusinessRuleModelKeyView>> latestRulesSet = latestRulesMap.entrySet();
		List<BusinessRuleModelKeyView> latestRulesCollection = new ArrayList<BusinessRuleModelKeyView>();
		for (Map.Entry<String, BusinessRuleModelKeyView> entry : latestRulesSet)
			latestRulesCollection.add(entry.getValue());

		// Remove all but the latest versions of all elements from the given
		// list of rules.
		rules.retainAll(latestRulesCollection);
	}
}
