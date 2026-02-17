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
	Data access class for table APPTLOA.
**/
public class ApptloaDAOImpl 
	extends BaseSqlMapSupport
	implements ApptloaDAO
{
	
	/**
	   Creates a new ApptloaDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ApptloaDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query APPTLOA by using the primary keys in the given model.
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    statCompanyCode
     *    apptType
     *    loaCode
     *    apptLoaTermDt
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ApptloaModel selectByPrimaryKey(ApptloaModel model)
	{
		return (ApptloaModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAPPTLOA", model);
	}
	
	/**
	 *	Query APPTLOA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPPTLOA(ApptloaModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromAPPTLOA", model);
	}
}
