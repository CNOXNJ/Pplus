package com.csc.fsg.life.xg.utils.dbm.model;

import java.sql.Timestamp;

import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.xg.utils.dbm.dao.XGMAPDAO;

public class XGMAPModel extends DAOModel {

	private Integer id;
	private String label;
	private String virtualRoot;
	private String lastChangeUser;
	private Timestamp lastChangeTime;
	private String description;
	private String status;
	private XGMAPModel dbCopy;

	private Integer errorRuleId;

	public Integer getId() {

		return this.id;
	}

	public void setId(Integer aInteger) {

		this.id = aInteger;
	}

	public String getLabel() {

		return this.label;
	}

	public void setLabel(String aString) {

		this.label = aString;
	}

	public String getVirtualRoot() {

		return this.virtualRoot;
	}

	public void setVirtualRoot(String aString) {

		this.virtualRoot = aString;
	}

	public String getLastChangeUser() {

		return this.lastChangeUser;
	}

	public void setLastChangeUser(String aString) {

		this.lastChangeUser = aString;
	}

	public Timestamp getLastChangeTime() {

		return this.lastChangeTime;
	}

	public void setLastChangeTime(Timestamp aString) {

		this.lastChangeTime = aString;
	}

	public String getDescription() {

		return this.description;
	}

	public void setDescription(String aString) {

		this.description = aString;
	}

	public XGMAPModel getDbCopy() {

		return this.dbCopy;
	}

	public void setDbCopy(XGMAPModel aXGMAPModel) {

		this.dbCopy = aXGMAPModel;
	}

	public XGMAPModel() {

		super();
		dbCopy = null;
	}

	public XGMAPModel(int aint) {

		super(aint);
		dbCopy = null;
	}

	/**
	 * @param envKey
	 */
	public XGMAPModel(String envKey) {

		super(envKey);
		dbCopy = null;
	}

	public String getModelName() {

		return "com.csc.fsg.life.xg.dao.model.XGMAPModel";
	}

	public DAOModel createNew() {

		return new XGMAPModel();
	}

	public DAOModel createCopy() {

		XGMAPModel newModel = new XGMAPModel();
		newModel.setId(this.getId());
		newModel.setLabel(this.getLabel());
		newModel.setVirtualRoot(this.getVirtualRoot());
		newModel.setLastChangeUser(this.getLastChangeUser());
		newModel.setLastChangeTime(this.getLastChangeTime());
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
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(dbCopy.getLabel()))
				return true;
		} else {
			if (dbCopy.getLabel() != null)
				return true;
		}
		if (this.getVirtualRoot() != null) {
			if (!this.getVirtualRoot().equals(dbCopy.getVirtualRoot()))
				return true;
		} else {
			if (dbCopy.getVirtualRoot() != null)
				return true;
		}
		if (this.getLastChangeUser() != null) {
			if (!this.getLastChangeUser().equals(dbCopy.getLastChangeUser()))
				return true;
		} else {
			if (dbCopy.getLastChangeUser() != null)
				return true;
		}

		if (this.getErrorRuleId() != null) {
			if (!this.getErrorRuleId().equals(dbCopy.getErrorRuleId()))
				return true;
		} else {
			if (dbCopy.getErrorRuleId() != null)
				return true;
		}

		if (this.getLastChangeTime() != null) {
			if (!this.getLastChangeTime().equals(dbCopy.getLastChangeTime()))
				return true;
		} else {
			if (dbCopy.getLastChangeTime() != null)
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

		XGMAPModel aXGMAPModel = (XGMAPModel) aObject;
		if (this.getId() != null) {
			if (!this.getId().equals(aXGMAPModel.getId()))
				return false;
		} else {
			if (aXGMAPModel.getId() != null)
				return false;
		}
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(aXGMAPModel.getLabel()))
				return false;
		} else {
			if (aXGMAPModel.getLabel() != null)
				return false;
		}
		if (this.getVirtualRoot() != null) {
			if (!this.getVirtualRoot().equals(aXGMAPModel.getVirtualRoot()))
				return false;
		} else {
			if (aXGMAPModel.getVirtualRoot() != null)
				return false;
		}
		if (this.getLastChangeUser() != null) {
			if (!this.getLastChangeUser().equals(
					aXGMAPModel.getLastChangeUser()))
				return false;
		} else {
			if (aXGMAPModel.getLastChangeUser() != null)
				return false;
		}

		if (this.getLastChangeTime() != null) {
			if (!this.getLastChangeTime().equals(
					aXGMAPModel.getLastChangeTime()))
				return false;
		} else {
			if (aXGMAPModel.getLastChangeTime() != null)
				return false;
		}
		if (this.getDescription() != null) {
			if (!this.getDescription().equals(aXGMAPModel.getDescription()))
				return false;
		} else {
			if (aXGMAPModel.getDescription() != null)
				return false;
		}
		return true;
	}

	public boolean hasKeysChanged() {

		if (dbCopy == null)
			return true;
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(dbCopy.getLabel()))
				return true;
		} else {
			if (dbCopy.getLabel() != null)
				return true;
		}
		return false;
	}

	public boolean hasKeysChanged(Object aObject) {

		XGMAPModel aXGMAPModel = (XGMAPModel) aObject;
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(aXGMAPModel.getLabel()))
				return true;
		} else {
			if (aXGMAPModel.getLabel() != null)
				return true;
		}
		return false;
	}

	public boolean isRequiredFieldsNotNull() {

		if (this.getLabel() == null)
			return false;
		return true;
	}

	public boolean isPrimaryKeysNotNull() {

		if (this.getLabel() == null)
			return false;
		return true;
	}

	public String toString() {

		StringBuffer sb = new StringBuffer();
		sb.append("Id=" + this.getId() + "  ");
		sb.append("Label=" + this.getLabel() + "  ");
		sb.append("VirtualRoot=" + this.getVirtualRoot() + "  ");
		sb.append("LastChangeUser=" + this.getLastChangeUser() + "  ");
		sb.append("Error RuleId=" + this.getErrorRuleId() + "  ");
		sb.append("LastChangeTime=" + this.getLastChangeTime() + "  ");
		sb.append("Description=" + this.getDescription() + "  ");
		return new String(sb);
	}

	public DAOModel getOldCopy() {

		return dbCopy;
	}

	public DataAccessor getDataAccessorObject() {

		return new XGMAPDAO(envKey);
	}

	public Integer getErrorRuleId() {

		return errorRuleId;
	}

	public void setErrorRuleId(Integer errorRuleId) {

		this.errorRuleId = errorRuleId;
	}

	/**
	 * @return the status
	 */
	public String getStatus() {

		return status;
	}

	/**
	 * @param status the status to set
	 */
	public void setStatus(String status) {

		this.status = status;
	}

}