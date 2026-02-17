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
	Data access class for table POLHIST_COVERAGE_ADD.
**/
public class Polhist_coverage_addDAOImpl 
	extends BaseSqlMapSupport
	implements Polhist_coverage_addDAO
{
	
	/**
	   Creates a new Polhist_coverage_addDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Polhist_coverage_addDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query POLHIST_COVERAGE_ADD by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhist_coverage_addModel selectByPrimaryKey(Polhist_coverage_addModel model)
	{
		return (Polhist_coverage_addModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPOLHIST_COVERAGE_ADD", model);
	}
	
	/**
	 *	Query POLHIST_COVERAGE_ADD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIST_COVERAGE_ADD(Polhist_coverage_addModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPOLHIST_COVERAGE_ADD", model);
	}
}
