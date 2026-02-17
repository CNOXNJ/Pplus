package com.csc.fsg.life.om.dao.model;

import java.io.Serializable;
import java.sql.Timestamp;

import com.csc.fsg.life.dao.model.DAOModel;

public class XMINDXModel extends DAOModel implements Serializable, IXmIndex {

	private static final long serialVersionUID = -6100111678689771493L;
	protected String companyCode;
	protected String masterId;
	protected String productCode;
	protected String statCompany;
	protected String planCode;
	protected String transactionCode;
	protected Timestamp timeStamp;
	protected String xmlProcessSw;
	protected String trxErrorInd;
	protected String fileCode;

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.dao.model.IXmIndex1#getCompanyCode()
	 */
	public String getCompanyCode() {

		return this.companyCode;
	}

	public void setCompanyCode(String aString) {

		companyCode = aString;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.dao.model.IXmIndex1#getMasterId()
	 */
	public String getMasterId() {

		return this.masterId;
	}

	public void setMasterId(String aString) {

		masterId = aString;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.dao.model.IXmIndex1#getProductCode()
	 */
	public String getProductCode() {

		return this.productCode;
	}

	public void setProductCode(String aString) {

		productCode = aString;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.dao.model.IXmIndex1#getStatCompany()
	 */
	public String getStatCompany() {

		return this.statCompany;
	}

	public void setStatCompany(String aString) {

		statCompany = aString;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.dao.model.IXmIndex1#getPlanCode()
	 */
	public String getPlanCode() {

		return this.planCode;
	}

	public void setPlanCode(String aString) {

		planCode = aString;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.dao.model.IXmIndex1#getTransactionCode()
	 */
	public String getTransactionCode() {

		return this.transactionCode;
	}

	public void setTransactionCode(String aString) {

		transactionCode = aString;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.dao.model.IXmIndex1#getTimeStamp()
	 */
	public Timestamp getTimeStamp() {

		return this.timeStamp;
	}

	public void setTimeStamp(Timestamp aTimestamp) {

		timeStamp = aTimestamp;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.dao.model.IXmIndex1#getXmlProcessSw()
	 */
	public String getXmlProcessSw() {

		return this.xmlProcessSw;
	}

	public void setXmlProcessSw(String aString) {

		xmlProcessSw = aString;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.om.dao.model.IXmIndex1#getTrxErrorInd()
	 */
	public String getTrxErrorInd() {

		return this.trxErrorInd;
	}

	public void setTrxErrorInd(String aString) {

		trxErrorInd = aString;
	}

	/**
	 * @return the fileCode
	 */
	public String getFileCode() {

		return fileCode;
	}

	/**
	 * @param fileCode the fileCode to set
	 */
	public void setFileCode(String fileCode) {

		this.fileCode = fileCode;
	}

	public XMINDXModel() {

		super();
	}

	public XMINDXModel(int aint) {

		super(aint);
	}

	public DAOModel createNew() {

		return new XMINDXModel();
	}

	public DAOModel createCopy() {

		XMINDXModel newModel = new XMINDXModel();
		newModel.setCompanyCode(this.getCompanyCode());
		newModel.setMasterId(this.getMasterId());
		newModel.setProductCode(this.getProductCode());
		newModel.setStatCompany(this.getStatCompany());
		newModel.setPlanCode(this.getPlanCode());
		newModel.setTransactionCode(this.getTransactionCode());
		newModel.setTimeStamp(this.getTimeStamp());
		newModel.setXmlProcessSw(this.getXmlProcessSw());
		newModel.setTrxErrorInd(this.getTrxErrorInd());
		newModel.setModelState(this.getModelState());
		return newModel;
	}

	public boolean equals(Object aObject) {
		
		if (this == aObject) {
			return true;
		}
		if (aObject == null) {
			return false;
		}
		if (aObject.getClass() != getClass()) {
			return false;
		}
		IXmIndex aXMINDXModel = (IXmIndex) aObject;
		if (this.getCompanyCode() != null) {
			if (!this.getCompanyCode().equals(aXMINDXModel.getCompanyCode()))
				return false;
		} else {
			if (aXMINDXModel.getCompanyCode() != null)
				return false;
		}
		if (this.getMasterId() != null) {
			if (!this.getMasterId().equals(aXMINDXModel.getMasterId()))
				return false;
		} else {
			if (aXMINDXModel.getMasterId() != null)
				return false;
		}
		if (this.getProductCode() != null) {
			if (!this.getProductCode().equals(aXMINDXModel.getProductCode()))
				return false;
		} else {
			if (aXMINDXModel.getProductCode() != null)
				return false;
		}
		if (this.getStatCompany() != null) {
			if (!this.getStatCompany().equals(aXMINDXModel.getStatCompany()))
				return false;
		} else {
			if (aXMINDXModel.getStatCompany() != null)
				return false;
		}
		if (this.getPlanCode() != null) {
			if (!this.getPlanCode().equals(aXMINDXModel.getPlanCode()))
				return false;
		} else {
			if (aXMINDXModel.getPlanCode() != null)
				return false;
		}
		if (this.getTransactionCode() != null) {
			if (!this.getTransactionCode().equals(aXMINDXModel.getTransactionCode()))
				return false;
		} else {
			if (aXMINDXModel.getTransactionCode() != null)
				return false;
		}
		if (this.getTimeStamp() != null) {
			if (!this.getTimeStamp().equals(aXMINDXModel.getTimeStamp()))
				return false;
		} else {
			if (aXMINDXModel.getTimeStamp() != null)
				return false;
		}
		if (this.getXmlProcessSw() != null) {
			if (!this.getXmlProcessSw().equals(aXMINDXModel.getXmlProcessSw()))
				return false;
		} else {
			if (aXMINDXModel.getXmlProcessSw() != null)
				return false;
		}
		if (this.getTrxErrorInd() != null) {
			if (!this.getTrxErrorInd().equals(aXMINDXModel.getTrxErrorInd()))
				return false;
		} else {
			if (aXMINDXModel.getTrxErrorInd() != null)
				return false;
		}
		if (this.getFileCode() != null) {
			if (!this.getFileCode().equals(aXMINDXModel.getFileCode()))
				return false;
		} else {
			if (aXMINDXModel.getFileCode() != null)
				return false;
		}
		return true;
	}

	public String toString() {

		StringBuffer sb = new StringBuffer();
		sb.append("CompanyCode=" + this.getCompanyCode() + "  ");
		sb.append("MasterId=" + this.getMasterId() + "  ");
		sb.append("ProductCode=" + this.getProductCode() + "  ");
		sb.append("StatCompany=" + this.getStatCompany() + "  ");
		sb.append("PlanCode=" + this.getPlanCode() + "  ");
		sb.append("TransactionCode=" + this.getTransactionCode() + "  ");
		sb.append("TimeStamp=" + this.getTimeStamp() + "  ");
		sb.append("XmlProcessSw=" + this.getXmlProcessSw() + "  ");
		sb.append("TrxErrorInd=" + this.getTrxErrorInd() + "  ");
		return new String(sb);
	}
}