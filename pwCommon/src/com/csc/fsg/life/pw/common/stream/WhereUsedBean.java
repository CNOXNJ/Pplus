package com.csc.fsg.life.pw.common.stream;

import java.util.*;

/* Modifications: ENH761, T0091 */

/**
 * Bean for where used data
 */
public class WhereUsedBean {
	private String planCode;
	private String productPrefix;
	private String productSuffix;
	private String issueState;
	private String lineOfBusiness;
	private String effectiveDate;
	private String planType;
	private List<TablePtrBean> hierarchy = new ArrayList<TablePtrBean>(); 

	public String getPlanCode() {
		return planCode;
	}

	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}

	public String getProductPrefix() {
		return productPrefix;
	}

	public void setProductPrefix(String productPrefix) {
		this.productPrefix = productPrefix;
	}

	public String getProductSuffix() {
		return productSuffix;
	}

	public void setProductSuffix(String productSuffix) {
		this.productSuffix = productSuffix;
	}

	public String getIssueState() {
		return issueState;
	}

	public void setIssueState(String issueState) {
		this.issueState = issueState;
	}

	public String getLineOfBusiness() {
		return lineOfBusiness;
	}

	public void setLineOfBusiness(String lineOfBusiness) {
		this.lineOfBusiness = lineOfBusiness;
	}

	public String getEffectiveDate() {
		return effectiveDate;
	}

	public void setEffectiveDate(String effectiveDate) {
		this.effectiveDate = effectiveDate;
	}

	public String getPlanType() {
		return planType;
	}

	public void setPlanType(String planType) {
		this.planType = planType;
	}
	
	public List<TablePtrBean> getHierarchy() {
		return hierarchy;
	}
	
	public void addTablePtr(TablePtrBean tablePtr) {
		hierarchy.add(tablePtr);
	}
}
