package com.csc.fsg.life.xg.dbtable;

import java.io.Serializable;

import com.csc.fsg.life.common.DAOModelState;

/**
 * This is a super class for all classes which abstract physical database tables
 */
public class BaseTableObject implements Serializable {

	private static final long serialVersionUID = -8464842172469985692L;
	
	// Common XML Attributes
	public static final String ATTR_NAME = "name";
	public static final String ATTR_LABEL = "label";
	public static final String ATTR_TYPE = "type";
	public static final String ATTR_RULE_LEVEL = "ruleLevel";
	public static final String ATTR_IS_COMPLEX = "isComplex";
	public static final String ATTR_HANDLER_CLASS = "handlerClass";
	public static final String ATTR_DESCRIPTION = "description";

	// XML Elements
	public static final String ELM_EXPRESSION = "expression";
	public static final String ELM_SERVICE_RULES = "serviceRules";

	public static final String ELM_TRANSFORMATIONS = "transformations";
	public static final String ELM_PRIMITIVE = "primitive";
	public static final String ELM_COMPLEX = "complex";
	public static final String ELM_RULE_FUNCTIONS = "rule-functions";
	public static final String ELM_RULES = "rules";
	public static final String ELM_FUNCTIONS = "functions";

	public static final String ELM_TRANSLATIONS = "translations";
	public static final String ELM_VARIATIONS = "variations";

	protected DAOModelState modelState;

	/**
	 * Default constructor sets state to CREATED_IN_MEMORY
	 */
	public BaseTableObject() {
		modelState = new DAOModelState();
		setNew();
	}

	public BaseTableObject(boolean createFromDB) {
		modelState = new DAOModelState();
		if (createFromDB == true) {
			setReadFromDB();
		} else {
			setNew();
		}
	}

	/**
	 * Method setNew() sets the state to new, instructing the back end to insert
	 * the object when saved
	 */
	public void setNew() {

		modelState.setState(DAOModelState.CREATED_IN_MEMORY);
	}

	/**
	 * Method setReadFromDB() resets the state to read, which will invoke no
	 * change when saved
	 */
	public void setReadFromDB() {
		modelState.setState(DAOModelState.READ_FROM_DB);
	}

	/**
	 * Method setUpdated() alerts the back end to update the object on the
	 * database when saved
	 */
	public void setUpdated() {
		modelState.setState(DAOModelState.READ_FROM_DB_UPDATED);
	}

	/**
	 * Method setDeleted() alerts the back end to delete the object from the
	 * database when saved
	 */
	public void setDeleted() {
		modelState.setState(DAOModelState.READ_FROM_DB_DELETED);
	}

	/**
	 * Returns the modelState.
	 * 
	 * @return DAOModelState
	 */
	public DAOModelState getModelState() {
		return modelState;
	}

	/**
	 * Sets the modelState.
	 * 
	 * @param modelState The modelState to set
	 */
	public void setModelState(DAOModelState modelState) {
		this.modelState = modelState;
	}

}
