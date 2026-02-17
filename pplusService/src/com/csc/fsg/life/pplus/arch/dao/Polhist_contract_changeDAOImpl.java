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
	Data access class for table POLHIST_CONTRACT_CHANGE.
**/
public class Polhist_contract_changeDAOImpl 
	extends BaseSqlMapSupport
	implements Polhist_contract_changeDAO
{
	
	/**
	   Creates a new Polhist_contract_changeDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Polhist_contract_changeDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query POLHIST_CONTRACT_CHANGE by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhist_contract_changeModel selectByPrimaryKey(Polhist_contract_changeModel model)
	{
		return (Polhist_contract_changeModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPOLHIST_CONTRACT_CHANGE", model);
	}
	
	/**
	 *	Query POLHIST_CONTRACT_CHANGE for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIST_CONTRACT_CHANGE(Polhist_contract_changeModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPOLHIST_CONTRACT_CHANGE", model);
	}
}
