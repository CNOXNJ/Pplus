package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1agthistModel;

/**
	Data access class for table AHFS1.
**/
public class Ahfs1agthistDAOImpl 
	extends BaseSqlMapSupport
	implements Ahfs1agthistDAO
{
	
	/**
	   Creates a new Ahfs1DAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public Ahfs1agthistDAOImpl(UserContext context)
    {
        super(context);
    }
    
	
	/**
	 *	Query AHFS1 for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List selectListFromAhfs1agthist(Ahfs1agthistModel model)
	{
		return getSqlMapClientTemplate().queryForList("selectListFromAhfs1agthist", model);
	}
}
