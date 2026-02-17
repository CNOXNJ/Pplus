package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;

public class AprDAOImpl 
	extends BaseSqlMapSupport
	implements AprDAO
{

    public AprDAOImpl(UserContext context)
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
	private void fixupSelectColumns(AprModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
		
		String mstrAgentId = model.getMstrAgentId();
		if (StringUtils.hasText(mstrAgentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(mstrAgentId.trim(), 10).toUpperCase());
// SHK
		String mstrCompanyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(mstrCompanyCode))
			model.setMstrCompanyCode(mstrCompanyCode.trim().toUpperCase());
// SHK
	}

	/**
	 *	Query APR by using the primary keys in the given model.
     *    companyCode
     *    agentId
	 */
	public AprModel selectByCompanyCodeAgentId(AprModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (AprModel)getSqlMapClientTemplate().queryForObject("selectByCompanyCodeAgentId", model);
	}

	/**
	 *	Query APR by using the primary keys in the given model.
     *    companyCode
     *    agentId
	 */
	public AprModel selectByPrimaryKey(AprModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (AprModel)getSqlMapClientTemplate().queryForObject("selectByPrimaryKeyFromAPR", model);
	}
	
	
	/**
	 *	Query APR for 1 or many records.  The query will be
	 *	dynamically created based upon the populated attributes in the
	 *	given model.
	 */
	public List<AprModel> selectListFromAPR(AprModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromAPR", model);
	}


	public List<AprModel> selectAgentFromAPR(AprModel model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return (List<AprModel>)getSqlMapClientTemplate().queryForList("selectAgentFromAPR", model);
	}
	
	public AprModel selectAgentNameFromAPR(AprModel model)throws DataAccessException 
	{
		fixupSelectColumns(model);
		return (AprModel)getSqlMapClientTemplate().queryForObject("selectAgentNameFromAPR", model);
	}

	public List<AprModel> selectListFromAPR1(AprModel aprModel) throws DataAccessException
	{
		fixupSelectColumns(aprModel);
		return (List<AprModel>)getSqlMapClientTemplate().queryForList("selectListFromAPR1", aprModel);
	}
	
	public List<AprModel> selectByMstrAgtIdFromAPR(AprModel aprModel)throws DataAccessException
	{
		fixupSelectColumns(aprModel);
		return getSqlMapClientTemplate().queryForList("selectByMstrAgtIdFromAPR", aprModel);
	}

	public AprModel selectTemplateNameFromAPR(AprModel model)throws DataAccessException{
		fixupSelectColumns(model);
		return (AprModel)getSqlMapClientTemplate().queryForObject("selectTemplateNameFromAPR", model);
	}
// SHK 09/13/2011 122540
	public List<AprModel> selectByTaxIdFromAPR(AprModel aprModel) throws DataAccessException {
		fixupSelectColumns(aprModel);
		return getSqlMapClientTemplate().queryForList("selectByTaxIdFromAPR", aprModel);
	}
// SHK 09/13/2011 122540
}


