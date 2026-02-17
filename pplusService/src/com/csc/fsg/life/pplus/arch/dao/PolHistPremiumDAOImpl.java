package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.PolhistModel;

public class PolHistPremiumDAOImpl extends BaseSqlMapSupport
implements PolHistPremiumDAO{

	public PolHistPremiumDAOImpl(UserContext context)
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
	private void fixupSelectColumns(PolHistPremiumModel model)
	{
		String companyCode = model.getCompanyCode();
		if (StringUtils.hasText(companyCode))
			model.setCompanyCode(companyCode.trim().toUpperCase());

		
		String mstrAgentId = model.getPolicyNumber();
		if (StringUtils.hasText(mstrAgentId))
			model.setPolicyNumber(DAOUtils.getJustifiedString(mstrAgentId.trim(), 15).toUpperCase());
	}	
	
	public List<PolHistPremiumModel> selectListFromPolHistPremium(PolHistPremiumModel model)throws DataAccessException
	{
		fixupSelectColumns(model);
		return getSqlMapClientTemplate().queryForList("selectListFromPolHistPremium", model);
	}
	
}
