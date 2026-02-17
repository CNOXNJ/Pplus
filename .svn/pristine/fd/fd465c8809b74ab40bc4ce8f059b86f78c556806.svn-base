package com.csc.fsg.life.xg.utils.dbm.model;

import com.csc.fsg.life.dao.model.DAOModel;

public class RuleFunctionListModel extends DAOModel {

	private Integer id;
	private String label;
	private String handlerClass;
	private String expressClass;
	private String type;
	private String ruleLevel;
	private String complexInd;
	private RuleFunctionListModel dbCopy;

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

	public RuleFunctionListModel getDbCopy() {
		return this.dbCopy;
	}

	public void setDbCopy(RuleFunctionListModel aRuleFunctionListModel) {
		this.dbCopy = aRuleFunctionListModel;
	}

	public RuleFunctionListModel() {
		super();
		dbCopy = null;
	}

	public RuleFunctionListModel(int aint) {
		super(aint);
		dbCopy = null;
	}

	public String getModelName() {
		return "com.csc.fsg.life.xg.dao.model.RuleFunctionListModel";
	}

	public DAOModel createNew() {
		return new RuleFunctionListModel();
	}

	public DAOModel createCopy() {
		RuleFunctionListModel newModel = new RuleFunctionListModel();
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
		RuleFunctionListModel aRuleFunctionListModel = (RuleFunctionListModel) aObject;
		if (this.getId() != null) {
			if (!this.getId().equals(aRuleFunctionListModel.getId()))
				return false;
		} else {
			if (aRuleFunctionListModel.getId() != null)
				return false;
		}
		if (this.getLabel() != null) {
			if (!this.getLabel().equals(aRuleFunctionListModel.getLabel()))
				return false;
		} else {
			if (aRuleFunctionListModel.getLabel() != null)
				return false;
		}
		if (this.getHandlerClass() != null) {
			if (!this.getHandlerClass().equals(
					aRuleFunctionListModel.getHandlerClass()))
				return false;
		} else {
			if (aRuleFunctionListModel.getHandlerClass() != null)
				return false;
		}
		if (this.getExpressClass() != null) {
			if (!this.getExpressClass().equals(
					aRuleFunctionListModel.getExpressClass()))
				return false;
		} else {
			if (aRuleFunctionListModel.getExpressClass() != null)
				return false;
		}
		if (this.getType() != null) {
			if (!this.getType().equals(aRuleFunctionListModel.getType()))
				return false;
		} else {
			if (aRuleFunctionListModel.getType() != null)
				return false;
		}
		if (this.getRuleLevel() != null) {
			if (!this.getRuleLevel().equals(
					aRuleFunctionListModel.getRuleLevel()))
				return false;
		} else {
			if (aRuleFunctionListModel.getRuleLevel() != null)
				return false;
		}
		if (this.getComplexInd() != null) {
			if (!this.getComplexInd().equals(
					aRuleFunctionListModel.getComplexInd()))
				return false;
		} else {
			if (aRuleFunctionListModel.getComplexInd() != null)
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
		RuleFunctionListModel aRuleFunctionListModel = (RuleFunctionListModel) aObject;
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
}