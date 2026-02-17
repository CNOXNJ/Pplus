package com.csc.fsg.life.xg.treenodes.schema;

public interface IValueNode {

	/**
	 * Gets the name of the node. Every node other than the COMMENT node has a
	 * name. COMMENT node only has value.
	 */
	public String getNodeName();

	/**
	 * Gets the value of the node. Some node, which themselves does not have a
	 * value but children only can return null.
	 */
	public String getNodeValue();

	/**
	 * Used to set the value for the node. The type validation is done before
	 * setting the value.
	 */
	public void setNodeValue(String value);
	// public boolean setValue(String value, boolean clone,boolean deferChoice);
}