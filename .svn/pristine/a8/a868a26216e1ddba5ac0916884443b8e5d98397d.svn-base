package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;

/**
	Data access class for table PRODFA.
**/
public class ProdfaDAOImpl 
	extends BaseSqlMapSupport
	implements ProdfaDAO
{
	
	/**
	   Creates a new ProdfaDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ProdfaDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query PRODFA by using the primary keys in the given model.
     *    companyCode
     *    producerId
     *    agtAcctId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ProdfaModel selectByPrimaryKey(ProdfaModel model) throws DataAccessException
	{
		return (ProdfaModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPRODFA", model);
	}
	
	/**
	 *	Query PRODFA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<ProdfaModel> selectListFromPRODFA(ProdfaModel model)
	throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPRODFA", model);
	}
	
	public void updatePRODFA(ProdfaModel model)
	throws DataAccessException
	{
		 getSqlMapClientTemplate().update("updatePRODFA", model);
	}
	
	public  void insertPRODFA(ProdfaModel model)
	throws DataAccessException
	{
		 getSqlMapClientTemplate().insert("insertPRODFA", model);
	}
	
	public  void deletePRODFA(ProdfaModel model)
	throws DataAccessException
	{
		 getSqlMapClientTemplate().insert("deletePRODFA", model);
	}
}
