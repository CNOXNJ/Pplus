package com.csc.fsg.life.xg.dbtable;

/**
 * This class is a wrapper for a Map Rules. It holds on to one XGMap and it's
 * associated Rule.
 */
public class MapRule extends BaseTableObject {

	private static final long serialVersionUID = 1641727370357883040L;
	private Integer id;
	private XGMap map;
	private Rule rule;
	private Integer processSequence;
	private boolean isRequired;

	public static final String REQUIRED = "R";
	public static final String NOTREQUIRED = "N";

	/**
	 * Returns the map.
	 * 
	 * @return XGMap
	 */
	public XGMap getMap() {
		return map;
	}

	/**
	 * Returns the rule.
	 * 
	 * @return Rule
	 */
	public Rule getRule() {
		return rule;
	}

	/**
	 * Sets the map.
	 * 
	 * @param map The map to set
	 */
	public void setMap(XGMap map) {
		this.map = map;
	}

	/**
	 * Sets the rule.
	 * 
	 * @param rule The rule to set
	 */
	public void setRule(Rule rule) {
		this.rule = rule;
	}

	/**
	 * Returns a String representation of the object
	 * 
	 * @return String
	 */
	public String toString() {
		StringBuffer sb = new StringBuffer();
		sb.append("Id=" + id);
		sb.append(" rule=" + rule);
		sb.append(" map=" + map);
		sb.append(" ProcessSequence=" + processSequence);
		sb.append(" Required=" + isRequired);
		return sb.toString();
	}

	/**
	 * Returns the id.
	 * 
	 * @return Integer
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * Sets the id.
	 * 
	 * @param id The id to set
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * Returns the processSequence.
	 * 
	 * @return Integer
	 */
	public Integer getProcessSequence() {
		return processSequence;
	}

	/**
	 * Sets the processSequence.
	 * 
	 * @param processSequence The processSequence to set
	 */
	public void setProcessSequence(Integer processSquence) {
		this.processSequence = processSquence;
	}

	public MapRule createCopy() {
		MapRule newMapRule = new MapRule();
		newMapRule.setId(this.getId());
		newMapRule.setRule(this.getRule());
		newMapRule.setMap(this.getMap());
		newMapRule.setProcessSequence(this.getProcessSequence());
		newMapRule.setModelState(this.getModelState());
		return newMapRule;
	}

	public boolean isRequired() {
		return isRequired;
	}

	public void setRequired(boolean isRequired) {
		this.isRequired = isRequired;
	}

}
