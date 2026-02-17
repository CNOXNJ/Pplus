package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;

/**
 * Data access class for table TOBVR.
 */
public class TobvrDAOImpl
	extends BaseSqlMapSupport
	implements TobvrDAO
{
	/**
	 * Creates a new TobvrDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public TobvrDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query TOBVR for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<TobvrModel> selectWildcardListFromTOBVR(TobvrModel model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String statutoryCompany = model.getStatutoryCompany();
		if (statutoryCompany != null)
			model.setStatutoryCompany(statutoryCompany.trim().toUpperCase());

		String variationCode1 = model.getVariationCode1();
		if (variationCode1 != null)
			model.setVariationCode1(variationCode1.trim().toUpperCase());

		String variationCode2 = model.getVariationCode2();
		if (variationCode2 != null)
			model.setVariationCode2(variationCode2.trim().toUpperCase());

		String lob = model.getLob();
		if (lob != null)
			model.setLob(lob.trim().toUpperCase());

		String planCode = model.getPlanCode();
		if (planCode != null)
			model.setPlanCode(planCode.trim().toUpperCase());

		String contractType = model.getContractType();
		if (contractType != null)
			model.setContractType(contractType.trim().toUpperCase());

		String role = model.getRole();
		if (role != null)
			model.setRole(role.trim().toUpperCase());

		String payType = model.getPayType();
		if (payType != null)
			model.setPayType(payType.trim().toUpperCase());

		String termReason = model.getTermReason();
		if (termReason != null)
			model.setTermReason(termReason.trim().toUpperCase());

		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());

		@SuppressWarnings("unchecked")
		List<TobvrModel> results = getSqlMapClientTemplate().queryForList("selectWildcardListFromTOBVR", model);
		return results;
	}
}
