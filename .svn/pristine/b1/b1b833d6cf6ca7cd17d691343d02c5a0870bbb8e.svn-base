package com.csc.fsg.life.webapp.pplus.producer;

import java.io.Serializable;

/**
 * A wrapper class for data associated with a tree in Hierarchy Management page.
 */
public class AuthorityNodeData
	implements Serializable
{
	private static final long serialVersionUID = -7046805988268683234L;

	public enum NodeFaceType
	{
		STATE_CODE, CHILD_RECORD 
	};

	private NodeFaceType nodeFace = null;
	private String value = null;
	private String nodeType = null;
	private String stateCode = null;
	private String mstrAgntId = null;

	/**
	 * Constructor.
	 */
	AuthorityNodeData(String value, NodeFaceType nodeFace, String nodeType)
	{
		this.value = value;
		this.nodeFace = nodeFace;
		this.nodeType = nodeType;
	}

	/**
	 * Constructor.
	 */
	AuthorityNodeData(String value, NodeFaceType nodeFace, String nodeType, String stateCode)
	{
		this.value = value;
		this.nodeFace = nodeFace;
		this.nodeType = nodeType;
		this.stateCode = stateCode;
	}

	/**
	 * @return Current value of the property <em>nodeFace</em>.
	 */
	public NodeFaceType getNodeFace()
	{
		return nodeFace;
	}

	/**
	 * @return the value
	 */
	public String getValue() {
		return value;
	}

	/**
	 * @param value the value to set
	 */
	public void setValue(String value) {
		this.value = value;
	}

	/**
	 * @param nodeFace the nodeFace to set
	 */
	public void setNodeFace(NodeFaceType nodeFace) {
		this.nodeFace = nodeFace;
	}

	/**
	 * @return the nodeType
	 */
	public String getNodeType() {
		return nodeType;
	}

	/**
	 * @param nodeType the nodeType to set
	 */
	public void setNodeType(String nodeType) {
		this.nodeType = nodeType;
	}

	/**
	 * @param stateCode the stateCode to set
	 */
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}

	/**
	 * @return the stateCode
	 */
	public String getStateCode() {
		if(stateCode == null)
			return value;
		return stateCode;
	}

	/**
	 * @return the mstrAgntId
	 */
	public String getMstrAgntId() {
		return mstrAgntId;
	}

	/**
	 * @param mstrAgntId the mstrAgntId to set
	 */
	public void setMstrAgntId(String mstrAgntId) {
		this.mstrAgntId = mstrAgntId;
	}
}
