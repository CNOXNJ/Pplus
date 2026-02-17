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
	Data access class for table TOB9O.
**/
public class Tob9oDAOImpl 
	extends BaseSqlMapSupport
	implements Tob9oDAO
{
	
	/**
	   Creates a new Tob9oDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Tob9oDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOB9O by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    covPlanCode
     *    effectiveDate
     *    userArea
     *    finraCode1
     *    finraCode2
     *    finraCode3
     *    finraCode4
     *    finraCode5
     *    finraCode6
     *    finraCode7
     *    finraCode8
     *    finraCode9
     *    finraCode10
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Tob9oModel selectByPrimaryKey(Tob9oModel model)
	{
		return (Tob9oModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromTOB9O", model);
	}
	
	/**
	 *	Query TOB9O for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOB9O(Tob9oModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromTOB9O", model);
	}
}
