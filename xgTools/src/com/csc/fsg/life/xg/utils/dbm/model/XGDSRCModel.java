package com.csc.fsg.life.xg.utils.dbm.model;

import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.*;
import com.csc.fsg.life.xg.utils.dbm.dao.XGDSRCDAO;

public class XGDSRCModel extends DAOModel {

	private Integer id;
	private String label;
	private String dataSource;
	private String type;
	private String aliasPath;
	private String schemaRoot;
	private String system;
	private String description;
	private XGDSRCModel dbCopy;

	private DAOModelCollection<XGSELECTORModel> selectorModels;

	// Not a database column, custom param.
	private String schemaPath;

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

	public String getDataSource() {
		return this.dataSource;
	}

	public void setDataSource(String aString) {
		this.dataSource = aString;
	}

	public String getType() {
		return this.type;
	}

	public void setType(String aString) {
		this.type = aString;
	}

	public String getAliasPath() {
		return this.aliasPath;
	}

	public void setAliasPath(String aString) {
		this.aliasPath = aString;
	}

	public String getSchemaRoot() {
		return this.schemaRoot;
	}

	public void setSchemaRoot(String aString) {
		this.schemaRoot = aString;
	}

	public String getSystem() {
		return this.system;
	}

	public void setSystem(String aString) {
		this.system = aString;
	}

	public XGDSRCModel getDbCopy() {
		return this.dbCopy;
	}

	public void setDbCopy(XGDSRCModel aXGDSRCModel) {
		this.dbCopy = aXGDSRCModel;
	}

	public XGDSRCModel() {
		super();
		dbCopy = null;
	}

	public XGDSRCModel(int aint) {
		super(aint);
		dbCopy = null;
	}

	/**
	 * @param envKey
	 */
	public XGDSRCModel(String envKey) {
		super(envKey);
		dbCopy = null;
	}

	public String getModelName() {
		return "com.csc.fsg.life.xg.dao.model.XGDSRCModel";
	}

	public DAOModel createNew() {
		return new XGDSRCModel();
	}

	public DAOModel createCopy() {
		XGDSRCModel newModel = new XGDSRCModel();
		newModel.setId(this.getId());
		newModel.setLabel(this.getLabel());
		newModel.setDataSource(this.getDataSource());
		newModel.setType(this.getType());
		newModel.setAliasPath(this.getAliasPath());
		newModel.setSchemaRoot(this.getSchemaRoot());
		newModel.setSystem(this.getSystem());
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
		if (this.getDataSource() != null) {
			if (!this.getDataSource().equals(dbCopy.getDataSource()))
				return true;
		} else {
			if (dbCopy.getDataSource() != null)
				return true;
		}
		if (this.getType() != null) {
			if (!this.getType().equals(dbCopy.getType()))
				return true;
		} else {
			if (dbCopy.getType() != null)
				return true;
		}
		if (this.getAliasPath() != null) {
			if (!this.getAliasPath().equals(dbCopy.getAliasPath()))
				return true;
		} else {
			if (dbCopy.getAliasPath() != null)
				return true;
		}
		if (this.getSchemaRoot() != null) {
			if (!this.getSchemaRoot().equals(dbCopy.getSchemaRoot()))
				return true;
		} else {
			if (dbCopy.getSchemaRoot() != null)
				return true;
		}
		if (this.getSystem() != null) {
			if (!this.getSystem().equals(dbCopy.getSystem()))
				return true;
		} else {
			if (dbCopy.getSystem() != null)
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
		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aObject;
		if (this.getId() != null) {
			if (!this.getId().equals(aXGDSRCModel.getId()))
				return false;
		} else {
			if (aXGDSRCModel.getId() != null)
				return false;
		}
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(aXGDSRCModel.getLabel()))
				return false;
		} else {
			if (aXGDSRCModel.getLabel() != null)
				return false;
		}
		if (this.getDataSource() != null) {
			if (!this.getDataSource().equals(aXGDSRCModel.getDataSource()))
				return false;
		} else {
			if (aXGDSRCModel.getDataSource() != null)
				return false;
		}
		if (this.getType() != null) {
			if (!this.getType().equals(aXGDSRCModel.getType()))
				return false;
		} else {
			if (aXGDSRCModel.getType() != null)
				return false;
		}
		if (this.getAliasPath() != null) {
			if (!this.getAliasPath().equals(aXGDSRCModel.getAliasPath()))
				return false;
		} else {
			if (aXGDSRCModel.getAliasPath() != null)
				return false;
		}
		if (this.getSchemaRoot() != null) {
			if (!this.getSchemaRoot().equals(aXGDSRCModel.getSchemaRoot()))
				return false;
		} else {
			if (aXGDSRCModel.getSchemaRoot() != null)
				return false;
		}
		if (this.getSystem() != null) {
			if (!this.getSystem().equals(aXGDSRCModel.getSystem()))
				return false;
		} else {
			if (aXGDSRCModel.getSystem() != null)
				return false;
		}
		if (this.getDescription() != null) {
			if (!this.getDescription().equals(aXGDSRCModel.getDescription()))
				return false;
		} else {
			if (aXGDSRCModel.getDescription() != null)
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
		XGDSRCModel aXGDSRCModel = (XGDSRCModel) aObject;
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(aXGDSRCModel.getLabel()))
				return true;
		} else {
			if (aXGDSRCModel.getLabel() != null)
				return true;
		}
		return false;
	}

	public boolean isRequiredFieldsNotNull() {
		if (this.getLabel() == null)
			return false;
		if (this.getDataSource() == null)
			return false;
		if (this.getType() == null)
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
		sb.append("DataSource=" + this.getDataSource() + "  ");
		sb.append("Type=" + this.getType() + "  ");
		sb.append("AliasPath=" + this.getAliasPath() + "  ");
		sb.append("SchemaRoot=" + this.getSchemaRoot() + "  ");
		sb.append("System=" + this.getSystem() + "  ");
		sb.append("description=" + this.getDescription() + "  ");
		return new String(sb);
	}

	public DAOModel getOldCopy() {
		return dbCopy;
	}

	public DataAccessor getDataAccessorObject() {
		return new XGDSRCDAO(envKey);
	}

	/**
	 * @return
	 */
	public String getSchemaPath() {
		return schemaPath;
	}

	/**
	 * @param schemaPath The schemaPath to set.
	 */
	public void setSchemaPath(String schemaPath) {
		this.schemaPath = schemaPath;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {

		return description;
	}

	/**
	 * @param description the description to set
	 */
	public void setDescription(String description) {

		this.description = description;
	}

	public DAOModelCollection<XGSELECTORModel> getSelectorModels() {
		return selectorModels;
	}

	public void setSelectorModels(
			DAOModelCollection<XGSELECTORModel> selectorModels) {
		this.selectorModels = selectorModels;
	}
}