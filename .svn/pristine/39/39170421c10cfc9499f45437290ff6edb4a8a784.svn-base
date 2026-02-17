package com.csc.fsg.life.pplus.arch.bo;


/**
 * Data transfer class that represents PlanCode data in the TOB2O table.
 * SHK 01/13/2011 123460
 */
public class Tob2oPlanCodeModelImpl extends BusinessRuleModelImpl implements Tob2oPlanCodeModel {
	private static final long serialVersionUID = -31932707797452918L;

	private String companyCode;
	private String baseCovPlanCd;
	
	public Tob2oPlanCodeModelImpl() {
		super();
	}

	public Tob2oPlanCodeModelImpl(Tob2oPlanCodeModel model) {
		super();

		companyCode = model.getCompanyCode();
		baseCovPlanCd = model.getBaseCovPlanCd();
	}

	public Tob2oPlanCodeModelImpl(Tob2oModel model) {
		super();

		companyCode = model.getCompanyCode();
		baseCovPlanCd = model.getBaseCovPlanCd();
	}

	public void setCompanyCode(String value) {
		this.companyCode = value;
	}

	public String getCompanyCode() {
		return this.companyCode;
	}

	public void setBaseCovPlanCd(String value) {
		this.baseCovPlanCd = value;
	}

	public String getBaseCovPlanCd() {
		return this.baseCovPlanCd;
	}

	public String toString() {
		StringBuffer buf = new StringBuffer();

		buf.append("\ncompanyCode: ");
		buf.append(companyCode);
		buf.append("\nbaseCovPlanCd: ");
		buf.append(baseCovPlanCd);

		return buf.toString();
	}
}
