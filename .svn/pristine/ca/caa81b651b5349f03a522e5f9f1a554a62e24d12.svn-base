package com.csc.fsg.life.pplus.arch.dao;

import java.util.*;
import java.sql.*;

// Life Common
import com.csc.fsg.life.context.UserContext;

// Spring Framework
import org.springframework.dao.*;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
import org.springframework.util.StringUtils;

// Data Models
import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.pplus.arch.bo.*;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;

/**
	Data access class for table POLHIST.
**/
public class PolhistDAOImpl 
	extends BaseSqlMapSupport
	implements PolhistDAO
{
	
	/**
	   Creates a new PolhistDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public PolhistDAOImpl(UserContext context)
    {
        super(context);
    }
    
    
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(PolhistModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String mstrAgentId = model.getPolicyNumber();
		if (StringUtils.hasText(mstrAgentId))
			model.setPolicyNumber(DAOUtils.getJustifiedString(mstrAgentId.trim(), 15).toUpperCase());
	}

	/**
	 *	Query POLHIST by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
     *    fileCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PolhistModel selectByPrimaryKey(PolhistModel model)
	{
		fixupSelectColumns(model);
		return (PolhistModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPOLHIST", model);
	}
	
	/**
	 *	Query POLHIST for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PolhistModel> selectListFromPOLHIST(PolhistModel model)
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromPOLHIST", model);
	}
}
