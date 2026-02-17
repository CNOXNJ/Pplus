package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;

/**
 * Data access class for table TOB4O.
 */
public class Tob4oDAOImpl
	extends BaseSqlMapSupport
	implements Tob4oDAO
{
	/**
	 * Creates a new Tob4oDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public Tob4oDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query TOB4O for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Tob4oModel> selectWildcardListFromTOB4O(Tob4oModel model)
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

		String advPlanCode = model.getAdvPlanCode();
		if (advPlanCode != null)
			model.setAdvPlanCode(advPlanCode.trim().toUpperCase());

		String covPlanCode = model.getCovPlanCode();
		if (covPlanCode != null)
			model.setCovPlanCode(covPlanCode.trim().toUpperCase());

		String trxType = model.getTrxType();
		if (trxType != null)
			model.setTrxType(trxType.trim().toUpperCase());

		String agentRoleCode = model.getAgentRoleCode();
		if (agentRoleCode != null)
			model.setAgentRoleCode(agentRoleCode.trim().toUpperCase());

		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());

		@SuppressWarnings("unchecked")
		List<Tob4oModel> results = getSqlMapClientTemplate().queryForList("selectWildcardListFromTOB4O", model);
		return results;
	}
}
