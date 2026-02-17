package com.csc.fsg.life.xg.utils.dbm.model;

import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.xg.utils.dbm.dao.XGCIPDAO;

public class XGCIPModel extends DAOModel {

	private Integer copybookId;
	private Integer fieldId;
	private String fieldName;
	private Integer parentFieldId;
	private String fieldType;
	private Integer fieldOffset;
	private Integer dataLth;
	private String dataType;
	private Integer dataScale;
	private Integer numOfOccurs;
	private Integer redefFieldId;
	private XGCIPModel dbCopy;

	public Integer getCopybookId() {
		return this.copybookId;
	}

	public void setCopybookId(Integer aInteger) {
		this.copybookId = aInteger;
	}

	public Integer getFieldId() {
		return this.fieldId;
	}

	public void setFieldId(Integer aInteger) {
		this.fieldId = aInteger;
	}

	public String getFieldName() {
		return this.fieldName;
	}

	public void setFieldName(String aString) {
		this.fieldName = aString;
	}

	public Integer getParentFieldId() {
		return this.parentFieldId;
	}

	public void setParentFieldId(Integer aInteger) {
		this.parentFieldId = aInteger;
	}

	public String getFieldType() {
		return this.fieldType;
	}

	public void setFieldType(String aString) {
		this.fieldType = aString;
	}

	public Integer getFieldOffset() {
		return this.fieldOffset;
	}

	public void setFieldOffset(Integer aInteger) {
		this.fieldOffset = aInteger;
	}

	public Integer getDataLth() {
		return this.dataLth;
	}

	public void setDataLth(Integer aInteger) {
		this.dataLth = aInteger;
	}

	public String getDataType() {
		return this.dataType;
	}

	public void setDataType(String aString) {
		this.dataType = aString;
	}

	public Integer getDataScale() {
		return this.dataScale;
	}

	public void setDataScale(Integer aInteger) {
		this.dataScale = aInteger;
	}

	public Integer getNumOfOccurs() {
		return this.numOfOccurs;
	}

	public void setNumOfOccurs(Integer aInteger) {
		this.numOfOccurs = aInteger;
	}

	public Integer getRedefFieldId() {
		return this.redefFieldId;
	}

	public void setRedefFieldId(Integer aInteger) {
		this.redefFieldId = aInteger;
	}

	public XGCIPModel getDbCopy() {
		return this.dbCopy;
	}

	public void setDbCopy(XGCIPModel aXGCIPModel) {
		this.dbCopy = aXGCIPModel;
	}

	public XGCIPModel() {
		super();
		dbCopy = null;
	}

	public XGCIPModel(int aint) {
		super(aint);
		dbCopy = null;
	}

	public String getModelName() {
		return "com.csc.fsg.life.xg.dao.model.XGCIPModel";
	}

	public DAOModel createNew() {
		return new XGCIPModel();
	}

	public DAOModel createCopy() {
		XGCIPModel newModel = new XGCIPModel();
		newModel.setCopybookId(this.getCopybookId());
		newModel.setFieldId(this.getFieldId());
		newModel.setFieldName(this.getFieldName());
		newModel.setParentFieldId(this.getParentFieldId());
		newModel.setFieldType(this.getFieldType());
		newModel.setFieldOffset(this.getFieldOffset());
		newModel.setDataLth(this.getDataLth());
		newModel.setDataType(this.getDataType());
		newModel.setDataScale(this.getDataScale());
		newModel.setNumOfOccurs(this.getNumOfOccurs());
		newModel.setRedefFieldId(this.getRedefFieldId());
		newModel.setModelState(this.getModelState());
		return newModel;
	}

	public boolean hasChanged() {
		if (dbCopy == null)
			return true;
		if (this.getCopybookId() != null) {
			if (!this.getCopybookId().equals(dbCopy.getCopybookId()))
				return true;
		} else {
			if (dbCopy.getCopybookId() != null)
				return true;
		}
		if (this.getFieldId() != null) {
			if (!this.getFieldId().equals(dbCopy.getFieldId()))
				return true;
		} else {
			if (dbCopy.getFieldId() != null)
				return true;
		}
		if (this.getFieldName() != null) {
			if (!this.getFieldName().equals(dbCopy.getFieldName()))
				return true;
		} else {
			if (dbCopy.getFieldName() != null)
				return true;
		}
		if (this.getParentFieldId() != null) {
			if (!this.getParentFieldId().equals(dbCopy.getParentFieldId()))
				return true;
		} else {
			if (dbCopy.getParentFieldId() != null)
				return true;
		}
		if (this.getFieldType() != null) {
			if (!this.getFieldType().equals(dbCopy.getFieldType()))
				return true;
		} else {
			if (dbCopy.getFieldType() != null)
				return true;
		}
		if (this.getFieldOffset() != null) {
			if (!this.getFieldOffset().equals(dbCopy.getFieldOffset()))
				return true;
		} else {
			if (dbCopy.getFieldOffset() != null)
				return true;
		}
		if (this.getDataLth() != null) {
			if (!this.getDataLth().equals(dbCopy.getDataLth()))
				return true;
		} else {
			if (dbCopy.getDataLth() != null)
				return true;
		}
		if (this.getDataType() != null) {
			if (!this.getDataType().equals(dbCopy.getDataType()))
				return true;
		} else {
			if (dbCopy.getDataType() != null)
				return true;
		}
		if (this.getDataScale() != null) {
			if (!this.getDataScale().equals(dbCopy.getDataScale()))
				return true;
		} else {
			if (dbCopy.getDataScale() != null)
				return true;
		}
		if (this.getNumOfOccurs() != null) {
			if (!this.getNumOfOccurs().equals(dbCopy.getNumOfOccurs()))
				return true;
		} else {
			if (dbCopy.getNumOfOccurs() != null)
				return true;
		}
		if (this.getRedefFieldId() != null) {
			if (!this.getRedefFieldId().equals(dbCopy.getRedefFieldId()))
				return true;
		} else {
			if (dbCopy.getRedefFieldId() != null)
				return true;
		}
		return false;
	}

