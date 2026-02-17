package com.csc.fsg.life.om.dao.model;

import com.csc.fsg.life.dao.model.DAOModel;

public class XMIndxMainModel extends XMINDXModel {

	private static final long serialVersionUID = -9104052364604042840L;
	private String dataId;
	private Integer sequenceNo;
	private Integer subSeqNo;
	private String copybookName;
	private byte[] dataArea;

	public String getDataId() {

		return this.dataId;
	}

	public void setDataId(String aString) {

		dataId = aString;
	}

	public Integer getSequenceNo() {

		return this.sequenceNo;
	}

	public void setSequenceNo(Integer aInteger) {

		sequenceNo = aInteger;
	}

	public Integer getSubSeqNo() {

		return this.subSeqNo;
	}

	public void setSubSeqNo(Integer aInteger) {

		subSeqNo = aInteger;
	}

	public String getCopybookName() {

		return this.copybookName;
	}

	public void setCopybookName(String aString) {

		copybookName = aString;
	}

	public byte[] getDataArea() {

		return this.dataArea;
	}

	public void setDataArea(byte[] abyte) {

		dataArea = abyte;
	}

	public XMIndxMainModel() {

		super();
	}

	public XMIndxMainModel(int aint) {

		super(aint);
	}

	public DAOModel createNew() {

		return new XMIndxMainModel();
	}

	public DAOModel createCopy() {

		XMIndxMainModel newModel = new XMIndxMainModel();
		newModel.setCompanyCode(this.getCompanyCode());
		newModel.setMasterId(this.getMasterId());
		newModel.setProductCode(this.getProductCode());
		newModel.setStatCompany(this.getStatCompany());
		newModel.setPlanCode(this.getPlanCode());
		newModel.setTransactionCode(this.getTransactionCode());
		newModel.setTrxErrorInd(this.getTrxErrorInd());
		newModel.setTimeStamp(this.getTimeStamp());
		newModel.setDataId(this.getDataId());
		newModel.setSequenceNo(this.getSequenceNo());
		newModel.setSubSeqNo(this.getSubSeqNo());
		newModel.setCopybookName(this.getCopybookName());
		newModel.setDataArea(this.getDataArea());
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

		XMIndxMainModel aXMIndxMainModel = (XMIndxMainModel) aObject;
		if (this.getCompanyCode() != null) {
			if (!this.getCompanyCode().equals(aXMIndxMainModel.getCompanyCode()))
				return false;
		} else {
			if (aXMIndxMainModel.getCompanyCode() != null)
				return false;
		}
		if (this.getMasterId() != null) {
			if (!this.getMasterId().equals(aXMIndxMainModel.getMasterId()))
				return false;
		} else {
			if (aXMIndxMainModel.getMasterId() != null)
				return false;
		}
		if (this.getProductCode() != null) {
			if (!this.getProductCode().equals(aXMIndxMainModel.getProductCode()))
				return false;
		} else {
			if (aXMIndxMainModel.getProductCode() != null)
				return false;
		}
		if (this.getStatCompany() != null) {
			if (!this.getStatCompany().equals(aXMIndxMainModel.getStatCompany()))
				return false;
		} else {
			if (aXMIndxMainModel.getStatCompany() != null)
				return false;
		}
		if (this.getPlanCode() != null) {
			if (!this.getPlanCode().equals(aXMIndxMainModel.getPlanCode()))
				return false;
		} else {
			if (aXMIndxMainModel.getPlanCode() != null)
				return false;
		}
		if (this.getTransactionCode() != null) {
			if (!this.getTransactionCode().equals(aXMIndxMainModel.getTransactionCode()))
				return false;
		} else {
			if (aXMIndxMainModel.getTransactionCode() != null)
				return false;
		}
		if (this.getTrxErrorInd() != null) {
			if (!this.getTrxErrorInd().equals(aXMIndxMainModel.getTrxErrorInd()))
				return false;
		} else {
			if (aXMIndxMainModel.getTrxErrorInd() != null)
				return false;
		}
		if (this.getTimeStamp() != null) {
			if (!this.getTimeStamp().equals(aXMIndxMainModel.getTimeStamp()))
				return false;
		} else {
			if (aXMIndxMainModel.getTimeStamp() != null)
				return false;
		}
		if (this.getDataId() != null) {
			if (!this.getDataId().equals(aXMIndxMainModel.getDataId()))
				return false;
		} else {
			if (aXMIndxMainModel.getDataId() != null)
				return false;
		}
		if (this.getSequenceNo() != null) {
			if (!this.getSequenceNo().equals(aXMIndxMainModel.getSequenceNo()))
				return false;
		} else {
			if (aXMIndxMainModel.getSequenceNo() != null)
				return false;
		}
		if (this.getSubSeqNo() != null) {
			if (!this.getSubSeqNo().equals(aXMIndxMainModel.getSubSeqNo()))
				return false;
		} else {
			if (aXMIndxMainModel.getSubSeqNo() != null)
				return false;
		}
		if (this.getCopybookName() != null) {
			if (!this.getCopybookName().equals(aXMIndxMainModel.getCopybookName()))
				return false;
		} else {
			if (aXMIndxMainModel.getCopybookName() != null)
				return false;
		}
		if (this.getDataArea() != null) {
			if (!this.getDataArea().equals(aXMIndxMainModel.getDataArea()))
				return false;
		} else {
			if (aXMIndxMainModel.getDataArea() != null)
				return false;
		}
		return true;
	}

	public String toString() {

		StringBuffer sb = new StringBuffer();
		sb.append(super.toString());
		sb.append("DataId=" + this.getDataId() + "  ");
		sb.append("SequenceNo=" + this.getSequenceNo() + "  ");
		sb.append("SubSeqNo=" + this.getSubSeqNo() + "  ");
		sb.append("CopybookName=" + this.getCopybookName() + "  ");
		sb.append("DataArea=" + this.getDataArea() + "  ");
		return new String(sb);
	}
}