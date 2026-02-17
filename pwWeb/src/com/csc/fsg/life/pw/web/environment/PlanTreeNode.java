package com.csc.fsg.life.pw.web.environment;

import java.util.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

/* Modifications: ENH761, T0103, T0091 */

/**
 * Node used in Where Used logic to represent piece of where used hierarchy.
 */
public class PlanTreeNode {
	// refactor plan key
	private PlanCriteriaTO planCriteria = null;
	/*
	private String companyCode = "";
	private String planCode = "";
	private String productPrefix = "";
	private String productSuffix = "";
	private String issueState = "";
	private String lineOfBusiness = "";
	private String effectiveDate = "";
	private String tablePtrId = "";
	private String tablePtrVar = " ";
	private String tablePtrSubset = "";
	private String planType = "";
	*/
	private List<PlanTreeNode> children = new ArrayList<PlanTreeNode>(); 

	public PlanTreeNode(PlanCriteriaTO planCriteria) {
		setPlanCriteria(planCriteria);
	}
	
	public PlanCriteriaTO getPlanCriteria() {
		return planCriteria;
	}
	
	public void setPlanCriteria(PlanCriteriaTO planCriteria) {
		this.planCriteria = planCriteria;
	}
	
	/*
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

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

	public String getTablePtrId() {
		return tablePtrId;
	}

	public void setTablePtrId(String tablePtrId) {
		this.tablePtrId = tablePtrId;
	}

	public String getTablePtrVar() {
		return tablePtrVar;
	}

	public void setTablePtrVar(String tablePtrVar) {
		this.tablePtrVar = tablePtrVar;
	}

	public String getTablePtrSubset() {
		return tablePtrSubset;
	}

	public void setTablePtrSubset(String tablePtrSubset) {
		this.tablePtrSubset = tablePtrSubset;
	}

	public String getPlanType() {
		return planType;
	}

	public void setPlanType(String planType) {
		this.planType = planType;
	}
	*/
	
	public List<PlanTreeNode> getChildren() {
		return children;
	}
	
	public void add(PlanTreeNode child) {
		children.add(child);
	}
	
	public String getPlanKey(String delim)
	{
		return planCriteria.getPlanKey(delim);
		/*
		return companyCode + delim
			+ productPrefix + productSuffix + delim
			+ planCode + delim
			+ issueState + delim
			+ lineOfBusiness + delim
			+ effectiveDate + delim
			+ planType;
		*/
	}
}
