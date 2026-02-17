/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.schema.validators.datatype;

public class IDElement {

	private int nodeID;
	private String idValue;

	public IDElement(int id, String value) {
		nodeID = id;
		idValue = value;
	}

	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (obj.getClass() != getClass()) {
			return false;
		}
		return equals((IDElement) obj);

	}

	public boolean equals(IDElement testElement) {

		if (nodeID == testElement.nodeID && idValue.equals(testElement.idValue)) {

			return true;
		}

		return false;
	}

	/**
	 * Gets the idValue
	 * 
	 * @return Returns a String
	 */
	public String getIdValue() {
		return idValue;
	}

	/**
	 * Sets the idValue
	 * 
	 * @param idValue The idValue to set
	 */
	public void setIdValue(String idValue) {
		this.idValue = idValue;
	}

	/**
	 * Gets the nodeID
	 * 
	 * @return Returns a int
	 */
	public int getNodeID() {
		return nodeID;
	}

	/**
	 * Sets the nodeID
	 * 
	 * @param nodeID The nodeID to set
	 */
	public void setNodeID(int nodeID) {
		this.nodeID = nodeID;
	}

	/**
	 * Override hashCode.
	 *
	 * @return the Objects hashcode.
	 */
	public int hashCode() {
		int hashCode = 1;
		hashCode = 31 * hashCode + nodeID;
		hashCode = 31 * hashCode + (idValue == null ? 0 : idValue.hashCode());
		return hashCode;
	}
}