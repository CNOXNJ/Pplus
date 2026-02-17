package com.csc.fsg.life.xg.dbtable;

public class Rule extends RuleFunction {

	private static final long serialVersionUID = 8703765362494112601L;

	/**
	 * This constructor creates an empty object assuming that it will be
	 * inserted into the database.
	 */
	public Rule() {
		super();
	}

	/**
	 * This constructor creates a default rule object representing the "NoRule"
	 * class with a READ_FROM_DB state.
	 */
	public Rule(boolean createDefault) {
		super(true);
		setName("NO RULE");
		setHandlerClassName("com.csc.fsg.life.xg.rules.NoRule");
		setType(RuleFunction.RULE);
		setRuleLevel(DEFAULT_RULE);
	}

	/**
	 * This constructor creates an fully populated object from the database
	 * table model. If changes are made, the status must be manually updated.
	 */
	public Rule(Integer id, String name, String classPath, String expression,
			String type, String ruleLevel, boolean isComplex) {
		super(id, name, classPath, expression, type, ruleLevel, isComplex);
	}
}
