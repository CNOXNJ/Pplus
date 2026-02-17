package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;

/**
 * Data access class for table TOBEO.
 */
public class TobeoDAOImpl
	extends BaseSqlMapSupport
	implements TobeoDAO
{
	/**
	 * Creates a new TobeoDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public TobeoDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query TOBEO for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<TobeoModel> selectWildcardListFromTOBEO(TobeoModel model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String statCoCode = model.getStatCoCode();
		if (statCoCode != null)
			model.setStatCoCode(statCoCode.trim().toUpperCase());

		String variationCode1 = model.getVariationCode1();
		if (variationCode1 != null)
			model.setVariationCode1(variationCode1.trim().toUpperCase());

		String variationCode2 = model.getVariationCode2();
		if (variationCode2 != null)
			model.setVariationCode2(variationCode2.trim().toUpperCase());

		String covPlanCode = model.getCovPlanCode();
		if (covPlanCode != null)
			model.setCovPlanCode(covPlanCode.trim().toUpperCase());

		String commOption = model.getCommOption();
		if (commOption != null)
			model.setCommOption(commOption.trim().toUpperCase());

		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());

		@SuppressWarnings("unchecked")
		List<TobeoModel> results = getSqlMapClientTemplate().queryForList("selectWildcardListFromTOBEO", model);
		return results;
	}
}
