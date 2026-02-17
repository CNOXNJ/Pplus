package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;

/**
 * Data access class for table TOB3O.
 */
public class Tob3oDAOImpl
	extends BaseSqlMapSupport
	implements Tob3oDAO
{
	/**
	 * Creates a new Tob3oDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public Tob3oDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query TOB3O for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Tob3oModel> selectListByTableSubsetFromTOB3O(Tob3oModel model)
	{
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		@SuppressWarnings("unchecked")
		List<Tob3oModel> results = getSqlMapClientTemplate().queryForList("selectListByTableSubsetFromTOB3O", model);
		return results;
	}
}
