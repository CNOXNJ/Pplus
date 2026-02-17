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
	Data access class for table POLHIST_ASSET_BASED_COMM.
**/
public class Polhist_asset_based_commDAOImpl 
	extends BaseSqlMapSupport
	implements Polhist_asset_based_commDAO
{
	
	/**
	   Creates a new Polhist_asset_based_commDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Polhist_asset_based_commDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query POLHIST_ASSET_BASED_COMM by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhist_asset_based_commModel selectByPrimaryKey(Polhist_asset_based_commModel model)
	{
		return (Polhist_asset_based_commModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPOLHIST_ASSET_BASED_COMM", model);
	}
	
	/**
	 *	Query POLHIST_ASSET_BASED_COMM for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIST_ASSET_BASED_COMM(Polhist_asset_based_commModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPOLHIST_ASSET_BASED_COMM", model);
	}
}
