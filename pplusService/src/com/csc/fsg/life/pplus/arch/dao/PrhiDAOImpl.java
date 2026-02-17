package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;

/**
	Data access class for table PRHI.
**/
public class PrhiDAOImpl 
	extends BaseSqlMapSupport
	implements PrhiDAO
{
	
	/**
	   Creates a new PrhiDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public PrhiDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query PRHI by using the primary keys in the given model.
     *    companyCode
     *    productOrGroup
     *    planCode
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PrhiModel selectByPrimaryKey(PrhiModel model)throws DataAccessException
	{
		return (PrhiModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPRHI", model);
	}
	
	/**
	 *	Query PRHI for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PrhiModel> selectListFromPRHI(PrhiModel model)throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPRHI", model);
	}
	
	public void updatePRHI(PrhiModel model)throws DataAccessException
	{
		 getSqlMapClientTemplate().update("updatePRHI", model);
	}
	
	public void insertPRHI(PrhiModel model)	throws DataAccessException
	{
		 getSqlMapClientTemplate().insert("insertPRHI", model);
	}
	
	public void deletePRHI(PrhiModel model)throws DataAccessException
	{
		getSqlMapClientTemplate().delete("deletePRHI", model);
	}
}
