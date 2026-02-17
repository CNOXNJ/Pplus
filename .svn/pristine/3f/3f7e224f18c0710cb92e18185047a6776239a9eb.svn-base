package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.MprModel;

/**
	Data access class for table MPR.
**/
public class MprDAOImpl 
	extends BaseSqlMapSupport
	implements MprDAO
{
	
	/**
	   Creates a new MprDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public MprDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query MPR by using the primary keys in the given model.
     *    mstrAgentId
     *    mstrCompanyCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public MprModel selectByPrimaryKey(MprModel model) throws DataAccessException
	{
		return (MprModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromMPR", model);
	}
	
	/**
	 *	Query MPR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<MprModel> selectListFromMPR(MprModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromMPR", model);
	}
}
