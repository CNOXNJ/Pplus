package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Cgrps1Model;

/**
	Data access class for table CGRPS1.
**/
public class Cgrps1DAOImpl 
	extends BaseSqlMapSupport
	implements Cgrps1DAO
{
	
	/**
	   Creates a new Cgrps1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Cgrps1DAOImpl(UserContext context)
    {
        super(context);
    }
    

	/**
	 *	Query CGRPS1 by using the primary keys in the given model.
     *    companyCode
     *    compElement
     *    groupPriority
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public Cgrps1Model selectByPrimaryKey(Cgrps1Model model)
	{
		return (Cgrps1Model)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromCGRPS1", model);
	}
	
	/**
	 *	Query CGRPS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<Cgrps1Model> selectListFromCGRPS1(Cgrps1Model model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromCGRPS1", model);
	}

	public int updateCGRPS1(Cgrps1Model cgrps1Model) 
	{
		return getSqlMapClientTemplate().update("updateCGRPS1", cgrps1Model);
	}

	public Cgrps1Model insertCGRPS1(Cgrps1Model cgrps1Model) 
	{
		return (Cgrps1Model)getSqlMapClientTemplate().insert("insertCGRPS1", cgrps1Model);
	}
	
	public int deleteCGRPS1(Cgrps1Model model) 
	{
		return getSqlMapClientTemplate().delete("deleteCGRPS1", model);
	}
}
