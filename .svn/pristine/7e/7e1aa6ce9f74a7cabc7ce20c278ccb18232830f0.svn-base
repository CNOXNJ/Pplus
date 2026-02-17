package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.DistModel;

/**
	Data access class for table DIST.
**/
public class DistDAOImpl 
	extends BaseSqlMapSupport
	implements DistDAO
{
	
	/**
	   Creates a new DistDAOImpl for the specified user context.
	   @param context The user context.
	 **/
    public DistDAOImpl(UserContext context)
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
	private void fixupSelectColumns(DistModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	/**
	 *	Query DIST by using the primary keys in the given model.
     *    companyCode
     *    agentId
     *    distTableId
     *    serialKeyNo
	 *  @param model The object containing primary key values to query on.
	 *  @return the row object that matched the query.
	 */
	public DistModel selectByPrimaryKey(DistModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (DistModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromDIST", model);
	}
	
	/**
	 *	Query DIST for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 *  @param model The object containing values to query on.
	 *  @return the list of rows that matched the query.
	 */
	public List<DistModel> selectListFromDIST(DistModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromDIST", model);
	}


	public int deleteDIST(DistModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().delete("deleteDIST", model);
	}


	public DistModel insertDIST(DistModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		return (DistModel) getSqlMapClientTemplate().insert("insertDIST", model);
	}


	public int updateTermDIST(DistModel model)throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().update("updateTermDIST", model);
	}


	public List<DistModel> selectTemplatesFromDIST(DistModel model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectTemplatesFromDIST", model);
	}


	public int updateDIST(DistModel model) throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().update("updateDIST", model);
	}

	public List<DistModel> selectDistIDFromDIST(DistModel model)throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectDistIDFromDIST", model);
	}

	public DistModel selectTemplateFromDIST(DistModel distModel)throws DataAccessException {
		fixupSelectColumns(distModel);
		return (DistModel) getSqlMapClientTemplate().queryForObject("selectTemplateFromDIST", distModel);
	}
}
