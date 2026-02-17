package com.csc.fsg.life.pplus.arch.bo;

import com.csc.fsg.life.context.UserContextAware;

/**
 * Data transfer interface that represents PlanCode data in the TOB2O table.
 * SHK 01/13/2011 123460
 */
public interface Tob2oPlanCodeModel extends UserContextAware {
	public void setCompanyCode(String value);
	public String getCompanyCode();
	public void setBaseCovPlanCd(String value);
	public String getBaseCovPlanCd();
}
