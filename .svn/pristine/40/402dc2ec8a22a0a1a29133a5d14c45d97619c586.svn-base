package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;

/**
 * Data access class for table AGTHIST.
 */
public class AgthistDAOImpl
	extends BaseSqlMapSupport
	implements AgthistDAO
{
	/**
	 * Create a new AgthistDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public AgthistDAOImpl(UserContext context)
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
	private void fixupSelectColumns(AgthistModel model)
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
	}

	/**
	 * Query AGTHIST by using primary key fields in the given model.
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public AgthistModel selectByPrimaryKey(AgthistModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (AgthistModel) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAGTHIST", model);
	}

	/**
	 * Query AGTHIST for 1 or many records. The query will be dynamically
	 * created based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<AgthistModel> selectListFromAGTHIST(AgthistModel model)throws DataAccessException
	{
		fixupSelectColumns(model);

		@SuppressWarnings("unchecked")
		List<AgthistModel> result = getSqlMapClientTemplate().queryForList("selectListFromAGTHIST", model);
		return result;
	}
}
