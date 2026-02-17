package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;

/**
	Data access class for table COMPFA.
**/
public class CompfaDAOImpl 
	extends BaseSqlMapSupport
	implements CompfaDAO
{
	
	/**
	   Creates a new CompfaDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public CompfaDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query COMPFA by using the primary keys in the given model.
     *    companyCode
     *    agtAcctId
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public CompfaModel selectByPrimaryKey(CompfaModel model)throws DataAccessException
	{
		return (CompfaModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromCOMPFA", model);
	}
	
	/**
	 *	Query COMPFA for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<CompfaModel> selectListFromCOMPFA(CompfaModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromCOMPFA", model);
	}


	/**
	 *	Insert into COMPFA 1 record.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 * @return 
	 */
	public CompfaModel insertCOMPFA(CompfaModel model) throws DataAccessException
	{
		return (CompfaModel)getSqlMapClientTemplate().insert("insertCOMPFA", model);
	}


	/**
	 *	Update into COMPFA 1 record.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 * @return 
	 */
	public int updateCOMPFA(CompfaModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().update("updateCOMPFA", model);
	}
}
