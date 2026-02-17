package com.csc.fsg.life.pw.common;

import java.util.StringTokenizer;

/* Modifications: T0103 */
// T0103 - deprecated during plan key refactoring

/**
 * @deprecated use PlanTO
 */
public final class PlanObject 
{
	private String environment;

	private String company;

	private String productCode;

	private String planCode;

	private String issueState;

	private String lob;

	private String effectiveDate;

	private String planType;
	
	private String planName;

	private static String TAB = "\t";

	/**
	 * @deprecated use PlanTO
	 */
	public PlanObject() {}

	/**
	 * @deprecated use PlanTO
	 */
	public PlanObject(String env,String company,String product,String plan,String istate,String lob,String eDate,String plantype) 
	{
		environment = env;
		this.company = company;
		productCode = product;
		planCode = plan;
		issueState = istate;
		this.lob = lob;
		effectiveDate = eDate;
		planType = plantype;

	}

	public String getCompany() {
		return company;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public String getEnvironment() {
		return environment;
	}

	public String getIssueState() {
		return issueState;
	}

	public String getLOB() {
		return lob;
	}

	public String getPlanCode() {
		return planCode;
	}

	public String getPlanType() {
		return planType;
	}

	public String getProductCode() {
		return productCode;
	}

	public void setCompany(String string) {
		company = string;
	}

	public void setEffectiveDate(String string) {
		effectiveDate = string;
	}

	public void setEnvironment(String string) {
		environment = string;
	}

	public void setIssueState(String string) {
		issueState = string;
	}

	public void setLOB(String string) {
		lob = string;
	}

	public void setPlanCode(String string) {
		planCode = string;
	}

	public void setPlanType(String string) {
		planType = string;
	}

	public void setProductCode(String string) {
		productCode = string;
	}

	public String toString() {
		return environment + TAB + company + TAB + productCode + TAB + planCode
		        + TAB + issueState + TAB + lob + TAB + effectiveDate + TAB
		        + planCode + TAB + planType;
	}

	public String getProductPrefix() {
		if (productCode != null)
			return productCode.substring(0, 1);
		else
			return null;
	}

	public String getProductSuffix() {
		if (productCode != null)
			return productCode.substring(1, 2);
		else
			return null;
	}

	public String getPlanKey(String delim) {
		return getCompany() + delim + getProductPrefix() + delim
		        + getProductSuffix() + delim + getPlanCode() + delim
		        + getIssueState() + delim + getLOB() + delim
		        + getEffectiveDate() + delim + getPlanType();
	}

	public void setPlanKeyFields(String planKey, String delim) {
		StringTokenizer sttok = new StringTokenizer(planKey, delim);
		company = sttok.nextToken().toString();
		String productPrefix = sttok.nextToken().toString();
		String productSuffix = sttok.nextToken().toString();
		productCode = productPrefix + productSuffix;
		planCode = sttok.nextToken().toString();
		issueState = sttok.nextToken().toString();
		lob = sttok.nextToken().toString();
		effectiveDate = sttok.nextToken().toString();
		planType = sttok.nextToken().toString();
	}

	public String getPlanName() {
		return planName;
	}
	public void setPlanName(String planName) {
		this.planName = planName;
	}
}
