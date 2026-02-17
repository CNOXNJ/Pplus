package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob3oStatCompanyModel;

/**
 * Data access class for table TOB3O for Stat Company for High Values.
 * SHK 3/5/2012 127952
 */
public class Tob3oStatCompanyDAOImpl
	extends BaseSqlMapSupport
	implements Tob3oStatCompanyDAO
{
	/**
	 * Creates a new Tob3oStatCompanyDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public Tob3oStatCompanyDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Tob3oStatCompanyModel> selectHighValueStatCompanyFromTOB3O(Tob3oStatCompanyModel model)
	{
		@SuppressWarnings("unchecked")
		List<Tob3oStatCompanyModel> results = getSqlMapClientTemplate().queryForList("selectHighValueStatCompanyFromTOB3O", model);
		return results;
	}
}
