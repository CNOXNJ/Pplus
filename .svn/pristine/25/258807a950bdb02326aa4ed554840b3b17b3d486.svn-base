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
	Data access class for table TOBDO.
**/
public class TobdoDAOImpl 
	extends BaseSqlMapSupport
	implements TobdoDAO
{
	
	/**
	   Creates a new TobdoDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public TobdoDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query TOBDO by using the primary keys in the given model.
     *    companyCode
     *    stateCode
     *    payNameCode
     *    effectiveDate
     *    userArea
     *    plmaInd
     *    apptReqmtsInd
     *    licWindowsDays
     *    valSeverity
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public TobdoModel selectByPrimaryKey(TobdoModel model)
	{
		return (TobdoModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromTOBDO", model);
	}
	
	/**
	 *	Query TOBDO for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromTOBDO(TobdoModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromTOBDO", model);
	}
}
