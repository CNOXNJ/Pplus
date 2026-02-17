package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.RevalModel;

/**
	Data access class for table REVAL.
**/
public class RevalDAOImpl 
	extends BaseSqlMapSupport
	implements RevalDAO
{
	
	/**
	   Creates a new RevalDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public RevalDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query REVAL by using the primary keys in the given model.
     *    mstrAgentId
     *    stateCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public RevalModel selectByPrimaryKey(RevalModel model)
	{
		return (RevalModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromREVAL", model);
	}
	
	/**
	 *	Query REVAL for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List <RevalModel> selectListFromREVAL(RevalModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromREVAL", model);
	}
	public RevalModel insertREVAL(RevalModel revalModel) throws DataAccessException
	{
		return (RevalModel)getSqlMapClientTemplate().insert("insertREVAL", revalModel);
	}
}
