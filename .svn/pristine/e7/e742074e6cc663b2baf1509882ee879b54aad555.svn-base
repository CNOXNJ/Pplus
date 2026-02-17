package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;

/**
	Data access class for table NPAD.
**/
public class NpadDAOImpl 
	extends BaseSqlMapSupport
	implements NpadDAO
{
	
	/**
	   Creates a new NpadDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public NpadDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query NPAD by using the primary keys in the given model.
     *    companyCd
     *    agencyNum
     *    agentId
     *    noteType
     *    pageNum
     *    originalOperid
     *    originalDtR
     *    changedOperid
     *    changedDtR
     *    notepadData
     *    notepadLastPage
     *    timeStamp
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public NpadModel selectByPrimaryKey(NpadModel model) throws DataAccessException
	{
		return (NpadModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromNPAD", model);
	}
	
	/**
	 *	Query NPAD for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<NpadModel> selectListFromNPAD(NpadModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromNPAD", model);
	}
}