	public boolean equals(Object aObject) {
		XGCIPModel aXGCIPModel = (XGCIPModel) aObject;
		if (this.getCopybookId() != null) {
			if (!this.getCopybookId().equals(aXGCIPModel.getCopybookId()))
				return false;
		} else {
			if (aXGCIPModel.getCopybookId() != null)
				return false;
		}
		if (this.getFieldId() != null) {
			if (!this.getFieldId().equals(aXGCIPModel.getFieldId()))
				return false;
		} else {
			if (aXGCIPModel.getFieldId() != null)
				return false;
		}
		if (this.getFieldName() != null) {
			if (!this.getFieldName().equals(aXGCIPModel.getFieldName()))
				return false;
		} else {
			if (aXGCIPModel.getFieldName() != null)
				return false;
		}
		if (this.getParentFieldId() != null) {
			if (!this.getParentFieldId().equals(aXGCIPModel.getParentFieldId()))
				return false;
		} else {
			if (aXGCIPModel.getParentFieldId() != null)
				return false;
		}
		if (this.getFieldType() != null) {
			if (!this.getFieldType().equals(aXGCIPModel.getFieldType()))
				return false;
		} else {
			if (aXGCIPModel.getFieldType() != null)
				return false;
		}
		if (this.getFieldOffset() != null) {
			if (!this.getFieldOffset().equals(aXGCIPModel.getFieldOffset()))
				return false;
		} else {
			if (aXGCIPModel.getFieldOffset() != null)
				return false;
		}
		if (this.getDataLth() != null) {
			if (!this.getDataLth().equals(aXGCIPModel.getDataLth()))
				return false;
		} else {
			if (aXGCIPModel.getDataLth() != null)
				return false;
		}
		if (this.getDataType() != null) {
			if (!this.getDataType().equals(aXGCIPModel.getDataType()))
				return false;
		} else {
			if (aXGCIPModel.getDataType() != null)
				return false;
		}
		if (this.getDataScale() != null) {
			if (!this.getDataScale().equals(aXGCIPModel.getDataScale()))
				return false;
		} else {
			if (aXGCIPModel.getDataScale() != null)
				return false;
		}
		if (this.getNumOfOccurs() != null) {
			if (!this.getNumOfOccurs().equals(aXGCIPModel.getNumOfOccurs()))
				return false;
		} else {
			if (aXGCIPModel.getNumOfOccurs() != null)
				return false;
		}
		if (this.getRedefFieldId() != null) {
			if (!this.getRedefFieldId().equals(aXGCIPModel.getRedefFieldId()))
				return false;
		} else {
			if (aXGCIPModel.getRedefFieldId() != null)
				return false;
		}
		return true;
	}

	public boolean hasKeysChanged() {
		if (dbCopy == null)
			return true;
		if (this.getCopybookId() != null) {
			if (!this.getCopybookId().equals(dbCopy.getCopybookId()))
				return true;
		} else {
			if (dbCopy.getCopybookId() != null)
				return true;
		}
		if (this.getFieldId() != null) {
			if (!this.getFieldId().equals(dbCopy.getFieldId()))
				return true;
		} else {
			if (dbCopy.getFieldId() != null)
				return true;
		}
		return false;
	}

	public boolean hasKeysChanged(Object aObject) {
		XGCIPModel aXGCIPModel = (XGCIPModel) aObject;
		if (this.getCopybookId() != null) {
			if (!this.getCopybookId().equals(aXGCIPModel.getCopybookId()))
				return true;
		} else {
			if (aXGCIPModel.getCopybookId() != null)
				return true;
		}
		if (this.getFieldId() != null) {
			if (!this.getFieldId().equals(aXGCIPModel.getFieldId()))
				return true;
		} else {
			if (aXGCIPModel.getFieldId() != null)
				return true;
		}
		return false;
	}

	public boolean isRequiredFieldsNotNull() {
		if (this.getFieldName() == null)
			return false;
		if (this.getFieldType() == null)
			return false;
		if (this.getDataType() == null)
			return false;
		return true;
	}

	public boolean isPrimaryKeysNotNull() {
		if (this.getCopybookId() == null)
			return false;
		if (this.getFieldId() == null)
			return false;
		return true;
	}

	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("CopybookId=" + this.getCopybookId() + "  ");
		sb.append("FieldId=" + this.getFieldId() + "  ");
		sb.append("FieldName=" + this.getFieldName() + "  ");
		sb.append("ParentFieldId=" + this.getParentFieldId() + "  ");
		sb.append("FieldType=" + this.getFieldType() + "  ");
		sb.append("FieldOffset=" + this.getFieldOffset() + "  ");
		sb.append("DataLth=" + this.getDataLth() + "  ");
		sb.append("DataType=" + this.getDataType() + "  ");
		sb.append("DataScale=" + this.getDataScale() + "  ");
		sb.append("NumOfOccurs=" + this.getNumOfOccurs() + "  ");
		sb.append("RedefFieldId=" + this.getRedefFieldId() + "  ");
		return new String(sb);
	}

	public DAOModel getOldCopy() {
		return dbCopy;
	}

	public DataAccessor getDataAccessorObject() {
		return new XGCIPDAO();
	}
}