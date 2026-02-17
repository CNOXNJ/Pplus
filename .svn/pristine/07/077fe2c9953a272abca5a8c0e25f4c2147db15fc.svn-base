package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Life Common
import com.csc.fsg.life.context.UserContext;

// Spring Framework
import org.springframework.dao.*;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

// Data Models
import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;

/**
	Data access class for table FINRA.
**/
public class FinraDAOImpl 
	extends BaseSqlMapSupport
	implements FinraDAO
{
	
	/**
	   Creates a new FinraDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public FinraDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query FINRA by using the primary keys in the given model.
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    finraSeriesCode
     *    finraTermDt
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public FinraModel selectByPrimaryKey(FinraModel model)
	{
		return (FinraModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromFINRA", model);
	}
	
	/**
	 *	Query FINRA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromFINRA(FinraModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromFINRA", model);
	}
}
