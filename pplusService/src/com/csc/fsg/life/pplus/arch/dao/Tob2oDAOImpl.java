package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;

/**
 * Data access class for table TOB2O.
 */
public class Tob2oDAOImpl
	extends BaseSqlMapSupport
	implements Tob2oDAO
{
	/**
	 * Creates a new Tob2oDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public Tob2oDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query TOB2O for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Tob2oModel> selectWildcardListFromTOB2O(Tob2oModel model)
	{
		fixupSelectColumns(model);

		@SuppressWarnings("unchecked")
		List<Tob2oModel> results = getSqlMapClientTemplate().queryForList("selectWildcardListFromTOB2O", model);
		return results;
	}

	/**
	 * Query TO2AO for one record. The query will be dynamically created based
	 * upon the populated attributes in the given model, with consideration of
	 * all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the row that matched the query.
	 */
	public Tob2oModel selectWildcardFromTOB2O(Tob2oModel model)
	{
		fixupSelectColumns(model);

		Tob2oModel result = (Tob2oModel) getSqlMapClientTemplate().queryForObject("selectWildcardFromTOB2O", model);
		return result;
	}

	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(Tob2oModel model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String variationCode1 = model.getVariationCode1();
		if (variationCode1 != null)
			model.setVariationCode1(variationCode1.trim().toUpperCase());

		String variationCode2 = model.getVariationCode2();
		if (variationCode2 != null)
			model.setVariationCode2(variationCode2.trim().toUpperCase());

		String baseCovPlanCd = model.getBaseCovPlanCd();
		if (baseCovPlanCd != null)
			model.setBaseCovPlanCd(baseCovPlanCd.trim().toUpperCase());

		String contractType = model.getContractType();
		if (contractType != null)
			model.setContractType(contractType.trim().toUpperCase());

		String commOption = model.getCommOption();
		if (commOption != null)
			model.setCommOption(commOption.trim().toUpperCase());

		String agentRoleCode = model.getAgentRoleCode();
		if (agentRoleCode != null)
			model.setAgentRoleCode(agentRoleCode.trim().toUpperCase());

		String issueState = model.getIssueState();
		if (issueState != null)
			model.setIssueState(issueState.trim().toUpperCase());

		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());
	}
}
