package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.dao.dataaccessor.DataAccessorException;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;

/**
 * Data access class for table ACRS1.
 */
public class Acrs1DAOImpl
	extends BaseSqlMapSupport
	implements Acrs1DAO
{
	/**
	 * Creates a new Acrs1DAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public Acrs1DAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query ACRS1 by using the primary keys in the given model. 
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public Acrs1Model selectByPrimaryKey(Acrs1Model model)throws DataAccessorException
	{
		prepareKeyFields(model);
		return (Acrs1Model) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromACRS1", model);
	}

	/**
	 * Query ACRS1 for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Acrs1Model> selectListFromACRS1(Acrs1Model model)throws DataAccessException
	{
		prepareKeyFields(model);
		return getSqlMapClientTemplate().queryForList("selectListFromACRS1", model);
	}

	/**
	 * Query ACRS1 for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Acrs1Model> selectWildcardListFromACRS1(Acrs1Model model)throws DataAccessException
	{
		prepareKeyFields(model);
		return getSqlMapClientTemplate().queryForList("selectWildcardListFromACRS1", model);
	}

	/**
	 * Prepare key fields for inquiry.
	 */
	private void prepareKeyFields(Acrs1Model model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (agentId != null)
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim().toUpperCase(), 10));

		String agentProfile = model.getAgentProfile();
		if (agentProfile != null)
			model.setAgentProfile(agentProfile.trim().toUpperCase());

		String coveragePlanCode = model.getCoveragePlanCode();
		if (coveragePlanCode != null)
			model.setCoveragePlanCode(coveragePlanCode.trim().toUpperCase());

		String productCode = model.getProductCode();
		if (productCode != null)
			model.setProductCode(productCode.trim().toUpperCase());
	}
}
