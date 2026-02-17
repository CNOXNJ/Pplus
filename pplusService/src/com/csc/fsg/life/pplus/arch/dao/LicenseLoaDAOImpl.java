package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.LicenseLoaModel;

public class LicenseLoaDAOImpl extends BaseSqlMapSupport implements LicenseLoaDAO
{
	public LicenseLoaDAOImpl(UserContext context)
    {
        super(context);
    }
    
	/**
	 * Fixes select columns. Handles performing upper-case, right justification,
	 * etc.
	 * 
	 * @param model
	 *  The object to fixup values in.
	 */
	
	private void fixupSelectColumns(LicenseLoaModel model)
	{
		String companyCode = model.getMstrCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setMstrCompanyCode(companyCode.trim().toUpperCase());

		String agentId = model.getMstrAgentId();
		if (StringUtils.hasText(agentId))
			model.setMstrAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10).toUpperCase());
	}

	public List<LicenseLoaModel> selectListFromLicenseLoa(LicenseLoaModel model)
			throws DataAccessException {
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromLicenseLoa", model);
	}

}
