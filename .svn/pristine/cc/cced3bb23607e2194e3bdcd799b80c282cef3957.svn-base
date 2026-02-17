package com.csc.fsg.life.xg.utils.dbm.model;

import com.csc.fsg.life.dao.dataaccessor.DataAccessor;
import com.csc.fsg.life.dao.model.DAOModel;
import com.csc.fsg.life.xg.utils.dbm.dao.XGFUNCDAO;

public class XGFUNCModel extends DAOModel {

	private Integer id;
	private String label;
	private String type;
	private String complexInd;
	private String handlerClass;
	private String description;
	private XGFUNCModel dbCopy;
	private String expressionClass;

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

	public String getType() {
		return this.type;
	}

	public void setType(String aString) {
		this.type = aString;
	}

	public String getComplexInd() {
		return this.complexInd;
	}

	public void setComplexInd(String aString) {
		this.complexInd = aString;
	}

	public String getHandlerClass() {
		return this.handlerClass;
	}

	public void setHandlerClass(String aString) {
		this.handlerClass = aString;
	}

	public String getDescription() {
		return this.description;
	}

	public void setDescription(String aString) {
		this.description = aString;
	}

	public XGFUNCModel getDbCopy() {
		return this.dbCopy;
	}

	public void setDbCopy(XGFUNCModel aXGFUNCModel) {
		this.dbCopy = aXGFUNCModel;
	}

	public XGFUNCModel() {
		super();
		dbCopy = null;
	}

	public XGFUNCModel(int aint) {
		super(aint);
		dbCopy = null;
	}

	/**
	 * @param envKey
	 */
	public XGFUNCModel(String envKey) {
		super(envKey);
		dbCopy = null;
	}

	public String getModelName() {
		return "com.csc.fsg.life.xg.dao.model.XGFUNCModel";
	}

	public DAOModel createNew() {
		return new XGFUNCModel();
	}

	public DAOModel createCopy() {
		XGFUNCModel newModel = new XGFUNCModel();
		newModel.setId(this.getId());
		newModel.setLabel(this.getLabel());
		newModel.setType(this.getType());
		newModel.setComplexInd(this.getComplexInd());
		newModel.setHandlerClass(this.getHandlerClass());
		newModel.setExpressionClass(this.getExpressionClass());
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
		if (this.getType() != null) {
			if (!this.getType().equals(dbCopy.getType()))
				return true;
		} else {
			if (dbCopy.getType() != null)
				return true;
		}
		if (this.getComplexInd() != null) {
			if (!this.getComplexInd().equals(dbCopy.getComplexInd()))
				return true;
		} else {
			if (dbCopy.getComplexInd() != null)
				return true;
		}
		if (this.getHandlerClass() != null) {
			if (!this.getHandlerClass().equals(dbCopy.getHandlerClass()))
				return true;
		} else {
			if (dbCopy.getHandlerClass() != null)
				return true;
		}
		if (this.getExpressionClass() != null) {
			if (!this.getExpressionClass().equals(dbCopy.getExpressionClass()))
				return true;
		} else {
			if (dbCopy.getExpressionClass() != null)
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
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aObject;
		if (this.getId() != null) {
			if (!this.getId().equals(aXGFUNCModel.getId()))
				return false;
		} else {
			if (aXGFUNCModel.getId() != null)
				return false;
		}
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(aXGFUNCModel.getLabel()))
				return false;
		} else {
			if (aXGFUNCModel.getLabel() != null)
				return false;
		}
		if (this.getType() != null) {
			if (!this.getType().equals(aXGFUNCModel.getType()))
				return false;
		} else {
			if (aXGFUNCModel.getType() != null)
				return false;
		}
		if (this.getComplexInd() != null) {
			if (!this.getComplexInd().equals(aXGFUNCModel.getComplexInd()))
				return false;
		} else {
			if (aXGFUNCModel.getComplexInd() != null)
				return false;
		}
		if (this.getHandlerClass() != null) {
			if (!this.getHandlerClass().equals(aXGFUNCModel.getHandlerClass()))
				return false;
		} else {
			if (aXGFUNCModel.getHandlerClass() != null)
				return false;
		}
		if (this.getExpressionClass() != null) {
			if (!this.getExpressionClass().equals(
					aXGFUNCModel.getExpressionClass()))
				return false;
		} else {
			if (aXGFUNCModel.getExpressionClass() != null)
				return false;
		}
		if (this.getDescription() != null) {
			if (!this.getDescription().equals(aXGFUNCModel.getDescription()))
				return false;
		} else {
			if (aXGFUNCModel.getDescription() != null)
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
		XGFUNCModel aXGFUNCModel = (XGFUNCModel) aObject;
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(aXGFUNCModel.getLabel()))
				return true;
		} else {
			if (aXGFUNCModel.getLabel() != null)
				return true;
		}
		return false;
	}

	public boolean isRequiredFieldsNotNull() {
		if (this.getLabel() == null)
			return false;
		if (this.getType() == null)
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
		sb.append("Type=" + this.getType() + "  ");
		sb.append("ComplexInd=" + this.getComplexInd() + "  ");
		sb.append("HandlerClass=" + this.getHandlerClass() + "  ");
		sb.append("ExpressionClass=" + this.getExpressionClass() + "  ");
		sb.append("Description=" + this.getDescription() + "  ");
		return new String(sb);
	}

	public DAOModel getOldCopy() {
		return dbCopy;
	}

	public DataAccessor getDataAccessorObject() {
		return new XGFUNCDAO(envKey);
	}

	public String getExpressionClass() {
		return expressionClass;
	}

	public void setExpressionClass(String expressionClass) {
		this.expressionClass = expressionClass;
	}

}