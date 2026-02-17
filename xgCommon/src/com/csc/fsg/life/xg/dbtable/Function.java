package com.csc.fsg.life.xg.dbtable;

public class Function extends RuleFunction {

	private static final long serialVersionUID = 2850724374263475480L;

	/**
	 * This constructor creates an empty object assuming that it will be
	 * inserted into the database.
	 */
	public Function() {
		super();
	}

	/**
	 * This constructor creates an fully populated object from the database
	 * table model. If changes are made, the status must be manually updated.
	 */
	public Function(Integer id, String name, String handlerClassName,
			String expression, String type, boolean isComplex) {
		super(id, name, handlerClassName, expression, type, "", isComplex);
	}
}
