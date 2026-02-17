package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;

/**
 * Data access class for table AHFS1.
 */
public class AgthistAhfs1DAOImpl
	extends BaseSqlMapSupport
	implements AgthistAhfs1DAO
{
	/**
	 * Creates a new AgthistAhfs1DAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public AgthistAhfs1DAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(AgthistAhfs1Model model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String policyNumber = model.getPolicyNumber();
		if (StringUtils.hasText(policyNumber))
			model.setPolicyNumber(DAOUtils.getJustifiedString(policyNumber.trim(), 15).toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());

		String distribAgentId = model.getDistribAgentId();
		if (StringUtils.hasText(distribAgentId))
			model.setDistribAgentId(DAOUtils.getJustifiedString(distribAgentId.trim(), 10).toUpperCase());

		String distribAcctId = model.getDistribAcctId();
		if (StringUtils.hasText(distribAcctId))
			model.setDistribAcctId(distribAcctId.trim().toUpperCase());

		String profile = model.getProfile();
		if (StringUtils.hasText(profile))
			model.setProfile(profile.trim().toUpperCase());

		String payEvent = model.getPayEvent();
		if (StringUtils.hasText(payEvent))
			model.setPayEvent(payEvent.trim().toUpperCase());

		String isDistributionDriven = model.getIsDistributionDriven();
		if (StringUtils.hasText(isDistributionDriven))
			model.setIsDistributionDriven(isDistributionDriven.trim().toUpperCase());

		String payorAgentId = model.getPayorAgentId();
		if (StringUtils.hasText(payorAgentId))
			model.setPayorAgentId(DAOUtils.getJustifiedString(payorAgentId.trim(), 10).toUpperCase());
	}

	/**
	 * Query AHFS1 and AGTHIST for 1 or many records. The query will be
	 * dynamically created based upon the populated attributes in the given
	 * model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<AgthistAhfs1Model> selectListFromOneHistory(AgthistAhfs1Model model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromOneHistory", model);
	}

	/**
	 * Query AGTHIST for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<AgthistAhfs1Model> selectProducerHistoryRecords(AgthistAhfs1Model model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectProducerHistoryRecords", model);
	}

	/**
	 * Query AHFS1 for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<AgthistAhfs1Model> selectDistributionHistoryRecords(AgthistAhfs1Model model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectDistributionHistoryRecords", model);
	}
}
