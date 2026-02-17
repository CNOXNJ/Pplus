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
	Data access class for table TOB8O.
**/
public class Tob8oDAOImpl 
	extends BaseSqlMapSupport
	implements Tob8oDAO
{
	
	/**
	   Creates a new Tob8oDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Tob8oDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOB8O by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    variationCode1
     *    variationCode2
     *    planCode
     *    effectiveDate
     *    userArea
     *    licenseLloa1Code
     *    licenseLloa2Code
     *    licenseLloa3Code
     *    licenseLloa4Code
     *    licenseLloa5Code
     *    businessCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Tob8oModel selectByPrimaryKey(Tob8oModel model)
	{
		return (Tob8oModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromTOB8O", model);
	}
	
	/**
	 *	Query TOB8O for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOB8O(Tob8oModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromTOB8O", model);
	}
}
