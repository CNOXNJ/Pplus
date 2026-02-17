package com.csc.fsg.life.pplus.arch.dao;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprMprModel;

public class AprMprDAOImpl 
	extends BaseSqlMapSupport
	implements AprMprDAO
{

    public AprMprDAOImpl(UserContext context)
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
	private void fixupSelectColumns(AprMprModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	/**
	 *	Query APR and MPR by using the primary keys in the given model.
     *    companyCode
     *    agentId
	 */
	public AprMprModel selectAgentFromAprMpr(AprMprModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return (AprMprModel)getSqlMapClientTemplate().queryForObject("selectAgentFromAprMpr", model);
	}
}
