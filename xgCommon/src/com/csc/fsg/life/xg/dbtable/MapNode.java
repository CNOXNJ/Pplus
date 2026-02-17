/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.dbtable;

public class MapNode extends BaseTableObject {

	private static final long serialVersionUID = -4662355805097944347L;
	public static final int VALID_PATH = 0;
	public static final int INVALID_PATH = 1;
	public static final int MISSING_SOURCE_PATHS = 2;
	public static final int INVALID_PRIMARY = 3;
	public static final int INVALID_PATH_IN_RULE = 4;
	public static final int INVALID_PATH_IN_FUNCTION = 5;
	public static final int HAS_INVALID_SRC_PATHS = 6;

	protected Rule rule;
	protected Function function;
	private int pathIndicator = VALID_PATH;
	private int rulePathIndicator = VALID_PATH;
	private int funcPathIndicator = VALID_PATH;
	private int primaryPathIndicator = VALID_PATH;
	
	public int getPrimaryPathIndicator() {
		return primaryPathIndicator;
	}

	public void setPrimaryPathIndicator(int primaryPathIndicator) {
		this.primaryPathIndicator = primaryPathIndicator;
	}

	public int getRulePathIndicator() {
		return rulePathIndicator;
	}

	public void setRulePathIndicator(int rulePathIndicator) {
		this.rulePathIndicator = rulePathIndicator;
	}

	public int getFuncPathIndicator() {
		return funcPathIndicator;
	}

	public void setFuncPathIndicator(int funcPathIndicator) {
		this.funcPathIndicator = funcPathIndicator;
	}

	public MapNode() {
		super();
	}

	public MapNode(boolean createFromDB) {
		super(createFromDB);
	}

	public Rule getRule() {
		return rule;
	}

	public Function getFunction() {
		return function;
	}

	public int getPathIndicator() {
		return pathIndicator;
	}

	public void setPathIndicator(int pathIndicator) {
		this.pathIndicator = pathIndicator;
	}
	/**
	 * Sets the rule.
	 * 
	 * @param rule The rule to set
	 */
	public void setRule(Rule rule) {
		if (rule == null) {
			this.rule = new Rule(true);
		} else {
			this.rule = rule;
		}
	}

	public void setFunction(Function function) {
		this.function = function;
	}

}