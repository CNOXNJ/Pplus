package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;
// Life Common
import com.csc.fsg.life.context.UserContext;

// Spring Framework
import org.springframework.dao.DataAccessException;
// Data Models
import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.pplus.arch.bo.PcrModel;

/**
	Data access class for table PCR.
**/
public class PcrDAOImpl 
	extends BaseSqlMapSupport
	implements PcrDAO
{
	
	/**
	   Creates a new PcrDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public PcrDAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query PCR by using the primary keys in the given model.
     *    companyCode
     *    policyNumber
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public PcrModel selectByPrimaryKey(PcrModel model) throws DataAccessException
	{
		return (PcrModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromPCR", model);
	}
	
	/**
	 *	Query PCR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PcrModel> selectListFromPCR(PcrModel model) throws DataAccessException
	{
		return getSqlMapClientTemplate().queryForList("selectListFromPCR", model);
	}
}
