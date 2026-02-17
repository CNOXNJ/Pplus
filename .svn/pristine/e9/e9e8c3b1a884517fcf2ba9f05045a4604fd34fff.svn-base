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
	Data access class for table APPTCTY.
**/
public class ApptctyDAOImpl 
	extends BaseSqlMapSupport
	implements ApptctyDAO
{
	
	/**
	   Creates a new ApptctyDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ApptctyDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query APPTCTY by using the primary keys in the given model.
     *    mstrCompanyCode
     *    mstrAgentId
     *    stateCode
     *    statCompanyCode
     *    apptType
     *    countyCode
     *    countyTermDt
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ApptctyModel selectByPrimaryKey(ApptctyModel model)
	{
		return (ApptctyModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAPPTCTY", model);
	}
	
	/**
	 *	Query APPTCTY for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAPPTCTY(ApptctyModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromAPPTCTY", model);
	}
}
