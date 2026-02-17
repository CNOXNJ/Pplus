package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.HindexModel;

/**
	Data access class for table HINDEX.
**/
public class HindexDAOImpl 
	extends BaseSqlMapSupport
	implements HindexDAO
{
	
	/**
	   Creates a new HindexDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public HindexDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query HINDEX by using the primary keys in the given model.
     *    recordType
     *    companyCode
     *    agentId
     *    agentProfile
     *    compEffectiveDte
     *    superiorAgentId
     *    superiorAgtPro
     *    lastChgOperator
     *    lastChangeDte
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public HindexModel selectByPrimaryKey(HindexModel model) throws DataAccessException
	{
		return (HindexModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromHINDEX", model);
	}
	
	/**
	 *	Query HINDEX for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<HindexModel> selectListFromHINDEX(HindexModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromHINDEX", model);
	}
	
	public List<HindexModel> getSuperiorAgentInfo(HindexModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("getSuperiorAgentInfo", model);
	}
}
