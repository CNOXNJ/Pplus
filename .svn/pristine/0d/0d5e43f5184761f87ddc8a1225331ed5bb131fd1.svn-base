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
	Data access class for table POLHIES1.
**/
public class Polhies1DAOImpl 
	extends BaseSqlMapSupport
	implements Polhies1DAO
{
	
	/**
	   Creates a new Polhies1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Polhies1DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query POLHIES1 by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    producerGrpCode
     *    lvl1AgentRoleCd
     *    level1AgentId
     *    level1AgentPro
     *    terminationDte
     *    hierarchyLevel
     *    agentId
     *    agentProfile
     *    recordType
     *    cvgOrSeqNumber
     *    validationInd
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Polhies1Model selectByPrimaryKey(Polhies1Model model)
	{
		return (Polhies1Model)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPOLHIES1", model);
	}
	
	/**
	 *	Query POLHIES1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromPOLHIES1(Polhies1Model model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPOLHIES1", model);
	}
}
