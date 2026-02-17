package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;

/**
 * Data access class for table TOB5O.
 */
public class Tob5oDAOImpl
	extends BaseSqlMapSupport
	implements Tob5oDAO
{
	/**
	 * Creates a new Tob5oDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public Tob5oDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query TOB5O for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Tob5oModel> selectWildcardListFromTOB5O(Tob5oModel model)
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

		String chgbkEvent = model.getChgbkEvent();
		if (chgbkEvent != null)
			model.setChgbkEvent(chgbkEvent.trim().toUpperCase());

		String trxCode = model.getTrxCode();
		if (trxCode != null)
			model.setTrxCode(trxCode.trim().toUpperCase());

		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());

		@SuppressWarnings("unchecked")
		List<Tob5oModel> results = getSqlMapClientTemplate().queryForList("selectWildcardListFromTOB5O", model);
		return results;
	}
}
