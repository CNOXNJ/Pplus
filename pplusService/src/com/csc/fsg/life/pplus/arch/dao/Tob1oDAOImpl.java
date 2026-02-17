package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob1oModel;

/**
 * Data access class for table TOB1O.
 */
public class Tob1oDAOImpl
	extends BaseSqlMapSupport
	implements Tob1oDAO
{
	/**
	 * Creates a new Tob1oDAOImpl for the specified user context.
	 * 
	 * @param context
	 *        The user context.
	 */
	public Tob1oDAOImpl(UserContext context)
	{
		super(context);
	}

	/**
	 * Query TOB1O by using the primary keys in the given model. companyCode
	 * userArea companyName companyNameAbbrv
	 * 
	 * @param model
	 *        The object containing primary key values to query on.
	 * @return the row object that matched the query.
	 */
	public Tob1oModel selectByPrimaryKey(Tob1oModel model)
	{
		return (Tob1oModel) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromTOB1O", model);
	}

	/**
	 * Query TOB1O for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model.
	 * 
	 * @param model
	 *        The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	@SuppressWarnings("unchecked")
	public List<Tob1oModel> selectListFromTOB1O(Tob1oModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromTOB1O", model);
	}

	/**
	 * Insert a record into TOB1O utilizing the data in the given model.
	 * 
	 * @param model
	 *        The object containing values to insert.
	 */
	public void insertTOB1OFromBytes(Tob1oModel model)
	{
		getSqlMapClientTemplate().insert("insertTOB1OFromBytes", model);
	}

	/**
	 * Delete from TOB1O rows indicated by contents of <em>model</em>.
	 * 
	 * @param model
	 *        The object containing values indicating what to delete.
	 */
	public void deleteFromTOB1O(Tob1oModel model)
	{
		getSqlMapClientTemplate().delete("deleteFromTOB1O", model);
	}
}
