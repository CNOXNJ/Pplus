package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;

/**
	Data access class for table ACR.
**/
public class AcrDAOImpl 
	extends BaseSqlMapSupport
	implements AcrDAO
{
	
	/**
	   Creates a new AcrDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public AcrDAOImpl(UserContext context)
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
	private void fixupSelectColumns(AcrModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String distTableId = model.getDistTableId();
		if (StringUtils.hasText(distTableId))
			model.setDistTableId(DAOUtils.getJustifiedString(distTableId.trim(), 3).toUpperCase());
	}

	/**
	 *	Query ACR by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    agentProfile
     *    terminationDte
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public AcrModel selectByPrimaryKey(AcrModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (AcrModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromACR", model);
	}
	
	/**
	 *	Query ACR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<AcrModel> selectListFromACR(AcrModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromACR", model);
	}
	
	/**
	 *	Query ACR by using the Company Code and Legay id in the given model.
	 * 
	 *  @param model The object containing Company Code and Legay id values to query on.
	 *  @return the row object that matched the query.
	 */
	public AcrModel selectByCompanyCodeLegacyId(AcrModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (AcrModel)getSqlMapClientTemplate().queryForObject("selectByCompanyCodeLegacyId", model);
	}


	public List<AcrModel> selectAgentProfileFromACR(AcrModel model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectAgentProfileFromACR", model);
	}
	
}
