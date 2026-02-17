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
	Data access class for table TOBFO.
**/
public class TobfoDAOImpl 
	extends BaseSqlMapSupport
	implements TobfoDAO
{
	
	/**
	   Creates a new TobfoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobfoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBFO by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    tableSubset
     *    effectiveDate
     *    licenseLoa
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobfoModel selectByPrimaryKey(TobfoModel model)
	{
		return (TobfoModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromTOBFO", model);
	}
	
	/**
	 *	Query TOBFO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<TobfoModel> selectListFromTOBFO(TobfoModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromTOBFO", model);
	}
	
	public List<TobfoModel> selectDefaultLicLoaValueFromTOBFO(TobfoModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectDefaultLicLoaValueFromTOBFO", model);
	}
}
