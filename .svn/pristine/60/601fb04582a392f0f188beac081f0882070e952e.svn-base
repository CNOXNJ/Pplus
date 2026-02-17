package com.csc.fsg.life.xg.utils.dbm.model;

import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.xg.utils.dbm.dao.XGRULEDAO;

public class XGRULEModel extends DAOModel {

	private Integer id;
	private String label;
	private String handlerClass;
	private String expressClass;
	private String type;
	private String ruleLevel;
	private String complexInd;
	private String description;
	private XGRULEModel dbCopy;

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

	public String getHandlerClass() {

		return this.handlerClass;
	}

	public void setHandlerClass(String aString) {

		this.handlerClass = aString;
	}

	public String getExpressClass() {

		return this.expressClass;
	}

	public void setExpressClass(String aString) {

		this.expressClass = aString;
	}

	public String getType() {

		return this.type;
	}

	public void setType(String aString) {

		this.type = aString;
	}

	public String getRuleLevel() {

		return this.ruleLevel;
	}

	public void setRuleLevel(String aString) {

		this.ruleLevel = aString;
	}

	public String getComplexInd() {

		return this.complexInd;
	}

	public void setComplexInd(String aString) {

		this.complexInd = aString;
	}

	public XGRULEModel getDbCopy() {

		return this.dbCopy;
	}

	public void setDbCopy(XGRULEModel aXGRULEModel) {

		this.dbCopy = aXGRULEModel;
	}

	public XGRULEModel(int aint) {

		super(aint);
		dbCopy = null;
	}

	public XGRULEModel() {

		super();
		dbCopy = null;
	}

	/**
	 * @param envKey
	 */
	public XGRULEModel(String envKey) {

		super(envKey);
		dbCopy = null;
	}

	public String getModelName() {

		return "com.csc.fsg.life.xg.dao.model.XGRULEModel";
	}

	public DAOModel createNew() {

		return new XGRULEModel();
	}

	public DAOModel createCopy() {

		XGRULEModel newModel = new XGRULEModel();
		newModel.setId(this.getId());
		newModel.setLabel(this.getLabel());
		newModel.setHandlerClass(this.getHandlerClass());
		newModel.setExpressClass(this.getExpressClass());
		newModel.setType(this.getType());
		newModel.setRuleLevel(this.getRuleLevel());
		newModel.setComplexInd(this.getComplexInd());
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
		if (this.getHandlerClass() != null) {
			if (!this.getHandlerClass().equals(dbCopy.getHandlerClass()))
				return true;
		} else {
			if (dbCopy.getHandlerClass() != null)
				return true;
		}
		if (this.getExpressClass() != null) {
			if (!this.getExpressClass().equals(dbCopy.getExpressClass()))
				return true;
		} else {
			if (dbCopy.getExpressClass() != null)
				return true;
		}
		if (this.getType() != null) {
			if (!this.getType().equals(dbCopy.getType()))
				return true;
		} else {
			if (dbCopy.getType() != null)
				return true;
		}
		if (this.getRuleLevel() != null) {
			if (!this.getRuleLevel().equals(dbCopy.getRuleLevel()))
				return true;
		} else {
			if (dbCopy.getRuleLevel() != null)
				return true;
		}
		if (this.getComplexInd() != null) {
			if (!this.getComplexInd().equals(dbCopy.getComplexInd()))
				return true;
		} else {
			if (dbCopy.getComplexInd() != null)
				return true;
		}
		return false;
	}

	public boolean equals(Object aObject) {

		XGRULEModel aXGRULEModel = (XGRULEModel) aObject;
		if (this.getId() != null) {
			if (!this.getId().equals(aXGRULEModel.getId()))
				return false;
		} else {
			if (aXGRULEModel.getId() != null)
				return false;
		}
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(aXGRULEModel.getLabel()))
				return false;
		} else {
			if (aXGRULEModel.getLabel() != null)
				return false;
		}
		if (this.getHandlerClass() != null) {
			if (!this.getHandlerClass().equals(aXGRULEModel.getHandlerClass()))
				return false;
		} else {
			if (aXGRULEModel.getHandlerClass() != null)
				return false;
		}
		if (this.getExpressClass() != null) {
			if (!this.getExpressClass().equals(aXGRULEModel.getExpressClass()))
				return false;
		} else {
			if (aXGRULEModel.getExpressClass() != null)
				return false;
		}
		if (this.getType() != null) {
			if (!this.getType().equals(aXGRULEModel.getType()))
				return false;
		} else {
			if (aXGRULEModel.getType() != null)
				return false;
		}
		if (this.getRuleLevel() != null) {
			if (!this.getRuleLevel().equals(aXGRULEModel.getRuleLevel()))
				return false;
		} else {
			if (aXGRULEModel.getRuleLevel() != null)
				return false;
		}
		if (this.getComplexInd() != null) {
			if (!this.getComplexInd().equals(aXGRULEModel.getComplexInd()))
				return false;
		} else {
			if (aXGRULEModel.getComplexInd() != null)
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

		XGRULEModel aXGRULEModel = (XGRULEModel) aObject;
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(aXGRULEModel.getLabel()))
				return true;
		} else {
			if (aXGRULEModel.getLabel() != null)
				return true;
		}
		return false;
	}

	public boolean isRequiredFieldsNotNull() {

		if (this.getLabel() == null)
			return false;
		if (this.getHandlerClass() == null)
			return false;
		if (this.getExpressClass() == null)
			return false;
		if (this.getType() == null)
			return false;
		if (this.getRuleLevel() == null)
			return false;
		if (this.getComplexInd() == null)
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
		sb.append("HandlerClass=" + this.getHandlerClass() + "  ");
		sb.append("ExpressClass=" + this.getExpressClass() + "  ");
		sb.append("Type=" + this.getType() + "  ");
		sb.append("RuleLevel=" + this.getRuleLevel() + "  ");
		sb.append("ComplexInd=" + this.getComplexInd() + "  ");
		return new String(sb);
	}

	public DAOModel getOldCopy() {

		return dbCopy;
	}

	public DataAccessor getDataAccessorObject() {

		return new XGRULEDAO(envKey);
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
}