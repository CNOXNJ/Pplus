package com.csc.fsg.life.pplus.arch.bo;

import java.util.Date;

import com.csc.fsg.life.biz.bo.BaseBusinessObject;

public class PolHistPremiumModelImpl extends BaseBusinessObject implements PolHistPremiumModel{
	
	
	private String companyCode;	
	private String policyNumber;
	private Integer fileCode;	
	private String trxCode;	
	private Long reversalFileCode;
	private String reversalCode;
	private Double trxAmount;	
	private String coverageSequenceNo;
	private String admnPostNumber;
	private Date effectiveDate;
	private Date processDate;	
	private String fundNumber;
	private String insuredLastName;
	private String ten35Indicator;
	private Double basisAmount;
	private String contraPremiumInd;
// SHK
	private String premiumCategory;
	private Long originalProcessDate;
// SHK
// SHK 2/14/2012 124778
	private String planCode;
	private String coverageQualifier;
// SHK 2/14/2012 124778
	
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getPolicyNumber() {
		return policyNumber;
	}
	public void setPolicyNumber(String policyNumber) {
		this.policyNumber = policyNumber;
	}
	
	public Integer getFileCode() {
		return fileCode;
	}
	public void setFileCode(Integer fileCode) {
		this.fileCode = fileCode;
	}
	
	public String getTrxCode() {
		return trxCode;
	}
	public void setTrxCode(String trxCode) {
		this.trxCode = trxCode;
	}
	public Long getReversalFileCode() {
		return reversalFileCode;
	}
	public void setReversalFileCode(Long reversalFileCode) {
		this.reversalFileCode = reversalFileCode;
	}
	
	public String getReversalCode() {
		return reversalCode;
	}
	public void setReversalCode(String reversalCode) {
		this.reversalCode = reversalCode;
	}
	public Double getTrxAmount() {
		return trxAmount;
	}
	public void setTrxAmount(Double trxAmount) {
		this.trxAmount = trxAmount;
	}
	
	public String getCoverageSequenceNo() {
		return coverageSequenceNo;
	}
	public void setCoverageSequenceNo(String coverageSequenceNo) {
		this.coverageSequenceNo = coverageSequenceNo;
	}
	public String getAdmnPostNumber() {
		return admnPostNumber;
	}
	public void setAdmnPostNumber(String admnPostNumber) {
		this.admnPostNumber = admnPostNumber;
	}
	public Date getEffectiveDate() {
		return effectiveDate;
	}
	public void setEffectiveDate(Date effectiveDate) {
		this.effectiveDate = effectiveDate;
	}
	public Date getProcessDate() {
		return processDate;
	}
	public void setProcessDate(Date processDate) {
		this.processDate = processDate;
	}
	
		
	public String getFundNumber() {
		return fundNumber;
	}
	public void setFundNumber(String fundNumber) {
		this.fundNumber = fundNumber;
	}
	public String getInsuredLastName() {
		return insuredLastName;
	}
	public void setInsuredLastName(String insuredLastName) {
		this.insuredLastName = insuredLastName;
	}
	public String getTen35Indicator() {
		return ten35Indicator;
	}
	public void setTen35Indicator(String ten35Indicator) {
		this.ten35Indicator = ten35Indicator;
	}
	public Double getBasisAmount() {
		return basisAmount;
	}
	public void setBasisAmount(Double basisAmount) {
		this.basisAmount = basisAmount;
	}
	public String getContraPremiumInd() {
		return contraPremiumInd;
	}
	public void setContraPremiumInd(String contraPremiumInd) {
		this.contraPremiumInd = contraPremiumInd;
	}
// SHK
	public String getPremiumCategory() {
		return this.premiumCategory;
	}
	public void setPremiumCategory(String premiumCategory) {
		this.premiumCategory = premiumCategory;
	}
	public Long getOriginalProcessDate() {
		return this.originalProcessDate;
	}
	public void setOriginalProcessDate(Long date) {
		this.originalProcessDate = date;
	}
// SHK
// SHK 2/14/2012 124778
	public String getPlanCode() {
		return this.planCode;
	}
	public void setPlanCode(String planCode) {
		this.planCode = planCode;
	}
	public String getCoverageQualifier() {
		return this.coverageQualifier;
	}
	public void setCoverageQualifier(String coverageQualifier) {
		this.coverageQualifier = coverageQualifier;
	}
// SHK 2/14/2012 124778
}
