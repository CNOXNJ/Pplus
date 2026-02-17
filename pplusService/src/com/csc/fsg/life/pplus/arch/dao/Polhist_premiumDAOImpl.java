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
	Data access class for table POLHIST_PREMIUM.
**/
public class Polhist_premiumDAOImpl 
	extends BaseSqlMapSupport
	implements Polhist_premiumDAO
{
	
	/**
	   Creates a new Polhist_premiumDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Polhist_premiumDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query POLHIST_PREMIUM by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhist_premiumModel selectByPrimaryKey(Polhist_premiumModel model)
	{
		return (Polhist_premiumModel) getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPOLHIST_PREMIUM", model);
	}
	
	/**
	 *	Query POLHIST_PREMIUM for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIST_PREMIUM(Polhist_premiumModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPOLHIST_PREMIUM", model);
	}
}
