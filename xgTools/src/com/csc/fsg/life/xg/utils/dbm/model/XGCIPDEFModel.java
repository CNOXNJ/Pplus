package com.csc.fsg.life.xg.utils.dbm.model;

import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.xg.utils.dbm.dao.XGCIPDEFDAO;

public class XGCIPDEFModel extends DAOModel {

	private Integer id;
	private String systemName;
	private String copybookName;
	private String description;
	private XGCIPDEFModel dbCopy;

	public Integer getId() {
		return this.id;
	}

	public void setId(Integer aInteger) {
		this.id = aInteger;
	}

	public String getSystemName() {
		return this.systemName;
	}

	public void setSystemName(String aString) {
		this.systemName = aString;
	}

	public String getCopybookName() {
		return this.copybookName;
	}

	public void setCopybookName(String aString) {
		this.copybookName = aString;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String aString) {
		this.description = aString;
	}

	public XGCIPDEFModel getDbCopy() {
		return this.dbCopy;
	}

	public void setDbCopy(XGCIPDEFModel aXGCIPDEFModel) {
		this.dbCopy = aXGCIPDEFModel;
	}

	public XGCIPDEFModel() {
		super();
		dbCopy = null;
	}

	public XGCIPDEFModel(int aint) {
		super(aint);
		dbCopy = null;
	}

	public String getModelName() {
		return "com.csc.fsg.life.xg.dao.model.XGCIPDEFModel";
	}

	public DAOModel createNew() {
		return new XGCIPDEFModel();
	}

	public DAOModel createCopy() {
		XGCIPDEFModel newModel = new XGCIPDEFModel();
		newModel.setId(this.getId());
		newModel.setSystemName(this.getSystemName());
		newModel.setCopybookName(this.getCopybookName());
		newModel.setDescription(this.getDescription());
		newModel.setModelState(this.getModelState());
		return newModel;
	}

	public boolean hasChanged() {
		if (dbCopy == null)
			return true;
		if (this.getId() != null) {
			if (!this.getId().equals(dbCopy.getId()))
				return true;
		} else {
			if (dbCopy.getId() != null)
				return true;
		}
		if (this.getSystemName() != null) {
			if (!this.getSystemName().equals(dbCopy.getSystemName()))
				return true;
		} else {
			if (dbCopy.getSystemName() != null)
				return true;
		}
		if (this.getCopybookName() != null) {
			if (!this.getCopybookName().equals(dbCopy.getCopybookName()))
				return true;
		} else {
			if (dbCopy.getCopybookName() != null)
				return true;
		}
		if (this.getDescription() != null) {
			if (!this.getDescription().equals(dbCopy.getDescription()))
				return true;
		} else {
			if (dbCopy.getDescription() != null)
				return true;
		}
		return false;
	}

	public boolean equals(Object aObject) {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aObject;
		if (this.getId() != null) {
			if (!this.getId().equals(aXGCIPDEFModel.getId()))
				return false;
		} else {
			if (aXGCIPDEFModel.getId() != null)
				return false;
		}
		if (this.getSystemName() != null) {
			if (!this.getSystemName().equals(aXGCIPDEFModel.getSystemName()))
				return false;
		} else {
			if (aXGCIPDEFModel.getSystemName() != null)
				return false;
		}
		if (this.getCopybookName() != null) {
			if (!this.getCopybookName()
					.equals(aXGCIPDEFModel.getCopybookName()))
				return false;
		} else {
			if (aXGCIPDEFModel.getCopybookName() != null)
				return false;
		}
		if (this.getDescription() != null) {
			if (!this.getDescription().equals(aXGCIPDEFModel.getDescription()))
				return false;
		} else {
			if (aXGCIPDEFModel.getDescription() != null)
				return false;
		}
		return true;
	}

	public boolean hasKeysChanged() {
		if (dbCopy == null)
			return true;
		if (this.getSystemName() != null) {
			if (!this.getSystemName().equals(dbCopy.getSystemName()))
				return true;
		} else {
			if (dbCopy.getSystemName() != null)
				return true;
		}
		if (this.getCopybookName() != null) {
			if (!this.getCopybookName().equals(dbCopy.getCopybookName()))
				return true;
		} else {
			if (dbCopy.getCopybookName() != null)
				return true;
		}
		return false;
	}

	public boolean hasKeysChanged(Object aObject) {
		XGCIPDEFModel aXGCIPDEFModel = (XGCIPDEFModel) aObject;
		if (this.getSystemName() != null) {
			if (!this.getSystemName().equals(aXGCIPDEFModel.getSystemName()))
				return true;
		} else {
			if (aXGCIPDEFModel.getSystemName() != null)
				return true;
		}
		if (this.getCopybookName() != null) {
			if (!this.getCopybookName()
					.equals(aXGCIPDEFModel.getCopybookName()))
				return true;
		} else {
			if (aXGCIPDEFModel.getCopybookName() != null)
				return true;
		}
		return false;
	}

	public boolean isRequiredFieldsNotNull() {
		if (this.getSystemName() == null)
			return false;
		if (this.getCopybookName() == null)
			return false;
		return true;
	}

	public boolean isPrimaryKeysNotNull() {
		if (this.getSystemName() == null)
			return false;
		if (this.getCopybookName() == null)
			return false;
		return true;
	}

	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("Id=" + this.getId() + "  ");
		sb.append("SystemName=" + this.getSystemName() + "  ");
		sb.append("CopybookName=" + this.getCopybookName() + "  ");
		sb.append("Description=" + this.getDescription() + "  ");
		return new String(sb);
	}

	public DAOModel getOldCopy() {
		return dbCopy;
	}

	public DataAccessor getDataAccessorObject() {
		return new XGCIPDEFDAO();
	}
}