package com.csc.fsg.life.pplus.arch.dao;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;

/**
 * Data access class for table TOBAO.
 */
public class TobaoDAOImpl
	extends BaseSqlMapSupport
	implements TobaoDAO
{
	/**
	 * Creates a new TobaoDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public TobaoDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query TOBAO for one record. The query will be dynamically created based
	 * upon the populated attributes in the given model, with consideration of
	 * all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the row that matched the query.
	 */
	public TobaoModel selectWildcardFromTOBAO(TobaoModel model)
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

		String basePlanCode = model.getBasePlanCode();
		if (basePlanCode != null)
			model.setBasePlanCode(basePlanCode.trim().toUpperCase());

		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());

		TobaoModel result = (TobaoModel) getSqlMapClientTemplate().queryForObject("selectWildcardFromTOBAO", model);
		return result;
	}
}
