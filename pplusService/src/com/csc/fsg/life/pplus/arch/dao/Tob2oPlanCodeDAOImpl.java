package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlMapSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Tob2oPlanCodeModel;

/**
 * Data access class for PlanCode values on table TOB2O.
 * SHK 01/13/2011 123460
 */
public class Tob2oPlanCodeDAOImpl extends BaseSqlMapSupport implements Tob2oPlanCodeDAO {
	public Tob2oPlanCodeDAOImpl(UserContext context) {
		super(context);
	}

	private void fixupSelectColumns(Tob2oPlanCodeModel model) {
		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String baseCovPlanCd = model.getBaseCovPlanCd();
		if (baseCovPlanCd != null)
			model.setBaseCovPlanCd(baseCovPlanCd.trim().toUpperCase());
	}

	public List<Tob2oPlanCodeModel> selectPlanCodeListFromTOB2O(Tob2oPlanCodeModel model) {
		fixupSelectColumns(model);

		List<Tob2oPlanCodeModel> results = getSqlMapClientTemplate().queryForList("selectPlanCodeListFromTOB2O", model);
		return results;
	}
}
