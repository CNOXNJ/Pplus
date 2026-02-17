package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.ApptsModel;

/**
	Data access class for table APPTS.
**/
public class ApptsDAOImpl 
	extends BaseSqlMapSupport
	implements ApptsDAO
{
	
	/**
	   Creates a new ApptsDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public ApptsDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *        The object to fixup values in.
	 */
	private void fixupSelectColumns(ApptsModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	/**
	 *	Query APPTS by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    stateCode
     *    statCompanyCode
     *    apptType
     *    entryNumber
     *    lobCode
     *    lobEffectiveDate
     *    lobTermDate
     *    lobApptStatus
     *    lobPriorStatus
     *    lobTermReason
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public ApptsModel selectByPrimaryKey(ApptsModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (ApptsModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAPPTS", model);
	}
	
	/**
	 *	Query APPTS for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<ApptsModel> selectListFromAPPTS(ApptsModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromAPPTS", model);
	}
}
