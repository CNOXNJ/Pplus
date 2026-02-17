package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Prhis1Model;

/**
	Data access class for table PRHIS1.
**/
public class Prhis1DAOImpl 
	extends BaseSqlMapSupport
	implements Prhis1DAO
{
	
	/**
	   Creates a new Prhis1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Prhis1DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query PRHIS1 by using the primary keys in the given model.
     *    companyCode
     *    productOrGroup
     *    planCode
     *    prodGroup
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Prhis1Model selectByPrimaryKey(Prhis1Model model)throws DataAccessException
	{
		return (Prhis1Model)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPRHIS1", model);
	}
	
	/**
	 *	Query PRHIS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Prhis1Model> selectListFromPRHIS1(Prhis1Model model)throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPRHIS1", model);
	}
	
	
	public  void insertPRHIS1(Prhis1Model model)throws DataAccessException	
	{
		 getSqlMapClientTemplate().insert("insertPRHIS1", model);
	}
	
	public void updatePRHIS1(Prhis1Model model)throws DataAccessException
	{
		 getSqlMapClientTemplate().update("updatePRHIS1", model);
	}
	
	public void deletePRHIS1(Prhis1Model model)throws DataAccessException
	{
		getSqlMapClientTemplate().delete("deletePRHIS1", model);
	}
}
