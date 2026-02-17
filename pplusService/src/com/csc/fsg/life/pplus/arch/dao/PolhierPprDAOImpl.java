package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.PolhierPprModel;

/**
	Data access class for table POLHIER & PPR.
**/
public class PolhierPprDAOImpl 
	extends BaseSqlMapSupport
	implements PolhierPprDAO
{
	
	/**
	   Creates a new PolhierDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public PolhierPprDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 *	Query POLHIER & PPR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<PolhierPprModel> selectListFromPOLHIERPPR(PolhierPprModel model) throws DataAccessException
	{
		// SHK
		return getSqlMapClientTemplate().queryForList("selectListFromPOLHIERPPR", model);
		// SHK
	}
	// SHK
	public List<PolhierPprModel> selectQTListFromPOLHIERPPR(PolhierPprModel model) throws DataAccessException {
		return getSqlMapClientTemplate().queryForList("selectQTListFromPOLHIERPPR", model);
	}
	// SHK
}
