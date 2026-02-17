package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;

/**
	Data access class for table AHFS1.
**/
public class Ahfs1DAOImpl 
	extends BaseSqlMapSupport
	implements Ahfs1DAO
{
	
	/**
	   Creates a new Ahfs1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Ahfs1DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query AHFS1 by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    policyFileCode
     *    agentId
     *    agentFileCode
     *    distribAgentId
     *    distribFileCode
     *    distribAcctId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Ahfs1Model selectByPrimaryKey(Ahfs1Model model)
	{
		return (Ahfs1Model)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAHFS1", model);
	}
	
	/**
	 *	Query AHFS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAHFS1(Ahfs1Model model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromAHFS1", model);
	}
}
