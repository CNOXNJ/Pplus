package com.csc.fsg.life.xg.utils.dbm.model;

import java.io.Serializable;

import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.xg.utils.dbm.dao.XGSELECTORDAO;

public class XGSELECTORModel extends DAOModel implements Serializable {

	private static final long serialVersionUID = -2447643712222513419L;
	private Integer xgid;
	private Integer dataSourceId;
	private String sourcePath;
	private String targetPath;
	private String selectorType;
	private String selectorFunctn;
	private XGSELECTORModel dbCopy;

	public Integer getXgid() {
		return this.xgid;
	}

	public void setXgid(Integer aInteger) {
		this.xgid = aInteger;
	}

	public Integer getDataSourceId() {
		return this.dataSourceId;
	}

	public void setDataSourceId(Integer aInteger) {
		this.dataSourceId = aInteger;
	}

	public String getSourcePath() {
		return this.sourcePath;
	}

	public void setSourcePath(String aString) {
		this.sourcePath = aString;
	}

	public String getTargetPath() {
		return this.targetPath;
	}

	public void setTargetPath(String aString) {
		this.targetPath = aString;
	}

	public String getSelectorType() {
		return this.selectorType;
	}

	public void setSelectorType(String aString) {
		this.selectorType = aString;
	}

	public String getSelectorFunctn() {
		return this.selectorFunctn;
	}

	public void setSelectorFunctn(String aString) {
		this.selectorFunctn = aString;
	}

	public XGSELECTORModel getDbCopy() {
		return this.dbCopy;
	}

	public void setDbCopy(XGSELECTORModel aXGSELECTORModel) {
		this.dbCopy = aXGSELECTORModel;
	}

	public XGSELECTORModel() {
		super();
		dbCopy = null;
	}

	public XGSELECTORModel(int aint) {
		super(aint);
		dbCopy = null;
	}

	/**
	 * @param envKey
	 */
	public XGSELECTORModel(String envKey) {
		super(envKey);
		dbCopy = null;
	}

	public String getModelName() {
		return "com.csc.fsg.life.xg.dao.model.XGSELECTORModel";
	}

	public String getTableName() {
		return "XGSEL";
	}

	public DAOModel createNew() {
		return new XGSELECTORModel();
	}

	public DAOModel createCopy() {
		XGSELECTORModel newModel = new XGSELECTORModel();
		newModel.setXgid(this.getXgid());
		newModel.setDataSourceId(this.getDataSourceId());
		newModel.setSourcePath(this.getSourcePath());
		newModel.setTargetPath(this.getTargetPath());
		newModel.setSelectorType(this.getSelectorType());
		newModel.setSelectorFunctn(this.getSelectorFunctn());
		newModel.setModelState(this.getModelState());
		return newModel;
	}

	public boolean hasChanged() {
		if (dbCopy == null)
			return true;
		if (this.getXgid() != null) {
			if (!this.getXgid().equals(dbCopy.getXgid()))
				return true;
		} else {
			if (dbCopy.getXgid() != null)
				return true;
		}
		if (this.getDataSourceId() != null) {
			if (!this.getDataSourceId().equals(dbCopy.getDataSourceId()))
				return true;
		} else {
			if (dbCopy.getDataSourceId() != null)
				return true;
		}
		if (this.getSourcePath() != null) {
			if (!this.getSourcePath().equals(dbCopy.getSourcePath()))
				return true;
		} else {
			if (dbCopy.getSourcePath() != null)
				return true;
		}
		if (this.getTargetPath() != null) {
			if (!this.getTargetPath().equals(dbCopy.getTargetPath()))
				return true;
		} else {
			if (dbCopy.getTargetPath() != null)
				return true;
		}
		if (this.getSelectorType() != null) {
			if (!this.getSelectorType().equals(dbCopy.getSelectorType()))
				return true;
		} else {
			if (dbCopy.getSelectorType() != null)
				return true;
		}
		if (this.getSelectorFunctn() != null) {
			if (!this.getSelectorFunctn().equals(dbCopy.getSelectorFunctn()))
				return true;
		} else {
			if (dbCopy.getSelectorFunctn() != null)
				return true;
		}
		return false;
	}

