package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;

/**
	Data access class for table TOBRO.
**/
public class TobroDAOImpl 
	extends BaseSqlMapSupport
	implements TobroDAO
{
	
	/**
	   Creates a new TobroDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobroDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBRO by using the primary keys in the given model.
     *    companyCode
     *    errorCode
     *    userArea
     *    severityCode
     *    statusIndicator
     *    errorMessage
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobroModel selectByPrimaryKey(TobroModel model)
	{
		return (TobroModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromTOBRO", model);
	}
	
	/**
	 *	Query TOBRO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBRO(TobroModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromTOBRO", model);
	}
}
