package com.csc.fsg.life.xg.utils.dbm.model;

import com.csc.fsg.life.dao.model.DAOModel;

public class SelectDistinctMapNamesModel extends DAOModel {

	private String label;
	private SelectDistinctMapNamesModel dbCopy;

	public String getLabel() {
		return this.label;
	}

	public void setLabel(String aString) {
		this.label = aString;
	}

	public SelectDistinctMapNamesModel getDbCopy() {
		return this.dbCopy;
	}

	public void setDbCopy(
			SelectDistinctMapNamesModel aSelectDistinctMapNamesModel) {
		this.dbCopy = aSelectDistinctMapNamesModel;
	}

	public SelectDistinctMapNamesModel() {
		super();
		dbCopy = null;
	}

	public SelectDistinctMapNamesModel(int aint) {
		super(aint);
		dbCopy = null;
	}

	public String getModelName() {
		return "com.csc.fsg.life.xg.dao.model.SelectDistinctMapNamesModel";
	}

	public DAOModel createNew() {
		return new SelectDistinctMapNamesModel();
	}

	public DAOModel createCopy() {
		SelectDistinctMapNamesModel newModel = new SelectDistinctMapNamesModel();
		newModel.setLabel(this.getLabel());
		newModel.setModelState(this.getModelState());
		return newModel;
	}

	public boolean hasChanged() {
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

	public boolean equals(Object aObject) {
		SelectDistinctMapNamesModel aSelectDistinctMapNamesModel = (SelectDistinctMapNamesModel) aObject;
		if (this.getLabel() != null) {
			if (!this.getLabel()
					.equals(aSelectDistinctMapNamesModel.getLabel()))
				return false;
		} else {
			if (aSelectDistinctMapNamesModel.getLabel() != null)
				return false;
		}
		return true;
	}

	public boolean hasKeysChanged() {
		if (dbCopy == null)
			return true;
		return false;
	}

	public boolean hasKeysChanged(Object aObject) {
		SelectDistinctMapNamesModel aSelectDistinctMapNamesModel = (SelectDistinctMapNamesModel) aObject;
		return false;
	}

	public boolean isRequiredFieldsNotNull() {
		if (this.getLabel() == null)
			return false;
		return true;
	}

	public boolean isPrimaryKeysNotNull() {
		return true;
	}

	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("Label=" + this.getLabel() + "  ");
		return new String(sb);
	}

	public DAOModel getOldCopy() {
		return dbCopy;
	}
}