	public boolean equals(Object aObject) {
		XGSELECTORModel aXGSELECTORModel = (XGSELECTORModel) aObject;
		if (this.getXgid() != null) {
			if (!this.getXgid().equals(aXGSELECTORModel.getXgid()))
				return false;
		} else {
			if (aXGSELECTORModel.getXgid() != null)
				return false;
		}
		if (this.getDataSourceId() != null) {
			if (!this.getDataSourceId().equals(
					aXGSELECTORModel.getDataSourceId()))
				return false;
		} else {
			if (aXGSELECTORModel.getDataSourceId() != null)
				return false;
		}
		if (this.getSourcePath() != null) {
			if (!this.getSourcePath().equals(aXGSELECTORModel.getSourcePath()))
				return false;
		} else {
			if (aXGSELECTORModel.getSourcePath() != null)
				return false;
		}
		if (this.getTargetPath() != null) {
			if (!this.getTargetPath().equals(aXGSELECTORModel.getTargetPath()))
				return false;
		} else {
			if (aXGSELECTORModel.getTargetPath() != null)
				return false;
		}
		if (this.getSelectorType() != null) {
			if (!this.getSelectorType().equals(
					aXGSELECTORModel.getSelectorType()))
				return false;
		} else {
			if (aXGSELECTORModel.getSelectorType() != null)
				return false;
		}
		if (this.getSelectorFunctn() != null) {
			if (!this.getSelectorFunctn().equals(
					aXGSELECTORModel.getSelectorFunctn()))
				return false;
		} else {
			if (aXGSELECTORModel.getSelectorFunctn() != null)
				return false;
		}
		return true;
	}

	public boolean hasKeysChanged() {
		if (dbCopy == null)
			return true;
		if (this.getXgid() != null) {
			if (!this.getXgid().equals(dbCopy.getXgid()))
				return true;
		} else {
			if (dbCopy.getXgid() != null)
				return true;
		}
		return false;
	}

	public boolean hasKeysChanged(Object aObject) {
		XGSELECTORModel aXGSELECTORModel = (XGSELECTORModel) aObject;
		if (this.getXgid() != null) {
			if (!this.getXgid().equals(aXGSELECTORModel.getXgid()))
				return true;
		} else {
			if (aXGSELECTORModel.getXgid() != null)
				return true;
		}
		return false;
	}

	public boolean isRequiredFieldsNotNull() {
		if (this.getSourcePath() == null)
			return false;
		if (this.getTargetPath() == null)
			return false;
		if (this.getSelectorType() == null)
			return false;
		if (this.getSelectorFunctn() == null)
			return false;
		return true;
	}

	public boolean isPrimaryKeysNotNull() {
		if (this.getXgid() == null)
			return false;
		return true;
	}

	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("Xgid=" + this.getXgid() + "  ");
		sb.append("DataSourceId=" + this.getDataSourceId() + "  ");
		sb.append("SourcePath=" + this.getSourcePath() + "  ");
		sb.append("TargetPath=" + this.getTargetPath() + "  ");
		sb.append("SelectorType=" + this.getSelectorType() + "  ");
		sb.append("SelectorFunctn=" + this.getSelectorFunctn() + "  ");
		return new String(sb);
	}

	public DAOModel getOldCopy() {
		return dbCopy;
	}

	public void setOldCopy(DAOModel aDAOModel) {
		if (aDAOModel != null) {
			dbCopy = (XGSELECTORModel) aDAOModel;
		} else {
			dbCopy = null;
		}
	}

	public DataAccessor getDataAccessorObject() {
		return new XGSELECTORDAO();
	}
}
