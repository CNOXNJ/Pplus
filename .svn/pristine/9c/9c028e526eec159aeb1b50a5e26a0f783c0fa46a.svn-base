package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;

public class AcrHindexDAOImpl extends BaseSqlMapSupport
implements AcrHindexDAO{

	public AcrHindexDAOImpl(UserContext context)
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
	private void fixupSelectColumns(AcrHindexModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getAgentId();
		if (StringUtils.hasText(agentId))
			model.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	public List <AcrHindexModel> selectListFromAcrHindex(AcrHindexModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromAcrHindex", model);
	}
// SHK
	public List<AcrHindexModel> heierarchyListFromAcrHindex(AcrHindexModel model) throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("heierarchyListFromAcrHindex", model);
	}
// SHK
}
